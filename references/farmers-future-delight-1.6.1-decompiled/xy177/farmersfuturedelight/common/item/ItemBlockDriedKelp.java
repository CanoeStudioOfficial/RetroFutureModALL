/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.item.ItemBlock
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.NonNullList
 */
package xy177.farmersfuturedelight.common.item;

import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public class ItemBlockDriedKelp
extends ItemBlock {
    public ItemBlockDriedKelp(Block block) {
        super(block);
        this.func_77656_e(0);
    }

    public void func_150895_a(CreativeTabs tab, NonNullList<ItemStack> items) {
        if (FFDItems.isKelpEnabled()) {
            super.func_150895_a(tab, items);
        }
    }

    public int getItemBurnTime(ItemStack stack) {
        return FFDItems.isKelpEnabled() ? 4000 : 0;
    }
}

