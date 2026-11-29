/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.block.material.EnumPushReaction
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.block.BlockAmethyst;
import xy177.farmersfuturedelight.common.block.BlockAmethystCluster;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class BlockBuddingAmethyst
extends BlockAmethyst {
    public BlockBuddingAmethyst() {
        super("budding_amethyst", FFDSounds.AMETHYST);
        this.func_149675_a(true);
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        if (world.field_72995_K || random.nextInt(FFDConfig.amethystGrowthRoll) != 0) {
            return;
        }
        EnumFacing direction = EnumFacing.values()[random.nextInt(EnumFacing.values().length)];
        BlockPos growPos = pos.func_177972_a(direction);
        IBlockState relative = world.func_180495_p(growPos);
        BlockAmethystCluster next = null;
        if (BlockBuddingAmethyst.canClusterGrowAtState(relative)) {
            next = FFDBlocks.SMALL_AMETHYST_BUD;
        } else if (relative.func_177230_c() == FFDBlocks.SMALL_AMETHYST_BUD && relative.func_177229_b((IProperty)BlockAmethystCluster.FACING) == direction) {
            next = FFDBlocks.MEDIUM_AMETHYST_BUD;
        } else if (relative.func_177230_c() == FFDBlocks.MEDIUM_AMETHYST_BUD && relative.func_177229_b((IProperty)BlockAmethystCluster.FACING) == direction) {
            next = FFDBlocks.LARGE_AMETHYST_BUD;
        } else if (relative.func_177230_c() == FFDBlocks.LARGE_AMETHYST_BUD && relative.func_177229_b((IProperty)BlockAmethystCluster.FACING) == direction) {
            next = FFDBlocks.AMETHYST_CLUSTER;
        }
        if (next instanceof BlockAmethystCluster) {
            world.func_180501_a(growPos, next.func_176223_P().func_177226_a((IProperty)BlockLiquid.field_176367_b, (Comparable)Integer.valueOf(0)).func_177226_a((IProperty)BlockAmethystCluster.FACING, (Comparable)direction).func_177226_a((IProperty)BlockAmethystCluster.WATERLOGGED, (Comparable)Boolean.valueOf(BlockBuddingAmethyst.isSourceWater(relative))), 3);
        }
    }

    public static boolean canClusterGrowAtState(IBlockState state) {
        return state.func_177230_c() == Blocks.field_150350_a || BlockBuddingAmethyst.isSourceWater(state);
    }

    private static boolean isSourceWater(IBlockState state) {
        Block block = state.func_177230_c();
        return (block == Blocks.field_150355_j || block == Blocks.field_150358_i) && state.func_177227_a().contains(BlockLiquid.field_176367_b) && (Integer)state.func_177229_b((IProperty)BlockLiquid.field_176367_b) == 0;
    }

    public Item func_180660_a(IBlockState state, Random random, int fortune) {
        return Item.func_150898_a((Block)Blocks.field_150350_a);
    }

    public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune) {
    }

    public EnumPushReaction func_149656_h(IBlockState state) {
        return EnumPushReaction.DESTROY;
    }
}

