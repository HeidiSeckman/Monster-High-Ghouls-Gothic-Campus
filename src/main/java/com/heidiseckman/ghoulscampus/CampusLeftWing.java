package com.heidiseckman.ghoulscampus;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.WallTorchBlock;
import net.minecraft.util.math.Direction;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;

public class CampusLeftWing {
    public static void build(ServerWorld w, BlockPos c, BlockState brick, BlockState chis, BlockState floor, BlockState roof, BlockState trim, BlockState pinkT, BlockState mag, BlockState purp) {
        BlockState air = Blocks.AIR.getDefaultState(), lant = Blocks.SOUL_LANTERN.getDefaultState();
        BlockState bars = Blocks.IRON_BARS.getDefaultState();

        for (int x = -54; x < 0; x++) {
            for (int z = 0; z < 18; z++) {
                w.setBlockState(c.add(x, 8, z), floor, 2);
                w.setBlockState(c.add(x, 16, z), floor, 2);
                for (int y = 1; y <= 16; y++) {
                    if (x == -54 || z == 0 || z == 17) {
                        boolean pil = (Math.abs(x) % 5 == 0);
                        boolean win = (z == 0 || z == 17) && (Math.abs(x) % 5 >= 2 && Math.abs(x) % 5 <= 3) && ((y >= 3 && y <= 6) || (y >= 10 && y <= 14));
                        w.setBlockState(c.add(x, y, z), win ? mag : (pil ? chis : (y == 7 || y == 15 ? pinkT : brick)), 2);
                    }
                }
            }
            for (int s = 0; s < 9; s++) {
                for (int dy = 0; dy < 2; dy++) {
                    w.setBlockState(c.add(x, 17 + s * 2 + dy, s), roof, 2);
                    w.setBlockState(c.add(x, 17 + s * 2 + dy, 17 - s), roof, 2);
                }
                if (x == -54) {
                    for (int y = 17; y < 17 + s * 2; y++) {
                        w.setBlockState(c.add(x, y, s), brick, 2);
                        w.setBlockState(c.add(x, y, 17 - s), brick, 2);
                    }
                }
            }
        }
        for (int dx : new int[]{-44, -32, -20, -10}) CampusLeftAndCenter.buildDormer(w, c.add(dx, 17, 16), brick, trim, mag);
        CampusLeftAndCenter.buildFlag(w, c.add(-26, 35, 9), Blocks.MAGENTA_WOOL.getDefaultState(), Blocks.MAGENTA_WOOL.getDefaultState());
        for (int x = -76; x <= -54; x++) {
            for (int z = 0; z <= 84; z++) {
                w.setBlockState(c.add(x, 8, z), floor, 2);
                w.setBlockState(c.add(x, 16, z), floor, 2);
                w.setBlockState(c.add(x, 22, z), floor, 2);
                for (int y = 1; y <= 22; y++) {
                    if (x == -76 || x == -54 || z == 0 || z == 84) {
                        boolean pil = (z % 6 == 0) || (x == -76 || x == -54);
                        boolean win = (x == -76 || x == -54) && (z % 6 >= 2 && z % 6 <= 4) && ((y >= 2 && y <= 6) || (y >= 10 && y <= 14) || (y >= 18 && y <= 21));
                        w.setBlockState(c.add(x, y, z), win ? ((z + y) % 2 == 0 ? mag : purp) : (pil ? chis : brick), 2);
                    }
                }
            }
            int dist = Math.abs(x - (-65));
            int peak = 34 - dist;
            for (int y = 23; y <= peak; y++) {
                for (int z = 0; z <= 84; z++) {
                    if (y == peak || z == 0 || z == 84) {
                        boolean rose = (z == 84) && (y >= 24 && y <= 28) && (dist <= 3);
                        w.setBlockState(c.add(x, y, z), rose ? mag : (y == peak ? roof : brick), 2);
                    }
                }
            }
        }
        CampusLeftAndCenter.buildFlag(w, c.add(-65, 35, 74), Blocks.MAGENTA_WOOL.getDefaultState(), Blocks.CYAN_WOOL.getDefaultState());

        // Left Courtyard Entrance (Open #2 of 3 at z=54) + Closed Gothic Decorative Door at z=26
        int openEz = 54;
        for (int z = openEz - 2; z <= openEz + 2; z++) {
            w.setBlockState(c.add(-54, 0, z), floor, 2);
            w.setBlockState(c.add(-53, 0, z), floor, 2);
            for (int y = 1; y <= 5; y++) {
                boolean frame = (z == openEz - 2 || z == openEz + 2 || y == 5);
                w.setBlockState(c.add(-54, y, z), frame ? chis : air, 2);
            }
        }
        w.setBlockState(c.add(-53, 4, openEz - 2), lant, 2);
        w.setBlockState(c.add(-53, 4, openEz + 2), lant, 2);

        int closedEz = 26;
        for (int z = closedEz - 1; z <= closedEz + 1; z++) {
            for (int y = 1; y <= 4; y++) {
                w.setBlockState(c.add(-54, y, z), (z == closedEz) ? purp : bars, 2);
            }
        }
        buildWalkwayX(w, c.add(-54, 0, 26), 38, brick, chis, floor, roof);
        buildWalkwayX(w, c.add(-54, 0, 44), 38, brick, chis, floor, roof);
        buildWalkwayZ(w, c.add(-20, 0, 18), 30, brick, chis, floor, roof);
        buildWalkwayZ(w, c.add(-68, 0, 84), 22, brick, chis, floor, roof);
        buildWalkwayX(w, c.add(-68, 0, 102), 78, brick, chis, floor, roof);

        CampusLeftAndCenter.buildSpireTower(w, c.add(-22, 0, 24), 9, 30, brick, chis, roof, trim, mag, false);
        CampusLeftAndCenter.buildSpireTower(w, c.add(-22, 0, 42), 9, 30, brick, chis, roof, trim, purp, true);
        CampusLeftAndCenter.buildSpireTower(w, c.add(-55, 0, 42), 8, 28, brick, chis, roof, trim, mag, false);
        CampusLeftAndCenter.buildSpireTower(w, c.add(-70, 0, 100), 9, 30, brick, chis, roof, trim, mag, false);
    }

    public static void buildWalkwayX(ServerWorld w, BlockPos orig, int len, BlockState brick, BlockState chis, BlockState floor, BlockState roof) {
        for (int x = 0; x < len; x++) {
            for (int z = 0; z < 6; z++) {
                w.setBlockState(orig.add(x, 0, z), floor, 2); w.setBlockState(orig.add(x, 0, z), floor, 2); w.setBlockState(orig.add(x, 7, z), floor, 2);
                if ((z == 0 || z == 5) && x % 4 == 0)
                    for (int y = 1; y <= 6; y++) w.setBlockState(orig.add(x, y, z), chis, 2);
                else if (z == 0 || z == 5)
                    w.setBlockState(orig.add(x, 6, z), brick, 2);
            }
            for (int s = 0; s <= 2; s++) {
                w.setBlockState(orig.add(x, 8 + s, s), roof, 2);
                w.setBlockState(orig.add(x, 8 + s, 5 - s), roof, 2);
            }
            if (x % 8 == 0 && x > 0) w.setBlockState(orig.add(x, 4, 1), Blocks.WALL_TORCH.getDefaultState().with(WallTorchBlock.FACING, Direction.SOUTH), 3);
        }
    }

    public static void buildWalkwayZ(ServerWorld w, BlockPos orig, int len, BlockState brick, BlockState chis, BlockState floor, BlockState roof) {
        for (int z = 0; z < len; z++) {
            for (int x = 0; x < 6; x++) {
                w.setBlockState(orig.add(x, 0, z), floor, 2); w.setBlockState(orig.add(x, 0, z), floor, 2); w.setBlockState(orig.add(x, 7, z), floor, 2);
                if ((x == 0 || x == 5) && z % 4 == 0)
                    for (int y = 1; y <= 6; y++) w.setBlockState(orig.add(x, y, z), chis, 2);
                else if (x == 0 || x == 5)
                    w.setBlockState(orig.add(x, 6, z), brick, 2);
            }
            for (int s = 0; s <= 2; s++) {
                w.setBlockState(orig.add(s, 8 + s, z), roof, 2);
                w.setBlockState(orig.add(5 - s, 8 + s, z), roof, 2);
            }
            if (z % 8 == 0 && z > 0) w.setBlockState(orig.add(1, 4, z), Blocks.WALL_TORCH.getDefaultState().with(WallTorchBlock.FACING, Direction.EAST), 3);
        }
    }
}
