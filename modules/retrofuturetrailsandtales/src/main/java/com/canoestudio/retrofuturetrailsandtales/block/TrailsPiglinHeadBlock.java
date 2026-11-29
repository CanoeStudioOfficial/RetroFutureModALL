package com.canoestudio.retrofuturetrailsandtales.block;

import java.util.Random;

import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

import com.canoestudio.retrofuturetrailsandtales.TrailsItems;
import com.canoestudio.retrofuturetrailsandtales.tile
        .TrailsPiglinHeadTileEntity;

public final class TrailsPiglinHeadBlock extends BlockContainer {
    public static final PropertyDirection FACING =
            PropertyDirection.create("facing",
                    face -> face != EnumFacing.DOWN);
    private static final AxisAlignedBB FLOOR =
            new AxisAlignedBB(0.1875D, 0.0D, 0.1875D,
                    0.8125D, 0.5D, 0.8125D);
    private static final AxisAlignedBB NORTH =
            new AxisAlignedBB(0.1875D, 0.25D, 0.5D,
                    0.8125D, 0.75D, 1.0D);
    private static final AxisAlignedBB SOUTH =
            new AxisAlignedBB(0.1875D, 0.25D, 0.0D,
                    0.8125D, 0.75D, 0.5D);
    private static final AxisAlignedBB WEST =
            new AxisAlignedBB(0.5D, 0.25D, 0.1875D,
                    1.0D, 0.75D, 0.8125D);
    private static final AxisAlignedBB EAST =
            new AxisAlignedBB(0.0D, 0.25D, 0.1875D,
                    0.5D, 0.75D, 0.8125D);

    public TrailsPiglinHeadBlock() {
        super(Material.CIRCUITS);
        setHardness(1.0F);
        setDefaultState(blockState.getBaseState()
                .withProperty(FACING, EnumFacing.UP));
    }

    @Override
    protected BlockStateContainer createBlockState() {
        return new BlockStateContainer(this, FACING);
    }

    @Override
    public IBlockState getStateFromMeta(int meta) {
        EnumFacing face = EnumFacing.byIndex(meta & 7);
        return getDefaultState().withProperty(FACING,
                face == EnumFacing.DOWN ? EnumFacing.UP : face);
    }

    @Override
    public int getMetaFromState(IBlockState state) {
        return state.getValue(FACING).getIndex();
    }

    @Override
    public IBlockState getStateForPlacement(
            World world, BlockPos pos, EnumFacing face,
            float hitX, float hitY, float hitZ, int meta,
            EntityLivingBase placer,
            net.minecraft.util.EnumHand hand) {
        return getDefaultState().withProperty(FACING,
                face == EnumFacing.DOWN ? EnumFacing.UP : face);
    }

    @Override
    public IBlockState withRotation(IBlockState state,
                                    Rotation rotation) {
        return state.withProperty(FACING,
                rotation.rotate(state.getValue(FACING)));
    }

    @Override
    public IBlockState withMirror(IBlockState state,
                                  Mirror mirror) {
        return state.withProperty(FACING,
                mirror.mirror(state.getValue(FACING)));
    }

    @Override
    public AxisAlignedBB getBoundingBox(IBlockState state,
                                        IBlockAccess world,
                                        BlockPos pos) {
        switch (state.getValue(FACING)) {
            case NORTH: return NORTH;
            case SOUTH: return SOUTH;
            case WEST: return WEST;
            case EAST: return EAST;
            default: return FLOOR;
        }
    }

    @Override
    public boolean isOpaqueCube(IBlockState state) {
        return false;
    }

    @Override
    public boolean isFullCube(IBlockState state) {
        return false;
    }

    @Override
    public BlockFaceShape getBlockFaceShape(IBlockAccess world,
                                            IBlockState state,
                                            BlockPos pos,
                                            EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }

    @Override
    public EnumBlockRenderType getRenderType(IBlockState state) {
        return EnumBlockRenderType.ENTITYBLOCK_ANIMATED;
    }

    @Override
    public TileEntity createNewTileEntity(World world, int meta) {
        return new TrailsPiglinHeadTileEntity();
    }

    @Override
    public Item getItemDropped(IBlockState state, Random random,
                               int fortune) {
        return TrailsItems.PIGLIN_HEAD;
    }
}
