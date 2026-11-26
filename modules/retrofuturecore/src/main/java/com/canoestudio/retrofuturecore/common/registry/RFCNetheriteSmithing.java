package com.canoestudio.retrofuturecore.common.registry;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.oredict.OreIngredient;
import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.api.WorkstationRecipes;

public final class RFCNetheriteSmithing {
    private RFCNetheriteSmithing() {
    }

    public static void registerDefaults() {
        if (!RFCItems.isNetheriteEnabled()) {
            return;
        }
        ItemStack template = RFCItems.effectiveStack(RFCItems.NETHERITE_UPGRADE_SMITHING_TEMPLATE);
        ItemStack ingot = RFCItems.effectiveStack(RFCItems.NETHERITE_INGOT);
        if (template.isEmpty() || ingot.isEmpty()) {
            return;
        }
        Item[] bases = {
                Items.DIAMOND_SWORD, Items.DIAMOND_PICKAXE, Items.DIAMOND_AXE,
                Items.DIAMOND_SHOVEL, Items.DIAMOND_HOE, Items.DIAMOND_HELMET,
                Items.DIAMOND_CHESTPLATE, Items.DIAMOND_LEGGINGS, Items.DIAMOND_BOOTS,
                Items.DIAMOND_HORSE_ARMOR
        };
        Item[] results = {
                RFCItems.NETHERITE_SWORD, RFCItems.NETHERITE_PICKAXE,
                RFCItems.NETHERITE_AXE, RFCItems.NETHERITE_SHOVEL,
                RFCItems.NETHERITE_HOE, RFCItems.NETHERITE_HELMET,
                RFCItems.NETHERITE_CHESTPLATE, RFCItems.NETHERITE_LEGGINGS,
                RFCItems.NETHERITE_BOOTS, RFCItems.NETHERITE_HORSE_ARMOR
        };
        for (int index = 0; index < bases.length; index++) {
            ItemStack result = RFCItems.effectiveStack(results[index]);
            if (result.isEmpty()) {
                continue;
            }
            ResourceLocation id = new ResourceLocation("minecraft",
                    result.getItem().getRegistryName().getPath() + "_smithing");
            if (WorkstationRecipes.get(WorkstationRecipes.Type.SMITHING, id) != null) {
                continue;
            }
            List<Ingredient> ingredients = new ArrayList<>();
            ingredients.add(Ingredient.fromStacks(template));
            Item base = bases[index];
            ingredients.add(new Ingredient(new ItemStack(base)) {
                @Override
                public boolean apply(@Nullable ItemStack stack) {
                    return stack != null && !stack.isEmpty() && stack.getItem() == base;
                }

                @Override
                public boolean isSimple() {
                    return false;
                }
            });
            ingredients.add(new OreIngredient("ingotNetherite"));
            ItemStack output = result.copy();
            WorkstationRecipes.register(WorkstationRecipes.Type.SMITHING, id, ingredients,
                    inputs -> WorkstationRecipes.copySmithingData(inputs.get(1), output), 1, 0.0F);
        }
        ItemStack scrap = RFCItems.effectiveStack(RFCItems.NETHERITE_SCRAP);
        ItemStack debris = RFCItems.effectiveStack(RFCItems.ANCIENT_DEBRIS);
        if (!scrap.isEmpty() && !debris.isEmpty()) {
            ResourceLocation id = new ResourceLocation(RetrofutureCore.MODID,
                    "netherite_scrap_from_blasting");
            if (WorkstationRecipes.get(WorkstationRecipes.Type.BLASTING, id) == null) {
                WorkstationRecipes.register(WorkstationRecipes.Type.BLASTING, id,
                        Arrays.asList(Ingredient.fromStacks(debris)), scrap, 100, 2.0F);
            }
        }
    }
}
