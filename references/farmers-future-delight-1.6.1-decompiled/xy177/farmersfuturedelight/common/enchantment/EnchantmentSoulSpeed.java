/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.enchantment.Enchantment
 *  net.minecraft.enchantment.Enchantment$Rarity
 *  net.minecraft.enchantment.EnumEnchantmentType
 *  net.minecraft.inventory.EntityEquipmentSlot
 */
package xy177.farmersfuturedelight.common.enchantment;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.inventory.EntityEquipmentSlot;

public final class EnchantmentSoulSpeed
extends Enchantment {
    public EnchantmentSoulSpeed() {
        super(Enchantment.Rarity.VERY_RARE, EnumEnchantmentType.ARMOR_FEET, new EntityEquipmentSlot[]{EntityEquipmentSlot.FEET});
        this.setRegistryName("farmers_future_delight", "soul_speed");
        this.func_77322_b("farmers_future_delight.soul_speed");
    }

    public int func_77325_b() {
        return 3;
    }

    public int func_77321_a(int level) {
        return level * 10;
    }

    public int func_77317_b(int level) {
        return this.func_77321_a(level) + 15;
    }

    public boolean func_185261_e() {
        return true;
    }

    public boolean isAllowedOnBooks() {
        return true;
    }
}

