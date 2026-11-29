/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.passive.HorseArmorType
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraftforge.common.util.EnumHelper
 */
package xy177.farmersfuturedelight.common.item;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.passive.HorseArmorType;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.EnumHelper;
import xy177.farmersfuturedelight.common.FFDCreativeTab;

public final class ItemLeatherHorseArmor
extends Item {
    public static final int DEFAULT_COLOR = 10511680;
    private static final HorseArmorType ARMOR_TYPE = EnumHelper.addHorseArmor((String)"FFD_LEATHER", null, (int)3);

    public ItemLeatherHorseArmor() {
        this.func_77625_d(1);
        this.func_77637_a(FFDCreativeTab.INSTANCE);
    }

    public HorseArmorType getHorseArmorType(ItemStack stack) {
        return ARMOR_TYPE;
    }

    public String getHorseArmorTexture(EntityLiving wearer, ItemStack stack) {
        return null;
    }

    public static boolean hasColor(ItemStack stack) {
        NBTTagCompound display = stack.func_179543_a("display");
        return display != null && display.func_150297_b("color", 99);
    }

    public static int getColor(ItemStack stack) {
        return ItemLeatherHorseArmor.hasColor(stack) ? stack.func_179543_a("display").func_74762_e("color") & 0xFFFFFF : 10511680;
    }

    public static void setColor(ItemStack stack, int color) {
        stack.func_190925_c("display").func_74768_a("color", color & 0xFFFFFF);
    }

    public static void removeColor(ItemStack stack) {
        NBTTagCompound display = stack.func_179543_a("display");
        if (display != null) {
            display.func_82580_o("color");
        }
    }
}

