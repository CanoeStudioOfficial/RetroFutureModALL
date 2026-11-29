package com.canoestudio.retrofuturethewildupdate.common.enchantment;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.util.ResourceLocation;

import com.canoestudio.retrofuturethewildupdate.Tags;

public final class EnchantmentSwiftSneak extends Enchantment {
    public EnchantmentSwiftSneak() {
        super(Rarity.VERY_RARE, EnumEnchantmentType.ARMOR_LEGS,
                new EntityEquipmentSlot[] {EntityEquipmentSlot.LEGS});
        setRegistryName(new ResourceLocation(Tags.MOD_ID, "swift_sneak"));
        setName(Tags.MOD_ID + ".swift_sneak");
    }

    @Override
    public int getMaxLevel() {
        return 3;
    }

    @Override
    public int getMinEnchantability(int level) {
        return 25 * level;
    }

    @Override
    public int getMaxEnchantability(int level) {
        return getMinEnchantability(level) + 50;
    }

    @Override
    public boolean isTreasureEnchantment() {
        return true;
    }
}
