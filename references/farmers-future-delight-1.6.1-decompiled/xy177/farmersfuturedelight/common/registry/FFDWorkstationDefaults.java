/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  javax.annotation.Nullable
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.crafting.Ingredient
 *  net.minecraft.nbt.JsonToNBT
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.common.crafting.IngredientNBT
 *  net.minecraftforge.fml.common.eventhandler.Event
 *  net.minecraftforge.oredict.OreIngredient
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.common.registry;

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
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.crafting.IngredientNBT;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.oredict.OreIngredient;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xy177.farmersfuturedelight.api.CompostingRules;
import xy177.farmersfuturedelight.api.WorkstationRecipes;
import xy177.farmersfuturedelight.api.WorkstationRegistryEvent;
import xy177.farmersfuturedelight.common.registry.FFDArmorTrims;
import xy177.farmersfuturedelight.common.registry.FFDModernItemLookup;
import xy177.farmersfuturedelight.common.registry.FFDNetheriteSmithing;
import xy177.farmersfuturedelight.common.registry.FFDProfessionWorkstations;
import xy177.farmersfuturedelight.common.registry.FFDTradeConfiguration;

public final class FFDWorkstationDefaults {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Workstations");
    private static final List<Runnable> PENDING_SCRIPT_ACTIONS = new ArrayList<Runnable>();
    private static boolean loaded;
    private static boolean defaultsApplied;
    private static File configurationDirectory;

    private FFDWorkstationDefaults() {
    }

    public static void configure(File configDirectory) {
        configurationDirectory = new File(new File(configDirectory, "farmers_future_delight"), "workstations");
        try {
            Files.createDirectories(configurationDirectory.toPath(), new FileAttribute[0]);
            FFDProfessionWorkstations.configure(configurationDirectory);
            FFDTradeConfiguration.configure(configDirectory);
            FFDWorkstationDefaults.createIfMissing("recipes.json", "{\"recipes\":[],\"remove\":[]}\n");
            FFDWorkstationDefaults.createIfMissing("composting.json", "{\"rules\":[],\"remove\":[]}\n");
            FFDWorkstationDefaults.copyExample("_example_recipes.json");
            FFDWorkstationDefaults.copyExample("_example_composting.json");
            FFDWorkstationDefaults.copyExample("_example_workstations.zs");
            FFDWorkstationDefaults.copyExample("_example_workstations_simple.zs");
        }
        catch (IOException exception) {
            LOGGER.error("Could not initialize workstation configuration in {}", (Object)configurationDirectory, (Object)exception);
        }
    }

    public static synchronized void register() {
        if (loaded) {
            return;
        }
        loaded = true;
        int cooking = 0;
        JsonArray recipes = FFDWorkstationDefaults.read("cooking_stonecutting.json");
        recipes.addAll(FFDWorkstationDefaults.read("mud_stonecutting.json"));
        for (JsonElement element : recipes) {
            ResourceLocation id;
            JsonObject entry = element.getAsJsonObject();
            WorkstationRecipes.Type type = WorkstationRecipes.Type.valueOf(entry.get("type").getAsString().toUpperCase(Locale.ROOT));
            JsonObject result = entry.getAsJsonObject("result");
            ItemStack output = FFDWorkstationDefaults.resolveStack(result);
            Ingredient input = FFDWorkstationDefaults.ingredient(entry.get("ingredient"));
            if (output.func_190926_b() || input == Ingredient.field_193370_a) continue;
            output.func_190920_e(result.has("count") ? result.get("count").getAsInt() : 1);
            int time = entry.get("processingTime").getAsInt();
            if (type == WorkstationRecipes.Type.SMOKING || type == WorkstationRecipes.Type.BLASTING) {
                time = Math.max(1, (time + 1) / 2);
            }
            if (WorkstationRecipes.get(type, id = new ResourceLocation(entry.get("id").getAsString())) != null) continue;
            WorkstationRecipes.register(type, id, Collections.singletonList(input), output, time, entry.get("experience").getAsFloat());
            if (entry.has("group")) {
                WorkstationRecipes.setGroup(type, id, entry.get("group").getAsString());
            }
            ++cooking;
        }
        FFDNetheriteSmithing.registerDefaults();
        FFDArmorTrims.registerRecipes();
        int composting = 0;
        for (JsonElement element : FFDWorkstationDefaults.read("composting.json")) {
            String name;
            ResourceLocation id;
            JsonObject entry = element.getAsJsonObject();
            JsonElement item = entry.get("item");
            ItemStack input = item.isJsonObject() ? FFDWorkstationDefaults.resolveStack(item.getAsJsonObject()) : FFDModernItemLookup.resolve(item.getAsString());
            if (input.func_190926_b() || CompostingRules.get(id = new ResourceLocation(name = item.isJsonObject() && item.getAsJsonObject().has("id") ? item.getAsJsonObject().get("id").getAsString() : item.getAsString())) != null) continue;
            CompostingRules.register(id, Ingredient.func_193369_a((ItemStack[])new ItemStack[]{input}), entry.get("chance").getAsDouble(), entry.get("villagerCanCompost").getAsBoolean());
            ++composting;
        }
        LOGGER.info("Loaded {} default workstation recipes and {} composting rules for available items", (Object)cooking, (Object)composting);
    }

    public static synchronized void finishLoading() {
        if (defaultsApplied) {
            return;
        }
        FFDWorkstationDefaults.register();
        FFDProfessionWorkstations.load();
        FFDTradeConfiguration.load();
        MinecraftForge.EVENT_BUS.post((Event)new WorkstationRegistryEvent());
        FFDWorkstationDefaults.loadRecipeConfiguration();
        FFDWorkstationDefaults.loadCompostingConfiguration();
        defaultsApplied = true;
        for (Runnable action : new ArrayList<Runnable>(PENDING_SCRIPT_ACTIONS)) {
            action.run();
        }
        PENDING_SCRIPT_ACTIONS.clear();
        LOGGER.info("Applied workstation configuration and queued CraftTweaker actions");
    }

    public static synchronized void applyScriptAction(Runnable action) {
        if (defaultsApplied) {
            action.run();
        } else {
            PENDING_SCRIPT_ACTIONS.add(action);
        }
    }

    private static void loadRecipeConfiguration() {
        JsonArray recipes;
        JsonObject config = FFDWorkstationDefaults.readConfig("recipes.json");
        if (config == null) {
            return;
        }
        FFDWorkstationDefaults.removeConfigured(config, "remove", true);
        try {
            recipes = config.getAsJsonArray("recipes");
        }
        catch (RuntimeException exception) {
            LOGGER.error("Skipping invalid recipe list in workstation configuration", (Throwable)exception);
            return;
        }
        if (recipes == null) {
            return;
        }
        for (JsonElement element : recipes) {
            try {
                int copyInput;
                JsonObject result;
                ItemStack output;
                String group;
                JsonObject entry = element.getAsJsonObject();
                String string = group = entry.has("group") ? entry.get("group").getAsString() : "";
                if (group.length() > 256) {
                    throw new IllegalArgumentException("Workstation recipe group is too long");
                }
                WorkstationRecipes.Type type = WorkstationRecipes.Type.valueOf(entry.get("type").getAsString().toUpperCase(Locale.ROOT));
                ArrayList<Ingredient> ingredients = new ArrayList<Ingredient>();
                JsonElement ingredient = entry.get("ingredient");
                if (type.getInputCount() == 1) {
                    ingredients.add(FFDWorkstationDefaults.ingredient(ingredient));
                } else if (ingredient.isJsonArray()) {
                    for (JsonElement value : ingredient.getAsJsonArray()) {
                        ingredients.add(FFDWorkstationDefaults.ingredient(value));
                    }
                }
                if ((output = FFDWorkstationDefaults.resolveStack(result = entry.getAsJsonObject("result"))).func_190926_b() || ingredients.size() != type.getInputCount()) continue;
                output.func_190920_e(result.has("count") ? result.get("count").getAsInt() : 1);
                ResourceLocation id = new ResourceLocation(entry.get("id").getAsString());
                int n = copyInput = entry.has("copyInput") ? entry.get("copyInput").getAsInt() : -1;
                if (type == WorkstationRecipes.Type.SMITHING && copyInput >= 0 && copyInput < ingredients.size()) {
                    ItemStack resultTemplate = output.func_77946_l();
                    WorkstationRecipes.register(type, id, ingredients, inputs -> WorkstationRecipes.copySmithingData((ItemStack)inputs.get(copyInput), resultTemplate), entry.get("processingTime").getAsInt(), entry.has("experience") ? entry.get("experience").getAsFloat() : 0.0f);
                } else {
                    WorkstationRecipes.register(type, id, ingredients, output, entry.get("processingTime").getAsInt(), entry.has("experience") ? entry.get("experience").getAsFloat() : 0.0f);
                }
                if (group.isEmpty()) continue;
                WorkstationRecipes.setGroup(type, id, group);
            }
            catch (RuntimeException exception) {
                LOGGER.error("Skipping invalid workstation recipe entry {}", (Object)element, (Object)exception);
            }
        }
    }

    private static void loadCompostingConfiguration() {
        JsonArray rules;
        JsonObject config = FFDWorkstationDefaults.readConfig("composting.json");
        if (config == null) {
            return;
        }
        FFDWorkstationDefaults.removeConfigured(config, "remove", false);
        try {
            rules = config.getAsJsonArray("rules");
        }
        catch (RuntimeException exception) {
            LOGGER.error("Skipping invalid composting rule list", (Throwable)exception);
            return;
        }
        if (rules == null) {
            return;
        }
        for (JsonElement element : rules) {
            try {
                JsonObject entry = element.getAsJsonObject();
                JsonElement item = entry.get("item");
                Ingredient input = FFDWorkstationDefaults.ingredient(item);
                if (input == Ingredient.field_193370_a) continue;
                String name = entry.has("id") ? entry.get("id").getAsString() : (item.isJsonObject() ? item.getAsJsonObject().get("id").getAsString() : item.getAsString());
                ResourceLocation id = new ResourceLocation(name);
                CompostingRules.register(id, input, entry.get("chance").getAsDouble(), entry.has("villagerCanCompost") && entry.get("villagerCanCompost").getAsBoolean());
            }
            catch (RuntimeException exception) {
                LOGGER.error("Skipping invalid composting rule {}", (Object)element, (Object)exception);
            }
        }
    }

    private static void removeConfigured(JsonObject config, String key, boolean recipes) {
        JsonArray entries;
        try {
            entries = config.getAsJsonArray(key);
        }
        catch (RuntimeException exception) {
            LOGGER.error("Skipping invalid removal list {}", (Object)key, (Object)exception);
            return;
        }
        if (entries == null) {
            return;
        }
        for (JsonElement element : entries) {
            try {
                JsonObject entry = element.getAsJsonObject();
                ResourceLocation id = new ResourceLocation(entry.get("id").getAsString());
                if (recipes) {
                    WorkstationRecipes.remove(WorkstationRecipes.Type.valueOf(entry.get("type").getAsString().toUpperCase(Locale.ROOT)), id);
                    continue;
                }
                CompostingRules.remove(id);
            }
            catch (RuntimeException exception) {
                LOGGER.error("Skipping invalid workstation entry removal {}", (Object)element, (Object)exception);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Nullable
    private static JsonObject readConfig(String name) {
        if (configurationDirectory == null) {
            return null;
        }
        File file = new File(configurationDirectory, name);
        try (InputStreamReader reader = new InputStreamReader(Files.newInputStream(file.toPath(), new OpenOption[0]), StandardCharsets.UTF_8);){
            JsonObject jsonObject = new JsonParser().parse((Reader)reader).getAsJsonObject();
            return jsonObject;
        }
        catch (Exception exception) {
            LOGGER.error("Skipping invalid workstation configuration {}", (Object)file, (Object)exception);
            return null;
        }
    }

    private static void createIfMissing(String name, String contents) throws IOException {
        File file = new File(configurationDirectory, name);
        if (!file.exists()) {
            Files.write(file.toPath(), contents.getBytes(StandardCharsets.UTF_8), new OpenOption[0]);
        }
    }

    private static void copyExample(String name) throws IOException {
        File file = new File(configurationDirectory, name);
        if (file.exists()) {
            return;
        }
        String path = "/assets/farmers_future_delight/workstations/" + name;
        try (InputStream input = FFDWorkstationDefaults.class.getResourceAsStream(path);){
            if (input == null) {
                throw new IOException("Missing workstation example " + path);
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

    private static Ingredient ingredient(JsonElement element) {
        final ArrayList<Ingredient> alternatives = new ArrayList<Ingredient>();
        ArrayList stacks = new ArrayList();
        if (element.isJsonArray()) {
            for (JsonElement value : element.getAsJsonArray()) {
                Ingredient candidate = FFDWorkstationDefaults.ingredient(value);
                if (candidate == Ingredient.field_193370_a) continue;
                alternatives.add(candidate);
            }
        } else {
            ItemStack stack;
            if (element.isJsonObject() && element.getAsJsonObject().has("ore")) {
                return new OreIngredient(element.getAsJsonObject().get("ore").getAsString());
            }
            ItemStack itemStack = stack = element.isJsonObject() ? FFDWorkstationDefaults.resolveStack(element.getAsJsonObject()) : FFDModernItemLookup.resolve(element.getAsString());
            if (stack.func_190926_b()) {
                return Ingredient.field_193370_a;
            }
            return element.isJsonObject() && element.getAsJsonObject().has("nbt") ? new IngredientNBT(stack){} : Ingredient.func_193369_a((ItemStack[])new ItemStack[]{stack});
        }
        for (Ingredient alternative : alternatives) {
            Collections.addAll(stacks, alternative.func_193365_a());
        }
        if (alternatives.isEmpty()) {
            return Ingredient.field_193370_a;
        }
        return new Ingredient(stacks.toArray(new ItemStack[0])){

            public boolean apply(@Nullable ItemStack stack) {
                for (Ingredient alternative : alternatives) {
                    if (!alternative.apply(stack)) continue;
                    return true;
                }
                return false;
            }

            public boolean isSimple() {
                return false;
            }
        };
    }

    private static ItemStack resolveStack(JsonObject object) {
        ItemStack stack = FFDModernItemLookup.resolve(object.get("id").getAsString());
        if (stack.func_190926_b()) {
            return stack;
        }
        if (object.has("meta")) {
            stack.func_77964_b(object.get("meta").getAsInt());
        }
        if (object.has("nbt")) {
            try {
                NBTTagCompound tag = JsonToNBT.func_180713_a((String)object.get("nbt").getAsString());
                stack.func_77982_d(tag);
            }
            catch (Exception exception) {
                throw new IllegalArgumentException("Invalid NBT in workstation stack " + object, exception);
            }
        }
        return stack;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static JsonArray read(String name) {
        String path = "/assets/farmers_future_delight/workstations/" + name;
        InputStream stream = FFDWorkstationDefaults.class.getResourceAsStream(path);
        if (stream == null) {
            throw new IllegalStateException("Missing workstation defaults: " + path);
        }
        try (InputStreamReader reader = new InputStreamReader(stream, StandardCharsets.UTF_8);){
            JsonArray jsonArray = new JsonParser().parse((Reader)reader).getAsJsonArray();
            return jsonArray;
        }
        catch (IOException exception) {
            throw new IllegalStateException("Cannot read workstation defaults: " + path, exception);
        }
    }
}

