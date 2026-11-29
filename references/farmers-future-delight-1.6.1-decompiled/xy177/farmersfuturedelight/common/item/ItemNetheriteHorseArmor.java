/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.passive.HorseArmorType
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraftforge.common.util.EnumHelper
 */
package xy177.farmersfuturedelight.common.item;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.passive.HorseArmorType;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.util.EnumHelper;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.item.INetheriteItem;

public final class ItemNetheriteHorseArmor
extends Item
implements INetheriteItem {
    private static final HorseArmorType ARMOR_TYPE = EnumHelper.addHorseArmor((String)"FFD_NETHERITE", null, (int)15);

    public ItemNetheriteHorseArmor() {
        this.func_77625_d(1);
        this.func_77637_a(FFDCreativeTab.INSTANCE);
    }

    public HorseArmorType getHorseArmorType(ItemStack stack) {
        return ARMOR_TYPE;
    }

    public String getHorseArmorTexture(EntityLiving wearer, ItemStack stack) {
        return null;
    }
}

