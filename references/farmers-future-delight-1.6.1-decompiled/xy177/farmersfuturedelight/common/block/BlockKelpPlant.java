/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.block.IGrowable
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.IGrowable;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.block.BlockKelpHead;
import xy177.farmersfuturedelight.common.block.BlockUnderwaterPlant;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public class BlockKelpPlant
extends BlockUnderwaterPlant
implements IGrowable {
    private static final AxisAlignedBB KELP_AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0);

    public BlockKelpPlant() {
        this.setRegistryName("farmers_future_delight", "kelp_plant");
        this.func_149663_c("farmers_future_delight.kelp_plant");
    }

    public static boolean canSupportKelp(IBlockState state, IBlockAccess world, BlockPos pos) {
        if (state.func_177230_c() == FFDBlocks.KELP || state.func_177230_c() == FFDBlocks.KELP_YOUNG || state.func_177230_c() == FFDBlocks.KELP_PLANT) {
            return true;
        }
        return state.func_177230_c() != Blocks.field_189877_df && state.isSideSolid(world, pos, EnumFacing.UP);
    }

    @Override
    protected boolean isFeatureEnabled() {
        return FFDItems.isKelpEnabled();
    }

    @Override
    protected boolean canPlaceInto(World world, BlockPos pos) {
        return BlockKelpPlant.isSourceWater((IBlockAccess)world, pos);
    }

    @Override
    protected boolean canBlockStayAt(World world, BlockPos pos) {
        return BlockKelpPlant.canSupportKelp(world.func_180495_p(pos.func_177977_b()), (IBlockAccess)world, pos.func_177977_b());
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess source, BlockPos pos) {
        return KELP_AABB;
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
        if (!BlockKelpHead.isKelpPart(world.func_180495_p(pos.func_177984_a()))) {
            world.func_180501_a(pos, BlockKelpHead.stateForAgeValue(world.field_73012_v.nextInt(25)), 3);
        }
    }

    private static BlockPos findHead(World world, BlockPos pos) {
        BlockPos cursor = pos;
        while (world.func_180495_p(cursor).func_177230_c() == FFDBlocks.KELP_PLANT) {
            cursor = cursor.func_177984_a();
        }
        return BlockKelpHead.isKelpHead(world.func_180495_p(cursor)) ? cursor : null;
    }

    public boolean func_176473_a(World world, BlockPos pos, IBlockState state, boolean isClient) {
        BlockPos headPos = BlockKelpPlant.findHead(world, pos);
        if (!this.isFeatureEnabled() || headPos == null) {
            return false;
        }
        IBlockState headState = world.func_180495_p(headPos);
        return ((BlockKelpHead)headState.func_177230_c()).func_176473_a(world, headPos, headState, isClient);
    }

    public boolean func_180670_a(World world, Random random, BlockPos pos, IBlockState state) {
        return this.isFeatureEnabled();
    }

    public void func_176474_b(World world, Random random, BlockPos pos, IBlockState state) {
        BlockPos headPos = BlockKelpPlant.findHead(world, pos);
        if (headPos != null) {
            IBlockState headState = world.func_180495_p(headPos);
            ((BlockKelpHead)headState.func_177230_c()).func_176474_b(world, random, headPos, headState);
        }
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
        return 0;
    }

    @Override
    public IBlockState func_176203_a(int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockLiquid.field_176367_b, (Comparable)Integer.valueOf(0));
    }

    public ItemStack func_185473_a(World world, BlockPos pos, IBlockState state) {
        return FFDItems.effectiveStack(FFDItems.KELP);
    }
}

