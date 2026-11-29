package com.canoestudio.retrofuturetrailsandtales.block;

import java.util.Random;

import javax.annotation.Nullable;

import net.minecraft.block.Block;
import net.minecraft.block.BlockHorizontal;
import net.minecraft.block.BlockSign;
import net.minecraft.block.BlockStandingSign;
import net.minecraft.block.SoundType;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.server.SPacketBlockChange;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

import com.canoestudio.retrofuturecore.api.WaterloggedBlockApi;
import com.canoestudio.retrofuturecore.core.RFCGameplayHooks;
import com.canoestudio.retrofuturecore.common.RFCSignText;
import com.canoestudio.retrofuturecore.common.block.IBlockWoodSign;
import com.canoestudio.retrofuturecore.common.block.IHangingSign;
import com.canoestudio.retrofuturetrailsandtales.Tags;
import com.canoestudio.retrofuturetrailsandtales.item
        .ItemTrailsHangingSign;
import com.canoestudio.retrofuturetrailsandtales.tile
        .TrailsHangingSignTileEntity;

public abstract class TrailsHangingSignBlock extends BlockSign
        implements IBlockWoodSign, IHangingSign {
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
    private static final AxisAlignedBB DIAGONAL =
            new AxisAlignedBB(0.1875D, 0.0D, 0.1875D,
                    0.8125D, 1.0D, 0.8125D);
    private final String woodName;
    private final boolean wall;

    protected TrailsHangingSignBlock(String woodName, SoundType sound,
                                     boolean wall) {
        this.woodName = woodName;
        this.wall = wall;
        setSoundType(sound);
        setHardness(1.0F);
    }

    @Override
    public String getWoodName() {
        return woodName;
    }

    public boolean isWall() {
        return wall;
    }

    @Override
    public int rotationSegment(IBlockState state) {
        return wall ? getMetaFromState(state) * 4
                : getMetaFromState(state);
    }

    public EnumFacing facing(IBlockState state) {
        return EnumFacing.byHorizontalIndex(
                (rotationSegment(state) + 2) / 4 & 3);
    }

    @Override
    public IBlockState getActualState(IBlockState state,
                                      IBlockAccess world,
                                      BlockPos pos) {
        if (wall) {
            return state;
        }
        TileEntity tile = world.getTileEntity(pos);
        return state.withProperty(ATTACHED,
                tile instanceof TrailsHangingSignTileEntity
                        && ((TrailsHangingSignTileEntity) tile)
                        .isAttached());
    }

    @Override
    public IBlockState withRotation(IBlockState state,
                                    Rotation rotation) {
        return wall
                ? state.withProperty(FACING,
                rotation.rotate(state.getValue(FACING)))
                : state.withProperty(BlockStandingSign.ROTATION,
                rotation.rotate(rotationSegment(state), 16));
    }

    @Override
    public IBlockState withMirror(IBlockState state,
                                  Mirror mirror) {
        return wall
                ? state.withProperty(FACING,
                mirror.mirror(state.getValue(FACING)))
                : state.withProperty(BlockStandingSign.ROTATION,
                mirror.mirrorRotation(rotationSegment(state), 16));
    }

    @Override
    public IBlockState getStateFromMeta(int meta) {
        return wall ? getDefaultState().withProperty(FACING,
                EnumFacing.byHorizontalIndex(meta & 3))
                : getDefaultState().withProperty(
                BlockStandingSign.ROTATION, meta & 15);
    }

    @Override
    public int getMetaFromState(IBlockState state) {
        return wall ? state.getValue(FACING).getHorizontalIndex()
                : state.getValue(BlockStandingSign.ROTATION);
    }

    @Override
    public TileEntity createNewTileEntity(World world, int meta) {
        return new TrailsHangingSignTileEntity();
    }

    @Override
    public boolean canPlaceBlockAt(World world, BlockPos pos) {
        return canSurvive(getDefaultState(), world, pos);
    }

    public boolean canSurvive(IBlockState state, World world,
                              BlockPos pos) {
        if (wall) {
            EnumFacing edge = facing(state).rotateYCCW();
            return wallSupport(state, world, pos, edge)
                    || wallSupport(state, world, pos, edge.getOpposite());
        }
        BlockPos above = pos.up();
        IBlockState support = world.getBlockState(above);
        if (support.getBlock() instanceof TrailsHangingSignBlock) {
            return true;
        }
        BlockFaceShape face = support.getBlock().getBlockFaceShape(
                world, support, above, EnumFacing.DOWN);
        if (face == BlockFaceShape.SOLID
                || face == BlockFaceShape.CENTER
                || face == BlockFaceShape.CENTER_BIG) {
            return true;
        }
        AxisAlignedBB bounds = support.getBoundingBox(
                world, above);
        return bounds != null && bounds.minY <= 0.0D
                && bounds.minX <= 0.4375D
                && bounds.maxX >= 0.5625D
                && bounds.minZ <= 0.4375D
                && bounds.maxZ >= 0.5625D;
    }

    public boolean useCenterChain(World world, BlockPos pos,
                                  EnumFacing facingDirection,
                                  boolean sneaking) {
        if (sneaking) {
            return true;
        }
        BlockPos above = pos.up();
        IBlockState support = world.getBlockState(above);
        if (support.getBlock() instanceof TrailsHangingSignBlock) {
            TrailsHangingSignBlock other =
                    (TrailsHangingSignBlock) support.getBlock();
            return (other.rotationSegment(support) & 3) != 0
                    || other.facing(support).getAxis()
                    != facingDirection.getAxis();
        }
        return support.getBlock().getBlockFaceShape(
                world, support, above, EnumFacing.DOWN)
                != BlockFaceShape.SOLID;
    }

    private boolean wallSupport(IBlockState state, World world,
                                BlockPos pos, EnumFacing edge) {
        BlockPos anchor = pos.offset(edge);
        IBlockState support = world.getBlockState(anchor);
        if (support.getBlock() instanceof TrailsHangingSignBlock) {
            TrailsHangingSignBlock other =
                    (TrailsHangingSignBlock) support.getBlock();
            return other.wall
                    && other.facing(support).getAxis()
                    == facing(state).getAxis();
        }
        return support.getBlock().getBlockFaceShape(world, support, anchor,
                edge.getOpposite()) == BlockFaceShape.SOLID;
    }

    @Override
    public void neighborChanged(IBlockState state, World world,
                                BlockPos pos, Block neighbor,
                                BlockPos fromPos) {
        if (!world.isRemote && !canSurvive(state, world, pos)) {
            dropBlockAsItem(world, pos, state, 0);
            RFCGameplayHooks.setBlockToAirRestoringFluid(world, pos);
        } else {
            WaterloggedBlockApi.onNeighborChanged(world, pos, this);
        }
    }

    @Override
    public AxisAlignedBB getBoundingBox(IBlockState state,
                                        IBlockAccess world,
                                        BlockPos pos) {
        AxisAlignedBB board = align(BOARD, state);
        if (wall) {
            return board.union(align(BEAM, state));
        }
        return (rotationSegment(state) & 3) == 0
                ? board : DIAGONAL;
    }

    @Override
    @Nullable
    public AxisAlignedBB getCollisionBoundingBox(
            IBlockState state, IBlockAccess world, BlockPos pos) {
        return wall ? align(BEAM, state) : NULL_AABB;
    }

    @Override
    @Nullable
    public RayTraceResult collisionRayTrace(IBlockState state,
                                            World world,
                                            BlockPos pos,
                                            Vec3d start, Vec3d end) {
        if (!wall) {
            return super.collisionRayTrace(
                    state, world, pos, start, end);
        }
        RayTraceResult beam = rayTrace(
                pos, start, end, align(BEAM, state));
        RayTraceResult board = rayTrace(
                pos, start, end, align(BOARD, state));
        return beam == null || board != null
                && board.hitVec.squareDistanceTo(start)
                < beam.hitVec.squareDistanceTo(start)
                ? board : beam;
    }

    private AxisAlignedBB align(AxisAlignedBB box,
                                IBlockState state) {
        return facing(state).getAxis() == EnumFacing.Axis.Z
                ? box : new AxisAlignedBB(box.minZ, box.minY,
                box.minX, box.maxZ, box.maxY, box.maxX);
    }

    @Override
    public boolean onBlockActivated(World world, BlockPos pos,
                                    IBlockState state,
                                    EntityPlayer player, EnumHand hand,
                                    EnumFacing side, float hitX,
                                    float hitY, float hitZ) {
        if (player.getHeldItem(hand).getItem()
                instanceof ItemTrailsHangingSign
                && (wall
                ? side.getAxis() != facing(state).getAxis()
                : side == EnumFacing.DOWN)) {
            return false;
        }
        if (!world.isRemote
                && world.getTileEntity(pos)
                instanceof TrailsHangingSignTileEntity) {
            TrailsHangingSignTileEntity sign =
                    (TrailsHangingSignTileEntity)
                            world.getTileEntity(pos);
            if (RFCSignText.isWaxed(sign)) {
                world.playSound(null, pos,
                        com.canoestudio.retrofuturetrailsandtales.TrailsSounds
                                .SIGN_WAXED_INTERACT_FAIL,
                        SoundCategory.BLOCKS, 1.0F, 1.0F);
            } else {
                EntityPlayer owner = sign.getPlayer();
                if (player.capabilities.allowEdit
                        && (owner == null || owner == player
                        || !owner.isEntityAlive()
                        || owner.getDistanceSq(pos) > 64.0D)) {
                    openEditor(player, sign);
                }
            }
        }
        return true;
    }

    public static void openEditor(EntityPlayer player,
                                  TrailsHangingSignTileEntity sign) {
        if (!(player instanceof EntityPlayerMP)
                || ((EntityPlayerMP) player).connection == null) {
            return;
        }
        ((EntityPlayerMP) player).connection.sendPacket(
                new SPacketBlockChange(player.world, sign.getPos()));
        player.openEditSign((TileEntitySign) sign);
    }

    @Override
    public Item getItemDropped(IBlockState state, Random random,
                               int fortune) {
        return Item.getByNameOrId(
                Tags.MOD_ID + ":" + woodName + "_hanging_sign");
    }

    @Override
    public ItemStack getPickBlock(IBlockState state,
                                  RayTraceResult target,
                                  World world, BlockPos pos,
                                  EntityPlayer player) {
        return new ItemStack(getItemDropped(
                state, world.rand, 0));
    }

    @Override
    public EnumBlockRenderType getRenderType(IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }

    @Override
    public BlockRenderLayer getRenderLayer() {
        return BlockRenderLayer.CUTOUT;
    }

    @Override
    public boolean hasCustomBreakingProgress(IBlockState state) {
        return false;
    }

    public static final class Ceiling
            extends TrailsHangingSignBlock {
        public Ceiling(String woodName, SoundType sound) {
            super(woodName, sound, false);
            setDefaultState(blockState.getBaseState()
                    .withProperty(BlockStandingSign.ROTATION, 8)
                    .withProperty(ATTACHED, false));
        }

        @Override
        protected BlockStateContainer createBlockState() {
            return new BlockStateContainer(this,
                    BlockStandingSign.ROTATION, ATTACHED);
        }
    }

    public static final class Wall
            extends TrailsHangingSignBlock {
        public Wall(String woodName, SoundType sound) {
            super(woodName, sound, true);
            setDefaultState(blockState.getBaseState()
                    .withProperty(FACING, EnumFacing.NORTH));
        }

        @Override
        protected BlockStateContainer createBlockState() {
            return new BlockStateContainer(this, FACING);
        }
    }
}
