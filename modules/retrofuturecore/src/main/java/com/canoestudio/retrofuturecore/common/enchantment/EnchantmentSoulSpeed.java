package com.canoestudio.retrofuturecore.common.enchantment;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.inventory.EntityEquipmentSlot;
import com.canoestudio.retrofuturecore.RetrofutureCore;

public final class EnchantmentSoulSpeed extends Enchantment {
    public EnchantmentSoulSpeed() {
        super(Rarity.VERY_RARE,EnumEnchantmentType.ARMOR_FEET,new EntityEquipmentSlot[]{EntityEquipmentSlot.FEET});
        setRegistryName(RetrofutureCore.MODID,"soul_speed");setName(RetrofutureCore.MODID+".soul_speed");
    }
    @Override public int getMaxLevel() {return 3;}
    @Override public int getMinEnchantability(int level) {return level*10;}
    @Override public int getMaxEnchantability(int level) {return getMinEnchantability(level)+15;}
    @Override public boolean isTreasureEnchantment() {return true;}
    @Override public boolean isAllowedOnBooks() {return true;}
}
