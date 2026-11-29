package com.canoestudio.retrofuturecore.core;

import javax.annotation.Nullable;

import com.canoestudio.retrofuturecore.api.RFCBundleInteractionHook;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.Container;
import net.minecraft.item.ItemStack;

public final class RFCBundleHooks {
    private static volatile RFCBundleInteractionHook handler;

    private RFCBundleHooks() {
    }

    public static void setHandler(@Nullable RFCBundleInteractionHook value) {
        handler = value;
    }

    @Nullable
    public static ItemStack handleSlotClick(Container container, int slotNumber,
                                            int button, ClickType clickType,
                                            EntityPlayer player) {
        RFCBundleInteractionHook current = handler;
        return current == null ? null : current.handleSlotClick(
                container, slotNumber, button, clickType, player);
    }
}
