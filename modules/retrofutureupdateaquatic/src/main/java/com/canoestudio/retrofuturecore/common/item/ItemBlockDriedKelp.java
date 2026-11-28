package com.canoestudio.retrofuturecore.common.item;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

import com.canoestudio.retrofuturecore.common.registry.RFCItems;
import com.canoestudio.retrofutureupdateaquatic.AquaticItems;
import net.minecraft.block.Block;

public class ItemBlockDriedKelp extends ItemBlock {
    public ItemBlockDriedKelp(Block block) {
        super(block);
        setMaxDamage(0);
    }

    @Override
    public void getSubItems(CreativeTabs tab, NonNullList<ItemStack> items) {
        if (AquaticItems.isKelpEnabled()) {
            super.getSubItems(tab, items);
        }
    }

    @Override
    public int getItemBurnTime(ItemStack stack) {
        return AquaticItems.isKelpEnabled() ? 4000 : 0;
    }
}
