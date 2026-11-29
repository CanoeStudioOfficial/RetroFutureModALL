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
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemBlock
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 *  net.minecraftforge.oredict.OreDictionary
 *  net.minecraftforge.registries.IForgeRegistry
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
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.registries.IForgeRegistry;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xy177.farmersfuturedelight.FarmerFutureDelight;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.block.BlockCompatDeepslateOre;

public final class FFDCustomDeepslateOres {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Custom Deepslate Ores");
    private static final Pattern MATERIAL_PATTERN = Pattern.compile("[a-z0-9][a-z0-9_]{0,47}");
    private static final Set<String> NATIVE_MATERIALS = Collections.unmodifiableSet(new HashSet<String>(Arrays.asList("coal", "iron", "copper", "gold", "redstone", "lapis", "diamond", "emerald")));
    private static final List<Entry> ENTRIES = new ArrayList<Entry>();
    private static final Map<String, Entry> BY_MATERIAL = new HashMap<String, Entry>();
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static File directory;

    private FFDCustomDeepslateOres() {
    }

    public static void load(File configDirectory) {
        ENTRIES.clear();
        BY_MATERIAL.clear();
        directory = new File(new File(configDirectory, "farmers_future_delight"), "custom_deepslate_ores");
        if (!directory.exists() && !directory.mkdirs()) {
            LOGGER.error("Could not create custom deepslate ore directory {}", (Object)directory);
            return;
        }
        FFDCustomDeepslateOres.createExampleFile();
        File[] files = directory.listFiles(file -> file.isFile() && file.getName().toLowerCase(Locale.ROOT).endsWith(".json") && !file.getName().startsWith("_"));
        if (files == null) {
            return;
        }
        Arrays.sort(files, Comparator.comparing(File::getName));
        for (File file2 : files) {
            FFDCustomDeepslateOres.loadFile(file2);
        }
        if (!ENTRIES.isEmpty()) {
            LOGGER.info("Loaded {} custom deepslate ore definitions", (Object)ENTRIES.size());
        }
    }

    public static List<Entry> entries() {
        return Collections.unmodifiableList(ENTRIES);
    }

    public static Entry get(String material) {
        return material == null ? null : BY_MATERIAL.get(material.toLowerCase(Locale.ROOT));
    }

    public static Entry find(Block block) {
        for (Entry entry : ENTRIES) {
            if (entry.block != block) continue;
            return entry;
        }
        return null;
    }

    public static Entry find(Item item) {
        for (Entry entry : ENTRIES) {
            if (entry.item != item) continue;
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

    public static String displayName(Entry entry, ItemStack stack, String translated) {
        String key = stack.func_77977_a() + ".name";
        if (translated != null && !translated.equals(key)) {
            return translated;
        }
        return entry.fallbackName(FarmerFutureDelight.proxy.getLanguageCode());
    }

    private static void loadFile(File file) {
        try (InputStreamReader reader = new InputStreamReader((InputStream)new FileInputStream(file), StandardCharsets.UTF_8);){
            JsonElement root = new JsonParser().parse((Reader)reader);
            if (!root.isJsonObject()) {
                throw new IllegalArgumentException("root must be a JSON object");
            }
            JsonObject json = root.getAsJsonObject();
            String material = FFDCustomDeepslateOres.requiredString(json, "material").trim().toLowerCase(Locale.ROOT);
            if (!MATERIAL_PATTERN.matcher(material).matches()) {
                throw new IllegalArgumentException("material must match " + MATERIAL_PATTERN.pattern());
            }
            if (NATIVE_MATERIALS.contains(material)) {
                throw new IllegalArgumentException("material conflicts with a native deepslate ore " + material);
            }
            if (BY_MATERIAL.containsKey(material)) {
                throw new IllegalArgumentException("duplicate material " + material);
            }
            SourceSelector ore = SourceSelector.parse(FFDCustomDeepslateOres.requiredString(json, "ore"));
            List<GenerationSpec> generation = FFDCustomDeepslateOres.generationList(json.get("generation"));
            Map<String, String> lang = FFDCustomDeepslateOres.languageMap(json.get("lang"));
            Entry entry = new Entry(material, ore, generation, lang);
            ENTRIES.add(entry);
            BY_MATERIAL.put(material, entry);
        }
        catch (Throwable error) {
            LOGGER.error("Skipping invalid custom deepslate ore definition {}: {}", (Object)file.getName(), (Object)error.getMessage());
        }
    }

    private static String requiredString(JsonObject json, String name) {
        JsonElement value = json.get(name);
        if (value == null || !value.isJsonPrimitive() || !value.getAsJsonPrimitive().isString() || value.getAsString().trim().isEmpty()) {
            throw new IllegalArgumentException(name + " must be a non-empty string");
        }
        return value.getAsString();
    }

    private static List<GenerationSpec> generationList(JsonElement value) {
        if (value == null || !value.isJsonArray() || value.getAsJsonArray().size() == 0) {
            throw new IllegalArgumentException("generation must be a non-empty array");
        }
        ArrayList<GenerationSpec> result = new ArrayList<GenerationSpec>();
        for (JsonElement element : value.getAsJsonArray()) {
            if (!element.isJsonObject()) {
                throw new IllegalArgumentException("generation entries must be objects");
            }
            result.add(FFDCustomDeepslateOres.generation(element.getAsJsonObject()));
        }
        return Collections.unmodifiableList(result);
    }

    private static GenerationSpec generation(JsonObject json) {
        int maxY;
        Template template = Template.parse(FFDCustomDeepslateOres.requiredString(json, "template"));
        int count = FFDCustomDeepslateOres.optionalInt(json, "count", template.count, 0, 1000);
        int size = FFDCustomDeepslateOres.optionalInt(json, "size", template.size, 1, 64);
        int minY = FFDCustomDeepslateOres.optionalInt(json, "minY", template.minY, -320, 319);
        if (minY > (maxY = FFDCustomDeepslateOres.optionalInt(json, "maxY", template.maxY, -320, 319))) {
            throw new IllegalArgumentException("generation minY must not exceed maxY");
        }
        Distribution distribution = Distribution.parse(FFDCustomDeepslateOres.optionalString(json, "distribution", template.distribution.key));
        float discardChance = FFDCustomDeepslateOres.optionalFloat(json, "discardOnAirExposure", template.discardChance, 0.0f, 1.0f);
        int plateau = FFDCustomDeepslateOres.optionalInt(json, "plateau", template.plateau, 0, 639);
        if (distribution == Distribution.UNIFORM && plateau != 0) {
            throw new IllegalArgumentException("uniform generation requires plateau 0");
        }
        if (distribution == Distribution.TRIANGLE && plateau != 0) {
            throw new IllegalArgumentException("triangle generation requires plateau 0");
        }
        if (plateau > maxY - minY) {
            throw new IllegalArgumentException("generation plateau exceeds the height range");
        }
        return new GenerationSpec(count, size, minY, maxY, distribution != Distribution.UNIFORM, discardChance, plateau);
    }

    private static String optionalString(JsonObject json, String name, String fallback) {
        JsonElement value = json.get(name);
        if (value == null || value.isJsonNull()) {
            return fallback;
        }
        if (!value.isJsonPrimitive() || !value.getAsJsonPrimitive().isString() || value.getAsString().trim().isEmpty()) {
            throw new IllegalArgumentException(name + " must be a non-empty string");
        }
        return value.getAsString().trim();
    }

    private static int optionalInt(JsonObject json, String name, int fallback, int minimum, int maximum) {
        JsonElement value = json.get(name);
        if (value == null || value.isJsonNull()) {
            return fallback;
        }
        if (!value.isJsonPrimitive() || !value.getAsJsonPrimitive().isNumber()) {
            throw new IllegalArgumentException(name + " must be an integer");
        }
        int result = value.getAsInt();
        if (result < minimum || result > maximum) {
            throw new IllegalArgumentException(name + " is out of range");
        }
        return result;
    }

    private static float optionalFloat(JsonObject json, String name, float fallback, float minimum, float maximum) {
        JsonElement value = json.get(name);
        if (value == null || value.isJsonNull()) {
            return fallback;
        }
        if (!value.isJsonPrimitive() || !value.getAsJsonPrimitive().isNumber()) {
            throw new IllegalArgumentException(name + " must be a number");
        }
        float result = value.getAsFloat();
        if (Float.isNaN(result) || Float.isInfinite(result) || result < minimum || result > maximum) {
            throw new IllegalArgumentException(name + " is out of range");
        }
        return result;
    }

    private static Map<String, String> languageMap(JsonElement value) {
        if (value == null || value.isJsonNull()) {
            return Collections.emptyMap();
        }
        if (!value.isJsonObject()) {
            throw new IllegalArgumentException("lang must be an object");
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
        example.addProperty("ore", "block:examplemod:example_ore@0");
        JsonArray generation = new JsonArray();
        JsonObject common = new JsonObject();
        common.addProperty("template", "common");
        common.addProperty("count", (Number)6);
        common.addProperty("size", (Number)8);
        common.addProperty("minY", (Number)-64);
        common.addProperty("maxY", (Number)-1);
        common.addProperty("distribution", "uniform");
        common.addProperty("discardOnAirExposure", (Number)Float.valueOf(0.0f));
        common.addProperty("plateau", (Number)0);
        generation.add((JsonElement)common);
        example.add("generation", (JsonElement)generation);
        JsonObject lang = new JsonObject();
        lang.addProperty("zh_cn", "\u6df1\u5c42\u793a\u4f8b\u77ff\u77f3");
        lang.addProperty("en_us", "Deepslate Example Ore");
        example.add("lang", (JsonElement)lang);
        JsonObject guide = new JsonObject();
        guide.add("file", (JsonElement)FFDCustomDeepslateOres.bilingualGuide("\u6587\u4ef6\u540d\u4ee5\u4e0b\u5212\u7ebf\u5f00\u5934\u65f6\u53ea\u4f5c\u4e3a\u793a\u4f8b\uff0c\u4e0d\u4f1a\u52a0\u8f7d\u3002\u590d\u5236\u6216\u91cd\u547d\u540d\u4e3a\u4e0d\u4ee5\u4e0b\u5212\u7ebf\u5f00\u5934\u7684 .json \u6587\u4ef6\u540e\u624d\u4f1a\u751f\u6548\uff1b\u6bcf\u4efd\u6587\u4ef6\u5b9a\u4e49\u4e00\u79cd\u81ea\u5b9a\u4e49\u6df1\u5c42\u77ff\u77f3\uff0c\u4fee\u6539\u540e\u5fc5\u987b\u91cd\u542f\u6e38\u620f\u3002", "Files whose names begin with an underscore are examples and are never loaded. Copy or rename this to a .json file without a leading underscore to enable it. Each file defines one custom deepslate ore, and changes require a game restart."));
        guide.add("material", (JsonElement)FFDCustomDeepslateOres.bilingualGuide("\u586b\u5199\u6750\u8d28\u5185\u90e8\u540d\uff0c\u53ea\u80fd\u4f7f\u7528\u5c0f\u5199\u5b57\u6bcd\u3001\u6570\u5b57\u548c\u4e0b\u5212\u7ebf\uff0c\u4e14\u4e0d\u80fd\u4f7f\u7528 coal\u3001iron\u3001copper\u3001gold\u3001redstone\u3001lapis\u3001diamond \u6216 emerald\u3002\u5b83\u51b3\u5b9a\u6ce8\u518c\u540d farmers_future_delight:deepslate_compat_<material>_ore\uff1b\u76f8\u540c\u6750\u8d28\u59cb\u7ec8\u5408\u5e76\u4e3a\u4e00\u4e2a\u6df1\u5c42\u77ff\u77f3\u5bf9\u8c61\u3002", "Enter the internal material name using lowercase letters, digits, and underscores. It cannot be coal, iron, copper, gold, redstone, lapis, diamond, or emerald. It determines the registry name farmers_future_delight:deepslate_compat_<material>_ore, and equal materials always merge into one deepslate ore object."));
        guide.add("ore", (JsonElement)FFDCustomDeepslateOres.bilingualGuide("\u586b\u5199\u6240\u6620\u5c04\u7684\u666e\u901a\u77ff\u77f3\u3002\u63a8\u8350\u4f7f\u7528 block:\u6a21\u7ec4ID:\u65b9\u5757\u6ce8\u518c\u540d@metadata\uff1b\u4e5f\u652f\u6301 item:\u6a21\u7ec4ID:\u7269\u54c1\u6ce8\u518c\u540d@metadata \u548c oredict:\u77ff\u7269\u8bcd\u5178\u540d\u3002\u53ea\u6709\u5728\u65b9\u5757\u6ce8\u518c\u9636\u6bb5\u80fd\u591f\u89e3\u6790\u5230\u81f3\u5c11\u4e00\u4e2a\u666e\u901a\u77ff\u77f3\u65b9\u5757\u65f6\u624d\u4f1a\u6ce8\u518c\u5bf9\u5e94\u6df1\u5c42\u77ff\u77f3\uff1b\u7cbe\u786e block \u9009\u62e9\u5668\u6700\u53ef\u9760\u3002", "Enter the mapped normal ore. The recommended form is block:modid:block_registry_name@metadata. item:modid:item_registry_name@metadata and oredict:oreDictionaryName are also accepted. The deepslate ore registers only when at least one normal ore block can be resolved during block registration; an exact block selector is the most reliable."));
        guide.add("generation", (JsonElement)FFDCustomDeepslateOres.bilingualGuide("generation \u662f\u975e\u7a7a\u6570\u7ec4\uff0c\u53ef\u4e3a\u540c\u4e00\u79cd\u6df1\u5c42\u77ff\u77f3\u5b9a\u4e49\u591a\u6bb5\u77ff\u8109\u3002\u6bcf\u6bb5\u5fc5\u987b\u9009\u62e9\u6a21\u677f\uff0c\u5e76\u53ef\u8986\u76d6\u8be5\u6a21\u677f\u7684\u5168\u90e8\u751f\u6210\u6570\u503c\u3002\u6df1\u5c42\u77ff\u77f3\u53ea\u5728\u6d1e\u7a74\u4e0e\u5c71\u5d16\u4e16\u754c\u7c7b\u578b\u4e2d\u66ff\u6362\u6df1\u677f\u5ca9\u57fa\u5e95\u3002", "generation is a non-empty array and may define multiple passes for the same deepslate ore. Every pass selects a template and may override all of its generation values. Deepslate ores replace deepslate base blocks only in the Caves & Cliffs world type."));
        guide.add("templates", (JsonElement)FFDCustomDeepslateOres.bilingualGuide("\u6a21\u677f\u9ed8\u8ba4\u503c\uff1acommon=6\u6b21/\u5927\u5c0f8/-64\u81f3-1/\u5747\u5300\uff1buncommon=4\u6b21/\u5927\u5c0f6/-64\u81f3-1/\u5747\u5300\uff1brare=2\u6b21/\u5927\u5c0f4/-64\u81f3-1/\u5747\u5300\uff1btriangle=6\u6b21/\u5927\u5c0f8/-64\u81f3-1/\u4e09\u89d2\uff1bburied=4\u6b21/\u5927\u5c0f8/-64\u81f3-8/\u68af\u5f62/\u7a7a\u6c14\u66b4\u9732\u8df3\u8fc70.75/\u5e73\u987616\u3002", "Template defaults: common=6 attempts/size 8/-64 to -1/uniform; uncommon=4/6/-64 to -1/uniform; rare=2/4/-64 to -1/uniform; triangle=6/8/-64 to -1/triangle; buried=4/8/-64 to -8/trapezoid/0.75 air-exposure discard/plateau 16."));
        guide.add("generationValues", (JsonElement)FFDCustomDeepslateOres.bilingualGuide("count \u63a7\u5236\u6bcf\u533a\u5757\u5c1d\u8bd5\u6b21\u6570\uff0csize \u63a7\u5236\u77ff\u8109\u5927\u5c0f\uff0cminY \u4e0e maxY \u63a7\u5236\u62bd\u6837\u9ad8\u5ea6\uff0cdistribution \u53ef\u586b uniform\u3001triangle \u6216 trapezoid\uff0cdiscardOnAirExposure \u4e3a0\u81f31\u7684\u7a7a\u6c14\u66b4\u9732\u8df3\u8fc7\u6982\u7387\uff0cplateau \u4e3a\u68af\u5f62\u5206\u5e03\u5e73\u9876\u5bbd\u5ea6\u3002uniform \u4e0e triangle \u7684 plateau \u5fc5\u987b\u4e3a0\u3002", "count controls attempts per chunk, size controls vein size, minY and maxY control sampled heights, distribution accepts uniform, triangle, or trapezoid, discardOnAirExposure is an air-exposure discard chance from 0 to 1, and plateau is the flat width of a trapezoid distribution. uniform and triangle require plateau 0."));
        guide.add("behavior", (JsonElement)FFDCustomDeepslateOres.bilingualGuide("\u6df1\u5c42\u77ff\u77f3\u7ee7\u627f\u666e\u901a\u77ff\u77f3\u7684\u786c\u5ea6\u3001\u6316\u6398\u5de5\u5177\u4e0e\u7b49\u7ea7\u3001\u4eae\u5ea6\u3001\u6389\u843d\u3001\u7ecf\u9a8c\u548c\u70e7\u5236\u7ed3\u679c\uff0c\u5e76\u52a0\u5165\u666e\u901a\u77ff\u77f3\u5df2\u6709\u7684\u77ff\u7269\u8bcd\u5178\u53ca\u517c\u5bb9\u673a\u5668\u914d\u65b9\u3002\u5b58\u5728\u5bf9\u5e94\u7c97\u77ff\u65f6\u4ecd\u6cbf\u7528\u73b0\u6709\u7c97\u77ff\u6389\u843d\u89c4\u5219\u3002", "The deepslate ore inherits the normal ore's hardness, harvest tool and level, light, drops, experience, and smelting output, and joins the normal ore's ore-dictionary and compatible machine recipes. Existing raw-ore drop rules still apply when a matching raw ore exists."));
        guide.add("resourcePackTexture", (JsonElement)FFDCustomDeepslateOres.bilingualGuide("\u8d44\u6e90\u5305\u53ef\u63d0\u4f9b assets/farmers_future_delight/textures/block/custom_deepslate_ores/<material>.png\u3002\u5b58\u5728\u4e13\u7528\u8d34\u56fe\u65f6\u76f4\u63a5\u4f7f\u7528\u5b8c\u6574\u8d34\u56fe\uff1b\u672a\u63d0\u4f9b\u65f6\u4f7f\u7528\u6df1\u677f\u5ca9\u5e95\u56fe\uff0c\u5e76\u4ece\u666e\u901a\u77ff\u77f3\u8d34\u56fe\u81ea\u52a8\u63d0\u53d6\u989c\u8272\u3002", "A resource pack may provide assets/farmers_future_delight/textures/block/custom_deepslate_ores/<material>.png. A supplied texture is used directly as the full texture. Without one, the shared deepslate base is used and a color is derived automatically from the normal ore texture."));
        guide.add("lang", (JsonElement)FFDCustomDeepslateOres.bilingualGuide("lang \u6309\u8bed\u8a00\u4ee3\u7801\u586b\u5199 JSON \u56de\u9000\u540d\u79f0\u3002\u8d44\u6e90\u5305\u53ef\u5728 assets/farmers_future_delight/lang/<\u8bed\u8a00\u4ee3\u7801>.lang \u4e2d\u4f7f\u7528 tile.farmers_future_delight.deepslate_compat_<material>_ore.name=\u540d\u79f0\u8986\u76d6\u5b83\u3002", "lang maps language codes to JSON fallback names. A resource pack can override them in assets/farmers_future_delight/lang/<language_code>.lang with tile.farmers_future_delight.deepslate_compat_<material>_ore.name=Name."));
        example.add("_guide", (JsonElement)guide);
        try (OutputStreamWriter writer = new OutputStreamWriter((OutputStream)new FileOutputStream(file), StandardCharsets.UTF_8);){
            GSON.toJson((JsonElement)example, (Appendable)writer);
        }
        catch (Exception error) {
            LOGGER.error("Could not write custom deepslate ore example {}", (Object)file, (Object)error);
        }
    }

    private static JsonObject bilingualGuide(String chinese, String english) {
        JsonObject guide = new JsonObject();
        guide.addProperty("zh_cn", chinese);
        guide.addProperty("en_us", english);
        return guide;
    }

    private static String displayMaterial(String material) {
        StringBuilder result = new StringBuilder();
        boolean upper = true;
        for (int index = 0; index < material.length(); ++index) {
            char value = material.charAt(index);
            if (value == '_') {
                result.append(' ');
                upper = true;
                continue;
            }
            result.append(upper ? Character.toUpperCase(value) : value);
            upper = false;
        }
        return result.toString();
    }

    private static final class CustomDeepslateOreItem
    extends ItemBlock {
        private final Entry entry;

        private CustomDeepslateOreItem(BlockCompatDeepslateOre block, Entry entry) {
            super((Block)block);
            this.entry = entry;
            this.setRegistryName(block.getRegistryName());
            this.func_77655_b(block.func_149739_a());
            this.func_77637_a(FFDCreativeTab.INSTANCE);
        }

        public String func_77653_i(ItemStack stack) {
            return FFDCustomDeepslateOres.displayName(this.entry, stack, super.func_77653_i(stack));
        }
    }

    private static enum Template {
        COMMON("common", 6, 8, -64, -1, Distribution.UNIFORM, 0.0f, 0),
        UNCOMMON("uncommon", 4, 6, -64, -1, Distribution.UNIFORM, 0.0f, 0),
        RARE("rare", 2, 4, -64, -1, Distribution.UNIFORM, 0.0f, 0),
        TRIANGLE("triangle", 6, 8, -64, -1, Distribution.TRIANGLE, 0.0f, 0),
        BURIED("buried", 4, 8, -64, -8, Distribution.TRAPEZOID, 0.75f, 16);

        private final String key;
        private final int count;
        private final int size;
        private final int minY;
        private final int maxY;
        private final Distribution distribution;
        private final float discardChance;
        private final int plateau;

        private Template(String key, int count, int size, int minY, int maxY, Distribution distribution, float discardChance, int plateau) {
            this.key = key;
            this.count = count;
            this.size = size;
            this.minY = minY;
            this.maxY = maxY;
            this.distribution = distribution;
            this.discardChance = discardChance;
            this.plateau = plateau;
        }

        private static Template parse(String value) {
            for (Template template : Template.values()) {
                if (!template.key.equalsIgnoreCase(value)) continue;
                return template;
            }
            throw new IllegalArgumentException("template must be common, uncommon, rare, triangle, or buried");
        }
    }

    private static enum Distribution {
        UNIFORM("uniform"),
        TRIANGLE("triangle"),
        TRAPEZOID("trapezoid");

        private final String key;

        private Distribution(String key) {
            this.key = key;
        }

        private static Distribution parse(String value) {
            for (Distribution distribution : Distribution.values()) {
                if (!distribution.key.equalsIgnoreCase(value)) continue;
                return distribution;
            }
            throw new IllegalArgumentException("distribution must be uniform, triangle, or trapezoid");
        }
    }

    private static final class ParsedName {
        private final ResourceLocation name;
        private final int metadata;

        private ParsedName(ResourceLocation name, int metadata) {
            this.name = name;
            this.metadata = metadata;
        }

        private static ParsedName parse(String value) {
            String text = value == null ? "" : value.trim();
            int metadata = 0;
            int separator = text.lastIndexOf(64);
            if (separator >= 0) {
                String meta = text.substring(separator + 1).trim();
                text = text.substring(0, separator).trim();
                if ("*".equals(meta)) {
                    metadata = Short.MAX_VALUE;
                } else {
                    metadata = Integer.parseInt(meta);
                    if (metadata < 0 || metadata > Short.MAX_VALUE) {
                        throw new IllegalArgumentException("metadata is out of range");
                    }
                }
            }
            return new ParsedName(new ResourceLocation(text), metadata);
        }
    }

    private static final class SourceSelector {
        private final String oreName;
        private final ResourceLocation blockName;
        private final ResourceLocation itemName;
        private final int metadata;

        private SourceSelector(String oreName, ResourceLocation blockName, ResourceLocation itemName, int metadata) {
            this.oreName = oreName;
            this.blockName = blockName;
            this.itemName = itemName;
            this.metadata = metadata;
        }

        private static SourceSelector parse(String value) {
            String text;
            String string = text = value == null ? "" : value.trim();
            if (text.startsWith("oredict:")) {
                String name = text.substring("oredict:".length()).trim();
                if (name.isEmpty()) {
                    throw new IllegalArgumentException("empty ore dictionary selector");
                }
                return new SourceSelector(name, null, null, Short.MAX_VALUE);
            }
            if (text.startsWith("block:")) {
                ParsedName parsed = ParsedName.parse(text.substring("block:".length()));
                return new SourceSelector(null, parsed.name, null, parsed.metadata);
            }
            if (text.startsWith("item:")) {
                ParsedName parsed = ParsedName.parse(text.substring("item:".length()));
                return new SourceSelector(null, null, parsed.name, parsed.metadata);
            }
            throw new IllegalArgumentException("ore must start with block:, item:, or oredict:");
        }

        private List<Source> resolve(IForgeRegistry<Block> registry) {
            ArrayList<Source> result = new ArrayList<Source>();
            HashSet<String> seen = new HashSet<String>();
            if (this.blockName != null) {
                SourceSelector.addSelected(result, seen, (Block)registry.getValue(this.blockName), this.metadata);
            } else if (this.itemName != null) {
                Item item = (Item)ForgeRegistries.ITEMS.getValue(this.itemName);
                if (item != null && item != Items.field_190931_a) {
                    SourceSelector.addSelected(result, seen, Block.func_149634_a((Item)item), this.metadata);
                }
            } else {
                for (ItemStack stack : OreDictionary.getOres((String)this.oreName, (boolean)false)) {
                    if (stack.func_190926_b()) continue;
                    SourceSelector.add(result, seen, Block.func_149634_a((Item)stack.func_77973_b()), stack.func_77960_j());
                }
            }
            return result;
        }

        private static void addSelected(List<Source> result, Set<String> seen, Block block, int metadata) {
            if (block == null || block == Blocks.field_150350_a) {
                return;
            }
            if (metadata != Short.MAX_VALUE) {
                SourceSelector.add(result, seen, block, metadata);
                return;
            }
            for (IBlockState state : block.func_176194_O().func_177619_a()) {
                try {
                    SourceSelector.add(result, seen, block, block.func_176201_c(state));
                }
                catch (RuntimeException runtimeException) {}
            }
        }

        private static void add(List<Source> result, Set<String> seen, Block block, int metadata) {
            IBlockState state;
            if (block == null || block == Blocks.field_150350_a || block.getRegistryName() == null) {
                return;
            }
            int meta = metadata;
            try {
                state = block.func_176203_a(meta);
            }
            catch (RuntimeException ignored) {
                return;
            }
            if (state == null) {
                return;
            }
            String key = block.getRegistryName() + "@" + meta;
            if (seen.add(key)) {
                result.add(new Source(state, new ItemStack(block, 1, meta)));
            }
        }
    }

    public static final class Source {
        private final IBlockState state;
        private final ItemStack stack;
        private final int harvestLevel;

        private Source(IBlockState state, ItemStack stack) {
            this.state = state;
            this.stack = stack.func_77946_l();
            int value = state.func_177230_c().getHarvestLevel(state);
            this.harvestLevel = value < 0 ? 1 : value;
        }

        public IBlockState state() {
            return this.state;
        }

        public ItemStack stack() {
            return this.stack.func_77946_l();
        }

        public int harvestLevel() {
            return this.harvestLevel;
        }
    }

    public static final class GenerationSpec {
        private final int count;
        private final int size;
        private final int minY;
        private final int maxY;
        private final boolean trapezoid;
        private final float discardChance;
        private final int plateau;

        private GenerationSpec(int count, int size, int minY, int maxY, boolean trapezoid, float discardChance, int plateau) {
            this.count = count;
            this.size = size;
            this.minY = minY;
            this.maxY = maxY;
            this.trapezoid = trapezoid;
            this.discardChance = discardChance;
            this.plateau = plateau;
        }

        public int count() {
            return this.count;
        }

        public int size() {
            return this.size;
        }

        public int minY() {
            return this.minY;
        }

        public int maxY() {
            return this.maxY;
        }

        public boolean trapezoid() {
            return this.trapezoid;
        }

        public float discardChance() {
            return this.discardChance;
        }

        public int plateau() {
            return this.plateau;
        }
    }

    public static final class Entry {
        private final String material;
        private final SourceSelector ore;
        private final List<GenerationSpec> generation;
        private final Map<String, String> lang;
        private final List<Source> resolvedSources = new ArrayList<Source>();
        private BlockCompatDeepslateOre block;
        private Item item;
        private int derivedColor = 0xFFFFFF;
        private boolean colorResolved;

        private Entry(String material, SourceSelector ore, List<GenerationSpec> generation, Map<String, String> lang) {
            this.material = material;
            this.ore = ore;
            this.generation = generation;
            this.lang = lang;
        }

        public String material() {
            return this.material;
        }

        public List<GenerationSpec> generation() {
            return this.generation;
        }

        public List<Source> resolveSources(IForgeRegistry<Block> registry) {
            if (this.resolvedSources.isEmpty()) {
                this.resolvedSources.addAll(this.ore.resolve((IForgeRegistry<Block>)registry));
            }
            return Collections.unmodifiableList(this.resolvedSources);
        }

        public ItemStack colorSource() {
            return this.resolvedSources.isEmpty() ? ItemStack.field_190927_a : this.resolvedSources.get(0).stack();
        }

        public void bindBlock(BlockCompatDeepslateOre value) {
            this.block = value;
        }

        public Item createItem(BlockCompatDeepslateOre value) {
            this.block = value;
            this.item = new CustomDeepslateOreItem(value, this);
            return this.item;
        }

        public int tintColor() {
            return this.derivedColor;
        }

        public void setDerivedColor(int color) {
            this.derivedColor = color & 0xFFFFFF;
            this.colorResolved = true;
        }

        public boolean isColorResolved() {
            return this.colorResolved;
        }

        private String fallbackName(String language) {
            String normalized = language == null ? "en_us" : language.toLowerCase(Locale.ROOT);
            String value = this.lang.get(normalized);
            if (value == null) {
                value = this.lang.get("en_us");
            }
            if (value == null && !this.lang.isEmpty()) {
                value = this.lang.values().iterator().next();
            }
            return value == null ? "Deepslate " + FFDCustomDeepslateOres.displayMaterial(this.material) + " Ore" : value;
        }
    }
}

