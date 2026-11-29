package com.canoestudio.retrofuturethewildupdate;

import java.util.Random;

import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.BlockButton;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.BlockFence;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.BlockRotatedPillar;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.BlockPressurePlate;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.BlockTrapDoor;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.IStringSerializable;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public final class WildBlockTypes {
    private WildBlockTypes() {
    }

    public static final class SimpleBlock extends Block {
        public SimpleBlock(Material material, SoundType sound) {
            super(material);
            setSoundType(sound);
        }
    }

    public static final class CutoutBlock extends Block {
        public CutoutBlock(Material material, SoundType sound) {
            super(material);
            setSoundType(sound);
        }

        @Override
        public BlockRenderLayer getRenderLayer() {
            return BlockRenderLayer.CUTOUT;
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

    public static final class PlantBlock extends BlockBush {
        public PlantBlock(SoundType sound) {
            super(Material.PLANTS);
            setSoundType(sound);
        }

        @Override
        public BlockRenderLayer getRenderLayer() {
            return BlockRenderLayer.CUTOUT;
        }
    }

    public static final class MangrovePropagule extends BlockBush {
        public static final PropertyInteger AGE = PropertyInteger.create("age", 0, 4);
        public static final PropertyBool HANGING = PropertyBool.create("hanging");
        private static final AxisAlignedBB AABB =
                new AxisAlignedBB(0.25D, 0.0D, 0.25D, 0.75D, 0.75D, 0.75D);

        public MangrovePropagule() {
            super(Material.PLANTS);
            setSoundType(SoundType.PLANT);
            setDefaultState(blockState.getBaseState()
                    .withProperty(AGE, 0).withProperty(HANGING, false));
            setTickRandomly(true);
        }

        @Override
        protected BlockStateContainer createBlockState() {
            return new BlockStateContainer(this, AGE, HANGING);
        }

        @Override
        public IBlockState getStateFromMeta(int meta) {
            return getDefaultState().withProperty(AGE, meta & 7)
                    .withProperty(HANGING, (meta & 8) != 0);
        }

        @Override
        public int getMetaFromState(IBlockState state) {
            return state.getValue(AGE) | (state.getValue(HANGING) ? 8 : 0);
        }

        @Override
        public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess world, BlockPos pos) {
            return AABB;
        }

        @Override
        public BlockRenderLayer getRenderLayer() {
            return BlockRenderLayer.CUTOUT;
        }
    }

    public static final class SculkVein extends Block {
        public static final PropertyBool UP = PropertyBool.create("up");
        public static final PropertyBool DOWN = PropertyBool.create("down");
        public static final PropertyBool NORTH = PropertyBool.create("north");
        public static final PropertyBool SOUTH = PropertyBool.create("south");
        public static final PropertyBool WEST = PropertyBool.create("west");
        public static final PropertyBool EAST = PropertyBool.create("east");

        public SculkVein() {
            super(Material.VINE);
            setSoundType(SoundType.PLANT);
            setDefaultState(blockState.getBaseState().withProperty(UP, true)
                    .withProperty(DOWN, false).withProperty(NORTH, false)
                    .withProperty(SOUTH, false).withProperty(WEST, false)
                    .withProperty(EAST, false));
        }

        @Override
        protected BlockStateContainer createBlockState() {
            return new BlockStateContainer(this, UP, DOWN, NORTH, SOUTH, WEST, EAST);
        }

        @Override
        public IBlockState getStateFromMeta(int meta) {
            IBlockState state = getDefaultState().withProperty(UP, false)
                    .withProperty(DOWN, false).withProperty(NORTH, false)
                    .withProperty(SOUTH, false).withProperty(WEST, false)
                    .withProperty(EAST, false);
            switch (meta) {
                case 1: return state.withProperty(UP, true);
                case 2: return state.withProperty(DOWN, true);
                case 3: return state.withProperty(NORTH, true);
                case 4: return state.withProperty(SOUTH, true);
                case 5: return state.withProperty(WEST, true);
                case 6: return state.withProperty(EAST, true);
                default: return state.withProperty(UP, true);
            }
        }

        @Override
        public int getMetaFromState(IBlockState state) {
            if (state.getValue(UP)) return 1;
            if (state.getValue(DOWN)) return 2;
            if (state.getValue(NORTH)) return 3;
            if (state.getValue(SOUTH)) return 4;
            if (state.getValue(WEST)) return 5;
            if (state.getValue(EAST)) return 6;
            return 0;
        }

        @Override
        public void onBlockAdded(World world, BlockPos pos, IBlockState state) {
            updateFaces(world, pos, state);
        }

        @Override
        public void neighborChanged(IBlockState state, World world, BlockPos pos,
                                    Block block, BlockPos fromPos) {
            updateFaces(world, pos, state);
        }

        private void updateFaces(World world, BlockPos pos, IBlockState state) {
            IBlockState updated = getDefaultState();
            boolean any = false;
            for (EnumFacing facing : EnumFacing.values()) {
                BlockPos neighbor = pos.offset(facing);
                if (world.getBlockState(neighbor).isSideSolid(world, neighbor, facing.getOpposite())) {
                    IProperty<Boolean> property = property(facing);
                    updated = updated.withProperty(property, true);
                    any = true;
                }
            }
            if (!any) {
                updated = updated.withProperty(UP, true);
            }
            if (updated != state) {
                world.setBlockState(pos, updated, 2);
            }
        }

        private static IProperty<Boolean> property(EnumFacing facing) {
            switch (facing) {
                case UP: return UP;
                case DOWN: return DOWN;
                case NORTH: return NORTH;
                case SOUTH: return SOUTH;
                case WEST: return WEST;
                case EAST: return EAST;
                default: throw new IllegalArgumentException(facing.toString());
            }
        }

        @Override
        public boolean isReplaceable(IBlockAccess world, BlockPos pos) {
            return true;
        }

        @Override
        public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess world, BlockPos pos) {
            return NULL_AABB;
        }

        @Override
        public AxisAlignedBB getCollisionBoundingBox(IBlockState state, IBlockAccess world,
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
        public BlockRenderLayer getRenderLayer() {
            return BlockRenderLayer.CUTOUT;
        }
    }

    public static final class WildPressurePlate extends BlockPressurePlate {
        public WildPressurePlate() {
            super(Material.WOOD, Sensitivity.EVERYTHING);
            setSoundType(SoundType.WOOD);
        }
    }

    public static final class WildButton extends BlockButton {
        public WildButton() {
            super(false);
            setSoundType(SoundType.WOOD);
        }

        @Override
        public int getWeakPower(IBlockState state, IBlockAccess world, BlockPos pos,
                                EnumFacing side) {
            return state.getValue(POWERED) ? 15 : 0;
        }

        @Override
        public int getStrongPower(IBlockState state, IBlockAccess world, BlockPos pos,
                                  EnumFacing side) {
            return state.getValue(POWERED) && side == state.getValue(FACING) ? 15 : 0;
        }

        @Override
        protected void playClickSound(EntityPlayer player, World world, BlockPos pos) {
            world.playSound(player, pos, SoundEvents.BLOCK_WOOD_BUTTON_CLICK_ON,
                    SoundCategory.BLOCKS, 0.3F, 0.6F);
        }

        @Override
        protected void playReleaseSound(World world, BlockPos pos) {
            world.playSound(null, pos, SoundEvents.BLOCK_WOOD_BUTTON_CLICK_OFF,
                    SoundCategory.BLOCKS, 0.3F, 0.5F);
        }
    }

    public abstract static class WildSlab extends BlockSlab {
        public static final PropertyEnum<Variant> VARIANT =
                PropertyEnum.create("variant", Variant.class);

        protected WildSlab(Material material, SoundType sound) {
            super(material);
            setSoundType(sound);
            IBlockState state = blockState.getBaseState().withProperty(VARIANT, Variant.DEFAULT);
            if (!isDouble()) {
                state = state.withProperty(HALF, EnumBlockHalf.BOTTOM);
            }
            setDefaultState(state);
            useNeighborBrightness = true;
        }

        @Override
        protected BlockStateContainer createBlockState() {
            return isDouble()
                    ? new BlockStateContainer(this, VARIANT)
                    : new BlockStateContainer(this, HALF, VARIANT);
        }

        @Override
        public String getTranslationKey(int meta) {
            return getTranslationKey();
        }

        @Override
        public IProperty<?> getVariantProperty() {
            return VARIANT;
        }

        @Override
        public Comparable<?> getTypeForItem(ItemStack stack) {
            return Variant.DEFAULT;
        }

        @Override
        public IBlockState getStateFromMeta(int meta) {
            IBlockState state = getDefaultState().withProperty(VARIANT, Variant.DEFAULT);
            if (isDouble()) {
                return state;
            }
            return state.withProperty(HALF, (meta & 8) == 0
                    ? EnumBlockHalf.BOTTOM : EnumBlockHalf.TOP);
        }

        @Override
        public int getMetaFromState(IBlockState state) {
            return !isDouble() && state.getValue(HALF) == EnumBlockHalf.TOP ? 8 : 0;
        }

        @Override
        public int damageDropped(IBlockState state) {
            return 0;
        }

        @Override
        public Item getItemDropped(IBlockState state, Random random, int fortune) {
            return Item.getItemFromBlock(WildItems.itemSlabFor(this));
        }

        @Override
        public ItemStack getItem(World world, BlockPos pos, IBlockState state) {
            return new ItemStack(Item.getItemFromBlock(WildItems.itemSlabFor(this)));
        }
    }

    public static final class HalfSlab extends WildSlab {
        public HalfSlab(Material material, SoundType sound) {
            super(material, sound);
        }

        @Override
        public boolean isDouble() {
            return false;
        }
    }

    public static final class DoubleSlab extends WildSlab {
        public DoubleSlab(Material material, SoundType sound) {
            super(material, sound);
        }

        @Override
        public boolean isDouble() {
            return true;
        }
    }

    public enum Variant implements IStringSerializable {
        DEFAULT("default");

        private final String name;

        Variant(String name) {
            this.name = name;
        }

        @Override
        public String getName() {
            return name;
        }
    }

    public static final class PillarBlock extends BlockRotatedPillar {
        public PillarBlock(Material material, SoundType sound) {
            this(material, material.getMaterialMapColor(), sound);
        }

        public PillarBlock(Material material, net.minecraft.block.material.MapColor color,
                           SoundType sound) {
            super(material, color);
            setSoundType(sound);
            setDefaultState(blockState.getBaseState().withProperty(AXIS, EnumFacing.Axis.Y));
        }
    }

    public static final class LogBlock extends BlockRotatedPillar {
        public LogBlock(net.minecraft.block.material.MapColor color,
                        SoundType sound) {
            super(Material.WOOD, color);
            setSoundType(sound);
            setDefaultState(blockState.getBaseState()
                    .withProperty(AXIS, EnumFacing.Axis.Y));
        }

        @Override
        public boolean isWood(IBlockAccess world, BlockPos pos) {
            return true;
        }

        @Override
        public boolean canSustainLeaves(IBlockState state, IBlockAccess world,
                                        BlockPos pos) {
            return true;
        }

        @Override
        public void breakBlock(World world, BlockPos pos, IBlockState state) {
            super.breakBlock(world, pos, state);
            if (!world.isAreaLoaded(pos.add(-1, 0, -1),
                    pos.add(1, 0, 1))) {
                return;
            }
            for (BlockPos.MutableBlockPos nearby : BlockPos.getAllInBoxMutable(
                    pos.add(-1, -1, -1), pos.add(1, 1, 1))) {
                IBlockState adjacent = world.getBlockState(nearby);
                adjacent.getBlock().beginLeavesDecay(
                        adjacent, world, nearby);
            }
        }
    }

    public static final class StairsBlock extends BlockStairs {
        public StairsBlock(IBlockState model, SoundType sound) {
            super(model);
            setSoundType(sound);
            useNeighborBrightness = true;
        }
    }

    public static final class DoorBlock extends BlockDoor {
        public DoorBlock(SoundType sound) {
            super(Material.WOOD);
            setSoundType(sound);
        }
    }

    public static final class TrapDoorBlock extends BlockTrapDoor {
        public TrapDoorBlock(SoundType sound) {
            super(Material.WOOD);
            setSoundType(sound);
        }
    }

    public static final class WoodFence extends BlockFence {
        public WoodFence(SoundType sound) {
            super(Material.WOOD, net.minecraft.block.material.MapColor.WOOD);
            setSoundType(sound);
        }
    }

    public static final class WoodFenceGate extends BlockFenceGate {
        public WoodFenceGate(SoundType sound) {
            super(BlockPlanks.EnumType.JUNGLE);
            setSoundType(sound);
        }
    }

}
