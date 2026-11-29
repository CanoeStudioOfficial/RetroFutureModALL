package com.canoestudio.retrofuturethewildupdate.block;

import java.util.Random;

import com.canoestudio.retrofuturecore.api.WaterloggedBlockApi;
import com.canoestudio.retrofuturethewildupdate.WildSounds;
import com.canoestudio.retrofuturethewildupdate.common.entity.EntityTadpole;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public final class WildFrogspawnBlock extends Block {
    private static final AxisAlignedBB SHAPE =
            new AxisAlignedBB(0.0D, 0.0D, 0.0D, 1.0D, 0.09375D, 1.0D);

    public WildFrogspawnBlock() {
        super(Material.WATER);
        setHardness(0.0F);
        setLightOpacity(0);
        setSoundType(WildSounds.FROGSPAWN);
    }

    private static boolean canStay(World world, BlockPos pos) {
        return WaterloggedBlockApi.isWaterSource(world, pos.down());
    }

    @Override
    public boolean canPlaceBlockAt(World world, BlockPos pos) {
        return world.isAirBlock(pos) && canStay(world, pos);
    }

    @Override
    public void onBlockAdded(World world, BlockPos pos, IBlockState state) {
        if (!world.isRemote) {
            world.scheduleUpdate(pos, this, 3600 + world.rand.nextInt(8400));
        }
    }

    @Override
    public void neighborChanged(IBlockState state, World world, BlockPos pos,
                                Block blockIn, BlockPos fromPos) {
        if (!world.isRemote && !canStay(world, pos)) {
            world.destroyBlock(pos, false);
        }
    }

    @Override
    public void updateTick(World world, BlockPos pos, IBlockState state, Random random) {
        boolean hatch = canStay(world, pos);
        world.destroyBlock(pos, false);
        if (!hatch) {
            return;
        }
        world.playSound(null, pos, WildSounds.FROGSPAWN_HATCH,
                SoundCategory.BLOCKS, 1.0F, 1.0F);
        int count = 2 + random.nextInt(4);
        for (int index = 0; index < count; index++) {
            EntityTadpole tadpole = new EntityTadpole(world);
            double x = pos.getX() + MathHelper.clamp(random.nextDouble(),
                    0.2D, 0.7999999970197678D);
            double z = pos.getZ() + MathHelper.clamp(random.nextDouble(),
                    0.2D, 0.7999999970197678D);
            tadpole.setLocationAndAngles(x, pos.getY() - 0.5D, z,
                    1 + random.nextInt(360), 0.0F);
            tadpole.enablePersistence();
            world.spawnEntity(tadpole);
        }
    }

    @Override
    public void onEntityCollision(World world, BlockPos pos, IBlockState state,
                                  Entity entity) {
        if (!world.isRemote && entity instanceof EntityFallingBlock) {
            world.destroyBlock(pos, false);
        }
    }

    @Override
    public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess source,
                                        BlockPos pos) {
        return SHAPE;
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(IBlockState state,
                                                  IBlockAccess world, BlockPos pos) {
        return NULL_AABB;
    }

    @Override
    public boolean isFullCube(IBlockState state) {
        return false;
    }

    @Override
    public boolean isOpaqueCube(IBlockState state) {
        return false;
    }

    @Override
    public boolean isPassable(IBlockAccess world, BlockPos pos) {
        return true;
    }

    @Override
    protected boolean canSilkHarvest() {
        return false;
    }

    @Override
    public BlockRenderLayer getRenderLayer() {
        return BlockRenderLayer.CUTOUT;
    }

    @Override
    public Item getItemDropped(IBlockState state, Random random, int fortune) {
        return Items.AIR;
    }
}
