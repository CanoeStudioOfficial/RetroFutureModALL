/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockCrops
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyInteger
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.item.Item
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockCrops;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.Item;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public final class BlockTorchflowerCrop
extends BlockCrops {
    private static final PropertyInteger STAGE = PropertyInteger.func_177719_a((String)"age", (int)0, (int)1);
    private static final AxisAlignedBB[] SHAPES = new AxisAlignedBB[]{new AxisAlignedBB(0.3125, 0.0, 0.3125, 0.6875, 0.375, 0.6875), new AxisAlignedBB(0.3125, 0.0, 0.3125, 0.6875, 0.625, 0.6875)};

    public BlockTorchflowerCrop() {
        this.setRegistryName("farmers_future_delight", "torchflower_crop");
        this.func_149663_c("farmers_future_delight.torchflower");
    }

    protected PropertyInteger func_185524_e() {
        return STAGE;
    }

    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[]{STAGE});
    }

    public int func_185526_g() {
        return 2;
    }

    public IBlockState func_185528_e(int age) {
        return age >= this.func_185526_g() ? FFDBlocks.TORCHFLOWER.func_176223_P() : super.func_185528_e(age);
    }

    public IBlockState func_176203_a(int meta) {
        return this.func_176223_P().func_177226_a((IProperty)STAGE, (Comparable)Integer.valueOf(Math.min(meta, 1)));
    }

    protected Item func_149866_i() {
        return FFDItems.TORCHFLOWER_SEEDS;
    }

    protected Item func_149865_P() {
        return FFDItems.TORCHFLOWER;
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        return SHAPES[this.func_185527_x(state)];
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        if (random.nextInt(3) != 0) {
            super.func_180650_b(world, pos, state, random);
        }
    }

    protected int func_185529_b(World world) {
        return 1;
    }
}

