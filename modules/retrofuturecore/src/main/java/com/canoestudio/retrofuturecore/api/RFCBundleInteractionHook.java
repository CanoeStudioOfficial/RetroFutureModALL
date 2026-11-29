package com.canoestudio.retrofuturecore.api;

import javax.annotation.Nullable;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.Container;
import net.minecraft.item.ItemStack;

public interface RFCBundleInteractionHook {
    @Nullable
    ItemStack handleSlotClick(Container container, int slotNumber, int button,
                              ClickType clickType, EntityPlayer player);
}
