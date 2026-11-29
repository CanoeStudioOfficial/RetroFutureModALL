/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  net.minecraft.block.Block
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemBlock
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 *  net.minecraftforge.oredict.OreDictionary
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.common.registry;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import net.minecraft.block.Block;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.oredict.OreDictionary;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xy177.farmersfuturedelight.FarmerFutureDelight;
import xy177.farmersfuturedelight.common.FFDCompat;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.block.BlockFutureMetal;
import xy177.farmersfuturedelight.common.registry.FFDRawOres;

public final class FFDCustomRawOres {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Custom Raw Ores");
    private static final Pattern MATERIAL_PATTERN = Pattern.compile("[a-z0-9][a-z0-9_]{0,47}");
    private static final Set<String> BUILT_IN_MATERIALS = Collections.unmodifiableSet(new HashSet<String>(Arrays.asList(FFDRawOres.NAMES)));
    private static final List<Entry> ENTRIES = new ArrayList<Entry>();
    private static final Map<String, Entry> BY_MATERIAL = new HashMap<String, Entry>();
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static File directory;

    private FFDCustomRawOres() {
    }

    public static void load(File configDirectory) {
        ENTRIES.clear();
        BY_MATERIAL.clear();
        directory = new File(new File(configDirectory, "farmers_future_delight"), "custom_raw_ores");
        if (!directory.exists() && !directory.mkdirs()) {
            LOGGER.error("Could not create custom raw ore directory {}", (Object)directory);
            return;
        }
        FFDCustomRawOres.createExampleFile();
        File[] files = directory.listFiles(file -> file.isFile() && file.getName().toLowerCase(Locale.ROOT).endsWith(".json") && !file.getName().startsWith("_"));
        if (files == null) {
            return;
        }
        Arrays.sort(files, Comparator.comparing(File::getName));
        for (File file2 : files) {
            FFDCustomRawOres.loadFile(file2);
        }
        if (!ENTRIES.isEmpty()) {
            LOGGER.info("Loaded {} custom raw ore definitions", (Object)ENTRIES.size());
        }
    }

    public static List<Entry> entries() {
        return Collections.unmodifiableList(ENTRIES);
    }

    public static File definitionDirectory() {
        return directory;
    }

    public static File generationDirectory() {
        return directory == null ? null : new File(directory.getParentFile(), "raw_ore_generation");
    }

    public static Entry get(String material) {
        return material == null ? null : BY_MATERIAL.get(material.toLowerCase(Locale.ROOT));
    }

    public static Entry findSource(ItemStack stack) {
        if (stack.func_190926_b()) {
            return null;
        }
        for (Entry entry : ENTRIES) {
            if (!entry.isRegistered() || !entry.matchesSource(stack)) continue;
            return entry;
        }
        return null;
    }

    public static Entry find(Item item) {
        for (Entry entry : ENTRIES) {
            if (entry.item != item && entry.blockItem != item) continue;
            return entry;
        }
        return null;
    }

    public static Entry find(Block block) {
        for (Entry entry : ENTRIES) {
            if (entry.block != block) continue;
            return entry;
        }
        return null;
    }

    public static void resetDerivedColors() {
        for (Entry entry : ENTRIES) {
            entry.derivedColor = 0xFFFFFF;
            entry.colorResolved = false;
        }
    }

    public static String displayName(Entry entry, boolean block, ItemStack stack, String translated) {
        String key = stack.func_77977_a() + ".name";
        if (translated != null && !translated.equals(key)) {
            return translated;
        }
        String language = FarmerFutureDelight.proxy.getLanguageCode();
        return entry.fallbackName(language, block);
    }

    public static String oreSuffix(String material) {
        StringBuilder result = new StringBuilder();
        boolean upper = true;
        for (int i = 0; i < material.length(); ++i) {
            char value = material.charAt(i);
            if (value == '_') {
                upper = true;
                continue;
            }
            result.append(upper ? Character.toUpperCase(value) : value);
            upper = false;
        }
        return result.toString();
    }

    private static void loadFile(File file) {
        try (InputStreamReader reader = new InputStreamReader((InputStream)new FileInputStream(file), StandardCharsets.UTF_8);){
            JsonElement root = new JsonParser().parse((Reader)reader);
            if (!root.isJsonObject()) {
                throw new IllegalArgumentException("root must be a JSON object");
            }
            JsonObject json = root.getAsJsonObject();
            String material = FFDCustomRawOres.requiredString(json, "material").trim().toLowerCase(Locale.ROOT);
            if (!MATERIAL_PATTERN.matcher(material).matches()) {
                throw new IllegalArgumentException("material must match " + MATERIAL_PATTERN.pattern());
            }
            if (BUILT_IN_MATERIALS.contains(material)) {
                throw new IllegalArgumentException("material conflicts with built-in raw ore " + material);
            }
            if (BY_MATERIAL.containsKey(material)) {
                throw new IllegalArgumentException("duplicate material " + material);
            }
            List<Selector> ores = FFDCustomRawOres.selectorList(json, "ores");
            Selector result = Selector.parse(FFDCustomRawOres.requiredString(json, "smeltResult"));
            Integer color = FFDCustomRawOres.optionalColor(json);
            Map<String, String> lang = FFDCustomRawOres.languageMap(json.get("lang"));
            Map<String, String> blockLang = FFDCustomRawOres.languageMap(json.get("blockLang"));
            Entry entry = new Entry(material, ores, result, color, lang, blockLang);
            ENTRIES.add(entry);
            BY_MATERIAL.put(material, entry);
        }
        catch (Throwable error) {
            LOGGER.error("Skipping invalid custom raw ore definition {}: {}", (Object)file.getName(), (Object)error.getMessage());
        }
    }

    private static String requiredString(JsonObject json, String name) {
        JsonElement value = json.get(name);
        if (value == null || !value.isJsonPrimitive() || !value.getAsJsonPrimitive().isString() || value.getAsString().trim().isEmpty()) {
            throw new IllegalArgumentException(name + " must be a non-empty string");
        }
        return value.getAsString();
    }

    private static List<Selector> selectorList(JsonObject json, String name) {
        JsonElement value = json.get(name);
        if (value == null || !value.isJsonArray()) {
            throw new IllegalArgumentException(name + " must be an array");
        }
        ArrayList<Selector> selectors = new ArrayList<Selector>();
        for (JsonElement element : value.getAsJsonArray()) {
            if (!element.isJsonPrimitive() || !element.getAsJsonPrimitive().isString()) {
                throw new IllegalArgumentException(name + " entries must be strings");
            }
            selectors.add(Selector.parse(element.getAsString()));
        }
        if (selectors.isEmpty()) {
            throw new IllegalArgumentException(name + " must contain at least one selector");
        }
        return Collections.unmodifiableList(selectors);
    }

    private static Integer optionalColor(JsonObject json) {
        JsonElement value = json.get("color");
        if (value == null || value.isJsonNull()) {
            return null;
        }
        if (!value.isJsonPrimitive() || !value.getAsJsonPrimitive().isString()) {
            throw new IllegalArgumentException("color must be auto or #RRGGBB");
        }
        String text = value.getAsString().trim();
        if ("auto".equalsIgnoreCase(text)) {
            return null;
        }
        if (!text.matches("#[0-9a-fA-F]{6}")) {
            throw new IllegalArgumentException("color must be auto or #RRGGBB");
        }
        return Integer.parseInt(text.substring(1), 16);
    }

    private static Map<String, String> languageMap(JsonElement value) {
        if (value == null || value.isJsonNull()) {
            return Collections.emptyMap();
        }
        if (!value.isJsonObject()) {
            throw new IllegalArgumentException("language values must be an object");
        }
        LinkedHashMap<String, String> result = new LinkedHashMap<String, String>();
        for (Map.Entry entry : value.getAsJsonObject().entrySet()) {
            if (!((JsonElement)entry.getValue()).isJsonPrimitive() || !((JsonElement)entry.getValue()).getAsJsonPrimitive().isString() || ((JsonElement)entry.getValue()).getAsString().trim().isEmpty()) {
                throw new IllegalArgumentException("language names must be non-empty strings");
            }
            result.put(((String)entry.getKey()).toLowerCase(Locale.ROOT), ((JsonElement)entry.getValue()).getAsString());
        }
        return Collections.unmodifiableMap(result);
    }

    private static void createExampleFile() {
        File file = new File(directory, "_example.json");
        if (file.exists()) {
            return;
        }
        JsonObject example = new JsonObject();
        example.addProperty("material", "example");
        JsonArray ores = new JsonArray();
        ores.add("oredict:oreExample");
        ores.add("item:examplemod:example_ore@0");
        example.add("ores", (JsonElement)ores);
        example.addProperty("smeltResult", "oredict:ingotExample");
        example.addProperty("color", "auto");
        JsonObject lang = new JsonObject();
        lang.addProperty("zh_cn", "\u7c97\u793a\u4f8b\u77ff");
        lang.addProperty("en_us", "Raw Example");
        example.add("lang", (JsonElement)lang);
        JsonObject blockLang = new JsonObject();
        blockLang.addProperty("zh_cn", "\u7c97\u793a\u4f8b\u77ff\u5757");
        blockLang.addProperty("en_us", "Block of Raw Example");
        example.add("blockLang", (JsonElement)blockLang);
        JsonObject guide = new JsonObject();
        guide.add("file", (JsonElement)FFDCustomRawOres.bilingualGuide("\u6587\u4ef6\u540d\u4ee5\u4e0b\u5212\u7ebf\u5f00\u5934\u65f6\u53ea\u4f5c\u4e3a\u793a\u4f8b\uff0c\u4e0d\u4f1a\u52a0\u8f7d\u3002\u590d\u5236\u6216\u91cd\u547d\u540d\u4e3a\u4e0d\u4ee5\u4e0b\u5212\u7ebf\u5f00\u5934\u7684 .json \u6587\u4ef6\u540e\u624d\u4f1a\u751f\u6548\uff1b\u6bcf\u4efd\u6587\u4ef6\u5b9a\u4e49\u4e00\u79cd\u81ea\u5b9a\u4e49\u7c97\u77ff\uff0c\u4fee\u6539\u540e\u5fc5\u987b\u91cd\u542f\u6e38\u620f\u3002", "Files whose names begin with an underscore are examples and are never loaded. Copy or rename this to a .json file without a leading underscore to enable it. Each file defines one custom raw ore, and changes require a game restart."));
        guide.add("material", (JsonElement)FFDCustomRawOres.bilingualGuide("\u586b\u5199\u6750\u8d28\u5185\u90e8\u540d\uff0c\u53ea\u80fd\u4f7f\u7528\u5c0f\u5199\u5b57\u6bcd a-z\u3001\u6570\u5b57 0-9 \u548c\u4e0b\u5212\u7ebf\uff0c\u4e14\u4e0d\u80fd\u4e0e\u5185\u7f6e\u6750\u8d28\u6216\u5176\u4ed6\u81ea\u5b9a\u4e49 JSON \u91cd\u590d\u3002\u5b83\u51b3\u5b9a\u7269\u54c1\u4e0e\u65b9\u5757\u6ce8\u518c\u540d farmers_future_delight:raw_<material>\u3001farmers_future_delight:raw_<material>_block\uff0c\u4ee5\u53ca\u77ff\u7269\u8bcd\u5178\u540d raw<Material>\u3001blockRaw<Material>\u3002", "Enter the internal material name using only lowercase a-z, digits 0-9, and underscores. It must not duplicate a built-in material or another custom JSON. It determines the registry names farmers_future_delight:raw_<material> and farmers_future_delight:raw_<material>_block, plus the ore-dictionary names raw<Material> and blockRaw<Material>."));
        guide.add("ores", (JsonElement)FFDCustomRawOres.bilingualGuide("\u586b\u5199\u81f3\u5c11\u4e00\u4e2a\u77ff\u77f3\u9009\u62e9\u5668\u3002\u5339\u914d\u5230\u7684\u77ff\u77f3\u4f1a\u88ab\u8bc6\u522b\u4e3a\u8be5\u6750\u8d28\u7684\u6765\u6e90\uff0c\u7528\u4e8e\u6316\u6398\u4e0e\u517c\u5bb9\u673a\u5668\u7684\u7c97\u77ff\u6389\u843d\u8f6c\u6362\u3002\u53ef\u540c\u65f6\u586b\u5199\u77ff\u7269\u8bcd\u5178\u548c\u7cbe\u786e\u7269\u54c1\uff0c\u4ee5\u8986\u76d6\u591a\u4e2a\u6a21\u7ec4\u7684\u540c\u7c7b\u77ff\u77f3\u3002", "Enter at least one ore selector. Matching ores become sources for this material and are used by mining and compatible-machine raw-ore drop conversion. Ore-dictionary and exact-item selectors may be combined to cover equivalent ores from multiple mods."));
        guide.add("selectorFormat", (JsonElement)FFDCustomRawOres.bilingualGuide("\u77ff\u7269\u8bcd\u5178\u683c\u5f0f\u4e3a oredict:oreExample\u3002\u7269\u54c1\u683c\u5f0f\u4e3a item:modid:registry_name\uff0c\u53ef\u8ffd\u52a0 @0 \u7b49 metadata\uff1b\u7701\u7565 metadata \u6216\u586b\u5199 @* \u8868\u793a\u5339\u914d\u4efb\u610f metadata\u3002", "Use oredict:oreExample for an ore-dictionary selector. Use item:modid:registry_name for an item selector, optionally followed by metadata such as @0. Omitting metadata or using @* matches any metadata."));
        guide.add("smeltResult", (JsonElement)FFDCustomRawOres.bilingualGuide("\u586b\u5199\u4e00\u4e2a\u77ff\u7269\u8bcd\u5178\u6216\u7269\u54c1\u9009\u62e9\u5668\uff0c\u4f5c\u4e3a\u7c97\u77ff\u7684\u70e7\u5236\u4ea7\u7269\u3002\u77ff\u7269\u8bcd\u5178\u4f1a\u4f7f\u7528\u9996\u4e2a\u6709\u6548\u7269\u54c1\u3002\u8be5\u4ea7\u7269\u8fd8\u7528\u4e8e\u81ea\u52a8\u53d6\u8272\uff0c\u5e76\u5e2e\u52a9\u673a\u5668\u914d\u65b9\u63a8\u5bfc\u5bf9\u5e94\u7684\u952d\u3001\u5b9d\u77f3\u3001\u7c89\u6216\u6676\u4f53\u6750\u8d28\u540e\u7f00\uff1b\u65e0\u6cd5\u89e3\u6790\u65f6\u76f8\u5173\u70e7\u5236\u4e0e\u8054\u52a8\u914d\u65b9\u4e0d\u4f1a\u6dfb\u52a0\u3002", "Enter one ore-dictionary or item selector as the smelting output. An ore-dictionary selector uses its first valid stack. This output also supplies automatic coloring and helps machine recipes derive the matching ingot, gem, dust, or crystal suffix. Smelting and related compatibility recipes are skipped when it cannot be resolved."));
        guide.add("color", (JsonElement)FFDCustomRawOres.bilingualGuide("\u53ef\u586b\u5199 #RRGGBB \u4f5c\u4e3a\u56fa\u5b9a\u67d3\u8272\u503c\u3002\u7701\u7565 color\uff0c\u6216\u586b\u5199 auto\uff08\u4e0d\u533a\u5206\u5927\u5c0f\u5199\uff09\uff0c\u90fd\u4f1a\u4ece\u70e7\u5236\u4ea7\u7269\u6a21\u578b\u6240\u7528\u8d34\u56fe\u7684\u7b2c\u4e00\u5e27\u9009\u53d6\u56db\u7ec4\u4e3b\u8981\u4ee3\u8868\u8272\u5e76\u53d6\u5e73\u5747\u503c\uff0c\u81ea\u52a8\u4e3a\u7c97\u77ff\u4e0e\u7c97\u77ff\u5757\u5206\u914d\u989c\u8272\u3002\u82e5\u8d44\u6e90\u5305\u63d0\u4f9b\u4e86\u8be5\u6750\u8d28\u7684\u4e13\u7528\u8d34\u56fe\uff0c\u5219\u76f4\u63a5\u4f7f\u7528\u4e13\u7528\u8d34\u56fe\u4e14\u4e0d\u518d\u67d3\u8272\u3002", "Enter #RRGGBB to use a fixed tint. Omitting color or entering auto in any letter case derives a color automatically by selecting four main representative colors from the first frame of textures used by the smelting output model and averaging them. A material-specific resource-pack texture is used directly and disables tinting."));
        guide.add("lang", (JsonElement)FFDCustomRawOres.bilingualGuide("\u6309\u8bed\u8a00\u4ee3\u7801\u586b\u5199\u7c97\u77ff\u7269\u54c1\u7684 JSON \u56de\u9000\u540d\u79f0\uff0c\u4f8b\u5982 zh_cn\u3001en_us\u3002\u5f53\u524d\u8bed\u8a00\u4e0d\u5b58\u5728\u65f6\u4f9d\u6b21\u56de\u9000\u5230 en_us\u3001\u9996\u4e2a\u5df2\u586b\u5199\u540d\u79f0\uff0c\u6700\u540e\u624d\u751f\u6210\u9ed8\u8ba4\u82f1\u6587\u540d\u3002\u8d44\u6e90\u5305 .lang \u4e2d\u7684\u540d\u79f0\u4f18\u5148\u4e8e\u8fd9\u91cc\u3002", "Map language codes such as zh_cn and en_us to fallback names for the raw-ore item. Missing languages fall back to en_us, then the first supplied name, and finally a generated English name. Resource-pack .lang entries take priority over these values."));
        guide.add("blockLang", (JsonElement)FFDCustomRawOres.bilingualGuide("\u6309\u8bed\u8a00\u4ee3\u7801\u586b\u5199\u7c97\u77ff\u5757\u7684 JSON \u56de\u9000\u540d\u79f0\u3002\u7701\u7565\u65f6\u4f1a\u6839\u636e lang \u751f\u6210\u4e2d\u6587\u201c\u540d\u79f0+\u5757\u201d\u6216\u82f1\u6587\u201cBlock of + \u540d\u79f0\u201d\u3002\u8d44\u6e90\u5305 .lang \u4e2d\u7684\u540d\u79f0\u4f18\u5148\u4e8e\u8fd9\u91cc\u3002", "Map language codes to fallback names for the raw-ore block. When omitted, the name is derived from lang as Chinese 'name + block' or English 'Block of + name'. Resource-pack .lang entries take priority over these values."));
        guide.add("resourcePackTextures", (JsonElement)FFDCustomRawOres.bilingualGuide("\u8d44\u6e90\u5305\u53ef\u5206\u522b\u63d0\u4f9b assets/farmers_future_delight/textures/item/custom_raw_ores/<material>.png \u548c assets/farmers_future_delight/textures/block/custom_raw_ore_blocks/<material>.png\u3002\u5b58\u5728\u67d0\u4e00\u4e13\u7528\u8d34\u56fe\u65f6\uff0c\u5bf9\u5e94\u7269\u54c1\u6216\u65b9\u5757\u76f4\u63a5\u4f7f\u7528\u8be5\u8d34\u56fe\u4e14\u4e0d\u5e94\u7528 color\uff1b\u672a\u63d0\u4f9b\u7684\u4e00\u4fa7\u4ecd\u4f7f\u7528\u516c\u5171\u7070\u5ea6\u5e95\u56fe\u4e0e\u67d3\u8272\u3002", "A resource pack may provide assets/farmers_future_delight/textures/item/custom_raw_ores/<material>.png and assets/farmers_future_delight/textures/block/custom_raw_ore_blocks/<material>.png independently. A supplied texture is used directly without color tinting; a missing side still uses the shared grayscale texture and tint."));
        guide.add("resourcePackLang", (JsonElement)FFDCustomRawOres.bilingualGuide("\u5728\u8d44\u6e90\u5305 assets/farmers_future_delight/lang/<\u8bed\u8a00\u4ee3\u7801>.lang \u4e2d\u4f7f\u7528 item.farmers_future_delight.raw_<material>.name=\u7269\u54c1\u540d\u79f0\uff0c\u4ee5\u53ca tile.farmers_future_delight.raw_<material>_block.name=\u65b9\u5757\u540d\u79f0\u3002\u5b83\u4eec\u4f1a\u8986\u76d6 JSON \u7684 lang \u4e0e blockLang\u3002", "In assets/farmers_future_delight/lang/<language_code>.lang, use item.farmers_future_delight.raw_<material>.name=Item Name and tile.farmers_future_delight.raw_<material>_block.name=Block Name. These entries override JSON lang and blockLang values."));
        guide.add("effects", (JsonElement)FFDCustomRawOres.bilingualGuide("\u6709\u6548\u5b9a\u4e49\u4f1a\u6ce8\u518c\u7c97\u77ff\u7269\u54c1\u4e0e\u7c97\u77ff\u5757\uff0c\u5e76\u52a0\u5165\u7194\u7089\u70e7\u5236\u30019:1 \u538b\u7f29\u4e0e 1:9 \u89e3\u538b\u3001\u77ff\u7269\u8bcd\u5178\u3001\u77ff\u77f3\u6389\u843d\u8f6c\u6362\u53ca\u53ef\u63a8\u5bfc\u7684\u673a\u5668\u8054\u52a8\u914d\u65b9\u3002features.rawOreMode=DISABLED \u6216 rawOreMaterialToggles \u4e2d <material>=false \u4f1a\u5173\u95ed\u8be5\u6750\u8d28\uff1b\u7f3a\u5c11\u5355\u72ec\u5f00\u5173\u65f6\u9ed8\u8ba4\u542f\u7528\u3002", "A valid definition registers a raw-ore item and storage block, furnace smelting, 9:1 compression and 1:9 decompression, ore-dictionary entries, ore-drop conversion, and machine compatibility recipes that can be derived. features.rawOreMode=DISABLED or <material>=false in rawOreMaterialToggles disables it; a missing per-material toggle defaults to enabled."));
        example.add("_guide", (JsonElement)guide);
        try (OutputStreamWriter writer = new OutputStreamWriter((OutputStream)new FileOutputStream(file), StandardCharsets.UTF_8);){
            GSON.toJson((JsonElement)example, (Appendable)writer);
        }
        catch (Throwable error) {
            LOGGER.error("Could not create custom raw ore example {}", (Object)file, (Object)error);
        }
    }

    private static JsonObject bilingualGuide(String chinese, String english) {
        JsonObject guide = new JsonObject();
        guide.addProperty("zh_cn", chinese);
        guide.addProperty("en_us", english);
        return guide;
    }

    private static final class CustomRawOreItemBlock
    extends ItemBlock {
        private final Entry entry;

        private CustomRawOreItemBlock(Entry entry) {
            super((Block)entry.block);
            this.entry = entry;
            this.setRegistryName(entry.block.getRegistryName());
            this.func_77655_b("farmers_future_delight.raw_" + entry.material + "_block");
            this.func_77637_a(FFDCreativeTab.INSTANCE);
        }

        public int getItemBurnTime(ItemStack stack) {
            return 0;
        }

        public String func_77653_i(ItemStack stack) {
            return FFDCustomRawOres.displayName(this.entry, true, stack, super.func_77653_i(stack));
        }
    }

    private static final class CustomRawOreItem
    extends Item {
        private final Entry entry;

        private CustomRawOreItem(Entry entry) {
            this.entry = entry;
            this.setRegistryName("farmers_future_delight", "raw_" + entry.material);
            this.func_77655_b("farmers_future_delight.raw_" + entry.material);
            this.func_77637_a(FFDCreativeTab.INSTANCE);
        }

        public String func_77653_i(ItemStack stack) {
            return FFDCustomRawOres.displayName(this.entry, false, stack, super.func_77653_i(stack));
        }
    }

    public static final class Selector {
        private final String oreName;
        private final ResourceLocation itemName;
        private final int metadata;

        private Selector(String oreName, ResourceLocation itemName, int metadata) {
            this.oreName = oreName;
            this.itemName = itemName;
            this.metadata = metadata;
        }

        public static Selector parse(String value) {
            String text;
            String string = text = value == null ? "" : value.trim();
            if (text.startsWith("oredict:")) {
                String oreName = text.substring("oredict:".length()).trim();
                if (oreName.isEmpty()) {
                    throw new IllegalArgumentException("empty ore dictionary selector");
                }
                return new Selector(oreName, null, Short.MAX_VALUE);
            }
            if (text.startsWith("item:")) {
                String item = text.substring("item:".length()).trim();
                int metadata = Short.MAX_VALUE;
                int separator = item.lastIndexOf(64);
                if (separator >= 0) {
                    String meta = item.substring(separator + 1);
                    item = item.substring(0, separator);
                    if (!("*".equals(meta) || (metadata = Integer.parseInt(meta)) >= 0 && metadata <= Short.MAX_VALUE)) {
                        throw new IllegalArgumentException("item metadata is out of range");
                    }
                }
                return new Selector(null, new ResourceLocation(item), metadata);
            }
            throw new IllegalArgumentException("selector must start with oredict: or item:");
        }

        public boolean matches(ItemStack stack) {
            if (stack.func_190926_b()) {
                return false;
            }
            if (this.oreName != null) {
                int target = OreDictionary.getOreID((String)this.oreName);
                for (int id : OreDictionary.getOreIDs((ItemStack)stack)) {
                    if (id != target) continue;
                    return true;
                }
                return false;
            }
            return this.itemName.equals((Object)stack.func_77973_b().getRegistryName()) && (this.metadata == Short.MAX_VALUE || this.metadata == stack.func_77960_j());
        }

        public ItemStack resolve() {
            if (this.oreName != null) {
                return FFDCompat.firstOreDictionaryStack(this.oreName);
            }
            Item item = (Item)ForgeRegistries.ITEMS.getValue(this.itemName);
            if (item == null || item == Items.field_190931_a) {
                return ItemStack.field_190927_a;
            }
            return new ItemStack(item, 1, this.metadata == Short.MAX_VALUE ? 0 : this.metadata);
        }

        public List<ItemStack> resolveAll() {
            if (this.oreName != null) {
                ArrayList<ItemStack> result = new ArrayList<ItemStack>();
                for (ItemStack stack : OreDictionary.getOres((String)this.oreName)) {
                    result.add(stack.func_77946_l());
                }
                return result;
            }
            ItemStack stack = this.resolve();
            return stack.func_190926_b() ? Collections.emptyList() : Collections.singletonList(stack);
        }

        public String oreName() {
            return this.oreName;
        }
    }

    public static final class Entry {
        private final String material;
        private final List<Selector> ores;
        private final Selector smeltResult;
        private final Integer configuredColor;
        private final Map<String, String> lang;
        private final Map<String, String> blockLang;
        private final BlockFutureMetal block;
        private final Item item;
        private final ItemBlock blockItem;
        private int derivedColor = 0xFFFFFF;
        private boolean colorResolved;

        private Entry(String material, List<Selector> ores, Selector smeltResult, Integer configuredColor, Map<String, String> lang, Map<String, String> blockLang) {
            this.material = material;
            this.ores = ores;
            this.smeltResult = smeltResult;
            this.configuredColor = configuredColor;
            this.lang = lang;
            this.blockLang = blockLang;
            this.block = new BlockFutureMetal("raw_" + material + "_block", 1);
            this.item = new CustomRawOreItem(this);
            this.blockItem = new CustomRawOreItemBlock(this);
        }

        public String material() {
            return this.material;
        }

        public Block block() {
            return this.block;
        }

        public Item item() {
            return this.item;
        }

        public Item blockItem() {
            return this.blockItem;
        }

        public String rawOreName() {
            return "raw" + FFDCustomRawOres.oreSuffix(this.material);
        }

        public String rawBlockOreName() {
            return "blockRaw" + FFDCustomRawOres.oreSuffix(this.material);
        }

        public boolean isEnabled() {
            return FFDConfig.rawOreMode != FFDConfig.FeatureMode.DISABLED && FFDConfig.isRawOreMaterialEnabled(this.material);
        }

        public boolean isRegistered() {
            return this.item.getRegistryName() != null && ForgeRegistries.ITEMS.containsKey(this.item.getRegistryName());
        }

        public boolean isBlockRegistered() {
            return this.block.getRegistryName() != null && ForgeRegistries.BLOCKS.containsKey(this.block.getRegistryName());
        }

        public ItemStack rawStack() {
            return this.isRegistered() ? new ItemStack(this.item) : ItemStack.field_190927_a;
        }

        public ItemStack blockStack() {
            return this.isBlockRegistered() && ForgeRegistries.ITEMS.containsKey(this.blockItem.getRegistryName()) ? new ItemStack((Item)this.blockItem) : ItemStack.field_190927_a;
        }

        public boolean matchesSource(ItemStack stack) {
            for (Selector selector : this.ores) {
                if (!selector.matches(stack)) continue;
                return true;
            }
            return false;
        }

        public boolean matchesSmeltResult(ItemStack stack) {
            return this.smeltResult.matches(stack);
        }

        public ItemStack resolveSmeltResult() {
            return this.smeltResult.resolve();
        }

        public String refinedSuffix() {
            String suffix = this.suffixFromOreName(this.smeltResult.oreName());
            if (suffix != null) {
                return suffix;
            }
            ItemStack output = this.resolveSmeltResult();
            for (int oreId : OreDictionary.getOreIDs((ItemStack)output)) {
                suffix = this.suffixFromOreName(OreDictionary.getOreName((int)oreId));
                if (suffix == null) continue;
                return suffix;
            }
            return FFDCustomRawOres.oreSuffix(this.material);
        }

        public ItemStack resolveRefinedBlock() {
            String oreName = this.smeltResult.oreName();
            if (oreName != null && oreName.startsWith("ingot") && oreName.length() > 5) {
                return FFDCompat.firstOreDictionaryStack("block" + oreName.substring(5));
            }
            ItemStack output = this.resolveSmeltResult();
            for (int oreId : OreDictionary.getOreIDs((ItemStack)output)) {
                ItemStack block;
                String name = OreDictionary.getOreName((int)oreId);
                if (!name.startsWith("ingot") || name.length() <= 5 || (block = FFDCompat.firstOreDictionaryStack("block" + name.substring(5))).func_190926_b()) continue;
                return block;
            }
            return ItemStack.field_190927_a;
        }

        public List<ItemStack> sourceStacks() {
            ArrayList<ItemStack> result = new ArrayList<ItemStack>();
            for (Selector selector : this.ores) {
                result.addAll(selector.resolveAll());
            }
            return result;
        }

        public int tintColor() {
            return this.configuredColor == null ? this.derivedColor : this.configuredColor;
        }

        public boolean hasConfiguredColor() {
            return this.configuredColor != null;
        }

        public void setDerivedColor(int color) {
            this.derivedColor = color & 0xFFFFFF;
            this.colorResolved = true;
        }

        public boolean isColorResolved() {
            return this.configuredColor != null || this.colorResolved;
        }

        private String fallbackName(String language, boolean blockName) {
            String normalized;
            Map<String, String> names = blockName ? this.blockLang : this.lang;
            String value = names.get(normalized = language == null ? "en_us" : language.toLowerCase(Locale.ROOT));
            if (value == null) {
                value = names.get("en_us");
            }
            if (value == null && !names.isEmpty()) {
                value = names.values().iterator().next();
            }
            if (value != null) {
                return value;
            }
            String base = this.lang.get(normalized);
            if (base == null) {
                base = this.lang.get("en_us");
            }
            if (base == null && !this.lang.isEmpty()) {
                base = this.lang.values().iterator().next();
            }
            if (base == null) {
                base = "Raw " + FFDCustomRawOres.oreSuffix(this.material);
            }
            if (!blockName) {
                return base;
            }
            return normalized.startsWith("zh_") ? base + "\u5757" : "Block of " + base;
        }

        private String suffixFromOreName(String name) {
            String[] prefixes;
            if (name == null) {
                return null;
            }
            for (String prefix : prefixes = new String[]{"ingot", "gem", "dust", "crystal", "nugget"}) {
                if (!name.startsWith(prefix) || name.length() <= prefix.length()) continue;
                return name.substring(prefix.length());
            }
            return null;
        }
    }
}

