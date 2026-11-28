package com.canoestudio.retrofuturecore.common.registry;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import com.canoestudio.retrofuturecore.common.block.BlockWoodStandingSign;
import com.canoestudio.retrofuturecore.common.block.BlockWoodWallSign;
import net.minecraft.item.Item.ToolMaterial;
import com.canoestudio.retrofuturecore.common.item.ItemScaffolding;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemDoor;
import net.minecraft.item.ItemSlab;
import net.minecraft.item.ItemStack;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemArmor.ArmorMaterial;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.common.util.EnumHelper;

import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.api.RFCThemeAvailability;
import com.canoestudio.retrofuturecore.api.lushcave.LushCavesContentSupport;
import com.canoestudio.retrofuturecore.common.RFCCompat;
import com.canoestudio.retrofuturecore.common.RFCConfig;
import com.canoestudio.retrofuturecore.common.item.ItemAxolotlBucket;
import com.canoestudio.retrofuturecore.common.item.ItemBigDripleaf;
import com.canoestudio.retrofuturecore.common.item.ItemCandle;
import com.canoestudio.retrofuturecore.common.item.ItemCrossbow;
import com.canoestudio.retrofuturecore.common.item.ItemWoodSign;
import com.canoestudio.retrofuturecore.common.item.ItemGlowBerries;
import com.canoestudio.retrofuturecore.common.item.ItemGlowInkSac;
import com.canoestudio.retrofuturecore.common.item.ItemGlowItemFrame;
import com.canoestudio.retrofuturecore.common.item.ItemGoatHorn;
import com.canoestudio.retrofuturecore.common.item.ItemHoneyBottle;
import com.canoestudio.retrofuturecore.common.item.ItemHoneycomb;
import com.canoestudio.retrofuturecore.common.item.ItemHangingRoots;
import com.canoestudio.retrofuturecore.common.item.ItemLightBlock;
import com.canoestudio.retrofuturecore.common.item.ItemMusicDisc;
import com.canoestudio.retrofuturecore.common.item.ItemNetherPlant;
import com.canoestudio.retrofuturecore.common.item.ItemNetheriteAxe;
import com.canoestudio.retrofuturecore.common.item.ItemNetheriteArmor;
import com.canoestudio.retrofuturecore.common.item.ItemNetheriteBlock;
import com.canoestudio.retrofuturecore.common.item.ItemNetheriteComponent;
import com.canoestudio.retrofuturecore.common.item.ItemNetheriteHoe;
import com.canoestudio.retrofuturecore.common.item.ItemNetheriteHorseArmor;
import com.canoestudio.retrofuturecore.common.item.ItemNetheritePickaxe;
import com.canoestudio.retrofuturecore.common.item.ItemNetheriteShovel;
import com.canoestudio.retrofuturecore.common.item.ItemNetheriteSword;
import com.canoestudio.retrofuturecore.common.item.ItemNetherVine;
import com.canoestudio.retrofuturecore.common.item.ItemPowderSnowBucket;
import com.canoestudio.retrofuturecore.common.item.ItemSmallDripleaf;
import com.canoestudio.retrofuturecore.common.item.ItemSweetBerries;
import com.canoestudio.retrofuturecore.common.item.ItemSpyglass;
import com.canoestudio.retrofuturecore.common.item.ItemSuspiciousStew;
import com.canoestudio.retrofuturecore.common.item.ItemLeatherHorseArmor;
import com.canoestudio.retrofuturecore.common.item.ItemModernDye;
import com.canoestudio.retrofuturecore.common.item.ItemBannerPattern;
import net.minecraft.tileentity.BannerPattern;

public final class RFCItems {
    private static final String LUSHCAVES = LushCavesContentSupport.MODID;
    private static final Map<Item, Block> LOCAL_ITEM_BLOCKS = new IdentityHashMap<>();
    private static final Map<ResourceLocation, Block> LOCAL_BLOCKS_BY_NAME = new HashMap<>();
    private static final Map<net.minecraft.util.ResourceLocation, Item> LOCAL_BLOCK_ITEMS_BY_NAME =
            new HashMap<>();

    public static final ToolMaterial NETHERITE_TOOL_MATERIAL = EnumHelper.addToolMaterial(
            "RFC_NETHERITE", 4, 2031, 9.0F, 4.0F, 15);
    public static final ArmorMaterial NETHERITE_ARMOR_MATERIAL = EnumHelper.addArmorMaterial(
            "RFC_NETHERITE", com.canoestudio.retrofuturecore.api.netherupdate
                    .NetherUpdateContentSupport.MODID + ":netherite", 37,
            new int[] {3, 6, 8, 3},
            15, RFCSounds.NETHERITE_ARMOR_EQUIP, 3.0F);

    public static final Item SWEET_BERRIES = new ItemSweetBerries()
            .setRegistryName(com.canoestudio.retrofuturecore.api.village.VillageContentSupport.MODID,
                    "sweet_berries")
            .setTranslationKey(com.canoestudio.retrofuturecore.api.village.VillageContentSupport.MODID
                    + ".sweet_berries")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item SUSPICIOUS_STEW = new ItemSuspiciousStew()
            .setRegistryName(RetrofutureCore.MODID, "suspicious_stew")
            .setTranslationKey(RetrofutureCore.MODID + ".suspicious_stew");
    public static final Item LEATHER_HORSE_ARMOR = new ItemLeatherHorseArmor()
            .setRegistryName(RetrofutureCore.MODID, "leather_horse_armor")
            .setTranslationKey(RetrofutureCore.MODID + ".leather_horse_armor");
    public static final Item ANCIENT_DEBRIS = netheriteBlockItem(RFCBlocks.ANCIENT_DEBRIS);
    public static final Item NETHERITE_BLOCK = netheriteBlockItem(RFCBlocks.NETHERITE_BLOCK);
    public static final Item NETHERITE_SCRAP = netheriteComponent("netherite_scrap");
    public static final Item NETHERITE_INGOT = netheriteComponent("netherite_ingot");
    public static final Item NETHERITE_UPGRADE_SMITHING_TEMPLATE =
            netheriteComponent("netherite_upgrade_smithing_template");
    public static final Item NETHERITE_SWORD = netheriteGear(
            new ItemNetheriteSword(NETHERITE_TOOL_MATERIAL), "netherite_sword");
    public static final Item NETHERITE_PICKAXE = netheriteGear(
            new ItemNetheritePickaxe(NETHERITE_TOOL_MATERIAL), "netherite_pickaxe");
    public static final Item NETHERITE_AXE = netheriteGear(
            new ItemNetheriteAxe(NETHERITE_TOOL_MATERIAL), "netherite_axe");
    public static final Item NETHERITE_SHOVEL = netheriteGear(
            new ItemNetheriteShovel(NETHERITE_TOOL_MATERIAL), "netherite_shovel");
    public static final Item NETHERITE_HOE = netheriteGear(
            new ItemNetheriteHoe(NETHERITE_TOOL_MATERIAL), "netherite_hoe");
    public static final Item NETHERITE_HELMET = netheriteArmor(
            net.minecraft.inventory.EntityEquipmentSlot.HEAD, "netherite_helmet");
    public static final Item NETHERITE_CHESTPLATE = netheriteArmor(
            net.minecraft.inventory.EntityEquipmentSlot.CHEST, "netherite_chestplate");
    public static final Item NETHERITE_LEGGINGS = netheriteArmor(
            net.minecraft.inventory.EntityEquipmentSlot.LEGS, "netherite_leggings");
    public static final Item NETHERITE_BOOTS = netheriteArmor(
            net.minecraft.inventory.EntityEquipmentSlot.FEET, "netherite_boots");
    public static final Item NETHERITE_HORSE_ARMOR = netheriteGear(
            new ItemNetheriteHorseArmor(), "netherite_horse_armor");
    public static final Item[] NETHERITE_ITEMS = {
            ANCIENT_DEBRIS, NETHERITE_BLOCK, NETHERITE_SCRAP, NETHERITE_INGOT,
            NETHERITE_UPGRADE_SMITHING_TEMPLATE, NETHERITE_SWORD, NETHERITE_PICKAXE,
            NETHERITE_AXE, NETHERITE_SHOVEL, NETHERITE_HOE, NETHERITE_HELMET,
            NETHERITE_CHESTPLATE, NETHERITE_LEGGINGS, NETHERITE_BOOTS,
            NETHERITE_HORSE_ARMOR
    };

    static {
        NETHERITE_TOOL_MATERIAL.setRepairItem(new ItemStack(NETHERITE_INGOT));
        NETHERITE_ARMOR_MATERIAL.setRepairItem(new ItemStack(NETHERITE_INGOT));
    }
    public static final Item MOSS_BLOCK = new ItemBlock(RFCBlocks.MOSS_BLOCK)
            .setRegistryName(RFCBlocks.MOSS_BLOCK.getRegistryName())
            .setTranslationKey(LUSHCAVES + ".moss_block")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item MOSS_CARPET = new ItemBlock(RFCBlocks.MOSS_CARPET)
            .setRegistryName(RFCBlocks.MOSS_CARPET.getRegistryName())
            .setTranslationKey(LUSHCAVES + ".moss_carpet")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item GLOW_BERRIES = new ItemGlowBerries()
            .setRegistryName(LUSHCAVES, "glow_berries")
            .setTranslationKey(LUSHCAVES + ".glow_berries")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item AZALEA = new ItemNetherPlant(RFCBlocks.AZALEA,
            RFCBlocks.POTTED_AZALEA_BUSH)
            .setRegistryName(RFCBlocks.AZALEA.getRegistryName())
            .setTranslationKey(LUSHCAVES + ".azalea")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item FLOWERING_AZALEA = new ItemNetherPlant(RFCBlocks.FLOWERING_AZALEA,
            RFCBlocks.POTTED_FLOWERING_AZALEA_BUSH)
            .setRegistryName(RFCBlocks.FLOWERING_AZALEA.getRegistryName())
            .setTranslationKey(LUSHCAVES + ".flowering_azalea")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item AZALEA_LEAVES = new ItemBlock(RFCBlocks.AZALEA_LEAVES)
            .setRegistryName(RFCBlocks.AZALEA_LEAVES.getRegistryName())
            .setTranslationKey(LUSHCAVES + ".azalea_leaves")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item FLOWERING_AZALEA_LEAVES = new ItemBlock(RFCBlocks.FLOWERING_AZALEA_LEAVES)
            .setRegistryName(RFCBlocks.FLOWERING_AZALEA_LEAVES.getRegistryName())
            .setTranslationKey(LUSHCAVES + ".flowering_azalea_leaves")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item SMALL_DRIPLEAF = new ItemSmallDripleaf(RFCBlocks.SMALL_DRIPLEAF)
            .setRegistryName(RFCBlocks.SMALL_DRIPLEAF.getRegistryName())
            .setTranslationKey(LUSHCAVES + ".small_dripleaf")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item BIG_DRIPLEAF = new ItemBigDripleaf()
            .setRegistryName(LUSHCAVES, "big_dripleaf")
            .setTranslationKey(LUSHCAVES + ".big_dripleaf")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item ROOTED_DIRT = new ItemBlock(RFCBlocks.ROOTED_DIRT)
            .setRegistryName(RFCBlocks.ROOTED_DIRT.getRegistryName())
            .setTranslationKey(LUSHCAVES + ".rooted_dirt")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item HANGING_ROOTS = new ItemHangingRoots(RFCBlocks.HANGING_ROOTS)
            .setRegistryName(RFCBlocks.HANGING_ROOTS.getRegistryName())
            .setTranslationKey(LUSHCAVES + ".hanging_roots")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item SPORE_BLOSSOM = new ItemBlock(RFCBlocks.SPORE_BLOSSOM)
            .setRegistryName(RFCBlocks.SPORE_BLOSSOM.getRegistryName())
            .setTranslationKey(LUSHCAVES + ".spore_blossom")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item GLOW_LICHEN = new ItemBlock(RFCBlocks.GLOW_LICHEN)
            .setRegistryName(RFCBlocks.GLOW_LICHEN.getRegistryName())
            .setTranslationKey(LUSHCAVES + ".glow_lichen")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item GLOW_INK_SAC = new ItemGlowInkSac()
            .setRegistryName(LUSHCAVES, "glow_ink_sac")
            .setTranslationKey(LUSHCAVES + ".glow_ink_sac")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item GLOW_ITEM_FRAME = new ItemGlowItemFrame()
            .setRegistryName(LUSHCAVES, "glow_item_frame")
            .setTranslationKey(LUSHCAVES + ".glow_item_frame")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item PHANTOM_MEMBRANE = new Item()
            .setRegistryName(RetrofutureCore.MODID, "phantom_membrane")
            .setTranslationKey(RetrofutureCore.MODID + ".phantom_membrane")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item MUSIC_DISC_OTHERSIDE =
            new ItemMusicDisc("otherside", RFCSounds.MUSIC_DISC_OTHERSIDE);
    public static final Item MUSIC_DISC_PIGSTEP = new ItemMusicDisc("pigstep", RFCSounds.MUSIC_DISC_PIGSTEP);
    public static final Item AMETHYST_BLOCK = blockItem(RFCBlocks.AMETHYST_BLOCK);
    public static final Item BUDDING_AMETHYST = blockItem(RFCBlocks.BUDDING_AMETHYST);
    public static final Item SMALL_AMETHYST_BUD = blockItem(RFCBlocks.SMALL_AMETHYST_BUD);
    public static final Item MEDIUM_AMETHYST_BUD = blockItem(RFCBlocks.MEDIUM_AMETHYST_BUD);
    public static final Item LARGE_AMETHYST_BUD = blockItem(RFCBlocks.LARGE_AMETHYST_BUD);
    public static final Item AMETHYST_CLUSTER = blockItem(RFCBlocks.AMETHYST_CLUSTER);
    public static final Item CALCITE = blockItem(RFCBlocks.CALCITE);
    public static final Item BASALT = blockItem(RFCBlocks.BASALT);
    public static final Item POLISHED_BASALT = blockItem(RFCBlocks.POLISHED_BASALT);
    public static final Item NETHER_GOLD_ORE = blockItem(RFCBlocks.NETHER_GOLD_ORE);
    public static final Item SMOOTH_BASALT = blockItem(RFCBlocks.SMOOTH_BASALT);
    public static final Item TINTED_GLASS = blockItem(RFCBlocks.TINTED_GLASS);
    public static final Item DRIPSTONE_BLOCK = blockItem(RFCBlocks.DRIPSTONE_BLOCK);
    public static final Item POINTED_DRIPSTONE = blockItem(RFCBlocks.POINTED_DRIPSTONE);
    public static final Item IRON_CHAIN = blockItem(RFCBlocks.IRON_CHAIN);
    public static final Item LANTERN = blockItem(RFCBlocks.LANTERN);
    public static final Item SMOKER = blockItem(RFCBlocks.SMOKER);
    public static final Item BLAST_FURNACE = blockItem(RFCBlocks.BLAST_FURNACE);
    public static final Item BARREL = blockItem(RFCBlocks.BARREL);
    public static final Item CAMPFIRE = blockItem(RFCBlocks.CAMPFIRE);
    public static final Item SOUL_SOIL = blockItem(RFCBlocks.SOUL_SOIL);
    public static final Item SOUL_TORCH = blockItem(RFCBlocks.SOUL_TORCH);
    public static final Item SOUL_LANTERN = blockItem(RFCBlocks.SOUL_LANTERN);
    public static final Item SOUL_CAMPFIRE = blockItem(RFCBlocks.SOUL_CAMPFIRE);
    public static final Item COMPOSTER = blockItem(RFCBlocks.COMPOSTER);
    public static final Item STONECUTTER = blockItem(RFCBlocks.STONECUTTER);
    public static final Item GRINDSTONE = blockItem(RFCBlocks.GRINDSTONE);
    public static final Item CARTOGRAPHY_TABLE = blockItem(RFCBlocks.CARTOGRAPHY_TABLE);
    public static final Item LOOM = blockItem(RFCBlocks.LOOM);
    public static final Item LECTERN = blockItem(RFCBlocks.LECTERN);
    public static final Item FLETCHING_TABLE = blockItem(RFCBlocks.FLETCHING_TABLE);
    public static final Item SMITHING_TABLE = blockItem(RFCBlocks.SMITHING_TABLE);
    public static final Item BELL = blockItem(RFCBlocks.BELL);
    public static final Item JIGSAW = blockItem(RFCBlocks.JIGSAW);
    public static final Item FLOWER_BANNER_PATTERN = bannerPatternItem("flower_banner_pattern", BannerPattern.FLOWER);
    public static final Item CREEPER_BANNER_PATTERN = bannerPatternItem("creeper_banner_pattern", BannerPattern.CREEPER);
    public static final Item SKULL_BANNER_PATTERN = bannerPatternItem("skull_banner_pattern", BannerPattern.SKULL);
    public static final Item MOJANG_BANNER_PATTERN = bannerPatternItem("mojang_banner_pattern", BannerPattern.MOJANG);
    public static final Item GLOBE_BANNER_PATTERN = bannerPatternItem("globe_banner_pattern", RFCBannerPatterns.GLOBE);
    public static final Item PIGLIN_BANNER_PATTERN = bannerPatternItem("piglin_banner_pattern", RFCBannerPatterns.PIGLIN);
    public static final Item FIELD_MASONED_BANNER_PATTERN = bannerPatternItem("field_masoned_banner_pattern", BannerPattern.BRICKS);
    public static final Item BORDURE_INDENTED_BANNER_PATTERN = bannerPatternItem("bordure_indented_banner_pattern", BannerPattern.CURLY_BORDER);
    public static final Item CORNFLOWER = flowerItem(RFCBlocks.CORNFLOWER, RFCBlocks.POTTED_CORNFLOWER);
    public static final Item LILY_OF_THE_VALLEY = flowerItem(RFCBlocks.LILY_OF_THE_VALLEY, RFCBlocks.POTTED_LILY_OF_THE_VALLEY);
    public static final Item WITHER_ROSE = flowerItem(RFCBlocks.WITHER_ROSE, RFCBlocks.POTTED_WITHER_ROSE);
    public static final Item GOLDEN_DANDELION = flowerItem(RFCBlocks.GOLDEN_DANDELION, RFCBlocks.POTTED_GOLDEN_DANDELION);
    public static final Item WHITE_DYE = dyeItem("white_dye", EnumDyeColor.WHITE);
    public static final Item BLACK_DYE = dyeItem("black_dye", EnumDyeColor.BLACK);
    public static final Item BLUE_DYE = dyeItem("blue_dye", EnumDyeColor.BLUE);
    public static final Item BROWN_DYE = dyeItem("brown_dye", EnumDyeColor.BROWN);
    public static final Item SCAFFOLDING = new ItemScaffolding(RFCBlocks.SCAFFOLDING)
            .setRegistryName(RFCBlocks.SCAFFOLDING.getRegistryName())
            .setTranslationKey(com.canoestudio.retrofuturecore.api.village.VillageContentSupport.MODID
                    + ".scaffolding")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item BAMBOO =
            new ItemNetherPlant(RFCBlocks.BAMBOO, RFCBlocks.POTTED_BAMBOO) {
                @Override
                public int getItemBurnTime(ItemStack stack) {
                    return 50;
                }
            }.setRegistryName(RFCBlocks.BAMBOO.getRegistryName())
                    .setTranslationKey(com.canoestudio.retrofuturecore.api.village
                            .VillageContentSupport.MODID + ".bamboo")
                    .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item LIGHT = new ItemLightBlock(RFCBlocks.LIGHT)
            .setRegistryName(RFCBlocks.LIGHT.getRegistryName())
            .setTranslationKey(LUSHCAVES + ".light");
    public static final Item[] CANDLE_ITEMS = candleItems(RFCBlocks.CANDLES);
    public static final Item CANDLE = CANDLE_ITEMS[0];
    public static final Item POWDER_SNOW = blockItem(RFCBlocks.POWDER_SNOW);
    public static final Item POWDER_SNOW_BUCKET = new ItemPowderSnowBucket()
            .setRegistryName(LUSHCAVES, "powder_snow_bucket")
            .setTranslationKey(LUSHCAVES + ".powder_snow_bucket")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item AMETHYST_SHARD = new Item()
            .setRegistryName(LUSHCAVES, "amethyst_shard")
            .setTranslationKey(LUSHCAVES + ".amethyst_shard")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item BLACKSTONE = blockItem(RFCBlocks.BLACKSTONE);
    public static final Item POLISHED_BLACKSTONE = blockItem(RFCBlocks.POLISHED_BLACKSTONE);
    public static final Item POLISHED_BLACKSTONE_BRICKS = blockItem(RFCBlocks.POLISHED_BLACKSTONE_BRICKS);
    public static final Item CRACKED_POLISHED_BLACKSTONE_BRICKS = blockItem(RFCBlocks.CRACKED_POLISHED_BLACKSTONE_BRICKS);
    public static final Item CHISELED_POLISHED_BLACKSTONE = blockItem(RFCBlocks.CHISELED_POLISHED_BLACKSTONE);
    public static final Item GILDED_BLACKSTONE = blockItem(RFCBlocks.GILDED_BLACKSTONE);
    public static final Item BLACKSTONE_STAIRS = blockItem(RFCBlocks.BLACKSTONE_STAIRS);
    public static final Item POLISHED_BLACKSTONE_STAIRS = blockItem(RFCBlocks.POLISHED_BLACKSTONE_STAIRS);
    public static final Item POLISHED_BLACKSTONE_BRICK_STAIRS = blockItem(RFCBlocks.POLISHED_BLACKSTONE_BRICK_STAIRS);
    public static final Item BLACKSTONE_WALL = blockItem(RFCBlocks.BLACKSTONE_WALL);
    public static final Item POLISHED_BLACKSTONE_WALL = blockItem(RFCBlocks.POLISHED_BLACKSTONE_WALL);
    public static final Item POLISHED_BLACKSTONE_BRICK_WALL = blockItem(RFCBlocks.POLISHED_BLACKSTONE_BRICK_WALL);
    public static final Item POLISHED_BLACKSTONE_BUTTON = blockItem(RFCBlocks.POLISHED_BLACKSTONE_BUTTON);
    public static final Item POLISHED_BLACKSTONE_PRESSURE_PLATE = blockItem(RFCBlocks.POLISHED_BLACKSTONE_PRESSURE_PLATE);
    public static final Item BLACKSTONE_SLAB = slabItem(
            RFCBlocks.BLACKSTONE_SLAB, RFCBlocks.BLACKSTONE_DOUBLE_SLAB);
    public static final Item POLISHED_BLACKSTONE_SLAB = slabItem(
            RFCBlocks.POLISHED_BLACKSTONE_SLAB, RFCBlocks.POLISHED_BLACKSTONE_DOUBLE_SLAB);
    public static final Item POLISHED_BLACKSTONE_BRICK_SLAB = slabItem(
            RFCBlocks.POLISHED_BLACKSTONE_BRICK_SLAB, RFCBlocks.POLISHED_BLACKSTONE_BRICK_DOUBLE_SLAB);
    public static final Item QUARTZ_BRICKS = blockItem(RFCBlocks.QUARTZ_BRICKS);
    public static final Item CRYING_OBSIDIAN = blockItem(RFCBlocks.CRYING_OBSIDIAN);
    public static final Item TARGET = blockItem(RFCBlocks.TARGET);
    public static final Item LODESTONE = blockItem(RFCBlocks.LODESTONE);
    public static final Item RESPAWN_ANCHOR = blockItem(RFCBlocks.RESPAWN_ANCHOR);
    public static final Item CHISELED_NETHER_BRICKS = blockItem(RFCBlocks.CHISELED_NETHER_BRICKS);
    public static final Item CRACKED_NETHER_BRICKS = blockItem(RFCBlocks.CRACKED_NETHER_BRICKS);
    public static final Item DEEPSLATE = blockItem(RFCBlocks.DEEPSLATE);
    public static final Item COBBLED_DEEPSLATE = blockItem(RFCBlocks.COBBLED_DEEPSLATE);
    public static final Item POLISHED_DEEPSLATE = blockItem(RFCBlocks.POLISHED_DEEPSLATE);
    public static final Item DEEPSLATE_BRICKS = blockItem(RFCBlocks.DEEPSLATE_BRICKS);
    public static final Item CRACKED_DEEPSLATE_BRICKS = blockItem(RFCBlocks.CRACKED_DEEPSLATE_BRICKS);
    public static final Item DEEPSLATE_TILES = blockItem(RFCBlocks.DEEPSLATE_TILES);
    public static final Item CRACKED_DEEPSLATE_TILES = blockItem(RFCBlocks.CRACKED_DEEPSLATE_TILES);
    public static final Item CHISELED_DEEPSLATE = blockItem(RFCBlocks.CHISELED_DEEPSLATE);
    public static final Item TUFF = blockItem(RFCBlocks.TUFF);
    public static final Item INFESTED_DEEPSLATE = blockItem(RFCBlocks.INFESTED_DEEPSLATE);
    public static final Item COBBLED_DEEPSLATE_STAIRS = blockItem(RFCBlocks.COBBLED_DEEPSLATE_STAIRS);
    public static final Item POLISHED_DEEPSLATE_STAIRS = blockItem(RFCBlocks.POLISHED_DEEPSLATE_STAIRS);
    public static final Item DEEPSLATE_BRICK_STAIRS = blockItem(RFCBlocks.DEEPSLATE_BRICK_STAIRS);
    public static final Item DEEPSLATE_TILE_STAIRS = blockItem(RFCBlocks.DEEPSLATE_TILE_STAIRS);
    public static final Item COBBLED_DEEPSLATE_SLAB = slabItem(
            RFCBlocks.COBBLED_DEEPSLATE_SLAB, RFCBlocks.COBBLED_DEEPSLATE_DOUBLE_SLAB);
    public static final Item POLISHED_DEEPSLATE_SLAB = slabItem(
            RFCBlocks.POLISHED_DEEPSLATE_SLAB, RFCBlocks.POLISHED_DEEPSLATE_DOUBLE_SLAB);
    public static final Item DEEPSLATE_BRICK_SLAB = slabItem(
            RFCBlocks.DEEPSLATE_BRICK_SLAB, RFCBlocks.DEEPSLATE_BRICK_DOUBLE_SLAB);
    public static final Item DEEPSLATE_TILE_SLAB = slabItem(
            RFCBlocks.DEEPSLATE_TILE_SLAB, RFCBlocks.DEEPSLATE_TILE_DOUBLE_SLAB);
    public static final Item COBBLED_DEEPSLATE_WALL = blockItem(RFCBlocks.COBBLED_DEEPSLATE_WALL);
    public static final Item POLISHED_DEEPSLATE_WALL = blockItem(RFCBlocks.POLISHED_DEEPSLATE_WALL);
    public static final Item DEEPSLATE_BRICK_WALL = blockItem(RFCBlocks.DEEPSLATE_BRICK_WALL);
    public static final Item DEEPSLATE_TILE_WALL = blockItem(RFCBlocks.DEEPSLATE_TILE_WALL);
    public static final Item DEEPSLATE_COAL_ORE = blockItem(RFCBlocks.DEEPSLATE_COAL_ORE);
    public static final Item DEEPSLATE_IRON_ORE = blockItem(RFCBlocks.DEEPSLATE_IRON_ORE);
    public static final Item DEEPSLATE_COPPER_ORE = blockItem(RFCBlocks.DEEPSLATE_COPPER_ORE);
    public static final Item DEEPSLATE_GOLD_ORE = blockItem(RFCBlocks.DEEPSLATE_GOLD_ORE);
    public static final Item DEEPSLATE_REDSTONE_ORE = blockItem(RFCBlocks.DEEPSLATE_REDSTONE_ORE);
    public static final Item DEEPSLATE_LAPIS_ORE = blockItem(RFCBlocks.DEEPSLATE_LAPIS_ORE);
    public static final Item DEEPSLATE_DIAMOND_ORE = blockItem(RFCBlocks.DEEPSLATE_DIAMOND_ORE);
    public static final Item DEEPSLATE_EMERALD_ORE = blockItem(RFCBlocks.DEEPSLATE_EMERALD_ORE);
    public static final Item COPPER_ORE = blockItem(RFCBlocks.COPPER_ORE);
    public static final Item RAW_IRON_BLOCK = blockItem(RFCBlocks.RAW_IRON_BLOCK);
    public static final Item RAW_GOLD_BLOCK = blockItem(RFCBlocks.RAW_GOLD_BLOCK);
    public static final Item RAW_COPPER_BLOCK = blockItem(RFCBlocks.RAW_COPPER_BLOCK);
    public static final Item RAW_IRON = simpleItem(LUSHCAVES, "raw_iron");
    public static final Item RAW_GOLD = simpleItem(LUSHCAVES, "raw_gold");
    public static final Item RAW_COPPER = simpleItem(LUSHCAVES, "raw_copper");
    public static final Item[] RAW_ORE_ITEMS = rawOreItems();
    public static final Item[] RAW_ORE_BLOCK_ITEMS = rawOreBlockItems();
    public static final Item COPPER_INGOT = simpleItem(LUSHCAVES, "copper_ingot");
    public static final Item[] COPPER_BLOCK_ITEMS = blockItems(RFCBlocks.COPPER_BLOCKS);
    public static final Item[] WAXED_COPPER_BLOCK_ITEMS = blockItems(RFCBlocks.WAXED_COPPER_BLOCKS);
    public static final Item[] CUT_COPPER_ITEMS = blockItems(RFCBlocks.CUT_COPPER_BLOCKS);
    public static final Item[] WAXED_CUT_COPPER_ITEMS = blockItems(RFCBlocks.WAXED_CUT_COPPER_BLOCKS);
    public static final Item[] CUT_COPPER_STAIR_ITEMS = blockItems(RFCBlocks.CUT_COPPER_STAIRS);
    public static final Item[] WAXED_CUT_COPPER_STAIR_ITEMS =
            blockItems(RFCBlocks.WAXED_CUT_COPPER_STAIRS);
    public static final Item[] CUT_COPPER_SLAB_ITEMS = slabItems(
            RFCBlocks.CUT_COPPER_SLABS, RFCBlocks.CUT_COPPER_DOUBLE_SLABS);
    public static final Item[] WAXED_CUT_COPPER_SLAB_ITEMS = slabItems(
            RFCBlocks.WAXED_CUT_COPPER_SLABS, RFCBlocks.WAXED_CUT_COPPER_DOUBLE_SLABS);
    public static final Item[] LIGHTNING_ROD_ITEMS = blockItems(RFCBlocks.LIGHTNING_RODS);
    public static final Item[] WAXED_LIGHTNING_ROD_ITEMS = blockItems(RFCBlocks.WAXED_LIGHTNING_RODS);
    public static final Item COPPER_BLOCK = COPPER_BLOCK_ITEMS[0];
    public static final Item CUT_COPPER = CUT_COPPER_ITEMS[0];
    public static final Item CUT_COPPER_STAIRS = CUT_COPPER_STAIR_ITEMS[0];
    public static final Item CUT_COPPER_SLAB = CUT_COPPER_SLAB_ITEMS[0];
    public static final Item LIGHTNING_ROD = LIGHTNING_ROD_ITEMS[0];
    public static final Item SPYGLASS = new ItemSpyglass()
            .setRegistryName(LUSHCAVES, "spyglass")
            .setTranslationKey(LUSHCAVES + ".spyglass")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item HONEY_BOTTLE = new ItemHoneyBottle()
            .setRegistryName(com.canoestudio.retrofuturecore.api.buzzybees
                    .BuzzyBeesContentSupport.MODID, "honey_bottle")
            .setTranslationKey(com.canoestudio.retrofuturecore.api.buzzybees
                    .BuzzyBeesContentSupport.MODID + ".honey_bottle")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item HONEYCOMB = new ItemHoneycomb()
            .setRegistryName(com.canoestudio.retrofuturecore.api.buzzybees
                    .BuzzyBeesContentSupport.MODID, "honeycomb")
            .setTranslationKey(com.canoestudio.retrofuturecore.api.buzzybees
                    .BuzzyBeesContentSupport.MODID + ".honeycomb")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item HONEY_BLOCK = new ItemBlock(RFCBlocks.HONEY_BLOCK)
            .setRegistryName(RFCBlocks.HONEY_BLOCK.getRegistryName())
            .setTranslationKey(com.canoestudio.retrofuturecore.api.buzzybees
                    .BuzzyBeesContentSupport.MODID + ".honey_block")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item HONEYCOMB_BLOCK = blockItem(RFCBlocks.HONEYCOMB_BLOCK);
    public static final Item BEE_NEST = blockItem(RFCBlocks.BEE_NEST);
    public static final Item BEEHIVE = blockItem(RFCBlocks.BEEHIVE);
    public static final Item[] WOOD_ITEMS = blockItems(RFCBlocks.WOODS);
    public static final Item[] STRIPPED_LOG_ITEMS = blockItems(RFCBlocks.STRIPPED_LOGS);
    public static final Item[] STRIPPED_WOOD_ITEMS = blockItems(RFCBlocks.STRIPPED_WOODS);
    public static final Item[] OVERWORLD_TRAPDOOR_ITEMS =
            blockItems(RFCBlocks.OVERWORLD_TRAPDOORS);
    public static final Item[] OVERWORLD_BUTTON_ITEMS =
            blockItems(RFCBlocks.OVERWORLD_BUTTONS);
    public static final Item[] OVERWORLD_PRESSURE_PLATE_ITEMS =
            blockItems(RFCBlocks.OVERWORLD_PRESSURE_PLATES);
    public static final Item[] WOOD_SIGN_ITEMS = woodSignItems();
    public static final Item CRIMSON_SIGN = woodSignItem(RFCBlocks.CRIMSON_SIGN, RFCBlocks.CRIMSON_WALL_SIGN);
    public static final Item WARPED_SIGN = woodSignItem(RFCBlocks.WARPED_SIGN, RFCBlocks.WARPED_WALL_SIGN);
    public static final Item PUMPKIN = blockItem(RFCBlocks.PUMPKIN);
    public static final Item WARPED_FUNGUS_ON_A_STICK = new com.canoestudio.retrofuturecore.common.item.ItemWarpedFungusOnAStick()
            .setRegistryName(com.canoestudio.retrofuturecore.api.netherupdate
                    .NetherUpdateContentSupport.MODID, "warped_fungus_on_a_stick")
            .setTranslationKey(com.canoestudio.retrofuturecore.api.netherupdate
                    .NetherUpdateContentSupport.MODID + ".warped_fungus_on_a_stick")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item CROSSBOW = new ItemCrossbow()
            .setRegistryName(com.canoestudio.retrofuturecore.api.village.VillageContentSupport.MODID,
                    "crossbow")
            .setTranslationKey(com.canoestudio.retrofuturecore.api.village.VillageContentSupport.MODID
                    + ".crossbow")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item AXOLOTL_BUCKET = new ItemAxolotlBucket()
            .setRegistryName(LUSHCAVES, "axolotl_bucket")
            .setTranslationKey(LUSHCAVES + ".axolotl_bucket")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item GOAT_HORN = new ItemGoatHorn()
            .setRegistryName(LUSHCAVES, "goat_horn")
            .setTranslationKey(LUSHCAVES + ".goat_horn")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item CRIMSON_NYLIUM = blockItem(RFCBlocks.CRIMSON_NYLIUM);
    public static final Item WARPED_NYLIUM = blockItem(RFCBlocks.WARPED_NYLIUM);
    public static final Item CRIMSON_FUNGUS = netherPlantItem(RFCBlocks.CRIMSON_FUNGUS,
            RFCBlocks.POTTED_CRIMSON_FUNGUS);
    public static final Item WARPED_FUNGUS = netherPlantItem(RFCBlocks.WARPED_FUNGUS,
            RFCBlocks.POTTED_WARPED_FUNGUS);
    public static final Item CRIMSON_ROOTS = netherPlantItem(RFCBlocks.CRIMSON_ROOTS,
            RFCBlocks.POTTED_CRIMSON_ROOTS);
    public static final Item WARPED_ROOTS = netherPlantItem(RFCBlocks.WARPED_ROOTS,
            RFCBlocks.POTTED_WARPED_ROOTS);
    public static final Item NETHER_SPROUTS = blockItem(RFCBlocks.NETHER_SPROUTS);
    public static final Item WEEPING_VINES = netherVineItem(RFCBlocks.WEEPING_VINES);
    public static final Item TWISTING_VINES = netherVineItem(RFCBlocks.TWISTING_VINES);
    public static final Item CRIMSON_STEM = blockItem(RFCBlocks.CRIMSON_STEM);
    public static final Item STRIPPED_CRIMSON_STEM = blockItem(RFCBlocks.STRIPPED_CRIMSON_STEM);
    public static final Item CRIMSON_HYPHAE = blockItem(RFCBlocks.CRIMSON_HYPHAE);
    public static final Item STRIPPED_CRIMSON_HYPHAE = blockItem(RFCBlocks.STRIPPED_CRIMSON_HYPHAE);
    public static final Item WARPED_STEM = blockItem(RFCBlocks.WARPED_STEM);
    public static final Item STRIPPED_WARPED_STEM = blockItem(RFCBlocks.STRIPPED_WARPED_STEM);
    public static final Item WARPED_HYPHAE = blockItem(RFCBlocks.WARPED_HYPHAE);
    public static final Item STRIPPED_WARPED_HYPHAE = blockItem(RFCBlocks.STRIPPED_WARPED_HYPHAE);
    public static final Item WARPED_WART_BLOCK = blockItem(RFCBlocks.WARPED_WART_BLOCK);
    public static final Item SHROOMLIGHT = blockItem(RFCBlocks.SHROOMLIGHT);
    public static final Item CRIMSON_PLANKS = blockItem(RFCBlocks.CRIMSON_PLANKS);
    public static final Item WARPED_PLANKS = blockItem(RFCBlocks.WARPED_PLANKS);
    public static final Item CRIMSON_STAIRS = blockItem(RFCBlocks.CRIMSON_STAIRS);
    public static final Item WARPED_STAIRS = blockItem(RFCBlocks.WARPED_STAIRS);
    public static final Item CRIMSON_SLAB = slabItem(RFCBlocks.CRIMSON_SLAB, RFCBlocks.CRIMSON_DOUBLE_SLAB);
    public static final Item WARPED_SLAB = slabItem(RFCBlocks.WARPED_SLAB, RFCBlocks.WARPED_DOUBLE_SLAB);
    public static final Item CRIMSON_FENCE = blockItem(RFCBlocks.CRIMSON_FENCE);
    public static final Item WARPED_FENCE = blockItem(RFCBlocks.WARPED_FENCE);
    public static final Item CRIMSON_FENCE_GATE = blockItem(RFCBlocks.CRIMSON_FENCE_GATE);
    public static final Item WARPED_FENCE_GATE = blockItem(RFCBlocks.WARPED_FENCE_GATE);
    public static final Item CRIMSON_DOOR = doorItem(RFCBlocks.CRIMSON_DOOR);
    public static final Item WARPED_DOOR = doorItem(RFCBlocks.WARPED_DOOR);
    public static final Item CRIMSON_TRAPDOOR = blockItem(RFCBlocks.CRIMSON_TRAPDOOR);
    public static final Item WARPED_TRAPDOOR = blockItem(RFCBlocks.WARPED_TRAPDOOR);
    public static final Item CRIMSON_BUTTON = blockItem(RFCBlocks.CRIMSON_BUTTON);
    public static final Item WARPED_BUTTON = blockItem(RFCBlocks.WARPED_BUTTON);
    public static final Item CRIMSON_PRESSURE_PLATE = blockItem(RFCBlocks.CRIMSON_PRESSURE_PLATE);
    public static final Item WARPED_PRESSURE_PLATE = blockItem(RFCBlocks.WARPED_PRESSURE_PLATE);

    static {
        rememberBlockItem(MOSS_BLOCK, RFCBlocks.MOSS_BLOCK);
        rememberBlockItem(MOSS_CARPET, RFCBlocks.MOSS_CARPET);
        rememberBlockItem(AZALEA, RFCBlocks.AZALEA);
        rememberBlockItem(FLOWERING_AZALEA, RFCBlocks.FLOWERING_AZALEA);
        rememberBlockItem(AZALEA_LEAVES, RFCBlocks.AZALEA_LEAVES);
        rememberBlockItem(FLOWERING_AZALEA_LEAVES, RFCBlocks.FLOWERING_AZALEA_LEAVES);
        rememberBlockItem(SMALL_DRIPLEAF, RFCBlocks.SMALL_DRIPLEAF);
        rememberBlockItem(ROOTED_DIRT, RFCBlocks.ROOTED_DIRT);
        rememberBlockItem(HANGING_ROOTS, RFCBlocks.HANGING_ROOTS);
        rememberBlockItem(SPORE_BLOSSOM, RFCBlocks.SPORE_BLOSSOM);
        rememberBlockItem(GLOW_LICHEN, RFCBlocks.GLOW_LICHEN);
        rememberBlockItem(LIGHT, RFCBlocks.LIGHT);
        rememberBlockItem(HONEY_BLOCK, RFCBlocks.HONEY_BLOCK);
        rememberBlockItem(HONEYCOMB_BLOCK, RFCBlocks.HONEYCOMB_BLOCK);
        rememberBlockItem(BEE_NEST, RFCBlocks.BEE_NEST);
        rememberBlockItem(BEEHIVE, RFCBlocks.BEEHIVE);
    }

    public static boolean isSweetBerryEnabled() {
        return RFCCompat.isEnabled(RFCConfig.sweetBerryMode, RFCCompat.Feature.SWEET_BERRY);
    }

    public static boolean isMossEnabled() {
        return RFCCompat.isEnabled(RFCConfig.mossMode, RFCCompat.Feature.MOSS);
    }

    public static boolean isMossWorldgenEnabled() {
        return RFCConfig.mossMode != RFCConfig.FeatureMode.DISABLED;
    }

    public static boolean isGlowBerryEnabled() {
        return RFCCompat.isEnabled(RFCConfig.glowBerryMode, RFCCompat.Feature.GLOW_BERRY);
    }

    public static boolean isGlowBerryWorldgenEnabled() {
        return RFCConfig.glowBerryMode != RFCConfig.FeatureMode.DISABLED;
    }

    public static boolean isLushCaveEnabled() {
        return RFCConfig.lushCaveMode != RFCConfig.FeatureMode.DISABLED;
    }

    public static boolean isAzaleaEnabled() {
        return RFCCompat.isEnabled(RFCConfig.azaleaMode, RFCCompat.Feature.AZALEA);
    }

    public static boolean isAzaleaWorldgenEnabled() {
        return RFCConfig.azaleaMode != RFCConfig.FeatureMode.DISABLED;
    }

    public static boolean isDripleafEnabled() {
        return RFCCompat.isEnabled(RFCConfig.dripleafMode, RFCCompat.Feature.DRIPLEAF);
    }

    public static boolean isDripleafWorldgenEnabled() {
        return RFCConfig.dripleafMode != RFCConfig.FeatureMode.DISABLED;
    }

    public static boolean isRootedDirtEnabled() {
        return RFCCompat.isEnabled(RFCConfig.rootedDirtMode, RFCCompat.Feature.ROOTED_DIRT);
    }

    public static boolean isRootedDirtWorldgenEnabled() {
        return RFCConfig.rootedDirtMode != RFCConfig.FeatureMode.DISABLED;
    }

    public static boolean isHangingRootsEnabled() {
        return RFCCompat.isEnabled(RFCConfig.hangingRootsMode, RFCCompat.Feature.HANGING_ROOTS);
    }

    public static boolean isHangingRootsWorldgenEnabled() {
        return RFCConfig.hangingRootsMode != RFCConfig.FeatureMode.DISABLED;
    }

    public static boolean isSporeBlossomEnabled() {
        return RFCCompat.isEnabled(RFCConfig.sporeBlossomMode, RFCCompat.Feature.SPORE_BLOSSOM);
    }

    public static boolean isSporeBlossomWorldgenEnabled() {
        return RFCConfig.sporeBlossomMode != RFCConfig.FeatureMode.DISABLED;
    }

    public static boolean isGlowLichenEnabled() {
        return RFCCompat.isEnabled(RFCConfig.glowLichenMode);
    }

    public static boolean isHoneyEnabled() {
        return RFCCompat.isEnabled(RFCConfig.honeyMode, RFCCompat.Feature.HONEY);
    }

    public static boolean isKelpEnabled() {
        return RFCCompat.isEnabled(RFCConfig.kelpMode, RFCCompat.Feature.KELP);
    }

    public static boolean isSeagrassEnabled() {
        return RFCCompat.isEnabled(RFCConfig.seagrassMode, RFCCompat.Feature.SEAGRASS);
    }

    public static boolean isSeaPickleEnabled() {
        return RFCCompat.isEnabled(RFCConfig.seaPickleMode, RFCCompat.Feature.SEA_PICKLE);
    }

    public static boolean isCoralEnabled() {
        return RFCCompat.isEnabled(RFCConfig.coralMode, RFCCompat.Feature.CORAL);
    }

    public static boolean isBlueIceEnabled() {
        return RFCCompat.isEnabled(RFCConfig.blueIceMode, RFCCompat.Feature.AQUATIC_DECOR);
    }

    public static boolean isStrippedWoodEnabled() {
        return RFCCompat.isEnabled(RFCConfig.strippedWoodMode,
                RFCCompat.Feature.AQUATIC_DECOR);
    }

    public static boolean isPumpkinEnabled() {
        return RFCCompat.isEnabled(RFCConfig.pumpkinMode,
                RFCCompat.Feature.AQUATIC_DECOR);
    }

    public static boolean isPrismarineDecorEnabled() {
        return RFCCompat.isEnabled(RFCConfig.prismarineDecorMode,
                RFCCompat.Feature.AQUATIC_DECOR);
    }

    public static boolean isConduitEnabled() {
        return RFCCompat.isEnabled(RFCConfig.conduitMode, RFCCompat.Feature.AQUATIC_DECOR);
    }

    public static boolean isBubbleColumnEnabled() {
        return RFCCompat.isEnabled(RFCConfig.bubbleColumnMode, RFCCompat.Feature.AQUATIC_DECOR);
    }

    public static boolean isFishEnabled() {
        return RFCCompat.isEnabled(RFCConfig.fishMode, RFCCompat.Feature.FISH);
    }

    public static boolean isTridentEnabled() {
        return RFCCompat.isEnabled(RFCConfig.tridentMode, RFCCompat.Feature.TRIDENT);
    }

    public static boolean isLocalCrossbowEnabled() {
        return RFCCompat.isEnabled(RFCConfig.crossbowMode,
                RFCCompat.Feature.CROSSBOW);
    }

    public static boolean isCrossbowItem(Item item) {
        if (item == null || item.getRegistryName() == null) {
            return false;
        }
        net.minecraft.util.ResourceLocation id = item.getRegistryName();
        return ("retrofuturevillageandpillage".equals(id.getNamespace())
                || "futuremc".equals(id.getNamespace()))
                && "crossbow".equals(id.getPath());
    }

    public static boolean isTridentStack(ItemStack stack) {
        if (stack.isEmpty() || stack.getItem().getRegistryName() == null) {
            return false;
        }
        return isTridentItem(stack.getItem());
    }

    public static boolean isTridentItem(Item item) {
        if (item == null || item.getRegistryName() == null) {
            return false;
        }
        net.minecraft.util.ResourceLocation id = item.getRegistryName();
        return ("retrofutureupdateaquatic".equals(id.getNamespace())
                && "trident".equals(id.getPath()))
                || ("futuremc".equals(id.getNamespace()) && "trident".equals(id.getPath()))
                || ("oe".equals(id.getNamespace()) && "trident".equals(id.getPath()));
    }

    public static boolean isTurtleEnabled() {
        return RFCCompat.isEnabled(RFCConfig.turtleMode, RFCCompat.Feature.TURTLE);
    }

    public static boolean isAxolotlEnabled() {
        return RFCCompat.isEnabled(RFCConfig.axolotlMode, RFCCompat.Feature.AXOLOTL);
    }

    public static boolean isGoatEnabled() {
        return RFCCompat.isEnabled(RFCConfig.goatMode);
    }

    public static boolean isPhantomEnabled() {
        return RFCCompat.isEnabled(RFCConfig.phantomMode, RFCCompat.Feature.PHANTOM);
    }

    public static boolean isOthersideEnabled() {
        return RFCCompat.isEnabled(RFCConfig.othersideMode, RFCCompat.Feature.OTHERSIDE);
    }

    public static boolean isGlowItemFrameEnabled() {
        return RFCCompat.isEnabled(RFCConfig.glowItemFrameMode,
                RFCCompat.Feature.GLOW_ITEM_FRAME);
    }

    public static boolean isSignTextEnabled() {
        return RFCCompat.isEnabled(RFCConfig.signTextMode);
    }

    public static boolean isAmethystEnabled() {
        return RFCCompat.isEnabled(RFCConfig.amethystMode, RFCCompat.Feature.AMETHYST);
    }

    public static boolean isNetheriteEnabled() {
        return RFCCompat.isEnabled(RFCConfig.netheriteMode, RFCCompat.Feature.NETHERITE);
    }

    public static boolean isBlackstoneEnabled() {
        return RFCCompat.isEnabled(RFCConfig.blackstoneMode, RFCCompat.Feature.BLACKSTONE);
    }

    public static boolean isQuartzBricksEnabled() {
        return RFCCompat.isEnabled(RFCConfig.quartzBricksMode, RFCCompat.Feature.QUARTZ_BRICKS);
    }

    public static boolean isCryingObsidianEnabled() {
        return RFCCompat.isEnabled(RFCConfig.cryingObsidianMode,
                RFCCompat.Feature.CRYING_OBSIDIAN);
    }

    public static boolean isDeepslateEnabled() {
        return RFCCompat.isEnabled(RFCConfig.deepslateMode, RFCCompat.Feature.DEEPSLATE);
    }

    public static boolean isRawOreEnabled() {
        return RFCCompat.isEnabled(RFCConfig.rawOreMode, RFCCompat.Feature.RAW_ORE);
    }

    public static boolean isRawOreMaterialEnabled(String material) {
        return RFCConfig.isRawOreMaterialEnabled(material)
                && (RFCRawOres.isCopper(material) ? isCopperEnabled() : isRawOreEnabled());
    }

    public static boolean isCopperEnabled() {
        return RFCCompat.isEnabled(RFCConfig.copperMode, RFCCompat.Feature.COPPER);
    }

    public static boolean isDripstoneEnabled() {
        return RFCCompat.isEnabled(RFCConfig.dripstoneMode, RFCCompat.Feature.DRIPSTONE);
    }

    public static boolean isIronChainEnabled() {
        return RFCCompat.isEnabled(RFCConfig.ironChainMode, RFCCompat.Feature.IRON_CHAIN);
    }

    public static boolean isLanternEnabled() {
        return RFCCompat.isEnabled(RFCConfig.lanternMode, RFCCompat.Feature.LANTERN);
    }

    private static Item flowerItem(Block flower, Block pot) {
        Item item = new ItemNetherPlant(flower, pot).setRegistryName(flower.getRegistryName())
                .setTranslationKey(flower.getTranslationKey().substring(5))
                .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
        LOCAL_ITEM_BLOCKS.put(item, flower);
        LOCAL_BLOCK_ITEMS_BY_NAME.put(item.getRegistryName(), item);
        return item;
    }

    public static boolean isFlowersEnabled() {
        return RFCCompat.isEnabled(RFCConfig.flowersMode, RFCCompat.Feature.FLOWERS);
    }

    public static boolean isBambooEnabled() {
        return RFCCompat.isEnabled(RFCConfig.bambooMode, RFCCompat.Feature.BAMBOO);
    }

    public static boolean isScaffoldingEnabled() {
        return RFCCompat.isEnabled(RFCConfig.scaffoldingMode, RFCCompat.Feature.SCAFFOLDING);
    }

    public static boolean isLightEnabled() {
        return RFCCompat.isEnabled(RFCConfig.lightBlockMode);
    }

    public static boolean isCandleEnabled() {
        return RFCCompat.isEnabled(RFCConfig.candleMode, RFCCompat.Feature.CANDLE);
    }

    public static int getCandleIndex(ItemStack stack) {
        if (stack.isEmpty()) {
            return -1;
        }
        for (int i = 0; i < CANDLE_ITEMS.length; i++) {
            ItemStack effective = effectiveStack(CANDLE_ITEMS[i]);
            if (!effective.isEmpty() && stack.getItem() == effective.getItem()
                    && stack.getMetadata() == effective.getMetadata()) {
                return i;
            }
        }
        return -1;
    }

    public static boolean isPowderSnowEnabled() {
        return RFCCompat.isEnabled(RFCConfig.powderSnowMode, RFCCompat.Feature.POWDER_SNOW);
    }

    public static boolean isCrimsonEnabled() {
        return RFCCompat.isEnabled(RFCConfig.crimsonMode, RFCCompat.Feature.CRIMSON);
    }

    public static boolean isWarpedEnabled() {
        return RFCCompat.isEnabled(RFCConfig.warpedMode, RFCCompat.Feature.WARPED);
    }

    public static boolean isCrimsonWoodEnabled() {
        return RFCCompat.isEnabled(RFCConfig.crimsonWoodMode, RFCCompat.Feature.CRIMSON_WOOD);
    }

    public static boolean isWarpedWoodEnabled() {
        return RFCCompat.isEnabled(RFCConfig.warpedWoodMode, RFCCompat.Feature.WARPED_WOOD);
    }

    public static boolean shouldRegisterBlock(Block block) {
        if (block.getRegistryName() != null) LOCAL_BLOCKS_BY_NAME.put(block.getRegistryName(), block);
        String rawOreMaterial = rawOreMaterial(block);
        if (rawOreMaterial != null && !isRawOreMaterialEnabled(rawOreMaterial)) {
            return false;
        }
        FeatureBinding binding = blockBinding(block);
        return binding == null || RFCCompat.isLocalBlockEnabled(
                binding.mode, binding.feature, block, rawBlockAliases(block));
    }

    public static boolean shouldRegisterItem(Item item) {
        String rawOreMaterial = rawOreMaterial(item);
        if (rawOreMaterial != null && !isRawOreMaterialEnabled(rawOreMaterial)) {
            return false;
        }
        FeatureBinding binding = itemBinding(item);
        return binding == null || RFCCompat.isLocalItemEnabled(
                binding.mode, binding.feature, item, LOCAL_ITEM_BLOCKS.get(item),
                rawBlockAliases(LOCAL_ITEM_BLOCKS.get(item)));
    }

    public static boolean shouldCoreRegisterBlock(Block block) {
        return block != null
                && RFCThemeAvailability.coreOwned(block.getRegistryName())
                && shouldRegisterBlock(block);
    }

    public static boolean shouldCoreRegisterItem(Item item) {
        return item != null
                && RFCThemeAvailability.coreOwned(item.getRegistryName())
                && shouldRegisterItem(item);
    }

    public static boolean isBlockRegistered(Block block) {
        return block.getRegistryName() != null
                && ForgeRegistries.BLOCKS.getValue(block.getRegistryName()) == block;
    }

    public static boolean isItemRegistered(Item item) {
        return item.getRegistryName() != null
                && ForgeRegistries.ITEMS.getValue(item.getRegistryName()) == item;
    }

    public static boolean shouldDisplayInCreativeTab(ItemStack stack) {
        if (stack.getItem() == POWDER_SNOW) {
            return false;
        }
        if (stack.isEmpty() || stack.getItem().getRegistryName() == null) {
            return true;
        }
        Item local = LOCAL_BLOCK_ITEMS_BY_NAME.get(stack.getItem().getRegistryName());
        return local == null || shouldRegisterItem(local);
    }

    public static ItemStack effectiveStack(Item local) {
        String rawOreMaterial = rawOreMaterial(local);
        if (rawOreMaterial != null && !RFCConfig.isRawOreMaterialEnabled(rawOreMaterial)) {
            return ItemStack.EMPTY;
        }
        if (isItemRegistered(local)) {
            return new ItemStack(local);
        }
        FeatureBinding binding = itemBinding(local);
        return binding == null || binding.mode != RFCConfig.FeatureMode.AUTO
                || local.getRegistryName() == null ? ItemStack.EMPTY
                : RFCCompat.getExternalItemStack(binding.feature,
                        contentPaths(local));
    }

    public static Item localBlockItem(ResourceLocation name) {
        return LOCAL_BLOCK_ITEMS_BY_NAME.get(name);
    }

    public static Block localBlock(ResourceLocation name) {
        Block block = LOCAL_BLOCKS_BY_NAME.get(name);
        if (block != null) return block;
        Item item = localBlockItem(name);
        block = LOCAL_ITEM_BLOCKS.get(item);
        if (block != null) return block;
        for (Block candidate : RFCStoneDecor.blocks()) {
            if (name.equals(candidate.getRegistryName())) return candidate;
        }
        for (Block candidate : com.google.common.collect.Iterables.concat(
                java.util.Arrays.asList(RFCBlocks.WOOD_WALL_SIGNS),
                java.util.Arrays.asList(RFCBlocks.CRIMSON_WALL_SIGN, RFCBlocks.WARPED_WALL_SIGN))) {
            if (name.equals(candidate.getRegistryName())) return candidate;
        }
        return null;
    }

    public static Block effectiveBlock(Block local) {
        IBlockState state = effectiveBlockState(local);
        return state == null ? null : state.getBlock();
    }

    public static IBlockState effectiveBlockState(Block local) {
        String rawOreMaterial = rawOreMaterial(local);
        if (rawOreMaterial != null && !RFCConfig.isRawOreMaterialEnabled(rawOreMaterial)) {
            return null;
        }
        if (isBlockRegistered(local)) {
            return local.getDefaultState();
        }
        FeatureBinding binding = blockBinding(local);
        if (binding == null || binding.mode != RFCConfig.FeatureMode.AUTO
                || local.getRegistryName() == null) {
            return null;
        }
        return RFCCompat.getExternalBlockState(binding.feature, contentPaths(local));
    }

    public static Item effectiveItem(Item local) {
        ItemStack stack = effectiveStack(local);
        return stack.isEmpty() ? null : stack.getItem();
    }

    public static ItemStack effectiveStack(Item local, int count) {
        ItemStack stack = effectiveStack(local);
        if (!stack.isEmpty()) {
            stack.setCount(count);
        }
        return stack;
    }

    private static FeatureBinding blockBinding(Block block) {
        if (oneOf(block, RFCBlocks.SOUL_SOIL, RFCBlocks.SOUL_FIRE,
                RFCBlocks.SOUL_TORCH)) {
            return binding(RFCConfig.soulFireMode, RFCCompat.Feature.SOUL_FIRE);
        }
        if (block == RFCBlocks.ANCIENT_DEBRIS || block == RFCBlocks.NETHERITE_BLOCK) {
            return binding(RFCConfig.netheriteMode, RFCCompat.Feature.NETHERITE);
        }
        if (RFCStoneDecor.contains(block)) {
            return binding(RFCConfig.stoneDecorMode, RFCCompat.Feature.STONE_DECOR);
        }
        if (block == RFCBlocks.MOSS_BLOCK || block == RFCBlocks.MOSS_CARPET) {
            return binding(RFCConfig.mossMode, RFCCompat.Feature.MOSS);
        }
        if (block == RFCBlocks.CAVE_VINES || block == RFCBlocks.CAVE_VINES_PLANT) {
            return binding(RFCConfig.glowBerryMode, RFCCompat.Feature.GLOW_BERRY);
        }
        if (block == RFCBlocks.AZALEA || block == RFCBlocks.FLOWERING_AZALEA
                || block == RFCBlocks.POTTED_AZALEA_BUSH
                || block == RFCBlocks.POTTED_FLOWERING_AZALEA_BUSH
                || block == RFCBlocks.AZALEA_LEAVES
                || block == RFCBlocks.FLOWERING_AZALEA_LEAVES) {
            return binding(RFCConfig.azaleaMode, RFCCompat.Feature.AZALEA);
        }
        if (block == RFCBlocks.SMALL_DRIPLEAF || block == RFCBlocks.BIG_DRIPLEAF
                || block == RFCBlocks.BIG_DRIPLEAF_STEM
                || block == RFCBlocks.BIG_DRIPLEAF_WATERLOGGED) {
            return binding(RFCConfig.dripleafMode, RFCCompat.Feature.DRIPLEAF);
        }
        if (block == RFCBlocks.ROOTED_DIRT) {
            return binding(RFCConfig.rootedDirtMode, RFCCompat.Feature.ROOTED_DIRT);
        }
        if (block == RFCBlocks.HANGING_ROOTS) {
            return binding(RFCConfig.hangingRootsMode, RFCCompat.Feature.HANGING_ROOTS);
        }
        if (block == RFCBlocks.SPORE_BLOSSOM) {
            return binding(RFCConfig.sporeBlossomMode, RFCCompat.Feature.SPORE_BLOSSOM);
        }
        if (oneOf(block, RFCBlocks.AMETHYST_BLOCK, RFCBlocks.BUDDING_AMETHYST,
                RFCBlocks.SMALL_AMETHYST_BUD, RFCBlocks.MEDIUM_AMETHYST_BUD,
                RFCBlocks.LARGE_AMETHYST_BUD, RFCBlocks.AMETHYST_CLUSTER,
                RFCBlocks.CALCITE, RFCBlocks.SMOOTH_BASALT, RFCBlocks.TINTED_GLASS)) {
            return binding(RFCConfig.amethystMode, RFCCompat.Feature.AMETHYST);
        }
        if (block == RFCBlocks.DRIPSTONE_BLOCK || block == RFCBlocks.POINTED_DRIPSTONE) {
            return binding(RFCConfig.dripstoneMode, RFCCompat.Feature.DRIPSTONE);
        }
        if (block == RFCBlocks.IRON_CHAIN) {
            return binding(RFCConfig.ironChainMode, RFCCompat.Feature.IRON_CHAIN);
        }
        if (oneOf(block, RFCBlocks.CORNFLOWER, RFCBlocks.LILY_OF_THE_VALLEY, RFCBlocks.WITHER_ROSE,
                RFCBlocks.POTTED_CORNFLOWER, RFCBlocks.POTTED_LILY_OF_THE_VALLEY, RFCBlocks.POTTED_WITHER_ROSE,
                RFCBlocks.GOLDEN_DANDELION, RFCBlocks.POTTED_GOLDEN_DANDELION)) {
            return binding(RFCConfig.flowersMode, RFCCompat.Feature.FLOWERS);
        }
        if (arrayContains(block, RFCBlocks.CANDLES)
                || arrayContains(block, RFCBlocks.CANDLE_CAKES)) {
            return binding(RFCConfig.candleMode, RFCCompat.Feature.CANDLE);
        }
        if (block == RFCBlocks.POWDER_SNOW) {
            return binding(RFCConfig.powderSnowMode, RFCCompat.Feature.POWDER_SNOW);
        }
        if (block != null && block.getRegistryName() != null
                && RetrofutureCore.MODID.equals(block.getRegistryName().getNamespace())
                && block.getRegistryName().getPath().contains("blackstone")) {
            return binding(RFCConfig.blackstoneMode, RFCCompat.Feature.BLACKSTONE);
        }
        if (block == RFCBlocks.BASALT || block == RFCBlocks.POLISHED_BASALT) {
            return binding(RFCConfig.basaltMode, RFCCompat.Feature.BASALT);
        }
        if (block == RFCBlocks.NETHER_GOLD_ORE) {
            return binding(RFCConfig.netherGoldOreMode, RFCCompat.Feature.NETHER_GOLD_ORE);
        }
        if (block == RFCBlocks.QUARTZ_BRICKS) {
            return binding(RFCConfig.quartzBricksMode, RFCCompat.Feature.QUARTZ_BRICKS);
        }
        if (block == RFCBlocks.CRYING_OBSIDIAN) {
            return binding(RFCConfig.cryingObsidianMode, RFCCompat.Feature.CRYING_OBSIDIAN);
        }
        if (block == RFCBlocks.CHISELED_NETHER_BRICKS || block == RFCBlocks.CRACKED_NETHER_BRICKS) {
            return binding(RFCConfig.netherBricksMode, RFCCompat.Feature.NETHER_COMPLETION);
        }
        if (block == RFCBlocks.TARGET) return binding(RFCConfig.targetMode, RFCCompat.Feature.NETHER_DEVICES);
        if (block == RFCBlocks.LODESTONE) return binding(RFCConfig.lodestoneMode, RFCCompat.Feature.NETHER_DEVICES);
        if (block == RFCBlocks.RESPAWN_ANCHOR) return binding(RFCConfig.respawnAnchorMode, RFCCompat.Feature.NETHER_DEVICES);
        if (isDeepslateBlock(block)) {
            return binding(RFCConfig.deepslateMode, RFCCompat.Feature.DEEPSLATE);
        }
        if (isRawOreBlock(block)) {
            if (RFCRawOres.isCopper(block.getRegistryName().getPath()
                    .replace("raw_", "").replace("_block", ""))) {
                return binding(RFCConfig.copperMode, RFCCompat.Feature.COPPER);
            }
            return binding(RFCConfig.rawOreMode, RFCCompat.Feature.RAW_ORE);
        }
        if (isCopperBlock(block)) {
            return binding(RFCConfig.copperMode, RFCCompat.Feature.COPPER);
        }
        if (arrayContains(block, RFCBlocks.WOODS)
                || arrayContains(block, RFCBlocks.STRIPPED_LOGS)
                || arrayContains(block, RFCBlocks.STRIPPED_WOODS)
                || arrayContains(block, RFCBlocks.OVERWORLD_TRAPDOORS)
                || arrayContains(block, RFCBlocks.OVERWORLD_TRAPDOORS_WATERLOGGED)
                || arrayContains(block, RFCBlocks.OVERWORLD_BUTTONS)
                || arrayContains(block, RFCBlocks.OVERWORLD_PRESSURE_PLATES)
                || arrayContains(block, RFCBlocks.WOOD_STANDING_SIGNS)
                || arrayContains(block, RFCBlocks.WOOD_WALL_SIGNS)) {
            return binding(RFCConfig.strippedWoodMode, RFCCompat.Feature.AQUATIC_DECOR);
        }
        if (block == RFCBlocks.PUMPKIN) {
            return binding(RFCConfig.pumpkinMode, RFCCompat.Feature.AQUATIC_DECOR);
        }
        if (oneOf(block, RFCBlocks.HONEY_BLOCK, RFCBlocks.HONEYCOMB_BLOCK,
                RFCBlocks.BEE_NEST, RFCBlocks.BEEHIVE)) {
            return binding(RFCConfig.honeyMode, RFCCompat.Feature.HONEY);
        }
        if (oneOf(block, RFCBlocks.CRIMSON_NYLIUM, RFCBlocks.CRIMSON_FUNGUS,
                RFCBlocks.CRIMSON_ROOTS, RFCBlocks.POTTED_CRIMSON_FUNGUS,
                RFCBlocks.POTTED_CRIMSON_ROOTS, RFCBlocks.WEEPING_VINES,
                RFCBlocks.WEEPING_VINES_PLANT)) {
            return binding(RFCConfig.crimsonMode, RFCCompat.Feature.CRIMSON);
        }
        if (oneOf(block, RFCBlocks.WARPED_NYLIUM, RFCBlocks.WARPED_FUNGUS,
                RFCBlocks.WARPED_ROOTS, RFCBlocks.POTTED_WARPED_FUNGUS,
                RFCBlocks.POTTED_WARPED_ROOTS, RFCBlocks.NETHER_SPROUTS,
                RFCBlocks.TWISTING_VINES, RFCBlocks.TWISTING_VINES_PLANT)) {
            return binding(RFCConfig.warpedMode, RFCCompat.Feature.WARPED);
        }
        if (block == RFCBlocks.SHROOMLIGHT) {
            return binding(combinedMode(RFCConfig.crimsonWoodMode, RFCConfig.warpedWoodMode),
                    RFCCompat.Feature.CRIMSON_WOOD);
        }
        if (isCrimsonWoodBlock(block)) {
            return binding(RFCConfig.crimsonWoodMode, RFCCompat.Feature.CRIMSON_WOOD);
        }
        if (isWarpedWoodBlock(block)) {
            return binding(RFCConfig.warpedWoodMode, RFCCompat.Feature.WARPED_WOOD);
        }
        return null;
    }

    private static FeatureBinding itemBinding(Item item) {
        if (item == WARPED_FUNGUS_ON_A_STICK) return binding(RFCConfig.striderMode, RFCCompat.Feature.STRIDER);
        if (arrayContains(item, NETHERITE_ITEMS)) {
            return binding(RFCConfig.netheriteMode, RFCCompat.Feature.NETHERITE);
        }
        if (item == FLOWER_BANNER_PATTERN || item == CREEPER_BANNER_PATTERN
                || item == SKULL_BANNER_PATTERN || item == MOJANG_BANNER_PATTERN
                || item == GLOBE_BANNER_PATTERN || item == FIELD_MASONED_BANNER_PATTERN
                || item == BORDURE_INDENTED_BANNER_PATTERN || item == PIGLIN_BANNER_PATTERN) {
            return binding(RFCConfig.loomMode, RFCCompat.Feature.LOOM);
        }
        if (item == LEATHER_HORSE_ARMOR) {
            return binding(RFCConfig.leatherHorseArmorMode, RFCCompat.Feature.LEATHER_HORSE_ARMOR);
        }
        if (item == SUSPICIOUS_STEW) {
            return binding(RFCConfig.suspiciousStewMode, RFCCompat.Feature.SUSPICIOUS_STEW);
        }
        Block localBlock = LOCAL_ITEM_BLOCKS.get(item);
        if (localBlock != null) {
            FeatureBinding block = blockBinding(localBlock);
            if (block != null) {
                return block;
            }
        }
        if (item == GLOW_BERRIES) {
            return binding(RFCConfig.glowBerryMode, RFCCompat.Feature.GLOW_BERRY);
        }
        if (item == BIG_DRIPLEAF) {
            return binding(RFCConfig.dripleafMode, RFCCompat.Feature.DRIPLEAF);
        }
        if (item == GLOW_INK_SAC) {
            return binding(RFCConfig.glowSquidMode, RFCCompat.Feature.GLOW_SQUID);
        }
        if (item == GLOW_ITEM_FRAME) {
            return binding(RFCConfig.glowItemFrameMode, RFCCompat.Feature.GLOW_ITEM_FRAME);
        }
        if (item == AXOLOTL_BUCKET) {
            return binding(RFCConfig.axolotlMode, RFCCompat.Feature.AXOLOTL);
        }
        if (item == PHANTOM_MEMBRANE) {
            return binding(RFCConfig.phantomMode, RFCCompat.Feature.PHANTOM);
        }
        if (item == MUSIC_DISC_OTHERSIDE) {
            return binding(RFCConfig.othersideMode, RFCCompat.Feature.OTHERSIDE);
        }
        if (item == MUSIC_DISC_PIGSTEP) {
            return binding(RFCConfig.pigstepMode, RFCCompat.Feature.NETHER_COMPLETION);
        }
        if (item == AMETHYST_SHARD) {
            return binding(RFCConfig.amethystMode, RFCCompat.Feature.AMETHYST);
        }
        if (arrayContains(item, RAW_ORE_ITEMS)) {
            if (item == RAW_COPPER) {
                return binding(RFCConfig.copperMode, RFCCompat.Feature.COPPER);
            }
            return binding(RFCConfig.rawOreMode, RFCCompat.Feature.RAW_ORE);
        }
        if (item == RAW_COPPER || item == COPPER_INGOT || item == SPYGLASS) {
            return binding(RFCConfig.copperMode, RFCCompat.Feature.COPPER);
        }
        if (item == HONEY_BOTTLE || item == HONEYCOMB) {
            return binding(RFCConfig.honeyMode, RFCCompat.Feature.HONEY);
        }
        if (item == POWDER_SNOW_BUCKET) {
            return binding(RFCConfig.powderSnowMode, RFCCompat.Feature.POWDER_SNOW);
        }
        return null;
    }

    private static boolean isDeepslateBlock(Block block) {
        return oneOf(block, RFCBlocks.DEEPSLATE, RFCBlocks.COBBLED_DEEPSLATE,
                RFCBlocks.POLISHED_DEEPSLATE, RFCBlocks.DEEPSLATE_BRICKS,
                RFCBlocks.CRACKED_DEEPSLATE_BRICKS, RFCBlocks.DEEPSLATE_TILES,
                RFCBlocks.CRACKED_DEEPSLATE_TILES, RFCBlocks.CHISELED_DEEPSLATE,
                RFCBlocks.TUFF, RFCBlocks.INFESTED_DEEPSLATE,
                RFCBlocks.COBBLED_DEEPSLATE_STAIRS, RFCBlocks.POLISHED_DEEPSLATE_STAIRS,
                RFCBlocks.DEEPSLATE_BRICK_STAIRS, RFCBlocks.DEEPSLATE_TILE_STAIRS,
                RFCBlocks.COBBLED_DEEPSLATE_SLAB, RFCBlocks.COBBLED_DEEPSLATE_DOUBLE_SLAB,
                RFCBlocks.POLISHED_DEEPSLATE_SLAB, RFCBlocks.POLISHED_DEEPSLATE_DOUBLE_SLAB,
                RFCBlocks.DEEPSLATE_BRICK_SLAB, RFCBlocks.DEEPSLATE_BRICK_DOUBLE_SLAB,
                RFCBlocks.DEEPSLATE_TILE_SLAB, RFCBlocks.DEEPSLATE_TILE_DOUBLE_SLAB,
                RFCBlocks.COBBLED_DEEPSLATE_WALL, RFCBlocks.POLISHED_DEEPSLATE_WALL,
                RFCBlocks.DEEPSLATE_BRICK_WALL, RFCBlocks.DEEPSLATE_TILE_WALL,
                RFCBlocks.DEEPSLATE_COAL_ORE, RFCBlocks.DEEPSLATE_IRON_ORE,
                RFCBlocks.DEEPSLATE_GOLD_ORE, RFCBlocks.DEEPSLATE_REDSTONE_ORE,
                RFCBlocks.DEEPSLATE_LAPIS_ORE, RFCBlocks.DEEPSLATE_DIAMOND_ORE,
                RFCBlocks.DEEPSLATE_EMERALD_ORE);
    }

    private static boolean isRawOreBlock(Block block) {
        return arrayContains(block, RFCBlocks.RAW_ORE_BLOCKS);
    }

    private static String rawOreMaterial(Block block) {
        for (int i = 0; i < RFCBlocks.RAW_ORE_BLOCKS.length; i++) {
            if (RFCBlocks.RAW_ORE_BLOCKS[i] == block) {
                return RFCRawOres.NAMES[i];
            }
        }
        return null;
    }

    private static String rawOreMaterial(Item item) {
        for (int i = 0; i < RAW_ORE_ITEMS.length; i++) {
            if (RAW_ORE_ITEMS[i] == item || RAW_ORE_BLOCK_ITEMS[i] == item) {
                return RFCRawOres.NAMES[i];
            }
        }
        return null;
    }

    private static String[] rawBlockAliases(Block block) {
        if (block == null) {
            return new String[0];
        }
        for (int i = 0; i < RFCBlocks.RAW_ORE_BLOCKS.length; i++) {
            if (RFCBlocks.RAW_ORE_BLOCKS[i] == block) {
                return new String[] {RFCRawOres.externalRawBlockName(RFCRawOres.NAMES[i])};
            }
        }
        return new String[0];
    }

    private static String[] contentPaths(Item local) {
        if (local == null || local.getRegistryName() == null) {
            return new String[0];
        }
        return concat(new String[] {local.getRegistryName().getPath()},
                rawBlockAliases(LOCAL_ITEM_BLOCKS.get(local)));
    }

    private static String[] contentPaths(Block local) {
        if (local == null || local.getRegistryName() == null) {
            return new String[0];
        }
        return concat(new String[] {local.getRegistryName().getPath()},
                rawBlockAliases(local));
    }

    private static String[] concat(String[] first, String[] second) {
        String[] result = new String[first.length + second.length];
        System.arraycopy(first, 0, result, 0, first.length);
        System.arraycopy(second, 0, result, first.length, second.length);
        return result;
    }

    private static boolean isCopperBlock(Block block) {
        return block == RFCBlocks.COPPER_ORE || block == RFCBlocks.DEEPSLATE_COPPER_ORE
                || block == RFCBlocks.RAW_COPPER_BLOCK
                || arrayContains(block, RFCBlocks.COPPER_BLOCKS)
                || arrayContains(block, RFCBlocks.WAXED_COPPER_BLOCKS)
                || arrayContains(block, RFCBlocks.CUT_COPPER_BLOCKS)
                || arrayContains(block, RFCBlocks.WAXED_CUT_COPPER_BLOCKS)
                || arrayContains(block, RFCBlocks.CUT_COPPER_STAIRS)
                || arrayContains(block, RFCBlocks.WAXED_CUT_COPPER_STAIRS)
                || arrayContains(block, RFCBlocks.CUT_COPPER_SLABS)
                || arrayContains(block, RFCBlocks.WAXED_CUT_COPPER_SLABS)
                || arrayContains(block, RFCBlocks.CUT_COPPER_DOUBLE_SLABS)
                || arrayContains(block, RFCBlocks.WAXED_CUT_COPPER_DOUBLE_SLABS)
                || arrayContains(block, RFCBlocks.LIGHTNING_RODS)
                || arrayContains(block, RFCBlocks.WAXED_LIGHTNING_RODS);
    }

    private static boolean isCrimsonWoodBlock(Block block) {
        return oneOf(block, RFCBlocks.CRIMSON_STEM, RFCBlocks.STRIPPED_CRIMSON_STEM,
                RFCBlocks.CRIMSON_HYPHAE, RFCBlocks.STRIPPED_CRIMSON_HYPHAE,
                RFCBlocks.CRIMSON_PLANKS,
                RFCBlocks.CRIMSON_STAIRS, RFCBlocks.CRIMSON_SLAB,
                RFCBlocks.CRIMSON_DOUBLE_SLAB, RFCBlocks.CRIMSON_FENCE,
                RFCBlocks.CRIMSON_FENCE_GATE, RFCBlocks.CRIMSON_DOOR,
                RFCBlocks.CRIMSON_TRAPDOOR, RFCBlocks.CRIMSON_BUTTON,
                RFCBlocks.CRIMSON_PRESSURE_PLATE, RFCBlocks.CRIMSON_SIGN, RFCBlocks.CRIMSON_WALL_SIGN);
    }

    private static boolean isWarpedWoodBlock(Block block) {
        return oneOf(block, RFCBlocks.WARPED_STEM, RFCBlocks.STRIPPED_WARPED_STEM,
                RFCBlocks.WARPED_HYPHAE, RFCBlocks.STRIPPED_WARPED_HYPHAE,
                RFCBlocks.WARPED_WART_BLOCK, RFCBlocks.WARPED_PLANKS,
                RFCBlocks.WARPED_STAIRS, RFCBlocks.WARPED_SLAB,
                RFCBlocks.WARPED_DOUBLE_SLAB, RFCBlocks.WARPED_FENCE,
                RFCBlocks.WARPED_FENCE_GATE, RFCBlocks.WARPED_DOOR,
                RFCBlocks.WARPED_TRAPDOOR, RFCBlocks.WARPED_BUTTON,
                RFCBlocks.WARPED_PRESSURE_PLATE, RFCBlocks.WARPED_SIGN, RFCBlocks.WARPED_WALL_SIGN);
    }

    private static boolean oneOf(Object target, Object... values) {
        for (Object value : values) {
            if (target == value) {
                return true;
            }
        }
        return false;
    }

    private static boolean arrayContains(Object target, Object[] values) {
        return oneOf(target, values);
    }

    private static RFCConfig.FeatureMode combinedMode(RFCConfig.FeatureMode first,
                                                      RFCConfig.FeatureMode second) {
        if (first == RFCConfig.FeatureMode.ENABLED || second == RFCConfig.FeatureMode.ENABLED) {
            return RFCConfig.FeatureMode.ENABLED;
        }
        if (first == RFCConfig.FeatureMode.AUTO || second == RFCConfig.FeatureMode.AUTO) {
            return RFCConfig.FeatureMode.AUTO;
        }
        return RFCConfig.FeatureMode.DISABLED;
    }

    private static FeatureBinding binding(RFCConfig.FeatureMode mode,
                                          RFCCompat.Feature feature) {
        return new FeatureBinding(mode, feature);
    }

    private static final class FeatureBinding {
        private final RFCConfig.FeatureMode mode;
        private final RFCCompat.Feature feature;

        private FeatureBinding(RFCConfig.FeatureMode mode, RFCCompat.Feature feature) {
            this.mode = mode;
            this.feature = feature;
        }
    }

    static ItemBlock blockItem(Block block) {
        ItemBlock item = new ItemBlock(block) {
            @Override
            public boolean placeBlockAt(ItemStack stack, EntityPlayer player, World world,
                                        BlockPos pos, EnumFacing side, float hitX,
                                        float hitY, float hitZ, IBlockState state) {
                return super.placeBlockAt(stack, player, world, pos, side,
                        hitX, hitY, hitZ, state);
            }

            @Override
            public int getItemBurnTime(ItemStack stack) {
                if (arrayContains(block, RFCBlocks.OVERWORLD_BUTTONS)) {
                    return 100;
                }
                if (arrayContains(block, RFCBlocks.WOODS)
                        || arrayContains(block, RFCBlocks.STRIPPED_LOGS)
                        || arrayContains(block, RFCBlocks.STRIPPED_WOODS)
                        || arrayContains(block, RFCBlocks.OVERWORLD_TRAPDOORS)
                        || arrayContains(block, RFCBlocks.OVERWORLD_PRESSURE_PLATES)) {
                    return 300;
                }
                return 0;
            }
        };
        item.setRegistryName(block.getRegistryName());
        item.setTranslationKey(block.getRegistryName().getNamespace() + "."
                + block.getRegistryName().getPath());
        item.setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
        return rememberBlockItem(item, block);
    }

    private static Item simpleItem(String name) {
        return simpleItem(RetrofutureCore.MODID, name);
    }

    private static Item simpleItem(String namespace, String name) {
        return new Item()
                .setRegistryName(namespace, name)
                .setTranslationKey(namespace + "." + name)
                .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    }

    private static Item netheriteComponent(String name) {
        return netheriteGear(new ItemNetheriteComponent(), name);
    }

    private static Item netheriteGear(Item item, String name) {
        String namespace = com.canoestudio.retrofuturecore.api.netherupdate
                .NetherUpdateContentSupport.MODID;
        item.setRegistryName(namespace, name);
        item.setTranslationKey(namespace + "." + name);
        item.setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
        return item;
    }

    private static Item netheriteArmor(net.minecraft.inventory.EntityEquipmentSlot slot,
                                       String name) {
        return netheriteGear(new ItemNetheriteArmor(NETHERITE_ARMOR_MATERIAL, slot), name);
    }

    private static Item netheriteBlockItem(Block block) {
        Item item = new ItemNetheriteBlock(block);
        item.setRegistryName(block.getRegistryName());
        item.setTranslationKey(block.getRegistryName().getNamespace() + "."
                + block.getRegistryName().getPath());
        return rememberBlockItem(item, block);
    }

    private static Item dyeItem(String name, EnumDyeColor color) {
        return new ItemModernDye(color)
                .setRegistryName(RetrofutureCore.MODID, name)
                .setTranslationKey(RetrofutureCore.MODID + "." + name)
                .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    }

    private static Item bannerPatternItem(String name, BannerPattern pattern) {
        String namespace = pattern == RFCBannerPatterns.PIGLIN
                ? com.canoestudio.retrofuturecore.api.netherupdate
                        .NetherUpdateContentSupport.MODID
                : RetrofutureCore.MODID;
        return new ItemBannerPattern(pattern)
                .setRegistryName(namespace, name)
                .setTranslationKey(namespace + "." + name)
                .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    }

    private static Item[] blockItems(Block[] blocks) {
        Item[] items = new Item[blocks.length];
        for (int i = 0; i < blocks.length; i++) {
            items[i] = blockItem(blocks[i]);
        }
        return items;
    }

    private static Item[] woodSignItems() {
        Item[] items = new Item[RFCBlocks.WOOD_SIGN_NAMES.length];
        for (int i = 0; i < items.length; i++) {
            items[i] = woodSignItem(RFCBlocks.WOOD_STANDING_SIGNS[i], RFCBlocks.WOOD_WALL_SIGNS[i]);
        }
        return items;
    }

    private static Item woodSignItem(BlockWoodStandingSign standing, BlockWoodWallSign wall) {
        ItemWoodSign item = new ItemWoodSign(standing, wall);
        item.setRegistryName(standing.getRegistryName());
        item.setTranslationKey(standing.getRegistryName().getNamespace() + "."
                + standing.getWoodName() + "_sign");
        item.setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
        return rememberBlockItem(item, standing);
    }

    private static Item[] rawOreItems() {
        Item[] items = new Item[RFCRawOres.NAMES.length];
        items[0] = RAW_GOLD;
        items[1] = RAW_IRON;
        items[2] = RAW_COPPER;
        for (int i = 3; i < items.length; i++) {
            items[i] = simpleItem(LUSHCAVES,
                    RFCRawOres.rawItemName(RFCRawOres.NAMES[i]));
        }
        return items;
    }

    private static Item[] rawOreBlockItems() {
        Item[] items = new Item[RFCRawOres.NAMES.length];
        items[0] = RAW_GOLD_BLOCK;
        items[1] = RAW_IRON_BLOCK;
        items[2] = RAW_COPPER_BLOCK;
        for (int i = 3; i < items.length; i++) {
            items[i] = blockItem(RFCBlocks.RAW_ORE_BLOCKS[i]);
        }
        return items;
    }

    private static Item[] candleItems(com.canoestudio.retrofuturecore.common.block.BlockCandle[] blocks) {
        Item[] items = new Item[blocks.length];
        for (int i = 0; i < blocks.length; i++) {
            ItemCandle item = new ItemCandle(blocks[i]);
            item.setRegistryName(blocks[i].getRegistryName());
            item.setTranslationKey(blocks[i].getRegistryName().getNamespace() + "."
                    + blocks[i].getRegistryName().getPath());
            item.setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
            items[i] = rememberBlockItem(item, blocks[i]);
        }
        return items;
    }

    private static Item[] slabItems(net.minecraft.block.BlockSlab[] slabs,
                                    net.minecraft.block.BlockSlab[] doubleSlabs) {
        Item[] items = new Item[slabs.length];
        for (int i = 0; i < slabs.length; i++) {
            items[i] = slabItem(slabs[i], doubleSlabs[i]);
        }
        return items;
    }

    private static ItemNetherPlant netherPlantItem(Block block, Block pottedBlock) {
        ItemNetherPlant item = new ItemNetherPlant(block, pottedBlock);
        item.setRegistryName(block.getRegistryName());
        item.setTranslationKey(block.getRegistryName().getNamespace() + "."
                + block.getRegistryName().getPath());
        item.setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
        return rememberBlockItem(item, block);
    }

    private static ItemNetherVine netherVineItem(
            com.canoestudio.retrofuturecore.common.block.BlockNetherVine block) {
        ItemNetherVine item = new ItemNetherVine(block);
        item.setRegistryName(block.getRegistryName());
        item.setTranslationKey(block.getRegistryName().getNamespace() + "."
                + block.getRegistryName().getPath());
        item.setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
        return rememberBlockItem(item, block);
    }

    static ItemSlab slabItem(net.minecraft.block.BlockSlab slab, net.minecraft.block.BlockSlab doubleSlab) {
        ItemSlab item = new ItemSlab(slab, slab, doubleSlab) {
            @Override
            public int getItemBurnTime(ItemStack stack) {
                return 0;
            }
        };
        item.setRegistryName(slab.getRegistryName());
        item.setTranslationKey(slab.getRegistryName().getNamespace() + "."
                + slab.getRegistryName().getPath());
        item.setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
        return rememberBlockItem(item, slab);
    }

    private static ItemDoor doorItem(Block door) {
        ItemDoor item = new ItemDoor(door) {
            @Override
            public int getItemBurnTime(ItemStack stack) {
                return 0;
            }
        };
        item.setRegistryName(door.getRegistryName());
        item.setTranslationKey(RetrofutureCore.MODID + "." + door.getRegistryName().getPath());
        item.setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
        return rememberBlockItem(item, door);
    }

    private static <T extends Item> T rememberBlockItem(T item, Block block) {
        LOCAL_ITEM_BLOCKS.put(item, block);
        LOCAL_BLOCK_ITEMS_BY_NAME.put(item.getRegistryName(), item);
        return item;
    }

    public static final Item[] STONE_DECOR_ITEMS = RFCStoneDecor.createItems();

    private RFCItems() {
    }
}
