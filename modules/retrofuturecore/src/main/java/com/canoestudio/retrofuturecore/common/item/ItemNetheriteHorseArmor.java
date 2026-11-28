package com.canoestudio.retrofuturecore.common.item;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.passive.HorseArmorType;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.util.EnumHelper;

public final class ItemNetheriteHorseArmor extends Item implements INetheriteItem {
    private static final HorseArmorType ARMOR_TYPE = EnumHelper.addHorseArmor(
            "RFC_NETHERITE", null, 15);

    public ItemNetheriteHorseArmor() {
        setMaxStackSize(1);
        setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    }

    @Override
    public HorseArmorType getHorseArmorType(ItemStack stack) {
        return ARMOR_TYPE;
    }

    @Override
    public String getHorseArmorTexture(EntityLiving wearer, ItemStack stack) {
        return null;
    }
}
