package com.canoestudio.retrofuturetrailsandtales.block;

import java.util.Random;

import com.canoestudio.retrofuturetrailsandtales.TrailsSounds;
import com.canoestudio.retrofuturetrailsandtales.common.entity.EntitySniffer;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public final class TrailsSnifferEggBlock extends Block {
    public static final PropertyInteger HATCH =
            PropertyInteger.create("hatch", 0, 2);
    private static final AxisAlignedBB SHAPE =
            new AxisAlignedBB(0.0625D, 0.0D, 0.125D,
                    0.9375D, 1.0D, 0.875D);

    public TrailsSnifferEggBlock() {
        super(Material.GROUND);
        setSoundType(SoundType.GROUND);
        setHardness(0.5F);
        setLightOpacity(0);
        setDefaultState(blockState.getBaseState().withProperty(HATCH, 0));
        setTickRandomly(true);
    }

    @Override
    protected BlockStateContainer createBlockState() {
        return new BlockStateContainer(this, HATCH);
    }

    @Override
    public IBlockState getStateFromMeta(int meta) {
        return getDefaultState().withProperty(HATCH, Math.min(meta, 2));
    }

    @Override
    public int getMetaFromState(IBlockState state) {
        return state.getValue(HATCH);
    }

    @Override
    public void onBlockAdded(World world, BlockPos pos, IBlockState state) {
        if (!world.isRemote) {
            scheduleHatch(world, pos, isBoosted(world, pos));
        }
    }

    @Override
    public void updateTick(World world, BlockPos pos, IBlockState state,
                           Random random) {
        if (world.isRemote || state.getBlock() != this) {
            return;
        }
        int hatch = state.getValue(HATCH);
        float pitch = 0.9F + random.nextFloat() * 0.2F;
        if (hatch < 2) {
            world.playSound(null, pos, TrailsSounds.SNIFFER_EGG_CRACK,
                    SoundCategory.BLOCKS, 0.7F, pitch);
            world.setBlockState(pos, state.withProperty(HATCH, hatch + 1), 2);
            scheduleHatch(world, pos, isBoosted(world, pos));
            return;
        }
        world.playSound(null, pos, TrailsSounds.SNIFFER_EGG_HATCH,
                SoundCategory.BLOCKS, 0.7F, pitch);
        for (int particle = 0; particle < 20; ++particle) {
            world.spawnParticle(EnumParticleTypes.BLOCK_CRACK,
                    pos.getX() + 0.5D, pos.getY() + 0.5D,
                    pos.getZ() + 0.5D,
                    random.nextGaussian() * 0.12D,
                    random.nextGaussian() * 0.12D,
                    random.nextGaussian() * 0.12D,
                    Block.getStateId(state));
        }
        world.setBlockToAir(pos);
        EntitySniffer sniffer = new EntitySniffer(world);
        sniffer.setGrowingAge(-48000);
        sniffer.setLocationAndAngles(pos.getX() + 0.5D, pos.getY() + 0.5D,
                pos.getZ() + 0.5D, random.nextFloat() * 360.0F, 0.0F);
        world.spawnEntity(sniffer);
    }

    private static boolean isBoosted(World world, BlockPos pos) {
        return world.getBlockState(pos.down()).getMaterial()
                == Material.GROUND;
    }

    private void scheduleHatch(World world, BlockPos pos, boolean boosted) {
        world.scheduleUpdate(pos, this, (boosted ? 4000 : 8000)
                + world.rand.nextInt(300));
    }

    @Override
    public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess world,
                                        BlockPos pos) {
        return SHAPE;
    }

    @Override
    public boolean isOpaqueCube(IBlockState state) {
        return false;
    }

    @Override
    public boolean isFullCube(IBlockState state) {
        return false;
    }
}
