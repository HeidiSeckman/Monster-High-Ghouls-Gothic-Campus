package com.heidiseckman.ghoulscampus;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.StairsBlock;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class CampusGlassBuildings {

    public static void buildGlassDomeShelter(ServerWorld w, BlockPos orig, BlockState brick, BlockState chis, BlockState floor, BlockState bars, BlockState lant, BlockState hedge, BlockState rose) {
        BlockState mag = Blocks.MAGENTA_STAINED_GLASS.getDefaultState(), purp = Blocks.PURPLE_STAINED_GLASS.getDefaultState();
        BlockState ame = Blocks.AMETHYST_BLOCK.getDefaultState(), vine = Blocks.VINE.getDefaultState();
        BlockState seatN = Blocks.DARK_OAK_STAIRS.getDefaultState().with(StairsBlock.FACING, Direction.NORTH);
        BlockState seatS = Blocks.DARK_OAK_STAIRS.getDefaultState().with(StairsBlock.FACING, Direction.SOUTH);
        int size = 14;

        for (int x = -1; x <= size + 1; x++) {
            for (int z = -1; z <= size + 1; z++) {
                boolean outerRing = x == -1 || x == size + 1 || z == -1 || z == size + 1;
                boolean entryGap = (x >= 5 && x <= 9 && (z == -1 || z == size + 1)) || (z >= 5 && z <= 9 && (x == -1 || x == size + 1));
                if (outerRing) {
                    if (!entryGap) w.setBlockState(orig.add(x, 1, z), (x + z) % 2 == 0 ? hedge : rose, 2);
                } else {
                    w.setBlockState(orig.add(x, 0, z), (x == 0 || x == size || z == 0 || z == size) ? chis : floor, 2);
                    boolean isPillar = ((x == 0 || x == size) && (z == 0 || z == 4 || z == 10 || z == size)) || ((z == 0 || z == size) && (x == 4 || x == 10));
                    if (isPillar) {
                        for (int y = 1; y <= 6; y++) w.setBlockState(orig.add(x, y, z), chis, 2);
                    } else if (x == 0 || x == size || z == 0 || z == size) {
                        w.setBlockState(orig.add(x, 6, z), brick, 2);
                    }
                }
            }
        }

        double mid = size / 2.0;
        for (int x = 0; x <= size; x++) {
            for (int z = 0; z <= size; z++) {
                double nx = (x - mid) / mid, nz = (z - mid) / mid, r2 = nx * nx + nz * nz;
                if (r2 <= 1.05) {
                    int domeY = 7 + (int) Math.round(5.0 * Math.sqrt(Math.max(0.0, 1.0 - r2)));
                    boolean rib = x == 0 || x == size || z == 0 || z == size || x == 7 || z == 7;
                    w.setBlockState(orig.add(x, domeY, z), rib ? chis : ((x + z) % 2 == 0 ? mag : purp), 2);
                }
            }
        }

        w.setBlockState(orig.add(7, 13, 7), ame, 2);
        w.setBlockState(orig.add(7, 11, 7), bars, 2);
        w.setBlockState(orig.add(7, 10, 7), lant, 2);

        for (int bx = 5; bx <= 9; bx++) {
            w.setBlockState(orig.add(bx, 1, 2), seatN, 2);
            w.setBlockState(orig.add(bx, 1, 12), seatS, 2);
        }

        for (int vx : new int[]{1, 2, 12, 13}) {
            w.setBlockState(orig.add(vx, 5, 1), vine, 2);
            w.setBlockState(orig.add(vx, 4, 1), vine, 2);
            w.setBlockState(orig.add(vx, 5, 13), vine, 2);
            w.setBlockState(orig.add(vx, 4, 13), vine, 2);
        }
    }

    public static void buildGothicGazebo(ServerWorld w, BlockPos orig, BlockState brick, BlockState chis, BlockState floor, BlockState lant) {
        BlockState roof = Blocks.OXIDIZED_CUT_COPPER.getDefaultState(), ame = Blocks.AMETHYST_BLOCK.getDefaultState();
        for (int x = 0; x <= 10; x++) {
            for (int z = 0; z <= 10; z++) {
                w.setBlockState(orig.add(x, 0, z), (x == 0 || x == 10 || z == 0 || z == 10) ? chis : floor, 2);
                if ((x == 0 || x == 10) && (z == 0 || z == 10)) {
                    for (int y = 1; y <= 6; y++) w.setBlockState(orig.add(x, y, z), chis, 2);
                }
            }
        }
        for (int s = 0; s <= 5; s++) {
            for (int x = s; x <= 10 - s; x++) {
                for (int z = s; z <= 10 - s; z++) {
                    boolean edge = x == s || x == 10 - s || z == s || z == 10 - s;
                    w.setBlockState(orig.add(x, 7 + s, z), edge ? roof : brick, 2);
                }
            }
        }
        w.setBlockState(orig.add(5, 13, 5), ame, 2);
        w.setBlockState(orig.add(5, 6, 5), lant, 2);
    }

    public static void buildConservatory(ServerWorld w, BlockPos orig, BlockState brick, BlockState chis, BlockState floor, BlockState lant) {
        BlockState mag = Blocks.MAGENTA_STAINED_GLASS.getDefaultState(), purp = Blocks.PURPLE_STAINED_GLASS.getDefaultState(), roof = Blocks.OXIDIZED_CUT_COPPER.getDefaultState();
        for (int x = 0; x < 26; x++) {
            for (int z = 0; z < 8; z++) {
                w.setBlockState(orig.add(x, 0, z), floor, 2);
                for (int y = 1; y <= 6; y++) {
                    if (z == 7 || x == 0 || x == 25) {
                        boolean frame = x % 4 == 0 || y == 1 || y == 6;
                        boolean door = z == 7 && x >= 11 && x <= 14 && y <= 4;
                        w.setBlockState(orig.add(x, y, z), door ? Blocks.AIR.getDefaultState() : (frame ? chis : ((x + y) % 2 == 0 ? mag : purp)), 2);
                    }
                }
            }
            for (int s = 0; s < 4; s++) {
                w.setBlockState(orig.add(x, 7 + s, s), roof, 2);
                w.setBlockState(orig.add(x, 7 + s, 7 - s), roof, 2);
            }
            if (x % 6 == 3) w.setBlockState(orig.add(x, 6, 4), lant, 2);
        }
    }
}
