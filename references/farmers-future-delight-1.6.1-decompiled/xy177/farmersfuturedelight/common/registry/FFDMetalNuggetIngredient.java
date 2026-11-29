/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.init.Items
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.crafting.Ingredient
 *  net.minecraft.util.NonNullList
 *  net.minecraftforge.oredict.OreDictionary
 */
package xy177.farmersfuturedelight.common.registry;

import java.util.ArrayList;
import java.util.Collection;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import net.minecraftforge.oredict.OreDictionary;

public final class FFDMetalNuggetIngredient
extends Ingredient {
    private static final String[] ORES = new String[]{"nuggetCopper", "nuggetIron", "nuggetGold"};

    public FFDMetalNuggetIngredient() {
        super(new ItemStack[]{new ItemStack(Items.field_191525_da), new ItemStack(Items.field_151074_bl)});
    }

    public boolean apply(ItemStack stack) {
        if (stack == null || stack.func_190926_b()) {
            return false;
        }
        if (stack.func_77973_b() == Items.field_191525_da || stack.func_77973_b() == Items.field_151074_bl) {
            return true;
        }
        for (String ore : ORES) {
            if (!OreDictionary.containsMatch((boolean)false, (NonNullList)OreDictionary.getOres((String)ore, (boolean)false), (ItemStack[])new ItemStack[]{stack})) continue;
            return true;
        }
        return false;
    }

    public ItemStack[] func_193365_a() {
        ArrayList<ItemStack> matches = new ArrayList<ItemStack>();
        matches.add(new ItemStack(Items.field_191525_da));
        matches.add(new ItemStack(Items.field_151074_bl));
        for (String ore : ORES) {
            matches.addAll((Collection<ItemStack>)OreDictionary.getOres((String)ore, (boolean)false));
        }
        return matches.toArray(new ItemStack[0]);
    }

    public boolean isSimple() {
        return false;
    }
}

