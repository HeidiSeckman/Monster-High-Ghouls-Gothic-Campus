package com.heidiseckman.ghoulscampus;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.LeavesBlock;
import net.minecraft.block.StairsBlock;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class CampusOuterDetails {

    public static void build(ServerWorld w, BlockPos c, BlockState brick, BlockState chis, BlockState wall, BlockState bars, BlockState lant, BlockState floor) {
        BlockState magGlass = Blocks.MAGENTA_STAINED_GLASS.getDefaultState();
        BlockState hedge = Blocks.DARK_OAK_LEAVES.getDefaultState().with(LeavesBlock.PERSISTENT, true);
        BlockState rose = Blocks.ROSE_BUSH.getDefaultState();
        BlockState witherRose = Blocks.WITHER_ROSE.getDefaultState();

        for (int lz : new int[]{39, 58, 78, 99}) {
            buildLampPost(w, c.add(18, 1, lz), chis, bars, lant);
            buildLampPost(w, c.add(32, 1, lz), chis, bars, lant);
        }

        for (int hx : new int[]{2, 3, 4, 8, 9, 10, 14, 15, 34, 35, 39, 40, 41, 45, 46, 47}) {
            w.setBlockState(c.add(hx, 1, 34), hedge, 2);
        }

        plantSpookyTree(w, c.add(-12, 1, 86), 1);
        plantSpookyTree(w, c.add(4, 1, 88), 2);
        plantSpookyTree(w, c.add(44, 1, 88), 1);
        plantSpookyTree(w, c.add(64, 1, 86), 2);
        plantSpookyTree(w, c.add(78, 1, 62), 1);
        plantSpookyTree(w, c.add(-14, 1, 62), 2);

        for (int[] bed : new int[][]{{-4, 80}, {46, 80}, {4, 58}, {44, 58}}) {
            int bx0 = bed[0], bz0 = bed[1];
            for (int dx = -2; dx <= 2; dx++) {
                for (int dz = -2; dz <= 2; dz++) {
                    boolean rim = Math.abs(dx) == 2 || Math.abs(dz) == 2;
                    w.setBlockState(c.add(bx0 + dx, 1, bz0 + dz), rim ? wall : ((dx + dz) % 2 == 0 ? witherRose : rose), 2);
                }
            }
            buildLampPost(w, c.add(bx0, 1, bz0), chis, bars, lant);
        }

        CampusGlassBuildings.buildGlassDomeShelter(w, c.add(90, 0, 82), brick, chis, floor, bars, lant, hedge, rose);

        for (int x = -88; x <= 138; x++) {
            if (x < 19 || x > 31) CampusTowersAndWalls.buildFenceSeg(w, c.add(x, 0, 112), brick, chis, bars, lant, Math.abs(x) % 8 == 0);
            CampusTowersAndWalls.buildFenceSeg(w, c.add(x, 0, -8), brick, chis, bars, lant, Math.abs(x) % 8 == 0);
        }
        for (int z = -8; z <= 112; z++) {
            if (z < 68 || z > 75) {
                CampusTowersAndWalls.buildFenceSeg(w, c.add(-88, 0, z), brick, chis, bars, lant, Math.abs(z) % 8 == 0);
                CampusTowersAndWalls.buildFenceSeg(w, c.add(138, 0, z), brick, chis, bars, lant, Math.abs(z) % 8 == 0);
            }
        }

        CampusTowersAndWalls.buildGatehouseTower(w, c.add(11, 0, 108), brick, chis, floor, magGlass, lant);
        CampusTowersAndWalls.buildGatehouseTower(w, c.add(32, 0, 108), brick, chis, floor, magGlass, lant);

        for (int y = 1; y <= 7; y++) {
            w.setBlockState(c.add(19, y, 112), chis, 2);
            w.setBlockState(c.add(31, y, 112), chis, 2);
        }
        for (int x = 19; x <= 31; x++) {
            int archH = 7 + (6 - Math.abs(x - 25)) / 2;
            w.setBlockState(c.add(x, archH, 112), chis, 2);
            w.setBlockState(c.add(x, archH + 1, 112), brick, 2);
        }
        w.setBlockState(c.add(25, 11, 112), lant, 2);

        BlockState stOut = Blocks.POLISHED_BLACKSTONE_STAIRS.getDefaultState().with(StairsBlock.FACING, Direction.NORTH);
        for (int s = 0; s < 5; s++) {
            for (int x = 19; x <= 31; x++) w.setBlockState(c.add(x, 0, 113 + s), stOut, 2);
        }

        CampusMarquee.build(w, c.add(6, 0, 58), brick, chis, floor, bars, lant);
        CampusMarquee.buildGateMonument(w, c.add(11, 0, 117), brick, chis, lant);
        CampusMarquee.buildGateMonument(w, c.add(33, 0, 117), brick, chis, lant);
        buildGraveyard(w, c.add(42, 0, 120), brick, chis, wall, bars, lant);

        CampusTowersAndWalls.buildGothicWatchtower(w, c.add(-26, 0, 122), brick, chis, wall, bars, lant, floor);
        CampusGlassBuildings.buildGothicGazebo(w, c.add(-46, 0, 58), brick, chis, floor, lant);
        CampusGlassBuildings.buildConservatory(w, c.add(-50, 0, 18), brick, chis, floor, lant);

        plantDeadTree(w, c.add(-44, 1, 86));
        plantSpookyTree(w, c.add(-30, 1, 78), 1);
        plantSpookyTree(w, c.add(-2, 1, 56), 1);
        plantSpookyTree(w, c.add(66, 1, 82), 2);
        plantSpookyTree(w, c.add(84, 1, 78), 1);

        for (int x = -175; x <= 225; x += 5) {
            for (int z = -105; z <= 215; z += 5) {
                int tx = x + (Math.abs(z * 7) % 3 - 1), tz = z + (Math.abs(x * 5) % 3 - 1);
                boolean outside = tx < -94 || tx > 144 || tz < -14 || tz > 116;
                boolean offRoad = tx < 17 || tx > 33 || tz < 112;
                boolean offGy = (tx < 39 || tx > 89 || tz < 117 || tz > 153) && (tx < -29 || tx > -9 || tz < 119 || tz > 139);
                boolean offSideStairs = (tx > -88 && tx < 138) || tz < 66 || tz > 77;
                if (outside && offRoad && offGy && offSideStairs) {
                    int h = tz < -10 ? Math.min(18, (-10 - tz) / 2 + Math.abs((tx * 3) % 4))
                          : (tx < -92 ? -Math.min(6, (-92 - tx) / 3)
                          : (tx > 142 ? -Math.min(6, (tx - 142) / 3) : 0));
                    plantSpookyTree(w, c.add(tx, h + 1, tz), Math.abs(tx * 3 + tz * 7) % 3);
                }
            }
        }
        // Clear all trees/leaves in front of both gate signs AFTER forest generation completes
        for (int sx = 11; sx <= 39; sx++) {
            for (int sz = 118; sz <= 124; sz++) {
                if (sx >= 19 && sx <= 31) continue;
                for (int sy = 1; sy <= 25; sy++) {
                    BlockState bs = w.getBlockState(c.add(sx, sy, sz));
                    if (bs.isIn(net.minecraft.registry.tag.BlockTags.LOGS) || bs.isIn(net.minecraft.registry.tag.BlockTags.LEAVES) || bs.isOf(Blocks.WARPED_WART_BLOCK)) {
                        w.setBlockState(c.add(sx, sy, sz), Blocks.AIR.getDefaultState(), 2);
                    }
                }
            }
        }
    }

    private static void buildGraveyard(ServerWorld w, BlockPos gy, BlockState brick, BlockState chis, BlockState wall, BlockState bars, BlockState lant) {
        for (int x = 0; x <= 44; x++) {
            for (int z = 0; z <= 30; z++) {
                if (x == 0 || x == 44 || z == 0 || z == 30) {
                    if (z == 0 && x >= 20 && x <= 24) continue;
                    w.setBlockState(gy.add(x, 1, z), (x % 6 == 0 || z % 6 == 0) ? chis : wall, 2);
                    w.setBlockState(gy.add(x, 2, z), (x % 6 == 0 || z % 6 == 0) ? lant : bars, 2);
                } else if (x % 6 == 3 && z % 6 == 3) {
                    w.setBlockState(gy.add(x, 1, z), chis, 2);
                    w.setBlockState(gy.add(x, 2, z), wall, 2);
                    w.setBlockState(gy.add(x, 1, z + 1), Blocks.PODZOL.getDefaultState(), 2);
                    if ((x + z) % 12 == 0) w.setBlockState(gy.add(x + 1, 1, z), lant, 2);
                }
            }
        }
        for (int x = 18; x <= 26; x++) {
            for (int z = 11; z <= 19; z++) {
                for (int y = 1; y <= 5; y++) {
                    if (x == 18 || x == 26 || z == 11 || z == 19) {
                        boolean doorHole = z == 19 && x >= 21 && x <= 23 && y <= 3;
                        w.setBlockState(gy.add(x, y, z), doorHole ? Blocks.AIR.getDefaultState() : chis, 2);
                    }
                }
                w.setBlockState(gy.add(x, 6, z), brick, 2);
            }
        }
        w.setBlockState(gy.add(22, 4, 15), lant, 2);
    }

    private static void buildLampPost(ServerWorld w, BlockPos base, BlockState chis, BlockState bars, BlockState lant) {
        w.setBlockState(base, chis, 2);
        w.setBlockState(base.up(1), bars, 2);
        w.setBlockState(base.up(2), bars, 2);
        w.setBlockState(base.up(3), chis, 2);
        w.setBlockState(base.up(4), lant, 2);
    }

    private static void plantDeadTree(ServerWorld w, BlockPos base) {
        BlockState log = Blocks.DARK_OAK_LOG.getDefaultState();
        for (int y = 0; y < 7; y++) w.setBlockState(base.up(y), log, 2);
        for (int s = 1; s <= 3; s++) {
            w.setBlockState(base.add(-s, 4 + s, 0), log, 2);
            w.setBlockState(base.add(s, 5 + s, -1), log, 2);
            w.setBlockState(base.add(0, 5 + s, s), log, 2);
        }
    }

    public static void plantSpookyTree(ServerWorld w, BlockPos base, int type) {
        BlockState log = Blocks.DARK_OAK_LOG.getDefaultState();
        BlockState leaf = type == 1 ? Blocks.CHERRY_LEAVES.getDefaultState().with(LeavesBlock.PERSISTENT, true)
                : (type == 2 ? Blocks.WARPED_WART_BLOCK.getDefaultState()
                : Blocks.SPRUCE_LEAVES.getDefaultState().with(LeavesBlock.PERSISTENT, true));

        int trunkH = 11 + type * 2;
        for (int y = 0; y < trunkH; y++) w.setBlockState(base.up(y), log, 2);

        for (int tier = 0; tier < 4; tier++) {
            int yBase = 4 + tier * 2;
            int rad = 4 - tier;
            for (int dx = -rad; dx <= rad; dx++) {
                for (int dz = -rad; dz <= rad; dz++) {
                    if (Math.abs(dx) + Math.abs(dz) <= rad + 1 && !(Math.abs(dx) == rad && Math.abs(dz) == rad)) {
                        w.setBlockState(base.add(dx, yBase, dz), leaf, 2);
                    }
                    if (Math.abs(dx) + Math.abs(dz) <= Math.max(1, rad - 1)) {
                        w.setBlockState(base.add(dx, yBase + 1, dz), leaf, 2);
                    }
                }
            }
        }
        w.setBlockState(base.up(trunkH), leaf, 2);
        w.setBlockState(base.up(trunkH + 1), leaf, 2);
    }
}
