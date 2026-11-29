/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.hash.Hashing
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  javax.annotation.Nullable
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.JsonToNBT
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.village.MerchantRecipe
 *  net.minecraft.village.MerchantRecipeList
 *  net.minecraftforge.fml.common.Loader
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 *  net.minecraftforge.fml.common.registry.VillagerRegistry$VillagerProfession
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.common.registry;

import com.google.common.hash.Hashing;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.village.MerchantRecipeList;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.common.registry.VillagerRegistry;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xy177.farmersfuturedelight.common.registry.FFDProfessionWorkstations;
import xy177.farmersfuturedelight.common.registry.FFDTradeItemModifiers;

public final class FFDTradeConfiguration {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Trades");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
    private static final String APPLIED_TAG = "farmers_future_delight:trade_config_applied";
    private static final Map<String, JsonObject> VILLAGER_PROFILES = new LinkedHashMap<String, JsonObject>();
    private static File configurationDirectory;
    private static JsonObject wanderingTraderProfile;
    private static boolean updateExistingUntradedVillagers;
    private static boolean loaded;

    private FFDTradeConfiguration() {
    }

    public static synchronized void configure(File configDirectory) throws IOException {
        configurationDirectory = new File(new File(configDirectory, "farmers_future_delight"), "trades");
        Files.createDirectories(new File(configurationDirectory, "villagers").toPath(), new FileAttribute[0]);
        FFDTradeConfiguration.createIfMissing("settings.json", "{\"updateExistingUntradedVillagers\":false}\n");
        FFDTradeConfiguration.copyExample("_example_villager.json");
        FFDTradeConfiguration.copyExample("_example_wandering_trader.json");
        FFDTradeConfiguration.createIfMissing("wandering_trader.json", "{\"enabled\":true,\"replaceDefaults\":false,\"remove\":[],\"replace\":[],\"add\":[],\"pools\":[]}\n");
    }

    public static synchronized void load() {
        if (loaded) {
            return;
        }
        loaded = true;
        if (configurationDirectory == null) {
            return;
        }
        FFDTradeConfiguration.loadSettings();
        FFDTradeConfiguration.generateVillagerProfiles();
        FFDTradeConfiguration.loadVillagerProfiles();
        JsonObject wanderingProfile = FFDTradeConfiguration.readObject(new File(configurationDirectory, "wandering_trader.json"));
        wanderingTraderProfile = wanderingProfile == null ? null : FFDTradeConfiguration.sanitizeProfile((JsonElement)wanderingProfile, "wandering trader");
    }

    public static synchronized boolean hasProfile(EntityVillager villager) {
        FFDTradeConfiguration.load();
        JsonObject profile = FFDTradeConfiguration.getVillagerProfile(villager);
        return profile != null && (!profile.has("enabled") || profile.get("enabled").getAsBoolean());
    }

    public static synchronized boolean shouldUpdateExistingUntradedVillagers() {
        FFDTradeConfiguration.load();
        return updateExistingUntradedVillagers;
    }

    public static synchronized boolean apply(EntityVillager villager, MerchantRecipeList recipes) {
        FFDTradeConfiguration.load();
        JsonObject profile = FFDTradeConfiguration.getVillagerProfile(villager);
        if (profile == null || profile.has("enabled") && !profile.get("enabled").getAsBoolean()) {
            return false;
        }
        int careerLevel = FFDTradeConfiguration.getCareerLevel(villager);
        return FFDTradeConfiguration.applyProfile(profile, recipes, careerLevel, villager.func_70681_au(), (EntityLivingBase)villager);
    }

    public static synchronized boolean applyWanderingTrader(MerchantRecipeList recipes, int level) {
        return FFDTradeConfiguration.applyWanderingTrader(recipes, level, new Random());
    }

    public static synchronized boolean applyWanderingTrader(MerchantRecipeList recipes, int level, Random random) {
        return FFDTradeConfiguration.applyWanderingTrader(recipes, level, random, null);
    }

    public static synchronized boolean applyWanderingTrader(MerchantRecipeList recipes, int level, Random random, @Nullable EntityLivingBase trader) {
        FFDTradeConfiguration.load();
        return wanderingTraderProfile != null && (!wanderingTraderProfile.has("enabled") || wanderingTraderProfile.get("enabled").getAsBoolean()) && FFDTradeConfiguration.applyProfile(wanderingTraderProfile, recipes, level, random, trader);
    }

    public static synchronized boolean applyNewLevel(EntityVillager villager, MerchantRecipeList recipes, int level) {
        FFDTradeConfiguration.load();
        JsonObject profile = FFDTradeConfiguration.getVillagerProfile(villager);
        if (profile == null || profile.has("enabled") && !profile.get("enabled").getAsBoolean()) {
            return false;
        }
        JsonObject current = new JsonParser().parse(profile.toString()).getAsJsonObject();
        JsonArray additions = new JsonArray();
        if (current.has("add")) {
            for (JsonElement element : current.getAsJsonArray("add")) {
                JsonObject offer = element.getAsJsonObject();
                int firstLevel = offer.has("minCareerLevel") ? offer.get("minCareerLevel").getAsInt() : 1;
                if (firstLevel != level) continue;
                additions.add((JsonElement)offer);
            }
        }
        current.add("add", (JsonElement)additions);
        return FFDTradeConfiguration.applyProfile(current, recipes, level, villager.func_70681_au(), (EntityLivingBase)villager, true);
    }

    public static synchronized String getWanderingTraderProfileKey() {
        FFDTradeConfiguration.load();
        String profile = wanderingTraderProfile == null ? "" : wanderingTraderProfile.toString();
        return Hashing.sha256().hashString((CharSequence)profile, StandardCharsets.UTF_8).toString();
    }

    public static synchronized String getVillagerProfileKey(EntityVillager villager) {
        FFDTradeConfiguration.load();
        JsonObject profile = FFDTradeConfiguration.getVillagerProfile(villager);
        String definition = profile == null ? "" : profile.toString();
        return Hashing.sha256().hashString((CharSequence)definition, StandardCharsets.UTF_8).toString();
    }

    public static String getAppliedTag() {
        return APPLIED_TAG;
    }

    public static synchronized void applyDisplayProfile(ResourceLocation profession, String career, MerchantRecipeList recipes, int level) {
        FFDTradeConfiguration.load();
        JsonObject profile = VILLAGER_PROFILES.get(FFDTradeConfiguration.profileKey(profession, career));
        if (profile != null && (!profile.has("enabled") || profile.get("enabled").getAsBoolean())) {
            JsonObject current = new JsonParser().parse(profile.toString()).getAsJsonObject();
            JsonArray additions = new JsonArray();
            if (current.has("add")) {
                for (JsonElement element : current.getAsJsonArray("add")) {
                    JsonObject offer = element.getAsJsonObject();
                    int firstLevel = offer.has("minCareerLevel") ? offer.get("minCareerLevel").getAsInt() : 1;
                    if (firstLevel != level) continue;
                    additions.add((JsonElement)offer);
                }
            }
            current.add("add", (JsonElement)additions);
            FFDTradeConfiguration.applyProfile(current, recipes, level, new Random(), null, false);
        }
    }

    private static void loadSettings() {
        JsonObject settings = FFDTradeConfiguration.readObject(new File(configurationDirectory, "settings.json"));
        if (settings == null || !settings.has("updateExistingUntradedVillagers")) {
            return;
        }
        try {
            updateExistingUntradedVillagers = settings.get("updateExistingUntradedVillagers").getAsBoolean();
        }
        catch (RuntimeException exception) {
            LOGGER.warn("Ignoring invalid updateExistingUntradedVillagers setting", (Throwable)exception);
        }
    }

    private static void generateVillagerProfiles() {
        for (VillagerRegistry.VillagerProfession profession : ForgeRegistries.VILLAGER_PROFESSIONS.getValuesCollection()) {
            JsonObject careers;
            File file;
            boolean exists;
            JsonObject root;
            ResourceLocation id = profession.getRegistryName();
            if (id == null || (root = (exists = (file = FFDTradeConfiguration.profileFile(id)).exists()) ? FFDTradeConfiguration.readObject(file) : new JsonObject()) == null) continue;
            JsonElement careersElement = root.get("careers");
            if (careersElement != null && !careersElement.isJsonObject()) {
                LOGGER.warn("Skipping invalid villager careers in {}", (Object)file);
                continue;
            }
            JsonObject jsonObject = careers = careersElement == null ? null : careersElement.getAsJsonObject();
            if (careers == null) {
                careers = new JsonObject();
                root.add("careers", (JsonElement)careers);
            }
            boolean changed = false;
            List<String> careerNames = FFDProfessionWorkstations.careerNames(profession);
            if (careerNames.isEmpty()) {
                careerNames.add("*");
            }
            for (String career : careerNames) {
                if (careers.has(career)) continue;
                careers.add(career, (JsonElement)FFDTradeConfiguration.emptyProfile());
                changed = true;
            }
            if (exists && !changed) continue;
            FFDTradeConfiguration.writeObject(file, root);
        }
    }

    private static void loadVillagerProfiles() {
        File directory = new File(configurationDirectory, "villagers");
        File[] namespaces = directory.listFiles();
        if (namespaces == null) {
            return;
        }
        for (File namespace : namespaces) {
            if (!namespace.isDirectory()) continue;
            FFDTradeConfiguration.loadVillagerProfiles(namespace, namespace, namespace.getName());
        }
    }

    private static void loadVillagerProfiles(File namespaceDirectory, File currentDirectory, String namespace) {
        File[] children = currentDirectory.listFiles();
        if (children == null) {
            return;
        }
        for (File file : children) {
            ResourceLocation profession;
            JsonObject root;
            if (file.isDirectory()) {
                FFDTradeConfiguration.loadVillagerProfiles(namespaceDirectory, file, namespace);
                continue;
            }
            if (!file.getName().endsWith(".json") || (root = FFDTradeConfiguration.readObject(file)) == null) continue;
            JsonElement careersElement = root.get("careers");
            if (careersElement == null || !careersElement.isJsonObject()) {
                LOGGER.warn("Skipping invalid villager careers in {}", (Object)file);
                continue;
            }
            String relativePath = namespaceDirectory.toPath().relativize(file.toPath()).toString().replace(File.separatorChar, '/');
            String professionPath = relativePath.substring(0, relativePath.length() - 5);
            try {
                profession = new ResourceLocation(namespace, professionPath);
            }
            catch (RuntimeException exception) {
                LOGGER.warn("Skipping trade profile with invalid profession path {}", (Object)file, (Object)exception);
                continue;
            }
            for (Map.Entry entry : careersElement.getAsJsonObject().entrySet()) {
                JsonObject profile = FFDTradeConfiguration.sanitizeProfile((JsonElement)entry.getValue(), profession + " career " + (String)entry.getKey());
                if (profile == null) continue;
                VILLAGER_PROFILES.put(FFDTradeConfiguration.profileKey(profession, (String)entry.getKey()), profile);
            }
        }
    }

    @Nullable
    private static JsonObject getVillagerProfile(EntityVillager villager) {
        VillagerRegistry.VillagerProfession profession = villager.getProfessionForge();
        ResourceLocation id = profession == null ? null : profession.getRegistryName();
        String career = FFDProfessionWorkstations.getCareerName(villager);
        return id == null || career == null ? null : VILLAGER_PROFILES.get(FFDTradeConfiguration.profileKey(id, career));
    }

    private static boolean applyProfile(JsonObject profile, MerchantRecipeList recipes, int level, Random random, @Nullable EntityLivingBase merchant) {
        return FFDTradeConfiguration.applyProfile(profile, recipes, level, random, merchant, false);
    }

    private static boolean applyProfile(JsonObject profile, MerchantRecipeList recipes, int level, Random random, @Nullable EntityLivingBase merchant, boolean newlyUnlocked) {
        boolean changed = false;
        if (profile.has("replaceDefaults") && profile.get("replaceDefaults").getAsBoolean()) {
            recipes.clear();
            changed = true;
        }
        changed |= FFDTradeConfiguration.removeRecipes(profile.getAsJsonArray("remove"), recipes);
        changed |= FFDTradeConfiguration.replaceRecipes(profile.getAsJsonArray("replace"), recipes, level, random, merchant);
        changed |= FFDTradeConfiguration.addRecipes(profile, recipes, level, random, merchant);
        return changed |= FFDTradeConfiguration.addPools(profile, recipes, level, random, merchant, newlyUnlocked);
    }

    private static boolean removeRecipes(@Nullable JsonArray removals, MerchantRecipeList recipes) {
        if (removals == null) {
            return false;
        }
        boolean changed = false;
        for (JsonElement element : removals) {
            try {
                JsonObject match = element.getAsJsonObject();
                FFDTradeConfiguration.validateTradeMatcher(match);
                for (int index = recipes.size() - 1; index >= 0; --index) {
                    if (!FFDTradeConfiguration.matches((MerchantRecipe)recipes.get(index), match)) continue;
                    recipes.remove(index);
                    changed = true;
                }
            }
            catch (RuntimeException exception) {
                LOGGER.warn("Skipping invalid trade removal {}", (Object)element, (Object)exception);
            }
        }
        return changed;
    }

    private static boolean replaceRecipes(@Nullable JsonArray replacements, MerchantRecipeList recipes, int level, Random random, @Nullable EntityLivingBase merchant) {
        if (replacements == null) {
            return false;
        }
        boolean changed = false;
        for (JsonElement element : replacements) {
            try {
                MerchantRecipe recipe;
                int index;
                JsonObject replacement = element.getAsJsonObject();
                JsonObject match = replacement.getAsJsonObject("match");
                if (match == null) {
                    throw new IllegalArgumentException("Trade replacement has no match");
                }
                FFDTradeConfiguration.validateTradeMatcher(match);
                JsonObject offer = replacement.getAsJsonObject("offer");
                for (index = 0; index < recipes.size() && !FFDTradeConfiguration.matches((MerchantRecipe)recipes.get(index), match); ++index) {
                }
                if (index >= recipes.size() || !FFDTradeConfiguration.matchesConditions(offer, merchant, random) || (recipe = FFDTradeConfiguration.createRecipe(offer, level, random, merchant)) == null) continue;
                FFDTradeConfiguration.removeRecipes(FFDTradeConfiguration.singleton(match), recipes);
                recipes.add(index, (Object)recipe);
                changed = true;
            }
            catch (RuntimeException exception) {
                LOGGER.warn("Skipping invalid trade replacement {}", (Object)element, (Object)exception);
            }
        }
        return changed;
    }

    private static boolean addRecipes(JsonObject profile, MerchantRecipeList recipes, int level, Random random, @Nullable EntityLivingBase merchant) {
        JsonArray additions = profile.getAsJsonArray("add");
        if (additions == null) {
            return false;
        }
        boolean changed = false;
        int amount = profile.has("addAmount") ? profile.get("addAmount").getAsInt() : additions.size();
        return FFDTradeConfiguration.draw(additions, recipes, level, random, merchant, false, amount, profile.has("addAmount"), false);
    }

    private static boolean addPools(JsonObject profile, MerchantRecipeList recipes, int level, Random random, @Nullable EntityLivingBase merchant, boolean newlyUnlocked) {
        JsonArray pools = profile.getAsJsonArray("pools");
        if (pools == null) {
            return false;
        }
        boolean changed = false;
        for (JsonElement poolElement : pools) {
            try {
                int amount;
                JsonObject pool = poolElement.getAsJsonObject();
                if (!FFDTradeConfiguration.matchesConditions(pool, merchant, random)) continue;
                JsonArray trades = pool.getAsJsonArray("trades");
                if (trades == null) {
                    throw new IllegalArgumentException("Trade pool has no trades");
                }
                int n = amount = pool.has("amount") ? FFDTradeConfiguration.chooseIntChoice(pool.get("amount"), random, 1) : 1;
                if (amount < 0 || amount > 255) {
                    throw new IllegalArgumentException("Trade pool amount must be 0\u2013255");
                }
                changed |= FFDTradeConfiguration.draw(trades, recipes, level, random, merchant, newlyUnlocked, amount, true, pool.has("allowDuplicates") && pool.get("allowDuplicates").getAsBoolean());
            }
            catch (RuntimeException exception) {
                LOGGER.warn("Skipping invalid trade pool {}", (Object)poolElement, (Object)exception);
            }
        }
        return changed;
    }

    private static boolean draw(JsonArray trades, MerchantRecipeList recipes, int level, Random random, @Nullable EntityLivingBase merchant, boolean newlyUnlocked, int amount, boolean weighted, boolean allowDuplicates) {
        JsonObject offer;
        ArrayList<JsonObject> candidates = new ArrayList<JsonObject>();
        for (JsonElement trade : trades) {
            try {
                int minimum;
                offer = trade.getAsJsonObject();
                int n = minimum = offer.has("minCareerLevel") ? offer.get("minCareerLevel").getAsInt() : 1;
                if (newlyUnlocked && minimum != level || !FFDTradeConfiguration.eligibleLevel(offer, level) || !FFDTradeConfiguration.matchesConditions(offer, merchant, random)) continue;
                candidates.add(offer);
            }
            catch (RuntimeException exception) {
                LOGGER.warn("Skipping invalid trade candidate {}", (Object)trade, (Object)exception);
            }
        }
        int added = 0;
        while (!candidates.isEmpty() && added < amount) {
            int index;
            int n = index = weighted ? FFDTradeConfiguration.weightedIndex(candidates, random) : 0;
            if (index < 0) break;
            offer = (JsonObject)candidates.get(index);
            try {
                MerchantRecipe recipe = FFDTradeConfiguration.createRecipe(offer, level, random, merchant);
                if (recipe != null) {
                    boolean repeat = offer.has("allowDuplicates") ? offer.get("allowDuplicates").getAsBoolean() : allowDuplicates;
                    recipes.add((Object)recipe);
                    ++added;
                    if (weighted && repeat) {
                        continue;
                    }
                }
            }
            catch (RuntimeException exception) {
                LOGGER.warn("Skipping invalid trade offer {}", (Object)offer, (Object)exception);
            }
            candidates.remove(index);
        }
        return added > 0;
    }

    private static boolean eligibleLevel(JsonObject entry, int level) {
        int minimum = entry.has("minCareerLevel") ? entry.get("minCareerLevel").getAsInt() : 0;
        int maximum = entry.has("maxCareerLevel") ? entry.get("maxCareerLevel").getAsInt() : Integer.MAX_VALUE;
        return level >= minimum && level <= maximum;
    }

    private static MerchantRecipe createRecipe(JsonObject entry, int level, Random random, @Nullable EntityLivingBase merchant) {
        if (!FFDTradeConfiguration.eligibleLevel(entry, level)) {
            return null;
        }
        JsonObject normalized = FFDTradeConfiguration.normalizeRecipe(entry);
        return FFDTradeItemModifiers.create(normalized, random, merchant instanceof EntityVillager, merchant instanceof EntityVillager ? (EntityVillager)merchant : null);
    }

    private static JsonObject normalizeRecipe(JsonObject entry) {
        JsonObject normalized = new JsonParser().parse(entry.toString()).getAsJsonObject();
        if (!normalized.has("wants") && normalized.has("buy")) {
            normalized.add("wants", normalized.get("buy"));
        }
        if (!normalized.has("gives") && normalized.has("sell")) {
            normalized.add("gives", normalized.get("sell"));
        }
        if (!normalized.has("additional_wants") && normalized.has("buySecond")) {
            normalized.add("additional_wants", normalized.get("buySecond"));
        }
        if (!normalized.has("max_uses") && normalized.has("maxUses")) {
            normalized.add("max_uses", normalized.get("maxUses"));
        }
        if (!normalized.has("max_uses")) {
            normalized.addProperty("max_uses", (Number)12);
        }
        if (!normalized.has("reputation_discount")) {
            normalized.addProperty("reputation_discount", (Number)Float.valueOf(0.05f));
        }
        if (normalized.has("priceMultiplier")) {
            normalized.add("reputation_discount", normalized.get("priceMultiplier"));
        }
        return normalized;
    }

    static boolean matchesConditions(JsonObject definition, @Nullable EntityLivingBase merchant, Random random) {
        JsonArray conditions = definition.getAsJsonArray("conditions");
        if (conditions == null) {
            return true;
        }
        for (JsonElement element : conditions) {
            if (FFDTradeConfiguration.matchesCondition(element.getAsJsonObject(), merchant, random)) continue;
            return false;
        }
        return true;
    }

    private static boolean matchesCondition(JsonObject condition, @Nullable EntityLivingBase merchant, Random random) {
        String type = condition.has("type") ? condition.get("type").getAsString() : (condition.has("condition") ? condition.get("condition").getAsString() : "");
        JsonElement value = condition.get("value");
        if ("mod_loaded".equals(type) || "mod_installed".equals(type)) {
            return Loader.isModLoaded((String)value.getAsString());
        }
        if ("chance".equals(type) || "random".equals(type)) {
            double chance = value.getAsDouble();
            return random.nextDouble() < (chance > 1.0 ? chance / 100.0 : chance);
        }
        if ("biome".equals(type)) {
            if (merchant == null) {
                return true;
            }
            ResourceLocation biome = merchant.field_70170_p.func_180494_b(merchant.func_180425_c()).getRegistryName();
            return biome != null && FFDTradeConfiguration.matchesString(value, biome.toString());
        }
        if ("dimension".equals(type)) {
            return merchant == null || FFDTradeConfiguration.matchesString(value, Integer.toString(merchant.field_71093_bK));
        }
        if ("difficulty".equals(type) || "game_difficulty".equals(type)) {
            if (merchant == null) {
                return true;
            }
            String difficulty = merchant.field_70170_p.func_175659_aa().name().toLowerCase(Locale.ROOT);
            return FFDTradeConfiguration.matchesString(value, difficulty) || FFDTradeConfiguration.matchesString(value, Integer.toString(merchant.field_70170_p.func_175659_aa().func_151525_a()));
        }
        if ("local_difficulty".equals(type)) {
            if (merchant == null) {
                return true;
            }
            double local = merchant.field_70170_p.func_175649_E(merchant.func_180425_c()).func_180168_b();
            return value.isJsonObject() && FFDTradeConfiguration.withinRange(value.getAsJsonObject(), local);
        }
        if ("not".equals(type)) {
            return !FFDTradeConfiguration.matchesCondition(value.getAsJsonObject(), merchant, random);
        }
        if ("all".equals(type) || "and".equals(type)) {
            for (JsonElement member : value.getAsJsonArray()) {
                if (FFDTradeConfiguration.matchesCondition(member.getAsJsonObject(), merchant, random)) continue;
                return false;
            }
            return true;
        }
        if ("any".equals(type) || "or".equals(type)) {
            for (JsonElement member : value.getAsJsonArray()) {
                if (!FFDTradeConfiguration.matchesCondition(member.getAsJsonObject(), merchant, random)) continue;
                return true;
            }
            return false;
        }
        if ("compare".equals(type)) {
            String operator;
            double left = condition.has("left") ? condition.get("left").getAsDouble() : condition.get("value1").getAsDouble();
            double right = condition.has("right") ? condition.get("right").getAsDouble() : condition.get("value2").getAsDouble();
            String string = operator = condition.has("operator") ? condition.get("operator").getAsString() : condition.get("comparison").getAsString();
            if ("eq".equals(operator) || "==".equals(operator)) {
                return left == right;
            }
            if ("ne".equals(operator) || "!=".equals(operator)) {
                return left != right;
            }
            if ("lt".equals(operator) || "<".equals(operator)) {
                return left < right;
            }
            if ("le".equals(operator) || "<=".equals(operator)) {
                return left <= right;
            }
            if ("gt".equals(operator) || ">".equals(operator)) {
                return left > right;
            }
            if ("ge".equals(operator) || ">=".equals(operator)) {
                return left >= right;
            }
        }
        throw new IllegalArgumentException("Unknown trade condition " + type);
    }

    private static boolean matchesString(JsonElement expected, String actual) {
        if (expected.isJsonArray()) {
            for (JsonElement element : expected.getAsJsonArray()) {
                if (!actual.equals(element.getAsString())) continue;
                return true;
            }
            return false;
        }
        return actual.equals(expected.getAsString());
    }

    private static boolean withinRange(JsonObject range, double value) {
        return (!range.has("min") || value >= range.get("min").getAsDouble()) && (!range.has("max") || value <= range.get("max").getAsDouble());
    }

    private static boolean matches(MerchantRecipe recipe, JsonObject match) {
        return FFDTradeConfiguration.matchesStack(recipe.func_77394_a(), match.get("buy")) && FFDTradeConfiguration.matchesStack(recipe.func_77396_b(), match.get("buySecond")) && FFDTradeConfiguration.matchesStack(recipe.func_77397_d(), match.get("sell"));
    }

    private static boolean matchesStack(ItemStack actual, @Nullable JsonElement requested) {
        if (requested == null) {
            return true;
        }
        if (!requested.isJsonObject()) {
            throw new IllegalArgumentException("Stack matcher must be an object");
        }
        JsonObject matcher = requested.getAsJsonObject();
        if (matcher.has("id")) {
            ResourceLocation id = new ResourceLocation(matcher.get("id").getAsString());
            if (actual.func_190926_b() || !id.equals((Object)actual.func_77973_b().getRegistryName())) {
                return false;
            }
        } else if (matcher.has("meta") || matcher.has("count") || matcher.has("minCount") || matcher.has("maxCount") || matcher.has("nbt")) {
            throw new IllegalArgumentException("Stack matcher modifiers require an id");
        }
        if (actual.func_190926_b()) {
            return false;
        }
        if (matcher.has("meta") && !FFDTradeConfiguration.matchesInt(actual.func_77960_j(), matcher.get("meta"))) {
            return false;
        }
        if (matcher.has("count") && !FFDTradeConfiguration.matchesInt(actual.func_190916_E(), matcher.get("count"))) {
            return false;
        }
        if ((matcher.has("minCount") || matcher.has("maxCount")) && !FFDTradeConfiguration.matchesRange(actual.func_190916_E(), matcher, "Count")) {
            return false;
        }
        return !matcher.has("nbt") || FFDTradeConfiguration.matchesNbt(actual.func_77978_p(), matcher.get("nbt"));
    }

    private static void validateTradeMatcher(JsonObject match) {
        if (!(match.has("buy") || match.has("buySecond") || match.has("sell"))) {
            throw new IllegalArgumentException("Trade matcher requires at least one stack matcher");
        }
        FFDTradeConfiguration.validateStackMatcher(match.get("buy"));
        FFDTradeConfiguration.validateStackMatcher(match.get("buySecond"));
        FFDTradeConfiguration.validateStackMatcher(match.get("sell"));
    }

    private static void validateStackMatcher(@Nullable JsonElement element) {
        if (element == null) {
            return;
        }
        if (!element.isJsonObject()) {
            throw new IllegalArgumentException("Stack matcher must be an object");
        }
        JsonObject matcher = element.getAsJsonObject();
        if (!matcher.has("id") && (matcher.has("meta") || matcher.has("count") || matcher.has("minCount") || matcher.has("maxCount") || matcher.has("nbt"))) {
            throw new IllegalArgumentException("Stack matcher modifiers require an id");
        }
        if (matcher.has("id")) {
            new ResourceLocation(matcher.get("id").getAsString());
        }
        if (matcher.has("meta")) {
            FFDTradeConfiguration.validateIntChoice(matcher.get("meta"));
        }
        if (matcher.has("count")) {
            FFDTradeConfiguration.validateIntChoice(matcher.get("count"));
        }
        if (matcher.has("minCount")) {
            matcher.get("minCount").getAsInt();
        }
        if (matcher.has("maxCount")) {
            matcher.get("maxCount").getAsInt();
        }
        if (matcher.has("nbt")) {
            FFDTradeConfiguration.validateNbtChoice(matcher.get("nbt"));
        }
    }

    private static ItemStack readStack(JsonObject entry, Random random) {
        if (entry == null || !entry.has("id")) {
            return ItemStack.field_190927_a;
        }
        ResourceLocation id = new ResourceLocation(entry.get("id").getAsString());
        Item item = (Item)ForgeRegistries.ITEMS.getValue(id);
        if (item == null) {
            return ItemStack.field_190927_a;
        }
        int count = FFDTradeConfiguration.chooseInt(entry, "count", random, 1);
        int metadata = FFDTradeConfiguration.chooseInt(entry, "meta", random, 0);
        if (count < 1 || count > 64 || metadata < 0) {
            throw new IllegalArgumentException("Trade stack has invalid count or metadata");
        }
        ItemStack stack = new ItemStack(item, count, metadata);
        if (entry.has("nbt")) {
            stack.func_77982_d(FFDTradeConfiguration.chooseNbt(entry.get("nbt"), random));
        }
        return stack;
    }

    static List<JsonObject> weightedOrder(List<JsonObject> source, Random random) {
        int index;
        ArrayList<JsonObject> remaining = new ArrayList<JsonObject>(source);
        ArrayList<JsonObject> result = new ArrayList<JsonObject>();
        while (!remaining.isEmpty() && (index = FFDTradeConfiguration.weightedIndex(remaining, random)) >= 0) {
            result.add((JsonObject)remaining.remove(index));
        }
        return result;
    }

    static int weightedIndex(List<JsonObject> entries, Random random) {
        long total = 0L;
        for (JsonObject entry : entries) {
            total += (long)FFDTradeConfiguration.weight(entry);
        }
        if (total == 0L) {
            return -1;
        }
        long selected = total <= Integer.MAX_VALUE ? (long)random.nextInt((int)total) : (long)(random.nextDouble() * (double)total);
        for (int index = 0; index < entries.size(); ++index) {
            if ((selected -= (long)FFDTradeConfiguration.weight(entries.get(index))) >= 0L) continue;
            return index;
        }
        return -1;
    }

    static int weight(JsonObject entry) {
        if (!entry.has("weight")) {
            return 1;
        }
        try {
            return Math.max(0, entry.get("weight").getAsInt());
        }
        catch (RuntimeException exception) {
            return 1;
        }
    }

    private static int chooseInt(JsonObject entry, String key, Random random, int defaultValue) {
        if (entry.has(key)) {
            return FFDTradeConfiguration.chooseIntChoice(entry.get(key), random, defaultValue);
        }
        String minKey = "min" + Character.toUpperCase(key.charAt(0)) + key.substring(1);
        String maxKey = "max" + Character.toUpperCase(key.charAt(0)) + key.substring(1);
        if (entry.has(minKey) || entry.has(maxKey)) {
            int minimum = entry.has(minKey) ? entry.get(minKey).getAsInt() : defaultValue;
            int maximum = entry.has(maxKey) ? entry.get(maxKey).getAsInt() : minimum;
            return FFDTradeConfiguration.chooseInt(minimum, maximum, random);
        }
        return defaultValue;
    }

    static int chooseIntChoice(JsonElement element, Random random, int defaultValue) {
        if (element.isJsonObject()) {
            JsonObject range = element.getAsJsonObject();
            int minimum = range.has("min") ? range.get("min").getAsInt() : defaultValue;
            int maximum = range.has("max") ? range.get("max").getAsInt() : minimum;
            return FFDTradeConfiguration.chooseInt(minimum, maximum, random);
        }
        if (element.isJsonArray()) {
            JsonArray values = element.getAsJsonArray();
            if (values.size() == 0) {
                throw new IllegalArgumentException("Trade choice set is empty");
            }
            return values.get(random.nextInt(values.size())).getAsInt();
        }
        return element.getAsInt();
    }

    private static int chooseInt(int minimum, int maximum, Random random) {
        if (minimum > maximum) {
            throw new IllegalArgumentException("Trade range minimum exceeds maximum");
        }
        if (maximum - minimum >= Integer.MAX_VALUE) {
            return minimum;
        }
        return minimum + random.nextInt(maximum - minimum + 1);
    }

    private static NBTTagCompound chooseNbt(JsonElement element, Random random) {
        if (element.isJsonArray()) {
            JsonArray values = element.getAsJsonArray();
            if (values.size() == 0) {
                throw new IllegalArgumentException("Trade NBT choice set is empty");
            }
            return FFDTradeConfiguration.parseNbt(values.get(random.nextInt(values.size())).getAsString());
        }
        return FFDTradeConfiguration.parseNbt(element.getAsString());
    }

    private static boolean matchesInt(int actual, JsonElement requested) {
        if (requested.isJsonArray()) {
            for (JsonElement value : requested.getAsJsonArray()) {
                if (!FFDTradeConfiguration.matchesInt(actual, value)) continue;
                return true;
            }
            return false;
        }
        if (requested.isJsonObject()) {
            JsonObject range = requested.getAsJsonObject();
            int minimum = range.has("min") ? range.get("min").getAsInt() : Integer.MIN_VALUE;
            int maximum = range.has("max") ? range.get("max").getAsInt() : Integer.MAX_VALUE;
            return actual >= minimum && actual <= maximum;
        }
        return actual == requested.getAsInt();
    }

    private static boolean matchesNbt(@Nullable NBTTagCompound actual, JsonElement requested) {
        if (requested.isJsonArray()) {
            for (JsonElement value : requested.getAsJsonArray()) {
                if (!FFDTradeConfiguration.matchesNbt(actual, value)) continue;
                return true;
            }
            return false;
        }
        return FFDTradeConfiguration.parseNbt(requested.getAsString()).equals((Object)actual);
    }

    private static boolean matchesRange(int actual, JsonObject object, String suffix) {
        String minimumKey = "min" + suffix;
        String maximumKey = "max" + suffix;
        int minimum = object.has(minimumKey) ? object.get(minimumKey).getAsInt() : Integer.MIN_VALUE;
        int maximum = object.has(maximumKey) ? object.get(maximumKey).getAsInt() : Integer.MAX_VALUE;
        return actual >= minimum && actual <= maximum;
    }

    private static void validateIntChoice(JsonElement element) {
        if (element.isJsonArray()) {
            if (element.getAsJsonArray().size() == 0) {
                throw new IllegalArgumentException("Trade choice set is empty");
            }
            for (JsonElement value : element.getAsJsonArray()) {
                FFDTradeConfiguration.validateIntChoice(value);
            }
        } else if (element.isJsonObject()) {
            JsonObject range = element.getAsJsonObject();
            if (range.has("min")) {
                range.get("min").getAsInt();
            }
            if (range.has("max")) {
                range.get("max").getAsInt();
            }
        } else {
            element.getAsInt();
        }
    }

    private static void validateNbtChoice(JsonElement element) {
        if (element.isJsonArray()) {
            if (element.getAsJsonArray().size() == 0) {
                throw new IllegalArgumentException("Trade NBT choice set is empty");
            }
            for (JsonElement value : element.getAsJsonArray()) {
                FFDTradeConfiguration.parseNbt(value.getAsString());
            }
        } else {
            FFDTradeConfiguration.parseNbt(element.getAsString());
        }
    }

    private static NBTTagCompound parseNbt(String value) {
        try {
            return JsonToNBT.func_180713_a((String)value);
        }
        catch (Exception exception) {
            throw new IllegalArgumentException("Invalid trade stack NBT", exception);
        }
    }

    private static JsonArray singleton(JsonObject object) {
        JsonArray array = new JsonArray();
        array.add((JsonElement)object);
        return array;
    }

    private static int getCareerLevel(EntityVillager villager) {
        try {
            return (Integer)ObfuscationReflectionHelper.getPrivateValue(EntityVillager.class, (Object)villager, (String)"field_175562_bw");
        }
        catch (RuntimeException exception) {
            LOGGER.warn("Could not read villager career level", (Throwable)exception);
            return 0;
        }
    }

    private static JsonObject emptyProfile() {
        JsonObject profile = new JsonObject();
        profile.addProperty("enabled", Boolean.valueOf(true));
        profile.addProperty("replaceDefaults", Boolean.valueOf(false));
        profile.add("remove", (JsonElement)new JsonArray());
        profile.add("replace", (JsonElement)new JsonArray());
        profile.add("add", (JsonElement)new JsonArray());
        profile.add("pools", (JsonElement)new JsonArray());
        return profile;
    }

    private static String profileKey(ResourceLocation profession, String career) {
        return profession + "/" + career;
    }

    private static File profileFile(ResourceLocation profession) {
        File directory = new File(new File(configurationDirectory, "villagers"), profession.func_110624_b());
        return new File(directory, profession.func_110623_a() + ".json");
    }

    @Nullable
    private static JsonObject sanitizeProfile(JsonElement element, String context) {
        if (!element.isJsonObject()) {
            LOGGER.warn("Skipping invalid trade profile for {}: expected an object", (Object)context);
            return null;
        }
        JsonObject profile = element.getAsJsonObject();
        FFDTradeConfiguration.validateBoolean(profile, "enabled", false, context);
        FFDTradeConfiguration.validateBoolean(profile, "replaceDefaults", false, context);
        if (profile.has("addAmount")) {
            try {
                if (profile.get("addAmount").getAsInt() < 0) {
                    throw new IllegalArgumentException();
                }
            }
            catch (RuntimeException exception) {
                LOGGER.warn("Ignoring invalid addAmount in trade profile for {}", (Object)context);
                profile.remove("addAmount");
            }
        }
        FFDTradeConfiguration.validateArray(profile, "remove", context);
        FFDTradeConfiguration.validateArray(profile, "replace", context);
        FFDTradeConfiguration.validateArray(profile, "add", context);
        FFDTradeConfiguration.validateArray(profile, "pools", context);
        return profile;
    }

    private static void validateBoolean(JsonObject object, String key, boolean invalidValue, String context) {
        if (!object.has(key)) {
            return;
        }
        JsonElement value = object.get(key);
        if (value.isJsonPrimitive() && value.getAsJsonPrimitive().isBoolean()) {
            return;
        }
        LOGGER.warn("Ignoring invalid {} value in trade profile for {}", (Object)key, (Object)context);
        object.addProperty(key, Boolean.valueOf(invalidValue));
    }

    private static void validateArray(JsonObject object, String key, String context) {
        if (!object.has(key) || object.get(key).isJsonArray()) {
            return;
        }
        LOGGER.warn("Ignoring invalid {} list in trade profile for {}", (Object)key, (Object)context);
        object.add(key, (JsonElement)new JsonArray());
    }

    private static void createIfMissing(String relativePath, String contents) throws IOException {
        File file = new File(configurationDirectory, relativePath);
        if (file.exists()) {
            return;
        }
        File parent = file.getParentFile();
        if (parent != null) {
            Files.createDirectories(parent.toPath(), new FileAttribute[0]);
        }
        Files.write(file.toPath(), contents.getBytes(StandardCharsets.UTF_8), new OpenOption[0]);
    }

    private static void copyExample(String name) throws IOException {
        File file = new File(configurationDirectory, name);
        if (file.exists()) {
            return;
        }
        String path = "/assets/farmers_future_delight/trades/" + name;
        try (InputStream input = FFDTradeConfiguration.class.getResourceAsStream(path);){
            if (input == null) {
                throw new IOException("Missing trade example " + path);
            }
            try (FileOutputStream output = new FileOutputStream(file);){
                int length;
                byte[] buffer = new byte[8192];
                while ((length = input.read(buffer)) != -1) {
                    output.write(buffer, 0, length);
                }
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Nullable
    private static JsonObject readObject(File file) {
        if (!file.exists()) {
            return null;
        }
        try (InputStreamReader reader = new InputStreamReader(Files.newInputStream(file.toPath(), new OpenOption[0]), StandardCharsets.UTF_8);){
            JsonObject jsonObject = new JsonParser().parse((Reader)reader).getAsJsonObject();
            return jsonObject;
        }
        catch (Exception exception) {
            LOGGER.error("Skipping invalid trade configuration {}", (Object)file, (Object)exception);
            return null;
        }
    }

    private static void writeObject(File file, JsonObject object) {
        File parent = file.getParentFile();
        try {
            if (parent != null) {
                Files.createDirectories(parent.toPath(), new FileAttribute[0]);
            }
            Files.write(file.toPath(), GSON.toJson((JsonElement)object).getBytes(StandardCharsets.UTF_8), new OpenOption[0]);
        }
        catch (IOException exception) {
            LOGGER.error("Could not write generated trade configuration {}", (Object)file, (Object)exception);
        }
    }
}

