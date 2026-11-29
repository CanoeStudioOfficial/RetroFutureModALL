/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.item.ItemMap
 *  net.minecraft.item.ItemStack
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.item;

import net.minecraft.item.ItemMap;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public final class FFDMapItemAccess
extends ItemMap {
    private FFDMapItemAccess() {
    }

    public static void scaleMap(ItemStack stack, World world) {
        FFDMapItemAccess.func_185063_a((ItemStack)stack, (World)world, (int)1);
    }
}

