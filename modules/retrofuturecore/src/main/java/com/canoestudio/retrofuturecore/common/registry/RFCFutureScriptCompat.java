package com.canoestudio.retrofuturecore.common.registry;

import crafttweaker.CraftTweakerAPI;
import net.minecraftforge.fml.common.Loader;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenClass;
import stanhebben.zenscript.annotations.ZenMethod;

public final class RFCFutureScriptCompat {
    private RFCFutureScriptCompat() {
    }

    public static void register() {
        if (Loader.isModLoaded("futuremc")) return;
        CraftTweakerAPI.registerClass(Smoker.class);
        CraftTweakerAPI.registerClass(BlastFurnace.class);
        CraftTweakerAPI.registerClass(Campfire.class);
        CraftTweakerAPI.registerClass(Stonecutter.class);
        CraftTweakerAPI.registerClass(SmithingTable.class);
        CraftTweakerAPI.registerClass(Composter.class);
    }

    @ZenClass("mods.futuremc.Smoker")
    public static final class Smoker {
        @ZenMethod
        public static void addRecipe(IIngredient input, IItemStack output) {
            RFCWorkstationScripts.Smoker.addRecipe(input, output);
        }

        @ZenMethod
        public static void addRecipe(IIngredient input, IItemStack output, int duration) {
            RFCWorkstationScripts.Smoker.addRecipe(input, output, duration);
        }

        @ZenMethod
        public static void addRecipe(IIngredient input, IItemStack output, int duration, float experience) {
            RFCWorkstationScripts.Smoker.addRecipe(input, output, duration, experience);
        }

        @ZenMethod
        public static void removeRecipe(IItemStack input) {
            RFCWorkstationScripts.Smoker.removeRecipe(input);
        }

        @ZenMethod
        public static void removeRecipeForInput(IItemStack input) {
            RFCWorkstationScripts.Smoker.removeRecipeForInput(input);
        }

        @ZenMethod
        public static void removeRecipeForOutput(IItemStack output) {
            RFCWorkstationScripts.Smoker.removeRecipeForOutput(output);
        }

        @ZenMethod
        public static void clearRecipes() {
            RFCWorkstationScripts.Smoker.clearRecipes();
        }
    }

    @ZenClass("mods.futuremc.BlastFurnace")
    public static final class BlastFurnace {
        @ZenMethod
        public static void addRecipe(IIngredient input, IItemStack output) {
            RFCWorkstationScripts.BlastFurnace.addRecipe(input, output);
        }

        @ZenMethod
        public static void addRecipe(IIngredient input, IItemStack output, int duration) {
            RFCWorkstationScripts.BlastFurnace.addRecipe(input, output, duration);
        }

        @ZenMethod
        public static void addRecipe(IIngredient input, IItemStack output, int duration, float experience) {
            RFCWorkstationScripts.BlastFurnace.addRecipe(input, output, duration, experience);
        }

        @ZenMethod
        public static void removeRecipe(IItemStack input) {
            RFCWorkstationScripts.BlastFurnace.removeRecipe(input);
        }

        @ZenMethod
        public static void removeRecipeForInput(IItemStack input) {
            RFCWorkstationScripts.BlastFurnace.removeRecipeForInput(input);
        }

        @ZenMethod
        public static void removeRecipeForOutput(IItemStack output) {
            RFCWorkstationScripts.BlastFurnace.removeRecipeForOutput(output);
        }

        @ZenMethod
        public static void clearRecipes() {
            RFCWorkstationScripts.BlastFurnace.clearRecipes();
        }
    }

    @ZenClass("mods.futuremc.Campfire")
    public static final class Campfire {
        @ZenMethod
        public static void addRecipe(IIngredient input, IItemStack output) {
            RFCWorkstationScripts.Campfire.addRecipe(input, output);
        }

        @ZenMethod
        public static void addRecipe(IIngredient input, IItemStack output, int duration) {
            RFCWorkstationScripts.Campfire.addRecipe(input, output, duration);
        }

        @ZenMethod
        public static void addRecipe(IIngredient input, IItemStack output, int duration, float experience) {
            RFCWorkstationScripts.Campfire.addRecipe(input, output, duration, experience);
        }

        @ZenMethod
        public static void removeRecipe(IItemStack input) {
            RFCWorkstationScripts.Campfire.removeRecipe(input);
        }

        @ZenMethod
        public static void removeRecipeForInput(IItemStack input) {
            RFCWorkstationScripts.Campfire.removeRecipeForInput(input);
        }

        @ZenMethod
        public static void removeRecipeForOutput(IItemStack output) {
            RFCWorkstationScripts.Campfire.removeRecipeForOutput(output);
        }

        @ZenMethod
        public static void clearRecipes() {
            RFCWorkstationScripts.Campfire.clearRecipes();
        }
    }

    @ZenClass("mods.futuremc.Stonecutter")
    public static final class Stonecutter {
        @ZenMethod
        public static void addOutput(IIngredient input, IItemStack output) {
            RFCWorkstationScripts.Stonecutter.addOutput(input, output);
        }

        @ZenMethod
        public static void addOutputs(IIngredient input, IItemStack... outputs) {
            RFCWorkstationScripts.Stonecutter.addOutputs(input, outputs);
        }

        @ZenMethod
        public static void removeOutputs(IItemStack input, IItemStack... outputs) {
            RFCWorkstationScripts.Stonecutter.removeOutputs(input, outputs);
        }

        @ZenMethod
        public static void removeRecipe(IItemStack input) {
            RFCWorkstationScripts.Stonecutter.removeRecipe(input);
        }

        @ZenMethod
        public static void removeAllOutputsForInput(IItemStack input) {
            RFCWorkstationScripts.Stonecutter.removeAllOutputsForInput(input);
        }

        @ZenMethod
        public static void clearRecipes() {
            RFCWorkstationScripts.Stonecutter.clearRecipes();
        }
    }

    @ZenClass("mods.futuremc.SmithingTable")
    public static final class SmithingTable {
        @ZenMethod
        public static void addRecipe(IIngredient base, IIngredient addition, IItemStack output) {
            RFCWorkstationScripts.SmithingTable.addRecipe(base, addition, output);
        }

        @ZenMethod
        public static void addRecipe(IIngredient template, IIngredient base, IIngredient addition, IItemStack output) {
            RFCWorkstationScripts.SmithingTable.addRecipe(template, base, addition, output);
        }

        @ZenMethod
        public static void removeRecipe(IItemStack base, IItemStack addition) {
            RFCWorkstationScripts.SmithingTable.removeRecipe(base, addition);
        }

        @ZenMethod
        public static void removeRecipe(IItemStack template, IItemStack base, IItemStack addition) {
            RFCWorkstationScripts.SmithingTable.removeRecipe(template, base, addition);
        }

        @ZenMethod
        public static void clearDefaults() {
            RFCWorkstationScripts.SmithingTable.clearDefaults();
        }

        @ZenMethod
        public static void clearRecipes() {
            RFCWorkstationScripts.SmithingTable.clearRecipes();
        }
    }

    @ZenClass("mods.futuremc.Composter")
    public static final class Composter {
        @ZenMethod
        public static void addRecipe(IIngredient input, double chance) {
            RFCWorkstationScripts.Composter.addRecipe(input, chance);
        }

        @ZenMethod
        public static void addRecipe(IIngredient input, double chance, boolean villagerCanCompost) {
            RFCWorkstationScripts.Composter.addRecipe(input, chance, villagerCanCompost);
        }

        @ZenMethod
        public static void removeRecipe(IItemStack input) {
            RFCWorkstationScripts.Composter.removeRecipe(input);
        }

        @ZenMethod
        public static void clearRecipes() {
            RFCWorkstationScripts.Composter.clearRecipes();
        }

        @ZenMethod
        public static void addValidItem(IIngredient input, int rarity) {
            RFCWorkstationScripts.Composter.addValidItem(input, rarity);
        }

        @ZenMethod
        public static void removeValidItem(IItemStack input) {
            RFCWorkstationScripts.Composter.removeValidItem(input);
        }

        @ZenMethod
        public static void replaceValidItemChance(IIngredient input, int rarity) {
            RFCWorkstationScripts.Composter.replaceValidItemChance(input, rarity);
        }

        @ZenMethod
        public static void clearValidItems() {
            RFCWorkstationScripts.Composter.clearValidItems();
        }
    }
}
