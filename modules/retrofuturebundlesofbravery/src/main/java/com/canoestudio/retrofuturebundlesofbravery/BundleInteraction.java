package com.canoestudio.retrofuturebundlesofbravery;

import javax.annotation.Nullable;

import com.canoestudio.retrofuturebundlesofbravery.item.ItemBundle;
import com.canoestudio.retrofuturecore.api.RFCBundleInteractionHook;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.Container;
import net.minecraft.item.ItemStack;

public final class BundleInteraction implements RFCBundleInteractionHook {
    @Nullable
    @Override
    public ItemStack handleSlotClick(Container container, int slotNumber, int button,
                                     ClickType clickType, EntityPlayer player) {
        return ItemBundle.handleSlotClick(container, slotNumber, button,
                clickType, player);
    }
}
