/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockContainer
 *  net.minecraft.block.BlockFlower$EnumFlowerType
 *  net.minecraft.enchantment.Enchantment
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving$SpawnPlacementType
 *  net.minecraft.entity.EntitySpawnPlacementRegistry
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.item.EnumDyeColor
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.crafting.IRecipe
 *  net.minecraft.item.crafting.Ingredient
 *  net.minecraft.item.crafting.ShapelessRecipes
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.world.biome.Biome
 *  net.minecraftforge.common.BiomeDictionary
 *  net.minecraftforge.common.BiomeDictionary$Type
 *  net.minecraftforge.event.RegistryEvent$MissingMappings
 *  net.minecraftforge.event.RegistryEvent$MissingMappings$Mapping
 *  net.minecraftforge.event.RegistryEvent$Register
 *  net.minecraftforge.fml.common.Loader
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.registry.EntityEntry
 *  net.minecraftforge.fml.common.registry.EntityEntryBuilder
 *  net.minecraftforge.fml.common.registry.GameRegistry
 *  net.minecraftforge.oredict.OreDictionary
 *  net.minecraftforge.oredict.ShapedOreRecipe
 *  net.minecraftforge.oredict.ShapelessOreRecipe
 *  net.minecraftforge.registries.IForgeRegistry
 *  net.minecraftforge.registries.IForgeRegistryEntry
 */
package xy177.farmersfuturedelight.common.registry;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.BlockFlower;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntitySpawnPlacementRegistry;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.crafting.ShapelessRecipes;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.EntityEntryBuilder;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.oredict.ShapedOreRecipe;
import net.minecraftforge.oredict.ShapelessOreRecipe;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.IForgeRegistryEntry;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.FFDCompat;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.block.BlockGlowLichen;
import xy177.farmersfuturedelight.common.block.BlockOverworldButton;
import xy177.farmersfuturedelight.common.block.BlockOverworldPressurePlate;
import xy177.farmersfuturedelight.common.block.BlockOverworldTrapDoor;
import xy177.farmersfuturedelight.common.block.BlockStrippedLog;
import xy177.farmersfuturedelight.common.block.CopperWeathering;
import xy177.farmersfuturedelight.common.entity.EntityAllay;
import xy177.farmersfuturedelight.common.entity.EntityAxolotl;
import xy177.farmersfuturedelight.common.entity.EntityBee;
import xy177.farmersfuturedelight.common.entity.EntityCamel;
import xy177.farmersfuturedelight.common.entity.EntityCat;
import xy177.farmersfuturedelight.common.entity.EntityChestBoat;
import xy177.farmersfuturedelight.common.entity.EntityCod;
import xy177.farmersfuturedelight.common.entity.EntityCrossbowArrow;
import xy177.farmersfuturedelight.common.entity.EntityDolphin;
import xy177.farmersfuturedelight.common.entity.EntityDrowned;
import xy177.farmersfuturedelight.common.entity.EntityFox;
import xy177.farmersfuturedelight.common.entity.EntityFrog;
import xy177.farmersfuturedelight.common.entity.EntityFutureBoat;
import xy177.farmersfuturedelight.common.entity.EntityGlowItemFrame;
import xy177.farmersfuturedelight.common.entity.EntityGlowSquid;
import xy177.farmersfuturedelight.common.entity.EntityGoat;
import xy177.farmersfuturedelight.common.entity.EntityHoglin;
import xy177.farmersfuturedelight.common.entity.EntityPanda;
import xy177.farmersfuturedelight.common.entity.EntityPhantom;
import xy177.farmersfuturedelight.common.entity.EntityPiglin;
import xy177.farmersfuturedelight.common.entity.EntityPiglinBrute;
import xy177.farmersfuturedelight.common.entity.EntityPillager;
import xy177.farmersfuturedelight.common.entity.EntityPufferfish;
import xy177.farmersfuturedelight.common.entity.EntityRavager;
import xy177.farmersfuturedelight.common.entity.EntitySalmon;
import xy177.farmersfuturedelight.common.entity.EntitySniffer;
import xy177.farmersfuturedelight.common.entity.EntityStrider;
import xy177.farmersfuturedelight.common.entity.EntityTadpole;
import xy177.farmersfuturedelight.common.entity.EntityTraderLlama;
import xy177.farmersfuturedelight.common.entity.EntityTrident;
import xy177.farmersfuturedelight.common.entity.EntityTropicalFish;
import xy177.farmersfuturedelight.common.entity.EntityTurtle;
import xy177.farmersfuturedelight.common.entity.EntityWanderingTrader;
import xy177.farmersfuturedelight.common.entity.EntityWarden;
import xy177.farmersfuturedelight.common.entity.EntityZoglin;
import xy177.farmersfuturedelight.common.item.ItemSuspiciousStew;
import xy177.farmersfuturedelight.common.registry.FFDArmorTrims;
import xy177.farmersfuturedelight.common.registry.FFDBiomes;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDCustomRawOres;
import xy177.farmersfuturedelight.common.registry.FFDCustomStrippedWoods;
import xy177.farmersfuturedelight.common.registry.FFDDeepslateOreCompat;
import xy177.farmersfuturedelight.common.registry.FFDEnchantments;
import xy177.farmersfuturedelight.common.registry.FFDEntities;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDMetalNuggetIngredient;
import xy177.farmersfuturedelight.common.registry.FFDModernItemLookup;
import xy177.farmersfuturedelight.common.registry.FFDRawOreOreDictionaryCompat;
import xy177.farmersfuturedelight.common.registry.FFDRawOres;
import xy177.farmersfuturedelight.common.registry.FFDRecipeArmorDyes;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.registry.FFDStoneDecor;
import xy177.farmersfuturedelight.common.registry.FFDSuspiciousStewIngredients;
import xy177.farmersfuturedelight.common.registry.FFDWorkstationDefaults;
import xy177.farmersfuturedelight.common.registry.RecipeBundleDyeing;
import xy177.farmersfuturedelight.common.registry.RecipeDecoratedPot;
import xy177.farmersfuturedelight.common.world.nether.NetherSpawns;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDRegistryEvents {
    private FFDRegistryEvents() {
    }

    @SubscribeEvent
    public static void registerEnchantments(RegistryEvent.Register<Enchantment> event) {
        FFDEnchantments.register((IForgeRegistry<Enchantment>)event.getRegistry());
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void registerBlocks(RegistryEvent.Register<Block> event) {
        ArrayList<Block> blocks = new ArrayList<Block>();
        if (FFDItems.isFlowersEnabled()) {
            Collections.addAll(blocks, new Block[]{FFDBlocks.CORNFLOWER, FFDBlocks.LILY_OF_THE_VALLEY, FFDBlocks.WITHER_ROSE, FFDBlocks.POTTED_CORNFLOWER, FFDBlocks.POTTED_LILY_OF_THE_VALLEY, FFDBlocks.POTTED_WITHER_ROSE, FFDBlocks.GOLDEN_DANDELION, FFDBlocks.POTTED_GOLDEN_DANDELION});
        }
        if (FFDItems.isBambooEnabled()) {
            Collections.addAll(blocks, new Block[]{FFDBlocks.BAMBOO, FFDBlocks.BAMBOO_SAPLING, FFDBlocks.POTTED_BAMBOO});
        }
        if (FFDItems.isScaffoldingEnabled()) {
            blocks.add((Block)FFDBlocks.SCAFFOLDING);
        }
        if (FFDItems.isSweetBerryEnabled()) {
            blocks.add((Block)FFDBlocks.SWEET_BERRY_BUSH);
        }
        if (FFDItems.isMossEnabled()) {
            blocks.add(FFDBlocks.MOSS_BLOCK);
            blocks.add(FFDBlocks.MOSS_CARPET);
        }
        if (FFDItems.isGlowBerryEnabled()) {
            blocks.add(FFDBlocks.CAVE_VINES);
            blocks.add(FFDBlocks.CAVE_VINES_PLANT);
        }
        if (FFDItems.isAzaleaEnabled()) {
            blocks.add((Block)FFDBlocks.AZALEA);
            blocks.add((Block)FFDBlocks.FLOWERING_AZALEA);
            blocks.add(FFDBlocks.POTTED_AZALEA_BUSH);
            blocks.add(FFDBlocks.POTTED_FLOWERING_AZALEA_BUSH);
            blocks.add((Block)FFDBlocks.AZALEA_LEAVES);
            blocks.add((Block)FFDBlocks.FLOWERING_AZALEA_LEAVES);
        }
        if (FFDItems.isDripleafEnabled()) {
            blocks.add(FFDBlocks.SMALL_DRIPLEAF);
            blocks.add(FFDBlocks.BIG_DRIPLEAF_STEM);
            blocks.add(FFDBlocks.BIG_DRIPLEAF);
            blocks.add(FFDBlocks.BIG_DRIPLEAF_WATERLOGGED);
        }
        if (FFDItems.isRootedDirtEnabled()) {
            blocks.add(FFDBlocks.ROOTED_DIRT);
        }
        if (FFDItems.isHangingRootsEnabled()) {
            blocks.add(FFDBlocks.HANGING_ROOTS);
        }
        if (FFDItems.isSporeBlossomEnabled()) {
            blocks.add(FFDBlocks.SPORE_BLOSSOM);
        }
        if (FFDItems.isGlowLichenEnabled()) {
            for (BlockGlowLichen block2 : FFDBlocks.GLOW_LICHEN_VARIANTS) {
                blocks.add(block2);
            }
        }
        if (FFDItems.isAmethystEnabled()) {
            blocks.add(FFDBlocks.AMETHYST_BLOCK);
            blocks.add(FFDBlocks.BUDDING_AMETHYST);
            blocks.add(FFDBlocks.SMALL_AMETHYST_BUD);
            blocks.add(FFDBlocks.MEDIUM_AMETHYST_BUD);
            blocks.add(FFDBlocks.LARGE_AMETHYST_BUD);
            blocks.add(FFDBlocks.AMETHYST_CLUSTER);
            blocks.add(FFDBlocks.CALCITE);
            blocks.add(FFDBlocks.SMOOTH_BASALT);
            blocks.add((Block)FFDBlocks.TINTED_GLASS);
        }
        if (FFDItems.isNetheriteEnabled()) {
            blocks.add(FFDBlocks.ANCIENT_DEBRIS);
            blocks.add(FFDBlocks.NETHERITE_BLOCK);
        }
        if (FFDItems.isDripstoneEnabled()) {
            blocks.add(FFDBlocks.DRIPSTONE_BLOCK);
            blocks.add((Block)FFDBlocks.POINTED_DRIPSTONE);
        }
        if (FFDItems.isIronChainEnabled()) {
            blocks.add(FFDBlocks.IRON_CHAIN);
        }
        if (FFDItems.isLanternEnabled()) {
            blocks.add(FFDBlocks.LANTERN);
        }
        if (FFDItems.isLightEnabled()) {
            blocks.add(FFDBlocks.LIGHT);
        }
        if (FFDItems.isCandleEnabled()) {
            Collections.addAll(blocks, FFDBlocks.CANDLES);
            Collections.addAll(blocks, FFDBlocks.CANDLE_CAKES);
        }
        if (FFDItems.isPowderSnowEnabled()) {
            blocks.add(FFDBlocks.POWDER_SNOW);
        }
        blocks.add((Block)FFDBlocks.LAVA_CAULDRON);
        blocks.add((Block)FFDBlocks.POWDER_SNOW_CAULDRON);
        if (FFDItems.isDeepslateEnabled()) {
            FFDRegistryEvents.addDeepslateBlocks(blocks);
            FFDDeepslateOreCompat.prepare((IForgeRegistry<Block>)event.getRegistry());
            blocks.addAll(FFDDeepslateOreCompat.blocks());
        }
        if (FFDItems.isRawOreEnabled()) {
            FFDRegistryEvents.addRawOreBlocks(blocks, false);
        }
        if (FFDItems.isCopperEnabled()) {
            blocks.add(FFDBlocks.COPPER_ORE);
            FFDRegistryEvents.addRawOreBlocks(blocks, true);
            Collections.addAll(blocks, FFDBlocks.COPPER_BLOCKS);
            Collections.addAll(blocks, FFDBlocks.WAXED_COPPER_BLOCKS);
            Collections.addAll(blocks, FFDBlocks.CUT_COPPER_BLOCKS);
            Collections.addAll(blocks, FFDBlocks.WAXED_CUT_COPPER_BLOCKS);
            Collections.addAll(blocks, FFDBlocks.CUT_COPPER_STAIRS);
            Collections.addAll(blocks, FFDBlocks.WAXED_CUT_COPPER_STAIRS);
            Collections.addAll(blocks, FFDBlocks.CUT_COPPER_SLABS);
            Collections.addAll(blocks, FFDBlocks.WAXED_CUT_COPPER_SLABS);
            Collections.addAll(blocks, FFDBlocks.CUT_COPPER_DOUBLE_SLABS);
            Collections.addAll(blocks, FFDBlocks.WAXED_CUT_COPPER_DOUBLE_SLABS);
            Collections.addAll(blocks, FFDBlocks.LIGHTNING_RODS);
            Collections.addAll(blocks, FFDBlocks.WAXED_LIGHTNING_RODS);
            Collections.addAll(blocks, FFDBlocks.LIGHTNING_RODS_WATERLOGGED);
            Collections.addAll(blocks, FFDBlocks.WAXED_LIGHTNING_RODS_WATERLOGGED);
            if (FFDItems.isDeepslateEnabled()) {
                blocks.add(FFDBlocks.DEEPSLATE_COPPER_ORE);
            }
        }
        if (FFDItems.isKelpEnabled()) {
            blocks.add((Block)FFDBlocks.KELP_YOUNG);
            blocks.add((Block)FFDBlocks.KELP);
            blocks.add((Block)FFDBlocks.KELP_PLANT);
            blocks.add(FFDBlocks.DRIED_KELP_BLOCK);
        }
        if (FFDItems.isSeagrassEnabled()) {
            blocks.add((Block)FFDBlocks.SEAGRASS);
            blocks.add((Block)FFDBlocks.TALL_SEAGRASS);
        }
        if (FFDItems.isSeaPickleEnabled()) {
            blocks.add((Block)FFDBlocks.SEA_PICKLE);
        }
        if (FFDItems.isCoralEnabled()) {
            Collections.addAll(blocks, FFDBlocks.CORAL_BLOCKS);
            Collections.addAll(blocks, FFDBlocks.DEAD_CORAL_BLOCKS);
            Collections.addAll(blocks, FFDBlocks.CORALS);
            Collections.addAll(blocks, FFDBlocks.DEAD_CORALS);
            Collections.addAll(blocks, FFDBlocks.CORAL_FANS);
            Collections.addAll(blocks, FFDBlocks.DEAD_CORAL_FANS);
            Collections.addAll(blocks, FFDBlocks.CORAL_WALL_FANS);
            Collections.addAll(blocks, FFDBlocks.DEAD_CORAL_WALL_FANS);
        }
        if (FFDItems.isBlueIceEnabled()) {
            blocks.add(FFDBlocks.BLUE_ICE);
        }
        if (FFDItems.isConduitEnabled()) {
            blocks.add((Block)FFDBlocks.CONDUIT);
        }
        if (FFDItems.isBubbleColumnEnabled()) {
            blocks.add(FFDBlocks.BUBBLE_COLUMN);
        }
        if (FFDItems.isStrippedWoodEnabled()) {
            FFDCustomStrippedWoods.prepare((IForgeRegistry<Block>)event.getRegistry());
            FFDBlocks.OVERWORLD_TRAPDOORS[0].func_149647_a(null);
            FFDBlocks.OVERWORLD_BUTTONS[0].func_149647_a(null);
            FFDBlocks.OVERWORLD_PRESSURE_PLATES[0].func_149647_a(null);
            Collections.addAll(blocks, FFDBlocks.WOODS);
            Collections.addAll(blocks, FFDBlocks.STRIPPED_LOGS);
            Collections.addAll(blocks, FFDBlocks.STRIPPED_WOODS);
            Collections.addAll(blocks, FFDBlocks.OVERWORLD_TRAPDOORS);
            Collections.addAll(blocks, FFDBlocks.OVERWORLD_TRAPDOORS_WATERLOGGED);
            Collections.addAll(blocks, FFDBlocks.OVERWORLD_BUTTONS);
            Collections.addAll(blocks, FFDBlocks.OVERWORLD_PRESSURE_PLATES);
            Collections.addAll(blocks, FFDBlocks.WOOD_STANDING_SIGNS);
            Collections.addAll(blocks, FFDBlocks.WOOD_WALL_SIGNS);
            for (FFDCustomStrippedWoods.Entry entry : FFDCustomStrippedWoods.entries()) {
                if (!entry.isEnabled()) continue;
                if (entry.logBlock() != null) {
                    blocks.add(entry.logBlock());
                }
                if (entry.woodBlock() == null) continue;
                blocks.add(entry.woodBlock());
            }
        }
        if (FFDItems.isPumpkinEnabled()) {
            blocks.add(FFDBlocks.PUMPKIN);
        }
        if (FFDItems.isPrismarineDecorEnabled()) {
            Collections.addAll(blocks, FFDBlocks.PRISMARINE_STAIRS);
            Collections.addAll(blocks, FFDBlocks.PRISMARINE_SLABS);
            Collections.addAll(blocks, FFDBlocks.PRISMARINE_DOUBLE_SLABS);
        }
        if (FFDItems.isTurtleEnabled()) {
            blocks.add(FFDBlocks.TURTLE_EGG);
        }
        if (FFDItems.isHoneyEnabled()) {
            blocks.add(FFDBlocks.HONEY_BLOCK);
            blocks.add(FFDBlocks.HONEYCOMB_BLOCK);
            blocks.add(FFDBlocks.BEE_NEST);
            blocks.add(FFDBlocks.BEEHIVE);
        }
        if (FFDItems.isCrimsonEnabled()) {
            blocks.add(FFDBlocks.CRIMSON_NYLIUM);
            blocks.add((Block)FFDBlocks.CRIMSON_FUNGUS);
            blocks.add((Block)FFDBlocks.CRIMSON_ROOTS);
            blocks.add(FFDBlocks.POTTED_CRIMSON_FUNGUS);
            blocks.add(FFDBlocks.POTTED_CRIMSON_ROOTS);
            blocks.add(FFDBlocks.WEEPING_VINES);
            blocks.add(FFDBlocks.WEEPING_VINES_PLANT);
        }
        if (FFDItems.isWarpedEnabled()) {
            blocks.add(FFDBlocks.WARPED_NYLIUM);
            blocks.add((Block)FFDBlocks.WARPED_FUNGUS);
            blocks.add((Block)FFDBlocks.WARPED_ROOTS);
            blocks.add(FFDBlocks.POTTED_WARPED_FUNGUS);
            blocks.add(FFDBlocks.POTTED_WARPED_ROOTS);
            blocks.add((Block)FFDBlocks.NETHER_SPROUTS);
            blocks.add(FFDBlocks.TWISTING_VINES);
            blocks.add(FFDBlocks.TWISTING_VINES_PLANT);
        }
        if (FFDItems.isCrimsonWoodEnabled()) {
            blocks.add((Block)FFDBlocks.CRIMSON_STEM);
            blocks.add((Block)FFDBlocks.STRIPPED_CRIMSON_STEM);
            blocks.add((Block)FFDBlocks.CRIMSON_HYPHAE);
            blocks.add((Block)FFDBlocks.STRIPPED_CRIMSON_HYPHAE);
            blocks.add(FFDBlocks.CRIMSON_PLANKS);
            blocks.add((Block)FFDBlocks.CRIMSON_STAIRS);
            blocks.add((Block)FFDBlocks.CRIMSON_SLAB);
            blocks.add((Block)FFDBlocks.CRIMSON_DOUBLE_SLAB);
            blocks.add((Block)FFDBlocks.CRIMSON_FENCE);
            blocks.add((Block)FFDBlocks.CRIMSON_FENCE_GATE);
            blocks.add((Block)FFDBlocks.CRIMSON_DOOR);
            blocks.add((Block)FFDBlocks.CRIMSON_TRAPDOOR);
            blocks.add((Block)FFDBlocks.CRIMSON_TRAPDOOR_WATERLOGGED);
            blocks.add((Block)FFDBlocks.CRIMSON_BUTTON);
            blocks.add((Block)FFDBlocks.CRIMSON_PRESSURE_PLATE);
            blocks.add((Block)FFDBlocks.CRIMSON_SIGN);
            blocks.add((Block)FFDBlocks.CRIMSON_WALL_SIGN);
        }
        if (FFDItems.isWarpedWoodEnabled()) {
            blocks.add((Block)FFDBlocks.WARPED_STEM);
            blocks.add((Block)FFDBlocks.STRIPPED_WARPED_STEM);
            blocks.add((Block)FFDBlocks.WARPED_HYPHAE);
            blocks.add((Block)FFDBlocks.STRIPPED_WARPED_HYPHAE);
            blocks.add(FFDBlocks.WARPED_WART_BLOCK);
            blocks.add(FFDBlocks.WARPED_PLANKS);
            blocks.add((Block)FFDBlocks.WARPED_STAIRS);
            blocks.add((Block)FFDBlocks.WARPED_SLAB);
            blocks.add((Block)FFDBlocks.WARPED_DOUBLE_SLAB);
            blocks.add((Block)FFDBlocks.WARPED_FENCE);
            blocks.add((Block)FFDBlocks.WARPED_FENCE_GATE);
            blocks.add((Block)FFDBlocks.WARPED_DOOR);
            blocks.add((Block)FFDBlocks.WARPED_TRAPDOOR);
            blocks.add((Block)FFDBlocks.WARPED_TRAPDOOR_WATERLOGGED);
            blocks.add((Block)FFDBlocks.WARPED_BUTTON);
            blocks.add((Block)FFDBlocks.WARPED_PRESSURE_PLATE);
            blocks.add((Block)FFDBlocks.WARPED_SIGN);
            blocks.add((Block)FFDBlocks.WARPED_WALL_SIGN);
        }
        if (FFDItems.isCrimsonWoodEnabled() || FFDItems.isWarpedWoodEnabled()) {
            blocks.add(FFDBlocks.SHROOMLIGHT);
        }
        for (FFDCustomRawOres.Entry entry : FFDCustomRawOres.entries()) {
            if (!entry.isEnabled()) continue;
            blocks.add(entry.block());
        }
        blocks.add((Block)FFDBlocks.BARREL);
        blocks.add((Block)FFDBlocks.CAMPFIRE);
        Collections.addAll(blocks, new Block[]{FFDBlocks.SOUL_SOIL, FFDBlocks.SOUL_FIRE, FFDBlocks.SOUL_TORCH, FFDBlocks.SOUL_LANTERN, FFDBlocks.SOUL_CAMPFIRE});
        blocks.add((Block)FFDBlocks.SMOKER);
        blocks.add((Block)FFDBlocks.BLAST_FURNACE);
        blocks.add((Block)FFDBlocks.COMPOSTER);
        blocks.add((Block)FFDBlocks.STONECUTTER);
        blocks.add((Block)FFDBlocks.GRINDSTONE);
        blocks.add((Block)FFDBlocks.CARTOGRAPHY_TABLE);
        blocks.add(FFDBlocks.LOOM);
        blocks.add((Block)FFDBlocks.LECTERN);
        blocks.add(FFDBlocks.FLETCHING_TABLE);
        blocks.add(FFDBlocks.SMITHING_TABLE);
        blocks.add((Block)FFDBlocks.BELL);
        blocks.add(FFDBlocks.JIGSAW);
        blocks.addAll(FFDStoneDecor.blocks());
        if (FFDItems.isBlackstoneEnabled()) {
            Collections.addAll(blocks, new Block[]{FFDBlocks.BLACKSTONE, FFDBlocks.POLISHED_BLACKSTONE, FFDBlocks.POLISHED_BLACKSTONE_BRICKS, FFDBlocks.CRACKED_POLISHED_BLACKSTONE_BRICKS, FFDBlocks.CHISELED_POLISHED_BLACKSTONE, FFDBlocks.GILDED_BLACKSTONE, FFDBlocks.BLACKSTONE_STAIRS, FFDBlocks.POLISHED_BLACKSTONE_STAIRS, FFDBlocks.POLISHED_BLACKSTONE_BRICK_STAIRS, FFDBlocks.BLACKSTONE_WALL, FFDBlocks.POLISHED_BLACKSTONE_WALL, FFDBlocks.POLISHED_BLACKSTONE_BRICK_WALL, FFDBlocks.POLISHED_BLACKSTONE_BUTTON, FFDBlocks.POLISHED_BLACKSTONE_PRESSURE_PLATE, FFDBlocks.BLACKSTONE_SLAB, FFDBlocks.POLISHED_BLACKSTONE_SLAB, FFDBlocks.POLISHED_BLACKSTONE_BRICK_SLAB, FFDBlocks.BLACKSTONE_DOUBLE_SLAB, FFDBlocks.POLISHED_BLACKSTONE_DOUBLE_SLAB, FFDBlocks.POLISHED_BLACKSTONE_BRICK_DOUBLE_SLAB});
        }
        if (FFDItems.isQuartzBricksEnabled()) {
            blocks.add(FFDBlocks.QUARTZ_BRICKS);
        }
        Collections.addAll(blocks, new Block[]{FFDBlocks.MUD, FFDBlocks.PACKED_MUD, FFDBlocks.MUD_BRICKS, FFDBlocks.MUD_BRICK_STAIRS, FFDBlocks.MUD_BRICK_SLAB, FFDBlocks.MUD_BRICK_DOUBLE_SLAB, FFDBlocks.MUD_BRICK_WALL});
        Collections.addAll(blocks, new Block[]{FFDBlocks.FROGSPAWN, FFDBlocks.OCHRE_FROGLIGHT, FFDBlocks.VERDANT_FROGLIGHT, FFDBlocks.PEARLESCENT_FROGLIGHT});
        Collections.addAll(blocks, new Block[]{FFDBlocks.SCULK, FFDBlocks.SCULK_SENSOR, FFDBlocks.SCULK_SHRIEKER, FFDBlocks.CALIBRATED_SCULK_SENSOR, FFDBlocks.REINFORCED_DEEPSLATE, FFDBlocks.CHISELED_SOULSHALE, FFDBlocks.SCULK_CATALYST});
        Collections.addAll(blocks, FFDBlocks.SCULK_VEINS);
        Collections.addAll(blocks, FFDBlocks.SUSPICIOUS_SAND, FFDBlocks.SUSPICIOUS_GRAVEL);
        Collections.addAll(blocks, new Block[]{FFDBlocks.SNIFFER_EGG, FFDBlocks.TORCHFLOWER, FFDBlocks.POTTED_TORCHFLOWER, FFDBlocks.TORCHFLOWER_CROP, FFDBlocks.PITCHER_PLANT, FFDBlocks.PITCHER_CROP, FFDBlocks.DECORATED_POT});
        Collections.addAll(blocks, new BlockContainer[]{FFDBlocks.CHISELED_BOOKSHELF, FFDBlocks.PIGLIN_HEAD});
        Collections.addAll(blocks, FFDBlocks.HANGING_SIGNS);
        Collections.addAll(blocks, FFDBlocks.WALL_HANGING_SIGNS);
        Collections.addAll(blocks, new Block[]{FFDBlocks.CHERRY_LOG, FFDBlocks.CHERRY_WOOD, FFDBlocks.STRIPPED_CHERRY_LOG, FFDBlocks.STRIPPED_CHERRY_WOOD, FFDBlocks.CHERRY_PLANKS, FFDBlocks.CHERRY_SAPLING, FFDBlocks.CHERRY_LEAVES, FFDBlocks.PINK_PETALS, FFDBlocks.POTTED_CHERRY_SAPLING, FFDBlocks.CHERRY_STAIRS, FFDBlocks.CHERRY_SLAB, FFDBlocks.CHERRY_DOUBLE_SLAB, FFDBlocks.CHERRY_FENCE, FFDBlocks.CHERRY_FENCE_GATE, FFDBlocks.CHERRY_DOOR, FFDBlocks.CHERRY_TRAPDOOR, FFDBlocks.CHERRY_TRAPDOOR_WATERLOGGED, FFDBlocks.CHERRY_BUTTON, FFDBlocks.CHERRY_PRESSURE_PLATE, FFDBlocks.CHERRY_SIGN, FFDBlocks.CHERRY_WALL_SIGN});
        Collections.addAll(blocks, new Block[]{FFDBlocks.MANGROVE_LOG, FFDBlocks.MANGROVE_WOOD, FFDBlocks.STRIPPED_MANGROVE_LOG, FFDBlocks.STRIPPED_MANGROVE_WOOD, FFDBlocks.MANGROVE_PLANKS, FFDBlocks.MANGROVE_PROPAGULE, FFDBlocks.MANGROVE_LEAVES, FFDBlocks.MANGROVE_ROOTS, FFDBlocks.MUDDY_MANGROVE_ROOTS, FFDBlocks.POTTED_MANGROVE_PROPAGULE, FFDBlocks.MANGROVE_STAIRS, FFDBlocks.MANGROVE_SLAB, FFDBlocks.MANGROVE_DOUBLE_SLAB, FFDBlocks.MANGROVE_FENCE, FFDBlocks.MANGROVE_FENCE_GATE, FFDBlocks.MANGROVE_DOOR, FFDBlocks.MANGROVE_TRAPDOOR, FFDBlocks.MANGROVE_TRAPDOOR_WATERLOGGED, FFDBlocks.MANGROVE_BUTTON, FFDBlocks.MANGROVE_PRESSURE_PLATE, FFDBlocks.MANGROVE_SIGN, FFDBlocks.MANGROVE_WALL_SIGN});
        Collections.addAll(blocks, new Block[]{FFDBlocks.BAMBOO_BLOCK, FFDBlocks.STRIPPED_BAMBOO_BLOCK, FFDBlocks.BAMBOO_PLANKS, FFDBlocks.BAMBOO_MOSAIC, FFDBlocks.BAMBOO_STAIRS, FFDBlocks.BAMBOO_MOSAIC_STAIRS, FFDBlocks.BAMBOO_SLAB, FFDBlocks.BAMBOO_DOUBLE_SLAB, FFDBlocks.BAMBOO_MOSAIC_SLAB, FFDBlocks.BAMBOO_MOSAIC_DOUBLE_SLAB, FFDBlocks.BAMBOO_FENCE, FFDBlocks.BAMBOO_FENCE_GATE, FFDBlocks.BAMBOO_DOOR, FFDBlocks.BAMBOO_TRAPDOOR, FFDBlocks.BAMBOO_TRAPDOOR_WATERLOGGED, FFDBlocks.BAMBOO_BUTTON, FFDBlocks.BAMBOO_PRESSURE_PLATE, FFDBlocks.BAMBOO_SIGN, FFDBlocks.BAMBOO_WALL_SIGN});
        if (FFDItems.isCryingObsidianEnabled()) {
            blocks.add(FFDBlocks.CRYING_OBSIDIAN);
        }
        Collections.addAll(blocks, FFDBlocks.CHISELED_NETHER_BRICKS, FFDBlocks.CRACKED_NETHER_BRICKS);
        Collections.addAll(blocks, new Block[]{FFDBlocks.TARGET, FFDBlocks.LODESTONE, FFDBlocks.RESPAWN_ANCHOR});
        Collections.addAll(blocks, new Block[]{FFDBlocks.BASALT, FFDBlocks.POLISHED_BASALT, FFDBlocks.NETHER_GOLD_ORE});
        blocks.removeIf(block -> !FFDItems.shouldRegisterBlock(block));
        event.getRegistry().registerAll((IForgeRegistryEntry[])blocks.toArray(new Block[0]));
        WaterloggedBlockApi.prepareUniversalStateCarriers((IForgeRegistry<Block>)event.getRegistry());
        CopperWeathering.rebuildEffectiveMappings();
        FFDRegistryEvents.registerFlammability();
    }

    @SubscribeEvent
    public static void remapRawOreBlocks(RegistryEvent.MissingMappings<Block> event) {
        for (RegistryEvent.MissingMappings.Mapping mapping : event.getAllMappings()) {
            if (FFDRegistryEvents.isLegacyNetherWartBlock(mapping.key)) {
                mapping.remap((IForgeRegistryEntry)Blocks.field_189878_dg);
                continue;
            }
            Block legacyDeepslate = FFDDeepslateOreCompat.legacyBlock(mapping.key);
            if (legacyDeepslate == null) continue;
            mapping.remap((IForgeRegistryEntry)legacyDeepslate);
        }
        if (Loader.isModLoaded((String)"suikerawore")) {
            return;
        }
        for (RegistryEvent.MissingMappings.Mapping mapping : event.getAllMappings()) {
            int index = FFDRegistryEvents.rawOreMigrationIndex(mapping.key, "raw_block_");
            if (index < 0 || !FFDItems.isBlockRegistered(FFDBlocks.RAW_ORE_BLOCKS[index])) continue;
            mapping.remap((IForgeRegistryEntry)FFDBlocks.RAW_ORE_BLOCKS[index]);
        }
    }

    @SubscribeEvent
    public static void remapRawOreItems(RegistryEvent.MissingMappings<Item> event) {
        for (RegistryEvent.MissingMappings.Mapping mapping : event.getAllMappings()) {
            Block legacyOak = FFDRegistryEvents.legacyOakBlock(mapping.key);
            if (legacyOak != null) {
                mapping.remap((IForgeRegistryEntry)Item.func_150898_a((Block)legacyOak));
                continue;
            }
            if (FFDRegistryEvents.isLegacyNetherWartBlock(mapping.key)) {
                mapping.remap((IForgeRegistryEntry)Item.func_150898_a((Block)Blocks.field_189878_dg));
                continue;
            }
            Item legacyDeepslate = FFDDeepslateOreCompat.legacyItem(mapping.key);
            if (legacyDeepslate == null) continue;
            mapping.remap((IForgeRegistryEntry)legacyDeepslate);
        }
        if (Loader.isModLoaded((String)"suikerawore")) {
            return;
        }
        for (RegistryEvent.MissingMappings.Mapping mapping : event.getAllMappings()) {
            int rawIndex = FFDRegistryEvents.rawOreMigrationIndex(mapping.key, "raw_");
            if (rawIndex >= 0 && FFDItems.isItemRegistered(FFDItems.RAW_ORE_ITEMS[rawIndex])) {
                mapping.remap((IForgeRegistryEntry)FFDItems.RAW_ORE_ITEMS[rawIndex]);
                continue;
            }
            int blockIndex = FFDRegistryEvents.rawOreMigrationIndex(mapping.key, "raw_block_");
            if (blockIndex < 0 || !FFDItems.isItemRegistered(FFDItems.RAW_ORE_BLOCK_ITEMS[blockIndex])) continue;
            mapping.remap((IForgeRegistryEntry)FFDItems.RAW_ORE_BLOCK_ITEMS[blockIndex]);
        }
    }

    private static Block legacyOakBlock(ResourceLocation key) {
        if (!"farmers_future_delight".equals(key.func_110624_b())) {
            return null;
        }
        switch (key.func_110623_a()) {
            case "oak_button": {
                return Blocks.field_150471_bO;
            }
            case "oak_pressure_plate": {
                return Blocks.field_150452_aw;
            }
            case "oak_trapdoor": {
                return Blocks.field_150415_aT;
            }
        }
        return null;
    }

    private static int rawOreMigrationIndex(ResourceLocation key, String prefix) {
        if (key == null || !"suikerawore".equals(key.func_110624_b()) || !key.func_110623_a().startsWith(prefix)) {
            return -1;
        }
        String name = key.func_110623_a().substring(prefix.length());
        for (int i = 0; i < FFDRawOres.NAMES.length; ++i) {
            if (!FFDRawOres.NAMES[i].equals(name)) continue;
            return i;
        }
        return -1;
    }

    private static boolean isLegacyNetherWartBlock(ResourceLocation key) {
        return key != null && "farmers_future_delight".equals(key.func_110624_b()) && "nether_wart_block".equals(key.func_110623_a());
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void registerEntities(RegistryEvent.Register<EntityEntry> event) {
        ArrayList<EntityEntry> entities = new ArrayList<EntityEntry>();
        if (FFDEntities.isLocalGlowSquidEnabled()) {
            entities.add(FFDRegistryEvents.entity(FFDEntities.GLOW_SQUID_ID, EntityGlowSquid.class, "glow_squid", 0, 64, 1, 613233, 8778239));
            EntitySpawnPlacementRegistry.setPlacementType(EntityGlowSquid.class, (EntityLiving.SpawnPlacementType)EntityLiving.SpawnPlacementType.IN_WATER);
        }
        if (FFDEntities.isLocalTurtleEnabled()) {
            entities.add(FFDRegistryEvents.entity(FFDEntities.TURTLE_ID, EntityTurtle.class, "turtle", 1, 80, 3, 3894357, 10938541));
            EntitySpawnPlacementRegistry.setPlacementType(EntityTurtle.class, (EntityLiving.SpawnPlacementType)EntityLiving.SpawnPlacementType.ON_GROUND);
        }
        if (FFDEntities.isLocalAxolotlEnabled()) {
            entities.add(FFDRegistryEvents.entity(FFDEntities.AXOLOTL_ID, EntityAxolotl.class, "axolotl", 5, 80, 3, 16499171, 10890612));
            EntitySpawnPlacementRegistry.setPlacementType(EntityAxolotl.class, (EntityLiving.SpawnPlacementType)EntityLiving.SpawnPlacementType.IN_WATER);
        }
        if (FFDEntities.isLocalGoatEnabled()) {
            entities.add(FFDRegistryEvents.entity(FFDEntities.GOAT_ID, EntityGoat.class, "goat", 6, 80, 3, 0xAFAFAD, 8875095));
            EntitySpawnPlacementRegistry.setPlacementType(EntityGoat.class, (EntityLiving.SpawnPlacementType)EntityLiving.SpawnPlacementType.ON_GROUND);
        }
        if (FFDEntities.isLocalBeeEnabled()) {
            entities.add(FFDRegistryEvents.entity(FFDEntities.BEE_ID, EntityBee.class, "bee", 2, 64, 3, 15062432, 10772018));
        }
        if (FFDEntities.isLocalPhantomEnabled()) {
            entities.add(FFDRegistryEvents.entity(FFDEntities.PHANTOM_ID, EntityPhantom.class, "phantom", 3, 80, 1, 4411786, 0x88FF00));
        }
        if (FFDEntities.isLocalAllayEnabled()) {
            entities.add(FFDRegistryEvents.entity(FFDEntities.ALLAY_ID, EntityAllay.class, "allay", 35, 64, 3, 11138035, 7361700));
        }
        if (FFDEntities.isLocalGlowItemFrameEnabled()) {
            entities.add(FFDRegistryEvents.entity(FFDEntities.GLOW_ITEM_FRAME_ID, EntityGlowItemFrame.class, "glow_item_frame", 4, 64, 1));
        }
        if (FFDEntities.isLocalCodEnabled()) {
            entities.add(FFDRegistryEvents.entity(FFDEntities.COD_ID, EntityCod.class, "cod", 7, 64, 3, 12691306, 15062507));
            EntitySpawnPlacementRegistry.setPlacementType(EntityCod.class, (EntityLiving.SpawnPlacementType)EntityLiving.SpawnPlacementType.IN_WATER);
        }
        if (FFDEntities.isLocalSalmonEnabled()) {
            entities.add(FFDRegistryEvents.entity(FFDEntities.SALMON_ID, EntitySalmon.class, "salmon", 8, 64, 3, 10497584, 922133));
            EntitySpawnPlacementRegistry.setPlacementType(EntitySalmon.class, (EntityLiving.SpawnPlacementType)EntityLiving.SpawnPlacementType.IN_WATER);
        }
        if (FFDEntities.isLocalPufferfishEnabled()) {
            entities.add(FFDRegistryEvents.entity(FFDEntities.PUFFERFISH_ID, EntityPufferfish.class, "pufferfish", 9, 64, 3, 16163418, 3656146));
            EntitySpawnPlacementRegistry.setPlacementType(EntityPufferfish.class, (EntityLiving.SpawnPlacementType)EntityLiving.SpawnPlacementType.IN_WATER);
        }
        if (FFDEntities.isLocalTropicalFishEnabled()) {
            entities.add(FFDRegistryEvents.entity(FFDEntities.TROPICAL_FISH_ID, EntityTropicalFish.class, "tropical_fish", 10, 64, 3, 15690005, 0xFFF9EF));
            EntitySpawnPlacementRegistry.setPlacementType(EntityTropicalFish.class, (EntityLiving.SpawnPlacementType)EntityLiving.SpawnPlacementType.IN_WATER);
        }
        if (FFDEntities.isLocalDolphinEnabled()) {
            entities.add(FFDRegistryEvents.entity(FFDEntities.DOLPHIN_ID, EntityDolphin.class, "dolphin", 11, 80, 3, 2243405, 0xF9F9F9));
            EntitySpawnPlacementRegistry.setPlacementType(EntityDolphin.class, (EntityLiving.SpawnPlacementType)EntityLiving.SpawnPlacementType.IN_WATER);
        }
        if (FFDEntities.isLocalDrownedEnabled()) {
            entities.add(FFDRegistryEvents.entity(FFDEntities.DROWNED_ID, EntityDrowned.class, "drowned", 12, 80, 3, 9433559, 7969893));
            EntitySpawnPlacementRegistry.setPlacementType(EntityDrowned.class, (EntityLiving.SpawnPlacementType)EntityLiving.SpawnPlacementType.IN_WATER);
        }
        if (FFDEntities.isLocalCatEnabled()) {
            entities.add(FFDRegistryEvents.entity(FFDEntities.CAT_ID, EntityCat.class, "cat", 14, 80, 3, 3881012, 14075560));
            EntitySpawnPlacementRegistry.setPlacementType(EntityCat.class, (EntityLiving.SpawnPlacementType)EntityLiving.SpawnPlacementType.ON_GROUND);
        }
        if (FFDEntities.isLocalFoxEnabled()) {
            entities.add(FFDRegistryEvents.entity(FFDEntities.FOX_ID, EntityFox.class, "fox", 15, 80, 3, 13133618, 15197405));
            EntitySpawnPlacementRegistry.setPlacementType(EntityFox.class, (EntityLiving.SpawnPlacementType)EntityLiving.SpawnPlacementType.ON_GROUND);
        }
        if (FFDEntities.isLocalPandaEnabled()) {
            entities.add(FFDRegistryEvents.entity(FFDEntities.PANDA_ID, EntityPanda.class, "panda", 16, 80, 3, 0xD9D9D9, 3156779));
            EntitySpawnPlacementRegistry.setPlacementType(EntityPanda.class, (EntityLiving.SpawnPlacementType)EntityLiving.SpawnPlacementType.ON_GROUND);
        }
        if (FFDEntities.isLocalPillagerEnabled()) {
            entities.add(FFDRegistryEvents.entity(FFDEntities.PILLAGER_ID, EntityPillager.class, "pillager", 18, 80, 3, 5451310, 7176066));
            EntitySpawnPlacementRegistry.setPlacementType(EntityPillager.class, (EntityLiving.SpawnPlacementType)EntityLiving.SpawnPlacementType.ON_GROUND);
        }
        if (FFDEntities.isLocalRavagerEnabled()) {
            entities.add(FFDRegistryEvents.entity(FFDEntities.RAVAGER_ID, EntityRavager.class, "ravager", 19, 80, 3, 7695195, 4602670));
            EntitySpawnPlacementRegistry.setPlacementType(EntityRavager.class, (EntityLiving.SpawnPlacementType)EntityLiving.SpawnPlacementType.ON_GROUND);
        }
        if (FFDEntities.isLocalWanderingTraderEnabled()) {
            entities.add(FFDRegistryEvents.entity(FFDEntities.WANDERING_TRADER_ID, EntityWanderingTrader.class, "wandering_trader", 20, 80, 3, 4547222, 11242832));
            EntitySpawnPlacementRegistry.setPlacementType(EntityWanderingTrader.class, (EntityLiving.SpawnPlacementType)EntityLiving.SpawnPlacementType.ON_GROUND);
        }
        if (FFDEntities.isLocalTraderLlamaEnabled()) {
            entities.add(FFDRegistryEvents.entity(FFDEntities.TRADER_LLAMA_ID, EntityTraderLlama.class, "trader_llama", 21, 80, 3, 15377456, 4547222));
            EntitySpawnPlacementRegistry.setPlacementType(EntityTraderLlama.class, (EntityLiving.SpawnPlacementType)EntityLiving.SpawnPlacementType.ON_GROUND);
        }
        if (FFDEntities.isLocalPiglinEnabled()) {
            entities.add(FFDRegistryEvents.entity(FFDEntities.PIGLIN_ID, EntityPiglin.class, "piglin", 25, 80, 3, 10051392, 16380836));
            EntitySpawnPlacementRegistry.setPlacementType(EntityPiglin.class, (EntityLiving.SpawnPlacementType)EntityLiving.SpawnPlacementType.ON_GROUND);
        }
        if (FFDEntities.isLocalPiglinBruteEnabled()) {
            entities.add(FFDRegistryEvents.entity(FFDEntities.PIGLIN_BRUTE_ID, EntityPiglinBrute.class, "piglin_brute", 26, 80, 3, 5843472, 16380836));
        }
        if (FFDEntities.isLocalStriderEnabled()) {
            entities.add(FFDRegistryEvents.entity(FFDEntities.STRIDER_ID, EntityStrider.class, "strider", 24, 100, 3, 10236982, 0x4D494D));
            EntitySpawnPlacementRegistry.setPlacementType(EntityStrider.class, (EntityLiving.SpawnPlacementType)NetherSpawns.lavaPlacement());
        }
        if (FFDEntities.isLocalHoglinEnabled()) {
            entities.add(FFDRegistryEvents.entity(FFDEntities.HOGLIN_ID, EntityHoglin.class, "hoglin", 22, 80, 3, 13004373, 6251620));
            EntitySpawnPlacementRegistry.setPlacementType(EntityHoglin.class, (EntityLiving.SpawnPlacementType)EntityLiving.SpawnPlacementType.ON_GROUND);
        }
        if (FFDEntities.isLocalZoglinEnabled()) {
            entities.add(FFDRegistryEvents.entity(FFDEntities.ZOGLIN_ID, EntityZoglin.class, "zoglin", 23, 80, 3, 13004373, 0xE6E6E6));
            EntitySpawnPlacementRegistry.setPlacementType(EntityZoglin.class, (EntityLiving.SpawnPlacementType)EntityLiving.SpawnPlacementType.ON_GROUND);
        }
        if (FFDEntities.isLocalTridentProjectileEnabled()) {
            entities.add(FFDRegistryEvents.entity(FFDEntities.TRIDENT_ID, EntityTrident.class, "trident", 13, 64, 10));
        }
        if (FFDItems.isLocalCrossbowEnabled()) {
            entities.add(EntityEntryBuilder.create().entity(EntityCrossbowArrow.class).id(FFDEntities.CROSSBOW_ARROW_ID, 17).name("farmers_future_delight.crossbow_arrow").tracker(64, 20, false).build());
        }
        entities.add(FFDRegistryEvents.entity(new ResourceLocation("farmers_future_delight", "boat"), EntityFutureBoat.class, "boat", 28, 80, 3));
        entities.add(FFDRegistryEvents.entity(new ResourceLocation("farmers_future_delight", "chest_boat"), EntityChestBoat.class, "chest_boat", 29, 80, 3));
        entities.add(FFDRegistryEvents.entity(FFDEntities.FROG_ID, EntityFrog.class, "frog", 30, 80, 3, 13661252, 0xFFC77C));
        entities.add(FFDRegistryEvents.entity(FFDEntities.TADPOLE_ID, EntityTadpole.class, "tadpole", 31, 80, 3, 7164733, 1444352));
        entities.add(FFDRegistryEvents.entity(FFDEntities.WARDEN_ID, EntityWarden.class, "warden", 32, 80, 3, 1001033, 3790560));
        entities.add(FFDRegistryEvents.entity(FFDEntities.SNIFFER_ID, EntitySniffer.class, "sniffer", 33, 80, 3, 8855049, 2466968));
        entities.add(FFDRegistryEvents.entity(FFDEntities.CAMEL_ID, EntityCamel.class, "camel", 34, 80, 3, 16565097, 13341495));
        event.getRegistry().registerAll((IForgeRegistryEntry[])entities.toArray(new EntityEntry[0]));
    }

    private static <E extends Entity> EntityEntry entity(ResourceLocation id, Class<? extends E> type, String name, int networkId, int trackingRange, int updateFrequency) {
        return EntityEntryBuilder.create().entity(type).id(id, networkId).name("farmers_future_delight." + name).tracker(trackingRange, updateFrequency, true).build();
    }

    private static <E extends Entity> EntityEntry entity(ResourceLocation id, Class<? extends E> type, String name, int networkId, int trackingRange, int updateFrequency, int primaryEgg, int secondaryEgg) {
        return EntityEntryBuilder.create().entity(type).id(id, networkId).name("farmers_future_delight." + name).tracker(trackingRange, updateFrequency, true).egg(primaryEgg, secondaryEgg).build();
    }

    private static void addDeepslateBlocks(List<Block> blocks) {
        blocks.add((Block)FFDBlocks.DEEPSLATE);
        blocks.add(FFDBlocks.COBBLED_DEEPSLATE);
        blocks.add(FFDBlocks.POLISHED_DEEPSLATE);
        blocks.add(FFDBlocks.DEEPSLATE_BRICKS);
        blocks.add(FFDBlocks.CRACKED_DEEPSLATE_BRICKS);
        blocks.add(FFDBlocks.DEEPSLATE_TILES);
        blocks.add(FFDBlocks.CRACKED_DEEPSLATE_TILES);
        blocks.add(FFDBlocks.CHISELED_DEEPSLATE);
        blocks.add(FFDBlocks.TUFF);
        blocks.add((Block)FFDBlocks.INFESTED_DEEPSLATE);
        blocks.add((Block)FFDBlocks.COBBLED_DEEPSLATE_STAIRS);
        blocks.add((Block)FFDBlocks.POLISHED_DEEPSLATE_STAIRS);
        blocks.add((Block)FFDBlocks.DEEPSLATE_BRICK_STAIRS);
        blocks.add((Block)FFDBlocks.DEEPSLATE_TILE_STAIRS);
        blocks.add((Block)FFDBlocks.COBBLED_DEEPSLATE_SLAB);
        blocks.add((Block)FFDBlocks.COBBLED_DEEPSLATE_DOUBLE_SLAB);
        blocks.add((Block)FFDBlocks.POLISHED_DEEPSLATE_SLAB);
        blocks.add((Block)FFDBlocks.POLISHED_DEEPSLATE_DOUBLE_SLAB);
        blocks.add((Block)FFDBlocks.DEEPSLATE_BRICK_SLAB);
        blocks.add((Block)FFDBlocks.DEEPSLATE_BRICK_DOUBLE_SLAB);
        blocks.add((Block)FFDBlocks.DEEPSLATE_TILE_SLAB);
        blocks.add((Block)FFDBlocks.DEEPSLATE_TILE_DOUBLE_SLAB);
        blocks.add((Block)FFDBlocks.COBBLED_DEEPSLATE_WALL);
        blocks.add((Block)FFDBlocks.POLISHED_DEEPSLATE_WALL);
        blocks.add((Block)FFDBlocks.DEEPSLATE_BRICK_WALL);
        blocks.add((Block)FFDBlocks.DEEPSLATE_TILE_WALL);
        blocks.add(FFDBlocks.DEEPSLATE_COAL_ORE);
        blocks.add(FFDBlocks.DEEPSLATE_IRON_ORE);
        blocks.add(FFDBlocks.DEEPSLATE_GOLD_ORE);
        blocks.add(FFDBlocks.DEEPSLATE_REDSTONE_ORE);
        blocks.add(FFDBlocks.DEEPSLATE_LAPIS_ORE);
        blocks.add(FFDBlocks.DEEPSLATE_DIAMOND_ORE);
        blocks.add(FFDBlocks.DEEPSLATE_EMERALD_ORE);
    }

    private static void registerFlammability() {
        FFDRegistryEvents.setFireInfoIfRegistered((Block)FFDBlocks.CHERRY_LOG, 5, 5);
        FFDRegistryEvents.setFireInfoIfRegistered((Block)FFDBlocks.CHERRY_WOOD, 5, 5);
        FFDRegistryEvents.setFireInfoIfRegistered((Block)FFDBlocks.STRIPPED_CHERRY_LOG, 5, 5);
        FFDRegistryEvents.setFireInfoIfRegistered((Block)FFDBlocks.STRIPPED_CHERRY_WOOD, 5, 5);
        FFDRegistryEvents.setFireInfoIfRegistered(FFDBlocks.CHERRY_PLANKS, 5, 20);
        FFDRegistryEvents.setFireInfoIfRegistered((Block)FFDBlocks.CHERRY_STAIRS, 5, 20);
        FFDRegistryEvents.setFireInfoIfRegistered((Block)FFDBlocks.CHERRY_SLAB, 5, 20);
        FFDRegistryEvents.setFireInfoIfRegistered((Block)FFDBlocks.CHERRY_DOUBLE_SLAB, 5, 20);
        FFDRegistryEvents.setFireInfoIfRegistered((Block)FFDBlocks.CHERRY_FENCE, 5, 20);
        FFDRegistryEvents.setFireInfoIfRegistered((Block)FFDBlocks.CHERRY_FENCE_GATE, 5, 20);
        FFDRegistryEvents.setFireInfoIfRegistered((Block)FFDBlocks.CHERRY_LEAVES, 30, 60);
        FFDRegistryEvents.setFireInfoIfRegistered((Block)FFDBlocks.MANGROVE_LOG, 5, 5);
        FFDRegistryEvents.setFireInfoIfRegistered((Block)FFDBlocks.MANGROVE_WOOD, 5, 5);
        FFDRegistryEvents.setFireInfoIfRegistered((Block)FFDBlocks.STRIPPED_MANGROVE_LOG, 5, 5);
        FFDRegistryEvents.setFireInfoIfRegistered((Block)FFDBlocks.STRIPPED_MANGROVE_WOOD, 5, 5);
        FFDRegistryEvents.setFireInfoIfRegistered(FFDBlocks.MANGROVE_PLANKS, 5, 20);
        FFDRegistryEvents.setFireInfoIfRegistered((Block)FFDBlocks.MANGROVE_STAIRS, 5, 20);
        FFDRegistryEvents.setFireInfoIfRegistered((Block)FFDBlocks.MANGROVE_SLAB, 5, 20);
        FFDRegistryEvents.setFireInfoIfRegistered((Block)FFDBlocks.MANGROVE_DOUBLE_SLAB, 5, 20);
        FFDRegistryEvents.setFireInfoIfRegistered((Block)FFDBlocks.MANGROVE_FENCE, 5, 20);
        FFDRegistryEvents.setFireInfoIfRegistered((Block)FFDBlocks.MANGROVE_FENCE_GATE, 5, 20);
        FFDRegistryEvents.setFireInfoIfRegistered((Block)FFDBlocks.MANGROVE_LEAVES, 30, 60);
        FFDRegistryEvents.setFireInfoIfRegistered(FFDBlocks.MANGROVE_ROOTS, 5, 20);
        FFDRegistryEvents.setFireInfoIfRegistered((Block)FFDBlocks.BAMBOO_BLOCK, 5, 5);
        FFDRegistryEvents.setFireInfoIfRegistered((Block)FFDBlocks.STRIPPED_BAMBOO_BLOCK, 5, 5);
        for (Block block : new Block[]{FFDBlocks.BAMBOO_PLANKS, FFDBlocks.BAMBOO_MOSAIC, FFDBlocks.BAMBOO_STAIRS, FFDBlocks.BAMBOO_MOSAIC_STAIRS, FFDBlocks.BAMBOO_SLAB, FFDBlocks.BAMBOO_DOUBLE_SLAB, FFDBlocks.BAMBOO_MOSAIC_SLAB, FFDBlocks.BAMBOO_MOSAIC_DOUBLE_SLAB, FFDBlocks.BAMBOO_FENCE, FFDBlocks.BAMBOO_FENCE_GATE}) {
            FFDRegistryEvents.setFireInfoIfRegistered(block, 5, 20);
        }
        FFDRegistryEvents.setFireInfoIfRegistered((Block)FFDBlocks.SWEET_BERRY_BUSH, 60, 100);
        FFDRegistryEvents.setFireInfoIfRegistered(FFDBlocks.CAVE_VINES, 15, 60);
        FFDRegistryEvents.setFireInfoIfRegistered(FFDBlocks.CAVE_VINES_PLANT, 15, 60);
        FFDRegistryEvents.setFireInfoIfRegistered((Block)FFDBlocks.AZALEA, 30, 60);
        FFDRegistryEvents.setFireInfoIfRegistered((Block)FFDBlocks.FLOWERING_AZALEA, 30, 60);
        FFDRegistryEvents.setFireInfoIfRegistered((Block)FFDBlocks.AZALEA_LEAVES, 30, 60);
        FFDRegistryEvents.setFireInfoIfRegistered((Block)FFDBlocks.FLOWERING_AZALEA_LEAVES, 30, 60);
        FFDRegistryEvents.setFireInfoIfRegistered(FFDBlocks.SMALL_DRIPLEAF, 60, 100);
        FFDRegistryEvents.setFireInfoIfRegistered(FFDBlocks.BIG_DRIPLEAF_STEM, 60, 100);
        FFDRegistryEvents.setFireInfoIfRegistered(FFDBlocks.BIG_DRIPLEAF, 60, 100);
        FFDRegistryEvents.setFireInfoIfRegistered(FFDBlocks.HANGING_ROOTS, 30, 60);
        FFDRegistryEvents.setFireInfoIfRegistered(FFDBlocks.SPORE_BLOSSOM, 60, 100);
        FFDRegistryEvents.setFireInfoIfRegistered(FFDBlocks.BEE_NEST, 30, 20);
        FFDRegistryEvents.setFireInfoIfRegistered(FFDBlocks.BEEHIVE, 5, 20);
        for (BlockStrippedLog blockStrippedLog : FFDBlocks.WOODS) {
            FFDRegistryEvents.setFireInfoIfRegistered((Block)blockStrippedLog, 5, 5);
        }
        for (BlockStrippedLog blockStrippedLog : FFDBlocks.STRIPPED_LOGS) {
            FFDRegistryEvents.setFireInfoIfRegistered((Block)blockStrippedLog, 5, 5);
        }
        for (BlockStrippedLog blockStrippedLog : FFDBlocks.STRIPPED_WOODS) {
            FFDRegistryEvents.setFireInfoIfRegistered((Block)blockStrippedLog, 5, 5);
        }
        for (BlockOverworldTrapDoor blockOverworldTrapDoor : FFDBlocks.OVERWORLD_TRAPDOORS) {
            FFDRegistryEvents.setFireInfoIfRegistered((Block)blockOverworldTrapDoor, 5, 20);
        }
        for (BlockOverworldButton blockOverworldButton : FFDBlocks.OVERWORLD_BUTTONS) {
            FFDRegistryEvents.setFireInfoIfRegistered((Block)blockOverworldButton, 5, 20);
        }
        for (BlockOverworldPressurePlate blockOverworldPressurePlate : FFDBlocks.OVERWORLD_PRESSURE_PLATES) {
            FFDRegistryEvents.setFireInfoIfRegistered((Block)blockOverworldPressurePlate, 5, 20);
        }
    }

    private static void setFireInfoIfRegistered(Block block, int encouragement, int flammability) {
        if (FFDItems.isBlockRegistered(block)) {
            Blocks.field_150480_ab.func_180686_a(block, encouragement, flammability);
        }
    }

    @SubscribeEvent
    public static void registerBiomes(RegistryEvent.Register<Biome> event) {
        event.getRegistry().register((IForgeRegistryEntry)FFDBiomes.BAMBOO_JUNGLE);
        event.getRegistry().register((IForgeRegistryEntry)FFDBiomes.CHERRY_GROVE);
        event.getRegistry().register((IForgeRegistryEntry)FFDBiomes.MANGROVE_SWAMP);
        BiomeDictionary.addTypes((Biome)FFDBiomes.MANGROVE_SWAMP, (BiomeDictionary.Type[])new BiomeDictionary.Type[]{BiomeDictionary.Type.SWAMP, BiomeDictionary.Type.HOT, BiomeDictionary.Type.WET});
        event.getRegistry().registerAll((IForgeRegistryEntry[])FFDBiomes.MOUNTAIN_BIOMES);
        event.getRegistry().registerAll((IForgeRegistryEntry[])FFDBiomes.OCEAN_BIOMES);
        BiomeDictionary.addTypes((Biome)FFDBiomes.BAMBOO_JUNGLE, (BiomeDictionary.Type[])new BiomeDictionary.Type[]{BiomeDictionary.Type.JUNGLE, BiomeDictionary.Type.FOREST, BiomeDictionary.Type.HOT, BiomeDictionary.Type.WET});
        BiomeDictionary.addTypes((Biome)FFDBiomes.CHERRY_GROVE, (BiomeDictionary.Type[])new BiomeDictionary.Type[]{BiomeDictionary.Type.FOREST, BiomeDictionary.Type.HILLS, BiomeDictionary.Type.LUSH});
        BiomeDictionary.addTypes((Biome)FFDBiomes.MEADOW, (BiomeDictionary.Type[])new BiomeDictionary.Type[]{BiomeDictionary.Type.MOUNTAIN, BiomeDictionary.Type.PLAINS, BiomeDictionary.Type.LUSH});
        BiomeDictionary.addTypes((Biome)FFDBiomes.GROVE, (BiomeDictionary.Type[])new BiomeDictionary.Type[]{BiomeDictionary.Type.MOUNTAIN, BiomeDictionary.Type.FOREST, BiomeDictionary.Type.CONIFEROUS, BiomeDictionary.Type.COLD, BiomeDictionary.Type.SNOWY});
        BiomeDictionary.addTypes((Biome)FFDBiomes.SNOWY_SLOPES, (BiomeDictionary.Type[])new BiomeDictionary.Type[]{BiomeDictionary.Type.MOUNTAIN, BiomeDictionary.Type.COLD, BiomeDictionary.Type.SNOWY, BiomeDictionary.Type.SPARSE});
        BiomeDictionary.addTypes((Biome)FFDBiomes.JAGGED_PEAKS, (BiomeDictionary.Type[])new BiomeDictionary.Type[]{BiomeDictionary.Type.MOUNTAIN, BiomeDictionary.Type.COLD, BiomeDictionary.Type.SNOWY, BiomeDictionary.Type.SPARSE});
        BiomeDictionary.addTypes((Biome)FFDBiomes.FROZEN_PEAKS, (BiomeDictionary.Type[])new BiomeDictionary.Type[]{BiomeDictionary.Type.MOUNTAIN, BiomeDictionary.Type.COLD, BiomeDictionary.Type.SNOWY, BiomeDictionary.Type.SPARSE});
        BiomeDictionary.addTypes((Biome)FFDBiomes.STONY_PEAKS, (BiomeDictionary.Type[])new BiomeDictionary.Type[]{BiomeDictionary.Type.MOUNTAIN, BiomeDictionary.Type.HOT, BiomeDictionary.Type.DRY, BiomeDictionary.Type.SPARSE});
        BiomeDictionary.addTypes((Biome)FFDBiomes.WARM_OCEAN, (BiomeDictionary.Type[])new BiomeDictionary.Type[]{BiomeDictionary.Type.OCEAN, BiomeDictionary.Type.HOT, BiomeDictionary.Type.WET});
        BiomeDictionary.addTypes((Biome)FFDBiomes.LUKEWARM_OCEAN, (BiomeDictionary.Type[])new BiomeDictionary.Type[]{BiomeDictionary.Type.OCEAN, BiomeDictionary.Type.WET});
        BiomeDictionary.addTypes((Biome)FFDBiomes.COLD_OCEAN, (BiomeDictionary.Type[])new BiomeDictionary.Type[]{BiomeDictionary.Type.OCEAN, BiomeDictionary.Type.COLD, BiomeDictionary.Type.WET});
        BiomeDictionary.addTypes((Biome)FFDBiomes.FROZEN_OCEAN, (BiomeDictionary.Type[])new BiomeDictionary.Type[]{BiomeDictionary.Type.OCEAN, BiomeDictionary.Type.COLD, BiomeDictionary.Type.SNOWY, BiomeDictionary.Type.WET});
        BiomeDictionary.addTypes((Biome)FFDBiomes.DEEP_LUKEWARM_OCEAN, (BiomeDictionary.Type[])new BiomeDictionary.Type[]{BiomeDictionary.Type.OCEAN, BiomeDictionary.Type.WET});
        BiomeDictionary.addTypes((Biome)FFDBiomes.DEEP_COLD_OCEAN, (BiomeDictionary.Type[])new BiomeDictionary.Type[]{BiomeDictionary.Type.OCEAN, BiomeDictionary.Type.COLD, BiomeDictionary.Type.WET});
        BiomeDictionary.addTypes((Biome)FFDBiomes.DEEP_FROZEN_OCEAN, (BiomeDictionary.Type[])new BiomeDictionary.Type[]{BiomeDictionary.Type.OCEAN, BiomeDictionary.Type.COLD, BiomeDictionary.Type.SNOWY, BiomeDictionary.Type.WET});
        if (FFDItems.isCrimsonEnabled()) {
            event.getRegistry().register((IForgeRegistryEntry)FFDBiomes.CRIMSON_FOREST);
            BiomeDictionary.addTypes((Biome)FFDBiomes.CRIMSON_FOREST, (BiomeDictionary.Type[])new BiomeDictionary.Type[]{BiomeDictionary.Type.NETHER, BiomeDictionary.Type.HOT, BiomeDictionary.Type.DRY, BiomeDictionary.Type.SPOOKY});
        }
        if (FFDItems.isWarpedEnabled()) {
            event.getRegistry().register((IForgeRegistryEntry)FFDBiomes.WARPED_FOREST);
            BiomeDictionary.addTypes((Biome)FFDBiomes.WARPED_FOREST, (BiomeDictionary.Type[])new BiomeDictionary.Type[]{BiomeDictionary.Type.NETHER, BiomeDictionary.Type.HOT, BiomeDictionary.Type.DRY, BiomeDictionary.Type.SPOOKY});
        }
        event.getRegistry().registerAll((IForgeRegistryEntry[])new Biome[]{FFDBiomes.SOUL_SAND_VALLEY, FFDBiomes.BASALT_DELTAS});
        BiomeDictionary.addTypes((Biome)FFDBiomes.SOUL_SAND_VALLEY, (BiomeDictionary.Type[])new BiomeDictionary.Type[]{BiomeDictionary.Type.NETHER, BiomeDictionary.Type.HOT, BiomeDictionary.Type.DRY, BiomeDictionary.Type.SPARSE});
        BiomeDictionary.addTypes((Biome)FFDBiomes.BASALT_DELTAS, (BiomeDictionary.Type[])new BiomeDictionary.Type[]{BiomeDictionary.Type.NETHER, BiomeDictionary.Type.HOT, BiomeDictionary.Type.DRY, BiomeDictionary.Type.SPARSE});
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void registerItems(RegistryEvent.Register<Item> event) {
        FFDRawOreOreDictionaryCompat.register();
        FFDDeepslateOreCompat.registerItems();
        ArrayList<Item> items = new ArrayList<Item>();
        if (FFDItems.isFlowersEnabled()) {
            Collections.addAll(items, FFDItems.CORNFLOWER, FFDItems.LILY_OF_THE_VALLEY, FFDItems.WITHER_ROSE, FFDItems.GOLDEN_DANDELION);
        }
        Collections.addAll(items, FFDItems.WHITE_DYE, FFDItems.BLACK_DYE, FFDItems.BLUE_DYE, FFDItems.BROWN_DYE);
        items.add(FFDItems.SUSPICIOUS_STEW);
        items.add(FFDItems.BUNDLE);
        items.add(FFDItems.WARPED_FUNGUS_ON_A_STICK);
        items.add(FFDItems.LEATHER_HORSE_ARMOR);
        if (FFDItems.isBambooEnabled()) {
            items.add(FFDItems.BAMBOO);
        }
        if (FFDItems.isScaffoldingEnabled()) {
            items.add(FFDItems.SCAFFOLDING);
        }
        if (FFDItems.isSweetBerryEnabled()) {
            items.add(FFDItems.SWEET_BERRIES);
        }
        if (FFDItems.isMossEnabled()) {
            items.add(FFDItems.MOSS_BLOCK);
            items.add(FFDItems.MOSS_CARPET);
        }
        if (FFDItems.isGlowBerryEnabled()) {
            items.add(FFDItems.GLOW_BERRIES);
        }
        if (FFDItems.isAzaleaEnabled()) {
            items.add(FFDItems.AZALEA);
            items.add(FFDItems.FLOWERING_AZALEA);
            items.add(FFDItems.AZALEA_LEAVES);
            items.add(FFDItems.FLOWERING_AZALEA_LEAVES);
        }
        if (FFDItems.isDripleafEnabled()) {
            items.add(FFDItems.SMALL_DRIPLEAF);
            items.add(FFDItems.BIG_DRIPLEAF);
        }
        if (FFDItems.isRootedDirtEnabled()) {
            items.add(FFDItems.ROOTED_DIRT);
        }
        if (FFDItems.isHangingRootsEnabled()) {
            items.add(FFDItems.HANGING_ROOTS);
        }
        if (FFDItems.isSporeBlossomEnabled()) {
            items.add(FFDItems.SPORE_BLOSSOM);
        }
        if (FFDItems.isGlowLichenEnabled()) {
            items.add(FFDItems.GLOW_LICHEN);
        }
        if (FFDEntities.isGlowSquidEnabled()) {
            items.add(FFDItems.GLOW_INK_SAC);
        }
        if (FFDItems.isGlowItemFrameEnabled()) {
            items.add(FFDItems.GLOW_ITEM_FRAME);
        }
        if (FFDItems.isKelpEnabled()) {
            items.add(FFDItems.KELP);
            items.add(FFDItems.DRIED_KELP);
            items.add(FFDItems.DRIED_KELP_BLOCK);
        }
        if (FFDItems.isSeagrassEnabled()) {
            items.add(FFDItems.SEAGRASS);
        }
        if (FFDItems.isSeaPickleEnabled()) {
            items.add(FFDItems.SEA_PICKLE);
        }
        if (FFDItems.isCoralEnabled()) {
            Collections.addAll(items, FFDItems.CORAL_BLOCK_ITEMS);
            Collections.addAll(items, FFDItems.DEAD_CORAL_BLOCK_ITEMS);
            Collections.addAll(items, FFDItems.CORAL_ITEMS);
            Collections.addAll(items, FFDItems.DEAD_CORAL_ITEMS);
            Collections.addAll(items, FFDItems.CORAL_FAN_ITEMS);
            Collections.addAll(items, FFDItems.DEAD_CORAL_FAN_ITEMS);
        }
        if (FFDItems.isBlueIceEnabled()) {
            items.add(FFDItems.BLUE_ICE);
        }
        if (FFDItems.isStrippedWoodEnabled()) {
            Collections.addAll(items, FFDItems.WOOD_ITEMS);
            Collections.addAll(items, FFDItems.STRIPPED_LOG_ITEMS);
            Collections.addAll(items, FFDItems.STRIPPED_WOOD_ITEMS);
            items.addAll(Arrays.asList(FFDItems.OVERWORLD_TRAPDOOR_ITEMS).subList(1, FFDItems.OVERWORLD_TRAPDOOR_ITEMS.length));
            items.addAll(Arrays.asList(FFDItems.OVERWORLD_BUTTON_ITEMS).subList(1, FFDItems.OVERWORLD_BUTTON_ITEMS.length));
            items.addAll(Arrays.asList(FFDItems.OVERWORLD_PRESSURE_PLATE_ITEMS).subList(1, FFDItems.OVERWORLD_PRESSURE_PLATE_ITEMS.length));
            Collections.addAll(items, FFDItems.WOOD_SIGN_ITEMS);
            for (FFDCustomStrippedWoods.Entry entry : FFDCustomStrippedWoods.entries()) {
                if (!entry.isEnabled()) continue;
                if (entry.logItem() != null) {
                    items.add(entry.logItem());
                }
                if (entry.woodItem() == null) continue;
                items.add(entry.woodItem());
            }
        }
        if (FFDItems.isPumpkinEnabled()) {
            items.add(FFDItems.PUMPKIN);
        }
        if (FFDItems.isPrismarineDecorEnabled()) {
            Collections.addAll(items, FFDItems.PRISMARINE_STAIR_ITEMS);
            Collections.addAll(items, FFDItems.PRISMARINE_SLAB_ITEMS);
        }
        if (FFDItems.isConduitEnabled()) {
            items.add(FFDItems.NAUTILUS_SHELL);
            items.add(FFDItems.HEART_OF_THE_SEA);
            items.add(FFDItems.CONDUIT);
        }
        if (FFDItems.isTridentEnabled()) {
            items.add(FFDItems.TRIDENT);
        }
        if (FFDItems.isLocalCrossbowEnabled()) {
            items.add(FFDItems.CROSSBOW);
        }
        if (FFDItems.isFishEnabled()) {
            Collections.addAll(items, FFDItems.FISH_BUCKETS);
        }
        if (FFDItems.isTurtleEnabled()) {
            items.add(FFDItems.TURTLE_EGG);
            items.add(FFDItems.TURTLE_SCUTE);
            items.add(FFDItems.TURTLE_HELMET);
        }
        if (FFDItems.isAxolotlEnabled()) {
            items.add(FFDItems.AXOLOTL_BUCKET);
        }
        if (FFDItems.isGoatEnabled()) {
            items.add(FFDItems.GOAT_HORN);
        }
        if (FFDItems.isPhantomEnabled()) {
            items.add(FFDItems.PHANTOM_MEMBRANE);
        }
        if (FFDItems.isOthersideEnabled()) {
            items.add(FFDItems.MUSIC_DISC_OTHERSIDE);
        }
        if (FFDItems.isAmethystEnabled()) {
            items.add(FFDItems.AMETHYST_BLOCK);
            items.add(FFDItems.BUDDING_AMETHYST);
            items.add(FFDItems.SMALL_AMETHYST_BUD);
            items.add(FFDItems.MEDIUM_AMETHYST_BUD);
            items.add(FFDItems.LARGE_AMETHYST_BUD);
            items.add(FFDItems.AMETHYST_CLUSTER);
            items.add(FFDItems.CALCITE);
            items.add(FFDItems.SMOOTH_BASALT);
            items.add(FFDItems.TINTED_GLASS);
            items.add(FFDItems.AMETHYST_SHARD);
        }
        if (FFDItems.isNetheriteEnabled()) {
            Collections.addAll(items, FFDItems.NETHERITE_ITEMS);
        }
        if (FFDItems.isDripstoneEnabled()) {
            items.add(FFDItems.DRIPSTONE_BLOCK);
            items.add(FFDItems.POINTED_DRIPSTONE);
        }
        if (FFDItems.isIronChainEnabled()) {
            items.add(FFDItems.IRON_CHAIN);
        }
        if (FFDItems.isLanternEnabled()) {
            items.add(FFDItems.LANTERN);
        }
        if (FFDItems.isLightEnabled()) {
            items.add(FFDItems.LIGHT);
        }
        if (FFDItems.isCandleEnabled()) {
            Collections.addAll(items, FFDItems.CANDLE_ITEMS);
        }
        if (FFDItems.isPowderSnowEnabled()) {
            items.add(FFDItems.POWDER_SNOW);
            items.add(FFDItems.POWDER_SNOW_BUCKET);
        }
        if (FFDItems.isDeepslateEnabled()) {
            FFDRegistryEvents.addDeepslateItems(items);
            items.addAll(FFDDeepslateOreCompat.items());
        }
        if (FFDItems.isRawOreEnabled()) {
            FFDRegistryEvents.addRawOreItems(items, false);
        }
        if (FFDItems.isCopperEnabled()) {
            items.add(FFDItems.COPPER_ORE);
            FFDRegistryEvents.addRawOreItems(items, true);
            items.add(FFDItems.COPPER_INGOT);
            Collections.addAll(items, FFDItems.COPPER_BLOCK_ITEMS);
            Collections.addAll(items, FFDItems.WAXED_COPPER_BLOCK_ITEMS);
            Collections.addAll(items, FFDItems.CUT_COPPER_ITEMS);
            Collections.addAll(items, FFDItems.WAXED_CUT_COPPER_ITEMS);
            Collections.addAll(items, FFDItems.CUT_COPPER_STAIR_ITEMS);
            Collections.addAll(items, FFDItems.WAXED_CUT_COPPER_STAIR_ITEMS);
            Collections.addAll(items, FFDItems.CUT_COPPER_SLAB_ITEMS);
            Collections.addAll(items, FFDItems.WAXED_CUT_COPPER_SLAB_ITEMS);
            Collections.addAll(items, FFDItems.LIGHTNING_ROD_ITEMS);
            Collections.addAll(items, FFDItems.WAXED_LIGHTNING_ROD_ITEMS);
            items.add(FFDItems.SPYGLASS);
            if (FFDItems.isDeepslateEnabled()) {
                items.add(FFDItems.DEEPSLATE_COPPER_ORE);
            }
        }
        if (FFDItems.isHoneyEnabled()) {
            items.add(FFDItems.HONEY_BOTTLE);
            items.add(FFDItems.HONEYCOMB);
            items.add(FFDItems.HONEY_BLOCK);
            items.add(FFDItems.HONEYCOMB_BLOCK);
            items.add(FFDItems.BEE_NEST);
            items.add(FFDItems.BEEHIVE);
        }
        if (FFDItems.isCrimsonEnabled()) {
            items.add(FFDItems.CRIMSON_NYLIUM);
            items.add(FFDItems.CRIMSON_FUNGUS);
            items.add(FFDItems.CRIMSON_ROOTS);
            items.add(FFDItems.WEEPING_VINES);
        }
        if (FFDItems.isWarpedEnabled()) {
            items.add(FFDItems.WARPED_NYLIUM);
            items.add(FFDItems.WARPED_FUNGUS);
            items.add(FFDItems.WARPED_ROOTS);
            items.add(FFDItems.NETHER_SPROUTS);
            items.add(FFDItems.TWISTING_VINES);
        }
        if (FFDItems.isCrimsonWoodEnabled()) {
            items.add(FFDItems.CRIMSON_STEM);
            items.add(FFDItems.STRIPPED_CRIMSON_STEM);
            items.add(FFDItems.CRIMSON_HYPHAE);
            items.add(FFDItems.STRIPPED_CRIMSON_HYPHAE);
            items.add(FFDItems.CRIMSON_PLANKS);
            items.add(FFDItems.CRIMSON_STAIRS);
            items.add(FFDItems.CRIMSON_SLAB);
            items.add(FFDItems.CRIMSON_FENCE);
            items.add(FFDItems.CRIMSON_FENCE_GATE);
            items.add(FFDItems.CRIMSON_DOOR);
            items.add(FFDItems.CRIMSON_TRAPDOOR);
            items.add(FFDItems.CRIMSON_BUTTON);
            items.add(FFDItems.CRIMSON_PRESSURE_PLATE);
            items.add(FFDItems.CRIMSON_SIGN);
        }
        if (FFDItems.isWarpedWoodEnabled()) {
            items.add(FFDItems.WARPED_STEM);
            items.add(FFDItems.STRIPPED_WARPED_STEM);
            items.add(FFDItems.WARPED_HYPHAE);
            items.add(FFDItems.STRIPPED_WARPED_HYPHAE);
            items.add(FFDItems.WARPED_WART_BLOCK);
            items.add(FFDItems.WARPED_PLANKS);
            items.add(FFDItems.WARPED_STAIRS);
            items.add(FFDItems.WARPED_SLAB);
            items.add(FFDItems.WARPED_FENCE);
            items.add(FFDItems.WARPED_FENCE_GATE);
            items.add(FFDItems.WARPED_DOOR);
            items.add(FFDItems.WARPED_TRAPDOOR);
            items.add(FFDItems.WARPED_BUTTON);
            items.add(FFDItems.WARPED_PRESSURE_PLATE);
            items.add(FFDItems.WARPED_SIGN);
        }
        if (FFDItems.isCrimsonWoodEnabled() || FFDItems.isWarpedWoodEnabled()) {
            items.add(FFDItems.SHROOMLIGHT);
        }
        for (FFDCustomRawOres.Entry entry : FFDCustomRawOres.entries()) {
            if (!entry.isEnabled()) continue;
            items.add(entry.item());
            items.add(entry.blockItem());
        }
        items.add(FFDItems.BARREL);
        items.add(FFDItems.CAMPFIRE);
        Collections.addAll(items, FFDItems.SOUL_SOIL, FFDItems.SOUL_TORCH, FFDItems.SOUL_LANTERN, FFDItems.SOUL_CAMPFIRE);
        items.add(FFDItems.SMOKER);
        items.add(FFDItems.BLAST_FURNACE);
        items.add(FFDItems.COMPOSTER);
        items.add(FFDItems.STONECUTTER);
        items.add(FFDItems.GRINDSTONE);
        items.add(FFDItems.CARTOGRAPHY_TABLE);
        items.add(FFDItems.LOOM);
        items.add(FFDItems.LECTERN);
        items.add(FFDItems.FLETCHING_TABLE);
        items.add(FFDItems.SMITHING_TABLE);
        items.add(FFDItems.BELL);
        items.add(FFDItems.JIGSAW);
        items.add(FFDItems.FLOWER_BANNER_PATTERN);
        items.add(FFDItems.CREEPER_BANNER_PATTERN);
        items.add(FFDItems.SKULL_BANNER_PATTERN);
        items.add(FFDItems.MOJANG_BANNER_PATTERN);
        items.add(FFDItems.GLOBE_BANNER_PATTERN);
        items.add(FFDItems.PIGLIN_BANNER_PATTERN);
        items.add(FFDItems.FIELD_MASONED_BANNER_PATTERN);
        items.add(FFDItems.BORDURE_INDENTED_BANNER_PATTERN);
        Collections.addAll(items, FFDItems.STONE_DECOR_ITEMS);
        if (FFDItems.isBlackstoneEnabled()) {
            Collections.addAll(items, FFDItems.BLACKSTONE, FFDItems.POLISHED_BLACKSTONE, FFDItems.POLISHED_BLACKSTONE_BRICKS, FFDItems.CRACKED_POLISHED_BLACKSTONE_BRICKS, FFDItems.CHISELED_POLISHED_BLACKSTONE, FFDItems.GILDED_BLACKSTONE, FFDItems.BLACKSTONE_STAIRS, FFDItems.POLISHED_BLACKSTONE_STAIRS, FFDItems.POLISHED_BLACKSTONE_BRICK_STAIRS, FFDItems.BLACKSTONE_WALL, FFDItems.POLISHED_BLACKSTONE_WALL, FFDItems.POLISHED_BLACKSTONE_BRICK_WALL, FFDItems.POLISHED_BLACKSTONE_BUTTON, FFDItems.POLISHED_BLACKSTONE_PRESSURE_PLATE, FFDItems.BLACKSTONE_SLAB, FFDItems.POLISHED_BLACKSTONE_SLAB, FFDItems.POLISHED_BLACKSTONE_BRICK_SLAB);
        }
        if (FFDItems.isQuartzBricksEnabled()) {
            items.add(FFDItems.QUARTZ_BRICKS);
        }
        Collections.addAll(items, FFDItems.MUD, FFDItems.PACKED_MUD, FFDItems.MUD_BRICKS, FFDItems.MUD_BRICK_STAIRS, FFDItems.MUD_BRICK_SLAB, FFDItems.MUD_BRICK_WALL);
        Collections.addAll(items, FFDItems.FROGSPAWN, FFDItems.TADPOLE_BUCKET, FFDItems.OCHRE_FROGLIGHT, FFDItems.VERDANT_FROGLIGHT, FFDItems.PEARLESCENT_FROGLIGHT);
        Collections.addAll(items, FFDItems.SCULK, FFDItems.SCULK_SENSOR, FFDItems.SCULK_SHRIEKER, FFDItems.CALIBRATED_SCULK_SENSOR, FFDItems.REINFORCED_DEEPSLATE, FFDItems.CHISELED_SOULSHALE, FFDItems.SCULK_CATALYST, FFDItems.SCULK_VEIN, FFDItems.ECHO_SHARD, FFDItems.RECOVERY_COMPASS);
        Collections.addAll(items, FFDItems.BRUSH, FFDItems.SUSPICIOUS_SAND, FFDItems.SUSPICIOUS_GRAVEL);
        Collections.addAll(items, FFDItems.SNIFFER_EGG, FFDItems.TORCHFLOWER, FFDItems.TORCHFLOWER_SEEDS, FFDItems.PITCHER_PLANT, FFDItems.PITCHER_POD, FFDItems.DECORATED_POT);
        Collections.addAll(items, FFDItems.POTTERY_SHERDS);
        Collections.addAll(items, FFDItems.VANILLA_SPAWN_EGGS);
        Collections.addAll(items, FFDArmorTrims.items());
        Collections.addAll(items, FFDItems.CHISELED_BOOKSHELF, FFDItems.PIGLIN_HEAD);
        Collections.addAll(items, FFDItems.HANGING_SIGNS);
        Collections.addAll(items, FFDItems.CHERRY_LOG, FFDItems.CHERRY_WOOD, FFDItems.STRIPPED_CHERRY_LOG, FFDItems.STRIPPED_CHERRY_WOOD, FFDItems.CHERRY_PLANKS, FFDItems.CHERRY_SAPLING, FFDItems.CHERRY_LEAVES, FFDItems.PINK_PETALS, FFDItems.CHERRY_STAIRS, FFDItems.CHERRY_SLAB, FFDItems.CHERRY_FENCE, FFDItems.CHERRY_FENCE_GATE, FFDItems.CHERRY_DOOR, FFDItems.CHERRY_TRAPDOOR, FFDItems.CHERRY_BUTTON, FFDItems.CHERRY_PRESSURE_PLATE, FFDItems.CHERRY_SIGN);
        Collections.addAll(items, FFDItems.MANGROVE_LOG, FFDItems.MANGROVE_WOOD, FFDItems.STRIPPED_MANGROVE_LOG, FFDItems.STRIPPED_MANGROVE_WOOD, FFDItems.MANGROVE_PLANKS, FFDItems.MANGROVE_PROPAGULE, FFDItems.MANGROVE_LEAVES, FFDItems.MANGROVE_ROOTS, FFDItems.MUDDY_MANGROVE_ROOTS, FFDItems.MANGROVE_STAIRS, FFDItems.MANGROVE_SLAB, FFDItems.MANGROVE_FENCE, FFDItems.MANGROVE_FENCE_GATE, FFDItems.MANGROVE_DOOR, FFDItems.MANGROVE_TRAPDOOR, FFDItems.MANGROVE_BUTTON, FFDItems.MANGROVE_PRESSURE_PLATE, FFDItems.MANGROVE_SIGN);
        Collections.addAll(items, FFDItems.BAMBOO_BLOCK, FFDItems.STRIPPED_BAMBOO_BLOCK, FFDItems.BAMBOO_PLANKS, FFDItems.BAMBOO_MOSAIC, FFDItems.BAMBOO_STAIRS, FFDItems.BAMBOO_MOSAIC_STAIRS, FFDItems.BAMBOO_SLAB, FFDItems.BAMBOO_MOSAIC_SLAB, FFDItems.BAMBOO_FENCE, FFDItems.BAMBOO_FENCE_GATE, FFDItems.BAMBOO_DOOR, FFDItems.BAMBOO_TRAPDOOR, FFDItems.BAMBOO_BUTTON, FFDItems.BAMBOO_PRESSURE_PLATE, FFDItems.BAMBOO_SIGN);
        Collections.addAll(items, FFDItems.FUTURE_BOATS);
        if (FFDItems.isCryingObsidianEnabled()) {
            items.add(FFDItems.CRYING_OBSIDIAN);
        }
        Collections.addAll(items, FFDItems.BASALT, FFDItems.POLISHED_BASALT, FFDItems.NETHER_GOLD_ORE);
        Collections.addAll(items, FFDItems.CHISELED_NETHER_BRICKS, FFDItems.CRACKED_NETHER_BRICKS, FFDItems.MUSIC_DISC_PIGSTEP, FFDItems.MUSIC_DISC_5, FFDItems.MUSIC_DISC_RELIC, FFDItems.DISC_FRAGMENT_5);
        Collections.addAll(items, FFDItems.TARGET, FFDItems.LODESTONE, FFDItems.RESPAWN_ANCHOR);
        items.removeIf(item -> !FFDItems.shouldRegisterItem(item));
        event.getRegistry().registerAll((IForgeRegistryEntry[])items.toArray(new Item[0]));
        FFDDeepslateOreCompat.registerOreDictionary();
        FFDRegistryEvents.registerOre("logWood", FFDItems.CHERRY_LOG);
        FFDRegistryEvents.registerOre("logWood", FFDItems.CHERRY_WOOD);
        FFDRegistryEvents.registerOre("logWood", FFDItems.STRIPPED_CHERRY_LOG);
        FFDRegistryEvents.registerOre("logWood", FFDItems.STRIPPED_CHERRY_WOOD);
        FFDRegistryEvents.registerOre("plankWood", FFDItems.CHERRY_PLANKS);
        FFDRegistryEvents.registerOre("stairWood", FFDItems.CHERRY_STAIRS);
        FFDRegistryEvents.registerOre("slabWood", FFDItems.CHERRY_SLAB);
        FFDRegistryEvents.registerOre("fenceWood", FFDItems.CHERRY_FENCE);
        FFDRegistryEvents.registerOre("fenceGateWood", FFDItems.CHERRY_FENCE_GATE);
        FFDRegistryEvents.registerOre("doorWood", FFDItems.CHERRY_DOOR);
        FFDRegistryEvents.registerOre("trapdoorWood", FFDItems.CHERRY_TRAPDOOR);
        FFDRegistryEvents.registerOre("buttonWood", FFDItems.CHERRY_BUTTON);
        FFDRegistryEvents.registerOre("pressurePlateWood", FFDItems.CHERRY_PRESSURE_PLATE);
        FFDRegistryEvents.registerOre("treeSapling", FFDItems.CHERRY_SAPLING);
        FFDRegistryEvents.registerOre("treeLeaves", FFDItems.CHERRY_LEAVES);
        FFDRegistryEvents.registerOre("logWood", FFDItems.MANGROVE_LOG);
        FFDRegistryEvents.registerOre("logWood", FFDItems.MANGROVE_WOOD);
        FFDRegistryEvents.registerOre("logWood", FFDItems.STRIPPED_MANGROVE_LOG);
        FFDRegistryEvents.registerOre("logWood", FFDItems.STRIPPED_MANGROVE_WOOD);
        FFDRegistryEvents.registerOre("plankWood", FFDItems.MANGROVE_PLANKS);
        FFDRegistryEvents.registerOre("stairWood", FFDItems.MANGROVE_STAIRS);
        FFDRegistryEvents.registerOre("slabWood", FFDItems.MANGROVE_SLAB);
        FFDRegistryEvents.registerOre("fenceWood", FFDItems.MANGROVE_FENCE);
        FFDRegistryEvents.registerOre("fenceGateWood", FFDItems.MANGROVE_FENCE_GATE);
        FFDRegistryEvents.registerOre("doorWood", FFDItems.MANGROVE_DOOR);
        FFDRegistryEvents.registerOre("trapdoorWood", FFDItems.MANGROVE_TRAPDOOR);
        FFDRegistryEvents.registerOre("buttonWood", FFDItems.MANGROVE_BUTTON);
        FFDRegistryEvents.registerOre("pressurePlateWood", FFDItems.MANGROVE_PRESSURE_PLATE);
        FFDRegistryEvents.registerOre("treeSapling", FFDItems.MANGROVE_PROPAGULE);
        FFDRegistryEvents.registerOre("treeLeaves", FFDItems.MANGROVE_LEAVES);
        FFDRegistryEvents.registerOre("logWood", FFDItems.BAMBOO_BLOCK);
        FFDRegistryEvents.registerOre("logWood", FFDItems.STRIPPED_BAMBOO_BLOCK);
        FFDRegistryEvents.registerOre("plankWood", FFDItems.BAMBOO_PLANKS);
        FFDRegistryEvents.registerOre("stairWood", FFDItems.BAMBOO_STAIRS);
        FFDRegistryEvents.registerOre("slabWood", FFDItems.BAMBOO_SLAB);
        FFDRegistryEvents.registerOre("fenceWood", FFDItems.BAMBOO_FENCE);
        FFDRegistryEvents.registerOre("fenceGateWood", FFDItems.BAMBOO_FENCE_GATE);
        FFDRegistryEvents.registerOre("doorWood", FFDItems.BAMBOO_DOOR);
        FFDRegistryEvents.registerOre("trapdoorWood", FFDItems.BAMBOO_TRAPDOOR);
        FFDRegistryEvents.registerOre("buttonWood", FFDItems.BAMBOO_BUTTON);
        FFDRegistryEvents.registerOre("pressurePlateWood", FFDItems.BAMBOO_PRESSURE_PLATE);
        FFDRegistryEvents.registerOre("stoneBasalt", FFDItems.BASALT);
        FFDRegistryEvents.registerOre("stoneBasalt", FFDItems.POLISHED_BASALT);
        FFDRegistryEvents.registerOre("oreGold", FFDItems.NETHER_GOLD_ORE);
        FFDRegistryEvents.registerOre("oreNetherGold", FFDItems.NETHER_GOLD_ORE);
        FFDRegistryEvents.registerOre("oreNetherrackGold", FFDItems.NETHER_GOLD_ORE);
        if (FFDItems.isNetheriteEnabled()) {
            FFDRegistryEvents.registerOre("ingotNetherite", FFDItems.NETHERITE_INGOT);
            FFDRegistryEvents.registerOre("scrapNetherite", FFDItems.NETHERITE_SCRAP);
            FFDRegistryEvents.registerOre("ingotAncientDebris", FFDItems.NETHERITE_SCRAP);
            FFDRegistryEvents.registerOre("oreAncientDebris", FFDItems.ANCIENT_DEBRIS);
        }
        if (FFDItems.isBambooEnabled()) {
            FFDRegistryEvents.registerOre("cropBamboo", FFDItems.BAMBOO);
        }
        FFDRegistryEvents.registerOre("dyeWhite", FFDItems.WHITE_DYE);
        FFDRegistryEvents.registerOre("dyeBlack", FFDItems.BLACK_DYE);
        FFDRegistryEvents.registerOre("dyeBlue", FFDItems.BLUE_DYE);
        FFDRegistryEvents.registerOre("dyeBrown", FFDItems.BROWN_DYE);
        if (FFDItems.isSweetBerryEnabled()) {
            FFDRegistryEvents.registerOre("seedSweetBerry", FFDItems.SWEET_BERRIES);
            FFDRegistryEvents.registerOre("cropSweetBerry", FFDItems.SWEET_BERRIES);
            FFDRegistryEvents.registerOre("cropBerrySweet", FFDItems.SWEET_BERRIES);
            FFDRegistryEvents.registerOre("processedFruit", FFDItems.SWEET_BERRIES);
            FFDRegistryEvents.registerOre("listAllfruit", FFDItems.SWEET_BERRIES);
            FFDRegistryEvents.registerOre("listAllberry", FFDItems.SWEET_BERRIES);
        }
        if (FFDItems.isGlowBerryEnabled()) {
            FFDRegistryEvents.registerOre("cropGlowBerry", FFDItems.GLOW_BERRIES);
            FFDRegistryEvents.registerOre("cropGlowberry", FFDItems.GLOW_BERRIES);
            FFDRegistryEvents.registerOre("listAllfruit", FFDItems.GLOW_BERRIES);
            FFDRegistryEvents.registerOre("listAllberry", FFDItems.GLOW_BERRIES);
        }
        if (FFDItems.isAzaleaEnabled()) {
            FFDRegistryEvents.registerOre("listAllflower", FFDItems.FLOWERING_AZALEA);
        }
        if (FFDItems.isSporeBlossomEnabled()) {
            FFDRegistryEvents.registerOre("listAllflower", FFDItems.SPORE_BLOSSOM);
        }
        if (FFDItems.isKelpEnabled()) {
            FFDRegistryEvents.registerOre("cropKelp", FFDItems.KELP);
            FFDRegistryEvents.registerOre("cropSeaweed", FFDItems.KELP);
            FFDRegistryEvents.registerOre("listAllveggie", FFDItems.KELP);
            FFDRegistryEvents.registerOre("foodKelp", FFDItems.DRIED_KELP);
            FFDRegistryEvents.registerOre("foodSeaweed", FFDItems.DRIED_KELP);
            FFDRegistryEvents.registerOre("listAllveggie", FFDItems.DRIED_KELP);
        }
        if (FFDItems.isSeagrassEnabled()) {
            FFDRegistryEvents.registerOre("cropSeaweed", FFDItems.SEAGRASS);
        }
        if (FFDItems.isBlueIceEnabled()) {
            FFDRegistryEvents.registerOre("blockBlueIce", FFDItems.BLUE_ICE);
        }
        if (FFDItems.isStrippedWoodEnabled()) {
            for (Iterator<Object> iterator : FFDItems.WOOD_ITEMS) {
                FFDRegistryEvents.registerOre("logWood", iterator);
            }
            for (Iterator<Object> iterator : FFDItems.STRIPPED_LOG_ITEMS) {
                FFDRegistryEvents.registerOre("logWood", iterator);
            }
            for (Iterator<Object> iterator : FFDItems.STRIPPED_WOOD_ITEMS) {
                FFDRegistryEvents.registerOre("logWood", iterator);
            }
            for (Iterator<Object> iterator : FFDItems.OVERWORLD_TRAPDOOR_ITEMS) {
                FFDRegistryEvents.registerOre("trapdoorWood", iterator);
            }
            for (Iterator<Object> iterator : FFDItems.OVERWORLD_BUTTON_ITEMS) {
                FFDRegistryEvents.registerOre("buttonWood", iterator);
            }
            for (Iterator<Object> iterator : FFDItems.OVERWORLD_PRESSURE_PLATE_ITEMS) {
                FFDRegistryEvents.registerOre("pressurePlateWood", iterator);
            }
        }
        if (FFDItems.isHoneyEnabled()) {
            FFDRegistryEvents.registerOre("wax", FFDItems.HONEYCOMB);
        }
        if (FFDItems.isCrimsonWoodEnabled()) {
            FFDRegistryEvents.registerNetherWoodOreDictionary(true);
        }
        if (FFDItems.isWarpedWoodEnabled()) {
            FFDRegistryEvents.registerNetherWoodOreDictionary(false);
        }
        FFDRegistryEvents.registerModernOreDictionary();
        FFDRegistryEvents.registerCustomRawOreDictionary();
    }

    private static void addDeepslateItems(List<Item> items) {
        items.add(FFDItems.DEEPSLATE);
        items.add(FFDItems.COBBLED_DEEPSLATE);
        items.add(FFDItems.POLISHED_DEEPSLATE);
        items.add(FFDItems.DEEPSLATE_BRICKS);
        items.add(FFDItems.CRACKED_DEEPSLATE_BRICKS);
        items.add(FFDItems.DEEPSLATE_TILES);
        items.add(FFDItems.CRACKED_DEEPSLATE_TILES);
        items.add(FFDItems.CHISELED_DEEPSLATE);
        items.add(FFDItems.TUFF);
        items.add(FFDItems.INFESTED_DEEPSLATE);
        items.add(FFDItems.COBBLED_DEEPSLATE_STAIRS);
        items.add(FFDItems.POLISHED_DEEPSLATE_STAIRS);
        items.add(FFDItems.DEEPSLATE_BRICK_STAIRS);
        items.add(FFDItems.DEEPSLATE_TILE_STAIRS);
        items.add(FFDItems.COBBLED_DEEPSLATE_SLAB);
        items.add(FFDItems.POLISHED_DEEPSLATE_SLAB);
        items.add(FFDItems.DEEPSLATE_BRICK_SLAB);
        items.add(FFDItems.DEEPSLATE_TILE_SLAB);
        items.add(FFDItems.COBBLED_DEEPSLATE_WALL);
        items.add(FFDItems.POLISHED_DEEPSLATE_WALL);
        items.add(FFDItems.DEEPSLATE_BRICK_WALL);
        items.add(FFDItems.DEEPSLATE_TILE_WALL);
        items.add(FFDItems.DEEPSLATE_COAL_ORE);
        items.add(FFDItems.DEEPSLATE_IRON_ORE);
        items.add(FFDItems.DEEPSLATE_GOLD_ORE);
        items.add(FFDItems.DEEPSLATE_REDSTONE_ORE);
        items.add(FFDItems.DEEPSLATE_LAPIS_ORE);
        items.add(FFDItems.DEEPSLATE_DIAMOND_ORE);
        items.add(FFDItems.DEEPSLATE_EMERALD_ORE);
    }

    private static void registerModernOreDictionary() {
        if (FFDItems.isAmethystEnabled()) {
            FFDRegistryEvents.registerOre("gemAmethyst", FFDItems.AMETHYST_SHARD);
            FFDRegistryEvents.registerOre("blockAmethyst", FFDItems.AMETHYST_BLOCK);
            FFDRegistryEvents.registerOre("blockCalcite", FFDItems.CALCITE);
            FFDRegistryEvents.registerOre("stoneCalcite", FFDItems.CALCITE);
        }
        if (FFDItems.isDeepslateEnabled()) {
            FFDRegistryEvents.registerOre("blockDeepslate", FFDItems.DEEPSLATE);
            FFDRegistryEvents.registerOre("stoneDeepslate", FFDItems.DEEPSLATE);
            FFDRegistryEvents.registerOre("stone", FFDItems.DEEPSLATE);
            FFDRegistryEvents.registerOre("cobblestoneDeepslate", FFDItems.COBBLED_DEEPSLATE);
            FFDRegistryEvents.registerOre("cobblestone", FFDItems.COBBLED_DEEPSLATE);
            FFDRegistryEvents.registerOre("blockTuff", FFDItems.TUFF);
            FFDRegistryEvents.registerOre("stoneTuff", FFDItems.TUFF);
            FFDRegistryEvents.registerOre("stone", FFDItems.TUFF);
            FFDRegistryEvents.registerOre("oreCoal", FFDItems.DEEPSLATE_COAL_ORE);
            FFDRegistryEvents.registerOre("oreIron", FFDItems.DEEPSLATE_IRON_ORE);
            FFDRegistryEvents.registerOre("oreGold", FFDItems.DEEPSLATE_GOLD_ORE);
            FFDRegistryEvents.registerOre("oreRedstone", FFDItems.DEEPSLATE_REDSTONE_ORE);
            FFDRegistryEvents.registerOre("oreLapis", FFDItems.DEEPSLATE_LAPIS_ORE);
            FFDRegistryEvents.registerOre("oreDiamond", FFDItems.DEEPSLATE_DIAMOND_ORE);
            FFDRegistryEvents.registerOre("oreEmerald", FFDItems.DEEPSLATE_EMERALD_ORE);
        }
        if (FFDItems.isBlackstoneEnabled()) {
            FFDRegistryEvents.registerOre("blockBlackstone", FFDItems.BLACKSTONE);
            FFDRegistryEvents.registerOre("stoneBlackstone", FFDItems.BLACKSTONE);
            FFDRegistryEvents.registerOre("blockPolishedBlackstone", FFDItems.POLISHED_BLACKSTONE);
            FFDRegistryEvents.registerOre("stonePolishedBlackstone", FFDItems.POLISHED_BLACKSTONE);
            FFDRegistryEvents.registerOre("blockPolishedBlackstoneBricks", FFDItems.POLISHED_BLACKSTONE_BRICKS);
            FFDRegistryEvents.registerOre("stonePolishedBlackstoneBricks", FFDItems.POLISHED_BLACKSTONE_BRICKS);
            FFDRegistryEvents.registerOre("cobblestoneBlackstone", FFDItems.BLACKSTONE);
        }
        if (FFDItems.isRawOreEnabled()) {
            FFDRegistryEvents.registerRawOreDictionary(false);
        }
        if (FFDItems.isCopperEnabled()) {
            FFDRegistryEvents.registerOre("oreCopper", FFDItems.COPPER_ORE);
            FFDRegistryEvents.registerOre("ingotCopper", FFDItems.COPPER_INGOT);
            FFDRegistryEvents.registerRawOreDictionary(true);
            for (Item item : FFDItems.COPPER_BLOCK_ITEMS) {
                FFDRegistryEvents.registerOre("blockCopper", item);
            }
            for (Item item : FFDItems.WAXED_COPPER_BLOCK_ITEMS) {
                FFDRegistryEvents.registerOre("blockCopper", item);
            }
            for (Item item : FFDItems.CUT_COPPER_ITEMS) {
                FFDRegistryEvents.registerOre("blockCopperCut", item);
            }
            for (Item item : FFDItems.WAXED_CUT_COPPER_ITEMS) {
                FFDRegistryEvents.registerOre("blockCopperCut", item);
            }
            if (FFDItems.isDeepslateEnabled()) {
                FFDRegistryEvents.registerOre("oreCopper", FFDItems.DEEPSLATE_COPPER_ORE);
            }
        }
    }

    private static void registerNetherWoodOreDictionary(boolean crimson) {
        Item stem = crimson ? FFDItems.CRIMSON_STEM : FFDItems.WARPED_STEM;
        Item strippedStem = crimson ? FFDItems.STRIPPED_CRIMSON_STEM : FFDItems.STRIPPED_WARPED_STEM;
        Item hyphae = crimson ? FFDItems.CRIMSON_HYPHAE : FFDItems.WARPED_HYPHAE;
        Item strippedHyphae = crimson ? FFDItems.STRIPPED_CRIMSON_HYPHAE : FFDItems.STRIPPED_WARPED_HYPHAE;
        FFDRegistryEvents.registerOre("logWood", stem);
        FFDRegistryEvents.registerOre("logWood", strippedStem);
        FFDRegistryEvents.registerOre("logWood", hyphae);
        FFDRegistryEvents.registerOre("logWood", strippedHyphae);
        FFDRegistryEvents.registerOre("plankWood", crimson ? FFDItems.CRIMSON_PLANKS : FFDItems.WARPED_PLANKS);
        FFDRegistryEvents.registerOre("stairWood", crimson ? FFDItems.CRIMSON_STAIRS : FFDItems.WARPED_STAIRS);
        FFDRegistryEvents.registerOre("slabWood", crimson ? FFDItems.CRIMSON_SLAB : FFDItems.WARPED_SLAB);
        FFDRegistryEvents.registerOre("fenceWood", crimson ? FFDItems.CRIMSON_FENCE : FFDItems.WARPED_FENCE);
        FFDRegistryEvents.registerOre("fenceGateWood", crimson ? FFDItems.CRIMSON_FENCE_GATE : FFDItems.WARPED_FENCE_GATE);
        FFDRegistryEvents.registerOre("doorWood", crimson ? FFDItems.CRIMSON_DOOR : FFDItems.WARPED_DOOR);
        FFDRegistryEvents.registerOre("trapdoorWood", crimson ? FFDItems.CRIMSON_TRAPDOOR : FFDItems.WARPED_TRAPDOOR);
        FFDRegistryEvents.registerOre("buttonWood", crimson ? FFDItems.CRIMSON_BUTTON : FFDItems.WARPED_BUTTON);
        FFDRegistryEvents.registerOre("pressurePlateWood", crimson ? FFDItems.CRIMSON_PRESSURE_PLATE : FFDItems.WARPED_PRESSURE_PLATE);
    }

    private static void registerOre(String name, Item local) {
        ItemStack stack = FFDItems.effectiveStack(local);
        if (!stack.func_190926_b()) {
            OreDictionary.registerOre((String)name, (ItemStack)stack);
        }
    }

    @SubscribeEvent
    public static void registerSounds(RegistryEvent.Register<SoundEvent> event) {
        event.getRegistry().registerAll((IForgeRegistryEntry[])FFDSounds.all());
    }

    @SubscribeEvent(priority=EventPriority.HIGHEST)
    public static void registerWorkstationDefaults(RegistryEvent.Register<IRecipe> event) {
        FFDWorkstationDefaults.register();
    }

    private static void addHangingSignRecipes(List<IRecipe> recipes) {
        ItemStack chain = FFDItems.effectiveStack(FFDItems.IRON_CHAIN);
        if (chain.func_190926_b()) {
            return;
        }
        ResourceLocation group = new ResourceLocation("farmers_future_delight", "wooden_hanging_sign");
        for (int index = 0; index < FFDItems.HANGING_SIGNS.length; ++index) {
            Item log;
            Item sign = FFDItems.HANGING_SIGNS[index];
            switch (FFDBlocks.HANGING_SIGN_NAMES[index]) {
                case "crimson": {
                    log = FFDItems.STRIPPED_CRIMSON_STEM;
                    break;
                }
                case "warped": {
                    log = FFDItems.STRIPPED_WARPED_STEM;
                    break;
                }
                case "mangrove": {
                    log = FFDItems.STRIPPED_MANGROVE_LOG;
                    break;
                }
                case "cherry": {
                    log = FFDItems.STRIPPED_CHERRY_LOG;
                    break;
                }
                case "bamboo": {
                    log = FFDItems.STRIPPED_BAMBOO_BLOCK;
                    break;
                }
                default: {
                    log = FFDItems.STRIPPED_LOG_ITEMS[index];
                }
            }
            ItemStack stripped = FFDItems.effectiveStack(log);
            if (stripped.func_190926_b()) continue;
            recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(sign, 6), new Object[]{"C C", "LLL", "LLL", Character.valueOf('C'), chain, Character.valueOf('L'), stripped}).setRegistryName(sign.getRegistryName()));
        }
    }

    @SubscribeEvent
    public static void registerRecipes(RegistryEvent.Register<IRecipe> event) {
        ItemStack bamboo;
        FFDCompat.registerHoneycombCompatibility();
        FFDCompat.registerGlowInkCompatibility();
        ArrayList<IRecipe> recipes = new ArrayList<IRecipe>();
        recipes.add((IRecipe)new RecipeDecoratedPot());
        for (EnumDyeColor color : EnumDyeColor.values()) {
            recipes.add(new RecipeBundleDyeing(color));
        }
        recipes.add((IRecipe)new ShapedOreRecipe(null, new ItemStack(FFDItems.BUNDLE), new Object[]{"S", "L", Character.valueOf('S'), Items.field_151007_F, Character.valueOf('L'), Items.field_151116_aA}).setRegistryName(FFDItems.BUNDLE.getRegistryName()));
        FFDArmorTrims.addCopyRecipes(recipes);
        recipes.add((IRecipe)new ShapedOreRecipe(null, new ItemStack(FFDItems.CHISELED_BOOKSHELF), new Object[]{"PPP", "SSS", "PPP", Character.valueOf('P'), "plankWood", Character.valueOf('S'), "slabWood"}).setRegistryName(FFDItems.CHISELED_BOOKSHELF.getRegistryName()));
        FFDRegistryEvents.addHangingSignRecipes(recipes);
        recipes.add((IRecipe)new ShapelessOreRecipe(null, new ItemStack(Items.field_151100_aR, 1, EnumDyeColor.ORANGE.func_176767_b()), new Object[]{FFDItems.TORCHFLOWER}).setRegistryName("farmers_future_delight", "orange_dye_from_torchflower"));
        recipes.add((IRecipe)new ShapelessOreRecipe(null, new ItemStack(Items.field_151100_aR, 2, EnumDyeColor.CYAN.func_176767_b()), new Object[]{FFDItems.PITCHER_PLANT}).setRegistryName("farmers_future_delight", "cyan_dye_from_pitcher_plant"));
        ItemStack warpedFungus = FFDItems.effectiveStack(FFDItems.WARPED_FUNGUS);
        if (FFDItems.isItemRegistered(FFDItems.WARPED_FUNGUS_ON_A_STICK) && !warpedFungus.func_190926_b()) {
            recipes.add((IRecipe)new ShapedOreRecipe(null, new ItemStack(FFDItems.WARPED_FUNGUS_ON_A_STICK), new Object[]{"# ", " X", Character.valueOf('#'), new ItemStack((Item)Items.field_151112_aM, 1, Short.MAX_VALUE), Character.valueOf('X'), warpedFungus}).setRegistryName("farmers_future_delight", "warped_fungus_on_a_stick"));
        }
        recipes.add((IRecipe)new ShapedOreRecipe(null, new ItemStack(Items.field_151057_cb), new Object[]{" X", "# ", Character.valueOf('#'), Items.field_151121_aF, Character.valueOf('X'), new FFDMetalNuggetIngredient()}).setRegistryName("farmers_future_delight", "name_tag"));
        ItemStack goldenDandelion = FFDItems.effectiveStack(FFDItems.GOLDEN_DANDELION);
        if (!goldenDandelion.func_190926_b()) {
            recipes.add((IRecipe)new ShapedOreRecipe(null, goldenDandelion, new Object[]{"###", "#I#", "###", Character.valueOf('#'), "nuggetGold", Character.valueOf('I'), Blocks.field_150327_N}).setRegistryName("farmers_future_delight", "golden_dandelion"));
            recipes.add((IRecipe)new ShapelessOreRecipe(null, new ItemStack(Items.field_151100_aR, 1, 11), new Object[]{goldenDandelion}).setRegistryName("farmers_future_delight", "yellow_dye_from_golden_dandelion"));
        }
        if (FFDItems.isNetheriteEnabled() && FFDItems.isItemRegistered(FFDItems.NETHERITE_INGOT) && FFDItems.isItemRegistered(FFDItems.NETHERITE_SCRAP) && FFDItems.isItemRegistered(FFDItems.ANCIENT_DEBRIS)) {
            ResourceLocation netheriteGroup = new ResourceLocation("farmers_future_delight", "netherite");
            recipes.add((IRecipe)new ShapelessOreRecipe(netheriteGroup, new ItemStack(FFDItems.NETHERITE_INGOT), new Object[]{new ItemStack(FFDItems.NETHERITE_SCRAP), new ItemStack(FFDItems.NETHERITE_SCRAP), new ItemStack(FFDItems.NETHERITE_SCRAP), new ItemStack(FFDItems.NETHERITE_SCRAP), new ItemStack(Items.field_151043_k), new ItemStack(Items.field_151043_k), new ItemStack(Items.field_151043_k), new ItemStack(Items.field_151043_k)}).setRegistryName("farmers_future_delight", "netherite_ingot"));
            recipes.add((IRecipe)new ShapedOreRecipe(netheriteGroup, new ItemStack(FFDItems.NETHERITE_UPGRADE_SMITHING_TEMPLATE, 2), new Object[]{"#S#", "#C#", "###", Character.valueOf('#'), Items.field_151045_i, Character.valueOf('S'), FFDItems.NETHERITE_UPGRADE_SMITHING_TEMPLATE, Character.valueOf('C'), Blocks.field_150424_aL}).setRegistryName("farmers_future_delight", "netherite_upgrade_smithing_template"));
            GameRegistry.addSmelting((Item)FFDItems.ANCIENT_DEBRIS, (ItemStack)new ItemStack(FFDItems.NETHERITE_SCRAP), (float)2.0f);
            if (FFDItems.isItemRegistered(FFDItems.NETHERITE_BLOCK)) {
                recipes.add((IRecipe)new ShapedOreRecipe(netheriteGroup, new ItemStack(FFDItems.NETHERITE_BLOCK), new Object[]{"###", "###", "###", Character.valueOf('#'), "ingotNetherite"}).setRegistryName("farmers_future_delight", "netherite_block"));
                recipes.add((IRecipe)new ShapelessOreRecipe(netheriteGroup, new ItemStack(FFDItems.NETHERITE_INGOT, 9), new Object[]{FFDItems.NETHERITE_BLOCK}).setRegistryName("farmers_future_delight", "netherite_ingot_from_netherite_block"));
            }
        }
        if (!(bamboo = FFDItems.effectiveStack(FFDItems.BAMBOO)).func_190926_b() && FFDItems.isItemRegistered(FFDItems.SCAFFOLDING)) {
            recipes.add((IRecipe)new ShapedOreRecipe(null, new ItemStack(FFDItems.SCAFFOLDING, 6), new Object[]{"BSB", "B B", "B B", Character.valueOf('B'), bamboo, Character.valueOf('S'), Items.field_151007_F}).setRegistryName("farmers_future_delight", "scaffolding"));
        }
        if (!bamboo.func_190926_b()) {
            recipes.add((IRecipe)new ShapedOreRecipe(null, new ItemStack(Items.field_151055_y), new Object[]{"B", "B", Character.valueOf('B'), bamboo}).setRegistryName("farmers_future_delight", "stick_from_bamboo"));
        }
        if (FFDItems.isMossEnabled()) {
            ResourceLocation mossGroup = new ResourceLocation("farmers_future_delight", "moss");
            ItemStack moss = FFDItems.effectiveStack(FFDItems.MOSS_BLOCK);
            if (!moss.func_190926_b() && FFDItems.isItemRegistered(FFDItems.MOSS_CARPET)) {
                recipes.add((IRecipe)new ShapedOreRecipe(mossGroup, new ItemStack(FFDItems.MOSS_CARPET, 3), new Object[]{"##", Character.valueOf('#'), moss}).setRegistryName("farmers_future_delight", "moss_carpet"));
            }
            if (!moss.func_190926_b()) {
                recipes.add((IRecipe)new ShapelessOreRecipe(mossGroup, new ItemStack(Blocks.field_150341_Y), new Object[]{Blocks.field_150347_e, moss}).setRegistryName("farmers_future_delight", "mossy_cobblestone"));
                recipes.add((IRecipe)new ShapelessOreRecipe(mossGroup, new ItemStack(Blocks.field_150417_aV, 1, 1), new Object[]{new ItemStack(Blocks.field_150417_aV), moss}).setRegistryName("farmers_future_delight", "mossy_stone_bricks"));
            }
        }
        if (FFDItems.isAmethystEnabled()) {
            ResourceLocation amethystGroup = new ResourceLocation("farmers_future_delight", "amethyst");
            if (FFDItems.isItemRegistered(FFDItems.AMETHYST_BLOCK)) {
                recipes.add((IRecipe)new ShapedOreRecipe(amethystGroup, new ItemStack(FFDItems.AMETHYST_BLOCK), new Object[]{"##", "##", Character.valueOf('#'), "gemAmethyst"}).setRegistryName("farmers_future_delight", "amethyst_block"));
            }
            if (FFDItems.isItemRegistered(FFDItems.TINTED_GLASS)) {
                recipes.add((IRecipe)new ShapedOreRecipe(amethystGroup, new ItemStack(FFDItems.TINTED_GLASS, 2), new Object[]{" S ", "SGS", " S ", Character.valueOf('S'), "gemAmethyst", Character.valueOf('G'), Blocks.field_150359_w}).setRegistryName("farmers_future_delight", "tinted_glass"));
            }
        }
        if (FFDItems.isDripstoneEnabled()) {
            ResourceLocation dripstoneGroup = new ResourceLocation("farmers_future_delight", "dripstone");
            ItemStack pointed = FFDItems.effectiveStack(FFDItems.POINTED_DRIPSTONE);
            if (FFDItems.isItemRegistered(FFDItems.DRIPSTONE_BLOCK) && !pointed.func_190926_b()) {
                recipes.add((IRecipe)new ShapedOreRecipe(dripstoneGroup, new ItemStack(FFDItems.DRIPSTONE_BLOCK), new Object[]{"##", "##", Character.valueOf('#'), pointed}).setRegistryName("farmers_future_delight", "dripstone_block"));
            }
        }
        if (FFDItems.isItemRegistered(FFDItems.IRON_CHAIN)) {
            ResourceLocation chainGroup = new ResourceLocation("farmers_future_delight", "iron_chain");
            recipes.add((IRecipe)new ShapedOreRecipe(chainGroup, new ItemStack(FFDItems.IRON_CHAIN), new Object[]{"N", "I", "N", Character.valueOf('N'), Items.field_191525_da, Character.valueOf('I'), Items.field_151042_j}).setRegistryName("farmers_future_delight", "iron_chain"));
        }
        if (FFDItems.isItemRegistered(FFDItems.LANTERN)) {
            recipes.add((IRecipe)new ShapedOreRecipe(null, new ItemStack(FFDItems.LANTERN), new Object[]{"NNN", "NTN", "NNN", Character.valueOf('N'), "nuggetIron", Character.valueOf('T'), Blocks.field_150478_aa}).setRegistryName("farmers_future_delight", "lantern"));
        }
        if (FFDItems.isCandleEnabled()) {
            FFDRegistryEvents.addCandleRecipes(recipes);
        }
        if (FFDItems.isItemRegistered(FFDItems.BARREL)) {
            recipes.add((IRecipe)new ShapedOreRecipe(null, new ItemStack(FFDItems.BARREL), new Object[]{"PSP", "P P", "PSP", Character.valueOf('P'), "plankWood", Character.valueOf('S'), "slabWood"}).setRegistryName("farmers_future_delight", "barrel"));
        }
        if (FFDItems.isItemRegistered(FFDItems.COMPOSTER)) {
            recipes.add((IRecipe)new ShapedOreRecipe(null, new ItemStack(FFDItems.COMPOSTER), new Object[]{"S S", "S S", "SSS", Character.valueOf('S'), "slabWood"}).setRegistryName("farmers_future_delight", "composter"));
        }
        if (FFDItems.isItemRegistered(FFDItems.CAMPFIRE)) {
            recipes.add((IRecipe)new ShapedOreRecipe(null, new ItemStack(FFDItems.CAMPFIRE), new Object[]{" S ", "SCS", "LLL", Character.valueOf('S'), "stickWood", Character.valueOf('L'), "logWood", Character.valueOf('C'), Ingredient.func_193369_a((ItemStack[])new ItemStack[]{new ItemStack(Items.field_151044_h, 1, 0), new ItemStack(Items.field_151044_h, 1, 1)})}).setRegistryName("farmers_future_delight", "campfire"));
        }
        ArrayList<ItemStack> soulBases = new ArrayList<ItemStack>();
        soulBases.add(new ItemStack(Blocks.field_150425_aM));
        ItemStack soulSoil = FFDItems.effectiveStack(FFDItems.SOUL_SOIL);
        if (!soulSoil.func_190926_b()) {
            soulBases.add(soulSoil);
        }
        Ingredient soulBase = Ingredient.func_193369_a((ItemStack[])soulBases.toArray(new ItemStack[0]));
        if (FFDItems.isItemRegistered(FFDItems.SOUL_TORCH)) {
            recipes.add((IRecipe)new ShapedOreRecipe(null, new ItemStack(FFDItems.SOUL_TORCH, 4), new Object[]{"C", "S", "B", Character.valueOf('C'), Ingredient.func_193369_a((ItemStack[])new ItemStack[]{new ItemStack(Items.field_151044_h, 1, 0), new ItemStack(Items.field_151044_h, 1, 1)}), Character.valueOf('S'), "stickWood", Character.valueOf('B'), soulBase}).setRegistryName("farmers_future_delight", "soul_torch"));
        }
        ItemStack soulTorch = FFDItems.effectiveStack(FFDItems.SOUL_TORCH);
        if (FFDItems.isItemRegistered(FFDItems.SOUL_LANTERN) && !soulTorch.func_190926_b()) {
            recipes.add((IRecipe)new ShapedOreRecipe(null, new ItemStack(FFDItems.SOUL_LANTERN), new Object[]{"NNN", "NTN", "NNN", Character.valueOf('N'), "nuggetIron", Character.valueOf('T'), soulTorch}).setRegistryName("farmers_future_delight", "soul_lantern"));
        }
        if (FFDItems.isItemRegistered(FFDItems.SOUL_CAMPFIRE)) {
            recipes.add((IRecipe)new ShapedOreRecipe(null, new ItemStack(FFDItems.SOUL_CAMPFIRE), new Object[]{" S ", "SBS", "LLL", Character.valueOf('S'), "stickWood", Character.valueOf('L'), "logWood", Character.valueOf('B'), soulBase}).setRegistryName("farmers_future_delight", "soul_campfire"));
        }
        if (FFDItems.isItemRegistered(FFDItems.SMOKER)) {
            recipes.add((IRecipe)new ShapedOreRecipe(null, new ItemStack(FFDItems.SMOKER), new Object[]{" L ", "LFL", " L ", Character.valueOf('L'), "logWood", Character.valueOf('F'), Blocks.field_150460_al}).setRegistryName("farmers_future_delight", "smoker"));
        }
        ItemStack smoothStone = FFDModernItemLookup.resolve("minecraft:smooth_stone");
        if (FFDItems.isItemRegistered(FFDItems.BLAST_FURNACE) && !smoothStone.func_190926_b()) {
            recipes.add((IRecipe)new ShapedOreRecipe(null, new ItemStack(FFDItems.BLAST_FURNACE), new Object[]{"III", "IFI", "SSS", Character.valueOf('I'), "ingotIron", Character.valueOf('F'), Blocks.field_150460_al, Character.valueOf('S'), smoothStone}).setRegistryName("farmers_future_delight", "blast_furnace"));
        }
        if (FFDItems.isItemRegistered(FFDItems.STONECUTTER)) {
            recipes.add((IRecipe)new ShapedOreRecipe(null, new ItemStack(FFDItems.STONECUTTER), new Object[]{" I ", "SSS", Character.valueOf('I'), Items.field_151042_j, Character.valueOf('S'), new ItemStack(Blocks.field_150348_b, 1, 0)}).setRegistryName("farmers_future_delight", "stonecutter"));
        }
        if (FFDItems.isItemRegistered(FFDItems.GRINDSTONE)) {
            recipes.add((IRecipe)new ShapedOreRecipe(null, new ItemStack(FFDItems.GRINDSTONE), new Object[]{"xbx", "a a", Character.valueOf('x'), "stickWood", Character.valueOf('a'), "plankWood", Character.valueOf('b'), new ItemStack((Block)Blocks.field_150333_U, 1, 0)}).setRegistryName("farmers_future_delight", "grindstone"));
        }
        if (FFDItems.isItemRegistered(FFDItems.CARTOGRAPHY_TABLE)) {
            recipes.add((IRecipe)new ShapedOreRecipe(null, new ItemStack(FFDItems.CARTOGRAPHY_TABLE), new Object[]{"xx", "aa", "aa", Character.valueOf('x'), Items.field_151121_aF, Character.valueOf('a'), "plankWood"}).setRegistryName("farmers_future_delight", "cartography_table"));
        }
        if (FFDItems.isItemRegistered(FFDItems.LOOM)) {
            recipes.add((IRecipe)new ShapedOreRecipe(null, new ItemStack(FFDItems.LOOM), new Object[]{"SS", "PP", Character.valueOf('S'), Items.field_151007_F, Character.valueOf('P'), "plankWood"}).setRegistryName("farmers_future_delight", "loom"));
        }
        if (FFDItems.isItemRegistered(FFDItems.LECTERN)) {
            recipes.add((IRecipe)new ShapedOreRecipe(null, new ItemStack(FFDItems.LECTERN), new Object[]{"SSS", " B ", " S ", Character.valueOf('S'), "slabWood", Character.valueOf('B'), Blocks.field_150342_X}).setRegistryName("farmers_future_delight", "lectern"));
        }
        if (FFDItems.isItemRegistered(FFDItems.FLETCHING_TABLE)) {
            recipes.add((IRecipe)new ShapedOreRecipe(null, new ItemStack(FFDItems.FLETCHING_TABLE), new Object[]{"FF", "PP", "PP", Character.valueOf('F'), Items.field_151145_ak, Character.valueOf('P'), "plankWood"}).setRegistryName("farmers_future_delight", "fletching_table"));
        }
        if (FFDItems.isItemRegistered(FFDItems.SMITHING_TABLE)) {
            recipes.add((IRecipe)new ShapedOreRecipe(null, new ItemStack(FFDItems.SMITHING_TABLE), new Object[]{"II", "PP", "PP", Character.valueOf('I'), Items.field_151042_j, Character.valueOf('P'), "plankWood"}).setRegistryName("farmers_future_delight", "smithing_table"));
        }
        FFDRegistryEvents.addBannerPatternRecipe(recipes, FFDItems.FLOWER_BANNER_PATTERN, "flower_banner_pattern", new ItemStack((Block)Blocks.field_150328_O, 1, BlockFlower.EnumFlowerType.OXEYE_DAISY.func_176968_b()));
        FFDRegistryEvents.addBannerPatternRecipe(recipes, FFDItems.CREEPER_BANNER_PATTERN, "creeper_banner_pattern", new ItemStack(Items.field_151144_bL, 1, 4));
        FFDRegistryEvents.addBannerPatternRecipe(recipes, FFDItems.SKULL_BANNER_PATTERN, "skull_banner_pattern", new ItemStack(Items.field_151144_bL, 1, 1));
        FFDRegistryEvents.addBannerPatternRecipe(recipes, FFDItems.MOJANG_BANNER_PATTERN, "mojang_banner_pattern", new ItemStack(Items.field_151153_ao, 1, 1));
        FFDRegistryEvents.addBannerPatternRecipe(recipes, FFDItems.FIELD_MASONED_BANNER_PATTERN, "field_masoned_banner_pattern", new ItemStack(Blocks.field_150336_V));
        FFDRegistryEvents.addBannerPatternRecipe(recipes, FFDItems.BORDURE_INDENTED_BANNER_PATTERN, "bordure_indented_banner_pattern", new ItemStack(Blocks.field_150395_bd));
        FFDRegistryEvents.addDyeRecipes(recipes);
        FFDRegistryEvents.addSuspiciousStewRecipes(recipes);
        if (FFDItems.isItemRegistered(FFDItems.GLOW_ITEM_FRAME) && FFDCompat.hasCompatibleGlowInkSac()) {
            ResourceLocation frameGroup = new ResourceLocation("farmers_future_delight", "glow_item_frame");
            recipes.add((IRecipe)new ShapelessOreRecipe(frameGroup, new ItemStack(FFDItems.GLOW_ITEM_FRAME), new Object[]{Items.field_151160_bD, "ffdGlowInkSac"}).setRegistryName("farmers_future_delight", "glow_item_frame"));
        }
        if (FFDItems.isBlackstoneEnabled()) {
            FFDRegistryEvents.addBlackstoneRecipes(recipes);
            FFDRegistryEvents.addBlackstoneVanillaRecipes(recipes);
        }
        if (FFDConfig.basaltMode != FFDConfig.FeatureMode.DISABLED) {
            FFDRegistryEvents.addTwoByTwoRecipe(recipes, new ResourceLocation("farmers_future_delight", "basalt"), "polished_basalt", FFDItems.BASALT, FFDItems.POLISHED_BASALT);
        }
        if (FFDItems.isQuartzBricksEnabled()) {
            FFDRegistryEvents.addQuartzBricksRecipes(recipes);
        }
        FFDRegistryEvents.addMudRecipes(recipes);
        FFDRegistryEvents.addCherryRecipes(recipes);
        FFDRegistryEvents.addMangroveRecipes(recipes);
        FFDRegistryEvents.addBambooWoodRecipes(recipes);
        FFDRegistryEvents.addBoatRecipes(recipes);
        if (FFDItems.isItemRegistered(FFDItems.CHISELED_NETHER_BRICKS)) {
            recipes.add((IRecipe)new ShapedOreRecipe(new ResourceLocation("farmers_future_delight", "nether_bricks"), new ItemStack(FFDItems.CHISELED_NETHER_BRICKS), new Object[]{"#", "#", Character.valueOf('#'), new ItemStack((Block)Blocks.field_150333_U, 1, 6)}).setRegistryName("farmers_future_delight", "chiseled_nether_bricks"));
        }
        if (FFDItems.isItemRegistered(FFDItems.TARGET)) {
            recipes.add((IRecipe)new ShapedOreRecipe(null, new ItemStack(FFDItems.TARGET), new Object[]{" R ", "RHR", " R ", Character.valueOf('R'), "dustRedstone", Character.valueOf('H'), Blocks.field_150407_cf}).setRegistryName("farmers_future_delight", "target"));
        }
        if (FFDItems.isItemRegistered(FFDItems.LODESTONE)) {
            recipes.add((IRecipe)new ShapedOreRecipe(null, new ItemStack(FFDItems.LODESTONE), new Object[]{"SSS", "SIS", "SSS", Character.valueOf('S'), new ItemStack(Blocks.field_150417_aV, 1, 3), Character.valueOf('I'), "ingotIron"}).setRegistryName("farmers_future_delight", "lodestone"));
        }
        ItemStack cryingObsidian = FFDItems.effectiveStack(FFDItems.CRYING_OBSIDIAN);
        if (FFDItems.isItemRegistered(FFDItems.RESPAWN_ANCHOR) && !cryingObsidian.func_190926_b()) {
            recipes.add((IRecipe)new ShapedOreRecipe(null, new ItemStack(FFDItems.RESPAWN_ANCHOR), new Object[]{"OOO", "GGG", "OOO", Character.valueOf('O'), cryingObsidian, Character.valueOf('G'), Blocks.field_150426_aN}).setRegistryName("farmers_future_delight", "respawn_anchor"));
        }
        if (FFDItems.isDeepslateEnabled()) {
            FFDRegistryEvents.addDeepslateRecipes(recipes);
        }
        if (FFDItems.isRawOreEnabled()) {
            FFDRegistryEvents.addRawMaterialRecipes(recipes, false);
        }
        if (FFDItems.isCopperEnabled()) {
            FFDRegistryEvents.addRawMaterialRecipes(recipes, true);
            FFDRegistryEvents.addCopperRecipes(recipes);
        }
        FFDRegistryEvents.addCustomRawMaterialRecipes(recipes);
        if (FFDItems.isKelpEnabled()) {
            ResourceLocation kelpGroup = new ResourceLocation("farmers_future_delight", "kelp");
            ItemStack dried = FFDItems.effectiveStack(FFDItems.DRIED_KELP);
            ItemStack driedBlock = FFDItems.effectiveStack(FFDItems.DRIED_KELP_BLOCK);
            if (FFDItems.isItemRegistered(FFDItems.DRIED_KELP_BLOCK) && !dried.func_190926_b()) {
                recipes.add((IRecipe)new ShapedOreRecipe(kelpGroup, new ItemStack(FFDItems.DRIED_KELP_BLOCK), new Object[]{"###", "###", "###", Character.valueOf('#'), dried}).setRegistryName("farmers_future_delight", "dried_kelp_block"));
            }
            if (FFDItems.isItemRegistered(FFDItems.DRIED_KELP) && !driedBlock.func_190926_b()) {
                recipes.add((IRecipe)new ShapelessOreRecipe(kelpGroup, new ItemStack(FFDItems.DRIED_KELP, 9), new Object[]{driedBlock}).setRegistryName("farmers_future_delight", "dried_kelp"));
            }
        }
        FFDRegistryEvents.addAquaticDecorRecipes(recipes);
        if (FFDItems.isHoneyEnabled()) {
            ResourceLocation honeyGroup = new ResourceLocation("farmers_future_delight", "honey");
            ItemStack bottle = FFDItems.effectiveStack(FFDItems.HONEY_BOTTLE);
            ItemStack honeyBlock = FFDItems.effectiveStack(FFDItems.HONEY_BLOCK);
            ItemStack honeycomb = FFDItems.effectiveStack(FFDItems.HONEYCOMB);
            if (FFDItems.isItemRegistered(FFDItems.HONEY_BLOCK) && !bottle.func_190926_b()) {
                recipes.add((IRecipe)new ShapedOreRecipe(honeyGroup, new ItemStack(FFDItems.HONEY_BLOCK), new Object[]{"##", "##", Character.valueOf('#'), bottle}).setRegistryName("farmers_future_delight", "honey_block"));
            }
            if (FFDItems.isItemRegistered(FFDItems.HONEY_BOTTLE) && !honeyBlock.func_190926_b()) {
                recipes.add((IRecipe)new ShapelessOreRecipe(honeyGroup, new ItemStack(FFDItems.HONEY_BOTTLE, 4), new Object[]{honeyBlock, Items.field_151069_bo, Items.field_151069_bo, Items.field_151069_bo, Items.field_151069_bo}).setRegistryName("farmers_future_delight", "honey_bottles"));
            }
            if (FFDItems.isItemRegistered(FFDItems.HONEYCOMB_BLOCK) && !honeycomb.func_190926_b()) {
                recipes.add((IRecipe)new ShapedOreRecipe(honeyGroup, new ItemStack(FFDItems.HONEYCOMB_BLOCK), new Object[]{"##", "##", Character.valueOf('#'), honeycomb}).setRegistryName("farmers_future_delight", "honeycomb_block"));
            }
            if (!bottle.func_190926_b()) {
                recipes.add((IRecipe)new ShapelessOreRecipe(honeyGroup, new ItemStack(Items.field_151102_aT, 3), new Object[]{bottle}).setRegistryName("farmers_future_delight", "sugar_from_honey_bottle"));
            }
            if (FFDItems.isItemRegistered(FFDItems.BEEHIVE) && !honeycomb.func_190926_b()) {
                recipes.add((IRecipe)new ShapedOreRecipe(honeyGroup, new ItemStack(FFDItems.BEEHIVE), new Object[]{"PPP", "HHH", "PPP", Character.valueOf('P'), "plankWood", Character.valueOf('H'), honeycomb}).setRegistryName("farmers_future_delight", "beehive"));
            }
        }
        if (FFDItems.isItemRegistered(FFDItems.TURTLE_HELMET)) {
            ResourceLocation turtleGroup = new ResourceLocation("farmers_future_delight", "turtle_helmet");
            ItemStack scute = FFDItems.effectiveStack(FFDItems.TURTLE_SCUTE);
            if (!scute.func_190926_b()) {
                recipes.add((IRecipe)new ShapedOreRecipe(turtleGroup, new ItemStack(FFDItems.TURTLE_HELMET), new Object[]{"XXX", "X X", Character.valueOf('X'), scute}).setRegistryName("farmers_future_delight", "turtle_helmet"));
            }
        }
        if (FFDItems.isCrimsonWoodEnabled()) {
            FFDRegistryEvents.addNetherWoodRecipes(recipes, "crimson", FFDItems.CRIMSON_STEM, FFDItems.STRIPPED_CRIMSON_STEM, FFDItems.CRIMSON_HYPHAE, FFDItems.STRIPPED_CRIMSON_HYPHAE, FFDItems.CRIMSON_PLANKS, FFDItems.CRIMSON_STAIRS, FFDItems.CRIMSON_SLAB, FFDItems.CRIMSON_FENCE, FFDItems.CRIMSON_FENCE_GATE, FFDItems.CRIMSON_DOOR, FFDItems.CRIMSON_TRAPDOOR, FFDItems.CRIMSON_BUTTON, FFDItems.CRIMSON_PRESSURE_PLATE);
        }
        if (FFDItems.isWarpedWoodEnabled()) {
            FFDRegistryEvents.addNetherWoodRecipes(recipes, "warped", FFDItems.WARPED_STEM, FFDItems.STRIPPED_WARPED_STEM, FFDItems.WARPED_HYPHAE, FFDItems.STRIPPED_WARPED_HYPHAE, FFDItems.WARPED_PLANKS, FFDItems.WARPED_STAIRS, FFDItems.WARPED_SLAB, FFDItems.WARPED_FENCE, FFDItems.WARPED_FENCE_GATE, FFDItems.WARPED_DOOR, FFDItems.WARPED_TRAPDOOR, FFDItems.WARPED_BUTTON, FFDItems.WARPED_PRESSURE_PLATE);
        }
        FFDStoneDecor.addRecipes(recipes);
        if (FFDItems.isItemRegistered(FFDItems.LEATHER_HORSE_ARMOR)) {
            recipes.add((IRecipe)new ShapedOreRecipe(new ResourceLocation("farmers_future_delight", "leather_horse_armor"), new ItemStack(FFDItems.LEATHER_HORSE_ARMOR), new Object[]{"X X", "XXX", "X X", Character.valueOf('X'), "leather"}).setRegistryName("farmers_future_delight", "leather_horse_armor"));
            recipes.add((IRecipe)new FFDRecipeArmorDyes(true).setRegistryName("farmers_future_delight", "leather_horse_armor_dyed"));
        }
        if (!recipes.isEmpty()) {
            event.getRegistry().registerAll((IForgeRegistryEntry[])recipes.toArray(new IRecipe[0]));
        }
    }

    private static void addBannerPatternRecipe(List<IRecipe> recipes, Item output, String name, ItemStack ingredient) {
        if (FFDItems.isItemRegistered(output)) {
            recipes.add((IRecipe)new ShapelessOreRecipe(null, new ItemStack(output), new Object[]{Items.field_151121_aF, ingredient}).setRegistryName("farmers_future_delight", name));
        }
    }

    private static void addSuspiciousStewRecipes(List<IRecipe> recipes) {
        if (!FFDItems.isItemRegistered(FFDItems.SUSPICIOUS_STEW)) {
            return;
        }
        ItemStack mushrooms = new ItemStack((Block)Blocks.field_150338_P);
        Ingredient mushroom = Ingredient.func_193369_a((ItemStack[])new ItemStack[]{mushrooms, new ItemStack((Block)Blocks.field_150337_Q)});
        for (FFDSuspiciousStewIngredients.Rule rule : FFDSuspiciousStewIngredients.getRules()) {
            PotionEffect effect = rule.createEffect();
            ItemStack stew = ((ItemSuspiciousStew)FFDItems.SUSPICIOUS_STEW).createStack(effect.func_188419_a(), effect.func_76459_b());
            NonNullList ingredients = NonNullList.func_191196_a();
            ingredients.add((Object)Ingredient.func_193367_a((Item)Items.field_151054_z));
            ingredients.add((Object)mushroom);
            ingredients.add((Object)mushroom);
            ingredients.add((Object)rule.ingredient());
            recipes.add((IRecipe)new ShapelessRecipes("suspicious_stew", stew, ingredients).setRegistryName("farmers_future_delight", "suspicious_stew_from_" + rule.getRecipeName()));
        }
    }

    private static void addAquaticDecorRecipes(List<IRecipe> recipes) {
        int i;
        ResourceLocation group = new ResourceLocation("farmers_future_delight", "aquatic_decor");
        if (FFDItems.isItemRegistered(FFDItems.BLUE_ICE)) {
            recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(FFDItems.BLUE_ICE), new Object[]{"III", "III", "III", Character.valueOf('I'), Blocks.field_150403_cj}).setRegistryName("farmers_future_delight", "blue_ice"));
        }
        if (FFDItems.isItemRegistered(FFDItems.CONDUIT)) {
            ItemStack shell = FFDItems.effectiveStack(FFDItems.NAUTILUS_SHELL);
            ItemStack heart = FFDItems.effectiveStack(FFDItems.HEART_OF_THE_SEA);
            if (!shell.func_190926_b() && !heart.func_190926_b()) {
                recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(FFDItems.CONDUIT), new Object[]{"SSS", "SHS", "SSS", Character.valueOf('S'), shell, Character.valueOf('H'), heart}).setRegistryName("farmers_future_delight", "conduit"));
            }
        }
        for (i = 0; i < FFDBlocks.OVERWORLD_WOOD_NAMES.length; ++i) {
            ItemStack strippedLog = FFDItems.effectiveStack(FFDItems.STRIPPED_LOG_ITEMS[i]);
            ItemStack strippedWood = FFDItems.effectiveStack(FFDItems.STRIPPED_WOOD_ITEMS[i]);
            String wood = FFDBlocks.OVERWORLD_WOOD_NAMES[i];
            if (FFDItems.isItemRegistered(FFDItems.WOOD_ITEMS[i])) {
                ItemStack log = new ItemStack(i < 4 ? Blocks.field_150364_r : Blocks.field_150363_s, 1, i < 4 ? i : i - 4);
                recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(FFDItems.WOOD_ITEMS[i], 3), new Object[]{"LL", "LL", Character.valueOf('L'), log}).setRegistryName("farmers_future_delight", wood + "_wood"));
                recipes.add((IRecipe)new ShapelessOreRecipe(group, new ItemStack(Blocks.field_150344_f, 4, i), new Object[]{new ItemStack(FFDItems.WOOD_ITEMS[i])}).setRegistryName("farmers_future_delight", "planks_from_" + wood + "_wood"));
            }
            if (FFDItems.isItemRegistered(FFDItems.STRIPPED_WOOD_ITEMS[i]) && !strippedLog.func_190926_b()) {
                recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(FFDItems.STRIPPED_WOOD_ITEMS[i], 3), new Object[]{"LL", "LL", Character.valueOf('L'), strippedLog}).setRegistryName("farmers_future_delight", "stripped_" + wood + "_wood"));
            }
            if (!strippedLog.func_190926_b()) {
                recipes.add((IRecipe)new ShapelessOreRecipe(group, new ItemStack(Blocks.field_150344_f, 4, i), new Object[]{strippedLog}).setRegistryName("farmers_future_delight", "planks_from_stripped_" + wood + "_log"));
            }
            if (strippedWood.func_190926_b()) continue;
            recipes.add((IRecipe)new ShapelessOreRecipe(group, new ItemStack(Blocks.field_150344_f, 4, i), new Object[]{strippedWood}).setRegistryName("farmers_future_delight", "planks_from_stripped_" + wood + "_wood"));
        }
        FFDRegistryEvents.addOverworldWoodRecipes(recipes);
        if (FFDItems.isItemRegistered(FFDItems.PUMPKIN)) {
            Blocks.field_150423_aK.func_149663_c("farmers_future_delight.carved_pumpkin");
            recipes.add((IRecipe)new ShapelessOreRecipe(null, new ItemStack(Items.field_151080_bb, 4), new Object[]{new ItemStack(FFDItems.PUMPKIN)}).setRegistryName("minecraft", "pumpkin_seeds"));
            recipes.add((IRecipe)new ShapelessOreRecipe(null, new ItemStack(Items.field_151158_bO), new Object[]{new ItemStack(FFDItems.PUMPKIN), Items.field_151102_aT, Items.field_151110_aK}).setRegistryName("minecraft", "pumpkin_pie"));
        }
        for (i = 0; i < FFDItems.PRISMARINE_STAIR_ITEMS.length; ++i) {
            ItemStack material = new ItemStack(Blocks.field_180397_cI, 1, i);
            if (FFDItems.isItemRegistered(FFDItems.PRISMARINE_STAIR_ITEMS[i])) {
                recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(FFDItems.PRISMARINE_STAIR_ITEMS[i], 4), new Object[]{"P  ", "PP ", "PPP", Character.valueOf('P'), material}).setRegistryName("farmers_future_delight", FFDBlocks.PRISMARINE_STAIRS[i].getRegistryName().func_110623_a()));
            }
            if (!FFDItems.isItemRegistered(FFDItems.PRISMARINE_SLAB_ITEMS[i])) continue;
            recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(FFDItems.PRISMARINE_SLAB_ITEMS[i], 6), new Object[]{"PPP", Character.valueOf('P'), material}).setRegistryName("farmers_future_delight", FFDBlocks.PRISMARINE_SLABS[i].getRegistryName().func_110623_a()));
        }
    }

    private static void addOverworldWoodRecipes(List<IRecipe> recipes) {
        int i;
        ResourceLocation group = new ResourceLocation("farmers_future_delight", "overworld_wood");
        for (i = 0; i < FFDBlocks.OVERWORLD_WOOD_NAMES.length; ++i) {
            String prefix = FFDBlocks.OVERWORLD_WOOD_NAMES[i];
            ItemStack planks = new ItemStack(Blocks.field_150344_f, 1, i);
            if (FFDItems.isItemRegistered(FFDItems.OVERWORLD_TRAPDOOR_ITEMS[i])) {
                recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(FFDItems.OVERWORLD_TRAPDOOR_ITEMS[i], 2), new Object[]{"PPP", "PPP", Character.valueOf('P'), planks}).setRegistryName("farmers_future_delight", prefix + "_trapdoor"));
            }
            if (FFDItems.isItemRegistered(FFDItems.OVERWORLD_BUTTON_ITEMS[i])) {
                recipes.add((IRecipe)new ShapelessOreRecipe(group, new ItemStack(FFDItems.OVERWORLD_BUTTON_ITEMS[i]), new Object[]{planks}).setRegistryName("farmers_future_delight", prefix + "_button"));
            }
            if (!FFDItems.isItemRegistered(FFDItems.OVERWORLD_PRESSURE_PLATE_ITEMS[i])) continue;
            recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(FFDItems.OVERWORLD_PRESSURE_PLATE_ITEMS[i]), new Object[]{"PP", Character.valueOf('P'), planks}).setRegistryName("farmers_future_delight", prefix + "_pressure_plate"));
        }
        for (i = 0; i < FFDBlocks.WOOD_SIGN_NAMES.length; ++i) {
            if (!FFDItems.isItemRegistered(FFDItems.WOOD_SIGN_ITEMS[i])) continue;
            String wood = FFDBlocks.WOOD_SIGN_NAMES[i];
            recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(FFDItems.WOOD_SIGN_ITEMS[i], 3), new Object[]{"PPP", "PPP", " S ", Character.valueOf('P'), new ItemStack(Blocks.field_150344_f, 1, i + 1), Character.valueOf('S'), Items.field_151055_y}).setRegistryName("farmers_future_delight", wood + "_sign"));
        }
    }

    private static void addCandleRecipes(List<IRecipe> recipes) {
        ResourceLocation group = new ResourceLocation("farmers_future_delight", "candle");
        if (FFDItems.isItemRegistered(FFDItems.CANDLE)) {
            recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(FFDItems.CANDLE), new Object[]{"S", "H", Character.valueOf('S'), Items.field_151007_F, Character.valueOf('H'), "ffdHoneycomb"}).setRegistryName("farmers_future_delight", "candle"));
        }
        EnumDyeColor[] colors = new EnumDyeColor[]{EnumDyeColor.WHITE, EnumDyeColor.ORANGE, EnumDyeColor.MAGENTA, EnumDyeColor.LIGHT_BLUE, EnumDyeColor.YELLOW, EnumDyeColor.LIME, EnumDyeColor.PINK, EnumDyeColor.GRAY, EnumDyeColor.SILVER, EnumDyeColor.CYAN, EnumDyeColor.PURPLE, EnumDyeColor.BLUE, EnumDyeColor.BROWN, EnumDyeColor.GREEN, EnumDyeColor.RED, EnumDyeColor.BLACK};
        ItemStack candle = FFDItems.effectiveStack(FFDItems.CANDLE);
        for (int i = 1; i < FFDItems.CANDLE_ITEMS.length; ++i) {
            if (!FFDItems.isItemRegistered(FFDItems.CANDLE_ITEMS[i]) || candle.func_190926_b()) continue;
            EnumDyeColor color = colors[i - 1];
            ItemStack dye = FFDRegistryEvents.dyeStack(color);
            recipes.add((IRecipe)new ShapelessOreRecipe(group, new ItemStack(FFDItems.CANDLE_ITEMS[i]), new Object[]{candle, dye}).setRegistryName("farmers_future_delight", FFDBlocks.CANDLE_NAMES[i]));
            ItemStack legacyDye = FFDRegistryEvents.legacyDyeStack(color);
            if (!FFDConfig.legacyDyeCompatibility || legacyDye.func_190926_b() || ItemStack.func_179545_c((ItemStack)dye, (ItemStack)legacyDye)) continue;
            recipes.add((IRecipe)new ShapelessOreRecipe(group, new ItemStack(FFDItems.CANDLE_ITEMS[i]), new Object[]{candle, legacyDye}).setRegistryName("farmers_future_delight", FFDBlocks.CANDLE_NAMES[i] + "_legacy_dye"));
        }
    }

    private static void addDyeRecipes(List<IRecipe> recipes) {
        FFDRegistryEvents.addDyeRecipe(recipes, "white_dye_from_bone_meal", new ItemStack(Items.field_151100_aR, 1, 15), FFDItems.WHITE_DYE);
        FFDRegistryEvents.addDyeRecipe(recipes, "black_dye_from_ink_sac", new ItemStack(Items.field_151100_aR, 1, 0), FFDItems.BLACK_DYE);
        FFDRegistryEvents.addDyeRecipe(recipes, "blue_dye_from_lapis_lazuli", new ItemStack(Items.field_151100_aR, 1, 4), FFDItems.BLUE_DYE);
        FFDRegistryEvents.addDyeRecipe(recipes, "brown_dye_from_cocoa_beans", new ItemStack(Items.field_151100_aR, 1, 3), FFDItems.BROWN_DYE);
        FFDRegistryEvents.addDyeRecipe(recipes, "white_dye_from_lily_of_the_valley", FFDItems.effectiveStack(FFDItems.LILY_OF_THE_VALLEY), FFDItems.WHITE_DYE);
        FFDRegistryEvents.addDyeRecipe(recipes, "black_dye_from_wither_rose", FFDItems.effectiveStack(FFDItems.WITHER_ROSE), FFDItems.BLACK_DYE);
        FFDRegistryEvents.addDyeRecipe(recipes, "blue_dye_from_cornflower", FFDItems.effectiveStack(FFDItems.CORNFLOWER), FFDItems.BLUE_DYE);
    }

    private static void addDyeRecipe(List<IRecipe> recipes, String name, ItemStack input, Item output) {
        if (input.func_190926_b()) {
            return;
        }
        ResourceLocation group = new ResourceLocation("farmers_future_delight", "dye");
        recipes.add((IRecipe)new ShapelessOreRecipe(group, new ItemStack(output), new Object[]{input}).setRegistryName("farmers_future_delight", name));
    }

    private static ItemStack dyeStack(EnumDyeColor color) {
        if (color == EnumDyeColor.WHITE) {
            return new ItemStack(FFDItems.WHITE_DYE);
        }
        if (color == EnumDyeColor.BLACK) {
            return new ItemStack(FFDItems.BLACK_DYE);
        }
        if (color == EnumDyeColor.BLUE) {
            return new ItemStack(FFDItems.BLUE_DYE);
        }
        if (color == EnumDyeColor.BROWN) {
            return new ItemStack(FFDItems.BROWN_DYE);
        }
        return new ItemStack(Items.field_151100_aR, 1, color.func_176767_b());
    }

    static Ingredient dyeIngredient(EnumDyeColor color) {
        return Ingredient.func_193369_a((ItemStack[])new ItemStack[]{FFDRegistryEvents.dyeStack(color), FFDRegistryEvents.legacyDyeStack(color)});
    }

    private static ItemStack legacyDyeStack(EnumDyeColor color) {
        if (!FFDConfig.legacyDyeCompatibility) {
            return ItemStack.field_190927_a;
        }
        if (color == EnumDyeColor.WHITE) {
            return new ItemStack(Items.field_151100_aR, 1, color.func_176767_b());
        }
        if (color == EnumDyeColor.BLACK) {
            return new ItemStack(Items.field_151100_aR, 1, color.func_176767_b());
        }
        if (color == EnumDyeColor.BLUE) {
            return new ItemStack(Items.field_151100_aR, 1, color.func_176767_b());
        }
        if (color == EnumDyeColor.BROWN) {
            return new ItemStack(Items.field_151100_aR, 1, color.func_176767_b());
        }
        return ItemStack.field_190927_a;
    }

    private static void addBlackstoneRecipes(List<IRecipe> recipes) {
        ResourceLocation group = new ResourceLocation("farmers_future_delight", "blackstone");
        FFDRegistryEvents.addTwoByTwoRecipe(recipes, group, "polished_blackstone", FFDItems.BLACKSTONE, FFDItems.POLISHED_BLACKSTONE);
        FFDRegistryEvents.addTwoByTwoRecipe(recipes, group, "polished_blackstone_bricks", FFDItems.POLISHED_BLACKSTONE, FFDItems.POLISHED_BLACKSTONE_BRICKS);
        FFDRegistryEvents.addStoneFamilyRecipes(recipes, group, "blackstone", FFDItems.BLACKSTONE, FFDItems.BLACKSTONE_STAIRS, FFDItems.BLACKSTONE_SLAB, FFDItems.BLACKSTONE_WALL);
        FFDRegistryEvents.addStoneFamilyRecipes(recipes, group, "polished_blackstone", FFDItems.POLISHED_BLACKSTONE, FFDItems.POLISHED_BLACKSTONE_STAIRS, FFDItems.POLISHED_BLACKSTONE_SLAB, FFDItems.POLISHED_BLACKSTONE_WALL);
        FFDRegistryEvents.addStoneFamilyRecipes(recipes, group, "polished_blackstone_brick", FFDItems.POLISHED_BLACKSTONE_BRICKS, FFDItems.POLISHED_BLACKSTONE_BRICK_STAIRS, FFDItems.POLISHED_BLACKSTONE_BRICK_SLAB, FFDItems.POLISHED_BLACKSTONE_BRICK_WALL);
        if (FFDItems.isItemRegistered(FFDItems.CHISELED_POLISHED_BLACKSTONE) && !FFDItems.effectiveStack(FFDItems.POLISHED_BLACKSTONE_SLAB).func_190926_b()) {
            recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(FFDItems.CHISELED_POLISHED_BLACKSTONE, 1), new Object[]{"#", "#", Character.valueOf('#'), FFDItems.effectiveStack(FFDItems.POLISHED_BLACKSTONE_SLAB)}).setRegistryName("farmers_future_delight", "chiseled_polished_blackstone"));
        }
        if (FFDItems.isItemRegistered(FFDItems.POLISHED_BLACKSTONE_BUTTON) && !FFDItems.effectiveStack(FFDItems.POLISHED_BLACKSTONE).func_190926_b()) {
            recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(FFDItems.POLISHED_BLACKSTONE_BUTTON, 1), new Object[]{"#", Character.valueOf('#'), FFDItems.effectiveStack(FFDItems.POLISHED_BLACKSTONE)}).setRegistryName("farmers_future_delight", "polished_blackstone_button"));
        }
        if (FFDItems.isItemRegistered(FFDItems.POLISHED_BLACKSTONE_PRESSURE_PLATE) && !FFDItems.effectiveStack(FFDItems.POLISHED_BLACKSTONE).func_190926_b()) {
            recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(FFDItems.POLISHED_BLACKSTONE_PRESSURE_PLATE, 1), new Object[]{"##", Character.valueOf('#'), FFDItems.effectiveStack(FFDItems.POLISHED_BLACKSTONE)}).setRegistryName("farmers_future_delight", "polished_blackstone_pressure_plate"));
        }
    }

    private static void addBlackstoneVanillaRecipes(List<IRecipe> recipes) {
        ResourceLocation group = new ResourceLocation("farmers_future_delight", "blackstone");
        ItemStack material = FFDItems.effectiveStack(FFDItems.BLACKSTONE);
        if (material.func_190926_b()) {
            return;
        }
        recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(Items.field_151052_q), new Object[]{"#", "#", "S", Character.valueOf('#'), material, Character.valueOf('S'), "stickWood"}).setRegistryName("farmers_future_delight", "stone_sword_from_blackstone"));
        recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(Items.field_151050_s), new Object[]{"###", " S ", " S ", Character.valueOf('#'), material, Character.valueOf('S'), "stickWood"}).setRegistryName("farmers_future_delight", "stone_pickaxe_from_blackstone"));
        recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(Items.field_151049_t), new Object[]{"##", "#S", " S", Character.valueOf('#'), material, Character.valueOf('S'), "stickWood"}).setRegistryName("farmers_future_delight", "stone_axe_from_blackstone"));
        recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(Items.field_151051_r), new Object[]{"#", "S", "S", Character.valueOf('#'), material, Character.valueOf('S'), "stickWood"}).setRegistryName("farmers_future_delight", "stone_shovel_from_blackstone"));
        recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(Items.field_151018_J), new Object[]{"##", " S", " S", Character.valueOf('#'), material, Character.valueOf('S'), "stickWood"}).setRegistryName("farmers_future_delight", "stone_hoe_from_blackstone"));
        recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(Blocks.field_150460_al), new Object[]{"###", "# #", "###", Character.valueOf('#'), material}).setRegistryName("farmers_future_delight", "furnace_from_blackstone"));
        recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(Items.field_151067_bt), new Object[]{" B ", "###", Character.valueOf('#'), material, Character.valueOf('B'), Items.field_151072_bj}).setRegistryName("farmers_future_delight", "brewing_stand_from_blackstone"));
    }

    private static void addCherryRecipes(List<IRecipe> recipes) {
        FFDRegistryEvents.addSurfaceWoodRecipes(recipes, "cherry", FFDItems.CHERRY_PLANKS, FFDItems.CHERRY_LOG, FFDItems.CHERRY_WOOD, FFDItems.STRIPPED_CHERRY_LOG, FFDItems.STRIPPED_CHERRY_WOOD, FFDItems.CHERRY_SIGN, FFDItems.CHERRY_STAIRS, FFDItems.CHERRY_SLAB, FFDItems.CHERRY_FENCE, FFDItems.CHERRY_FENCE_GATE, FFDItems.CHERRY_DOOR, FFDItems.CHERRY_TRAPDOOR, FFDItems.CHERRY_BUTTON, FFDItems.CHERRY_PRESSURE_PLATE);
        recipes.add((IRecipe)new ShapelessOreRecipe(new ResourceLocation("farmers_future_delight", "cherry_wood"), new ItemStack(Items.field_151100_aR, 1, EnumDyeColor.PINK.func_176767_b()), new Object[]{FFDItems.PINK_PETALS}).setRegistryName("farmers_future_delight", "pink_dye_from_petals"));
    }

    private static void addMangroveRecipes(List<IRecipe> recipes) {
        FFDRegistryEvents.addSurfaceWoodRecipes(recipes, "mangrove", FFDItems.MANGROVE_PLANKS, FFDItems.MANGROVE_LOG, FFDItems.MANGROVE_WOOD, FFDItems.STRIPPED_MANGROVE_LOG, FFDItems.STRIPPED_MANGROVE_WOOD, FFDItems.MANGROVE_SIGN, FFDItems.MANGROVE_STAIRS, FFDItems.MANGROVE_SLAB, FFDItems.MANGROVE_FENCE, FFDItems.MANGROVE_FENCE_GATE, FFDItems.MANGROVE_DOOR, FFDItems.MANGROVE_TRAPDOOR, FFDItems.MANGROVE_BUTTON, FFDItems.MANGROVE_PRESSURE_PLATE);
        recipes.add((IRecipe)new ShapelessOreRecipe(null, new ItemStack(FFDItems.MUDDY_MANGROVE_ROOTS), new Object[]{FFDItems.MANGROVE_ROOTS, FFDItems.MUD}).setRegistryName("farmers_future_delight", "muddy_mangrove_roots"));
    }

    private static void addBoatRecipes(List<IRecipe> recipes) {
        ResourceLocation boatGroup = new ResourceLocation("farmers_future_delight", "boat");
        ResourceLocation chestGroup = new ResourceLocation("farmers_future_delight", "chest_boat");
        for (EntityFutureBoat.Wood wood : EntityFutureBoat.Wood.values()) {
            if (wood.legacyBoat == null) {
                Item planks = wood == EntityFutureBoat.Wood.MANGROVE ? FFDItems.MANGROVE_PLANKS : (wood == EntityFutureBoat.Wood.CHERRY ? FFDItems.CHERRY_PLANKS : FFDItems.BAMBOO_PLANKS);
                recipes.add((IRecipe)new ShapedOreRecipe(boatGroup, new ItemStack(wood.item(false)), new Object[]{"P P", "PPP", Character.valueOf('P'), planks}).setRegistryName("farmers_future_delight", wood.path(false)));
            }
            recipes.add((IRecipe)new ShapelessOreRecipe(chestGroup, new ItemStack(wood.item(true)), new Object[]{wood.item(false), Blocks.field_150486_ae}).setRegistryName("farmers_future_delight", wood.path(true)));
        }
    }

    private static void addBambooWoodRecipes(List<IRecipe> recipes) {
        ResourceLocation group = new ResourceLocation("farmers_future_delight", "bamboo_wood");
        ItemStack bamboo = FFDItems.effectiveStack(FFDItems.BAMBOO);
        if (!bamboo.func_190926_b()) {
            recipes.add((IRecipe)new ShapelessOreRecipe(group, new ItemStack(FFDItems.BAMBOO_BLOCK), new Object[]{bamboo, bamboo, bamboo, bamboo, bamboo, bamboo, bamboo, bamboo, bamboo}).setRegistryName("farmers_future_delight", "bamboo_block"));
        }
        FFDRegistryEvents.addShapelessConversion(recipes, group, FFDItems.BAMBOO_PLANKS, 2, new ItemStack(FFDItems.BAMBOO_BLOCK), "bamboo_planks");
        FFDRegistryEvents.addShapelessConversion(recipes, group, FFDItems.BAMBOO_PLANKS, 2, new ItemStack(FFDItems.STRIPPED_BAMBOO_BLOCK), "bamboo_planks_from_stripped_block");
        ItemStack planks = new ItemStack(FFDItems.BAMBOO_PLANKS);
        FFDRegistryEvents.addWoodShapeRecipes(recipes, group, "bamboo", planks, FFDItems.BAMBOO_STAIRS, FFDItems.BAMBOO_SLAB, FFDItems.BAMBOO_FENCE, FFDItems.BAMBOO_FENCE_GATE, FFDItems.BAMBOO_DOOR, FFDItems.BAMBOO_TRAPDOOR, FFDItems.BAMBOO_BUTTON, FFDItems.BAMBOO_PRESSURE_PLATE);
        recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(FFDItems.BAMBOO_SIGN, 3), new Object[]{"PPP", "PPP", " S ", Character.valueOf('P'), planks, Character.valueOf('S'), Items.field_151055_y}).setRegistryName("farmers_future_delight", "bamboo_sign"));
        recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(FFDItems.BAMBOO_MOSAIC), new Object[]{"S", "S", Character.valueOf('S'), FFDItems.BAMBOO_SLAB}).setRegistryName("farmers_future_delight", "bamboo_mosaic"));
        ItemStack mosaic = new ItemStack(FFDItems.BAMBOO_MOSAIC);
        recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(FFDItems.BAMBOO_MOSAIC_STAIRS, 4), new Object[]{"M  ", "MM ", "MMM", Character.valueOf('M'), mosaic}).setRegistryName("farmers_future_delight", "bamboo_mosaic_stairs"));
        recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(FFDItems.BAMBOO_MOSAIC_SLAB, 6), new Object[]{"MMM", Character.valueOf('M'), mosaic}).setRegistryName("farmers_future_delight", "bamboo_mosaic_slab"));
    }

    private static void addSurfaceWoodRecipes(List<IRecipe> recipes, String name, Item plankItem, Item log, Item wood, Item strippedLog, Item strippedWood, Item sign, Item stairs, Item slab, Item fence, Item gate, Item door, Item trapdoor, Item button, Item pressurePlate) {
        ResourceLocation group = new ResourceLocation("farmers_future_delight", name + "_wood");
        ItemStack planks = new ItemStack(plankItem);
        FFDRegistryEvents.addWoodShapeRecipes(recipes, group, name, planks, stairs, slab, fence, gate, door, trapdoor, button, pressurePlate);
        recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(sign, 3), new Object[]{"PPP", "PPP", " S ", Character.valueOf('P'), planks, Character.valueOf('S'), Items.field_151055_y}).setRegistryName("farmers_future_delight", name + "_sign"));
        FFDRegistryEvents.addShapelessConversion(recipes, group, plankItem, 4, new ItemStack(log), name + "_planks_from_log");
        FFDRegistryEvents.addShapelessConversion(recipes, group, plankItem, 4, new ItemStack(wood), name + "_planks_from_wood");
        FFDRegistryEvents.addShapelessConversion(recipes, group, plankItem, 4, new ItemStack(strippedLog), name + "_planks_from_stripped_log");
        FFDRegistryEvents.addShapelessConversion(recipes, group, plankItem, 4, new ItemStack(strippedWood), name + "_planks_from_stripped_wood");
        recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(wood, 3), new Object[]{"LL", "LL", Character.valueOf('L'), log}).setRegistryName("farmers_future_delight", name + "_wood"));
        recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(strippedWood, 3), new Object[]{"LL", "LL", Character.valueOf('L'), strippedLog}).setRegistryName("farmers_future_delight", "stripped_" + name + "_wood"));
    }

    private static void addMudRecipes(List<IRecipe> recipes) {
        ResourceLocation group = new ResourceLocation("farmers_future_delight", "mud_bricks");
        recipes.add((IRecipe)new ShapelessOreRecipe(group, new ItemStack(FFDItems.PACKED_MUD), new Object[]{FFDItems.MUD, Items.field_151015_O}).setRegistryName("farmers_future_delight", "packed_mud"));
        FFDRegistryEvents.addTwoByTwoRecipe(recipes, group, "mud_bricks", FFDItems.PACKED_MUD, FFDItems.MUD_BRICKS);
        FFDRegistryEvents.addStoneFamilyRecipes(recipes, group, "mud_brick", FFDItems.MUD_BRICKS, FFDItems.MUD_BRICK_STAIRS, FFDItems.MUD_BRICK_SLAB, FFDItems.MUD_BRICK_WALL);
    }

    private static void addQuartzBricksRecipes(List<IRecipe> recipes) {
        ItemStack output = FFDItems.effectiveStack(FFDItems.QUARTZ_BRICKS, 4);
        if (output.func_190926_b()) {
            return;
        }
        ResourceLocation group = new ResourceLocation("farmers_future_delight", "quartz_bricks");
        recipes.add((IRecipe)new ShapedOreRecipe(group, output, new Object[]{"##", "##", Character.valueOf('#'), new ItemStack(Blocks.field_150371_ca)}).setRegistryName("farmers_future_delight", "quartz_bricks"));
    }

    private static void addDeepslateRecipes(List<IRecipe> recipes) {
        ResourceLocation group = new ResourceLocation("farmers_future_delight", "deepslate");
        FFDRegistryEvents.addTwoByTwoRecipe(recipes, group, "polished_deepslate", FFDItems.COBBLED_DEEPSLATE, FFDItems.POLISHED_DEEPSLATE);
        FFDRegistryEvents.addTwoByTwoRecipe(recipes, group, "deepslate_bricks", FFDItems.POLISHED_DEEPSLATE, FFDItems.DEEPSLATE_BRICKS);
        FFDRegistryEvents.addTwoByTwoRecipe(recipes, group, "deepslate_tiles", FFDItems.DEEPSLATE_BRICKS, FFDItems.DEEPSLATE_TILES);
        ItemStack cobbledSlab = FFDItems.effectiveStack(FFDItems.COBBLED_DEEPSLATE_SLAB);
        if (FFDItems.isItemRegistered(FFDItems.CHISELED_DEEPSLATE) && !cobbledSlab.func_190926_b()) {
            recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(FFDItems.CHISELED_DEEPSLATE), new Object[]{"S", "S", Character.valueOf('S'), cobbledSlab}).setRegistryName("farmers_future_delight", "chiseled_deepslate"));
        }
        FFDRegistryEvents.addStoneFamilyRecipes(recipes, group, "cobbled_deepslate", FFDItems.COBBLED_DEEPSLATE, FFDItems.COBBLED_DEEPSLATE_STAIRS, FFDItems.COBBLED_DEEPSLATE_SLAB, FFDItems.COBBLED_DEEPSLATE_WALL);
        FFDRegistryEvents.addStoneFamilyRecipes(recipes, group, "polished_deepslate", FFDItems.POLISHED_DEEPSLATE, FFDItems.POLISHED_DEEPSLATE_STAIRS, FFDItems.POLISHED_DEEPSLATE_SLAB, FFDItems.POLISHED_DEEPSLATE_WALL);
        FFDRegistryEvents.addStoneFamilyRecipes(recipes, group, "deepslate_brick", FFDItems.DEEPSLATE_BRICKS, FFDItems.DEEPSLATE_BRICK_STAIRS, FFDItems.DEEPSLATE_BRICK_SLAB, FFDItems.DEEPSLATE_BRICK_WALL);
        FFDRegistryEvents.addStoneFamilyRecipes(recipes, group, "deepslate_tile", FFDItems.DEEPSLATE_TILES, FFDItems.DEEPSLATE_TILE_STAIRS, FFDItems.DEEPSLATE_TILE_SLAB, FFDItems.DEEPSLATE_TILE_WALL);
    }

    private static void addTwoByTwoRecipe(List<IRecipe> recipes, ResourceLocation group, String name, Item input, Item output) {
        ItemStack effectiveInput = FFDItems.effectiveStack(input);
        if (FFDItems.isItemRegistered(output) && !effectiveInput.func_190926_b()) {
            recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(output, 4), new Object[]{"##", "##", Character.valueOf('#'), effectiveInput}).setRegistryName("farmers_future_delight", name));
        }
    }

    private static void addStoneFamilyRecipes(List<IRecipe> recipes, ResourceLocation group, String name, Item material, Item stairs, Item slab, Item wall) {
        ItemStack effectiveMaterial = FFDItems.effectiveStack(material);
        if (effectiveMaterial.func_190926_b()) {
            return;
        }
        if (FFDItems.isItemRegistered(stairs)) {
            recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(stairs, 4), new Object[]{"#  ", "## ", "###", Character.valueOf('#'), effectiveMaterial}).setRegistryName("farmers_future_delight", name + "_stairs"));
        }
        if (FFDItems.isItemRegistered(slab)) {
            recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(slab, 6), new Object[]{"###", Character.valueOf('#'), effectiveMaterial}).setRegistryName("farmers_future_delight", name + "_slab"));
        }
        if (FFDItems.isItemRegistered(wall)) {
            recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(wall, 6), new Object[]{"###", "###", Character.valueOf('#'), effectiveMaterial}).setRegistryName("farmers_future_delight", name + "_wall"));
        }
    }

    private static void addRawMaterialRecipes(List<IRecipe> recipes, boolean copperOnly) {
        ResourceLocation group = new ResourceLocation("farmers_future_delight", "raw_materials");
        for (int i = 0; i < FFDRawOres.NAMES.length; ++i) {
            if (FFDRawOres.isCopper(FFDRawOres.NAMES[i]) != copperOnly) continue;
            Item raw = FFDItems.RAW_ORE_ITEMS[i];
            Item block = FFDItems.RAW_ORE_BLOCK_ITEMS[i];
            ItemStack effectiveRaw = FFDItems.effectiveStack(raw);
            ItemStack effectiveBlock = FFDItems.effectiveStack(block);
            if (FFDItems.isItemRegistered(block) && !effectiveRaw.func_190926_b()) {
                recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(block), new Object[]{"###", "###", "###", Character.valueOf('#'), effectiveRaw}).setRegistryName("farmers_future_delight", FFDRawOres.rawBlockName(FFDRawOres.NAMES[i])));
            }
            if (!FFDItems.isItemRegistered(raw) || effectiveBlock.func_190926_b()) continue;
            recipes.add((IRecipe)new ShapelessOreRecipe(group, new ItemStack(raw, 9), new Object[]{effectiveBlock}).setRegistryName("farmers_future_delight", FFDRawOres.rawItemName(FFDRawOres.NAMES[i])));
        }
    }

    private static void addCustomRawMaterialRecipes(List<IRecipe> recipes) {
        ResourceLocation group = new ResourceLocation("farmers_future_delight", "custom_raw_materials");
        for (FFDCustomRawOres.Entry entry : FFDCustomRawOres.entries()) {
            ItemStack raw = entry.rawStack();
            ItemStack block = entry.blockStack();
            if (raw.func_190926_b() || block.func_190926_b()) continue;
            recipes.add((IRecipe)new ShapedOreRecipe(group, block.func_77946_l(), new Object[]{"###", "###", "###", Character.valueOf('#'), raw.func_77946_l()}).setRegistryName("farmers_future_delight", "custom_raw_" + entry.material() + "_block"));
            recipes.add((IRecipe)new ShapelessOreRecipe(group, FFDRegistryEvents.copyWithCount(raw, 9), new Object[]{block.func_77946_l()}).setRegistryName("farmers_future_delight", "custom_raw_" + entry.material()));
        }
    }

    private static ItemStack copyWithCount(ItemStack stack, int count) {
        ItemStack copy = stack.func_77946_l();
        copy.func_190920_e(count);
        return copy;
    }

    private static void registerCustomRawOreDictionary() {
        for (FFDCustomRawOres.Entry entry : FFDCustomRawOres.entries()) {
            ItemStack raw = entry.rawStack();
            ItemStack block = entry.blockStack();
            if (!raw.func_190926_b()) {
                OreDictionary.registerOre((String)entry.rawOreName(), (ItemStack)raw);
            }
            if (block.func_190926_b()) continue;
            OreDictionary.registerOre((String)entry.rawBlockOreName(), (ItemStack)block);
        }
    }

    private static void addRawOreBlocks(List<Block> blocks, boolean copperOnly) {
        for (int i = 0; i < FFDRawOres.NAMES.length; ++i) {
            String material = FFDRawOres.NAMES[i];
            if (!FFDItems.isRawOreMaterialEnabled(material) || FFDRawOres.isCopper(material) != copperOnly || !copperOnly && !FFDRawOreOreDictionaryCompat.hasSourceOre(material)) continue;
            blocks.add(FFDBlocks.RAW_ORE_BLOCKS[i]);
        }
    }

    private static void addRawOreItems(List<Item> items, boolean copperOnly) {
        for (int i = 0; i < FFDRawOres.NAMES.length; ++i) {
            String material = FFDRawOres.NAMES[i];
            if (!FFDItems.isRawOreMaterialEnabled(material) || FFDRawOres.isCopper(material) != copperOnly || !copperOnly && !FFDRawOreOreDictionaryCompat.hasSourceOre(material)) continue;
            items.add(FFDItems.RAW_ORE_ITEMS[i]);
            items.add(FFDItems.RAW_ORE_BLOCK_ITEMS[i]);
        }
    }

    private static void registerRawOreDictionary(boolean copperOnly) {
        for (int i = 0; i < FFDRawOres.NAMES.length; ++i) {
            if (FFDRawOres.isCopper(FFDRawOres.NAMES[i]) != copperOnly) continue;
            if (FFDItems.isItemRegistered(FFDItems.RAW_ORE_ITEMS[i])) {
                FFDRegistryEvents.registerOre(FFDRawOres.rawOreName(FFDRawOres.NAMES[i]), FFDItems.RAW_ORE_ITEMS[i]);
            }
            if (!FFDItems.isItemRegistered(FFDItems.RAW_ORE_BLOCK_ITEMS[i])) continue;
            FFDRegistryEvents.registerOre(FFDRawOres.rawBlockOreName(FFDRawOres.NAMES[i]), FFDItems.RAW_ORE_BLOCK_ITEMS[i]);
        }
    }

    private static void addCopperRecipes(List<IRecipe> recipes) {
        ResourceLocation group = new ResourceLocation("farmers_future_delight", "copper");
        if (FFDItems.isItemRegistered(FFDItems.COPPER_BLOCK)) {
            recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(FFDItems.COPPER_BLOCK), new Object[]{"###", "###", "###", Character.valueOf('#'), "ingotCopper"}).setRegistryName("farmers_future_delight", "copper_block"));
        }
        ItemStack copperBlock = FFDItems.effectiveStack(FFDItems.COPPER_BLOCK);
        ItemStack waxedCopperBlock = FFDItems.effectiveStack(FFDItems.WAXED_COPPER_BLOCK_ITEMS[0]);
        if (FFDItems.isItemRegistered(FFDItems.COPPER_INGOT) && !copperBlock.func_190926_b()) {
            recipes.add((IRecipe)new ShapelessOreRecipe(group, new ItemStack(FFDItems.COPPER_INGOT, 9), new Object[]{copperBlock}).setRegistryName("farmers_future_delight", "copper_ingot"));
        }
        if (FFDItems.isItemRegistered(FFDItems.COPPER_INGOT) && !waxedCopperBlock.func_190926_b()) {
            recipes.add((IRecipe)new ShapelessOreRecipe(group, new ItemStack(FFDItems.COPPER_INGOT, 9), new Object[]{waxedCopperBlock}).setRegistryName("farmers_future_delight", "copper_ingot_from_waxed_copper_block"));
        }
        for (int i = 0; i < FFDItems.COPPER_BLOCK_ITEMS.length; ++i) {
            FFDRegistryEvents.addCutCopperRecipes(recipes, group, FFDItems.COPPER_BLOCK_ITEMS[i], FFDItems.CUT_COPPER_ITEMS[i], FFDItems.CUT_COPPER_STAIR_ITEMS[i], FFDItems.CUT_COPPER_SLAB_ITEMS[i]);
            FFDRegistryEvents.addCutCopperRecipes(recipes, group, FFDItems.WAXED_COPPER_BLOCK_ITEMS[i], FFDItems.WAXED_CUT_COPPER_ITEMS[i], FFDItems.WAXED_CUT_COPPER_STAIR_ITEMS[i], FFDItems.WAXED_CUT_COPPER_SLAB_ITEMS[i]);
        }
        if (FFDItems.isItemRegistered(FFDItems.LIGHTNING_ROD)) {
            recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(FFDItems.LIGHTNING_ROD), new Object[]{"#", "#", "#", Character.valueOf('#'), "ingotCopper"}).setRegistryName("farmers_future_delight", "lightning_rod"));
        }
        if (FFDItems.isItemRegistered(FFDItems.SPYGLASS)) {
            recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(FFDItems.SPYGLASS), new Object[]{" A ", " C ", " C ", Character.valueOf('A'), "gemAmethyst", Character.valueOf('C'), "ingotCopper"}).setRegistryName("farmers_future_delight", "spyglass"));
        }
        if (FFDCompat.hasCompatibleHoneycomb()) {
            FFDRegistryEvents.addWaxingRecipes(recipes, group, FFDItems.COPPER_BLOCK_ITEMS, FFDItems.WAXED_COPPER_BLOCK_ITEMS);
            FFDRegistryEvents.addWaxingRecipes(recipes, group, FFDItems.CUT_COPPER_ITEMS, FFDItems.WAXED_CUT_COPPER_ITEMS);
            FFDRegistryEvents.addWaxingRecipes(recipes, group, FFDItems.CUT_COPPER_STAIR_ITEMS, FFDItems.WAXED_CUT_COPPER_STAIR_ITEMS);
            FFDRegistryEvents.addWaxingRecipes(recipes, group, FFDItems.CUT_COPPER_SLAB_ITEMS, FFDItems.WAXED_CUT_COPPER_SLAB_ITEMS);
            FFDRegistryEvents.addWaxingRecipes(recipes, group, FFDItems.LIGHTNING_ROD_ITEMS, FFDItems.WAXED_LIGHTNING_ROD_ITEMS);
        }
    }

    private static void addCutCopperRecipes(List<IRecipe> recipes, ResourceLocation group, Item block, Item cut, Item stairs, Item slab) {
        ItemStack effectiveBlock = FFDItems.effectiveStack(block);
        ItemStack effectiveCut = FFDItems.effectiveStack(cut);
        if (FFDItems.isItemRegistered(cut) && !effectiveBlock.func_190926_b()) {
            recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(cut, 4), new Object[]{"##", "##", Character.valueOf('#'), effectiveBlock}).setRegistryName("farmers_future_delight", cut.getRegistryName().func_110623_a()));
        }
        if (FFDItems.isItemRegistered(stairs) && !effectiveCut.func_190926_b()) {
            recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(stairs, 4), new Object[]{"#  ", "## ", "###", Character.valueOf('#'), effectiveCut}).setRegistryName("farmers_future_delight", stairs.getRegistryName().func_110623_a()));
        }
        if (FFDItems.isItemRegistered(slab) && !effectiveCut.func_190926_b()) {
            recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(slab, 6), new Object[]{"###", Character.valueOf('#'), effectiveCut}).setRegistryName("farmers_future_delight", slab.getRegistryName().func_110623_a()));
        }
    }

    private static void addWaxingRecipes(List<IRecipe> recipes, ResourceLocation group, Item[] unwaxed, Item[] waxed) {
        for (int i = 0; i < unwaxed.length; ++i) {
            ItemStack effectiveUnwaxed = FFDItems.effectiveStack(unwaxed[i]);
            if (!FFDItems.isItemRegistered(waxed[i]) || effectiveUnwaxed.func_190926_b()) continue;
            recipes.add((IRecipe)new ShapelessOreRecipe(group, new ItemStack(waxed[i]), new Object[]{effectiveUnwaxed, "ffdHoneycomb"}).setRegistryName("farmers_future_delight", waxed[i].getRegistryName().func_110623_a() + "_from_honeycomb"));
        }
    }

    private static void addNetherWoodRecipes(List<IRecipe> recipes, String prefix, Item stem, Item strippedStem, Item hyphae, Item strippedHyphae, Item planks, Item stairs, Item slab, Item fence, Item fenceGate, Item door, Item trapdoor, Item button, Item pressurePlate) {
        Item sign;
        ResourceLocation group = new ResourceLocation("farmers_future_delight", prefix + "_wood");
        ItemStack stemStack = FFDItems.effectiveStack(stem);
        ItemStack strippedStemStack = FFDItems.effectiveStack(strippedStem);
        ItemStack hyphaeStack = FFDItems.effectiveStack(hyphae);
        ItemStack strippedHyphaeStack = FFDItems.effectiveStack(strippedHyphae);
        ItemStack plankStack = FFDItems.effectiveStack(planks);
        if (FFDItems.isItemRegistered(planks)) {
            FFDRegistryEvents.addShapelessConversion(recipes, group, planks, 4, stemStack, prefix + "_planks_from_stem");
            FFDRegistryEvents.addShapelessConversion(recipes, group, planks, 4, strippedStemStack, prefix + "_planks_from_stripped_stem");
            FFDRegistryEvents.addShapelessConversion(recipes, group, planks, 4, hyphaeStack, prefix + "_planks_from_hyphae");
            FFDRegistryEvents.addShapelessConversion(recipes, group, planks, 4, strippedHyphaeStack, prefix + "_planks_from_stripped_hyphae");
        }
        if (FFDItems.isItemRegistered(hyphae) && !stemStack.func_190926_b()) {
            recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(hyphae, 3), new Object[]{"SS", "SS", Character.valueOf('S'), stemStack}).setRegistryName("farmers_future_delight", prefix + "_hyphae"));
        }
        if (FFDItems.isItemRegistered(strippedHyphae) && !strippedStemStack.func_190926_b()) {
            recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(strippedHyphae, 3), new Object[]{"SS", "SS", Character.valueOf('S'), strippedStemStack}).setRegistryName("farmers_future_delight", "stripped_" + prefix + "_hyphae"));
        }
        if (plankStack.func_190926_b()) {
            return;
        }
        recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(Items.field_151055_y, 4), new Object[]{"P", "P", Character.valueOf('P'), plankStack}).setRegistryName("farmers_future_delight", prefix + "_sticks"));
        FFDRegistryEvents.addWoodShapeRecipes(recipes, group, prefix, plankStack, stairs, slab, fence, fenceGate, door, trapdoor, button, pressurePlate);
        Item item = sign = "crimson".equals(prefix) ? FFDItems.CRIMSON_SIGN : FFDItems.WARPED_SIGN;
        if (FFDItems.isItemRegistered(sign)) {
            recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(sign, 3), new Object[]{"PPP", "PPP", " S ", Character.valueOf('P'), plankStack, Character.valueOf('S'), Items.field_151055_y}).setRegistryName("farmers_future_delight", prefix + "_sign"));
        }
    }

    private static void addShapelessConversion(List<IRecipe> recipes, ResourceLocation group, Item output, int count, ItemStack input, String name) {
        if (!input.func_190926_b()) {
            recipes.add((IRecipe)new ShapelessOreRecipe(group, new ItemStack(output, count), new Object[]{input}).setRegistryName("farmers_future_delight", name));
        }
    }

    private static void addWoodShapeRecipes(List<IRecipe> recipes, ResourceLocation group, String prefix, ItemStack planks, Item stairs, Item slab, Item fence, Item fenceGate, Item door, Item trapdoor, Item button, Item pressurePlate) {
        if (FFDItems.isItemRegistered(stairs)) {
            recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(stairs, 4), new Object[]{"P  ", "PP ", "PPP", Character.valueOf('P'), planks}).setRegistryName("farmers_future_delight", prefix + "_stairs"));
        }
        if (FFDItems.isItemRegistered(slab)) {
            recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(slab, 6), new Object[]{"PPP", Character.valueOf('P'), planks}).setRegistryName("farmers_future_delight", prefix + "_slab"));
        }
        if (FFDItems.isItemRegistered(fence)) {
            recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(fence, 3), new Object[]{"PSP", "PSP", Character.valueOf('P'), planks, Character.valueOf('S'), Items.field_151055_y}).setRegistryName("farmers_future_delight", prefix + "_fence"));
        }
        if (FFDItems.isItemRegistered(fenceGate)) {
            recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(fenceGate), new Object[]{"SPS", "SPS", Character.valueOf('P'), planks, Character.valueOf('S'), Items.field_151055_y}).setRegistryName("farmers_future_delight", prefix + "_fence_gate"));
        }
        if (FFDItems.isItemRegistered(door)) {
            recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(door, 3), new Object[]{"PP", "PP", "PP", Character.valueOf('P'), planks}).setRegistryName("farmers_future_delight", prefix + "_door"));
        }
        if (FFDItems.isItemRegistered(trapdoor)) {
            recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(trapdoor, 2), new Object[]{"PPP", "PPP", Character.valueOf('P'), planks}).setRegistryName("farmers_future_delight", prefix + "_trapdoor"));
        }
        if (FFDItems.isItemRegistered(button)) {
            recipes.add((IRecipe)new ShapelessOreRecipe(group, new ItemStack(button), new Object[]{planks}).setRegistryName("farmers_future_delight", prefix + "_button"));
        }
        if (FFDItems.isItemRegistered(pressurePlate)) {
            recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(pressurePlate), new Object[]{"PP", Character.valueOf('P'), planks}).setRegistryName("farmers_future_delight", prefix + "_pressure_plate"));
        }
    }
}

