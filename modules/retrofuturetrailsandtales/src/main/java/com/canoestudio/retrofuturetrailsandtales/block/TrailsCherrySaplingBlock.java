package com.canoestudio.retrofuturetrailsandtales.block;

import java.util.Random;

import com.canoestudio.retrofuturecore.common.worldgen.BeeNestTreeGeneration;
import com.canoestudio.retrofuturecore.common.worldgen.RFCLushCaveBlockProvider;
import com.canoestudio.retrofuturetrailsandtales.world.WorldGenTrailsCherryTree;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.IGrowable;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.event.terraingen.TerrainGen;

public final class TrailsCherrySaplingBlock extends BlockBush
        implements IGrowable {
    public static final PropertyBool READY = PropertyBool.create("ready");
    private static final AxisAlignedBB SHAPE =
            new AxisAlignedBB(0.1D, 0.0D, 0.1D, 0.9D, 0.8D, 0.9D);

    public TrailsCherrySaplingBlock() {
        setDefaultState(blockState.getBaseState()
                .withProperty(READY, false));
    }

    @Override
    public AxisAlignedBB getBoundingBox(IBlockState state,
                                        IBlockAccess world, BlockPos pos) {
        return SHAPE;
    }

    @Override
    protected boolean canSustainBush(IBlockState state) {
        return super.canSustainBush(state)
                || RFCLushCaveBlockProvider.get().isMossBlock(state)
                || RFCLushCaveBlockProvider.get().isRootedDirt(state);
    }

    @Override
    public boolean canBlockStay(World world, BlockPos pos,
                                IBlockState state) {
        return canSustainBush(world.getBlockState(pos.down()))
                || super.canBlockStay(world, pos, state);
    }

    @Override
    public void updateTick(World world, BlockPos pos, IBlockState state,
                           Random random) {
        super.updateTick(world, pos, state, random);
        if (!world.isRemote && world.getBlockState(pos) == state
                && world.getLightFromNeighbors(pos.up()) >= 9
                && random.nextInt(7) == 0) {
            grow(world, random, pos, state);
        }
    }

    @Override
    public boolean canGrow(World world, BlockPos pos, IBlockState state,
                           boolean client) {
        return true;
    }

    @Override
    public boolean canUseBonemeal(World world, Random random, BlockPos pos,
                                  IBlockState state) {
        return random.nextFloat() < 0.45F;
    }

    @Override
    public void grow(World world, Random random, BlockPos pos,
                     IBlockState state) {
        if (!state.getValue(READY)) {
            world.setBlockState(pos, state.withProperty(READY, true), 4);
        } else if (TerrainGen.saplingGrowTree(world, random, pos)) {
            BeeNestTreeGeneration.generateSapling(
                    WorldGenTrailsCherryTree.INSTANCE, world, random, pos);
        }
    }

    @Override
    protected BlockStateContainer createBlockState() {
        return new BlockStateContainer(this, READY);
    }

    @Override
    public IBlockState getStateFromMeta(int meta) {
        return getDefaultState().withProperty(READY, (meta & 1) != 0);
    }

    @Override
    public int getMetaFromState(IBlockState state) {
        return state.getValue(READY) ? 1 : 0;
    }
}
