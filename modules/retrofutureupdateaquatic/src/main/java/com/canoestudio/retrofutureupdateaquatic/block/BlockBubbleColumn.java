package com.canoestudio.retrofutureupdateaquatic.block;

import java.util.Random;
import javax.annotation.Nullable;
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
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.canoestudio.retrofutureupdateaquatic.RetroFutureUpdateAquatic;
import com.canoestudio.retrofutureupdateaquatic.event.BubbleColumnEvents;
import com.canoestudio.retrofutureupdateaquatic.sounds.ModSounds;
import com.canoestudio.retrofuturemccore.api.fluid.FluidloggedSupport;

/**
 * 1.13 bubble column represented as a source-water block with a direction
 * property.  The block is refreshed from its activator instead of replacing
 * vanilla water internals, which keeps the 1.12.2 fluid API intact.
 */
public class BlockBubbleColumn extends Block {

    public static final PropertyBool DRAG = PropertyBool.create("drag");

    public BlockBubbleColumn() {
        super(Material.WATER);
        this.setRegistryName(RetroFutureUpdateAquatic.ID, "bubble_column");
        this.setTranslationKey(RetroFutureUpdateAquatic.ID + ".bubble_column");
        this.setHardness(100.0F);
        this.setResistance(500.0F);
        this.setLightOpacity(0);
        this.setDefaultState(this.blockState.getBaseState().withProperty(DRAG, true)
            .withProperty(BlockLiquid.LEVEL, Integer.valueOf(0)));
    }

    @Override
    protected BlockStateContainer createBlockState() {
        return new BlockStateContainer(this, DRAG, BlockLiquid.LEVEL);
    }

    @Override
    public int getMetaFromState(IBlockState state) {
        return state.getValue(DRAG) ? 1 : 0;
    }

    @Override
    public IBlockState getStateFromMeta(int meta) {
        return this.getDefaultState().withProperty(DRAG, (meta & 1) != 0)
            .withProperty(BlockLiquid.LEVEL, Integer.valueOf(0));
    }

    @Override
    public void onBlockAdded(World world, BlockPos pos, IBlockState state) {
        if (!world.isRemote) {
            world.scheduleUpdate(pos, this, tickRate(world));
        }
    }

    @Override
    public void neighborChanged(IBlockState state, World world, BlockPos pos, Block block,
            BlockPos fromPos) {
        if (!world.isRemote) {
            world.scheduleUpdate(pos, this, tickRate(world));
        }
    }

    @Override
    public int tickRate(World world) {
        return 5;
    }

    @Override
    public void updateTick(World world, BlockPos pos, IBlockState state, Random random) {
        refreshColumn(world, pos);
    }

    /** Applies the column force from the shared world tick hook. */
    public void applyEntityMotion(World world, BlockPos pos, IBlockState state,
            Entity entity) {
        boolean drag = state.getValue(DRAG);
        boolean atSurface = isOpenAbove(world, pos);
        if (entity instanceof EntityBoat && atSurface) {
            BubbleColumnEvents.touchBoat((EntityBoat) entity, drag);
            return;
        }

        if (atSurface) {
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
            world.spawnParticle(EnumParticleTypes.WATER_BUBBLE, pos.getX() + 0.5D,
                pos.getY() + 0.8D, pos.getZ() + 0.5D, 0.0D, 0.0D, 0.0D);
        } else {
            world.spawnParticle(EnumParticleTypes.WATER_BUBBLE,
                pos.getX() + random.nextDouble(), pos.getY(), pos.getZ() + random.nextDouble(),
                0.0D, 0.04D, 0.0D);
        }
        if (random.nextInt(200) == 0) {
            String sound = state.getValue(DRAG)
                ? "block.bubble_column.whirlpool_ambient" : "block.bubble_column.upwards_ambient";
            world.playSound(pos.getX(), pos.getY(), pos.getZ(), ModSounds.aquatic(sound),
                SoundCategory.BLOCKS, 0.2F + random.nextFloat() * 0.2F,
                0.9F + random.nextFloat() * 0.15F, false);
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

    @SideOnly(Side.CLIENT)
    @Override
    public BlockRenderLayer getRenderLayer() {
        return BlockRenderLayer.TRANSLUCENT;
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
    public BlockFaceShape getBlockFaceShape(IBlockAccess world, IBlockState state, BlockPos pos,
            EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }

    /** Refreshes the column beginning at a changed activator or water cell. */
    public static void refreshFromChange(World world, BlockPos pos) {
        if (world == null || world.isRemote) {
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

    public static void refreshColumn(World world, BlockPos start) {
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
                if (state.getValue(DRAG) != drag.booleanValue()) {
                    world.setBlockState(current, state.withProperty(DRAG, drag.booleanValue()), 2);
                }
            } else if (isWaterSource(state)) {
                world.setBlockState(current, thisBlock().getDefaultState()
                    .withProperty(DRAG, drag.booleanValue()), 2);
            } else {
                break;
            }
            current.setY(current.getY() + 1);
        }
    }

    private static Block thisBlock() {
        return ModBlocks.BUBBLE_COLUMN;
    }

    @Nullable
    private static Boolean directionFromBelow(IBlockState state) {
        if (state.getBlock() == thisBlock()) {
            return Boolean.valueOf(state.getValue(DRAG));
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
        return (state.getBlock() == Blocks.WATER || state.getBlock() == Blocks.FLOWING_WATER)
            && state.getPropertyKeys().contains(BlockLiquid.LEVEL)
            && state.getValue(BlockLiquid.LEVEL).intValue() == 0;
    }

    private static boolean isOpenAbove(World world, BlockPos pos) {
        BlockPos above = pos.up();
        IBlockState state = world.getBlockState(above);
        return state.getCollisionBoundingBox(world, above) == NULL_AABB
            && !state.getMaterial().isLiquid()
            && !FluidloggedSupport.isWater(world, above);
    }

    private static void spawnSurfaceParticles(World world, BlockPos pos) {
        for (int i = 0; i < 2; i++) {
            world.spawnParticle(EnumParticleTypes.WATER_SPLASH,
                pos.getX() + world.rand.nextDouble(), pos.getY() + 1.0D,
                pos.getZ() + world.rand.nextDouble(), 0.0D, 0.01D, 0.0D);
            world.spawnParticle(EnumParticleTypes.WATER_BUBBLE,
                pos.getX() + world.rand.nextDouble(), pos.getY() + 1.0D,
                pos.getZ() + world.rand.nextDouble(), 0.0D, 0.0D, 0.0D);
        }
    }
}
