/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.material.MapColor
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.SoundEvents
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 */
package xy177.farmersfuturedelight.common.registry;

import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.block.BlockAmethyst;
import xy177.farmersfuturedelight.common.block.BlockAmethystCluster;
import xy177.farmersfuturedelight.common.block.BlockAncientDebris;
import xy177.farmersfuturedelight.common.block.BlockAzalea;
import xy177.farmersfuturedelight.common.block.BlockAzaleaLeaves;
import xy177.farmersfuturedelight.common.block.BlockBamboo;
import xy177.farmersfuturedelight.common.block.BlockBambooSapling;
import xy177.farmersfuturedelight.common.block.BlockBarrel;
import xy177.farmersfuturedelight.common.block.BlockBasalt;
import xy177.farmersfuturedelight.common.block.BlockBeehive;
import xy177.farmersfuturedelight.common.block.BlockBell;
import xy177.farmersfuturedelight.common.block.BlockBigDripleaf;
import xy177.farmersfuturedelight.common.block.BlockBigDripleafStem;
import xy177.farmersfuturedelight.common.block.BlockBlackstone;
import xy177.farmersfuturedelight.common.block.BlockBlueIce;
import xy177.farmersfuturedelight.common.block.BlockBubbleColumn;
import xy177.farmersfuturedelight.common.block.BlockBuddingAmethyst;
import xy177.farmersfuturedelight.common.block.BlockCampfire;
import xy177.farmersfuturedelight.common.block.BlockCandle;
import xy177.farmersfuturedelight.common.block.BlockCandleCake;
import xy177.farmersfuturedelight.common.block.BlockCartographyTable;
import xy177.farmersfuturedelight.common.block.BlockCaveVines;
import xy177.farmersfuturedelight.common.block.BlockCaveVinesPlant;
import xy177.farmersfuturedelight.common.block.BlockCherryLeaves;
import xy177.farmersfuturedelight.common.block.BlockCherrySapling;
import xy177.farmersfuturedelight.common.block.BlockChiseledBookshelf;
import xy177.farmersfuturedelight.common.block.BlockComposter;
import xy177.farmersfuturedelight.common.block.BlockConduit;
import xy177.farmersfuturedelight.common.block.BlockCookingFurnace;
import xy177.farmersfuturedelight.common.block.BlockCoralBlock;
import xy177.farmersfuturedelight.common.block.BlockCoralPlant;
import xy177.farmersfuturedelight.common.block.BlockCoralWallFan;
import xy177.farmersfuturedelight.common.block.BlockCryingObsidian;
import xy177.farmersfuturedelight.common.block.BlockDecoratedPot;
import xy177.farmersfuturedelight.common.block.BlockDeepslate;
import xy177.farmersfuturedelight.common.block.BlockDriedKelp;
import xy177.farmersfuturedelight.common.block.BlockFletchingTable;
import xy177.farmersfuturedelight.common.block.BlockFroglight;
import xy177.farmersfuturedelight.common.block.BlockFrogspawn;
import xy177.farmersfuturedelight.common.block.BlockFutureCauldron;
import xy177.farmersfuturedelight.common.block.BlockFutureFlower;
import xy177.farmersfuturedelight.common.block.BlockFutureMetal;
import xy177.farmersfuturedelight.common.block.BlockFutureOre;
import xy177.farmersfuturedelight.common.block.BlockFutureRedstoneOre;
import xy177.farmersfuturedelight.common.block.BlockFutureSlab;
import xy177.farmersfuturedelight.common.block.BlockFutureStairs;
import xy177.farmersfuturedelight.common.block.BlockFutureStone;
import xy177.farmersfuturedelight.common.block.BlockFutureWall;
import xy177.farmersfuturedelight.common.block.BlockGlowLichen;
import xy177.farmersfuturedelight.common.block.BlockGrindstone;
import xy177.farmersfuturedelight.common.block.BlockHangingRoots;
import xy177.farmersfuturedelight.common.block.BlockHangingSign;
import xy177.farmersfuturedelight.common.block.BlockHoney;
import xy177.farmersfuturedelight.common.block.BlockHoneycomb;
import xy177.farmersfuturedelight.common.block.BlockInfestedDeepslate;
import xy177.farmersfuturedelight.common.block.BlockIronChain;
import xy177.farmersfuturedelight.common.block.BlockJigsaw;
import xy177.farmersfuturedelight.common.block.BlockKelp;
import xy177.farmersfuturedelight.common.block.BlockKelpPlant;
import xy177.farmersfuturedelight.common.block.BlockKelpYoung;
import xy177.farmersfuturedelight.common.block.BlockLantern;
import xy177.farmersfuturedelight.common.block.BlockLectern;
import xy177.farmersfuturedelight.common.block.BlockLight;
import xy177.farmersfuturedelight.common.block.BlockLightningRod;
import xy177.farmersfuturedelight.common.block.BlockLodestone;
import xy177.farmersfuturedelight.common.block.BlockLoom;
import xy177.farmersfuturedelight.common.block.BlockMangroveLeaves;
import xy177.farmersfuturedelight.common.block.BlockMangrovePropagule;
import xy177.farmersfuturedelight.common.block.BlockMangroveRoots;
import xy177.farmersfuturedelight.common.block.BlockModernWall;
import xy177.farmersfuturedelight.common.block.BlockMoss;
import xy177.farmersfuturedelight.common.block.BlockMossCarpet;
import xy177.farmersfuturedelight.common.block.BlockMud;
import xy177.farmersfuturedelight.common.block.BlockNetherBlock;
import xy177.farmersfuturedelight.common.block.BlockNetherButton;
import xy177.farmersfuturedelight.common.block.BlockNetherDoor;
import xy177.farmersfuturedelight.common.block.BlockNetherFence;
import xy177.farmersfuturedelight.common.block.BlockNetherFenceGate;
import xy177.farmersfuturedelight.common.block.BlockNetherFungus;
import xy177.farmersfuturedelight.common.block.BlockNetherGoldOre;
import xy177.farmersfuturedelight.common.block.BlockNetherNylium;
import xy177.farmersfuturedelight.common.block.BlockNetherPlanks;
import xy177.farmersfuturedelight.common.block.BlockNetherPlant;
import xy177.farmersfuturedelight.common.block.BlockNetherPressurePlate;
import xy177.farmersfuturedelight.common.block.BlockNetherSlab;
import xy177.farmersfuturedelight.common.block.BlockNetherStairs;
import xy177.farmersfuturedelight.common.block.BlockNetherStem;
import xy177.farmersfuturedelight.common.block.BlockNetherTrapDoor;
import xy177.farmersfuturedelight.common.block.BlockNetherVine;
import xy177.farmersfuturedelight.common.block.BlockNetherVinePlant;
import xy177.farmersfuturedelight.common.block.BlockNetheriteBlock;
import xy177.farmersfuturedelight.common.block.BlockNoFacePumpkin;
import xy177.farmersfuturedelight.common.block.BlockOverworldButton;
import xy177.farmersfuturedelight.common.block.BlockOverworldPressurePlate;
import xy177.farmersfuturedelight.common.block.BlockOverworldTrapDoor;
import xy177.farmersfuturedelight.common.block.BlockPiglinHead;
import xy177.farmersfuturedelight.common.block.BlockPinkPetals;
import xy177.farmersfuturedelight.common.block.BlockPitcherCrop;
import xy177.farmersfuturedelight.common.block.BlockPitcherPlant;
import xy177.farmersfuturedelight.common.block.BlockPointedDripstone;
import xy177.farmersfuturedelight.common.block.BlockPottedNetherPlant;
import xy177.farmersfuturedelight.common.block.BlockPowderSnow;
import xy177.farmersfuturedelight.common.block.BlockReinforcedDeepslate;
import xy177.farmersfuturedelight.common.block.BlockRespawnAnchor;
import xy177.farmersfuturedelight.common.block.BlockRootedDirt;
import xy177.farmersfuturedelight.common.block.BlockScaffolding;
import xy177.farmersfuturedelight.common.block.BlockSculk;
import xy177.farmersfuturedelight.common.block.BlockSculkCatalyst;
import xy177.farmersfuturedelight.common.block.BlockSculkSensor;
import xy177.farmersfuturedelight.common.block.BlockSculkShrieker;
import xy177.farmersfuturedelight.common.block.BlockSculkVein;
import xy177.farmersfuturedelight.common.block.BlockSeaPickle;
import xy177.farmersfuturedelight.common.block.BlockSeagrass;
import xy177.farmersfuturedelight.common.block.BlockSmallDripleaf;
import xy177.farmersfuturedelight.common.block.BlockSmithingTable;
import xy177.farmersfuturedelight.common.block.BlockSnifferEgg;
import xy177.farmersfuturedelight.common.block.BlockSoulFire;
import xy177.farmersfuturedelight.common.block.BlockSoulSoil;
import xy177.farmersfuturedelight.common.block.BlockSoulTorch;
import xy177.farmersfuturedelight.common.block.BlockSporeBlossom;
import xy177.farmersfuturedelight.common.block.BlockStonecutter;
import xy177.farmersfuturedelight.common.block.BlockStrippedLog;
import xy177.farmersfuturedelight.common.block.BlockSurfaceLog;
import xy177.farmersfuturedelight.common.block.BlockSurfacePlanks;
import xy177.farmersfuturedelight.common.block.BlockSuspiciousSediment;
import xy177.farmersfuturedelight.common.block.BlockSweetBerryBush;
import xy177.farmersfuturedelight.common.block.BlockTallSeagrass;
import xy177.farmersfuturedelight.common.block.BlockTarget;
import xy177.farmersfuturedelight.common.block.BlockTintedGlass;
import xy177.farmersfuturedelight.common.block.BlockTorchflowerCrop;
import xy177.farmersfuturedelight.common.block.BlockTurtleEgg;
import xy177.farmersfuturedelight.common.block.BlockWeatheringCopper;
import xy177.farmersfuturedelight.common.block.BlockWeatheringCopperSlab;
import xy177.farmersfuturedelight.common.block.BlockWeatheringCopperStairs;
import xy177.farmersfuturedelight.common.block.BlockWoodStandingSign;
import xy177.farmersfuturedelight.common.block.BlockWoodWallSign;
import xy177.farmersfuturedelight.common.block.CopperWeathering;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDRawOres;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.registry.FFDStoneDecor;

public final class FFDBlocks {
    public static final BlockCampfire CAMPFIRE = new BlockCampfire();
    public static final BlockCookingFurnace SMOKER = new BlockCookingFurnace(true);
    public static final BlockCookingFurnace BLAST_FURNACE = new BlockCookingFurnace(false);
    public static final BlockBarrel BARREL = new BlockBarrel();
    public static final BlockComposter COMPOSTER = new BlockComposter();
    public static final BlockStonecutter STONECUTTER = new BlockStonecutter();
    public static final BlockGrindstone GRINDSTONE = new BlockGrindstone();
    public static final BlockCartographyTable CARTOGRAPHY_TABLE = new BlockCartographyTable();
    public static final BlockLoom LOOM = new BlockLoom();
    public static final BlockLectern LECTERN = new BlockLectern();
    public static final BlockFletchingTable FLETCHING_TABLE = new BlockFletchingTable();
    public static final BlockSmithingTable SMITHING_TABLE = new BlockSmithingTable();
    public static final BlockAncientDebris ANCIENT_DEBRIS = new BlockAncientDebris();
    public static final BlockNetheriteBlock NETHERITE_BLOCK = new BlockNetheriteBlock();
    public static final BlockFutureStone QUARTZ_BRICKS = new BlockFutureStone("quartz_bricks", 0.8f, 4.0f, SoundType.field_185851_d).setMapColor(MapColor.field_151677_p);
    public static final BlockMud MUD = new BlockMud();
    public static final BlockSuspiciousSediment SUSPICIOUS_SAND = new BlockSuspiciousSediment("suspicious_sand", (Block)Blocks.field_150354_m, MapColor.field_151658_d, FFDSounds.SUSPICIOUS_SAND, FFDSounds.BRUSH_SAND, FFDSounds.BRUSH_SAND_COMPLETE);
    public static final BlockSuspiciousSediment SUSPICIOUS_GRAVEL = new BlockSuspiciousSediment("suspicious_gravel", Blocks.field_150351_n, MapColor.field_151665_m, FFDSounds.SUSPICIOUS_GRAVEL, FFDSounds.BRUSH_GRAVEL, FFDSounds.BRUSH_GRAVEL_COMPLETE);
    public static final BlockSnifferEgg SNIFFER_EGG = new BlockSnifferEgg();
    public static final BlockDecoratedPot DECORATED_POT = new BlockDecoratedPot();
    public static final BlockFutureFlower TORCHFLOWER = new BlockFutureFlower("torchflower", false);
    public static final BlockPottedNetherPlant POTTED_TORCHFLOWER = FFDBlocks.flowerPot("potted_torchflower", (Block)TORCHFLOWER);
    public static final BlockTorchflowerCrop TORCHFLOWER_CROP = new BlockTorchflowerCrop();
    public static final BlockPitcherPlant PITCHER_PLANT = new BlockPitcherPlant();
    public static final BlockPitcherCrop PITCHER_CROP = new BlockPitcherCrop();
    public static final BlockFrogspawn FROGSPAWN = new BlockFrogspawn();
    public static final BlockSculk SCULK = new BlockSculk("sculk", MapColor.field_151646_E, 0.2f, FFDSounds.SCULK, 1);
    public static final BlockSculkCatalyst SCULK_CATALYST = new BlockSculkCatalyst();
    public static final BlockSculkVein SCULK_VEIN = new BlockSculkVein(0);
    public static final BlockSculkVein[] SCULK_VEINS = new BlockSculkVein[]{SCULK_VEIN, new BlockSculkVein(1), new BlockSculkVein(2), new BlockSculkVein(3)};
    public static final BlockSculkSensor SCULK_SENSOR = new BlockSculkSensor();
    public static final BlockSculkShrieker SCULK_SHRIEKER = new BlockSculkShrieker();
    public static final BlockSculkSensor CALIBRATED_SCULK_SENSOR = new BlockSculkSensor.Calibrated();
    public static final BlockReinforcedDeepslate REINFORCED_DEEPSLATE = new BlockReinforcedDeepslate();
    public static final BlockFutureStone CHISELED_SOULSHALE = new BlockFutureStone("chiseled_soulshale", 2.0f, 6.0f, FFDSounds.CHISELED_SOULSHALE);
    public static final BlockFroglight OCHRE_FROGLIGHT = new BlockFroglight("ochre_froglight", MapColor.field_151658_d);
    public static final BlockFroglight VERDANT_FROGLIGHT = new BlockFroglight("verdant_froglight", MapColor.field_151672_u);
    public static final BlockFroglight PEARLESCENT_FROGLIGHT = new BlockFroglight("pearlescent_froglight", MapColor.field_151671_v);
    public static final BlockSurfaceLog CHERRY_LOG = new BlockSurfaceLog("cherry_log", MapColor.field_151650_B, FFDSounds.CHERRY_WOOD);
    public static final BlockSurfaceLog CHERRY_WOOD = new BlockSurfaceLog("cherry_wood", MapColor.field_151650_B, FFDSounds.CHERRY_WOOD);
    public static final BlockSurfaceLog STRIPPED_CHERRY_LOG = new BlockSurfaceLog("stripped_cherry_log", MapColor.field_151671_v, FFDSounds.CHERRY_WOOD);
    public static final BlockSurfaceLog STRIPPED_CHERRY_WOOD = new BlockSurfaceLog("stripped_cherry_wood", MapColor.field_151671_v, FFDSounds.CHERRY_WOOD);
    public static final BlockSurfacePlanks CHERRY_PLANKS = new BlockSurfacePlanks("cherry_planks", MapColor.field_151671_v, FFDSounds.CHERRY_WOOD);
    public static final BlockFutureStairs CHERRY_STAIRS = new BlockFutureStairs("cherry_stairs", CHERRY_PLANKS.func_176223_P(), FFDSounds.CHERRY_WOOD, 2.0f, 5.0f, "axe");
    public static final BlockFutureSlab.Half CHERRY_SLAB = new BlockFutureSlab.Half("cherry_slab", FFDSounds.CHERRY_WOOD, MapColor.field_151671_v);
    public static final BlockFutureSlab.Double CHERRY_DOUBLE_SLAB = new BlockFutureSlab.Double("cherry_double_slab", FFDSounds.CHERRY_WOOD, CHERRY_SLAB, MapColor.field_151671_v);
    public static final BlockNetherFence CHERRY_FENCE = new BlockNetherFence("cherry_fence", MapColor.field_151671_v, FFDSounds.CHERRY_WOOD);
    public static final BlockNetherFenceGate CHERRY_FENCE_GATE = new BlockNetherFenceGate("cherry_fence_gate", FFDSounds.CHERRY_WOOD, FFDSounds.CHERRY_WOOD_FENCE_GATE_OPEN, FFDSounds.CHERRY_WOOD_FENCE_GATE_CLOSE);
    public static final BlockNetherDoor CHERRY_DOOR = new BlockNetherDoor("cherry_door", FFDSounds.CHERRY_WOOD, FFDSounds.CHERRY_WOOD_DOOR_OPEN, FFDSounds.CHERRY_WOOD_DOOR_CLOSE);
    public static final BlockNetherTrapDoor CHERRY_TRAPDOOR = FFDBlocks.cherryTrapdoor(false);
    public static final BlockNetherTrapDoor CHERRY_TRAPDOOR_WATERLOGGED = FFDBlocks.cherryTrapdoor(true);
    public static final BlockNetherButton CHERRY_BUTTON = new BlockNetherButton("cherry_button", FFDSounds.CHERRY_WOOD, FFDSounds.CHERRY_WOOD_BUTTON_CLICK_ON, FFDSounds.CHERRY_WOOD_BUTTON_CLICK_OFF);
    public static final BlockOverworldPressurePlate CHERRY_PRESSURE_PLATE = new BlockOverworldPressurePlate("cherry_pressure_plate", FFDSounds.CHERRY_WOOD);
    public static final BlockWoodStandingSign CHERRY_SIGN = new BlockWoodStandingSign("cherry", FFDSounds.CHERRY_WOOD);
    public static final BlockWoodWallSign CHERRY_WALL_SIGN = new BlockWoodWallSign("cherry", FFDSounds.CHERRY_WOOD);
    public static final BlockCherrySapling CHERRY_SAPLING = new BlockCherrySapling();
    public static final BlockCherryLeaves CHERRY_LEAVES = new BlockCherryLeaves();
    public static final BlockPinkPetals PINK_PETALS = new BlockPinkPetals();
    public static final BlockPottedNetherPlant POTTED_CHERRY_SAPLING = FFDBlocks.flowerPot("potted_cherry_sapling", (Block)CHERRY_SAPLING);
    public static final BlockSurfaceLog MANGROVE_LOG = new BlockSurfaceLog("mangrove_log", MapColor.field_151650_B);
    public static final BlockSurfaceLog MANGROVE_WOOD = new BlockSurfaceLog("mangrove_wood", MapColor.field_151650_B);
    public static final BlockSurfaceLog STRIPPED_MANGROVE_LOG = new BlockSurfaceLog("stripped_mangrove_log", MapColor.field_151645_D);
    public static final BlockSurfaceLog STRIPPED_MANGROVE_WOOD = new BlockSurfaceLog("stripped_mangrove_wood", MapColor.field_151645_D);
    public static final BlockSurfacePlanks MANGROVE_PLANKS = new BlockSurfacePlanks("mangrove_planks", MapColor.field_151645_D, SoundType.field_185848_a);
    public static final BlockFutureStairs MANGROVE_STAIRS = new BlockFutureStairs("mangrove_stairs", MANGROVE_PLANKS.func_176223_P(), SoundType.field_185848_a, 2.0f, 5.0f, "axe");
    public static final BlockFutureSlab.Half MANGROVE_SLAB = new BlockFutureSlab.Half("mangrove_slab", SoundType.field_185848_a, MapColor.field_151645_D);
    public static final BlockFutureSlab.Double MANGROVE_DOUBLE_SLAB = new BlockFutureSlab.Double("mangrove_double_slab", SoundType.field_185848_a, MANGROVE_SLAB, MapColor.field_151645_D);
    public static final BlockNetherFence MANGROVE_FENCE = new BlockNetherFence("mangrove_fence", MapColor.field_151645_D, SoundType.field_185848_a);
    public static final BlockNetherFenceGate MANGROVE_FENCE_GATE = new BlockNetherFenceGate("mangrove_fence_gate", SoundType.field_185848_a, SoundEvents.field_187613_bi, SoundEvents.field_187610_bh);
    public static final BlockNetherDoor MANGROVE_DOOR = new BlockNetherDoor("mangrove_door", SoundType.field_185848_a, SoundEvents.field_187875_gN, SoundEvents.field_187873_gM);
    public static final BlockNetherTrapDoor MANGROVE_TRAPDOOR = FFDBlocks.mangroveTrapdoor(false);
    public static final BlockNetherTrapDoor MANGROVE_TRAPDOOR_WATERLOGGED = FFDBlocks.mangroveTrapdoor(true);
    public static final BlockNetherButton MANGROVE_BUTTON = new BlockNetherButton("mangrove_button", SoundType.field_185848_a, SoundEvents.field_187885_gS, SoundEvents.field_187883_gR);
    public static final BlockOverworldPressurePlate MANGROVE_PRESSURE_PLATE = new BlockOverworldPressurePlate("mangrove_pressure_plate", SoundType.field_185848_a);
    public static final BlockWoodStandingSign MANGROVE_SIGN = new BlockWoodStandingSign("mangrove");
    public static final BlockWoodWallSign MANGROVE_WALL_SIGN = new BlockWoodWallSign("mangrove");
    public static final BlockMangrovePropagule MANGROVE_PROPAGULE = new BlockMangrovePropagule();
    public static final BlockMangroveLeaves MANGROVE_LEAVES = new BlockMangroveLeaves();
    public static final BlockMangroveRoots MANGROVE_ROOTS = new BlockMangroveRoots();
    public static final BlockMangroveRoots.Muddy MUDDY_MANGROVE_ROOTS = new BlockMangroveRoots.Muddy();
    public static final BlockPottedNetherPlant POTTED_MANGROVE_PROPAGULE = FFDBlocks.flowerPot("potted_mangrove_propagule", (Block)MANGROVE_PROPAGULE);
    public static final BlockSurfaceLog BAMBOO_BLOCK = new BlockSurfaceLog("bamboo_block", MapColor.field_151673_t, FFDSounds.BAMBOO_WOOD);
    public static final BlockSurfaceLog STRIPPED_BAMBOO_BLOCK = new BlockSurfaceLog("stripped_bamboo_block", MapColor.field_151673_t, FFDSounds.BAMBOO_WOOD);
    public static final BlockSurfacePlanks BAMBOO_PLANKS = new BlockSurfacePlanks("bamboo_planks", MapColor.field_151673_t, FFDSounds.BAMBOO_WOOD);
    public static final BlockSurfacePlanks BAMBOO_MOSAIC = new BlockSurfacePlanks("bamboo_mosaic", MapColor.field_151673_t, FFDSounds.BAMBOO_WOOD);
    public static final BlockFutureStairs BAMBOO_STAIRS = new BlockFutureStairs("bamboo_stairs", BAMBOO_PLANKS.func_176223_P(), FFDSounds.BAMBOO_WOOD, 2.0f, 5.0f, "axe");
    public static final BlockFutureStairs BAMBOO_MOSAIC_STAIRS = new BlockFutureStairs("bamboo_mosaic_stairs", BAMBOO_MOSAIC.func_176223_P(), FFDSounds.BAMBOO_WOOD, 2.0f, 5.0f, "axe");
    public static final BlockFutureSlab.Half BAMBOO_SLAB = new BlockFutureSlab.Half("bamboo_slab", FFDSounds.BAMBOO_WOOD, MapColor.field_151673_t);
    public static final BlockFutureSlab.Double BAMBOO_DOUBLE_SLAB = new BlockFutureSlab.Double("bamboo_double_slab", FFDSounds.BAMBOO_WOOD, BAMBOO_SLAB, MapColor.field_151673_t);
    public static final BlockFutureSlab.Half BAMBOO_MOSAIC_SLAB = new BlockFutureSlab.Half("bamboo_mosaic_slab", FFDSounds.BAMBOO_WOOD, MapColor.field_151673_t);
    public static final BlockFutureSlab.Double BAMBOO_MOSAIC_DOUBLE_SLAB = new BlockFutureSlab.Double("bamboo_mosaic_double_slab", FFDSounds.BAMBOO_WOOD, BAMBOO_MOSAIC_SLAB, MapColor.field_151673_t);
    public static final BlockNetherFence BAMBOO_FENCE = new BlockNetherFence("bamboo_fence", MapColor.field_151673_t, FFDSounds.BAMBOO_WOOD);
    public static final BlockNetherFenceGate BAMBOO_FENCE_GATE = new BlockNetherFenceGate("bamboo_fence_gate", FFDSounds.BAMBOO_WOOD, FFDSounds.BAMBOO_WOOD_FENCE_GATE_OPEN, FFDSounds.BAMBOO_WOOD_FENCE_GATE_CLOSE);
    public static final BlockNetherDoor BAMBOO_DOOR = new BlockNetherDoor("bamboo_door", FFDSounds.BAMBOO_WOOD, FFDSounds.BAMBOO_WOOD_DOOR_OPEN, FFDSounds.BAMBOO_WOOD_DOOR_CLOSE);
    public static final BlockNetherTrapDoor BAMBOO_TRAPDOOR = FFDBlocks.bambooTrapdoor(false);
    public static final BlockNetherTrapDoor BAMBOO_TRAPDOOR_WATERLOGGED = FFDBlocks.bambooTrapdoor(true);
    public static final BlockNetherButton BAMBOO_BUTTON = new BlockNetherButton("bamboo_button", FFDSounds.BAMBOO_WOOD, FFDSounds.BAMBOO_WOOD_BUTTON_CLICK_ON, FFDSounds.BAMBOO_WOOD_BUTTON_CLICK_OFF);
    public static final BlockNetherPressurePlate BAMBOO_PRESSURE_PLATE = new BlockNetherPressurePlate("bamboo_pressure_plate", FFDSounds.BAMBOO_WOOD, FFDSounds.BAMBOO_WOOD_PRESSURE_PLATE_CLICK_ON, FFDSounds.BAMBOO_WOOD_PRESSURE_PLATE_CLICK_OFF);
    public static final BlockWoodStandingSign BAMBOO_SIGN = new BlockWoodStandingSign("bamboo", FFDSounds.BAMBOO_WOOD);
    public static final BlockWoodWallSign BAMBOO_WALL_SIGN = new BlockWoodWallSign("bamboo", FFDSounds.BAMBOO_WOOD);
    public static final BlockFutureStone PACKED_MUD = new BlockFutureStone("packed_mud", 1.0f, 3.0f, SoundType.field_185849_b).setMapColor(MapColor.field_151664_l);
    public static final BlockFutureStone MUD_BRICKS = new BlockFutureStone("mud_bricks", 1.5f, 3.0f, SoundType.field_185851_d).setMapColor(MapColor.field_151658_d);
    public static final BlockFutureStairs MUD_BRICK_STAIRS = new BlockFutureStairs("mud_brick_stairs", MUD_BRICKS.func_176223_P(), SoundType.field_185851_d);
    public static final BlockFutureSlab.Half MUD_BRICK_SLAB = new BlockFutureSlab.Half("mud_brick_slab", SoundType.field_185851_d);
    public static final BlockFutureSlab.Double MUD_BRICK_DOUBLE_SLAB = new BlockFutureSlab.Double("mud_brick_double_slab", SoundType.field_185851_d, MUD_BRICK_SLAB);
    public static final BlockModernWall MUD_BRICK_WALL = new BlockModernWall("mud_brick_wall", MUD_BRICKS.func_176223_P(), 1.5f, 3.0f);
    public static final BlockCryingObsidian CRYING_OBSIDIAN;
    public static final BlockFutureStone CHISELED_NETHER_BRICKS;
    public static final BlockFutureStone CRACKED_NETHER_BRICKS;
    public static final BlockTarget TARGET;
    public static final BlockLodestone LODESTONE;
    public static final BlockRespawnAnchor RESPAWN_ANCHOR;
    public static final BlockBell BELL;
    public static final BlockJigsaw JIGSAW;
    public static final String[] CANDLE_NAMES;
    public static final String[] OVERWORLD_WOOD_NAMES;
    public static final String[] WOOD_SIGN_NAMES;
    public static final String[] HANGING_SIGN_NAMES;
    public static final BlockChiseledBookshelf CHISELED_BOOKSHELF;
    public static final BlockPiglinHead PIGLIN_HEAD;
    public static final BlockWoodStandingSign[] WOOD_STANDING_SIGNS;
    public static final BlockWoodWallSign[] WOOD_WALL_SIGNS;
    public static final BlockHangingSign[] HANGING_SIGNS;
    public static final BlockHangingSign[] WALL_HANGING_SIGNS;
    public static final BlockWoodStandingSign CRIMSON_SIGN;
    public static final BlockWoodWallSign CRIMSON_WALL_SIGN;
    public static final BlockWoodStandingSign WARPED_SIGN;
    public static final BlockWoodWallSign WARPED_WALL_SIGN;
    private static final MapColor[] STRIPPED_WOOD_MAP_COLORS;
    public static final String[] CORAL_NAMES;
    public static final BlockSweetBerryBush SWEET_BERRY_BUSH;
    public static final BlockMoss MOSS_BLOCK;
    public static final BlockMossCarpet MOSS_CARPET;
    public static final BlockCaveVines CAVE_VINES;
    public static final BlockCaveVinesPlant CAVE_VINES_PLANT;
    public static final BlockAzalea AZALEA;
    public static final BlockAzalea FLOWERING_AZALEA;
    public static final BlockPottedNetherPlant POTTED_AZALEA_BUSH;
    public static final BlockPottedNetherPlant POTTED_FLOWERING_AZALEA_BUSH;
    public static final BlockAzaleaLeaves AZALEA_LEAVES;
    public static final BlockAzaleaLeaves FLOWERING_AZALEA_LEAVES;
    public static final BlockSmallDripleaf SMALL_DRIPLEAF;
    public static final BlockBigDripleafStem BIG_DRIPLEAF_STEM;
    public static final BlockBigDripleaf BIG_DRIPLEAF;
    public static final BlockBigDripleaf BIG_DRIPLEAF_WATERLOGGED;
    public static final BlockRootedDirt ROOTED_DIRT;
    public static final BlockHangingRoots HANGING_ROOTS;
    public static final BlockSporeBlossom SPORE_BLOSSOM;
    public static final BlockGlowLichen GLOW_LICHEN;
    public static final BlockGlowLichen[] GLOW_LICHEN_VARIANTS;
    public static final BlockAmethyst AMETHYST_BLOCK;
    public static final BlockBuddingAmethyst BUDDING_AMETHYST;
    public static final BlockAmethystCluster SMALL_AMETHYST_BUD;
    public static final BlockAmethystCluster MEDIUM_AMETHYST_BUD;
    public static final BlockAmethystCluster LARGE_AMETHYST_BUD;
    public static final BlockAmethystCluster AMETHYST_CLUSTER;
    public static final BlockFutureStone CALCITE;
    public static final BlockBasalt BASALT;
    public static final BlockBasalt POLISHED_BASALT;
    public static final BlockNetherGoldOre NETHER_GOLD_ORE;
    public static final BlockFutureStone SMOOTH_BASALT;
    public static final BlockTintedGlass TINTED_GLASS;
    public static final BlockFutureStone DRIPSTONE_BLOCK;
    public static final BlockPointedDripstone POINTED_DRIPSTONE;
    public static final BlockIronChain IRON_CHAIN;
    public static final BlockLantern LANTERN;
    public static final BlockSoulSoil SOUL_SOIL;
    public static final BlockSoulFire SOUL_FIRE;
    public static final BlockSoulTorch SOUL_TORCH;
    public static final BlockLantern SOUL_LANTERN;
    public static final BlockCampfire SOUL_CAMPFIRE;
    public static final BlockFutureFlower CORNFLOWER;
    public static final BlockFutureFlower LILY_OF_THE_VALLEY;
    public static final BlockFutureFlower WITHER_ROSE;
    public static final BlockFutureFlower GOLDEN_DANDELION;
    public static final BlockPottedNetherPlant POTTED_GOLDEN_DANDELION;
    public static final BlockPottedNetherPlant POTTED_CORNFLOWER;
    public static final BlockPottedNetherPlant POTTED_LILY_OF_THE_VALLEY;
    public static final BlockPottedNetherPlant POTTED_WITHER_ROSE;
    public static final BlockBamboo BAMBOO;
    public static final BlockScaffolding SCAFFOLDING;
    public static final BlockBambooSapling BAMBOO_SAPLING;
    public static final BlockPottedNetherPlant POTTED_BAMBOO;
    public static final BlockLight LIGHT;
    public static final BlockCandle[] CANDLES;
    public static final BlockCandleCake[] CANDLE_CAKES;
    public static final BlockCandle CANDLE;
    public static final BlockCandleCake CANDLE_CAKE;
    public static final BlockPowderSnow POWDER_SNOW;
    public static final BlockFutureCauldron LAVA_CAULDRON;
    public static final BlockFutureCauldron POWDER_SNOW_CAULDRON;
    public static final BlockBlackstone BLACKSTONE;
    public static final BlockBlackstone POLISHED_BLACKSTONE;
    public static final BlockBlackstone POLISHED_BLACKSTONE_BRICKS;
    public static final BlockBlackstone CRACKED_POLISHED_BLACKSTONE_BRICKS;
    public static final BlockBlackstone CHISELED_POLISHED_BLACKSTONE;
    public static final BlockBlackstone.Gilded GILDED_BLACKSTONE;
    public static final BlockFutureStairs BLACKSTONE_STAIRS;
    public static final BlockFutureSlab.Half BLACKSTONE_SLAB;
    public static final BlockFutureSlab.Double BLACKSTONE_DOUBLE_SLAB;
    public static final BlockModernWall BLACKSTONE_WALL;
    public static final BlockFutureStairs POLISHED_BLACKSTONE_STAIRS;
    public static final BlockFutureSlab.Half POLISHED_BLACKSTONE_SLAB;
    public static final BlockFutureSlab.Double POLISHED_BLACKSTONE_DOUBLE_SLAB;
    public static final BlockModernWall POLISHED_BLACKSTONE_WALL;
    public static final BlockFutureStairs POLISHED_BLACKSTONE_BRICK_STAIRS;
    public static final BlockFutureSlab.Half POLISHED_BLACKSTONE_BRICK_SLAB;
    public static final BlockFutureSlab.Double POLISHED_BLACKSTONE_BRICK_DOUBLE_SLAB;
    public static final BlockModernWall POLISHED_BLACKSTONE_BRICK_WALL;
    public static final BlockBlackstone.Button POLISHED_BLACKSTONE_BUTTON;
    public static final BlockBlackstone.PressurePlate POLISHED_BLACKSTONE_PRESSURE_PLATE;
    public static final BlockDeepslate DEEPSLATE;
    public static final BlockFutureStone COBBLED_DEEPSLATE;
    public static final BlockFutureStone POLISHED_DEEPSLATE;
    public static final BlockFutureStone DEEPSLATE_BRICKS;
    public static final BlockFutureStone CRACKED_DEEPSLATE_BRICKS;
    public static final BlockFutureStone DEEPSLATE_TILES;
    public static final BlockFutureStone CRACKED_DEEPSLATE_TILES;
    public static final BlockFutureStone CHISELED_DEEPSLATE;
    public static final BlockFutureStone TUFF;
    public static final BlockInfestedDeepslate INFESTED_DEEPSLATE;
    public static final BlockFutureStairs COBBLED_DEEPSLATE_STAIRS;
    public static final BlockFutureStairs POLISHED_DEEPSLATE_STAIRS;
    public static final BlockFutureStairs DEEPSLATE_BRICK_STAIRS;
    public static final BlockFutureStairs DEEPSLATE_TILE_STAIRS;
    public static final BlockFutureSlab.Half COBBLED_DEEPSLATE_SLAB;
    public static final BlockFutureSlab.Double COBBLED_DEEPSLATE_DOUBLE_SLAB;
    public static final BlockFutureSlab.Half POLISHED_DEEPSLATE_SLAB;
    public static final BlockFutureSlab.Double POLISHED_DEEPSLATE_DOUBLE_SLAB;
    public static final BlockFutureSlab.Half DEEPSLATE_BRICK_SLAB;
    public static final BlockFutureSlab.Double DEEPSLATE_BRICK_DOUBLE_SLAB;
    public static final BlockFutureSlab.Half DEEPSLATE_TILE_SLAB;
    public static final BlockFutureSlab.Double DEEPSLATE_TILE_DOUBLE_SLAB;
    public static final BlockFutureWall COBBLED_DEEPSLATE_WALL;
    public static final BlockFutureWall POLISHED_DEEPSLATE_WALL;
    public static final BlockFutureWall DEEPSLATE_BRICK_WALL;
    public static final BlockFutureWall DEEPSLATE_TILE_WALL;
    public static final BlockFutureOre DEEPSLATE_COAL_ORE;
    public static final BlockFutureOre DEEPSLATE_IRON_ORE;
    public static final BlockFutureOre DEEPSLATE_COPPER_ORE;
    public static final BlockFutureOre DEEPSLATE_GOLD_ORE;
    public static final BlockFutureRedstoneOre DEEPSLATE_REDSTONE_ORE;
    public static final BlockFutureOre DEEPSLATE_LAPIS_ORE;
    public static final BlockFutureOre DEEPSLATE_DIAMOND_ORE;
    public static final BlockFutureOre DEEPSLATE_EMERALD_ORE;
    public static final BlockFutureOre COPPER_ORE;
    public static final BlockFutureMetal RAW_IRON_BLOCK;
    public static final BlockFutureMetal RAW_GOLD_BLOCK;
    public static final BlockFutureMetal RAW_COPPER_BLOCK;
    public static final BlockFutureMetal[] RAW_ORE_BLOCKS;
    public static final BlockWeatheringCopper[] COPPER_BLOCKS;
    public static final BlockWeatheringCopper[] WAXED_COPPER_BLOCKS;
    public static final BlockWeatheringCopper[] CUT_COPPER_BLOCKS;
    public static final BlockWeatheringCopper[] WAXED_CUT_COPPER_BLOCKS;
    public static final BlockWeatheringCopperStairs[] CUT_COPPER_STAIRS;
    public static final BlockWeatheringCopperStairs[] WAXED_CUT_COPPER_STAIRS;
    public static final BlockWeatheringCopperSlab.Half[] CUT_COPPER_SLABS;
    public static final BlockWeatheringCopperSlab.Half[] WAXED_CUT_COPPER_SLABS;
    public static final BlockWeatheringCopperSlab.Double[] CUT_COPPER_DOUBLE_SLABS;
    public static final BlockWeatheringCopperSlab.Double[] WAXED_CUT_COPPER_DOUBLE_SLABS;
    public static final BlockLightningRod[] LIGHTNING_RODS;
    public static final BlockLightningRod[] WAXED_LIGHTNING_RODS;
    public static final BlockLightningRod[] LIGHTNING_RODS_WATERLOGGED;
    public static final BlockLightningRod[] WAXED_LIGHTNING_RODS_WATERLOGGED;
    public static final BlockWeatheringCopper COPPER_BLOCK;
    public static final BlockWeatheringCopper CUT_COPPER;
    public static final BlockWeatheringCopperStairs CUT_COPPER_STAIR;
    public static final BlockWeatheringCopperSlab.Half CUT_COPPER_SLAB;
    public static final BlockWeatheringCopperSlab.Double CUT_COPPER_DOUBLE_SLAB;
    public static final BlockLightningRod LIGHTNING_ROD;
    public static final BlockKelpYoung KELP_YOUNG;
    public static final BlockKelp KELP;
    public static final BlockKelpPlant KELP_PLANT;
    public static final BlockDriedKelp DRIED_KELP_BLOCK;
    public static final BlockSeagrass SEAGRASS;
    public static final BlockTallSeagrass TALL_SEAGRASS;
    public static final BlockSeaPickle SEA_PICKLE;
    public static final BlockCoralBlock[] DEAD_CORAL_BLOCKS;
    public static final BlockCoralBlock[] CORAL_BLOCKS;
    public static final BlockCoralPlant[] DEAD_CORALS;
    public static final BlockCoralPlant[] CORALS;
    public static final BlockCoralWallFan[] DEAD_CORAL_WALL_FANS;
    public static final BlockCoralWallFan[] CORAL_WALL_FANS;
    public static final BlockCoralPlant[] DEAD_CORAL_FANS;
    public static final BlockCoralPlant[] CORAL_FANS;
    public static final BlockTurtleEgg TURTLE_EGG;
    public static final BlockBlueIce BLUE_ICE;
    public static final BlockConduit CONDUIT;
    public static final BlockBubbleColumn BUBBLE_COLUMN;
    public static final BlockStrippedLog[] WOODS;
    public static final BlockStrippedLog[] STRIPPED_LOGS;
    public static final BlockStrippedLog[] STRIPPED_WOODS;
    public static final BlockOverworldTrapDoor[] OVERWORLD_TRAPDOORS;
    public static final BlockOverworldTrapDoor[] OVERWORLD_TRAPDOORS_WATERLOGGED;
    public static final BlockOverworldButton[] OVERWORLD_BUTTONS;
    public static final BlockOverworldPressurePlate[] OVERWORLD_PRESSURE_PLATES;
    public static final BlockNoFacePumpkin PUMPKIN;
    public static final BlockFutureStairs[] PRISMARINE_STAIRS;
    public static final BlockFutureSlab.Half[] PRISMARINE_SLABS;
    public static final BlockFutureSlab.Double[] PRISMARINE_DOUBLE_SLABS;
    public static final BlockHoney HONEY_BLOCK;
    public static final BlockHoneycomb HONEYCOMB_BLOCK;
    public static final BlockBeehive BEE_NEST;
    public static final BlockBeehive BEEHIVE;
    public static final BlockNetherNylium CRIMSON_NYLIUM;
    public static final BlockNetherNylium WARPED_NYLIUM;
    public static final BlockNetherFungus CRIMSON_FUNGUS;
    public static final BlockNetherFungus WARPED_FUNGUS;
    public static final BlockNetherPlant CRIMSON_ROOTS;
    public static final BlockNetherPlant WARPED_ROOTS;
    public static final BlockNetherPlant NETHER_SPROUTS;
    public static final BlockPottedNetherPlant POTTED_CRIMSON_FUNGUS;
    public static final BlockPottedNetherPlant POTTED_WARPED_FUNGUS;
    public static final BlockPottedNetherPlant POTTED_CRIMSON_ROOTS;
    public static final BlockPottedNetherPlant POTTED_WARPED_ROOTS;
    public static final BlockNetherVine WEEPING_VINES;
    public static final BlockNetherVinePlant WEEPING_VINES_PLANT;
    public static final BlockNetherVine TWISTING_VINES;
    public static final BlockNetherVinePlant TWISTING_VINES_PLANT;
    public static final BlockNetherStem CRIMSON_STEM;
    public static final BlockNetherStem STRIPPED_CRIMSON_STEM;
    public static final BlockNetherStem CRIMSON_HYPHAE;
    public static final BlockNetherStem STRIPPED_CRIMSON_HYPHAE;
    public static final BlockNetherStem WARPED_STEM;
    public static final BlockNetherStem STRIPPED_WARPED_STEM;
    public static final BlockNetherStem WARPED_HYPHAE;
    public static final BlockNetherStem STRIPPED_WARPED_HYPHAE;
    public static final BlockNetherBlock WARPED_WART_BLOCK;
    public static final BlockNetherBlock SHROOMLIGHT;
    public static final BlockNetherPlanks CRIMSON_PLANKS;
    public static final BlockNetherPlanks WARPED_PLANKS;
    public static final BlockNetherStairs CRIMSON_STAIRS;
    public static final BlockNetherStairs WARPED_STAIRS;
    public static final BlockNetherSlab.Half CRIMSON_SLAB;
    public static final BlockNetherSlab.Double CRIMSON_DOUBLE_SLAB;
    public static final BlockNetherSlab.Half WARPED_SLAB;
    public static final BlockNetherSlab.Double WARPED_DOUBLE_SLAB;
    public static final BlockNetherFence CRIMSON_FENCE;
    public static final BlockNetherFence WARPED_FENCE;
    public static final BlockNetherFenceGate CRIMSON_FENCE_GATE;
    public static final BlockNetherFenceGate WARPED_FENCE_GATE;
    public static final BlockNetherDoor CRIMSON_DOOR;
    public static final BlockNetherDoor WARPED_DOOR;
    public static final BlockNetherTrapDoor CRIMSON_TRAPDOOR;
    public static final BlockNetherTrapDoor WARPED_TRAPDOOR;
    public static final BlockNetherTrapDoor CRIMSON_TRAPDOOR_WATERLOGGED;
    public static final BlockNetherTrapDoor WARPED_TRAPDOOR_WATERLOGGED;
    public static final BlockNetherButton CRIMSON_BUTTON;
    public static final BlockNetherButton WARPED_BUTTON;
    public static final BlockNetherPressurePlate CRIMSON_PRESSURE_PLATE;
    public static final BlockNetherPressurePlate WARPED_PRESSURE_PLATE;

    private static BlockFutureStone netherBricks(String name) {
        BlockFutureStone block = new BlockFutureStone(name, 2.0f, 6.0f, FFDSounds.NETHER_BRICKS);
        block.func_149752_b(10.0f);
        block.setMapColor(MapColor.field_151655_K);
        return block;
    }

    private static BlockNetherTrapDoor bambooTrapdoor(boolean waterlogged) {
        return new BlockNetherTrapDoor("bamboo_trapdoor", waterlogged, wet -> wet != false ? BAMBOO_TRAPDOOR_WATERLOGGED : BAMBOO_TRAPDOOR, FFDSounds.BAMBOO_WOOD, FFDSounds.BAMBOO_WOOD_TRAPDOOR_OPEN, FFDSounds.BAMBOO_WOOD_TRAPDOOR_CLOSE);
    }

    private static BlockNetherTrapDoor mangroveTrapdoor(boolean waterlogged) {
        return new BlockNetherTrapDoor("mangrove_trapdoor", waterlogged, wet -> wet != false ? MANGROVE_TRAPDOOR_WATERLOGGED : MANGROVE_TRAPDOOR, SoundType.field_185848_a, SoundEvents.field_187879_gP, SoundEvents.field_187877_gO);
    }

    private static BlockNetherTrapDoor cherryTrapdoor(boolean waterlogged) {
        return new BlockNetherTrapDoor("cherry_trapdoor", waterlogged, wet -> wet != false ? CHERRY_TRAPDOOR_WATERLOGGED : CHERRY_TRAPDOOR, FFDSounds.CHERRY_WOOD, FFDSounds.CHERRY_WOOD_TRAPDOOR_OPEN, FFDSounds.CHERRY_WOOD_TRAPDOOR_CLOSE);
    }

    private static BlockPottedNetherPlant flowerPot(String name, final Block flower) {
        return new BlockPottedNetherPlant(name, flower){

            @Override
            protected ItemStack plantStack() {
                Block effective = FFDItems.effectiveBlock(flower);
                return effective == null ? ItemStack.field_190927_a : new ItemStack(Item.func_150898_a((Block)effective));
            }
        };
    }

    private static BlockCoralBlock[] coralBlocks(BlockCoralBlock[] deadVariants) {
        BlockCoralBlock[] blocks = new BlockCoralBlock[CORAL_NAMES.length];
        for (int i = 0; i < blocks.length; ++i) {
            String prefix = deadVariants == null ? "dead_" : "";
            blocks[i] = new BlockCoralBlock(prefix + CORAL_NAMES[i] + "_coral_block", i, deadVariants == null ? null : deadVariants[i]);
        }
        return blocks;
    }

    private static BlockCoralPlant[] corals(boolean fan, BlockCoralPlant[] deadVariants) {
        BlockCoralPlant[] blocks = new BlockCoralPlant[CORAL_NAMES.length];
        for (int i = 0; i < blocks.length; ++i) {
            String prefix = deadVariants == null ? "dead_" : "";
            String suffix = fan ? "_coral_fan" : "_coral";
            blocks[i] = new BlockCoralPlant(prefix + CORAL_NAMES[i] + suffix, i, fan, deadVariants == null ? null : deadVariants[i]);
        }
        return blocks;
    }

    private static <T extends Block> T blackstoneProperties(T block, float hardness) {
        block.func_149711_c(hardness);
        block.func_149752_b(2.0f);
        if (block instanceof BlockFutureSlab) {
            ((BlockFutureSlab)block).setMapColor(MapColor.field_151646_E);
        }
        return block;
    }

    private static BlockCoralWallFan[] coralWallFans(BlockCoralWallFan[] deadVariants) {
        BlockCoralWallFan[] blocks = new BlockCoralWallFan[CORAL_NAMES.length];
        for (int i = 0; i < blocks.length; ++i) {
            String prefix = deadVariants == null ? "dead_" : "";
            blocks[i] = new BlockCoralWallFan(prefix + CORAL_NAMES[i] + "_coral_wall_fan", i, deadVariants == null ? null : deadVariants[i]);
        }
        return blocks;
    }

    private static BlockWeatheringCopper copperBlock(String name, CopperWeathering.WeatherState age, boolean waxed) {
        return new BlockWeatheringCopper(name, age, waxed);
    }

    private static BlockStrippedLog[] overworldWoods() {
        BlockStrippedLog[] blocks = new BlockStrippedLog[OVERWORLD_WOOD_NAMES.length];
        for (int i = 0; i < blocks.length; ++i) {
            blocks[i] = new BlockStrippedLog(OVERWORLD_WOOD_NAMES[i] + "_wood", i == 4 ? MapColor.field_151670_w : STRIPPED_WOOD_MAP_COLORS[i]);
        }
        return blocks;
    }

    private static BlockStrippedLog[] strippedLogs(boolean wood) {
        BlockStrippedLog[] blocks = new BlockStrippedLog[OVERWORLD_WOOD_NAMES.length];
        for (int i = 0; i < blocks.length; ++i) {
            blocks[i] = new BlockStrippedLog("stripped_" + OVERWORLD_WOOD_NAMES[i] + (wood ? "_wood" : "_log"), STRIPPED_WOOD_MAP_COLORS[i]);
        }
        return blocks;
    }

    private static BlockOverworldTrapDoor[] overworldTrapdoors(boolean waterlogged) {
        BlockOverworldTrapDoor[] blocks = new BlockOverworldTrapDoor[OVERWORLD_WOOD_NAMES.length];
        for (int i = 0; i < blocks.length; ++i) {
            blocks[i] = new BlockOverworldTrapDoor(OVERWORLD_WOOD_NAMES[i] + "_trapdoor", i, waterlogged);
        }
        return blocks;
    }

    private static BlockOverworldButton[] overworldButtons() {
        BlockOverworldButton[] blocks = new BlockOverworldButton[OVERWORLD_WOOD_NAMES.length];
        for (int i = 0; i < blocks.length; ++i) {
            blocks[i] = new BlockOverworldButton(OVERWORLD_WOOD_NAMES[i] + "_button");
        }
        return blocks;
    }

    private static BlockOverworldPressurePlate[] overworldPressurePlates() {
        BlockOverworldPressurePlate[] blocks = new BlockOverworldPressurePlate[OVERWORLD_WOOD_NAMES.length];
        for (int i = 0; i < blocks.length; ++i) {
            blocks[i] = new BlockOverworldPressurePlate(OVERWORLD_WOOD_NAMES[i] + "_pressure_plate");
        }
        return blocks;
    }

    private static BlockWoodStandingSign[] standingWoodSigns() {
        BlockWoodStandingSign[] signs = new BlockWoodStandingSign[WOOD_SIGN_NAMES.length];
        for (int i = 0; i < signs.length; ++i) {
            signs[i] = new BlockWoodStandingSign(WOOD_SIGN_NAMES[i]);
        }
        return signs;
    }

    private static BlockWoodWallSign[] wallWoodSigns() {
        BlockWoodWallSign[] signs = new BlockWoodWallSign[WOOD_SIGN_NAMES.length];
        for (int i = 0; i < signs.length; ++i) {
            signs[i] = new BlockWoodWallSign(WOOD_SIGN_NAMES[i]);
        }
        return signs;
    }

    private static BlockHangingSign[] hangingSigns(boolean wall) {
        BlockHangingSign[] signs = new BlockHangingSign[HANGING_SIGN_NAMES.length];
        for (int index = 0; index < signs.length; ++index) {
            String wood = HANGING_SIGN_NAMES[index];
            SoundType sound = "crimson".equals(wood) || "warped".equals(wood) ? FFDSounds.NETHER_WOOD_HANGING_SIGN : ("cherry".equals(wood) ? FFDSounds.CHERRY_WOOD_HANGING_SIGN : ("bamboo".equals(wood) ? FFDSounds.BAMBOO_WOOD_HANGING_SIGN : FFDSounds.HANGING_SIGN));
            signs[index] = wall ? new BlockHangingSign.Wall(wood, sound) : new BlockHangingSign(wood, sound);
        }
        return signs;
    }

    private static BlockFutureStairs[] prismarineStairs() {
        IBlockState[] states = new IBlockState[]{Blocks.field_180397_cI.func_176203_a(0), Blocks.field_180397_cI.func_176203_a(1), Blocks.field_180397_cI.func_176203_a(2)};
        String[] names = new String[]{"prismarine_stairs", "prismarine_brick_stairs", "dark_prismarine_stairs"};
        BlockFutureStairs[] stairs = new BlockFutureStairs[names.length];
        for (int i = 0; i < names.length; ++i) {
            stairs[i] = new BlockFutureStairs(names[i], states[i], SoundType.field_185851_d);
            stairs[i].func_149711_c(1.5f);
            stairs[i].func_149752_b(10.0f);
        }
        return stairs;
    }

    private static BlockFutureSlab.Half[] prismarineSlabs() {
        String[] names = new String[]{"prismarine_slab", "prismarine_brick_slab", "dark_prismarine_slab"};
        BlockFutureSlab.Half[] slabs = new BlockFutureSlab.Half[names.length];
        for (int i = 0; i < names.length; ++i) {
            slabs[i] = new BlockFutureSlab.Half(names[i], SoundType.field_185851_d);
            slabs[i].func_149711_c(1.5f);
            slabs[i].func_149752_b(10.0f);
        }
        return slabs;
    }

    private static BlockFutureSlab.Double[] prismarineDoubleSlabs(BlockFutureSlab.Half[] itemSlabs) {
        String[] names = new String[]{"prismarine_double_slab", "prismarine_brick_double_slab", "dark_prismarine_double_slab"};
        BlockFutureSlab.Double[] slabs = new BlockFutureSlab.Double[names.length];
        for (int i = 0; i < names.length; ++i) {
            slabs[i] = new BlockFutureSlab.Double(names[i], SoundType.field_185851_d, itemSlabs[i]);
            slabs[i].func_149711_c(1.5f);
            slabs[i].func_149752_b(10.0f);
        }
        return slabs;
    }

    private static BlockFutureMetal[] rawOreBlocks() {
        BlockFutureMetal[] blocks = new BlockFutureMetal[FFDRawOres.NAMES.length];
        blocks[0] = RAW_GOLD_BLOCK;
        blocks[1] = RAW_IRON_BLOCK;
        blocks[2] = RAW_COPPER_BLOCK;
        for (int i = 3; i < blocks.length; ++i) {
            blocks[i] = new BlockFutureMetal(FFDRawOres.rawBlockName(FFDRawOres.NAMES[i]), 1);
        }
        return blocks;
    }

    private static BlockWeatheringCopperStairs[] copperStairs(String[] names, BlockWeatheringCopper[] modelBlocks, boolean waxed) {
        BlockWeatheringCopperStairs[] stairs = new BlockWeatheringCopperStairs[names.length];
        CopperWeathering.WeatherState[] ages = CopperWeathering.WeatherState.values();
        for (int i = 0; i < names.length; ++i) {
            stairs[i] = new BlockWeatheringCopperStairs(names[i], modelBlocks[i].func_176223_P(), ages[i], waxed);
        }
        return stairs;
    }

    private static BlockWeatheringCopperSlab.Half[] copperSlabs(String[] names, boolean waxed) {
        BlockWeatheringCopperSlab.Half[] slabs = new BlockWeatheringCopperSlab.Half[names.length];
        CopperWeathering.WeatherState[] ages = CopperWeathering.WeatherState.values();
        for (int i = 0; i < names.length; ++i) {
            slabs[i] = new BlockWeatheringCopperSlab.Half(names[i], ages[i], waxed);
        }
        return slabs;
    }

    private static BlockWeatheringCopperSlab.Double[] copperDoubleSlabs(String[] names, BlockWeatheringCopperSlab.Half[] itemSlabs, boolean waxed) {
        BlockWeatheringCopperSlab.Double[] slabs = new BlockWeatheringCopperSlab.Double[names.length];
        CopperWeathering.WeatherState[] ages = CopperWeathering.WeatherState.values();
        for (int i = 0; i < names.length; ++i) {
            slabs[i] = new BlockWeatheringCopperSlab.Double(names[i], itemSlabs[i], ages[i], waxed);
        }
        return slabs;
    }

    private static BlockLightningRod[] lightningRods(String[] names, boolean waxed) {
        return FFDBlocks.lightningRods(names, waxed, false);
    }

    private static BlockLightningRod[] lightningRods(String[] names, boolean waxed, boolean waterlogged) {
        BlockLightningRod[] rods = new BlockLightningRod[names.length];
        CopperWeathering.WeatherState[] ages = CopperWeathering.WeatherState.values();
        for (int i = 0; i < names.length; ++i) {
            rods[i] = new BlockLightningRod(names[i], ages[i], waxed, waterlogged);
        }
        return rods;
    }

    private static BlockCandle[] candles() {
        BlockCandle[] candles = new BlockCandle[CANDLE_NAMES.length];
        for (int i = 0; i < CANDLE_NAMES.length; ++i) {
            candles[i] = new BlockCandle(CANDLE_NAMES[i]);
        }
        return candles;
    }

    private static BlockCandleCake[] candleCakes(BlockCandle[] candles) {
        BlockCandleCake[] cakes = new BlockCandleCake[candles.length];
        for (int i = 0; i < candles.length; ++i) {
            cakes[i] = new BlockCandleCake(CANDLE_NAMES[i] + "_cake", candles[i]);
        }
        return cakes;
    }

    private static void registerCopperFamily(Block[] unwaxed, Block[] waxed) {
        CopperWeathering.registerWeatheringSequence(unwaxed);
        for (int i = 0; i < unwaxed.length; ++i) {
            CopperWeathering.registerWaxedPair(unwaxed[i], waxed[i]);
        }
    }

    private static void registerWaterloggedRendering(Block ... blocks) {
        for (Block block : blocks) {
            WaterloggedBlockApi.registerRenderedBlock(block);
            WaterloggedBlockApi.registerWaterColorBlock(block);
        }
    }

    private static void registerWaterloggedRenderingArrays(Block[] ... groups) {
        for (Block[] group : groups) {
            FFDBlocks.registerWaterloggedRendering(group);
        }
    }

    private FFDBlocks() {
    }

    static {
        MUD_BRICK_STAIRS.func_149711_c(1.5f).func_149752_b(1.0f);
        MUD_BRICK_SLAB.func_149711_c(1.5f).func_149752_b(1.0f);
        MUD_BRICK_SLAB.setMapColor(MapColor.field_151658_d);
        MUD_BRICK_DOUBLE_SLAB.func_149711_c(1.5f).func_149752_b(1.0f);
        MUD_BRICK_DOUBLE_SLAB.setMapColor(MapColor.field_151658_d);
        CRYING_OBSIDIAN = new BlockCryingObsidian();
        CHISELED_NETHER_BRICKS = FFDBlocks.netherBricks("chiseled_nether_bricks");
        CRACKED_NETHER_BRICKS = FFDBlocks.netherBricks("cracked_nether_bricks");
        TARGET = new BlockTarget();
        LODESTONE = new BlockLodestone();
        RESPAWN_ANCHOR = new BlockRespawnAnchor();
        BELL = new BlockBell();
        JIGSAW = new BlockJigsaw();
        CANDLE_NAMES = new String[]{"candle", "white_candle", "orange_candle", "magenta_candle", "light_blue_candle", "yellow_candle", "lime_candle", "pink_candle", "gray_candle", "light_gray_candle", "cyan_candle", "purple_candle", "blue_candle", "brown_candle", "green_candle", "red_candle", "black_candle"};
        OVERWORLD_WOOD_NAMES = new String[]{"oak", "spruce", "birch", "jungle", "acacia", "dark_oak"};
        WOOD_SIGN_NAMES = new String[]{"spruce", "birch", "jungle", "acacia", "dark_oak"};
        HANGING_SIGN_NAMES = new String[]{"oak", "spruce", "birch", "jungle", "acacia", "dark_oak", "crimson", "warped", "mangrove", "cherry", "bamboo"};
        CHISELED_BOOKSHELF = new BlockChiseledBookshelf();
        PIGLIN_HEAD = new BlockPiglinHead();
        WOOD_STANDING_SIGNS = FFDBlocks.standingWoodSigns();
        WOOD_WALL_SIGNS = FFDBlocks.wallWoodSigns();
        HANGING_SIGNS = FFDBlocks.hangingSigns(false);
        WALL_HANGING_SIGNS = FFDBlocks.hangingSigns(true);
        CRIMSON_SIGN = new BlockWoodStandingSign("crimson");
        CRIMSON_WALL_SIGN = new BlockWoodWallSign("crimson");
        WARPED_SIGN = new BlockWoodStandingSign("warped");
        WARPED_WALL_SIGN = new BlockWoodWallSign("warped");
        STRIPPED_WOOD_MAP_COLORS = new MapColor[]{MapColor.field_151663_o, MapColor.field_151654_J, MapColor.field_151658_d, MapColor.field_151664_l, MapColor.field_151676_q, MapColor.field_151650_B};
        CORAL_NAMES = new String[]{"tube", "brain", "bubble", "fire", "horn"};
        SWEET_BERRY_BUSH = new BlockSweetBerryBush();
        MOSS_BLOCK = new BlockMoss();
        MOSS_CARPET = new BlockMossCarpet();
        CAVE_VINES = new BlockCaveVines();
        CAVE_VINES_PLANT = new BlockCaveVinesPlant();
        AZALEA = new BlockAzalea(false);
        FLOWERING_AZALEA = new BlockAzalea(true);
        POTTED_AZALEA_BUSH = new BlockPottedNetherPlant("potted_azalea_bush", (Block)AZALEA);
        POTTED_FLOWERING_AZALEA_BUSH = new BlockPottedNetherPlant("potted_flowering_azalea_bush", (Block)FLOWERING_AZALEA);
        AZALEA_LEAVES = new BlockAzaleaLeaves(false);
        FLOWERING_AZALEA_LEAVES = new BlockAzaleaLeaves(true);
        SMALL_DRIPLEAF = new BlockSmallDripleaf();
        BIG_DRIPLEAF_STEM = new BlockBigDripleafStem();
        BIG_DRIPLEAF = new BlockBigDripleaf("big_dripleaf", false);
        BIG_DRIPLEAF_WATERLOGGED = new BlockBigDripleaf("big_dripleaf_waterlogged", true);
        ROOTED_DIRT = new BlockRootedDirt();
        HANGING_ROOTS = new BlockHangingRoots();
        SPORE_BLOSSOM = new BlockSporeBlossom();
        GLOW_LICHEN = new BlockGlowLichen("glow_lichen", 0);
        GLOW_LICHEN_VARIANTS = new BlockGlowLichen[]{GLOW_LICHEN, new BlockGlowLichen("glow_lichen_1", 1), new BlockGlowLichen("glow_lichen_2", 2), new BlockGlowLichen("glow_lichen_3", 3), new BlockGlowLichen("glow_lichen_4", 4), new BlockGlowLichen("glow_lichen_5", 5), new BlockGlowLichen("glow_lichen_6", 6), new BlockGlowLichen("glow_lichen_7", 7)};
        AMETHYST_BLOCK = new BlockAmethyst("amethyst_block", FFDSounds.AMETHYST);
        BUDDING_AMETHYST = new BlockBuddingAmethyst();
        SMALL_AMETHYST_BUD = new BlockAmethystCluster("small_amethyst_bud", 3.0f, 8.0f, 1, FFDSounds.SMALL_AMETHYST_BUD, false);
        MEDIUM_AMETHYST_BUD = new BlockAmethystCluster("medium_amethyst_bud", 4.0f, 10.0f, 2, FFDSounds.MEDIUM_AMETHYST_BUD, false);
        LARGE_AMETHYST_BUD = new BlockAmethystCluster("large_amethyst_bud", 5.0f, 10.0f, 4, FFDSounds.LARGE_AMETHYST_BUD, false);
        AMETHYST_CLUSTER = new BlockAmethystCluster("amethyst_cluster", 7.0f, 10.0f, 5, FFDSounds.AMETHYST_CLUSTER, true);
        CALCITE = new BlockFutureStone("calcite", 0.75f, 0.75f, FFDSounds.CALCITE);
        BASALT = new BlockBasalt("basalt");
        POLISHED_BASALT = new BlockBasalt("polished_basalt");
        NETHER_GOLD_ORE = new BlockNetherGoldOre();
        SMOOTH_BASALT = new BlockFutureStone("smooth_basalt", 1.25f, 4.2f, FFDSounds.BASALT);
        TINTED_GLASS = new BlockTintedGlass();
        DRIPSTONE_BLOCK = new BlockFutureStone("dripstone_block", 1.5f, 1.0f, FFDSounds.DRIPSTONE_BLOCK);
        POINTED_DRIPSTONE = new BlockPointedDripstone();
        IRON_CHAIN = new BlockIronChain();
        LANTERN = new BlockLantern();
        SOUL_SOIL = new BlockSoulSoil();
        SOUL_FIRE = new BlockSoulFire();
        SOUL_TORCH = new BlockSoulTorch();
        SOUL_LANTERN = new BlockLantern(true);
        SOUL_CAMPFIRE = new BlockCampfire(true);
        CORNFLOWER = new BlockFutureFlower("cornflower", false);
        LILY_OF_THE_VALLEY = new BlockFutureFlower("lily_of_the_valley", false);
        WITHER_ROSE = new BlockFutureFlower("wither_rose", true);
        GOLDEN_DANDELION = new BlockFutureFlower("golden_dandelion", false);
        POTTED_GOLDEN_DANDELION = FFDBlocks.flowerPot("potted_golden_dandelion", (Block)GOLDEN_DANDELION);
        POTTED_CORNFLOWER = FFDBlocks.flowerPot("potted_cornflower", (Block)CORNFLOWER);
        POTTED_LILY_OF_THE_VALLEY = FFDBlocks.flowerPot("potted_lily_of_the_valley", (Block)LILY_OF_THE_VALLEY);
        POTTED_WITHER_ROSE = FFDBlocks.flowerPot("potted_wither_rose", (Block)WITHER_ROSE);
        BAMBOO = new BlockBamboo();
        SCAFFOLDING = new BlockScaffolding();
        BAMBOO_SAPLING = new BlockBambooSapling();
        POTTED_BAMBOO = new BlockPottedNetherPlant("potted_bamboo", BAMBOO){

            @Override
            protected ItemStack plantStack() {
                return FFDItems.effectiveStack(FFDItems.BAMBOO);
            }
        };
        LIGHT = new BlockLight();
        CANDLES = FFDBlocks.candles();
        CANDLE_CAKES = FFDBlocks.candleCakes(CANDLES);
        CANDLE = CANDLES[0];
        CANDLE_CAKE = CANDLE_CAKES[0];
        POWDER_SNOW = new BlockPowderSnow();
        LAVA_CAULDRON = new BlockFutureCauldron("lava_cauldron", BlockFutureCauldron.Content.LAVA);
        POWDER_SNOW_CAULDRON = new BlockFutureCauldron("powder_snow_cauldron", BlockFutureCauldron.Content.POWDER_SNOW);
        BLACKSTONE = new BlockBlackstone("blackstone", 1.5f, SoundType.field_185851_d);
        POLISHED_BLACKSTONE = new BlockBlackstone("polished_blackstone", 2.0f, SoundType.field_185851_d);
        POLISHED_BLACKSTONE_BRICKS = new BlockBlackstone("polished_blackstone_bricks", 1.5f, SoundType.field_185851_d);
        CRACKED_POLISHED_BLACKSTONE_BRICKS = new BlockBlackstone("cracked_polished_blackstone_bricks", 1.5f, SoundType.field_185851_d);
        CHISELED_POLISHED_BLACKSTONE = new BlockBlackstone("chiseled_polished_blackstone", 1.5f, SoundType.field_185851_d);
        GILDED_BLACKSTONE = new BlockBlackstone.Gilded(FFDSounds.GILDED_BLACKSTONE);
        BLACKSTONE_STAIRS = FFDBlocks.blackstoneProperties(new BlockFutureStairs("blackstone_stairs", BLACKSTONE.func_176223_P(), SoundType.field_185851_d), 1.5f);
        BLACKSTONE_SLAB = FFDBlocks.blackstoneProperties(new BlockFutureSlab.Half("blackstone_slab", SoundType.field_185851_d), 2.0f);
        BLACKSTONE_DOUBLE_SLAB = FFDBlocks.blackstoneProperties(new BlockFutureSlab.Double("blackstone_double_slab", SoundType.field_185851_d, BLACKSTONE_SLAB), 2.0f);
        BLACKSTONE_WALL = new BlockModernWall("blackstone_wall", BLACKSTONE.func_176223_P(), 1.5f, 6.0f);
        POLISHED_BLACKSTONE_STAIRS = FFDBlocks.blackstoneProperties(new BlockFutureStairs("polished_blackstone_stairs", POLISHED_BLACKSTONE.func_176223_P(), SoundType.field_185851_d), 2.0f);
        POLISHED_BLACKSTONE_SLAB = FFDBlocks.blackstoneProperties(new BlockFutureSlab.Half("polished_blackstone_slab", SoundType.field_185851_d), 2.0f);
        POLISHED_BLACKSTONE_DOUBLE_SLAB = FFDBlocks.blackstoneProperties(new BlockFutureSlab.Double("polished_blackstone_double_slab", SoundType.field_185851_d, POLISHED_BLACKSTONE_SLAB), 2.0f);
        POLISHED_BLACKSTONE_WALL = new BlockModernWall("polished_blackstone_wall", POLISHED_BLACKSTONE.func_176223_P(), 2.0f, 6.0f);
        POLISHED_BLACKSTONE_BRICK_STAIRS = FFDBlocks.blackstoneProperties(new BlockFutureStairs("polished_blackstone_brick_stairs", POLISHED_BLACKSTONE_BRICKS.func_176223_P(), SoundType.field_185851_d), 1.5f);
        POLISHED_BLACKSTONE_BRICK_SLAB = FFDBlocks.blackstoneProperties(new BlockFutureSlab.Half("polished_blackstone_brick_slab", SoundType.field_185851_d), 2.0f);
        POLISHED_BLACKSTONE_BRICK_DOUBLE_SLAB = FFDBlocks.blackstoneProperties(new BlockFutureSlab.Double("polished_blackstone_brick_double_slab", SoundType.field_185851_d, POLISHED_BLACKSTONE_BRICK_SLAB), 2.0f);
        POLISHED_BLACKSTONE_BRICK_WALL = new BlockModernWall("polished_blackstone_brick_wall", POLISHED_BLACKSTONE_BRICKS.func_176223_P(), 1.5f, 6.0f);
        POLISHED_BLACKSTONE_BUTTON = new BlockBlackstone.Button();
        POLISHED_BLACKSTONE_PRESSURE_PLATE = new BlockBlackstone.PressurePlate();
        DEEPSLATE = new BlockDeepslate();
        COBBLED_DEEPSLATE = new BlockFutureStone("cobbled_deepslate", 3.5f, 6.0f, FFDSounds.DEEPSLATE);
        POLISHED_DEEPSLATE = new BlockFutureStone("polished_deepslate", 3.5f, 6.0f, FFDSounds.DEEPSLATE_BRICKS);
        DEEPSLATE_BRICKS = new BlockFutureStone("deepslate_bricks", 3.5f, 6.0f, FFDSounds.DEEPSLATE_BRICKS);
        CRACKED_DEEPSLATE_BRICKS = new BlockFutureStone("cracked_deepslate_bricks", 3.5f, 6.0f, FFDSounds.DEEPSLATE_BRICKS);
        DEEPSLATE_TILES = new BlockFutureStone("deepslate_tiles", 3.5f, 6.0f, FFDSounds.DEEPSLATE_BRICKS);
        CRACKED_DEEPSLATE_TILES = new BlockFutureStone("cracked_deepslate_tiles", 3.5f, 6.0f, FFDSounds.DEEPSLATE_BRICKS);
        CHISELED_DEEPSLATE = new BlockFutureStone("chiseled_deepslate", 3.5f, 6.0f, FFDSounds.DEEPSLATE_BRICKS);
        TUFF = new BlockFutureStone("tuff", 1.5f, 6.0f, FFDSounds.TUFF);
        INFESTED_DEEPSLATE = new BlockInfestedDeepslate();
        COBBLED_DEEPSLATE_STAIRS = new BlockFutureStairs("cobbled_deepslate_stairs", COBBLED_DEEPSLATE.func_176223_P(), FFDSounds.DEEPSLATE);
        POLISHED_DEEPSLATE_STAIRS = new BlockFutureStairs("polished_deepslate_stairs", POLISHED_DEEPSLATE.func_176223_P(), FFDSounds.DEEPSLATE_BRICKS);
        DEEPSLATE_BRICK_STAIRS = new BlockFutureStairs("deepslate_brick_stairs", DEEPSLATE_BRICKS.func_176223_P(), FFDSounds.DEEPSLATE_BRICKS);
        DEEPSLATE_TILE_STAIRS = new BlockFutureStairs("deepslate_tile_stairs", DEEPSLATE_TILES.func_176223_P(), FFDSounds.DEEPSLATE_BRICKS);
        COBBLED_DEEPSLATE_SLAB = new BlockFutureSlab.Half("cobbled_deepslate_slab", FFDSounds.DEEPSLATE);
        COBBLED_DEEPSLATE_DOUBLE_SLAB = new BlockFutureSlab.Double("cobbled_deepslate_double_slab", FFDSounds.DEEPSLATE, COBBLED_DEEPSLATE_SLAB);
        POLISHED_DEEPSLATE_SLAB = new BlockFutureSlab.Half("polished_deepslate_slab", FFDSounds.DEEPSLATE_BRICKS);
        POLISHED_DEEPSLATE_DOUBLE_SLAB = new BlockFutureSlab.Double("polished_deepslate_double_slab", FFDSounds.DEEPSLATE_BRICKS, POLISHED_DEEPSLATE_SLAB);
        DEEPSLATE_BRICK_SLAB = new BlockFutureSlab.Half("deepslate_brick_slab", FFDSounds.DEEPSLATE_BRICKS);
        DEEPSLATE_BRICK_DOUBLE_SLAB = new BlockFutureSlab.Double("deepslate_brick_double_slab", FFDSounds.DEEPSLATE_BRICKS, DEEPSLATE_BRICK_SLAB);
        DEEPSLATE_TILE_SLAB = new BlockFutureSlab.Half("deepslate_tile_slab", FFDSounds.DEEPSLATE_BRICKS);
        DEEPSLATE_TILE_DOUBLE_SLAB = new BlockFutureSlab.Double("deepslate_tile_double_slab", FFDSounds.DEEPSLATE_BRICKS, DEEPSLATE_TILE_SLAB);
        COBBLED_DEEPSLATE_WALL = new BlockFutureWall("cobbled_deepslate_wall", COBBLED_DEEPSLATE);
        POLISHED_DEEPSLATE_WALL = new BlockFutureWall("polished_deepslate_wall", POLISHED_DEEPSLATE);
        DEEPSLATE_BRICK_WALL = new BlockFutureWall("deepslate_brick_wall", DEEPSLATE_BRICKS);
        DEEPSLATE_TILE_WALL = new BlockFutureWall("deepslate_tile_wall", DEEPSLATE_TILES);
        DEEPSLATE_COAL_ORE = new BlockFutureOre("deepslate_coal_ore", BlockFutureOre.Drop.COAL, 0);
        DEEPSLATE_IRON_ORE = new BlockFutureOre("deepslate_iron_ore", BlockFutureOre.Drop.IRON, 1);
        DEEPSLATE_COPPER_ORE = new BlockFutureOre("deepslate_copper_ore", BlockFutureOre.Drop.COPPER, 1);
        DEEPSLATE_GOLD_ORE = new BlockFutureOre("deepslate_gold_ore", BlockFutureOre.Drop.GOLD, 2);
        DEEPSLATE_REDSTONE_ORE = new BlockFutureRedstoneOre();
        DEEPSLATE_LAPIS_ORE = new BlockFutureOre("deepslate_lapis_ore", BlockFutureOre.Drop.LAPIS, 1);
        DEEPSLATE_DIAMOND_ORE = new BlockFutureOre("deepslate_diamond_ore", BlockFutureOre.Drop.DIAMOND, 2);
        DEEPSLATE_EMERALD_ORE = new BlockFutureOre("deepslate_emerald_ore", BlockFutureOre.Drop.EMERALD, 2);
        COPPER_ORE = new BlockFutureOre("copper_ore", BlockFutureOre.Drop.COPPER, 1, 3.0f, SoundType.field_185851_d);
        RAW_IRON_BLOCK = new BlockFutureMetal("raw_iron_block", 1);
        RAW_GOLD_BLOCK = new BlockFutureMetal("raw_gold_block", 2);
        RAW_COPPER_BLOCK = new BlockFutureMetal("raw_copper_block", 1);
        RAW_ORE_BLOCKS = FFDBlocks.rawOreBlocks();
        COPPER_BLOCKS = new BlockWeatheringCopper[]{FFDBlocks.copperBlock("copper_block", CopperWeathering.WeatherState.UNAFFECTED, false), FFDBlocks.copperBlock("exposed_copper", CopperWeathering.WeatherState.EXPOSED, false), FFDBlocks.copperBlock("weathered_copper", CopperWeathering.WeatherState.WEATHERED, false), FFDBlocks.copperBlock("oxidized_copper", CopperWeathering.WeatherState.OXIDIZED, false)};
        WAXED_COPPER_BLOCKS = new BlockWeatheringCopper[]{FFDBlocks.copperBlock("waxed_copper_block", CopperWeathering.WeatherState.UNAFFECTED, true), FFDBlocks.copperBlock("waxed_exposed_copper", CopperWeathering.WeatherState.EXPOSED, true), FFDBlocks.copperBlock("waxed_weathered_copper", CopperWeathering.WeatherState.WEATHERED, true), FFDBlocks.copperBlock("waxed_oxidized_copper", CopperWeathering.WeatherState.OXIDIZED, true)};
        CUT_COPPER_BLOCKS = new BlockWeatheringCopper[]{FFDBlocks.copperBlock("cut_copper", CopperWeathering.WeatherState.UNAFFECTED, false), FFDBlocks.copperBlock("exposed_cut_copper", CopperWeathering.WeatherState.EXPOSED, false), FFDBlocks.copperBlock("weathered_cut_copper", CopperWeathering.WeatherState.WEATHERED, false), FFDBlocks.copperBlock("oxidized_cut_copper", CopperWeathering.WeatherState.OXIDIZED, false)};
        WAXED_CUT_COPPER_BLOCKS = new BlockWeatheringCopper[]{FFDBlocks.copperBlock("waxed_cut_copper", CopperWeathering.WeatherState.UNAFFECTED, true), FFDBlocks.copperBlock("waxed_exposed_cut_copper", CopperWeathering.WeatherState.EXPOSED, true), FFDBlocks.copperBlock("waxed_weathered_cut_copper", CopperWeathering.WeatherState.WEATHERED, true), FFDBlocks.copperBlock("waxed_oxidized_cut_copper", CopperWeathering.WeatherState.OXIDIZED, true)};
        CUT_COPPER_STAIRS = FFDBlocks.copperStairs(new String[]{"cut_copper_stairs", "exposed_cut_copper_stairs", "weathered_cut_copper_stairs", "oxidized_cut_copper_stairs"}, CUT_COPPER_BLOCKS, false);
        WAXED_CUT_COPPER_STAIRS = FFDBlocks.copperStairs(new String[]{"waxed_cut_copper_stairs", "waxed_exposed_cut_copper_stairs", "waxed_weathered_cut_copper_stairs", "waxed_oxidized_cut_copper_stairs"}, WAXED_CUT_COPPER_BLOCKS, true);
        CUT_COPPER_SLABS = FFDBlocks.copperSlabs(new String[]{"cut_copper_slab", "exposed_cut_copper_slab", "weathered_cut_copper_slab", "oxidized_cut_copper_slab"}, false);
        WAXED_CUT_COPPER_SLABS = FFDBlocks.copperSlabs(new String[]{"waxed_cut_copper_slab", "waxed_exposed_cut_copper_slab", "waxed_weathered_cut_copper_slab", "waxed_oxidized_cut_copper_slab"}, true);
        CUT_COPPER_DOUBLE_SLABS = FFDBlocks.copperDoubleSlabs(new String[]{"cut_copper_double_slab", "exposed_cut_copper_double_slab", "weathered_cut_copper_double_slab", "oxidized_cut_copper_double_slab"}, CUT_COPPER_SLABS, false);
        WAXED_CUT_COPPER_DOUBLE_SLABS = FFDBlocks.copperDoubleSlabs(new String[]{"waxed_cut_copper_double_slab", "waxed_exposed_cut_copper_double_slab", "waxed_weathered_cut_copper_double_slab", "waxed_oxidized_cut_copper_double_slab"}, WAXED_CUT_COPPER_SLABS, true);
        LIGHTNING_RODS = FFDBlocks.lightningRods(new String[]{"lightning_rod", "exposed_lightning_rod", "weathered_lightning_rod", "oxidized_lightning_rod"}, false);
        WAXED_LIGHTNING_RODS = FFDBlocks.lightningRods(new String[]{"waxed_lightning_rod", "waxed_exposed_lightning_rod", "waxed_weathered_lightning_rod", "waxed_oxidized_lightning_rod"}, true);
        LIGHTNING_RODS_WATERLOGGED = FFDBlocks.lightningRods(new String[]{"lightning_rod", "exposed_lightning_rod", "weathered_lightning_rod", "oxidized_lightning_rod"}, false, true);
        WAXED_LIGHTNING_RODS_WATERLOGGED = FFDBlocks.lightningRods(new String[]{"waxed_lightning_rod", "waxed_exposed_lightning_rod", "waxed_weathered_lightning_rod", "waxed_oxidized_lightning_rod"}, true, true);
        COPPER_BLOCK = COPPER_BLOCKS[0];
        CUT_COPPER = CUT_COPPER_BLOCKS[0];
        CUT_COPPER_STAIR = CUT_COPPER_STAIRS[0];
        CUT_COPPER_SLAB = CUT_COPPER_SLABS[0];
        CUT_COPPER_DOUBLE_SLAB = CUT_COPPER_DOUBLE_SLABS[0];
        LIGHTNING_ROD = LIGHTNING_RODS[0];
        KELP_YOUNG = new BlockKelpYoung();
        KELP = new BlockKelp();
        KELP_PLANT = new BlockKelpPlant();
        DRIED_KELP_BLOCK = new BlockDriedKelp();
        SEAGRASS = new BlockSeagrass();
        TALL_SEAGRASS = new BlockTallSeagrass();
        SEA_PICKLE = new BlockSeaPickle();
        DEAD_CORAL_BLOCKS = FFDBlocks.coralBlocks(null);
        CORAL_BLOCKS = FFDBlocks.coralBlocks(DEAD_CORAL_BLOCKS);
        DEAD_CORALS = FFDBlocks.corals(false, null);
        CORALS = FFDBlocks.corals(false, DEAD_CORALS);
        DEAD_CORAL_WALL_FANS = FFDBlocks.coralWallFans(null);
        CORAL_WALL_FANS = FFDBlocks.coralWallFans(DEAD_CORAL_WALL_FANS);
        DEAD_CORAL_FANS = FFDBlocks.corals(true, null);
        CORAL_FANS = FFDBlocks.corals(true, DEAD_CORAL_FANS);
        TURTLE_EGG = new BlockTurtleEgg();
        BLUE_ICE = new BlockBlueIce();
        CONDUIT = new BlockConduit();
        BUBBLE_COLUMN = new BlockBubbleColumn();
        WOODS = FFDBlocks.overworldWoods();
        STRIPPED_LOGS = FFDBlocks.strippedLogs(false);
        STRIPPED_WOODS = FFDBlocks.strippedLogs(true);
        OVERWORLD_TRAPDOORS = FFDBlocks.overworldTrapdoors(false);
        OVERWORLD_TRAPDOORS_WATERLOGGED = FFDBlocks.overworldTrapdoors(true);
        OVERWORLD_BUTTONS = FFDBlocks.overworldButtons();
        OVERWORLD_PRESSURE_PLATES = FFDBlocks.overworldPressurePlates();
        PUMPKIN = new BlockNoFacePumpkin();
        PRISMARINE_STAIRS = FFDBlocks.prismarineStairs();
        PRISMARINE_SLABS = FFDBlocks.prismarineSlabs();
        PRISMARINE_DOUBLE_SLABS = FFDBlocks.prismarineDoubleSlabs(PRISMARINE_SLABS);
        HONEY_BLOCK = new BlockHoney();
        HONEYCOMB_BLOCK = new BlockHoneycomb();
        BEE_NEST = new BlockBeehive(true);
        BEEHIVE = new BlockBeehive(false);
        CRIMSON_NYLIUM = new BlockNetherNylium(false);
        WARPED_NYLIUM = new BlockNetherNylium(true);
        CRIMSON_FUNGUS = new BlockNetherFungus(false);
        WARPED_FUNGUS = new BlockNetherFungus(true);
        CRIMSON_ROOTS = new BlockNetherPlant("crimson_roots");
        WARPED_ROOTS = new BlockNetherPlant("warped_roots");
        NETHER_SPROUTS = new BlockNetherPlant("nether_sprouts", 12.0, 3.0);
        POTTED_CRIMSON_FUNGUS = new BlockPottedNetherPlant("potted_crimson_fungus", (Block)CRIMSON_FUNGUS);
        POTTED_WARPED_FUNGUS = new BlockPottedNetherPlant("potted_warped_fungus", (Block)WARPED_FUNGUS);
        POTTED_CRIMSON_ROOTS = new BlockPottedNetherPlant("potted_crimson_roots", (Block)CRIMSON_ROOTS);
        POTTED_WARPED_ROOTS = new BlockPottedNetherPlant("potted_warped_roots", (Block)WARPED_ROOTS);
        WEEPING_VINES = new BlockNetherVine("weeping_vines", false, false);
        WEEPING_VINES_PLANT = new BlockNetherVinePlant("weeping_vines_plant", false);
        TWISTING_VINES = new BlockNetherVine("twisting_vines", true, true);
        TWISTING_VINES_PLANT = new BlockNetherVinePlant("twisting_vines_plant", true);
        CRIMSON_STEM = new BlockNetherStem("crimson_stem");
        STRIPPED_CRIMSON_STEM = new BlockNetherStem("stripped_crimson_stem");
        CRIMSON_HYPHAE = new BlockNetherStem("crimson_hyphae");
        STRIPPED_CRIMSON_HYPHAE = new BlockNetherStem("stripped_crimson_hyphae");
        WARPED_STEM = new BlockNetherStem("warped_stem");
        STRIPPED_WARPED_STEM = new BlockNetherStem("stripped_warped_stem");
        WARPED_HYPHAE = new BlockNetherStem("warped_hyphae");
        STRIPPED_WARPED_HYPHAE = new BlockNetherStem("stripped_warped_hyphae");
        WARPED_WART_BLOCK = new BlockNetherBlock("warped_wart_block", Material.field_151577_b, FFDSounds.WART_BLOCK, 1.0f);
        SHROOMLIGHT = new BlockNetherBlock("shroomlight", Material.field_151592_s, FFDSounds.SHROOMLIGHT, 1.0f);
        CRIMSON_PLANKS = new BlockNetherPlanks("crimson_planks");
        WARPED_PLANKS = new BlockNetherPlanks("warped_planks");
        CRIMSON_STAIRS = new BlockNetherStairs("crimson_stairs", CRIMSON_PLANKS.func_176223_P());
        WARPED_STAIRS = new BlockNetherStairs("warped_stairs", WARPED_PLANKS.func_176223_P());
        CRIMSON_SLAB = new BlockNetherSlab.Half("crimson_slab", true);
        CRIMSON_DOUBLE_SLAB = new BlockNetherSlab.Double("crimson_double_slab", true);
        WARPED_SLAB = new BlockNetherSlab.Half("warped_slab", false);
        WARPED_DOUBLE_SLAB = new BlockNetherSlab.Double("warped_double_slab", false);
        CRIMSON_FENCE = new BlockNetherFence("crimson_fence");
        WARPED_FENCE = new BlockNetherFence("warped_fence");
        CRIMSON_FENCE_GATE = new BlockNetherFenceGate("crimson_fence_gate");
        WARPED_FENCE_GATE = new BlockNetherFenceGate("warped_fence_gate");
        CRIMSON_DOOR = new BlockNetherDoor("crimson_door");
        WARPED_DOOR = new BlockNetherDoor("warped_door");
        CRIMSON_TRAPDOOR = new BlockNetherTrapDoor("crimson_trapdoor");
        WARPED_TRAPDOOR = new BlockNetherTrapDoor("warped_trapdoor");
        CRIMSON_TRAPDOOR_WATERLOGGED = new BlockNetherTrapDoor("crimson_trapdoor", true);
        WARPED_TRAPDOOR_WATERLOGGED = new BlockNetherTrapDoor("warped_trapdoor", true);
        CRIMSON_BUTTON = new BlockNetherButton("crimson_button");
        WARPED_BUTTON = new BlockNetherButton("warped_button");
        CRIMSON_PRESSURE_PLATE = new BlockNetherPressurePlate("crimson_pressure_plate");
        WARPED_PRESSURE_PLATE = new BlockNetherPressurePlate("warped_pressure_plate");
        FFDBlocks.registerWaterloggedRendering(FFDStoneDecor.blocks().toArray(new Block[0]));
        SHROOMLIGHT.func_149715_a(1.0f);
        FFDBlocks.registerCopperFamily(COPPER_BLOCKS, WAXED_COPPER_BLOCKS);
        FFDBlocks.registerCopperFamily(CUT_COPPER_BLOCKS, WAXED_CUT_COPPER_BLOCKS);
        FFDBlocks.registerCopperFamily((Block[])CUT_COPPER_STAIRS, (Block[])WAXED_CUT_COPPER_STAIRS);
        FFDBlocks.registerCopperFamily((Block[])CUT_COPPER_SLABS, (Block[])WAXED_CUT_COPPER_SLABS);
        FFDBlocks.registerCopperFamily((Block[])CUT_COPPER_DOUBLE_SLABS, (Block[])WAXED_CUT_COPPER_DOUBLE_SLABS);
        FFDBlocks.registerCopperFamily((Block[])LIGHTNING_RODS, (Block[])WAXED_LIGHTNING_RODS);
        FFDBlocks.registerCopperFamily((Block[])LIGHTNING_RODS_WATERLOGGED, (Block[])WAXED_LIGHTNING_RODS_WATERLOGGED);
        FFDBlocks.registerWaterloggedRendering(new Block[]{AZALEA_LEAVES, FLOWERING_AZALEA_LEAVES, KELP_YOUNG, KELP, KELP_PLANT, SEAGRASS, TALL_SEAGRASS, SEA_PICKLE, SMALL_DRIPLEAF, BIG_DRIPLEAF_STEM, BIG_DRIPLEAF, BIG_DRIPLEAF_WATERLOGGED, HANGING_ROOTS, SMALL_AMETHYST_BUD, MEDIUM_AMETHYST_BUD, LARGE_AMETHYST_BUD, AMETHYST_CLUSTER, IRON_CHAIN, LANTERN});
        FFDBlocks.registerWaterloggedRendering(new Block[]{BLACKSTONE_STAIRS, POLISHED_BLACKSTONE_STAIRS, POLISHED_BLACKSTONE_BRICK_STAIRS, BLACKSTONE_SLAB, BLACKSTONE_DOUBLE_SLAB, POLISHED_BLACKSTONE_SLAB, POLISHED_BLACKSTONE_DOUBLE_SLAB, POLISHED_BLACKSTONE_BRICK_SLAB, POLISHED_BLACKSTONE_BRICK_DOUBLE_SLAB, BLACKSTONE_WALL, POLISHED_BLACKSTONE_WALL, POLISHED_BLACKSTONE_BRICK_WALL});
        FFDBlocks.registerWaterloggedRendering(new Block[]{COBBLED_DEEPSLATE_WALL, POLISHED_DEEPSLATE_WALL, DEEPSLATE_BRICK_WALL, DEEPSLATE_TILE_WALL});
        FFDBlocks.registerWaterloggedRendering(CANDLES);
        FFDBlocks.registerWaterloggedRendering(GLOW_LICHEN_VARIANTS);
        FFDBlocks.registerWaterloggedRendering(DEAD_CORALS);
        FFDBlocks.registerWaterloggedRendering(CORALS);
        FFDBlocks.registerWaterloggedRendering(DEAD_CORAL_FANS);
        FFDBlocks.registerWaterloggedRendering(CORAL_FANS);
        FFDBlocks.registerWaterloggedRendering(DEAD_CORAL_WALL_FANS);
        FFDBlocks.registerWaterloggedRendering(CORAL_WALL_FANS);
        FFDBlocks.registerWaterloggedRendering(new Block[]{CONDUIT});
        FFDBlocks.registerWaterloggedRendering(BUBBLE_COLUMN);
        FFDBlocks.registerWaterloggedRendering((Block[])PRISMARINE_STAIRS);
        FFDBlocks.registerWaterloggedRendering((Block[])PRISMARINE_SLABS);
        FFDBlocks.registerWaterloggedRendering((Block[])PRISMARINE_DOUBLE_SLABS);
        FFDBlocks.registerWaterloggedRendering(new Block[]{COBBLED_DEEPSLATE_STAIRS, POLISHED_DEEPSLATE_STAIRS, DEEPSLATE_BRICK_STAIRS, DEEPSLATE_TILE_STAIRS, COBBLED_DEEPSLATE_SLAB, POLISHED_DEEPSLATE_SLAB, DEEPSLATE_BRICK_SLAB, DEEPSLATE_TILE_SLAB, COBBLED_DEEPSLATE_DOUBLE_SLAB, POLISHED_DEEPSLATE_DOUBLE_SLAB, DEEPSLATE_BRICK_DOUBLE_SLAB, DEEPSLATE_TILE_DOUBLE_SLAB});
        FFDBlocks.registerWaterloggedRenderingArrays(new Block[][]{CUT_COPPER_STAIRS, WAXED_CUT_COPPER_STAIRS, CUT_COPPER_SLABS, WAXED_CUT_COPPER_SLABS, CUT_COPPER_DOUBLE_SLABS, WAXED_CUT_COPPER_DOUBLE_SLABS});
        FFDBlocks.registerWaterloggedRendering(new Block[]{CRIMSON_STAIRS, WARPED_STAIRS, CRIMSON_SLAB, WARPED_SLAB, CRIMSON_FENCE, WARPED_FENCE, CRIMSON_TRAPDOOR, WARPED_TRAPDOOR, CRIMSON_TRAPDOOR_WATERLOGGED, WARPED_TRAPDOOR_WATERLOGGED});
        FFDBlocks.registerWaterloggedRenderingArrays(new Block[][]{LIGHTNING_RODS, WAXED_LIGHTNING_RODS, LIGHTNING_RODS_WATERLOGGED, WAXED_LIGHTNING_RODS_WATERLOGGED});
        FFDBlocks.registerWaterloggedRenderingArrays(new Block[][]{OVERWORLD_TRAPDOORS, OVERWORLD_TRAPDOORS_WATERLOGGED});
        FFDBlocks.registerWaterloggedRendering(new Block[]{CHERRY_STAIRS, CHERRY_SLAB, CHERRY_FENCE, CHERRY_TRAPDOOR, CHERRY_TRAPDOOR_WATERLOGGED});
        FFDBlocks.registerWaterloggedRendering(SCULK_SENSOR, SCULK_SHRIEKER, CALIBRATED_SCULK_SENSOR);
        FFDBlocks.registerWaterloggedRendering(new Block[]{DECORATED_POT});
        FFDBlocks.registerWaterloggedRenderingArrays(new Block[][]{HANGING_SIGNS, WALL_HANGING_SIGNS});
        FFDBlocks.registerWaterloggedRendering(SCULK_VEINS);
        FFDBlocks.registerWaterloggedRendering(new Block[]{MANGROVE_STAIRS, MANGROVE_SLAB, MANGROVE_FENCE, MANGROVE_TRAPDOOR, MANGROVE_TRAPDOOR_WATERLOGGED, MANGROVE_LEAVES, MANGROVE_PROPAGULE, MANGROVE_ROOTS});
        FFDBlocks.registerWaterloggedRendering(new Block[]{BAMBOO_STAIRS, BAMBOO_SLAB, BAMBOO_MOSAIC_STAIRS, BAMBOO_MOSAIC_SLAB, BAMBOO_FENCE, BAMBOO_TRAPDOOR, BAMBOO_TRAPDOOR_WATERLOGGED});
    }
}

