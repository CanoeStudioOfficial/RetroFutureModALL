package com.canoestudio.retrofuturecore.common.registry;

import crafttweaker.annotations.ZenRegister;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenClass;
import stanhebben.zenscript.annotations.ZenMethod;
import com.canoestudio.retrofuturecore.api.CompostingRules;
import com.canoestudio.retrofuturecore.api.WorkstationRecipes.Type;

public final class RFCWorkstationScripts {
    private RFCWorkstationScripts() {
    }

    @ZenRegister
    @ZenClass("mods.retrofuturecore.Smoker")
    public static final class Smoker {
        @ZenMethod
        public static void addRecipe(IIngredient input, IItemStack output) {
            addRecipe(input, output, 100, 0.0F);
        }

        @ZenMethod
        public static void addRecipe(IIngredient input, IItemStack output, int duration) {
            addRecipe(input, output, duration, 0.0F);
        }

        @ZenMethod
        public static void addRecipe(IIngredient input, IItemStack output, int duration, float experience) {
            RFCWorkstationScriptActions.add(Type.SMOKING, new IIngredient[] {input}, output, duration, experience);
        }

        @ZenMethod
        public static void removeRecipe(IItemStack input) {
            RFCWorkstationScriptActions.remove(Type.SMOKING, new IIngredient[] {input}, null);
        }

        @ZenMethod
        public static void removeRecipeForInput(IItemStack input) {
            RFCWorkstationScriptActions.remove(Type.SMOKING, new IIngredient[] {input}, null);
        }

        @ZenMethod
        public static void removeRecipeForOutput(IItemStack output) {
            RFCWorkstationScriptActions.remove(Type.SMOKING, null, output);
        }

        @ZenMethod
        public static void clearRecipes() {
            RFCWorkstationScriptActions.clear(Type.SMOKING);
        }
    }

    @ZenRegister
    @ZenClass("mods.retrofuturecore.BlastFurnace")
    public static final class BlastFurnace {
        @ZenMethod
        public static void addRecipe(IIngredient input, IItemStack output) {
            addRecipe(input, output, 100, 0.0F);
        }

        @ZenMethod
        public static void addRecipe(IIngredient input, IItemStack output, int duration) {
            addRecipe(input, output, duration, 0.0F);
        }

        @ZenMethod
        public static void addRecipe(IIngredient input, IItemStack output, int duration, float experience) {
            RFCWorkstationScriptActions.add(Type.BLASTING, new IIngredient[] {input}, output, duration, experience);
        }

        @ZenMethod
        public static void removeRecipe(IItemStack input) {
            RFCWorkstationScriptActions.remove(Type.BLASTING, new IIngredient[] {input}, null);
        }

        @ZenMethod
        public static void removeRecipeForInput(IItemStack input) {
            RFCWorkstationScriptActions.remove(Type.BLASTING, new IIngredient[] {input}, null);
        }

        @ZenMethod
        public static void removeRecipeForOutput(IItemStack output) {
            RFCWorkstationScriptActions.remove(Type.BLASTING, null, output);
        }

        @ZenMethod
        public static void clearRecipes() {
            RFCWorkstationScriptActions.clear(Type.BLASTING);
        }
    }

    @ZenRegister
    @ZenClass("mods.retrofuturecore.Campfire")
    public static final class Campfire {
        @ZenMethod
        public static void addRecipe(IIngredient input, IItemStack output) {
            addRecipe(input, output, 600, 0.0F);
        }

        @ZenMethod
        public static void addRecipe(IIngredient input, IItemStack output, int duration) {
            addRecipe(input, output, duration, 0.0F);
        }

        @ZenMethod
        public static void addRecipe(IIngredient input, IItemStack output, int duration, float experience) {
            RFCWorkstationScriptActions.add(Type.CAMPFIRE_COOKING, new IIngredient[] {input}, output, duration, experience);
        }

        @ZenMethod
        public static void removeRecipe(IItemStack input) {
            RFCWorkstationScriptActions.remove(Type.CAMPFIRE_COOKING, new IIngredient[] {input}, null);
        }

        @ZenMethod
        public static void removeRecipeForInput(IItemStack input) {
            RFCWorkstationScriptActions.remove(Type.CAMPFIRE_COOKING, new IIngredient[] {input}, null);
        }

        @ZenMethod
        public static void removeRecipeForOutput(IItemStack output) {
            RFCWorkstationScriptActions.remove(Type.CAMPFIRE_COOKING, null, output);
        }

        @ZenMethod
        public static void clearRecipes() {
            RFCWorkstationScriptActions.clear(Type.CAMPFIRE_COOKING);
        }
    }

    @ZenRegister
    @ZenClass("mods.retrofuturecore.Stonecutter")
    public static final class Stonecutter {
        @ZenMethod
        public static void addOutput(IIngredient input, IItemStack output) {
            RFCWorkstationScriptActions.add(Type.STONECUTTING, new IIngredient[] {input}, output, 1, 0.0F);
        }

        @ZenMethod
        public static void addOutputs(IIngredient input, IItemStack... outputs) {
            for (IItemStack output : outputs) addOutput(input, output);
        }

        @ZenMethod
        public static void removeOutputs(IItemStack input, IItemStack... outputs) {
            for (IItemStack output : outputs) RFCWorkstationScriptActions.remove(Type.STONECUTTING, new IIngredient[] {input}, output);
        }

        @ZenMethod
        public static void removeRecipe(IItemStack input) {
            RFCWorkstationScriptActions.remove(Type.STONECUTTING, new IIngredient[] {input}, null);
        }

        @ZenMethod
        public static void removeAllOutputsForInput(IItemStack input) {
            removeRecipe(input);
        }

        @ZenMethod
        public static void clearRecipes() {
            RFCWorkstationScriptActions.clear(Type.STONECUTTING);
        }
    }

    @ZenRegister
    @ZenClass("mods.retrofuturecore.SmithingTable")
    public static final class SmithingTable {
        @ZenMethod
        public static void addRecipe(IIngredient base, IIngredient addition, IItemStack output) {
            addRecipe(null, base, addition, output);
        }

        @ZenMethod
        public static void addRecipe(IIngredient template, IIngredient base, IIngredient addition, IItemStack output) {
            RFCWorkstationScript.addSmithingTransform(RFCWorkstationScriptActions.nextId(), template, RFCWorkstationScriptActions.smithingBase(base), addition, output);
        }

        @ZenMethod
        public static void removeRecipe(IItemStack base, IItemStack addition) {
            removeRecipe(null, base, addition);
        }

        @ZenMethod
        public static void removeRecipe(IItemStack template, IItemStack base, IItemStack addition) {
            RFCWorkstationScriptActions.remove(Type.SMITHING, new IIngredient[] {template, RFCWorkstationScriptActions.smithingBase(base), addition}, null);
        }

        @ZenMethod
        public static void clearDefaults() {
            clearRecipes();
        }

        @ZenMethod
        public static void clearRecipes() {
            RFCWorkstationScriptActions.clear(Type.SMITHING);
        }
    }

    @ZenRegister
    @ZenClass("mods.retrofuturecore.Composter")
    public static final class Composter {
        @ZenMethod
        public static void addRecipe(IIngredient input, double chance) {
            addRecipe(input, chance, true);
        }

        @ZenMethod
        public static void addRecipe(IIngredient input, double chance, boolean villagerCanCompost) {
            RFCWorkstationScriptActions.compost(input, chance, villagerCanCompost);
        }

        @ZenMethod
        public static void removeRecipe(IItemStack input) {
            RFCWorkstationScriptActions.removeCompost(input);
        }

        @ZenMethod
        public static void clearRecipes() {
            RFCWorkstationScriptActions.apply("Clear composting rules", CompostingRules::clear);
        }

        @ZenMethod
        public static void addValidItem(IIngredient input, int rarity) {
            RFCWorkstationScriptActions.futureCompost(input, rarity);
        }

        @ZenMethod
        public static void removeValidItem(IItemStack input) {
            removeRecipe(input);
        }

        @ZenMethod
        public static void replaceValidItemChance(IIngredient input, int rarity) {
            addValidItem(input, rarity);
        }

        @ZenMethod
        public static void clearValidItems() {
            clearRecipes();
        }
    }

    @ZenRegister
    @ZenClass("mods.retrofuturecore.Grindstone")
    public static final class Grindstone {
        @ZenMethod
        public static void addRecipe(IIngredient input, IItemStack output, float experience) {
            RFCWorkstationScriptActions.add(Type.GRINDING_SINGLE, new IIngredient[] {input}, output, 1, experience);
        }

        @ZenMethod
        public static void addRecipe(IIngredient first, IIngredient second, IItemStack output, float experience) {
            RFCWorkstationScriptActions.add(Type.GRINDING, new IIngredient[] {first, second}, output, 1, experience);
        }

        @ZenMethod
        public static void removeRecipe(IItemStack input) {
            RFCWorkstationScriptActions.remove(Type.GRINDING_SINGLE, new IIngredient[] {input}, null);
        }

        @ZenMethod
        public static void removeRecipe(IItemStack first, IItemStack second) {
            RFCWorkstationScriptActions.remove(Type.GRINDING, new IIngredient[] {first, second}, null);
        }

        @ZenMethod
        public static void clearRecipes() {
            RFCWorkstationScriptActions.clear(Type.GRINDING_SINGLE);
            RFCWorkstationScriptActions.clear(Type.GRINDING);
        }
    }
}
