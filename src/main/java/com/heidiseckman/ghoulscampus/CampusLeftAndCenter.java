package com.heidiseckman.ghoulscampus;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.StairsBlock;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class CampusLeftAndCenter {
    public static void buildAll(ServerWorld w, BlockPos c) {
        BlockState air = Blocks.AIR.getDefaultState(), floor = Blocks.POLISHED_BLACKSTONE.getDefaultState();
        BlockState brick = Blocks.DEEPSLATE_BRICKS.getDefaultState(), crBrick = Blocks.CRACKED_DEEPSLATE_BRICKS.getDefaultState();
        BlockState chis = Blocks.CHISELED_DEEPSLATE.getDefaultState(), roof = Blocks.OXIDIZED_CUT_COPPER.getDefaultState();
        BlockState trim = Blocks.WARPED_PLANKS.getDefaultState(), mag = Blocks.MAGENTA_STAINED_GLASS.getDefaultState();
        BlockState purp = Blocks.PURPLE_STAINED_GLASS.getDefaultState(), pinkT = Blocks.PINK_TERRACOTTA.getDefaultState();
        BlockState bars = Blocks.IRON_BARS.getDefaultState(), lant = Blocks.SOUL_LANTERN.getDefaultState();
        BlockState cry = Blocks.CRYING_OBSIDIAN.getDefaultState(), ame = Blocks.AMETHYST_BLOCK.getDefaultState();
        BlockState pane = Blocks.YELLOW_STAINED_GLASS_PANE.getDefaultState();

        for (int x = 0; x < 50; x++) {
            for (int z = 0; z < 34; z++) {
                w.setBlockState(c.add(x, 8, z), floor, 2);
                w.setBlockState(c.add(x, 16, z), floor, 2);
                w.setBlockState(c.add(x, 24, z), floor, 2);
                for (int y = 1; y < 24; y++) {
                    if (x == 0 || x == 49 || z == 0 || z == 33) {
                        boolean pil = (x % 6 == 0) || (z % 6 == 0);
                        boolean win = (z == 0 || z == 33) && (x % 6 >= 2 && x % 6 <= 4) && ((y >= 2 && y <= 6) || (y >= 10 && y <= 14) || (y >= 18 && y <= 22));
                        w.setBlockState(c.add(x, y, z), win ? ((x + y) % 2 == 0 ? mag : purp) : (pil ? chis : (y == 7 || y == 15 ? pinkT : ((x + y) % 4 == 0 ? crBrick : brick))), 2);
                    }
                }
            }
            // Pitched Main Roof + Finished Left & Right Triangular Gable Walls (x=0 and x=49)
            for (int s = 0; s < 17; s++) {
                int roofY = 25 + (s * 24) / 16;
                w.setBlockState(c.add(x, roofY, s), roof, 2);
                w.setBlockState(c.add(x, roofY + 1, s), trim, 2);
                w.setBlockState(c.add(x, roofY, 33 - s), roof, 2);
                w.setBlockState(c.add(x, roofY + 1, 33 - s), trim, 2);
                if (x == 0 || x == 49) {
                    for (int y = 25; y < roofY; y++) {
                        boolean rose = (Math.hypot(s - 16.5, y - 34) <= 3.5);
                        w.setBlockState(c.add(x, y, s), rose ? mag : brick, 2);
                        w.setBlockState(c.add(x, y, 33 - s), rose ? purp : brick, 2);
                    }
                }
            }
            w.setBlockState(c.add(x, 50, 16), trim, 2);
            w.setBlockState(c.add(x, 50, 17), trim, 2);
            if (x % 2 == 0) {
                w.setBlockState(c.add(x, 51, 16), bars, 2);
                w.setBlockState(c.add(x, 51, 17), bars, 2);
            }
        }
        for (int dx : new int[]{6, 12, 34, 40}) buildDormer(w, c.add(dx, 25, 32), brick, trim, mag);

        // Main Front Entrance Portico + Open Double Doors (Open Door #1 of 3)
        for (int x = 18; x <= 31; x++) {
            for (int y = 1; y <= 12; y++) {
                w.setBlockState(c.add(x, y, 35), (x == 18 || x == 31 || y >= 10) ? chis : air, 2);
                w.setBlockState(c.add(x, y, 34), (x == 18 || x == 19 || x == 30 || x == 31 || y >= 9) ? brick : air, 2);
            }
        }
        for (int s = 0; s < 7; s++)
            for (int x = 18 + s; x <= 31 - s; x++) {
                w.setBlockState(c.add(x, 13 + s * 2, 35), roof, 2);
                w.setBlockState(c.add(x, 14 + s * 2, 35), trim, 2);
            }
        for (int y = 1; y <= 7; y++) {
            for (int x = 22; x <= 27; x++) w.setBlockState(c.add(x, y, 33), air, 2);
            w.setBlockState(c.add(22, y, 32), (y == 4 || y == 7) ? Blocks.DARK_OAK_PLANKS.getDefaultState() : pane, 2);
            w.setBlockState(c.add(27, y, 32), (y == 4 || y == 7) ? Blocks.DARK_OAK_PLANKS.getDefaultState() : pane, 2);
        }
        BlockState stN = Blocks.POLISHED_BLACKSTONE_STAIRS.getDefaultState().with(StairsBlock.FACING, Direction.NORTH);
        
        for (int x = 20; x <= 29; x++) {
            for (int z = 33; z <= 35; z++) w.setBlockState(c.add(x, 1, z), floor, 2);
            w.setBlockState(c.add(x, 1, 36), stN, 2);
            w.setBlockState(c.add(x, 0, 37), stN, 2);
        }
        for (int x = 22; x <= 27; x++) w.setBlockState(c.add(x, 1, 32), Blocks.POLISHED_BLACKSTONE_SLAB.getDefaultState(), 2);
        w.setBlockState(c.add(18, 6, 36), lant, 2); w.setBlockState(c.add(31, 6, 36), lant, 2);
        for (int y = 24; y <= 48; y++)
            for (int x = 18; x <= 31; x++)
                for (int z = 12; z <= 26; z++)
                    if (x == 18 || x == 31 || z == 12 || z == 26) {
                        boolean corner = (x == 18 || x == 31) && (z == 12 || z == 26);
                        boolean lancet = (z == 26) && (x == 21 || x == 24 || x == 25 || x == 28) && (y >= 26 && y <= 33);
                        w.setBlockState(c.add(x, y, z), lancet ? mag : (corner ? chis : brick), 2);
                    } else if (y == 34 || y == 48) w.setBlockState(c.add(x, y, z), floor, 2);
        for (int x = 21; x <= 28; x++)
            for (int y = 37; y <= 44; y++) {
                double d = Math.hypot(x - 24.5, y - 40.5);
                if (d <= 3.8) w.setBlockState(c.add(x, y, 26), d > 2.8 ? chis : (x == 24 || y == 40 ? cry : ame), 2);
            }
        for (int s = 0; s < 7; s++) {
            w.setBlockState(c.add(17 - s, 25 + s, 19), floor, 2); w.setBlockState(c.add(17 - s, 26 + s, 19), brick, 2);
            w.setBlockState(c.add(32 + s, 25 + s, 19), floor, 2); w.setBlockState(c.add(32 + s, 26 + s, 19), brick, 2);
        }
        for (int s = 0; s < 7; s++)
            for (int x = 18 + s; x <= 31 - s; x++)
                for (int z = 12 + s; z <= 26 - s; z++) {
                    w.setBlockState(c.add(x, 49 + s * 2, z), roof, 2);
                    w.setBlockState(c.add(x, 50 + s * 2, z), trim, 2);
                }
        for (int sy = 63; sy <= 69; sy++) w.setBlockState(c.add(24, sy, 19), bars, 2);

        buildSpireTower(w, c.add(11, 24, 15), 7, 28, brick, chis, roof, trim, mag, false);
        buildSpireTower(w, c.add(31, 32, 16), 5, 22, chis, brick, roof, trim, purp, false);

        CampusLeftWing.build(w, c, brick, chis, floor, roof, trim, pinkT, mag, purp);
        CampusBalconies.addSchoolFrontBalconies(w, c);
    }
    public static void buildDormer(ServerWorld w, BlockPos orig, BlockState brick, BlockState trim, BlockState glass) {
        for (int s = 0; s < 3; s++)
            for (int dx = s; dx <= 4 - s; dx++) {
                w.setBlockState(orig.add(dx, s * 2, 0), brick, 2);
                w.setBlockState(orig.add(dx, s * 2 + 1, 0), trim, 2);
            }
        w.setBlockState(orig.add(2, 1, 0), glass, 2); w.setBlockState(orig.add(2, 2, 0), glass, 2);
    }

    public static void buildSpireTower(ServerWorld w, BlockPos orig, int size, int height, BlockState brick, BlockState chis, BlockState roof, BlockState trim, BlockState glass) {
        buildSpireTower(w, orig, size, height, brick, chis, roof, trim, glass, false);
    }

    public static void buildSpireTower(ServerWorld w, BlockPos orig, int size, int height, BlockState brick, BlockState chis, BlockState roof, BlockState trim, BlockState glass, boolean walkable) {
        BlockState air = Blocks.AIR.getDefaultState(), floor = Blocks.POLISHED_BLACKSTONE.getDefaultState();
        BlockState ladder = Blocks.LADDER.getDefaultState(), lant = Blocks.SOUL_LANTERN.getDefaultState();
        BlockState edgeGlow = Blocks.SEA_LANTERN.getDefaultState();
        for (int y = 1; y <= height; y++)
            for (int x = 0; x < size; x++)
                for (int z = 0; z < size; z++)
                    if (x == 0 || x == size - 1 || z == 0 || z == size - 1) {
                        boolean corner = (x == 0 || x == size - 1) && (z == 0 || z == size - 1);
                        boolean litEdge = corner && walkable && (y % 4 == 2);
                        boolean win = !corner && (x == size / 2 || z == size / 2) && (y % 7 >= 2 && y % 7 <= 5);
                        w.setBlockState(orig.add(x, y, z), win ? glass : (litEdge ? edgeGlow : (corner ? chis : brick)), 3);
                    } else if (walkable && y % 8 == 0 && y < height - 2) {
                        w.setBlockState(orig.add(x, y, z), floor, 2);
                    }
        // Bright corner lights inside EVERY tower & roof spire (never overwritten by center ladder!)
        for (int ly = 3; ly <= height + 2; ly += 4) {
            w.setBlockState(orig.add(1, ly, size - 2), edgeGlow, 3);
            w.setBlockState(orig.add(size - 2, ly, size - 2), edgeGlow, 3);
        }
        if (walkable) {
            int dStart = (size / 2) - 1;
            int dEnd = (size % 2 == 0) ? (size / 2) : (size / 2) + 1;
            for (int dx = dStart; dx <= dEnd; dx++) {
                for (int dy = 1; dy <= 4; dy++) {
                    w.setBlockState(orig.add(dx, dy, size - 1), air, 2);
                    w.setBlockState(orig.add(dx, dy, size - 2), air, 2);
                }
                w.setBlockState(orig.add(dx, 5, size - 1), chis, 2);
            }
            for (int dy = 1; dy <= 5; dy++) {
                w.setBlockState(orig.add(dStart - 1, dy, size - 1), chis, 2);
                w.setBlockState(orig.add(dEnd + 1, dy, size - 1), chis, 2);
            }
            w.setBlockState(orig.add(dStart - 1, 4, size), lant, 2);
            w.setBlockState(orig.add(dEnd + 1, 4, size), lant, 2);
            for (int y = 1; y <= height - 1; y++) {
                w.setBlockState(orig.add(size / 2, y, 1), ladder, 2);
                if (y % 8 == 0 && y < height - 2) w.setBlockState(orig.add(size / 2, y - 1, size / 2), lant, 2);
            }
        }
        // Light up EVERY spire tower & roof spire inside so none are dark!
        BlockState tLant = Blocks.LANTERN.getDefaultState();
        BlockState tGlow = Blocks.SEA_LANTERN.getDefaultState();
        for (int ly = 4; ly <= height + 2; ly += 5) {
            w.setBlockState(orig.add(size / 2, ly, size / 2), (ly % 10 == 4) ? tGlow : tLant, 3);
        }
        for (int s = 0; s <= size / 2; s++)
            for (int x = s; x < size - s; x++)
                for (int z = s; z < size - s; z++) {
                    w.setBlockState(orig.add(x, height + 1 + s * 2, z), roof, 2);
                    w.setBlockState(orig.add(x, height + 2 + s * 2, z), trim, 2);
                }
        for (int sy = 1; sy <= 4; sy++) w.setBlockState(orig.add(size / 2, height + size + sy, size / 2), Blocks.IRON_BARS.getDefaultState(), 2);
    }

    public static void buildFlag(ServerWorld w, BlockPos base, BlockState c1, BlockState c2) {
        for (int y = 0; y < 8; y++) w.setBlockState(base.up(y), Blocks.IRON_BARS.getDefaultState(), 2);
        for (int dx = 1; dx <= 6; dx++) {
            w.setBlockState(base.add(dx, 6, 0), dx <= 3 ? c1 : c2, 2);
            w.setBlockState(base.add(dx, 7, 0), dx <= 3 ? c1 : c2, 2);
        }
    }
}
