package com.heidiseckman.ghoulscampus;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CandleBlock;
import net.minecraft.block.LightBlock;
import net.minecraft.block.StairsBlock;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class CampusRearAnnex {

    public static void build(ServerWorld w, BlockPos c) {
        BlockState air = Blocks.AIR.getDefaultState();
        BlockState invLight = Blocks.LIGHT.getDefaultState().with(LightBlock.LEVEL_15, 15);
        BlockState floor = Blocks.POLISHED_BLACKSTONE.getDefaultState();
        BlockState purpT = Blocks.PURPLE_TERRACOTTA.getDefaultState();
        BlockState brick = Blocks.DEEPSLATE_BRICKS.getDefaultState();
        BlockState chis = Blocks.CHISELED_DEEPSLATE.getDefaultState();
        BlockState mag = Blocks.MAGENTA_STAINED_GLASS.getDefaultState();
        BlockState purp = Blocks.PURPLE_STAINED_GLASS.getDefaultState();
        BlockState ame = Blocks.AMETHYST_BLOCK.getDefaultState();
        BlockState glow = Blocks.SEA_LANTERN.getDefaultState();
        BlockState lant = Blocks.LANTERN.getDefaultState();
        BlockState soulLant = Blocks.SOUL_LANTERN.getDefaultState();
        BlockState candle = Blocks.PURPLE_CANDLE.getDefaultState().with(CandleBlock.LIT, true);
        BlockState stDownN = Blocks.POLISHED_BLACKSTONE_STAIRS.getDefaultState().with(StairsBlock.FACING, Direction.SOUTH);
        BlockState bottomSlab = Blocks.POLISHED_BLACKSTONE_SLAB.getDefaultState();

        // 1. Arched Entrance Doorway in Back Wall of Main Hall (z = 0, x = 22..27, y = 1..5)
        for (int x = 21; x <= 28; x++) {
            for (int y = 1; y <= 6; y++) {
                boolean frame = (x == 21 || x == 28 || y == 6 || (y == 5 && (x == 22 || x == 27)));
                w.setBlockState(c.add(x, y, 0), frame ? chis : air, 2);
            }
        }
        w.setBlockState(c.add(21, 5, 1), lant, 2);
        w.setBlockState(c.add(28, 5, 1), lant, 2);

        // 2. Fully Enclosed & Brightly Lit Gothic Stairwell Descending Underground (z = -1..-8, y = 0..-7, x = 21..28)
        for (int s = 0; s < 8; s++) {
            int sz = -1 - s;
            int sy = -s;
            for (int x = 21; x <= 28; x++) {
                for (int y = sy; y <= 4; y++) w.setBlockState(c.add(x, y, sz), air, 2);
                w.setBlockState(c.add(x, sy - 1, sz), brick, 2);
                w.setBlockState(c.add(x, 5, sz), (x == 24 || x == 25) ? glow : brick, 2);
            }
            for (int x = 22; x <= 27; x++) {
                w.setBlockState(c.add(x, sy, sz), stDownN, 2);
            }
            for (int wy = sy; wy <= 5; wy++) {
                w.setBlockState(c.add(21, wy, sz), (s % 3 == 0) ? chis : brick, 2);
                w.setBlockState(c.add(28, wy, sz), (s % 3 == 0) ? chis : brick, 2);
            }
            if (s % 2 == 0) {
                w.setBlockState(c.add(22, sy + 2, sz), lant, 2);
                w.setBlockState(c.add(27, sy + 2, sz), lant, 2);
            }
            // Level-15 light down the entire stairwell
            w.setBlockState(c.add(24, sy + 2, sz), invLight, 3);
            w.setBlockState(c.add(25, sy + 2, sz), invLight, 3);
        }

        // 3. Underground Vaulted Creepateria & Catacombs Hall (x: 12..37, z: -34..-8, y: -8..-1)
        for (int x = 12; x <= 37; x++) {
            for (int z = -34; z <= -8; z++) {
                int ceilY = (x >= 18 && x <= 31) ? 0 : -1;
                w.setBlockState(c.add(x, -8, z), (x == 13 || x == 36 || z == -33 || z == -9) ? chis : ((x + z) % 6 == 0 ? purpT : floor), 2);
                if (!(z == -8 && x >= 22 && x <= 27)) {
                    w.setBlockState(c.add(x, ceilY, z), (x % 5 == 0 || z % 5 == 0) ? chis : brick, 2);
                }

                for (int y = -7; y < ceilY; y++) {
                    boolean isSouthStairOpening = (z == -8 && x >= 22 && x <= 27);
                    boolean isWall = (x == 12 || x == 37 || z == -34 || (z == -8 && !isSouthStairOpening));
                    if (isWall) {
                        boolean pil = (x % 5 == 0) || (Math.abs(z) % 5 == 0);
                        boolean lightPanel = !pil && (y >= -5 && y <= -3) && ((x == 12 || x == 37) && Math.abs(z) % 5 >= 2 && Math.abs(z) % 5 <= 3 || (z == -34 && (x - 12) % 5 >= 2 && (x - 12) % 5 <= 3));
                        w.setBlockState(c.add(x, y, z), lightPanel ? ((x + y + z) % 2 == 0 ? mag : purp) : (pil ? chis : brick), 2);
                    } else {
                        w.setBlockState(c.add(x, y, z), air, 2);
                    }
                }
            }
        }

        // 4. Bottom Step at z = -8 (y = -7) & Half-Slab Step in Front at z = -9 (y = -7) with full open headroom
        for (int x = 22; x <= 27; x++) {
            for (int y = -7; y <= -3; y++) w.setBlockState(c.add(x, y, -8), air, 2);
            for (int y = -2; y <= 5; y++) w.setBlockState(c.add(x, y, -8), (y == -2) ? chis : brick, 2);
            w.setBlockState(c.add(x, -7, -8), stDownN, 2);
            w.setBlockState(c.add(x, -7, -9), bottomSlab, 2);
            w.setBlockState(c.add(x, -6, -9), air, 2);
            w.setBlockState(c.add(x, -5, -9), air, 2);
        }

        // 5. Full Bright Lighting Throughout the Entire Underground Hall & Stairwell
        for (int z = -34; z <= -8; z++) {
            for (int y = -8; y <= 0; y++) {
                boolean isPanel = (y >= -5 && y <= -3) && (Math.abs(z) % 5 >= 2 && Math.abs(z) % 5 <= 3);
                w.setBlockState(c.add(11, y, z), isPanel ? glow : brick, 2);
                w.setBlockState(c.add(38, y, z), isPanel ? glow : brick, 2);
            }
        }
        for (int x = 11; x <= 38; x++) {
            for (int y = -8; y <= 0; y++) {
                boolean isPanel = (y >= -5 && y <= -3) && ((x - 12) % 5 >= 2 && (x - 12) % 5 <= 3);
                w.setBlockState(c.add(x, y, -35), isPanel ? glow : brick, 2);
            }
        }
        for (int z = -33; z <= -9; z += 3) {
            w.setBlockState(c.add(24, 0, z), glow, 3);
            w.setBlockState(c.add(25, 0, z), glow, 3);
            w.setBlockState(c.add(24, -1, z), lant, 3);
            w.setBlockState(c.add(16, -1, z), glow, 3);
            w.setBlockState(c.add(33, -1, z), glow, 3);
            // Bright level-15 light grid at both ceiling height (y=-2) and floor/table height (y=-5)
            for (int lx : new int[]{14, 19, 24, 29, 35}) {
                if (w.getBlockState(c.add(lx, -2, z)).isAir()) w.setBlockState(c.add(lx, -2, z), invLight, 3);
                if (w.getBlockState(c.add(lx, -5, z)).isAir()) w.setBlockState(c.add(lx, -5, z), invLight, 3);
            }
        }

        // 6. Gothic Banquet Tables, Benches, Amethyst Pillars & Creepateria Counter
        BlockState benchW = Blocks.DARK_OAK_STAIRS.getDefaultState().with(StairsBlock.FACING, Direction.EAST);
        BlockState benchE = Blocks.DARK_OAK_STAIRS.getDefaultState().with(StairsBlock.FACING, Direction.WEST);
        BlockState tableTop = Blocks.POLISHED_BLACKSTONE_SLAB.getDefaultState();
        BlockState carpetM = Blocks.MAGENTA_CARPET.getDefaultState();
        BlockState carpetP = Blocks.PURPLE_CARPET.getDefaultState();

        for (int tx : new int[]{17, 31}) {
            for (int z = -26; z <= -11; z++) {
                w.setBlockState(c.add(tx, -7, z), brick, 2);
                w.setBlockState(c.add(tx + 1, -7, z), brick, 2);
                w.setBlockState(c.add(tx, -6, z), (z % 2 == 0) ? carpetM : carpetP, 2);
                w.setBlockState(c.add(tx + 1, -6, z), (z % 2 == 0) ? carpetP : carpetM, 2);
                if (Math.abs(z) % 4 == 0) w.setBlockState(c.add(tx, -6, z), candle, 2);
                if (Math.abs(z) % 2 == 0) {
                    w.setBlockState(c.add(tx - 1, -7, z), benchW, 2);
                    w.setBlockState(c.add(tx + 2, -7, z), benchE, 2);
                }
            }
        }

        for (int[] corner : new int[][]{{13, -33}, {36, -33}, {13, -9}, {36, -9}}) {
            w.setBlockState(c.add(corner[0], -7, corner[1]), ame, 2);
            w.setBlockState(c.add(corner[0], -6, corner[1]), ame, 2);
            w.setBlockState(c.add(corner[0], -5, corner[1]), lant, 2);
        }

        for (int x = 18; x <= 31; x++) {
            w.setBlockState(c.add(x, -7, -31), chis, 2);
            w.setBlockState(c.add(x, -6, -31), tableTop, 2);
        }
        w.setBlockState(c.add(20, -6, -31), Blocks.CAKE.getDefaultState(), 2);
        w.setBlockState(c.add(24, -6, -31), Blocks.BREWING_STAND.getDefaultState(), 2);
        w.setBlockState(c.add(28, -6, -31), Blocks.CAKE.getDefaultState(), 2);
    }
}
