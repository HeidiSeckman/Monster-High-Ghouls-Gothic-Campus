package com.heidiseckman.ghoulscampus;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;

public class CampusTowerLighting {
    public static void lightAllTowersAndSpires(ServerWorld w, BlockPos c) {
        BlockState air = Blocks.AIR.getDefaultState();
        BlockState glow = Blocks.SEA_LANTERN.getDefaultState();
        BlockState mag = Blocks.MAGENTA_STAINED_GLASS.getDefaultState();
        BlockState chis = Blocks.CHISELED_DEEPSLATE.getDefaultState();

        // Right front tower (c.add(41, 0, 42)): L-D-L-D-L-D-D corner lights + magenta upper windows
        BlockPos rightTow = c.add(41, 0, 42);
        for (int y = 1; y <= 30; y++) {
            int m = y % 7;
            boolean isLight = (m == 1 || m == 3 || m == 5);
            for (int[] corner : new int[][]{{0, 0}, {8, 0}, {0, 8}, {8, 8}}) {
                w.setBlockState(rightTow.add(corner[0], y, corner[1]), isLight ? glow : chis, 3);
            }
            if (y % 7 >= 2 && y % 7 <= 5) {
                w.setBlockState(rightTow.add(4, y, 0), mag, 3);
                w.setBlockState(rightTow.add(0, y, 4), mag, 3);
                w.setBlockState(rightTow.add(8, y, 4), mag, 3);
                if (y >= 7) w.setBlockState(rightTow.add(4, y, 8), mag, 3);
            }
        }
        // Unblock tower doorway at z=8 (y=1..4) and clear inside entry
        for (int dx = 3; dx <= 5; dx++) {
            for (int dy = 1; dy <= 4; dy++) {
                w.setBlockState(rightTow.add(dx, dy, 8), air, 3);
                w.setBlockState(rightTow.add(dx, dy, 7), air, 3);
            }
        }
    }
}
