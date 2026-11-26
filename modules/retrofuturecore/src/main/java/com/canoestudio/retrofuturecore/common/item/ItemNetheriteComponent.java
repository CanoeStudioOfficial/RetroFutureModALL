package com.canoestudio.retrofuturecore.common.item;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import com.canoestudio.retrofuturecore.common.RFCCreativeTab;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;

public final class ItemNetheriteComponent extends Item implements INetheriteItem {
    public ItemNetheriteComponent() {
        setCreativeTab(RFCCreativeTab.INSTANCE);
    }

    @Override
    public boolean isBeaconPayment(ItemStack stack) {
        return stack != null && stack.getItem() == RFCItems.NETHERITE_INGOT;
    }

}
