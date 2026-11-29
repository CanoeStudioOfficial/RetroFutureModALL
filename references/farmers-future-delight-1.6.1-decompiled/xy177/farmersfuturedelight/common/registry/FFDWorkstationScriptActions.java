/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  crafttweaker.CraftTweakerAPI
 *  crafttweaker.IAction
 *  crafttweaker.api.item.IIngredient
 *  crafttweaker.api.item.IItemStack
 *  crafttweaker.mc1120.item.MCItemStack
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.crafting.Ingredient
 */
package xy177.farmersfuturedelight.common.registry;

import crafttweaker.CraftTweakerAPI;
import crafttweaker.IAction;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import crafttweaker.mc1120.item.MCItemStack;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLong;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import xy177.farmersfuturedelight.api.CompostingRules;
import xy177.farmersfuturedelight.api.WorkstationRecipes;
import xy177.farmersfuturedelight.common.registry.FFDWorkstationDefaults;
import xy177.farmersfuturedelight.common.registry.FFDWorkstationScript;

final class FFDWorkstationScriptActions {
    private static final AtomicLong NEXT_ID = new AtomicLong();

    private FFDWorkstationScriptActions() {
    }

    static String nextId() {
        return "farmers_future_delight:script/" + NEXT_ID.incrementAndGet();
    }

    static void apply(final String description, final Runnable operation) {
        CraftTweakerAPI.apply((IAction)new IAction(){

            public void apply() {
                FFDWorkstationDefaults.applyScriptAction(operation);
            }

            public String describe() {
                return description;
            }
        });
    }

    static void add(WorkstationRecipes.Type type, IIngredient[] inputs, IItemStack output, int time, float experience) {
        FFDWorkstationScript.addRecipe(FFDWorkstationScriptActions.nextId(), type.name(), inputs, output, time, experience);
    }

    static IIngredient smithingBase(IIngredient base) {
        IItemStack stack;
        ItemStack internal;
        if (base instanceof IItemStack && (internal = (ItemStack)(stack = (IItemStack)base).getInternal()).func_77984_f() && internal.func_77960_j() == 0) {
            return stack.withDamage(Short.MAX_VALUE);
        }
        return base;
    }

    static void clear(WorkstationRecipes.Type type) {
        FFDWorkstationScriptActions.apply("Clear " + (Object)((Object)type) + " recipes", () -> WorkstationRecipes.clear(type));
    }

    static void remove(WorkstationRecipes.Type type, IIngredient[] inputs, IItemStack output) {
        Ingredient[] selectors;
        Ingredient[] ingredientArray = selectors = inputs == null ? null : new Ingredient[inputs.length];
        if (inputs != null) {
            if (inputs.length != type.getInputCount()) {
                throw new IllegalArgumentException("Wrong input count");
            }
            for (int index = 0; index < inputs.length; ++index) {
                selectors[index] = FFDWorkstationScript.toIngredient(inputs[index], type == WorkstationRecipes.Type.SMITHING && index != 1);
            }
        }
        FFDWorkstationScriptActions.apply("Remove matching " + (Object)((Object)type) + " recipes", () -> {
            for (WorkstationRecipes.Recipe recipe : WorkstationRecipes.getRecipes(type)) {
                ArrayList<ItemStack> samples = new ArrayList<ItemStack>();
                boolean matches = true;
                for (int index = 0; index < recipe.getIngredients().size(); ++index) {
                    Ingredient ingredient = recipe.getIngredients().get(index);
                    Ingredient selector = selectors == null ? null : selectors[index];
                    ItemStack sample = FFDWorkstationScriptActions.sample(ingredient, selector);
                    if (selector != null && (ingredient == Ingredient.field_193370_a ? selector != Ingredient.field_193370_a : sample.func_190926_b())) {
                        matches = false;
                        break;
                    }
                    samples.add(sample);
                }
                if (!matches || output != null && !output.matches((IItemStack)new MCItemStack(recipe.assemble(samples)))) continue;
                WorkstationRecipes.remove(type, recipe.getId());
            }
        });
    }

    private static ItemStack sample(Ingredient ingredient, Ingredient selector) {
        if (ingredient == Ingredient.field_193370_a) {
            return ItemStack.field_190927_a;
        }
        ArrayList<ItemStack> candidates = new ArrayList<ItemStack>(Arrays.asList(ingredient.func_193365_a()));
        if (selector != null) {
            candidates.addAll(Arrays.asList(selector.func_193365_a()));
        }
        for (ItemStack candidate : candidates) {
            ItemStack stack = candidate.func_77946_l();
            if (stack.func_77960_j() == Short.MAX_VALUE) {
                stack.func_77964_b(0);
            }
            if (!ingredient.apply(stack) || selector != null && !selector.apply(stack)) continue;
            return stack;
        }
        return ItemStack.field_190927_a;
    }

    static void removeCompost(IIngredient input) {
        Ingredient selector = FFDWorkstationScript.toIngredient(input);
        FFDWorkstationScriptActions.apply("Remove matching composting rules", () -> {
            for (CompostingRules.Rule rule : CompostingRules.getRules()) {
                if (FFDWorkstationScriptActions.sample(rule.getIngredient(), selector).func_190926_b()) continue;
                CompostingRules.remove(rule.getId());
            }
        });
    }

    static void compost(IIngredient input, double chance, boolean villagerCanCompost) {
        if (!Double.isFinite(chance) || chance < 0.0 || chance > 1.0) {
            throw new IllegalArgumentException("Composting chance must be between 0 and 1");
        }
        FFDWorkstationScript.addCompostingRule(FFDWorkstationScriptActions.nextId(), input, chance, villagerCanCompost);
    }

    static void futureCompost(IIngredient input, int rarity) {
        if (rarity < 0 || rarity > 100) {
            throw new IllegalArgumentException("Composting rarity must be 0 to 100");
        }
        FFDWorkstationScriptActions.compost(input, (double)Math.min(100, rarity + 1) / 100.0, true);
    }
}

