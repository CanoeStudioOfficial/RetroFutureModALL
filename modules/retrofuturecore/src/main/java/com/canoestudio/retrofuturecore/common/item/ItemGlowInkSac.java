package com.canoestudio.retrofuturecore.common.item;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import com.canoestudio.retrofuturecore.common.registry.RFCEntities;

public class ItemGlowInkSac extends Item {
    @Override
    public void getSubItems(CreativeTabs tab, NonNullList<ItemStack> items) {
        if (RFCEntities.isGlowSquidEnabled()) {
            super.getSubItems(tab, items);
        }
    }
}
