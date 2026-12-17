package com.heidiseckman.ghoulscampus;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.BatEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.WorldSavePath;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.world.GameRules;
import net.minecraft.world.Heightmap;
import java.io.File;
import java.util.Set;
import java.util.UUID;

public class GhoulsCampusMod implements ModInitializer {
    private static int waitTicks = -1;
    private static int cleanupTicks = 0;
    private static UUID joinPlayer = null;
    private static BlockPos savedCenter = null;

    private static boolean isInsideCampus(BlockPos pos) {
        if (savedCenter == null) return false;
        int dx = pos.getX() - savedCenter.getX();
        int dz = pos.getZ() - savedCenter.getZ();
        return dx >= -100 && dx <= 150 && dz >= -20 && dz <= 165;
    }

    @Override
    public void onInitialize() {
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            server.getGameRules().get(GameRules.DO_MOB_SPAWNING).set(false, server);
            server.getGameRules().get(GameRules.DO_DAYLIGHT_CYCLE).set(false, server);
            server.getGameRules().get(GameRules.SPAWN_RADIUS).set(0, server);
            joinPlayer = handler.getPlayer().getUuid();
            waitTicks = 5;
        });

        // Instantly discard any animals/mobs that spawn or load inside school grounds
        ServerEntityEvents.ENTITY_LOAD.register((entity, world) -> {
            if ((entity instanceof AnimalEntity || entity instanceof BatEntity || entity instanceof MobEntity)
                    && !(entity instanceof VillagerEntity)
                    && isInsideCampus(entity.getBlockPos())) {
                entity.discard();
            }
        });

        ServerTickEvents.END_SERVER_TICK.register(server -> {
            if (waitTicks > 0) waitTicks--;
            else if (waitTicks == 0 && joinPlayer != null) {
                waitTicks = -1;
                ServerPlayerEntity player = server.getPlayerManager().getPlayer(joinPlayer);
                if (player != null) {
                    ServerWorld w = player.getServerWorld();
                    w.setTimeOfDay(18000L);
                    File marker = new File(server.getSavePath(WorldSavePath.ROOT).toFile(), "mh_complete_campus_v13.txt");
                    if (!marker.exists()) {
                        try {
                            marker.createNewFile();
                            int groundY = Math.max(63, w.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, 0, 0));
                            savedCenter = new BlockPos(-25, groundY, -108);
                            CampusGrounds.buildAll(w, savedCenter);
                            CampusLeftAndCenter.buildAll(w, savedCenter);
                            CampusRightAndInteriors.buildAll(w, savedCenter);
                        } catch (Exception e) { e.printStackTrace(); }
                    }
                    if (savedCenter == null) {
                        int groundY = Math.max(63, w.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, 0, 0));
                        savedCenter = new BlockPos(-25, groundY, -108);
                    }
                    w.setSpawnPos(savedCenter.add(25, 1, 108), 180f);
                    player.teleport(w, savedCenter.getX() + 25.5, savedCenter.getY() + 1, savedCenter.getZ() + 108.5, Set.of(), 180f, -12f);
                }
            }

            // Sweep school grounds every second to remove any existing or wandering animals permanently
            if (savedCenter != null && ++cleanupTicks >= 20) {
                cleanupTicks = 0;
                Box campusBox = new Box(
                    savedCenter.getX() - 100, savedCenter.getY() - 10, savedCenter.getZ() - 20,
                    savedCenter.getX() + 150, savedCenter.getY() + 90, savedCenter.getZ() + 165
                );
                for (ServerWorld w : server.getWorlds()) {
                    for (MobEntity mob : w.getEntitiesByClass(MobEntity.class, campusBox, e -> !(e instanceof VillagerEntity))) {
                        mob.discard();
                    }
                }
            }
        });

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(CommandManager.literal("castle").executes(ctx -> {
                ServerWorld w = ctx.getSource().getWorld();
                BlockPos c = (savedCenter != null) ? savedCenter : new BlockPos(-25, Math.max(63, w.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, 0, 0)), -108);
                ctx.getSource().getPlayerOrThrow().teleport(w, c.getX() + 25.5, c.getY() + 1, c.getZ() + 108.5, Set.of(), 180f, -12f);
                return 1;
            }));
        });
    }
}
