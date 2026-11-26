package com.canoestudio.retrofutureupdateaquatic;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public final class BubbleColumnBlock extends Block {
    public static final PropertyBool DRAG = PropertyBool.create("drag");

    public BubbleColumnBlock() {
        super(Material.WATER);
        setRegistryName(Tags.MOD_ID, "bubble_column");
        setTranslationKey(Tags.MOD_ID + ".bubble_column");
        setHardness(100.0F);
        setResistance(500.0F);
        setLightOpacity(0);
        setDefaultState(blockState.getBaseState().withProperty(DRAG, true));
    }

    @Override
    protected BlockStateContainer createBlockState() {
        return new BlockStateContainer(this, DRAG);
    }

    @Override
    public int getMetaFromState(IBlockState state) {
        return state.getValue(DRAG) ? 1 : 0;
    }

    @Override
    public IBlockState getStateFromMeta(int meta) {
        return getDefaultState().withProperty(DRAG, (meta & 1) != 0);
    }

    @Override
    public void onBlockAdded(World world, BlockPos pos, IBlockState state) {
        scheduleRefresh(world, pos);
    }

    @Override
    public void neighborChanged(IBlockState state, World world, BlockPos pos,
                                Block blockIn, BlockPos fromPos) {
        scheduleRefresh(world, pos);
    }

    @Override
    public void updateTick(World world, BlockPos pos, IBlockState state, Random random) {
        refreshColumn(world, pos);
    }

    @Override
    public int tickRate(World world) {
        return 5;
    }

    @Override
    public void onEntityCollision(World world, BlockPos pos, IBlockState state,
                                  Entity entity) {
        boolean drag = state.getValue(DRAG);
        if (entity instanceof EntityBoat && isOpenAbove(world, pos)) {
            BubbleColumnEvents.touchBoat((EntityBoat) entity, drag);
            return;
        }
        if (isOpenAbove(world, pos)) {
            entity.motionY = drag ? Math.max(-0.9D, entity.motionY - 0.03D)
                    : Math.min(1.8D, entity.motionY + 0.1D);
            if (world.isRemote) {
                spawnSurfaceParticles(world, pos);
            }
        } else {
            entity.motionY = drag ? Math.max(-0.3D, entity.motionY - 0.03D)
                    : Math.min(0.7D, entity.motionY + 0.06D);
            entity.fallDistance = 0.0F;
        }
    }

    @Override
    public void randomDisplayTick(IBlockState state, World world, BlockPos pos, Random random) {
        if (state.getValue(DRAG)) {
            world.spawnParticle(EnumParticleTypes.WATER_BUBBLE,
                    pos.getX() + 0.5D, pos.getY() + 0.8D, pos.getZ() + 0.5D,
                    0.0D, 0.04D, 0.0D);
            if (world.rand.nextInt(200) == 0) {
                world.playSound(pos.getX(), pos.getY(), pos.getZ(),
                        AquaticSounds.BUBBLE_COLUMN_WHIRLPOOL_AMBIENT,
                        SoundCategory.BLOCKS, 0.2F + world.rand.nextFloat() * 0.2F,
                        0.9F + world.rand.nextFloat() * 0.15F, false);
            }
        } else {
            world.spawnParticle(EnumParticleTypes.WATER_BUBBLE,
                    pos.getX() + random.nextFloat(), pos.getY() + random.nextFloat(),
                    pos.getZ() + random.nextFloat(), 0.0D, 0.04D, 0.0D);
            if (world.rand.nextInt(200) == 0) {
                world.playSound(pos.getX(), pos.getY(), pos.getZ(),
                        AquaticSounds.BUBBLE_COLUMN_UPWARDS_AMBIENT,
                        SoundCategory.BLOCKS, 0.2F + world.rand.nextFloat() * 0.2F,
                        0.9F + world.rand.nextFloat() * 0.15F, false);
            }
        }
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(IBlockState state, IBlockAccess world,
                                                  BlockPos pos) {
        return NULL_AABB;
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
    public boolean canCollideCheck(IBlockState state, boolean hitIfLiquid) {
        return hitIfLiquid;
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
    public EnumBlockRenderType getRenderType(IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }

    @Override
    public BlockRenderLayer getRenderLayer() {
        return BlockRenderLayer.TRANSLUCENT;
    }

    @Override
    public boolean canRenderInLayer(IBlockState state, BlockRenderLayer layer) {
        return layer == BlockRenderLayer.TRANSLUCENT;
    }

    @Override
    public int quantityDropped(Random random) {
        return 0;
    }

    @Override
    public Item getItemDropped(IBlockState state, Random random, int fortune) {
        return Item.getItemFromBlock(Blocks.AIR);
    }

    @Override
    public boolean canCreatureSpawn(IBlockState state, IBlockAccess world, BlockPos pos,
                                    EntityLiving.SpawnPlacementType type) {
        return false;
    }

    @Override
    public BlockFaceShape getBlockFaceShape(IBlockAccess world, IBlockState state,
                                            BlockPos pos, EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }

    static void refreshFromChange(World world, BlockPos pos) {
        if (world == null || world.isRemote || !world.isBlockLoaded(pos)) {
            return;
        }
        IBlockState state = world.getBlockState(pos);
        if (isActivator(state)) {
            refreshColumn(world, pos.up());
        } else {
            refreshColumn(world, pos);
            refreshColumn(world, pos.up());
        }
    }

    static void refreshColumn(World world, BlockPos start) {
        if (world == null || world.isRemote || !world.isBlockLoaded(start)) {
            return;
        }
        Boolean drag = directionFromBelow(world.getBlockState(start.down()));
        BlockPos.MutableBlockPos current = new BlockPos.MutableBlockPos(start);
        for (int checked = 0; checked < 1024 && world.isBlockLoaded(current); checked++) {
            IBlockState state = world.getBlockState(current);
            if (drag == null) {
                if (state.getBlock() != thisBlock()) {
                    break;
                }
                world.setBlockState(current, Blocks.WATER.getDefaultState(), 2);
                current.setY(current.getY() + 1);
                continue;
            }
            if (state.getBlock() == thisBlock()) {
                if (state.getValue(DRAG) != drag) {
                    world.setBlockState(current, state.withProperty(DRAG, drag), 2);
                }
            } else if (isWaterSource(state)) {
                world.setBlockState(current, AquaticBlocks.BUBBLE_COLUMN.getDefaultState()
                        .withProperty(DRAG, drag), 2);
            } else {
                break;
            }
            current.setY(current.getY() + 1);
        }
    }

    private static Block thisBlock() {
        return AquaticBlocks.BUBBLE_COLUMN;
    }

    private static Boolean directionFromBelow(IBlockState state) {
        if (state.getBlock() == thisBlock()) {
            return state.getValue(DRAG);
        }
        if (state.getBlock() == Blocks.SOUL_SAND) {
            return Boolean.FALSE;
        }
        if (state.getBlock() == Blocks.MAGMA) {
            return Boolean.TRUE;
        }
        return null;
    }

    private static boolean isActivator(IBlockState state) {
        return state.getBlock() == Blocks.SOUL_SAND || state.getBlock() == Blocks.MAGMA;
    }

    private static boolean isWaterSource(IBlockState state) {
        Block block = state.getBlock();
        return (block == Blocks.WATER || block == Blocks.FLOWING_WATER)
                && state.getPropertyKeys().contains(BlockLiquid.LEVEL)
                && state.getValue(BlockLiquid.LEVEL) == 0;
    }

    private static boolean isOpenAbove(World world, BlockPos pos) {
        BlockPos abovePos = pos.up();
        IBlockState above = world.getBlockState(abovePos);
        return above.getCollisionBoundingBox(world, abovePos) == NULL_AABB
                && !above.getMaterial().isLiquid();
    }

    private static void spawnSurfaceParticles(World world, BlockPos pos) {
        for (int i = 0; i < 2; i++) {
            world.spawnParticle(EnumParticleTypes.WATER_SPLASH,
                    pos.getX() + world.rand.nextFloat(), pos.getY() + 1.0D,
                    pos.getZ() + world.rand.nextFloat(), 0.0D, 0.01D, 0.0D);
            world.spawnParticle(EnumParticleTypes.WATER_BUBBLE,
                    pos.getX() + world.rand.nextFloat(), pos.getY() + 1.0D,
                    pos.getZ() + world.rand.nextFloat(), 0.0D, 0.0D, 0.0D);
        }
    }

    private static void scheduleRefresh(World world, BlockPos pos) {
        if (!world.isRemote) {
            world.scheduleUpdate(pos, AquaticBlocks.BUBBLE_COLUMN, 5);
        }
    }
}
