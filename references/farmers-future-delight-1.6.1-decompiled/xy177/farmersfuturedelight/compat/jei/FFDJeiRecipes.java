/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  mezz.jei.api.recipe.IStackHelper
 *  net.minecraft.block.Block
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.init.Items
 *  net.minecraft.item.EnumDyeColor
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemMonsterPlacer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.crafting.Ingredient
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.tileentity.BannerPattern
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.village.MerchantRecipe
 *  net.minecraft.village.MerchantRecipeList
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 *  net.minecraftforge.fml.common.registry.VillagerRegistry$VillagerProfession
 *  org.apache.logging.log4j.LogManager
 */
package xy177.farmersfuturedelight.compat.jei;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import mezz.jei.api.recipe.IStackHelper;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.resources.I18n;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemMonsterPlacer;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.BannerPattern;
import net.minecraft.util.ResourceLocation;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.village.MerchantRecipeList;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.common.registry.VillagerRegistry;
import org.apache.logging.log4j.LogManager;
import xy177.farmersfuturedelight.api.ArmorTrims;
import xy177.farmersfuturedelight.api.CompostingRules;
import xy177.farmersfuturedelight.api.WorkstationRecipes;
import xy177.farmersfuturedelight.common.item.ItemBannerPattern;
import xy177.farmersfuturedelight.common.registry.FFDArmorTrims;
import xy177.farmersfuturedelight.common.registry.FFDBannerPatterns;
import xy177.farmersfuturedelight.common.registry.FFDEntities;
import xy177.farmersfuturedelight.common.registry.FFDModernVillagerTrades;
import xy177.farmersfuturedelight.common.registry.FFDProfessionWorkstations;
import xy177.farmersfuturedelight.common.registry.FFDTradeConfiguration;
import xy177.farmersfuturedelight.common.registry.FFDTradeDisplay;
import xy177.farmersfuturedelight.common.registry.FFDWanderingTraderTrades;
import xy177.farmersfuturedelight.compat.jei.FFDJeiRecipe;

final class FFDJeiRecipes {
    private FFDJeiRecipes() {
    }

    static List<FFDJeiRecipe> workstation(WorkstationRecipes.Type type, IStackHelper helper) {
        ArrayList<FFDJeiRecipe> result = new ArrayList<FFDJeiRecipe>();
        for (WorkstationRecipes.Recipe source : WorkstationRecipes.getRecipes(type)) {
            if (FFDArmorTrims.isTrimRecipe(source)) {
                FFDJeiRecipes.trimPreviews(result, source, helper);
                continue;
            }
            FFDJeiRecipe display = new FFDJeiRecipe();
            ArrayList<ItemStack> representative = new ArrayList<ItemStack>();
            boolean available = true;
            for (Ingredient ingredient : source.getIngredients()) {
                ArrayList<ItemStack> candidates = new ArrayList<ItemStack>();
                for (ItemStack candidate : helper.getAllSubtypes(Arrays.asList(ingredient.func_193365_a()))) {
                    if (candidate.func_190926_b() || !ingredient.apply(candidate) || type.getInputCount() == 1 && type != WorkstationRecipes.Type.STONECUTTING && WorkstationRecipes.find(type, Collections.singletonList(candidate)) != source) continue;
                    candidates.add(candidate.func_77946_l());
                }
                if (ingredient != Ingredient.field_193370_a && candidates.isEmpty()) {
                    available = false;
                }
                display.inputs.add(candidates);
                representative.add(candidates.isEmpty() ? ItemStack.field_190927_a : (ItemStack)candidates.get(0));
            }
            if (!available) continue;
            ItemStack output = source.assemble(representative);
            if (output.func_190926_b()) {
                LogManager.getLogger((String)"FFD JEI").warn("No preview result for workstation recipe {}; dynamic assemblers may require specific inputs", (Object)source.getId());
                continue;
            }
            display.output(output);
            display.seconds = type == WorkstationRecipes.Type.SMOKING || type == WorkstationRecipes.Type.BLASTING || type == WorkstationRecipes.Type.CAMPFIRE_COOKING ? Math.max(1, (source.getProcessingTime() + 19) / 20) : 0;
            display.experience = type == WorkstationRecipes.Type.CAMPFIRE_COOKING ? 0.0f : source.getExperience();
            display.processingTime = source.getProcessingTime();
            result.add(display);
        }
        return result;
    }

    private static void trimPreviews(List<FFDJeiRecipe> result, WorkstationRecipes.Recipe source, IStackHelper helper) {
        ItemStack template = source.getIngredients().get(0).func_193365_a()[0];
        List bases = helper.getAllSubtypes(Arrays.asList(source.getIngredients().get(1).func_193365_a()));
        for (ArmorTrims.Material material : ArmorTrims.getMaterials()) {
            ArrayList<ItemStack> additions = new ArrayList<ItemStack>();
            for (ItemStack stack : helper.getAllSubtypes(Arrays.asList(material.input.func_193365_a()))) {
                if (ArmorTrims.findMaterial(stack) != material || !additions.stream().noneMatch(existing -> ItemStack.func_179545_c((ItemStack)existing, (ItemStack)stack))) continue;
                additions.add(stack);
            }
            if (additions.isEmpty()) continue;
            ArrayList<ItemStack> validBases = new ArrayList<ItemStack>();
            ArrayList<ItemStack> outputs = new ArrayList<ItemStack>();
            for (ItemStack base : bases) {
                ItemStack output;
                List<ItemStack> inputs = Arrays.asList(template, base, (ItemStack)additions.get(0));
                if (WorkstationRecipes.find(WorkstationRecipes.Type.SMITHING, inputs) != source || (output = source.assemble(inputs)).func_190926_b()) continue;
                validBases.add(base);
                outputs.add(output);
            }
            if (outputs.isEmpty()) continue;
            FFDJeiRecipe display = new FFDJeiRecipe().input(template);
            display.inputs.add(validBases);
            display.inputs.add(additions);
            display.outputs.add(outputs);
            display.armorTrim = true;
            result.add(display);
        }
    }

    static List<FFDJeiRecipe> composting() {
        ArrayList<FFDJeiRecipe> result = new ArrayList<FFDJeiRecipe>();
        for (CompostingRules.Rule rule : CompostingRules.getRules()) {
            FFDJeiRecipe display = new FFDJeiRecipe();
            ArrayList<ItemStack> inputs = new ArrayList<ItemStack>();
            for (ItemStack stack : rule.getIngredient().func_193365_a()) {
                if (CompostingRules.find(stack) != rule) continue;
                inputs.add(stack.func_77946_l());
            }
            if (inputs.isEmpty()) continue;
            display.inputs.add(inputs);
            display.chance = rule.getChance();
            result.add(display);
        }
        return result;
    }

    static List<FFDJeiRecipe> loom() {
        ArrayList<FFDJeiRecipe> result = new ArrayList<FFDJeiRecipe>();
        for (Item item : ForgeRegistries.ITEMS) {
            if (!(item instanceof ItemBannerPattern)) continue;
            result.add(FFDJeiRecipes.pattern(new ItemStack(item), ((ItemBannerPattern)item).getPattern()));
        }
        for (BannerPattern pattern : BannerPattern.values()) {
            if (!pattern.func_190999_e() || !FFDBannerPatterns.ingredientPatterns(pattern.func_190998_f()).contains(pattern)) continue;
            result.add(FFDJeiRecipes.pattern(pattern.func_190998_f(), pattern));
        }
        return result;
    }

    private static FFDJeiRecipe pattern(ItemStack source, BannerPattern pattern) {
        FFDJeiRecipe display = new FFDJeiRecipe().input(source);
        ItemStack banner = new ItemStack(Items.field_179564_cE, 1, EnumDyeColor.WHITE.func_176767_b());
        NBTTagCompound layer = new NBTTagCompound();
        layer.func_74778_a("Pattern", pattern.func_190993_b());
        layer.func_74768_a("Color", EnumDyeColor.BLACK.func_176767_b());
        NBTTagList layers = new NBTTagList();
        layers.func_74742_a((NBTBase)layer);
        banner.func_190925_c("BlockEntityTag").func_74782_a("Patterns", (NBTBase)layers);
        display.output(banner);
        display.bannerPattern = pattern;
        return display;
    }

    static List<FFDJeiRecipe> professions() {
        ArrayList<FFDJeiRecipe> result = new ArrayList<FFDJeiRecipe>();
        for (VillagerRegistry.VillagerProfession profession : ForgeRegistries.VILLAGER_PROFESSIONS) {
            List<String> careers = FFDProfessionWorkstations.careerNames(profession);
            for (int careerIndex = 0; careerIndex < careers.size(); ++careerIndex) {
                String career = careers.get(careerIndex);
                ArrayList<ItemStack> blocks = new ArrayList<ItemStack>();
                FFDJeiRecipe display = new FFDJeiRecipe();
                for (FFDProfessionWorkstations.WorkstationMapping mapping : FFDProfessionWorkstations.getMappings(profession.getRegistryName(), career)) {
                    for (IBlockState state : mapping.getMatchingStates()) {
                        ItemStack stack = FFDJeiRecipes.workstationStack(state);
                        if (stack.func_190926_b() || !blocks.stream().noneMatch(existing -> ItemStack.func_77989_b((ItemStack)existing, (ItemStack)stack))) continue;
                        blocks.add(stack);
                    }
                }
                if (blocks.isEmpty()) continue;
                display.outputs.add(blocks);
                display.profession = profession;
                display.career = careerIndex;
                display.heading = FFDJeiRecipes.careerName(career);
                result.add(display);
            }
        }
        return result;
    }

    static String careerName(String career) {
        String key = "entity.Villager." + career;
        return I18n.func_188566_a((String)key) ? I18n.func_135052_a((String)key, (Object[])new Object[0]) : career;
    }

    static List<FFDJeiRecipe> trades() {
        ArrayList<FFDJeiRecipe> result = new ArrayList<FFDJeiRecipe>();
        Map<String, JsonObject> groups = FFDModernVillagerTrades.getDisplayGroups();
        for (Object profession : ForgeRegistries.VILLAGER_PROFESSIONS) {
            ResourceLocation resourceLocation = profession.getRegistryName();
            if (resourceLocation == null || !"minecraft".equals(resourceLocation.func_110624_b()) && !"farmers_future_delight:mason".equals(resourceLocation.toString())) continue;
            for (String career : FFDProfessionWorkstations.careerNames((VillagerRegistry.VillagerProfession)profession)) {
                String modern = FFDJeiRecipes.modernCareer(career);
                if ("farmers_future_delight:mason".equals(resourceLocation.toString())) {
                    modern = "mason";
                }
                ArrayList<TradeRow> offers = new ArrayList<TradeRow>();
                for (int level = 1; level <= 5; ++level) {
                    JsonObject group = groups.get(modern + "/level_" + level);
                    if (group == null) continue;
                    MerchantRecipeList recipes = new MerchantRecipeList();
                    for (JsonElement element : group.getAsJsonArray("trades")) {
                        JsonObject definition = element.getAsJsonObject().getAsJsonObject("definition");
                        MerchantRecipe recipe = FFDTradeDisplay.preview(definition);
                        if (recipe == null) continue;
                        recipes.add((Object)recipe);
                    }
                    FFDTradeConfiguration.applyDisplayProfile(resourceLocation, career, recipes, level);
                    for (MerchantRecipe recipe : recipes) {
                        offers.add(new TradeRow(recipe, level));
                    }
                }
                FFDJeiRecipes.pages(result, FFDJeiRecipes.careerName(career), offers, FFDJeiRecipes.workstationStacks((VillagerRegistry.VillagerProfession)profession, career));
            }
        }
        if (!FFDEntities.isLocalWanderingTraderEnabled()) {
            return result;
        }
        MerchantRecipeList wandering = new MerchantRecipeList();
        for (JsonObject jsonObject : FFDWanderingTraderTrades.getDisplayOffers()) {
            MerchantRecipe recipe = FFDTradeDisplay.preview(jsonObject);
            if (recipe == null) continue;
            wandering.add((Object)recipe);
        }
        FFDTradeConfiguration.applyWanderingTrader(wandering, 1);
        ArrayList<TradeRow> offers = new ArrayList<TradeRow>();
        for (MerchantRecipe recipe : wandering) {
            offers.add(new TradeRow(recipe, 0));
        }
        ItemStack itemStack = new ItemStack(Items.field_151063_bx);
        ItemMonsterPlacer.func_185078_a((ItemStack)itemStack, (ResourceLocation)FFDEntities.WANDERING_TRADER_ID);
        FFDJeiRecipes.pages(result, I18n.func_135052_a((String)"entity.farmers_future_delight.wandering_trader.name", (Object[])new Object[0]), offers, Collections.singletonList(itemStack));
        return result;
    }

    static String modernCareer(String career) {
        switch (career) {
            case "armor": {
                return "armorer";
            }
            case "weapon": {
                return "weaponsmith";
            }
            case "tool": {
                return "toolsmith";
            }
            case "leather": {
                return "leatherworker";
            }
        }
        return career;
    }

    private static List<ItemStack> workstationStacks(VillagerRegistry.VillagerProfession profession, String career) {
        ArrayList<ItemStack> result = new ArrayList<ItemStack>();
        for (FFDProfessionWorkstations.WorkstationMapping mapping : FFDProfessionWorkstations.getMappings(profession.getRegistryName(), career)) {
            for (IBlockState state : mapping.getMatchingStates()) {
                ItemStack stack = FFDJeiRecipes.workstationStack(state);
                if (stack.func_190926_b() || !result.stream().noneMatch(existing -> ItemStack.func_77989_b((ItemStack)existing, (ItemStack)stack))) continue;
                result.add(stack);
            }
        }
        return result;
    }

    private static ItemStack workstationStack(IBlockState state) {
        Item item = Item.func_150898_a((Block)state.func_177230_c());
        if (item == Items.field_190931_a) {
            item = (Item)ForgeRegistries.ITEMS.getValue(state.func_177230_c().getRegistryName());
        }
        return item == null || item == Items.field_190931_a ? ItemStack.field_190927_a : new ItemStack(item, 1, state.func_177230_c().func_180651_a(state));
    }

    private static void pages(List<FFDJeiRecipe> destination, String name, List<TradeRow> offers, List<ItemStack> sources) {
        for (int offset = 0; offset < offers.size(); offset += 4) {
            int index;
            FFDJeiRecipe page = new FFDJeiRecipe();
            page.heading = name + " " + (offset / 4 + 1) + "/" + (offers.size() + 3) / 4;
            for (index = offset; index < Math.min(offers.size(), offset + 4); ++index) {
                TradeRow row = offers.get(index);
                page.input(row.recipe.func_77394_a()).input(row.recipe.func_77396_b()).output(row.recipe.func_77397_d());
                page.rows.add((row.level == 0 ? I18n.func_135052_a((String)"jei.farmers_future_delight.trade_offer", (Object[])new Object[0]) : I18n.func_135052_a((String)"jei.farmers_future_delight.trade_level", (Object[])new Object[]{row.level})) + "\n" + I18n.func_135052_a((String)"jei.farmers_future_delight.trade_uses", (Object[])new Object[]{row.recipe.func_180320_f()}));
            }
            page.headerStart = page.inputs.size();
            for (index = 0; index < Math.min(3, sources.size()); ++index) {
                page.input(sources.get(index));
            }
            destination.add(page);
        }
    }

    private static final class TradeRow {
        final MerchantRecipe recipe;
        final int level;

        TradeRow(MerchantRecipe recipe, int level) {
            this.recipe = recipe;
            this.level = level;
        }
    }
}

