package com.heidiseckman.ghoulscampus;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;

public class CampusWalkwayLamps {

    public static void build(ServerWorld w, BlockPos c) {
        BlockState chis = Blocks.CHISELED_DEEPSLATE.getDefaultState();
        BlockState bars = Blocks.IRON_BARS.getDefaultState();
        BlockState soulLant = Blocks.SOUL_LANTERN.getDefaultState();

        // 1. East-West cross-campus open walkway (path is z = 68..75 -> lamps outside at z = 67 & z = 76)
        for (int lx : new int[]{-80, -68, -56, -44, -32, -20, -8, 4, 46, 58, 70, 82, 94, 106, 118, 130}) {
            placeLamp(w, c.add(lx, 1, 67), chis, bars, soulLant);
            placeLamp(w, c.add(lx, 1, 76), chis, bars, soulLant);
        }

        // 2. Courtyard open connector paths (z = 52..56 -> lamps at z = 51; z = 43..47 -> lamp at z = 42)
        for (int lx : new int[]{-46, -34, -10, 2, 12}) {
            placeLamp(w, c.add(lx, 1, 51), chis, bars, soulLant);
        }
        placeLamp(w, c.add(34, 1, 42), chis, bars, soulLant);

        // 3. Outer South road (x = 21..29 -> lamps outside at x = 20 & x = 30)
        for (int lz : new int[]{124, 134, 144}) {
            placeLamp(w, c.add(20, 1, lz), chis, bars, soulLant);
            placeLamp(w, c.add(30, 1, lz), chis, bars, soulLant);
        }

        // 4. Outer South east-west path (z = 117..120 -> lamps outside at z = 116)
        for (int lx : new int[]{-12, 0, 10, 40, 52}) {
            placeLamp(w, c.add(lx, 1, 116), chis, bars, soulLant);
        }
    }

    private static void placeLamp(ServerWorld w, BlockPos base, BlockState chis, BlockState bars, BlockState lant) {
        if (!w.getBlockState(base.down()).isSolidBlock(w, base.down())) return;
        for (int y = 0; y <= 4; y++) {
            if (!w.getBlockState(base.up(y)).isAir()) return;
        }
        w.setBlockState(base, chis, 3);
        w.setBlockState(base.up(1), bars, 3);
        w.setBlockState(base.up(2), bars, 3);
        w.setBlockState(base.up(3), chis, 3);
        w.setBlockState(base.up(4), lant, 3);
    }
}
