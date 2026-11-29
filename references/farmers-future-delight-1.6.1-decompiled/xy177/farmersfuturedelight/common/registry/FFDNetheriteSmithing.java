/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.crafting.Ingredient
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.oredict.OreIngredient
 */
package xy177.farmersfuturedelight.common.registry;

import java.util.ArrayList;
import java.util.Arrays;
import javax.annotation.Nullable;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.oredict.OreIngredient;
import xy177.farmersfuturedelight.api.WorkstationRecipes;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public final class FFDNetheriteSmithing {
    private FFDNetheriteSmithing() {
    }

    public static void registerDefaults() {
        ResourceLocation id;
        if (!FFDItems.isNetheriteEnabled()) {
            return;
        }
        ItemStack template = FFDItems.effectiveStack(FFDItems.NETHERITE_UPGRADE_SMITHING_TEMPLATE);
        ItemStack ingot = FFDItems.effectiveStack(FFDItems.NETHERITE_INGOT);
        if (template.func_190926_b() || ingot.func_190926_b()) {
            return;
        }
        Item[] bases = new Item[]{Items.field_151048_u, Items.field_151046_w, Items.field_151056_x, Items.field_151047_v, Items.field_151012_L, Items.field_151161_ac, Items.field_151163_ad, Items.field_151173_ae, Items.field_151175_af, Items.field_151125_bZ};
        Item[] results = new Item[]{FFDItems.NETHERITE_SWORD, FFDItems.NETHERITE_PICKAXE, FFDItems.NETHERITE_AXE, FFDItems.NETHERITE_SHOVEL, FFDItems.NETHERITE_HOE, FFDItems.NETHERITE_HELMET, FFDItems.NETHERITE_CHESTPLATE, FFDItems.NETHERITE_LEGGINGS, FFDItems.NETHERITE_BOOTS, FFDItems.NETHERITE_HORSE_ARMOR};
        for (int index = 0; index < bases.length; ++index) {
            ItemStack result = FFDItems.effectiveStack(results[index]);
            if (result.func_190926_b() || WorkstationRecipes.get(WorkstationRecipes.Type.SMITHING, id = new ResourceLocation("minecraft", result.func_77973_b().getRegistryName().func_110623_a() + "_smithing")) != null) continue;
            ArrayList<Ingredient> ingredients = new ArrayList<Ingredient>();
            ingredients.add(Ingredient.func_193369_a((ItemStack[])new ItemStack[]{template}));
            final Item base = bases[index];
            ingredients.add(new Ingredient(new ItemStack[]{new ItemStack(base)}){

                public boolean apply(@Nullable ItemStack stack) {
                    return stack != null && !stack.func_190926_b() && stack.func_77973_b() == base;
                }

                public boolean isSimple() {
                    return false;
                }
            });
            ingredients.add((Ingredient)new OreIngredient("ingotNetherite"));
            ItemStack output = result.func_77946_l();
            WorkstationRecipes.register(WorkstationRecipes.Type.SMITHING, id, ingredients, inputs -> WorkstationRecipes.copySmithingData((ItemStack)inputs.get(1), output), 1, 0.0f);
        }
        ItemStack scrap = FFDItems.effectiveStack(FFDItems.NETHERITE_SCRAP);
        ItemStack debris = FFDItems.effectiveStack(FFDItems.ANCIENT_DEBRIS);
        if (!scrap.func_190926_b() && !debris.func_190926_b() && WorkstationRecipes.get(WorkstationRecipes.Type.BLASTING, id = new ResourceLocation("farmers_future_delight", "netherite_scrap_from_blasting")) == null) {
            WorkstationRecipes.register(WorkstationRecipes.Type.BLASTING, id, Arrays.asList(Ingredient.func_193369_a((ItemStack[])new ItemStack[]{debris})), scrap, 100, 2.0f);
        }
    }
}

