package com.heidiseckman.ghoulscampus;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;

public class CampusTowersAndWalls {

    public static void buildFenceSeg(ServerWorld w, BlockPos p, BlockState brick, BlockState chis, BlockState bars, BlockState lant, boolean pillar) {
        w.setBlockState(p.up(1), brick, 2);
        w.setBlockState(p.up(2), bars, 2);
        w.setBlockState(p.up(3), bars, 2);
        w.setBlockState(p.up(4), bars, 2);
        if (pillar) {
            for (int y = 1; y <= 6; y++) w.setBlockState(p.up(y), chis, 2);
            w.setBlockState(p.up(7), lant, 2);
        }
    }

    public static void buildGatehouseTower(ServerWorld w, BlockPos orig, BlockState brick, BlockState chis, BlockState floor, BlockState magGlass, BlockState lant) {
        for (int y = 1; y <= 11; y++) {
            for (int x = 0; x < 8; x++) {
                for (int z = 0; z < 8; z++) {
                    if (x == 0 || x == 7 || z == 0 || z == 7) {
                        boolean corner = (x == 0 || x == 7) && (z == 0 || z == 7);
                        boolean slit = z == 7 && (x == 3 || x == 4) && y >= 4 && y <= 8;
                        w.setBlockState(orig.add(x, y, z), slit ? magGlass : (corner ? chis : brick), 2);
                    }
                }
            }
        }
        for (int x = 0; x < 8; x++) {
            for (int z = 0; z < 8; z++) {
                w.setBlockState(orig.add(x, 12, z), floor, 2);
                if ((x == 0 || x == 7 || z == 0 || z == 7) && (x + z) % 2 == 0) w.setBlockState(orig.add(x, 13, z), chis, 2);
            }
        }
        w.setBlockState(orig.add(3, 13, 3), lant, 2);
    }

    public static void buildGothicWatchtower(ServerWorld w, BlockPos orig, BlockState brick, BlockState chis, BlockState wall, BlockState bars, BlockState lant, BlockState floor) {
        BlockState air = Blocks.AIR.getDefaultState(), roof = Blocks.OXIDIZED_CUT_COPPER.getDefaultState(), trim = Blocks.WARPED_PLANKS.getDefaultState();
        BlockState mag = Blocks.MAGENTA_STAINED_GLASS.getDefaultState(), purp = Blocks.PURPLE_STAINED_GLASS.getDefaultState(), ladder = Blocks.LADDER.getDefaultState();

        for (int x = -2; x <= 14; x++) {
            for (int z = -2; z <= 14; z++) {
                w.setBlockState(orig.add(x, 0, z), (x >= 0 && x <= 12 && z >= 0 && z <= 12) ? floor : chis, 2);
                if ((x == -2 || x == 14 || z == -2 || z == 14) && !(x >= 5 && x <= 7 && z == -2)) {
                    w.setBlockState(orig.add(x, 1, z), (x % 4 == 0 || z % 4 == 0) ? chis : wall, 2);
                    w.setBlockState(orig.add(x, 2, z), (x % 4 == 0 || z % 4 == 0) ? lant : bars, 2);
                }
            }
        }

        for (int y = 1; y <= 22; y++) {
            for (int x = 0; x <= 12; x++) {
                for (int z = 0; z <= 12; z++) {
                    if (x == 0 || x == 12 || z == 0 || z == 12) {
                        boolean corner = (x <= 1 || x >= 11) && (z <= 1 || z >= 11);
                        boolean win = !corner && (x == 6 || z == 6) && ((y >= 10 && y <= 13) || (y >= 17 && y <= 20));
                        w.setBlockState(orig.add(x, y, z), win ? (y % 2 == 0 ? mag : purp) : (corner ? chis : brick), 2);
                    } else {
                        w.setBlockState(orig.add(x, y, z), (y == 8 || y == 15 || y == 22) ? floor : air, 2);
                    }
                }
            }
        }

        for (int dx = 5; dx <= 7; dx++) {
            for (int dy = 1; dy <= 4; dy++) if (dy < 4 || dx == 6) w.setBlockState(orig.add(dx, dy, 0), air, 2);
        }
        w.setBlockState(orig.add(4, 4, -1), lant, 2);
        w.setBlockState(orig.add(8, 4, -1), lant, 2);

        for (int x = -1; x <= 13; x++) {
            for (int z = -1; z <= 13; z++) {
                if (x == -1 || x == 13 || z == -1 || z == 13) {
                    w.setBlockState(orig.add(x, 23, z), chis, 2);
                    w.setBlockState(orig.add(x, 24, z), bars, 2);
                    if ((x == -1 || x == 13) && (z == -1 || z == 13)) {
                        w.setBlockState(orig.add(x, 25, z), chis, 2);
                        w.setBlockState(orig.add(x, 26, z), lant, 2);
                    }
                }
            }
        }

        for (int s = 0; s <= 6; s++) {
            for (int x = s; x <= 12 - s; x++) {
                for (int z = s; z <= 12 - s; z++) {
                    w.setBlockState(orig.add(x, 25 + s * 2, z), roof, 2);
                    w.setBlockState(orig.add(x, 26 + s * 2, z), trim, 2);
                }
            }
        }

        for (int sy = 39; sy <= 43; sy++) w.setBlockState(orig.add(6, sy, 6), bars, 2);
        for (int y = 1; y <= 22; y++) w.setBlockState(orig.add(6, y, 11), ladder, 2);
        w.setBlockState(orig.add(6, 7, 6), lant, 2);
        w.setBlockState(orig.add(6, 14, 6), lant, 2);
        w.setBlockState(orig.add(6, 21, 6), lant, 2);
        CampusBalconies.addWatchtowerBalconies(w, orig, chis, bars, lant);
    }
}
