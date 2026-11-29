/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 */
package xy177.farmersfuturedelight.common.item;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.item.INetheriteItem;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public final class ItemNetheriteComponent
extends Item
implements INetheriteItem {
    public ItemNetheriteComponent() {
        this.func_77637_a(FFDCreativeTab.INSTANCE);
    }

    public boolean isBeaconPayment(ItemStack stack) {
        return stack != null && stack.func_77973_b() == FFDItems.NETHERITE_INGOT;
    }
}

