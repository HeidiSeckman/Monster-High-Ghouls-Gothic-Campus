package com.heidiseckman.ghoulscampus;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.StairsBlock;
import net.minecraft.block.enums.BlockHalf;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class CampusBalconies {

    public static void addWatchtowerBalconies(ServerWorld w, BlockPos orig, BlockState chis, BlockState bars, BlockState lant) {
        BlockState corbelN = Blocks.POLISHED_BLACKSTONE_STAIRS.getDefaultState().with(StairsBlock.FACING, Direction.SOUTH).with(StairsBlock.HALF, BlockHalf.TOP);
        BlockState corbelS = Blocks.POLISHED_BLACKSTONE_STAIRS.getDefaultState().with(StairsBlock.FACING, Direction.NORTH).with(StairsBlock.HALF, BlockHalf.TOP);
        BlockState corbelW = Blocks.POLISHED_BLACKSTONE_STAIRS.getDefaultState().with(StairsBlock.FACING, Direction.EAST).with(StairsBlock.HALF, BlockHalf.TOP);
        BlockState corbelE = Blocks.POLISHED_BLACKSTONE_STAIRS.getDefaultState().with(StairsBlock.FACING, Direction.WEST).with(StairsBlock.HALF, BlockHalf.TOP);

        for (int floorY : new int[]{9, 16}) {
            for (int x = 4; x <= 8; x++) {
                boolean post = (x == 4 || x == 8);
                w.setBlockState(orig.add(x, floorY - 2, -1), corbelN, 2);
                w.setBlockState(orig.add(x, floorY - 1, -1), chis, 2);
                w.setBlockState(orig.add(x, floorY, -1), post ? chis : bars, 2);
                if (post) w.setBlockState(orig.add(x, floorY + 1, -1), lant, 2);

                w.setBlockState(orig.add(x, floorY - 2, 13), corbelS, 2);
                w.setBlockState(orig.add(x, floorY - 1, 13), chis, 2);
                w.setBlockState(orig.add(x, floorY, 13), post ? chis : bars, 2);
                if (post) w.setBlockState(orig.add(x, floorY + 1, 13), lant, 2);
            }
            for (int z = 4; z <= 8; z++) {
                boolean post = (z == 4 || z == 8);
                w.setBlockState(orig.add(-1, floorY - 2, z), corbelW, 2);
                w.setBlockState(orig.add(-1, floorY - 1, z), chis, 2);
                w.setBlockState(orig.add(-1, floorY, z), post ? chis : bars, 2);
                if (post) w.setBlockState(orig.add(-1, floorY + 1, z), lant, 2);

                w.setBlockState(orig.add(13, floorY - 2, z), corbelE, 2);
                w.setBlockState(orig.add(13, floorY - 1, z), chis, 2);
                w.setBlockState(orig.add(13, floorY, z), post ? chis : bars, 2);
                if (post) w.setBlockState(orig.add(13, floorY + 1, z), lant, 2);
            }
        }
    }

    public static void addSchoolFrontBalconies(ServerWorld w, BlockPos c) {
        BlockState chis = Blocks.CHISELED_DEEPSLATE.getDefaultState();
        BlockState bars = Blocks.IRON_BARS.getDefaultState();
        BlockState lant = Blocks.SOUL_LANTERN.getDefaultState();

        // Center Main Building Front (z = 33, floors at y = 9 and y = 17)
        for (int wx : new int[]{3, 9, 15, 35, 41, 47}) {
            buildSouthJuliet(w, c, wx - 2, wx + 2, 33, 9, chis, bars, lant);
            buildSouthJuliet(w, c, wx - 2, wx + 2, 33, 17, chis, bars, lant);
        }

        // Left Wing Front (z = 17, floor at y = 9)
        for (int wx : new int[]{-48, -43, -38, -33, -28, -13, -8, -3}) {
            buildSouthJuliet(w, c, wx - 1, wx + 2, 17, 9, chis, bars, lant);
        }

        // Right Wing Front (z = 17, floors at y = 9 and y = 17)
        for (int wx : new int[]{57, 63, 69, 75, 93, 99, 105, 111, 117}) {
            buildSouthJuliet(w, c, wx - 2, wx + 2, 17, 9, chis, bars, lant);
            buildSouthJuliet(w, c, wx - 2, wx + 2, 17, 17, chis, bars, lant);
        }
    }

    private static void buildSouthJuliet(ServerWorld w, BlockPos c, int x1, int x2, int wallZ, int floorY, BlockState chis, BlockState bars, BlockState lant) {
        BlockState corbelS = Blocks.POLISHED_BLACKSTONE_STAIRS.getDefaultState().with(StairsBlock.FACING, Direction.NORTH).with(StairsBlock.HALF, BlockHalf.TOP);
        int outZ = wallZ + 1;

        for (int x = x1; x <= x2; x++) {
            boolean post = (x == x1 || x == x2);
            w.setBlockState(c.add(x, floorY - 2, outZ), corbelS, 2);
            w.setBlockState(c.add(x, floorY - 1, outZ), chis, 2);
            w.setBlockState(c.add(x, floorY, outZ), post ? chis : bars, 2);
            if (post) w.setBlockState(c.add(x, floorY + 1, outZ), lant, 2);
        }
    }
}
