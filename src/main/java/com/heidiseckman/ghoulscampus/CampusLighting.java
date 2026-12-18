package com.heidiseckman.ghoulscampus;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.LightBlock;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;

public class CampusLighting {
    public static void enhanceLighting(ServerWorld w, BlockPos c) {
        CampusTowerLighting.lightAllTowersAndSpires(w, c);
        CampusWalkwayLamps.build(w, c);

        BlockState air = Blocks.AIR.getDefaultState();
        BlockState invLight = Blocks.LIGHT.getDefaultState().with(LightBlock.LEVEL_15, 15);
        BlockState glow = Blocks.SEA_LANTERN.getDefaultState();
        BlockState lant = Blocks.LANTERN.getDefaultState();
        BlockState soulLant = Blocks.SOUL_LANTERN.getDefaultState();
        BlockState bars = Blocks.IRON_BARS.getDefaultState();

        // Remove the 5 floating sea lanterns over the gate entrance
        for (int fx = 10; fx <= 39; fx++) {
            if (w.getBlockState(c.add(fx, 7, 104)).isOf(Blocks.SEA_LANTERN)) {
                w.setBlockState(c.add(fx, 7, 104), air, 3);
            }
        }

        // Exact original interior ceiling lighting from CampusRightAndInteriors.java
        for (int x = -74; x <= 122; x += 4) {
            for (int z = 2; z <= 82; z += 4) {
                for (int ceilY : new int[]{8, 16, 22, 24}) {
                    BlockState bs = w.getBlockState(c.add(x, ceilY, z));
                    if (bs.isOf(Blocks.POLISHED_BLACKSTONE) || bs.isOf(Blocks.CHISELED_DEEPSLATE)) {
                        w.setBlockState(c.add(x, ceilY, z), glow, 3);
                        if ((x + z) % 8 == 0 && w.getBlockState(c.add(x, ceilY - 1, z)).isAir()) {
                            w.setBlockState(c.add(x, ceilY - 1, z), soulLant, 3);
                        }
                    }
                }
            }
        }

        // 1st Grand Staircase ONLY (x = 16..33, z = 13..23):
        // One clean, slender iron-bar & lantern chandelier hanging from y=15 ceiling at center (x=24..25, z=18..19)
        for (int cx : new int[]{24, 25}) {
            for (int cz : new int[]{18, 19}) {
                w.setBlockState(c.add(cx, 15, cz), bars, 3);
                w.setBlockState(c.add(cx, 14, cz), bars, 3);
                w.setBlockState(c.add(cx, 13, cz), lant, 3);
            }
        }
        // Invisible level-15 light bathing the staircase steps & landings cleanly with zero extra blocks
        for (int sx : new int[]{18, 21, 24, 25, 28, 31}) {
            for (int sz : new int[]{15, 18, 21}) {
                BlockPos lp = c.add(sx, 11, sz);
                if (w.getBlockState(lp).isAir()) w.setBlockState(lp, invLight, 3);
            }
        }
        // Brighten 2nd & 3rd floors across the entire main building & wings (invisible level-15 light + ceiling lanterns)
        for (int x = 3; x <= 46; x += 4) {
            for (int z = 3; z <= 30; z += 4) {
                for (int ly : new int[]{4, 6, 11, 14, 19, 22}) {
                    BlockPos lp = c.add(x, ly, z);
                    if (w.getBlockState(lp).isAir()) w.setBlockState(lp, invLight, 3);
                }
            }
        }
        for (int x = -72; x <= 120; x += 5) {
            for (int z = 3; z <= 80; z += 5) {
                for (int ly : new int[]{4, 6, 12, 19}) {
                    BlockPos lp = c.add(x, ly, z);
                    if (w.getBlockState(lp).isAir()) w.setBlockState(lp, invLight, 3);
                }
            }
        }
        // Brighten underground Catacombs & Stairwell with invisible level-15 light (no bulky blocks)
        for (int z = -33; z <= -9; z += 4) {
            for (int x = 14; x <= 35; x += 4) {
                for (int ly : new int[]{-5, -2}) {
                    BlockPos lp = c.add(x, ly, z);
                    if (w.getBlockState(lp).isAir()) w.setBlockState(lp, invLight, 3);
                }
            }
        }
        for (int s = 0; s < 8; s++) {
            for (int sx : new int[]{23, 26}) {
                BlockPos sp = c.add(sx, 2 - s, -1 - s);
                if (w.getBlockState(sp).isAir()) w.setBlockState(sp, invLight, 3);
            }
        }
        // Force full block-light update in underground Catacombs & Stairwell (flag 3)
        for (int z = -33; z <= -9; z += 3) {
            for (int x = 14; x <= 35; x += 3) {
                for (int ly : new int[]{-6, -3}) {
                    BlockPos lp = c.add(x, ly, z);
                    if (w.getBlockState(lp).isAir() || w.getBlockState(lp).isOf(Blocks.LIGHT)) {
                        w.setBlockState(lp, invLight, 3);
                    }
                }
            }
        }
        for (int s = 0; s < 8; s++) {
            for (int sx : new int[]{23, 26}) {
                BlockPos sp = c.add(sx, 2 - s, -1 - s);
                if (w.getBlockState(sp).isAir() || w.getBlockState(sp).isOf(Blocks.LIGHT)) {
                    w.setBlockState(sp, invLight, 3);
                }
            }
        }
    }
}