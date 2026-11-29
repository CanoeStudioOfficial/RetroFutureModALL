package com.canoestudio.retrofuturethewildupdate.block;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;

import javax.annotation.Nullable;

import com.canoestudio.retrofuturecore.api.IWaterloggableBlock;
import com.canoestudio.retrofuturecore.api.WaterloggedBlockApi;
import com.canoestudio.retrofuturethewildupdate.Tags;
import com.canoestudio.retrofuturethewildupdate.WildBlocks;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.Mirror;
import net.minecraft.util.NonNullList;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Explosion;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.property.ExtendedBlockState;

public final class WildSculkVeinBlock extends Block
        implements IWaterloggableBlock {
    private static final EnumFacing[] FACES = EnumFacing.values();
    private static final PropertyBool[] ATTACHED = Arrays.stream(FACES)
            .map(face -> PropertyBool.create(face.getName()))
            .toArray(PropertyBool[]::new);
    private static final PropertyBool WET =
            WaterloggedBlockApi.UNIVERSAL_WATERLOGGED;
    private static final AxisAlignedBB[] SHAPES = {
            new AxisAlignedBB(0.0D, 0.0D, 0.0D, 1.0D, 0.0625D, 1.0D),
            new AxisAlignedBB(0.0D, 0.9375D, 0.0D, 1.0D, 1.0D, 1.0D),
            new AxisAlignedBB(0.0D, 0.0D, 0.0D, 1.0D, 1.0D, 0.0625D),
            new AxisAlignedBB(0.0D, 0.0D, 0.9375D, 1.0D, 1.0D, 1.0D),
            new AxisAlignedBB(0.0D, 0.0D, 0.0D, 0.0625D, 1.0D, 1.0D),
            new AxisAlignedBB(0.9375D, 0.0D, 0.0D, 1.0D, 1.0D, 1.0D)
    };
    private final int variant;
    private final int highBits;

    public WildSculkVeinBlock(int variant) {
        super(Material.VINE, MapColor.BLACK);
        this.variant = variant;
        this.highBits = variant << 4;
        setHardness(0.2F);
        setResistance(0.33333334F);
        setSoundType(com.canoestudio.retrofuturethewildupdate.WildSounds.SCULK_VEIN);
        setHarvestLevel("hoe", 0);
        setLightOpacity(0);
        setDefaultState(faces(blockState.getBaseState(), 0)
                .withProperty(WET, false));
    }

    @Override
    protected BlockStateContainer createBlockState() {
        return new ExtendedBlockState(this,
                new IProperty<?>[] {
                        ATTACHED[0], ATTACHED[1], ATTACHED[2], ATTACHED[3], WET
                },
                WaterloggedBlockApi.extendedProperties());
    }

    @Override
    public IBlockState getExtendedState(IBlockState state, IBlockAccess world,
                                        BlockPos pos) {
        return WaterloggedBlockApi.getExtendedState(state, world, pos);
    }

    @Override
    public IBlockState getStateFromMeta(int meta) {
        return faces(getDefaultState(), meta);
    }

    @Override
    public int getMetaFromState(IBlockState state) {
        return mask(state) & 0xF;
    }

    private static IBlockState faces(IBlockState state, int mask) {
        for (int index = 0; index < 4; index++) {
            state = state.withProperty(ATTACHED[index],
                    (mask & 1 << index) != 0);
        }
        return state;
    }

    public static int bit(EnumFacing face) {
        return 1 << face.getIndex();
    }

    public static int mask(IBlockState state) {
        if (!(state.getBlock() instanceof WildSculkVeinBlock)) {
            return 0;
        }
        int result = ((WildSculkVeinBlock) state.getBlock()).highBits;
        for (int index = 0; index < 4; index++) {
            if (state.getValue(ATTACHED[index])) {
                result |= 1 << index;
            }
        }
        return result;
    }

    public static IBlockState stateFor(int mask, boolean waterlogged) {
        IBlockState state = WildBlocks.SCULK_VEINS[
                (mask & 0x3F) >>> 4].getStateFromMeta(mask);
        IBlockState wet = waterlogged
                ? WaterloggedBlockApi.withWaterlogged(state, true) : null;
        return wet == null ? state : wet;
    }

    public static boolean isSourceWater(IBlockState state) {
        return (state.getBlock() == Blocks.WATER
                || state.getBlock() == Blocks.FLOWING_WATER)
                && state.getValue(BlockLiquid.LEVEL) == 0;
    }

    public static boolean hasSupport(IBlockAccess world, BlockPos pos,
                                     EnumFacing face) {
        BlockPos support = pos.offset(face);
        IBlockState state = world.getBlockState(support);
        EnumFacing side = face.getOpposite();
        return state.isSideSolid(world, support, side)
                || state.getBlockFaceShape(world, support, side)
                == BlockFaceShape.SOLID;
    }

    public static boolean growFace(World world, BlockPos pos,
                                   EnumFacing face, boolean replacePlants) {
        if (!world.isBlockLoaded(pos)
                || !world.isBlockLoaded(pos.offset(face))) {
            return false;
        }
        IBlockState old = world.getBlockState(pos);
        int currentMask = mask(old);
        if ((currentMask & bit(face)) != 0
                || !hasSupport(world, pos, face)) {
            return false;
        }
        boolean vein = old.getBlock() instanceof WildSculkVeinBlock;
        boolean source = isSourceWater(old);
        if (!(vein || source || old.getMaterial() == Material.AIR
                || replacePlants
                && !old.getMaterial().isLiquid()
                && old.getMaterial() != Material.PLANTS
                && !WaterloggedBlockApi.isWaterlogged(world, pos)
                && old.getBlock().isReplaceable(world, pos))) {
            return false;
        }
        return world.setBlockState(pos, stateFor(
                currentMask | bit(face),
                source || vein && WaterloggedBlockApi.isWaterlogged(
                        world, pos)), 3);
    }

    @Override
    public boolean canPlaceBlockAt(World world, BlockPos pos) {
        IBlockState state = world.getBlockState(pos);
        if (state.getMaterial().isLiquid() && !isSourceWater(state)) {
            return false;
        }
        if (!state.getBlock().isReplaceable(world, pos)
                && !isSourceWater(state)) {
            return false;
        }
        int existing = mask(state);
        for (EnumFacing face : FACES) {
            if ((existing & bit(face)) == 0
                    && hasSupport(world, pos, face)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public IBlockState getStateForPlacement(World world, BlockPos pos,
                                            EnumFacing side, float hitX,
                                            float hitY, float hitZ, int meta,
                                            EntityLivingBase placer,
                                            EnumHand hand) {
        IBlockState current = world.getBlockState(pos);
        int currentMask = mask(current);
        EnumFacing[] ordered = FACES.clone();
        Vec3d look = placer.getLookVec();
        Arrays.sort(ordered, Comparator.comparingDouble(face ->
                -look.dotProduct(new Vec3d(face.getDirectionVec()))));
        EnumFacing support = side.getOpposite();
        if ((currentMask & bit(support)) != 0
                || !hasSupport(world, pos, support)) {
            support = null;
            for (EnumFacing face : ordered) {
                if ((currentMask & bit(face)) == 0
                        && hasSupport(world, pos, face)) {
                    support = face;
                    break;
                }
            }
        }
        return support == null ? current : stateFor(
                currentMask | bit(support),
                isSourceWater(current)
                        || current.getBlock() instanceof WildSculkVeinBlock
                        && WaterloggedBlockApi.isWaterlogged(world, pos));
    }

    @Override
    public void onBlockAdded(World world, BlockPos pos, IBlockState state) {
        WaterloggedBlockApi.onBlockAdded(world, pos, this);
    }

    @Override
    public void neighborChanged(IBlockState state, World world, BlockPos pos,
                                Block block, BlockPos fromPos) {
        if (world.isRemote) {
            return;
        }
        int current = mask(state);
        int valid = current;
        for (EnumFacing face : FACES) {
            if ((current & bit(face)) != 0
                    && (!world.isBlockLoaded(pos.offset(face))
                    || !hasSupport(world, pos, face))) {
                valid &= ~bit(face);
            }
        }
        if (valid == 0) {
            WaterloggedBlockApi.restoreFluid(world, pos, state, 3);
        } else if (valid != current) {
            world.setBlockState(pos, stateFor(valid,
                    WaterloggedBlockApi.isWaterlogged(world, pos)), 3);
        }
        Block currentBlock = world.getBlockState(pos).getBlock();
        if (currentBlock instanceof WildSculkVeinBlock) {
            WaterloggedBlockApi.onNeighborChanged(world, pos, currentBlock);
        }
    }

    @Override
    public void updateTick(World world, BlockPos pos, IBlockState state,
                           Random random) {
        if (WaterloggedBlockApi.isWaterlogged(world, pos)) {
            WaterloggedBlockApi.updateTick(world, pos, state);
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
                                Explosion explosion) {
        WaterloggedBlockApi.restoreFluid(world, pos,
                world.getBlockState(pos), 3);
        onExplosionDestroy(world, pos, explosion);
    }

    @Override
    public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world,
                         BlockPos pos, IBlockState state, int fortune) {
    }

    @Override
    public boolean canSilkHarvest(World world, BlockPos pos,
                                  IBlockState state, EntityPlayer player) {
        return true;
    }

    @Override
    protected ItemStack getSilkTouchDrop(IBlockState state) {
        return new ItemStack(Item.getItemFromBlock(WildBlocks.SCULK_VEIN),
                Integer.bitCount(mask(state)));
    }

    @Override
    public ItemStack getPickBlock(IBlockState state,
                                  net.minecraft.util.math.RayTraceResult target,
                                  World world, BlockPos pos,
                                  EntityPlayer player) {
        return new ItemStack(Item.getItemFromBlock(WildBlocks.SCULK_VEIN));
    }

    @Override
    public IBlockState withRotation(IBlockState state, Rotation rotation) {
        int result = 0;
        int current = mask(state);
        for (EnumFacing face : FACES) {
            if ((current & bit(face)) != 0) {
                result |= bit(rotation.rotate(face));
            }
        }
        return stateFor(result, state.getValue(WET));
    }

    @Override
    public IBlockState withMirror(IBlockState state, Mirror mirror) {
        int result = 0;
        int current = mask(state);
        for (EnumFacing face : FACES) {
            if ((current & bit(face)) != 0) {
                result |= bit(mirror.mirror(face));
            }
        }
        return stateFor(result, state.getValue(WET));
    }

    @Override
    public AxisAlignedBB getBoundingBox(IBlockState state,
                                        IBlockAccess world, BlockPos pos) {
        int current = mask(state);
        AxisAlignedBB bounds = null;
        for (int face = 0; face < SHAPES.length; face++) {
            if ((current & 1 << face) == 0) {
                continue;
            }
            bounds = bounds == null
                    ? SHAPES[face] : bounds.union(SHAPES[face]);
        }
        return bounds == null ? FULL_BLOCK_AABB : bounds;
    }

    @Override
    @Nullable
    public RayTraceResult collisionRayTrace(IBlockState state, World world,
                                            BlockPos pos, Vec3d start,
                                            Vec3d end) {
        int current = mask(state);
        if (current == 0) {
            return rayTrace(pos, start, end, FULL_BLOCK_AABB);
        }
        RayTraceResult closest = null;
        double distance = Double.POSITIVE_INFINITY;
        for (int face = 0; face < SHAPES.length; face++) {
            if ((current & 1 << face) == 0) {
                continue;
            }
            RayTraceResult hit = rayTrace(pos, start, end, SHAPES[face]);
            if (hit == null
                    || !(hit.hitVec.squareDistanceTo(start) < distance)) {
                continue;
            }
            closest = hit;
            distance = hit.hitVec.squareDistanceTo(start);
        }
        return closest;
    }

    @Override
    @Nullable
    public AxisAlignedBB getCollisionBoundingBox(IBlockState state,
                                                  IBlockAccess world,
                                                  BlockPos pos) {
        return NULL_AABB;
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
    public boolean isPassable(IBlockAccess world, BlockPos pos) {
        return true;
    }

    @Override
    public boolean isReplaceable(IBlockAccess world, BlockPos pos) {
        return true;
    }

    @Override
    public EnumPushReaction getPushReaction(IBlockState state) {
        return EnumPushReaction.DESTROY;
    }

    @Override
    public BlockFaceShape getBlockFaceShape(IBlockAccess world,
                                            IBlockState state, BlockPos pos,
                                            EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }

    @Override
    public BlockRenderLayer getRenderLayer() {
        return BlockRenderLayer.CUTOUT;
    }

    @Override
    public boolean canRenderInLayer(IBlockState state, BlockRenderLayer layer) {
        return layer == BlockRenderLayer.CUTOUT
                || layer == BlockRenderLayer.TRANSLUCENT
                && WaterloggedBlockApi.isWaterlogged(state);
    }

    @Override
    public Material getMaterial(IBlockState state) {
        return isWaterloggedState(state) ? Material.WATER : Material.VINE;
    }

    @Override
    public boolean isWaterloggedState(IBlockState state) {
        return state.getBlock() instanceof WildSculkVeinBlock
                && state.getValue(WET);
    }

    @Override
    public IBlockState setWaterloggedState(IBlockState state,
                                           boolean waterlogged) {
        return state.withProperty(WET, waterlogged);
    }

    public int getVariant() {
        return variant;
    }
}
