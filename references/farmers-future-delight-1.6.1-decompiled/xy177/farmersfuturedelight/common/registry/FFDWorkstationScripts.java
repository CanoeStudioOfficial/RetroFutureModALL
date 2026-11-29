/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  crafttweaker.annotations.ZenRegister
 *  crafttweaker.api.item.IIngredient
 *  crafttweaker.api.item.IItemStack
 *  stanhebben.zenscript.annotations.ZenClass
 *  stanhebben.zenscript.annotations.ZenMethod
 */
package xy177.farmersfuturedelight.common.registry;

import crafttweaker.annotations.ZenRegister;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenClass;
import stanhebben.zenscript.annotations.ZenMethod;
import xy177.farmersfuturedelight.api.CompostingRules;
import xy177.farmersfuturedelight.api.WorkstationRecipes;
import xy177.farmersfuturedelight.common.registry.FFDWorkstationScript;
import xy177.farmersfuturedelight.common.registry.FFDWorkstationScriptActions;

public final class FFDWorkstationScripts {
    private FFDWorkstationScripts() {
    }

    @ZenRegister
    @ZenClass(value="mods.farmersfuturedelight.Grindstone")
    public static final class Grindstone {
        @ZenMethod
        public static void addRecipe(IIngredient input, IItemStack output, float experience) {
            FFDWorkstationScriptActions.add(WorkstationRecipes.Type.GRINDING_SINGLE, new IIngredient[]{input}, output, 1, experience);
        }

        @ZenMethod
        public static void addRecipe(IIngredient first, IIngredient second, IItemStack output, float experience) {
            FFDWorkstationScriptActions.add(WorkstationRecipes.Type.GRINDING, new IIngredient[]{first, second}, output, 1, experience);
        }

        @ZenMethod
        public static void removeRecipe(IItemStack input) {
            FFDWorkstationScriptActions.remove(WorkstationRecipes.Type.GRINDING_SINGLE, new IIngredient[]{input}, null);
        }

        @ZenMethod
        public static void removeRecipe(IItemStack first, IItemStack second) {
            FFDWorkstationScriptActions.remove(WorkstationRecipes.Type.GRINDING, new IIngredient[]{first, second}, null);
        }

        @ZenMethod
        public static void clearRecipes() {
            FFDWorkstationScriptActions.clear(WorkstationRecipes.Type.GRINDING_SINGLE);
            FFDWorkstationScriptActions.clear(WorkstationRecipes.Type.GRINDING);
        }
    }

    @ZenRegister
    @ZenClass(value="mods.farmersfuturedelight.Composter")
    public static final class Composter {
        @ZenMethod
        public static void addRecipe(IIngredient input, double chance) {
            Composter.addRecipe(input, chance, true);
        }

        @ZenMethod
        public static void addRecipe(IIngredient input, double chance, boolean villagerCanCompost) {
            FFDWorkstationScriptActions.compost(input, chance, villagerCanCompost);
        }

        @ZenMethod
        public static void removeRecipe(IItemStack input) {
            FFDWorkstationScriptActions.removeCompost((IIngredient)input);
        }

        @ZenMethod
        public static void clearRecipes() {
            FFDWorkstationScriptActions.apply("Clear composting rules", CompostingRules::clear);
        }

        @ZenMethod
        public static void addValidItem(IIngredient input, int rarity) {
            FFDWorkstationScriptActions.futureCompost(input, rarity);
        }

        @ZenMethod
        public static void removeValidItem(IItemStack input) {
            Composter.removeRecipe(input);
        }

        @ZenMethod
        public static void replaceValidItemChance(IIngredient input, int rarity) {
            Composter.addValidItem(input, rarity);
        }

        @ZenMethod
        public static void clearValidItems() {
            Composter.clearRecipes();
        }
    }

    @ZenRegister
    @ZenClass(value="mods.farmersfuturedelight.SmithingTable")
    public static final class SmithingTable {
        @ZenMethod
        public static void addRecipe(IIngredient base, IIngredient addition, IItemStack output) {
            SmithingTable.addRecipe(null, base, addition, output);
        }

        @ZenMethod
        public static void addRecipe(IIngredient template, IIngredient base, IIngredient addition, IItemStack output) {
            FFDWorkstationScript.addSmithingTransform(FFDWorkstationScriptActions.nextId(), template, FFDWorkstationScriptActions.smithingBase(base), addition, output);
        }

        @ZenMethod
        public static void removeRecipe(IItemStack base, IItemStack addition) {
            SmithingTable.removeRecipe(null, base, addition);
        }

        @ZenMethod
        public static void removeRecipe(IItemStack template, IItemStack base, IItemStack addition) {
            FFDWorkstationScriptActions.remove(WorkstationRecipes.Type.SMITHING, new IIngredient[]{template, FFDWorkstationScriptActions.smithingBase((IIngredient)base), addition}, null);
        }

        @ZenMethod
        public static void clearDefaults() {
            SmithingTable.clearRecipes();
        }

        @ZenMethod
        public static void clearRecipes() {
            FFDWorkstationScriptActions.clear(WorkstationRecipes.Type.SMITHING);
        }
    }

    @ZenRegister
    @ZenClass(value="mods.farmersfuturedelight.Stonecutter")
    public static final class Stonecutter {
        @ZenMethod
        public static void addOutput(IIngredient input, IItemStack output) {
            FFDWorkstationScriptActions.add(WorkstationRecipes.Type.STONECUTTING, new IIngredient[]{input}, output, 1, 0.0f);
        }

        @ZenMethod
        public static void addOutputs(IIngredient input, IItemStack ... outputs) {
            for (IItemStack output : outputs) {
                Stonecutter.addOutput(input, output);
            }
        }

        @ZenMethod
        public static void removeOutputs(IItemStack input, IItemStack ... outputs) {
            for (IItemStack output : outputs) {
                FFDWorkstationScriptActions.remove(WorkstationRecipes.Type.STONECUTTING, new IIngredient[]{input}, output);
            }
        }

        @ZenMethod
        public static void removeRecipe(IItemStack input) {
            FFDWorkstationScriptActions.remove(WorkstationRecipes.Type.STONECUTTING, new IIngredient[]{input}, null);
        }

        @ZenMethod
        public static void removeAllOutputsForInput(IItemStack input) {
            Stonecutter.removeRecipe(input);
        }

        @ZenMethod
        public static void clearRecipes() {
            FFDWorkstationScriptActions.clear(WorkstationRecipes.Type.STONECUTTING);
        }
    }

    @ZenRegister
    @ZenClass(value="mods.farmersfuturedelight.Campfire")
    public static final class Campfire {
        @ZenMethod
        public static void addRecipe(IIngredient input, IItemStack output) {
            Campfire.addRecipe(input, output, 600, 0.0f);
        }

        @ZenMethod
        public static void addRecipe(IIngredient input, IItemStack output, int duration) {
            Campfire.addRecipe(input, output, duration, 0.0f);
        }

        @ZenMethod
        public static void addRecipe(IIngredient input, IItemStack output, int duration, float experience) {
            FFDWorkstationScriptActions.add(WorkstationRecipes.Type.CAMPFIRE_COOKING, new IIngredient[]{input}, output, duration, experience);
        }

        @ZenMethod
        public static void removeRecipe(IItemStack input) {
            FFDWorkstationScriptActions.remove(WorkstationRecipes.Type.CAMPFIRE_COOKING, new IIngredient[]{input}, null);
        }

        @ZenMethod
        public static void removeRecipeForInput(IItemStack input) {
            FFDWorkstationScriptActions.remove(WorkstationRecipes.Type.CAMPFIRE_COOKING, new IIngredient[]{input}, null);
        }

        @ZenMethod
        public static void removeRecipeForOutput(IItemStack output) {
            FFDWorkstationScriptActions.remove(WorkstationRecipes.Type.CAMPFIRE_COOKING, null, output);
        }

        @ZenMethod
        public static void clearRecipes() {
            FFDWorkstationScriptActions.clear(WorkstationRecipes.Type.CAMPFIRE_COOKING);
        }
    }

    @ZenRegister
    @ZenClass(value="mods.farmersfuturedelight.BlastFurnace")
    public static final class BlastFurnace {
        @ZenMethod
        public static void addRecipe(IIngredient input, IItemStack output) {
            BlastFurnace.addRecipe(input, output, 100, 0.0f);
        }

        @ZenMethod
        public static void addRecipe(IIngredient input, IItemStack output, int duration) {
            BlastFurnace.addRecipe(input, output, duration, 0.0f);
        }

        @ZenMethod
        public static void addRecipe(IIngredient input, IItemStack output, int duration, float experience) {
            FFDWorkstationScriptActions.add(WorkstationRecipes.Type.BLASTING, new IIngredient[]{input}, output, duration, experience);
        }

        @ZenMethod
        public static void removeRecipe(IItemStack input) {
            FFDWorkstationScriptActions.remove(WorkstationRecipes.Type.BLASTING, new IIngredient[]{input}, null);
        }

        @ZenMethod
        public static void removeRecipeForInput(IItemStack input) {
            FFDWorkstationScriptActions.remove(WorkstationRecipes.Type.BLASTING, new IIngredient[]{input}, null);
        }

        @ZenMethod
        public static void removeRecipeForOutput(IItemStack output) {
            FFDWorkstationScriptActions.remove(WorkstationRecipes.Type.BLASTING, null, output);
        }

        @ZenMethod
        public static void clearRecipes() {
            FFDWorkstationScriptActions.clear(WorkstationRecipes.Type.BLASTING);
        }
    }

    @ZenRegister
    @ZenClass(value="mods.farmersfuturedelight.Smoker")
    public static final class Smoker {
        @ZenMethod
        public static void addRecipe(IIngredient input, IItemStack output) {
            Smoker.addRecipe(input, output, 100, 0.0f);
        }

        @ZenMethod
        public static void addRecipe(IIngredient input, IItemStack output, int duration) {
            Smoker.addRecipe(input, output, duration, 0.0f);
        }

        @ZenMethod
        public static void addRecipe(IIngredient input, IItemStack output, int duration, float experience) {
            FFDWorkstationScriptActions.add(WorkstationRecipes.Type.SMOKING, new IIngredient[]{input}, output, duration, experience);
        }

        @ZenMethod
        public static void removeRecipe(IItemStack input) {
            FFDWorkstationScriptActions.remove(WorkstationRecipes.Type.SMOKING, new IIngredient[]{input}, null);
        }

        @ZenMethod
        public static void removeRecipeForInput(IItemStack input) {
            FFDWorkstationScriptActions.remove(WorkstationRecipes.Type.SMOKING, new IIngredient[]{input}, null);
        }

        @ZenMethod
        public static void removeRecipeForOutput(IItemStack output) {
            FFDWorkstationScriptActions.remove(WorkstationRecipes.Type.SMOKING, null, output);
        }

        @ZenMethod
        public static void clearRecipes() {
            FFDWorkstationScriptActions.clear(WorkstationRecipes.Type.SMOKING);
        }
    }
}

