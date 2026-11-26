package com.canoestudio.retrofuturecore.common.item;

import net.minecraft.item.ItemMap;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public final class RFCMapItemAccess extends ItemMap {
    private RFCMapItemAccess() {
    }

    public static void scaleMap(ItemStack stack, World world) {
        scaleMap(stack, world, 1);
    }
}
