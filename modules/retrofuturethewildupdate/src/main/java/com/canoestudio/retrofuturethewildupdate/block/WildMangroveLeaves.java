package com.canoestudio.retrofuturethewildupdate.block;

import java.util.Collections;
import java.util.List;
import java.util.Random;

import com.canoestudio.retrofuturecore.api.IWaterloggableBlock;
import com.canoestudio.retrofuturecore.api.WaterloggedBlockApi;
import com.canoestudio.retrofuturethewildupdate.WildBlocks;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.IGrowable;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.property.ExtendedBlockState;

public final class WildMangroveLeaves extends BlockLeaves
        implements IGrowable, IWaterloggableBlock {
    public static final PropertyBool WATERLOGGED =
            PropertyBool.create("waterlogged");
    private static final int[] STICK_DROP_DENOMINATORS =
            {50, 45, 40, 30, 10};

    public WildMangroveLeaves() {
        leavesFancy = true;
        setHardness(0.2F);
        setSoundType(SoundType.PLANT);
        setDefaultState(blockState.getBaseState()
                .withProperty(DECAYABLE, true)
                .withProperty(CHECK_DECAY, true)
                .withProperty(WATERLOGGED, false));
    }

    @Override
    protected BlockStateContainer createBlockState() {
        return new ExtendedBlockState(this,
                new IProperty<?>[] {DECAYABLE, CHECK_DECAY, WATERLOGGED},
                WaterloggedBlockApi.extendedProperties());
    }

    @Override
    public IBlockState getExtendedState(IBlockState state, IBlockAccess world,
                                        BlockPos pos) {
        return WaterloggedBlockApi.getExtendedState(state, world, pos);
    }

    @Override
    public IBlockState getStateFromMeta(int meta) {
        return getDefaultState()
                .withProperty(DECAYABLE, (meta & 1) == 0)
                .withProperty(CHECK_DECAY, (meta & 2) == 0)
                .withProperty(WATERLOGGED, (meta & 4) != 0);
    }

    @Override
    public int getMetaFromState(IBlockState state) {
        return (!state.getValue(DECAYABLE) ? 1 : 0)
                | (!state.getValue(CHECK_DECAY) ? 2 : 0)
                | (state.getValue(WATERLOGGED) ? 4 : 0);
    }

    @Override
    public IBlockState getStateForPlacement(World world, BlockPos pos,
                                            EnumFacing facing, float hitX,
                                            float hitY, float hitZ, int meta,
                                            EntityLivingBase placer) {
        return getStateFromMeta(meta)
                .withProperty(DECAYABLE, false)
                .withProperty(CHECK_DECAY, false)
                .withProperty(WATERLOGGED,
                        WaterloggedBlockApi.isWaterSource(world, pos));
    }

    @Override
    public Material getMaterial(IBlockState state) {
        return isWaterloggedState(state)
                ? Material.WATER : super.getMaterial(state);
    }

    @Override
    public boolean isWaterloggedState(IBlockState state) {
        return state.getBlock() == this && state.getValue(WATERLOGGED);
    }

    @Override
    public IBlockState setWaterloggedState(IBlockState state,
                                           boolean waterlogged) {
        return state.withProperty(WATERLOGGED, waterlogged);
    }

    @Override
    public void onBlockAdded(World world, BlockPos pos, IBlockState state) {
        super.onBlockAdded(world, pos, state);
        WaterloggedBlockApi.onBlockAdded(world, pos, this);
    }

    @Override
    public void neighborChanged(IBlockState state, World world, BlockPos pos,
                                net.minecraft.block.Block block,
                                BlockPos fromPos) {
        super.neighborChanged(state, world, pos, block, fromPos);
        WaterloggedBlockApi.onNeighborChanged(world, pos, this);
    }

    @Override
    public void updateTick(World world, BlockPos pos, IBlockState state,
                           Random random) {
        super.updateTick(world, pos, state, random);
        IBlockState current = world.getBlockState(pos);
        if (current.getBlock() == this
                && isWaterloggedState(current)) {
            WaterloggedBlockApi.updateTick(world, pos, current);
        }
    }

    @Override
    public boolean canGrow(World world, BlockPos pos, IBlockState state,
                           boolean client) {
        return world.isAirBlock(pos.down());
    }

    @Override
    public boolean canUseBonemeal(World world, Random random, BlockPos pos,
                                  IBlockState state) {
        return true;
    }

    @Override
    public void grow(World world, Random random, BlockPos pos,
                     IBlockState state) {
        if (world.isAirBlock(pos.down())) {
            world.setBlockState(pos.down(),
                    WildMangrovePropagule.hanging(0, false), 3);
        }
    }

    @Override
    public boolean removedByPlayer(IBlockState state, World world,
                                   BlockPos pos, EntityPlayer player,
                                   boolean willHarvest) {
        onBlockHarvested(world, pos, state, player);
        return WaterloggedBlockApi.restoreFluid(world, pos, state,
                world.isRemote ? 11 : 3);
    }

    @Override
    public void onBlockExploded(World world, BlockPos pos,
                                net.minecraft.world.Explosion explosion) {
        IBlockState state = world.getBlockState(pos);
        dropBlockAsItem(world, pos, state, 0);
        WaterloggedBlockApi.restoreFluid(world, pos, state, 3);
        onExplosionDestroy(world, pos, explosion);
    }

    @Override
    public BlockPlanks.EnumType getWoodType(int meta) {
        return BlockPlanks.EnumType.OAK;
    }

    @Override
    public Item getItemDropped(IBlockState state, Random random, int fortune) {
        return Item.getItemFromBlock(WildBlocks.MANGROVE_PROPAGULE);
    }

    @Override
    protected int getSaplingDropChance(IBlockState state) {
        return 20;
    }

    @Override
    public BlockRenderLayer getRenderLayer() {
        return BlockRenderLayer.CUTOUT_MIPPED;
    }

    @Override
    public boolean canRenderInLayer(IBlockState state, BlockRenderLayer layer) {
        return layer == BlockRenderLayer.CUTOUT_MIPPED
                || isWaterloggedState(state)
                && layer == BlockRenderLayer.TRANSLUCENT;
    }

    @Override
    public Vec3d modifyAcceleration(World world, BlockPos pos, Entity entity,
                                    Vec3d motion) {
        return WaterloggedBlockApi.modifyAcceleration(world, pos, entity,
                motion);
    }

    @Override
    public boolean isOpaqueCube(IBlockState state) {
        return false;
    }

    @Override
    public List<ItemStack> onSheared(ItemStack item, IBlockAccess world,
                                     BlockPos pos, int fortune) {
        return Collections.singletonList(new ItemStack(this));
    }

    @Override
    public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world,
                         BlockPos pos, IBlockState state, int fortune) {
        super.getDrops(drops, world, pos, state, fortune);
        Random random = world instanceof World
                ? ((World) world).rand : new Random();
        int denominator = STICK_DROP_DENOMINATORS[
                Math.min(fortune, STICK_DROP_DENOMINATORS.length - 1)];
        if (random.nextInt(denominator) == 0) {
            drops.add(new ItemStack(Items.STICK, 1 + random.nextInt(2)));
        }
    }
}
