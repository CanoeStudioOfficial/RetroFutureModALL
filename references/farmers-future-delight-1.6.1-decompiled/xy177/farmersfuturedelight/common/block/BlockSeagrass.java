/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.block.IGrowable
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.stats.StatList
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.IGrowable;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.block.BlockUnderwaterPlant;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public class BlockSeagrass
extends BlockUnderwaterPlant
implements IGrowable {
    private static final AxisAlignedBB SEAGRASS_AABB = new AxisAlignedBB(0.125, 0.0, 0.125, 0.875, 0.75, 0.875);

    public BlockSeagrass() {
        this.setRegistryName("farmers_future_delight", "seagrass");
        this.func_149663_c("farmers_future_delight.seagrass");
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockLiquid.field_176367_b, (Comparable)Integer.valueOf(0)));
    }

    public static boolean hasSeagrassSupport(IBlockState state, IBlockAccess world, BlockPos pos) {
        return state.func_177230_c() != Blocks.field_189877_df && state.isSideSolid(world, pos, EnumFacing.UP);
    }

    @Override
    protected boolean isFeatureEnabled() {
        return FFDItems.isSeagrassEnabled();
    }

    @Override
    protected boolean canPlaceInto(World world, BlockPos pos) {
        return BlockSeagrass.isSourceWater((IBlockAccess)world, pos);
    }

    @Override
    protected boolean canBlockStayAt(World world, BlockPos pos) {
        return BlockSeagrass.hasSeagrassSupport(world.func_180495_p(pos.func_177977_b()), (IBlockAccess)world, pos.func_177977_b());
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess source, BlockPos pos) {
        return SEAGRASS_AABB;
    }

    @Override
    public boolean func_176200_f(IBlockAccess world, BlockPos pos) {
        return true;
    }

    public boolean func_176473_a(World world, BlockPos pos, IBlockState state, boolean isClient) {
        return this.isFeatureEnabled() && BlockSeagrass.isVanillaWaterBlock((IBlockAccess)world, pos.func_177984_a());
    }

    public boolean func_180670_a(World world, Random rand, BlockPos pos, IBlockState state) {
        return this.isFeatureEnabled();
    }

    public void func_176474_b(World world, Random rand, BlockPos pos, IBlockState state) {
        if (BlockSeagrass.isVanillaWaterBlock((IBlockAccess)world, pos.func_177984_a())) {
            FFDBlocks.TALL_SEAGRASS.placeAt(world, pos, 3);
        }
    }

    public Item func_180660_a(IBlockState state, Random rand, int fortune) {
        return Items.field_190931_a;
    }

    public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune) {
    }

    public void func_180657_a(World world, EntityPlayer player, BlockPos pos, IBlockState state, @Nullable TileEntity tile, ItemStack tool) {
        player.func_71029_a(StatList.func_188055_a((Block)this));
        player.func_71020_j(0.005f);
        if (!world.field_72995_K && this.isFeatureEnabled() && tool.func_77973_b() == Items.field_151097_aZ) {
            BlockSeagrass.func_180635_a((World)world, (BlockPos)pos, (ItemStack)FFDItems.effectiveStack(FFDItems.SEAGRASS));
        }
    }

    public ItemStack func_185473_a(World world, BlockPos pos, IBlockState state) {
        return FFDItems.effectiveStack(FFDItems.SEAGRASS);
    }
}

