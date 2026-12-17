package com.heidiseckman.ghoulscampus;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CandleBlock;
import net.minecraft.block.SlabBlock;
import net.minecraft.block.StairsBlock;
import net.minecraft.block.enums.SlabType;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class CampusRightAndInteriors {
    public static void buildAll(ServerWorld w, BlockPos c) {
        BlockState air = Blocks.AIR.getDefaultState(), floor = Blocks.POLISHED_BLACKSTONE.getDefaultState();
        BlockState brick = Blocks.DEEPSLATE_BRICKS.getDefaultState(), chis = Blocks.CHISELED_DEEPSLATE.getDefaultState();
        BlockState roof = Blocks.OXIDIZED_CUT_COPPER.getDefaultState(), trim = Blocks.WARPED_PLANKS.getDefaultState();
        BlockState mag = Blocks.MAGENTA_STAINED_GLASS.getDefaultState(), purp = Blocks.PURPLE_STAINED_GLASS.getDefaultState();
        BlockState cyan = Blocks.CYAN_STAINED_GLASS.getDefaultState(), pinkG = Blocks.PINK_STAINED_GLASS.getDefaultState();
        BlockState purpT = Blocks.PURPLE_TERRACOTTA.getDefaultState(), bars = Blocks.IRON_BARS.getDefaultState();
        BlockState lant = Blocks.SOUL_LANTERN.getDefaultState(), glow = Blocks.SEA_LANTERN.getDefaultState();

        // 1. Tall Right Gothic Building Wing (x: 50..124, z: 0..18) + Closed East Gable
        for (int x = 50; x <= 124; x++) {
            for (int z = 0; z < 18; z++) {
                w.setBlockState(c.add(x, 8, z), floor, 2);
                w.setBlockState(c.add(x, 16, z), floor, 2);
                w.setBlockState(c.add(x, 22, z), floor, 2);
                for (int y = 1; y <= 22; y++) {
                    if (x == 124 || z == 0 || z == 17) {
                        boolean pil = (x % 6 == 0);
                        boolean win = (z == 0 || z == 17) && (x % 6 >= 2 && x % 6 <= 4) && ((y >= 3 && y <= 6) || (y >= 10 && y <= 14) || (y >= 18 && y <= 21));
                        w.setBlockState(c.add(x, y, z), win ? cyan : (pil ? chis : (y == 7 || y == 15 ? purpT : brick)), 2);
                    }
                }
            }
            for (int s = 0; s < 9; s++) {
                for (int dy = 0; dy < 2; dy++) {
                    w.setBlockState(c.add(x, 23 + s * 2 + dy, s), roof, 2);
                    w.setBlockState(c.add(x, 23 + s * 2 + dy, 17 - s), roof, 2);
                }
                if (x == 124) {
                    for (int y = 23; y < 23 + s * 2; y++) {
                        w.setBlockState(c.add(x, y, s), brick, 2);
                        w.setBlockState(c.add(x, y, 17 - s), brick, 2);
                    }
                }
            }
        }
        for (int dx : new int[]{58, 72, 88, 104, 116}) CampusLeftAndCenter.buildDormer(w, c.add(dx, 23, 16), brick, trim, cyan);
        CampusLeftAndCenter.buildFlag(w, c.add(70, 41, 9), Blocks.CYAN_WOOL.getDefaultState(), Blocks.PURPLE_WOOL.getDefaultState());
        // 2. Bell Tower (x: 82..90, z: 16..24)
        for (int y = 1; y <= 38; y++) {
            for (int x = 82; x <= 90; x++) {
                for (int z = 16; z <= 24; z++) {
                    if (x == 82 || x == 90 || z == 16 || z == 24) {
                        boolean corner = (x == 82 || x == 90) && (z == 16 || z == 24);
                        boolean belfry = (y >= 29 && y <= 36) && !corner;
                        w.setBlockState(c.add(x, y, z), belfry ? air : (corner ? chis : brick), 2);
                    } else if (y == 28 || y == 38) w.setBlockState(c.add(x, y, z), floor, 2);
                }
            }
        }
        w.setBlockState(c.add(86, 37, 20), bars, 2);
        w.setBlockState(c.add(86, 36, 20), Blocks.BELL.getDefaultState(), 2);
        for (int s = 0; s <= 4; s++) {
            for (int x = 82 + s; x <= 90 - s; x++) {
                for (int z = 16 + s; z <= 24 - s; z++) {
                    w.setBlockState(c.add(x, 39 + s * 2, z), roof, 2);
                    w.setBlockState(c.add(x, 40 + s * 2, z), trim, 2);
                }
            }
        }
        for (int sy = 49; sy <= 53; sy++) w.setBlockState(c.add(86, sy, 20), bars, 2);

        // 3. Four Colored Glass Dome Buildings (Only Open Door #3 at x=50, z=43..46; outer walls sealed, inner arches open)
        BlockState[] domeGlass = new BlockState[]{purp, mag, cyan, pinkG};
        int[][] domeCoords = new int[][]{{50, 18}, {88, 18}, {50, 36}, {88, 36}};
        for (int i = 0; i < 4; i++) {
            int dx0 = domeCoords[i][0], dz0 = domeCoords[i][1];
            int W = 34, D = 18, wallH = 12;
            BlockState gMain = domeGlass[i], gAlt = domeGlass[(i + 1) % 4];
            for (int x = dx0; x < dx0 + W; x++) {
                for (int z = dz0; z < dz0 + D; z++) {
                    for (int y = 1; y <= wallH; y++) {
                        if (x == dx0 || x == dx0 + W - 1 || z == dz0 || z == dz0 + D - 1) {
                            boolean rib = (x % 5 == 0) || (z % 5 == 0) || y == 1 || y == wallH;
                            w.setBlockState(c.add(x, y, z), rib ? chis : ((x + y + z) % 2 == 0 ? gMain : gAlt), 2);
                        }
                    }
                    double nx = (x - (dx0 + W / 2.0)) / (W / 2.0);
                    double nz = (z - (dz0 + D / 2.0)) / (D / 2.0);
                    double r2 = nx * nx + nz * nz;
                    if (r2 <= 1.05) {
                        int domeY = wallH + (int) Math.round(9.0 * Math.sqrt(Math.max(0.0, 1.0 - r2)));
                        boolean rib = (x % 5 == 0) || (z % 5 == 0);
                        w.setBlockState(c.add(x, domeY, z), rib ? chis : ((x + z) % 2 == 0 ? gMain : gAlt), 2);
                    }
                }
            }
            w.setBlockState(c.add(dx0 + W / 2, wallH + 4, dz0 + D / 2), glow, 2);
            w.setBlockState(c.add(dx0 + W / 2, wallH + 3, dz0 + D / 2), lant, 2);
            if (i == 0 || i == 2) for (int ez = dz0 + 7; ez <= dz0 + 10; ez++) for (int y = 1; y <= 5; y++) w.setBlockState(c.add(dx0 + W - 1, y, ez), air, 2);
            if (i == 1 || i == 3) for (int ez = dz0 + 7; ez <= dz0 + 10; ez++) for (int y = 1; y <= 5; y++) w.setBlockState(c.add(dx0, y, ez), air, 2);
            if (i == 0 || i == 1) for (int ex = dx0 + 15; ex <= dx0 + 18; ex++) for (int y = 1; y <= 5; y++) w.setBlockState(c.add(ex, y, dz0 + D - 1), air, 2);
            if (i == 2 || i == 3) for (int ex = dx0 + 15; ex <= dx0 + 18; ex++) for (int y = 1; y <= 5; y++) w.setBlockState(c.add(ex, y, dz0), air, 2);
        }
        for (int ez = 42; ez <= 47; ez++) {
            w.setBlockState(c.add(50, 0, ez), floor, 2);
            w.setBlockState(c.add(49, 0, ez), floor, 2);
            for (int y = 1; y <= 5; y++) {
                boolean frame = (ez == 42 || ez == 47 || y == 5);
                w.setBlockState(c.add(50, y, ez), frame ? chis : air, 2);
            }
        }
        w.setBlockState(c.add(49, 4, 42), lant, 2); w.setBlockState(c.add(49, 4, 47), lant, 2);

        CampusLeftWing.buildWalkwayZ(w, c.add(118, 0, 54), 52, brick, chis, floor, roof);
        CampusLeftWing.buildWalkwayX(w, c.add(40, 0, 102), 84, brick, chis, floor, roof);
        CampusLeftAndCenter.buildSpireTower(w, c.add(116, 0, 100), 9, 30, brick, chis, roof, trim, cyan, false);
        CampusLeftAndCenter.buildSpireTower(w, c.add(41, 0, 42), 9, 30, brick, chis, roof, trim, purp, true);
        // 5. Arched Interior Entryways Connecting Wings
        for (int x : new int[]{-54, 0, 49, 88}) {
            for (int z = 6; z <= 11; z++) {
                for (int y : new int[]{1, 2, 3, 4, 5, 9, 10, 11, 12, 13, 17, 18, 19, 20}) {
                    if (y % 8 != 5 || (z >= 7 && z <= 10)) w.setBlockState(c.add(x, y, z), air, 2);
                }
            }
        }
        for (int z = 14; z <= 74; z += 14) {
            for (int x = -75; x <= -55; x++) {
                for (int y = 1; y <= 21; y++) {
                    if (y % 8 != 0) {
                        boolean arch = (x >= -67 && x <= -63) && ((y % 8 >= 1 && y % 8 <= 4) || (y % 8 == 5 && x >= -66 && x <= -64));
                        w.setBlockState(c.add(x, y, z), arch ? air : brick, 2);
                    }
                }
            }
        }

        // 6. GRANDER Split Staircase with Ornate Gothic Banisters & Lantern Newel Posts
        for (int z = 22; z < 33; z++) {
            for (int x = 21; x <= 28; x++) {
                boolean edge = (x == 21 || x == 28);
                w.setBlockState(c.add(x, 1, z), edge ? Blocks.PURPLE_CARPET.getDefaultState() : Blocks.MAGENTA_CARPET.getDefaultState(), 2);
            }
        }
        for (int x = 22; x <= 27; x++) w.setBlockState(c.add(x, 1, 32), Blocks.POLISHED_BLACKSTONE_SLAB.getDefaultState(), 2);
        BlockState stN = Blocks.POLISHED_BLACKSTONE_STAIRS.getDefaultState().with(StairsBlock.FACING, Direction.NORTH);
        BlockState stW = Blocks.POLISHED_BLACKSTONE_STAIRS.getDefaultState().with(StairsBlock.FACING, Direction.WEST);
        BlockState stE = Blocks.POLISHED_BLACKSTONE_STAIRS.getDefaultState().with(StairsBlock.FACING, Direction.EAST);

        for (int s = 0; s < 4; s++) {
            int sz = 21 - s, sy = 1 + s;
            for (int x = 22; x <= 27; x++) {
                for (int fy = 1; fy < sy; fy++) w.setBlockState(c.add(x, fy, sz), brick, 2);
                w.setBlockState(c.add(x, sy, sz), stN, 2);
            }
            for (int fy = 1; fy <= sy; fy++) {
                w.setBlockState(c.add(21, fy, sz), chis, 2);
                w.setBlockState(c.add(28, fy, sz), chis, 2);
            }
            w.setBlockState(c.add(21, sy + 1, sz), bars, 2); w.setBlockState(c.add(28, sy + 1, sz), bars, 2);
            w.setBlockState(c.add(21, sy + 2, sz), trim, 2); w.setBlockState(c.add(28, sy + 2, sz), trim, 2);
        }
        w.setBlockState(c.add(21, 2, 22), chis, 2); w.setBlockState(c.add(21, 3, 22), lant, 2);
        w.setBlockState(c.add(28, 2, 22), chis, 2); w.setBlockState(c.add(28, 3, 22), lant, 2);

        for (int x = 21; x <= 28; x++) {
            for (int z = 15; z <= 17; z++)
                for (int fy = 1; fy <= 4; fy++) w.setBlockState(c.add(x, fy, z), (fy == 4) ? floor : brick, 2);
            w.setBlockState(c.add(x, 5, 14), chis, 2);
            w.setBlockState(c.add(x, 6, 14), bars, 2);
            w.setBlockState(c.add(x, 7, 14), trim, 2);
        }
        w.setBlockState(c.add(24, 8, 14), lant, 2); w.setBlockState(c.add(25, 8, 14), lant, 2);

        for (int s = 0; s < 4; s++) {
            int sy = 5 + s, wx = 20 - s, ex = 29 + s;
            for (int z = 15; z <= 17; z++) {
                for (int fy = 1; fy < sy; fy++) {
                    w.setBlockState(c.add(wx, fy, z), brick, 2);
                    w.setBlockState(c.add(ex, fy, z), brick, 2);
                }
                w.setBlockState(c.add(wx, sy, z), stW, 2);
                w.setBlockState(c.add(ex, sy, z), stE, 2);
            }
            for (int bz : new int[]{14, 18}) {
                for (int fy = 1; fy <= sy; fy++) {
                    w.setBlockState(c.add(wx, fy, bz), chis, 2);
                    w.setBlockState(c.add(ex, fy, bz), chis, 2);
                }
                w.setBlockState(c.add(wx, sy + 1, bz), bars, 2); w.setBlockState(c.add(wx, sy + 2, bz), trim, 2);
                w.setBlockState(c.add(ex, sy + 1, bz), bars, 2); w.setBlockState(c.add(ex, sy + 2, bz), trim, 2);
            }
        }

        for (int x = 16; x <= 33; x++) {
            for (int z = 13; z <= 23; z++) {
                w.setBlockState(c.add(x, 8, z), air, 2);
                if (x == 16 || x == 33 || z == 13 || z == 23) {
                    boolean isUpperStepExit = (z >= 15 && z <= 17 && (x == 16 || x == 33));
                    if (!isUpperStepExit) {
                        w.setBlockState(c.add(x, 9, z), bars, 2);
                        w.setBlockState(c.add(x, 10, z), trim, 2);
                    }
                }
            }
        }
        for (int bx : new int[]{16, 33}) for (int bz : new int[]{13, 23}) {
            w.setBlockState(c.add(bx, 9, bz), chis, 2); w.setBlockState(c.add(bx, 10, bz), lant, 2);
        }

        for (int x = -74; x <= 122; x += 4)
            for (int z = 2; z <= 82; z += 4)
                for (int ceilY : new int[]{8, 16, 22, 24}) {
                    BlockState bs = w.getBlockState(c.add(x, ceilY, z));
                    if (bs.isOf(Blocks.POLISHED_BLACKSTONE) || bs.isOf(Blocks.CHISELED_DEEPSLATE)) {
                        w.setBlockState(c.add(x, ceilY, z), glow, 2);
                        if ((x + z) % 8 == 0 && w.getBlockState(c.add(x, ceilY - 1, z)).isAir())
                            w.setBlockState(c.add(x, ceilY - 1, z), lant, 2);
                    }
                }




        // TRUE 0.5-BLOCK HALF-STEP AT TOP OF 2ND-FLOOR STAIRS: 8.0 (stair) -> 8.5 (bottom slab at y=9) -> 9.0 (floor) = ZERO JUMP!
        BlockState botStepSlab = Blocks.POLISHED_BLACKSTONE_SLAB.getDefaultState().with(SlabBlock.TYPE, SlabType.BOTTOM);
        for (int z = 14; z <= 18; z++) {
            for (int x = 14; x <= 16; x++) {
                boolean isStep = (x == 16 && z >= 15 && z <= 17);
                w.setBlockState(c.add(x, 8, z), isStep ? botStepSlab : floor, 2);
                for (int y = 9; y <= 13; y++) w.setBlockState(c.add(x, y, z), air, 2);
            }
            for (int x = 33; x <= 35; x++) {
                boolean isStep = (x == 33 && z >= 15 && z <= 17);
                w.setBlockState(c.add(x, 8, z), isStep ? botStepSlab : floor, 2);
                for (int y = 9; y <= 13; y++) w.setBlockState(c.add(x, y, z), air, 2);
            }
        }
        for (int z = 15; z <= 17; z++) {
            for (int y = 9; y <= 13; y++) {
                w.setBlockState(c.add(17, y, z), air, 2);
                w.setBlockState(c.add(32, y, z), air, 2);
            }
        }

        BlockState halfSlab = Blocks.POLISHED_BLACKSTONE_SLAB.getDefaultState().with(SlabBlock.TYPE, SlabType.BOTTOM);
        // WIDE-OPEN 3RD-FLOOR STAIRCASE (x=8..13, z=11..5 -> 15.0 top stair -> 15.5 half-slab at z=4,y=16 -> 16.0 floor at z=3 = ZERO JUMP!)
        for (int s = 0; s < 7; s++) {
            int sz = 11 - s;
            int sy = 9 + s;
            for (int x = 8; x <= 13; x++) {
                for (int fy = 9; fy < sy; fy++) w.setBlockState(c.add(x, fy, sz), brick, 2);
                w.setBlockState(c.add(x, sy, sz), stN, 2);
                w.setBlockState(c.add(x, 16, sz), air, 2);
                for (int hy = 17; hy <= 21; hy++) w.setBlockState(c.add(x, hy, sz), air, 2);
            }
            for (int bx : new int[]{7, 14}) {
                for (int fy = 9; fy <= sy; fy++) w.setBlockState(c.add(bx, fy, sz), chis, 2);
                w.setBlockState(c.add(bx, sy + 1, sz), bars, 2);
                w.setBlockState(c.add(bx, sy + 2, sz), trim, 2);
            }
        }
        // Step z=4 is a 0.5-block half-slab (height 15.5) leading straight onto z=3..1 solid 3rd floor (height 16.0)
        for (int x = 7; x <= 14; x++) {
            if (x >= 8 && x <= 13) {
                w.setBlockState(c.add(x, 15, 4), brick, 2);
                w.setBlockState(c.add(x, 16, 4), halfSlab, 2);
            } else {
                for (int fy = 9; fy <= 16; fy++) w.setBlockState(c.add(x, fy, 4), chis, 2);
            }
            w.setBlockState(c.add(x, 16, 3), floor, 2);
            w.setBlockState(c.add(x, 16, 2), floor, 2);
            w.setBlockState(c.add(x, 16, 1), floor, 2);
            for (int hy = 17; hy <= 21; hy++) {
                w.setBlockState(c.add(x, hy, 4), air, 2);
                w.setBlockState(c.add(x, hy, 3), air, 2);
                w.setBlockState(c.add(x, hy, 2), air, 2);
                w.setBlockState(c.add(x, hy, 1), air, 2);
            }
        }
        // 3rd-floor side railings (z=4..12) + back return railing across z=12 (x=7..14)
        for (int z = 4; z <= 12; z++) {
            w.setBlockState(c.add(7, 17, z), bars, 2); w.setBlockState(c.add(7, 18, z), trim, 2);
            w.setBlockState(c.add(14, 17, z), bars, 2); w.setBlockState(c.add(14, 18, z), trim, 2);
        }
        for (int x = 7; x <= 14; x++) {
            w.setBlockState(c.add(x, 17, 12), (x == 7 || x == 14) ? chis : bars, 2);
            w.setBlockState(c.add(x, 18, 12), (x == 7 || x == 14) ? lant : trim, 2);
        }
        // Bright ceiling lighting around stairs (never inside the stairwell shaft!)
        BlockState stairLant = Blocks.LANTERN.getDefaultState();
        for (int x : new int[]{16, 20, 24, 25, 29, 33}) {
            for (int z : new int[]{14, 16, 18, 21}) {
                w.setBlockState(c.add(x, 15, z), glow, 3);
                w.setBlockState(c.add(x, 14, z), stairLant, 3);
            }
        }
        for (int z = 2; z <= 11; z += 3) {
            w.setBlockState(c.add(10, 21, z), glow, 3);
            w.setBlockState(c.add(11, 21, z), glow, 3);
        }

        // BRIGHT LIGHTS INSIDE ALL 4 GLASS DOME BUILDINGS + BELL TOWER + CLOCK TOWER
        BlockState bLant = Blocks.LANTERN.getDefaultState();
        for (int[] dc : domeCoords) {
            int dx0 = dc[0], dz0 = dc[1];
            for (int x = dx0 + 4; x <= dx0 + 29; x += 5) {
                for (int z = dz0 + 4; z <= dz0 + 13; z += 5) {
                    w.setBlockState(c.add(x, 0, z), glow, 3);
                    w.setBlockState(c.add(x, 11, z), bLant, 3);
                }
            }
        }
        // Clock tower & bell tower interior lanterns
        for (int ty = 26; ty <= 46; ty += 5) w.setBlockState(c.add(24, ty, 19), glow, 3);
        for (int by = 4; by <= 34; by += 6) w.setBlockState(c.add(86, by, 20), glow, 3);

        // 1 LIT CANDLE IN EVERY SINGLE WINDOW (All school buildings, towers, spires & watchtower — excluding the 4 glass domes!)
        BlockState litCandle = Blocks.PURPLE_CANDLE.getDefaultState().with(CandleBlock.LIT, true);
        int[][] dirs = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int x = -80; x <= 140; x++) {
            for (int z = -10; z <= 145; z++) {
                boolean isGlassDome = (x >= 50 && x <= 124 && z >= 18 && z <= 54);
                if (isGlassDome) continue;
                for (int y = 2; y <= 62; y++) {
                    BlockState bs = w.getBlockState(c.add(x, y, z));
                    boolean isWindow = bs.isOf(Blocks.MAGENTA_STAINED_GLASS) || bs.isOf(Blocks.PURPLE_STAINED_GLASS) || bs.isOf(Blocks.CYAN_STAINED_GLASS);
                    if (isWindow) {
                        // Place 1 lit candle on the bottom sill of each window pane (where block below is solid & adjacent interior space is air)
                        BlockState below = w.getBlockState(c.add(x, y - 1, z));
                        boolean isBottomPane = !below.isOf(Blocks.MAGENTA_STAINED_GLASS) && !below.isOf(Blocks.PURPLE_STAINED_GLASS) && !below.isOf(Blocks.CYAN_STAINED_GLASS);
                        if (isBottomPane) {
                            for (int[] d : dirs) {
                                BlockPos spot = c.add(x + d[0], y, z + d[1]);
                                BlockPos spotBelow = c.add(x + d[0], y - 1, z + d[1]);
                                if (w.getBlockState(spot).isAir() && !w.getBlockState(spotBelow).isAir()) {
                                    w.setBlockState(spot, litCandle, 3);
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }

        // RESTORE FULL BRIGHTNESS IN ALL 4 GLASS DOMES, CLOCK TOWER, BELL TOWER & COVERED WALKWAYS
        BlockState domeLant = Blocks.LANTERN.getDefaultState();
        for (int[] dc : domeCoords) {
            int dx0 = dc[0], dz0 = dc[1];
            for (int x = dx0 + 3; x <= dx0 + 30; x += 4) {
                for (int z = dz0 + 3; z <= dz0 + 14; z += 4) {
                    w.setBlockState(c.add(x, 0, z), glow, 3);
                    w.setBlockState(c.add(x, 11, z), domeLant, 3);
                }
            }
        }
        for (int ty = 25; ty <= 47; ty += 4) w.setBlockState(c.add(24, ty, 19), glow, 3);
        for (int by = 3; by <= 35; by += 4) w.setBlockState(c.add(86, by, 20), glow, 3);
        // Covered walkway ceiling sea lanterns every 6 blocks so all covered walkways are bright!
        for (int wx = -66; wx <= 122; wx += 6) w.setBlockState(c.add(wx, 7, 104), glow, 3);
        for (int wz = 56; wz <= 104; wz += 6) {
            w.setBlockState(c.add(-66, 7, wz), glow, 3);
            w.setBlockState(c.add(120, 7, wz), glow, 3);
        }
        for (int wx = -52; wx <= -18; wx += 6) {
            w.setBlockState(c.add(wx, 7, 28), glow, 3);
            w.setBlockState(c.add(wx, 7, 46), glow, 3);
        }
        CampusRearAnnex.build(w, c);
        CampusLighting.enhanceLighting(w, c);
    }
}
