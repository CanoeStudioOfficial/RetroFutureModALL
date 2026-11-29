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
 *  net.minecraft.block.BlockLog
 *  net.minecraft.block.BlockLog$EnumAxis
 *  net.minecraft.block.BlockRotatedPillar
 *  net.minecraft.block.material.MapColor
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemBlock
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumFacing$Axis
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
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
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLog;
import net.minecraft.block.BlockRotatedPillar;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xy177.farmersfuturedelight.FarmerFutureDelight;
import xy177.farmersfuturedelight.common.FFDCompat;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.block.BlockStrippedLog;

public final class FFDCustomStrippedWoods {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Custom Stripped Woods");
    private static final Pattern MATERIAL_PATTERN = Pattern.compile("[a-z0-9][a-z0-9_]{0,47}");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final List<Entry> ENTRIES = new ArrayList<Entry>();
    private static final Map<String, Entry> BY_MATERIAL = new HashMap<String, Entry>();
    private static File directory;

    private FFDCustomStrippedWoods() {
    }

    public static void load(File configDirectory) {
        ENTRIES.clear();
        BY_MATERIAL.clear();
        directory = new File(new File(configDirectory, "farmers_future_delight"), "custom_stripped_woods");
        if (!directory.exists() && !directory.mkdirs()) {
            LOGGER.error("Could not create custom stripped wood directory {}", (Object)directory);
            return;
        }
        FFDCustomStrippedWoods.createExampleFile();
        File[] files = directory.listFiles(file -> file.isFile() && file.getName().toLowerCase(Locale.ROOT).endsWith(".json") && !file.getName().startsWith("_"));
        if (files == null) {
            return;
        }
        Arrays.sort(files, Comparator.comparing(File::getName));
        for (File file2 : files) {
            FFDCustomStrippedWoods.loadFile(file2);
        }
        if (!ENTRIES.isEmpty()) {
            LOGGER.info("Loaded {} custom stripped wood definitions", (Object)ENTRIES.size());
        }
    }

    public static List<Entry> entries() {
        return Collections.unmodifiableList(ENTRIES);
    }

    public static void resetDerivedColors() {
        for (Entry entry : ENTRIES) {
            entry.derivedColor = 0xFFFFFF;
            entry.colorResolved = false;
        }
    }

    public static Entry get(String material) {
        return material == null ? null : BY_MATERIAL.get(material.toLowerCase(Locale.ROOT));
    }

    public static File definitionDirectory() {
        return directory;
    }

    public static File generationDirectory() {
        return directory == null ? null : new File(directory.getParentFile(), "stripped_wood_generation");
    }

    public static void prepare(IForgeRegistry<Block> registry) {
        for (Entry entry : ENTRIES) {
            entry.prepare((IForgeRegistry<Block>)registry);
        }
    }

    public static Entry findSource(IBlockState state) {
        if (state == null) {
            return null;
        }
        for (Entry entry : ENTRIES) {
            if (!entry.isEnabled() || !entry.matchesSource(state)) continue;
            return entry;
        }
        return null;
    }

    public static Entry find(Block block) {
        if (block == null) {
            return null;
        }
        for (Entry entry : ENTRIES) {
            if (entry.logBlock() != block && entry.woodBlock() != block) continue;
            return entry;
        }
        return null;
    }

    public static Entry find(Item item) {
        if (item == null) {
            return null;
        }
        for (Entry entry : ENTRIES) {
            if (entry.logItem() != item && entry.woodItem() != item) continue;
            return entry;
        }
        return null;
    }

    public static boolean isWoodCandidate(Block block) {
        if (block == null || block.func_176194_O().func_177619_a().isEmpty()) {
            return false;
        }
        for (IBlockState state : block.func_176194_O().func_177619_a()) {
            if (FFDCustomStrippedWoods.invalidReason(block, state) == null) continue;
            return false;
        }
        return true;
    }

    public static List<Integer> candidateMetadata(Block block) {
        if (!FFDCustomStrippedWoods.isWoodCandidate(block)) {
            return Collections.emptyList();
        }
        ArrayList<IBlockState> representatives = new ArrayList<IBlockState>();
        for (IBlockState state : block.func_176194_O().func_177619_a()) {
            int existing = FFDCustomStrippedWoods.variantIndex(representatives, state);
            if (existing < 0) {
                representatives.add(state);
                continue;
            }
            if (FFDCustomStrippedWoods.axis(state) != EnumFacing.Axis.Y || FFDCustomStrippedWoods.axis((IBlockState)representatives.get(existing)) == EnumFacing.Axis.Y) continue;
            representatives.set(existing, state);
        }
        ArrayList<Integer> result = new ArrayList<Integer>();
        for (IBlockState state : representatives) {
            int metadata = block.func_176201_c(state);
            if (result.contains(metadata)) continue;
            result.add(metadata);
        }
        Collections.sort(result);
        return result;
    }

    public static String invalidReason(Block block, IBlockState state) {
        if (block == null || state == null) {
            return "missing block or state";
        }
        ResourceLocation name = block.getRegistryName();
        if (name == null) {
            return "missing registry name";
        }
        if ("farmers_future_delight".equals(name.func_110624_b())) {
            return "belongs to Farmer's Future Delight";
        }
        if (!(block instanceof BlockRotatedPillar)) {
            return "not a rotated pillar block";
        }
        if (block.func_149688_o(state) != Material.field_151575_d) {
            return "material is not wood";
        }
        if (!FFDCustomStrippedWoods.hasAxis(state)) {
            return "missing log axis property";
        }
        if (name.func_110623_a().toLowerCase(Locale.ROOT).contains("stripped")) {
            return "already appears to be stripped wood";
        }
        Item item = Item.func_150898_a((Block)block);
        if (item == null || item == Items.field_190931_a) {
            return "missing block item";
        }
        return null;
    }

    public static EnumFacing.Axis axis(IBlockState state) {
        if (state.func_177227_a().contains(BlockRotatedPillar.field_176298_M)) {
            return (EnumFacing.Axis)state.func_177229_b((IProperty)BlockRotatedPillar.field_176298_M);
        }
        if (state.func_177227_a().contains(BlockLog.field_176299_a)) {
            BlockLog.EnumAxis axis = (BlockLog.EnumAxis)state.func_177229_b((IProperty)BlockLog.field_176299_a);
            return axis == BlockLog.EnumAxis.X ? EnumFacing.Axis.X : (axis == BlockLog.EnumAxis.Z ? EnumFacing.Axis.Z : EnumFacing.Axis.Y);
        }
        return EnumFacing.Axis.Y;
    }

    private static boolean hasAxis(IBlockState state) {
        return state.func_177227_a().contains(BlockRotatedPillar.field_176298_M) || state.func_177227_a().contains(BlockLog.field_176299_a);
    }

    private static boolean isAxisProperty(IProperty<?> property) {
        return property == BlockRotatedPillar.field_176298_M || property == BlockLog.field_176299_a;
    }

    private static int variantIndex(List<IBlockState> states, IBlockState candidate) {
        for (int index = 0; index < states.size(); ++index) {
            if (!FFDCustomStrippedWoods.sameWoodVariant(states.get(index), candidate)) continue;
            return index;
        }
        return -1;
    }

    private static boolean sameWoodVariant(IBlockState first, IBlockState second) {
        if (first.func_177230_c() != second.func_177230_c()) {
            return false;
        }
        for (IProperty property : first.func_177227_a()) {
            if (FFDCustomStrippedWoods.isAxisProperty(property) || second.func_177227_a().contains(property) && first.func_177229_b(property).equals(second.func_177229_b(property))) continue;
            return false;
        }
        for (IProperty property : second.func_177227_a()) {
            if (FFDCustomStrippedWoods.isAxisProperty(property) || first.func_177227_a().contains(property) && first.func_177229_b(property).equals(second.func_177229_b(property))) continue;
            return false;
        }
        return true;
    }

    private static void loadFile(File file) {
        try (InputStreamReader reader = new InputStreamReader((InputStream)new FileInputStream(file), StandardCharsets.UTF_8);){
            JsonElement root = new JsonParser().parse((Reader)reader);
            if (!root.isJsonObject()) {
                throw new IllegalArgumentException("root must be a JSON object");
            }
            JsonObject json = root.getAsJsonObject();
            String material = FFDCustomStrippedWoods.requiredString(json, "material").trim().toLowerCase(Locale.ROOT);
            if (!MATERIAL_PATTERN.matcher(material).matches()) {
                throw new IllegalArgumentException("material must match " + MATERIAL_PATTERN.pattern());
            }
            if (BY_MATERIAL.containsKey(material)) {
                throw new IllegalArgumentException("duplicate material " + material);
            }
            List<Selector> log = FFDCustomStrippedWoods.optionalSelectors(json, "log");
            List<Selector> wood = FFDCustomStrippedWoods.optionalSelectors(json, "wood");
            if (log.isEmpty() && wood.isEmpty()) {
                throw new IllegalArgumentException("at least one of log or wood is required");
            }
            Integer color = FFDCustomStrippedWoods.optionalColor(json);
            Map<String, String> lang = FFDCustomStrippedWoods.languageMap(json.get("lang"));
            Entry entry = new Entry(material, log, wood, color, lang);
            ENTRIES.add(entry);
            BY_MATERIAL.put(material, entry);
        }
        catch (Throwable error) {
            LOGGER.error("Skipping invalid custom stripped wood definition {}: {}", (Object)file.getName(), (Object)error.getMessage());
        }
    }

    private static String requiredString(JsonObject json, String name) {
        JsonElement value = json.get(name);
        if (value == null || !value.isJsonPrimitive() || !value.getAsJsonPrimitive().isString() || value.getAsString().trim().isEmpty()) {
            throw new IllegalArgumentException(name + " must be a non-empty string");
        }
        return value.getAsString();
    }

    private static List<Selector> optionalSelectors(JsonObject json, String name) {
        JsonElement value = json.get(name);
        if (value == null || value.isJsonNull()) {
            return Collections.emptyList();
        }
        ArrayList<Selector> selectors = new ArrayList<Selector>();
        if (value.isJsonPrimitive() && value.getAsJsonPrimitive().isString()) {
            selectors.add(Selector.parse(value.getAsString()));
        } else if (value.isJsonArray()) {
            for (JsonElement element : value.getAsJsonArray()) {
                if (!element.isJsonPrimitive() || !element.getAsJsonPrimitive().isString()) {
                    throw new IllegalArgumentException(name + " entries must be strings");
                }
                selectors.add(Selector.parse(element.getAsString()));
            }
        } else {
            throw new IllegalArgumentException(name + " must be a block selector string or array");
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
        JsonArray logs = new JsonArray();
        logs.add("block:examplemod:example_log@0");
        example.add("log", (JsonElement)logs);
        JsonArray woods = new JsonArray();
        woods.add("block:examplemod:example_wood@0");
        example.add("wood", (JsonElement)woods);
        example.addProperty("color", "auto");
        JsonObject lang = new JsonObject();
        lang.addProperty("zh_cn", "\u793a\u4f8b\u6728");
        lang.addProperty("en_us", "Example Wood");
        example.add("lang", (JsonElement)lang);
        JsonObject guide = new JsonObject();
        guide.addProperty("zh_cn", "\u6587\u4ef6\u540d\u4ee5\u4e0b\u5212\u7ebf\u5f00\u5934\u65f6\u53ea\u4f5c\u4e3a\u793a\u4f8b\uff0c\u4e0d\u4f1a\u52a0\u8f7d\u3002\u590d\u5236\u6216\u91cd\u547d\u540d\u4e3a\u4e0d\u4ee5\u4e0b\u5212\u7ebf\u5f00\u5934\u7684 .json \u6587\u4ef6\u540e\u624d\u4f1a\u751f\u6548\uff1b\u6bcf\u4efd\u6587\u4ef6\u5b9a\u4e49\u4e00\u4e2a\u6728\u6750\u65cf\uff0c\u4fee\u6539\u540e\u5fc5\u987b\u91cd\u542f\u6e38\u620f\u3002log \u548c wood \u53ef\u4ee5\u586b\u5199\u5b57\u7b26\u4e32\u6216\u5b57\u7b26\u4e32\u6570\u7ec4\uff0c\u4f7f\u7528 block:\u6a21\u7ec4ID:\u6ce8\u518c\u540d@metadata\uff1b\u7701\u7565 @metadata \u65f6\u6309 0 \u5904\u7406\uff0c\u4f7f\u7528 @* \u53ef\u5339\u914d\u8be5\u65b9\u5757\u7684\u6240\u6709 metadata\u3002\u7cbe\u786e metadata \u4f1a\u5ffd\u7565\u539f\u6728\u7684\u8f74\u5411\u4f4d\uff0c\u53ea\u5339\u914d\u5176\u4f59\u6728\u6750\u53d8\u4f53\u3002\u6765\u6e90\u5fc5\u987b\u662f Material.WOOD \u7684\u539f\u6728/\u6728\u5934\u7c7b\u65cb\u8f6c\u67f1\u65b9\u5757\u3002color \u53ef\u586b\u5199 #RRGGBB\uff0c\u6216\u7701\u7565/\u586b\u5199 auto \u4ece\u6765\u6e90\u6728\u5934\u6a21\u578b\u81ea\u52a8\u53d6\u8272\u3002\u751f\u6210\u7684\u6ce8\u518c\u540d\u4e3a farmers_future_delight:custom_stripped_<material>_log \u548c farmers_future_delight:custom_stripped_<material>_wood\u3002");
        guide.addProperty("en_us", "Files whose names begin with an underscore are examples and are never loaded. Copy or rename this to a .json file without a leading underscore to enable it; each file defines one wood family and changes require a game restart. log and wood accept a string or string array using block:modid:registry_name@metadata; omitted metadata defaults to 0, while @* matches every metadata. Exact metadata ignores the source log axis and matches the remaining wood variant. Sources must be Material.WOOD rotated-pillar log/wood blocks. color may be #RRGGBB, or omitted/auto to derive a tint from the source wood model. The generated registry names are farmers_future_delight:custom_stripped_<material>_log and farmers_future_delight:custom_stripped_<material>_wood.");
        example.add("_guide", (JsonElement)guide);
        try (OutputStreamWriter writer = new OutputStreamWriter((OutputStream)new FileOutputStream(file), StandardCharsets.UTF_8);){
            GSON.toJson((JsonElement)example, (Appendable)writer);
        }
        catch (Exception error) {
            LOGGER.error("Could not create custom stripped wood example {}: {}", (Object)file, (Object)error.getMessage());
        }
    }

    private static final class CustomItemBlock
    extends ItemBlock {
        private final Entry entry;
        private final boolean wood;

        private CustomItemBlock(Entry entry, Block block, boolean wood) {
            super(block);
            this.entry = entry;
            this.wood = wood;
            this.setRegistryName(block.getRegistryName());
            this.func_77655_b("farmers_future_delight." + block.getRegistryName().func_110623_a());
            this.func_77637_a(FFDCreativeTab.INSTANCE);
        }

        public String func_77653_i(ItemStack stack) {
            return this.entry.displayName(this.wood, FarmerFutureDelight.proxy.getLanguageCode(), stack.func_77977_a().substring(stack.func_77977_a().indexOf(46) + 1));
        }
    }

    public static final class Selector {
        private final ResourceLocation blockName;
        private final int metadata;

        private Selector(ResourceLocation blockName, int metadata) {
            this.blockName = blockName;
            this.metadata = metadata;
        }

        public static Selector parse(String value) {
            String text;
            String string = text = value == null ? "" : value.trim();
            if (text.startsWith("block:")) {
                text = text.substring("block:".length()).trim();
            }
            int metadata = 0;
            int separator = text.lastIndexOf(64);
            if (separator >= 0) {
                String meta = text.substring(separator + 1);
                text = text.substring(0, separator);
                if ("*".equals(meta)) {
                    metadata = -1;
                } else {
                    metadata = Integer.parseInt(meta);
                    if (metadata < 0 || metadata > 15) {
                        throw new IllegalArgumentException("block metadata is out of range");
                    }
                }
            }
            ResourceLocation name = new ResourceLocation(text);
            return new Selector(name, metadata);
        }

        public int metadata() {
            return this.metadata < 0 ? 0 : this.metadata;
        }

        public boolean matches(IBlockState state, Block block) {
            if (block == null || state == null || state.func_177230_c() != block) {
                return false;
            }
            if (this.metadata < 0) {
                return true;
            }
            IBlockState selected = block.func_176203_a(this.metadata);
            return FFDCustomStrippedWoods.sameWoodVariant(selected, state);
        }

        public IBlockState state(Block block) {
            return block.func_176203_a(this.metadata());
        }

        private String invalidReason(Block block) {
            if (this.metadata < 0) {
                if (block.func_176194_O().func_177619_a().isEmpty()) {
                    return "block has no valid states";
                }
                for (IBlockState state : block.func_176194_O().func_177619_a()) {
                    String reason = FFDCustomStrippedWoods.invalidReason(block, state);
                    if (reason == null) continue;
                    return reason;
                }
                return null;
            }
            return FFDCustomStrippedWoods.invalidReason(block, this.state(block));
        }

        public String text() {
            return "block:" + this.blockName + "@" + (this.metadata < 0 ? "*" : Integer.valueOf(this.metadata));
        }
    }

    public static final class Entry {
        private final String material;
        private final List<Selector> logSources;
        private final List<Selector> woodSources;
        private final Integer configuredColor;
        private final Map<String, String> lang;
        private final BlockStrippedLog logBlock;
        private final BlockStrippedLog woodBlock;
        private final ItemBlock logItem;
        private final ItemBlock woodItem;
        private final List<Block> sourceLogs = new ArrayList<Block>();
        private final List<Block> sourceWoods = new ArrayList<Block>();
        private boolean prepared;
        private boolean valid;
        private int derivedColor = 0xFFFFFF;
        private boolean colorResolved;

        private Entry(String material, List<Selector> logSources, List<Selector> woodSources, Integer configuredColor, Map<String, String> lang) {
            this.material = material;
            this.logSources = logSources;
            this.woodSources = woodSources;
            this.configuredColor = configuredColor;
            this.lang = lang;
            this.logBlock = logSources.isEmpty() ? null : new BlockStrippedLog("custom_stripped_" + material + "_log", MapColor.field_151663_o);
            this.woodBlock = woodSources.isEmpty() ? null : new BlockStrippedLog("custom_stripped_" + material + "_wood", MapColor.field_151663_o);
            this.logItem = this.logBlock == null ? null : new CustomItemBlock(this, (Block)this.logBlock, false);
            this.woodItem = this.woodBlock == null ? null : new CustomItemBlock(this, (Block)this.woodBlock, true);
        }

        private void prepare(IForgeRegistry<Block> registry) {
            if (this.prepared) {
                return;
            }
            this.prepared = true;
            boolean logsValid = this.resolveSources(registry, this.logSources, this.sourceLogs, "log");
            boolean woodsValid = this.resolveSources(registry, this.woodSources, this.sourceWoods, "wood");
            boolean bl = this.valid = logsValid && woodsValid && (!this.logSources.isEmpty() || !this.woodSources.isEmpty());
            if (!this.valid) {
                LOGGER.error("Skipping custom stripped wood {} because a source block is invalid", (Object)this.material);
            }
        }

        private boolean resolveSources(IForgeRegistry<Block> registry, List<Selector> selectors, List<Block> resolved, String kind) {
            boolean validSelectors = true;
            for (Selector selector : selectors) {
                Block block = (Block)registry.getValue(selector.blockName);
                if (block == null || block == Blocks.field_150350_a) {
                    LOGGER.error("Custom stripped wood {} {} source {} does not exist", (Object)this.material, (Object)kind, (Object)selector.blockName);
                    validSelectors = false;
                    continue;
                }
                String reason = selector.invalidReason(block);
                if (reason != null) {
                    LOGGER.error("Custom stripped wood {} {} source {} is invalid: {}", (Object)this.material, (Object)kind, (Object)selector.blockName, (Object)reason);
                    validSelectors = false;
                    continue;
                }
                resolved.add(block);
            }
            return validSelectors;
        }

        public String material() {
            return this.material;
        }

        public Block logBlock() {
            return this.logBlock;
        }

        public Block woodBlock() {
            return this.woodBlock;
        }

        public Item logItem() {
            return this.logItem;
        }

        public Item woodItem() {
            return this.woodItem;
        }

        public boolean isEnabled() {
            return this.prepared && this.valid && FFDCompat.isEnabled(FFDConfig.strippedWoodMode, FFDCompat.Feature.AQUATIC_DECOR);
        }

        public boolean isLogRegistered() {
            return this.logBlock != null && ForgeRegistries.BLOCKS.containsKey(this.logBlock.getRegistryName());
        }

        public boolean isWoodRegistered() {
            return this.woodBlock != null && ForgeRegistries.BLOCKS.containsKey(this.woodBlock.getRegistryName());
        }

        public boolean isRegistered() {
            return this.isLogRegistered() || this.isWoodRegistered();
        }

        public boolean matchesSource(IBlockState state) {
            return this.isEnabled() && (this.matches(state, this.logSources, this.sourceLogs) || this.matches(state, this.woodSources, this.sourceWoods));
        }

        private boolean matches(IBlockState state, List<Selector> selectors, List<Block> sources) {
            for (int index = 0; index < selectors.size() && index < sources.size(); ++index) {
                if (!selectors.get(index).matches(state, sources.get(index))) continue;
                return true;
            }
            return false;
        }

        public IBlockState strippedState(IBlockState state) {
            BlockStrippedLog target;
            if (!this.isEnabled()) {
                return null;
            }
            if (this.matches(state, this.logSources, this.sourceLogs)) {
                target = this.logBlock;
            } else if (this.matches(state, this.woodSources, this.sourceWoods)) {
                target = this.woodBlock;
            } else {
                return null;
            }
            return target == null ? null : target.func_176223_P().func_177226_a((IProperty)BlockRotatedPillar.field_176298_M, (Comparable)FFDCustomStrippedWoods.axis(state));
        }

        public ItemStack sourceStack() {
            Block block = this.sourceBlock(false);
            Selector selector = this.sourceSelector(false);
            if (block == null || selector == null) {
                block = this.sourceBlock(true);
                selector = this.sourceSelector(true);
            }
            if (block == null || selector == null) {
                return ItemStack.field_190927_a;
            }
            Item item = Item.func_150898_a((Block)block);
            if (item == null || item == Items.field_190931_a) {
                return ItemStack.field_190927_a;
            }
            return new ItemStack(item, 1, selector.metadata());
        }

        public Block sourceBlock(boolean wood) {
            List<Block> sources = wood ? this.sourceWoods : this.sourceLogs;
            return sources.isEmpty() ? null : sources.get(0);
        }

        public Selector sourceSelector(boolean wood) {
            List<Selector> sources = wood ? this.woodSources : this.logSources;
            return sources.isEmpty() ? null : sources.get(0);
        }

        public int tintColor() {
            return this.configuredColor == null ? this.derivedColor : this.configuredColor;
        }

        public boolean isColorResolved() {
            return this.configuredColor != null || this.colorResolved;
        }

        public void setDerivedColor(int color) {
            this.derivedColor = color & 0xFFFFFF;
            this.colorResolved = true;
        }

        public String displayName(boolean wood, String language, String fallback) {
            String normalized = language == null ? "en_us" : language.toLowerCase(Locale.ROOT);
            String value = this.lang.get(normalized);
            if (value == null) {
                value = this.lang.get("en_us");
            }
            if (value == null && !this.lang.isEmpty()) {
                value = this.lang.values().iterator().next();
            }
            if (value == null) {
                value = fallback;
            }
            if (normalized.startsWith("zh_")) {
                return "\u53bb\u76ae" + value + (wood ? "\u6728" : "\u539f\u6728");
            }
            return "Stripped " + value + (wood ? " Wood" : " Log");
        }
    }
}

