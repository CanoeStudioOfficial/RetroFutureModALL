/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemBlock
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.crafting.FurnaceRecipes
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 *  net.minecraftforge.fml.common.registry.GameRegistry
 *  net.minecraftforge.oredict.OreDictionary
 *  net.minecraftforge.registries.IForgeRegistry
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.common.registry;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.registries.IForgeRegistry;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.block.BlockCompatDeepslateOre;
import xy177.farmersfuturedelight.common.registry.FFDCustomDeepslateOres;
import xy177.farmersfuturedelight.common.registry.FFDDeepslateOreRecipeCompat;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDRawOres;

public final class FFDDeepslateOreCompat {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Deepslate Ore Compat");
    private static final String MODEL_PATH = "deepslate_compat_ore";
    private static final List<Definition> DEFINITIONS = new ArrayList<Definition>();
    private static boolean prepared;
    private static boolean recipesRegistered;
    private static List<Generation> generations;

    private FFDDeepslateOreCompat() {
    }

    public static void prepare() {
        FFDDeepslateOreCompat.prepare((IForgeRegistry<Block>)ForgeRegistries.BLOCKS);
    }

    public static void prepare(IForgeRegistry<Block> registry) {
        if (prepared) {
            return;
        }
        prepared = true;
        if (!FFDItems.isDeepslateEnabled()) {
            return;
        }
        FFDDeepslateOreCompat.add(registry, "mekanism", "osmium", "osmium", "mekanism:oreblock", 0, 2, 7319492, FFDDeepslateOreCompat.generation("mekanism:osmium", 4, 8, -64, -1, false));
        FFDDeepslateOreCompat.add(registry, "mekanism", "tin", "tin", "mekanism:oreblock", 2, 1, 12043728, FFDDeepslateOreCompat.generation("mekanism:tin", 4, 6, -64, -1, false));
        FFDDeepslateOreCompat.add(registry, "mekanism", "lead", "lead", "mekanism:oreblock", 4, 1, 5859197, FFDDeepslateOreCompat.generation("mekanism:lead", 8, 9, -88, 64, true, 0.25f, 0));
        FFDDeepslateOreCompat.add(registry, "mekanism", "uranium", "uranium", "mekanism:oreblock", 5, 2, 7911498, FFDDeepslateOreCompat.generation("mekanism:uranium#small", 4, 4, -64, 8, true), FFDDeepslateOreCompat.generation("mekanism:uranium#buried", 7, 9, -88, -8, true, 0.75f, 16));
        FFDDeepslateOreCompat.add(registry, "thermalfoundation", "tin", "tin", "thermalfoundation:ore", 1, 1, 12043728, FFDDeepslateOreCompat.generation("thermalfoundation:tin", 6, 8, -64, -1, false));
        FFDDeepslateOreCompat.add(registry, "thermalfoundation", "silver", "silver", "thermalfoundation:ore", 2, 1, 14280942, FFDDeepslateOreCompat.generation("thermalfoundation:silver", 4, 8, -64, -1, false));
        FFDDeepslateOreCompat.add(registry, "thermalfoundation", "lead", "lead", "thermalfoundation:ore", 3, 1, 5859197, FFDDeepslateOreCompat.generation("thermalfoundation:lead", 6, 8, -64, -1, false));
        FFDDeepslateOreCompat.add(registry, "thermalfoundation", "nickel", "nickel", "thermalfoundation:ore", 5, 1, 13154680, FFDDeepslateOreCompat.generation("thermalfoundation:nickel", 4, 8, -64, -1, false));
        FFDDeepslateOreCompat.add(registry, "immersiveengineering", "aluminium", "aluminium", "immersiveengineering:ore", 1, 1, 13093840, FFDDeepslateOreCompat.generation("immersiveengineering:aluminium", 6, 8, -64, -1, false));
        FFDDeepslateOreCompat.add(registry, "immersiveengineering", "lead", "lead", "immersiveengineering:ore", 2, 1, 5859197, FFDDeepslateOreCompat.generation("immersiveengineering:lead", 6, 8, -64, -1, false));
        FFDDeepslateOreCompat.add(registry, "immersiveengineering", "silver", "silver", "immersiveengineering:ore", 3, 1, 14280942, FFDDeepslateOreCompat.generation("immersiveengineering:silver", 5, 8, -64, -1, false));
        FFDDeepslateOreCompat.add(registry, "immersiveengineering", "nickel", "nickel", "immersiveengineering:ore", 4, 1, 13154680, FFDDeepslateOreCompat.generation("immersiveengineering:nickel", 4, 6, -64, -1, false));
        FFDDeepslateOreCompat.add(registry, "immersiveengineering", "uranium", "uranium", "immersiveengineering:ore", 5, 2, 7911498, FFDDeepslateOreCompat.generation("immersiveengineering:uranium", 5, 6, -64, -1, false));
        FFDDeepslateOreCompat.add(registry, "techreborn", "aluminium", "aluminium", "techreborn:ore", 4, 1, 13093840, FFDDeepslateOreCompat.generation("techreborn:aluminium", 4, 6, -64, -1, false));
        FFDDeepslateOreCompat.add(registry, "techreborn", "iridium", "iridium", "techreborn:ore", 1, 2, 12114399, FFDDeepslateOreCompat.generation("techreborn:iridium", 2, 3, -64, -1, false));
        FFDDeepslateOreCompat.add(registry, "techreborn", "lead", "lead", "techreborn:ore", 12, 1, 5859197, FFDDeepslateOreCompat.generation("techreborn:lead", 5, 6, -64, -1, false));
        FFDDeepslateOreCompat.add(registry, "techreborn", "silver", "silver", "techreborn:ore", 13, 1, 14280942, FFDDeepslateOreCompat.generation("techreborn:silver", 5, 6, -64, -1, false));
        FFDDeepslateOreCompat.add(registry, "techreborn", "tin", "tin", "techreborn:ore2", 1, 1, 12043728, FFDDeepslateOreCompat.generation("techreborn:tin", 6, 8, -64, -1, false));
        FFDDeepslateOreCompat.add(registry, "simpleores", "tin", "tin", "simpleores:tin_ore", 0, 1, 12043728, FFDDeepslateOreCompat.generation("simpleores:tin#intrusion", 0, 7, 0, 72, false));
        FFDDeepslateOreCompat.add(registry, "simpleores", "mythril", "mithril", "simpleores:mythril_ore", 0, 2, 6803403, FFDDeepslateOreCompat.generation("simpleores:mythril#deposit", 8, 4, -63, 32, true), FFDDeepslateOreCompat.generation("simpleores:mythril#intrusion", 4, 4, -64, 35, false));
        FFDDeepslateOreCompat.add(registry, "simpleores", "adamantium", "adamantium", "simpleores:adamantium_ore", 0, 2, 5618028, FFDDeepslateOreCompat.generation("simpleores:adamantium#deposit", 4, 4, -63, -16, true), FFDDeepslateOreCompat.generation("simpleores:adamantium#intrusion", 4, 4, -64, 20, false));
        FFDDeepslateOreCompat.addCustom(registry);
    }

    public static List<BlockCompatDeepslateOre> blocks() {
        FFDDeepslateOreCompat.prepare();
        ArrayList<BlockCompatDeepslateOre> blocks = new ArrayList<BlockCompatDeepslateOre>();
        for (Definition definition : DEFINITIONS) {
            blocks.add(definition.block);
        }
        return Collections.unmodifiableList(blocks);
    }

    public static void registerItems() {
        FFDDeepslateOreCompat.prepare();
        for (Definition definition : DEFINITIONS) {
            if (definition.item != null) continue;
            if (definition.customEntry != null) {
                definition.item = definition.customEntry.createItem(definition.block);
                continue;
            }
            definition.item = ((Item)new ItemBlock((Block)definition.block).setRegistryName(definition.block.getRegistryName())).func_77655_b(definition.block.func_149739_a()).func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        }
    }

    public static List<Item> items() {
        FFDDeepslateOreCompat.prepare();
        ArrayList<Item> items = new ArrayList<Item>();
        for (Definition definition : DEFINITIONS) {
            if (definition.item == null) continue;
            items.add(definition.item);
        }
        return Collections.unmodifiableList(items);
    }

    public static void registerOreDictionary() {
        FFDDeepslateOreCompat.prepare();
        for (Definition definition : DEFINITIONS) {
            if (definition.item == null) continue;
            LinkedHashSet<String> names = new LinkedHashSet<String>();
            for (String sourceMaterial : definition.sourceMaterials) {
                FFDDeepslateOreCompat.addDefaultOreNames(names, sourceMaterial);
            }
            FFDDeepslateOreCompat.addDefaultOreNames(names, definition.rawMaterial);
            for (String name : OreDictionary.getOreNames()) {
                if (!name.startsWith("ore")) continue;
                block3: for (ItemStack sourceStack : definition.sourceStacks) {
                    for (ItemStack candidate : OreDictionary.getOres((String)name, (boolean)false)) {
                        if (!OreDictionary.itemMatches((ItemStack)candidate, (ItemStack)sourceStack, (boolean)false)) continue;
                        names.add(name);
                        continue block3;
                    }
                }
            }
            for (String name : names) {
                if (!definition.registeredOreNames.add(name)) continue;
                OreDictionary.registerOre((String)name, (ItemStack)new ItemStack(definition.item));
            }
        }
    }

    public static void registerRecipes() {
        FFDDeepslateOreCompat.prepare();
        if (recipesRegistered) {
            return;
        }
        recipesRegistered = true;
        block0: for (Definition definition : DEFINITIONS) {
            if (definition.item == null) continue;
            for (ItemStack sourceStack : definition.sourceStacks) {
                ItemStack output = FurnaceRecipes.func_77602_a().func_151395_a(sourceStack);
                if (output.func_190926_b()) continue;
                float experience = FurnaceRecipes.func_77602_a().func_151398_b(output);
                GameRegistry.addSmelting((ItemStack)new ItemStack(definition.item), (ItemStack)output.func_77946_l(), (float)experience);
                continue block0;
            }
        }
        FFDDeepslateOreRecipeCompat.register(FFDDeepslateOreCompat.recipePairs());
    }

    static List<RecipePair> recipePairs() {
        FFDDeepslateOreCompat.prepare();
        ArrayList<RecipePair> pairs = new ArrayList<RecipePair>();
        FFDDeepslateOreCompat.addRecipePair(pairs, new ItemStack(Blocks.field_150365_q), FFDItems.effectiveStack(FFDItems.DEEPSLATE_COAL_ORE));
        FFDDeepslateOreCompat.addRecipePair(pairs, new ItemStack(Blocks.field_150366_p), FFDItems.effectiveStack(FFDItems.DEEPSLATE_IRON_ORE));
        FFDDeepslateOreCompat.addRecipePair(pairs, FFDItems.effectiveStack(FFDItems.COPPER_ORE), FFDItems.effectiveStack(FFDItems.DEEPSLATE_COPPER_ORE));
        FFDDeepslateOreCompat.addRecipePair(pairs, new ItemStack(Blocks.field_150352_o), FFDItems.effectiveStack(FFDItems.DEEPSLATE_GOLD_ORE));
        FFDDeepslateOreCompat.addRecipePair(pairs, new ItemStack(Blocks.field_150450_ax), FFDItems.effectiveStack(FFDItems.DEEPSLATE_REDSTONE_ORE));
        FFDDeepslateOreCompat.addRecipePair(pairs, new ItemStack(Blocks.field_150369_x), FFDItems.effectiveStack(FFDItems.DEEPSLATE_LAPIS_ORE));
        FFDDeepslateOreCompat.addRecipePair(pairs, new ItemStack(Blocks.field_150482_ag), FFDItems.effectiveStack(FFDItems.DEEPSLATE_DIAMOND_ORE));
        FFDDeepslateOreCompat.addRecipePair(pairs, new ItemStack(Blocks.field_150412_bA), FFDItems.effectiveStack(FFDItems.DEEPSLATE_EMERALD_ORE));
        for (Definition definition : DEFINITIONS) {
            if (definition.item == null) continue;
            ItemStack deep = new ItemStack(definition.item);
            for (ItemStack source : definition.sourceStacks) {
                FFDDeepslateOreCompat.addRecipePair(pairs, source, deep);
            }
        }
        return Collections.unmodifiableList(pairs);
    }

    private static void addRecipePair(List<RecipePair> pairs, ItemStack source, ItemStack deep) {
        if (source.func_190926_b() || deep.func_190926_b() || ItemStack.func_179545_c((ItemStack)source, (ItemStack)deep)) {
            return;
        }
        pairs.add(new RecipePair(source, deep));
    }

    public static List<Generation> generations() {
        FFDDeepslateOreCompat.prepare();
        if (generations == null) {
            ArrayList values = new ArrayList();
            for (Definition definition : DEFINITIONS) {
                values.addAll(definition.generations);
            }
            generations = Collections.unmodifiableList(values);
        }
        return generations;
    }

    public static List<EntryView> clientEntries() {
        FFDDeepslateOreCompat.prepare();
        ArrayList<EntryView> entries = new ArrayList<EntryView>();
        for (Definition definition : DEFINITIONS) {
            if (definition.item == null) continue;
            entries.add(new EntryView(definition.item, definition.block, definition.modelPath));
        }
        return Collections.unmodifiableList(entries);
    }

    public static Block legacyBlock(ResourceLocation key) {
        FFDDeepslateOreCompat.prepare();
        if (key == null || !"farmers_future_delight".equals(key.func_110624_b())) {
            return null;
        }
        for (Definition definition : DEFINITIONS) {
            if (!definition.legacyPaths.contains(key.func_110623_a())) continue;
            return definition.block;
        }
        return null;
    }

    public static Item legacyItem(ResourceLocation key) {
        FFDDeepslateOreCompat.prepare();
        if (key == null || !"farmers_future_delight".equals(key.func_110624_b())) {
            return null;
        }
        for (Definition definition : DEFINITIONS) {
            if (definition.item == null || !definition.legacyPaths.contains(key.func_110623_a())) continue;
            return definition.item;
        }
        return null;
    }

    public static int color(Block block, int tintIndex) {
        if (tintIndex != 0) {
            return 0xFFFFFF;
        }
        for (Definition definition : DEFINITIONS) {
            if (definition.block != block) continue;
            return definition.tintColor;
        }
        return 0xFFFFFF;
    }

    public static int color(Item item, int tintIndex) {
        if (tintIndex != 0) {
            return 0xFFFFFF;
        }
        for (Definition definition : DEFINITIONS) {
            if (definition.item != item) continue;
            return definition.tintColor;
        }
        return 0xFFFFFF;
    }

    private static void add(IForgeRegistry<Block> registry, String modid, String sourceMaterial, String rawMaterial, String sourceId, int metadata, int fallbackHarvestLevel, int tintColor, GenerationSpec ... generationSpecs) {
        String toggle = modid + ":" + sourceMaterial;
        if (!FFDConfig.isDeepslateCompatEnabled(toggle)) {
            return;
        }
        ResourceLocation sourceKey = new ResourceLocation(sourceId);
        Block source = (Block)registry.getValue(sourceKey);
        if (source == null || !sourceKey.equals((Object)source.getRegistryName())) {
            return;
        }
        IBlockState sourceState = FFDDeepslateOreCompat.stateFromMeta(source, metadata);
        if (sourceState == null) {
            return;
        }
        String legacyPath = "deepslate_compat_" + modid + "_" + sourceMaterial + "_ore";
        String path = "deepslate_compat_" + rawMaterial + "_ore";
        ResourceLocation targetKey = new ResourceLocation("farmers_future_delight", path);
        ItemStack sourceStack = new ItemStack(source, 1, metadata);
        Definition existing = FFDDeepslateOreCompat.findByMaterial(rawMaterial);
        if (existing != null) {
            existing.addSource(modid, sourceMaterial, sourceStack, legacyPath);
            existing.addGenerations(FFDDeepslateOreCompat.buildGenerations(existing.block, legacyPath, generationSpecs));
            return;
        }
        if (ForgeRegistries.BLOCKS.containsKey(targetKey)) {
            return;
        }
        BlockCompatDeepslateOre block = new BlockCompatDeepslateOre(path, rawMaterial, sourceState, sourceStack, fallbackHarvestLevel);
        String modelPath = "mekanism".equals(modid) ? legacyPath : MODEL_PATH;
        DEFINITIONS.add(new Definition(modid, sourceMaterial, rawMaterial, block, sourceStack, (List)FFDDeepslateOreCompat.buildGenerations(block, legacyPath, generationSpecs), tintColor, modelPath, legacyPath));
    }

    private static IBlockState stateFromMeta(Block source, int metadata) {
        try {
            IBlockState state = source.func_176203_a(metadata);
            if (state == null || state.func_177230_c() != source || source.func_176201_c(state) != metadata) {
                return null;
            }
            return state;
        }
        catch (RuntimeException ignored) {
            return null;
        }
    }

    private static void addCustom(IForgeRegistry<Block> registry) {
        for (FFDCustomDeepslateOres.Entry entry : FFDCustomDeepslateOres.entries()) {
            List<FFDCustomDeepslateOres.Source> sources = entry.resolveSources(registry);
            if (sources.isEmpty()) {
                LOGGER.warn("Skipping custom deepslate ore {} because its normal ore could not be resolved", (Object)entry.material());
                continue;
            }
            String material = entry.material();
            String path = "deepslate_compat_" + material + "_ore";
            String sourceKey = "custom:" + material;
            Definition existing = FFDDeepslateOreCompat.findByMaterial(material);
            if (existing != null) {
                for (FFDCustomDeepslateOres.Source source : sources) {
                    existing.addSource("custom", material, source.stack(), path);
                }
                existing.addGenerations(FFDDeepslateOreCompat.buildCustomGenerations(existing.block, sourceKey, entry.generation()));
                continue;
            }
            ResourceLocation targetKey = new ResourceLocation("farmers_future_delight", path);
            if (ForgeRegistries.BLOCKS.containsKey(targetKey)) continue;
            FFDCustomDeepslateOres.Source primary = sources.get(0);
            BlockCompatDeepslateOre block = new BlockCompatDeepslateOre(path, material, primary.state(), primary.stack(), primary.harvestLevel());
            entry.bindBlock(block);
            Definition definition = new Definition("custom", material, material, block, primary.stack(), FFDDeepslateOreCompat.buildCustomGenerations(block, sourceKey, entry.generation()), 0xFFFFFF, "custom_deepslate_ore/" + material, path, entry);
            for (int index = 1; index < sources.size(); ++index) {
                definition.addSource("custom", material, sources.get(index).stack(), path);
            }
            DEFINITIONS.add(definition);
        }
    }

    private static Definition findByMaterial(String material) {
        for (Definition definition : DEFINITIONS) {
            if (!definition.rawMaterial.equals(material)) continue;
            return definition;
        }
        return null;
    }

    private static List<Generation> buildGenerations(BlockCompatDeepslateOre block, String sourceKey, GenerationSpec ... generationSpecs) {
        long salt = 0x5D000000L ^ (long)sourceKey.hashCode() * -7046029254386353131L;
        ArrayList<Generation> values = new ArrayList<Generation>();
        for (int index = 0; index < generationSpecs.length; ++index) {
            GenerationSpec spec = generationSpecs[index];
            FFDConfig.DeepslateGeneration settings = FFDConfig.deepslateCompatGeneration(spec.key, spec.count, spec.size, spec.minY, spec.maxY, spec.trapezoid, spec.discardChance, spec.plateau);
            values.add(new Generation(block.func_176223_P(), settings, salt ^ (long)index * -3335678366873096957L));
        }
        return values;
    }

    private static List<Generation> buildCustomGenerations(BlockCompatDeepslateOre block, String sourceKey, List<FFDCustomDeepslateOres.GenerationSpec> generationSpecs) {
        long salt = 0x5D000000L ^ (long)sourceKey.hashCode() * -7046029254386353131L;
        ArrayList<Generation> values = new ArrayList<Generation>();
        for (int index = 0; index < generationSpecs.size(); ++index) {
            FFDCustomDeepslateOres.GenerationSpec spec = generationSpecs.get(index);
            FFDConfig.DeepslateGeneration settings = new FFDConfig.DeepslateGeneration(spec.count(), spec.size(), spec.minY(), spec.maxY(), spec.trapezoid(), spec.discardChance(), spec.plateau());
            values.add(new Generation(block.func_176223_P(), settings, salt ^ (long)index * -3335678366873096957L));
        }
        return values;
    }

    private static GenerationSpec generation(String key, int count, int size, int minY, int maxY, boolean trapezoid) {
        return FFDDeepslateOreCompat.generation(key, count, size, minY, maxY, trapezoid, 0.0f, 0);
    }

    private static GenerationSpec generation(String key, int count, int size, int minY, int maxY, boolean trapezoid, float discardChance, int plateau) {
        return new GenerationSpec(key, count, size, minY, maxY, trapezoid, discardChance, plateau);
    }

    private static void addDefaultOreNames(Set<String> names, String material) {
        if (material == null || material.isEmpty()) {
            return;
        }
        names.add("ore" + FFDRawOres.capitalize(material));
        if ("aluminium".equals(material) || "aluminum".equals(material)) {
            names.add("oreAluminium");
            names.add("oreAluminum");
        } else if ("mithril".equals(material) || "mythril".equals(material)) {
            names.add("oreMithril");
            names.add("oreMythril");
        } else if ("adamantium".equals(material)) {
            names.add("oreAdamantium");
            names.add("oreAdamantite");
            names.add("oreAdamantine");
        }
    }

    static final class RecipePair {
        private final ItemStack source;
        private final ItemStack deep;

        private RecipePair(ItemStack source, ItemStack deep) {
            this.source = source.func_77946_l();
            this.deep = deep.func_77946_l();
        }

        ItemStack source() {
            return this.source.func_77946_l();
        }

        ItemStack deep() {
            return this.deep.func_77946_l();
        }
    }

    public static final class EntryView {
        private final Item item;
        private final Block block;
        private final String modelPath;

        private EntryView(Item item, Block block, String modelPath) {
            this.item = item;
            this.block = block;
            this.modelPath = modelPath;
        }

        public Item item() {
            return this.item;
        }

        public Block block() {
            return this.block;
        }

        public String modelPath() {
            return this.modelPath;
        }
    }

    public static final class Generation {
        private final IBlockState state;
        private final FFDConfig.DeepslateGeneration settings;
        private final long salt;

        private Generation(IBlockState state, FFDConfig.DeepslateGeneration settings, long salt) {
            this.state = state;
            this.settings = settings;
            this.salt = salt;
        }

        public IBlockState state() {
            return this.state;
        }

        public int count() {
            return this.settings.count();
        }

        public int size() {
            return this.settings.size();
        }

        public int minY() {
            return this.settings.minY();
        }

        public int maxY() {
            return this.settings.maxY();
        }

        public boolean trapezoid() {
            return this.settings.trapezoid();
        }

        public float discardChance() {
            return this.settings.discardChance();
        }

        public int plateau() {
            return this.settings.plateau();
        }

        public long salt() {
            return this.salt;
        }
    }

    private static final class GenerationSpec {
        private final String key;
        private final int count;
        private final int size;
        private final int minY;
        private final int maxY;
        private final boolean trapezoid;
        private final float discardChance;
        private final int plateau;

        private GenerationSpec(String key, int count, int size, int minY, int maxY, boolean trapezoid, float discardChance, int plateau) {
            this.key = key;
            this.count = count;
            this.size = size;
            this.minY = minY;
            this.maxY = maxY;
            this.trapezoid = trapezoid;
            this.discardChance = discardChance;
            this.plateau = plateau;
        }
    }

    private static final class Definition {
        private final String primaryModid;
        private final String primarySourceMaterial;
        private final String rawMaterial;
        private final BlockCompatDeepslateOre block;
        private final List<Generation> generations;
        private final int tintColor;
        private final Set<String> sourceMaterials = new LinkedHashSet<String>();
        private final List<ItemStack> sourceStacks = new ArrayList<ItemStack>();
        private final Set<String> legacyPaths = new LinkedHashSet<String>();
        private String modelPath;
        private final Set<String> registeredOreNames = new LinkedHashSet<String>();
        private final FFDCustomDeepslateOres.Entry customEntry;
        private Item item;

        private Definition(String modid, String sourceMaterial, String rawMaterial, BlockCompatDeepslateOre block, ItemStack sourceStack, List<Generation> generations, int tintColor) {
            this(modid, sourceMaterial, rawMaterial, block, sourceStack, generations, tintColor, FFDDeepslateOreCompat.MODEL_PATH, "deepslate_compat_" + modid + "_" + sourceMaterial + "_ore", null);
        }

        private Definition(String modid, String sourceMaterial, String rawMaterial, BlockCompatDeepslateOre block, ItemStack sourceStack, List<Generation> generations, int tintColor, String modelPath, String legacyPath) {
            this(modid, sourceMaterial, rawMaterial, block, sourceStack, generations, tintColor, modelPath, legacyPath, null);
        }

        private Definition(String modid, String sourceMaterial, String rawMaterial, BlockCompatDeepslateOre block, ItemStack sourceStack, List<Generation> generations, int tintColor, String modelPath, String legacyPath, FFDCustomDeepslateOres.Entry customEntry) {
            this.primaryModid = modid;
            this.primarySourceMaterial = sourceMaterial;
            this.rawMaterial = rawMaterial;
            this.block = block;
            this.generations = new ArrayList<Generation>(generations);
            this.tintColor = tintColor;
            this.modelPath = modelPath;
            this.customEntry = customEntry;
            this.addSource(modid, sourceMaterial, sourceStack, legacyPath);
        }

        private void addSource(String modid, String sourceMaterial, ItemStack sourceStack, String legacyPath) {
            this.sourceMaterials.add(sourceMaterial);
            this.sourceStacks.add(sourceStack.func_77946_l());
            this.legacyPaths.add(legacyPath);
            if (!"mekanism".equals(modid) && !"custom".equals(modid)) {
                this.modelPath = FFDDeepslateOreCompat.MODEL_PATH;
            }
        }

        private void addGenerations(List<Generation> values) {
            this.generations.addAll(values);
        }
    }
}

