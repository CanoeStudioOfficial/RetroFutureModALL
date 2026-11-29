/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.worldgen.FFDLushCaveBlockProvider;

public final class DripleafPlacement {
    private DripleafPlacement() {
    }

    public static boolean canReplace(World world, BlockPos pos) {
        IBlockState state = world.func_180495_p(pos);
        return world.func_175623_d(pos) || WaterloggedBlockApi.containsWater(state) || FFDLushCaveBlockProvider.get().isSmallDripleaf(state);
    }

    public static boolean isSmallDripleafGround(IBlockState state) {
        return state.func_177230_c() == Blocks.field_150435_aG || FFDLushCaveBlockProvider.get().isMossBlock(state);
    }

    public static boolean isBigDripleafGround(IBlockState state) {
        Block block = state.func_177230_c();
        return DripleafPlacement.isSmallDripleafGround(state) || block == Blocks.field_150349_c || block == Blocks.field_150346_d || block == Blocks.field_150391_bh || block == Blocks.field_150458_ak || FFDLushCaveBlockProvider.get().isRootedDirt(state);
    }

    public static boolean canPlaceHead(World world, BlockPos pos) {
        IBlockState below = world.func_180495_p(pos.func_177977_b());
        return DripleafPlacement.headState(world, pos, EnumFacing.NORTH) != null && DripleafPlacement.canReplace(world, pos) && (FFDLushCaveBlockProvider.get().isBigDripleaf(below) || FFDLushCaveBlockProvider.get().isBigDripleafStem(below) || DripleafPlacement.isBigDripleafGround(below));
    }

    public static boolean placeHead(World world, BlockPos pos, EnumFacing facing) {
        if (!DripleafPlacement.canPlaceHead(world, pos)) {
            return false;
        }
        return world.func_180501_a(pos, DripleafPlacement.headState(world, pos, facing), 3);
    }

    public static boolean canPlaceBig(World world, BlockPos pos, int stemHeight) {
        if (stemHeight < 0 || DripleafPlacement.headState(world, pos.func_177981_b(stemHeight), EnumFacing.NORTH) == null || stemHeight > 0 && DripleafPlacement.stemState(world, pos, EnumFacing.NORTH) == null || !DripleafPlacement.isBigDripleafGround(world.func_180495_p(pos.func_177977_b()))) {
            return false;
        }
        for (int y = 0; y <= stemHeight; ++y) {
            if (DripleafPlacement.canReplace(world, pos.func_177981_b(y))) continue;
            return false;
        }
        return true;
    }

    public static boolean placeBig(World world, BlockPos pos, EnumFacing facing, int stemHeight) {
        if (!DripleafPlacement.canPlaceBig(world, pos, stemHeight)) {
            return false;
        }
        for (int y = 0; y < stemHeight; ++y) {
            BlockPos stemPos = pos.func_177981_b(y);
            world.func_180501_a(stemPos, DripleafPlacement.stemState(world, stemPos, facing), 3);
        }
        BlockPos headPos = pos.func_177981_b(stemHeight);
        world.func_180501_a(headPos, DripleafPlacement.headState(world, headPos, facing), 3);
        return true;
    }

    public static boolean placeWithRandomHeight(World world, Random random, BlockPos pos, EnumFacing facing) {
        int height;
        if (DripleafPlacement.headState(world, pos, facing) == null || DripleafPlacement.stemState(world, pos, facing) == null || !DripleafPlacement.isBigDripleafGround(world.func_180495_p(pos.func_177977_b()))) {
            return false;
        }
        int desiredHeight = 2 + random.nextInt(4);
        for (height = 0; height < desiredHeight && DripleafPlacement.canReplace(world, pos.func_177981_b(height)); ++height) {
        }
        if (height == 0) {
            return false;
        }
        for (int y = 0; y < height - 1; ++y) {
            BlockPos stemPos = pos.func_177981_b(y);
            world.func_180501_a(stemPos, DripleafPlacement.stemState(world, stemPos, facing), 3);
        }
        BlockPos headPos = pos.func_177981_b(height - 1);
        world.func_180501_a(headPos, DripleafPlacement.headState(world, headPos, facing), 3);
        return true;
    }

    public static boolean growHead(World world, BlockPos headPos, EnumFacing facing) {
        if (!FFDLushCaveBlockProvider.get().isBigDripleaf(world.func_180495_p(headPos)) || !DripleafPlacement.canReplace(world, headPos.func_177984_a())) {
            return false;
        }
        IBlockState stem = DripleafPlacement.stemState(world, headPos, facing);
        IBlockState head = DripleafPlacement.headState(world, headPos.func_177984_a(), facing);
        if (stem == null || head == null) {
            return false;
        }
        world.func_180501_a(headPos, stem, 2);
        world.func_180501_a(headPos.func_177984_a(), head, 3);
        return true;
    }

    public static IBlockState stemState(World world, BlockPos pos, EnumFacing facing) {
        return FFDLushCaveBlockProvider.get().bigDripleafStem(facing, WaterloggedBlockApi.containsWater((IBlockAccess)world, pos));
    }

    public static IBlockState headState(World world, BlockPos pos, EnumFacing facing) {
        return FFDLushCaveBlockProvider.get().bigDripleaf(facing, WaterloggedBlockApi.containsWater((IBlockAccess)world, pos));
    }
}

