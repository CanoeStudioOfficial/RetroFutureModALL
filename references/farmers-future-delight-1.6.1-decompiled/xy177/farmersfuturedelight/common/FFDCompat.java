/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.enchantment.Enchantment
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemMonsterPlacer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.biome.Biome
 *  net.minecraftforge.fml.common.Loader
 *  net.minecraftforge.fml.common.registry.EntityEntry
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 *  net.minecraftforge.oredict.OreDictionary
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.common;

import java.lang.reflect.Field;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.Item;
import net.minecraft.item.ItemMonsterPlacer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.oredict.OreDictionary;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDRawOreOreDictionaryCompat;
import xy177.farmersfuturedelight.common.registry.FFDRawOres;

public final class FFDCompat {
    public static final String HONEYCOMB_ORE_DICTIONARY = "ffdHoneycomb";
    public static final String GLOW_INK_SAC_ORE_DICTIONARY = "ffdGlowInkSac";
    private static final ResourceLocation FUTURE_MC_HONEYCOMB = new ResourceLocation("futuremc", "honeycomb");
    private static final ResourceLocation OCEANIC_EXPANSE_GLOW_INK_SAC = new ResourceLocation("oe", "glow_ink_sac");
    private static final ResourceLocation NB_CRIMSON_FOREST = new ResourceLocation("nb", "crimson_forest");
    private static final ResourceLocation NB_WARPED_FOREST = new ResourceLocation("nb", "warped_forest");
    private static final ResourceLocation NETHERIZED_CRIMSON_FOREST = new ResourceLocation("netherized", "crimson_forest");
    private static final ResourceLocation NETHERIZED_WARPED_FOREST = new ResourceLocation("netherized", "warped_forest");
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Auto Compatibility");
    private static final Set<String> LOGGED_CONTENT = new HashSet<String>();
    private static boolean honeycombCompatibilityRegistered;
    private static boolean glowInkCompatibilityRegistered;

    private FFDCompat() {
    }

    public static boolean isEnabled(FFDConfig.FeatureMode mode) {
        if (mode == FFDConfig.FeatureMode.ENABLED) {
            return true;
        }
        return mode != FFDConfig.FeatureMode.DISABLED;
    }

    public static boolean isEnabled(FFDConfig.FeatureMode mode, Feature feature) {
        return mode != FFDConfig.FeatureMode.DISABLED;
    }

    public static boolean isLocalBlockEnabled(FFDConfig.FeatureMode mode, Feature feature, Block local, String ... aliases) {
        if (mode != FFDConfig.FeatureMode.AUTO) {
            return mode == FFDConfig.FeatureMode.ENABLED;
        }
        String[] paths = FFDCompat.contentPaths(FFDCompat.registryPath(local.getRegistryName()), aliases);
        ProviderSet provider = feature.findBlockProvider(paths);
        FFDCompat.logDecision(feature, "block", paths[0], provider);
        return provider == null;
    }

    public static boolean isLocalItemEnabled(FFDConfig.FeatureMode mode, Feature feature, Item local, Block localBlock, String ... aliases) {
        if (mode != FFDConfig.FeatureMode.AUTO) {
            return mode == FFDConfig.FeatureMode.ENABLED;
        }
        String[] paths = FFDCompat.contentPaths(FFDCompat.registryPath(local.getRegistryName()), aliases);
        if (localBlock != null && !FFDCompat.isLocalBlockEnabled(mode, feature, localBlock, aliases)) {
            return false;
        }
        ProviderSet provider = feature.findItemProvider(paths);
        FFDCompat.logDecision(feature, "item", paths[0], provider);
        return provider == null;
    }

    public static boolean isLocalEntityEnabled(FFDConfig.FeatureMode mode, Feature feature, ResourceLocation local, String ... aliases) {
        if (mode != FFDConfig.FeatureMode.AUTO) {
            return mode == FFDConfig.FeatureMode.ENABLED;
        }
        String[] paths = FFDCompat.contentPaths(FFDCompat.registryPath(local), aliases);
        ExternalEntity external = feature.findEntity(paths);
        FFDCompat.logDecision(feature, "entity", paths[0], external == null ? null : external.provider);
        return external == null;
    }

    public static boolean isLocalEnchantmentEnabled(FFDConfig.FeatureMode mode, Feature feature, Enchantment local, String ... aliases) {
        if (mode != FFDConfig.FeatureMode.AUTO) {
            return mode == FFDConfig.FeatureMode.ENABLED;
        }
        String[] paths = FFDCompat.contentPaths(FFDCompat.registryPath(local.getRegistryName()), aliases);
        ProviderSet provider = feature.findEnchantmentProvider(paths);
        FFDCompat.logDecision(feature, "enchantment", paths[0], provider);
        return provider == null;
    }

    public static IBlockState getExternalBlockState(Feature feature, String ... paths) {
        ExternalBlock external = feature.findBlock(FFDCompat.contentPaths(null, paths));
        return external == null ? null : external.state;
    }

    public static ItemStack getExternalItemStack(Feature feature, String ... paths) {
        ExternalItem external = feature.findItem(FFDCompat.contentPaths(null, paths));
        return external == null ? ItemStack.field_190927_a : external.stack.func_77946_l();
    }

    public static EntityEntry getExternalEntityEntry(Feature feature, String ... paths) {
        ExternalEntity external = feature.findEntity(FFDCompat.contentPaths(null, paths));
        return external == null ? null : external.entity;
    }

    public static boolean shouldGenerateNetherForest(boolean warped) {
        FFDConfig.FeatureMode mode;
        FFDConfig.FeatureMode featureMode = mode = warped ? FFDConfig.warpedMode : FFDConfig.crimsonMode;
        if (mode != FFDConfig.FeatureMode.AUTO) {
            return mode == FFDConfig.FeatureMode.ENABLED;
        }
        ExternalBiome externalBiome = FFDCompat.findExternalNetherForest(warped);
        FFDCompat.logWorldgenDecision(warped, externalBiome == null ? null : externalBiome.provider);
        return externalBiome == null;
    }

    private static void logDecision(Feature feature, String type, String path, ProviderSet provider) {
        if (!FFDConfig.logAutoCompatibilityDecisions) {
            return;
        }
        String key = feature.name() + ':' + type + ':' + path;
        if (!LOGGED_CONTENT.add(key)) {
            return;
        }
        LOGGER.info("AUTO content {} {}: {}{}", (Object)feature.name(), (Object)path, (Object)(provider == null ? "using Farmer's Future Delight" : "yielding to external content"), (Object)(provider == null ? "" : " (" + provider.name + ")"));
    }

    private static void logWorldgenDecision(boolean warped, String provider) {
        if (!FFDConfig.logAutoCompatibilityDecisions) {
            return;
        }
        String forest = warped ? "warped" : "crimson";
        String key = "NETHER_FOREST:worldgen:" + forest;
        if (!LOGGED_CONTENT.add(key)) {
            return;
        }
        LOGGER.info("AUTO Nether forest worldgen {}: {}{}", (Object)forest, (Object)(provider == null ? "using Farmer's Future Delight" : "yielding to external biome"), (Object)(provider == null ? "" : " (" + provider + ")"));
    }

    private static ExternalBiome findExternalNetherForest(boolean warped) {
        String[] stringArray;
        ResourceLocation[] resourceLocationArray;
        if (warped) {
            ResourceLocation[] resourceLocationArray2 = new ResourceLocation[2];
            resourceLocationArray2[0] = NB_WARPED_FOREST;
            resourceLocationArray = resourceLocationArray2;
            resourceLocationArray2[1] = NETHERIZED_WARPED_FOREST;
        } else {
            ResourceLocation[] resourceLocationArray3 = new ResourceLocation[2];
            resourceLocationArray3[0] = NB_CRIMSON_FOREST;
            resourceLocationArray = resourceLocationArray3;
            resourceLocationArray3[1] = NETHERIZED_CRIMSON_FOREST;
        }
        ResourceLocation[] biomes = resourceLocationArray;
        if (warped) {
            String[] stringArray2 = new String[2];
            stringArray2[0] = "Unseens Nether Backport";
            stringArray = stringArray2;
            stringArray2[1] = "Netherized";
        } else {
            String[] stringArray3 = new String[2];
            stringArray3[0] = "Unseens Nether Backport";
            stringArray = stringArray3;
            stringArray3[1] = "Netherized";
        }
        String[] providers = stringArray;
        for (int index = 0; index < biomes.length; ++index) {
            ResourceLocation key = biomes[index];
            Biome biome = (Biome)ForgeRegistries.BIOMES.getValue(key);
            if (biome == null) {
                biome = FFDCompat.findPendingBiome(key);
            }
            if (biome == null || !key.equals((Object)biome.getRegistryName()) || !FFDConfig.isAutoCompatibilityEnabled(key.func_110623_a(), key.func_110624_b())) continue;
            return new ExternalBiome(providers[index], key);
        }
        return null;
    }

    private static String registryPath(ResourceLocation registryName) {
        return registryName == null ? "" : registryName.func_110623_a();
    }

    private static String[] contentPaths(String localPath, String ... aliases) {
        LinkedHashSet<String> paths = new LinkedHashSet<String>();
        if (localPath != null && !localPath.isEmpty()) {
            paths.add(localPath);
            FFDCompat.addAutomaticAliases(paths, localPath);
        }
        if (aliases != null) {
            for (String alias : aliases) {
                if (alias == null || alias.isEmpty()) continue;
                paths.add(alias);
                FFDCompat.addAutomaticAliases(paths, alias);
            }
        }
        return paths.toArray(new String[0]);
    }

    private static void addAutomaticAliases(Set<String> paths, String path) {
        if ("big_dripleaf_waterlogged".equals(path)) {
            paths.add("big_dripleaf");
        } else if ("kelp_young".equals(path) || "kelp_plant".equals(path)) {
            paths.add("kelp");
        } else if ("tall_seagrass".equals(path)) {
            paths.add("seagrass");
        } else if ("turtle_scute".equals(path)) {
            paths.add("scute");
        } else if ("iron_chain".equals(path)) {
            paths.add("chain");
        } else if ("music_disc_otherside".equals(path)) {
            paths.add("record_otherside");
        } else if ("deepslate_bricks".equals(path)) {
            paths.add("deepslate_brick");
        } else if ("cracked_deepslate_bricks".equals(path)) {
            paths.add("cracked_deepslate_brick");
        } else if ("deepslate_tiles".equals(path)) {
            paths.add("deepslate_tile");
        } else if ("cracked_deepslate_tiles".equals(path)) {
            paths.add("cracked_deepslate_tile");
        }
    }

    private static ProviderSet blocks(String name, String namespace, String ... paths) {
        return FFDCompat.content(name, FFDCompat.ids(namespace, paths), null, null);
    }

    private static ProviderSet stoneDecorProvider() {
        String[] families;
        LinkedHashSet<String> paths = new LinkedHashSet<String>();
        Collections.addAll(paths, "smooth_stone", "smooth_sandstone", "smooth_red_sandstone", "smooth_quartz");
        for (String family : families = new String[]{"polished_granite", "smooth_red_sandstone", "mossy_stone_brick", "polished_diorite", "mossy_cobblestone", "end_stone_brick", "stone", "smooth_sandstone", "smooth_quartz", "granite", "andesite", "red_nether_brick", "polished_andesite", "diorite", "cut_sandstone", "cut_red_sandstone"}) {
            if (!family.startsWith("cut_")) {
                paths.add(family + "_stairs");
            }
            paths.add(family + "_slab");
            paths.add(family + "_double_slab");
        }
        for (String family : new String[]{"brick", "prismarine", "red_sandstone", "mossy_stone_brick", "granite", "stone_brick", "nether_brick", "andesite", "red_nether_brick", "sandstone", "end_stone_brick", "diorite"}) {
            paths.add(family + "_wall");
        }
        ContentVariant[] aliases = new ContentVariant[]{FFDCompat.variant("mossy_cobblestone_slab", "futuremc", "mossy_stone_slab", 0), FFDCompat.variant("mossy_cobblestone_double_slab", "futuremc", "mossy_stone_double_slab", 0)};
        return FFDCompat.content("Future MC", FFDCompat.ids("futuremc", paths.toArray(new String[0])), null, null, aliases, aliases);
    }

    private static ProviderSet items(String name, String namespace, String ... paths) {
        return FFDCompat.content(name, null, FFDCompat.ids(namespace, paths), null);
    }

    private static ProviderSet entities(String name, String namespace, String ... paths) {
        return FFDCompat.content(name, null, null, FFDCompat.ids(namespace, paths));
    }

    private static ProviderSet content(String name, String[] blocks, String[] items, String[] entities) {
        return new ProviderSet(name, blocks, items, entities);
    }

    private static ProviderSet content(String name, String[] blocks, String[] items, String[] entities, ContentVariant[] blockVariants, ContentVariant[] itemVariants) {
        return new ProviderSet(name, blocks, items, entities, blockVariants, itemVariants);
    }

    private static ProviderSet contentWithLocalPaths(String name, String[] blocks, String[] items, String[] entities, ContentVariant[] blockVariants, ContentVariant[] itemVariants, String ... localPaths) {
        return new ProviderSet(name, blocks, items, entities, blockVariants, itemVariants, false, localPaths);
    }

    private static ContentVariant variant(String path, String namespace, String registryPath, int metadata) {
        return new ContentVariant(path, namespace + ':' + registryPath, metadata);
    }

    private static ContentVariant oceanicExpanseFishBucket(String entityPath) {
        return new ContentVariant(entityPath + "_bucket", "oe:spawn_bucket", 0, "oe:" + entityPath);
    }

    private static ProviderSet oceanicExpanseCoral() {
        String[] localNames = new String[]{"tube", "brain", "bubble", "fire", "horn"};
        String[] externalNames = new String[]{"blue", "pink", "purple", "red", "yellow"};
        ContentVariant[] blocks = new ContentVariant[localNames.length * 8];
        ContentVariant[] items = new ContentVariant[localNames.length * 6];
        for (int index = 0; index < localNames.length; ++index) {
            String local = localNames[index];
            String external = externalNames[index];
            int blockOffset = index * 8;
            blocks[blockOffset] = FFDCompat.variant(local + "_coral_block", "oe", external + "_coral_block", 0);
            blocks[blockOffset + 1] = FFDCompat.variant("dead_" + local + "_coral_block", "oe", external + "_coral_block_dead", 0);
            blocks[blockOffset + 2] = FFDCompat.variant(local + "_coral", "oe", external + "_coral", 0);
            blocks[blockOffset + 3] = FFDCompat.variant("dead_" + local + "_coral", "oe", external + "_coral_dead", 0);
            blocks[blockOffset + 4] = FFDCompat.variant(local + "_coral_fan", "oe", external + "_coral_fan", 0);
            blocks[blockOffset + 5] = FFDCompat.variant("dead_" + local + "_coral_fan", "oe", external + "_coral_fan_dead", 0);
            blocks[blockOffset + 6] = FFDCompat.variant(local + "_coral_wall_fan", "oe", external + "_coral_fan", 0);
            blocks[blockOffset + 7] = FFDCompat.variant("dead_" + local + "_coral_wall_fan", "oe", external + "_coral_fan_dead", 0);
            int itemOffset = index * 6;
            System.arraycopy(blocks, blockOffset, items, itemOffset, 6);
        }
        return FFDCompat.content("Oceanic Expanse", null, null, null, blocks, items);
    }

    private static ProviderSet oceanicExpanseAquaticDecor() {
        return FFDCompat.contentWithLocalPaths("Oceanic Expanse", FFDCompat.ids("oe", "blue_ice", "conduit"), FFDCompat.ids("oe", "blue_ice", "conduit", "nautilus_shell", "heart_of_the_sea"), null, null, null, "blue_ice", "conduit", "conduit_power", "nautilus_shell", "heart_of_the_sea");
    }

    private static ProviderSet depthsUpdateDeepslate() {
        ContentVariant[] blocks = new ContentVariant[]{FFDCompat.variant("cobbled_deepslate_slab", "depthsupdate", "deepslate_slab_half", 0), FFDCompat.variant("cobbled_deepslate_double_slab", "depthsupdate", "deepslate_slab_double", 0), FFDCompat.variant("polished_deepslate_slab", "depthsupdate", "deepslate_slab_half", 1), FFDCompat.variant("polished_deepslate_double_slab", "depthsupdate", "deepslate_slab_double", 1), FFDCompat.variant("deepslate_brick_slab", "depthsupdate", "deepslate_slab_half", 2), FFDCompat.variant("deepslate_brick_double_slab", "depthsupdate", "deepslate_slab_double", 2), FFDCompat.variant("deepslate_tile_slab", "depthsupdate", "deepslate_slab_half", 3), FFDCompat.variant("deepslate_tile_double_slab", "depthsupdate", "deepslate_slab_double", 3)};
        ContentVariant[] items = new ContentVariant[]{FFDCompat.variant("cobbled_deepslate_slab", "depthsupdate", "deepslate_slab_half", 0), FFDCompat.variant("polished_deepslate_slab", "depthsupdate", "deepslate_slab_half", 1), FFDCompat.variant("deepslate_brick_slab", "depthsupdate", "deepslate_slab_half", 2), FFDCompat.variant("deepslate_tile_slab", "depthsupdate", "deepslate_slab_half", 3)};
        return FFDCompat.content("Depths Update", FFDCompat.ids("depthsupdate", "deepslate", "tuff", "cobbled_deepslate", "polished_deepslate", "deepslate_bricks", "cracked_deepslate_bricks", "deepslate_tiles", "cracked_deepslate_tiles", "chiseled_deepslate", "infested_deepslate", "cobbled_deepslate_stairs", "polished_deepslate_stairs", "deepslate_brick_stairs", "deepslate_tile_stairs", "cobbled_deepslate_wall", "polished_deepslate_wall", "deepslate_brick_wall", "deepslate_tile_wall", "deepslate_coal_ore", "deepslate_iron_ore", "deepslate_gold_ore", "deepslate_redstone_ore", "deepslate_lapis_ore", "deepslate_diamond_ore", "deepslate_emerald_ore"), null, null, blocks, items);
    }

    private static ProviderSet cavesNotCliffsDeepslate() {
        ContentVariant[] blocks = new ContentVariant[]{FFDCompat.variant("cobbled_deepslate_double_slab", "cavesnotcliffs", "cobbled_deepslate_slab_double", 0), FFDCompat.variant("polished_deepslate_double_slab", "cavesnotcliffs", "polished_deepslate_slab_double", 0), FFDCompat.variant("deepslate_brick_double_slab", "cavesnotcliffs", "deepslate_brick_slab_double", 0), FFDCompat.variant("deepslate_tile_double_slab", "cavesnotcliffs", "deepslate_tile_slab_double", 0)};
        return FFDCompat.content("Caves Not Cliffs", FFDCompat.ids("cavesnotcliffs", "deepslate", "tuff", "cobbled_deepslate", "polished_deepslate", "deepslate_bricks", "cracked_deepslate_bricks", "deepslate_tiles", "cracked_deepslate_tiles", "chiseled_deepslate", "infested_deepslate", "cobbled_deepslate_stairs", "polished_deepslate_stairs", "deepslate_brick_stairs", "deepslate_tile_stairs", "cobbled_deepslate_slab", "cobbled_deepslate_slab_double", "polished_deepslate_slab", "polished_deepslate_slab_double", "deepslate_brick_slab", "deepslate_brick_slab_double", "deepslate_tile_slab", "deepslate_tile_slab_double", "cobbled_deepslate_wall", "polished_deepslate_wall", "deepslate_brick_wall", "deepslate_tile_wall", "deepslate_coal_ore", "deepslate_iron_ore", "deepslate_gold_ore", "deepslate_redstone_ore", "deepslate_lapis_ore", "deepslate_diamond_ore", "deepslate_emerald_ore"), null, null, blocks, null);
    }

    private static ProviderSet deeperDepthsDeepslate() {
        ContentVariant[] blocks = new ContentVariant[]{FFDCompat.variant("tuff", "deeperdepths", "stone", 0), FFDCompat.variant("cobbled_deepslate", "deeperdepths", "stone", 6), FFDCompat.variant("chiseled_deepslate", "deeperdepths", "stone", 7), FFDCompat.variant("polished_deepslate", "deeperdepths", "stone", 8), FFDCompat.variant("deepslate_bricks", "deeperdepths", "stone", 9), FFDCompat.variant("cracked_deepslate_bricks", "deeperdepths", "stone", 10), FFDCompat.variant("deepslate_tiles", "deeperdepths", "stone", 11), FFDCompat.variant("cracked_deepslate_tiles", "deeperdepths", "stone", 12), FFDCompat.variant("infested_deepslate", "deeperdepths", "deepslate", 1), FFDCompat.variant("cobbled_deepslate_slab", "deeperdepths", "stone_slab", 3), FFDCompat.variant("cobbled_deepslate_double_slab", "deeperdepths", "double_stone_slab", 3), FFDCompat.variant("polished_deepslate_slab", "deeperdepths", "stone_slab", 4), FFDCompat.variant("polished_deepslate_double_slab", "deeperdepths", "double_stone_slab", 4), FFDCompat.variant("deepslate_brick_slab", "deeperdepths", "stone_slab", 5), FFDCompat.variant("deepslate_brick_double_slab", "deeperdepths", "double_stone_slab", 5), FFDCompat.variant("deepslate_tile_slab", "deeperdepths", "stone_slab", 6), FFDCompat.variant("deepslate_tile_double_slab", "deeperdepths", "double_stone_slab", 6), FFDCompat.variant("cobbled_deepslate_wall", "deeperdepths", "stone_wall", 3), FFDCompat.variant("polished_deepslate_wall", "deeperdepths", "stone_wall", 4), FFDCompat.variant("deepslate_brick_wall", "deeperdepths", "stone_wall", 5), FFDCompat.variant("deepslate_tile_wall", "deeperdepths", "stone_wall", 6)};
        ContentVariant[] items = new ContentVariant[]{FFDCompat.variant("tuff", "deeperdepths", "stone", 0), FFDCompat.variant("cobbled_deepslate", "deeperdepths", "stone", 6), FFDCompat.variant("chiseled_deepslate", "deeperdepths", "stone", 7), FFDCompat.variant("polished_deepslate", "deeperdepths", "stone", 8), FFDCompat.variant("deepslate_bricks", "deeperdepths", "stone", 9), FFDCompat.variant("cracked_deepslate_bricks", "deeperdepths", "stone", 10), FFDCompat.variant("deepslate_tiles", "deeperdepths", "stone", 11), FFDCompat.variant("cracked_deepslate_tiles", "deeperdepths", "stone", 12), FFDCompat.variant("infested_deepslate", "deeperdepths", "deepslate", 1), FFDCompat.variant("cobbled_deepslate_slab", "deeperdepths", "stone_slab", 3), FFDCompat.variant("polished_deepslate_slab", "deeperdepths", "stone_slab", 4), FFDCompat.variant("deepslate_brick_slab", "deeperdepths", "stone_slab", 5), FFDCompat.variant("deepslate_tile_slab", "deeperdepths", "stone_slab", 6), FFDCompat.variant("cobbled_deepslate_wall", "deeperdepths", "stone_wall", 3), FFDCompat.variant("polished_deepslate_wall", "deeperdepths", "stone_wall", 4), FFDCompat.variant("deepslate_brick_wall", "deeperdepths", "stone_wall", 5), FFDCompat.variant("deepslate_tile_wall", "deeperdepths", "stone_wall", 6)};
        return FFDCompat.content("Deeper Depths", FFDCompat.ids("deeperdepths", "deepslate", "cobbled_deepslate_stairs", "polished_deepslate_stairs", "deepslate_brick_stairs", "deepslate_tile_stairs"), null, null, blocks, items);
    }

    private static ProviderSet deeperDepthsAmethyst() {
        ContentVariant[] blocks = new ContentVariant[]{FFDCompat.variant("calcite", "deeperdepths", "stone", 5)};
        ContentVariant[] items = new ContentVariant[]{FFDCompat.variant("calcite", "deeperdepths", "stone", 5), FFDCompat.variant("amethyst_shard", "deeperdepths", "material", 1)};
        return FFDCompat.content("Deeper Depths", FFDCompat.ids("deeperdepths", "amethyst_block", "budding_amethyst", "small_amethyst_bud", "medium_amethyst_bud", "large_amethyst_bud", "amethyst_cluster", "tinted_glass"), null, null, blocks, items);
    }

    private static ProviderSet futureDecorationAzalea() {
        ContentVariant[] variants = new ContentVariant[]{FFDCompat.variant("flowering_azalea", "fd", "azalea", 1)};
        return FFDCompat.content("Future Decoration", FFDCompat.ids("fd", "azalea", "azalea_leaves", "flowering_azalea_leaves"), null, null, variants, variants);
    }

    private static ProviderSet futureDecorationAmethyst() {
        ContentVariant[] blocks = new ContentVariant[]{FFDCompat.variant("budding_amethyst", "fd", "amethyst_budding", 0), FFDCompat.variant("small_amethyst_bud", "fd", "amethyst_small_bud", 0), FFDCompat.variant("medium_amethyst_bud", "fd", "amethyst_medium_bud", 0), FFDCompat.variant("large_amethyst_bud", "fd", "amethyst_large_bud", 0), FFDCompat.variant("calcite", "fd", "rock_block", 6), FFDCompat.variant("smooth_basalt", "fd", "rock_block", 7)};
        ContentVariant[] items = new ContentVariant[]{FFDCompat.variant("budding_amethyst", "fd", "amethyst_budding", 0), FFDCompat.variant("small_amethyst_bud", "fd", "amethyst_small_bud", 0), FFDCompat.variant("medium_amethyst_bud", "fd", "amethyst_medium_bud", 0), FFDCompat.variant("large_amethyst_bud", "fd", "amethyst_large_bud", 0), FFDCompat.variant("calcite", "fd", "rock_block", 6), FFDCompat.variant("smooth_basalt", "fd", "rock_block", 7), FFDCompat.variant("amethyst_shard", "fd", "crystal_shard", 0)};
        return FFDCompat.content("Future Decoration", FFDCompat.ids("fd", "amethyst_block", "amethyst_cluster", "tinted_glass"), null, null, blocks, items);
    }

    private static ProviderSet futureDecorationDeepslate() {
        ContentVariant[] variants = new ContentVariant[]{FFDCompat.variant("cobbled_deepslate", "fd", "deepslate_rock", 0), FFDCompat.variant("polished_deepslate", "fd", "deepslate_rock", 1), FFDCompat.variant("deepslate_bricks", "fd", "deepslate_rock", 2), FFDCompat.variant("deepslate_tiles", "fd", "deepslate_rock", 3), FFDCompat.variant("chiseled_deepslate", "fd", "deepslate_rock", 4), FFDCompat.variant("cracked_deepslate_bricks", "fd", "deepslate_rock", 5), FFDCompat.variant("cracked_deepslate_tiles", "fd", "deepslate_rock", 6), FFDCompat.variant("tuff", "fd", "rock_block", 8), FFDCompat.variant("deepslate_brick_stairs", "fd", "deepslate_bricks_stairs", 0), FFDCompat.variant("deepslate_tile_stairs", "fd", "deepslate_tiles_stairs", 0), FFDCompat.variant("cobbled_deepslate_double_slab", "fd", "cobbled_deepslate_slab_double", 0), FFDCompat.variant("polished_deepslate_double_slab", "fd", "polished_deepslate_slab_double", 0), FFDCompat.variant("deepslate_brick_slab", "fd", "deepslate_bricks_slab", 0), FFDCompat.variant("deepslate_brick_double_slab", "fd", "deepslate_bricks_slab_double", 0), FFDCompat.variant("deepslate_tile_slab", "fd", "deepslate_tiles_slab", 0), FFDCompat.variant("deepslate_tile_double_slab", "fd", "deepslate_tiles_slab_double", 0), FFDCompat.variant("cobbled_deepslate_wall", "fd", "stone_wall", 5), FFDCompat.variant("polished_deepslate_wall", "fd", "stonebrick_wall", 10), FFDCompat.variant("deepslate_brick_wall", "fd", "stonebrick_wall", 11), FFDCompat.variant("deepslate_tile_wall", "fd", "stonebrick_wall", 12), FFDCompat.variant("deepslate_iron_ore", "fd", "ore", 0), FFDCompat.variant("deepslate_gold_ore", "fd", "ore", 1), FFDCompat.variant("deepslate_coal_ore", "fd", "ore", 3), FFDCompat.variant("deepslate_lapis_ore", "fd", "ore", 4), FFDCompat.variant("deepslate_diamond_ore", "fd", "ore", 5), FFDCompat.variant("deepslate_emerald_ore", "fd", "ore", 6)};
        return FFDCompat.content("Future Decoration", FFDCompat.ids("fd", "deepslate", "cobbled_deepslate_stairs", "polished_deepslate_stairs", "cobbled_deepslate_slab", "cobbled_deepslate_slab_double", "polished_deepslate_slab", "polished_deepslate_slab_double", "deepslate_redstone_ore"), null, null, variants, variants);
    }

    private static ProviderSet futureDecorationRawOre() {
        ContentVariant[] blocks = new ContentVariant[]{FFDCompat.variant("raw_iron_block", "fd", "raw_ore_block", 0), FFDCompat.variant("raw_gold_block", "fd", "raw_ore_block", 1)};
        ContentVariant[] items = new ContentVariant[]{FFDCompat.variant("raw_iron", "fd", "raw_ore", 0), FFDCompat.variant("raw_gold", "fd", "raw_ore", 1), FFDCompat.variant("raw_iron_block", "fd", "raw_ore_block", 0), FFDCompat.variant("raw_gold_block", "fd", "raw_ore_block", 1)};
        return FFDCompat.content("Future Decoration", null, null, null, blocks, items);
    }

    private static ProviderSet futureDecorationCopper() {
        ContentVariant[] blocks = new ContentVariant[]{FFDCompat.variant("deepslate_copper_ore", "fd", "ore", 2), FFDCompat.variant("raw_copper_block", "fd", "raw_ore_block", 2)};
        ContentVariant[] items = new ContentVariant[]{FFDCompat.variant("deepslate_copper_ore", "fd", "ore", 2), FFDCompat.variant("raw_copper", "fd", "raw_ore", 2), FFDCompat.variant("raw_copper_block", "fd", "raw_ore_block", 2)};
        return FFDCompat.content("Future Decoration", FFDCompat.ids("fd", "copper_ore", "copper_block"), FFDCompat.ids("fd", "copper_ingot"), null, blocks, items);
    }

    private static ProviderSet deeperDepthsCopper() {
        ContentVariant[] blocks = new ContentVariant[]{FFDCompat.variant("copper_block", "deeperdepths", "copper_block", 0), FFDCompat.variant("exposed_copper", "deeperdepths", "copper_block", 1), FFDCompat.variant("weathered_copper", "deeperdepths", "copper_block", 2), FFDCompat.variant("oxidized_copper", "deeperdepths", "copper_block", 3), FFDCompat.variant("waxed_copper_block", "deeperdepths", "copper_block", 4), FFDCompat.variant("waxed_exposed_copper", "deeperdepths", "copper_block", 5), FFDCompat.variant("waxed_weathered_copper", "deeperdepths", "copper_block", 6), FFDCompat.variant("waxed_oxidized_copper", "deeperdepths", "copper_block", 7), FFDCompat.variant("cut_copper", "deeperdepths", "cut_copper", 0), FFDCompat.variant("exposed_cut_copper", "deeperdepths", "cut_copper", 1), FFDCompat.variant("weathered_cut_copper", "deeperdepths", "cut_copper", 2), FFDCompat.variant("oxidized_cut_copper", "deeperdepths", "cut_copper", 3), FFDCompat.variant("waxed_cut_copper", "deeperdepths", "cut_copper", 4), FFDCompat.variant("waxed_exposed_cut_copper", "deeperdepths", "cut_copper", 5), FFDCompat.variant("waxed_weathered_cut_copper", "deeperdepths", "cut_copper", 6), FFDCompat.variant("waxed_oxidized_cut_copper", "deeperdepths", "cut_copper", 7), FFDCompat.variant("cut_copper_slab", "deeperdepths", "cut_copper_slab", 0), FFDCompat.variant("exposed_cut_copper_slab", "deeperdepths", "cut_copper_slab", 1), FFDCompat.variant("weathered_cut_copper_slab", "deeperdepths", "cut_copper_slab", 2), FFDCompat.variant("oxidized_cut_copper_slab", "deeperdepths", "cut_copper_slab", 3), FFDCompat.variant("waxed_cut_copper_slab", "deeperdepths", "cut_copper_slab", 4), FFDCompat.variant("waxed_exposed_cut_copper_slab", "deeperdepths", "cut_copper_slab", 5), FFDCompat.variant("waxed_weathered_cut_copper_slab", "deeperdepths", "cut_copper_slab", 6), FFDCompat.variant("waxed_oxidized_cut_copper_slab", "deeperdepths", "cut_copper_slab", 7), FFDCompat.variant("cut_copper_double_slab", "deeperdepths", "double_cut_copper_slab", 0), FFDCompat.variant("exposed_cut_copper_double_slab", "deeperdepths", "double_cut_copper_slab", 1), FFDCompat.variant("weathered_cut_copper_double_slab", "deeperdepths", "double_cut_copper_slab", 2), FFDCompat.variant("oxidized_cut_copper_double_slab", "deeperdepths", "double_cut_copper_slab", 3), FFDCompat.variant("waxed_cut_copper_double_slab", "deeperdepths", "double_cut_copper_slab", 4), FFDCompat.variant("waxed_exposed_cut_copper_double_slab", "deeperdepths", "double_cut_copper_slab", 5), FFDCompat.variant("waxed_weathered_cut_copper_double_slab", "deeperdepths", "double_cut_copper_slab", 6), FFDCompat.variant("waxed_oxidized_cut_copper_double_slab", "deeperdepths", "double_cut_copper_slab", 7)};
        ContentVariant[] items = new ContentVariant[]{FFDCompat.variant("copper_block", "deeperdepths", "copper_block", 0), FFDCompat.variant("exposed_copper", "deeperdepths", "copper_block", 1), FFDCompat.variant("weathered_copper", "deeperdepths", "copper_block", 2), FFDCompat.variant("oxidized_copper", "deeperdepths", "copper_block", 3), FFDCompat.variant("waxed_copper_block", "deeperdepths", "copper_block", 4), FFDCompat.variant("waxed_exposed_copper", "deeperdepths", "copper_block", 5), FFDCompat.variant("waxed_weathered_copper", "deeperdepths", "copper_block", 6), FFDCompat.variant("waxed_oxidized_copper", "deeperdepths", "copper_block", 7), FFDCompat.variant("cut_copper", "deeperdepths", "cut_copper", 0), FFDCompat.variant("exposed_cut_copper", "deeperdepths", "cut_copper", 1), FFDCompat.variant("weathered_cut_copper", "deeperdepths", "cut_copper", 2), FFDCompat.variant("oxidized_cut_copper", "deeperdepths", "cut_copper", 3), FFDCompat.variant("waxed_cut_copper", "deeperdepths", "cut_copper", 4), FFDCompat.variant("waxed_exposed_cut_copper", "deeperdepths", "cut_copper", 5), FFDCompat.variant("waxed_weathered_cut_copper", "deeperdepths", "cut_copper", 6), FFDCompat.variant("waxed_oxidized_cut_copper", "deeperdepths", "cut_copper", 7), FFDCompat.variant("cut_copper_slab", "deeperdepths", "cut_copper_slab", 0), FFDCompat.variant("exposed_cut_copper_slab", "deeperdepths", "cut_copper_slab", 1), FFDCompat.variant("weathered_cut_copper_slab", "deeperdepths", "cut_copper_slab", 2), FFDCompat.variant("oxidized_cut_copper_slab", "deeperdepths", "cut_copper_slab", 3), FFDCompat.variant("waxed_cut_copper_slab", "deeperdepths", "cut_copper_slab", 4), FFDCompat.variant("waxed_exposed_cut_copper_slab", "deeperdepths", "cut_copper_slab", 5), FFDCompat.variant("waxed_weathered_cut_copper_slab", "deeperdepths", "cut_copper_slab", 6), FFDCompat.variant("waxed_oxidized_cut_copper_slab", "deeperdepths", "cut_copper_slab", 7), FFDCompat.variant("copper_ingot", "deeperdepths", "material", 0)};
        return FFDCompat.content("Deeper Depths", FFDCompat.ids("deeperdepths", "copper_ore", "cut_copper_stairs", "exposed_cut_copper_stairs", "weathered_cut_copper_stairs", "oxidized_cut_copper_stairs", "waxed_cut_copper_stairs", "waxed_exposed_cut_copper_stairs", "waxed_weathered_cut_copper_stairs", "waxed_oxidized_cut_copper_stairs", "lightning_rod", "exposed_lightning_rod", "weathered_lightning_rod", "oxidized_lightning_rod", "waxed_lightning_rod", "waxed_exposed_lightning_rod", "waxed_weathered_lightning_rod", "waxed_oxidized_lightning_rod"), null, null, blocks, items);
    }

    private static ProviderSet copper(String name, String namespace) {
        return FFDCompat.copper(name, namespace, null);
    }

    private static ProviderSet copper(String name, String namespace, ContentVariant[] blockVariants) {
        return FFDCompat.content(name, FFDCompat.ids(namespace, "copper_ore", "raw_copper_block", "copper_block", "exposed_copper", "weathered_copper", "oxidized_copper", "cut_copper", "exposed_cut_copper", "weathered_cut_copper", "oxidized_cut_copper", "cut_copper_stairs", "exposed_cut_copper_stairs", "weathered_cut_copper_stairs", "oxidized_cut_copper_stairs", "cut_copper_slab", "exposed_cut_copper_slab", "weathered_cut_copper_slab", "oxidized_cut_copper_slab", "waxed_copper_block", "waxed_exposed_copper", "waxed_weathered_copper", "waxed_oxidized_copper", "waxed_cut_copper", "waxed_exposed_cut_copper", "waxed_weathered_cut_copper", "waxed_oxidized_cut_copper", "lightning_rod"), null, null, blockVariants, null);
    }

    private static ProviderSet cavesNotCliffsCopper() {
        ContentVariant[] blocks = new ContentVariant[]{FFDCompat.variant("cut_copper_double_slab", "cavesnotcliffs", "cut_copper_slab_double", 0), FFDCompat.variant("exposed_cut_copper_double_slab", "cavesnotcliffs", "exposed_cut_copper_slab_double", 0), FFDCompat.variant("weathered_cut_copper_double_slab", "cavesnotcliffs", "weathered_cut_copper_slab_double", 0), FFDCompat.variant("oxidized_cut_copper_double_slab", "cavesnotcliffs", "oxidized_cut_copper_slab_double", 0), FFDCompat.variant("waxed_cut_copper_double_slab", "cavesnotcliffs", "waxed_cut_copper_slab_double", 0), FFDCompat.variant("waxed_exposed_cut_copper_double_slab", "cavesnotcliffs", "waxed_exposed_cut_copper_slab_double", 0), FFDCompat.variant("waxed_weathered_cut_copper_double_slab", "cavesnotcliffs", "waxed_weathered_cut_copper_slab_double", 0), FFDCompat.variant("waxed_oxidized_cut_copper_double_slab", "cavesnotcliffs", "waxed_oxidized_cut_copper_slab_double", 0)};
        return FFDCompat.copper("Caves Not Cliffs", "cavesnotcliffs", blocks);
    }

    private static ProviderSet candles(String name, String namespace) {
        return FFDCompat.blocks(name, namespace, "candle", "white_candle", "orange_candle", "magenta_candle", "light_blue_candle", "yellow_candle", "lime_candle", "pink_candle", "gray_candle", "light_gray_candle", "cyan_candle", "purple_candle", "blue_candle", "brown_candle", "green_candle", "red_candle", "black_candle", "candle_cake", "white_candle_cake", "orange_candle_cake", "magenta_candle_cake", "light_blue_candle_cake", "yellow_candle_cake", "lime_candle_cake", "pink_candle_cake", "gray_candle_cake", "light_gray_candle_cake", "cyan_candle_cake", "purple_candle_cake", "blue_candle_cake", "brown_candle_cake", "green_candle_cake", "red_candle_cake", "black_candle_cake");
    }

    private static ProviderSet netherPlants(String name, String namespace, boolean crimson) {
        return crimson ? FFDCompat.blocks(name, namespace, "crimson_nylium", "crimson_fungus", "crimson_roots", "potted_crimson_fungus", "potted_crimson_roots", "weeping_vines", "weeping_vines_plant") : FFDCompat.blocks(name, namespace, "warped_nylium", "warped_fungus", "warped_roots", "potted_warped_fungus", "potted_warped_roots", "nether_sprouts", "twisting_vines", "twisting_vines_plant");
    }

    private static ProviderSet netherWood(String name, String namespace, boolean crimson) {
        String prefix = crimson ? "crimson" : "warped";
        return FFDCompat.blocks(name, namespace, prefix + "_stem", "stripped_" + prefix + "_stem", prefix + "_hyphae", "stripped_" + prefix + "_hyphae", prefix + "_planks", prefix + "_stairs", prefix + "_slab", prefix + "_fence", prefix + "_fence_gate", prefix + "_door", prefix + "_trapdoor", prefix + "_button", prefix + "_pressure_plate", "shroomlight");
    }

    private static ProviderSet netherBackportPlants(boolean crimson) {
        ContentVariant[] contentVariantArray;
        if (crimson) {
            ContentVariant[] contentVariantArray2 = new ContentVariant[7];
            contentVariantArray2[0] = FFDCompat.variant("crimson_nylium", "nb", "crimson_grass", 0);
            contentVariantArray2[1] = FFDCompat.variant("crimson_fungus", "nb", "crimson_fungus", 0);
            contentVariantArray2[2] = FFDCompat.variant("crimson_roots", "nb", "crimson_roots", 0);
            contentVariantArray2[3] = FFDCompat.variant("potted_crimson_fungus", "nb", "potted_crimson_fungus", 0);
            contentVariantArray2[4] = FFDCompat.variant("potted_crimson_roots", "nb", "potted_crimson_roots", 0);
            contentVariantArray2[5] = FFDCompat.variant("weeping_vines", "nb", "crimson_vine", 0);
            contentVariantArray = contentVariantArray2;
            contentVariantArray2[6] = FFDCompat.variant("weeping_vines_plant", "nb", "crimson_vine", 0);
        } else {
            ContentVariant[] contentVariantArray3 = new ContentVariant[8];
            contentVariantArray3[0] = FFDCompat.variant("warped_nylium", "nb", "warped_grass", 0);
            contentVariantArray3[1] = FFDCompat.variant("warped_fungus", "nb", "warped_fungus", 0);
            contentVariantArray3[2] = FFDCompat.variant("warped_roots", "nb", "warped_roots", 0);
            contentVariantArray3[3] = FFDCompat.variant("potted_warped_fungus", "nb", "potted_warped_fungus", 0);
            contentVariantArray3[4] = FFDCompat.variant("potted_warped_roots", "nb", "potted_warped_roots", 0);
            contentVariantArray3[5] = FFDCompat.variant("nether_sprouts", "nb", "warped_sprout", 0);
            contentVariantArray3[6] = FFDCompat.variant("twisting_vines", "nb", "warped_vine", 0);
            contentVariantArray = contentVariantArray3;
            contentVariantArray3[7] = FFDCompat.variant("twisting_vines_plant", "nb", "warped_vine", 0);
        }
        ContentVariant[] variants = contentVariantArray;
        return FFDCompat.content("Unseens Nether Backport", null, null, null, variants, variants);
    }

    private static ProviderSet rawOreProvider() {
        String[] blocks = new String[FFDRawOres.NAMES.length];
        String[] items = new String[FFDRawOres.NAMES.length * 2];
        String[] localPaths = new String[FFDRawOres.NAMES.length * 2];
        for (int i = 0; i < FFDRawOres.NAMES.length; ++i) {
            blocks[i] = FFDRawOres.externalRawBlockName(FFDRawOres.NAMES[i]);
            items[i] = FFDRawOres.rawItemName(FFDRawOres.NAMES[i]);
            items[FFDRawOres.NAMES.length + i] = FFDRawOres.externalRawBlockName(FFDRawOres.NAMES[i]);
            localPaths[i] = FFDRawOres.rawItemName(FFDRawOres.NAMES[i]);
            localPaths[FFDRawOres.NAMES.length + i] = FFDRawOres.rawBlockName(FFDRawOres.NAMES[i]);
        }
        return new ProviderSet("Raw Ore", FFDCompat.ids("suikerawore", blocks), FFDCompat.ids("suikerawore", items), null, null, null, true, localPaths);
    }

    private static ProviderSet netherBackportChain() {
        ContentVariant[] variants = new ContentVariant[]{FFDCompat.variant("iron_chain", "nb", "chain_block", 0)};
        return FFDCompat.content("Unseens Nether Backport", null, null, null, variants, variants);
    }

    private static ProviderSet netherizedChain() {
        ContentVariant[] variants = new ContentVariant[]{FFDCompat.variant("iron_chain", "netherized", "chain", 0)};
        return FFDCompat.content("Netherized", null, null, null, variants, variants);
    }

    private static ProviderSet netherizedPlants(boolean crimson) {
        ContentVariant[] contentVariantArray;
        if (crimson) {
            ContentVariant[] contentVariantArray2 = new ContentVariant[5];
            contentVariantArray2[0] = FFDCompat.variant("crimson_nylium", "netherized", "crimson_nylium", 0);
            contentVariantArray2[1] = FFDCompat.variant("crimson_fungus", "netherized", "crimson_fungus", 0);
            contentVariantArray2[2] = FFDCompat.variant("crimson_roots", "netherized", "crimson_roots", 0);
            contentVariantArray2[3] = FFDCompat.variant("weeping_vines", "netherized", "weeping_vines", 0);
            contentVariantArray = contentVariantArray2;
            contentVariantArray2[4] = FFDCompat.variant("weeping_vines_plant", "netherized", "weeping_vines", 0);
        } else {
            ContentVariant[] contentVariantArray3 = new ContentVariant[6];
            contentVariantArray3[0] = FFDCompat.variant("warped_nylium", "netherized", "warped_nylium", 0);
            contentVariantArray3[1] = FFDCompat.variant("warped_fungus", "netherized", "warped_fungus", 0);
            contentVariantArray3[2] = FFDCompat.variant("warped_roots", "netherized", "warped_roots", 0);
            contentVariantArray3[3] = FFDCompat.variant("nether_sprouts", "netherized", "warped_sprouts", 0);
            contentVariantArray3[4] = FFDCompat.variant("twisting_vines", "netherized", "twisting_vines", 0);
            contentVariantArray = contentVariantArray3;
            contentVariantArray3[5] = FFDCompat.variant("twisting_vines_plant", "netherized", "twisting_vines", 0);
        }
        ContentVariant[] variants = contentVariantArray;
        return FFDCompat.content("Netherized", null, null, null, variants, variants);
    }

    private static ProviderSet netherizedWood(boolean crimson) {
        String prefix = crimson ? "crimson" : "warped";
        ContentVariant[] variants = new ContentVariant[]{FFDCompat.variant(prefix + "_stem", "netherized", prefix + "_stem", 0), FFDCompat.variant(prefix + "_planks", "netherized", prefix + "_planks", 0), FFDCompat.variant(prefix + "_stairs", "netherized", prefix + "_stairs", 0), FFDCompat.variant(prefix + "_slab", "netherized", prefix + "_slab", 0), FFDCompat.variant(prefix + "_double_slab", "netherized", prefix + "_slab_double", 0), FFDCompat.variant(prefix + "_fence", "netherized", prefix + "_fence", 0), FFDCompat.variant(prefix + "_fence_gate", "netherized", prefix + "_fence_gate", 0), FFDCompat.variant(prefix + "_door", "netherized", prefix + "_door", 0), FFDCompat.variant("shroomlight", "netherized", "shroomlight", 0)};
        if (!crimson) {
            ContentVariant[] expanded = new ContentVariant[variants.length + 1];
            System.arraycopy(variants, 0, expanded, 0, variants.length);
            expanded[variants.length] = FFDCompat.variant("warped_wart_block", "netherized", "warped_wart_block", 0);
            variants = expanded;
        }
        return FFDCompat.content("Netherized", null, null, null, variants, variants);
    }

    private static ProviderSet netherBackportWood(boolean crimson) {
        String prefix = crimson ? "crimson" : "warped";
        ContentVariant[] variants = new ContentVariant[]{FFDCompat.variant(prefix + "_stem", "nb", prefix + "_stem", 0), FFDCompat.variant(prefix + "_hyphae", "nb", prefix + "_hyphae", 0), FFDCompat.variant(prefix + "_planks", "nb", prefix + "_planks", 0), FFDCompat.variant(prefix + "_stairs", "nb", prefix + "_stairs", 0), FFDCompat.variant(prefix + "_slab", "nb", prefix + "_slab_half", 0), FFDCompat.variant(prefix + "_double_slab", "nb", prefix + "_slab_double", 0), FFDCompat.variant(prefix + "_fence", "nb", prefix + "_fence", 0), FFDCompat.variant(prefix + "_fence_gate", "nb", prefix + "_gate", 0), FFDCompat.variant(prefix + "_door", "nb", prefix + "_door", 0), FFDCompat.variant(prefix + "_trapdoor", "nb", prefix + "_trapdoor", 0), FFDCompat.variant("shroomlight", "nb", "shroom_light", 0)};
        if (!crimson) {
            ContentVariant[] expanded = new ContentVariant[variants.length + 1];
            System.arraycopy(variants, 0, expanded, 0, variants.length);
            expanded[variants.length] = FFDCompat.variant("warped_wart_block", "nb", "warped_wart_block", 0);
            variants = expanded;
        }
        return FFDCompat.content("Unseens Nether Backport", null, null, null, variants, variants);
    }

    private static String[] ids(String namespace, String ... paths) {
        String[] result = new String[paths.length];
        for (int index = 0; index < paths.length; ++index) {
            result[index] = namespace + ":" + paths[index];
        }
        return result;
    }

    public static String[] defaultAutoCompatibilityToggles() {
        LinkedHashSet<String> entries = new LinkedHashSet<String>();
        for (Feature feature : Feature.values()) {
            for (ProviderSet provider : feature.providers) {
                provider.addDefaultEntries(entries);
            }
        }
        for (String string : FFDRawOres.NAMES) {
            entries.add(FFDRawOres.rawItemName(string) + "@suikerawore=true");
            entries.add(FFDRawOres.rawBlockName(string) + "@suikerawore=true");
        }
        entries.add("slow_falling@phantoms=true");
        entries.add("crimson_forest@nb=true");
        entries.add("warped_forest@nb=true");
        entries.add("crimson_forest@netherized=true");
        entries.add("warped_forest@netherized=true");
        entries.add("shipwreck@oe=true");
        return entries.toArray(new String[0]);
    }

    public static boolean shouldGenerateShipwreck() {
        if (!Loader.isModLoaded((String)"oe") || !FFDConfig.isAutoCompatibilityEnabled("shipwreck", "oe")) {
            return true;
        }
        boolean external = FFDCompat.isOceanicExpanseShipwreckEnabled();
        if (FFDConfig.logAutoCompatibilityDecisions && LOGGED_CONTENT.add("OCEAN_STRUCTURE:worldgen:shipwreck")) {
            LOGGER.info("AUTO ocean structure shipwreck: {}", (Object)(external ? "yielding to Oceanic Expanse" : "using Farmer's Future Delight"));
        }
        return !external;
    }

    private static boolean isOceanicExpanseShipwreckEnabled() {
        try {
            Class<?> configClass = Class.forName("com.sirsquidly.oe.util.handlers.ConfigHandler", true, FFDCompat.class.getClassLoader());
            Object worldGen = configClass.getField("worldGen").get(null);
            Object shipwreck = worldGen.getClass().getField("shipwreck").get(worldGen);
            return shipwreck.getClass().getField("enableShipwrecks").getBoolean(shipwreck);
        }
        catch (Throwable ignored) {
            return false;
        }
    }

    private static IBlockState findRegisteredBlockVariant(ContentVariant[] variants, String ... paths) {
        if (variants == null) {
            return null;
        }
        for (ContentVariant variant : variants) {
            if (!FFDCompat.containsPath(paths, variant.path)) continue;
            ResourceLocation key = new ResourceLocation(variant.registryName);
            Block block = (Block)ForgeRegistries.BLOCKS.getValue(key);
            if (block == null) {
                block = FFDCompat.findPendingBlock(key);
            }
            if (block == null || !key.equals((Object)block.getRegistryName())) continue;
            return block.func_176203_a(variant.metadata);
        }
        return null;
    }

    private static ItemStack findRegisteredItemVariant(ContentVariant[] variants, String ... paths) {
        if (variants == null) {
            return ItemStack.field_190927_a;
        }
        for (ContentVariant variant : variants) {
            if (!FFDCompat.containsPath(paths, variant.path)) continue;
            ResourceLocation key = new ResourceLocation(variant.registryName);
            Item item = (Item)ForgeRegistries.ITEMS.getValue(key);
            if (item == null) {
                item = FFDCompat.findPendingItem(key);
            }
            if (item == null || !key.equals((Object)item.getRegistryName())) continue;
            ItemStack stack = new ItemStack(item, 1, variant.metadata);
            if (variant.entityRegistryName != null) {
                ResourceLocation entityKey = new ResourceLocation(variant.entityRegistryName);
                if (!(item instanceof ItemMonsterPlacer) || !ForgeRegistries.ENTITIES.containsKey(entityKey)) continue;
                ItemMonsterPlacer.func_185078_a((ItemStack)stack, (ResourceLocation)entityKey);
            }
            return stack;
        }
        return ItemStack.field_190927_a;
    }

    private static Block findRegisteredBlock(String[] ids, String ... paths) {
        if (ids == null) {
            return null;
        }
        for (String id : ids) {
            ResourceLocation key = new ResourceLocation(id);
            if (!FFDCompat.containsPath(paths, key.func_110623_a())) continue;
            Block block = (Block)ForgeRegistries.BLOCKS.getValue(key);
            if (block == null) {
                block = FFDCompat.findPendingBlock(key);
            }
            if (block == null || !key.equals((Object)block.getRegistryName())) continue;
            return block;
        }
        return null;
    }

    private static Block findRegisteredBlock(String namespace, String ... paths) {
        if (namespace == null) {
            return null;
        }
        for (String path : paths) {
            ResourceLocation key = new ResourceLocation(namespace, path);
            Block block = (Block)ForgeRegistries.BLOCKS.getValue(key);
            if (block == null) {
                block = FFDCompat.findPendingBlock(key);
            }
            if (block == null || !key.equals((Object)block.getRegistryName())) continue;
            return block;
        }
        return null;
    }

    private static Item findRegisteredItem(String[] ids, String ... paths) {
        if (ids == null) {
            return null;
        }
        for (String id : ids) {
            ResourceLocation key = new ResourceLocation(id);
            if (!FFDCompat.containsPath(paths, key.func_110623_a())) continue;
            Item item = (Item)ForgeRegistries.ITEMS.getValue(key);
            if (item == null) {
                item = FFDCompat.findPendingItem(key);
            }
            if (item == null || !key.equals((Object)item.getRegistryName())) continue;
            return item;
        }
        return null;
    }

    private static Item findRegisteredItem(String namespace, String ... paths) {
        if (namespace == null) {
            return null;
        }
        for (String path : paths) {
            ResourceLocation key = new ResourceLocation(namespace, path);
            Item item = (Item)ForgeRegistries.ITEMS.getValue(key);
            if (item == null) {
                item = FFDCompat.findPendingItem(key);
            }
            if (item == null || !key.equals((Object)item.getRegistryName())) continue;
            return item;
        }
        return null;
    }

    private static EntityEntry findRegisteredEntity(String[] ids, String ... paths) {
        if (ids == null) {
            return null;
        }
        for (String id : ids) {
            EntityEntry entity;
            ResourceLocation key = new ResourceLocation(id);
            if (!FFDCompat.containsPath(paths, key.func_110623_a()) || (entity = (EntityEntry)ForgeRegistries.ENTITIES.getValue(key)) == null || !key.equals((Object)entity.getRegistryName())) continue;
            return entity;
        }
        return null;
    }

    private static EntityEntry findRegisteredEntity(String namespace, String ... paths) {
        if (namespace == null) {
            return null;
        }
        for (String path : paths) {
            ResourceLocation key = new ResourceLocation(namespace, path);
            EntityEntry entity = (EntityEntry)ForgeRegistries.ENTITIES.getValue(key);
            if (entity == null || !key.equals((Object)entity.getRegistryName())) continue;
            return entity;
        }
        return null;
    }

    private static Block findPendingBlock(ResourceLocation key) {
        Object entry = FFDCompat.findPendingEntry(key, false, false);
        return entry instanceof Block ? (Block)entry : null;
    }

    private static Item findPendingItem(ResourceLocation key) {
        Object entry = FFDCompat.findPendingEntry(key, true, false);
        return entry instanceof Item ? (Item)entry : null;
    }

    private static Biome findPendingBiome(ResourceLocation key) {
        Object entry = FFDCompat.findPendingEntry(key, false, true);
        return entry instanceof Biome ? (Biome)entry : null;
    }

    private static Object findPendingEntry(ResourceLocation key, boolean item, boolean biome) {
        String fieldName;
        String className;
        if (key == null || !Loader.isModLoaded((String)key.func_110624_b())) {
            return null;
        }
        if ("da".equals(key.func_110624_b())) {
            className = item ? "com.dungeon_additions.da.init.ModItems" : "com.dungeon_additions.da.init.ModBlocks";
            fieldName = item ? "ITEMS" : "BLOCKS";
        } else if ("netherized".equals(key.func_110624_b())) {
            if (biome) {
                className = "mellohi138.netherized.init.NetherizedBiomes";
                fieldName = "BIOME_LIST";
            } else {
                className = item ? "mellohi138.netherized.init.NetherizedItems" : "mellohi138.netherized.init.NetherizedBlocks";
                fieldName = item ? "ITEM_LIST" : "BLOCK_LIST";
            }
        } else {
            return null;
        }
        try {
            Class<?> owner = Class.forName(className, true, FFDCompat.class.getClassLoader());
            Field field = owner.getDeclaredField(fieldName);
            field.setAccessible(true);
            Object values = field.get(null);
            if (!(values instanceof Iterable)) {
                return null;
            }
            for (Object value : (Iterable)values) {
                if (value instanceof Block && !item && !biome && key.equals((Object)((Block)value).getRegistryName())) {
                    return value;
                }
                if (value instanceof Item && item && !biome && key.equals((Object)((Item)value).getRegistryName())) {
                    return value;
                }
                if (!(value instanceof Biome) || !biome || !key.equals((Object)((Biome)value).getRegistryName())) continue;
                return value;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static boolean containsPath(String[] paths, String target) {
        for (String path : paths) {
            if (!target.equals(path)) continue;
            return true;
        }
        return false;
    }

    private static String namespace(String[] ... groups) {
        for (String[] group : groups) {
            if (group == null || group.length <= 0) continue;
            return new ResourceLocation(group[0]).func_110624_b();
        }
        return null;
    }

    private static String[] localPaths(String[] blocks, String[] items, String[] entities, ContentVariant[] blockVariants, ContentVariant[] itemVariants) {
        LinkedHashSet<String> paths = new LinkedHashSet<String>();
        FFDCompat.addLocalPaths(paths, blocks);
        FFDCompat.addLocalPaths(paths, items);
        FFDCompat.addLocalPaths(paths, entities);
        FFDCompat.addVariantPaths(paths, blockVariants);
        FFDCompat.addVariantPaths(paths, itemVariants);
        return paths.toArray(new String[0]);
    }

    private static void addLocalPaths(Set<String> paths, String[] ids) {
        if (ids == null) {
            return;
        }
        for (String id : ids) {
            if (id == null || id.isEmpty()) continue;
            paths.add(new ResourceLocation(id).func_110623_a());
        }
    }

    private static void addVariantPaths(Set<String> paths, ContentVariant[] variants) {
        if (variants == null) {
            return;
        }
        for (ContentVariant variant : variants) {
            if (variant == null || variant.path == null || variant.path.isEmpty()) continue;
            paths.add(variant.path);
        }
    }

    private static String variantNamespace(ContentVariant[] ... groups) {
        for (ContentVariant[] group : groups) {
            if (group == null || group.length <= 0 || group[0] == null || group[0].registryName == null) continue;
            return new ResourceLocation(group[0].registryName).func_110624_b();
        }
        return null;
    }

    public static void registerHoneycombCompatibility() {
        if (honeycombCompatibilityRegistered) {
            return;
        }
        honeycombCompatibilityRegistered = true;
        if (FFDItems.isItemRegistered(FFDItems.HONEYCOMB)) {
            OreDictionary.registerOre((String)HONEYCOMB_ORE_DICTIONARY, (Item)FFDItems.HONEYCOMB);
        }
        FFDCompat.registerExternalHoneycomb(FUTURE_MC_HONEYCOMB);
    }

    public static boolean hasCompatibleHoneycomb() {
        return !OreDictionary.getOres((String)HONEYCOMB_ORE_DICTIONARY).isEmpty();
    }

    public static void registerGlowInkCompatibility() {
        if (glowInkCompatibilityRegistered) {
            return;
        }
        glowInkCompatibilityRegistered = true;
        if (FFDItems.isItemRegistered(FFDItems.GLOW_INK_SAC)) {
            OreDictionary.registerOre((String)GLOW_INK_SAC_ORE_DICTIONARY, (Item)FFDItems.GLOW_INK_SAC);
        }
        FFDCompat.registerExternalItem(GLOW_INK_SAC_ORE_DICTIONARY, OCEANIC_EXPANSE_GLOW_INK_SAC);
    }

    public static boolean hasCompatibleGlowInkSac() {
        return !OreDictionary.getOres((String)GLOW_INK_SAC_ORE_DICTIONARY).isEmpty();
    }

    public static boolean isCompatibleHoneycomb(ItemStack stack) {
        return FFDCompat.isInOreDictionary(stack, HONEYCOMB_ORE_DICTIONARY);
    }

    public static boolean isCompatibleGlowInkSac(ItemStack stack) {
        return FFDCompat.isInOreDictionary(stack, GLOW_INK_SAC_ORE_DICTIONARY);
    }

    public static ItemStack firstOreDictionaryStack(String name) {
        if (name == null || name.isEmpty()) {
            return ItemStack.field_190927_a;
        }
        for (ItemStack stack : OreDictionary.getOres((String)name)) {
            if (stack == null || stack.func_190926_b()) continue;
            return stack.func_77946_l();
        }
        return ItemStack.field_190927_a;
    }

    private static boolean isInOreDictionary(ItemStack stack, String oreDictionaryName) {
        if (stack.func_190926_b()) {
            return false;
        }
        int targetOreId = OreDictionary.getOreID((String)oreDictionaryName);
        for (int oreId : OreDictionary.getOreIDs((ItemStack)stack)) {
            if (oreId != targetOreId) continue;
            return true;
        }
        return false;
    }

    private static void registerExternalHoneycomb(ResourceLocation registryName) {
        FFDCompat.registerExternalItem(HONEYCOMB_ORE_DICTIONARY, registryName);
    }

    private static void registerExternalItem(String oreDictionaryName, ResourceLocation registryName) {
        Item item = (Item)ForgeRegistries.ITEMS.getValue(registryName);
        if (item != null) {
            OreDictionary.registerOre((String)oreDictionaryName, (Item)item);
        }
    }

    static /* synthetic */ ProviderSet access$1300(String x0, String x1, String[] x2) {
        return FFDCompat.blocks(x0, x1, x2);
    }

    static /* synthetic */ ProviderSet access$1400(String x0, String x1, String[] x2) {
        return FFDCompat.items(x0, x1, x2);
    }

    static /* synthetic */ ContentVariant access$1500(String x0, String x1, String x2, int x3) {
        return FFDCompat.variant(x0, x1, x2, x3);
    }

    static /* synthetic */ ProviderSet access$1600(String x0, String[] x1, String[] x2, String[] x3, ContentVariant[] x4, ContentVariant[] x5) {
        return FFDCompat.content(x0, x1, x2, x3, x4, x5);
    }

    static /* synthetic */ ProviderSet access$1700() {
        return FFDCompat.futureDecorationAzalea();
    }

    static /* synthetic */ ProviderSet access$1800(String x0, String x1, String[] x2) {
        return FFDCompat.entities(x0, x1, x2);
    }

    static /* synthetic */ ProviderSet access$1900() {
        return FFDCompat.oceanicExpanseCoral();
    }

    static /* synthetic */ ProviderSet access$2000() {
        return FFDCompat.oceanicExpanseAquaticDecor();
    }

    static /* synthetic */ String[] access$2100(String x0, String[] x1) {
        return FFDCompat.ids(x0, x1);
    }

    static /* synthetic */ ProviderSet access$2200(String x0, String[] x1, String[] x2, String[] x3) {
        return FFDCompat.content(x0, x1, x2, x3);
    }

    static /* synthetic */ ContentVariant access$2300(String x0) {
        return FFDCompat.oceanicExpanseFishBucket(x0);
    }

    static /* synthetic */ ProviderSet access$2400(String x0, String[] x1, String[] x2, String[] x3, ContentVariant[] x4, ContentVariant[] x5, String[] x6) {
        return FFDCompat.contentWithLocalPaths(x0, x1, x2, x3, x4, x5, x6);
    }

    static /* synthetic */ ProviderSet access$2500() {
        return FFDCompat.deeperDepthsAmethyst();
    }

    static /* synthetic */ ProviderSet access$2600() {
        return FFDCompat.futureDecorationAmethyst();
    }

    static /* synthetic */ ProviderSet access$2700() {
        return FFDCompat.depthsUpdateDeepslate();
    }

    static /* synthetic */ ProviderSet access$2800() {
        return FFDCompat.deeperDepthsDeepslate();
    }

    static /* synthetic */ ProviderSet access$2900() {
        return FFDCompat.cavesNotCliffsDeepslate();
    }

    static /* synthetic */ ProviderSet access$3000() {
        return FFDCompat.futureDecorationDeepslate();
    }

    static /* synthetic */ ProviderSet access$3100() {
        return FFDCompat.futureDecorationRawOre();
    }

    static /* synthetic */ ProviderSet access$3200() {
        return FFDCompat.rawOreProvider();
    }

    static /* synthetic */ ProviderSet access$3300(String x0, String x1) {
        return FFDCompat.copper(x0, x1);
    }

    static /* synthetic */ ProviderSet access$3400() {
        return FFDCompat.deeperDepthsCopper();
    }

    static /* synthetic */ ProviderSet access$3500() {
        return FFDCompat.cavesNotCliffsCopper();
    }

    static /* synthetic */ ProviderSet access$3600() {
        return FFDCompat.futureDecorationCopper();
    }

    static /* synthetic */ ProviderSet access$3700() {
        return FFDCompat.stoneDecorProvider();
    }

    static /* synthetic */ ProviderSet access$3800() {
        return FFDCompat.netherBackportChain();
    }

    static /* synthetic */ ProviderSet access$3900() {
        return FFDCompat.netherizedChain();
    }

    static /* synthetic */ ProviderSet access$4000(String x0, String x1) {
        return FFDCompat.candles(x0, x1);
    }

    static /* synthetic */ ProviderSet access$4100(String x0, String x1, boolean x2) {
        return FFDCompat.netherPlants(x0, x1, x2);
    }

    static /* synthetic */ ProviderSet access$4200(boolean x0) {
        return FFDCompat.netherBackportPlants(x0);
    }

    static /* synthetic */ ProviderSet access$4300(boolean x0) {
        return FFDCompat.netherizedPlants(x0);
    }

    static /* synthetic */ ProviderSet access$4400(String x0, String x1, boolean x2) {
        return FFDCompat.netherWood(x0, x1, x2);
    }

    static /* synthetic */ ProviderSet access$4500(boolean x0) {
        return FFDCompat.netherBackportWood(x0);
    }

    static /* synthetic */ ProviderSet access$4600(boolean x0) {
        return FFDCompat.netherizedWood(x0);
    }

    private static final class ExternalEntity {
        private final ProviderSet provider;
        private final EntityEntry entity;

        private ExternalEntity(ProviderSet provider, EntityEntry entity) {
            this.provider = provider;
            this.entity = entity;
        }
    }

    private static final class ContentVariant {
        private final String path;
        private final String registryName;
        private final int metadata;
        private final String entityRegistryName;

        private ContentVariant(String path, String registryName, int metadata) {
            this(path, registryName, metadata, (String)null);
        }

        private ContentVariant(String path, String registryName, int metadata, String entityRegistryName) {
            this.path = path;
            this.registryName = registryName;
            this.metadata = metadata;
            this.entityRegistryName = entityRegistryName;
        }
    }

    private static final class ExternalItem {
        private final ProviderSet provider;
        private final ItemStack stack;

        private ExternalItem(ProviderSet provider, ItemStack stack) {
            this.provider = provider;
            this.stack = stack;
        }
    }

    private static final class ExternalBiome {
        private final String provider;
        private final ResourceLocation registryName;

        private ExternalBiome(String provider, ResourceLocation registryName) {
            this.provider = provider;
            this.registryName = registryName;
        }
    }

    private static final class ExternalBlock {
        private final ProviderSet provider;
        private final IBlockState state;

        private ExternalBlock(ProviderSet provider, IBlockState state) {
            this.provider = provider;
            this.state = state;
        }
    }

    private static final class ProviderSet {
        private final String name;
        private final String[] blocks;
        private final String[] items;
        private final String[] entities;
        private final ContentVariant[] blockVariants;
        private final ContentVariant[] itemVariants;
        private final String[] localPaths;
        private final String namespace;
        private final boolean pendingRawOre;

        private ProviderSet(String name, String[] blocks, String[] items, String[] entities) {
            this(name, blocks, items, entities, null, null, false);
        }

        private ProviderSet(String name, String[] blocks, String[] items, String[] entities, boolean pendingRawOre) {
            this(name, blocks, items, entities, null, null, pendingRawOre);
        }

        private ProviderSet(String name, String[] blocks, String[] items, String[] entities, ContentVariant[] blockVariants, ContentVariant[] itemVariants) {
            this(name, blocks, items, entities, blockVariants, itemVariants, false);
        }

        private ProviderSet(String name, String[] blocks, String[] items, String[] entities, ContentVariant[] blockVariants, ContentVariant[] itemVariants, boolean pendingRawOre) {
            this(name, blocks, items, entities, blockVariants, itemVariants, pendingRawOre, null);
        }

        private ProviderSet(String name, String[] blocks, String[] items, String[] entities, ContentVariant[] blockVariants, ContentVariant[] itemVariants, boolean pendingRawOre, String[] localPathsOverride) {
            this.name = name;
            this.blocks = blocks;
            this.items = items;
            this.entities = entities;
            this.blockVariants = blockVariants;
            this.itemVariants = itemVariants;
            String resolvedNamespace = FFDCompat.namespace(new String[][]{blocks, items, entities});
            if (resolvedNamespace == null) {
                resolvedNamespace = FFDCompat.variantNamespace(new ContentVariant[][]{blockVariants, itemVariants});
            }
            this.namespace = resolvedNamespace;
            this.localPaths = localPathsOverride == null ? FFDCompat.localPaths(blocks, items, entities, blockVariants, itemVariants) : localPathsOverride;
            this.pendingRawOre = pendingRawOre;
        }

        private IBlockState findBlock(String ... paths) {
            Block explicit = FFDCompat.findRegisteredBlock(this.blocks, paths);
            if (explicit != null) {
                return explicit.func_176223_P();
            }
            IBlockState variant = FFDCompat.findRegisteredBlockVariant(this.blockVariants, paths);
            if (variant != null) {
                return variant;
            }
            Block inferred = FFDCompat.findRegisteredBlock(this.namespace, paths);
            return inferred == null ? null : inferred.func_176223_P();
        }

        private ItemStack findItem(String ... paths) {
            Item explicit = FFDCompat.findRegisteredItem(this.items, paths);
            if (explicit != null) {
                return new ItemStack(explicit);
            }
            ItemStack variant = FFDCompat.findRegisteredItemVariant(this.itemVariants, paths);
            if (!variant.func_190926_b()) {
                return variant;
            }
            Item inferred = FFDCompat.findRegisteredItem(this.namespace, paths);
            return inferred == null ? ItemStack.field_190927_a : new ItemStack(inferred);
        }

        private EntityEntry findEntity(String ... paths) {
            EntityEntry explicit = FFDCompat.findRegisteredEntity(this.entities, paths);
            return explicit != null ? explicit : FFDCompat.findRegisteredEntity(this.namespace, paths);
        }

        private Enchantment findEnchantment(String ... paths) {
            if (this.namespace == null || paths == null) {
                return null;
            }
            for (String path : paths) {
                Enchantment enchantment;
                if (path == null || path.isEmpty() || (enchantment = (Enchantment)ForgeRegistries.ENCHANTMENTS.getValue(new ResourceLocation(this.namespace, path))) == null) continue;
                return enchantment;
            }
            return null;
        }

        private boolean providesEnchantment(String ... paths) {
            if (this.findEnchantment(paths) != null) {
                return true;
            }
            if (!"futuremc".equals(this.namespace) && !"oe".equals(this.namespace) || this.findItem("trident").func_190926_b()) {
                return false;
            }
            for (String path : paths) {
                if (!"loyalty".equals(path) && !"impaling".equals(path) && !"is_watermob".equals(path) && !"riptide".equals(path) && !"channeling".equals(path)) continue;
                return true;
            }
            return false;
        }

        private boolean providesPendingRawOre(String ... paths) {
            return this.pendingRawOre && FFDRawOreOreDictionaryCompat.willRawOreProvide(paths);
        }

        private boolean isEnabled(String ... paths) {
            return FFDConfig.isAutoCompatibilityEnabled(paths == null || paths.length == 0 ? null : paths[0], this.namespace);
        }

        private void addDefaultEntries(Set<String> entries) {
            if (this.namespace == null) {
                return;
            }
            for (String path : this.localPaths) {
                entries.add(path + "@" + this.namespace + "=true");
            }
        }
    }

    public static enum Feature {
        SWEET_BERRY(FFDCompat.access$1300("Future MC", "futuremc", new String[]{"sweet_berry_bush"}), FFDCompat.access$1300("Future Decoration", "fd", new String[]{"sweet_berry_bush"}), FFDCompat.access$1400("Future MC", "futuremc", new String[]{"sweet_berries"}), FFDCompat.access$1400("Future Decoration", "fd", new String[]{"sweet_berries"})),
        MOSS(FFDCompat.access$1300("Depths Update", "depthsupdate", new String[]{"moss_block", "moss_carpet"}), FFDCompat.access$1300("Caves Not Cliffs", "cavesnotcliffs", new String[]{"moss_block", "moss_carpet"}), FFDCompat.access$1300("Future Decoration", "fd", new String[]{"moss_block", "moss_carpet"}), FFDCompat.access$1300("BOMD + DA", "da", new String[]{"moss_block", "moss_carpet"})),
        GLOW_BERRY(FFDCompat.access$1300("Depths Update", "depthsupdate", new String[]{"cave_vines", "cave_vines_plant"}), FFDCompat.access$1300("Caves Not Cliffs", "cavesnotcliffs", new String[]{"cave_vines", "cave_vines_plant"}), FFDCompat.access$1300("Future Decoration", "fd", new String[]{"cave_vines", "cave_vines_plant"}), FFDCompat.access$1400("Depths Update", "depthsupdate", new String[]{"glow_berries"}), FFDCompat.access$1400("Caves Not Cliffs", "cavesnotcliffs", new String[]{"glow_berries"}), FFDCompat.access$1400("Future Decoration", "fd", new String[]{"glow_berries"}), FFDCompat.access$1600("BOMD + DA", null, null, null, new ContentVariant[]{FFDCompat.access$1500("cave_vines", "da", "aza_vines", 0), FFDCompat.access$1500("cave_vines", "da", "aza_vines_berries", 0), FFDCompat.access$1500("cave_vines_plant", "da", "aza_vines", 0), FFDCompat.access$1500("cave_vines_plant", "da", "aza_vines_berries", 0)}, new ContentVariant[]{FFDCompat.access$1500("glow_berries", "da", "glow_berry", 0)})),
        AZALEA(FFDCompat.access$1300("Depths Update", "depthsupdate", new String[]{"azalea", "flowering_azalea", "azalea_leaves", "flowering_azalea_leaves", "potted_azalea_bush", "potted_flowering_azalea_bush"}), FFDCompat.access$1300("Caves Not Cliffs", "cavesnotcliffs", new String[]{"azalea", "flowering_azalea", "azalea_leaves", "flowering_azalea_leaves", "potted_azalea_bush", "potted_flowering_azalea_bush"}), FFDCompat.access$1700(), FFDCompat.access$1600("BOMD + DA", null, null, null, new ContentVariant[]{FFDCompat.access$1500("azalea_leaves", "da", "azaela_leaf", 0), FFDCompat.access$1500("flowering_azalea_leaves", "da", "azaela_leaf", 0)}, new ContentVariant[]{FFDCompat.access$1500("azalea_leaves", "da", "azaela_leaf", 0), FFDCompat.access$1500("flowering_azalea_leaves", "da", "azaela_leaf", 0)})),
        DRIPLEAF(FFDCompat.access$1300("Depths Update", "depthsupdate", new String[]{"small_dripleaf", "big_dripleaf", "big_dripleaf_stem"}), FFDCompat.access$1300("Caves Not Cliffs", "cavesnotcliffs", new String[]{"small_dripleaf", "big_dripleaf", "big_dripleaf_stem"}), FFDCompat.access$1300("Future Decoration", "fd", new String[]{"small_dripleaf", "big_dripleaf", "big_dripleaf_stem"})),
        ROOTED_DIRT(FFDCompat.access$1300("Depths Update", "depthsupdate", new String[]{"rooted_dirt"}), FFDCompat.access$1300("Caves Not Cliffs", "cavesnotcliffs", new String[]{"rooted_dirt"}), FFDCompat.access$1300("Future Decoration", "fd", new String[]{"rooted_dirt"})),
        HANGING_ROOTS(FFDCompat.access$1300("Depths Update", "depthsupdate", new String[]{"hanging_roots"}), FFDCompat.access$1300("Caves Not Cliffs", "cavesnotcliffs", new String[]{"hanging_roots"}), FFDCompat.access$1300("Future Decoration", "fd", new String[]{"hanging_roots"})),
        SPORE_BLOSSOM(FFDCompat.access$1300("Depths Update", "depthsupdate", new String[]{"spore_blossom"}), FFDCompat.access$1300("Caves Not Cliffs", "cavesnotcliffs", new String[]{"spore_blossom"}), FFDCompat.access$1300("BOMD + DA", "da", new String[]{"spore_blossom"})),
        HONEY(FFDCompat.access$1300("Future MC", "futuremc", new String[]{"honey_block", "honeycomb_block", "bee_nest", "beehive"}), FFDCompat.access$1300("Caves Not Cliffs", "cavesnotcliffs", new String[]{"honey_block", "honeycomb_block", "bee_nest", "beehive"}), FFDCompat.access$1400("Future MC", "futuremc", new String[]{"honeycomb", "honey_bottle"}), FFDCompat.access$1400("Caves Not Cliffs", "cavesnotcliffs", new String[]{"honeycomb", "honey_bottle"}), FFDCompat.access$1800("Future MC", "futuremc", new String[]{"bee"})),
        KELP(FFDCompat.access$1300("Oceanic Expanse", "oe", new String[]{"kelp", "dried_kelp_block"}), FFDCompat.access$1400("Oceanic Expanse", "oe", new String[]{"kelp", "dried_kelp"})),
        SEAGRASS(FFDCompat.access$1300("Oceanic Expanse", "oe", new String[]{"seagrass"}), FFDCompat.access$1300("Future MC", "futuremc", new String[]{"seagrass"})),
        SEA_PICKLE(FFDCompat.access$1300("Oceanic Expanse", "oe", new String[]{"sea_pickle"})),
        CORAL(FFDCompat.access$1900()),
        AQUATIC_DECOR(FFDCompat.access$1300("Future MC", "futuremc", new String[]{"blue_ice", "bubble_column", "oak_wood", "spruce_wood", "birch_wood", "jungle_wood", "acacia_wood", "dark_oak_wood", "stripped_oak_log", "stripped_spruce_log", "stripped_birch_log", "stripped_jungle_log", "stripped_acacia_log", "stripped_dark_oak_log", "stripped_oak_wood", "stripped_spruce_wood", "stripped_birch_wood", "stripped_jungle_wood", "stripped_acacia_wood", "stripped_dark_oak_wood", "prismarine_stairs", "prismarine_brick_stairs", "dark_prismarine_stairs", "prismarine_slab", "prismarine_brick_slab", "dark_prismarine_slab", "prismarine_double_slab", "prismarine_brick_double_slab", "dark_prismarine_double_slab"}), FFDCompat.access$1400("Future MC", "futuremc", new String[]{"blue_ice", "oak_wood", "spruce_wood", "birch_wood", "jungle_wood", "acacia_wood", "dark_oak_wood", "stripped_oak_log", "stripped_spruce_log", "stripped_birch_log", "stripped_jungle_log", "stripped_acacia_log", "stripped_dark_oak_log", "stripped_oak_wood", "stripped_spruce_wood", "stripped_birch_wood", "stripped_jungle_wood", "stripped_acacia_wood", "stripped_dark_oak_wood", "prismarine_stairs", "prismarine_brick_stairs", "dark_prismarine_stairs", "prismarine_slab", "prismarine_brick_slab", "dark_prismarine_slab", "nautilus_shell", "heart_of_the_sea"}), FFDCompat.access$2000()),
        FISH(FFDCompat.access$2200("Future MC", null, FFDCompat.access$2100("futuremc", new String[]{"cod_bucket", "salmon_bucket", "pufferfish_bucket", "tropical_fish_bucket"}), FFDCompat.access$2100("futuremc", new String[]{"cod", "salmon", "pufferfish", "tropical_fish"})), FFDCompat.access$1600("Oceanic Expanse", null, null, FFDCompat.access$2100("oe", new String[]{"cod", "salmon", "pufferfish", "tropical_fish"}), null, new ContentVariant[]{FFDCompat.access$2300("cod"), FFDCompat.access$2300("salmon"), FFDCompat.access$2300("pufferfish"), FFDCompat.access$2300("tropical_fish")})),
        DOLPHIN(FFDCompat.access$2400("Oceanic Expanse", null, null, FFDCompat.access$2100("oe", new String[]{"dolphin"}), null, null, new String[]{"dolphin", "dolphins_grace"})),
        DROWNED(FFDCompat.access$1800("Oceanic Expanse", "oe", new String[]{"drowned"})),
        TRIDENT(FFDCompat.access$2400("Future MC", null, FFDCompat.access$2100("futuremc", new String[]{"trident"}), null, null, null, new String[]{"trident", "loyalty", "impaling", "riptide", "channeling"}), FFDCompat.access$2400("Oceanic Expanse", null, FFDCompat.access$2100("oe", new String[]{"trident"}), null, null, null, new String[]{"trident", "loyalty", "impaling", "riptide", "channeling"})),
        CROSSBOW(FFDCompat.access$2400("Future MC", null, FFDCompat.access$2100("futuremc", new String[]{"crossbow"}), null, null, null, new String[]{"crossbow", "multishot", "piercing", "quick_charge"})),
        TURTLE(FFDCompat.access$1300("Oceanic Expanse", "oe", new String[]{"turtle_egg"}), FFDCompat.access$1400("Oceanic Expanse", "oe", new String[]{"turtle_scute", "turtle_helmet"}), FFDCompat.access$1800("Oceanic Expanse", "oe", new String[]{"turtle"})),
        GLOW_SQUID(FFDCompat.access$1400("Oceanic Expanse", "oe", new String[]{"glow_ink_sac"}), FFDCompat.access$1800("Oceanic Expanse", "oe", new String[]{"glow_squid"})),
        AXOLOTL(FFDCompat.access$1400("Caves Not Cliffs", "cavesnotcliffs", new String[]{"axolotl_bucket"}), FFDCompat.access$1800("Caves Not Cliffs", "cavesnotcliffs", new String[]{"axolotl"})),
        CAT(FFDCompat.access$1800("Future MC", "futuremc", new String[]{"cat"})),
        FOX(FFDCompat.access$1800("Future MC", "futuremc", new String[]{"fox"})),
        HOGLIN(FFDCompat.access$1800("Unseens Nether Backport", "nb", new String[]{"hoglin"}), FFDCompat.access$1800("Netherized", "netherized", new String[]{"hoglin"})),
        ZOGLIN(FFDCompat.access$1800("Unseens Nether Backport", "nb", new String[]{"zoglin"}), FFDCompat.access$1800("Netherized", "netherized", new String[]{"zoglin"})),
        STRIDER(FFDCompat.access$1800("Unseens Nether Backport", "nb", new String[]{"strider"}), FFDCompat.access$1400("Unseens Nether Backport", "nb", new String[]{"warped_fungus_on_a_stick"}), FFDCompat.access$1800("Netherized", "netherized", new String[]{"strider"}), FFDCompat.access$1400("Netherized", "netherized", new String[]{"warped_fungus_on_a_stick"})),
        PIGLIN(FFDCompat.access$1800("Unseens Nether Backport", "nb", new String[]{"piglin"}), FFDCompat.access$1800("Netherized", "netherized", new String[]{"piglin"})),
        PIGLIN_BRUTE(FFDCompat.access$1800("Unseens Nether Backport", "nb", new String[]{"piglin_brute"}), FFDCompat.access$1800("Netherized", "netherized", new String[]{"piglin_brute"})),
        PANDA(FFDCompat.access$1800("Future MC", "futuremc", new String[]{"panda"})),
        PILLAGER(FFDCompat.access$1800("Future MC", "futuremc", new String[]{"pillager"})),
        RAVAGER(FFDCompat.access$1800("Future MC", "futuremc", new String[]{"ravager"})),
        WANDERING_TRADER(new ProviderSet[0]),
        PHANTOM(FFDCompat.access$2200("Phantoms", null, FFDCompat.access$2100("phantoms", new String[]{"phantom_membrane"}), FFDCompat.access$2100("phantoms", new String[]{"phantom"}))),
        ALLAY(FFDCompat.access$1800("Wild Update Backport", "wildupdatebackport", new String[]{"allay"})),
        OTHERSIDE(FFDCompat.access$1400("Caves Not Cliffs", "cavesnotcliffs", new String[]{"music_disc_otherside"}), FFDCompat.access$2400("Future MC", FFDCompat.access$2100("futuremc", new String[]{"record_otherside"}), null, null, null, null, new String[]{"music_disc_otherside"})),
        GLOW_ITEM_FRAME(FFDCompat.access$1400("Oceanic Expanse", "oe", new String[]{"glow_item_frame"}), FFDCompat.access$1800("Oceanic Expanse", "oe", new String[]{"glow_item_frame"})),
        AMETHYST(FFDCompat.access$1300("Depths Update", "depthsupdate", new String[]{"amethyst_block", "budding_amethyst", "small_amethyst_bud", "medium_amethyst_bud", "large_amethyst_bud", "amethyst_cluster", "calcite", "smooth_basalt", "tinted_glass"}), FFDCompat.access$1400("Depths Update", "depthsupdate", new String[]{"amethyst_shard"}), FFDCompat.access$2500(), FFDCompat.access$1300("Unseens Nether Backport", "nb", new String[]{"smooth_basalt"}), FFDCompat.access$1300("Caves Not Cliffs", "cavesnotcliffs", new String[]{"amethyst_block", "budding_amethyst", "small_amethyst_bud", "medium_amethyst_bud", "large_amethyst_bud", "amethyst_cluster", "calcite", "smooth_basalt", "tinted_glass"}), FFDCompat.access$1400("Caves Not Cliffs", "cavesnotcliffs", new String[]{"amethyst_shard"}), FFDCompat.access$2600()),
        NETHERITE(FFDCompat.access$1300("Future MC", "futuremc", new String[]{"ancient_debris", "netherite_block"}), FFDCompat.access$1400("Future MC", "futuremc", new String[]{"netherite_scrap", "netherite_ingot", "netherite_block", "netherite_upgrade_smithing_template", "netherite_sword", "netherite_pickaxe", "netherite_axe", "netherite_shovel", "netherite_hoe", "netherite_helmet", "netherite_chestplate", "netherite_leggings", "netherite_boots", "netherite_horse_armor"})),
        BLACKSTONE(FFDCompat.access$1300("Future MC", "futuremc", new String[]{"blackstone", "polished_blackstone", "polished_blackstone_bricks", "cracked_polished_blackstone_bricks", "chiseled_polished_blackstone", "gilded_blackstone", "blackstone_stairs", "polished_blackstone_stairs", "polished_blackstone_brick_stairs", "blackstone_wall", "polished_blackstone_wall", "polished_blackstone_brick_wall", "polished_blackstone_button", "polished_blackstone_pressure_plate", "blackstone_slab", "polished_blackstone_slab", "polished_blackstone_brick_slab", "blackstone_double_slab", "polished_blackstone_double_slab", "polished_blackstone_brick_double_slab"}), FFDCompat.access$1300("Unseens Nether Backport", "nb", new String[]{"blackstone", "polished_blackstone", "polished_blackstone_bricks", "cracked_polished_blackstone_bricks", "chiseled_polished_blackstone", "gilded_blackstone", "blackstone_stairs", "polished_blackstone_stairs", "polished_blackstone_brick_stairs", "blackstone_wall", "polished_blackstone_wall", "polished_blackstone_brick_wall", "polished_blackstone_button", "polished_blackstone_pressure_plate", "blackstone_slab", "polished_blackstone_slab", "polished_blackstone_brick_slab", "blackstone_double_slab", "polished_blackstone_double_slab", "polished_blackstone_brick_double_slab"}), FFDCompat.access$1300("Netherized", "netherized", new String[]{"blackstone", "polished_blackstone", "polished_blackstone_bricks", "cracked_polished_blackstone_bricks", "chiseled_polished_blackstone", "gilded_blackstone", "blackstone_stairs", "polished_blackstone_stairs", "polished_blackstone_brick_stairs", "blackstone_wall", "polished_blackstone_wall", "polished_blackstone_brick_wall", "polished_blackstone_button", "polished_blackstone_pressure_plate", "blackstone_slab", "polished_blackstone_slab", "polished_blackstone_brick_slab", "blackstone_double_slab", "polished_blackstone_double_slab", "polished_blackstone_brick_double_slab"})),
        BASALT(FFDCompat.access$1300("Unseens Nether Backport", "nb", new String[]{"basalt", "polished_basalt"}), FFDCompat.access$1300("Netherized", "netherized", new String[]{"basalt", "polished_basalt"})),
        NETHER_GOLD_ORE(FFDCompat.access$1300("Unseens Nether Backport", "nb", new String[]{"nether_gold_ore"}), FFDCompat.access$1300("Netherized", "netherized", new String[]{"nether_gold_ore"})),
        SOUL_SPEED(FFDCompat.access$1400("Unseens Nether Backport", "nb", new String[]{"soul_speed"}), FFDCompat.access$1400("Netherized", "netherized", new String[]{"soul_speed"})),
        QUARTZ_BRICKS(FFDCompat.access$1300("Unseens Nether Backport", "nb", new String[]{"quartz_bricks"}), FFDCompat.access$1400("Unseens Nether Backport", "nb", new String[]{"quartz_bricks"}), FFDCompat.access$1300("Netherized", "netherized", new String[]{"quartz_bricks"}), FFDCompat.access$1400("Netherized", "netherized", new String[]{"quartz_bricks"})),
        CRYING_OBSIDIAN(FFDCompat.access$1300("Future MC", "futuremc", new String[]{"crying_obsidian"}), FFDCompat.access$1400("Future MC", "futuremc", new String[]{"crying_obsidian"}), FFDCompat.access$1300("Netherized", "netherized", new String[]{"crying_obsidian"}), FFDCompat.access$1400("Netherized", "netherized", new String[]{"crying_obsidian"})),
        NETHER_COMPLETION(FFDCompat.access$1300("Future MC", "futuremc", new String[]{"chiseled_nether_bricks", "cracked_nether_bricks"}), FFDCompat.access$1400("Future MC", "futuremc", new String[]{"chiseled_nether_bricks", "cracked_nether_bricks", "music_disc_pigstep"}), FFDCompat.access$2400("Future MC", FFDCompat.access$2100("futuremc", new String[]{"record_pigstep"}), null, null, null, null, new String[]{"music_disc_pigstep"}), FFDCompat.access$1300("Unseens Nether Backport", "nb", new String[]{"chiseled_nether_bricks", "cracked_nether_bricks"}), FFDCompat.access$1400("Unseens Nether Backport", "nb", new String[]{"chiseled_nether_bricks", "cracked_nether_bricks", "music_disc_pigstep"}), FFDCompat.access$1300("Netherized", "netherized", new String[]{"chiseled_nether_bricks", "cracked_nether_bricks"}), FFDCompat.access$1400("Netherized", "netherized", new String[]{"chiseled_nether_bricks", "cracked_nether_bricks", "music_disc_pigstep"})),
        NETHER_DEVICES(FFDCompat.access$1300("Future MC", "futuremc", new String[]{"target", "lodestone", "respawn_anchor"}), FFDCompat.access$1300("Unseens Nether Backport", "nb", new String[]{"target", "lodestone", "respawn_anchor"}), FFDCompat.access$1300("Netherized", "netherized", new String[]{"target", "lodestone", "respawn_anchor"})),
        DEEPSLATE(FFDCompat.access$2700(), FFDCompat.access$2800(), FFDCompat.access$2900(), FFDCompat.access$3000()),
        RAW_ORE(FFDCompat.access$1300("Depths Update", "depthsupdate", new String[]{"raw_iron_block", "raw_gold_block"}), FFDCompat.access$1400("Depths Update", "depthsupdate", new String[]{"raw_iron", "raw_gold"}), FFDCompat.access$1300("Caves Not Cliffs", "cavesnotcliffs", new String[]{"raw_iron_block", "raw_gold_block"}), FFDCompat.access$1400("Caves Not Cliffs", "cavesnotcliffs", new String[]{"raw_iron", "raw_gold"}), FFDCompat.access$3100(), FFDCompat.access$3200()),
        COPPER(FFDCompat.access$3300("Depths Update", "depthsupdate"), FFDCompat.access$3400(), FFDCompat.access$3500(), FFDCompat.access$3600(), FFDCompat.access$3200()),
        DRIPSTONE(FFDCompat.access$1300("Depths Update", "depthsupdate", new String[]{"dripstone_block", "pointed_dripstone"}), FFDCompat.access$1300("Caves Not Cliffs", "cavesnotcliffs", new String[]{"dripstone_block", "pointed_dripstone"})),
        LANTERN(FFDCompat.access$1300("Future MC", "futuremc", new String[]{"lantern"})),
        BARREL(FFDCompat.access$1300("Future MC", "futuremc", new String[]{"barrel"})),
        CAMPFIRE(FFDCompat.access$1300("Future MC", "futuremc", new String[]{"campfire"})),
        SOUL_FIRE(FFDCompat.access$1300("Future MC", "futuremc", new String[]{"soul_soil", "soul_fire", "soul_torch", "soul_lantern", "soul_campfire"}), FFDCompat.access$1300("Unseens Nether Backport", "nb", new String[]{"soul_soil", "soul_fire", "soul_torch", "soul_lantern", "soul_campfire"}), FFDCompat.access$1300("Netherized", "netherized", new String[]{"soul_soil", "soul_fire", "soul_torch", "soul_lantern", "soul_campfire"})),
        SMOKER(FFDCompat.access$1300("Future MC", "futuremc", new String[]{"smoker"})),
        BLAST_FURNACE(FFDCompat.access$1300("Future MC", "futuremc", new String[]{"blast_furnace"})),
        COMPOSTER(FFDCompat.access$1300("Future MC", "futuremc", new String[]{"composter"})),
        STONECUTTER(FFDCompat.access$1300("Future MC", "futuremc", new String[]{"stonecutter"})),
        GRINDSTONE(FFDCompat.access$1300("Future MC", "futuremc", new String[]{"grindstone"})),
        CARTOGRAPHY_TABLE(FFDCompat.access$1300("Future MC", "futuremc", new String[]{"cartography_table"})),
        LECTERN(FFDCompat.access$1300("Future MC", "futuremc", new String[]{"lectern"})),
        FLETCHING_TABLE(FFDCompat.access$1300("Future MC", "futuremc", new String[]{"fletching_table"})),
        SMITHING_TABLE(FFDCompat.access$1300("Future MC", "futuremc", new String[]{"smithing_table"})),
        BELL(FFDCompat.access$1300("Future MC", "futuremc", new String[]{"bell"})),
        LOOM(FFDCompat.access$1300("Future MC", "futuremc", new String[]{"loom"}), FFDCompat.access$1400("Future MC", "futuremc", new String[]{"flower_banner_pattern", "creeper_banner_pattern", "skull_banner_pattern", "mojang_banner_pattern"})),
        SUSPICIOUS_STEW(FFDCompat.access$1400("Future MC", "futuremc", new String[]{"suspicious_stew"})),
        LEATHER_HORSE_ARMOR(new ProviderSet[0]),
        STONE_DECOR(FFDCompat.access$3700()),
        FLOWERS(FFDCompat.access$1300("Future MC", "futuremc", new String[]{"cornflower", "lily_of_the_valley", "wither_rose", "potted_cornflower", "potted_lily_of_the_valley", "potted_wither_rose"})),
        BAMBOO(FFDCompat.access$1300("Future MC", "futuremc", new String[]{"bamboo", "bamboo_sapling", "potted_bamboo"})),
        SCAFFOLDING(FFDCompat.access$1300("Future MC", "futuremc", new String[]{"scaffolding"})),
        IRON_CHAIN(FFDCompat.access$2400("Future MC", FFDCompat.access$2100("futuremc", new String[]{"chain"}), null, null, null, null, new String[]{"iron_chain"}), FFDCompat.access$2400("Future Decoration", FFDCompat.access$2100("fd", new String[]{"chain"}), null, null, null, null, new String[]{"iron_chain"}), FFDCompat.access$3800(), FFDCompat.access$3900()),
        CANDLE(FFDCompat.access$4000("Deeper Depths", "deeperdepths"), FFDCompat.access$4000("Caves Not Cliffs", "cavesnotcliffs")),
        POWDER_SNOW(FFDCompat.access$2200("Caves Not Cliffs", FFDCompat.access$2100("cavesnotcliffs", new String[]{"powder_snow"}), FFDCompat.access$2100("cavesnotcliffs", new String[]{"powder_snow_bucket"}), null)),
        CRIMSON(FFDCompat.access$4100("Future MC", "futuremc", true), FFDCompat.access$4200(true), FFDCompat.access$4300(true)),
        WARPED(FFDCompat.access$4100("Future MC", "futuremc", false), FFDCompat.access$4200(false), FFDCompat.access$4300(false)),
        CRIMSON_WOOD(FFDCompat.access$4400("Future MC", "futuremc", true), FFDCompat.access$4500(true), FFDCompat.access$4600(true)),
        WARPED_WOOD(FFDCompat.access$4400("Future MC", "futuremc", false), FFDCompat.access$1300("Future MC", "futuremc", new String[]{"warped_wart_block"}), FFDCompat.access$4500(false), FFDCompat.access$4600(false));

        private final ProviderSet[] providers;

        private Feature(ProviderSet ... providers) {
            this.providers = providers;
        }

        private ExternalBlock findBlock(String ... paths) {
            for (ProviderSet provider : this.providers) {
                IBlockState state;
                if (!provider.isEnabled(paths) || (state = provider.findBlock(paths)) == null) continue;
                return new ExternalBlock(provider, state);
            }
            return null;
        }

        private ProviderSet findBlockProvider(String ... paths) {
            for (ProviderSet provider : this.providers) {
                if (!provider.isEnabled(paths) || provider.findBlock(paths) == null && !provider.providesPendingRawOre(paths)) continue;
                return provider;
            }
            return null;
        }

        private ExternalItem findItem(String ... paths) {
            for (ProviderSet provider : this.providers) {
                ItemStack stack;
                if (!provider.isEnabled(paths) || (stack = provider.findItem(paths)).func_190926_b()) continue;
                return new ExternalItem(provider, stack);
            }
            return null;
        }

        private ProviderSet findItemProvider(String ... paths) {
            for (ProviderSet provider : this.providers) {
                if (!provider.isEnabled(paths) || provider.findItem(paths).func_190926_b() && !provider.providesPendingRawOre(paths)) continue;
                return provider;
            }
            return null;
        }

        private ProviderSet findEnchantmentProvider(String ... paths) {
            for (ProviderSet provider : this.providers) {
                if (!provider.isEnabled(paths) || !provider.providesEnchantment(paths)) continue;
                return provider;
            }
            return null;
        }

        private ExternalEntity findEntity(String ... paths) {
            for (ProviderSet provider : this.providers) {
                EntityEntry entity;
                if (!provider.isEnabled(paths) || (entity = provider.findEntity(paths)) == null) continue;
                return new ExternalEntity(provider, entity);
            }
            return null;
        }
    }
}

