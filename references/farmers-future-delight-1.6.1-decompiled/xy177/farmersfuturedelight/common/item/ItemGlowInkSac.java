/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.NonNullList
 */
package xy177.farmersfuturedelight.common.item;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import xy177.farmersfuturedelight.common.registry.FFDEntities;

public class ItemGlowInkSac
extends Item {
    public void func_150895_a(CreativeTabs tab, NonNullList<ItemStack> items) {
        if (FFDEntities.isGlowSquidEnabled()) {
            super.func_150895_a(tab, items);
        }
    }
}

