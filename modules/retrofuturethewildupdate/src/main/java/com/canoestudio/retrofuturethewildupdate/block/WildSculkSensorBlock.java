package com.canoestudio.retrofuturethewildupdate.block;

import java.util.Locale;
import java.util.Random;

import com.canoestudio.retrofuturecore.api.IWaterloggableBlock;
import com.canoestudio.retrofuturecore.api.WaterloggedBlockApi;
import com.canoestudio.retrofuturethewildupdate.WildSounds;
import com.canoestudio.retrofuturethewildupdate.tile.WildSculkSensorTileEntity;
import net.minecraft.block.Block;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.IStringSerializable;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.Mirror;
import net.minecraft.util.NonNullList;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.Explosion;
import net.minecraftforge.common.property.ExtendedBlockState;

public abstract class WildSculkSensorBlock extends Block
        implements IWaterloggableBlock {
    public static final PropertyEnum<Phase> PHASE =
            PropertyEnum.create("sculk_sensor_phase", Phase.class);
    public static final PropertyDirection FACING =
            PropertyDirection.create("facing", EnumFacing.Plane.HORIZONTAL);
    private static final AxisAlignedBB SHAPE =
            new AxisAlignedBB(0.0D, 0.0D, 0.0D, 1.0D, 0.5D, 1.0D);
    protected WildSculkSensorBlock() {
        super(Material.GROUND, MapColor.CYAN);
        setHardness(1.5F);
        setResistance(2.5F);
        setLightOpacity(0);
        setSoundType(WildSounds.SCULK_SENSOR);
        setDefaultState(blockState.getBaseState()
                .withProperty(PHASE, Phase.INACTIVE)
                .withProperty(WATERLOGGED, false));
        setHarvestLevel("hoe", 0);
    }

    public abstract boolean isCalibrated();

    @Override
    public IBlockState getStateFromMeta(int meta) {
        IBlockState state = getDefaultState().withProperty(PHASE,
                Phase.read(meta & 3));
        return isCalibrated() ? state.withProperty(FACING,
                EnumFacing.byHorizontalIndex(meta >> 2 & 3)) : state;
    }

    @Override
    public int getMetaFromState(IBlockState state) {
        int phase = state.getValue(PHASE).ordinal();
        return isCalibrated()
                ? phase | state.getValue(FACING).getHorizontalIndex() << 2
                : phase;
    }

    @Override
    public IBlockState getStateForPlacement(World world, BlockPos pos,
                                            EnumFacing face, float hitX,
                                            float hitY, float hitZ, int meta,
                                            EntityLivingBase placer,
                                            EnumHand hand) {
        IBlockState state = getDefaultState();
        if (isCalibrated()) {
            state = state.withProperty(FACING,
                    placer.getHorizontalFacing().getOpposite());
        }
        return state.withProperty(WATERLOGGED,
                WaterloggedBlockApi.containsWater(world, pos));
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
        return false;
    }

    @Override
    public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess world,
                                        BlockPos pos) {
        return SHAPE;
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(IBlockState state,
                                                  IBlockAccess world, BlockPos pos) {
        return SHAPE;
    }

    @Override
    public BlockFaceShape getBlockFaceShape(IBlockAccess world,
                                            IBlockState state, BlockPos pos,
                                            EnumFacing face) {
        return face == EnumFacing.DOWN
                ? BlockFaceShape.SOLID : BlockFaceShape.UNDEFINED;
    }

    @Override
    public boolean hasTileEntity(IBlockState state) {
        return true;
    }

    @Override
    public int getLightValue(IBlockState state) {
        return state.getValue(PHASE) == Phase.ACTIVE ? 1 : 0;
    }

    @Override
    public IBlockState withRotation(IBlockState state, Rotation rotation) {
        return isCalibrated()
                ? state.withProperty(FACING,
                rotation.rotate(state.getValue(FACING)))
                : state;
    }

    @Override
    public IBlockState withMirror(IBlockState state, Mirror mirror) {
        return isCalibrated()
                ? state.withProperty(FACING,
                mirror.mirror(state.getValue(FACING)))
                : state;
    }

    @Override
    public void updateTick(World world, BlockPos pos, IBlockState state,
                           Random random) {
        if (!world.isRemote && state.getValue(PHASE)
                == Phase.COOLDOWN) {
            world.setBlockState(pos, state.withProperty(PHASE, Phase.INACTIVE), 3);
        }
        if (WaterloggedBlockApi.isWaterlogged(world, pos)) {
            WaterloggedBlockApi.updateTick(world, pos,
                    world.getBlockState(pos));
        }
    }

    @Override
    public TileEntity createTileEntity(World world, IBlockState state) {
        return new WildSculkSensorTileEntity();
    }

    @Override
    public void onEntityWalk(World world, BlockPos pos, Entity entity) {
        if (world.isRemote) {
            return;
        }
        TileEntity tile = world.getTileEntity(pos);
        if (tile instanceof WildSculkSensorTileEntity) {
            ((WildSculkSensorTileEntity) tile).onStep(entity);
        }
    }

    @Override
    public int getWeakPower(IBlockState state, IBlockAccess world, BlockPos pos,
                            EnumFacing side) {
        if (isCalibrated() && side == state.getValue(FACING)) {
            return 0;
        }
        return power(world, pos, state);
    }

    @Override
    public int getStrongPower(IBlockState state, IBlockAccess world, BlockPos pos,
                              EnumFacing side) {
        return side == EnumFacing.UP ? power(world, pos, state) : 0;
    }

    @Override
    public boolean canProvidePower(IBlockState state) {
        return true;
    }

    @Override
    public boolean hasComparatorInputOverride(IBlockState state) {
        return true;
    }

    @Override
    public boolean canSilkHarvest(World world, BlockPos pos,
                                  IBlockState state, EntityPlayer player) {
        return true;
    }

    @Override
    public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world,
                         BlockPos pos, IBlockState state, int fortune) {
    }

    @Override
    public int getExpDrop(IBlockState state, IBlockAccess world, BlockPos pos,
                          int fortune) {
        return 5;
    }

    @Override
    public void breakBlock(World world, BlockPos pos, IBlockState state) {
        if (!world.isRemote && state.getValue(PHASE) == Phase.ACTIVE) {
            world.notifyNeighborsOfStateChange(pos.down(), this, false);
        }
        super.breakBlock(world, pos, state);
    }

    public static final PropertyBool WATERLOGGED =
            WaterloggedBlockApi.UNIVERSAL_WATERLOGGED;

    @Override
    public IBlockState getExtendedState(IBlockState state, IBlockAccess world,
                                        BlockPos pos) {
        return WaterloggedBlockApi.getExtendedState(state, world, pos);
    }

    @Override
    public Material getMaterial(IBlockState state) {
        return isWaterloggedState(state)
                ? Material.WATER : super.getMaterial(state);
    }

    @Override
    public boolean isWaterloggedState(IBlockState state) {
        return state.getBlock() instanceof WildSculkSensorBlock
                && state.getValue(WATERLOGGED);
    }

    @Override
    public IBlockState setWaterloggedState(IBlockState state,
                                           boolean waterlogged) {
        return state.withProperty(WATERLOGGED, waterlogged);
    }

    @Override
    public void onBlockAdded(World world, BlockPos pos, IBlockState state) {
        WaterloggedBlockApi.onBlockAdded(world, pos, this);
    }

    @Override
    public void neighborChanged(IBlockState state, World world, BlockPos pos,
                                Block block, BlockPos fromPos) {
        WaterloggedBlockApi.onNeighborChanged(world, pos, this);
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
                                Explosion explosion) {
        WaterloggedBlockApi.restoreFluid(world, pos,
                world.getBlockState(pos), 3);
        onExplosionDestroy(world, pos, explosion);
    }

    @Override
    public BlockRenderLayer getRenderLayer() {
        return BlockRenderLayer.CUTOUT;
    }

    @Override
    public boolean canRenderInLayer(IBlockState state, BlockRenderLayer layer) {
        return layer == BlockRenderLayer.CUTOUT
                || layer == BlockRenderLayer.TRANSLUCENT
                && isWaterloggedState(state);
    }

    @Override
    public int getComparatorInputOverride(IBlockState state, World world,
                                          BlockPos pos) {
        TileEntity tile = world.getTileEntity(pos);
        return tile instanceof WildSculkSensorTileEntity
                ? ((WildSculkSensorTileEntity) tile).getComparatorPower() : 0;
    }

    private static int power(IBlockAccess world, BlockPos pos, IBlockState state) {
        if (state.getValue(PHASE) != Phase.ACTIVE) {
            return 0;
        }
        TileEntity tile = world.getTileEntity(pos);
        return tile instanceof WildSculkSensorTileEntity
                ? ((WildSculkSensorTileEntity) tile).getRedstonePower() : 0;
    }

    public static final class Normal extends WildSculkSensorBlock {
        public Normal() {
            setDefaultState(blockState.getBaseState()
                    .withProperty(PHASE, Phase.INACTIVE)
                    .withProperty(WATERLOGGED, false));
        }

        @Override
        protected BlockStateContainer createBlockState() {
            return new ExtendedBlockState(this,
                    new net.minecraft.block.properties.IProperty<?>[] {
                            PHASE, WATERLOGGED
                    },
                    WaterloggedBlockApi.extendedProperties());
        }

        @Override
        public boolean isCalibrated() {
            return false;
        }
    }

    public static final class Calibrated extends WildSculkSensorBlock {
        public Calibrated() {
            setDefaultState(blockState.getBaseState()
                    .withProperty(PHASE, Phase.INACTIVE)
                    .withProperty(FACING, EnumFacing.NORTH)
                    .withProperty(WATERLOGGED, false));
        }

        @Override
        protected BlockStateContainer createBlockState() {
            return new ExtendedBlockState(this,
                    new net.minecraft.block.properties.IProperty<?>[] {
                            FACING, PHASE, WATERLOGGED
                    },
                    WaterloggedBlockApi.extendedProperties());
        }

        @Override
        public boolean isCalibrated() {
            return true;
        }
    }

    public enum Phase implements IStringSerializable {
        INACTIVE,
        ACTIVE,
        COOLDOWN;

        @Override
        public String getName() {
            return name().toLowerCase(Locale.ROOT);
        }

        private static Phase read(int metadata) {
            return metadata == 1 ? ACTIVE : metadata == 2 ? COOLDOWN : INACTIVE;
        }
    }
}
