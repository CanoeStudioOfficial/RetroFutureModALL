package com.canoestudio.retrofuturetrailsandtales.block;

import com.canoestudio.retrofuturetrailsandtales.TrailsSounds;
import com.canoestudio.retrofuturetrailsandtales.tile.TrailsHangingSignTileEntity;
import net.minecraft.block.Block;
import net.minecraft.block.BlockHorizontal;
import net.minecraft.block.BlockSign;
import net.minecraft.block.BlockStandingSign;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public abstract class TrailsHangingSignBlock extends BlockSign {
    public static final PropertyBool ATTACHED =
            PropertyBool.create("attached");
    public static final PropertyDirection FACING =
            BlockHorizontal.FACING;
    private static final AxisAlignedBB BOARD =
            new AxisAlignedBB(0.0625D, 0.0D, 0.4375D,
                    0.9375D, 0.625D, 0.5625D);
    private static final AxisAlignedBB BEAM =
            new AxisAlignedBB(0.0D, 0.875D, 0.375D,
                    1.0D, 1.0D, 0.625D);
    protected TrailsHangingSignBlock(SoundType sound) {
        super();
        setSoundType(sound);
        setHardness(1.0F);
    }

    public abstract boolean isWall();

    @Override
    public IBlockState getActualState(IBlockState state, IBlockAccess world,
                                      BlockPos pos) {
        if (isWall()) {
            return state;
        }
        TileEntity tile = world.getTileEntity(pos);
        return state.withProperty(ATTACHED,
                tile instanceof TrailsHangingSignTileEntity
                        && ((TrailsHangingSignTileEntity) tile)
                                .isAttached());
    }

    @Override
    public IBlockState getStateFromMeta(int meta) {
        return isWall() ? getDefaultState().withProperty(FACING,
                EnumFacing.byHorizontalIndex(meta & 3))
                : getDefaultState().withProperty(
                        BlockStandingSign.ROTATION, meta & 15);
    }

    @Override
    public int getMetaFromState(IBlockState state) {
        return isWall() ? state.getValue(FACING).getHorizontalIndex()
                : state.getValue(BlockStandingSign.ROTATION);
    }

    @Override
    public IBlockState getStateForPlacement(World world, BlockPos pos,
                                            EnumFacing face, float hitX,
                                            float hitY, float hitZ, int meta,
                                            EntityLivingBase placer,
                                            EnumHand hand) {
        return isWall() ? getDefaultState().withProperty(FACING, face)
                : getDefaultState().withProperty(
                        BlockStandingSign.ROTATION,
                        Math.round(placer.rotationYaw * 16.0F / 360.0F)
                                & 15);
    }

    @Override
    public boolean canPlaceBlockAt(World world, BlockPos pos) {
        if (isWall()) {
            for (EnumFacing side : EnumFacing.Plane.HORIZONTAL) {
                BlockPos support = pos.offset(side);
                if (world.getBlockState(support).isSideSolid(world, support,
                        side.getOpposite())) {
                    return true;
                }
            }
            return false;
        }
        BlockPos above = pos.up();
        return world.getBlockState(above).isSideSolid(world, above,
                EnumFacing.DOWN)
                || world.getBlockState(above).getBlock()
                        instanceof TrailsHangingSignBlock;
    }

    @Override
    public TileEntity createNewTileEntity(World world, int meta) {
        return new TrailsHangingSignTileEntity();
    }

    @Override
    public void neighborChanged(IBlockState state, World world, BlockPos pos,
                                Block neighbor, BlockPos fromPos) {
        if (!world.isRemote && !canPlaceBlockAt(world, pos)) {
            dropBlockAsItem(world, pos, state, 0);
            world.setBlockToAir(pos);
        }
    }

    @Override
    public boolean onBlockActivated(World world, BlockPos pos, IBlockState state,
                                    EntityPlayer player, EnumHand hand,
                                    EnumFacing side, float hitX, float hitY,
                                    float hitZ) {
        if (!world.isRemote) {
            TileEntity tile = world.getTileEntity(pos);
            if (tile instanceof TrailsHangingSignTileEntity) {
                player.openEditSign((TrailsHangingSignTileEntity) tile);
            }
        }
        return true;
    }

    @Override
    public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess world,
                                        BlockPos pos) {
        if (isWall()) {
            return EnumFacing.Axis.Z == state.getValue(FACING).getAxis()
                    ? BOARD.union(BEAM)
                    : new AxisAlignedBB(BEAM.minZ, BEAM.minY, BEAM.minX,
                            BEAM.maxZ, BEAM.maxY, BEAM.maxX)
                            .union(new AxisAlignedBB(BOARD.minZ, BOARD.minY,
                                    BOARD.minX, BOARD.maxZ, BOARD.maxY,
                                    BOARD.maxX));
        }
        return BOARD.union(BEAM);
    }

    @Override
    public ItemStack getPickBlock(IBlockState state, RayTraceResult target,
                                  World world, BlockPos pos,
                                  EntityPlayer player) {
        Item item = Item.getItemFromBlock(this);
        return item == null ? ItemStack.EMPTY : new ItemStack(item);
    }

    @Override
    public EnumBlockRenderType getRenderType(IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }

    @Override
    public BlockRenderLayer getRenderLayer() {
        return BlockRenderLayer.CUTOUT;
    }

    public static final class Ceiling extends TrailsHangingSignBlock {
        public Ceiling(SoundType sound) {
            super(sound);
            setDefaultState(blockState.getBaseState()
                    .withProperty(BlockStandingSign.ROTATION, 8)
                    .withProperty(ATTACHED, false));
        }

        @Override
        protected BlockStateContainer createBlockState() {
            return new BlockStateContainer(this,
                    BlockStandingSign.ROTATION, ATTACHED);
        }

        @Override
        public boolean isWall() {
            return false;
        }
    }

    public static final class Wall extends TrailsHangingSignBlock {
        public Wall(SoundType sound) {
            super(sound);
            setDefaultState(blockState.getBaseState()
                    .withProperty(FACING, EnumFacing.NORTH));
        }

        @Override
        protected BlockStateContainer createBlockState() {
            return new BlockStateContainer(this, FACING);
        }

        @Override
        public boolean isWall() {
            return true;
        }
    }
}
