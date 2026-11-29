/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Multimap
 *  net.minecraft.entity.ai.attributes.AttributeModifier
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.item.Item$ToolMaterial
 *  net.minecraft.item.ItemPickaxe
 */
package xy177.farmersfuturedelight.common.item;

import com.google.common.collect.Multimap;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPickaxe;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.item.INetheriteItem;
import xy177.farmersfuturedelight.common.item.NetheriteItemAttributes;

public final class ItemNetheritePickaxe
extends ItemPickaxe
implements INetheriteItem {
    public ItemNetheritePickaxe(Item.ToolMaterial material) {
        super(material);
        this.func_77637_a(FFDCreativeTab.INSTANCE);
    }

    public Multimap<String, AttributeModifier> func_111205_h(EntityEquipmentSlot slot) {
        return NetheriteItemAttributes.apply((Multimap<String, AttributeModifier>)super.func_111205_h(slot), slot, 6.0, -2.8);
    }
}

