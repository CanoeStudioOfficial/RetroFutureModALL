/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Multimap
 *  net.minecraft.entity.ai.attributes.AttributeModifier
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.item.Item$ToolMaterial
 *  net.minecraft.item.ItemAxe
 */
package xy177.farmersfuturedelight.common.item;

import com.google.common.collect.Multimap;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemAxe;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.item.INetheriteItem;
import xy177.farmersfuturedelight.common.item.NetheriteItemAttributes;

public final class ItemNetheriteAxe
extends ItemAxe
implements INetheriteItem {
    public ItemNetheriteAxe(Item.ToolMaterial material) {
        super(material, 6.0f, -3.0f);
        this.func_77637_a(FFDCreativeTab.INSTANCE);
    }

    public Multimap<String, AttributeModifier> func_111205_h(EntityEquipmentSlot slot) {
        return NetheriteItemAttributes.apply((Multimap<String, AttributeModifier>)super.func_111205_h(slot), slot, 10.0, -3.0);
    }
}

