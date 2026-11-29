/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterables
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockSlab
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.item.EnumDyeColor
 *  net.minecraft.item.Item
 *  net.minecraft.item.Item$ToolMaterial
 *  net.minecraft.item.ItemArmor$ArmorMaterial
 *  net.minecraft.item.ItemBlock
 *  net.minecraft.item.ItemDoor
 *  net.minecraft.item.ItemSeeds
 *  net.minecraft.item.ItemSlab
 *  net.minecraft.item.ItemStack
 *  net.minecraft.tileentity.BannerPattern
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraftforge.common.util.EnumHelper
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 */
package xy177.farmersfuturedelight.common.registry;

import com.google.common.collect.Iterables;
import java.util.Arrays;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.stream.Stream;
import net.minecraft.block.Block;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemDoor;
import net.minecraft.item.ItemSeeds;
import net.minecraft.item.ItemSlab;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.BannerPattern;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import xy177.farmersfuturedelight.common.FFDCompat;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.block.BlockCandle;
import xy177.farmersfuturedelight.common.block.BlockCoralPlant;
import xy177.farmersfuturedelight.common.block.BlockCoralWallFan;
import xy177.farmersfuturedelight.common.block.BlockNetherVine;
import xy177.farmersfuturedelight.common.block.BlockSurfaceLog;
import xy177.farmersfuturedelight.common.block.BlockSurfacePlanks;
import xy177.farmersfuturedelight.common.block.BlockWoodStandingSign;
import xy177.farmersfuturedelight.common.block.BlockWoodWallSign;
import xy177.farmersfuturedelight.common.item.ItemAxolotlBucket;
import xy177.farmersfuturedelight.common.item.ItemBannerPattern;
import xy177.farmersfuturedelight.common.item.ItemBigDripleaf;
import xy177.farmersfuturedelight.common.item.ItemBlockDriedKelp;
import xy177.farmersfuturedelight.common.item.ItemBrush;
import xy177.farmersfuturedelight.common.item.ItemBundle;
import xy177.farmersfuturedelight.common.item.ItemCandle;
import xy177.farmersfuturedelight.common.item.ItemCoralFan;
import xy177.farmersfuturedelight.common.item.ItemCrossbow;
import xy177.farmersfuturedelight.common.item.ItemDecoratedPot;
import xy177.farmersfuturedelight.common.item.ItemDiscFragment;
import xy177.farmersfuturedelight.common.item.ItemDriedKelp;
import xy177.farmersfuturedelight.common.item.ItemFishBucket;
import xy177.farmersfuturedelight.common.item.ItemFutureBoat;
import xy177.farmersfuturedelight.common.item.ItemGlowBerries;
import xy177.farmersfuturedelight.common.item.ItemGlowInkSac;
import xy177.farmersfuturedelight.common.item.ItemGlowItemFrame;
import xy177.farmersfuturedelight.common.item.ItemGoatHorn;
import xy177.farmersfuturedelight.common.item.ItemHangingRoots;
import xy177.farmersfuturedelight.common.item.ItemHangingSign;
import xy177.farmersfuturedelight.common.item.ItemHeartOfTheSea;
import xy177.farmersfuturedelight.common.item.ItemHoneyBottle;
import xy177.farmersfuturedelight.common.item.ItemHoneycomb;
import xy177.farmersfuturedelight.common.item.ItemKelp;
import xy177.farmersfuturedelight.common.item.ItemLeatherHorseArmor;
import xy177.farmersfuturedelight.common.item.ItemLightBlock;
import xy177.farmersfuturedelight.common.item.ItemModernDye;
import xy177.farmersfuturedelight.common.item.ItemMusicDisc;
import xy177.farmersfuturedelight.common.item.ItemNetherPlant;
import xy177.farmersfuturedelight.common.item.ItemNetherVine;
import xy177.farmersfuturedelight.common.item.ItemNetheriteArmor;
import xy177.farmersfuturedelight.common.item.ItemNetheriteAxe;
import xy177.farmersfuturedelight.common.item.ItemNetheriteBlock;
import xy177.farmersfuturedelight.common.item.ItemNetheriteComponent;
import xy177.farmersfuturedelight.common.item.ItemNetheriteHoe;
import xy177.farmersfuturedelight.common.item.ItemNetheriteHorseArmor;
import xy177.farmersfuturedelight.common.item.ItemNetheritePickaxe;
import xy177.farmersfuturedelight.common.item.ItemNetheriteShovel;
import xy177.farmersfuturedelight.common.item.ItemNetheriteSword;
import xy177.farmersfuturedelight.common.item.ItemPiglinHead;
import xy177.farmersfuturedelight.common.item.ItemPinkPetals;
import xy177.farmersfuturedelight.common.item.ItemPowderSnowBucket;
import xy177.farmersfuturedelight.common.item.ItemScaffolding;
import xy177.farmersfuturedelight.common.item.ItemSeaPickle;
import xy177.farmersfuturedelight.common.item.ItemSeagrass;
import xy177.farmersfuturedelight.common.item.ItemSmallDripleaf;
import xy177.farmersfuturedelight.common.item.ItemSpyglass;
import xy177.farmersfuturedelight.common.item.ItemSuspiciousStew;
import xy177.farmersfuturedelight.common.item.ItemSweetBerries;
import xy177.farmersfuturedelight.common.item.ItemTrident;
import xy177.farmersfuturedelight.common.item.ItemTurtleEgg;
import xy177.farmersfuturedelight.common.item.ItemTurtleHelmet;
import xy177.farmersfuturedelight.common.item.ItemVanillaSpawnEgg;
import xy177.farmersfuturedelight.common.item.ItemWarpedFungusOnAStick;
import xy177.farmersfuturedelight.common.item.ItemWoodSign;
import xy177.farmersfuturedelight.common.registry.FFDBannerPatterns;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDRawOres;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.registry.FFDStoneDecor;

public final class FFDItems {
    private static final Map<Item, Block> LOCAL_ITEM_BLOCKS = new IdentityHashMap<Item, Block>();
    private static final Map<ResourceLocation, Block> LOCAL_BLOCKS_BY_NAME = new HashMap<ResourceLocation, Block>();
    private static final Map<ResourceLocation, Item> LOCAL_BLOCK_ITEMS_BY_NAME = new HashMap<ResourceLocation, Item>();
    public static final ItemArmor.ArmorMaterial TURTLE_SCUTE_ARMOR = EnumHelper.addArmorMaterial((String)"turtle_scute", (String)"farmers_future_delight:turtle_scute", (int)25, (int[])new int[]{2, 5, 6, 2}, (int)9, (SoundEvent)FFDSounds.TURTLE_ARMOR_EQUIP, (float)0.0f);
    public static final Item.ToolMaterial NETHERITE_TOOL_MATERIAL = EnumHelper.addToolMaterial((String)"FFD_NETHERITE", (int)4, (int)2031, (float)9.0f, (float)4.0f, (int)15);
    public static final ItemArmor.ArmorMaterial NETHERITE_ARMOR_MATERIAL = EnumHelper.addArmorMaterial((String)"FFD_NETHERITE", (String)"farmers_future_delight:netherite", (int)37, (int[])new int[]{3, 6, 8, 3}, (int)15, (SoundEvent)FFDSounds.NETHERITE_ARMOR_EQUIP, (float)3.0f);
    public static final Item BUNDLE = ((Item)new ItemBundle().setRegistryName("farmers_future_delight", "bundle")).func_77655_b("farmers_future_delight.bundle").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
    public static final Item SWEET_BERRIES = ((Item)new ItemSweetBerries().setRegistryName("farmers_future_delight", "sweet_berries")).func_77655_b("farmers_future_delight.sweet_berries").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
    public static final Item SUSPICIOUS_STEW = ((Item)new ItemSuspiciousStew().setRegistryName("farmers_future_delight", "suspicious_stew")).func_77655_b("farmers_future_delight.suspicious_stew");
    public static final Item LEATHER_HORSE_ARMOR = ((Item)new ItemLeatherHorseArmor().setRegistryName("farmers_future_delight", "leather_horse_armor")).func_77655_b("farmers_future_delight.leather_horse_armor");
    public static final Item ANCIENT_DEBRIS = FFDItems.netheriteBlockItem(FFDBlocks.ANCIENT_DEBRIS);
    public static final Item NETHERITE_BLOCK = FFDItems.netheriteBlockItem(FFDBlocks.NETHERITE_BLOCK);
    public static final Item NETHERITE_SCRAP = FFDItems.netheriteComponent("netherite_scrap");
    public static final Item NETHERITE_INGOT = FFDItems.netheriteComponent("netherite_ingot");
    public static final Item NETHERITE_UPGRADE_SMITHING_TEMPLATE = FFDItems.netheriteComponent("netherite_upgrade_smithing_template");
    public static final Item NETHERITE_SWORD = FFDItems.netheriteGear((Item)new ItemNetheriteSword(NETHERITE_TOOL_MATERIAL), "netherite_sword");
    public static final Item NETHERITE_PICKAXE = FFDItems.netheriteGear((Item)new ItemNetheritePickaxe(NETHERITE_TOOL_MATERIAL), "netherite_pickaxe");
    public static final Item NETHERITE_AXE = FFDItems.netheriteGear((Item)new ItemNetheriteAxe(NETHERITE_TOOL_MATERIAL), "netherite_axe");
    public static final Item NETHERITE_SHOVEL = FFDItems.netheriteGear((Item)new ItemNetheriteShovel(NETHERITE_TOOL_MATERIAL), "netherite_shovel");
    public static final Item NETHERITE_HOE = FFDItems.netheriteGear((Item)new ItemNetheriteHoe(NETHERITE_TOOL_MATERIAL), "netherite_hoe");
    public static final Item NETHERITE_HELMET = FFDItems.netheriteArmor(EntityEquipmentSlot.HEAD, "netherite_helmet");
    public static final Item NETHERITE_CHESTPLATE = FFDItems.netheriteArmor(EntityEquipmentSlot.CHEST, "netherite_chestplate");
    public static final Item NETHERITE_LEGGINGS = FFDItems.netheriteArmor(EntityEquipmentSlot.LEGS, "netherite_leggings");
    public static final Item NETHERITE_BOOTS = FFDItems.netheriteArmor(EntityEquipmentSlot.FEET, "netherite_boots");
    public static final Item NETHERITE_HORSE_ARMOR = FFDItems.netheriteGear(new ItemNetheriteHorseArmor(), "netherite_horse_armor");
    public static final Item[] NETHERITE_ITEMS = new Item[]{ANCIENT_DEBRIS, NETHERITE_BLOCK, NETHERITE_SCRAP, NETHERITE_INGOT, NETHERITE_UPGRADE_SMITHING_TEMPLATE, NETHERITE_SWORD, NETHERITE_PICKAXE, NETHERITE_AXE, NETHERITE_SHOVEL, NETHERITE_HOE, NETHERITE_HELMET, NETHERITE_CHESTPLATE, NETHERITE_LEGGINGS, NETHERITE_BOOTS, NETHERITE_HORSE_ARMOR};
    public static final Item MOSS_BLOCK;
    public static final Item MOSS_CARPET;
    public static final Item GLOW_BERRIES;
    public static final Item AZALEA;
    public static final Item FLOWERING_AZALEA;
    public static final Item AZALEA_LEAVES;
    public static final Item FLOWERING_AZALEA_LEAVES;
    public static final Item SMALL_DRIPLEAF;
    public static final Item BIG_DRIPLEAF;
    public static final Item ROOTED_DIRT;
    public static final Item HANGING_ROOTS;
    public static final Item SPORE_BLOSSOM;
    public static final Item GLOW_LICHEN;
    public static final Item GLOW_INK_SAC;
    public static final Item GLOW_ITEM_FRAME;
    public static final Item PHANTOM_MEMBRANE;
    public static final Item MUSIC_DISC_OTHERSIDE;
    public static final Item MUSIC_DISC_5;
    public static final Item MUSIC_DISC_RELIC;
    public static final Item DISC_FRAGMENT_5;
    public static final Item MUSIC_DISC_PIGSTEP;
    public static final Item AMETHYST_BLOCK;
    public static final Item BUDDING_AMETHYST;
    public static final Item SMALL_AMETHYST_BUD;
    public static final Item MEDIUM_AMETHYST_BUD;
    public static final Item LARGE_AMETHYST_BUD;
    public static final Item AMETHYST_CLUSTER;
    public static final Item CALCITE;
    public static final Item BASALT;
    public static final Item POLISHED_BASALT;
    public static final Item NETHER_GOLD_ORE;
    public static final Item SMOOTH_BASALT;
    public static final Item TINTED_GLASS;
    public static final Item DRIPSTONE_BLOCK;
    public static final Item POINTED_DRIPSTONE;
    public static final Item IRON_CHAIN;
    public static final Item LANTERN;
    public static final Item SMOKER;
    public static final Item BLAST_FURNACE;
    public static final Item BARREL;
    public static final Item CAMPFIRE;
    public static final Item SOUL_SOIL;
    public static final Item SOUL_TORCH;
    public static final Item SOUL_LANTERN;
    public static final Item SOUL_CAMPFIRE;
    public static final Item COMPOSTER;
    public static final Item STONECUTTER;
    public static final Item GRINDSTONE;
    public static final Item CARTOGRAPHY_TABLE;
    public static final Item LOOM;
    public static final Item LECTERN;
    public static final Item FLETCHING_TABLE;
    public static final Item SMITHING_TABLE;
    public static final Item BELL;
    public static final Item JIGSAW;
    public static final Item FLOWER_BANNER_PATTERN;
    public static final Item CREEPER_BANNER_PATTERN;
    public static final Item SKULL_BANNER_PATTERN;
    public static final Item MOJANG_BANNER_PATTERN;
    public static final Item GLOBE_BANNER_PATTERN;
    public static final Item PIGLIN_BANNER_PATTERN;
    public static final Item FIELD_MASONED_BANNER_PATTERN;
    public static final Item BORDURE_INDENTED_BANNER_PATTERN;
    public static final Item CORNFLOWER;
    public static final Item LILY_OF_THE_VALLEY;
    public static final Item WITHER_ROSE;
    public static final Item GOLDEN_DANDELION;
    public static final Item WHITE_DYE;
    public static final Item BLACK_DYE;
    public static final Item BLUE_DYE;
    public static final Item BROWN_DYE;
    public static final Item SCAFFOLDING;
    public static final Item BAMBOO;
    public static final Item LIGHT;
    public static final Item[] CANDLE_ITEMS;
    public static final Item CANDLE;
    public static final Item POWDER_SNOW;
    public static final Item POWDER_SNOW_BUCKET;
    public static final Item AMETHYST_SHARD;
    public static final Item BLACKSTONE;
    public static final Item POLISHED_BLACKSTONE;
    public static final Item POLISHED_BLACKSTONE_BRICKS;
    public static final Item CRACKED_POLISHED_BLACKSTONE_BRICKS;
    public static final Item CHISELED_POLISHED_BLACKSTONE;
    public static final Item GILDED_BLACKSTONE;
    public static final Item BLACKSTONE_STAIRS;
    public static final Item POLISHED_BLACKSTONE_STAIRS;
    public static final Item POLISHED_BLACKSTONE_BRICK_STAIRS;
    public static final Item BLACKSTONE_WALL;
    public static final Item POLISHED_BLACKSTONE_WALL;
    public static final Item POLISHED_BLACKSTONE_BRICK_WALL;
    public static final Item POLISHED_BLACKSTONE_BUTTON;
    public static final Item POLISHED_BLACKSTONE_PRESSURE_PLATE;
    public static final Item BLACKSTONE_SLAB;
    public static final Item POLISHED_BLACKSTONE_SLAB;
    public static final Item POLISHED_BLACKSTONE_BRICK_SLAB;
    public static final Item QUARTZ_BRICKS;
    public static final Item MUD;
    public static final Item SUSPICIOUS_SAND;
    public static final Item SUSPICIOUS_GRAVEL;
    public static final Item SNIFFER_EGG;
    public static final Item DECORATED_POT;
    public static final Item CHISELED_BOOKSHELF;
    public static final Item PIGLIN_HEAD;
    public static final Item TORCHFLOWER;
    public static final Item PITCHER_PLANT;
    public static final Item TORCHFLOWER_SEEDS;
    public static final Item PITCHER_POD;
    public static final Item BRUSH;
    public static final ItemVanillaSpawnEgg[] VANILLA_SPAWN_EGGS;
    public static final Item[] POTTERY_SHERDS;
    public static final Item FROGSPAWN;
    public static final Item SCULK;
    public static final Item SCULK_CATALYST;
    public static final Item SCULK_VEIN;
    public static final Item SCULK_SENSOR;
    public static final Item SCULK_SHRIEKER;
    public static final Item CALIBRATED_SCULK_SENSOR;
    public static final Item REINFORCED_DEEPSLATE;
    public static final Item CHISELED_SOULSHALE;
    public static final Item ECHO_SHARD;
    public static final Item RECOVERY_COMPASS;
    public static final Item OCHRE_FROGLIGHT;
    public static final Item VERDANT_FROGLIGHT;
    public static final Item PEARLESCENT_FROGLIGHT;
    public static final Item CHERRY_LOG;
    public static final Item CHERRY_WOOD;
    public static final Item STRIPPED_CHERRY_LOG;
    public static final Item STRIPPED_CHERRY_WOOD;
    public static final Item CHERRY_PLANKS;
    public static final Item CHERRY_STAIRS;
    public static final Item CHERRY_SLAB;
    public static final Item CHERRY_FENCE;
    public static final Item CHERRY_FENCE_GATE;
    public static final Item CHERRY_DOOR;
    public static final Item CHERRY_TRAPDOOR;
    public static final Item CHERRY_BUTTON;
    public static final Item CHERRY_PRESSURE_PLATE;
    public static final Item CHERRY_SIGN;
    public static final Item CHERRY_SAPLING;
    public static final Item CHERRY_LEAVES;
    public static final Item MANGROVE_LOG;
    public static final Item MANGROVE_WOOD;
    public static final Item STRIPPED_MANGROVE_LOG;
    public static final Item STRIPPED_MANGROVE_WOOD;
    public static final Item MANGROVE_PLANKS;
    public static final Item MANGROVE_STAIRS;
    public static final Item MANGROVE_SLAB;
    public static final Item MANGROVE_FENCE;
    public static final Item MANGROVE_FENCE_GATE;
    public static final Item MANGROVE_DOOR;
    public static final Item MANGROVE_TRAPDOOR;
    public static final Item MANGROVE_BUTTON;
    public static final Item MANGROVE_PRESSURE_PLATE;
    public static final Item MANGROVE_SIGN;
    public static final Item MANGROVE_PROPAGULE;
    public static final Item MANGROVE_LEAVES;
    public static final Item MANGROVE_ROOTS;
    public static final Item MUDDY_MANGROVE_ROOTS;
    public static final Item BAMBOO_BLOCK;
    public static final Item STRIPPED_BAMBOO_BLOCK;
    public static final Item BAMBOO_PLANKS;
    public static final Item BAMBOO_MOSAIC;
    public static final Item BAMBOO_STAIRS;
    public static final Item BAMBOO_MOSAIC_STAIRS;
    public static final Item BAMBOO_SLAB;
    public static final Item BAMBOO_MOSAIC_SLAB;
    public static final Item BAMBOO_FENCE;
    public static final Item BAMBOO_FENCE_GATE;
    public static final Item BAMBOO_DOOR;
    public static final Item BAMBOO_TRAPDOOR;
    public static final Item BAMBOO_BUTTON;
    public static final Item BAMBOO_PRESSURE_PLATE;
    public static final Item BAMBOO_SIGN;
    public static final Item[] FUTURE_BOATS;
    public static final Item PINK_PETALS;
    public static final Item PACKED_MUD;
    public static final Item MUD_BRICKS;
    public static final Item MUD_BRICK_STAIRS;
    public static final Item MUD_BRICK_SLAB;
    public static final Item MUD_BRICK_WALL;
    public static final Item CRYING_OBSIDIAN;
    public static final Item TARGET;
    public static final Item LODESTONE;
    public static final Item RESPAWN_ANCHOR;
    public static final Item CHISELED_NETHER_BRICKS;
    public static final Item CRACKED_NETHER_BRICKS;
    public static final Item DEEPSLATE;
    public static final Item COBBLED_DEEPSLATE;
    public static final Item POLISHED_DEEPSLATE;
    public static final Item DEEPSLATE_BRICKS;
    public static final Item CRACKED_DEEPSLATE_BRICKS;
    public static final Item DEEPSLATE_TILES;
    public static final Item CRACKED_DEEPSLATE_TILES;
    public static final Item CHISELED_DEEPSLATE;
    public static final Item TUFF;
    public static final Item INFESTED_DEEPSLATE;
    public static final Item COBBLED_DEEPSLATE_STAIRS;
    public static final Item POLISHED_DEEPSLATE_STAIRS;
    public static final Item DEEPSLATE_BRICK_STAIRS;
    public static final Item DEEPSLATE_TILE_STAIRS;
    public static final Item COBBLED_DEEPSLATE_SLAB;
    public static final Item POLISHED_DEEPSLATE_SLAB;
    public static final Item DEEPSLATE_BRICK_SLAB;
    public static final Item DEEPSLATE_TILE_SLAB;
    public static final Item COBBLED_DEEPSLATE_WALL;
    public static final Item POLISHED_DEEPSLATE_WALL;
    public static final Item DEEPSLATE_BRICK_WALL;
    public static final Item DEEPSLATE_TILE_WALL;
    public static final Item DEEPSLATE_COAL_ORE;
    public static final Item DEEPSLATE_IRON_ORE;
    public static final Item DEEPSLATE_COPPER_ORE;
    public static final Item DEEPSLATE_GOLD_ORE;
    public static final Item DEEPSLATE_REDSTONE_ORE;
    public static final Item DEEPSLATE_LAPIS_ORE;
    public static final Item DEEPSLATE_DIAMOND_ORE;
    public static final Item DEEPSLATE_EMERALD_ORE;
    public static final Item COPPER_ORE;
    public static final Item RAW_IRON_BLOCK;
    public static final Item RAW_GOLD_BLOCK;
    public static final Item RAW_COPPER_BLOCK;
    public static final Item RAW_IRON;
    public static final Item RAW_GOLD;
    public static final Item RAW_COPPER;
    public static final Item[] RAW_ORE_ITEMS;
    public static final Item[] RAW_ORE_BLOCK_ITEMS;
    public static final Item COPPER_INGOT;
    public static final Item[] COPPER_BLOCK_ITEMS;
    public static final Item[] WAXED_COPPER_BLOCK_ITEMS;
    public static final Item[] CUT_COPPER_ITEMS;
    public static final Item[] WAXED_CUT_COPPER_ITEMS;
    public static final Item[] CUT_COPPER_STAIR_ITEMS;
    public static final Item[] WAXED_CUT_COPPER_STAIR_ITEMS;
    public static final Item[] CUT_COPPER_SLAB_ITEMS;
    public static final Item[] WAXED_CUT_COPPER_SLAB_ITEMS;
    public static final Item[] LIGHTNING_ROD_ITEMS;
    public static final Item[] WAXED_LIGHTNING_ROD_ITEMS;
    public static final Item COPPER_BLOCK;
    public static final Item CUT_COPPER;
    public static final Item CUT_COPPER_STAIRS;
    public static final Item CUT_COPPER_SLAB;
    public static final Item LIGHTNING_ROD;
    public static final Item SPYGLASS;
    public static final Item HONEY_BOTTLE;
    public static final Item HONEYCOMB;
    public static final Item HONEY_BLOCK;
    public static final Item HONEYCOMB_BLOCK;
    public static final Item BEE_NEST;
    public static final Item BEEHIVE;
    public static final Item KELP;
    public static final Item DRIED_KELP;
    public static final Item DRIED_KELP_BLOCK;
    public static final Item SEAGRASS;
    public static final Item SEA_PICKLE;
    public static final Item[] CORAL_BLOCK_ITEMS;
    public static final Item[] DEAD_CORAL_BLOCK_ITEMS;
    public static final Item[] CORAL_ITEMS;
    public static final Item[] DEAD_CORAL_ITEMS;
    public static final Item[] CORAL_FAN_ITEMS;
    public static final Item[] DEAD_CORAL_FAN_ITEMS;
    public static final Item BLUE_ICE;
    public static final Item[] WOOD_ITEMS;
    public static final Item[] STRIPPED_LOG_ITEMS;
    public static final Item[] STRIPPED_WOOD_ITEMS;
    public static final Item[] OVERWORLD_TRAPDOOR_ITEMS;
    public static final Item[] OVERWORLD_BUTTON_ITEMS;
    public static final Item[] OVERWORLD_PRESSURE_PLATE_ITEMS;
    public static final Item[] WOOD_SIGN_ITEMS;
    public static final Item[] HANGING_SIGNS;
    public static final Item CRIMSON_SIGN;
    public static final Item WARPED_SIGN;
    public static final Item PUMPKIN;
    public static final Item[] PRISMARINE_STAIR_ITEMS;
    public static final Item[] PRISMARINE_SLAB_ITEMS;
    public static final Item NAUTILUS_SHELL;
    public static final Item HEART_OF_THE_SEA;
    public static final Item TRIDENT;
    public static final Item WARPED_FUNGUS_ON_A_STICK;
    public static final Item CROSSBOW;
    public static final Item CONDUIT;
    public static final Item COD_BUCKET;
    public static final Item SALMON_BUCKET;
    public static final Item PUFFERFISH_BUCKET;
    public static final Item TROPICAL_FISH_BUCKET;
    public static final Item TADPOLE_BUCKET;
    public static final Item[] FISH_BUCKETS;
    public static final Item TURTLE_EGG;
    public static final Item TURTLE_SCUTE;
    public static final Item TURTLE_HELMET;
    public static final Item AXOLOTL_BUCKET;
    public static final Item GOAT_HORN;
    public static final Item CRIMSON_NYLIUM;
    public static final Item WARPED_NYLIUM;
    public static final Item CRIMSON_FUNGUS;
    public static final Item WARPED_FUNGUS;
    public static final Item CRIMSON_ROOTS;
    public static final Item WARPED_ROOTS;
    public static final Item NETHER_SPROUTS;
    public static final Item WEEPING_VINES;
    public static final Item TWISTING_VINES;
    public static final Item CRIMSON_STEM;
    public static final Item STRIPPED_CRIMSON_STEM;
    public static final Item CRIMSON_HYPHAE;
    public static final Item STRIPPED_CRIMSON_HYPHAE;
    public static final Item WARPED_STEM;
    public static final Item STRIPPED_WARPED_STEM;
    public static final Item WARPED_HYPHAE;
    public static final Item STRIPPED_WARPED_HYPHAE;
    public static final Item WARPED_WART_BLOCK;
    public static final Item SHROOMLIGHT;
    public static final Item CRIMSON_PLANKS;
    public static final Item WARPED_PLANKS;
    public static final Item CRIMSON_STAIRS;
    public static final Item WARPED_STAIRS;
    public static final Item CRIMSON_SLAB;
    public static final Item WARPED_SLAB;
    public static final Item CRIMSON_FENCE;
    public static final Item WARPED_FENCE;
    public static final Item CRIMSON_FENCE_GATE;
    public static final Item WARPED_FENCE_GATE;
    public static final Item CRIMSON_DOOR;
    public static final Item WARPED_DOOR;
    public static final Item CRIMSON_TRAPDOOR;
    public static final Item WARPED_TRAPDOOR;
    public static final Item CRIMSON_BUTTON;
    public static final Item WARPED_BUTTON;
    public static final Item CRIMSON_PRESSURE_PLATE;
    public static final Item WARPED_PRESSURE_PLATE;
    public static final Item[] STONE_DECOR_ITEMS;

    public static boolean isSweetBerryEnabled() {
        return FFDCompat.isEnabled(FFDConfig.sweetBerryMode, FFDCompat.Feature.SWEET_BERRY);
    }

    public static boolean isMossEnabled() {
        return FFDCompat.isEnabled(FFDConfig.mossMode, FFDCompat.Feature.MOSS);
    }

    public static boolean isMossWorldgenEnabled() {
        return FFDConfig.mossMode != FFDConfig.FeatureMode.DISABLED;
    }

    public static boolean isGlowBerryEnabled() {
        return FFDCompat.isEnabled(FFDConfig.glowBerryMode, FFDCompat.Feature.GLOW_BERRY);
    }

    public static boolean isGlowBerryWorldgenEnabled() {
        return FFDConfig.glowBerryMode != FFDConfig.FeatureMode.DISABLED;
    }

    public static boolean isLushCaveEnabled() {
        return FFDConfig.lushCaveMode != FFDConfig.FeatureMode.DISABLED;
    }

    public static boolean isAzaleaEnabled() {
        return FFDCompat.isEnabled(FFDConfig.azaleaMode, FFDCompat.Feature.AZALEA);
    }

    public static boolean isAzaleaWorldgenEnabled() {
        return FFDConfig.azaleaMode != FFDConfig.FeatureMode.DISABLED;
    }

    public static boolean isDripleafEnabled() {
        return FFDCompat.isEnabled(FFDConfig.dripleafMode, FFDCompat.Feature.DRIPLEAF);
    }

    public static boolean isDripleafWorldgenEnabled() {
        return FFDConfig.dripleafMode != FFDConfig.FeatureMode.DISABLED;
    }

    public static boolean isRootedDirtEnabled() {
        return FFDCompat.isEnabled(FFDConfig.rootedDirtMode, FFDCompat.Feature.ROOTED_DIRT);
    }

    public static boolean isRootedDirtWorldgenEnabled() {
        return FFDConfig.rootedDirtMode != FFDConfig.FeatureMode.DISABLED;
    }

    public static boolean isHangingRootsEnabled() {
        return FFDCompat.isEnabled(FFDConfig.hangingRootsMode, FFDCompat.Feature.HANGING_ROOTS);
    }

    public static boolean isHangingRootsWorldgenEnabled() {
        return FFDConfig.hangingRootsMode != FFDConfig.FeatureMode.DISABLED;
    }

    public static boolean isSporeBlossomEnabled() {
        return FFDCompat.isEnabled(FFDConfig.sporeBlossomMode, FFDCompat.Feature.SPORE_BLOSSOM);
    }

    public static boolean isSporeBlossomWorldgenEnabled() {
        return FFDConfig.sporeBlossomMode != FFDConfig.FeatureMode.DISABLED;
    }

    public static boolean isGlowLichenEnabled() {
        return FFDCompat.isEnabled(FFDConfig.glowLichenMode);
    }

    public static boolean isHoneyEnabled() {
        return FFDCompat.isEnabled(FFDConfig.honeyMode, FFDCompat.Feature.HONEY);
    }

    public static boolean isKelpEnabled() {
        return FFDCompat.isEnabled(FFDConfig.kelpMode, FFDCompat.Feature.KELP);
    }

    public static boolean isSeagrassEnabled() {
        return FFDCompat.isEnabled(FFDConfig.seagrassMode, FFDCompat.Feature.SEAGRASS);
    }

    public static boolean isSeaPickleEnabled() {
        return FFDCompat.isEnabled(FFDConfig.seaPickleMode, FFDCompat.Feature.SEA_PICKLE);
    }

    public static boolean isCoralEnabled() {
        return FFDCompat.isEnabled(FFDConfig.coralMode, FFDCompat.Feature.CORAL);
    }

    public static boolean isBlueIceEnabled() {
        return FFDCompat.isEnabled(FFDConfig.blueIceMode, FFDCompat.Feature.AQUATIC_DECOR);
    }

    public static boolean isStrippedWoodEnabled() {
        return FFDCompat.isEnabled(FFDConfig.strippedWoodMode, FFDCompat.Feature.AQUATIC_DECOR);
    }

    public static boolean isPumpkinEnabled() {
        return FFDCompat.isEnabled(FFDConfig.pumpkinMode, FFDCompat.Feature.AQUATIC_DECOR);
    }

    public static boolean isPrismarineDecorEnabled() {
        return FFDCompat.isEnabled(FFDConfig.prismarineDecorMode, FFDCompat.Feature.AQUATIC_DECOR);
    }

    public static boolean isConduitEnabled() {
        return FFDCompat.isEnabled(FFDConfig.conduitMode, FFDCompat.Feature.AQUATIC_DECOR);
    }

    public static boolean isBubbleColumnEnabled() {
        return FFDCompat.isEnabled(FFDConfig.bubbleColumnMode, FFDCompat.Feature.AQUATIC_DECOR);
    }

    public static boolean isFishEnabled() {
        return FFDCompat.isEnabled(FFDConfig.fishMode, FFDCompat.Feature.FISH);
    }

    public static boolean isTridentEnabled() {
        return FFDCompat.isEnabled(FFDConfig.tridentMode, FFDCompat.Feature.TRIDENT);
    }

    public static boolean isLocalCrossbowEnabled() {
        return FFDCompat.isLocalItemEnabled(FFDConfig.crossbowMode, FFDCompat.Feature.CROSSBOW, CROSSBOW, null, "crossbow");
    }

    public static boolean isCrossbowItem(Item item) {
        if (item == null || item.getRegistryName() == null) {
            return false;
        }
        ResourceLocation id = item.getRegistryName();
        return item == CROSSBOW || "futuremc".equals(id.func_110624_b()) && "crossbow".equals(id.func_110623_a());
    }

    public static boolean isTridentStack(ItemStack stack) {
        if (stack.func_190926_b() || stack.func_77973_b().getRegistryName() == null) {
            return false;
        }
        return FFDItems.isTridentItem(stack.func_77973_b());
    }

    public static boolean isTridentItem(Item item) {
        if (item == null || item.getRegistryName() == null) {
            return false;
        }
        ResourceLocation id = item.getRegistryName();
        return item == TRIDENT || "futuremc".equals(id.func_110624_b()) && "trident".equals(id.func_110623_a()) || "oe".equals(id.func_110624_b()) && "trident".equals(id.func_110623_a());
    }

    public static boolean isTurtleEnabled() {
        return FFDCompat.isEnabled(FFDConfig.turtleMode, FFDCompat.Feature.TURTLE);
    }

    public static boolean isAxolotlEnabled() {
        return FFDCompat.isEnabled(FFDConfig.axolotlMode, FFDCompat.Feature.AXOLOTL);
    }

    public static boolean isGoatEnabled() {
        return FFDCompat.isEnabled(FFDConfig.goatMode);
    }

    public static boolean isPhantomEnabled() {
        return FFDCompat.isEnabled(FFDConfig.phantomMode, FFDCompat.Feature.PHANTOM);
    }

    public static boolean isOthersideEnabled() {
        return FFDCompat.isEnabled(FFDConfig.othersideMode, FFDCompat.Feature.OTHERSIDE);
    }

    public static boolean isGlowItemFrameEnabled() {
        return FFDCompat.isEnabled(FFDConfig.glowItemFrameMode, FFDCompat.Feature.GLOW_ITEM_FRAME);
    }

    public static boolean isSignTextEnabled() {
        return FFDCompat.isEnabled(FFDConfig.signTextMode);
    }

    public static boolean isAmethystEnabled() {
        return FFDCompat.isEnabled(FFDConfig.amethystMode, FFDCompat.Feature.AMETHYST);
    }

    public static boolean isNetheriteEnabled() {
        return FFDCompat.isEnabled(FFDConfig.netheriteMode, FFDCompat.Feature.NETHERITE);
    }

    public static boolean isBlackstoneEnabled() {
        return FFDCompat.isEnabled(FFDConfig.blackstoneMode, FFDCompat.Feature.BLACKSTONE);
    }

    public static boolean isQuartzBricksEnabled() {
        return FFDCompat.isEnabled(FFDConfig.quartzBricksMode, FFDCompat.Feature.QUARTZ_BRICKS);
    }

    public static boolean isCryingObsidianEnabled() {
        return FFDCompat.isEnabled(FFDConfig.cryingObsidianMode, FFDCompat.Feature.CRYING_OBSIDIAN);
    }

    public static boolean isDeepslateEnabled() {
        return FFDCompat.isEnabled(FFDConfig.deepslateMode, FFDCompat.Feature.DEEPSLATE);
    }

    public static boolean isRawOreEnabled() {
        return FFDCompat.isEnabled(FFDConfig.rawOreMode, FFDCompat.Feature.RAW_ORE);
    }

    public static boolean isRawOreMaterialEnabled(String material) {
        return FFDConfig.isRawOreMaterialEnabled(material) && (FFDRawOres.isCopper(material) ? FFDItems.isCopperEnabled() : FFDItems.isRawOreEnabled());
    }

    public static boolean isCopperEnabled() {
        return FFDCompat.isEnabled(FFDConfig.copperMode, FFDCompat.Feature.COPPER);
    }

    public static boolean isDripstoneEnabled() {
        return FFDCompat.isEnabled(FFDConfig.dripstoneMode, FFDCompat.Feature.DRIPSTONE);
    }

    public static boolean isIronChainEnabled() {
        return FFDCompat.isEnabled(FFDConfig.ironChainMode, FFDCompat.Feature.IRON_CHAIN);
    }

    public static boolean isLanternEnabled() {
        return FFDCompat.isEnabled(FFDConfig.lanternMode, FFDCompat.Feature.LANTERN);
    }

    private static Item flowerItem(Block flower, Block pot) {
        Item item = ((Item)new ItemNetherPlant(flower, pot).setRegistryName(flower.getRegistryName())).func_77655_b(flower.func_149739_a().substring(5)).func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        LOCAL_ITEM_BLOCKS.put(item, flower);
        LOCAL_BLOCK_ITEMS_BY_NAME.put(item.getRegistryName(), item);
        return item;
    }

    private static Item seedItem(String name, Block crop) {
        return ((Item)new ItemSeeds(crop, Blocks.field_150458_ak).setRegistryName("farmers_future_delight", name)).func_77655_b("farmers_future_delight." + name).func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
    }

    public static boolean isFlowersEnabled() {
        return FFDCompat.isEnabled(FFDConfig.flowersMode, FFDCompat.Feature.FLOWERS);
    }

    public static boolean isBambooEnabled() {
        return FFDCompat.isEnabled(FFDConfig.bambooMode, FFDCompat.Feature.BAMBOO);
    }

    public static boolean isScaffoldingEnabled() {
        return FFDCompat.isEnabled(FFDConfig.scaffoldingMode, FFDCompat.Feature.SCAFFOLDING);
    }

    public static boolean isLightEnabled() {
        return FFDCompat.isEnabled(FFDConfig.lightBlockMode);
    }

    public static boolean isCandleEnabled() {
        return FFDCompat.isEnabled(FFDConfig.candleMode, FFDCompat.Feature.CANDLE);
    }

    public static int getCandleIndex(ItemStack stack) {
        if (stack.func_190926_b()) {
            return -1;
        }
        for (int i = 0; i < CANDLE_ITEMS.length; ++i) {
            ItemStack effective = FFDItems.effectiveStack(CANDLE_ITEMS[i]);
            if (effective.func_190926_b() || stack.func_77973_b() != effective.func_77973_b() || stack.func_77960_j() != effective.func_77960_j()) continue;
            return i;
        }
        return -1;
    }

    public static boolean isPowderSnowEnabled() {
        return FFDCompat.isEnabled(FFDConfig.powderSnowMode, FFDCompat.Feature.POWDER_SNOW);
    }

    public static boolean isCrimsonEnabled() {
        return FFDCompat.isEnabled(FFDConfig.crimsonMode, FFDCompat.Feature.CRIMSON);
    }

    public static boolean isWarpedEnabled() {
        return FFDCompat.isEnabled(FFDConfig.warpedMode, FFDCompat.Feature.WARPED);
    }

    public static boolean isCrimsonWoodEnabled() {
        return FFDCompat.isEnabled(FFDConfig.crimsonWoodMode, FFDCompat.Feature.CRIMSON_WOOD);
    }

    public static boolean isWarpedWoodEnabled() {
        return FFDCompat.isEnabled(FFDConfig.warpedWoodMode, FFDCompat.Feature.WARPED_WOOD);
    }

    public static boolean shouldRegisterBlock(Block block) {
        if (block.getRegistryName() != null) {
            LOCAL_BLOCKS_BY_NAME.put(block.getRegistryName(), block);
        }
        if (block == FFDBlocks.BAMBOO_SAPLING && !FFDItems.shouldRegisterBlock(FFDBlocks.BAMBOO)) {
            return false;
        }
        String rawOreMaterial = FFDItems.rawOreMaterial(block);
        if (rawOreMaterial != null && !FFDItems.isRawOreMaterialEnabled(rawOreMaterial)) {
            return false;
        }
        FeatureBinding binding = FFDItems.blockBinding(block);
        return binding == null || FFDCompat.isLocalBlockEnabled(binding.mode, binding.feature, block, FFDItems.rawBlockAliases(block));
    }

    public static boolean shouldRegisterItem(Item item) {
        String rawOreMaterial = FFDItems.rawOreMaterial(item);
        if (rawOreMaterial != null && !FFDItems.isRawOreMaterialEnabled(rawOreMaterial)) {
            return false;
        }
        FeatureBinding binding = FFDItems.itemBinding(item);
        return binding == null || FFDCompat.isLocalItemEnabled(binding.mode, binding.feature, item, LOCAL_ITEM_BLOCKS.get(item), FFDItems.rawBlockAliases(LOCAL_ITEM_BLOCKS.get(item)));
    }

    public static boolean isBlockRegistered(Block block) {
        return block.getRegistryName() != null && ForgeRegistries.BLOCKS.getValue(block.getRegistryName()) == block;
    }

    public static boolean isPotterySherd(Item item) {
        for (Item sherd : POTTERY_SHERDS) {
            if (item != sherd) continue;
            return true;
        }
        return false;
    }

    public static boolean isItemRegistered(Item item) {
        return item.getRegistryName() != null && ForgeRegistries.ITEMS.getValue(item.getRegistryName()) == item;
    }

    public static boolean shouldDisplayInCreativeTab(ItemStack stack) {
        if (stack.func_77973_b() == POWDER_SNOW) {
            return false;
        }
        if (stack.func_190926_b() || stack.func_77973_b().getRegistryName() == null) {
            return true;
        }
        Item local = LOCAL_BLOCK_ITEMS_BY_NAME.get(stack.func_77973_b().getRegistryName());
        return local == null || FFDItems.shouldRegisterItem(local);
    }

    public static ItemStack effectiveStack(Item local) {
        String rawOreMaterial = FFDItems.rawOreMaterial(local);
        if (rawOreMaterial != null && !FFDConfig.isRawOreMaterialEnabled(rawOreMaterial)) {
            return ItemStack.field_190927_a;
        }
        if (FFDItems.isItemRegistered(local)) {
            return new ItemStack(local);
        }
        FeatureBinding binding = FFDItems.itemBinding(local);
        return binding == null || binding.mode != FFDConfig.FeatureMode.AUTO || local.getRegistryName() == null ? ItemStack.field_190927_a : FFDCompat.getExternalItemStack(binding.feature, FFDItems.contentPaths(local));
    }

    public static Item localBlockItem(ResourceLocation name) {
        return LOCAL_BLOCK_ITEMS_BY_NAME.get(name);
    }

    public static Block localBlock(ResourceLocation name) {
        Block block = LOCAL_BLOCKS_BY_NAME.get(name);
        if (block != null) {
            return block;
        }
        Item item = FFDItems.localBlockItem(name);
        block = LOCAL_ITEM_BLOCKS.get(item);
        if (block != null) {
            return block;
        }
        for (Block candidate : FFDStoneDecor.blocks()) {
            if (!name.equals((Object)candidate.getRegistryName())) continue;
            return candidate;
        }
        for (Block candidate : Iterables.concat(Arrays.asList(FFDBlocks.WOOD_WALL_SIGNS), Arrays.asList(FFDBlocks.CRIMSON_WALL_SIGN, FFDBlocks.WARPED_WALL_SIGN, FFDBlocks.CHERRY_WALL_SIGN))) {
            if (!name.equals((Object)candidate.getRegistryName())) continue;
            return candidate;
        }
        return null;
    }

    public static Block effectiveBlock(Block local) {
        IBlockState state = FFDItems.effectiveBlockState(local);
        return state == null ? null : state.func_177230_c();
    }

    public static IBlockState effectiveBlockState(Block local) {
        String rawOreMaterial = FFDItems.rawOreMaterial(local);
        if (rawOreMaterial != null && !FFDConfig.isRawOreMaterialEnabled(rawOreMaterial)) {
            return null;
        }
        if (FFDItems.isBlockRegistered(local)) {
            return local.func_176223_P();
        }
        FeatureBinding binding = FFDItems.blockBinding(local);
        if (binding == null || binding.mode != FFDConfig.FeatureMode.AUTO || local.getRegistryName() == null) {
            return null;
        }
        return FFDCompat.getExternalBlockState(binding.feature, FFDItems.contentPaths(local));
    }

    public static Item effectiveItem(Item local) {
        ItemStack stack = FFDItems.effectiveStack(local);
        return stack.func_190926_b() ? null : stack.func_77973_b();
    }

    public static ItemStack effectiveStack(Item local, int count) {
        ItemStack stack = FFDItems.effectiveStack(local);
        if (!stack.func_190926_b()) {
            stack.func_190920_e(count);
        }
        return stack;
    }

    private static FeatureBinding blockBinding(Block block) {
        if (block == FFDBlocks.SOUL_CAMPFIRE) {
            return FFDItems.binding(FFDConfig.soulCampfireMode, FFDCompat.Feature.SOUL_FIRE);
        }
        if (FFDItems.oneOf(block, new Object[]{FFDBlocks.SOUL_SOIL, FFDBlocks.SOUL_FIRE, FFDBlocks.SOUL_TORCH, FFDBlocks.SOUL_LANTERN})) {
            return FFDItems.binding(FFDConfig.soulFireMode, FFDCompat.Feature.SOUL_FIRE);
        }
        if (block == FFDBlocks.ANCIENT_DEBRIS || block == FFDBlocks.NETHERITE_BLOCK) {
            return FFDItems.binding(FFDConfig.netheriteMode, FFDCompat.Feature.NETHERITE);
        }
        if (block == FFDBlocks.CAMPFIRE) {
            return FFDItems.binding(FFDConfig.campfireMode, FFDCompat.Feature.CAMPFIRE);
        }
        if (block == FFDBlocks.SMOKER) {
            return FFDItems.binding(FFDConfig.smokerMode, FFDCompat.Feature.SMOKER);
        }
        if (block == FFDBlocks.BLAST_FURNACE) {
            return FFDItems.binding(FFDConfig.blastFurnaceMode, FFDCompat.Feature.BLAST_FURNACE);
        }
        if (block == FFDBlocks.COMPOSTER) {
            return FFDItems.binding(FFDConfig.composterMode, FFDCompat.Feature.COMPOSTER);
        }
        if (block == FFDBlocks.BARREL) {
            return FFDItems.binding(FFDConfig.barrelMode, FFDCompat.Feature.BARREL);
        }
        if (block == FFDBlocks.STONECUTTER) {
            return FFDItems.binding(FFDConfig.stonecutterMode, FFDCompat.Feature.STONECUTTER);
        }
        if (block == FFDBlocks.GRINDSTONE) {
            return FFDItems.binding(FFDConfig.grindstoneMode, FFDCompat.Feature.GRINDSTONE);
        }
        if (block == FFDBlocks.CARTOGRAPHY_TABLE) {
            return FFDItems.binding(FFDConfig.cartographyTableMode, FFDCompat.Feature.CARTOGRAPHY_TABLE);
        }
        if (block == FFDBlocks.LECTERN) {
            return FFDItems.binding(FFDConfig.lecternMode, FFDCompat.Feature.LECTERN);
        }
        if (block == FFDBlocks.FLETCHING_TABLE) {
            return FFDItems.binding(FFDConfig.fletchingTableMode, FFDCompat.Feature.FLETCHING_TABLE);
        }
        if (block == FFDBlocks.SMITHING_TABLE) {
            return FFDItems.binding(FFDConfig.smithingTableMode, FFDCompat.Feature.SMITHING_TABLE);
        }
        if (block == FFDBlocks.BELL) {
            return FFDItems.binding(FFDConfig.bellMode, FFDCompat.Feature.BELL);
        }
        if (block == FFDBlocks.LOOM) {
            return FFDItems.binding(FFDConfig.loomMode, FFDCompat.Feature.LOOM);
        }
        if (FFDStoneDecor.contains(block)) {
            return FFDItems.binding(FFDConfig.stoneDecorMode, FFDCompat.Feature.STONE_DECOR);
        }
        if (block == FFDBlocks.SWEET_BERRY_BUSH) {
            return FFDItems.binding(FFDConfig.sweetBerryMode, FFDCompat.Feature.SWEET_BERRY);
        }
        if (block == FFDBlocks.MOSS_BLOCK || block == FFDBlocks.MOSS_CARPET) {
            return FFDItems.binding(FFDConfig.mossMode, FFDCompat.Feature.MOSS);
        }
        if (block == FFDBlocks.CAVE_VINES || block == FFDBlocks.CAVE_VINES_PLANT) {
            return FFDItems.binding(FFDConfig.glowBerryMode, FFDCompat.Feature.GLOW_BERRY);
        }
        if (block == FFDBlocks.AZALEA || block == FFDBlocks.FLOWERING_AZALEA || block == FFDBlocks.POTTED_AZALEA_BUSH || block == FFDBlocks.POTTED_FLOWERING_AZALEA_BUSH || block == FFDBlocks.AZALEA_LEAVES || block == FFDBlocks.FLOWERING_AZALEA_LEAVES) {
            return FFDItems.binding(FFDConfig.azaleaMode, FFDCompat.Feature.AZALEA);
        }
        if (block == FFDBlocks.SMALL_DRIPLEAF || block == FFDBlocks.BIG_DRIPLEAF || block == FFDBlocks.BIG_DRIPLEAF_STEM || block == FFDBlocks.BIG_DRIPLEAF_WATERLOGGED) {
            return FFDItems.binding(FFDConfig.dripleafMode, FFDCompat.Feature.DRIPLEAF);
        }
        if (block == FFDBlocks.ROOTED_DIRT) {
            return FFDItems.binding(FFDConfig.rootedDirtMode, FFDCompat.Feature.ROOTED_DIRT);
        }
        if (block == FFDBlocks.HANGING_ROOTS) {
            return FFDItems.binding(FFDConfig.hangingRootsMode, FFDCompat.Feature.HANGING_ROOTS);
        }
        if (block == FFDBlocks.SPORE_BLOSSOM) {
            return FFDItems.binding(FFDConfig.sporeBlossomMode, FFDCompat.Feature.SPORE_BLOSSOM);
        }
        if (FFDItems.oneOf(block, new Object[]{FFDBlocks.AMETHYST_BLOCK, FFDBlocks.BUDDING_AMETHYST, FFDBlocks.SMALL_AMETHYST_BUD, FFDBlocks.MEDIUM_AMETHYST_BUD, FFDBlocks.LARGE_AMETHYST_BUD, FFDBlocks.AMETHYST_CLUSTER, FFDBlocks.CALCITE, FFDBlocks.SMOOTH_BASALT, FFDBlocks.TINTED_GLASS})) {
            return FFDItems.binding(FFDConfig.amethystMode, FFDCompat.Feature.AMETHYST);
        }
        if (block == FFDBlocks.DRIPSTONE_BLOCK || block == FFDBlocks.POINTED_DRIPSTONE) {
            return FFDItems.binding(FFDConfig.dripstoneMode, FFDCompat.Feature.DRIPSTONE);
        }
        if (block == FFDBlocks.IRON_CHAIN) {
            return FFDItems.binding(FFDConfig.ironChainMode, FFDCompat.Feature.IRON_CHAIN);
        }
        if (block == FFDBlocks.LANTERN) {
            return FFDItems.binding(FFDConfig.lanternMode, FFDCompat.Feature.LANTERN);
        }
        if (FFDItems.oneOf(block, new Object[]{FFDBlocks.CORNFLOWER, FFDBlocks.LILY_OF_THE_VALLEY, FFDBlocks.WITHER_ROSE, FFDBlocks.POTTED_CORNFLOWER, FFDBlocks.POTTED_LILY_OF_THE_VALLEY, FFDBlocks.POTTED_WITHER_ROSE, FFDBlocks.GOLDEN_DANDELION, FFDBlocks.POTTED_GOLDEN_DANDELION})) {
            return FFDItems.binding(FFDConfig.flowersMode, FFDCompat.Feature.FLOWERS);
        }
        if (FFDItems.oneOf(block, new Object[]{FFDBlocks.BAMBOO, FFDBlocks.BAMBOO_SAPLING, FFDBlocks.POTTED_BAMBOO})) {
            return FFDItems.binding(FFDConfig.bambooMode, FFDCompat.Feature.BAMBOO);
        }
        if (block == FFDBlocks.SCAFFOLDING) {
            return FFDItems.binding(FFDConfig.scaffoldingMode, FFDCompat.Feature.SCAFFOLDING);
        }
        if (FFDItems.arrayContains(block, FFDBlocks.CANDLES) || FFDItems.arrayContains(block, (Object[])FFDBlocks.CANDLE_CAKES)) {
            return FFDItems.binding(FFDConfig.candleMode, FFDCompat.Feature.CANDLE);
        }
        if (block == FFDBlocks.POWDER_SNOW) {
            return FFDItems.binding(FFDConfig.powderSnowMode, FFDCompat.Feature.POWDER_SNOW);
        }
        if (block != null && block.getRegistryName() != null && "farmers_future_delight".equals(block.getRegistryName().func_110624_b()) && block.getRegistryName().func_110623_a().contains("blackstone")) {
            return FFDItems.binding(FFDConfig.blackstoneMode, FFDCompat.Feature.BLACKSTONE);
        }
        if (block == FFDBlocks.BASALT || block == FFDBlocks.POLISHED_BASALT) {
            return FFDItems.binding(FFDConfig.basaltMode, FFDCompat.Feature.BASALT);
        }
        if (block == FFDBlocks.NETHER_GOLD_ORE) {
            return FFDItems.binding(FFDConfig.netherGoldOreMode, FFDCompat.Feature.NETHER_GOLD_ORE);
        }
        if (block == FFDBlocks.QUARTZ_BRICKS) {
            return FFDItems.binding(FFDConfig.quartzBricksMode, FFDCompat.Feature.QUARTZ_BRICKS);
        }
        if (block == FFDBlocks.CRYING_OBSIDIAN) {
            return FFDItems.binding(FFDConfig.cryingObsidianMode, FFDCompat.Feature.CRYING_OBSIDIAN);
        }
        if (block == FFDBlocks.CHISELED_NETHER_BRICKS || block == FFDBlocks.CRACKED_NETHER_BRICKS) {
            return FFDItems.binding(FFDConfig.netherBricksMode, FFDCompat.Feature.NETHER_COMPLETION);
        }
        if (block == FFDBlocks.TARGET) {
            return FFDItems.binding(FFDConfig.targetMode, FFDCompat.Feature.NETHER_DEVICES);
        }
        if (block == FFDBlocks.LODESTONE) {
            return FFDItems.binding(FFDConfig.lodestoneMode, FFDCompat.Feature.NETHER_DEVICES);
        }
        if (block == FFDBlocks.RESPAWN_ANCHOR) {
            return FFDItems.binding(FFDConfig.respawnAnchorMode, FFDCompat.Feature.NETHER_DEVICES);
        }
        if (FFDItems.isDeepslateBlock(block)) {
            return FFDItems.binding(FFDConfig.deepslateMode, FFDCompat.Feature.DEEPSLATE);
        }
        if (FFDItems.isRawOreBlock(block)) {
            if (FFDRawOres.isCopper(block.getRegistryName().func_110623_a().replace("raw_", "").replace("_block", ""))) {
                return FFDItems.binding(FFDConfig.copperMode, FFDCompat.Feature.COPPER);
            }
            return FFDItems.binding(FFDConfig.rawOreMode, FFDCompat.Feature.RAW_ORE);
        }
        if (FFDItems.isCopperBlock(block)) {
            return FFDItems.binding(FFDConfig.copperMode, FFDCompat.Feature.COPPER);
        }
        if (FFDItems.oneOf(block, new Object[]{FFDBlocks.KELP_YOUNG, FFDBlocks.KELP, FFDBlocks.KELP_PLANT, FFDBlocks.DRIED_KELP_BLOCK})) {
            return FFDItems.binding(FFDConfig.kelpMode, FFDCompat.Feature.KELP);
        }
        if (block == FFDBlocks.SEAGRASS || block == FFDBlocks.TALL_SEAGRASS) {
            return FFDItems.binding(FFDConfig.seagrassMode, FFDCompat.Feature.SEAGRASS);
        }
        if (block == FFDBlocks.SEA_PICKLE) {
            return FFDItems.binding(FFDConfig.seaPickleMode, FFDCompat.Feature.SEA_PICKLE);
        }
        if (FFDItems.arrayContains(block, (Object[])FFDBlocks.CORAL_BLOCKS) || FFDItems.arrayContains(block, (Object[])FFDBlocks.DEAD_CORAL_BLOCKS) || FFDItems.arrayContains(block, FFDBlocks.CORALS) || FFDItems.arrayContains(block, FFDBlocks.DEAD_CORALS) || FFDItems.arrayContains(block, FFDBlocks.CORAL_FANS) || FFDItems.arrayContains(block, FFDBlocks.DEAD_CORAL_FANS) || FFDItems.arrayContains(block, FFDBlocks.CORAL_WALL_FANS) || FFDItems.arrayContains(block, FFDBlocks.DEAD_CORAL_WALL_FANS)) {
            return FFDItems.binding(FFDConfig.coralMode, FFDCompat.Feature.CORAL);
        }
        if (block == FFDBlocks.BLUE_ICE) {
            return FFDItems.binding(FFDConfig.blueIceMode, FFDCompat.Feature.AQUATIC_DECOR);
        }
        if (block == FFDBlocks.CONDUIT) {
            return FFDItems.binding(FFDConfig.conduitMode, FFDCompat.Feature.AQUATIC_DECOR);
        }
        if (block == FFDBlocks.BUBBLE_COLUMN) {
            return FFDItems.binding(FFDConfig.bubbleColumnMode, FFDCompat.Feature.AQUATIC_DECOR);
        }
        if (FFDItems.arrayContains(block, (Object[])FFDBlocks.WOODS) || FFDItems.arrayContains(block, (Object[])FFDBlocks.STRIPPED_LOGS) || FFDItems.arrayContains(block, (Object[])FFDBlocks.STRIPPED_WOODS) || FFDItems.arrayContains(block, FFDBlocks.OVERWORLD_TRAPDOORS) || FFDItems.arrayContains(block, FFDBlocks.OVERWORLD_TRAPDOORS_WATERLOGGED) || FFDItems.arrayContains(block, (Object[])FFDBlocks.OVERWORLD_BUTTONS) || FFDItems.arrayContains(block, (Object[])FFDBlocks.OVERWORLD_PRESSURE_PLATES) || FFDItems.arrayContains(block, FFDBlocks.WOOD_STANDING_SIGNS) || FFDItems.arrayContains(block, FFDBlocks.WOOD_WALL_SIGNS)) {
            return FFDItems.binding(FFDConfig.strippedWoodMode, FFDCompat.Feature.AQUATIC_DECOR);
        }
        if (block == FFDBlocks.PUMPKIN) {
            return FFDItems.binding(FFDConfig.pumpkinMode, FFDCompat.Feature.AQUATIC_DECOR);
        }
        if (FFDItems.arrayContains(block, FFDBlocks.PRISMARINE_STAIRS) || FFDItems.arrayContains(block, FFDBlocks.PRISMARINE_SLABS) || FFDItems.arrayContains(block, FFDBlocks.PRISMARINE_DOUBLE_SLABS)) {
            return FFDItems.binding(FFDConfig.prismarineDecorMode, FFDCompat.Feature.AQUATIC_DECOR);
        }
        if (block == FFDBlocks.TURTLE_EGG) {
            return FFDItems.binding(FFDConfig.turtleMode, FFDCompat.Feature.TURTLE);
        }
        if (FFDItems.oneOf(block, new Object[]{FFDBlocks.HONEY_BLOCK, FFDBlocks.HONEYCOMB_BLOCK, FFDBlocks.BEE_NEST, FFDBlocks.BEEHIVE})) {
            return FFDItems.binding(FFDConfig.honeyMode, FFDCompat.Feature.HONEY);
        }
        if (FFDItems.oneOf(block, new Object[]{FFDBlocks.CRIMSON_NYLIUM, FFDBlocks.CRIMSON_FUNGUS, FFDBlocks.CRIMSON_ROOTS, FFDBlocks.POTTED_CRIMSON_FUNGUS, FFDBlocks.POTTED_CRIMSON_ROOTS, FFDBlocks.WEEPING_VINES, FFDBlocks.WEEPING_VINES_PLANT})) {
            return FFDItems.binding(FFDConfig.crimsonMode, FFDCompat.Feature.CRIMSON);
        }
        if (FFDItems.oneOf(block, new Object[]{FFDBlocks.WARPED_NYLIUM, FFDBlocks.WARPED_FUNGUS, FFDBlocks.WARPED_ROOTS, FFDBlocks.POTTED_WARPED_FUNGUS, FFDBlocks.POTTED_WARPED_ROOTS, FFDBlocks.NETHER_SPROUTS, FFDBlocks.TWISTING_VINES, FFDBlocks.TWISTING_VINES_PLANT})) {
            return FFDItems.binding(FFDConfig.warpedMode, FFDCompat.Feature.WARPED);
        }
        if (block == FFDBlocks.SHROOMLIGHT) {
            return FFDItems.binding(FFDItems.combinedMode(FFDConfig.crimsonWoodMode, FFDConfig.warpedWoodMode), FFDCompat.Feature.CRIMSON_WOOD);
        }
        if (FFDItems.isCrimsonWoodBlock(block)) {
            return FFDItems.binding(FFDConfig.crimsonWoodMode, FFDCompat.Feature.CRIMSON_WOOD);
        }
        if (FFDItems.isWarpedWoodBlock(block)) {
            return FFDItems.binding(FFDConfig.warpedWoodMode, FFDCompat.Feature.WARPED_WOOD);
        }
        return null;
    }

    private static FeatureBinding itemBinding(Item item) {
        FeatureBinding block;
        if (item == WARPED_FUNGUS_ON_A_STICK) {
            return FFDItems.binding(FFDConfig.striderMode, FFDCompat.Feature.STRIDER);
        }
        if (FFDItems.arrayContains(item, NETHERITE_ITEMS)) {
            return FFDItems.binding(FFDConfig.netheriteMode, FFDCompat.Feature.NETHERITE);
        }
        if (item == FLOWER_BANNER_PATTERN || item == CREEPER_BANNER_PATTERN || item == SKULL_BANNER_PATTERN || item == MOJANG_BANNER_PATTERN || item == GLOBE_BANNER_PATTERN || item == FIELD_MASONED_BANNER_PATTERN || item == BORDURE_INDENTED_BANNER_PATTERN || item == PIGLIN_BANNER_PATTERN) {
            return FFDItems.binding(FFDConfig.loomMode, FFDCompat.Feature.LOOM);
        }
        if (item == LEATHER_HORSE_ARMOR) {
            return FFDItems.binding(FFDConfig.leatherHorseArmorMode, FFDCompat.Feature.LEATHER_HORSE_ARMOR);
        }
        if (item == SUSPICIOUS_STEW) {
            return FFDItems.binding(FFDConfig.suspiciousStewMode, FFDCompat.Feature.SUSPICIOUS_STEW);
        }
        if (item == BAMBOO) {
            return FFDItems.binding(FFDConfig.bambooMode, FFDCompat.Feature.BAMBOO);
        }
        if (item == SCAFFOLDING) {
            return FFDItems.binding(FFDConfig.scaffoldingMode, FFDCompat.Feature.SCAFFOLDING);
        }
        Block localBlock = LOCAL_ITEM_BLOCKS.get(item);
        if (localBlock != null && (block = FFDItems.blockBinding(localBlock)) != null) {
            return block;
        }
        if (item == SWEET_BERRIES) {
            return FFDItems.binding(FFDConfig.sweetBerryMode, FFDCompat.Feature.SWEET_BERRY);
        }
        if (item == GLOW_BERRIES) {
            return FFDItems.binding(FFDConfig.glowBerryMode, FFDCompat.Feature.GLOW_BERRY);
        }
        if (item == BIG_DRIPLEAF) {
            return FFDItems.binding(FFDConfig.dripleafMode, FFDCompat.Feature.DRIPLEAF);
        }
        if (item == GLOW_INK_SAC) {
            return FFDItems.binding(FFDConfig.glowSquidMode, FFDCompat.Feature.GLOW_SQUID);
        }
        if (item == GLOW_ITEM_FRAME) {
            return FFDItems.binding(FFDConfig.glowItemFrameMode, FFDCompat.Feature.GLOW_ITEM_FRAME);
        }
        if (item == KELP || item == DRIED_KELP) {
            return FFDItems.binding(FFDConfig.kelpMode, FFDCompat.Feature.KELP);
        }
        if (item == SEAGRASS) {
            return FFDItems.binding(FFDConfig.seagrassMode, FFDCompat.Feature.SEAGRASS);
        }
        if (item == SEA_PICKLE) {
            return FFDItems.binding(FFDConfig.seaPickleMode, FFDCompat.Feature.SEA_PICKLE);
        }
        if (item == NAUTILUS_SHELL || item == HEART_OF_THE_SEA) {
            return FFDItems.binding(FFDConfig.conduitMode, FFDCompat.Feature.AQUATIC_DECOR);
        }
        if (item == TRIDENT) {
            return FFDItems.binding(FFDConfig.tridentMode, FFDCompat.Feature.TRIDENT);
        }
        if (item == CROSSBOW) {
            return FFDItems.binding(FFDConfig.crossbowMode, FFDCompat.Feature.CROSSBOW);
        }
        if (FFDItems.arrayContains(item, FISH_BUCKETS)) {
            return FFDItems.binding(FFDConfig.fishMode, FFDCompat.Feature.FISH);
        }
        if (item == TURTLE_SCUTE || item == TURTLE_HELMET) {
            return FFDItems.binding(FFDConfig.turtleMode, FFDCompat.Feature.TURTLE);
        }
        if (item == AXOLOTL_BUCKET) {
            return FFDItems.binding(FFDConfig.axolotlMode, FFDCompat.Feature.AXOLOTL);
        }
        if (item == PHANTOM_MEMBRANE) {
            return FFDItems.binding(FFDConfig.phantomMode, FFDCompat.Feature.PHANTOM);
        }
        if (item == MUSIC_DISC_OTHERSIDE) {
            return FFDItems.binding(FFDConfig.othersideMode, FFDCompat.Feature.OTHERSIDE);
        }
        if (item == MUSIC_DISC_PIGSTEP) {
            return FFDItems.binding(FFDConfig.pigstepMode, FFDCompat.Feature.NETHER_COMPLETION);
        }
        if (item == AMETHYST_SHARD) {
            return FFDItems.binding(FFDConfig.amethystMode, FFDCompat.Feature.AMETHYST);
        }
        if (FFDItems.arrayContains(item, RAW_ORE_ITEMS)) {
            if (item == RAW_COPPER) {
                return FFDItems.binding(FFDConfig.copperMode, FFDCompat.Feature.COPPER);
            }
            return FFDItems.binding(FFDConfig.rawOreMode, FFDCompat.Feature.RAW_ORE);
        }
        if (item == RAW_COPPER || item == COPPER_INGOT || item == SPYGLASS) {
            return FFDItems.binding(FFDConfig.copperMode, FFDCompat.Feature.COPPER);
        }
        if (item == HONEY_BOTTLE || item == HONEYCOMB) {
            return FFDItems.binding(FFDConfig.honeyMode, FFDCompat.Feature.HONEY);
        }
        if (item == POWDER_SNOW_BUCKET) {
            return FFDItems.binding(FFDConfig.powderSnowMode, FFDCompat.Feature.POWDER_SNOW);
        }
        return null;
    }

    private static boolean isDeepslateBlock(Block block) {
        return FFDItems.oneOf(block, new Object[]{FFDBlocks.DEEPSLATE, FFDBlocks.COBBLED_DEEPSLATE, FFDBlocks.POLISHED_DEEPSLATE, FFDBlocks.DEEPSLATE_BRICKS, FFDBlocks.CRACKED_DEEPSLATE_BRICKS, FFDBlocks.DEEPSLATE_TILES, FFDBlocks.CRACKED_DEEPSLATE_TILES, FFDBlocks.CHISELED_DEEPSLATE, FFDBlocks.TUFF, FFDBlocks.INFESTED_DEEPSLATE, FFDBlocks.COBBLED_DEEPSLATE_STAIRS, FFDBlocks.POLISHED_DEEPSLATE_STAIRS, FFDBlocks.DEEPSLATE_BRICK_STAIRS, FFDBlocks.DEEPSLATE_TILE_STAIRS, FFDBlocks.COBBLED_DEEPSLATE_SLAB, FFDBlocks.COBBLED_DEEPSLATE_DOUBLE_SLAB, FFDBlocks.POLISHED_DEEPSLATE_SLAB, FFDBlocks.POLISHED_DEEPSLATE_DOUBLE_SLAB, FFDBlocks.DEEPSLATE_BRICK_SLAB, FFDBlocks.DEEPSLATE_BRICK_DOUBLE_SLAB, FFDBlocks.DEEPSLATE_TILE_SLAB, FFDBlocks.DEEPSLATE_TILE_DOUBLE_SLAB, FFDBlocks.COBBLED_DEEPSLATE_WALL, FFDBlocks.POLISHED_DEEPSLATE_WALL, FFDBlocks.DEEPSLATE_BRICK_WALL, FFDBlocks.DEEPSLATE_TILE_WALL, FFDBlocks.DEEPSLATE_COAL_ORE, FFDBlocks.DEEPSLATE_IRON_ORE, FFDBlocks.DEEPSLATE_GOLD_ORE, FFDBlocks.DEEPSLATE_REDSTONE_ORE, FFDBlocks.DEEPSLATE_LAPIS_ORE, FFDBlocks.DEEPSLATE_DIAMOND_ORE, FFDBlocks.DEEPSLATE_EMERALD_ORE});
    }

    private static boolean isRawOreBlock(Block block) {
        return FFDItems.arrayContains(block, (Object[])FFDBlocks.RAW_ORE_BLOCKS);
    }

    private static String rawOreMaterial(Block block) {
        for (int i = 0; i < FFDBlocks.RAW_ORE_BLOCKS.length; ++i) {
            if (FFDBlocks.RAW_ORE_BLOCKS[i] != block) continue;
            return FFDRawOres.NAMES[i];
        }
        return null;
    }

    private static String rawOreMaterial(Item item) {
        for (int i = 0; i < RAW_ORE_ITEMS.length; ++i) {
            if (RAW_ORE_ITEMS[i] != item && RAW_ORE_BLOCK_ITEMS[i] != item) continue;
            return FFDRawOres.NAMES[i];
        }
        return null;
    }

    private static String[] rawBlockAliases(Block block) {
        if (block == null) {
            return new String[0];
        }
        for (int i = 0; i < FFDBlocks.RAW_ORE_BLOCKS.length; ++i) {
            if (FFDBlocks.RAW_ORE_BLOCKS[i] != block) continue;
            return new String[]{FFDRawOres.externalRawBlockName(FFDRawOres.NAMES[i])};
        }
        return new String[0];
    }

    private static String[] contentPaths(Item local) {
        if (local == null || local.getRegistryName() == null) {
            return new String[0];
        }
        return FFDItems.concat(new String[]{local.getRegistryName().func_110623_a()}, FFDItems.rawBlockAliases(LOCAL_ITEM_BLOCKS.get(local)));
    }

    private static String[] contentPaths(Block local) {
        if (local == null || local.getRegistryName() == null) {
            return new String[0];
        }
        return FFDItems.concat(new String[]{local.getRegistryName().func_110623_a()}, FFDItems.rawBlockAliases(local));
    }

    private static String[] concat(String[] first, String[] second) {
        String[] result = new String[first.length + second.length];
        System.arraycopy(first, 0, result, 0, first.length);
        System.arraycopy(second, 0, result, first.length, second.length);
        return result;
    }

    private static boolean isCopperBlock(Block block) {
        return block == FFDBlocks.COPPER_ORE || block == FFDBlocks.DEEPSLATE_COPPER_ORE || block == FFDBlocks.RAW_COPPER_BLOCK || FFDItems.arrayContains(block, FFDBlocks.COPPER_BLOCKS) || FFDItems.arrayContains(block, FFDBlocks.WAXED_COPPER_BLOCKS) || FFDItems.arrayContains(block, FFDBlocks.CUT_COPPER_BLOCKS) || FFDItems.arrayContains(block, FFDBlocks.WAXED_CUT_COPPER_BLOCKS) || FFDItems.arrayContains(block, FFDBlocks.CUT_COPPER_STAIRS) || FFDItems.arrayContains(block, FFDBlocks.WAXED_CUT_COPPER_STAIRS) || FFDItems.arrayContains(block, FFDBlocks.CUT_COPPER_SLABS) || FFDItems.arrayContains(block, FFDBlocks.WAXED_CUT_COPPER_SLABS) || FFDItems.arrayContains(block, FFDBlocks.CUT_COPPER_DOUBLE_SLABS) || FFDItems.arrayContains(block, FFDBlocks.WAXED_CUT_COPPER_DOUBLE_SLABS) || FFDItems.arrayContains(block, FFDBlocks.LIGHTNING_RODS) || FFDItems.arrayContains(block, FFDBlocks.WAXED_LIGHTNING_RODS);
    }

    private static boolean isCrimsonWoodBlock(Block block) {
        return FFDItems.oneOf(block, new Object[]{FFDBlocks.CRIMSON_STEM, FFDBlocks.STRIPPED_CRIMSON_STEM, FFDBlocks.CRIMSON_HYPHAE, FFDBlocks.STRIPPED_CRIMSON_HYPHAE, FFDBlocks.CRIMSON_PLANKS, FFDBlocks.CRIMSON_STAIRS, FFDBlocks.CRIMSON_SLAB, FFDBlocks.CRIMSON_DOUBLE_SLAB, FFDBlocks.CRIMSON_FENCE, FFDBlocks.CRIMSON_FENCE_GATE, FFDBlocks.CRIMSON_DOOR, FFDBlocks.CRIMSON_TRAPDOOR, FFDBlocks.CRIMSON_BUTTON, FFDBlocks.CRIMSON_PRESSURE_PLATE, FFDBlocks.CRIMSON_SIGN, FFDBlocks.CRIMSON_WALL_SIGN});
    }

    private static boolean isWarpedWoodBlock(Block block) {
        return FFDItems.oneOf(block, new Object[]{FFDBlocks.WARPED_STEM, FFDBlocks.STRIPPED_WARPED_STEM, FFDBlocks.WARPED_HYPHAE, FFDBlocks.STRIPPED_WARPED_HYPHAE, FFDBlocks.WARPED_WART_BLOCK, FFDBlocks.WARPED_PLANKS, FFDBlocks.WARPED_STAIRS, FFDBlocks.WARPED_SLAB, FFDBlocks.WARPED_DOUBLE_SLAB, FFDBlocks.WARPED_FENCE, FFDBlocks.WARPED_FENCE_GATE, FFDBlocks.WARPED_DOOR, FFDBlocks.WARPED_TRAPDOOR, FFDBlocks.WARPED_BUTTON, FFDBlocks.WARPED_PRESSURE_PLATE, FFDBlocks.WARPED_SIGN, FFDBlocks.WARPED_WALL_SIGN});
    }

    private static boolean oneOf(Object target, Object ... values) {
        for (Object value : values) {
            if (target != value) continue;
            return true;
        }
        return false;
    }

    private static boolean arrayContains(Object target, Object[] values) {
        return FFDItems.oneOf(target, values);
    }

    private static FFDConfig.FeatureMode combinedMode(FFDConfig.FeatureMode first, FFDConfig.FeatureMode second) {
        if (first == FFDConfig.FeatureMode.ENABLED || second == FFDConfig.FeatureMode.ENABLED) {
            return FFDConfig.FeatureMode.ENABLED;
        }
        if (first == FFDConfig.FeatureMode.AUTO || second == FFDConfig.FeatureMode.AUTO) {
            return FFDConfig.FeatureMode.AUTO;
        }
        return FFDConfig.FeatureMode.DISABLED;
    }

    private static FeatureBinding binding(FFDConfig.FeatureMode mode, FFDCompat.Feature feature) {
        return new FeatureBinding(mode, feature);
    }

    static ItemBlock blockItem(Block block) {
        return FFDItems.blockItem(block, 0);
    }

    private static ItemBlock blockItem(Block block, final int burnTime) {
        ItemBlock item = new ItemBlock(block){

            public boolean placeBlockAt(ItemStack stack, EntityPlayer player, World world, BlockPos pos, EnumFacing side, float hitX, float hitY, float hitZ, IBlockState state) {
                if (this.field_150939_a == FFDBlocks.BELL && state == null) {
                    return false;
                }
                return super.placeBlockAt(stack, player, world, pos, side, hitX, hitY, hitZ, state);
            }

            public int getItemBurnTime(ItemStack stack) {
                if (FFDItems.arrayContains(this.field_150939_a, (Object[])FFDBlocks.OVERWORLD_BUTTONS)) {
                    return 100;
                }
                if (FFDItems.arrayContains(this.field_150939_a, (Object[])FFDBlocks.WOODS) || FFDItems.arrayContains(this.field_150939_a, (Object[])FFDBlocks.STRIPPED_LOGS) || FFDItems.arrayContains(this.field_150939_a, (Object[])FFDBlocks.STRIPPED_WOODS) || FFDItems.arrayContains(this.field_150939_a, FFDBlocks.OVERWORLD_TRAPDOORS) || FFDItems.arrayContains(this.field_150939_a, (Object[])FFDBlocks.OVERWORLD_PRESSURE_PLATES)) {
                    return 300;
                }
                if (this.field_150939_a == FFDBlocks.BARREL || this.field_150939_a == FFDBlocks.COMPOSTER || this.field_150939_a == FFDBlocks.LOOM || this.field_150939_a == FFDBlocks.LECTERN || this.field_150939_a == FFDBlocks.CARTOGRAPHY_TABLE || this.field_150939_a == FFDBlocks.FLETCHING_TABLE || this.field_150939_a == FFDBlocks.SMITHING_TABLE) {
                    return 300;
                }
                if (this.field_150939_a instanceof BlockSurfaceLog || this.field_150939_a instanceof BlockSurfacePlanks) {
                    return 300;
                }
                return burnTime;
            }
        };
        item.setRegistryName(block.getRegistryName());
        item.func_77655_b("farmers_future_delight." + block.getRegistryName().func_110623_a());
        item.func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        return FFDItems.rememberBlockItem(item, block);
    }

    private static Item simpleItem(String name) {
        return ((Item)new Item().setRegistryName("farmers_future_delight", name)).func_77655_b("farmers_future_delight." + name).func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
    }

    private static Item netheriteComponent(String name) {
        return FFDItems.netheriteGear(new ItemNetheriteComponent(), name);
    }

    private static Item netheriteGear(Item item, String name) {
        item.setRegistryName("farmers_future_delight", name);
        item.func_77655_b("farmers_future_delight." + name);
        item.func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        return item;
    }

    private static Item netheriteArmor(EntityEquipmentSlot slot, String name) {
        return FFDItems.netheriteGear((Item)new ItemNetheriteArmor(NETHERITE_ARMOR_MATERIAL, slot), name);
    }

    private static Item netheriteBlockItem(Block block) {
        ItemNetheriteBlock item = new ItemNetheriteBlock(block);
        item.setRegistryName(block.getRegistryName());
        item.func_77655_b("farmers_future_delight." + block.getRegistryName().func_110623_a());
        return FFDItems.rememberBlockItem(item, block);
    }

    private static Item dyeItem(String name, EnumDyeColor color) {
        return ((Item)new ItemModernDye(color).setRegistryName("farmers_future_delight", name)).func_77655_b("farmers_future_delight." + name).func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
    }

    private static Item bannerPatternItem(String name, BannerPattern pattern) {
        return ((Item)new ItemBannerPattern(pattern).setRegistryName("farmers_future_delight", name)).func_77655_b("farmers_future_delight." + name).func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
    }

    private static Item fishBucket(String entityPath) {
        String name = entityPath + "_bucket";
        return ((Item)new ItemFishBucket(entityPath).setRegistryName("farmers_future_delight", name)).func_77655_b("farmers_future_delight." + name).func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
    }

    private static Item[] blockItems(Block[] blocks) {
        Item[] items = new Item[blocks.length];
        for (int i = 0; i < blocks.length; ++i) {
            items[i] = FFDItems.blockItem(blocks[i]);
        }
        return items;
    }

    private static Item[] coralFanItems(BlockCoralPlant[] floorFans, BlockCoralWallFan[] wallFans) {
        Item[] items = new Item[floorFans.length];
        for (int i = 0; i < items.length; ++i) {
            ItemCoralFan item = new ItemCoralFan(floorFans[i], wallFans[i]);
            item.setRegistryName(floorFans[i].getRegistryName());
            item.func_77655_b("farmers_future_delight." + floorFans[i].getRegistryName().func_110623_a());
            item.func_77637_a(FFDCreativeTab.INSTANCE);
            items[i] = FFDItems.rememberBlockItem(item, floorFans[i]);
        }
        return items;
    }

    private static Item[] woodSignItems() {
        Item[] items = new Item[FFDBlocks.WOOD_SIGN_NAMES.length];
        for (int i = 0; i < items.length; ++i) {
            items[i] = FFDItems.woodSignItem(FFDBlocks.WOOD_STANDING_SIGNS[i], FFDBlocks.WOOD_WALL_SIGNS[i]);
        }
        return items;
    }

    private static Item[] hangingSignItems() {
        Item[] items = new Item[FFDBlocks.HANGING_SIGN_NAMES.length];
        for (int index = 0; index < items.length; ++index) {
            items[index] = FFDItems.rememberBlockItem(new ItemHangingSign(FFDBlocks.HANGING_SIGNS[index], FFDBlocks.WALL_HANGING_SIGNS[index]), (Block)FFDBlocks.HANGING_SIGNS[index]);
            FFDItems.rememberBlockItem(items[index], (Block)FFDBlocks.WALL_HANGING_SIGNS[index]);
        }
        return items;
    }

    private static Item woodSignItem(BlockWoodStandingSign standing, BlockWoodWallSign wall) {
        ItemWoodSign item = new ItemWoodSign(standing, wall);
        item.setRegistryName(standing.getRegistryName());
        item.func_77655_b("farmers_future_delight." + standing.getWoodName() + "_sign");
        item.func_77637_a(FFDCreativeTab.INSTANCE);
        return FFDItems.rememberBlockItem(item, (Block)standing);
    }

    private static Item[] rawOreItems() {
        Item[] items = new Item[FFDRawOres.NAMES.length];
        items[0] = RAW_GOLD;
        items[1] = RAW_IRON;
        items[2] = RAW_COPPER;
        for (int i = 3; i < items.length; ++i) {
            items[i] = FFDItems.simpleItem(FFDRawOres.rawItemName(FFDRawOres.NAMES[i]));
        }
        return items;
    }

    private static Item[] rawOreBlockItems() {
        Item[] items = new Item[FFDRawOres.NAMES.length];
        items[0] = RAW_GOLD_BLOCK;
        items[1] = RAW_IRON_BLOCK;
        items[2] = RAW_COPPER_BLOCK;
        for (int i = 3; i < items.length; ++i) {
            items[i] = FFDItems.blockItem(FFDBlocks.RAW_ORE_BLOCKS[i]);
        }
        return items;
    }

    private static Item[] candleItems(BlockCandle[] blocks) {
        Item[] items = new Item[blocks.length];
        for (int i = 0; i < blocks.length; ++i) {
            ItemCandle item = new ItemCandle(blocks[i]);
            item.setRegistryName(blocks[i].getRegistryName());
            item.func_77655_b("farmers_future_delight." + blocks[i].getRegistryName().func_110623_a());
            item.func_77637_a(FFDCreativeTab.INSTANCE);
            items[i] = FFDItems.rememberBlockItem(item, blocks[i]);
        }
        return items;
    }

    private static Item[] slabItems(BlockSlab[] slabs, BlockSlab[] doubleSlabs) {
        Item[] items = new Item[slabs.length];
        for (int i = 0; i < slabs.length; ++i) {
            items[i] = FFDItems.slabItem(slabs[i], doubleSlabs[i]);
        }
        return items;
    }

    private static ItemNetherPlant netherPlantItem(Block block, Block pottedBlock) {
        ItemNetherPlant item = new ItemNetherPlant(block, pottedBlock);
        item.setRegistryName(block.getRegistryName());
        item.func_77655_b("farmers_future_delight." + block.getRegistryName().func_110623_a());
        item.func_77637_a(FFDCreativeTab.INSTANCE);
        return FFDItems.rememberBlockItem(item, block);
    }

    private static ItemNetherVine netherVineItem(BlockNetherVine block) {
        ItemNetherVine item = new ItemNetherVine(block);
        item.setRegistryName(block.getRegistryName());
        item.func_77655_b("farmers_future_delight." + block.getRegistryName().func_110623_a());
        item.func_77637_a(FFDCreativeTab.INSTANCE);
        return FFDItems.rememberBlockItem(item, block);
    }

    static ItemSlab slabItem(BlockSlab slab, BlockSlab doubleSlab) {
        return FFDItems.slabItem(slab, doubleSlab, 0);
    }

    private static ItemSlab slabItem(BlockSlab slab, BlockSlab doubleSlab, final int burnTime) {
        ItemSlab item = new ItemSlab((Block)slab, slab, doubleSlab){

            public int getItemBurnTime(ItemStack stack) {
                return burnTime;
            }
        };
        item.setRegistryName(slab.getRegistryName());
        item.func_77655_b("farmers_future_delight." + slab.getRegistryName().func_110623_a());
        item.func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        return FFDItems.rememberBlockItem(item, (Block)slab);
    }

    private static ItemDoor doorItem(Block door) {
        return FFDItems.doorItem(door, 0);
    }

    private static ItemDoor doorItem(Block door, final int burnTime) {
        ItemDoor item = new ItemDoor(door){

            public int getItemBurnTime(ItemStack stack) {
                return burnTime;
            }
        };
        item.setRegistryName(door.getRegistryName());
        item.func_77655_b("farmers_future_delight." + door.getRegistryName().func_110623_a());
        item.func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        return FFDItems.rememberBlockItem(item, door);
    }

    private static <T extends Item> T rememberBlockItem(T item, Block block) {
        LOCAL_ITEM_BLOCKS.put(item, block);
        LOCAL_BLOCK_ITEMS_BY_NAME.put(item.getRegistryName(), item);
        return item;
    }

    private FFDItems() {
    }

    static {
        NETHERITE_TOOL_MATERIAL.setRepairItem(new ItemStack(NETHERITE_INGOT));
        NETHERITE_ARMOR_MATERIAL.setRepairItem(new ItemStack(NETHERITE_INGOT));
        MOSS_BLOCK = ((Item)new ItemBlock((Block)FFDBlocks.MOSS_BLOCK).setRegistryName(FFDBlocks.MOSS_BLOCK.getRegistryName())).func_77655_b("farmers_future_delight.moss_block").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        MOSS_CARPET = ((Item)new ItemBlock((Block)FFDBlocks.MOSS_CARPET).setRegistryName(FFDBlocks.MOSS_CARPET.getRegistryName())).func_77655_b("farmers_future_delight.moss_carpet").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        GLOW_BERRIES = ((Item)new ItemGlowBerries().setRegistryName("farmers_future_delight", "glow_berries")).func_77655_b("farmers_future_delight.glow_berries").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        AZALEA = ((Item)new ItemNetherPlant((Block)FFDBlocks.AZALEA, FFDBlocks.POTTED_AZALEA_BUSH).setRegistryName(FFDBlocks.AZALEA.getRegistryName())).func_77655_b("farmers_future_delight.azalea").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        FLOWERING_AZALEA = ((Item)new ItemNetherPlant((Block)FFDBlocks.FLOWERING_AZALEA, FFDBlocks.POTTED_FLOWERING_AZALEA_BUSH).setRegistryName(FFDBlocks.FLOWERING_AZALEA.getRegistryName())).func_77655_b("farmers_future_delight.flowering_azalea").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        AZALEA_LEAVES = ((Item)new ItemBlock((Block)FFDBlocks.AZALEA_LEAVES).setRegistryName(FFDBlocks.AZALEA_LEAVES.getRegistryName())).func_77655_b("farmers_future_delight.azalea_leaves").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        FLOWERING_AZALEA_LEAVES = ((Item)new ItemBlock((Block)FFDBlocks.FLOWERING_AZALEA_LEAVES).setRegistryName(FFDBlocks.FLOWERING_AZALEA_LEAVES.getRegistryName())).func_77655_b("farmers_future_delight.flowering_azalea_leaves").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        SMALL_DRIPLEAF = ((Item)new ItemSmallDripleaf(FFDBlocks.SMALL_DRIPLEAF).setRegistryName(FFDBlocks.SMALL_DRIPLEAF.getRegistryName())).func_77655_b("farmers_future_delight.small_dripleaf").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        BIG_DRIPLEAF = ((Item)new ItemBigDripleaf().setRegistryName("farmers_future_delight", "big_dripleaf")).func_77655_b("farmers_future_delight.big_dripleaf").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        ROOTED_DIRT = ((Item)new ItemBlock((Block)FFDBlocks.ROOTED_DIRT).setRegistryName(FFDBlocks.ROOTED_DIRT.getRegistryName())).func_77655_b("farmers_future_delight.rooted_dirt").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        HANGING_ROOTS = ((Item)new ItemHangingRoots(FFDBlocks.HANGING_ROOTS).setRegistryName(FFDBlocks.HANGING_ROOTS.getRegistryName())).func_77655_b("farmers_future_delight.hanging_roots").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        SPORE_BLOSSOM = ((Item)new ItemBlock((Block)FFDBlocks.SPORE_BLOSSOM).setRegistryName(FFDBlocks.SPORE_BLOSSOM.getRegistryName())).func_77655_b("farmers_future_delight.spore_blossom").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        GLOW_LICHEN = ((Item)new ItemBlock((Block)FFDBlocks.GLOW_LICHEN).setRegistryName(FFDBlocks.GLOW_LICHEN.getRegistryName())).func_77655_b("farmers_future_delight.glow_lichen").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        GLOW_INK_SAC = ((Item)new ItemGlowInkSac().setRegistryName("farmers_future_delight", "glow_ink_sac")).func_77655_b("farmers_future_delight.glow_ink_sac").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        GLOW_ITEM_FRAME = ((Item)new ItemGlowItemFrame().setRegistryName("farmers_future_delight", "glow_item_frame")).func_77655_b("farmers_future_delight.glow_item_frame").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        PHANTOM_MEMBRANE = ((Item)new Item().setRegistryName("farmers_future_delight", "phantom_membrane")).func_77655_b("farmers_future_delight.phantom_membrane").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        MUSIC_DISC_OTHERSIDE = new ItemMusicDisc("otherside", FFDSounds.MUSIC_DISC_OTHERSIDE);
        MUSIC_DISC_5 = new ItemMusicDisc("5", FFDSounds.MUSIC_DISC_5);
        MUSIC_DISC_RELIC = new ItemMusicDisc("relic", FFDSounds.MUSIC_DISC_RELIC);
        DISC_FRAGMENT_5 = new ItemDiscFragment();
        MUSIC_DISC_PIGSTEP = new ItemMusicDisc("pigstep", FFDSounds.MUSIC_DISC_PIGSTEP);
        AMETHYST_BLOCK = FFDItems.blockItem(FFDBlocks.AMETHYST_BLOCK);
        BUDDING_AMETHYST = FFDItems.blockItem(FFDBlocks.BUDDING_AMETHYST);
        SMALL_AMETHYST_BUD = FFDItems.blockItem(FFDBlocks.SMALL_AMETHYST_BUD);
        MEDIUM_AMETHYST_BUD = FFDItems.blockItem(FFDBlocks.MEDIUM_AMETHYST_BUD);
        LARGE_AMETHYST_BUD = FFDItems.blockItem(FFDBlocks.LARGE_AMETHYST_BUD);
        AMETHYST_CLUSTER = FFDItems.blockItem(FFDBlocks.AMETHYST_CLUSTER);
        CALCITE = FFDItems.blockItem(FFDBlocks.CALCITE);
        BASALT = FFDItems.blockItem((Block)FFDBlocks.BASALT);
        POLISHED_BASALT = FFDItems.blockItem((Block)FFDBlocks.POLISHED_BASALT);
        NETHER_GOLD_ORE = FFDItems.blockItem((Block)FFDBlocks.NETHER_GOLD_ORE);
        SMOOTH_BASALT = FFDItems.blockItem(FFDBlocks.SMOOTH_BASALT);
        TINTED_GLASS = FFDItems.blockItem((Block)FFDBlocks.TINTED_GLASS);
        DRIPSTONE_BLOCK = FFDItems.blockItem(FFDBlocks.DRIPSTONE_BLOCK);
        POINTED_DRIPSTONE = FFDItems.blockItem((Block)FFDBlocks.POINTED_DRIPSTONE);
        IRON_CHAIN = FFDItems.blockItem(FFDBlocks.IRON_CHAIN);
        LANTERN = FFDItems.blockItem(FFDBlocks.LANTERN);
        SMOKER = FFDItems.blockItem((Block)FFDBlocks.SMOKER);
        BLAST_FURNACE = FFDItems.blockItem((Block)FFDBlocks.BLAST_FURNACE);
        BARREL = FFDItems.blockItem((Block)FFDBlocks.BARREL);
        CAMPFIRE = FFDItems.blockItem((Block)FFDBlocks.CAMPFIRE);
        SOUL_SOIL = FFDItems.blockItem(FFDBlocks.SOUL_SOIL);
        SOUL_TORCH = FFDItems.blockItem((Block)FFDBlocks.SOUL_TORCH);
        SOUL_LANTERN = FFDItems.blockItem(FFDBlocks.SOUL_LANTERN);
        SOUL_CAMPFIRE = FFDItems.blockItem((Block)FFDBlocks.SOUL_CAMPFIRE);
        COMPOSTER = FFDItems.blockItem((Block)FFDBlocks.COMPOSTER);
        STONECUTTER = FFDItems.blockItem((Block)FFDBlocks.STONECUTTER);
        GRINDSTONE = FFDItems.blockItem((Block)FFDBlocks.GRINDSTONE);
        CARTOGRAPHY_TABLE = FFDItems.blockItem((Block)FFDBlocks.CARTOGRAPHY_TABLE);
        LOOM = FFDItems.blockItem(FFDBlocks.LOOM);
        LECTERN = FFDItems.blockItem((Block)FFDBlocks.LECTERN);
        FLETCHING_TABLE = FFDItems.blockItem(FFDBlocks.FLETCHING_TABLE);
        SMITHING_TABLE = FFDItems.blockItem(FFDBlocks.SMITHING_TABLE);
        BELL = FFDItems.blockItem((Block)FFDBlocks.BELL);
        JIGSAW = FFDItems.blockItem(FFDBlocks.JIGSAW);
        FLOWER_BANNER_PATTERN = FFDItems.bannerPatternItem("flower_banner_pattern", BannerPattern.FLOWER);
        CREEPER_BANNER_PATTERN = FFDItems.bannerPatternItem("creeper_banner_pattern", BannerPattern.CREEPER);
        SKULL_BANNER_PATTERN = FFDItems.bannerPatternItem("skull_banner_pattern", BannerPattern.SKULL);
        MOJANG_BANNER_PATTERN = FFDItems.bannerPatternItem("mojang_banner_pattern", BannerPattern.MOJANG);
        GLOBE_BANNER_PATTERN = FFDItems.bannerPatternItem("globe_banner_pattern", FFDBannerPatterns.GLOBE);
        PIGLIN_BANNER_PATTERN = FFDItems.bannerPatternItem("piglin_banner_pattern", FFDBannerPatterns.PIGLIN);
        FIELD_MASONED_BANNER_PATTERN = FFDItems.bannerPatternItem("field_masoned_banner_pattern", BannerPattern.BRICKS);
        BORDURE_INDENTED_BANNER_PATTERN = FFDItems.bannerPatternItem("bordure_indented_banner_pattern", BannerPattern.CURLY_BORDER);
        CORNFLOWER = FFDItems.flowerItem((Block)FFDBlocks.CORNFLOWER, FFDBlocks.POTTED_CORNFLOWER);
        LILY_OF_THE_VALLEY = FFDItems.flowerItem((Block)FFDBlocks.LILY_OF_THE_VALLEY, FFDBlocks.POTTED_LILY_OF_THE_VALLEY);
        WITHER_ROSE = FFDItems.flowerItem((Block)FFDBlocks.WITHER_ROSE, FFDBlocks.POTTED_WITHER_ROSE);
        GOLDEN_DANDELION = FFDItems.flowerItem((Block)FFDBlocks.GOLDEN_DANDELION, FFDBlocks.POTTED_GOLDEN_DANDELION);
        WHITE_DYE = FFDItems.dyeItem("white_dye", EnumDyeColor.WHITE);
        BLACK_DYE = FFDItems.dyeItem("black_dye", EnumDyeColor.BLACK);
        BLUE_DYE = FFDItems.dyeItem("blue_dye", EnumDyeColor.BLUE);
        BROWN_DYE = FFDItems.dyeItem("brown_dye", EnumDyeColor.BROWN);
        SCAFFOLDING = ((Item)new ItemScaffolding((Block)FFDBlocks.SCAFFOLDING).setRegistryName(FFDBlocks.SCAFFOLDING.getRegistryName())).func_77655_b("farmers_future_delight.scaffolding").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        BAMBOO = ((Item)new ItemNetherPlant(FFDBlocks.BAMBOO, FFDBlocks.POTTED_BAMBOO){

            @Override
            public int getItemBurnTime(ItemStack stack) {
                return 50;
            }
        }.setRegistryName(FFDBlocks.BAMBOO.getRegistryName())).func_77655_b("farmers_future_delight.bamboo").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        LIGHT = ((Item)new ItemLightBlock(FFDBlocks.LIGHT).setRegistryName(FFDBlocks.LIGHT.getRegistryName())).func_77655_b("farmers_future_delight.light");
        CANDLE_ITEMS = FFDItems.candleItems(FFDBlocks.CANDLES);
        CANDLE = CANDLE_ITEMS[0];
        POWDER_SNOW = FFDItems.blockItem(FFDBlocks.POWDER_SNOW);
        POWDER_SNOW_BUCKET = ((Item)new ItemPowderSnowBucket().setRegistryName("farmers_future_delight", "powder_snow_bucket")).func_77655_b("farmers_future_delight.powder_snow_bucket").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        AMETHYST_SHARD = ((Item)new Item().setRegistryName("farmers_future_delight", "amethyst_shard")).func_77655_b("farmers_future_delight.amethyst_shard").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        BLACKSTONE = FFDItems.blockItem(FFDBlocks.BLACKSTONE);
        POLISHED_BLACKSTONE = FFDItems.blockItem(FFDBlocks.POLISHED_BLACKSTONE);
        POLISHED_BLACKSTONE_BRICKS = FFDItems.blockItem(FFDBlocks.POLISHED_BLACKSTONE_BRICKS);
        CRACKED_POLISHED_BLACKSTONE_BRICKS = FFDItems.blockItem(FFDBlocks.CRACKED_POLISHED_BLACKSTONE_BRICKS);
        CHISELED_POLISHED_BLACKSTONE = FFDItems.blockItem(FFDBlocks.CHISELED_POLISHED_BLACKSTONE);
        GILDED_BLACKSTONE = FFDItems.blockItem(FFDBlocks.GILDED_BLACKSTONE);
        BLACKSTONE_STAIRS = FFDItems.blockItem((Block)FFDBlocks.BLACKSTONE_STAIRS);
        POLISHED_BLACKSTONE_STAIRS = FFDItems.blockItem((Block)FFDBlocks.POLISHED_BLACKSTONE_STAIRS);
        POLISHED_BLACKSTONE_BRICK_STAIRS = FFDItems.blockItem((Block)FFDBlocks.POLISHED_BLACKSTONE_BRICK_STAIRS);
        BLACKSTONE_WALL = FFDItems.blockItem(FFDBlocks.BLACKSTONE_WALL);
        POLISHED_BLACKSTONE_WALL = FFDItems.blockItem(FFDBlocks.POLISHED_BLACKSTONE_WALL);
        POLISHED_BLACKSTONE_BRICK_WALL = FFDItems.blockItem(FFDBlocks.POLISHED_BLACKSTONE_BRICK_WALL);
        POLISHED_BLACKSTONE_BUTTON = FFDItems.blockItem((Block)FFDBlocks.POLISHED_BLACKSTONE_BUTTON);
        POLISHED_BLACKSTONE_PRESSURE_PLATE = FFDItems.blockItem((Block)FFDBlocks.POLISHED_BLACKSTONE_PRESSURE_PLATE);
        BLACKSTONE_SLAB = FFDItems.slabItem(FFDBlocks.BLACKSTONE_SLAB, FFDBlocks.BLACKSTONE_DOUBLE_SLAB);
        POLISHED_BLACKSTONE_SLAB = FFDItems.slabItem(FFDBlocks.POLISHED_BLACKSTONE_SLAB, FFDBlocks.POLISHED_BLACKSTONE_DOUBLE_SLAB);
        POLISHED_BLACKSTONE_BRICK_SLAB = FFDItems.slabItem(FFDBlocks.POLISHED_BLACKSTONE_BRICK_SLAB, FFDBlocks.POLISHED_BLACKSTONE_BRICK_DOUBLE_SLAB);
        QUARTZ_BRICKS = FFDItems.blockItem(FFDBlocks.QUARTZ_BRICKS);
        MUD = FFDItems.blockItem(FFDBlocks.MUD);
        SUSPICIOUS_SAND = FFDItems.blockItem((Block)FFDBlocks.SUSPICIOUS_SAND);
        SUSPICIOUS_GRAVEL = FFDItems.blockItem((Block)FFDBlocks.SUSPICIOUS_GRAVEL);
        SNIFFER_EGG = FFDItems.blockItem(FFDBlocks.SNIFFER_EGG);
        DECORATED_POT = FFDItems.rememberBlockItem(((Item)new ItemDecoratedPot((Block)FFDBlocks.DECORATED_POT).setRegistryName(FFDBlocks.DECORATED_POT.getRegistryName())).func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE), (Block)FFDBlocks.DECORATED_POT);
        CHISELED_BOOKSHELF = FFDItems.blockItem((Block)FFDBlocks.CHISELED_BOOKSHELF);
        PIGLIN_HEAD = FFDItems.rememberBlockItem(((Item)new ItemPiglinHead(FFDBlocks.PIGLIN_HEAD).setRegistryName("farmers_future_delight", "piglin_head")).func_77655_b("farmers_future_delight.piglin_head").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE), (Block)FFDBlocks.PIGLIN_HEAD);
        TORCHFLOWER = FFDItems.flowerItem((Block)FFDBlocks.TORCHFLOWER, FFDBlocks.POTTED_TORCHFLOWER);
        PITCHER_PLANT = FFDItems.blockItem((Block)FFDBlocks.PITCHER_PLANT);
        TORCHFLOWER_SEEDS = FFDItems.seedItem("torchflower_seeds", (Block)FFDBlocks.TORCHFLOWER_CROP);
        PITCHER_POD = FFDItems.seedItem("pitcher_pod", (Block)FFDBlocks.PITCHER_CROP);
        BRUSH = ((Item)new ItemBrush().setRegistryName("farmers_future_delight", "brush")).func_77655_b("farmers_future_delight.brush").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        VANILLA_SPAWN_EGGS = new ItemVanillaSpawnEgg[]{new ItemVanillaSpawnEgg("iron_golem", "villager_golem", true), new ItemVanillaSpawnEgg("snow_golem", "snowman", true), new ItemVanillaSpawnEgg("ender_dragon", "ender_dragon", false), new ItemVanillaSpawnEgg("wither", "wither", false)};
        POTTERY_SHERDS = (Item[])Stream.of("angler", "archer", "arms_up", "blade", "brewer", "burn", "danger", "explorer", "friend", "heart", "heartbreak", "howl", "miner", "mourner", "plenty", "prize", "sheaf", "shelter", "skull", "snort").map(pattern -> FFDItems.simpleItem(pattern + "_pottery_sherd")).toArray(Item[]::new);
        FROGSPAWN = FFDItems.blockItem(FFDBlocks.FROGSPAWN);
        SCULK = FFDItems.blockItem(FFDBlocks.SCULK);
        SCULK_CATALYST = FFDItems.blockItem(FFDBlocks.SCULK_CATALYST);
        SCULK_VEIN = FFDItems.blockItem(FFDBlocks.SCULK_VEIN);
        SCULK_SENSOR = FFDItems.blockItem(FFDBlocks.SCULK_SENSOR);
        SCULK_SHRIEKER = FFDItems.blockItem(FFDBlocks.SCULK_SHRIEKER);
        CALIBRATED_SCULK_SENSOR = FFDItems.blockItem(FFDBlocks.CALIBRATED_SCULK_SENSOR);
        REINFORCED_DEEPSLATE = FFDItems.blockItem(FFDBlocks.REINFORCED_DEEPSLATE);
        CHISELED_SOULSHALE = FFDItems.blockItem(FFDBlocks.CHISELED_SOULSHALE);
        ECHO_SHARD = FFDItems.simpleItem("echo_shard");
        RECOVERY_COMPASS = FFDItems.simpleItem("recovery_compass");
        OCHRE_FROGLIGHT = FFDItems.blockItem((Block)FFDBlocks.OCHRE_FROGLIGHT);
        VERDANT_FROGLIGHT = FFDItems.blockItem((Block)FFDBlocks.VERDANT_FROGLIGHT);
        PEARLESCENT_FROGLIGHT = FFDItems.blockItem((Block)FFDBlocks.PEARLESCENT_FROGLIGHT);
        CHERRY_LOG = FFDItems.blockItem((Block)FFDBlocks.CHERRY_LOG);
        CHERRY_WOOD = FFDItems.blockItem((Block)FFDBlocks.CHERRY_WOOD);
        STRIPPED_CHERRY_LOG = FFDItems.blockItem((Block)FFDBlocks.STRIPPED_CHERRY_LOG);
        STRIPPED_CHERRY_WOOD = FFDItems.blockItem((Block)FFDBlocks.STRIPPED_CHERRY_WOOD);
        CHERRY_PLANKS = FFDItems.blockItem(FFDBlocks.CHERRY_PLANKS);
        CHERRY_STAIRS = FFDItems.blockItem((Block)FFDBlocks.CHERRY_STAIRS, 300);
        CHERRY_SLAB = FFDItems.slabItem(FFDBlocks.CHERRY_SLAB, FFDBlocks.CHERRY_DOUBLE_SLAB, 150);
        CHERRY_FENCE = FFDItems.blockItem((Block)FFDBlocks.CHERRY_FENCE, 300);
        CHERRY_FENCE_GATE = FFDItems.blockItem((Block)FFDBlocks.CHERRY_FENCE_GATE, 300);
        CHERRY_DOOR = FFDItems.doorItem((Block)FFDBlocks.CHERRY_DOOR, 200);
        CHERRY_TRAPDOOR = FFDItems.blockItem((Block)FFDBlocks.CHERRY_TRAPDOOR, 300);
        CHERRY_BUTTON = FFDItems.blockItem((Block)FFDBlocks.CHERRY_BUTTON, 100);
        CHERRY_PRESSURE_PLATE = FFDItems.blockItem((Block)FFDBlocks.CHERRY_PRESSURE_PLATE, 300);
        CHERRY_SIGN = FFDItems.woodSignItem(FFDBlocks.CHERRY_SIGN, FFDBlocks.CHERRY_WALL_SIGN);
        CHERRY_SAPLING = FFDItems.flowerItem((Block)FFDBlocks.CHERRY_SAPLING, FFDBlocks.POTTED_CHERRY_SAPLING);
        CHERRY_LEAVES = FFDItems.blockItem((Block)FFDBlocks.CHERRY_LEAVES);
        MANGROVE_LOG = FFDItems.blockItem((Block)FFDBlocks.MANGROVE_LOG);
        MANGROVE_WOOD = FFDItems.blockItem((Block)FFDBlocks.MANGROVE_WOOD);
        STRIPPED_MANGROVE_LOG = FFDItems.blockItem((Block)FFDBlocks.STRIPPED_MANGROVE_LOG);
        STRIPPED_MANGROVE_WOOD = FFDItems.blockItem((Block)FFDBlocks.STRIPPED_MANGROVE_WOOD);
        MANGROVE_PLANKS = FFDItems.blockItem(FFDBlocks.MANGROVE_PLANKS);
        MANGROVE_STAIRS = FFDItems.blockItem((Block)FFDBlocks.MANGROVE_STAIRS, 300);
        MANGROVE_SLAB = FFDItems.slabItem(FFDBlocks.MANGROVE_SLAB, FFDBlocks.MANGROVE_DOUBLE_SLAB, 150);
        MANGROVE_FENCE = FFDItems.blockItem((Block)FFDBlocks.MANGROVE_FENCE, 300);
        MANGROVE_FENCE_GATE = FFDItems.blockItem((Block)FFDBlocks.MANGROVE_FENCE_GATE, 300);
        MANGROVE_DOOR = FFDItems.doorItem((Block)FFDBlocks.MANGROVE_DOOR, 200);
        MANGROVE_TRAPDOOR = FFDItems.blockItem((Block)FFDBlocks.MANGROVE_TRAPDOOR, 300);
        MANGROVE_BUTTON = FFDItems.blockItem((Block)FFDBlocks.MANGROVE_BUTTON, 100);
        MANGROVE_PRESSURE_PLATE = FFDItems.blockItem((Block)FFDBlocks.MANGROVE_PRESSURE_PLATE, 300);
        MANGROVE_SIGN = FFDItems.woodSignItem(FFDBlocks.MANGROVE_SIGN, FFDBlocks.MANGROVE_WALL_SIGN);
        MANGROVE_PROPAGULE = FFDItems.flowerItem((Block)FFDBlocks.MANGROVE_PROPAGULE, FFDBlocks.POTTED_MANGROVE_PROPAGULE);
        MANGROVE_LEAVES = FFDItems.blockItem((Block)FFDBlocks.MANGROVE_LEAVES);
        MANGROVE_ROOTS = FFDItems.blockItem(FFDBlocks.MANGROVE_ROOTS, 300);
        MUDDY_MANGROVE_ROOTS = FFDItems.blockItem((Block)FFDBlocks.MUDDY_MANGROVE_ROOTS);
        BAMBOO_BLOCK = FFDItems.blockItem((Block)FFDBlocks.BAMBOO_BLOCK);
        STRIPPED_BAMBOO_BLOCK = FFDItems.blockItem((Block)FFDBlocks.STRIPPED_BAMBOO_BLOCK);
        BAMBOO_PLANKS = FFDItems.blockItem(FFDBlocks.BAMBOO_PLANKS);
        BAMBOO_MOSAIC = FFDItems.blockItem(FFDBlocks.BAMBOO_MOSAIC);
        BAMBOO_STAIRS = FFDItems.blockItem((Block)FFDBlocks.BAMBOO_STAIRS, 300);
        BAMBOO_MOSAIC_STAIRS = FFDItems.blockItem((Block)FFDBlocks.BAMBOO_MOSAIC_STAIRS, 300);
        BAMBOO_SLAB = FFDItems.slabItem(FFDBlocks.BAMBOO_SLAB, FFDBlocks.BAMBOO_DOUBLE_SLAB, 150);
        BAMBOO_MOSAIC_SLAB = FFDItems.slabItem(FFDBlocks.BAMBOO_MOSAIC_SLAB, FFDBlocks.BAMBOO_MOSAIC_DOUBLE_SLAB, 150);
        BAMBOO_FENCE = FFDItems.blockItem((Block)FFDBlocks.BAMBOO_FENCE, 300);
        BAMBOO_FENCE_GATE = FFDItems.blockItem((Block)FFDBlocks.BAMBOO_FENCE_GATE, 300);
        BAMBOO_DOOR = FFDItems.doorItem((Block)FFDBlocks.BAMBOO_DOOR, 200);
        BAMBOO_TRAPDOOR = FFDItems.blockItem((Block)FFDBlocks.BAMBOO_TRAPDOOR, 300);
        BAMBOO_BUTTON = FFDItems.blockItem((Block)FFDBlocks.BAMBOO_BUTTON, 100);
        BAMBOO_PRESSURE_PLATE = FFDItems.blockItem((Block)FFDBlocks.BAMBOO_PRESSURE_PLATE, 300);
        BAMBOO_SIGN = FFDItems.woodSignItem(FFDBlocks.BAMBOO_SIGN, FFDBlocks.BAMBOO_WALL_SIGN);
        FUTURE_BOATS = ItemFutureBoat.createItems();
        PINK_PETALS = FFDItems.rememberBlockItem(new ItemPinkPetals(FFDBlocks.PINK_PETALS).func_77637_a(FFDCreativeTab.INSTANCE), (Block)FFDBlocks.PINK_PETALS);
        PACKED_MUD = FFDItems.blockItem(FFDBlocks.PACKED_MUD);
        MUD_BRICKS = FFDItems.blockItem(FFDBlocks.MUD_BRICKS);
        MUD_BRICK_STAIRS = FFDItems.blockItem((Block)FFDBlocks.MUD_BRICK_STAIRS);
        MUD_BRICK_SLAB = FFDItems.slabItem(FFDBlocks.MUD_BRICK_SLAB, FFDBlocks.MUD_BRICK_DOUBLE_SLAB);
        MUD_BRICK_WALL = FFDItems.blockItem(FFDBlocks.MUD_BRICK_WALL);
        CRYING_OBSIDIAN = FFDItems.blockItem(FFDBlocks.CRYING_OBSIDIAN);
        TARGET = FFDItems.blockItem(FFDBlocks.TARGET);
        LODESTONE = FFDItems.blockItem(FFDBlocks.LODESTONE);
        RESPAWN_ANCHOR = FFDItems.blockItem(FFDBlocks.RESPAWN_ANCHOR);
        CHISELED_NETHER_BRICKS = FFDItems.blockItem(FFDBlocks.CHISELED_NETHER_BRICKS);
        CRACKED_NETHER_BRICKS = FFDItems.blockItem(FFDBlocks.CRACKED_NETHER_BRICKS);
        DEEPSLATE = FFDItems.blockItem((Block)FFDBlocks.DEEPSLATE);
        COBBLED_DEEPSLATE = FFDItems.blockItem(FFDBlocks.COBBLED_DEEPSLATE);
        POLISHED_DEEPSLATE = FFDItems.blockItem(FFDBlocks.POLISHED_DEEPSLATE);
        DEEPSLATE_BRICKS = FFDItems.blockItem(FFDBlocks.DEEPSLATE_BRICKS);
        CRACKED_DEEPSLATE_BRICKS = FFDItems.blockItem(FFDBlocks.CRACKED_DEEPSLATE_BRICKS);
        DEEPSLATE_TILES = FFDItems.blockItem(FFDBlocks.DEEPSLATE_TILES);
        CRACKED_DEEPSLATE_TILES = FFDItems.blockItem(FFDBlocks.CRACKED_DEEPSLATE_TILES);
        CHISELED_DEEPSLATE = FFDItems.blockItem(FFDBlocks.CHISELED_DEEPSLATE);
        TUFF = FFDItems.blockItem(FFDBlocks.TUFF);
        INFESTED_DEEPSLATE = FFDItems.blockItem((Block)FFDBlocks.INFESTED_DEEPSLATE);
        COBBLED_DEEPSLATE_STAIRS = FFDItems.blockItem((Block)FFDBlocks.COBBLED_DEEPSLATE_STAIRS);
        POLISHED_DEEPSLATE_STAIRS = FFDItems.blockItem((Block)FFDBlocks.POLISHED_DEEPSLATE_STAIRS);
        DEEPSLATE_BRICK_STAIRS = FFDItems.blockItem((Block)FFDBlocks.DEEPSLATE_BRICK_STAIRS);
        DEEPSLATE_TILE_STAIRS = FFDItems.blockItem((Block)FFDBlocks.DEEPSLATE_TILE_STAIRS);
        COBBLED_DEEPSLATE_SLAB = FFDItems.slabItem(FFDBlocks.COBBLED_DEEPSLATE_SLAB, FFDBlocks.COBBLED_DEEPSLATE_DOUBLE_SLAB);
        POLISHED_DEEPSLATE_SLAB = FFDItems.slabItem(FFDBlocks.POLISHED_DEEPSLATE_SLAB, FFDBlocks.POLISHED_DEEPSLATE_DOUBLE_SLAB);
        DEEPSLATE_BRICK_SLAB = FFDItems.slabItem(FFDBlocks.DEEPSLATE_BRICK_SLAB, FFDBlocks.DEEPSLATE_BRICK_DOUBLE_SLAB);
        DEEPSLATE_TILE_SLAB = FFDItems.slabItem(FFDBlocks.DEEPSLATE_TILE_SLAB, FFDBlocks.DEEPSLATE_TILE_DOUBLE_SLAB);
        COBBLED_DEEPSLATE_WALL = FFDItems.blockItem((Block)FFDBlocks.COBBLED_DEEPSLATE_WALL);
        POLISHED_DEEPSLATE_WALL = FFDItems.blockItem((Block)FFDBlocks.POLISHED_DEEPSLATE_WALL);
        DEEPSLATE_BRICK_WALL = FFDItems.blockItem((Block)FFDBlocks.DEEPSLATE_BRICK_WALL);
        DEEPSLATE_TILE_WALL = FFDItems.blockItem((Block)FFDBlocks.DEEPSLATE_TILE_WALL);
        DEEPSLATE_COAL_ORE = FFDItems.blockItem(FFDBlocks.DEEPSLATE_COAL_ORE);
        DEEPSLATE_IRON_ORE = FFDItems.blockItem(FFDBlocks.DEEPSLATE_IRON_ORE);
        DEEPSLATE_COPPER_ORE = FFDItems.blockItem(FFDBlocks.DEEPSLATE_COPPER_ORE);
        DEEPSLATE_GOLD_ORE = FFDItems.blockItem(FFDBlocks.DEEPSLATE_GOLD_ORE);
        DEEPSLATE_REDSTONE_ORE = FFDItems.blockItem(FFDBlocks.DEEPSLATE_REDSTONE_ORE);
        DEEPSLATE_LAPIS_ORE = FFDItems.blockItem(FFDBlocks.DEEPSLATE_LAPIS_ORE);
        DEEPSLATE_DIAMOND_ORE = FFDItems.blockItem(FFDBlocks.DEEPSLATE_DIAMOND_ORE);
        DEEPSLATE_EMERALD_ORE = FFDItems.blockItem(FFDBlocks.DEEPSLATE_EMERALD_ORE);
        COPPER_ORE = FFDItems.blockItem(FFDBlocks.COPPER_ORE);
        RAW_IRON_BLOCK = FFDItems.blockItem(FFDBlocks.RAW_IRON_BLOCK);
        RAW_GOLD_BLOCK = FFDItems.blockItem(FFDBlocks.RAW_GOLD_BLOCK);
        RAW_COPPER_BLOCK = FFDItems.blockItem(FFDBlocks.RAW_COPPER_BLOCK);
        RAW_IRON = FFDItems.simpleItem("raw_iron");
        RAW_GOLD = FFDItems.simpleItem("raw_gold");
        RAW_COPPER = FFDItems.simpleItem("raw_copper");
        RAW_ORE_ITEMS = FFDItems.rawOreItems();
        RAW_ORE_BLOCK_ITEMS = FFDItems.rawOreBlockItems();
        COPPER_INGOT = FFDItems.simpleItem("copper_ingot");
        COPPER_BLOCK_ITEMS = FFDItems.blockItems(FFDBlocks.COPPER_BLOCKS);
        WAXED_COPPER_BLOCK_ITEMS = FFDItems.blockItems(FFDBlocks.WAXED_COPPER_BLOCKS);
        CUT_COPPER_ITEMS = FFDItems.blockItems(FFDBlocks.CUT_COPPER_BLOCKS);
        WAXED_CUT_COPPER_ITEMS = FFDItems.blockItems(FFDBlocks.WAXED_CUT_COPPER_BLOCKS);
        CUT_COPPER_STAIR_ITEMS = FFDItems.blockItems((Block[])FFDBlocks.CUT_COPPER_STAIRS);
        WAXED_CUT_COPPER_STAIR_ITEMS = FFDItems.blockItems((Block[])FFDBlocks.WAXED_CUT_COPPER_STAIRS);
        CUT_COPPER_SLAB_ITEMS = FFDItems.slabItems(FFDBlocks.CUT_COPPER_SLABS, FFDBlocks.CUT_COPPER_DOUBLE_SLABS);
        WAXED_CUT_COPPER_SLAB_ITEMS = FFDItems.slabItems(FFDBlocks.WAXED_CUT_COPPER_SLABS, FFDBlocks.WAXED_CUT_COPPER_DOUBLE_SLABS);
        LIGHTNING_ROD_ITEMS = FFDItems.blockItems((Block[])FFDBlocks.LIGHTNING_RODS);
        WAXED_LIGHTNING_ROD_ITEMS = FFDItems.blockItems((Block[])FFDBlocks.WAXED_LIGHTNING_RODS);
        COPPER_BLOCK = COPPER_BLOCK_ITEMS[0];
        CUT_COPPER = CUT_COPPER_ITEMS[0];
        CUT_COPPER_STAIRS = CUT_COPPER_STAIR_ITEMS[0];
        CUT_COPPER_SLAB = CUT_COPPER_SLAB_ITEMS[0];
        LIGHTNING_ROD = LIGHTNING_ROD_ITEMS[0];
        SPYGLASS = ((Item)new ItemSpyglass().setRegistryName("farmers_future_delight", "spyglass")).func_77655_b("farmers_future_delight.spyglass").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        HONEY_BOTTLE = ((Item)new ItemHoneyBottle().setRegistryName("farmers_future_delight", "honey_bottle")).func_77655_b("farmers_future_delight.honey_bottle").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        HONEYCOMB = ((Item)new ItemHoneycomb().setRegistryName("farmers_future_delight", "honeycomb")).func_77655_b("farmers_future_delight.honeycomb").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        HONEY_BLOCK = ((Item)new ItemBlock((Block)FFDBlocks.HONEY_BLOCK).setRegistryName(FFDBlocks.HONEY_BLOCK.getRegistryName())).func_77655_b("farmers_future_delight.honey_block").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        HONEYCOMB_BLOCK = FFDItems.blockItem(FFDBlocks.HONEYCOMB_BLOCK);
        BEE_NEST = FFDItems.blockItem(FFDBlocks.BEE_NEST);
        BEEHIVE = FFDItems.blockItem(FFDBlocks.BEEHIVE);
        KELP = ((Item)new ItemKelp(FFDBlocks.KELP).setRegistryName("farmers_future_delight", "kelp")).func_77655_b("farmers_future_delight.kelp").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        DRIED_KELP = ((Item)new ItemDriedKelp().setRegistryName("farmers_future_delight", "dried_kelp")).func_77655_b("farmers_future_delight.dried_kelp").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        DRIED_KELP_BLOCK = ((Item)new ItemBlockDriedKelp(FFDBlocks.DRIED_KELP_BLOCK).setRegistryName(FFDBlocks.DRIED_KELP_BLOCK.getRegistryName())).func_77655_b("farmers_future_delight.dried_kelp_block").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        SEAGRASS = ((Item)new ItemSeagrass(FFDBlocks.SEAGRASS).setRegistryName("farmers_future_delight", "seagrass")).func_77655_b("farmers_future_delight.seagrass").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        SEA_PICKLE = ((Item)new ItemSeaPickle(FFDBlocks.SEA_PICKLE).setRegistryName("farmers_future_delight", "sea_pickle")).func_77655_b("farmers_future_delight.sea_pickle").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        CORAL_BLOCK_ITEMS = FFDItems.blockItems(FFDBlocks.CORAL_BLOCKS);
        DEAD_CORAL_BLOCK_ITEMS = FFDItems.blockItems(FFDBlocks.DEAD_CORAL_BLOCKS);
        CORAL_ITEMS = FFDItems.blockItems(FFDBlocks.CORALS);
        DEAD_CORAL_ITEMS = FFDItems.blockItems(FFDBlocks.DEAD_CORALS);
        CORAL_FAN_ITEMS = FFDItems.coralFanItems(FFDBlocks.CORAL_FANS, FFDBlocks.CORAL_WALL_FANS);
        DEAD_CORAL_FAN_ITEMS = FFDItems.coralFanItems(FFDBlocks.DEAD_CORAL_FANS, FFDBlocks.DEAD_CORAL_WALL_FANS);
        BLUE_ICE = FFDItems.blockItem(FFDBlocks.BLUE_ICE);
        WOOD_ITEMS = FFDItems.blockItems((Block[])FFDBlocks.WOODS);
        STRIPPED_LOG_ITEMS = FFDItems.blockItems((Block[])FFDBlocks.STRIPPED_LOGS);
        STRIPPED_WOOD_ITEMS = FFDItems.blockItems((Block[])FFDBlocks.STRIPPED_WOODS);
        OVERWORLD_TRAPDOOR_ITEMS = FFDItems.blockItems((Block[])FFDBlocks.OVERWORLD_TRAPDOORS);
        OVERWORLD_BUTTON_ITEMS = FFDItems.blockItems((Block[])FFDBlocks.OVERWORLD_BUTTONS);
        OVERWORLD_PRESSURE_PLATE_ITEMS = FFDItems.blockItems((Block[])FFDBlocks.OVERWORLD_PRESSURE_PLATES);
        WOOD_SIGN_ITEMS = FFDItems.woodSignItems();
        HANGING_SIGNS = FFDItems.hangingSignItems();
        CRIMSON_SIGN = FFDItems.woodSignItem(FFDBlocks.CRIMSON_SIGN, FFDBlocks.CRIMSON_WALL_SIGN);
        WARPED_SIGN = FFDItems.woodSignItem(FFDBlocks.WARPED_SIGN, FFDBlocks.WARPED_WALL_SIGN);
        PUMPKIN = FFDItems.blockItem(FFDBlocks.PUMPKIN);
        PRISMARINE_STAIR_ITEMS = FFDItems.blockItems((Block[])FFDBlocks.PRISMARINE_STAIRS);
        PRISMARINE_SLAB_ITEMS = FFDItems.slabItems(FFDBlocks.PRISMARINE_SLABS, FFDBlocks.PRISMARINE_DOUBLE_SLABS);
        NAUTILUS_SHELL = FFDItems.simpleItem("nautilus_shell");
        HEART_OF_THE_SEA = ((Item)new ItemHeartOfTheSea().setRegistryName("farmers_future_delight", "heart_of_the_sea")).func_77655_b("farmers_future_delight.heart_of_the_sea").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        TRIDENT = ((Item)new ItemTrident().setRegistryName("farmers_future_delight", "trident")).func_77655_b("farmers_future_delight.trident").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        WARPED_FUNGUS_ON_A_STICK = ((Item)new ItemWarpedFungusOnAStick().setRegistryName("farmers_future_delight", "warped_fungus_on_a_stick")).func_77655_b("farmers_future_delight.warped_fungus_on_a_stick").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        CROSSBOW = ((Item)new ItemCrossbow().setRegistryName("farmers_future_delight", "crossbow")).func_77655_b("farmers_future_delight.crossbow").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        CONDUIT = FFDItems.blockItem((Block)FFDBlocks.CONDUIT);
        COD_BUCKET = FFDItems.fishBucket("cod");
        SALMON_BUCKET = FFDItems.fishBucket("salmon");
        PUFFERFISH_BUCKET = FFDItems.fishBucket("pufferfish");
        TROPICAL_FISH_BUCKET = FFDItems.fishBucket("tropical_fish");
        TADPOLE_BUCKET = ((Item)new ItemFishBucket("tadpole", FFDSounds.BUCKET_EMPTY_TADPOLE).setRegistryName("farmers_future_delight", "tadpole_bucket")).func_77655_b("farmers_future_delight.tadpole_bucket").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        FISH_BUCKETS = new Item[]{COD_BUCKET, SALMON_BUCKET, PUFFERFISH_BUCKET, TROPICAL_FISH_BUCKET};
        TURTLE_EGG = ((Item)new ItemTurtleEgg(FFDBlocks.TURTLE_EGG).setRegistryName(FFDBlocks.TURTLE_EGG.getRegistryName())).func_77655_b("farmers_future_delight.turtle_egg").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        TURTLE_SCUTE = ((Item)new Item().setRegistryName("farmers_future_delight", "turtle_scute")).func_77655_b("farmers_future_delight.turtle_scute").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        TURTLE_HELMET = ((Item)new ItemTurtleHelmet(TURTLE_SCUTE_ARMOR).setRegistryName("farmers_future_delight", "turtle_helmet")).func_77655_b("farmers_future_delight.turtle_helmet").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        AXOLOTL_BUCKET = ((Item)new ItemAxolotlBucket().setRegistryName("farmers_future_delight", "axolotl_bucket")).func_77655_b("farmers_future_delight.axolotl_bucket").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        GOAT_HORN = ((Item)new ItemGoatHorn().setRegistryName("farmers_future_delight", "goat_horn")).func_77655_b("farmers_future_delight.goat_horn").func_77637_a((CreativeTabs)FFDCreativeTab.INSTANCE);
        CRIMSON_NYLIUM = FFDItems.blockItem(FFDBlocks.CRIMSON_NYLIUM);
        WARPED_NYLIUM = FFDItems.blockItem(FFDBlocks.WARPED_NYLIUM);
        CRIMSON_FUNGUS = FFDItems.netherPlantItem((Block)FFDBlocks.CRIMSON_FUNGUS, FFDBlocks.POTTED_CRIMSON_FUNGUS);
        WARPED_FUNGUS = FFDItems.netherPlantItem((Block)FFDBlocks.WARPED_FUNGUS, FFDBlocks.POTTED_WARPED_FUNGUS);
        CRIMSON_ROOTS = FFDItems.netherPlantItem((Block)FFDBlocks.CRIMSON_ROOTS, FFDBlocks.POTTED_CRIMSON_ROOTS);
        WARPED_ROOTS = FFDItems.netherPlantItem((Block)FFDBlocks.WARPED_ROOTS, FFDBlocks.POTTED_WARPED_ROOTS);
        NETHER_SPROUTS = FFDItems.blockItem((Block)FFDBlocks.NETHER_SPROUTS);
        WEEPING_VINES = FFDItems.netherVineItem(FFDBlocks.WEEPING_VINES);
        TWISTING_VINES = FFDItems.netherVineItem(FFDBlocks.TWISTING_VINES);
        CRIMSON_STEM = FFDItems.blockItem((Block)FFDBlocks.CRIMSON_STEM);
        STRIPPED_CRIMSON_STEM = FFDItems.blockItem((Block)FFDBlocks.STRIPPED_CRIMSON_STEM);
        CRIMSON_HYPHAE = FFDItems.blockItem((Block)FFDBlocks.CRIMSON_HYPHAE);
        STRIPPED_CRIMSON_HYPHAE = FFDItems.blockItem((Block)FFDBlocks.STRIPPED_CRIMSON_HYPHAE);
        WARPED_STEM = FFDItems.blockItem((Block)FFDBlocks.WARPED_STEM);
        STRIPPED_WARPED_STEM = FFDItems.blockItem((Block)FFDBlocks.STRIPPED_WARPED_STEM);
        WARPED_HYPHAE = FFDItems.blockItem((Block)FFDBlocks.WARPED_HYPHAE);
        STRIPPED_WARPED_HYPHAE = FFDItems.blockItem((Block)FFDBlocks.STRIPPED_WARPED_HYPHAE);
        WARPED_WART_BLOCK = FFDItems.blockItem(FFDBlocks.WARPED_WART_BLOCK);
        SHROOMLIGHT = FFDItems.blockItem(FFDBlocks.SHROOMLIGHT);
        CRIMSON_PLANKS = FFDItems.blockItem(FFDBlocks.CRIMSON_PLANKS);
        WARPED_PLANKS = FFDItems.blockItem(FFDBlocks.WARPED_PLANKS);
        CRIMSON_STAIRS = FFDItems.blockItem((Block)FFDBlocks.CRIMSON_STAIRS);
        WARPED_STAIRS = FFDItems.blockItem((Block)FFDBlocks.WARPED_STAIRS);
        CRIMSON_SLAB = FFDItems.slabItem(FFDBlocks.CRIMSON_SLAB, FFDBlocks.CRIMSON_DOUBLE_SLAB);
        WARPED_SLAB = FFDItems.slabItem(FFDBlocks.WARPED_SLAB, FFDBlocks.WARPED_DOUBLE_SLAB);
        CRIMSON_FENCE = FFDItems.blockItem((Block)FFDBlocks.CRIMSON_FENCE);
        WARPED_FENCE = FFDItems.blockItem((Block)FFDBlocks.WARPED_FENCE);
        CRIMSON_FENCE_GATE = FFDItems.blockItem((Block)FFDBlocks.CRIMSON_FENCE_GATE);
        WARPED_FENCE_GATE = FFDItems.blockItem((Block)FFDBlocks.WARPED_FENCE_GATE);
        CRIMSON_DOOR = FFDItems.doorItem((Block)FFDBlocks.CRIMSON_DOOR);
        WARPED_DOOR = FFDItems.doorItem((Block)FFDBlocks.WARPED_DOOR);
        CRIMSON_TRAPDOOR = FFDItems.blockItem((Block)FFDBlocks.CRIMSON_TRAPDOOR);
        WARPED_TRAPDOOR = FFDItems.blockItem((Block)FFDBlocks.WARPED_TRAPDOOR);
        CRIMSON_BUTTON = FFDItems.blockItem((Block)FFDBlocks.CRIMSON_BUTTON);
        WARPED_BUTTON = FFDItems.blockItem((Block)FFDBlocks.WARPED_BUTTON);
        CRIMSON_PRESSURE_PLATE = FFDItems.blockItem((Block)FFDBlocks.CRIMSON_PRESSURE_PLATE);
        WARPED_PRESSURE_PLATE = FFDItems.blockItem((Block)FFDBlocks.WARPED_PRESSURE_PLATE);
        FFDItems.rememberBlockItem(MOSS_BLOCK, FFDBlocks.MOSS_BLOCK);
        FFDItems.rememberBlockItem(MOSS_CARPET, FFDBlocks.MOSS_CARPET);
        FFDItems.rememberBlockItem(AZALEA, (Block)FFDBlocks.AZALEA);
        FFDItems.rememberBlockItem(FLOWERING_AZALEA, (Block)FFDBlocks.FLOWERING_AZALEA);
        FFDItems.rememberBlockItem(AZALEA_LEAVES, (Block)FFDBlocks.AZALEA_LEAVES);
        FFDItems.rememberBlockItem(FLOWERING_AZALEA_LEAVES, (Block)FFDBlocks.FLOWERING_AZALEA_LEAVES);
        FFDItems.rememberBlockItem(SMALL_DRIPLEAF, FFDBlocks.SMALL_DRIPLEAF);
        FFDItems.rememberBlockItem(ROOTED_DIRT, FFDBlocks.ROOTED_DIRT);
        FFDItems.rememberBlockItem(HANGING_ROOTS, FFDBlocks.HANGING_ROOTS);
        FFDItems.rememberBlockItem(SPORE_BLOSSOM, FFDBlocks.SPORE_BLOSSOM);
        FFDItems.rememberBlockItem(GLOW_LICHEN, FFDBlocks.GLOW_LICHEN);
        FFDItems.rememberBlockItem(LIGHT, FFDBlocks.LIGHT);
        FFDItems.rememberBlockItem(HONEY_BLOCK, FFDBlocks.HONEY_BLOCK);
        FFDItems.rememberBlockItem(HONEYCOMB_BLOCK, FFDBlocks.HONEYCOMB_BLOCK);
        FFDItems.rememberBlockItem(BEE_NEST, FFDBlocks.BEE_NEST);
        FFDItems.rememberBlockItem(BEEHIVE, FFDBlocks.BEEHIVE);
        FFDItems.rememberBlockItem(KELP, (Block)FFDBlocks.KELP);
        FFDItems.rememberBlockItem(DRIED_KELP_BLOCK, FFDBlocks.DRIED_KELP_BLOCK);
        FFDItems.rememberBlockItem(SEAGRASS, (Block)FFDBlocks.SEAGRASS);
        FFDItems.rememberBlockItem(SEA_PICKLE, (Block)FFDBlocks.SEA_PICKLE);
        FFDItems.rememberBlockItem(TURTLE_EGG, FFDBlocks.TURTLE_EGG);
        STONE_DECOR_ITEMS = FFDStoneDecor.createItems();
    }

    private static final class FeatureBinding {
        private final FFDConfig.FeatureMode mode;
        private final FFDCompat.Feature feature;

        private FeatureBinding(FFDConfig.FeatureMode mode, FFDCompat.Feature feature) {
            this.mode = mode;
            this.feature = feature;
        }
    }
}

