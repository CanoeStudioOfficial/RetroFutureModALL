/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockHorizontal
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.block.IGrowable
 *  net.minecraft.block.material.EnumPushReaction
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyDirection
 *  net.minecraft.block.properties.PropertyEnum
 *  net.minecraft.block.state.BlockFaceShape
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving$SpawnPlacementType
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.Explosion
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.property.ExtendedBlockState
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockHorizontal;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.IGrowable;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.NonNullList;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Explosion;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.property.ExtendedBlockState;
import xy177.farmersfuturedelight.api.IWaterloggableBlock;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.block.DripleafPlacement;
import xy177.farmersfuturedelight.common.block.DripleafTilt;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class BlockBigDripleaf
extends Block
implements IGrowable,
IWaterloggableBlock {
    public static final PropertyDirection FACING = BlockHorizontal.field_185512_D;
    public static final PropertyEnum<DripleafTilt> TILT = PropertyEnum.func_177709_a((String)"tilt", DripleafTilt.class);
    private static final int UNSTABLE_DELAY = 10;
    private static final int PARTIAL_DELAY = 10;
    private static final int FULL_DELAY = 100;
    private static final AxisAlignedBB NORMAL_AABB = new AxisAlignedBB(0.0, 0.6875, 0.0, 1.0, 0.9375, 1.0);
    private static final AxisAlignedBB PARTIAL_AABB = new AxisAlignedBB(0.0, 0.6875, 0.0, 1.0, 0.8125, 1.0);
    private static final AxisAlignedBB NORTH_STEM_AABB = new AxisAlignedBB(0.3125, 0.0, 0.5625, 0.6875, 0.8125, 0.9375);
    private static final AxisAlignedBB SOUTH_STEM_AABB = new AxisAlignedBB(0.3125, 0.0, 0.0625, 0.6875, 0.8125, 0.4375);
    private static final AxisAlignedBB EAST_STEM_AABB = new AxisAlignedBB(0.0625, 0.0, 0.3125, 0.4375, 0.8125, 0.6875);
    private static final AxisAlignedBB WEST_STEM_AABB = new AxisAlignedBB(0.5625, 0.0, 0.3125, 0.9375, 0.8125, 0.6875);
    private final boolean waterlogged;

    public BlockBigDripleaf(String registryName, boolean waterlogged) {
        super(waterlogged ? Material.field_151586_h : Material.field_151585_k);
        this.waterlogged = waterlogged;
        this.setRegistryName("farmers_future_delight", registryName);
        this.func_149663_c("farmers_future_delight.big_dripleaf");
        this.func_149711_c(0.1f);
        this.func_149672_a(FFDSounds.BIG_DRIPLEAF);
        this.func_149675_a(false);
        this.func_149713_g(0);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockLiquid.field_176367_b, (Comparable)Integer.valueOf(0)).func_177226_a((IProperty)FACING, (Comparable)EnumFacing.NORTH).func_177226_a(TILT, (Comparable)((Object)DripleafTilt.NONE)));
    }

    protected BlockStateContainer func_180661_e() {
        return new ExtendedBlockState((Block)this, new IProperty[]{BlockLiquid.field_176367_b, FACING, TILT}, WaterloggedBlockApi.extendedProperties());
    }

    public IBlockState getExtendedState(IBlockState state, IBlockAccess world, BlockPos pos) {
        return WaterloggedBlockApi.getExtendedState(state, world, pos);
    }

    public int func_176201_c(IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)FACING)).func_176736_b() | ((DripleafTilt)((Object)state.func_177229_b(TILT))).ordinal() << 2;
    }

    public IBlockState func_176203_a(int meta) {
        DripleafTilt[] tilts = DripleafTilt.values();
        return this.func_176223_P().func_177226_a((IProperty)BlockLiquid.field_176367_b, (Comparable)Integer.valueOf(0)).func_177226_a((IProperty)FACING, (Comparable)EnumFacing.func_176731_b((int)(meta & 3))).func_177226_a(TILT, (Comparable)((Object)tilts[Math.min(tilts.length - 1, meta >> 2 & 3)]));
    }

    public static boolean isBigDripleaf(IBlockState state) {
        return state.func_177230_c() instanceof BlockBigDripleaf;
    }

    public static boolean isWaterlogged(IBlockState state) {
        return state.func_177230_c() instanceof BlockBigDripleaf && ((BlockBigDripleaf)state.func_177230_c()).waterlogged;
    }

    @Override
    public boolean isWaterloggedState(IBlockState state) {
        return BlockBigDripleaf.isWaterlogged(state);
    }

    @Override
    public IBlockState setWaterloggedState(IBlockState state, boolean waterlogged) {
        BlockBigDripleaf target = waterlogged ? FFDBlocks.BIG_DRIPLEAF_WATERLOGGED : FFDBlocks.BIG_DRIPLEAF;
        return target.func_176223_P().func_177226_a((IProperty)FACING, state.func_177229_b((IProperty)FACING)).func_177226_a(TILT, state.func_177229_b(TILT));
    }

    public boolean func_176196_c(World world, BlockPos pos) {
        return FFDItems.isDripleafEnabled() && DripleafPlacement.canPlaceHead(world, pos);
    }

    private static boolean canStay(World world, BlockPos pos) {
        IBlockState below = world.func_180495_p(pos.func_177977_b());
        return BlockBigDripleaf.isBigDripleaf(below) || below.func_177230_c() == FFDBlocks.BIG_DRIPLEAF_STEM || DripleafPlacement.isBigDripleafGround(below);
    }

    public void func_176213_c(World world, BlockPos pos, IBlockState state) {
        super.func_176213_c(world, pos, state);
        WaterloggedBlockApi.onBlockAdded(world, pos, this);
    }

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block blockIn, BlockPos fromPos) {
        if (world.field_72995_K) {
            return;
        }
        if (BlockBigDripleaf.isBigDripleaf(world.func_180495_p(pos.func_177984_a()))) {
            world.func_180501_a(pos, DripleafPlacement.stemState(world, pos, (EnumFacing)state.func_177229_b((IProperty)FACING)), 3);
            return;
        }
        if (!BlockBigDripleaf.canStay(world, pos)) {
            this.func_176226_b(world, pos, state, 0);
            WaterloggedBlockApi.restoreFluid(world, pos, state, 3);
            return;
        }
        if (world.func_175640_z(pos) && state.func_177229_b(TILT) != DripleafTilt.NONE) {
            BlockBigDripleaf.resetTilt(world, pos, state);
        }
        WaterloggedBlockApi.onNeighborChanged(world, pos, this);
    }

    public void func_180634_a(World world, BlockPos pos, IBlockState state, Entity entity) {
        if (!world.field_72995_K && state.func_177229_b(TILT) == DripleafTilt.NONE && !world.func_175640_z(pos) && entity.field_70122_E && entity.field_70163_u > (double)pos.func_177956_o() + 0.6875) {
            BlockBigDripleaf.setTilt(world, pos, state, DripleafTilt.UNSTABLE);
        }
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        if (world.field_72995_K || world.func_180495_p(pos).func_177230_c() != this) {
            return;
        }
        if (!BlockBigDripleaf.canStay(world, pos)) {
            this.func_176226_b(world, pos, state, 0);
            WaterloggedBlockApi.restoreFluid(world, pos, state, 3);
            return;
        }
        WaterloggedBlockApi.updateTick(world, pos, state);
        if (world.func_175640_z(pos)) {
            if (state.func_177229_b(TILT) != DripleafTilt.NONE) {
                BlockBigDripleaf.resetTilt(world, pos, state);
            }
            return;
        }
        switch ((DripleafTilt)((Object)state.func_177229_b(TILT))) {
            case UNSTABLE: {
                BlockBigDripleaf.setTilt(world, pos, state, DripleafTilt.PARTIAL, FFDSounds.BIG_DRIPLEAF_TILT_DOWN);
                break;
            }
            case PARTIAL: {
                BlockBigDripleaf.setTilt(world, pos, state, DripleafTilt.FULL, FFDSounds.BIG_DRIPLEAF_TILT_DOWN);
                break;
            }
            case FULL: {
                BlockBigDripleaf.resetTilt(world, pos, state);
                break;
            }
        }
    }

    public static void tiltFully(World world, BlockPos pos, IBlockState state) {
        if (BlockBigDripleaf.isBigDripleaf(state)) {
            BlockBigDripleaf.setTilt(world, pos, state, DripleafTilt.FULL, FFDSounds.BIG_DRIPLEAF_TILT_DOWN);
        }
    }

    private static void setTilt(World world, BlockPos pos, IBlockState state, DripleafTilt tilt) {
        BlockBigDripleaf.setTilt(world, pos, state, tilt, null);
    }

    private static void setTilt(World world, BlockPos pos, IBlockState state, DripleafTilt tilt, @Nullable SoundEvent sound) {
        int delay;
        if (state.func_177229_b(TILT) != tilt) {
            world.func_180501_a(pos, state.func_177226_a(TILT, (Comparable)((Object)tilt)), 3);
        }
        if (sound != null) {
            world.func_184133_a(null, pos, sound, SoundCategory.BLOCKS, 1.0f, 0.8f + world.field_73012_v.nextFloat() * 0.4f);
        }
        int n = tilt == DripleafTilt.UNSTABLE ? 10 : (tilt == DripleafTilt.PARTIAL ? 10 : (delay = tilt == DripleafTilt.FULL ? 100 : 0));
        if (delay > 0) {
            world.func_175684_a(pos, state.func_177230_c(), delay);
        }
    }

    private static void resetTilt(World world, BlockPos pos, IBlockState state) {
        if (state.func_177229_b(TILT) != DripleafTilt.NONE) {
            BlockBigDripleaf.setTilt(world, pos, state, DripleafTilt.NONE, FFDSounds.BIG_DRIPLEAF_TILT_UP);
        }
    }

    public boolean func_176473_a(World world, BlockPos pos, IBlockState state, boolean isClient) {
        return FFDItems.isDripleafEnabled() && DripleafPlacement.canReplace(world, pos.func_177984_a());
    }

    public boolean func_180670_a(World world, Random random, BlockPos pos, IBlockState state) {
        return FFDItems.isDripleafEnabled();
    }

    public void func_176474_b(World world, Random random, BlockPos pos, IBlockState state) {
        DripleafPlacement.growHead(world, pos, (EnumFacing)state.func_177229_b((IProperty)FACING));
    }

    public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune) {
        if (FFDItems.isDripleafEnabled()) {
            drops.add((Object)FFDItems.effectiveStack(FFDItems.BIG_DRIPLEAF));
        }
    }

    public Item func_180660_a(IBlockState state, Random random, int fortune) {
        return Item.func_150898_a((Block)Blocks.field_150350_a);
    }

    public ItemStack func_185473_a(World world, BlockPos pos, IBlockState state) {
        return FFDItems.effectiveStack(FFDItems.BIG_DRIPLEAF);
    }

    public boolean removedByPlayer(IBlockState state, World world, BlockPos pos, EntityPlayer player, boolean willHarvest) {
        this.func_176208_a(world, pos, state, player);
        return WaterloggedBlockApi.restoreFluid(world, pos, state, world.field_72995_K ? 11 : 3);
    }

    public void onBlockExploded(World world, BlockPos pos, Explosion explosion) {
        IBlockState state = world.func_180495_p(pos);
        WaterloggedBlockApi.restoreFluid(world, pos, state, 3);
        this.func_180652_a(world, pos, explosion);
    }

    public Vec3d func_176197_a(World world, BlockPos pos, Entity entity, Vec3d motion) {
        return WaterloggedBlockApi.modifyAcceleration(world, pos, entity, motion);
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess source, BlockPos pos) {
        DripleafTilt tilt = (DripleafTilt)((Object)state.func_177229_b(TILT));
        AxisAlignedBB stem = BlockBigDripleaf.getStemBox((EnumFacing)state.func_177229_b((IProperty)FACING));
        if (tilt == DripleafTilt.FULL) {
            return stem;
        }
        AxisAlignedBB leaf = tilt == DripleafTilt.PARTIAL ? PARTIAL_AABB : NORMAL_AABB;
        return leaf.func_111270_a(stem);
    }

    private static AxisAlignedBB getStemBox(EnumFacing facing) {
        switch (facing) {
            case SOUTH: {
                return SOUTH_STEM_AABB;
            }
            case EAST: {
                return EAST_STEM_AABB;
            }
            case WEST: {
                return WEST_STEM_AABB;
            }
        }
        return NORTH_STEM_AABB;
    }

    @Nullable
    public AxisAlignedBB func_180646_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        DripleafTilt tilt = (DripleafTilt)((Object)state.func_177229_b(TILT));
        return tilt == DripleafTilt.FULL ? field_185506_k : (tilt == DripleafTilt.PARTIAL ? PARTIAL_AABB : NORMAL_AABB);
    }

    public boolean func_149662_c(IBlockState state) {
        return false;
    }

    public boolean func_149686_d(IBlockState state) {
        return false;
    }

    public boolean func_176200_f(IBlockAccess world, BlockPos pos) {
        return false;
    }

    public boolean canRenderInLayer(IBlockState state, BlockRenderLayer layer) {
        return layer == BlockRenderLayer.CUTOUT || this.waterlogged && layer == BlockRenderLayer.TRANSLUCENT;
    }

    public boolean func_176225_a(IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing side) {
        return super.func_176225_a(state, world, pos, side);
    }

    public boolean canCreatureSpawn(IBlockState state, IBlockAccess world, BlockPos pos, EntityLiving.SpawnPlacementType type) {
        return false;
    }

    public BlockFaceShape func_193383_a(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }

    public EnumPushReaction func_149656_h(IBlockState state) {
        return EnumPushReaction.DESTROY;
    }

    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
}

