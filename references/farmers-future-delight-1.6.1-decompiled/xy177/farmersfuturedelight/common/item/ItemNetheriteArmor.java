/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Multimap
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.attributes.AttributeModifier
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.item.ItemArmor
 *  net.minecraft.item.ItemArmor$ArmorMaterial
 *  net.minecraft.item.ItemStack
 */
package xy177.farmersfuturedelight.common.item;

import com.google.common.collect.Multimap;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.item.INetheriteItem;

public final class ItemNetheriteArmor
extends ItemArmor
implements INetheriteItem {
    private static final UUID BOOTS_KNOCKBACK = UUID.fromString("d39a168a-2a7d-4a95-b3d0-879d39a00001");
    private static final UUID LEGGINGS_KNOCKBACK = UUID.fromString("d39a168a-2a7d-4a95-b3d0-879d39a00002");
    private static final UUID CHESTPLATE_KNOCKBACK = UUID.fromString("d39a168a-2a7d-4a95-b3d0-879d39a00003");
    private static final UUID HELMET_KNOCKBACK = UUID.fromString("d39a168a-2a7d-4a95-b3d0-879d39a00004");

    public ItemNetheriteArmor(ItemArmor.ArmorMaterial material, EntityEquipmentSlot slot) {
        super(material, 0, slot);
        this.func_77637_a(FFDCreativeTab.INSTANCE);
    }

    public String getArmorTexture(ItemStack stack, Entity entity, EntityEquipmentSlot slot, String type) {
        int layer = slot == EntityEquipmentSlot.LEGS ? 2 : 1;
        return "farmers_future_delight:textures/models/armor/netherite_layer_" + layer + ".png";
    }

    public Multimap<String, AttributeModifier> getAttributeModifiers(EntityEquipmentSlot slot, ItemStack stack) {
        Multimap modifiers = super.getAttributeModifiers(slot, stack);
        if (slot == this.field_77881_a) {
            modifiers.put((Object)SharedMonsterAttributes.field_111266_c.func_111108_a(), (Object)new AttributeModifier(this.knockbackUuid(), "Netherite knockback resistance", 0.1, 0));
        }
        return modifiers;
    }

    private UUID knockbackUuid() {
        switch (this.field_77881_a) {
            case FEET: {
                return BOOTS_KNOCKBACK;
            }
            case LEGS: {
                return LEGGINGS_KNOCKBACK;
            }
            case CHEST: {
                return CHESTPLATE_KNOCKBACK;
            }
        }
        return HELMET_KNOCKBACK;
    }
}

