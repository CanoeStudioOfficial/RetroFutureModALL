/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.item.ItemFood
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.NonNullList
 */
package xy177.farmersfuturedelight.common.item;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public class ItemDriedKelp
extends ItemFood {
    public ItemDriedKelp() {
        super(1, 0.3f, false);
        this.func_77625_d(64);
    }

    public int func_77626_a(ItemStack stack) {
        return 16;
    }

    public void func_150895_a(CreativeTabs tab, NonNullList<ItemStack> items) {
        if (FFDItems.isKelpEnabled()) {
            super.func_150895_a(tab, items);
        }
    }
}

