/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.enchantment.Enchantment
 *  net.minecraft.enchantment.EnchantmentHelper
 *  net.minecraft.inventory.InventoryCrafting
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.crafting.RecipeRepairItem
 */
package xy177.farmersfuturedelight.common.registry;

import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.RecipeRepairItem;

public final class FFDRecipeRepairItem
extends RecipeRepairItem {
    public ItemStack func_77572_b(InventoryCrafting inventory) {
        ItemStack output = super.func_77572_b(inventory);
        if (output.func_190926_b()) {
            return output;
        }
        LinkedHashMap curses = new LinkedHashMap();
        for (int index = 0; index < inventory.func_70302_i_(); ++index) {
            for (Map.Entry enchantment : EnchantmentHelper.func_82781_a((ItemStack)inventory.func_70301_a(index)).entrySet()) {
                if (!((Enchantment)enchantment.getKey()).func_190936_d()) continue;
                curses.merge(enchantment.getKey(), (Integer)enchantment.getValue(), Math::max);
            }
        }
        if (!curses.isEmpty()) {
            EnchantmentHelper.func_82782_a(curses, (ItemStack)output);
        }
        return output;
    }
}

