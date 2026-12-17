package com.heidiseckman.ghoulscampus;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.StairsBlock;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class CampusGrounds {
    public static void buildAll(ServerWorld w, BlockPos c) {
        BlockState air = Blocks.AIR.getDefaultState(), floor = Blocks.POLISHED_BLACKSTONE.getDefaultState();
        BlockState stone = Blocks.DEEPSLATE.getDefaultState(), purpT = Blocks.PURPLE_TERRACOTTA.getDefaultState();
        BlockState brick = Blocks.DEEPSLATE_BRICKS.getDefaultState(), chis = Blocks.CHISELED_DEEPSLATE.getDefaultState();
        BlockState wall = Blocks.COBBLED_DEEPSLATE_WALL.getDefaultState(), bars = Blocks.IRON_BARS.getDefaultState();
        BlockState lant = Blocks.SOUL_LANTERN.getDefaultState(), cry = Blocks.CRYING_OBSIDIAN.getDefaultState();
        BlockState ame = Blocks.AMETHYST_BLOCK.getDefaultState(), glow = Blocks.SEA_LANTERN.getDefaultState();

        for (int x = -180; x <= 230; x++) {
            for (int z = -110; z <= 220; z++) {
                int hillH = (z < -10) ? Math.min(18, (-10 - z) / 2 + Math.abs((x * 3) % 4))
                          : (x < -92 ? -Math.min(6, (-92 - x) / 3) : (x > 142 ? -Math.min(6, (x - 142) / 3) : 0));
                for (int y = -28; y < hillH; y++) w.setBlockState(c.add(x, y, z), stone, 2);

                boolean inCampus = (x >= -88 && x <= 138 && z >= -8 && z <= 112);
                boolean inBuilding = (x >= -54 && x <= 124 && z >= 0 && z <= 18)
                                  || (x >= 0 && x <= 49 && z >= 0 && z <= 35)
                                  || (x >= -76 && x <= -54 && z >= 0 && z <= 84)
                                  || (x >= 50 && x <= 124 && z >= 18 && z <= 54);
                boolean isCoveredFloor = (x >= -68 && x <= -63 && z >= 84 && z <= 107)
                                      || (x >= 118 && x <= 123 && z >= 54 && z <= 107)
                                      || (z >= 102 && z <= 107 && x >= -68 && x <= 123)
                                      || (z >= 26 && z <= 31 && x >= -54 && x <= -15)
                                      || (z >= 44 && z <= 49 && x >= -54 && x <= -15)
                                      || (x >= -20 && x <= -15 && z >= 18 && z <= 49);
                boolean isGraveAndTowerPath = (x >= 21 && x <= 29 && z >= 104 && z <= 123)
                                           || (z >= 117 && z <= 120 && x >= -21 && x <= 66)
                                           || (x >= -21 && x <= -19 && z >= 117 && z <= 120)
                                           || (x >= 62 && x <= 66 && z >= 117 && z <= 120);
                boolean isWalkway = isCoveredFloor || isGraveAndTowerPath
                                 || (x >= 18 && x <= 32 && z >= 33 && z <= 104)
                                 || (z >= 68 && z <= 75 && x >= -92 && x <= 142)
                                 || (z >= 52 && z <= 56 && x >= -54 && x <= 25)
                                 || (z >= 43 && z <= 47 && x >= 25 && x <= 50)
                                 || (x >= 21 && x <= 29 && z >= 104 && z <= 155);

                BlockState top = floor;
                boolean isOutsidePath = (x >= 21 && x <= 29 && z >= 112 && z <= 122)
                                     || (z >= 117 && z <= 120 && x >= -21 && x <= 66)
                                     || (x >= -21 && x <= -19 && z >= 117 && z <= 121)
                                     || (x >= 62 && x <= 66 && z >= 117 && z <= 121);
                if (isOutsidePath) {
                    boolean pEdge = (z == 117 || z == 120 || x == 21 || x == 29);
                    top = pEdge ? chis : floor;
                } else if (!inCampus) {
                    int h = Math.abs(x * 13 + z * 29) % 10;
                    top = (h < 5) ? Blocks.MOSS_BLOCK.getDefaultState() : (h < 8 ? Blocks.GRASS_BLOCK.getDefaultState() : Blocks.PODZOL.getDefaultState());
                } else if (inBuilding) {
                    boolean border = (x == 1 || x == 48 || z == 1 || z == 32 || x == -75 || x == -55 || x == 51 || x == 123);
                    top = border ? chis : ((x + z) % 8 == 0 ? purpT : floor);
                } else if (isWalkway) {
                    boolean edge = ((x == 18 || x == 32) && z >= 35 && z <= 101) || ((z == 68 || z == 75) && (x < 18 || x > 32));
                    top = edge ? chis : floor;
                } else {
                    int h = Math.abs(x * 7 + z * 13) % 6;
                    top = (h < 4) ? Blocks.GRASS_BLOCK.getDefaultState() : Blocks.MOSS_BLOCK.getDefaultState();
                }

                w.setBlockState(c.add(x, hillH, z), top, 2);
                for (int y = hillH + 1; y <= 82; y++) w.setBlockState(c.add(x, y, z), air, 2);
            }
        }

        BlockState stW = Blocks.POLISHED_BLACKSTONE_STAIRS.getDefaultState().with(StairsBlock.FACING, Direction.EAST);
        BlockState stE = Blocks.POLISHED_BLACKSTONE_STAIRS.getDefaultState().with(StairsBlock.FACING, Direction.WEST);
        for (int s = 0; s < 6; s++) {
            for (int z = 68; z <= 75; z++) {
                w.setBlockState(c.add(-92 - s * 3, -s, z), stW, 2);
                w.setBlockState(c.add(-93 - s * 3, -s, z), floor, 2);
                w.setBlockState(c.add(-94 - s * 3, -s, z), floor, 2);
                w.setBlockState(c.add(142 + s * 3, -s, z), stE, 2);
                w.setBlockState(c.add(143 + s * 3, -s, z), floor, 2);
                w.setBlockState(c.add(144 + s * 3, -s, z), floor, 2);
            }
            w.setBlockState(c.add(-92 - s * 3, 1 - s, 68), wall, 2);
            w.setBlockState(c.add(-92 - s * 3, 1 - s, 75), wall, 2);
            w.setBlockState(c.add(142 + s * 3, 1 - s, 68), wall, 2);
            w.setBlockState(c.add(142 + s * 3, 1 - s, 75), wall, 2);
        }

        int fx = 25, fz = 68;
        for (int x = fx - 16; x <= fx + 16; x++) {
            for (int z = fz - 16; z <= fz + 16; z++) {
                double d = Math.hypot(x - fx, z - fz);
                
                if (d <= 8.5 && d > 7.2) w.setBlockState(c.add(x, 1, z), chis, 2);
                if (d <= 7.2) { w.setBlockState(c.add(x, 0, z), glow, 2); w.setBlockState(c.add(x, 1, z), d > 3.2 ? cry : chis, 2); }
                if (d <= 3.2) { w.setBlockState(c.add(x, 2, z), chis, 2); w.setBlockState(c.add(x, 3, z), d > 1.6 ? cry : ame, 2); }
                if (d <= 1.5) for (int fy = 4; fy <= 8; fy++) w.setBlockState(c.add(x, fy, z), fy == 8 ? cry : ame, 2);
            }
        }
        CampusOuterDetails.build(w, c, brick, chis, wall, bars, lant, floor);
    }
}
