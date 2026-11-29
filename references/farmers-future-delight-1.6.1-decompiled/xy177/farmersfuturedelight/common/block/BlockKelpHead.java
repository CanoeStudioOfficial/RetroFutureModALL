/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.block.IGrowable
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyInteger
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.property.ExtendedBlockState
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.IGrowable;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.property.ExtendedBlockState;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.block.BlockKelpPlant;
import xy177.farmersfuturedelight.common.block.BlockUnderwaterPlant;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public abstract class BlockKelpHead
extends BlockUnderwaterPlant
implements IGrowable {
    protected static final AxisAlignedBB KELP_HEAD_AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.5625, 1.0);

    protected BlockKelpHead() {
        this.func_149675_a(true);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockLiquid.field_176367_b, (Comparable)Integer.valueOf(0)).func_177226_a((IProperty)this.getAgeProperty(), (Comparable)Integer.valueOf(this.getDefaultAgeValue())));
    }

    protected abstract PropertyInteger getAgeProperty();

    protected abstract int getDefaultAgeValue();

    public abstract IBlockState stateForAge(int var1);

    protected abstract int ageFromState(IBlockState var1);

    protected abstract int metadataAge(IBlockState var1);

    protected abstract IBlockState stateFromMetadataAge(int var1);

    public static boolean isKelpHead(IBlockState state) {
        return state.func_177230_c() == FFDBlocks.KELP || state.func_177230_c() == FFDBlocks.KELP_YOUNG;
    }

    public static boolean isKelpPart(IBlockState state) {
        return BlockKelpHead.isKelpHead(state) || state.func_177230_c() == FFDBlocks.KELP_PLANT;
    }

    public static int getAgeValue(IBlockState state) {
        if (state.func_177230_c() instanceof BlockKelpHead) {
            return ((BlockKelpHead)state.func_177230_c()).ageFromState(state);
        }
        return 0;
    }

    public static IBlockState stateForAgeValue(int age) {
        return (age = Math.max(0, Math.min(25, age))) <= 15 ? FFDBlocks.KELP_YOUNG.stateForAge(age) : FFDBlocks.KELP.stateForAge(age);
    }

    public static boolean stopGrowth(World world, BlockPos pos, IBlockState state) {
        if (!BlockKelpHead.isKelpHead(state) || BlockKelpHead.getAgeValue(state) >= 25) {
            return false;
        }
        world.func_180501_a(pos, BlockKelpHead.stateForAgeValue(25), 3);
        return true;
    }

    @Override
    protected BlockStateContainer func_180661_e() {
        return new ExtendedBlockState((Block)this, new IProperty[]{BlockLiquid.field_176367_b, this.getAgeProperty()}, WaterloggedBlockApi.extendedProperties());
    }

    @Override
    protected boolean isFeatureEnabled() {
        return FFDItems.isKelpEnabled();
    }

    @Override
    protected boolean canPlaceInto(World world, BlockPos pos) {
        return BlockKelpHead.isSourceWater((IBlockAccess)world, pos);
    }

    @Override
    protected boolean canBlockStayAt(World world, BlockPos pos) {
        IBlockState below = world.func_180495_p(pos.func_177977_b());
        return BlockKelpPlant.canSupportKelp(below, (IBlockAccess)world, pos.func_177977_b());
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess source, BlockPos pos) {
        return KELP_HEAD_AABB;
    }

    @Override
    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block blockIn, BlockPos fromPos) {
        super.func_189540_a(state, world, pos, blockIn, fromPos);
        if (world.func_180495_p(pos).func_177230_c() != this) {
            return;
        }
        if (!this.canBlockStayAt(world, pos)) {
            this.checkAndRestoreWater(world, pos, state);
            return;
        }
        if (BlockKelpHead.isKelpPart(world.func_180495_p(pos.func_177984_a()))) {
            world.func_180501_a(pos, FFDBlocks.KELP_PLANT.func_176223_P(), 2);
        }
    }

    @Override
    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random rand) {
        super.func_180650_b(world, pos, state, rand);
        if (world.func_180495_p(pos).func_177230_c() != this) {
            return;
        }
        if (!world.field_72995_K && this.isFeatureEnabled() && this.ageFromState(state) < 25 && rand.nextFloat() < FFDConfig.kelpGrowthChance && BlockKelpHead.isVanillaWaterBlock((IBlockAccess)world, pos.func_177984_a())) {
            this.func_176474_b(world, rand, pos, state);
        }
    }

    public boolean func_176473_a(World world, BlockPos pos, IBlockState state, boolean isClient) {
        return this.isFeatureEnabled() && BlockKelpHead.isVanillaWaterBlock((IBlockAccess)world, pos.func_177984_a());
    }

    public boolean func_180670_a(World world, Random rand, BlockPos pos, IBlockState state) {
        return this.func_176473_a(world, pos, state, world.field_72995_K);
    }

    public void func_176474_b(World world, Random rand, BlockPos pos, IBlockState state) {
        int age = Math.min(25, this.ageFromState(state) + 1);
        BlockPos above = pos.func_177984_a();
        if (!BlockKelpHead.isVanillaWaterBlock((IBlockAccess)world, above)) {
            return;
        }
        world.func_180501_a(pos, FFDBlocks.KELP_PLANT.func_176223_P(), 2);
        world.func_180501_a(above, BlockKelpHead.stateForAgeValue(age), 3);
    }

    public Item func_180660_a(IBlockState state, Random rand, int fortune) {
        return this.isFeatureEnabled() ? FFDItems.KELP : Item.func_150898_a((Block)Blocks.field_150350_a);
    }

    public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune) {
        if (this.isFeatureEnabled()) {
            drops.add((Object)FFDItems.effectiveStack(FFDItems.KELP));
        }
    }

    @Override
    public int func_176201_c(IBlockState state) {
        return this.metadataAge(state);
    }

    @Override
    public IBlockState func_176203_a(int meta) {
        return this.stateFromMetadataAge(meta);
    }

    public ItemStack func_185473_a(World world, BlockPos pos, IBlockState state) {
        return FFDItems.effectiveStack(FFDItems.KELP);
    }
}

