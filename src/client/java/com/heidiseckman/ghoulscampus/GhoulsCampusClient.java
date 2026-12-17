package com.heidiseckman.ghoulscampus;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;

public class GhoulsCampusClient implements ClientModInitializer {
    private static SoundInstance currentTrack = null;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null || client.world == null) {
                currentTrack = null;
                return;
            }

            BlockPos pos = client.player.getBlockPos();
            // Campus bounds: x in [-125, 125], z in [-128, 57] around world origin (0, 0)
            boolean onCampus = pos.getX() >= -130 && pos.getX() <= 130 && pos.getZ() >= -135 && pos.getZ() <= 65;

            if (onCampus) {
                // Stop vanilla background music so two tracks never clash
                client.getMusicTracker().stop();

                if (currentTrack == null || !client.getSoundManager().isPlaying(currentTrack)) {
                    currentTrack = PositionedSoundInstance.music(SoundEvents.MUSIC_DISC_OTHERSIDE.value());
                    client.getSoundManager().play(currentTrack);
                }
            } else if (currentTrack != null) {
                client.getSoundManager().stop(currentTrack);
                currentTrack = null;
            }
        });
    }
}
