/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockBush
 *  net.minecraft.block.BlockDoublePlant$EnumBlockHalf
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.block.BlockPitcherCrop;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public final class BlockPitcherPlant
extends BlockBush {
    private static final AxisAlignedBB LOWER = BlockPitcherCrop.column(10, 0, 16);
    private static final AxisAlignedBB UPPER = BlockPitcherCrop.column(10, 0, 15);

    public BlockPitcherPlant() {
        this.setRegistryName("farmers_future_delight", "pitcher_plant");
        this.func_149663_c("farmers_future_delight.pitcher_plant");
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a(BlockPitcherCrop.HALF, (Comparable)BlockDoublePlant.EnumBlockHalf.LOWER));
        this.func_149675_a(false);
    }

    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[]{BlockPitcherCrop.HALF});
    }

    public IBlockState func_176203_a(int meta) {
        return this.func_176223_P().func_177226_a(BlockPitcherCrop.HALF, (Comparable)((meta & 1) == 0 ? BlockDoublePlant.EnumBlockHalf.LOWER : BlockDoublePlant.EnumBlockHalf.UPPER));
    }

    public int func_176201_c(IBlockState state) {
        return state.func_177229_b(BlockPitcherCrop.HALF) == BlockDoublePlant.EnumBlockHalf.UPPER ? 1 : 0;
    }

    public boolean func_176196_c(World world, BlockPos pos) {
        return pos.func_177956_o() + 1 < world.func_72800_K() && world.func_175623_d(pos.func_177984_a()) && super.func_176196_c(world, pos);
    }

    public void func_180633_a(World world, BlockPos pos, IBlockState state, EntityLivingBase placer, ItemStack stack) {
        if (!world.field_72995_K) {
            world.func_180501_a(pos.func_177984_a(), state.func_177226_a(BlockPitcherCrop.HALF, (Comparable)BlockDoublePlant.EnumBlockHalf.UPPER), 3);
        }
    }

    public boolean func_180671_f(World world, BlockPos pos, IBlockState state) {
        if (state.func_177229_b(BlockPitcherCrop.HALF) == BlockDoublePlant.EnumBlockHalf.UPPER) {
            return BlockPitcherCrop.isHalf(world.func_180495_p(pos.func_177977_b()), (Block)this, BlockDoublePlant.EnumBlockHalf.LOWER);
        }
        return super.func_180671_f(world, pos, state) && BlockPitcherCrop.isHalf(world.func_180495_p(pos.func_177984_a()), (Block)this, BlockDoublePlant.EnumBlockHalf.UPPER);
    }

    public void func_176208_a(World world, BlockPos pos, IBlockState state, EntityPlayer player) {
        if (player.field_71075_bZ.field_75098_d && state.func_177229_b(BlockPitcherCrop.HALF) == BlockDoublePlant.EnumBlockHalf.UPPER && BlockPitcherCrop.isHalf(world.func_180495_p(pos.func_177977_b()), (Block)this, BlockDoublePlant.EnumBlockHalf.LOWER)) {
            world.func_175698_g(pos.func_177977_b());
        }
        super.func_176208_a(world, pos, state, player);
    }

    public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune) {
        if (state.func_177229_b(BlockPitcherCrop.HALF) == BlockDoublePlant.EnumBlockHalf.LOWER) {
            drops.add((Object)new ItemStack(FFDItems.PITCHER_PLANT));
        }
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        return state.func_177229_b(BlockPitcherCrop.HALF) == BlockDoublePlant.EnumBlockHalf.UPPER ? UPPER : LOWER;
    }

    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
}

