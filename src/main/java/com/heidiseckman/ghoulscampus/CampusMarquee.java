package com.heidiseckman.ghoulscampus;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.WallSignBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.SignBlockEntity;
import net.minecraft.block.entity.SignText;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.DyeColor;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class CampusMarquee {

    public static void build(ServerWorld w, BlockPos orig, BlockState brick, BlockState chis, BlockState floor, BlockState bars, BlockState lant) {
        BlockState mag = Blocks.MAGENTA_STAINED_GLASS.getDefaultState();
        BlockState purp = Blocks.PURPLE_STAINED_GLASS.getDefaultState();
        BlockState glow = Blocks.SEA_LANTERN.getDefaultState();
        BlockState ame = Blocks.AMETHYST_BLOCK.getDefaultState();

        for (int x = 0; x <= 6; x++) {
            w.setBlockState(orig.add(x, 0, 0), floor, 2);
            w.setBlockState(orig.add(x, 1, 0), chis, 2);
            w.setBlockState(orig.add(x, 5, 0), chis, 2);
            if (x == 0 || x == 6) {
                for (int y = 1; y <= 6; y++) {
                    w.setBlockState(orig.add(x, y, 0), chis, 2);
                }
                w.setBlockState(orig.add(x, 7, 0), lant, 2);
            } else {
                for (int y = 2; y <= 4; y++) {
                    w.setBlockState(orig.add(x, y, -1), glow, 3);
                    w.setBlockState(orig.add(x, y, 0), (x == 3 && y == 3) ? purp : mag, 2);
                }
            }
        }

        for (int x = 1; x <= 5; x++) {
            w.setBlockState(orig.add(x, 6, 0), x == 3 ? ame : brick, 2);
        }
        w.setBlockState(orig.add(3, 7, 0), bars, 2);
        w.setBlockState(orig.add(3, 8, 0), lant, 2);

        BlockState signState = Blocks.WARPED_WALL_SIGN.getDefaultState().with(WallSignBlock.FACING, Direction.SOUTH);
        String[][] lines = new String[][]{
            {"✦ MONSTER", "HIGH ✦", "GHOULS", "RULE"},
            {"★ FREAKY", "JUST GOT", "FABULOUS", "★"},
            {"✦ CAMPUS", "EST. 2010", "WELCOME", "STUDENTS ✦"}
        };

        for (int i = 0; i < 3; i++) {
            BlockPos sp = orig.add(2 + i, 3, 1);
            w.setBlockState(sp, signState, 3);
            BlockEntity be = w.getBlockEntity(sp);
            if (be instanceof SignBlockEntity sbe) {
                SignText txt = sbe.getFrontText()
                    .withColor(DyeColor.MAGENTA)
                    .withGlowing(true)
                    .withMessage(0, Text.literal(lines[i][0]))
                    .withMessage(1, Text.literal(lines[i][1]))
                    .withMessage(2, Text.literal(lines[i][2]))
                    .withMessage(3, Text.literal(lines[i][3]));
                sbe.setText(txt, true);
                sbe.markDirty();
            }
        }
    }

    public static void buildGateMonument(ServerWorld w, BlockPos orig, BlockState brick, BlockState chis, BlockState lant) {
        BlockState mag = Blocks.MAGENTA_STAINED_GLASS.getDefaultState();
        BlockState purp = Blocks.PURPLE_STAINED_GLASS.getDefaultState();
        BlockState glow = Blocks.SEA_LANTERN.getDefaultState();
        BlockState cap = Blocks.POLISHED_BLACKSTONE_SLAB.getDefaultState();

        // Ivy League-style brick & chiseled stone monument wall (7 wide x 4 tall)
        for (int x = 0; x <= 6; x++) {
            boolean isPier = (x == 0 || x == 6);
            w.setBlockState(orig.add(x, 0, 0), chis, 2);
            w.setBlockState(orig.add(x, 1, 0), chis, 2);
            if (isPier) {
                for (int y = 2; y <= 4; y++) w.setBlockState(orig.add(x, y, 0), chis, 2);
                w.setBlockState(orig.add(x, 5, 0), lant, 2);
            } else {
                w.setBlockState(orig.add(x, 2, 0), (x == 3) ? purp : mag, 2);
                w.setBlockState(orig.add(x, 3, 0), (x == 3) ? purp : mag, 2);
                w.setBlockState(orig.add(x, 2, -1), glow, 2);
                w.setBlockState(orig.add(x, 3, -1), glow, 2);
                w.setBlockState(orig.add(x, 4, 0), chis, 2);
                w.setBlockState(orig.add(x, 5, 0), cap, 2);
            }
        }

        BlockState signState = Blocks.WARPED_WALL_SIGN.getDefaultState().with(WallSignBlock.FACING, Direction.SOUTH);
        String[][] lines = new String[][]{
            {"✦ MONSTER", "HIGH ✦", "ACADEMY OF", "GHOULS"},
            {"★ EST. 2010 ★", "FREAKY", "JUST GOT", "FABULOUS"},
            {"✦ WELCOME", "STUDENTS ✦", "BE YOURSELF", "BE UNIQUE"}
        };

        for (int i = 0; i < 3; i++) {
            BlockPos sp = orig.add(2 + i, 3, 1);
            w.setBlockState(sp, signState, 3);
            BlockEntity be = w.getBlockEntity(sp);
            if (be instanceof SignBlockEntity sbe) {
                SignText txt = sbe.getFrontText()
                    .withColor(DyeColor.MAGENTA)
                    .withGlowing(true)
                    .withMessage(0, Text.literal(lines[i][0]))
                    .withMessage(1, Text.literal(lines[i][1]))
                    .withMessage(2, Text.literal(lines[i][2]))
                    .withMessage(3, Text.literal(lines[i][3]));
                sbe.setText(txt, true);
                sbe.markDirty();
            }
        }
    }
}