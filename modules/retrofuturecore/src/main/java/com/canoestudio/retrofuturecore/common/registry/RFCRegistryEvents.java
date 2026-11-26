package com.canoestudio.retrofuturecore.common.registry;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import net.minecraft.init.Items;
import net.minecraft.init.Blocks;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.crafting.ShapelessRecipes;
import net.minecraft.potion.Potion;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.NonNullList;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.EntityEntryBuilder;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.oredict.ShapedOreRecipe;
import net.minecraftforge.oredict.ShapelessOreRecipe;

import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.api.WaterloggedBlockApi;
import com.canoestudio.retrofuturecore.common.RFCCompat;
import com.canoestudio.retrofuturecore.common.RFCConfig;
import com.canoestudio.retrofuturecore.common.block.CopperWeathering;

@Mod.EventBusSubscriber(modid = RetrofutureCore.MODID)
public final class RFCRegistryEvents {
    private RFCRegistryEvents() {
    }

    @SubscribeEvent
    public static void registerEnchantments(
            RegistryEvent.Register<net.minecraft.enchantment.Enchantment> event) {
        RFCEnchantments.register(event.getRegistry());
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void registerBlocks(RegistryEvent.Register<net.minecraft.block.Block> event) {
        List<net.minecraft.block.Block> blocks = new ArrayList<>();
        if (RFCItems.isFlowersEnabled()) {
            Collections.addAll(blocks, RFCBlocks.CORNFLOWER, RFCBlocks.LILY_OF_THE_VALLEY, RFCBlocks.WITHER_ROSE,
                    RFCBlocks.POTTED_CORNFLOWER, RFCBlocks.POTTED_LILY_OF_THE_VALLEY, RFCBlocks.POTTED_WITHER_ROSE,
                    RFCBlocks.GOLDEN_DANDELION, RFCBlocks.POTTED_GOLDEN_DANDELION);
        }
        if (RFCItems.isBambooEnabled()) {
            Collections.addAll(blocks, RFCBlocks.BAMBOO, RFCBlocks.BAMBOO_SAPLING, RFCBlocks.POTTED_BAMBOO);
        }
        if (RFCItems.isScaffoldingEnabled()) {
            blocks.add(RFCBlocks.SCAFFOLDING);
        }
        if (RFCItems.isSweetBerryEnabled()) {
            blocks.add(RFCBlocks.SWEET_BERRY_BUSH);
        }
        if (RFCItems.isMossEnabled()) {
            blocks.add(RFCBlocks.MOSS_BLOCK);
            blocks.add(RFCBlocks.MOSS_CARPET);
        }
        if (RFCItems.isGlowBerryEnabled()) {
            blocks.add(RFCBlocks.CAVE_VINES);
            blocks.add(RFCBlocks.CAVE_VINES_PLANT);
        }
        if (RFCItems.isAzaleaEnabled()) {
            blocks.add(RFCBlocks.AZALEA);
            blocks.add(RFCBlocks.FLOWERING_AZALEA);
            blocks.add(RFCBlocks.POTTED_AZALEA_BUSH);
            blocks.add(RFCBlocks.POTTED_FLOWERING_AZALEA_BUSH);
            blocks.add(RFCBlocks.AZALEA_LEAVES);
            blocks.add(RFCBlocks.FLOWERING_AZALEA_LEAVES);
        }
        if (RFCItems.isDripleafEnabled()) {
            blocks.add(RFCBlocks.SMALL_DRIPLEAF);
            blocks.add(RFCBlocks.BIG_DRIPLEAF_STEM);
            blocks.add(RFCBlocks.BIG_DRIPLEAF);
            blocks.add(RFCBlocks.BIG_DRIPLEAF_WATERLOGGED);
        }
        if (RFCItems.isRootedDirtEnabled()) {
            blocks.add(RFCBlocks.ROOTED_DIRT);
        }
        if (RFCItems.isHangingRootsEnabled()) {
            blocks.add(RFCBlocks.HANGING_ROOTS);
        }
        if (RFCItems.isSporeBlossomEnabled()) {
            blocks.add(RFCBlocks.SPORE_BLOSSOM);
        }
        if (RFCItems.isGlowLichenEnabled()) {
            for (net.minecraft.block.Block block : RFCBlocks.GLOW_LICHEN_VARIANTS) {
                blocks.add(block);
            }
        }
        if (RFCItems.isAmethystEnabled()) {
            blocks.add(RFCBlocks.AMETHYST_BLOCK);
            blocks.add(RFCBlocks.BUDDING_AMETHYST);
            blocks.add(RFCBlocks.SMALL_AMETHYST_BUD);
            blocks.add(RFCBlocks.MEDIUM_AMETHYST_BUD);
            blocks.add(RFCBlocks.LARGE_AMETHYST_BUD);
            blocks.add(RFCBlocks.AMETHYST_CLUSTER);
            blocks.add(RFCBlocks.CALCITE);
            blocks.add(RFCBlocks.SMOOTH_BASALT);
            blocks.add(RFCBlocks.TINTED_GLASS);
        }
        if (RFCItems.isNetheriteEnabled()) {
            blocks.add(RFCBlocks.ANCIENT_DEBRIS);
            blocks.add(RFCBlocks.NETHERITE_BLOCK);
        }
        if (RFCItems.isDripstoneEnabled()) {
            blocks.add(RFCBlocks.DRIPSTONE_BLOCK);
            blocks.add(RFCBlocks.POINTED_DRIPSTONE);
        }
        if (RFCItems.isIronChainEnabled()) {
            blocks.add(RFCBlocks.IRON_CHAIN);
        }
        if (RFCItems.isLanternEnabled()) {
            blocks.add(RFCBlocks.LANTERN);
        }
        if (RFCItems.isLightEnabled()) {
            blocks.add(RFCBlocks.LIGHT);
        }
        if (RFCItems.isCandleEnabled()) {
            Collections.addAll(blocks, RFCBlocks.CANDLES);
            Collections.addAll(blocks, RFCBlocks.CANDLE_CAKES);
        }
        if (RFCItems.isPowderSnowEnabled()) {
            blocks.add(RFCBlocks.POWDER_SNOW);
        }
        blocks.add(RFCBlocks.LAVA_CAULDRON);
        blocks.add(RFCBlocks.POWDER_SNOW_CAULDRON);
        if (RFCItems.isDeepslateEnabled()) {
            addDeepslateBlocks(blocks);
            RFCDeepslateOreCompat.prepare(event.getRegistry());
            blocks.addAll(RFCDeepslateOreCompat.blocks());
        }
        if (RFCItems.isRawOreEnabled()) {
            addRawOreBlocks(blocks, false);
        }
        if (RFCItems.isCopperEnabled()) {
            blocks.add(RFCBlocks.COPPER_ORE);
            addRawOreBlocks(blocks, true);
            Collections.addAll(blocks, RFCBlocks.COPPER_BLOCKS);
            Collections.addAll(blocks, RFCBlocks.WAXED_COPPER_BLOCKS);
            Collections.addAll(blocks, RFCBlocks.CUT_COPPER_BLOCKS);
            Collections.addAll(blocks, RFCBlocks.WAXED_CUT_COPPER_BLOCKS);
            Collections.addAll(blocks, RFCBlocks.CUT_COPPER_STAIRS);
            Collections.addAll(blocks, RFCBlocks.WAXED_CUT_COPPER_STAIRS);
            Collections.addAll(blocks, RFCBlocks.CUT_COPPER_SLABS);
            Collections.addAll(blocks, RFCBlocks.WAXED_CUT_COPPER_SLABS);
            Collections.addAll(blocks, RFCBlocks.CUT_COPPER_DOUBLE_SLABS);
            Collections.addAll(blocks, RFCBlocks.WAXED_CUT_COPPER_DOUBLE_SLABS);
            Collections.addAll(blocks, RFCBlocks.LIGHTNING_RODS);
            Collections.addAll(blocks, RFCBlocks.WAXED_LIGHTNING_RODS);
            Collections.addAll(blocks, RFCBlocks.LIGHTNING_RODS_WATERLOGGED);
            Collections.addAll(blocks, RFCBlocks.WAXED_LIGHTNING_RODS_WATERLOGGED);
            if (RFCItems.isDeepslateEnabled()) {
                blocks.add(RFCBlocks.DEEPSLATE_COPPER_ORE);
            }
        }
        if (RFCItems.isKelpEnabled()) {
            blocks.add(RFCBlocks.KELP_YOUNG);
            blocks.add(RFCBlocks.KELP);
            blocks.add(RFCBlocks.KELP_PLANT);
            blocks.add(RFCBlocks.DRIED_KELP_BLOCK);
        }
        if (RFCItems.isSeagrassEnabled()) {
            blocks.add(RFCBlocks.SEAGRASS);
            blocks.add(RFCBlocks.TALL_SEAGRASS);
        }
        if (RFCItems.isSeaPickleEnabled()) {
            blocks.add(RFCBlocks.SEA_PICKLE);
        }
        if (RFCItems.isCoralEnabled()) {
            Collections.addAll(blocks, RFCBlocks.CORAL_BLOCKS);
            Collections.addAll(blocks, RFCBlocks.DEAD_CORAL_BLOCKS);
            Collections.addAll(blocks, RFCBlocks.CORALS);
            Collections.addAll(blocks, RFCBlocks.DEAD_CORALS);
            Collections.addAll(blocks, RFCBlocks.CORAL_FANS);
            Collections.addAll(blocks, RFCBlocks.DEAD_CORAL_FANS);
            Collections.addAll(blocks, RFCBlocks.CORAL_WALL_FANS);
            Collections.addAll(blocks, RFCBlocks.DEAD_CORAL_WALL_FANS);
        }
        if (RFCItems.isBlueIceEnabled()) {
            blocks.add(RFCBlocks.BLUE_ICE);
        }
        if (RFCItems.isConduitEnabled()) {
            blocks.add(RFCBlocks.CONDUIT);
        }
        if (RFCItems.isBubbleColumnEnabled()) {
            blocks.add(RFCBlocks.BUBBLE_COLUMN);
        }
        if (RFCItems.isStrippedWoodEnabled()) {
            RFCCustomStrippedWoods.prepare(event.getRegistry());
            RFCBlocks.OVERWORLD_TRAPDOORS[0].setCreativeTab(null);
            RFCBlocks.OVERWORLD_BUTTONS[0].setCreativeTab(null);
            RFCBlocks.OVERWORLD_PRESSURE_PLATES[0].setCreativeTab(null);
            Collections.addAll(blocks, RFCBlocks.WOODS);
            Collections.addAll(blocks, RFCBlocks.STRIPPED_LOGS);
            Collections.addAll(blocks, RFCBlocks.STRIPPED_WOODS);
            Collections.addAll(blocks, RFCBlocks.OVERWORLD_TRAPDOORS);
            Collections.addAll(blocks, RFCBlocks.OVERWORLD_TRAPDOORS_WATERLOGGED);
            Collections.addAll(blocks, RFCBlocks.OVERWORLD_BUTTONS);
            Collections.addAll(blocks, RFCBlocks.OVERWORLD_PRESSURE_PLATES);
            Collections.addAll(blocks, RFCBlocks.WOOD_STANDING_SIGNS);
            Collections.addAll(blocks, RFCBlocks.WOOD_WALL_SIGNS);
            for (RFCCustomStrippedWoods.Entry entry : RFCCustomStrippedWoods.entries()) {
                if (entry.isEnabled()) {
                    if (entry.logBlock() != null) {
                        blocks.add(entry.logBlock());
                    }
                    if (entry.woodBlock() != null) {
                        blocks.add(entry.woodBlock());
                    }
                }
            }
        }
        if (RFCItems.isPumpkinEnabled()) {
            blocks.add(RFCBlocks.PUMPKIN);
        }
        if (RFCItems.isPrismarineDecorEnabled()) {
            Collections.addAll(blocks, RFCBlocks.PRISMARINE_STAIRS);
            Collections.addAll(blocks, RFCBlocks.PRISMARINE_SLABS);
            Collections.addAll(blocks, RFCBlocks.PRISMARINE_DOUBLE_SLABS);
        }
        if (RFCItems.isTurtleEnabled()) {
            blocks.add(RFCBlocks.TURTLE_EGG);
        }
        if (RFCItems.isHoneyEnabled()) {
            blocks.add(RFCBlocks.HONEY_BLOCK);
            blocks.add(RFCBlocks.HONEYCOMB_BLOCK);
            blocks.add(RFCBlocks.BEE_NEST);
            blocks.add(RFCBlocks.BEEHIVE);
        }
        if (RFCItems.isCrimsonEnabled()) {
            blocks.add(RFCBlocks.CRIMSON_NYLIUM);
            blocks.add(RFCBlocks.CRIMSON_FUNGUS);
            blocks.add(RFCBlocks.CRIMSON_ROOTS);
            blocks.add(RFCBlocks.POTTED_CRIMSON_FUNGUS);
            blocks.add(RFCBlocks.POTTED_CRIMSON_ROOTS);
            blocks.add(RFCBlocks.WEEPING_VINES);
            blocks.add(RFCBlocks.WEEPING_VINES_PLANT);
        }
        if (RFCItems.isWarpedEnabled()) {
            blocks.add(RFCBlocks.WARPED_NYLIUM);
            blocks.add(RFCBlocks.WARPED_FUNGUS);
            blocks.add(RFCBlocks.WARPED_ROOTS);
            blocks.add(RFCBlocks.POTTED_WARPED_FUNGUS);
            blocks.add(RFCBlocks.POTTED_WARPED_ROOTS);
            blocks.add(RFCBlocks.NETHER_SPROUTS);
            blocks.add(RFCBlocks.TWISTING_VINES);
            blocks.add(RFCBlocks.TWISTING_VINES_PLANT);
        }
        if (RFCItems.isCrimsonWoodEnabled()) {
            blocks.add(RFCBlocks.CRIMSON_STEM);
            blocks.add(RFCBlocks.STRIPPED_CRIMSON_STEM);
            blocks.add(RFCBlocks.CRIMSON_HYPHAE);
            blocks.add(RFCBlocks.STRIPPED_CRIMSON_HYPHAE);
            blocks.add(RFCBlocks.CRIMSON_PLANKS);
            blocks.add(RFCBlocks.CRIMSON_STAIRS);
            blocks.add(RFCBlocks.CRIMSON_SLAB);
            blocks.add(RFCBlocks.CRIMSON_DOUBLE_SLAB);
            blocks.add(RFCBlocks.CRIMSON_FENCE);
            blocks.add(RFCBlocks.CRIMSON_FENCE_GATE);
            blocks.add(RFCBlocks.CRIMSON_DOOR);
            blocks.add(RFCBlocks.CRIMSON_TRAPDOOR);
            blocks.add(RFCBlocks.CRIMSON_TRAPDOOR_WATERLOGGED);
            blocks.add(RFCBlocks.CRIMSON_BUTTON);
            blocks.add(RFCBlocks.CRIMSON_PRESSURE_PLATE);
            blocks.add(RFCBlocks.CRIMSON_SIGN);
            blocks.add(RFCBlocks.CRIMSON_WALL_SIGN);
        }
        if (RFCItems.isWarpedWoodEnabled()) {
            blocks.add(RFCBlocks.WARPED_STEM);
            blocks.add(RFCBlocks.STRIPPED_WARPED_STEM);
            blocks.add(RFCBlocks.WARPED_HYPHAE);
            blocks.add(RFCBlocks.STRIPPED_WARPED_HYPHAE);
            blocks.add(RFCBlocks.WARPED_WART_BLOCK);
            blocks.add(RFCBlocks.WARPED_PLANKS);
            blocks.add(RFCBlocks.WARPED_STAIRS);
            blocks.add(RFCBlocks.WARPED_SLAB);
            blocks.add(RFCBlocks.WARPED_DOUBLE_SLAB);
            blocks.add(RFCBlocks.WARPED_FENCE);
            blocks.add(RFCBlocks.WARPED_FENCE_GATE);
            blocks.add(RFCBlocks.WARPED_DOOR);
            blocks.add(RFCBlocks.WARPED_TRAPDOOR);
            blocks.add(RFCBlocks.WARPED_TRAPDOOR_WATERLOGGED);
            blocks.add(RFCBlocks.WARPED_BUTTON);
            blocks.add(RFCBlocks.WARPED_PRESSURE_PLATE);
            blocks.add(RFCBlocks.WARPED_SIGN);
            blocks.add(RFCBlocks.WARPED_WALL_SIGN);
        }
        if (RFCItems.isCrimsonWoodEnabled() || RFCItems.isWarpedWoodEnabled()) {
            blocks.add(RFCBlocks.SHROOMLIGHT);
        }
        for (RFCCustomRawOres.Entry entry : RFCCustomRawOres.entries()) {
            if (entry.isEnabled()) {
                blocks.add(entry.block());
            }
        }
        blocks.add(RFCBlocks.BARREL);
        blocks.add(RFCBlocks.CAMPFIRE);
        Collections.addAll(blocks, RFCBlocks.SOUL_SOIL, RFCBlocks.SOUL_FIRE,
                RFCBlocks.SOUL_TORCH, RFCBlocks.SOUL_LANTERN, RFCBlocks.SOUL_CAMPFIRE);
        blocks.add(RFCBlocks.SMOKER);
        blocks.add(RFCBlocks.BLAST_FURNACE);
        blocks.add(RFCBlocks.COMPOSTER);
        blocks.add(RFCBlocks.STONECUTTER);
        blocks.add(RFCBlocks.GRINDSTONE);
        blocks.add(RFCBlocks.CARTOGRAPHY_TABLE);
        blocks.add(RFCBlocks.LOOM);
        blocks.add(RFCBlocks.LECTERN);
        blocks.add(RFCBlocks.FLETCHING_TABLE);
        blocks.add(RFCBlocks.SMITHING_TABLE);
        blocks.add(RFCBlocks.BELL);
        blocks.add(RFCBlocks.JIGSAW);
        blocks.addAll(RFCStoneDecor.blocks());
        if (RFCItems.isBlackstoneEnabled()) {
            Collections.addAll(blocks, RFCBlocks.BLACKSTONE, RFCBlocks.POLISHED_BLACKSTONE, RFCBlocks.POLISHED_BLACKSTONE_BRICKS, RFCBlocks.CRACKED_POLISHED_BLACKSTONE_BRICKS, RFCBlocks.CHISELED_POLISHED_BLACKSTONE, RFCBlocks.GILDED_BLACKSTONE, RFCBlocks.BLACKSTONE_STAIRS, RFCBlocks.POLISHED_BLACKSTONE_STAIRS, RFCBlocks.POLISHED_BLACKSTONE_BRICK_STAIRS, RFCBlocks.BLACKSTONE_WALL, RFCBlocks.POLISHED_BLACKSTONE_WALL, RFCBlocks.POLISHED_BLACKSTONE_BRICK_WALL, RFCBlocks.POLISHED_BLACKSTONE_BUTTON, RFCBlocks.POLISHED_BLACKSTONE_PRESSURE_PLATE, RFCBlocks.BLACKSTONE_SLAB, RFCBlocks.POLISHED_BLACKSTONE_SLAB, RFCBlocks.POLISHED_BLACKSTONE_BRICK_SLAB, RFCBlocks.BLACKSTONE_DOUBLE_SLAB, RFCBlocks.POLISHED_BLACKSTONE_DOUBLE_SLAB, RFCBlocks.POLISHED_BLACKSTONE_BRICK_DOUBLE_SLAB);
        }
        if (RFCItems.isQuartzBricksEnabled()) {
            blocks.add(RFCBlocks.QUARTZ_BRICKS);
        }
        if (RFCItems.isCryingObsidianEnabled()) {
            blocks.add(RFCBlocks.CRYING_OBSIDIAN);
        }
        Collections.addAll(blocks, RFCBlocks.CHISELED_NETHER_BRICKS, RFCBlocks.CRACKED_NETHER_BRICKS);
        Collections.addAll(blocks, RFCBlocks.TARGET, RFCBlocks.LODESTONE, RFCBlocks.RESPAWN_ANCHOR);
        Collections.addAll(blocks,RFCBlocks.BASALT,RFCBlocks.POLISHED_BASALT,RFCBlocks.NETHER_GOLD_ORE);
        blocks.removeIf(block -> !RFCItems.shouldRegisterBlock(block));
        event.getRegistry().registerAll(blocks.toArray(new net.minecraft.block.Block[0]));
        WaterloggedBlockApi.prepareUniversalStateCarriers(event.getRegistry());
        CopperWeathering.rebuildEffectiveMappings();
        registerFlammability();
    }

    @SubscribeEvent
    public static void remapRawOreBlocks(
            RegistryEvent.MissingMappings<net.minecraft.block.Block> event) {
        for (RegistryEvent.MissingMappings.Mapping<net.minecraft.block.Block> mapping
                : event.getAllMappings()) {
            if (isLegacyNetherWartBlock(mapping.key)) {
                mapping.remap(net.minecraft.init.Blocks.NETHER_WART_BLOCK);
                continue;
            }
            net.minecraft.block.Block legacyDeepslate = RFCDeepslateOreCompat.legacyBlock(mapping.key);
            if (legacyDeepslate != null) {
                mapping.remap(legacyDeepslate);
            }
        }
        if (Loader.isModLoaded("suikerawore")) {
            return;
        }
        for (RegistryEvent.MissingMappings.Mapping<net.minecraft.block.Block> mapping
                : event.getAllMappings()) {
            int index = rawOreMigrationIndex(mapping.key, "raw_block_");
            if (index >= 0 && RFCItems.isBlockRegistered(RFCBlocks.RAW_ORE_BLOCKS[index])) {
                mapping.remap(RFCBlocks.RAW_ORE_BLOCKS[index]);
            }
        }
    }

    @SubscribeEvent
    public static void remapRawOreItems(
            RegistryEvent.MissingMappings<net.minecraft.item.Item> event) {
        for (RegistryEvent.MissingMappings.Mapping<net.minecraft.item.Item> mapping : event.getAllMappings()) {
            net.minecraft.block.Block legacyOak = legacyOakBlock(mapping.key);
            if (legacyOak != null) {
                mapping.remap(net.minecraft.item.Item.getItemFromBlock(legacyOak));
                continue;
            }
            if (isLegacyNetherWartBlock(mapping.key)) {
                mapping.remap(net.minecraft.item.Item.getItemFromBlock(
                        net.minecraft.init.Blocks.NETHER_WART_BLOCK));
                continue;
            }
            net.minecraft.item.Item legacyDeepslate = RFCDeepslateOreCompat.legacyItem(mapping.key);
            if (legacyDeepslate != null) {
                mapping.remap(legacyDeepslate);
            }
        }
        if (Loader.isModLoaded("suikerawore")) {
            return;
        }
        for (RegistryEvent.MissingMappings.Mapping<net.minecraft.item.Item> mapping
                : event.getAllMappings()) {
            int rawIndex = rawOreMigrationIndex(mapping.key, "raw_");
            if (rawIndex >= 0 && RFCItems.isItemRegistered(RFCItems.RAW_ORE_ITEMS[rawIndex])) {
                mapping.remap(RFCItems.RAW_ORE_ITEMS[rawIndex]);
                continue;
            }
            int blockIndex = rawOreMigrationIndex(mapping.key, "raw_block_");
            if (blockIndex >= 0
                    && RFCItems.isItemRegistered(RFCItems.RAW_ORE_BLOCK_ITEMS[blockIndex])) {
                mapping.remap(RFCItems.RAW_ORE_BLOCK_ITEMS[blockIndex]);
            }
        }
    }

    private static net.minecraft.block.Block legacyOakBlock(ResourceLocation key) {
        if (!RetrofutureCore.MODID.equals(key.getNamespace())) {
            return null;
        }
        switch (key.getPath()) {
            case "oak_button": return net.minecraft.init.Blocks.WOODEN_BUTTON;
            case "oak_pressure_plate": return net.minecraft.init.Blocks.WOODEN_PRESSURE_PLATE;
            case "oak_trapdoor": return net.minecraft.init.Blocks.TRAPDOOR;
            default: return null;
        }
    }

    private static int rawOreMigrationIndex(ResourceLocation key, String prefix) {
        if (key == null || !"suikerawore".equals(key.getNamespace())
                || !key.getPath().startsWith(prefix)) {
            return -1;
        }
        String name = key.getPath().substring(prefix.length());
        for (int i = 0; i < RFCRawOres.NAMES.length; i++) {
            if (RFCRawOres.NAMES[i].equals(name)) {
                return i;
            }
        }
        return -1;
    }

    private static boolean isLegacyNetherWartBlock(ResourceLocation key) {
        return key != null && RetrofutureCore.MODID.equals(key.getNamespace())
                && "nether_wart_block".equals(key.getPath());
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void registerEntities(RegistryEvent.Register<EntityEntry> event) {
        List<EntityEntry> entities = new ArrayList<>();
        if (RFCEntities.isLocalGlowSquidEnabled()) {
            entities.add(entity(RFCEntities.GLOW_SQUID_ID,
                    com.canoestudio.retrofuturecore.common.entity.EntityGlowSquid.class,
                    "glow_squid", 0, 64, 1, 0x095B71, 0x85F1FF));
            net.minecraft.entity.EntitySpawnPlacementRegistry.setPlacementType(
                    com.canoestudio.retrofuturecore.common.entity.EntityGlowSquid.class,
                    net.minecraft.entity.EntityLiving.SpawnPlacementType.IN_WATER);
        }
        if (RFCEntities.isLocalTurtleEnabled()) {
            entities.add(entity(RFCEntities.TURTLE_ID,
                    com.canoestudio.retrofuturecore.common.entity.EntityTurtle.class,
                    "turtle", 1, 80, 3, 0x3B6C55, 0xA6E8AD));
            net.minecraft.entity.EntitySpawnPlacementRegistry.setPlacementType(
                    com.canoestudio.retrofuturecore.common.entity.EntityTurtle.class,
                    net.minecraft.entity.EntityLiving.SpawnPlacementType.ON_GROUND);
        }
        if (RFCEntities.isLocalAxolotlEnabled()) {
            entities.add(entity(RFCEntities.AXOLOTL_ID,
                    com.canoestudio.retrofuturecore.common.entity.EntityAxolotl.class,
                    "axolotl", 5, 80, 3, 0xFBC1E3, 0xA62D74));
            net.minecraft.entity.EntitySpawnPlacementRegistry.setPlacementType(
                    com.canoestudio.retrofuturecore.common.entity.EntityAxolotl.class,
                    net.minecraft.entity.EntityLiving.SpawnPlacementType.IN_WATER);
        }
        if (RFCEntities.isLocalGoatEnabled()) {
            entities.add(entity(RFCEntities.GOAT_ID,
                    com.canoestudio.retrofuturecore.common.entity.EntityGoat.class,
                    "goat", 6, 80, 3, 0xAFAFAD, 0x876C57));
            net.minecraft.entity.EntitySpawnPlacementRegistry.setPlacementType(
                    com.canoestudio.retrofuturecore.common.entity.EntityGoat.class,
                    net.minecraft.entity.EntityLiving.SpawnPlacementType.ON_GROUND);
        }
        if (RFCEntities.isLocalBeeEnabled()) {
            entities.add(entity(RFCEntities.BEE_ID,
                    com.canoestudio.retrofuturecore.common.entity.EntityBee.class,
                    "bee", 2, 64, 3, 0xE5D5A0, 0xA45E32));
        }
        if (RFCEntities.isLocalPhantomEnabled()) {
            entities.add(entity(RFCEntities.PHANTOM_ID,
                    com.canoestudio.retrofuturecore.common.entity.EntityPhantom.class,
                    "phantom", 3, 80, 1, 0x43518A, 0x88FF00));
        }
        if (RFCEntities.isLocalGlowItemFrameEnabled()) {
            entities.add(entity(RFCEntities.GLOW_ITEM_FRAME_ID,
                    com.canoestudio.retrofuturecore.common.entity.EntityGlowItemFrame.class,
                    "glow_item_frame", 4, 64, 1));
        }
        if (RFCEntities.isLocalCodEnabled()) {
            entities.add(entity(RFCEntities.COD_ID,
                    com.canoestudio.retrofuturecore.common.entity.EntityCod.class,
                    "cod", 7, 64, 3, 0xC1A76A, 0xE5D5EB));
            net.minecraft.entity.EntitySpawnPlacementRegistry.setPlacementType(
                    com.canoestudio.retrofuturecore.common.entity.EntityCod.class,
                    net.minecraft.entity.EntityLiving.SpawnPlacementType.IN_WATER);
        }
        if (RFCEntities.isLocalSalmonEnabled()) {
            entities.add(entity(RFCEntities.SALMON_ID,
                    com.canoestudio.retrofuturecore.common.entity.EntitySalmon.class,
                    "salmon", 8, 64, 3, 0xA02E30, 0x0E1215));
            net.minecraft.entity.EntitySpawnPlacementRegistry.setPlacementType(
                    com.canoestudio.retrofuturecore.common.entity.EntitySalmon.class,
                    net.minecraft.entity.EntityLiving.SpawnPlacementType.IN_WATER);
        }
        if (RFCEntities.isLocalPufferfishEnabled()) {
            entities.add(entity(RFCEntities.PUFFERFISH_ID,
                    com.canoestudio.retrofuturecore.common.entity.EntityPufferfish.class,
                    "pufferfish", 9, 64, 3, 0xF6A25A, 0x37C9D2));
            net.minecraft.entity.EntitySpawnPlacementRegistry.setPlacementType(
                    com.canoestudio.retrofuturecore.common.entity.EntityPufferfish.class,
                    net.minecraft.entity.EntityLiving.SpawnPlacementType.IN_WATER);
        }
        if (RFCEntities.isLocalTropicalFishEnabled()) {
            entities.add(entity(RFCEntities.TROPICAL_FISH_ID,
                    com.canoestudio.retrofuturecore.common.entity.EntityTropicalFish.class,
                    "tropical_fish", 10, 64, 3, 0xEF6915, 0xFFF9EF));
            net.minecraft.entity.EntitySpawnPlacementRegistry.setPlacementType(
                    com.canoestudio.retrofuturecore.common.entity.EntityTropicalFish.class,
                    net.minecraft.entity.EntityLiving.SpawnPlacementType.IN_WATER);
        }
        if (RFCEntities.isLocalDolphinEnabled()) {
            entities.add(entity(RFCEntities.DOLPHIN_ID,
                    com.canoestudio.retrofuturecore.common.entity.EntityDolphin.class,
                    "dolphin", 11, 80, 3, 0x223B4D, 0xF9F9F9));
            net.minecraft.entity.EntitySpawnPlacementRegistry.setPlacementType(
                    com.canoestudio.retrofuturecore.common.entity.EntityDolphin.class,
                    net.minecraft.entity.EntityLiving.SpawnPlacementType.IN_WATER);
        }
        if (RFCEntities.isLocalDrownedEnabled()) {
            entities.add(entity(RFCEntities.DROWNED_ID,
                    com.canoestudio.retrofuturecore.common.entity.EntityDrowned.class,
                    "drowned", 12, 80, 3, 0x8FF1D7, 0x799C65));
            net.minecraft.entity.EntitySpawnPlacementRegistry.setPlacementType(
                    com.canoestudio.retrofuturecore.common.entity.EntityDrowned.class,
                    net.minecraft.entity.EntityLiving.SpawnPlacementType.IN_WATER);
        }
        if (RFCEntities.isLocalCatEnabled()) {
            entities.add(entity(RFCEntities.CAT_ID,
                    com.canoestudio.retrofuturecore.common.entity.EntityCat.class,
                    "cat", 14, 80, 3, 0x3B3834, 0xD6C6A8));
            net.minecraft.entity.EntitySpawnPlacementRegistry.setPlacementType(
                    com.canoestudio.retrofuturecore.common.entity.EntityCat.class,
                    net.minecraft.entity.EntityLiving.SpawnPlacementType.ON_GROUND);
        }
        if (RFCEntities.isLocalFoxEnabled()) {
            entities.add(entity(RFCEntities.FOX_ID,
                    com.canoestudio.retrofuturecore.common.entity.EntityFox.class,
                    "fox", 15, 80, 3, 0xC86732, 0xE7E4DD));
            net.minecraft.entity.EntitySpawnPlacementRegistry.setPlacementType(
                    com.canoestudio.retrofuturecore.common.entity.EntityFox.class,
                    net.minecraft.entity.EntityLiving.SpawnPlacementType.ON_GROUND);
        }
        if (RFCEntities.isLocalPandaEnabled()) {
            entities.add(entity(RFCEntities.PANDA_ID,
                    com.canoestudio.retrofuturecore.common.entity.EntityPanda.class,
                    "panda", 16, 80, 3, 0xD9D9D9, 0x302B2B));
            net.minecraft.entity.EntitySpawnPlacementRegistry.setPlacementType(
                    com.canoestudio.retrofuturecore.common.entity.EntityPanda.class,
                    net.minecraft.entity.EntityLiving.SpawnPlacementType.ON_GROUND);
        }
        if (RFCEntities.isLocalPillagerEnabled()) {
            entities.add(entity(RFCEntities.PILLAGER_ID,
                    com.canoestudio.retrofuturecore.common.entity.EntityPillager.class,
                    "pillager", 18, 80, 3, 0x532E2E, 0x6D7F82));
            net.minecraft.entity.EntitySpawnPlacementRegistry.setPlacementType(
                    com.canoestudio.retrofuturecore.common.entity.EntityPillager.class,
                    net.minecraft.entity.EntityLiving.SpawnPlacementType.ON_GROUND);
        }
        if (RFCEntities.isLocalRavagerEnabled()) {
            entities.add(entity(RFCEntities.RAVAGER_ID,
                    com.canoestudio.retrofuturecore.common.entity.EntityRavager.class,
                    "ravager", 19, 80, 3, 0x756B5B, 0x463B2E));
            net.minecraft.entity.EntitySpawnPlacementRegistry.setPlacementType(
                    com.canoestudio.retrofuturecore.common.entity.EntityRavager.class,
                    net.minecraft.entity.EntityLiving.SpawnPlacementType.ON_GROUND);
        }
        if (RFCEntities.isLocalWanderingTraderEnabled()) {
            entities.add(entity(RFCEntities.WANDERING_TRADER_ID,
                    com.canoestudio.retrofuturecore.common.entity.EntityWanderingTrader.class,
                    "wandering_trader", 20, 80, 3, 0x456296, 0xAB8D50));
            net.minecraft.entity.EntitySpawnPlacementRegistry.setPlacementType(
                    com.canoestudio.retrofuturecore.common.entity.EntityWanderingTrader.class,
                    net.minecraft.entity.EntityLiving.SpawnPlacementType.ON_GROUND);
        }
        if (RFCEntities.isLocalTraderLlamaEnabled()) {
            entities.add(entity(RFCEntities.TRADER_LLAMA_ID,
                    com.canoestudio.retrofuturecore.common.entity.EntityTraderLlama.class,
                    "trader_llama", 21, 80, 3, 0xEAA430, 0x456296));
            net.minecraft.entity.EntitySpawnPlacementRegistry.setPlacementType(
                    com.canoestudio.retrofuturecore.common.entity.EntityTraderLlama.class,
                    net.minecraft.entity.EntityLiving.SpawnPlacementType.ON_GROUND);
        }
        if (RFCEntities.isLocalPiglinEnabled()) {
            entities.add(entity(RFCEntities.PIGLIN_ID, com.canoestudio.retrofuturecore.common.entity.EntityPiglin.class,
                    "piglin", 25, 80, 3, 0x995F40, 0xF9F3A4));
            net.minecraft.entity.EntitySpawnPlacementRegistry.setPlacementType(
                    com.canoestudio.retrofuturecore.common.entity.EntityPiglin.class,
                    net.minecraft.entity.EntityLiving.SpawnPlacementType.ON_GROUND);
        }
        if (RFCEntities.isLocalPiglinBruteEnabled()) {
            entities.add(entity(RFCEntities.PIGLIN_BRUTE_ID, com.canoestudio.retrofuturecore.common.entity.EntityPiglinBrute.class,
                    "piglin_brute", 26, 80, 3, 0x592A10, 0xF9F3A4));
        }
        if (RFCEntities.isLocalStriderEnabled()) {
            entities.add(entity(RFCEntities.STRIDER_ID,
                    com.canoestudio.retrofuturecore.common.entity.EntityStrider.class,
                    "strider", 24, 100, 3, 0x9C3436, 0x4D494D));
            net.minecraft.entity.EntitySpawnPlacementRegistry.setPlacementType(
                    com.canoestudio.retrofuturecore.common.entity.EntityStrider.class,
                    com.canoestudio.retrofuturecore.common.world.nether.NetherSpawns.lavaPlacement());
        }
        if (RFCEntities.isLocalHoglinEnabled()) {
            entities.add(entity(RFCEntities.HOGLIN_ID,
                    com.canoestudio.retrofuturecore.common.entity.EntityHoglin.class,
                    "hoglin", 22, 80, 3, 0xC66E55, 0x5F6464));
            net.minecraft.entity.EntitySpawnPlacementRegistry.setPlacementType(
                    com.canoestudio.retrofuturecore.common.entity.EntityHoglin.class,
                    net.minecraft.entity.EntityLiving.SpawnPlacementType.ON_GROUND);
        }
        if (RFCEntities.isLocalZoglinEnabled()) {
            entities.add(entity(RFCEntities.ZOGLIN_ID,
                    com.canoestudio.retrofuturecore.common.entity.EntityZoglin.class,
                    "zoglin", 23, 80, 3, 0xC66E55, 0xE6E6E6));
            net.minecraft.entity.EntitySpawnPlacementRegistry.setPlacementType(
                    com.canoestudio.retrofuturecore.common.entity.EntityZoglin.class,
                    net.minecraft.entity.EntityLiving.SpawnPlacementType.ON_GROUND);
        }
        if (RFCEntities.isLocalTridentProjectileEnabled()) {
            entities.add(entity(RFCEntities.TRIDENT_ID,
                    com.canoestudio.retrofuturecore.common.entity.EntityTrident.class,
                    "trident", 13, 64, 10));
        }
        if (RFCItems.isLocalCrossbowEnabled()) {
            entities.add(EntityEntryBuilder.<com.canoestudio.retrofuturecore.common.entity.EntityCrossbowArrow>create()
                    .entity(com.canoestudio.retrofuturecore.common.entity.EntityCrossbowArrow.class)
                    .id(RFCEntities.CROSSBOW_ARROW_ID, 17)
                    .name(RetrofutureCore.MODID + ".crossbow_arrow")
                    .tracker(64, 20, false)
                    .build());
        }
        event.getRegistry().registerAll(entities.toArray(new EntityEntry[0]));
    }

    private static <E extends net.minecraft.entity.Entity> EntityEntry entity(
            ResourceLocation id, Class<? extends E> type, String name, int networkId,
            int trackingRange, int updateFrequency) {
        return EntityEntryBuilder.<E>create()
                .entity(type)
                .id(id, networkId)
                .name(RetrofutureCore.MODID + "." + name)
                .tracker(trackingRange, updateFrequency, true)
                .build();
    }

    private static <E extends net.minecraft.entity.Entity> EntityEntry entity(
            ResourceLocation id, Class<? extends E> type, String name, int networkId,
            int trackingRange, int updateFrequency, int primaryEgg, int secondaryEgg) {
        return EntityEntryBuilder.<E>create()
                .entity(type)
                .id(id, networkId)
                .name(RetrofutureCore.MODID + "." + name)
                .tracker(trackingRange, updateFrequency, true)
                .egg(primaryEgg, secondaryEgg)
                .build();
    }

    private static void addDeepslateBlocks(List<net.minecraft.block.Block> blocks) {
        blocks.add(RFCBlocks.DEEPSLATE);
        blocks.add(RFCBlocks.COBBLED_DEEPSLATE);
        blocks.add(RFCBlocks.POLISHED_DEEPSLATE);
        blocks.add(RFCBlocks.DEEPSLATE_BRICKS);
        blocks.add(RFCBlocks.CRACKED_DEEPSLATE_BRICKS);
        blocks.add(RFCBlocks.DEEPSLATE_TILES);
        blocks.add(RFCBlocks.CRACKED_DEEPSLATE_TILES);
        blocks.add(RFCBlocks.CHISELED_DEEPSLATE);
        blocks.add(RFCBlocks.TUFF);
        blocks.add(RFCBlocks.INFESTED_DEEPSLATE);
        blocks.add(RFCBlocks.COBBLED_DEEPSLATE_STAIRS);
        blocks.add(RFCBlocks.POLISHED_DEEPSLATE_STAIRS);
        blocks.add(RFCBlocks.DEEPSLATE_BRICK_STAIRS);
        blocks.add(RFCBlocks.DEEPSLATE_TILE_STAIRS);
        blocks.add(RFCBlocks.COBBLED_DEEPSLATE_SLAB);
        blocks.add(RFCBlocks.COBBLED_DEEPSLATE_DOUBLE_SLAB);
        blocks.add(RFCBlocks.POLISHED_DEEPSLATE_SLAB);
        blocks.add(RFCBlocks.POLISHED_DEEPSLATE_DOUBLE_SLAB);
        blocks.add(RFCBlocks.DEEPSLATE_BRICK_SLAB);
        blocks.add(RFCBlocks.DEEPSLATE_BRICK_DOUBLE_SLAB);
        blocks.add(RFCBlocks.DEEPSLATE_TILE_SLAB);
        blocks.add(RFCBlocks.DEEPSLATE_TILE_DOUBLE_SLAB);
        blocks.add(RFCBlocks.COBBLED_DEEPSLATE_WALL);
        blocks.add(RFCBlocks.POLISHED_DEEPSLATE_WALL);
        blocks.add(RFCBlocks.DEEPSLATE_BRICK_WALL);
        blocks.add(RFCBlocks.DEEPSLATE_TILE_WALL);
        blocks.add(RFCBlocks.DEEPSLATE_COAL_ORE);
        blocks.add(RFCBlocks.DEEPSLATE_IRON_ORE);
        blocks.add(RFCBlocks.DEEPSLATE_GOLD_ORE);
        blocks.add(RFCBlocks.DEEPSLATE_REDSTONE_ORE);
        blocks.add(RFCBlocks.DEEPSLATE_LAPIS_ORE);
        blocks.add(RFCBlocks.DEEPSLATE_DIAMOND_ORE);
        blocks.add(RFCBlocks.DEEPSLATE_EMERALD_ORE);
    }

    private static void registerFlammability() {
        setFireInfoIfRegistered(RFCBlocks.SWEET_BERRY_BUSH, 60, 100);
        setFireInfoIfRegistered(RFCBlocks.CAVE_VINES, 15, 60);
        setFireInfoIfRegistered(RFCBlocks.CAVE_VINES_PLANT, 15, 60);
        setFireInfoIfRegistered(RFCBlocks.AZALEA, 30, 60);
        setFireInfoIfRegistered(RFCBlocks.FLOWERING_AZALEA, 30, 60);
        setFireInfoIfRegistered(RFCBlocks.AZALEA_LEAVES, 30, 60);
        setFireInfoIfRegistered(RFCBlocks.FLOWERING_AZALEA_LEAVES, 30, 60);
        setFireInfoIfRegistered(RFCBlocks.SMALL_DRIPLEAF, 60, 100);
        setFireInfoIfRegistered(RFCBlocks.BIG_DRIPLEAF_STEM, 60, 100);
        setFireInfoIfRegistered(RFCBlocks.BIG_DRIPLEAF, 60, 100);
        setFireInfoIfRegistered(RFCBlocks.HANGING_ROOTS, 30, 60);
        setFireInfoIfRegistered(RFCBlocks.SPORE_BLOSSOM, 60, 100);
        setFireInfoIfRegistered(RFCBlocks.BEE_NEST, 30, 20);
        setFireInfoIfRegistered(RFCBlocks.BEEHIVE, 5, 20);
        for (net.minecraft.block.Block block : RFCBlocks.WOODS) {
            setFireInfoIfRegistered(block, 5, 5);
        }
        for (net.minecraft.block.Block block : RFCBlocks.STRIPPED_LOGS) {
            setFireInfoIfRegistered(block, 5, 5);
        }
        for (net.minecraft.block.Block block : RFCBlocks.STRIPPED_WOODS) {
            setFireInfoIfRegistered(block, 5, 5);
        }
        for (net.minecraft.block.Block block : RFCBlocks.OVERWORLD_TRAPDOORS) {
            setFireInfoIfRegistered(block, 5, 20);
        }
        for (net.minecraft.block.Block block : RFCBlocks.OVERWORLD_BUTTONS) {
            setFireInfoIfRegistered(block, 5, 20);
        }
        for (net.minecraft.block.Block block : RFCBlocks.OVERWORLD_PRESSURE_PLATES) {
            setFireInfoIfRegistered(block, 5, 20);
        }
    }

    private static void setFireInfoIfRegistered(net.minecraft.block.Block block,
                                                int encouragement, int flammability) {
        if (RFCItems.isBlockRegistered(block)) {
            net.minecraft.init.Blocks.FIRE.setFireInfo(block, encouragement, flammability);
        }
    }

    @SubscribeEvent
    public static void registerBiomes(RegistryEvent.Register<Biome> event) {
        event.getRegistry().register(RFCBiomes.BAMBOO_JUNGLE);
        event.getRegistry().registerAll(RFCBiomes.MOUNTAIN_BIOMES);
        event.getRegistry().registerAll(RFCBiomes.OCEAN_BIOMES);
        BiomeDictionary.addTypes(RFCBiomes.BAMBOO_JUNGLE, BiomeDictionary.Type.JUNGLE,
                BiomeDictionary.Type.FOREST, BiomeDictionary.Type.HOT,
                BiomeDictionary.Type.WET);
        BiomeDictionary.addTypes(RFCBiomes.MEADOW, BiomeDictionary.Type.MOUNTAIN,
                BiomeDictionary.Type.PLAINS, BiomeDictionary.Type.LUSH);
        BiomeDictionary.addTypes(RFCBiomes.GROVE, BiomeDictionary.Type.MOUNTAIN,
                BiomeDictionary.Type.FOREST, BiomeDictionary.Type.CONIFEROUS,
                BiomeDictionary.Type.COLD, BiomeDictionary.Type.SNOWY);
        BiomeDictionary.addTypes(RFCBiomes.SNOWY_SLOPES, BiomeDictionary.Type.MOUNTAIN,
                BiomeDictionary.Type.COLD, BiomeDictionary.Type.SNOWY, BiomeDictionary.Type.SPARSE);
        BiomeDictionary.addTypes(RFCBiomes.JAGGED_PEAKS, BiomeDictionary.Type.MOUNTAIN,
                BiomeDictionary.Type.COLD, BiomeDictionary.Type.SNOWY, BiomeDictionary.Type.SPARSE);
        BiomeDictionary.addTypes(RFCBiomes.FROZEN_PEAKS, BiomeDictionary.Type.MOUNTAIN,
                BiomeDictionary.Type.COLD, BiomeDictionary.Type.SNOWY, BiomeDictionary.Type.SPARSE);
        BiomeDictionary.addTypes(RFCBiomes.STONY_PEAKS, BiomeDictionary.Type.MOUNTAIN,
                BiomeDictionary.Type.HOT, BiomeDictionary.Type.DRY, BiomeDictionary.Type.SPARSE);
        BiomeDictionary.addTypes(RFCBiomes.WARM_OCEAN, BiomeDictionary.Type.OCEAN,
                BiomeDictionary.Type.HOT, BiomeDictionary.Type.WET);
        BiomeDictionary.addTypes(RFCBiomes.LUKEWARM_OCEAN, BiomeDictionary.Type.OCEAN,
                BiomeDictionary.Type.WET);
        BiomeDictionary.addTypes(RFCBiomes.COLD_OCEAN, BiomeDictionary.Type.OCEAN,
                BiomeDictionary.Type.COLD, BiomeDictionary.Type.WET);
        BiomeDictionary.addTypes(RFCBiomes.FROZEN_OCEAN, BiomeDictionary.Type.OCEAN,
                BiomeDictionary.Type.COLD, BiomeDictionary.Type.SNOWY, BiomeDictionary.Type.WET);
        BiomeDictionary.addTypes(RFCBiomes.DEEP_LUKEWARM_OCEAN, BiomeDictionary.Type.OCEAN,
                BiomeDictionary.Type.WET);
        BiomeDictionary.addTypes(RFCBiomes.DEEP_COLD_OCEAN, BiomeDictionary.Type.OCEAN,
                BiomeDictionary.Type.COLD, BiomeDictionary.Type.WET);
        BiomeDictionary.addTypes(RFCBiomes.DEEP_FROZEN_OCEAN, BiomeDictionary.Type.OCEAN,
                BiomeDictionary.Type.COLD, BiomeDictionary.Type.SNOWY, BiomeDictionary.Type.WET);
        if (RFCItems.isCrimsonEnabled()) {
            event.getRegistry().register(RFCBiomes.CRIMSON_FOREST);
            BiomeDictionary.addTypes(RFCBiomes.CRIMSON_FOREST, BiomeDictionary.Type.NETHER,
                    BiomeDictionary.Type.HOT, BiomeDictionary.Type.DRY, BiomeDictionary.Type.SPOOKY);
        }
        if (RFCItems.isWarpedEnabled()) {
            event.getRegistry().register(RFCBiomes.WARPED_FOREST);
            BiomeDictionary.addTypes(RFCBiomes.WARPED_FOREST, BiomeDictionary.Type.NETHER,
                    BiomeDictionary.Type.HOT, BiomeDictionary.Type.DRY, BiomeDictionary.Type.SPOOKY);
        }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void registerItems(RegistryEvent.Register<net.minecraft.item.Item> event) {
        RFCRawOreOreDictionaryCompat.register();
        RFCDeepslateOreCompat.registerItems();
        List<net.minecraft.item.Item> items = new ArrayList<>();
        if (RFCItems.isFlowersEnabled()) {
            Collections.addAll(items, RFCItems.CORNFLOWER, RFCItems.LILY_OF_THE_VALLEY, RFCItems.WITHER_ROSE,
                    RFCItems.GOLDEN_DANDELION);
        }
        Collections.addAll(items, RFCItems.WHITE_DYE, RFCItems.BLACK_DYE,
                RFCItems.BLUE_DYE, RFCItems.BROWN_DYE);
        items.add(RFCItems.SUSPICIOUS_STEW);
        items.add(RFCItems.WARPED_FUNGUS_ON_A_STICK);
        items.add(RFCItems.LEATHER_HORSE_ARMOR);
        if (RFCItems.isBambooEnabled()) {
            items.add(RFCItems.BAMBOO);
        }
        if (RFCItems.isScaffoldingEnabled()) {
            items.add(RFCItems.SCAFFOLDING);
        }
        if (RFCItems.isSweetBerryEnabled()) {
            items.add(RFCItems.SWEET_BERRIES);
        }
        if (RFCItems.isMossEnabled()) {
            items.add(RFCItems.MOSS_BLOCK);
            items.add(RFCItems.MOSS_CARPET);
        }
        if (RFCItems.isGlowBerryEnabled()) {
            items.add(RFCItems.GLOW_BERRIES);
        }
        if (RFCItems.isAzaleaEnabled()) {
            items.add(RFCItems.AZALEA);
            items.add(RFCItems.FLOWERING_AZALEA);
            items.add(RFCItems.AZALEA_LEAVES);
            items.add(RFCItems.FLOWERING_AZALEA_LEAVES);
        }
        if (RFCItems.isDripleafEnabled()) {
            items.add(RFCItems.SMALL_DRIPLEAF);
            items.add(RFCItems.BIG_DRIPLEAF);
        }
        if (RFCItems.isRootedDirtEnabled()) {
            items.add(RFCItems.ROOTED_DIRT);
        }
        if (RFCItems.isHangingRootsEnabled()) {
            items.add(RFCItems.HANGING_ROOTS);
        }
        if (RFCItems.isSporeBlossomEnabled()) {
            items.add(RFCItems.SPORE_BLOSSOM);
        }
        if (RFCItems.isGlowLichenEnabled()) {
            items.add(RFCItems.GLOW_LICHEN);
        }
        if (RFCEntities.isGlowSquidEnabled()) {
            items.add(RFCItems.GLOW_INK_SAC);
        }
        if (RFCItems.isGlowItemFrameEnabled()) {
            items.add(RFCItems.GLOW_ITEM_FRAME);
        }
        if (RFCItems.isKelpEnabled()) {
            items.add(RFCItems.KELP);
            items.add(RFCItems.DRIED_KELP);
            items.add(RFCItems.DRIED_KELP_BLOCK);
        }
        if (RFCItems.isSeagrassEnabled()) {
            items.add(RFCItems.SEAGRASS);
        }
        if (RFCItems.isSeaPickleEnabled()) {
            items.add(RFCItems.SEA_PICKLE);
        }
        if (RFCItems.isCoralEnabled()) {
            Collections.addAll(items, RFCItems.CORAL_BLOCK_ITEMS);
            Collections.addAll(items, RFCItems.DEAD_CORAL_BLOCK_ITEMS);
            Collections.addAll(items, RFCItems.CORAL_ITEMS);
            Collections.addAll(items, RFCItems.DEAD_CORAL_ITEMS);
            Collections.addAll(items, RFCItems.CORAL_FAN_ITEMS);
            Collections.addAll(items, RFCItems.DEAD_CORAL_FAN_ITEMS);
        }
        if (RFCItems.isBlueIceEnabled()) {
            items.add(RFCItems.BLUE_ICE);
        }
        if (RFCItems.isStrippedWoodEnabled()) {
            Collections.addAll(items, RFCItems.WOOD_ITEMS);
            Collections.addAll(items, RFCItems.STRIPPED_LOG_ITEMS);
            Collections.addAll(items, RFCItems.STRIPPED_WOOD_ITEMS);
            items.addAll(java.util.Arrays.asList(RFCItems.OVERWORLD_TRAPDOOR_ITEMS).subList(1,
                    RFCItems.OVERWORLD_TRAPDOOR_ITEMS.length));
            items.addAll(java.util.Arrays.asList(RFCItems.OVERWORLD_BUTTON_ITEMS).subList(1,
                    RFCItems.OVERWORLD_BUTTON_ITEMS.length));
            items.addAll(java.util.Arrays.asList(RFCItems.OVERWORLD_PRESSURE_PLATE_ITEMS).subList(1,
                    RFCItems.OVERWORLD_PRESSURE_PLATE_ITEMS.length));
            Collections.addAll(items, RFCItems.WOOD_SIGN_ITEMS);
            for (RFCCustomStrippedWoods.Entry entry : RFCCustomStrippedWoods.entries()) {
                if (entry.isEnabled()) {
                    if (entry.logItem() != null) {
                        items.add(entry.logItem());
                    }
                    if (entry.woodItem() != null) {
                        items.add(entry.woodItem());
                    }
                }
            }
        }
        if (RFCItems.isPumpkinEnabled()) {
            items.add(RFCItems.PUMPKIN);
        }
        if (RFCItems.isPrismarineDecorEnabled()) {
            Collections.addAll(items, RFCItems.PRISMARINE_STAIR_ITEMS);
            Collections.addAll(items, RFCItems.PRISMARINE_SLAB_ITEMS);
        }
        if (RFCItems.isConduitEnabled()) {
            items.add(RFCItems.NAUTILUS_SHELL);
            items.add(RFCItems.HEART_OF_THE_SEA);
            items.add(RFCItems.CONDUIT);
        }
        if (RFCItems.isTridentEnabled()) {
            items.add(RFCItems.TRIDENT);
        }
        if (RFCItems.isLocalCrossbowEnabled()) {
            items.add(RFCItems.CROSSBOW);
        }
        if (RFCItems.isFishEnabled()) {
            Collections.addAll(items, RFCItems.FISH_BUCKETS);
        }
        if (RFCItems.isTurtleEnabled()) {
            items.add(RFCItems.TURTLE_EGG);
            items.add(RFCItems.TURTLE_SCUTE);
            items.add(RFCItems.TURTLE_HELMET);
        }
        if (RFCItems.isAxolotlEnabled()) {
            items.add(RFCItems.AXOLOTL_BUCKET);
        }
        if (RFCItems.isGoatEnabled()) {
            items.add(RFCItems.GOAT_HORN);
        }
        if (RFCItems.isPhantomEnabled()) {
            items.add(RFCItems.PHANTOM_MEMBRANE);
        }
        if (RFCItems.isOthersideEnabled()) {
            items.add(RFCItems.MUSIC_DISC_OTHERSIDE);
        }
        if (RFCItems.isAmethystEnabled()) {
            items.add(RFCItems.AMETHYST_BLOCK);
            items.add(RFCItems.BUDDING_AMETHYST);
            items.add(RFCItems.SMALL_AMETHYST_BUD);
            items.add(RFCItems.MEDIUM_AMETHYST_BUD);
            items.add(RFCItems.LARGE_AMETHYST_BUD);
            items.add(RFCItems.AMETHYST_CLUSTER);
            items.add(RFCItems.CALCITE);
            items.add(RFCItems.SMOOTH_BASALT);
            items.add(RFCItems.TINTED_GLASS);
            items.add(RFCItems.AMETHYST_SHARD);
        }
        if (RFCItems.isNetheriteEnabled()) {
            Collections.addAll(items, RFCItems.NETHERITE_ITEMS);
        }
        if (RFCItems.isDripstoneEnabled()) {
            items.add(RFCItems.DRIPSTONE_BLOCK);
            items.add(RFCItems.POINTED_DRIPSTONE);
        }
        if (RFCItems.isIronChainEnabled()) {
            items.add(RFCItems.IRON_CHAIN);
        }
        if (RFCItems.isLanternEnabled()) {
            items.add(RFCItems.LANTERN);
        }
        if (RFCItems.isLightEnabled()) {
            items.add(RFCItems.LIGHT);
        }
        if (RFCItems.isCandleEnabled()) {
            Collections.addAll(items, RFCItems.CANDLE_ITEMS);
        }
        if (RFCItems.isPowderSnowEnabled()) {
            items.add(RFCItems.POWDER_SNOW);
            items.add(RFCItems.POWDER_SNOW_BUCKET);
        }
        if (RFCItems.isDeepslateEnabled()) {
            addDeepslateItems(items);
            items.addAll(RFCDeepslateOreCompat.items());
        }
        if (RFCItems.isRawOreEnabled()) {
            addRawOreItems(items, false);
        }
        if (RFCItems.isCopperEnabled()) {
            items.add(RFCItems.COPPER_ORE);
            addRawOreItems(items, true);
            items.add(RFCItems.COPPER_INGOT);
            Collections.addAll(items, RFCItems.COPPER_BLOCK_ITEMS);
            Collections.addAll(items, RFCItems.WAXED_COPPER_BLOCK_ITEMS);
            Collections.addAll(items, RFCItems.CUT_COPPER_ITEMS);
            Collections.addAll(items, RFCItems.WAXED_CUT_COPPER_ITEMS);
            Collections.addAll(items, RFCItems.CUT_COPPER_STAIR_ITEMS);
            Collections.addAll(items, RFCItems.WAXED_CUT_COPPER_STAIR_ITEMS);
            Collections.addAll(items, RFCItems.CUT_COPPER_SLAB_ITEMS);
            Collections.addAll(items, RFCItems.WAXED_CUT_COPPER_SLAB_ITEMS);
            Collections.addAll(items, RFCItems.LIGHTNING_ROD_ITEMS);
            Collections.addAll(items, RFCItems.WAXED_LIGHTNING_ROD_ITEMS);
            items.add(RFCItems.SPYGLASS);
            if (RFCItems.isDeepslateEnabled()) {
                items.add(RFCItems.DEEPSLATE_COPPER_ORE);
            }
        }
        if (RFCItems.isHoneyEnabled()) {
            items.add(RFCItems.HONEY_BOTTLE);
            items.add(RFCItems.HONEYCOMB);
            items.add(RFCItems.HONEY_BLOCK);
            items.add(RFCItems.HONEYCOMB_BLOCK);
            items.add(RFCItems.BEE_NEST);
            items.add(RFCItems.BEEHIVE);
        }
        if (RFCItems.isCrimsonEnabled()) {
            items.add(RFCItems.CRIMSON_NYLIUM);
            items.add(RFCItems.CRIMSON_FUNGUS);
            items.add(RFCItems.CRIMSON_ROOTS);
            items.add(RFCItems.WEEPING_VINES);
        }
        if (RFCItems.isWarpedEnabled()) {
            items.add(RFCItems.WARPED_NYLIUM);
            items.add(RFCItems.WARPED_FUNGUS);
            items.add(RFCItems.WARPED_ROOTS);
            items.add(RFCItems.NETHER_SPROUTS);
            items.add(RFCItems.TWISTING_VINES);
        }
        if (RFCItems.isCrimsonWoodEnabled()) {
            items.add(RFCItems.CRIMSON_STEM);
            items.add(RFCItems.STRIPPED_CRIMSON_STEM);
            items.add(RFCItems.CRIMSON_HYPHAE);
            items.add(RFCItems.STRIPPED_CRIMSON_HYPHAE);
            items.add(RFCItems.CRIMSON_PLANKS);
            items.add(RFCItems.CRIMSON_STAIRS);
            items.add(RFCItems.CRIMSON_SLAB);
            items.add(RFCItems.CRIMSON_FENCE);
            items.add(RFCItems.CRIMSON_FENCE_GATE);
            items.add(RFCItems.CRIMSON_DOOR);
            items.add(RFCItems.CRIMSON_TRAPDOOR);
            items.add(RFCItems.CRIMSON_BUTTON);
            items.add(RFCItems.CRIMSON_PRESSURE_PLATE);
            items.add(RFCItems.CRIMSON_SIGN);
        }
        if (RFCItems.isWarpedWoodEnabled()) {
            items.add(RFCItems.WARPED_STEM);
            items.add(RFCItems.STRIPPED_WARPED_STEM);
            items.add(RFCItems.WARPED_HYPHAE);
            items.add(RFCItems.STRIPPED_WARPED_HYPHAE);
            items.add(RFCItems.WARPED_WART_BLOCK);
            items.add(RFCItems.WARPED_PLANKS);
            items.add(RFCItems.WARPED_STAIRS);
            items.add(RFCItems.WARPED_SLAB);
            items.add(RFCItems.WARPED_FENCE);
            items.add(RFCItems.WARPED_FENCE_GATE);
            items.add(RFCItems.WARPED_DOOR);
            items.add(RFCItems.WARPED_TRAPDOOR);
            items.add(RFCItems.WARPED_BUTTON);
            items.add(RFCItems.WARPED_PRESSURE_PLATE);
            items.add(RFCItems.WARPED_SIGN);
        }
        if (RFCItems.isCrimsonWoodEnabled() || RFCItems.isWarpedWoodEnabled()) {
            items.add(RFCItems.SHROOMLIGHT);
        }
        for (RFCCustomRawOres.Entry entry : RFCCustomRawOres.entries()) {
            if (entry.isEnabled()) {
                items.add(entry.item());
                items.add(entry.blockItem());
            }
        }
        items.add(RFCItems.BARREL);
        items.add(RFCItems.CAMPFIRE);
        Collections.addAll(items, RFCItems.SOUL_SOIL, RFCItems.SOUL_TORCH,
                RFCItems.SOUL_LANTERN, RFCItems.SOUL_CAMPFIRE);
        items.add(RFCItems.SMOKER);
        items.add(RFCItems.BLAST_FURNACE);
        items.add(RFCItems.COMPOSTER);
        items.add(RFCItems.STONECUTTER);
        items.add(RFCItems.GRINDSTONE);
        items.add(RFCItems.CARTOGRAPHY_TABLE);
        items.add(RFCItems.LOOM);
        items.add(RFCItems.LECTERN);
        items.add(RFCItems.FLETCHING_TABLE);
        items.add(RFCItems.SMITHING_TABLE);
        items.add(RFCItems.BELL);
        items.add(RFCItems.JIGSAW);
        items.add(RFCItems.FLOWER_BANNER_PATTERN);
        items.add(RFCItems.CREEPER_BANNER_PATTERN);
        items.add(RFCItems.SKULL_BANNER_PATTERN);
        items.add(RFCItems.MOJANG_BANNER_PATTERN);
        items.add(RFCItems.GLOBE_BANNER_PATTERN);
        items.add(RFCItems.PIGLIN_BANNER_PATTERN);
        items.add(RFCItems.FIELD_MASONED_BANNER_PATTERN);
        items.add(RFCItems.BORDURE_INDENTED_BANNER_PATTERN);
        java.util.Collections.addAll(items, RFCItems.STONE_DECOR_ITEMS);
        if (RFCItems.isBlackstoneEnabled()) {
            Collections.addAll(items, RFCItems.BLACKSTONE, RFCItems.POLISHED_BLACKSTONE, RFCItems.POLISHED_BLACKSTONE_BRICKS, RFCItems.CRACKED_POLISHED_BLACKSTONE_BRICKS, RFCItems.CHISELED_POLISHED_BLACKSTONE, RFCItems.GILDED_BLACKSTONE, RFCItems.BLACKSTONE_STAIRS, RFCItems.POLISHED_BLACKSTONE_STAIRS, RFCItems.POLISHED_BLACKSTONE_BRICK_STAIRS, RFCItems.BLACKSTONE_WALL, RFCItems.POLISHED_BLACKSTONE_WALL, RFCItems.POLISHED_BLACKSTONE_BRICK_WALL, RFCItems.POLISHED_BLACKSTONE_BUTTON, RFCItems.POLISHED_BLACKSTONE_PRESSURE_PLATE, RFCItems.BLACKSTONE_SLAB, RFCItems.POLISHED_BLACKSTONE_SLAB, RFCItems.POLISHED_BLACKSTONE_BRICK_SLAB);
        }
        if (RFCItems.isQuartzBricksEnabled()) {
            items.add(RFCItems.QUARTZ_BRICKS);
        }
        if (RFCItems.isCryingObsidianEnabled()) {
            items.add(RFCItems.CRYING_OBSIDIAN);
        }
        Collections.addAll(items,RFCItems.BASALT,RFCItems.POLISHED_BASALT,RFCItems.NETHER_GOLD_ORE);
        Collections.addAll(items, RFCItems.CHISELED_NETHER_BRICKS, RFCItems.CRACKED_NETHER_BRICKS,
                RFCItems.MUSIC_DISC_PIGSTEP);
        Collections.addAll(items, RFCItems.TARGET, RFCItems.LODESTONE, RFCItems.RESPAWN_ANCHOR);
        items.removeIf(item -> !RFCItems.shouldRegisterItem(item));
        event.getRegistry().registerAll(items.toArray(new net.minecraft.item.Item[0]));
        RFCDeepslateOreCompat.registerOreDictionary();
        registerOre("stoneBasalt",RFCItems.BASALT);
        registerOre("stoneBasalt",RFCItems.POLISHED_BASALT);
        registerOre("oreGold",RFCItems.NETHER_GOLD_ORE);
        registerOre("oreNetherGold",RFCItems.NETHER_GOLD_ORE);
        registerOre("oreNetherrackGold",RFCItems.NETHER_GOLD_ORE);
        if (RFCItems.isNetheriteEnabled()) {
            registerOre("ingotNetherite", RFCItems.NETHERITE_INGOT);
            registerOre("scrapNetherite", RFCItems.NETHERITE_SCRAP);
            registerOre("ingotAncientDebris", RFCItems.NETHERITE_SCRAP);
            registerOre("oreAncientDebris", RFCItems.ANCIENT_DEBRIS);
        }
        if (RFCItems.isBambooEnabled()) {
            registerOre("cropBamboo", RFCItems.BAMBOO);
        }
        registerOre("dyeWhite", RFCItems.WHITE_DYE);
        registerOre("dyeBlack", RFCItems.BLACK_DYE);
        registerOre("dyeBlue", RFCItems.BLUE_DYE);
        registerOre("dyeBrown", RFCItems.BROWN_DYE);
        if (RFCItems.isSweetBerryEnabled()) {
            registerOre("seedSweetBerry", RFCItems.SWEET_BERRIES);
            registerOre("cropSweetBerry", RFCItems.SWEET_BERRIES);
            registerOre("cropBerrySweet", RFCItems.SWEET_BERRIES);
            registerOre("processedFruit", RFCItems.SWEET_BERRIES);
            registerOre("listAllfruit", RFCItems.SWEET_BERRIES);
            registerOre("listAllberry", RFCItems.SWEET_BERRIES);
        }
        if (RFCItems.isGlowBerryEnabled()) {
            registerOre("cropGlowBerry", RFCItems.GLOW_BERRIES);
            registerOre("cropGlowberry", RFCItems.GLOW_BERRIES);
            registerOre("listAllfruit", RFCItems.GLOW_BERRIES);
            registerOre("listAllberry", RFCItems.GLOW_BERRIES);
        }
        if (RFCItems.isAzaleaEnabled()) {
            registerOre("listAllflower", RFCItems.FLOWERING_AZALEA);
        }
        if (RFCItems.isSporeBlossomEnabled()) {
            registerOre("listAllflower", RFCItems.SPORE_BLOSSOM);
        }
        if (RFCItems.isKelpEnabled()) {
            registerOre("cropKelp", RFCItems.KELP);
            registerOre("cropSeaweed", RFCItems.KELP);
            registerOre("listAllveggie", RFCItems.KELP);
            registerOre("foodKelp", RFCItems.DRIED_KELP);
            registerOre("foodSeaweed", RFCItems.DRIED_KELP);
            registerOre("listAllveggie", RFCItems.DRIED_KELP);
        }
        if (RFCItems.isSeagrassEnabled()) {
            registerOre("cropSeaweed", RFCItems.SEAGRASS);
        }
        if (RFCItems.isBlueIceEnabled()) {
            registerOre("blockBlueIce", RFCItems.BLUE_ICE);
        }
        if (RFCItems.isStrippedWoodEnabled()) {
            for (net.minecraft.item.Item item : RFCItems.WOOD_ITEMS) {
                registerOre("logWood", item);
            }
            for (net.minecraft.item.Item item : RFCItems.STRIPPED_LOG_ITEMS) {
                registerOre("logWood", item);
            }
            for (net.minecraft.item.Item item : RFCItems.STRIPPED_WOOD_ITEMS) {
                registerOre("logWood", item);
            }
            for (net.minecraft.item.Item item : RFCItems.OVERWORLD_TRAPDOOR_ITEMS) {
                registerOre("trapdoorWood", item);
            }
            for (net.minecraft.item.Item item : RFCItems.OVERWORLD_BUTTON_ITEMS) {
                registerOre("buttonWood", item);
            }
            for (net.minecraft.item.Item item : RFCItems.OVERWORLD_PRESSURE_PLATE_ITEMS) {
                registerOre("pressurePlateWood", item);
            }
        }
        if (RFCItems.isHoneyEnabled()) {
            registerOre("wax", RFCItems.HONEYCOMB);
        }
        if (RFCItems.isCrimsonWoodEnabled()) {
            registerNetherWoodOreDictionary(true);
        }
        if (RFCItems.isWarpedWoodEnabled()) {
            registerNetherWoodOreDictionary(false);
        }
        registerModernOreDictionary();
        registerCustomRawOreDictionary();
    }

    private static void addDeepslateItems(List<net.minecraft.item.Item> items) {
        items.add(RFCItems.DEEPSLATE);
        items.add(RFCItems.COBBLED_DEEPSLATE);
        items.add(RFCItems.POLISHED_DEEPSLATE);
        items.add(RFCItems.DEEPSLATE_BRICKS);
        items.add(RFCItems.CRACKED_DEEPSLATE_BRICKS);
        items.add(RFCItems.DEEPSLATE_TILES);
        items.add(RFCItems.CRACKED_DEEPSLATE_TILES);
        items.add(RFCItems.CHISELED_DEEPSLATE);
        items.add(RFCItems.TUFF);
        items.add(RFCItems.INFESTED_DEEPSLATE);
        items.add(RFCItems.COBBLED_DEEPSLATE_STAIRS);
        items.add(RFCItems.POLISHED_DEEPSLATE_STAIRS);
        items.add(RFCItems.DEEPSLATE_BRICK_STAIRS);
        items.add(RFCItems.DEEPSLATE_TILE_STAIRS);
        items.add(RFCItems.COBBLED_DEEPSLATE_SLAB);
        items.add(RFCItems.POLISHED_DEEPSLATE_SLAB);
        items.add(RFCItems.DEEPSLATE_BRICK_SLAB);
        items.add(RFCItems.DEEPSLATE_TILE_SLAB);
        items.add(RFCItems.COBBLED_DEEPSLATE_WALL);
        items.add(RFCItems.POLISHED_DEEPSLATE_WALL);
        items.add(RFCItems.DEEPSLATE_BRICK_WALL);
        items.add(RFCItems.DEEPSLATE_TILE_WALL);
        items.add(RFCItems.DEEPSLATE_COAL_ORE);
        items.add(RFCItems.DEEPSLATE_IRON_ORE);
        items.add(RFCItems.DEEPSLATE_GOLD_ORE);
        items.add(RFCItems.DEEPSLATE_REDSTONE_ORE);
        items.add(RFCItems.DEEPSLATE_LAPIS_ORE);
        items.add(RFCItems.DEEPSLATE_DIAMOND_ORE);
        items.add(RFCItems.DEEPSLATE_EMERALD_ORE);
    }

    private static void registerModernOreDictionary() {
        if (RFCItems.isAmethystEnabled()) {
            registerOre("gemAmethyst", RFCItems.AMETHYST_SHARD);
            registerOre("blockAmethyst", RFCItems.AMETHYST_BLOCK);
            registerOre("blockCalcite", RFCItems.CALCITE);
            registerOre("stoneCalcite", RFCItems.CALCITE);
        }
        if (RFCItems.isDeepslateEnabled()) {
            registerOre("blockDeepslate", RFCItems.DEEPSLATE);
            registerOre("stoneDeepslate", RFCItems.DEEPSLATE);
            registerOre("stone", RFCItems.DEEPSLATE);
            registerOre("cobblestoneDeepslate", RFCItems.COBBLED_DEEPSLATE);
            registerOre("cobblestone", RFCItems.COBBLED_DEEPSLATE);
            registerOre("blockTuff", RFCItems.TUFF);
            registerOre("stoneTuff", RFCItems.TUFF);
            registerOre("stone", RFCItems.TUFF);
            registerOre("oreCoal", RFCItems.DEEPSLATE_COAL_ORE);
            registerOre("oreIron", RFCItems.DEEPSLATE_IRON_ORE);
            registerOre("oreGold", RFCItems.DEEPSLATE_GOLD_ORE);
            registerOre("oreRedstone", RFCItems.DEEPSLATE_REDSTONE_ORE);
            registerOre("oreLapis", RFCItems.DEEPSLATE_LAPIS_ORE);
            registerOre("oreDiamond", RFCItems.DEEPSLATE_DIAMOND_ORE);
            registerOre("oreEmerald", RFCItems.DEEPSLATE_EMERALD_ORE);
        }
        if (RFCItems.isBlackstoneEnabled()) {
            registerOre("blockBlackstone", RFCItems.BLACKSTONE);
            registerOre("stoneBlackstone", RFCItems.BLACKSTONE);
            registerOre("blockPolishedBlackstone", RFCItems.POLISHED_BLACKSTONE);
            registerOre("stonePolishedBlackstone", RFCItems.POLISHED_BLACKSTONE);
            registerOre("blockPolishedBlackstoneBricks", RFCItems.POLISHED_BLACKSTONE_BRICKS);
            registerOre("stonePolishedBlackstoneBricks", RFCItems.POLISHED_BLACKSTONE_BRICKS);
            registerOre("cobblestoneBlackstone", RFCItems.BLACKSTONE);
        }
        if (RFCItems.isRawOreEnabled()) {
            registerRawOreDictionary(false);
        }
        if (RFCItems.isCopperEnabled()) {
            registerOre("oreCopper", RFCItems.COPPER_ORE);
            registerOre("ingotCopper", RFCItems.COPPER_INGOT);
            registerRawOreDictionary(true);
            for (net.minecraft.item.Item item : RFCItems.COPPER_BLOCK_ITEMS) {
                registerOre("blockCopper", item);
            }
            for (net.minecraft.item.Item item : RFCItems.WAXED_COPPER_BLOCK_ITEMS) {
                registerOre("blockCopper", item);
            }
            for (net.minecraft.item.Item item : RFCItems.CUT_COPPER_ITEMS) {
                registerOre("blockCopperCut", item);
            }
            for (net.minecraft.item.Item item : RFCItems.WAXED_CUT_COPPER_ITEMS) {
                registerOre("blockCopperCut", item);
            }
            if (RFCItems.isDeepslateEnabled()) {
                registerOre("oreCopper", RFCItems.DEEPSLATE_COPPER_ORE);
            }
        }
    }

    private static void registerNetherWoodOreDictionary(boolean crimson) {
        net.minecraft.item.Item stem = crimson ? RFCItems.CRIMSON_STEM : RFCItems.WARPED_STEM;
        net.minecraft.item.Item strippedStem = crimson ? RFCItems.STRIPPED_CRIMSON_STEM
                : RFCItems.STRIPPED_WARPED_STEM;
        net.minecraft.item.Item hyphae = crimson ? RFCItems.CRIMSON_HYPHAE : RFCItems.WARPED_HYPHAE;
        net.minecraft.item.Item strippedHyphae = crimson ? RFCItems.STRIPPED_CRIMSON_HYPHAE
                : RFCItems.STRIPPED_WARPED_HYPHAE;
        registerOre("logWood", stem);
        registerOre("logWood", strippedStem);
        registerOre("logWood", hyphae);
        registerOre("logWood", strippedHyphae);
        registerOre("plankWood", crimson ? RFCItems.CRIMSON_PLANKS : RFCItems.WARPED_PLANKS);
        registerOre("stairWood", crimson ? RFCItems.CRIMSON_STAIRS : RFCItems.WARPED_STAIRS);
        registerOre("slabWood", crimson ? RFCItems.CRIMSON_SLAB : RFCItems.WARPED_SLAB);
        registerOre("fenceWood", crimson ? RFCItems.CRIMSON_FENCE : RFCItems.WARPED_FENCE);
        registerOre("fenceGateWood",
                crimson ? RFCItems.CRIMSON_FENCE_GATE : RFCItems.WARPED_FENCE_GATE);
        registerOre("doorWood", crimson ? RFCItems.CRIMSON_DOOR : RFCItems.WARPED_DOOR);
        registerOre("trapdoorWood",
                crimson ? RFCItems.CRIMSON_TRAPDOOR : RFCItems.WARPED_TRAPDOOR);
        registerOre("buttonWood", crimson ? RFCItems.CRIMSON_BUTTON : RFCItems.WARPED_BUTTON);
        registerOre("pressurePlateWood",
                crimson ? RFCItems.CRIMSON_PRESSURE_PLATE : RFCItems.WARPED_PRESSURE_PLATE);
    }

    private static void registerOre(String name, net.minecraft.item.Item local) {
        ItemStack stack = RFCItems.effectiveStack(local);
        if (!stack.isEmpty()) {
            OreDictionary.registerOre(name, stack);
        }
    }

    @SubscribeEvent
    public static void registerSounds(RegistryEvent.Register<SoundEvent> event) {
        event.getRegistry().registerAll(RFCSounds.all());
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void registerWorkstationDefaults(RegistryEvent.Register<IRecipe> event) {
        RFCWorkstationDefaults.register();
    }

    @SubscribeEvent
    public static void registerRecipes(RegistryEvent.Register<IRecipe> event) {
        RFCCompat.registerHoneycombCompatibility();
        RFCCompat.registerGlowInkCompatibility();
        List<IRecipe> recipes = new ArrayList<>();
        ItemStack warpedFungus = RFCItems.effectiveStack(RFCItems.WARPED_FUNGUS);
        if (RFCItems.isItemRegistered(RFCItems.WARPED_FUNGUS_ON_A_STICK) && !warpedFungus.isEmpty()) {
            recipes.add(new ShapedOreRecipe(null, new ItemStack(RFCItems.WARPED_FUNGUS_ON_A_STICK),
                    "# ", " X", '#', new ItemStack(Items.FISHING_ROD, 1, net.minecraftforge.oredict.OreDictionary.WILDCARD_VALUE), 'X', warpedFungus)
                    .setRegistryName(RetrofutureCore.MODID, "warped_fungus_on_a_stick"));
        }
        recipes.add(new ShapedOreRecipe(null, new ItemStack(Items.NAME_TAG),
                " X", "# ", '#', Items.PAPER, 'X', new RFCMetalNuggetIngredient())
                .setRegistryName(RetrofutureCore.MODID, "name_tag"));
        ItemStack goldenDandelion = RFCItems.effectiveStack(RFCItems.GOLDEN_DANDELION);
        if (!goldenDandelion.isEmpty()) {
            recipes.add(new ShapedOreRecipe(null, goldenDandelion,
                    "###", "#I#", "###", '#', "nuggetGold", 'I', Blocks.YELLOW_FLOWER)
                    .setRegistryName(RetrofutureCore.MODID, "golden_dandelion"));
            recipes.add(new ShapelessOreRecipe(null, new ItemStack(Items.DYE, 1, 11), goldenDandelion)
                    .setRegistryName(RetrofutureCore.MODID, "yellow_dye_from_golden_dandelion"));
        }
        if (RFCItems.isNetheriteEnabled()
                && RFCItems.isItemRegistered(RFCItems.NETHERITE_INGOT)
                && RFCItems.isItemRegistered(RFCItems.NETHERITE_SCRAP)
                && RFCItems.isItemRegistered(RFCItems.ANCIENT_DEBRIS)) {
            ResourceLocation netheriteGroup = new ResourceLocation(
                    RetrofutureCore.MODID, "netherite");
            recipes.add(new ShapelessOreRecipe(netheriteGroup,
                    new ItemStack(RFCItems.NETHERITE_INGOT),
                    new ItemStack(RFCItems.NETHERITE_SCRAP),
                    new ItemStack(RFCItems.NETHERITE_SCRAP),
                    new ItemStack(RFCItems.NETHERITE_SCRAP),
                    new ItemStack(RFCItems.NETHERITE_SCRAP),
                    new ItemStack(Items.GOLD_INGOT), new ItemStack(Items.GOLD_INGOT),
                    new ItemStack(Items.GOLD_INGOT), new ItemStack(Items.GOLD_INGOT))
                    .setRegistryName(RetrofutureCore.MODID, "netherite_ingot"));
            recipes.add(new ShapedOreRecipe(netheriteGroup,
                    new ItemStack(RFCItems.NETHERITE_UPGRADE_SMITHING_TEMPLATE, 2),
                    "#S#", "#C#", "###", '#', Items.DIAMOND,
                    'S', RFCItems.NETHERITE_UPGRADE_SMITHING_TEMPLATE,
                    'C', Blocks.NETHERRACK)
                    .setRegistryName(RetrofutureCore.MODID,
                            "netherite_upgrade_smithing_template"));
            net.minecraftforge.fml.common.registry.GameRegistry.addSmelting(
                    RFCItems.ANCIENT_DEBRIS, new ItemStack(RFCItems.NETHERITE_SCRAP), 2.0F);
            if (RFCItems.isItemRegistered(RFCItems.NETHERITE_BLOCK)) {
                recipes.add(new ShapedOreRecipe(netheriteGroup,
                        new ItemStack(RFCItems.NETHERITE_BLOCK),
                        "###", "###", "###", '#', "ingotNetherite")
                        .setRegistryName(RetrofutureCore.MODID, "netherite_block"));
                recipes.add(new ShapelessOreRecipe(netheriteGroup,
                        new ItemStack(RFCItems.NETHERITE_INGOT, 9), RFCItems.NETHERITE_BLOCK)
                        .setRegistryName(RetrofutureCore.MODID,
                                "netherite_ingot_from_netherite_block"));
            }
        }
        ItemStack bamboo = RFCItems.effectiveStack(RFCItems.BAMBOO);
        if (!bamboo.isEmpty() && RFCItems.isItemRegistered(RFCItems.SCAFFOLDING)) {
            recipes.add(new ShapedOreRecipe(null, new ItemStack(RFCItems.SCAFFOLDING, 6),
                    "BSB", "B B", "B B", 'B', bamboo, 'S', Items.STRING)
                    .setRegistryName(RetrofutureCore.MODID, "scaffolding"));
        }
        if (!bamboo.isEmpty()) {
            recipes.add(new ShapedOreRecipe(null, new ItemStack(Items.STICK), "B", "B", 'B', bamboo)
                    .setRegistryName(RetrofutureCore.MODID, "stick_from_bamboo"));
        }
        if (RFCItems.isMossEnabled()) {
            ResourceLocation mossGroup = new ResourceLocation(RetrofutureCore.MODID, "moss");
            ItemStack moss = RFCItems.effectiveStack(RFCItems.MOSS_BLOCK);
            if (!moss.isEmpty() && RFCItems.isItemRegistered(RFCItems.MOSS_CARPET)) {
                recipes.add(new ShapedOreRecipe(mossGroup,
                        new ItemStack(RFCItems.MOSS_CARPET, 3), "##", '#', moss)
                        .setRegistryName(RetrofutureCore.MODID, "moss_carpet"));
            }
            if (!moss.isEmpty()) {
                recipes.add(new ShapelessOreRecipe(mossGroup,
                        new ItemStack(net.minecraft.init.Blocks.MOSSY_COBBLESTONE),
                        net.minecraft.init.Blocks.COBBLESTONE, moss)
                        .setRegistryName(RetrofutureCore.MODID, "mossy_cobblestone"));
                recipes.add(new ShapelessOreRecipe(mossGroup,
                        new ItemStack(net.minecraft.init.Blocks.STONEBRICK, 1, 1),
                        new ItemStack(net.minecraft.init.Blocks.STONEBRICK), moss)
                        .setRegistryName(RetrofutureCore.MODID, "mossy_stone_bricks"));
            }
        }
        if (RFCItems.isAmethystEnabled()) {
            ResourceLocation amethystGroup = new ResourceLocation(RetrofutureCore.MODID, "amethyst");
            if (RFCItems.isItemRegistered(RFCItems.AMETHYST_BLOCK)) {
                recipes.add(new ShapedOreRecipe(amethystGroup,
                        new ItemStack(RFCItems.AMETHYST_BLOCK), "##", "##", '#', "gemAmethyst")
                        .setRegistryName(RetrofutureCore.MODID, "amethyst_block"));
            }
            if (RFCItems.isItemRegistered(RFCItems.TINTED_GLASS)) {
                recipes.add(new ShapedOreRecipe(amethystGroup,
                        new ItemStack(RFCItems.TINTED_GLASS, 2),
                        " S ", "SGS", " S ", 'S', "gemAmethyst",
                        'G', net.minecraft.init.Blocks.GLASS)
                        .setRegistryName(RetrofutureCore.MODID, "tinted_glass"));
            }
        }
        if (RFCItems.isDripstoneEnabled()) {
            ResourceLocation dripstoneGroup =
                    new ResourceLocation(RetrofutureCore.MODID, "dripstone");
            ItemStack pointed = RFCItems.effectiveStack(RFCItems.POINTED_DRIPSTONE);
            if (RFCItems.isItemRegistered(RFCItems.DRIPSTONE_BLOCK) && !pointed.isEmpty()) {
                recipes.add(new ShapedOreRecipe(dripstoneGroup,
                        new ItemStack(RFCItems.DRIPSTONE_BLOCK),
                        "##", "##", '#', pointed)
                        .setRegistryName(RetrofutureCore.MODID, "dripstone_block"));
            }
        }
        if (RFCItems.isItemRegistered(RFCItems.IRON_CHAIN)) {
            ResourceLocation chainGroup =
                    new ResourceLocation(RetrofutureCore.MODID, "iron_chain");
            recipes.add(new ShapedOreRecipe(chainGroup, new ItemStack(RFCItems.IRON_CHAIN),
                    "N", "I", "N", 'N', Items.IRON_NUGGET, 'I', Items.IRON_INGOT)
                    .setRegistryName(RetrofutureCore.MODID, "iron_chain"));
        }
        if (RFCItems.isItemRegistered(RFCItems.LANTERN)) {
            recipes.add(new ShapedOreRecipe(null, new ItemStack(RFCItems.LANTERN),
                    "NNN", "NTN", "NNN", 'N', "nuggetIron", 'T', net.minecraft.init.Blocks.TORCH)
                    .setRegistryName(RetrofutureCore.MODID, "lantern"));
        }
        if (RFCItems.isCandleEnabled()) {
            addCandleRecipes(recipes);
        }
        if (RFCItems.isItemRegistered(RFCItems.BARREL)) {
            recipes.add(new ShapedOreRecipe(null, new ItemStack(RFCItems.BARREL),
                    "PSP", "P P", "PSP", 'P', "plankWood", 'S', "slabWood")
                    .setRegistryName(RetrofutureCore.MODID, "barrel"));
        }
        if (RFCItems.isItemRegistered(RFCItems.COMPOSTER)) {
            recipes.add(new ShapedOreRecipe(null, new ItemStack(RFCItems.COMPOSTER),
                    "S S", "S S", "SSS", 'S', "slabWood")
                    .setRegistryName(RetrofutureCore.MODID, "composter"));
        }
        if (RFCItems.isItemRegistered(RFCItems.CAMPFIRE)) {
            recipes.add(new ShapedOreRecipe(null, new ItemStack(RFCItems.CAMPFIRE),
                    " S ", "SCS", "LLL", 'S', "stickWood", 'L', "logWood",
                    'C', Ingredient.fromStacks(new ItemStack(Items.COAL, 1, 0),
                    new ItemStack(Items.COAL, 1, 1)))
                    .setRegistryName(RetrofutureCore.MODID, "campfire"));
        }
        List<ItemStack> soulBases = new ArrayList<>();
        soulBases.add(new ItemStack(Blocks.SOUL_SAND));
        ItemStack soulSoil = RFCItems.effectiveStack(RFCItems.SOUL_SOIL);
        if (!soulSoil.isEmpty()) soulBases.add(soulSoil);
        Ingredient soulBase = Ingredient.fromStacks(soulBases.toArray(new ItemStack[0]));
        if (RFCItems.isItemRegistered(RFCItems.SOUL_TORCH)) {
            recipes.add(new ShapedOreRecipe(null, new ItemStack(RFCItems.SOUL_TORCH, 4),
                    "C", "S", "B", 'C', Ingredient.fromStacks(new ItemStack(Items.COAL, 1, 0),
                    new ItemStack(Items.COAL, 1, 1)), 'S', "stickWood", 'B', soulBase)
                    .setRegistryName(RetrofutureCore.MODID, "soul_torch"));
        }
        ItemStack soulTorch = RFCItems.effectiveStack(RFCItems.SOUL_TORCH);
        if (RFCItems.isItemRegistered(RFCItems.SOUL_LANTERN) && !soulTorch.isEmpty()) {
            recipes.add(new ShapedOreRecipe(null, new ItemStack(RFCItems.SOUL_LANTERN),
                    "NNN", "NTN", "NNN", 'N', "nuggetIron", 'T', soulTorch)
                    .setRegistryName(RetrofutureCore.MODID, "soul_lantern"));
        }
        if (RFCItems.isItemRegistered(RFCItems.SOUL_CAMPFIRE)) {
            recipes.add(new ShapedOreRecipe(null, new ItemStack(RFCItems.SOUL_CAMPFIRE),
                    " S ", "SBS", "LLL", 'S', "stickWood", 'L', "logWood", 'B', soulBase)
                    .setRegistryName(RetrofutureCore.MODID, "soul_campfire"));
        }
        if (RFCItems.isItemRegistered(RFCItems.SMOKER)) {
            recipes.add(new ShapedOreRecipe(null, new ItemStack(RFCItems.SMOKER),
                    " L ", "LFL", " L ", 'L', "logWood", 'F', net.minecraft.init.Blocks.FURNACE)
                    .setRegistryName(RetrofutureCore.MODID, "smoker"));
        }
        ItemStack smoothStone = RFCModernItemLookup.resolve("minecraft:smooth_stone");
        if (RFCItems.isItemRegistered(RFCItems.BLAST_FURNACE) && !smoothStone.isEmpty()) {
            recipes.add(new ShapedOreRecipe(null, new ItemStack(RFCItems.BLAST_FURNACE),
                    "III", "IFI", "SSS", 'I', "ingotIron", 'F', net.minecraft.init.Blocks.FURNACE,
                    'S', smoothStone).setRegistryName(RetrofutureCore.MODID, "blast_furnace"));
        }
        if (RFCItems.isItemRegistered(RFCItems.STONECUTTER)) {
            recipes.add(new ShapedOreRecipe(null, new ItemStack(RFCItems.STONECUTTER),
                    " I ", "SSS", 'I', Items.IRON_INGOT,
                    'S', new ItemStack(Blocks.STONE, 1, 0))
                    .setRegistryName(RetrofutureCore.MODID, "stonecutter"));
        }
        if (RFCItems.isItemRegistered(RFCItems.GRINDSTONE)) {
            recipes.add(new ShapedOreRecipe(null, new ItemStack(RFCItems.GRINDSTONE),
                    "xbx", "a a", 'x', "stickWood",
                    'a', "plankWood", 'b', new ItemStack(
                    net.minecraft.init.Blocks.STONE_SLAB, 1, 0))
                    .setRegistryName(RetrofutureCore.MODID, "grindstone"));
        }
        if (RFCItems.isItemRegistered(RFCItems.CARTOGRAPHY_TABLE)) {
            recipes.add(new ShapedOreRecipe(null, new ItemStack(RFCItems.CARTOGRAPHY_TABLE),
                    "xx", "aa", "aa", 'x', Items.PAPER, 'a', "plankWood")
                    .setRegistryName(RetrofutureCore.MODID, "cartography_table"));
        }
        if (RFCItems.isItemRegistered(RFCItems.LOOM)) {
            recipes.add(new ShapedOreRecipe(null, new ItemStack(RFCItems.LOOM),
                    "SS", "PP", 'S', Items.STRING, 'P', "plankWood")
                    .setRegistryName(RetrofutureCore.MODID, "loom"));
        }
        if (RFCItems.isItemRegistered(RFCItems.LECTERN)) {
            recipes.add(new ShapedOreRecipe(null, new ItemStack(RFCItems.LECTERN),
                    "SSS", " B ", " S ", 'S', "slabWood", 'B', Blocks.BOOKSHELF)
                    .setRegistryName(RetrofutureCore.MODID, "lectern"));
        }
        if (RFCItems.isItemRegistered(RFCItems.FLETCHING_TABLE)) {
            recipes.add(new ShapedOreRecipe(null, new ItemStack(RFCItems.FLETCHING_TABLE),
                    "FF", "PP", "PP", 'F', Items.FLINT, 'P', "plankWood")
                    .setRegistryName(RetrofutureCore.MODID, "fletching_table"));
        }
        if (RFCItems.isItemRegistered(RFCItems.SMITHING_TABLE)) {
            recipes.add(new ShapedOreRecipe(null, new ItemStack(RFCItems.SMITHING_TABLE),
                    "II", "PP", "PP", 'I', Items.IRON_INGOT, 'P', "plankWood")
                    .setRegistryName(RetrofutureCore.MODID, "smithing_table"));
        }
        addBannerPatternRecipe(recipes, RFCItems.FLOWER_BANNER_PATTERN,
                "flower_banner_pattern", new ItemStack(net.minecraft.init.Blocks.RED_FLOWER,
                        1, net.minecraft.block.BlockFlower.EnumFlowerType.OXEYE_DAISY.getMeta()));
        addBannerPatternRecipe(recipes, RFCItems.CREEPER_BANNER_PATTERN,
                "creeper_banner_pattern", new ItemStack(Items.SKULL, 1, 4));
        addBannerPatternRecipe(recipes, RFCItems.SKULL_BANNER_PATTERN,
                "skull_banner_pattern", new ItemStack(Items.SKULL, 1, 1));
        addBannerPatternRecipe(recipes, RFCItems.MOJANG_BANNER_PATTERN,
                "mojang_banner_pattern", new ItemStack(Items.GOLDEN_APPLE, 1, 1));
        addBannerPatternRecipe(recipes, RFCItems.FIELD_MASONED_BANNER_PATTERN,
                "field_masoned_banner_pattern", new ItemStack(Blocks.BRICK_BLOCK));
        addBannerPatternRecipe(recipes, RFCItems.BORDURE_INDENTED_BANNER_PATTERN,
                "bordure_indented_banner_pattern", new ItemStack(Blocks.VINE));
        addDyeRecipes(recipes);
        addSuspiciousStewRecipes(recipes);
        if (RFCItems.isItemRegistered(RFCItems.GLOW_ITEM_FRAME)
                && RFCCompat.hasCompatibleGlowInkSac()) {
            ResourceLocation frameGroup = new ResourceLocation(
                    RetrofutureCore.MODID, "glow_item_frame");
            recipes.add(new ShapelessOreRecipe(frameGroup,
                    new ItemStack(RFCItems.GLOW_ITEM_FRAME), Items.ITEM_FRAME,
                    RFCCompat.GLOW_INK_SAC_ORE_DICTIONARY)
                    .setRegistryName(RetrofutureCore.MODID, "glow_item_frame"));
        }
        if (RFCItems.isBlackstoneEnabled()) {
            addBlackstoneRecipes(recipes);
            addBlackstoneVanillaRecipes(recipes);
        }
        if (RFCConfig.basaltMode != RFCConfig.FeatureMode.DISABLED) {
            addTwoByTwoRecipe(recipes,new ResourceLocation(RetrofutureCore.MODID,"basalt"),"polished_basalt",RFCItems.BASALT,RFCItems.POLISHED_BASALT);
        }
        if (RFCItems.isQuartzBricksEnabled()) {
            addQuartzBricksRecipes(recipes);
        }
        if (RFCItems.isItemRegistered(RFCItems.CHISELED_NETHER_BRICKS)) {
            recipes.add(new ShapedOreRecipe(new ResourceLocation(RetrofutureCore.MODID, "nether_bricks"),
                    new ItemStack(RFCItems.CHISELED_NETHER_BRICKS), "#", "#",
                    '#', new ItemStack(Blocks.STONE_SLAB, 1, 6))
                    .setRegistryName(RetrofutureCore.MODID, "chiseled_nether_bricks"));
        }
        if (RFCItems.isItemRegistered(RFCItems.TARGET)) {
            recipes.add(new ShapedOreRecipe(null, new ItemStack(RFCItems.TARGET), " R ", "RHR", " R ",
                    'R', "dustRedstone", 'H', Blocks.HAY_BLOCK).setRegistryName(RetrofutureCore.MODID, "target"));
        }
        if (RFCItems.isItemRegistered(RFCItems.LODESTONE)) {
            recipes.add(new ShapedOreRecipe(null, new ItemStack(RFCItems.LODESTONE), "SSS", "SIS", "SSS",
                    'S', new ItemStack(Blocks.STONEBRICK, 1, 3), 'I', "ingotIron")
                    .setRegistryName(RetrofutureCore.MODID, "lodestone"));
        }
        ItemStack cryingObsidian = RFCItems.effectiveStack(RFCItems.CRYING_OBSIDIAN);
        if (RFCItems.isItemRegistered(RFCItems.RESPAWN_ANCHOR) && !cryingObsidian.isEmpty()) {
            recipes.add(new ShapedOreRecipe(null, new ItemStack(RFCItems.RESPAWN_ANCHOR), "OOO", "GGG", "OOO",
                    'O', cryingObsidian, 'G', Blocks.GLOWSTONE).setRegistryName(RetrofutureCore.MODID, "respawn_anchor"));
        }
        if (RFCItems.isDeepslateEnabled()) {
            addDeepslateRecipes(recipes);
        }
        if (RFCItems.isRawOreEnabled()) {
            addRawMaterialRecipes(recipes, false);
        }
        if (RFCItems.isCopperEnabled()) {
            addRawMaterialRecipes(recipes, true);
            addCopperRecipes(recipes);
        }
        addCustomRawMaterialRecipes(recipes);
        if (RFCItems.isKelpEnabled()) {
            ResourceLocation kelpGroup = new ResourceLocation(RetrofutureCore.MODID, "kelp");
            ItemStack dried = RFCItems.effectiveStack(RFCItems.DRIED_KELP);
            ItemStack driedBlock = RFCItems.effectiveStack(RFCItems.DRIED_KELP_BLOCK);
            if (RFCItems.isItemRegistered(RFCItems.DRIED_KELP_BLOCK) && !dried.isEmpty()) {
                recipes.add(new ShapedOreRecipe(kelpGroup,
                        new ItemStack(RFCItems.DRIED_KELP_BLOCK),
                        "###", "###", "###", '#', dried)
                        .setRegistryName(RetrofutureCore.MODID, "dried_kelp_block"));
            }
            if (RFCItems.isItemRegistered(RFCItems.DRIED_KELP) && !driedBlock.isEmpty()) {
                recipes.add(new ShapelessOreRecipe(kelpGroup,
                        new ItemStack(RFCItems.DRIED_KELP, 9), driedBlock)
                        .setRegistryName(RetrofutureCore.MODID, "dried_kelp"));
            }
        }
        addAquaticDecorRecipes(recipes);
        if (RFCItems.isHoneyEnabled()) {
            ResourceLocation honeyGroup = new ResourceLocation(RetrofutureCore.MODID, "honey");
            ItemStack bottle = RFCItems.effectiveStack(RFCItems.HONEY_BOTTLE);
            ItemStack honeyBlock = RFCItems.effectiveStack(RFCItems.HONEY_BLOCK);
            ItemStack honeycomb = RFCItems.effectiveStack(RFCItems.HONEYCOMB);
            if (RFCItems.isItemRegistered(RFCItems.HONEY_BLOCK) && !bottle.isEmpty()) {
                recipes.add(new ShapedOreRecipe(honeyGroup, new ItemStack(RFCItems.HONEY_BLOCK),
                        "##", "##", '#', bottle)
                        .setRegistryName(RetrofutureCore.MODID, "honey_block"));
            }
            if (RFCItems.isItemRegistered(RFCItems.HONEY_BOTTLE) && !honeyBlock.isEmpty()) {
                recipes.add(new ShapelessOreRecipe(honeyGroup,
                        new ItemStack(RFCItems.HONEY_BOTTLE, 4), honeyBlock,
                        Items.GLASS_BOTTLE, Items.GLASS_BOTTLE,
                        Items.GLASS_BOTTLE, Items.GLASS_BOTTLE)
                        .setRegistryName(RetrofutureCore.MODID, "honey_bottles"));
            }
            if (RFCItems.isItemRegistered(RFCItems.HONEYCOMB_BLOCK) && !honeycomb.isEmpty()) {
                recipes.add(new ShapedOreRecipe(honeyGroup,
                        new ItemStack(RFCItems.HONEYCOMB_BLOCK),
                        "##", "##", '#', honeycomb)
                        .setRegistryName(RetrofutureCore.MODID, "honeycomb_block"));
            }
            if (!bottle.isEmpty()) {
                recipes.add(new ShapelessOreRecipe(honeyGroup, new ItemStack(Items.SUGAR, 3),
                        bottle).setRegistryName(RetrofutureCore.MODID,
                        "sugar_from_honey_bottle"));
            }
            if (RFCItems.isItemRegistered(RFCItems.BEEHIVE) && !honeycomb.isEmpty()) {
                recipes.add(new ShapedOreRecipe(honeyGroup, new ItemStack(RFCItems.BEEHIVE),
                        "PPP", "HHH", "PPP", 'P', "plankWood", 'H', honeycomb)
                        .setRegistryName(RetrofutureCore.MODID, "beehive"));
            }
        }
        if (RFCItems.isItemRegistered(RFCItems.TURTLE_HELMET)) {
            ResourceLocation turtleGroup = new ResourceLocation(RetrofutureCore.MODID, "turtle_helmet");
            ItemStack scute = RFCItems.effectiveStack(RFCItems.TURTLE_SCUTE);
            if (!scute.isEmpty()) {
                recipes.add(new ShapedOreRecipe(turtleGroup,
                        new ItemStack(RFCItems.TURTLE_HELMET),
                        "XXX", "X X", 'X', scute)
                        .setRegistryName(RetrofutureCore.MODID, "turtle_helmet"));
            }
        }
        if (RFCItems.isCrimsonWoodEnabled()) {
            addNetherWoodRecipes(recipes, "crimson", RFCItems.CRIMSON_STEM,
                    RFCItems.STRIPPED_CRIMSON_STEM, RFCItems.CRIMSON_HYPHAE,
                    RFCItems.STRIPPED_CRIMSON_HYPHAE, RFCItems.CRIMSON_PLANKS,
                    RFCItems.CRIMSON_STAIRS, RFCItems.CRIMSON_SLAB, RFCItems.CRIMSON_FENCE,
                    RFCItems.CRIMSON_FENCE_GATE, RFCItems.CRIMSON_DOOR, RFCItems.CRIMSON_TRAPDOOR,
                    RFCItems.CRIMSON_BUTTON, RFCItems.CRIMSON_PRESSURE_PLATE);
        }
        if (RFCItems.isWarpedWoodEnabled()) {
            addNetherWoodRecipes(recipes, "warped", RFCItems.WARPED_STEM,
                    RFCItems.STRIPPED_WARPED_STEM, RFCItems.WARPED_HYPHAE,
                    RFCItems.STRIPPED_WARPED_HYPHAE, RFCItems.WARPED_PLANKS,
                    RFCItems.WARPED_STAIRS, RFCItems.WARPED_SLAB, RFCItems.WARPED_FENCE,
                    RFCItems.WARPED_FENCE_GATE, RFCItems.WARPED_DOOR, RFCItems.WARPED_TRAPDOOR,
                    RFCItems.WARPED_BUTTON, RFCItems.WARPED_PRESSURE_PLATE);
        }
        RFCStoneDecor.addRecipes(recipes);
        if (RFCItems.isItemRegistered(RFCItems.LEATHER_HORSE_ARMOR)) {
            recipes.add(new ShapedOreRecipe(new ResourceLocation(RetrofutureCore.MODID, "leather_horse_armor"),
                    new ItemStack(RFCItems.LEATHER_HORSE_ARMOR),
                    "X X", "XXX", "X X", 'X', "leather")
                    .setRegistryName(RetrofutureCore.MODID, "leather_horse_armor"));
            recipes.add(new RFCRecipeArmorDyes(true)
                    .setRegistryName(RetrofutureCore.MODID, "leather_horse_armor_dyed"));
        }
        if (!recipes.isEmpty()) {
            event.getRegistry().registerAll(recipes.toArray(new IRecipe[0]));
        }
    }

    private static void addBannerPatternRecipe(List<IRecipe> recipes, net.minecraft.item.Item output,
                                              String name, ItemStack ingredient) {
        if (RFCItems.isItemRegistered(output)) {
            recipes.add(new ShapelessOreRecipe(null, new ItemStack(output), Items.PAPER, ingredient)
                    .setRegistryName(RetrofutureCore.MODID, name));
        }
    }

    private static void addSuspiciousStewRecipes(List<IRecipe> recipes) {
        if (!RFCItems.isItemRegistered(RFCItems.SUSPICIOUS_STEW)) {
            return;
        }
        net.minecraft.item.ItemStack mushrooms = new net.minecraft.item.ItemStack(net.minecraft.init.Blocks.BROWN_MUSHROOM);
        Ingredient mushroom = Ingredient.fromStacks(mushrooms,
                new net.minecraft.item.ItemStack(net.minecraft.init.Blocks.RED_MUSHROOM));
        for (RFCSuspiciousStewIngredients.Rule rule : RFCSuspiciousStewIngredients.getRules()) {
            net.minecraft.potion.PotionEffect effect = rule.createEffect();
            ItemStack stew = ((com.canoestudio.retrofuturecore.common.item.ItemSuspiciousStew)
                    RFCItems.SUSPICIOUS_STEW).createStack(effect.getPotion(), effect.getDuration());
            NonNullList<Ingredient> ingredients = NonNullList.create();
            ingredients.add(Ingredient.fromItem(Items.BOWL));
            ingredients.add(mushroom);
            ingredients.add(mushroom);
            ingredients.add(rule.ingredient());
            recipes.add(new ShapelessRecipes("suspicious_stew", stew, ingredients)
                    .setRegistryName(RetrofutureCore.MODID, "suspicious_stew_from_" + rule.getRecipeName()));
        }
    }

    private static void addAquaticDecorRecipes(List<IRecipe> recipes) {
        ResourceLocation group = new ResourceLocation(RetrofutureCore.MODID, "aquatic_decor");
        if (RFCItems.isItemRegistered(RFCItems.BLUE_ICE)) {
            recipes.add(new ShapedOreRecipe(group, new ItemStack(RFCItems.BLUE_ICE),
                    "III", "III", "III", 'I', net.minecraft.init.Blocks.PACKED_ICE)
                    .setRegistryName(RetrofutureCore.MODID, "blue_ice"));
        }
        if (RFCItems.isItemRegistered(RFCItems.CONDUIT)) {
            ItemStack shell = RFCItems.effectiveStack(RFCItems.NAUTILUS_SHELL);
            ItemStack heart = RFCItems.effectiveStack(RFCItems.HEART_OF_THE_SEA);
            if (!shell.isEmpty() && !heart.isEmpty()) {
                recipes.add(new ShapedOreRecipe(group, new ItemStack(RFCItems.CONDUIT),
                        "SSS", "SHS", "SSS", 'S', shell, 'H', heart)
                        .setRegistryName(RetrofutureCore.MODID, "conduit"));
            }
        }
        for (int i = 0; i < RFCBlocks.OVERWORLD_WOOD_NAMES.length; i++) {
            ItemStack strippedLog = RFCItems.effectiveStack(RFCItems.STRIPPED_LOG_ITEMS[i]);
            ItemStack strippedWood = RFCItems.effectiveStack(RFCItems.STRIPPED_WOOD_ITEMS[i]);
            String wood = RFCBlocks.OVERWORLD_WOOD_NAMES[i];
            if (RFCItems.isItemRegistered(RFCItems.WOOD_ITEMS[i])) {
                ItemStack log = new ItemStack(i < 4 ? net.minecraft.init.Blocks.LOG
                        : net.minecraft.init.Blocks.LOG2, 1, i < 4 ? i : i - 4);
                recipes.add(new ShapedOreRecipe(group, new ItemStack(RFCItems.WOOD_ITEMS[i], 3),
                        "LL", "LL", 'L', log)
                        .setRegistryName(RetrofutureCore.MODID, wood + "_wood"));
                recipes.add(new ShapelessOreRecipe(group,
                        new ItemStack(net.minecraft.init.Blocks.PLANKS, 4, i),
                        new ItemStack(RFCItems.WOOD_ITEMS[i]))
                        .setRegistryName(RetrofutureCore.MODID,
                                "planks_from_" + wood + "_wood"));
            }
            if (RFCItems.isItemRegistered(RFCItems.STRIPPED_WOOD_ITEMS[i])
                    && !strippedLog.isEmpty()) {
                recipes.add(new ShapedOreRecipe(group,
                        new ItemStack(RFCItems.STRIPPED_WOOD_ITEMS[i], 3),
                        "LL", "LL", 'L', strippedLog)
                        .setRegistryName(RetrofutureCore.MODID,
                                "stripped_" + wood + "_wood"));
            }
            if (!strippedLog.isEmpty()) {
                recipes.add(new ShapelessOreRecipe(group,
                        new ItemStack(net.minecraft.init.Blocks.PLANKS, 4, i), strippedLog)
                        .setRegistryName(RetrofutureCore.MODID,
                                "planks_from_stripped_" + wood + "_log"));
            }
            if (!strippedWood.isEmpty()) {
                recipes.add(new ShapelessOreRecipe(group,
                        new ItemStack(net.minecraft.init.Blocks.PLANKS, 4, i), strippedWood)
                        .setRegistryName(RetrofutureCore.MODID,
                                "planks_from_stripped_" + wood + "_wood"));
            }
        }
        addOverworldWoodRecipes(recipes);
        if (RFCItems.isItemRegistered(RFCItems.PUMPKIN)) {
            net.minecraft.init.Blocks.PUMPKIN.setTranslationKey(
                    RetrofutureCore.MODID + ".carved_pumpkin");
            recipes.add(new ShapelessOreRecipe(null, new ItemStack(Items.PUMPKIN_SEEDS, 4),
                    new ItemStack(RFCItems.PUMPKIN)).setRegistryName("minecraft", "pumpkin_seeds"));
            recipes.add(new ShapelessOreRecipe(null, new ItemStack(Items.PUMPKIN_PIE),
                    new ItemStack(RFCItems.PUMPKIN), Items.SUGAR, Items.EGG)
                    .setRegistryName("minecraft", "pumpkin_pie"));
        }
        for (int i = 0; i < RFCItems.PRISMARINE_STAIR_ITEMS.length; i++) {
            ItemStack material = new ItemStack(net.minecraft.init.Blocks.PRISMARINE, 1, i);
            if (RFCItems.isItemRegistered(RFCItems.PRISMARINE_STAIR_ITEMS[i])) {
                recipes.add(new ShapedOreRecipe(group,
                        new ItemStack(RFCItems.PRISMARINE_STAIR_ITEMS[i], 4),
                        "P  ", "PP ", "PPP", 'P', material)
                        .setRegistryName(RetrofutureCore.MODID,
                                RFCBlocks.PRISMARINE_STAIRS[i].getRegistryName().getPath()));
            }
            if (RFCItems.isItemRegistered(RFCItems.PRISMARINE_SLAB_ITEMS[i])) {
                recipes.add(new ShapedOreRecipe(group,
                        new ItemStack(RFCItems.PRISMARINE_SLAB_ITEMS[i], 6),
                        "PPP", 'P', material)
                        .setRegistryName(RetrofutureCore.MODID,
                                RFCBlocks.PRISMARINE_SLABS[i].getRegistryName().getPath()));
            }
        }
    }

    private static void addOverworldWoodRecipes(List<IRecipe> recipes) {
        ResourceLocation group = new ResourceLocation(RetrofutureCore.MODID,
                "overworld_wood");
        for (int i = 0; i < RFCBlocks.OVERWORLD_WOOD_NAMES.length; i++) {
            String prefix = RFCBlocks.OVERWORLD_WOOD_NAMES[i];
            ItemStack planks = new ItemStack(net.minecraft.init.Blocks.PLANKS, 1, i);
            if (RFCItems.isItemRegistered(RFCItems.OVERWORLD_TRAPDOOR_ITEMS[i])) {
                recipes.add(new ShapedOreRecipe(group,
                        new ItemStack(RFCItems.OVERWORLD_TRAPDOOR_ITEMS[i], 2),
                        "PPP", "PPP", 'P', planks)
                        .setRegistryName(RetrofutureCore.MODID, prefix + "_trapdoor"));
            }
            if (RFCItems.isItemRegistered(RFCItems.OVERWORLD_BUTTON_ITEMS[i])) {
                recipes.add(new ShapelessOreRecipe(group,
                        new ItemStack(RFCItems.OVERWORLD_BUTTON_ITEMS[i]), planks)
                        .setRegistryName(RetrofutureCore.MODID, prefix + "_button"));
            }
            if (RFCItems.isItemRegistered(RFCItems.OVERWORLD_PRESSURE_PLATE_ITEMS[i])) {
                recipes.add(new ShapedOreRecipe(group,
                        new ItemStack(RFCItems.OVERWORLD_PRESSURE_PLATE_ITEMS[i]),
                        "PP", 'P', planks)
                        .setRegistryName(RetrofutureCore.MODID,
                                prefix + "_pressure_plate"));
            }
        }
        for (int i = 0; i < RFCBlocks.WOOD_SIGN_NAMES.length; i++) {
            if (RFCItems.isItemRegistered(RFCItems.WOOD_SIGN_ITEMS[i])) {
                String wood = RFCBlocks.WOOD_SIGN_NAMES[i];
                recipes.add(new ShapedOreRecipe(group,
                        new ItemStack(RFCItems.WOOD_SIGN_ITEMS[i], 3),
                        "PPP", "PPP", " S ",
                        'P', new ItemStack(Blocks.PLANKS, 1, i + 1),
                        'S', Items.STICK)
                        .setRegistryName(RetrofutureCore.MODID, wood + "_sign"));
            }
        }
    }

    private static void addCandleRecipes(List<IRecipe> recipes) {
        ResourceLocation group = new ResourceLocation(RetrofutureCore.MODID, "candle");
        if (RFCItems.isItemRegistered(RFCItems.CANDLE)) {
            recipes.add(new ShapedOreRecipe(group, new ItemStack(RFCItems.CANDLE),
                    "S", "H", 'S', Items.STRING,
                    'H', RFCCompat.HONEYCOMB_ORE_DICTIONARY)
                    .setRegistryName(RetrofutureCore.MODID, "candle"));
        }

        EnumDyeColor[] colors = {
                EnumDyeColor.WHITE, EnumDyeColor.ORANGE, EnumDyeColor.MAGENTA,
                EnumDyeColor.LIGHT_BLUE, EnumDyeColor.YELLOW, EnumDyeColor.LIME,
                EnumDyeColor.PINK, EnumDyeColor.GRAY, EnumDyeColor.SILVER,
                EnumDyeColor.CYAN, EnumDyeColor.PURPLE, EnumDyeColor.BLUE,
                EnumDyeColor.BROWN, EnumDyeColor.GREEN, EnumDyeColor.RED,
                EnumDyeColor.BLACK
        };
        ItemStack candle = RFCItems.effectiveStack(RFCItems.CANDLE);
        for (int i = 1; i < RFCItems.CANDLE_ITEMS.length; i++) {
            if (!RFCItems.isItemRegistered(RFCItems.CANDLE_ITEMS[i]) || candle.isEmpty()) {
                continue;
            }
            EnumDyeColor color = colors[i - 1];
            ItemStack dye = dyeStack(color);
            recipes.add(new ShapelessOreRecipe(group,
                    new ItemStack(RFCItems.CANDLE_ITEMS[i]), candle,
                    dye)
                    .setRegistryName(RetrofutureCore.MODID, RFCBlocks.CANDLE_NAMES[i]));
            ItemStack legacyDye = legacyDyeStack(color);
            if (RFCConfig.legacyDyeCompatibility && !legacyDye.isEmpty()
                    && !ItemStack.areItemsEqual(dye, legacyDye)) {
                recipes.add(new ShapelessOreRecipe(group,
                        new ItemStack(RFCItems.CANDLE_ITEMS[i]), candle, legacyDye)
                        .setRegistryName(RetrofutureCore.MODID,
                                RFCBlocks.CANDLE_NAMES[i] + "_legacy_dye"));
            }
        }
    }

    private static void addDyeRecipes(List<IRecipe> recipes) {
        addDyeRecipe(recipes, "white_dye_from_bone_meal", new ItemStack(Items.DYE, 1, 15),
                RFCItems.WHITE_DYE);
        addDyeRecipe(recipes, "black_dye_from_ink_sac", new ItemStack(Items.DYE, 1, 0),
                RFCItems.BLACK_DYE);
        addDyeRecipe(recipes, "blue_dye_from_lapis_lazuli", new ItemStack(Items.DYE, 1, 4),
                RFCItems.BLUE_DYE);
        addDyeRecipe(recipes, "brown_dye_from_cocoa_beans", new ItemStack(Items.DYE, 1, 3),
                RFCItems.BROWN_DYE);
        addDyeRecipe(recipes, "white_dye_from_lily_of_the_valley",
                RFCItems.effectiveStack(RFCItems.LILY_OF_THE_VALLEY), RFCItems.WHITE_DYE);
        addDyeRecipe(recipes, "black_dye_from_wither_rose",
                RFCItems.effectiveStack(RFCItems.WITHER_ROSE), RFCItems.BLACK_DYE);
        addDyeRecipe(recipes, "blue_dye_from_cornflower",
                RFCItems.effectiveStack(RFCItems.CORNFLOWER), RFCItems.BLUE_DYE);
    }

    private static void addDyeRecipe(List<IRecipe> recipes, String name, ItemStack input,
                                     net.minecraft.item.Item output) {
        if (input.isEmpty()) return;
        ResourceLocation group = new ResourceLocation(RetrofutureCore.MODID, "dye");
        recipes.add(new ShapelessOreRecipe(group, new ItemStack(output), input)
                .setRegistryName(RetrofutureCore.MODID, name));
    }

    private static ItemStack dyeStack(EnumDyeColor color) {
        if (color == EnumDyeColor.WHITE) return new ItemStack(RFCItems.WHITE_DYE);
        if (color == EnumDyeColor.BLACK) return new ItemStack(RFCItems.BLACK_DYE);
        if (color == EnumDyeColor.BLUE) return new ItemStack(RFCItems.BLUE_DYE);
        if (color == EnumDyeColor.BROWN) return new ItemStack(RFCItems.BROWN_DYE);
        return new ItemStack(Items.DYE, 1, color.getDyeDamage());
    }

    private static ItemStack legacyDyeStack(EnumDyeColor color) {
        if (!RFCConfig.legacyDyeCompatibility) return ItemStack.EMPTY;
        if (color == EnumDyeColor.WHITE) return new ItemStack(Items.DYE, 1, color.getDyeDamage());
        if (color == EnumDyeColor.BLACK) return new ItemStack(Items.DYE, 1, color.getDyeDamage());
        if (color == EnumDyeColor.BLUE) return new ItemStack(Items.DYE, 1, color.getDyeDamage());
        if (color == EnumDyeColor.BROWN) return new ItemStack(Items.DYE, 1, color.getDyeDamage());
        return ItemStack.EMPTY;
    }

    private static void addBlackstoneRecipes(List<IRecipe> recipes) {
        ResourceLocation group = new ResourceLocation(RetrofutureCore.MODID, "blackstone");
        addTwoByTwoRecipe(recipes, group, "polished_blackstone", RFCItems.BLACKSTONE, RFCItems.POLISHED_BLACKSTONE);
        addTwoByTwoRecipe(recipes, group, "polished_blackstone_bricks", RFCItems.POLISHED_BLACKSTONE, RFCItems.POLISHED_BLACKSTONE_BRICKS);
        addStoneFamilyRecipes(recipes, group, "blackstone", RFCItems.BLACKSTONE,
                RFCItems.BLACKSTONE_STAIRS, RFCItems.BLACKSTONE_SLAB, RFCItems.BLACKSTONE_WALL);
        addStoneFamilyRecipes(recipes, group, "polished_blackstone", RFCItems.POLISHED_BLACKSTONE,
                RFCItems.POLISHED_BLACKSTONE_STAIRS, RFCItems.POLISHED_BLACKSTONE_SLAB, RFCItems.POLISHED_BLACKSTONE_WALL);
        addStoneFamilyRecipes(recipes, group, "polished_blackstone_brick", RFCItems.POLISHED_BLACKSTONE_BRICKS,
                RFCItems.POLISHED_BLACKSTONE_BRICK_STAIRS, RFCItems.POLISHED_BLACKSTONE_BRICK_SLAB, RFCItems.POLISHED_BLACKSTONE_BRICK_WALL);
        if (RFCItems.isItemRegistered(RFCItems.CHISELED_POLISHED_BLACKSTONE) && !RFCItems.effectiveStack(RFCItems.POLISHED_BLACKSTONE_SLAB).isEmpty()) {
            recipes.add(new ShapedOreRecipe(group, new ItemStack(RFCItems.CHISELED_POLISHED_BLACKSTONE, 1),
                    "#", "#", '#', RFCItems.effectiveStack(RFCItems.POLISHED_BLACKSTONE_SLAB))
                    .setRegistryName(RetrofutureCore.MODID, "chiseled_polished_blackstone"));
        }
        if (RFCItems.isItemRegistered(RFCItems.POLISHED_BLACKSTONE_BUTTON) && !RFCItems.effectiveStack(RFCItems.POLISHED_BLACKSTONE).isEmpty()) {
            recipes.add(new ShapedOreRecipe(group, new ItemStack(RFCItems.POLISHED_BLACKSTONE_BUTTON, 1),
                    "#", '#', RFCItems.effectiveStack(RFCItems.POLISHED_BLACKSTONE))
                    .setRegistryName(RetrofutureCore.MODID, "polished_blackstone_button"));
        }
        if (RFCItems.isItemRegistered(RFCItems.POLISHED_BLACKSTONE_PRESSURE_PLATE) && !RFCItems.effectiveStack(RFCItems.POLISHED_BLACKSTONE).isEmpty()) {
            recipes.add(new ShapedOreRecipe(group, new ItemStack(RFCItems.POLISHED_BLACKSTONE_PRESSURE_PLATE, 1),
                    "##", '#', RFCItems.effectiveStack(RFCItems.POLISHED_BLACKSTONE))
                    .setRegistryName(RetrofutureCore.MODID, "polished_blackstone_pressure_plate"));
        }
    }

    private static void addBlackstoneVanillaRecipes(List<IRecipe> recipes) {
        ResourceLocation group = new ResourceLocation(RetrofutureCore.MODID, "blackstone");
        ItemStack material = RFCItems.effectiveStack(RFCItems.BLACKSTONE);
        if (material.isEmpty()) return;
        recipes.add(new ShapedOreRecipe(group, new ItemStack(Items.STONE_SWORD),
                "#", "#", "S", '#', material, 'S', "stickWood")
                .setRegistryName(RetrofutureCore.MODID, "stone_sword_from_blackstone"));
        recipes.add(new ShapedOreRecipe(group, new ItemStack(Items.STONE_PICKAXE),
                "###", " S ", " S ", '#', material, 'S', "stickWood")
                .setRegistryName(RetrofutureCore.MODID, "stone_pickaxe_from_blackstone"));
        recipes.add(new ShapedOreRecipe(group, new ItemStack(Items.STONE_AXE),
                "##", "#S", " S", '#', material, 'S', "stickWood")
                .setRegistryName(RetrofutureCore.MODID, "stone_axe_from_blackstone"));
        recipes.add(new ShapedOreRecipe(group, new ItemStack(Items.STONE_SHOVEL),
                "#", "S", "S", '#', material, 'S', "stickWood")
                .setRegistryName(RetrofutureCore.MODID, "stone_shovel_from_blackstone"));
        recipes.add(new ShapedOreRecipe(group, new ItemStack(Items.STONE_HOE),
                "##", " S", " S", '#', material, 'S', "stickWood")
                .setRegistryName(RetrofutureCore.MODID, "stone_hoe_from_blackstone"));
        recipes.add(new ShapedOreRecipe(group, new ItemStack(Blocks.FURNACE),
                "###", "# #", "###", '#', material)
                .setRegistryName(RetrofutureCore.MODID, "furnace_from_blackstone"));
        recipes.add(new ShapedOreRecipe(group, new ItemStack(Items.BREWING_STAND),
                " B ", "###", '#', material, 'B', Items.BLAZE_ROD)
                .setRegistryName(RetrofutureCore.MODID, "brewing_stand_from_blackstone"));
    }

    private static void addQuartzBricksRecipes(List<IRecipe> recipes) {
        ItemStack output = RFCItems.effectiveStack(RFCItems.QUARTZ_BRICKS, 4);
        if (output.isEmpty()) return;
        ResourceLocation group = new ResourceLocation(RetrofutureCore.MODID, "quartz_bricks");
        recipes.add(new ShapedOreRecipe(group, output, "##", "##", '#', new ItemStack(Blocks.QUARTZ_BLOCK))
                .setRegistryName(RetrofutureCore.MODID, "quartz_bricks"));
    }

    private static void addDeepslateRecipes(List<IRecipe> recipes) {
        ResourceLocation group = new ResourceLocation(RetrofutureCore.MODID, "deepslate");
        addTwoByTwoRecipe(recipes, group, "polished_deepslate", RFCItems.COBBLED_DEEPSLATE,
                RFCItems.POLISHED_DEEPSLATE);
        addTwoByTwoRecipe(recipes, group, "deepslate_bricks", RFCItems.POLISHED_DEEPSLATE,
                RFCItems.DEEPSLATE_BRICKS);
        addTwoByTwoRecipe(recipes, group, "deepslate_tiles", RFCItems.DEEPSLATE_BRICKS,
                RFCItems.DEEPSLATE_TILES);
        ItemStack cobbledSlab = RFCItems.effectiveStack(RFCItems.COBBLED_DEEPSLATE_SLAB);
        if (RFCItems.isItemRegistered(RFCItems.CHISELED_DEEPSLATE)
                && !cobbledSlab.isEmpty()) {
            recipes.add(new ShapedOreRecipe(group,
                    new ItemStack(RFCItems.CHISELED_DEEPSLATE),
                    "S", "S", 'S', cobbledSlab)
                    .setRegistryName(RetrofutureCore.MODID, "chiseled_deepslate"));
        }
        addStoneFamilyRecipes(recipes, group, "cobbled_deepslate", RFCItems.COBBLED_DEEPSLATE,
                RFCItems.COBBLED_DEEPSLATE_STAIRS, RFCItems.COBBLED_DEEPSLATE_SLAB,
                RFCItems.COBBLED_DEEPSLATE_WALL);
        addStoneFamilyRecipes(recipes, group, "polished_deepslate", RFCItems.POLISHED_DEEPSLATE,
                RFCItems.POLISHED_DEEPSLATE_STAIRS, RFCItems.POLISHED_DEEPSLATE_SLAB,
                RFCItems.POLISHED_DEEPSLATE_WALL);
        addStoneFamilyRecipes(recipes, group, "deepslate_brick", RFCItems.DEEPSLATE_BRICKS,
                RFCItems.DEEPSLATE_BRICK_STAIRS, RFCItems.DEEPSLATE_BRICK_SLAB,
                RFCItems.DEEPSLATE_BRICK_WALL);
        addStoneFamilyRecipes(recipes, group, "deepslate_tile", RFCItems.DEEPSLATE_TILES,
                RFCItems.DEEPSLATE_TILE_STAIRS, RFCItems.DEEPSLATE_TILE_SLAB,
                RFCItems.DEEPSLATE_TILE_WALL);
    }

    private static void addTwoByTwoRecipe(List<IRecipe> recipes, ResourceLocation group,
                                           String name, net.minecraft.item.Item input,
                                           net.minecraft.item.Item output) {
        ItemStack effectiveInput = RFCItems.effectiveStack(input);
        if (RFCItems.isItemRegistered(output) && !effectiveInput.isEmpty()) {
            recipes.add(new ShapedOreRecipe(group, new ItemStack(output, 4),
                    "##", "##", '#', effectiveInput)
                    .setRegistryName(RetrofutureCore.MODID, name));
        }
    }

    private static void addStoneFamilyRecipes(List<IRecipe> recipes, ResourceLocation group,
                                               String name, net.minecraft.item.Item material,
                                               net.minecraft.item.Item stairs,
                                               net.minecraft.item.Item slab,
                                               net.minecraft.item.Item wall) {
        ItemStack effectiveMaterial = RFCItems.effectiveStack(material);
        if (effectiveMaterial.isEmpty()) {
            return;
        }
        if (RFCItems.isItemRegistered(stairs)) {
            recipes.add(new ShapedOreRecipe(group, new ItemStack(stairs, 4),
                    "#  ", "## ", "###", '#', effectiveMaterial)
                    .setRegistryName(RetrofutureCore.MODID, name + "_stairs"));
        }
        if (RFCItems.isItemRegistered(slab)) {
            recipes.add(new ShapedOreRecipe(group, new ItemStack(slab, 6),
                    "###", '#', effectiveMaterial)
                    .setRegistryName(RetrofutureCore.MODID, name + "_slab"));
        }
        if (RFCItems.isItemRegistered(wall)) {
            recipes.add(new ShapedOreRecipe(group, new ItemStack(wall, 6),
                    "###", "###", '#', effectiveMaterial)
                    .setRegistryName(RetrofutureCore.MODID, name + "_wall"));
        }
    }

    private static void addRawMaterialRecipes(List<IRecipe> recipes, boolean copperOnly) {
        ResourceLocation group = new ResourceLocation(RetrofutureCore.MODID, "raw_materials");
        for (int i = 0; i < RFCRawOres.NAMES.length; i++) {
            if (RFCRawOres.isCopper(RFCRawOres.NAMES[i]) != copperOnly) {
                continue;
            }
            net.minecraft.item.Item raw = RFCItems.RAW_ORE_ITEMS[i];
            net.minecraft.item.Item block = RFCItems.RAW_ORE_BLOCK_ITEMS[i];
            ItemStack effectiveRaw = RFCItems.effectiveStack(raw);
            ItemStack effectiveBlock = RFCItems.effectiveStack(block);
            if (RFCItems.isItemRegistered(block) && !effectiveRaw.isEmpty()) {
                recipes.add(new ShapedOreRecipe(group, new ItemStack(block),
                        "###", "###", "###", '#', effectiveRaw)
                        .setRegistryName(RetrofutureCore.MODID,
                                RFCRawOres.rawBlockName(RFCRawOres.NAMES[i])));
            }
            if (RFCItems.isItemRegistered(raw) && !effectiveBlock.isEmpty()) {
                recipes.add(new ShapelessOreRecipe(group, new ItemStack(raw, 9), effectiveBlock)
                        .setRegistryName(RetrofutureCore.MODID,
                                RFCRawOres.rawItemName(RFCRawOres.NAMES[i])));
            }
        }
    }

    private static void addCustomRawMaterialRecipes(List<IRecipe> recipes) {
        ResourceLocation group = new ResourceLocation(RetrofutureCore.MODID,
                "custom_raw_materials");
        for (RFCCustomRawOres.Entry entry : RFCCustomRawOres.entries()) {
            ItemStack raw = entry.rawStack();
            ItemStack block = entry.blockStack();
            if (raw.isEmpty() || block.isEmpty()) {
                continue;
            }
            recipes.add(new ShapedOreRecipe(group, block.copy(),
                    "###", "###", "###", '#', raw.copy())
                    .setRegistryName(RetrofutureCore.MODID,
                            "custom_raw_" + entry.material() + "_block"));
            recipes.add(new ShapelessOreRecipe(group, copyWithCount(raw, 9), block.copy())
                    .setRegistryName(RetrofutureCore.MODID,
                            "custom_raw_" + entry.material()));
        }
    }

    private static ItemStack copyWithCount(ItemStack stack, int count) {
        ItemStack copy = stack.copy();
        copy.setCount(count);
        return copy;
    }

    private static void registerCustomRawOreDictionary() {
        for (RFCCustomRawOres.Entry entry : RFCCustomRawOres.entries()) {
            ItemStack raw = entry.rawStack();
            ItemStack block = entry.blockStack();
            if (!raw.isEmpty()) {
                OreDictionary.registerOre(entry.rawOreName(), raw);
            }
            if (!block.isEmpty()) {
                OreDictionary.registerOre(entry.rawBlockOreName(), block);
            }
        }
    }

    private static void addRawOreBlocks(List<net.minecraft.block.Block> blocks,
                                        boolean copperOnly) {
        for (int i = 0; i < RFCRawOres.NAMES.length; i++) {
            String material = RFCRawOres.NAMES[i];
            if (RFCItems.isRawOreMaterialEnabled(material)
                    && RFCRawOres.isCopper(material) == copperOnly
                    && (copperOnly
                    || RFCRawOreOreDictionaryCompat.hasSourceOre(material))) {
                blocks.add(RFCBlocks.RAW_ORE_BLOCKS[i]);
            }
        }
    }

    private static void addRawOreItems(List<net.minecraft.item.Item> items,
                                       boolean copperOnly) {
        for (int i = 0; i < RFCRawOres.NAMES.length; i++) {
            String material = RFCRawOres.NAMES[i];
            if (RFCItems.isRawOreMaterialEnabled(material)
                    && RFCRawOres.isCopper(material) == copperOnly
                    && (copperOnly
                    || RFCRawOreOreDictionaryCompat.hasSourceOre(material))) {
                items.add(RFCItems.RAW_ORE_ITEMS[i]);
                items.add(RFCItems.RAW_ORE_BLOCK_ITEMS[i]);
            }
        }
    }

    private static void registerRawOreDictionary(boolean copperOnly) {
        for (int i = 0; i < RFCRawOres.NAMES.length; i++) {
            if (RFCRawOres.isCopper(RFCRawOres.NAMES[i]) != copperOnly) {
                continue;
            }
            if (RFCItems.isItemRegistered(RFCItems.RAW_ORE_ITEMS[i])) {
                registerOre(RFCRawOres.rawOreName(RFCRawOres.NAMES[i]),
                        RFCItems.RAW_ORE_ITEMS[i]);
            }
            if (RFCItems.isItemRegistered(RFCItems.RAW_ORE_BLOCK_ITEMS[i])) {
                registerOre(RFCRawOres.rawBlockOreName(RFCRawOres.NAMES[i]),
                        RFCItems.RAW_ORE_BLOCK_ITEMS[i]);
            }
        }
    }

    private static void addCopperRecipes(List<IRecipe> recipes) {
        ResourceLocation group = new ResourceLocation(RetrofutureCore.MODID, "copper");
        if (RFCItems.isItemRegistered(RFCItems.COPPER_BLOCK)) {
            recipes.add(new ShapedOreRecipe(group, new ItemStack(RFCItems.COPPER_BLOCK),
                    "###", "###", "###", '#', "ingotCopper")
                    .setRegistryName(RetrofutureCore.MODID, "copper_block"));
        }
        ItemStack copperBlock = RFCItems.effectiveStack(RFCItems.COPPER_BLOCK);
        ItemStack waxedCopperBlock = RFCItems.effectiveStack(
                RFCItems.WAXED_COPPER_BLOCK_ITEMS[0]);
        if (RFCItems.isItemRegistered(RFCItems.COPPER_INGOT) && !copperBlock.isEmpty()) {
            recipes.add(new ShapelessOreRecipe(group,
                    new ItemStack(RFCItems.COPPER_INGOT, 9), copperBlock)
                    .setRegistryName(RetrofutureCore.MODID, "copper_ingot"));
        }
        if (RFCItems.isItemRegistered(RFCItems.COPPER_INGOT)
                && !waxedCopperBlock.isEmpty()) {
            recipes.add(new ShapelessOreRecipe(group,
                    new ItemStack(RFCItems.COPPER_INGOT, 9), waxedCopperBlock)
                    .setRegistryName(RetrofutureCore.MODID,
                            "copper_ingot_from_waxed_copper_block"));
        }

        for (int i = 0; i < RFCItems.COPPER_BLOCK_ITEMS.length; i++) {
            addCutCopperRecipes(recipes, group, RFCItems.COPPER_BLOCK_ITEMS[i],
                    RFCItems.CUT_COPPER_ITEMS[i], RFCItems.CUT_COPPER_STAIR_ITEMS[i],
                    RFCItems.CUT_COPPER_SLAB_ITEMS[i]);
            addCutCopperRecipes(recipes, group, RFCItems.WAXED_COPPER_BLOCK_ITEMS[i],
                    RFCItems.WAXED_CUT_COPPER_ITEMS[i],
                    RFCItems.WAXED_CUT_COPPER_STAIR_ITEMS[i],
                    RFCItems.WAXED_CUT_COPPER_SLAB_ITEMS[i]);
        }

        if (RFCItems.isItemRegistered(RFCItems.LIGHTNING_ROD)) {
            recipes.add(new ShapedOreRecipe(group, new ItemStack(RFCItems.LIGHTNING_ROD),
                    "#", "#", "#", '#', "ingotCopper")
                    .setRegistryName(RetrofutureCore.MODID, "lightning_rod"));
        }
        if (RFCItems.isItemRegistered(RFCItems.SPYGLASS)) {
            recipes.add(new ShapedOreRecipe(group, new ItemStack(RFCItems.SPYGLASS),
                    " A ", " C ", " C ", 'A', "gemAmethyst", 'C', "ingotCopper")
                    .setRegistryName(RetrofutureCore.MODID, "spyglass"));
        }

        if (RFCCompat.hasCompatibleHoneycomb()) {
            addWaxingRecipes(recipes, group, RFCItems.COPPER_BLOCK_ITEMS,
                    RFCItems.WAXED_COPPER_BLOCK_ITEMS);
            addWaxingRecipes(recipes, group, RFCItems.CUT_COPPER_ITEMS,
                    RFCItems.WAXED_CUT_COPPER_ITEMS);
            addWaxingRecipes(recipes, group, RFCItems.CUT_COPPER_STAIR_ITEMS,
                    RFCItems.WAXED_CUT_COPPER_STAIR_ITEMS);
            addWaxingRecipes(recipes, group, RFCItems.CUT_COPPER_SLAB_ITEMS,
                    RFCItems.WAXED_CUT_COPPER_SLAB_ITEMS);
            addWaxingRecipes(recipes, group, RFCItems.LIGHTNING_ROD_ITEMS,
                    RFCItems.WAXED_LIGHTNING_ROD_ITEMS);
        }
    }

    private static void addCutCopperRecipes(List<IRecipe> recipes, ResourceLocation group,
                                             net.minecraft.item.Item block,
                                             net.minecraft.item.Item cut,
                                             net.minecraft.item.Item stairs,
                                             net.minecraft.item.Item slab) {
        ItemStack effectiveBlock = RFCItems.effectiveStack(block);
        ItemStack effectiveCut = RFCItems.effectiveStack(cut);
        if (RFCItems.isItemRegistered(cut) && !effectiveBlock.isEmpty()) {
            recipes.add(new ShapedOreRecipe(group, new ItemStack(cut, 4),
                    "##", "##", '#', effectiveBlock)
                    .setRegistryName(RetrofutureCore.MODID,
                            cut.getRegistryName().getPath()));
        }
        if (RFCItems.isItemRegistered(stairs) && !effectiveCut.isEmpty()) {
            recipes.add(new ShapedOreRecipe(group, new ItemStack(stairs, 4),
                    "#  ", "## ", "###", '#', effectiveCut)
                    .setRegistryName(RetrofutureCore.MODID,
                            stairs.getRegistryName().getPath()));
        }
        if (RFCItems.isItemRegistered(slab) && !effectiveCut.isEmpty()) {
            recipes.add(new ShapedOreRecipe(group, new ItemStack(slab, 6),
                    "###", '#', effectiveCut)
                    .setRegistryName(RetrofutureCore.MODID,
                            slab.getRegistryName().getPath()));
        }
    }

    private static void addWaxingRecipes(List<IRecipe> recipes, ResourceLocation group,
                                          net.minecraft.item.Item[] unwaxed,
                                          net.minecraft.item.Item[] waxed) {
        for (int i = 0; i < unwaxed.length; i++) {
            ItemStack effectiveUnwaxed = RFCItems.effectiveStack(unwaxed[i]);
            if (RFCItems.isItemRegistered(waxed[i]) && !effectiveUnwaxed.isEmpty()) {
                recipes.add(new ShapelessOreRecipe(group, new ItemStack(waxed[i]),
                        effectiveUnwaxed, RFCCompat.HONEYCOMB_ORE_DICTIONARY)
                        .setRegistryName(RetrofutureCore.MODID,
                                waxed[i].getRegistryName().getPath()
                                        + "_from_honeycomb"));
            }
        }
    }

    private static void addNetherWoodRecipes(List<IRecipe> recipes, String prefix,
                                              net.minecraft.item.Item stem,
                                              net.minecraft.item.Item strippedStem,
                                              net.minecraft.item.Item hyphae,
                                              net.minecraft.item.Item strippedHyphae,
                                              net.minecraft.item.Item planks,
                                              net.minecraft.item.Item stairs,
                                              net.minecraft.item.Item slab,
                                              net.minecraft.item.Item fence,
                                              net.minecraft.item.Item fenceGate,
                                              net.minecraft.item.Item door,
                                              net.minecraft.item.Item trapdoor,
                                              net.minecraft.item.Item button,
                                              net.minecraft.item.Item pressurePlate) {
        ResourceLocation group = new ResourceLocation(RetrofutureCore.MODID, prefix + "_wood");
        ItemStack stemStack = RFCItems.effectiveStack(stem);
        ItemStack strippedStemStack = RFCItems.effectiveStack(strippedStem);
        ItemStack hyphaeStack = RFCItems.effectiveStack(hyphae);
        ItemStack strippedHyphaeStack = RFCItems.effectiveStack(strippedHyphae);
        ItemStack plankStack = RFCItems.effectiveStack(planks);
        if (RFCItems.isItemRegistered(planks)) {
            addShapelessConversion(recipes, group, planks, 4, stemStack,
                    prefix + "_planks_from_stem");
            addShapelessConversion(recipes, group, planks, 4, strippedStemStack,
                    prefix + "_planks_from_stripped_stem");
            addShapelessConversion(recipes, group, planks, 4, hyphaeStack,
                    prefix + "_planks_from_hyphae");
            addShapelessConversion(recipes, group, planks, 4, strippedHyphaeStack,
                    prefix + "_planks_from_stripped_hyphae");
        }
        if (RFCItems.isItemRegistered(hyphae) && !stemStack.isEmpty()) {
            recipes.add(new ShapedOreRecipe(group, new ItemStack(hyphae, 3),
                    "SS", "SS", 'S', stemStack)
                    .setRegistryName(RetrofutureCore.MODID, prefix + "_hyphae"));
        }
        if (RFCItems.isItemRegistered(strippedHyphae) && !strippedStemStack.isEmpty()) {
            recipes.add(new ShapedOreRecipe(group, new ItemStack(strippedHyphae, 3),
                    "SS", "SS", 'S', strippedStemStack)
                    .setRegistryName(RetrofutureCore.MODID,
                            "stripped_" + prefix + "_hyphae"));
        }
        if (plankStack.isEmpty()) {
            return;
        }
        recipes.add(new ShapedOreRecipe(group, new ItemStack(Items.STICK, 4),
                "P", "P", 'P', plankStack)
                .setRegistryName(RetrofutureCore.MODID, prefix + "_sticks"));
        addWoodShapeRecipes(recipes, group, prefix, plankStack, stairs, slab, fence,
                fenceGate, door, trapdoor, button, pressurePlate);
        net.minecraft.item.Item sign = "crimson".equals(prefix) ? RFCItems.CRIMSON_SIGN : RFCItems.WARPED_SIGN;
        if (RFCItems.isItemRegistered(sign)) {
            recipes.add(new ShapedOreRecipe(group, new ItemStack(sign, 3),
                    "PPP", "PPP", " S ", 'P', plankStack, 'S', Items.STICK)
                    .setRegistryName(RetrofutureCore.MODID, prefix + "_sign"));
        }
    }

    private static void addShapelessConversion(List<IRecipe> recipes, ResourceLocation group,
                                                net.minecraft.item.Item output, int count,
                                                ItemStack input, String name) {
        if (!input.isEmpty()) {
            recipes.add(new ShapelessOreRecipe(group, new ItemStack(output, count), input)
                    .setRegistryName(RetrofutureCore.MODID, name));
        }
    }

    private static void addWoodShapeRecipes(List<IRecipe> recipes, ResourceLocation group,
                                            String prefix, ItemStack planks,
                                            net.minecraft.item.Item stairs,
                                            net.minecraft.item.Item slab,
                                            net.minecraft.item.Item fence,
                                            net.minecraft.item.Item fenceGate,
                                            net.minecraft.item.Item door,
                                            net.minecraft.item.Item trapdoor,
                                            net.minecraft.item.Item button,
                                            net.minecraft.item.Item pressurePlate) {
        if (RFCItems.isItemRegistered(stairs)) {
            recipes.add(new ShapedOreRecipe(group, new ItemStack(stairs, 4),
                    "P  ", "PP ", "PPP", 'P', planks)
                    .setRegistryName(RetrofutureCore.MODID, prefix + "_stairs"));
        }
        if (RFCItems.isItemRegistered(slab)) {
            recipes.add(new ShapedOreRecipe(group, new ItemStack(slab, 6),
                    "PPP", 'P', planks)
                    .setRegistryName(RetrofutureCore.MODID, prefix + "_slab"));
        }
        if (RFCItems.isItemRegistered(fence)) {
            recipes.add(new ShapedOreRecipe(group, new ItemStack(fence, 3),
                    "PSP", "PSP", 'P', planks, 'S', Items.STICK)
                    .setRegistryName(RetrofutureCore.MODID, prefix + "_fence"));
        }
        if (RFCItems.isItemRegistered(fenceGate)) {
            recipes.add(new ShapedOreRecipe(group, new ItemStack(fenceGate),
                    "SPS", "SPS", 'P', planks, 'S', Items.STICK)
                    .setRegistryName(RetrofutureCore.MODID, prefix + "_fence_gate"));
        }
        if (RFCItems.isItemRegistered(door)) {
            recipes.add(new ShapedOreRecipe(group, new ItemStack(door, 3),
                    "PP", "PP", "PP", 'P', planks)
                    .setRegistryName(RetrofutureCore.MODID, prefix + "_door"));
        }
        if (RFCItems.isItemRegistered(trapdoor)) {
            recipes.add(new ShapedOreRecipe(group, new ItemStack(trapdoor, 2),
                    "PPP", "PPP", 'P', planks)
                    .setRegistryName(RetrofutureCore.MODID, prefix + "_trapdoor"));
        }
        if (RFCItems.isItemRegistered(button)) {
            recipes.add(new ShapelessOreRecipe(group, new ItemStack(button), planks)
                    .setRegistryName(RetrofutureCore.MODID, prefix + "_button"));
        }
        if (RFCItems.isItemRegistered(pressurePlate)) {
            recipes.add(new ShapedOreRecipe(group, new ItemStack(pressurePlate),
                    "PP", 'P', planks)
                    .setRegistryName(RetrofutureCore.MODID,
                            prefix + "_pressure_plate"));
        }
    }
}
