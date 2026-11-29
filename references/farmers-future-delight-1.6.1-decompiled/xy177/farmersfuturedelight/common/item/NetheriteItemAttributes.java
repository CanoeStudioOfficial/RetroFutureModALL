/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Multimap
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.attributes.AttributeModifier
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.item.Item
 */
package xy177.farmersfuturedelight.common.item;

import com.google.common.collect.Multimap;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;

final class NetheriteItemAttributes
extends Item {
    private NetheriteItemAttributes() {
    }

    static Multimap<String, AttributeModifier> apply(Multimap<String, AttributeModifier> modifiers, EntityEquipmentSlot slot, double damage, double speed) {
        if (slot == EntityEquipmentSlot.MAINHAND) {
            modifiers.removeAll((Object)SharedMonsterAttributes.field_111264_e.func_111108_a());
            modifiers.removeAll((Object)SharedMonsterAttributes.field_188790_f.func_111108_a());
            modifiers.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(field_111210_e, "Weapon modifier", damage - 1.0, 0));
            modifiers.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(field_185050_h, "Weapon modifier", speed, 0));
        }
        return modifiers;
    }
}

