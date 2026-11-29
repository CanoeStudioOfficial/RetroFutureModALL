/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  crafttweaker.CraftTweakerAPI
 *  crafttweaker.IAction
 *  crafttweaker.annotations.ZenRegister
 *  crafttweaker.api.item.IIngredient
 *  crafttweaker.api.item.IItemStack
 *  crafttweaker.mc1120.item.MCItemStack
 *  javax.annotation.Nullable
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.crafting.Ingredient
 *  net.minecraft.util.ResourceLocation
 *  stanhebben.zenscript.annotations.ZenClass
 *  stanhebben.zenscript.annotations.ZenMethod
 */
package xy177.farmersfuturedelight.common.registry;

import crafttweaker.CraftTweakerAPI;
import crafttweaker.IAction;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import crafttweaker.mc1120.item.MCItemStack;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.ResourceLocation;
import stanhebben.zenscript.annotations.ZenClass;
import stanhebben.zenscript.annotations.ZenMethod;
import xy177.farmersfuturedelight.api.CompostingRules;
import xy177.farmersfuturedelight.api.WorkstationRecipes;
import xy177.farmersfuturedelight.common.registry.FFDWorkstationDefaults;

@ZenRegister
@ZenClass(value="mods.farmersfuturedelight.Workstations")
public final class FFDWorkstationScript {
    private FFDWorkstationScript() {
    }

    @ZenMethod
    public static void addRecipe(String id, String type, IIngredient[] inputs, IItemStack output, int processingTime, float experience) {
        WorkstationRecipes.Type recipeType = WorkstationRecipes.Type.valueOf(type.toUpperCase(Locale.ROOT));
        ArrayList<Ingredient> ingredients = new ArrayList<Ingredient>();
        for (int index = 0; index < inputs.length; ++index) {
            ingredients.add(FFDWorkstationScript.toIngredient(inputs[index], recipeType == WorkstationRecipes.Type.SMITHING && (index == 0 || index == 2)));
        }
        Object internalOutput = output.getInternal();
        if (!(internalOutput instanceof ItemStack) || ((ItemStack)internalOutput).func_190926_b()) {
            throw new IllegalArgumentException("Workstation output must be a valid item stack");
        }
        ResourceLocation recipeId = new ResourceLocation(id);
        ItemStack result = ((ItemStack)internalOutput).func_77946_l();
        CraftTweakerAPI.apply((IAction)FFDWorkstationScript.action("Add " + recipeType.name().toLowerCase(Locale.ROOT) + " recipe " + recipeId, () -> FFDWorkstationDefaults.applyScriptAction(() -> WorkstationRecipes.register(recipeType, recipeId, (List<Ingredient>)ingredients, result, processingTime, experience))));
    }

    @ZenMethod
    public static void addSmithingTransform(String id, @Nullable IIngredient template, IIngredient base, @Nullable IIngredient addition, IItemStack output) {
        Object internalOutput = output.getInternal();
        if (!(internalOutput instanceof ItemStack) || ((ItemStack)internalOutput).func_190926_b()) {
            throw new IllegalArgumentException("Smithing output must be a valid item stack");
        }
        ArrayList<Ingredient> ingredients = new ArrayList<Ingredient>();
        ingredients.add(FFDWorkstationScript.toIngredient(template, true));
        ingredients.add(FFDWorkstationScript.toIngredient(base));
        ingredients.add(FFDWorkstationScript.toIngredient(addition, true));
        ItemStack result = ((ItemStack)internalOutput).func_77946_l();
        ResourceLocation recipeId = new ResourceLocation(id);
        CraftTweakerAPI.apply((IAction)FFDWorkstationScript.action("Add smithing transform " + recipeId, () -> FFDWorkstationDefaults.applyScriptAction(() -> WorkstationRecipes.register(WorkstationRecipes.Type.SMITHING, recipeId, (List<Ingredient>)ingredients, inputs -> WorkstationRecipes.copySmithingData((ItemStack)inputs.get(1), result), 1, 0.0f))));
    }

    @ZenMethod
    public static void setRecipeGroup(String type, String id, String group) {
        WorkstationRecipes.Type recipeType = WorkstationRecipes.Type.valueOf(type.toUpperCase(Locale.ROOT));
        ResourceLocation recipeId = new ResourceLocation(id);
        CraftTweakerAPI.apply((IAction)FFDWorkstationScript.action("Group workstation recipe " + recipeId, () -> FFDWorkstationDefaults.applyScriptAction(() -> WorkstationRecipes.setGroup(recipeType, recipeId, group))));
    }

    @ZenMethod
    public static void removeRecipe(String type, String id) {
        WorkstationRecipes.Type recipeType = WorkstationRecipes.Type.valueOf(type.toUpperCase(Locale.ROOT));
        ResourceLocation recipeId = new ResourceLocation(id);
        CraftTweakerAPI.apply((IAction)FFDWorkstationScript.action("Remove " + recipeType.name().toLowerCase(Locale.ROOT) + " recipe " + recipeId, () -> FFDWorkstationDefaults.applyScriptAction(() -> WorkstationRecipes.remove(recipeType, recipeId))));
    }

    @ZenMethod
    public static void addCompostingRule(String id, IIngredient input, double chance, boolean villagerCanCompost) {
        ResourceLocation ruleId = new ResourceLocation(id);
        Ingredient ingredient = FFDWorkstationScript.toIngredient(input);
        CraftTweakerAPI.apply((IAction)FFDWorkstationScript.action("Add composting rule " + ruleId, () -> FFDWorkstationDefaults.applyScriptAction(() -> CompostingRules.register(ruleId, ingredient, chance, villagerCanCompost))));
    }

    @ZenMethod
    public static void removeCompostingRule(String id) {
        ResourceLocation ruleId = new ResourceLocation(id);
        CraftTweakerAPI.apply((IAction)FFDWorkstationScript.action("Remove composting rule " + ruleId, () -> FFDWorkstationDefaults.applyScriptAction(() -> CompostingRules.remove(ruleId))));
    }

    static Ingredient toIngredient(IIngredient input) {
        return FFDWorkstationScript.toIngredient(input, false);
    }

    static Ingredient toIngredient(final @Nullable IIngredient input, boolean allowEmpty) {
        if (input == null) {
            if (allowEmpty) {
                return Ingredient.field_193370_a;
            }
            throw new IllegalArgumentException("Workstation input must not be null");
        }
        ArrayList<ItemStack> alternatives = new ArrayList<ItemStack>();
        for (IItemStack item : input.getItems()) {
            Object internal = item.getInternal();
            if (!(internal instanceof ItemStack) || ((ItemStack)internal).func_190926_b()) continue;
            alternatives.add(((ItemStack)internal).func_77946_l());
        }
        if (alternatives.isEmpty()) {
            throw new IllegalArgumentException("Workstation input is empty");
        }
        return new Ingredient(alternatives.toArray(new ItemStack[0])){

            public boolean apply(@Nullable ItemStack stack) {
                return stack != null && !stack.func_190926_b() && input.matches((IItemStack)new MCItemStack(stack));
            }

            public boolean isSimple() {
                return false;
            }
        };
    }

    private static IAction action(final String description, final Runnable operation) {
        return new IAction(){

            public void apply() {
                operation.run();
            }

            public String describe() {
                return description;
            }
        };
    }
}

