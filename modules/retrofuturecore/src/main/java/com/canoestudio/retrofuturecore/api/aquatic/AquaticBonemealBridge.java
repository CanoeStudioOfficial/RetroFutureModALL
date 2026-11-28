package com.canoestudio.retrofuturecore.api.aquatic;

import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class AquaticBonemealBridge {
    private static volatile Handler handler;

    private AquaticBonemealBridge() {
    }

    public static void install(Handler value) {
        handler = value;
    }

    public static boolean grow(ItemStack stack, World world, BlockPos pos, IBlockState state) {
        Handler current = handler;
        return current != null && current.grow(stack, world, pos, state);
    }

    public interface Handler {
        boolean grow(ItemStack stack, World world, BlockPos pos, IBlockState state);
    }
}
