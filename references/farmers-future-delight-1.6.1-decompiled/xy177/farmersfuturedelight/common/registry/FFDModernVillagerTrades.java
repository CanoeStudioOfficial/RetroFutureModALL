/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  javax.annotation.Nullable
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.village.MerchantRecipe
 *  net.minecraft.village.MerchantRecipeList
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 *  net.minecraftforge.fml.common.registry.VillagerRegistry$VillagerProfession
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.common.registry;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.village.MerchantRecipeList;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.common.registry.VillagerRegistry;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.registry.FFDModernMerchantRecipe;
import xy177.farmersfuturedelight.common.registry.FFDProfessionWorkstations;
import xy177.farmersfuturedelight.common.registry.FFDTradeConfiguration;
import xy177.farmersfuturedelight.common.registry.FFDTradeItemModifiers;
import xy177.farmersfuturedelight.common.registry.FFDVillagerRestocking;
import xy177.farmersfuturedelight.common.registry.FFDVillagerTypes;

public final class FFDModernVillagerTrades {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Villager Trades");
    private static final Map<String, JsonObject> LEVELS = new LinkedHashMap<String, JsonObject>();
    public static final String VARIANT_TAG = "farmers_future_delight:villager_variant";
    private static boolean loaded;

    private FFDModernVillagerTrades() {
    }

    public static boolean populate(EntityVillager villager) {
        if (!FFDConfig.modernVillagerSystem) {
            return false;
        }
        if (FFDProfessionWorkstations.isProfessionUnassigned(villager)) {
            ObfuscationReflectionHelper.setPrivateValue(EntityVillager.class, (Object)villager, (Object)new MerchantRecipeList(), (String)"field_70963_i");
            return true;
        }
        if (!FFDModernVillagerTrades.canManage(villager) || !FFDVillagerRestocking.isManaged(villager)) {
            return false;
        }
        FFDVillagerTypes.ensureType(villager);
        FFDModernVillagerTrades.load();
        String profession = FFDModernVillagerTrades.getModernProfession(villager);
        if (profession == null) {
            return false;
        }
        NBTTagCompound state = FFDVillagerRestocking.getState(villager);
        int level = Math.max(1, Math.min(5, state.func_74762_e("level")));
        int generated = state.func_74762_e("generatedLevel");
        MerchantRecipeList recipes = (MerchantRecipeList)ObfuscationReflectionHelper.getPrivateValue(EntityVillager.class, (Object)villager, (String)"field_70963_i");
        if (recipes == null) {
            recipes = new MerchantRecipeList();
            generated = 0;
            ObfuscationReflectionHelper.setPrivateValue(EntityVillager.class, (Object)villager, (Object)recipes, (String)"field_70963_i");
        }
        for (int rank = generated + 1; rank <= level; ++rank) {
            JsonObject group = LEVELS.get(profession + "/level_" + rank);
            if (group == null) continue;
            List<JsonObject> candidates = new ArrayList<JsonObject>();
            for (JsonElement element : group.getAsJsonArray("trades")) {
                JsonObject trade = element.getAsJsonObject();
                JsonObject definition = trade.getAsJsonObject("definition");
                if (trade.has("weight") && !definition.has("weight")) {
                    definition.add("weight", trade.get("weight"));
                }
                if (!FFDModernVillagerTrades.matchesMerchant(villager, definition)) continue;
                candidates.add(definition);
            }
            candidates = FFDTradeConfiguration.weightedOrder(candidates, villager.func_70681_au());
            MerchantRecipeList additions = new MerchantRecipeList();
            int amount = group.get("amount").getAsInt();
            for (JsonObject definition : candidates) {
                MerchantRecipe recipe = FFDTradeItemModifiers.create(definition, villager.func_70681_au(), true, villager);
                if (recipe == null) continue;
                additions.add((Object)recipe);
                if (additions.size() < amount) continue;
                break;
            }
            FFDTradeConfiguration.applyNewLevel(villager, additions, rank);
            recipes.addAll((Collection)additions);
        }
        state.func_74768_a("level", level);
        state.func_74768_a("generatedLevel", level);
        state.func_74778_a("profileKey", FFDTradeConfiguration.getVillagerProfileKey(villager));
        ObfuscationReflectionHelper.setPrivateValue(EntityVillager.class, (Object)villager, (Object)level, (String)"field_175562_bw");
        villager.getEntityData().func_74757_a(FFDTradeConfiguration.getAppliedTag(), true);
        FFDVillagerRestocking.wrapOffers(villager, recipes);
        return true;
    }

    public static void refreshUntradedProfile(EntityVillager villager) {
        if (!FFDConfig.modernVillagerSystem) {
            return;
        }
        if (!(FFDModernVillagerTrades.canManage(villager) && FFDVillagerRestocking.isManaged(villager) && FFDTradeConfiguration.shouldUpdateExistingUntradedVillagers())) {
            return;
        }
        NBTTagCompound state = FFDVillagerRestocking.getState(villager);
        if (state.func_74767_n("hasTraded") || state.func_74762_e("experience") != 0) {
            return;
        }
        String key = FFDTradeConfiguration.getVillagerProfileKey(villager);
        if (key.equals(state.func_74779_i("profileKey"))) {
            return;
        }
        MerchantRecipeList recipes = (MerchantRecipeList)ObfuscationReflectionHelper.getPrivateValue(EntityVillager.class, (Object)villager, (String)"field_70963_i");
        if (recipes == null) {
            return;
        }
        for (MerchantRecipe recipe : recipes) {
            if (recipe.func_180321_e() == 0 && recipe instanceof FFDModernMerchantRecipe) continue;
            return;
        }
        ObfuscationReflectionHelper.setPrivateValue(EntityVillager.class, (Object)villager, null, (String)"field_70963_i");
        state.func_74768_a("generatedLevel", 0);
        FFDModernVillagerTrades.populate(villager);
    }

    public static boolean canManage(EntityVillager villager) {
        if (!FFDConfig.modernVillagerSystem || villager.getClass() != EntityVillager.class || villager.field_70170_p.field_72995_K || FFDProfessionWorkstations.isProfessionUnassigned(villager)) {
            return false;
        }
        VillagerRegistry.VillagerProfession profession = villager.getProfessionForge();
        if (profession == null || profession.getRegistryName() == null) {
            return false;
        }
        ResourceLocation id = profession.getRegistryName();
        if (FFDVillagerTypes.MASON.equals((Object)id)) {
            return true;
        }
        if (!"minecraft".equals(id.func_110624_b()) || "nitwit".equals(id.func_110623_a())) {
            return false;
        }
        String career = FFDProfessionWorkstations.getCareerName(villager);
        if (career == null) {
            return true;
        }
        switch (career) {
            case "farmer": 
            case "fisherman": 
            case "shepherd": 
            case "fletcher": 
            case "librarian": 
            case "cartographer": 
            case "cleric": 
            case "armor": 
            case "weapon": 
            case "tool": 
            case "butcher": 
            case "leather": {
                return true;
            }
        }
        return false;
    }

    private static boolean matchesMerchant(EntityVillager villager, JsonObject definition) {
        if (!definition.has("merchant_predicate")) {
            return true;
        }
        String variant = villager.getEntityData().func_74779_i(VARIANT_TAG);
        if (variant.isEmpty()) {
            return false;
        }
        JsonObject condition = definition.getAsJsonObject("merchant_predicate");
        if (!"minecraft:entity_properties".equals(condition.get("type").getAsString())) {
            return false;
        }
        JsonObject predicates = condition.getAsJsonObject("predicate").getAsJsonObject("minecraft:predicates");
        if (predicates == null || !predicates.has("minecraft:villager/variant")) {
            return false;
        }
        JsonElement variants = predicates.get("minecraft:villager/variant");
        if (variants.isJsonPrimitive()) {
            return variants.getAsString().equals("minecraft:" + variant);
        }
        for (JsonElement candidate : variants.getAsJsonArray()) {
            if (!candidate.getAsString().equals("minecraft:" + variant)) continue;
            return true;
        }
        return false;
    }

    @Nullable
    public static String getModernProfession(EntityVillager villager) {
        if (!FFDConfig.modernVillagerSystem) {
            return null;
        }
        VillagerRegistry.VillagerProfession profession = villager.getProfessionForge();
        if (profession == null || profession.getRegistryName() == null) {
            return null;
        }
        ResourceLocation id = profession.getRegistryName();
        String career = FFDProfessionWorkstations.getCareerName(villager);
        if (career == null) {
            int careerIndex = profession.getRandomCareer(villager.func_70681_au());
            ObfuscationReflectionHelper.setPrivateValue(EntityVillager.class, (Object)villager, (Object)(careerIndex + 1), (String)"field_175563_bv");
            career = profession.getCareer(careerIndex).getName();
        }
        if ("farmers_future_delight:mason".equals(id.toString())) {
            return "mason";
        }
        if (!"minecraft".equals(id.func_110624_b())) {
            return null;
        }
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
            case "farmer": 
            case "fisherman": 
            case "shepherd": 
            case "fletcher": 
            case "librarian": 
            case "cartographer": 
            case "cleric": 
            case "butcher": {
                return career;
            }
        }
        return null;
    }

    private static void load() {
        if (loaded) {
            return;
        }
        loaded = true;
        try (InputStream stream = FFDModernVillagerTrades.class.getResourceAsStream("/assets/farmers_future_delight/trades/villager_defaults.json");){
            if (stream == null) {
                throw new IllegalStateException("Missing villager trade defaults");
            }
            JsonObject root = new JsonParser().parse((Reader)new InputStreamReader(stream, StandardCharsets.UTF_8)).getAsJsonObject();
            for (JsonElement element : root.getAsJsonArray("groups")) {
                JsonObject group = element.getAsJsonObject();
                LEVELS.put(group.get("id").getAsString(), group);
            }
        }
        catch (Exception exception) {
            LOGGER.error("Cannot load modern villager trade defaults", (Throwable)exception);
        }
    }

    public static Map<String, JsonObject> getDisplayGroups() {
        FFDModernVillagerTrades.load();
        LinkedHashMap<String, JsonObject> result = new LinkedHashMap<String, JsonObject>();
        for (Map.Entry<String, JsonObject> entry : LEVELS.entrySet()) {
            result.put(entry.getKey(), new JsonParser().parse(entry.getValue().toString()).getAsJsonObject());
        }
        return Collections.unmodifiableMap(result);
    }
}

