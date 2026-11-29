/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.JsonParseException
 *  net.minecraft.block.Block
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityList
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.nbt.NBTTagString
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.config.ConfigCategory
 *  net.minecraftforge.common.config.Configuration
 *  net.minecraftforge.common.config.Property
 *  net.minecraftforge.fluids.Fluid
 *  net.minecraftforge.fluids.FluidRegistry
 *  net.minecraftforge.fml.common.Loader
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 */
package xy177.farmersfuturedelight.common;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.config.ConfigCategory;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.common.config.Property;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.FFDCompat;
import xy177.farmersfuturedelight.common.FFDPowderSnowEvents;
import xy177.farmersfuturedelight.common.fluid.FFDFluidloggedData;
import xy177.farmersfuturedelight.common.registry.FFDRawOres;

public final class FFDConfig {
    private static final String CATEGORY_FEATURES = "features";
    private static final String CATEGORY_GAMEPLAY = "gameplay";
    private static final String CATEGORY_WORLDGEN = "worldgen";
    private static final String CATEGORY_GROWTH = "growth";
    private static final String CATEGORY_PARTICLES = "particles";
    private static final String CATEGORY_DEBUG = "debug";
    private static final String CATEGORY_INTERNAL = "internal";
    private static final String CATEGORY_COMPATIBILITY = "compatibility";
    private static final String CATEGORY_COMMANDS = "commands";
    private static final int CURRENT_CONFIG_VERSION = 24;
    private static final String[] DEFAULT_BEE_NEST_LEAVES = new String[]{"minecraft:leaves[variant=oak]", "minecraft:leaves[variant=birch]", "farmers_future_delight:cherry_leaves", "farmers_future_delight:mangrove_leaves"};
    private static final String[] DEFAULT_TURTLE_EGG_DESTROYING_MOBS = new String[]{"minecraft:zombie", "minecraft:husk", "minecraft:zombie_villager", "farmers_future_delight:drowned", "minecraft:zombie_pigman"};
    private static final String[] DEFAULT_SUSPICIOUS_STEW_INGREDIENTS = new String[]{"minecraft:yellow_flower;0;minecraft:saturation;7", "farmers_future_delight:golden_dandelion;0;minecraft:saturation;7", "minecraft:red_flower;0;minecraft:night_vision;100", "minecraft:red_flower;1;minecraft:saturation;7", "minecraft:red_flower;2;minecraft:fire_resistance;60", "minecraft:red_flower;3;minecraft:blindness;220", "minecraft:red_flower;4;minecraft:weakness;140", "minecraft:red_flower;5;minecraft:weakness;140", "minecraft:red_flower;6;minecraft:weakness;140", "minecraft:red_flower;7;minecraft:weakness;140", "minecraft:red_flower;8;minecraft:regeneration;140", "farmers_future_delight:cornflower;0;minecraft:jump_boost;100", "farmers_future_delight:lily_of_the_valley;0;minecraft:poison;220", "farmers_future_delight:wither_rose;0;minecraft:wither;140", "farmers_future_delight:torchflower;0;minecraft:night_vision;100"};
    private static final String AUTO_COMPATIBILITY_COMMENT = "\u9010\u4e2a\u63a7\u5236 AUTO \u81ea\u52a8\u907f\u8ba9\u7684\u5916\u90e8\u6a21\u7ec4\u3002\u4ec5\u5f53\u5bf9\u5e94\u5185\u5bb9\u5f00\u5173\u4e3a AUTO \u65f6\u751f\u6548\u3002\u6bcf\u884c\u683c\u5f0f\u4e3a \u5185\u5bb9\u6ce8\u518c\u540d@\u5916\u90e8\u6a21\u7ec4ID=true\u6216false\uff1atrue \u8868\u793a\u8be5\u6a21\u7ec4\u63d0\u4f9b\u5bf9\u5e94\u5185\u5bb9\u65f6\u8ba9\u4f4d\u7ed9\u5b83\uff0cfalse \u8868\u793a\u5ffd\u7565\u8be5\u6a21\u7ec4\u5e76\u7ee7\u7eed\u4f7f\u7528\u672a\u4e16\u4e4b\u4e50\u5185\u5bb9\u3002\u9ed8\u8ba4\u5168\u90e8\u4e3a true\uff0c\u540d\u5355\u5305\u542b\u6240\u6709\u5df2\u652f\u6301\u7684\u5185\u5bb9\u4e0e\u6a21\u7ec4\u7ec4\u5408\uff0c\u5373\u4f7f\u5bf9\u5e94\u6a21\u7ec4\u672a\u5b89\u88c5\u4e5f\u4f1a\u4fdd\u7559\uff1b\u672a\u5217\u51fa\u7684\u7ec4\u5408\u7ee7\u7eed\u4f7f\u7528 AUTO \u7684\u6b63\u5e38\u5224\u5b9a\u3002\u4f7f\u7528 /ffd_compat preset \u53ef\u7528\u5185\u7f6e\u7684\u7ea6\u5b9a\u9884\u8bbe\u8986\u76d6\u6b64\u540d\u5355\u3002\u4fee\u6539\u540e\u9700\u91cd\u542f\u6e38\u620f\u6216\u670d\u52a1\u7aef\u3002";
    public static FeatureMode sweetBerryMode;
    public static FeatureMode honeyMode;
    public static FeatureMode glowSquidMode;
    public static FeatureMode glowBerryMode;
    public static FeatureMode mossMode;
    public static FeatureMode lushCaveMode;
    public static FeatureMode azaleaMode;
    public static FeatureMode dripleafMode;
    public static FeatureMode rootedDirtMode;
    public static FeatureMode hangingRootsMode;
    public static FeatureMode sporeBlossomMode;
    public static boolean sporeBlossomParticlesEnabled;
    public static int sporeBlossomParticleFrequency;
    public static int sporeBlossomParticleDensity;
    public static FeatureMode glowLichenMode;
    public static String[] autoCompatibilityToggles;
    public static FeatureMode kelpMode;
    public static FeatureMode seagrassMode;
    public static FeatureMode seaPickleMode;
    public static FeatureMode coralMode;
    public static FeatureMode blueIceMode;
    public static FeatureMode strippedWoodMode;
    public static FeatureMode pumpkinMode;
    public static FeatureMode prismarineDecorMode;
    public static FeatureMode conduitMode;
    public static FeatureMode bubbleColumnMode;
    public static FeatureMode fishMode;
    public static FeatureMode dolphinMode;
    public static FeatureMode drownedMode;
    public static FeatureMode tridentMode;
    public static FeatureMode crossbowMode;
    public static FeatureMode turtleMode;
    public static FeatureMode axolotlMode;
    public static FeatureMode catMode;
    public static FeatureMode foxMode;
    public static FeatureMode pandaMode;
    public static FeatureMode pillagerMode;
    public static FeatureMode ravagerMode;
    public static FeatureMode wanderingTraderMode;
    public static int wanderingTraderCheckInterval;
    public static int wanderingTraderSpawnInterval;
    public static int wanderingTraderInitialChance;
    public static int wanderingTraderChanceStep;
    public static int wanderingTraderMaximumChance;
    public static int wanderingTraderPositionChance;
    public static int wanderingTraderSpawnRadius;
    public static int wanderingTraderMeetingPointRange;
    public static int wanderingTraderSpawnAttempts;
    public static int wanderingTraderDespawnDelay;
    public static int wanderingTraderLlamaCount;
    public static int wanderingTraderLlamaRadius;
    public static FeatureMode goatMode;
    public static FeatureMode phantomMode;
    public static FeatureMode allayMode;
    public static FeatureMode othersideMode;
    public static FeatureMode amethystMode;
    public static FeatureMode netheriteMode;
    public static FeatureMode hoglinMode;
    public static FeatureMode zoglinMode;
    public static FeatureMode striderMode;
    public static FeatureMode piglinMode;
    public static FeatureMode piglinBruteMode;
    public static FeatureMode zombifiedPiglinMode;
    public static FeatureMode basaltMode;
    public static FeatureMode netherGoldOreMode;
    public static FeatureMode modernNetherGenerationMode;
    public static FeatureMode soulSpeedMode;
    public static FeatureMode blackstoneMode;
    public static FeatureMode quartzBricksMode;
    public static FeatureMode cryingObsidianMode;
    public static FeatureMode netherBricksMode;
    public static FeatureMode pigstepMode;
    public static FeatureMode targetMode;
    public static FeatureMode lodestoneMode;
    public static FeatureMode respawnAnchorMode;
    public static FeatureMode bastionRemnantMode;
    public static FeatureMode ruinedPortalMode;
    public static FeatureMode deepslateMode;
    public static String[] deepslateCompatToggles;
    public static String[] deepslateCompatGenerationToggles;
    public static FeatureMode rawOreMode;
    public static String[] rawOreMaterialToggles;
    public static FeatureMode copperMode;
    public static FeatureMode dripstoneMode;
    public static FeatureMode ironChainMode;
    public static FeatureMode lanternMode;
    public static FeatureMode barrelMode;
    public static FeatureMode campfireMode;
    public static FeatureMode soulFireMode;
    public static FeatureMode soulCampfireMode;
    public static FeatureMode smokerMode;
    public static FeatureMode blastFurnaceMode;
    public static FeatureMode composterMode;
    public static FeatureMode stonecutterMode;
    public static FeatureMode grindstoneMode;
    public static FeatureMode cartographyTableMode;
    public static FeatureMode loomMode;
    public static FeatureMode lecternMode;
    public static FeatureMode fletchingTableMode;
    public static FeatureMode smithingTableMode;
    public static FeatureMode bellMode;
    public static int bellRaidHighlightRange;
    public static FeatureMode flowersMode;
    public static FeatureMode suspiciousStewMode;
    public static FeatureMode stoneDecorMode;
    public static FeatureMode leatherHorseArmorMode;
    public static FeatureMode bambooMode;
    public static FeatureMode scaffoldingMode;
    public static FeatureMode candleMode;
    public static FeatureMode powderSnowMode;
    public static FeatureMode crimsonMode;
    public static FeatureMode warpedMode;
    public static FeatureMode crimsonWoodMode;
    public static FeatureMode warpedWoodMode;
    public static FeatureMode glowItemFrameMode;
    public static FeatureMode signTextMode;
    public static FeatureMode lightBlockMode;
    public static FeatureMode waterloggingMode;
    public static FluidloggingScope fluidloggingScope;
    public static String[] fluidloggingFluidList;
    public static String[] waterloggingAdditionalBlocks;
    private static File configurationFile;
    public static FeatureMode aquaAcrobaticsMode;
    public static String[] conduitFrameBlocks;
    public static FeatureMode commandCompletionMode;
    public static FeatureMode gameModeSwitcherMode;
    public static int scheduledFunctionPermissionLevel;
    public static boolean hostileMobsRequireZeroBlockLight;
    public static CloudHeightMode cloudHeightMode;
    public static boolean smoothBiomeSkyColors;
    public static CreativeInventoryMode creativeInventoryMode;
    public static WaterVisualMode waterVisualMode;
    public static boolean modernWorldLoadingScreen;
    public static boolean modernMenuVisuals;
    public static boolean modernCreateWorldScreen;
    public static boolean cookingRecipeBook;
    public static boolean modernVillagerSystem;
    public static boolean mainMenuBackgroundBlur;
    public static String menuPanorama;
    public static boolean modernBabyModels;
    public static boolean modernBedSpawn;
    public static boolean cavesAndCliffsBackgroundMusic;
    public static boolean shovelCreatesDirtPath;
    public static boolean shearsStopPlantGrowth;
    public static boolean berryHarvestToInventory;
    public static boolean oresDropRawMaterials;
    public static int rawOreDropAmount;
    public static boolean denseRawOreDrop;
    public static int osvDenseRawOreMultiplier;
    public static int furnaceOutputAmount;
    public static boolean rawBlockSmelt;
    public static int maceratorRawOutputAmount;
    public static int ic2BlastFurnaceSteelOutputAmount;
    public static int ic2BlastFurnaceSlagOutputAmount;
    public static int enrichmentOutputAmount;
    public static int purificationOutputAmount;
    public static int chemicalInjectionChamberOutputAmount;
    public static int chemicalDissolutionChamberMultiple;
    public static int pulverizerOutputAmount;
    public static int pulverizerSecondaryOutputAmount;
    public static float magmaCrucibleOutputMultiple;
    public static float fluidMultiple;
    public static int inductionSmelterSandOutputAmount;
    public static int inductionSmelterRichSlagOutputAmount;
    public static int inductionSmelterCinnabarOutputAmount;
    public static int metallurgyCrusherOutputAmount;
    public static int galacticraftCompressedOutputAmount;
    public static int galacticraftPlateOutputAmount;
    public static int galaxySpaceModernStorageModuleOutputAmount;
    public static int rollingMachinePlateOutputAmount;
    public static int smallPlatePressOutputAmount;
    public static int latheRodOutputAmount;
    public static int arcFurnaceTitaniumIridiumOutputAmount;
    public static int arcFurnaceTitaniumAluminideOutputAmount;
    public static int techgunsYellowcakeOutputAmount;
    public static int techgunsTitaniumOreOutputAmount;
    public static int techgunsRawIronOutputAmount;
    public static int techgunsChemicalLabAcidAmount;
    public static int techgunsReactionChamberAcidAmount;
    public static int cropariaRefinedOutputAmount;
    public static int mysticalAgricultureRefinedOutputAmount;
    public static boolean modernCauldronFeatures;
    public static boolean enchantingTableEmitsLight;
    public static boolean pistonBreakParticles;
    public static boolean infestedBlocksHalfBreakTime;
    public static boolean shulkerDuplication;
    public static boolean experienceOrbMerging;
    public static boolean illagersIgnoreBabyVillagers;
    public static boolean villagerWorkstationLossParticles;
    public static boolean legacyDyeCompatibility;
    public static boolean crossbowLoadOnRelease;
    public static boolean logAutoCompatibilityDecisions;
    public static String[] beeAdditionalPollinationTargets;
    public static String[] powderSnowMobTransformations;
    public static String[] powderSnowMobImmunities;
    public static String[] powderSnowAdditionalDamage;
    public static String[] powderSnowWalkableBoots;
    public static String[] powderSnowWalkableMobs;
    public static String[] powderSnowFreezingArmor;
    public static String[] turtleEggDestroyingMobs;
    public static String[] turtleBabyPredatorMobs;
    public static String[] waterSinkingMobs;
    public static String[] waterSinkingItems;
    public static String[] waterDrowningImmuneMobs;
    public static String[] drownedTransformationMobs;
    public static String[] impalingDamageMobs;
    public static String[] suspiciousStewIngredients;
    private static volatile Map<ResourceLocation, ResourceLocation> drownedTransformationTargets;
    public static float goatScreamingChance;
    public static float goatSingleHornChance;
    public static int goatLongJumpCooldownMinTicks;
    public static int goatLongJumpCooldownMaxTicks;
    public static int goatLongJumpHorizontalRange;
    public static int goatLongJumpVerticalRange;
    public static int goatLongJumpPrepareTicks;
    public static float goatLongJumpVelocityMultiplier;
    public static int goatRamCooldownMinTicks;
    public static int goatRamCooldownMaxTicks;
    public static int screamingGoatRamCooldownMinTicks;
    public static int screamingGoatRamCooldownMaxTicks;
    public static int goatRamPrepareTicks;
    public static int goatRamMinDistance;
    public static int goatRamMaxDistance;
    public static float goatRamSpeedMultiplier;
    public static float goatAdultRamKnockback;
    public static float goatBabyRamKnockback;
    public static float dripstoneGrowthChance;
    public static float dripstoneWaterTransferChance;
    public static float dripstoneLavaTransferChance;
    public static float cauldronRainFillChance;
    public static float cauldronSnowFillChance;
    public static int sweetBerryCommonRarity;
    public static int sweetBerryRareRarity;
    public static int sweetBerryPatchAttempts;
    public static int sweetBerryHorizontalOffset;
    public static int sweetBerryVerticalOffset;
    public static int sweetBerryGrowthRoll;
    public static int amethystGrowthRoll;
    public static int amethystGeodeRarity;
    public static int amethystGeodeMinY;
    public static int amethystGeodeMaxY;
    public static int amethystGeodeLegacyMinY;
    public static int amethystGeodeLegacyMaxY;
    public static int amethystGeodeOuterWallMin;
    public static int amethystGeodeOuterWallMax;
    public static int amethystGeodeDistributionMin;
    public static int amethystGeodeDistributionMax;
    public static int amethystGeodePointOffsetMin;
    public static int amethystGeodePointOffsetMax;
    public static float amethystGeodeCrackChance;
    public static float amethystGeodeBuddingChance;
    public static float amethystGeodeBudPlacementChance;
    public static int deepslateTransitionMinY;
    public static int deepCavesDimensionId;
    public static int deepslateTransitionMaxY;
    public static int modernOreVeinSizePercent;
    public static int modernFossilRarity;
    public static boolean modernVillageGeneration;
    public static int modernVillageSpacing;
    public static String[] cavesAndCliffsAdditionalBiomeCandidates;
    public static int modernCoalUpperCount;
    public static int modernCoalLowerCount;
    public static int modernIronUpperCount;
    public static int modernIronMiddleCount;
    public static int modernIronSmallCount;
    public static int modernGoldCount;
    public static int modernGoldLowerMaxCount;
    public static int modernGoldExtraCount;
    public static int modernRedstoneCount;
    public static int modernRedstoneLowerCount;
    public static int modernDiamondCount;
    public static int modernDiamondBuriedCount;
    public static int modernDiamondLargeRarity;
    public static int modernLapisCount;
    public static int modernLapisBuriedCount;
    public static int modernCopperCount;
    public static int modernCopperLargeCount;
    public static int modernEmeraldCount;
    public static int modernTuffCount;
    public static int modernInfestedCount;
    public static int modernGraniteLowerCount;
    public static int modernGraniteUpperRarity;
    public static int modernDioriteLowerCount;
    public static int modernDioriteUpperRarity;
    public static int modernAndesiteLowerCount;
    public static int modernAndesiteUpperRarity;
    public static int modernDirtCount;
    public static int modernGravelCount;
    public static int glowSquidSpawnWeight;
    public static int glowSquidMinGroupSize;
    public static int glowSquidMaxGroupSize;
    public static int glowSquidDepthBelowSeaLevel;
    public static int phantomSpawnMinIntervalSeconds;
    public static int phantomSpawnMaxIntervalSeconds;
    public static int phantomInsomniaThresholdTicks;
    public static int kelpColdNoiseRatio;
    public static int kelpWarmNoiseRatio;
    public static int kelpNoiseScale;
    public static int kelpWorldgenMaxBodyHeight;
    public static float kelpGrowthChance;
    public static int seagrassWarmAttempts;
    public static int seagrassNormalAttempts;
    public static int seagrassColdAttempts;
    public static int seagrassRiverAttempts;
    public static int seagrassSwampAttempts;
    public static int seagrassDeepWarmAttempts;
    public static int seagrassDeepAttempts;
    public static int seagrassDeepColdAttempts;
    public static int seagrassWarmTallPercent;
    public static int seagrassNormalTallPercent;
    public static int seagrassColdTallPercent;
    public static int seagrassRiverTallPercent;
    public static int seagrassSwampTallPercent;
    public static int seagrassDeepWarmTallPercent;
    public static int seagrassDeepTallPercent;
    public static int seagrassDeepColdTallPercent;
    public static int seaPickleRarity;
    public static int seaPickleWorldgenAttempts;
    public static int seaPickleWorldgenOffsetRadius;
    public static int seaPickleSpreadChanceRoll;
    public static int coralReefNoiseRatio;
    public static int coralReefNoiseScale;
    public static int turtleSpawnWeight;
    public static int turtleMinGroupSize;
    public static int turtleMaxGroupSize;
    public static int dolphinSpawnWeight;
    public static int dolphinMinGroupSize;
    public static int dolphinMaxGroupSize;
    public static int drownedOceanSpawnWeight;
    public static int drownedRiverSpawnWeight;
    public static int drownedFrozenRiverSpawnWeight;
    public static int drownedDripstoneCaveSpawnWeight;
    public static float turtleEggHatchChance;
    public static int axolotlSpawnCheckIntervalTicks;
    public static int axolotlSpawnAttemptsPerPlayer;
    public static int axolotlMinGroupSize;
    public static int axolotlMaxGroupSize;
    public static int axolotlMobCap;
    public static int goatSpawnWeight;
    public static int goatMinGroupSize;
    public static int goatMaxGroupSize;
    public static float beeNestPlainsChance;
    public static float beeNestFlowerForestChance;
    public static float beeNestForestChance;
    public static String[] beeNestAllowedLeaves;
    public static boolean legacyCherryGroveGeneration;
    public static boolean legacyMangroveSwampGeneration;
    public static boolean legacyTrailRuinsGeneration;
    public static int beeNestMinBees;
    public static int beeNestMaxBees;
    public static int lushCaveMinY;
    public static int lushCaveMaxY;
    public static int lushCaveRegionRarity;
    public static int lushCaveCavernsPerRegion;
    public static int lushCaveMinRadius;
    public static int lushCaveMaxRadius;
    public static int lushCaveMinVerticalRadius;
    public static int lushCaveMaxVerticalRadius;
    public static int lushCaveMinRegionRadius;
    public static int lushCaveMaxRegionRadius;
    public static int lushCaveMinBranches;
    public static int lushCaveMaxBranches;
    public static int lushCaveMinBranchLength;
    public static int lushCaveMaxBranchLength;
    public static int lushCaveMinTunnelRadius;
    public static int lushCaveMaxTunnelRadius;
    public static int lushCaveWaterPoolChance;
    public static int lushCaveMossFloorAttempts;
    public static int lushCaveMossCeilingAttempts;
    public static float lushCaveTallGrassNoiseThreshold;
    public static int lushCaveTallGrassAboveNoiseCount;
    public static int lushCaveTallGrassRarity;
    public static int lushCaveTallGrassPatchAttempts;
    public static int lushCaveTallGrassHorizontalOffset;
    public static int lushCaveTallGrassVerticalOffset;
    public static int lushCaveMossPatchMinRadius;
    public static int lushCaveMossPatchMaxRadius;
    public static int lushCaveMossPatchVerticalRange;
    public static int lushCaveMossCeilingMinDepth;
    public static int lushCaveMossCeilingMaxDepth;
    public static float lushCaveMossEdgeColumnChance;
    public static float lushCaveMossFloorVegetationChance;
    public static float lushCaveMossCeilingVineChance;
    public static int lushCaveClayAttempts;
    public static int lushCaveVineAttempts;
    public static int lushCaveSporeBlossomAttempts;
    public static int lushCaveGlowLichenMinAttempts;
    public static int lushCaveGlowLichenMaxAttempts;
    public static int lushCaveGlowLichenSearchRange;
    public static float lushCaveGlowLichenSpreadChance;
    public static int lushCaveClassicVineAttempts;
    public static int lushCaveAzaleaTreeMin;
    public static int lushCaveAzaleaTreeMax;
    public static int lushCaveRootColumnMaxHeight;
    public static int lushCaveRootPlacementAttempts;
    public static int lushCaveRootRadius;
    public static int lushCaveHangingRootPlacementAttempts;
    public static int lushCaveHangingRootRadius;
    public static int lushCaveHangingRootsVerticalSpan;
    public static int lushCaveRequiredVerticalSpaceForTree;
    public static int lushCaveAllowedVerticalWaterForTree;
    public static int lushCaveClayPatchMinRadius;
    public static int lushCaveClayPatchMaxRadius;
    public static int lushCaveClayPatchDepth;
    public static int lushCaveDryClayVerticalRange;
    public static int lushCaveWaterClayVerticalRange;
    public static float lushCaveClayExtraBottomChance;
    public static float lushCaveClayEdgeColumnChance;
    public static int lushCaveDryDripleafChance;
    public static int lushCaveWaterDripleafChance;
    public static int glowLichenSurfaceOffset;
    public static int dripstoneLargeMinAttempts;
    public static int dripstoneLargeMaxAttempts;
    public static int dripstoneClusterMinAttempts;
    public static int dripstoneClusterMaxAttempts;
    public static int dripstonePointedMinAttempts;
    public static int dripstonePointedMaxAttempts;
    public static int netherForestBiomeNoiseScale;
    public static float netherForestBiomeThreshold;
    public static int crimsonForestVegetationAttempts;
    public static int crimsonFungiAttempts;
    public static int warpedForestVegetationAttempts;
    public static int warpedFungiAttempts;
    public static int netherSproutsAttempts;
    public static int netherHugeFungusChanceRoll;
    public static int netherVegetationSpreadWidth;
    public static int netherVegetationSpreadHeight;
    public static int weepingVinesAttempts;
    public static int weepingVinesWartPatchAttempts;
    public static int weepingVinesColumnAttempts;
    public static int twistingVinesAttempts;
    public static int twistingVinesSpreadWidth;
    public static int twistingVinesSpreadHeight;
    public static int twistingVinesMaxHeight;
    private static Map<String, Boolean> rawOreMaterialStates;
    private static Map<String, Boolean> autoCompatibilityStates;
    private static final Map<World, NBTTagCompound> remoteFluidPolicies;

    private FFDConfig() {
    }

    public static void load(File file) {
        configurationFile = file;
        Configuration config = new Configuration(file);
        int loadedConfigVersion = config.hasKey(CATEGORY_INTERNAL, "configVersion") ? config.get(CATEGORY_INTERNAL, "configVersion", 24).getInt() : 0;
        Property configVersion = config.get(CATEGORY_INTERNAL, "configVersion", 24, "\u5185\u90e8\u914d\u7f6e\u8fc1\u79fb\u7248\u672c\uff0c\u8bf7\u52ff\u624b\u52a8\u4fee\u6539\u3002").setShowInGui(false);
        sweetBerryMode = FFDConfig.readMode(config, "sweetBerryMode", "\u751c\u6d46\u679c\u4e1b\u5185\u5bb9\u5f00\u5173");
        honeyMode = FFDConfig.readMode(config, "honeyMode", "\u871c\u8702\u4e0e\u8702\u871c\u5185\u5bb9\u5f00\u5173");
        glowSquidMode = FFDConfig.readMode(config, "glowSquidMode", "\u8367\u5149\u9c7f\u9c7c\u5185\u5bb9\u5f00\u5173");
        glowBerryMode = FFDConfig.readMode(config, "glowBerryMode", "\u53d1\u5149\u6d46\u679c\u5185\u5bb9\u5f00\u5173");
        mossMode = FFDConfig.readMode(config, "mossMode", "\u82d4\u85d3\u5185\u5bb9\u5f00\u5173");
        lushCaveMode = FFDConfig.readMode(config, "lushCaveMode", "\u7e41\u8302\u6d1e\u7a74\u751f\u6210\u5f00\u5173");
        azaleaMode = FFDConfig.readMode(config, "azaleaMode", "\u675c\u9e43\u4e0e\u675c\u9e43\u6811\u5185\u5bb9\u5f00\u5173");
        dripleafMode = FFDConfig.readMode(config, "dripleafMode", "\u5782\u6ef4\u53f6\u5185\u5bb9\u5f00\u5173");
        rootedDirtMode = FFDConfig.readMode(config, "rootedDirtMode", "\u7f20\u6839\u6ce5\u571f\u5185\u5bb9\u5f00\u5173");
        hangingRootsMode = FFDConfig.readMode(config, "hangingRootsMode", "\u5782\u6839\u5185\u5bb9\u5f00\u5173");
        sporeBlossomMode = FFDConfig.readMode(config, "sporeBlossomMode", "\u5b62\u5b50\u82b1\u5185\u5bb9\u5f00\u5173");
        sporeBlossomParticlesEnabled = config.getBoolean("sporeBlossomParticlesEnabled", CATEGORY_PARTICLES, false, "\u662f\u5426\u8ba9\u5b62\u5b50\u82b1\u4ea7\u751f\u4e0b\u843d\u5b62\u5b50\u7c92\u5b50\u3002\u9ed8\u8ba4\u5173\u95ed\u3002");
        sporeBlossomParticleFrequency = config.getInt("sporeBlossomParticleFrequency", CATEGORY_PARTICLES, 1, 1, 10000, "\u5b62\u5b50\u82b1\u4e0b\u843d\u5b62\u5b50\u7c92\u5b50\u7684\u751f\u6210\u9891\u7387\u5206\u6bcd\u30021 \u4e3a\u6bcf\u6b21\u663e\u793a\u968f\u673a\u523b\u751f\u6210\uff0c\u6570\u503c\u8d8a\u5927\u8d8a\u7a00\u758f\u3002");
        sporeBlossomParticleDensity = config.getInt("sporeBlossomParticleDensity", CATEGORY_PARTICLES, 15, 0, 256, "\u6bcf\u6b21\u751f\u6210\u7684\u4e0b\u843d\u5b62\u5b50\u7c92\u5b50\u6570\u91cf\u3002\u9ed8\u8ba4 15\uff0c\u4fdd\u6301\u539f\u5148 1 \u4e2a\u4e3b\u5b62\u5b50\u4e0e 14 \u4e2a\u73af\u5883\u5b62\u5b50\u3002");
        glowLichenMode = FFDConfig.readMode(config, "glowLichenMode", "\u53d1\u5149\u5730\u8863\u5185\u5bb9\u5f00\u5173");
        kelpMode = FFDConfig.readMode(config, "kelpMode", "\u6d77\u5e26\u5185\u5bb9\u5f00\u5173");
        seagrassMode = FFDConfig.readMode(config, "seagrassMode", "\u6d77\u8349\u5185\u5bb9\u5f00\u5173");
        seaPickleMode = FFDConfig.readMode(config, "seaPickleMode", "\u6d77\u6ce1\u83dc\u5185\u5bb9\u5f00\u5173");
        coralMode = FFDConfig.readMode(config, "coralMode", "\u73ca\u745a\u3001\u73ca\u745a\u5757\u4e0e\u73ca\u745a\u6247\u5185\u5bb9\u5f00\u5173");
        blueIceMode = FFDConfig.readMode(config, "blueIceMode", "\u84dd\u51b0\u5185\u5bb9\u5f00\u5173");
        strippedWoodMode = FFDConfig.readMode(config, "strippedWoodMode", "\u539f\u7248\u516d\u9762\u6811\u76ae\u6728\u3001\u53bb\u76ae\u539f\u6728\u3001\u53bb\u76ae\u6728\u53ca\u4e3b\u4e16\u754c\u6728\u6750\u88c5\u9970\u5185\u5bb9\u5f00\u5173");
        pumpkinMode = FFDConfig.readMode(config, "pumpkinMode", "\u65e0\u8138\u5357\u74dc\u5185\u5bb9\u5f00\u5173");
        prismarineDecorMode = FFDConfig.readMode(config, "prismarineDecorMode", "\u6d77\u6676\u77f3\u697c\u68af\u4e0e\u53f0\u9636\u5185\u5bb9\u5f00\u5173");
        conduitMode = FFDConfig.readMode(config, "conduitMode", "\u6f6e\u6d8c\u6838\u5fc3\u3001\u9e66\u9e49\u87ba\u58f3\u4e0e\u6d77\u6d0b\u4e4b\u5fc3\u5185\u5bb9\u5f00\u5173");
        bubbleColumnMode = FFDConfig.readMode(config, "bubbleColumnMode", "\u6c14\u6ce1\u67f1\u5185\u5bb9\u5f00\u5173");
        fishMode = FFDConfig.readMode(config, "fishMode", "\u9cd5\u9c7c\u3001\u9c91\u9c7c\u3001\u6cb3\u8c5a\u3001\u70ed\u5e26\u9c7c\u53ca\u5176\u9c7c\u6876\u5185\u5bb9\u5f00\u5173");
        dolphinMode = FFDConfig.readMode(config, "dolphinMode", "\u6d77\u8c5a\u4e0e\u6d77\u8c5a\u7684\u6069\u60e0\u5185\u5bb9\u5f00\u5173");
        drownedMode = FFDConfig.readMode(config, "drownedMode", "\u6eba\u5c38\u3001\u81ea\u7136\u751f\u6210\u4e0e\u50f5\u5c38\u8f6c\u5316\u5185\u5bb9\u5f00\u5173");
        tridentMode = FFDConfig.readMode(config, "tridentMode", "\u4e09\u53c9\u621f\u4e0e\u5bf9\u5e94\u6295\u5c04\u7269\u5185\u5bb9\u5f00\u5173");
        crossbowMode = FFDConfig.readMode(config, "crossbowMode", "\u5f29\u4e0e\u5bf9\u5e94\u9644\u9b54\u5185\u5bb9\u5f00\u5173");
        turtleMode = FFDConfig.readMode(config, "turtleMode", "\u6d77\u9f9f\u5185\u5bb9\u5f00\u5173");
        axolotlMode = FFDConfig.readMode(config, "axolotlMode", "\u7f8e\u897f\u8788\u4e0e\u7f8e\u897f\u8788\u6876\u5185\u5bb9\u5f00\u5173");
        catMode = FFDConfig.readMode(config, "catMode", "\u732b\u5185\u5bb9\u5f00\u5173");
        foxMode = FFDConfig.readMode(config, "foxMode", "\u72d0\u72f8\u5185\u5bb9\u5f00\u5173");
        pandaMode = FFDConfig.readMode(config, "pandaMode", "\u718a\u732b\u5185\u5bb9\u5f00\u5173");
        pillagerMode = FFDConfig.readMode(config, "pillagerMode", "\u63a0\u593a\u8005\u5185\u5bb9\u5f00\u5173");
        ravagerMode = FFDConfig.readMode(config, "ravagerMode", "\u52ab\u63a0\u517d\u5185\u5bb9\u5f00\u5173");
        wanderingTraderMode = FFDConfig.readMode(config, "wanderingTraderMode", "\u6d41\u6d6a\u5546\u4eba\u4e0e\u884c\u5546\u7f8a\u9a7c\u5185\u5bb9\u5f00\u5173");
        wanderingTraderCheckInterval = config.getInt("wanderingTraderCheckInterval", CATEGORY_GAMEPLAY, 1200, 20, 24000, "\u6d41\u6d6a\u5546\u4eba\u751f\u6210\u68c0\u67e5\u95f4\u9694\uff0c\u5355\u4f4d\u4e3a tick\u3002\u9ed8\u8ba4 1200\u3002");
        wanderingTraderSpawnInterval = config.getInt("wanderingTraderSpawnInterval", CATEGORY_GAMEPLAY, 24000, 1200, 240000, "\u6d41\u6d6a\u5546\u4eba\u751f\u6210\u5c1d\u8bd5\u95f4\u9694\uff0c\u5355\u4f4d\u4e3a tick\u3002\u9ed8\u8ba4 24000\u3002");
        wanderingTraderInitialChance = config.getInt("wanderingTraderInitialChance", CATEGORY_GAMEPLAY, 25, 0, 100, "\u6d41\u6d6a\u5546\u4eba\u751f\u6210\u6982\u7387\u7684\u521d\u59cb\u503c\uff0c\u5355\u4f4d\u4e3a\u767e\u5206\u6bd4\u3002\u9ed8\u8ba4 25\u3002");
        wanderingTraderChanceStep = config.getInt("wanderingTraderChanceStep", CATEGORY_GAMEPLAY, 25, 0, 100, "\u6bcf\u6b21\u751f\u6210\u5c1d\u8bd5\u672a\u6210\u529f\u65f6\u751f\u6210\u6982\u7387\u589e\u52a0\u7684\u767e\u5206\u6bd4\u3002\u9ed8\u8ba4 25\u3002");
        wanderingTraderMaximumChance = config.getInt("wanderingTraderMaximumChance", CATEGORY_GAMEPLAY, 75, 0, 100, "\u6d41\u6d6a\u5546\u4eba\u751f\u6210\u6982\u7387\u7684\u4e0a\u9650\uff0c\u5355\u4f4d\u4e3a\u767e\u5206\u6bd4\u3002\u9ed8\u8ba4 75\u3002");
        if (wanderingTraderMaximumChance < wanderingTraderInitialChance) {
            wanderingTraderMaximumChance = wanderingTraderInitialChance;
            config.get(CATEGORY_GAMEPLAY, "wanderingTraderMaximumChance", 75).set(wanderingTraderMaximumChance);
        }
        wanderingTraderPositionChance = config.getInt("wanderingTraderPositionChance", CATEGORY_GAMEPLAY, 10, 0, 100, "\u901a\u8fc7\u4e00\u6b21\u4f4d\u7f6e\u68c0\u67e5\u7684\u6982\u7387\uff0c\u5355\u4f4d\u4e3a\u767e\u5206\u6bd4\u3002\u9ed8\u8ba4 10\u3002");
        wanderingTraderSpawnRadius = config.getInt("wanderingTraderSpawnRadius", CATEGORY_GAMEPLAY, 48, 1, 128, "\u6d41\u6d6a\u5546\u4eba\u76f8\u5bf9\u53c2\u8003\u70b9\u7684\u751f\u6210\u534a\u5f84\uff0c\u5355\u4f4d\u4e3a\u65b9\u5757\u3002\u9ed8\u8ba4 48\u3002");
        wanderingTraderMeetingPointRange = config.getInt("wanderingTraderMeetingPointRange", CATEGORY_GAMEPLAY, 48, 1, 128, "\u6d41\u6d6a\u5546\u4eba\u641c\u7d22\u949f\u4f5c\u4e3a\u53c2\u8003\u70b9\u7684\u8303\u56f4\uff0c\u5355\u4f4d\u4e3a\u65b9\u5757\u3002\u9ed8\u8ba4 48\u3002");
        wanderingTraderSpawnAttempts = config.getInt("wanderingTraderSpawnAttempts", CATEGORY_GAMEPLAY, 10, 1, 100, "\u6d41\u6d6a\u5546\u4eba\u6bcf\u6b21\u751f\u6210\u5c1d\u8bd5\u68c0\u67e5\u7684\u4f4d\u7f6e\u6570\u91cf\u3002\u9ed8\u8ba4 10\u3002");
        wanderingTraderDespawnDelay = config.getInt("wanderingTraderDespawnDelay", CATEGORY_GAMEPLAY, 48000, 1, 2400000, "\u6d41\u6d6a\u5546\u4eba\u751f\u6210\u540e\u7684\u6d88\u5931\u65f6\u95f4\uff0c\u5355\u4f4d\u4e3a tick\u3002\u9ed8\u8ba4 48000\u3002");
        wanderingTraderLlamaCount = config.getInt("wanderingTraderLlamaCount", CATEGORY_GAMEPLAY, 2, 0, 4, "\u6bcf\u540d\u6d41\u6d6a\u5546\u4eba\u751f\u6210\u7684\u884c\u5546\u7f8a\u9a7c\u6570\u91cf\u3002\u9ed8\u8ba4 2\u3002");
        wanderingTraderLlamaRadius = config.getInt("wanderingTraderLlamaRadius", CATEGORY_GAMEPLAY, 4, 1, 16, "\u884c\u5546\u7f8a\u9a7c\u56f4\u7ed5\u6d41\u6d6a\u5546\u4eba\u7684\u751f\u6210\u534a\u5f84\uff0c\u5355\u4f4d\u4e3a\u65b9\u5757\u3002\u9ed8\u8ba4 4\u3002");
        goatMode = FFDConfig.readMode(config, "goatMode", "\u5c71\u7f8a\u4e0e\u5c71\u7f8a\u89d2\u5185\u5bb9\u5f00\u5173");
        phantomMode = FFDConfig.readMode(config, "phantomMode", "\u5e7b\u7ffc\u4e0e\u5e7b\u7ffc\u819c\u5185\u5bb9\u5f00\u5173");
        allayMode = FFDConfig.readMode(config, "allayMode", "\u60a6\u7075\u5185\u5bb9\u5f00\u5173");
        othersideMode = FFDConfig.readMode(config, "othersideMode", "\u300aotherside\u300b\u97f3\u4e50\u5531\u7247\u5185\u5bb9\u5f00\u5173");
        amethystMode = FFDConfig.readMode(config, "amethystMode", "\u7d2b\u6c34\u6676\u4e0e\u7d2b\u6c34\u6676\u6676\u6d1e\u5185\u5bb9\u5f00\u5173");
        netheriteMode = FFDConfig.readMode(config, "netheriteMode", "\u8fdc\u53e4\u6b8b\u9ab8\u4e0e\u4e0b\u754c\u5408\u91d1\u5185\u5bb9\u5f00\u5173");
        hoglinMode = FFDConfig.readMode(config, "hoglinMode", "\u75a3\u732a\u517d\u5185\u5bb9\u5f00\u5173");
        zoglinMode = FFDConfig.readMode(config, "zoglinMode", "\u50f5\u5c38\u75a3\u732a\u517d\u5185\u5bb9\u5f00\u5173");
        striderMode = FFDConfig.readMode(config, "striderMode", "\u70bd\u8db3\u517d\u53ca\u8be1\u5f02\u83cc\u9493\u7aff\u5185\u5bb9\u5f00\u5173");
        piglinMode = FFDConfig.readMode(config, "piglinMode", "\u732a\u7075\u5185\u5bb9\u5f00\u5173");
        piglinBruteMode = FFDConfig.readMode(config, "piglinBruteMode", "\u732a\u7075\u86ee\u5175\u5185\u5bb9\u5f00\u5173");
        zombifiedPiglinMode = FFDConfig.readMode(config, "zombifiedPiglinMode", "\u50f5\u5c38\u732a\u7075\u6a21\u578b\u4e0e\u58f0\u97f3\u5f00\u5173");
        basaltMode = FFDConfig.readMode(config, "basaltMode", "\u7384\u6b66\u5ca9\u4e0e\u78e8\u5236\u7384\u6b66\u5ca9\u5185\u5bb9\u5f00\u5173");
        netherGoldOreMode = FFDConfig.readMode(config, "netherGoldOreMode", "\u4e0b\u754c\u91d1\u77ff\u77f3\u5185\u5bb9\u5f00\u5173");
        soulSpeedMode = FFDConfig.readMode(config, "soulSpeedMode", "\u7075\u9b42\u75be\u884c\u9644\u9b54\u5f00\u5173");
        blackstoneMode = FFDConfig.readMode(config, "blackstoneMode", "\u9ed1\u77f3\u3001\u9ed1\u77f3\u5efa\u7b51\u65b9\u5757\u4e0e\u4e0b\u754c\u9ed1\u77f3\u77ff\u56e2\u5185\u5bb9\u5f00\u5173");
        quartzBricksMode = FFDConfig.readMode(config, "quartzBricksMode", "\u77f3\u82f1\u7816\u5185\u5bb9\u5f00\u5173");
        cryingObsidianMode = FFDConfig.readMode(config, "cryingObsidianMode", "\u54ed\u6ce3\u7684\u9ed1\u66dc\u77f3\u5185\u5bb9\u5f00\u5173");
        netherBricksMode = FFDConfig.readMode(config, "netherBricksMode", "\u933e\u5236\u4e0b\u754c\u7816\u4e0e\u88c2\u7eb9\u4e0b\u754c\u7816\u5185\u5bb9\u5f00\u5173");
        pigstepMode = FFDConfig.readMode(config, "pigstepMode", "\u5531\u7247 Pigstep \u5185\u5bb9\u5f00\u5173");
        targetMode = FFDConfig.readMode(config, "targetMode", "\u6807\u9776\u5185\u5bb9\u5f00\u5173");
        lodestoneMode = FFDConfig.readMode(config, "lodestoneMode", "\u78c1\u77f3\u5185\u5bb9\u5f00\u5173");
        respawnAnchorMode = FFDConfig.readMode(config, "respawnAnchorMode", "\u91cd\u751f\u951a\u5185\u5bb9\u5f00\u5173");
        bastionRemnantMode = FFDConfig.readMode(config, "bastionRemnantMode", "\u5821\u5792\u9057\u8ff9\u751f\u6210\u5f00\u5173");
        ruinedPortalMode = FFDConfig.readMode(config, "ruinedPortalMode", "\u5e9f\u5f03\u4f20\u9001\u95e8\u751f\u6210\u5f00\u5173");
        deepslateMode = FFDConfig.readMode(config, "deepslateMode", "\u6df1\u677f\u5ca9\u3001\u51dd\u7070\u5ca9\u4e0e\u6df1\u5c42\u77ff\u77f3\u5185\u5bb9\u5f00\u5173");
        deepslateCompatToggles = config.getStringList("deepslateCompatToggles", CATEGORY_FEATURES, new String[]{"mekanism:osmium=true", "mekanism:tin=true", "mekanism:lead=true", "mekanism:uranium=true", "thermalfoundation:tin=true", "thermalfoundation:silver=true", "thermalfoundation:lead=true", "thermalfoundation:nickel=true", "immersiveengineering:aluminium=true", "immersiveengineering:lead=true", "immersiveengineering:silver=true", "immersiveengineering:nickel=true", "immersiveengineering:uranium=true", "techreborn:aluminium=true", "techreborn:iridium=true", "techreborn:lead=true", "techreborn:silver=true", "techreborn:tin=true", "simpleores:tin=true", "simpleores:mythril=true", "simpleores:adamantium=true"}, "\u9010\u4e2a\u63a7\u5236\u6765\u6e90\u6a21\u7ec4\u6df1\u5c42\u77ff\u77f3\u517c\u5bb9\u3002\u683c\u5f0f\u4e3a\u6a21\u7ec4ID:\u6750\u8d28=true\u6216false\uff1b\u76f8\u540c\u6750\u8d28\u6700\u7ec8\u5171\u7528\u4e00\u4e2a\u6df1\u5c42\u77ff\u77f3\u5bf9\u8c61\uff1b\u9ed8\u8ba4\u5f00\u542f\u5df2\u786e\u8ba4\u7684\u517c\u5bb9\u5bf9\u8c61\uff0c\u4fee\u6539\u540e\u9700\u91cd\u542f\u6e38\u620f\u3002");
        deepslateCompatGenerationToggles = config.getStringList("deepslateCompatGenerationToggles", CATEGORY_WORLDGEN, new String[]{"mekanism:osmium=4,8,-64,-1,uniform,0.0", "mekanism:tin=4,6,-64,-1,uniform,0.0", "mekanism:lead=8,9,-88,64,trapezoid,0.25,0", "mekanism:uranium#small=4,4,-64,8,trapezoid,0.0,0", "mekanism:uranium#buried=7,9,-88,-8,trapezoid,0.75,16", "thermalfoundation:tin=6,8,-64,-1,uniform,0.0", "thermalfoundation:silver=4,8,-64,-1,uniform,0.0", "thermalfoundation:lead=6,8,-64,-1,uniform,0.0", "thermalfoundation:nickel=4,8,-64,-1,uniform,0.0", "immersiveengineering:aluminium=6,8,-64,-1,uniform,0.0", "immersiveengineering:lead=6,8,-64,-1,uniform,0.0", "immersiveengineering:silver=5,8,-64,-1,uniform,0.0", "immersiveengineering:nickel=4,6,-64,-1,uniform,0.0", "immersiveengineering:uranium=5,6,-64,-1,uniform,0.0", "techreborn:aluminium=4,6,-64,-1,uniform,0.0", "techreborn:iridium=2,3,-64,-1,uniform,0.0", "techreborn:lead=5,6,-64,-1,uniform,0.0", "techreborn:silver=5,6,-64,-1,uniform,0.0", "techreborn:tin=6,8,-64,-1,uniform,0.0", "simpleores:tin#intrusion=0,7,0,72,uniform,0.0", "simpleores:mythril#deposit=8,4,-63,32,trapezoid,0.0", "simpleores:mythril#intrusion=4,4,-64,35,uniform,0.0", "simpleores:adamantium#deposit=4,4,-63,-16,trapezoid,0.0", "simpleores:adamantium#intrusion=4,4,-64,20,uniform,0.0"}, "\u9010\u4e2a\u63a7\u5236\u6765\u6e90\u6a21\u7ec4\u6df1\u5c42\u77ff\u77f3\u751f\u6210\u6b21\u6570\u3001\u77ff\u8109\u5927\u5c0f\u548c\u5206\u5e03\u3002\u683c\u5f0f\u4e3a\u6a21\u7ec4ID:\u6750\u8d28=\u6b21\u6570,\u5927\u5c0f\uff1b\u4e5f\u53ef\u5199\u4e3a\u6b21\u6570,\u5927\u5c0f,\u6700\u4f4e\u9ad8\u5ea6,\u6700\u9ad8\u9ad8\u5ea6,uniform\u6216trapezoid,\u7a7a\u6c14\u66b4\u9732\u8df3\u8fc7\u6982\u7387\uff1b\u68af\u5f62\u5206\u5e03\u8fd8\u53ef\u5728\u672b\u5c3e\u586b\u5199\u5e73\u9876\u5bbd\u5ea6\uff1b\u76f8\u540c\u6750\u8d28\u7684\u6765\u6e90\u89c4\u5219\u4f1a\u751f\u6210\u5230\u540c\u4e00\u4e2a\u6df1\u5c42\u77ff\u77f3\u5bf9\u8c61\uff1b\u4fee\u6539\u540e\u9700\u91cd\u542f\u6e38\u620f\u3002");
        rawOreMode = FFDConfig.readMode(config, "rawOreMode", "\u7c97\u94c1\u3001\u7c97\u91d1\u53ca\u5bf9\u5e94\u7c97\u77ff\u5757\u5185\u5bb9\u5f00\u5173");
        rawOreMaterialToggles = config.getStringList("rawOreMaterialToggles", CATEGORY_FEATURES, FFDConfig.defaultRawOreMaterialToggles(), "\u9010\u79cd\u63a7\u5236\u7c97\u77ff\u53ca\u5176\u7c97\u77ff\u5757\u3001\u6389\u843d\u66ff\u6362\u548c\u8054\u52a8\u914d\u65b9\u3002\u683c\u5f0f\u4e3a\u6750\u8d28\u5185\u90e8\u540d\u79f0=true\u6216false\uff1b\u9ed8\u8ba4\u5168\u90e8\u4e3atrue\u3002\u7f3a\u5c11\u7684\u6750\u8d28\u6309true\u5904\u7406\uff0c\u4fee\u6539\u540e\u9700\u91cd\u542f\u6e38\u620f\u3002");
        rawOreMaterialStates = FFDConfig.parseRawOreMaterialStates(rawOreMaterialToggles);
        copperMode = FFDConfig.readMode(config, "copperMode", "\u94dc\u77ff\u77f3\u3001\u7c97\u94dc\u4e0e\u94dc\u5236\u5185\u5bb9\u5f00\u5173");
        dripstoneMode = FFDConfig.readMode(config, "dripstoneMode", "\u6ef4\u6c34\u77f3\u5757\u4e0e\u6ef4\u6c34\u77f3\u9525\u5185\u5bb9\u5f00\u5173");
        ironChainMode = FFDConfig.readMode(config, "ironChainMode", "\u94c1\u94fe\u5185\u5bb9\u5f00\u5173");
        lanternMode = FFDConfig.readMode(config, "lanternMode", "\u706f\u7b3c\u5185\u5bb9\u5f00\u5173");
        barrelMode = FFDConfig.readMode(config, "barrelMode", "\u6728\u6876\u5185\u5bb9\u5f00\u5173");
        campfireMode = FFDConfig.readMode(config, "campfireMode", "\u8425\u706b\u5185\u5bb9\u5f00\u5173");
        soulFireMode = FFDConfig.readMode(config, "soulFireMode", "\u7075\u9b42\u706b\u3001\u7075\u9b42\u571f\u3001\u7075\u9b42\u706b\u628a\u4e0e\u7075\u9b42\u706f\u7b3c\u5185\u5bb9\u5f00\u5173");
        soulCampfireMode = FFDConfig.readMode(config, "soulCampfireMode", "\u7075\u9b42\u8425\u706b\u5185\u5bb9\u5f00\u5173");
        smokerMode = FFDConfig.readMode(config, "smokerMode", "\u70df\u718f\u7089\u5185\u5bb9\u5f00\u5173");
        blastFurnaceMode = FFDConfig.readMode(config, "blastFurnaceMode", "\u9ad8\u7089\u5185\u5bb9\u5f00\u5173");
        composterMode = FFDConfig.readMode(config, "composterMode", "\u5806\u80a5\u6876\u5185\u5bb9\u5f00\u5173");
        stonecutterMode = FFDConfig.readMode(config, "stonecutterMode", "\u5207\u77f3\u673a\u5185\u5bb9\u5f00\u5173");
        grindstoneMode = FFDConfig.readMode(config, "grindstoneMode", "\u7802\u8f6e\u5185\u5bb9\u5f00\u5173");
        cartographyTableMode = FFDConfig.readMode(config, "cartographyTableMode", "\u5236\u56fe\u53f0\u5185\u5bb9\u5f00\u5173");
        loomMode = FFDConfig.readMode(config, "loomMode", "\u7ec7\u5e03\u673a\u4e0e\u65d7\u5e1c\u56fe\u6848\u5185\u5bb9\u5f00\u5173");
        lecternMode = FFDConfig.readMode(config, "lecternMode", "\u8bb2\u53f0\u5185\u5bb9\u5f00\u5173");
        fletchingTableMode = FFDConfig.readMode(config, "fletchingTableMode", "\u5236\u7bad\u53f0\u5185\u5bb9\u5f00\u5173");
        smithingTableMode = FFDConfig.readMode(config, "smithingTableMode", "\u953b\u9020\u53f0\u57fa\u7840\u5185\u5bb9\u5f00\u5173");
        bellMode = FFDConfig.readMode(config, "bellMode", "\u949f\u5185\u5bb9\u5f00\u5173");
        bellRaidHighlightRange = config.getInt("bellRaidHighlightRange", CATEGORY_GAMEPLAY, 48, 1, 128, "\u6572\u949f\u663e\u793a\u88ad\u51fb\u8005\u7684\u8303\u56f4\uff0c\u5355\u4f4d\u4e3a\u65b9\u5757\u3002\u9ed8\u8ba4 48\u3002\u4fee\u6539\u540e\u9700\u91cd\u542f\u6e38\u620f\u3002");
        flowersMode = FFDConfig.readMode(config, "flowersMode", "\u77e2\u8f66\u83ca\u3001\u94c3\u5170\u3001\u51cb\u7075\u73ab\u7470\u4e0e\u5bf9\u5e94\u76c6\u683d\u5185\u5bb9\u5f00\u5173");
        suspiciousStewMode = FFDConfig.readMode(config, "suspiciousStewMode", "\u8c1c\u4e4b\u7096\u83dc\u5185\u5bb9\u5f00\u5173");
        stoneDecorMode = FFDConfig.readMode(config, "stoneDecorMode", "\u5e73\u6ed1\u77f3\u6750\u53ca\u65b0\u589e\u77f3\u6750\u697c\u68af\u3001\u53f0\u9636\u3001\u5899\u5185\u5bb9\u5f00\u5173");
        leatherHorseArmorMode = FFDConfig.readMode(config, "leatherHorseArmorMode", "\u76ae\u9769\u9a6c\u94e0\u5185\u5bb9\u5f00\u5173");
        bambooMode = FFDConfig.readMode(config, "bambooMode", "\u7af9\u5b50\u3001\u7af9\u7b0b\u4e0e\u7af9\u5b50\u76c6\u683d\u5185\u5bb9\u5f00\u5173");
        scaffoldingMode = FFDConfig.readMode(config, "scaffoldingMode", "\u811a\u624b\u67b6\u5185\u5bb9\u5f00\u5173");
        candleMode = FFDConfig.readMode(config, "candleMode", "\u8721\u70db\u4e0e\u8721\u70db\u86cb\u7cd5\u5185\u5bb9\u5f00\u5173");
        powderSnowMode = FFDConfig.readMode(config, "powderSnowMode", "\u7ec6\u96ea\u4e0e\u7ec6\u96ea\u6876\u5185\u5bb9\u5f00\u5173");
        crimsonMode = FFDConfig.readMode(config, "crimsonMode", "\u7eef\u7ea2\u690d\u7269\u5185\u5bb9\u5f00\u5173");
        warpedMode = FFDConfig.readMode(config, "warpedMode", "\u8be1\u5f02\u690d\u7269\u5185\u5bb9\u5f00\u5173");
        crimsonWoodMode = FFDConfig.readMode(config, "crimsonWoodMode", "\u7eef\u7ea2\u6728\u6750\u5185\u5bb9\u5f00\u5173");
        warpedWoodMode = FFDConfig.readMode(config, "warpedWoodMode", "\u8be1\u5f02\u6728\u6750\u5185\u5bb9\u5f00\u5173");
        glowItemFrameMode = FFDConfig.readMode(config, "glowItemFrameMode", "\u8367\u5149\u7269\u54c1\u5c55\u793a\u6846\u5185\u5bb9\u5f00\u5173");
        signTextMode = FFDConfig.readNonAvoidingMode(config, "signTextMode", "\u544a\u793a\u724c\u6587\u5b57\u67d3\u8272\u4e0e\u53d1\u5149\u529f\u80fd\u5f00\u5173");
        lightBlockMode = FFDConfig.readMode(config, "lightBlockMode", "\u5149\u6e90\u65b9\u5757\u5185\u5bb9\u5f00\u5173");
        waterloggingMode = FFDConfig.readMode(config, "waterloggingMode", "\u901a\u7528\u542b\u6c34\u7cfb\u7edf\u5f00\u5173\u3002AUTO \u5728\u68c0\u6d4b\u5230 Fluidlogged API \u65f6\u8ba9\u4f4d\u7ed9\u5b83");
        fluidloggingScope = FluidloggingScope.parse(config.getString("fluidloggingScope", CATEGORY_FEATURES, "WATER", "\u542b\u6c34\u65b9\u5757\u5141\u8bb8\u5bb9\u7eb3\u7684\u6d41\u4f53\u8303\u56f4\u3002WATER \u4ec5\u5141\u8bb8\u6c34\uff1bALL_FLUIDS \u5141\u8bb8\u5168\u90e8\u53ef\u653e\u7f6e\u6d41\u4f53\uff1bWHITELIST \u4ec5\u5141\u8bb8 fluidloggingFluidList \u4e2d\u7684\u6d41\u4f53\uff1bBLACKLIST \u5141\u8bb8\u540d\u5355\u5916\u7684\u5168\u90e8\u53ef\u653e\u7f6e\u6d41\u4f53\u3002\u9ed8\u8ba4 WATER\uff0c\u4fee\u6539\u540e\u9700\u91cd\u542f\u6e38\u620f\u3002", new String[]{"WATER", "ALL_FLUIDS", "WHITELIST", "BLACKLIST"}));
        fluidloggingFluidList = config.getStringList("fluidloggingFluidList", CATEGORY_FEATURES, new String[0], "\u542b\u6c34\u6d41\u4f53\u767d\u540d\u5355\u6216\u9ed1\u540d\u5355\u3002\u6bcf\u884c\u586b\u5199 Forge \u6d41\u4f53\u6ce8\u518c\u540d\uff0c\u4f8b\u5982 water \u6216 lava\uff1b\u4e5f\u53ef\u586b\u5199\u8be5\u6d41\u4f53\u65b9\u5757\u7684\u5b8c\u6574\u6ce8\u518c\u540d\uff0c\u4f8b\u5982 minecraft:lava\u3002\u4ec5\u5728 fluidloggingScope \u4e3a WHITELIST \u6216 BLACKLIST \u65f6\u751f\u6548\uff0c\u4fee\u6539\u540e\u9700\u91cd\u542f\u6e38\u620f\u3002");
        waterloggingAdditionalBlocks = config.getStringList("waterloggingAdditionalBlocks", CATEGORY_FEATURES, new String[0], "\u989d\u5916\u5141\u8bb8\u542b\u6db2\u7684\u65b9\u5757\u6ce8\u518c\u540d\u3002\u9ed8\u8ba4\u7559\u7a7a\uff0c\u4f7f\u7528 Java 26.3 \u5bf9\u5e94\u8303\u56f4\u3002\u65e7\u5b58\u6863\u8fc1\u79fb\u9009\u62e9\u8f6c\u6362\u65f6\u53ea\u52a0\u5165\u6240\u9700\u65b9\u5757\uff0c\u4e0d\u6539\u53d8\u5176\u4ed6\u65b9\u5757\u7684\u9ed8\u8ba4\u89c4\u5219\u3002");
        aquaAcrobaticsMode = FFDConfig.readMode(config, "aquaAcrobaticsMode", "\u6c34\u6e38\u6280\u827a\u517c\u5bb9\u5f00\u5173\u3002ENABLED \u6216 AUTO \u5728\u68c0\u6d4b\u5230\u6c34\u6e38\u6280\u827a\u65f6\u8ba9\u4f4d\u7ed9\u5b83\uff1bDISABLED \u4fdd\u7559\u672a\u4e16\u4e4b\u4e50\u7684\u6e38\u6cf3\u4e0e\u6c34\u4f53\u5b9e\u73b0");
        conduitFrameBlocks = config.getStringList("conduitFrameBlocks", CATEGORY_FEATURES, new String[]{"minecraft:prismarine", "minecraft:sea_lantern"}, "\u6f6e\u6d8c\u6838\u5fc3\u6846\u67b6\u65b9\u5757\u5217\u8868\u3002\u683c\u5f0f\u4e3a namespace:block \u6216 namespace:block:metadata\uff1b\u4e0d\u586b\u5199 metadata \u65f6\u63a5\u53d7\u8be5\u65b9\u5757\u7684\u5168\u90e8\u53d8\u4f53\u3002\u9ed8\u8ba4\u5305\u62ec\u6d77\u6676\u77f3\u5168\u90e8\u53d8\u4f53\u548c\u6d77\u6676\u706f\uff0c\u4fee\u6539\u540e\u9700\u91cd\u542f\u6e38\u620f\u3002");
        commandCompletionMode = FFDConfig.readMode(config, "commandCompletionMode", "\u9ad8\u7248\u672c\u98ce\u683c\u6307\u4ee4\u8865\u5168\u5f00\u5173\u3002ENABLED \u4f7f\u7528\u672c\u6a21\u7ec4\u7684\u8865\u5168\u754c\u9762\uff1bDISABLED \u5173\u95ed\uff1bAUTO \u5728\u68c0\u6d4b\u5230 Cleanroom Loader \u65f6\u8ba9\u4f4d\u7ed9\u5b83\u3002\u5b89\u88c5 Salutation \u65f6\uff0cENABLED \u548c AUTO \u5747\u8ba9\u4f4d\u7ed9 Salutation\uff0c\u907f\u514d\u804a\u5929\u754c\u9762\u51b2\u7a81");
        gameModeSwitcherMode = FFDConfig.readMode(config, "gameModeSwitcherMode", "F3\uff0bF4 \u6e38\u620f\u6a21\u5f0f\u5207\u6362\u754c\u9762\u5f00\u5173\u3002ENABLED \u4f7f\u7528\u672c\u6a21\u7ec4\u7684\u5207\u6362\u754c\u9762\uff1bDISABLED \u5173\u95ed\uff1bAUTO \u5728\u5b89\u88c5\u672a\u6765\u7684 MC\uff08Future MC\uff09\u65f6\u8ba9\u4f4d\u7ed9\u5b83\uff0c\u4ec5\u5f71\u54cd\u5ba2\u6237\u7aef\uff0c\u4fee\u6539\u540e\u9700\u91cd\u542f\u6e38\u620f");
        scheduledFunctionPermissionLevel = config.getInt("scheduledFunctionPermissionLevel", CATEGORY_COMMANDS, 2, 0, 4, "\u51fd\u6570\u5141\u8bb8\u4f7f\u7528\u7684\u6700\u9ad8\u6307\u4ee4\u6743\u9650\u7b49\u7ea7\uff0c\u5305\u542b\u539f\u7248\u5faa\u73af\u51fd\u6570\u548c\u672c\u6a21\u7ec4 /schedule \u8c03\u5ea6\u7684\u51fd\u6570\u3002\u9ed8\u8ba4 2\uff1b\u8303\u56f4 0-4\uff0c\u4fee\u6539\u540e\u9700\u91cd\u542f\u3002");
        String[] defaultAutoCompatibilityToggles = FFDCompat.defaultAutoCompatibilityToggles();
        Object[] configuredAutoCompatibilityToggles = config.getStringList("autoCompatibilityToggles", CATEGORY_FEATURES, defaultAutoCompatibilityToggles, AUTO_COMPATIBILITY_COMMENT);
        if (!Arrays.equals(configuredAutoCompatibilityToggles, autoCompatibilityToggles = FFDConfig.mergeAutoCompatibilityDefaults(defaultAutoCompatibilityToggles, (String[])configuredAutoCompatibilityToggles))) {
            config.get(CATEGORY_FEATURES, "autoCompatibilityToggles", defaultAutoCompatibilityToggles).set(autoCompatibilityToggles);
        }
        autoCompatibilityStates = FFDConfig.parseAutoCompatibilityStates(autoCompatibilityToggles);
        config.getCategory(CATEGORY_FEATURES).setPropertyOrder(new ArrayList<String>(Arrays.asList("sweetBerryMode", "honeyMode", "glowSquidMode", "glowBerryMode", "mossMode", "lushCaveMode", "azaleaMode", "dripleafMode", "rootedDirtMode", "hangingRootsMode", "sporeBlossomMode", "glowLichenMode", "kelpMode", "seagrassMode", "seaPickleMode", "coralMode", "blueIceMode", "strippedWoodMode", "pumpkinMode", "prismarineDecorMode", "conduitMode", "bubbleColumnMode", "fishMode", "dolphinMode", "drownedMode", "tridentMode", "crossbowMode", "turtleMode", "axolotlMode", "catMode", "foxMode", "goatMode", "phantomMode", "allayMode", "othersideMode", "pillagerMode", "ravagerMode", "wanderingTraderMode", "amethystMode", "netheriteMode", "hoglinMode", "zoglinMode", "striderMode", "piglinMode", "piglinBruteMode", "zombifiedPiglinMode", "basaltMode", "netherGoldOreMode", "soulSpeedMode", "blackstoneMode", "quartzBricksMode", "cryingObsidianMode", "deepslateMode", "deepslateCompatToggles", "rawOreMode", "rawOreMaterialToggles", "copperMode", "dripstoneMode", "ironChainMode", "lanternMode", "barrelMode", "campfireMode", "soulFireMode", "soulCampfireMode", "smokerMode", "blastFurnaceMode", "composterMode", "stonecutterMode", "grindstoneMode", "cartographyTableMode", "loomMode", "lecternMode", "fletchingTableMode", "smithingTableMode", "bellMode", "flowersMode", "suspiciousStewMode", "stoneDecorMode", "leatherHorseArmorMode", "bambooMode", "scaffoldingMode", "candleMode", "powderSnowMode", "crimsonMode", "warpedMode", "crimsonWoodMode", "warpedWoodMode", "glowItemFrameMode", "signTextMode", "lightBlockMode", "waterloggingMode", "fluidloggingScope", "fluidloggingFluidList", "waterloggingAdditionalBlocks", "aquaAcrobaticsMode", "conduitFrameBlocks", "commandCompletionMode", "gameModeSwitcherMode", "autoCompatibilityToggles")));
        hostileMobsRequireZeroBlockLight = config.getBoolean("hostileMobsRequireZeroBlockLight", CATEGORY_GAMEPLAY, true, "\u662f\u5426\u8981\u6c42\u81ea\u7136\u751f\u6210\u7684\u654c\u5bf9\u751f\u7269\u6240\u5728\u4f4d\u7f6e\u65b9\u5757\u5149\u7167\u5fc5\u987b\u4e3a 0\u3002\u5bf9\u6240\u6709\u4e16\u754c\u7c7b\u578b\u751f\u6548\uff0c\u4e0d\u5f71\u54cd\u5237\u602a\u7b3c\u3002");
        cloudHeightMode = CloudHeightMode.parse(config.getString("cloudHeightMode", CATEGORY_GAMEPLAY, "CAVES_CLIFFS_ONLY", "\u9ad8\u7248\u672c\u4e91\u5c42\u9ad8\u5ea6\u7684\u4f5c\u7528\u8303\u56f4\u3002DISABLED \u5173\u95ed\uff1bCAVES_CLIFFS_ONLY \u4ec5\u4f5c\u7528\u4e8e\u201c\u6d1e\u7a74\u4e0e\u5c71\u5d16\u201d\u4e16\u754c\uff1bALL_WORLDS \u4f5c\u7528\u4e8e\u6240\u6709\u4e16\u754c\u7c7b\u578b\u3002", new String[]{"DISABLED", "CAVES_CLIFFS_ONLY", "ALL_WORLDS"}));
        smoothBiomeSkyColors = config.getBoolean("smoothBiomeSkyColors", CATEGORY_GAMEPLAY, true, "\u662f\u5426\u5728\u7fa4\u7cfb\u8fb9\u754c\u5e73\u6ed1\u6df7\u5408\u5929\u7a7a\u989c\u8272\u3002\u5173\u95ed\u65f6\u76f4\u63a5\u4f7f\u7528\u73a9\u5bb6\u6240\u5728\u4f4d\u7f6e\u7fa4\u7cfb\u7684\u5929\u7a7a\u989c\u8272\u3002\u4ec5\u5f71\u54cd\u5ba2\u6237\u7aef\u663e\u793a\u3002");
        creativeInventoryMode = CreativeInventoryMode.parse(config.getString("creativeInventoryMode", CATEGORY_GAMEPLAY, "MODERN", "\u521b\u9020\u6a21\u5f0f\u7269\u54c1\u680f\u5206\u7c7b\u3002MOD_TAB \u4f7f\u7528\u672a\u4e16\u4e4b\u4e50\u4e13\u5c5e\u9875\u7b7e\uff1bCLASSIC \u6309\u65e7\u7248\u539f\u7248\u5206\u7c7b\u653e\u5165\u5bf9\u5e94\u9875\u7b7e\uff1bMODERN \u4f7f\u7528\u65b0\u7248\u5206\u7c7b\u4e0e\u6392\u5217\u3002\u7279\u6b8a\u5185\u5bb9\u4fdd\u7559\u5728\u672a\u4e16\u4e4b\u4e50\u9875\u7b7e\u3002\u4fee\u6539\u540e\u9700\u91cd\u542f\u6e38\u620f\u3002", new String[]{"MOD_TAB", "CLASSIC", "MODERN"}));
        waterVisualMode = WaterVisualMode.parse(config.getString("waterVisualMode", CATEGORY_GAMEPLAY, "MODERN", "\u6c34\u4f53\u89c6\u89c9\u6a21\u5f0f\u3002MODERN \u4f7f\u7528 1.13 \u98ce\u683c\u7070\u5ea6\u6c34\u7eb9\u7406\u3001\u7fa4\u7cfb\u67d3\u8272\u3001\u6c34\u4e0b\u96fe\u8272\u548c\u9010\u6b65\u63d0\u5347\u7684\u6c34\u4e0b\u80fd\u89c1\u5ea6\uff1bLEGACY \u4fdd\u7559 1.12.2 \u6c34\u4f53\u89c6\u89c9\u3002\u4ec5\u5f71\u54cd\u5ba2\u6237\u7aef\u663e\u793a\uff0c\u4fee\u6539\u540e\u9700\u91cd\u542f\u6e38\u620f\u3002", new String[]{"MODERN", "LEGACY"}));
        modernWorldLoadingScreen = config.getBoolean("modernWorldLoadingScreen", CATEGORY_GAMEPLAY, false, "\u662f\u5426\u5728\u521b\u5efa\u6216\u8fdb\u5165\u4e16\u754c\u65f6\u4f7f\u7528\u9ad8\u7248\u672c\u98ce\u683c\u7684\u52a0\u8f7d\u753b\u9762\u3002");
        modernMenuVisuals = config.getBoolean("modernMenuVisuals", CATEGORY_GAMEPLAY, false, "\u662f\u5426\u4f7f\u7528\u65b0\u7248\u83dc\u5355\u80cc\u666f\u3001\u5e03\u5c40\u548c\u7ef4\u5ea6\u8fc7\u6e21\u753b\u9762\u3002\u4fee\u6539\u540e\u9700\u91cd\u542f\u6e38\u620f\u3002");
        modernCreateWorldScreen = config.getBoolean("modernCreateWorldScreen", CATEGORY_GAMEPLAY, false, "\u662f\u5426\u4f7f\u7528\u65b0\u7248\u521b\u5efa\u4e16\u754c\u9875\u9762\u548c\u6e38\u620f\u89c4\u5219\u7f16\u8f91\u9875\u9762\u3002\u4fee\u6539\u540e\u9700\u91cd\u542f\u6e38\u620f\u3002");
        cookingRecipeBook = config.getBoolean("cookingRecipeBook", CATEGORY_GAMEPLAY, true, "\u662f\u5426\u663e\u793a\u9ad8\u7089\u548c\u70df\u718f\u7089\u7684\u914d\u65b9\u4e66\u53ca\u914d\u65b9\u89e3\u9501\u63d0\u793a\u3002\u4fee\u6539\u540e\u9700\u91cd\u542f\u6e38\u620f\u3002");
        modernVillagerSystem = config.getBoolean("modernVillagerSystem", CATEGORY_GAMEPLAY, true, "\u662f\u5426\u4f7f\u7528\u73b0\u4ee3\u6751\u6c11\u804c\u4e1a\u7cfb\u7edf\u3002\u5f00\u542f\u540e\u6751\u6c11\u804c\u4e1a\u8ddf\u968f\u5de5\u4f5c\u65b9\u5757\u7ed1\u5b9a\u4e0e\u53d8\u5316\uff1b\u5173\u95ed\u540e\u6751\u6c11\u4f7f\u7528\u51fa\u751f\u65f6\u804c\u4e1a\u3002\u4fee\u6539\u540e\u9700\u91cd\u542f\u6e38\u620f\u3002");
        mainMenuBackgroundBlur = config.getBoolean("mainMenuBackgroundBlur", CATEGORY_GAMEPLAY, true, "\u662f\u5426\u6a21\u7cca\u4e3b\u83dc\u5355\u5168\u666f\u56fe\u80cc\u666f\u3002");
        menuPanorama = config.getString("menuPanorama", CATEGORY_GAMEPLAY, "RESOURCE_PACK", "\u4e3b\u83dc\u5355\u3001\u83dc\u5355\u5b50\u9875\u9762\u548c\u52a0\u8f7d\u753b\u9762\u4f7f\u7528\u7684\u5168\u666f\u56fe\u3002RESOURCE_PACK \u8ddf\u968f\u5f53\u524d\u8d44\u6e90\u5305\uff1b\u586b\u5199\u7248\u672c\u53f7\u4f7f\u7528 FFD \u989d\u5916\u8d44\u6e90\u5305\u63d0\u4f9b\u7684\u5bf9\u5e94\u5168\u666f\u56fe\u3002\n1.13.2, 1.14.4, 1.15.2, 1.16.5, 1.17.1, 1.18.2, 1.19.4, 1.20.6, 26.1, 26.3", new String[]{"RESOURCE_PACK", "1.13.2", "1.14.4", "1.15.2", "1.16.5", "1.17.1", "1.18.2", "1.19.4", "1.20.6", "26.1", "26.3"});
        modernBabyModels = config.getBoolean("modernBabyModels", CATEGORY_GAMEPLAY, true, "\u662f\u5426\u4f7f\u7528\u65b0\u7248\u5e7c\u5e74\u751f\u7269\u6a21\u578b\u3002");
        modernBedSpawn = config.getBoolean("modernBedSpawn", CATEGORY_GAMEPLAY, true, "\u662f\u5426\u5728\u767d\u5929\u6216\u9644\u8fd1\u6709\u602a\u7269\u65f6\u901a\u8fc7\u4f7f\u7528\u5e8a\u8bbe\u7f6e\u91cd\u751f\u70b9\u3002");
        cavesAndCliffsBackgroundMusic = config.getBoolean("cavesAndCliffsBackgroundMusic", CATEGORY_GAMEPLAY, true, "\u662f\u5426\u5c06 1.18 \u7684\u516b\u9996\u80cc\u666f\u97f3\u4e50\u52a0\u5165\u6240\u6709\u4e16\u754c\u7c7b\u578b\u7684\u751f\u5b58\u6a21\u5f0f\u4e0e\u4e3b\u83dc\u5355\u97f3\u4e50\u6c60\u3002");
        shovelCreatesDirtPath = config.getBoolean("shovelCreatesDirtPath", CATEGORY_GAMEPLAY, true, "\u662f\u5426\u5141\u8bb8\u4f7f\u7528\u9539\u5c06\u6ce5\u571f\u3001\u7802\u571f\u3001\u7070\u5316\u571f\u548c\u83cc\u4e1d\u8f6c\u5316\u4e3a\u571f\u5f84\u3002");
        shearsStopPlantGrowth = config.getBoolean("shearsStopPlantGrowth", CATEGORY_GAMEPLAY, true, "\u662f\u5426\u5141\u8bb8\u4f7f\u7528\u526a\u5200\u505c\u6b62\u6d77\u5e26\u3001\u6d1e\u7a74\u85e4\u8513\u3001\u5782\u6cea\u85e4\u548c\u7f20\u6028\u85e4\u7ee7\u7eed\u751f\u957f\u3002");
        berryHarvestToInventory = config.getBoolean("berryHarvestToInventory", CATEGORY_GAMEPLAY, false, "\u91c7\u6536\u751c\u6d46\u679c\u548c\u53d1\u5149\u6d46\u679c\u65f6\u4f18\u5148\u5c06\u4ea7\u7269\u653e\u5165\u80cc\u5305\uff0c\u5269\u4f59\u7269\u54c1\u6389\u843d\u5728\u73a9\u5bb6\u9644\u8fd1\u3002");
        oresDropRawMaterials = config.getBoolean("oresDropRawMaterials", CATEGORY_GAMEPLAY, true, "\u662f\u5426\u8ba9\u53ef\u8bc6\u522b\u7684\u77ff\u77f3\u6389\u843d\u5bf9\u5e94\u7c97\u77ff\u5e76\u652f\u6301\u65f6\u8fd0\uff1b\u7cbe\u51c6\u91c7\u96c6\u4ecd\u83b7\u5f97\u77ff\u77f3\u65b9\u5757\uff0c\u81ea\u52a8\u51b6\u70bc\u540e\u7684\u4ea7\u7269\u4fdd\u6301\u4e0d\u53d8\u3002\u5bf9\u6240\u6709\u4e16\u754c\u7c7b\u578b\u751f\u6548\u3002");
        rawOreDropAmount = config.getInt("rawOreDropAmount", CATEGORY_COMPATIBILITY, 1, 1, 64, "\u9664\u94dc\u5916\u7684\u6240\u6709\u53d7\u652f\u6301\u77ff\u77f3\u88ab\u8f6c\u6362\u4e3a\u7c97\u77ff\u65f6\u7684\u57fa\u7840\u6389\u843d\u6570\u91cf\uff1bRaw Ore 1.5.4 \u9ed8\u8ba4\u503c\u4e3a 1\u3002");
        denseRawOreDrop = config.getBoolean("denseRawOreDrop", CATEGORY_COMPATIBILITY, true, "\u662f\u5426\u6309 Dense Metals \u7684\u5bcc\u96c6\u77ff\u77f3\u500d\u7387\u589e\u52a0\u7c97\u77ff\u6389\u843d\uff1bRaw Ore 1.5.4 \u9ed8\u8ba4\u5f00\u542f\u3002");
        osvDenseRawOreMultiplier = config.getInt("osvDenseRawOreMultiplier", CATEGORY_COMPATIBILITY, 2, 1, 64, "\u77ff\u77f3\u77f3\u6750\u53d8\u79cd\uff08osv\uff09\u81f4\u5bc6\u77ff\u8f6c\u6362\u4e3a\u7c97\u77ff\u65f6\u7684\u6389\u843d\u500d\u7387\uff0c\u9ed8\u8ba4\u503c\u4e3a 2\u3002");
        furnaceOutputAmount = config.getInt("furnaceOutputAmount", CATEGORY_COMPATIBILITY, 1, 1, 64, "\u7194\u7089\u5904\u7406\u7c97\u77ff\u65f6\u7684\u952d\u4ea7\u7269\u6570\u91cf\uff1bRaw Ore 1.5.4 \u9ed8\u8ba4\u503c\u4e3a 1\u3002");
        rawBlockSmelt = config.getBoolean("rawBlockSmelt", CATEGORY_COMPATIBILITY, false, "\u662f\u5426\u5141\u8bb8\u7c97\u77ff\u5757\u76f4\u63a5\u7194\u70bc\u4e3a\u5bf9\u5e94\u952d\u5757\uff1bRaw Ore 1.5.4 \u9ed8\u8ba4\u5173\u95ed\u3002");
        maceratorRawOutputAmount = config.getInt("maceratorRawOutputAmount", CATEGORY_COMPATIBILITY, 2, 1, 64, "\u5de5\u4e1a\u65f6\u4ee3\u7c89\u788e\u673a\u5904\u7406\u7c97\u77ff\u65f6\u7684\u4e3b\u4ea7\u7269\u6570\u91cf\uff1bRaw Ore 1.5.4 \u9ed8\u8ba4\u503c\u4e3a 2\u3002");
        ic2BlastFurnaceSteelOutputAmount = config.getInt("ic2BlastFurnaceSteelOutputAmount", CATEGORY_COMPATIBILITY, 1, 1, 64, "\u5de5\u4e1a\u65f6\u4ee3\u5de5\u4e1a\u9ad8\u7089\u5904\u7406\u7c97\u94c1\u65f6\u7684\u94a2\u952d\u4ea7\u7269\u6570\u91cf\uff1bRaw Ore 1.5.4 \u9ed8\u8ba4\u503c\u4e3a 1\u3002");
        ic2BlastFurnaceSlagOutputAmount = config.getInt("ic2BlastFurnaceSlagOutputAmount", CATEGORY_COMPATIBILITY, 1, 1, 64, "\u5de5\u4e1a\u65f6\u4ee3\u5de5\u4e1a\u9ad8\u7089\u5904\u7406\u7c97\u94c1\u65f6\u7684\u7089\u6e23\u526f\u4ea7\u7269\u6570\u91cf\uff1bRaw Ore 1.5.4 \u9ed8\u8ba4\u503c\u4e3a 1\u3002");
        enrichmentOutputAmount = config.getInt("enrichmentOutputAmount", CATEGORY_COMPATIBILITY, 2, 1, 64, "\u901a\u7528\u673a\u68b0\u5bcc\u96c6\u5ba4\u5904\u7406\u7c97\u77ff\u65f6\u7684\u4e3b\u4ea7\u7269\u6570\u91cf\uff1bRaw Ore 1.5.4 \u9ed8\u8ba4\u503c\u4e3a 2\u3002");
        purificationOutputAmount = config.getInt("purificationOutputAmount", CATEGORY_COMPATIBILITY, 3, 1, 64, "\u901a\u7528\u673a\u68b0\u51c0\u5316\u5ba4\u5904\u7406\u7c97\u77ff\u65f6\u7684\u4e3b\u4ea7\u7269\u6570\u91cf\uff1bRaw Ore 1.5.4 \u9ed8\u8ba4\u503c\u4e3a 3\u3002");
        chemicalInjectionChamberOutputAmount = config.getInt("chemicalInjectionChamberOutputAmount", CATEGORY_COMPATIBILITY, 4, 1, 64, "\u901a\u7528\u673a\u68b0\u5316\u5b66\u6ce8\u5165\u5ba4\u5904\u7406\u7c97\u77ff\u65f6\u7684\u4e3b\u4ea7\u7269\u6570\u91cf\uff1bRaw Ore 1.5.4 \u9ed8\u8ba4\u503c\u4e3a 4\u3002");
        chemicalDissolutionChamberMultiple = config.getInt("chemicalDissolutionChamberMultiple", CATEGORY_COMPATIBILITY, 1, 1, 64, "\u901a\u7528\u673a\u68b0\u5316\u5b66\u6eb6\u89e3\u5ba4\u7c97\u77ff\u5904\u7406\u500d\u7387\uff1bRaw Ore 1.5.4 \u9ed8\u8ba4\u503c\u4e3a 1\u3002");
        pulverizerOutputAmount = config.getInt("pulverizerOutputAmount", CATEGORY_COMPATIBILITY, 2, 1, 64, "\u70ed\u529b\u81a8\u80c0\u7c89\u788e\u673a\u5904\u7406\u7c97\u77ff\u65f6\u7684\u4e3b\u4ea7\u7269\u6570\u91cf\uff1bRaw Ore 1.5.4 \u9ed8\u8ba4\u503c\u4e3a 2\u3002");
        pulverizerSecondaryOutputAmount = config.getInt("pulverizerSecondaryOutputAmount", CATEGORY_COMPATIBILITY, 1, 1, 64, "\u70ed\u529b\u81a8\u80c0\u7c89\u788e\u673a\u5904\u7406\u7c97\u77ff\u65f6\u7684\u526f\u4ea7\u7269\u6570\u91cf\uff1bRaw Ore 1.5.4 \u9ed8\u8ba4\u503c\u4e3a 1\u3002");
        magmaCrucibleOutputMultiple = config.getFloat("magmaCrucibleOutputMultiple", CATEGORY_COMPATIBILITY, 1.0f, 0.0f, 64.0f, "\u70ed\u529b\u81a8\u80c0\u5ca9\u6d46\u7194\u7089\u7c97\u77ff\u6d41\u4f53\u8f93\u51fa\u500d\u7387\uff1bRaw Ore 1.5.4 \u9ed8\u8ba4\u503c\u4e3a 1\u3002");
        fluidMultiple = config.getFloat("fluidMultiple", CATEGORY_COMPATIBILITY, 1.0f, 0.0f, 64.0f, "\u5320\u9b42\u7c97\u77ff\u7194\u878d\u6d41\u4f53\u8f93\u51fa\u500d\u7387\uff1bRaw Ore 1.5.4 \u9ed8\u8ba4\u503c\u4e3a 1\u3002");
        inductionSmelterSandOutputAmount = config.getInt("inductionSmelterSandOutputAmount", CATEGORY_COMPATIBILITY, 2, 1, 64, "\u70ed\u529b\u81a8\u80c0\u611f\u5e94\u7089\u4f7f\u7528\u6c99\u5904\u7406\u7c97\u77ff\u65f6\u7684\u4e3b\u4ea7\u7269\u6570\u91cf\uff1bRaw Ore 1.5.4 \u9ed8\u8ba4\u503c\u4e3a 2\u3002");
        inductionSmelterRichSlagOutputAmount = config.getInt("inductionSmelterRichSlagOutputAmount", CATEGORY_COMPATIBILITY, 3, 1, 64, "\u70ed\u529b\u81a8\u80c0\u611f\u5e94\u7089\u4f7f\u7528\u5bcc\u96c6\u7089\u6e23\u5904\u7406\u7c97\u77ff\u65f6\u7684\u4e3b\u4ea7\u7269\u6570\u91cf\uff1bRaw Ore 1.5.4 \u9ed8\u8ba4\u503c\u4e3a 3\u3002");
        inductionSmelterCinnabarOutputAmount = config.getInt("inductionSmelterCinnabarOutputAmount", CATEGORY_COMPATIBILITY, 3, 1, 64, "\u70ed\u529b\u81a8\u80c0\u611f\u5e94\u7089\u4f7f\u7528\u6731\u7802\u5904\u7406\u7c97\u77ff\u65f6\u7684\u4e3b\u4ea7\u7269\u6570\u91cf\uff1bRaw Ore 1.5.4 \u9ed8\u8ba4\u503c\u4e3a 3\u3002");
        metallurgyCrusherOutputAmount = config.getInt("metallurgyCrusherOutputAmount", CATEGORY_COMPATIBILITY, 2, 1, 64, "\u51b6\u91d14\uff1a\u91cd\u94f8\u7c89\u788e\u673a\u5904\u7406\u7c97\u77ff\u65f6\u7684\u4ea7\u7269\u6570\u91cf\uff1bRaw Ore 1.5.4 \u9ed8\u8ba4\u503c\u4e3a 2\u3002");
        galacticraftCompressedOutputAmount = config.getInt("galacticraftCompressedOutputAmount", CATEGORY_COMPATIBILITY, 1, 1, 64, "\u661f\u7cfb\u538b\u7f29\u673a\u5904\u7406\u4e24\u4e2a\u952d\u65f6\u7684\u538b\u7f29\u6750\u6599\u4ea7\u7269\u6570\u91cf\uff1bRaw Ore 1.5.4 \u9ed8\u8ba4\u503c\u4e3a 1\u3002");
        galacticraftPlateOutputAmount = config.getInt("galacticraftPlateOutputAmount", CATEGORY_COMPATIBILITY, 1, 1, 64, "\u661f\u7cfb\u538b\u7f29\u673a\u5904\u7406\u5de5\u4e1a\u65f6\u4ee3\u952d\u65f6\u7684\u677f\u6750\u4ea7\u7269\u6570\u91cf\uff1bRaw Ore 1.5.4 \u9ed8\u8ba4\u503c\u4e3a 1\u3002");
        galaxySpaceModernStorageModuleOutputAmount = config.getInt("galaxySpaceModernStorageModuleOutputAmount", CATEGORY_COMPATIBILITY, 1, 1, 64, "Galaxy Space \u73b0\u4ee3\u50a8\u80fd\u6a21\u5757\u914d\u65b9\u7684\u4ea7\u7269\u6570\u91cf\uff1bRaw Ore 1.5.4 \u9ed8\u8ba4\u503c\u4e3a 1\u3002");
        rollingMachinePlateOutputAmount = config.getInt("rollingMachinePlateOutputAmount", CATEGORY_COMPATIBILITY, 1, 1, 64, "\u9ad8\u7ea7\u706b\u7bad\u8f67\u5236\u673a\u5904\u7406\u7c97\u77ff\u65f6\u7684\u677f\u6750\u4ea7\u7269\u6570\u91cf\uff1bRaw Ore 1.5.4 \u9ed8\u8ba4\u503c\u4e3a 1\u3002");
        smallPlatePressOutputAmount = config.getInt("smallPlatePressOutputAmount", CATEGORY_COMPATIBILITY, 4, 1, 64, "\u9ad8\u7ea7\u706b\u7bad\u5c0f\u578b\u677f\u6750\u538b\u673a\u5904\u7406\u7c97\u77ff\u5757\u65f6\u7684\u677f\u6750\u4ea7\u7269\u6570\u91cf\uff1bRaw Ore 1.5.4 \u9ed8\u8ba4\u503c\u4e3a 4\u3002");
        latheRodOutputAmount = config.getInt("latheRodOutputAmount", CATEGORY_COMPATIBILITY, 2, 1, 64, "\u9ad8\u7ea7\u706b\u7bad\u8f66\u5e8a\u5904\u7406\u7c97\u77ff\u65f6\u7684\u6746\u4ea7\u7269\u6570\u91cf\uff1bRaw Ore 1.5.4 \u9ed8\u8ba4\u503c\u4e3a 2\u3002");
        arcFurnaceTitaniumIridiumOutputAmount = config.getInt("arcFurnaceTitaniumIridiumOutputAmount", CATEGORY_COMPATIBILITY, 2, 1, 64, "\u9ad8\u7ea7\u706b\u7bad\u7535\u5f27\u9ad8\u7089\u949b\u94f1\u5408\u91d1\u914d\u65b9\u7684\u4ea7\u7269\u6570\u91cf\uff1bRaw Ore 1.5.4 \u9ed8\u8ba4\u503c\u4e3a 2\u3002");
        arcFurnaceTitaniumAluminideOutputAmount = config.getInt("arcFurnaceTitaniumAluminideOutputAmount", CATEGORY_COMPATIBILITY, 3, 1, 64, "\u9ad8\u7ea7\u706b\u7bad\u7535\u5f27\u9ad8\u7089\u949b\u94dd\u5408\u91d1\u914d\u65b9\u7684\u4ea7\u7269\u6570\u91cf\uff1bRaw Ore 1.5.4 \u9ed8\u8ba4\u503c\u4e3a 3\u3002");
        techgunsYellowcakeOutputAmount = config.getInt("techgunsYellowcakeOutputAmount", CATEGORY_COMPATIBILITY, 3, 1, 64, "\u79d1\u6280\u67aa\u5316\u5b66\u5b9e\u9a8c\u5ba4\u5904\u7406\u7c97\u94c0\u65f6\u7684\u9ec4\u997c\u4ea7\u7269\u6570\u91cf\uff1bRaw Ore 1.5.4 \u9ed8\u8ba4\u503c\u4e3a 3\u3002");
        techgunsTitaniumOreOutputAmount = config.getInt("techgunsTitaniumOreOutputAmount", CATEGORY_COMPATIBILITY, 2, 1, 64, "\u79d1\u6280\u67aa\u53cd\u5e94\u5ba4\u5904\u7406\u7c97\u949b\u65f6\u7684\u949b\u77ff\u77f3\u4ea7\u7269\u6570\u91cf\uff1bRaw Ore 1.5.4 \u9ed8\u8ba4\u503c\u4e3a 2\u3002");
        techgunsRawIronOutputAmount = config.getInt("techgunsRawIronOutputAmount", CATEGORY_COMPATIBILITY, 1, 1, 64, "\u79d1\u6280\u67aa\u53cd\u5e94\u5ba4\u5904\u7406\u7c97\u949b\u65f6\u7684\u7c97\u94c1\u526f\u4ea7\u7269\u6570\u91cf\uff1bRaw Ore 1.5.4 \u9ed8\u8ba4\u503c\u4e3a 1\u3002");
        techgunsChemicalLabAcidAmount = config.getInt("techgunsChemicalLabAcidAmount", CATEGORY_COMPATIBILITY, 250, 1, 16000, "\u79d1\u6280\u67aa\u5316\u5b66\u5b9e\u9a8c\u5ba4\u7c97\u94c0\u914d\u65b9\u6d88\u8017\u7684\u9178\u6db2\u6570\u91cf\uff0c\u5355\u4f4d\u4e3a mB\uff1bRaw Ore 1.5.4 \u9ed8\u8ba4\u503c\u4e3a 250\u3002");
        techgunsReactionChamberAcidAmount = config.getInt("techgunsReactionChamberAcidAmount", CATEGORY_COMPATIBILITY, 100, 1, 16000, "\u79d1\u6280\u67aa\u53cd\u5e94\u5ba4\u7c97\u949b\u914d\u65b9\u6d88\u8017\u7684\u9178\u6db2\u6570\u91cf\uff0c\u5355\u4f4d\u4e3a mB\uff1bRaw Ore 1.5.4 \u9ed8\u8ba4\u503c\u4e3a 100\u3002");
        cropariaRefinedOutputAmount = config.getInt("cropariaRefinedOutputAmount", CATEGORY_COMPATIBILITY, 2, 1, 64, "\u77ff\u77f3\u4f5c\u7269\u679c\u5b9e\u914d\u65b9\u7684\u7cbe\u70bc\u4ea7\u7269\u6570\u91cf\uff1bRaw Ore 1.5.4 \u9ed8\u8ba4\u503c\u4e3a 2\u3002");
        mysticalAgricultureRefinedOutputAmount = config.getInt("mysticalAgricultureRefinedOutputAmount", CATEGORY_COMPATIBILITY, 4, 1, 64, "\u795e\u79d8\u519c\u4e1a\u7cbe\u534e\u914d\u65b9\u7684\u7cbe\u70bc\u4ea7\u7269\u6570\u91cf\uff1bRaw Ore 1.5.4 \u9ed8\u8ba4\u503c\u4e3a 4\u3002");
        modernCauldronFeatures = config.getBoolean("modernCauldronFeatures", CATEGORY_GAMEPLAY, true, "\u662f\u5426\u542f\u7528\u7194\u5ca9\u70bc\u836f\u9505\u3001\u7ec6\u96ea\u70bc\u836f\u9505\u3001\u6ef4\u6c34\u77f3\u586b\u5145\u4e0e\u964d\u96ea\u79ef\u7d2f\u7b49\u9ad8\u7248\u672c\u70bc\u836f\u9505\u884c\u4e3a\u3002\u5bf9\u6240\u6709\u4e16\u754c\u7c7b\u578b\u751f\u6548\u3002");
        enchantingTableEmitsLight = config.getBoolean("enchantingTableEmitsLight", CATEGORY_GAMEPLAY, true, "\u662f\u5426\u8ba9\u9644\u9b54\u53f0\u53d1\u51fa 7 \u7ea7\u65b9\u5757\u5149\u7167\u3002\u5bf9\u6240\u6709\u4e16\u754c\u7c7b\u578b\u751f\u6548\u3002");
        pistonBreakParticles = config.getBoolean("pistonBreakParticles", CATEGORY_GAMEPLAY, true, "\u662f\u5426\u8ba9\u6d3b\u585e\u7834\u574f\u65b9\u5757\u65f6\u663e\u793a\u5bf9\u5e94\u65b9\u5757\u7684\u7834\u574f\u7c92\u5b50\u3002\u5bf9\u6240\u6709\u4e16\u754c\u7c7b\u578b\u751f\u6548\u3002");
        infestedBlocksHalfBreakTime = config.getBoolean("infestedBlocksHalfBreakTime", CATEGORY_GAMEPLAY, true, "\u662f\u5426\u8ba9\u866b\u8680\u65b9\u5757\u62e5\u6709\u5bf9\u5e94\u666e\u901a\u65b9\u5757\u4e00\u534a\u7684\u6316\u6398\u65f6\u95f4\u3002\u5bf9\u6240\u6709\u4e16\u754c\u7c7b\u578b\u751f\u6548\u3002");
        shulkerDuplication = config.getBoolean("shulkerDuplication", CATEGORY_GAMEPLAY, true, "\u662f\u5426\u5141\u8bb8\u6f5c\u5f71\u8d1d\u88ab\u6f5c\u5f71\u5f39\u547d\u4e2d\u540e\u6309\u9ad8\u7248\u672c\u89c4\u5219\u590d\u5236\u3002\u5bf9\u6240\u6709\u4e16\u754c\u7c7b\u578b\u751f\u6548\u3002");
        experienceOrbMerging = config.getBoolean("experienceOrbMerging", CATEGORY_GAMEPLAY, true, "\u662f\u5426\u5141\u8bb8\u76f8\u540c\u7ecf\u9a8c\u503c\u7684\u7ecf\u9a8c\u7403\u6309\u9ad8\u7248\u672c\u89c4\u5219\u5408\u5e76\uff0c\u4e14\u62fe\u53d6\u65f6\u4e0d\u635f\u5931\u7ecf\u9a8c\u3002\u5bf9\u6240\u6709\u4e16\u754c\u7c7b\u578b\u751f\u6548\u3002");
        illagersIgnoreBabyVillagers = config.getBoolean("illagersIgnoreBabyVillagers", CATEGORY_GAMEPLAY, true, "\u662f\u5426\u8ba9\u707e\u5384\u6751\u6c11\u5728\u9009\u62e9\u653b\u51fb\u76ee\u6807\u65f6\u8df3\u8fc7\u5e7c\u5e74\u6751\u6c11\u3002\u5bf9\u6240\u6709\u4e16\u754c\u7c7b\u578b\u751f\u6548\u3002");
        villagerWorkstationLossParticles = config.getBoolean("villagerWorkstationLossParticles", CATEGORY_GAMEPLAY, true, "\u6751\u6c11\u5931\u53bb\u5de5\u4f5c\u65b9\u5757\u65f6\u663e\u793a\u751f\u6c14\u7c92\u5b50\u3002");
        legacyDyeCompatibility = config.getBoolean("legacyDyeCompatibility", CATEGORY_GAMEPLAY, false, "\u662f\u5426\u5141\u8bb8\u9aa8\u7c89\u3001\u58a8\u56ca\u3001\u9752\u91d1\u77f3\u548c\u53ef\u53ef\u8c46\u4f5c\u4e3a\u5bf9\u5e94\u767d\u3001\u9ed1\u3001\u84dd\u3001\u68d5\u8272\u67d3\u6599\u4f7f\u7528\u3002");
        crossbowLoadOnRelease = config.getBoolean("crossbowLoadOnRelease", CATEGORY_GAMEPLAY, false, "\u5f29\u7684\u88c5\u586b\u65f6\u673a\u3002false\uff08\u9ed8\u8ba4\uff09\u4e3a\u6309\u4f4f\u53f3\u952e\u84c4\u6ee1\u65f6\u88c5\u586b\uff0ctrue \u4e3a\u84c4\u6ee1\u540e\u677e\u5f00\u53f3\u952e\u65f6\u88c5\u586b\u3002\u91cd\u542f\u751f\u6548\u3002");
        beeAdditionalPollinationTargets = config.getStringList("beeAdditionalPollinationTargets", CATEGORY_GAMEPLAY, new String[0], "\u871c\u8702\u53ef\u989d\u5916\u7528\u4e8e\u6388\u7c89\u7684\u65b9\u5757\u6216\u65b9\u5757\u72b6\u6001\u3002\u652f\u6301 \u6a21\u7ec4ID:\u65b9\u5757ID\u3001\u6a21\u7ec4ID:\u65b9\u5757ID@metadata\u3001\u6a21\u7ec4ID:\u65b9\u5757ID[\u5c5e\u6027=\u503c,\u5c5e\u6027=\u503c] \u4e09\u79cd\u683c\u5f0f\u3002");
        powderSnowMobTransformations = config.getStringList("powderSnowMobTransformations", CATEGORY_GAMEPLAY, new String[]{"minecraft:skeleton;minecraft:stray"}, "\u7ec6\u96ea\u4e2d\u7684\u751f\u7269\u8f6c\u6362\u89c4\u5219\u3002\u6bcf\u9879\u4f7f\u7528 \u6e90\u751f\u7269\u6ce8\u518c\u540d;\u76ee\u6807\u751f\u7269\u6ce8\u518c\u540d\uff0c\u4f8b\u5982 minecraft:pig;minecraft:creeper\u3002\u9ed8\u8ba4\u4fdd\u7559\u9ab7\u9ac5\u8f6c\u5316\u4e3a\u6d41\u6d6a\u8005\u3002");
        powderSnowMobImmunities = config.getStringList("powderSnowMobImmunities", CATEGORY_GAMEPLAY, new String[]{"minecraft:stray", "minecraft:polar_bear", "minecraft:snowman", "minecraft:wither"}, "\u514d\u75ab\u7ec6\u96ea\u51bb\u7ed3\u6548\u679c\u7684\u751f\u7269\u6ce8\u518c\u540d\u5217\u8868\u3002\u65c1\u89c2\u8005\u548c\u7a7f\u6234\u76ae\u9769\u76d4\u7532\u7684\u751f\u7269\u4ecd\u6309\u72ec\u7acb\u89c4\u5219\u5904\u7406\u3002");
        powderSnowAdditionalDamage = config.getStringList("powderSnowAdditionalDamage", CATEGORY_GAMEPLAY, new String[]{"minecraft:blaze;5.0", "minecraft:magma_cube;5.0"}, "\u5b8c\u5168\u51bb\u7ed3\u540e\u5728\u7ec6\u96ea\u4e2d\u53d7\u5230\u989d\u5916\u4f24\u5bb3\u7684\u751f\u7269\u89c4\u5219\u3002\u6bcf\u9879\u4f7f\u7528 \u751f\u7269\u6ce8\u518c\u540d;\u4f24\u5bb3\u503c\uff0c\u4f8b\u5982 minecraft:blaze;5.0\u3002");
        powderSnowWalkableBoots = config.getStringList("powderSnowWalkableBoots", CATEGORY_GAMEPLAY, new String[0], "\u7a7f\u6234\u540e\u53ef\u5728\u7ec6\u96ea\u8868\u9762\u884c\u8d70\u800c\u4e0d\u9677\u5165\u7684\u9774\u5b50\u7269\u54c1\u6ce8\u518c\u540d\u5217\u8868\uff0c\u4f8b\u5982 twilightforest:yeti_boots\u3002\u76ae\u9769\u9774\u4ecd\u59cb\u7ec8\u6709\u6548\u3002");
        powderSnowWalkableMobs = config.getStringList("powderSnowWalkableMobs", CATEGORY_GAMEPLAY, new String[]{"minecraft:rabbit", "minecraft:endermite", "minecraft:silverfish"}, "\u53ef\u5728\u7ec6\u96ea\u8868\u9762\u884c\u8d70\u800c\u4e0d\u9677\u5165\u7684\u751f\u7269\u6ce8\u518c\u540d\u5217\u8868\u3002\u9ed8\u8ba4\u5305\u542b\u5154\u5b50\u3001\u672b\u5f71\u87a8\u548c\u8839\u866b\uff1b\u7a7f\u9774\u884c\u8d70\u4e0e\u51bb\u7ed3\u514d\u75ab\u89c4\u5219\u72ec\u7acb\u751f\u6548\u3002");
        powderSnowFreezingArmor = config.getStringList("powderSnowFreezingArmor", CATEGORY_GAMEPLAY, new String[0], "\u7a7f\u6234\u540e\u53ef\u514d\u75ab\u7ec6\u96ea\u51bb\u7ed3\u7684\u76d4\u7532\u7269\u54c1\u6ce8\u518c\u540d\u5217\u8868\u3002\u4efb\u610f\u88c5\u5907\u680f\u4e2d\u6709\u4e00\u4ef6\u5339\u914d\u88c5\u5907\u5373\u53ef\u751f\u6548\uff1b\u539f\u7248\u76ae\u9769\u76d4\u7532\u4ecd\u59cb\u7ec8\u6709\u6548\uff0c\u4f8b\u5982 twilightforest:yeti_chestplate\u3002");
        turtleEggDestroyingMobs = config.getStringList("turtleEggDestroyingMobs", CATEGORY_GAMEPLAY, (String[])DEFAULT_TURTLE_EGG_DESTROYING_MOBS.clone(), "\u4f1a\u4e3b\u52a8\u5bfb\u627e\u5e76\u8e29\u788e\u6d77\u9f9f\u86cb\u7684\u751f\u7269\u6ce8\u518c\u540d\u5217\u8868\u3002\u9ed8\u8ba4\u5305\u542b\u50f5\u5c38\u3001\u5c38\u58f3\u3001\u50f5\u5c38\u6751\u6c11\u3001\u6eba\u5c38\u548c\u50f5\u5c38\u732a\u7075\uff0c\u53d7 mobGriefing \u89c4\u5219\u63a7\u5236\u3002");
        turtleBabyPredatorMobs = config.getStringList("turtleBabyPredatorMobs", CATEGORY_GAMEPLAY, new String[]{"minecraft:zombie", "minecraft:husk", "minecraft:zombie_villager"}, "\u4f1a\u4e3b\u52a8\u653b\u51fb\u79bb\u6c34\u5e7c\u5e74\u6d77\u9f9f\u7684\u751f\u7269\u6ce8\u518c\u540d\u5217\u8868\u3002\u9ed8\u8ba4\u4fdd\u6301\u50f5\u5c38\u3001\u5c38\u58f3\u548c\u50f5\u5c38\u6751\u6c11\u884c\u4e3a\uff1b\u65e0\u6548\u6ce8\u518c\u540d\u6216\u4e0d\u652f\u6301\u751f\u7269 AI \u7684\u5b9e\u4f53\u4f1a\u88ab\u5b89\u5168\u5ffd\u7565\u3002");
        waterSinkingMobs = config.getStringList("waterSinkingMobs", CATEGORY_GAMEPLAY, new String[]{"minecraft:zombie", "minecraft:zombie_villager", "minecraft:husk", "minecraft:zombie_pigman", "minecraft:skeleton", "minecraft:stray", "minecraft:wither_skeleton"}, "\u5728\u6c34\u4e2d\u4e0d\u80fd\u4e3b\u52a8\u6e38\u6cf3\u3001\u53ea\u4f1a\u4e0b\u6c89\u7684\u751f\u7269\u6ce8\u518c\u540d\u5217\u8868\u3002\u9ed8\u8ba4\u5305\u542b 26.3 \u4e2d\u5728 1.12.2 \u53ef\u5bf9\u5e94\u7684\u50f5\u5c38\u548c\u9ab7\u9ac5\u53d8\u79cd\uff1b\u65e0\u6548\u6ce8\u518c\u540d\u4e0d\u4f1a\u4ea7\u751f\u6548\u679c\u3002");
        waterSinkingItems = config.getStringList("waterSinkingItems", CATEGORY_GAMEPLAY, new String[0], "\u5728\u6c34\u4e2d\u4e0d\u83b7\u5f97\u6d6e\u529b\u3001\u4f1a\u6309\u6b63\u5e38\u91cd\u529b\u4e0b\u6c89\u7684\u7269\u54c1\u5217\u8868\u3002\u6bcf\u884c\u586b\u5199\u7269\u54c1\u6ce8\u518c\u540d\u6216\u7269\u54c1\u6ce8\u518c\u540d:metadata\uff1b\u4e0d\u586b\u5199 metadata \u65f6\u63a5\u53d7\u8be5\u7269\u54c1\u7684\u5168\u90e8\u53d8\u4f53\u3002\u7a7a\u5217\u8868\u8868\u793a\u6240\u6709\u7269\u54c1\u7ee7\u7eed\u4f7f\u7528\u6d6e\u529b\uff1b\u65e0\u6548\u6ce8\u518c\u540d\u4e0d\u4f1a\u4ea7\u751f\u6548\u679c\u3002\u4fee\u6539\u540e\u9700\u91cd\u542f\u6e38\u620f\u3002");
        waterDrowningImmuneMobs = config.getStringList("waterDrowningImmuneMobs", CATEGORY_GAMEPLAY, new String[]{"minecraft:zombie", "minecraft:zombie_villager", "minecraft:husk", "minecraft:zombie_pigman", "minecraft:skeleton", "minecraft:stray", "minecraft:wither_skeleton", "minecraft:skeleton_horse", "minecraft:zombie_horse", "minecraft:wither"}, "\u4e0d\u4f1a\u6eba\u6c34\u7684\u751f\u7269\u6ce8\u518c\u540d\u5217\u8868");
        drownedTransformationMobs = config.getStringList("drownedTransformationMobs", CATEGORY_GAMEPLAY, new String[]{"minecraft:zombie;farmers_future_delight:drowned"}, "\u8fde\u7eed\u6d78\u6c34\u540e\u7684\u751f\u7269\u8f6c\u6362\u89c4\u5219\u3002\u6bcf\u884c\u586b\u5199 \u6765\u6e90\u751f\u7269\u6ce8\u518c\u540d;\u76ee\u6807\u751f\u7269\u6ce8\u518c\u540d\uff0c\u9ed8\u8ba4\u5305\u542b minecraft:zombie;farmers_future_delight:drowned\u3002\u65e7\u7248\u4ec5\u586b\u5199\u6765\u6e90\u7684\u6761\u76ee\u4f1a\u81ea\u52a8\u8865\u4e0a\u6eba\u5c38\u76ee\u6807\u3002\u94fe\u5f0f\u8f6c\u6362\u7684\u6bcf\u4e00\u6b65\u90fd\u9700\u8981\u91cd\u65b0\u6d78\u6c34\u8ba1\u65f6\uff0c\u5faa\u73af\u89c4\u5219\u4f1a\u88ab\u5ffd\u7565\u3002");
        drownedTransformationMobs = FFDConfig.normalizeDrownedTransformationEntries(config, drownedTransformationMobs);
        FFDConfig.reloadDrownedTransformationRules();
        suspiciousStewIngredients = config.getStringList("suspiciousStewIngredients", CATEGORY_GAMEPLAY, (String[])DEFAULT_SUSPICIOUS_STEW_INGREDIENTS.clone(), "\u8c1c\u4e4b\u7096\u83dc\u7684\u539f\u6599\u4e0e\u6548\u679c\uff0c\u6bcf\u884c\u586b\u5199 \u7269\u54c1\u6ce8\u518c\u540d;\u5143\u6570\u636e;\u836f\u6c34\u6548\u679c\u6ce8\u518c\u540d;\u6301\u7eed\u523b\u6570\u300220 \u523b\u4e3a 1 \u79d2\uff1b\u77ac\u65f6\u6548\u679c\u4e5f\u586b\u5199\u6b63\u6574\u6570\u523b\u6570\u3002\u5143\u6570\u636e\u53ef\u586b\u5199 * \u5339\u914d\u6240\u6709\u53d8\u79cd\uff0c\u7cbe\u786e\u5143\u6570\u636e\u4f18\u5148\u3002\u540c\u4e00\u89c4\u5219\u540c\u65f6\u7528\u4e8e\u5408\u6210\u548c\u5582\u98df\u68d5\u8272\u54de\u83c7\uff1b\u5220\u9664\u6761\u76ee\u53ef\u7981\u7528\u5bf9\u5e94\u539f\u6599\uff0c\u7a7a\u540d\u5355\u7981\u7528\u5168\u90e8\u539f\u6599\u3002\u652f\u6301\u6a21\u7ec4\u7269\u54c1\u548c\u6548\u679c\uff0c\u672a\u4e16\u4e4b\u4e50\u539f\u6599\u4f1a\u6309\u907f\u8ba9\u8bbe\u7f6e\u91c7\u7528\u6709\u6548\u7269\u54c1\u3002\u65e0\u6548\u6216\u91cd\u590d\u6761\u76ee\u4f1a\u8df3\u8fc7\u5e76\u8bb0\u5f55\u65e5\u5fd7\uff0c\u4fee\u6539\u540e\u91cd\u542f\u6e38\u620f\u751f\u6548\u3002");
        impalingDamageMobs = config.getStringList("impalingDamageMobs", CATEGORY_GAMEPLAY, new String[]{"minecraft:guardian", "minecraft:elder_guardian", "minecraft:squid", "minecraft:glow_squid", "minecraft:cod", "minecraft:salmon", "minecraft:pufferfish", "minecraft:puffer_fish", "minecraft:tropical_fish", "minecraft:dolphin", "minecraft:turtle", "minecraft:axolotl", "farmers_future_delight:glow_squid", "farmers_future_delight:cod", "farmers_future_delight:salmon", "farmers_future_delight:pufferfish", "farmers_future_delight:tropical_fish", "farmers_future_delight:dolphin", "farmers_future_delight:turtle", "farmers_future_delight:axolotl", "futuremc:cod", "futuremc:salmon", "futuremc:pufferfish", "futuremc:tropical_fish", "oe:cod", "oe:salmon", "oe:pufferfish", "oe:tropical_fish", "oe:dolphin", "oe:turtle", "oe:glow_squid"}, "\u53ef\u53d7\u5230\u7a7f\u523a\u9644\u9b54\u989d\u5916\u4f24\u5bb3\u7684\u751f\u7269\u6ce8\u518c\u540d\u5217\u8868\u3002\u7a7f\u523a\u6bcf\u7ea7\u9ed8\u8ba4\u989d\u5916\u9020\u6210 2.5 \u70b9\u4f24\u5bb3\u3002");
        logAutoCompatibilityDecisions = config.getBoolean("logAutoCompatibilityDecisions", CATEGORY_DEBUG, false, "\u662f\u5426\u5728\u65e5\u5fd7\u4e2d\u9010\u9879\u663e\u793a AUTO \u81ea\u52a8\u907f\u8ba9\u7684\u5185\u5bb9\u4e0e\u4e16\u754c\u751f\u6210\u5224\u5b9a\u3002\u9ed8\u8ba4\u5173\u95ed\uff1b\u4ec5\u5efa\u8bae\u6392\u67e5\u517c\u5bb9\u95ee\u9898\u65f6\u5f00\u542f\u3002");
        goatScreamingChance = config.getFloat("goatScreamingChance", CATEGORY_GAMEPLAY, 0.02f, 0.0f, 1.0f, "\u5c71\u7f8a\u751f\u6210\u6216\u7e41\u6b96\u65f6\u6210\u4e3a\u5c16\u53eb\u5c71\u7f8a\u7684\u57fa\u7840\u6982\u7387\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 0.02\u3002");
        goatSingleHornChance = config.getFloat("goatSingleHornChance", CATEGORY_GAMEPLAY, 0.1f, 0.0f, 1.0f, "\u6210\u5e74\u5c71\u7f8a\u521d\u6b21\u751f\u6210\u65f6\u968f\u673a\u7f3a\u5c11\u4e00\u53ea\u89d2\u7684\u6982\u7387\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 0.1\u3002");
        goatLongJumpCooldownMinTicks = config.getInt("goatLongJumpCooldownMinTicks", CATEGORY_GAMEPLAY, 600, 1, 72000, "\u5c71\u7f8a\u4e24\u6b21\u957f\u8df3\u4e4b\u95f4\u7684\u6700\u77ed\u51b7\u5374\uff0c\u5355\u4f4d\u4e3a tick\uff1b26.3 \u9ed8\u8ba4\u503c\u4e3a 600\u3002");
        goatLongJumpCooldownMaxTicks = Math.max(goatLongJumpCooldownMinTicks, config.getInt("goatLongJumpCooldownMaxTicks", CATEGORY_GAMEPLAY, 1200, 1, 72000, "\u5c71\u7f8a\u4e24\u6b21\u957f\u8df3\u4e4b\u95f4\u7684\u6700\u957f\u51b7\u5374\uff0c\u5355\u4f4d\u4e3a tick\uff1b26.3 \u9ed8\u8ba4\u503c\u4e3a 1200\u3002"));
        goatLongJumpHorizontalRange = config.getInt("goatLongJumpHorizontalRange", CATEGORY_GAMEPLAY, 5, 1, 16, "\u5c71\u7f8a\u5bfb\u627e\u957f\u8df3\u843d\u70b9\u65f6\u7684\u6700\u5927\u6c34\u5e73\u8303\u56f4\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 5 \u683c\u3002");
        goatLongJumpVerticalRange = config.getInt("goatLongJumpVerticalRange", CATEGORY_GAMEPLAY, 5, 1, 16, "\u5c71\u7f8a\u5bfb\u627e\u957f\u8df3\u843d\u70b9\u65f6\u7684\u6700\u5927\u5782\u76f4\u8303\u56f4\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 5 \u683c\u3002");
        goatLongJumpPrepareTicks = config.getInt("goatLongJumpPrepareTicks", CATEGORY_GAMEPLAY, 40, 0, 200, "\u5c71\u7f8a\u9009\u5b9a\u957f\u8df3\u843d\u70b9\u540e\u7684\u51c6\u5907\u65f6\u95f4\uff0c\u5355\u4f4d\u4e3a tick\uff1b26.3 \u9ed8\u8ba4\u503c\u4e3a 40\u3002");
        goatLongJumpVelocityMultiplier = config.getFloat("goatLongJumpVelocityMultiplier", CATEGORY_GAMEPLAY, 3.5714288f, 0.1f, 10.0f, "\u5c71\u7f8a\u957f\u8df3\u6700\u5927\u8d77\u8df3\u901f\u5ea6\u76f8\u5bf9\u57fa\u7840\u8df3\u8dc3\u5f3a\u5ea6\u7684\u500d\u7387\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 3.5714288\u3002");
        goatRamCooldownMinTicks = config.getInt("goatRamCooldownMinTicks", CATEGORY_GAMEPLAY, 600, 1, 72000, "\u666e\u901a\u5c71\u7f8a\u4e24\u6b21\u51b2\u649e\u4e4b\u95f4\u7684\u6700\u77ed\u51b7\u5374\uff0c\u5355\u4f4d\u4e3a tick\uff1b26.3 \u9ed8\u8ba4\u503c\u4e3a 600\u3002");
        goatRamCooldownMaxTicks = Math.max(goatRamCooldownMinTicks, config.getInt("goatRamCooldownMaxTicks", CATEGORY_GAMEPLAY, 6000, 1, 72000, "\u666e\u901a\u5c71\u7f8a\u4e24\u6b21\u51b2\u649e\u4e4b\u95f4\u7684\u6700\u957f\u51b7\u5374\uff0c\u5355\u4f4d\u4e3a tick\uff1b26.3 \u9ed8\u8ba4\u503c\u4e3a 6000\u3002"));
        screamingGoatRamCooldownMinTicks = config.getInt("screamingGoatRamCooldownMinTicks", CATEGORY_GAMEPLAY, 100, 1, 72000, "\u5c16\u53eb\u5c71\u7f8a\u4e24\u6b21\u51b2\u649e\u4e4b\u95f4\u7684\u6700\u77ed\u51b7\u5374\uff0c\u5355\u4f4d\u4e3a tick\uff1b26.3 \u9ed8\u8ba4\u503c\u4e3a 100\u3002");
        screamingGoatRamCooldownMaxTicks = Math.max(screamingGoatRamCooldownMinTicks, config.getInt("screamingGoatRamCooldownMaxTicks", CATEGORY_GAMEPLAY, 300, 1, 72000, "\u5c16\u53eb\u5c71\u7f8a\u4e24\u6b21\u51b2\u649e\u4e4b\u95f4\u7684\u6700\u957f\u51b7\u5374\uff0c\u5355\u4f4d\u4e3a tick\uff1b26.3 \u9ed8\u8ba4\u503c\u4e3a 300\u3002"));
        goatRamPrepareTicks = config.getInt("goatRamPrepareTicks", CATEGORY_GAMEPLAY, 20, 0, 200, "\u5c71\u7f8a\u5230\u8fbe\u8d77\u8dd1\u70b9\u540e\u4f4e\u5934\u51c6\u5907\u51b2\u649e\u7684\u65f6\u95f4\uff0c\u5355\u4f4d\u4e3a tick\uff1b26.3 \u9ed8\u8ba4\u503c\u4e3a 20\u3002");
        goatRamMinDistance = config.getInt("goatRamMinDistance", CATEGORY_GAMEPLAY, 4, 1, 32, "\u5c71\u7f8a\u51b2\u649e\u8d77\u8dd1\u70b9\u4e0e\u76ee\u6807\u4e4b\u95f4\u7684\u6700\u77ed\u8ddd\u79bb\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 4 \u683c\u3002");
        goatRamMaxDistance = Math.max(goatRamMinDistance, config.getInt("goatRamMaxDistance", CATEGORY_GAMEPLAY, 7, 1, 32, "\u5c71\u7f8a\u51b2\u649e\u8d77\u8dd1\u70b9\u4e0e\u76ee\u6807\u4e4b\u95f4\u7684\u6700\u957f\u8ddd\u79bb\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 7 \u683c\u3002"));
        goatRamSpeedMultiplier = config.getFloat("goatRamSpeedMultiplier", CATEGORY_GAMEPLAY, 3.0f, 0.1f, 10.0f, "\u5c71\u7f8a\u6b63\u5f0f\u51b2\u649e\u9636\u6bb5\u7684\u79fb\u52a8\u901f\u5ea6\u500d\u7387\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 3.0\u3002");
        goatAdultRamKnockback = config.getFloat("goatAdultRamKnockback", CATEGORY_GAMEPLAY, 2.5f, 0.0f, 16.0f, "\u6210\u5e74\u5c71\u7f8a\u51b2\u649e\u7684\u57fa\u7840\u51fb\u9000\u529b\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 2.5\u3002");
        goatBabyRamKnockback = config.getFloat("goatBabyRamKnockback", CATEGORY_GAMEPLAY, 1.0f, 0.0f, 16.0f, "\u5e7c\u5e74\u5c71\u7f8a\u51b2\u649e\u7684\u57fa\u7840\u51fb\u9000\u529b\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 1.0\u3002");
        dripstoneGrowthChance = config.getFloat("dripstoneGrowthChance", CATEGORY_GROWTH, 0.011377778f, 0.0f, 1.0f, "\u6ef4\u6c34\u77f3\u9525\u6bcf\u6b21\u968f\u673a\u523b\u5c1d\u8bd5\u81ea\u7136\u751f\u957f\u7684\u6982\u7387\uff1b26.3 \u9ed8\u8ba4\u503c\u4e3a 0.011377778\u3002");
        dripstoneWaterTransferChance = config.getFloat("dripstoneWaterTransferChance", CATEGORY_GROWTH, 0.17578125f, 0.0f, 1.0f, "\u949f\u4e73\u77f3\u6bcf\u6b21\u968f\u673a\u523b\u5c1d\u8bd5\u628a\u6c34\u6ef4\u5165\u70bc\u836f\u9505\u7684\u6982\u7387\uff1b26.3 \u9ed8\u8ba4\u503c\u4e3a 0.17578125\u3002");
        dripstoneLavaTransferChance = config.getFloat("dripstoneLavaTransferChance", CATEGORY_GROWTH, 0.05859375f, 0.0f, 1.0f, "\u949f\u4e73\u77f3\u6bcf\u6b21\u968f\u673a\u523b\u5c1d\u8bd5\u628a\u7194\u5ca9\u6ef4\u5165\u70bc\u836f\u9505\u7684\u6982\u7387\uff1b26.3 \u9ed8\u8ba4\u503c\u4e3a 0.05859375\u3002");
        cauldronRainFillChance = config.getFloat("cauldronRainFillChance", CATEGORY_WORLDGEN, 0.05f, 0.0f, 1.0f, "\u7a7a\u70bc\u836f\u9505\u6bcf\u6b21\u964d\u6c34\u5904\u7406\u79ef\u7d2f\u4e00\u7ea7\u96e8\u6c34\u7684\u6982\u7387\uff1b26.3 \u9ed8\u8ba4\u503c\u4e3a 0.05\u3002");
        cauldronSnowFillChance = config.getFloat("cauldronSnowFillChance", CATEGORY_WORLDGEN, 0.1f, 0.0f, 1.0f, "\u7a7a\u70bc\u836f\u9505\u6216\u7ec6\u96ea\u70bc\u836f\u9505\u6bcf\u6b21\u964d\u96ea\u5904\u7406\u79ef\u7d2f\u4e00\u7ea7\u7ec6\u96ea\u7684\u6982\u7387\uff1b26.3 \u9ed8\u8ba4\u503c\u4e3a 0.1\u3002");
        sweetBerryCommonRarity = config.getInt("sweetBerryCommonRarity", CATEGORY_WORLDGEN, 32, 1, 10000, "\u666e\u901a\u9488\u53f6\u6797\u4e0e\u5de8\u578b\u9488\u53f6\u6797\u751f\u6210\u751c\u6d46\u679c\u4e1b\u6591\u5757\u7684\u533a\u5757\u89e6\u53d1\u5206\u6bcd\uff0c26.3 \u9ed8\u8ba4\u4e3a 32\u3002");
        sweetBerryRareRarity = config.getInt("sweetBerryRareRarity", CATEGORY_WORLDGEN, 384, 1, 10000, "\u79ef\u96ea\u9488\u53f6\u6797\u751f\u6210\u751c\u6d46\u679c\u4e1b\u6591\u5757\u7684\u533a\u5757\u89e6\u53d1\u5206\u6bcd\uff0c26.3 \u9ed8\u8ba4\u4e3a 384\u3002");
        sweetBerryPatchAttempts = config.getInt("sweetBerryPatchAttempts", CATEGORY_WORLDGEN, 96, 0, 1000, "\u751c\u6d46\u679c\u4e1b\u6591\u5757\u89e6\u53d1\u540e\u7684\u653e\u7f6e\u5c1d\u8bd5\u6b21\u6570\uff0c26.3 \u9ed8\u8ba4\u4e3a 96\u3002");
        sweetBerryHorizontalOffset = config.getInt("sweetBerryHorizontalOffset", CATEGORY_WORLDGEN, 7, 0, 64, "\u751c\u6d46\u679c\u4e1b\u6591\u5757\u6c34\u5e73\u4e09\u89d2\u5206\u5e03\u7684\u6700\u5927\u504f\u79fb\uff0c26.3 \u9ed8\u8ba4\u4e3a 7\u3002");
        sweetBerryVerticalOffset = config.getInt("sweetBerryVerticalOffset", CATEGORY_WORLDGEN, 3, 0, 32, "\u751c\u6d46\u679c\u4e1b\u6591\u5757\u5782\u76f4\u4e09\u89d2\u5206\u5e03\u7684\u6700\u5927\u504f\u79fb\uff0c26.3 \u9ed8\u8ba4\u4e3a 3\u3002");
        sweetBerryGrowthRoll = config.getInt("sweetBerryGrowthRoll", CATEGORY_GROWTH, 5, 1, 1000, "\u751c\u6d46\u679c\u4e1b\u6bcf\u6b21\u968f\u673a\u523b\u5c1d\u8bd5\u751f\u957f\u7684\u5206\u6bcd\uff0c\u9ed8\u8ba4\u4e0e\u9ad8\u7248\u672c\u7684 1/5 \u5c1d\u8bd5\u6982\u7387\u4e00\u81f4\u3002");
        amethystGrowthRoll = config.getInt("amethystGrowthRoll", CATEGORY_GROWTH, 5, 1, 1000, "\u7d2b\u6c34\u6676\u6bcd\u5ca9\u6bcf\u6b21\u968f\u673a\u523b\u5c1d\u8bd5\u751f\u957f\u6676\u82bd\u7684\u5206\u6bcd\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 5\u3002");
        amethystGeodeRarity = config.getInt("amethystGeodeRarity", CATEGORY_WORLDGEN, 24, 1, 100000, "\u7d2b\u6c34\u6676\u6676\u6d1e\u7684\u533a\u5757\u89e6\u53d1\u5206\u6bcd\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 24\u3002");
        amethystGeodeMinY = config.getInt("amethystGeodeMinY", CATEGORY_WORLDGEN, -58, -64, 319, "\u7d2b\u6c34\u6676\u6676\u6d1e\u4e2d\u5fc3\u7684\u6700\u4f4e\u751f\u6210\u9ad8\u5ea6\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a -58\u3002");
        amethystGeodeMaxY = config.getInt("amethystGeodeMaxY", CATEGORY_WORLDGEN, 30, -64, 319, "\u7d2b\u6c34\u6676\u6676\u6d1e\u4e2d\u5fc3\u7684\u6700\u9ad8\u751f\u6210\u9ad8\u5ea6\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 30\u3002");
        amethystGeodeMaxY = Math.max(amethystGeodeMinY, amethystGeodeMaxY);
        amethystGeodeLegacyMinY = config.getInt("amethystGeodeLegacyMinY", CATEGORY_WORLDGEN, 16, 16, 240, "\u666e\u901a\u4e16\u754c\u7d2b\u6c34\u6676\u6676\u6d1e\u4e2d\u5fc3\u7684\u6700\u4f4e\u751f\u6210\u9ad8\u5ea6\uff0c\u4e0d\u9002\u7528\u4e8e\u6d1e\u7a74\u4e0e\u5c71\u5d16\u4e16\u754c\u3002");
        amethystGeodeLegacyMaxY = config.getInt("amethystGeodeLegacyMaxY", CATEGORY_WORLDGEN, 30, 16, 240, "\u666e\u901a\u4e16\u754c\u7d2b\u6c34\u6676\u6676\u6d1e\u4e2d\u5fc3\u7684\u6700\u9ad8\u751f\u6210\u9ad8\u5ea6\uff0c\u4e0d\u9002\u7528\u4e8e\u6d1e\u7a74\u4e0e\u5c71\u5d16\u4e16\u754c\u3002");
        amethystGeodeLegacyMaxY = Math.max(amethystGeodeLegacyMinY, amethystGeodeLegacyMaxY);
        amethystGeodeOuterWallMin = config.getInt("amethystGeodeOuterWallMin", CATEGORY_WORLDGEN, 4, 1, 20, "\u6676\u6d1e\u5206\u5e03\u70b9\u5230\u4e2d\u5fc3\u7684\u6700\u5c0f\u5916\u5899\u8ddd\u79bb\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 4\u3002");
        amethystGeodeOuterWallMax = config.getInt("amethystGeodeOuterWallMax", CATEGORY_WORLDGEN, 6, 1, 20, "\u6676\u6d1e\u5206\u5e03\u70b9\u5230\u4e2d\u5fc3\u7684\u6700\u5927\u5916\u5899\u8ddd\u79bb\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 6\u3002");
        amethystGeodeOuterWallMax = Math.max(amethystGeodeOuterWallMin, amethystGeodeOuterWallMax);
        amethystGeodeDistributionMin = config.getInt("amethystGeodeDistributionMin", CATEGORY_WORLDGEN, 3, 1, 20, "\u5355\u4e2a\u6676\u6d1e\u4f7f\u7528\u7684\u6700\u5c11\u5206\u5e03\u70b9\u6570\u91cf\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 3\u3002");
        amethystGeodeDistributionMax = config.getInt("amethystGeodeDistributionMax", CATEGORY_WORLDGEN, 4, 1, 20, "\u5355\u4e2a\u6676\u6d1e\u4f7f\u7528\u7684\u6700\u591a\u5206\u5e03\u70b9\u6570\u91cf\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 4\u3002");
        amethystGeodeDistributionMax = Math.max(amethystGeodeDistributionMin, amethystGeodeDistributionMax);
        amethystGeodePointOffsetMin = config.getInt("amethystGeodePointOffsetMin", CATEGORY_WORLDGEN, 1, 0, 10, "\u6676\u6d1e\u5206\u5e03\u70b9\u7684\u6700\u5c0f\u5f62\u72b6\u504f\u79fb\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 1\u3002");
        amethystGeodePointOffsetMax = config.getInt("amethystGeodePointOffsetMax", CATEGORY_WORLDGEN, 2, 0, 10, "\u6676\u6d1e\u5206\u5e03\u70b9\u7684\u6700\u5927\u5f62\u72b6\u504f\u79fb\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 2\u3002");
        amethystGeodePointOffsetMax = Math.max(amethystGeodePointOffsetMin, amethystGeodePointOffsetMax);
        amethystGeodeCrackChance = config.getFloat("amethystGeodeCrackChance", CATEGORY_WORLDGEN, 0.95f, 0.0f, 1.0f, "\u7d2b\u6c34\u6676\u6676\u6d1e\u751f\u6210\u88c2\u7f1d\u7684\u6982\u7387\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 0.95\u3002");
        amethystGeodeBuddingChance = config.getFloat("amethystGeodeBuddingChance", CATEGORY_WORLDGEN, 0.083f, 0.0f, 1.0f, "\u6676\u6d1e\u5185\u5c42\u65b9\u5757\u66ff\u6362\u4e3a\u7d2b\u6c34\u6676\u6bcd\u5ca9\u7684\u6982\u7387\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 0.083\u3002");
        amethystGeodeBudPlacementChance = config.getFloat("amethystGeodeBudPlacementChance", CATEGORY_WORLDGEN, 0.35f, 0.0f, 1.0f, "\u6bcf\u4e2a\u7d2b\u6c34\u6676\u6bcd\u5ca9\u5019\u9009\u9762\u751f\u6210\u6676\u82bd\u6216\u6676\u7c07\u7684\u6982\u7387\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 0.35\u3002");
        deepslateTransitionMinY = config.getInt("deepslateTransitionMinY", CATEGORY_WORLDGEN, 0, -64, 319, "\u77f3\u5934\u5b8c\u5168\u66ff\u6362\u4e3a\u6df1\u677f\u5ca9\u7684\u6700\u9ad8\u9ad8\u5ea6\uff1b\u9ed8\u8ba4\u5728 Y=0 \u53ca\u4ee5\u4e0b\u5168\u90e8\u4f7f\u7528\u6df1\u677f\u5ca9\u3002");
        deepCavesDimensionId = config.getInt("deepCavesDimensionId", CATEGORY_WORLDGEN, 7452, 2, Short.MAX_VALUE, "\u6df1\u6d1e\u7684\u7ef4\u5ea6 ID\u3002\u5ba2\u6237\u7aef\u548c\u670d\u52a1\u7aef\u4f7f\u7528\u76f8\u540c\u503c\uff0c\u91cd\u542f\u540e\u751f\u6548\u3002");
        deepslateTransitionMaxY = config.getInt("deepslateTransitionMaxY", CATEGORY_WORLDGEN, 8, -64, 319, "\u77f3\u5934\u4e0e\u6df1\u677f\u5ca9\u6e10\u53d8\u8fc7\u6e21\u7684\u6700\u9ad8\u9ad8\u5ea6\uff1b\u9ed8\u8ba4 Y=0 \u81f3 Y=8 \u9010\u6e10\u51cf\u5c11\u6df1\u677f\u5ca9\u3002");
        deepslateTransitionMaxY = Math.max(deepslateTransitionMinY, deepslateTransitionMaxY);
        modernOreVeinSizePercent = config.getInt("modernOreVeinSizePercent", CATEGORY_WORLDGEN, 100, 1, 1000, "\u73b0\u4ee3\u77ff\u8109\u548c\u5730\u4e0b\u77f3\u6750\u56e2\u7c07\u5c3a\u5bf8\u7684\u767e\u5206\u6bd4\uff1b100 \u4e3a 26.3 \u9ed8\u8ba4\u5c3a\u5bf8\u3002");
        modernFossilRarity = config.getInt("modernFossilRarity", CATEGORY_WORLDGEN, 64, 1, 100000, "ffd_cac \u6df1\u5c42\u5316\u77f3\u7684\u533a\u5757\u89e6\u53d1\u5206\u6bcd\uff1b26.3 \u9ed8\u8ba4\u503c\u4e3a 64\u3002");
        modernVillageGeneration = config.getBoolean("modernVillageGeneration", CATEGORY_WORLDGEN, true, "\u662f\u5426\u4f7f\u7528\u65b0\u7248\u6751\u5e84\u5e03\u5c40\u3002\u5173\u95ed\u540e\uff0c\u65b0\u533a\u5757\u4f7f\u7528 1.12.2 \u6216\u5176\u4ed6\u6a21\u7ec4\u63d0\u4f9b\u7684\u6751\u5e84\u751f\u6210\u5668\u3002\u91cd\u542f\u540e\u751f\u6548\u3002");
        modernVillageSpacing = config.getInt("modernVillageSpacing", CATEGORY_WORLDGEN, 34, 9, 256, "ffd_cac \u6751\u5e84\u968f\u673a\u6269\u6563\u95f4\u8ddd\uff08\u533a\u5757\uff09\uff1b26.3 \u9ed8\u8ba4\u503c\u4e3a 34\uff0c\u5206\u79bb\u8ddd\u79bb\u56fa\u5b9a\u4e3a 8\u3002");
        cavesAndCliffsAdditionalBiomeCandidates = config.getStringList("cavesAndCliffsAdditionalBiomeCandidates", CATEGORY_WORLDGEN, new String[0], "\u989d\u5916\u52a0\u5165 ffd_cac \u4e3b\u4e16\u754c\u5019\u9009\u6c60\u7684\u7fa4\u7cfb\u6ce8\u518c\u540d\u3002\u4ec5\u7528\u4e8e\u672a\u767b\u8bb0\u5230 Forge \u4e3b\u4e16\u754c\u7fa4\u7cfb\u8868\u7684\u7fa4\u7cfb\uff0c\u683c\u5f0f\u4e3a\u6a21\u7ec4ID:\u7fa4\u7cfbID\u3002");
        modernCoalUpperCount = FFDConfig.oreCount(config, "modernCoalUpperCount", 30, "\u9ad8\u5c42\u7164\u77ff");
        modernCoalLowerCount = FFDConfig.oreCount(config, "modernCoalLowerCount", 20, "\u4f4e\u5c42\u7164\u77ff");
        modernIronUpperCount = FFDConfig.oreCount(config, "modernIronUpperCount", 90, "\u9ad8\u5c42\u94c1\u77ff");
        modernIronMiddleCount = FFDConfig.oreCount(config, "modernIronMiddleCount", 10, "\u4e2d\u5c42\u94c1\u77ff");
        modernIronSmallCount = FFDConfig.oreCount(config, "modernIronSmallCount", 10, "\u5c0f\u578b\u94c1\u77ff");
        modernGoldCount = FFDConfig.oreCount(config, "modernGoldCount", 4, "\u91d1\u77ff");
        modernGoldLowerMaxCount = FFDConfig.oreCount(config, "modernGoldLowerMaxCount", 1, "\u5e95\u5c42\u989d\u5916\u91d1\u77ff\u6700\u5927\u6b21\u6570");
        modernGoldExtraCount = FFDConfig.oreCount(config, "modernGoldExtraCount", 50, "\u6076\u5730\u989d\u5916\u91d1\u77ff");
        modernRedstoneCount = FFDConfig.oreCount(config, "modernRedstoneCount", 4, "\u7ea2\u77f3\u77ff");
        modernRedstoneLowerCount = FFDConfig.oreCount(config, "modernRedstoneLowerCount", 8, "\u5e95\u5c42\u989d\u5916\u7ea2\u77f3\u77ff");
        modernDiamondCount = FFDConfig.oreCount(config, "modernDiamondCount", 7, "\u5c0f\u578b\u94bb\u77f3\u77ff");
        modernDiamondBuriedCount = FFDConfig.oreCount(config, "modernDiamondBuriedCount", 4, "\u57cb\u85cf\u94bb\u77f3\u77ff");
        modernDiamondLargeRarity = config.getInt("modernDiamondLargeRarity", CATEGORY_WORLDGEN, 9, 1, 100000, "\u5927\u578b\u94bb\u77f3\u77ff\u8109\u7684\u533a\u5757\u89e6\u53d1\u5206\u6bcd\uff1b26.3 \u9ed8\u8ba4\u503c\u4e3a 9\u3002");
        modernLapisCount = FFDConfig.oreCount(config, "modernLapisCount", 2, "\u9752\u91d1\u77f3\u77ff");
        modernLapisBuriedCount = FFDConfig.oreCount(config, "modernLapisBuriedCount", 4, "\u57cb\u85cf\u9752\u91d1\u77f3\u77ff");
        modernCopperCount = FFDConfig.oreCount(config, "modernCopperCount", 16, "\u94dc\u77ff");
        modernCopperLargeCount = FFDConfig.oreCount(config, "modernCopperLargeCount", 16, "\u6ef4\u6c34\u77f3\u6d1e\u7a74\u5927\u578b\u94dc\u77ff");
        modernEmeraldCount = FFDConfig.oreCount(config, "modernEmeraldCount", 100, "\u5c71\u5730\u7eff\u5b9d\u77f3\u77ff");
        modernTuffCount = FFDConfig.oreCount(config, "modernTuffCount", 2, "\u51dd\u7070\u5ca9\u56e2\u7c07");
        modernInfestedCount = FFDConfig.oreCount(config, "modernInfestedCount", 14, "\u5c71\u5730\u866b\u8680\u77f3\u6750");
        modernGraniteLowerCount = FFDConfig.oreCount(config, "modernGraniteLowerCount", 2, "\u4f4e\u5c42\u82b1\u5c97\u5ca9\u56e2\u7c07");
        modernGraniteUpperRarity = config.getInt("modernGraniteUpperRarity", CATEGORY_WORLDGEN, 6, 1, 100000, "\u9ad8\u5c42\u82b1\u5c97\u5ca9\u56e2\u7c07\u7684\u533a\u5757\u89e6\u53d1\u5206\u6bcd\uff1b26.3 \u9ed8\u8ba4\u503c\u4e3a 6\u3002");
        modernDioriteLowerCount = FFDConfig.oreCount(config, "modernDioriteLowerCount", 2, "\u4f4e\u5c42\u95ea\u957f\u5ca9\u56e2\u7c07");
        modernDioriteUpperRarity = config.getInt("modernDioriteUpperRarity", CATEGORY_WORLDGEN, 6, 1, 100000, "\u9ad8\u5c42\u95ea\u957f\u5ca9\u56e2\u7c07\u7684\u533a\u5757\u89e6\u53d1\u5206\u6bcd\uff1b26.3 \u9ed8\u8ba4\u503c\u4e3a 6\u3002");
        modernAndesiteLowerCount = FFDConfig.oreCount(config, "modernAndesiteLowerCount", 2, "\u4f4e\u5c42\u5b89\u5c71\u5ca9\u56e2\u7c07");
        modernAndesiteUpperRarity = config.getInt("modernAndesiteUpperRarity", CATEGORY_WORLDGEN, 6, 1, 100000, "\u9ad8\u5c42\u5b89\u5c71\u5ca9\u56e2\u7c07\u7684\u533a\u5757\u89e6\u53d1\u5206\u6bcd\uff1b26.3 \u9ed8\u8ba4\u503c\u4e3a 6\u3002");
        modernDirtCount = FFDConfig.oreCount(config, "modernDirtCount", 7, "\u5730\u4e0b\u6ce5\u571f\u56e2\u7c07");
        modernGravelCount = FFDConfig.oreCount(config, "modernGravelCount", 14, "\u5730\u4e0b\u6c99\u783e\u56e2\u7c07");
        glowSquidSpawnWeight = config.getInt("glowSquidSpawnWeight", CATEGORY_WORLDGEN, 10, 0, 1000, "\u8367\u5149\u9c7f\u9c7c\u751f\u6210\u6743\u91cd\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 10\u3002");
        glowSquidMinGroupSize = config.getInt("glowSquidMinGroupSize", CATEGORY_WORLDGEN, 4, 1, 64, "\u8367\u5149\u9c7f\u9c7c\u751f\u6210\u7fa4\u4f53\u7684\u6700\u5c0f\u6570\u91cf\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 4\u3002");
        glowSquidMaxGroupSize = config.getInt("glowSquidMaxGroupSize", CATEGORY_WORLDGEN, 6, 1, 64, "\u8367\u5149\u9c7f\u9c7c\u751f\u6210\u7fa4\u4f53\u7684\u6700\u5927\u6570\u91cf\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 6\u3002");
        glowSquidMaxGroupSize = Math.max(glowSquidMinGroupSize, glowSquidMaxGroupSize);
        glowSquidDepthBelowSeaLevel = config.getInt("glowSquidDepthBelowSeaLevel", CATEGORY_WORLDGEN, 33, 0, 255, "\u8367\u5149\u9c7f\u9c7c\u6700\u9ad8\u751f\u6210\u4f4d\u7f6e\u4f4e\u4e8e\u6d77\u5e73\u9762\u7684\u683c\u6570\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 33\u3002");
        phantomSpawnMinIntervalSeconds = config.getInt("phantomSpawnMinIntervalSeconds", CATEGORY_WORLDGEN, 60, 1, 3600, "\u5e7b\u7ffc\u751f\u6210\u5668\u4e24\u6b21\u68c0\u67e5\u4e4b\u95f4\u7684\u6700\u77ed\u79d2\u6570\uff0c26.3 \u9ed8\u8ba4\u4e3a 60 \u79d2\u3002");
        phantomSpawnMaxIntervalSeconds = config.getInt("phantomSpawnMaxIntervalSeconds", CATEGORY_WORLDGEN, 119, 1, 3600, "\u5e7b\u7ffc\u751f\u6210\u5668\u4e24\u6b21\u68c0\u67e5\u4e4b\u95f4\u7684\u6700\u957f\u79d2\u6570\uff0c26.3 \u9ed8\u8ba4\u4e3a 119 \u79d2\u3002");
        phantomInsomniaThresholdTicks = config.getInt("phantomInsomniaThresholdTicks", CATEGORY_WORLDGEN, 72000, 0, Integer.MAX_VALUE, "\u5e7b\u7ffc\u5f00\u59cb\u83b7\u5f97\u751f\u6210\u6982\u7387\u524d\u6240\u9700\u7684\u672a\u4f11\u606f\u65f6\u95f4\uff0c\u5355\u4f4d\u4e3a tick\uff1b26.3 \u9ed8\u8ba4\u4e3a 72000 tick\u3002");
        kelpColdNoiseRatio = config.getInt("kelpColdNoiseRatio", CATEGORY_WORLDGEN, 120, 0, 1000, "\u6d77\u5e26\u666e\u901a\u4e0e\u51b7\u6c34\u6d77\u6d0b\u566a\u58f0\u5bc6\u5ea6\u6bd4\u4f8b\uff0c1.13.2 \u9ed8\u8ba4\u4e3a 120\u3002");
        kelpWarmNoiseRatio = config.getInt("kelpWarmNoiseRatio", CATEGORY_WORLDGEN, 80, 0, 1000, "\u6d77\u5e26\u6e29\u6c34\u6d77\u6d0b\u566a\u58f0\u5bc6\u5ea6\u6bd4\u4f8b\uff0c1.13.2 \u9ed8\u8ba4\u4e3a 80\u3002");
        kelpNoiseScale = config.getInt("kelpNoiseScale", CATEGORY_WORLDGEN, 80, 1, 10000, "\u6d77\u5e26\u566a\u58f0\u91c7\u6837\u5c3a\u5ea6\uff0c1.13.2 \u9ed8\u8ba4\u4e3a 80\u3002");
        kelpWorldgenMaxBodyHeight = config.getInt("kelpWorldgenMaxBodyHeight", CATEGORY_WORLDGEN, 10, 0, 64, "\u6d77\u5e26\u4e16\u754c\u751f\u6210\u65f6\u690d\u682a\u4e2d\u6bb5\u7684\u6700\u5927\u9ad8\u5ea6\uff1b0 \u4ec5\u751f\u6210\u9876\u90e8\uff0c1.13.2 \u9ed8\u8ba4\u4e3a 10\u3002");
        kelpGrowthChance = config.getFloat("kelpGrowthChance", CATEGORY_GROWTH, 0.14f, 0.0f, 1.0f, "\u6d77\u5e26\u6bcf\u6b21\u968f\u673a\u523b\u751f\u957f\u7684\u6982\u7387\uff0c1.13.2 \u9ed8\u8ba4\u4e3a 0.14\u3002");
        seagrassWarmAttempts = FFDConfig.readSeagrassAttempts(config, "seagrassWarmAttempts", 80, "\u6696\u6c34\u6d77\u6d0b");
        seagrassNormalAttempts = FFDConfig.readSeagrassAttempts(config, "seagrassNormalAttempts", 48, "\u666e\u901a\u6d77\u6d0b");
        seagrassColdAttempts = FFDConfig.readSeagrassAttempts(config, "seagrassColdAttempts", 32, "\u51b7\u6c34\u6d77\u6d0b");
        seagrassRiverAttempts = FFDConfig.readSeagrassAttempts(config, "seagrassRiverAttempts", 48, "\u6cb3\u6d41");
        seagrassSwampAttempts = FFDConfig.readSeagrassAttempts(config, "seagrassSwampAttempts", 64, "\u6cbc\u6cfd");
        seagrassDeepWarmAttempts = FFDConfig.readSeagrassAttempts(config, "seagrassDeepWarmAttempts", 80, "\u6df1\u6696\u6c34\u6d77\u6d0b");
        seagrassDeepAttempts = FFDConfig.readSeagrassAttempts(config, "seagrassDeepAttempts", 48, "\u6df1\u6d77");
        seagrassDeepColdAttempts = FFDConfig.readSeagrassAttempts(config, "seagrassDeepColdAttempts", 40, "\u6df1\u51b7\u6c34\u6d77\u6d0b");
        seagrassWarmTallPercent = FFDConfig.readTallPercent(config, "seagrassWarmTallPercent", 30, "\u6696\u6c34\u6d77\u6d0b");
        seagrassNormalTallPercent = FFDConfig.readTallPercent(config, "seagrassNormalTallPercent", 30, "\u666e\u901a\u6d77\u6d0b");
        seagrassColdTallPercent = FFDConfig.readTallPercent(config, "seagrassColdTallPercent", 30, "\u51b7\u6c34\u6d77\u6d0b");
        seagrassRiverTallPercent = FFDConfig.readTallPercent(config, "seagrassRiverTallPercent", 40, "\u6cb3\u6d41");
        seagrassSwampTallPercent = FFDConfig.readTallPercent(config, "seagrassSwampTallPercent", 60, "\u6cbc\u6cfd");
        seagrassDeepWarmTallPercent = FFDConfig.readTallPercent(config, "seagrassDeepWarmTallPercent", 80, "\u6df1\u6696\u6c34\u6d77\u6d0b");
        seagrassDeepTallPercent = FFDConfig.readTallPercent(config, "seagrassDeepTallPercent", 80, "\u6df1\u6d77");
        seagrassDeepColdTallPercent = FFDConfig.readTallPercent(config, "seagrassDeepColdTallPercent", 80, "\u6df1\u51b7\u6c34\u6d77\u6d0b");
        seaPickleRarity = config.getInt("seaPickleRarity", CATEGORY_WORLDGEN, 16, 1, 10000, "\u6696\u6c34\u6d77\u6d0b\u4e2d\u6d77\u6ce1\u83dc\u533a\u5757\u751f\u6210\u89e6\u53d1\u6982\u7387\u7684\u5206\u6bcd\uff0c1.13.2 \u9ed8\u8ba4\u4e3a 16\u3002");
        seaPickleWorldgenAttempts = config.getInt("seaPickleWorldgenAttempts", CATEGORY_WORLDGEN, 20, 0, 1000, "\u6d77\u6ce1\u83dc\u89e6\u53d1\u751f\u6210\u540e\u8fdb\u884c\u7684\u653e\u7f6e\u5c1d\u8bd5\u6b21\u6570\uff0c1.13.2 \u9ed8\u8ba4\u4e3a 20\u3002");
        seaPickleWorldgenOffsetRadius = config.getInt("seaPickleWorldgenOffsetRadius", CATEGORY_WORLDGEN, 7, 0, 64, "\u6d77\u6ce1\u83dc\u751f\u6210\u70b9\u76f8\u5bf9\u533a\u5757\u5185\u57fa\u70b9\u7684\u4e09\u89d2\u5206\u5e03\u534a\u5f84\uff0c1.13.2 \u9ed8\u8ba4\u4e3a 7\u3002");
        seaPickleSpreadChanceRoll = config.getInt("seaPickleSpreadChanceRoll", CATEGORY_GROWTH, 6, 1, 1000, "\u6d77\u6ce1\u83dc\u4f7f\u7528\u9aa8\u7c89\u65f6\u6bcf\u4e2a\u5019\u9009\u4f4d\u7f6e\u6269\u6563\u6210\u529f\u6982\u7387\u7684\u5206\u6bcd\uff0c26.3 \u9ed8\u8ba4\u4e3a 6\u3002");
        coralReefNoiseRatio = config.getInt("coralReefNoiseRatio", CATEGORY_WORLDGEN, 20, 0, 1000, "\u6696\u6c34\u6d77\u6d0b\u73ca\u745a\u7901\u566a\u58f0\u5bc6\u5ea6\u6bd4\u4f8b\uff0c1.13.2 \u9ed8\u8ba4\u4e3a 20\u3002");
        coralReefNoiseScale = config.getInt("coralReefNoiseScale", CATEGORY_WORLDGEN, 400, 1, 10000, "\u6696\u6c34\u6d77\u6d0b\u73ca\u745a\u7901\u566a\u58f0\u91c7\u6837\u5c3a\u5ea6\uff0c1.13.2 \u9ed8\u8ba4\u4e3a 400\u3002");
        dolphinSpawnWeight = config.getInt("dolphinSpawnWeight", CATEGORY_WORLDGEN, 1, 0, 1000, "\u6d77\u8c5a\u5728\u666e\u901a\u6d77\u6d0b\u4e2d\u7684\u751f\u6210\u6743\u91cd\uff1b\u6696\u6c34\u4e0e\u6e29\u6c34\u6d77\u6d0b\u4f1a\u4f7f\u7528\u4e24\u500d\u6743\u91cd\uff0c1.13.2 \u9ed8\u8ba4\u4e3a 1\u3002");
        dolphinMinGroupSize = config.getInt("dolphinMinGroupSize", CATEGORY_WORLDGEN, 1, 1, 64, "\u6d77\u8c5a\u81ea\u7136\u751f\u6210\u7fa4\u4f53\u7684\u6700\u5c0f\u6570\u91cf\uff0c1.13.2 \u9ed8\u8ba4\u4e3a 1\u3002");
        dolphinMaxGroupSize = Math.max(dolphinMinGroupSize, config.getInt("dolphinMaxGroupSize", CATEGORY_WORLDGEN, 2, 1, 64, "\u6d77\u8c5a\u81ea\u7136\u751f\u6210\u7fa4\u4f53\u7684\u6700\u5927\u6570\u91cf\uff0c1.13.2 \u9ed8\u8ba4\u4e3a 2\u3002"));
        drownedOceanSpawnWeight = config.getInt("drownedOceanSpawnWeight", CATEGORY_WORLDGEN, 5, 0, 1000, "\u6eba\u5c38\u5728\u6d77\u6d0b\u7fa4\u7cfb\u602a\u7269\u751f\u6210\u8868\u4e2d\u7684\u6743\u91cd\uff0c26.3 \u9ed8\u8ba4\u4e3a 5\u3002");
        drownedRiverSpawnWeight = config.getInt("drownedRiverSpawnWeight", CATEGORY_WORLDGEN, 100, 0, 1000, "\u6eba\u5c38\u5728\u666e\u901a\u6cb3\u6d41\u7fa4\u7cfb\u602a\u7269\u751f\u6210\u8868\u4e2d\u7684\u6743\u91cd\uff0c26.3 \u9ed8\u8ba4\u4e3a 100\u3002");
        drownedFrozenRiverSpawnWeight = config.getInt("drownedFrozenRiverSpawnWeight", CATEGORY_WORLDGEN, 1, 0, 1000, "\u6eba\u5c38\u5728\u51bb\u6cb3\u7fa4\u7cfb\u602a\u7269\u751f\u6210\u8868\u4e2d\u7684\u6743\u91cd\uff0c26.3 \u9ed8\u8ba4\u4e3a 1\u3002");
        drownedDripstoneCaveSpawnWeight = config.getInt("drownedDripstoneCaveSpawnWeight", CATEGORY_WORLDGEN, 95, 0, 1000, "\u6eba\u5c38\u5728\u6ef4\u6c34\u77f3\u6d1e\u7a74\u672c\u5730\u602a\u7269\u751f\u6210\u8868\u4e2d\u7684\u6743\u91cd\uff0c26.3 \u9ed8\u8ba4\u4e3a 95\u3002");
        turtleSpawnWeight = config.getInt("turtleSpawnWeight", CATEGORY_WORLDGEN, 5, 0, 1000, "\u6d77\u9f9f\u5728\u6d77\u6ee9\u751f\u6210\u7684\u6743\u91cd\uff0c26.3 \u9ed8\u8ba4\u4e3a 5\u3002");
        turtleMinGroupSize = config.getInt("turtleMinGroupSize", CATEGORY_WORLDGEN, 2, 1, 64, "\u6d77\u9f9f\u751f\u6210\u7fa4\u4f53\u6700\u5c0f\u6570\u91cf\uff0c26.3 \u9ed8\u8ba4\u4e3a 2\u3002");
        turtleMaxGroupSize = config.getInt("turtleMaxGroupSize", CATEGORY_WORLDGEN, 5, 1, 64, "\u6d77\u9f9f\u751f\u6210\u7fa4\u4f53\u6700\u5927\u6570\u91cf\uff0c26.3 \u9ed8\u8ba4\u4e3a 5\u3002");
        turtleEggHatchChance = config.getFloat("turtleEggHatchChance", CATEGORY_GROWTH, 0.002f, 0.0f, 1.0f, "\u6d77\u9f9f\u86cb\u6bcf\u6b21\u968f\u673a\u523b\u63a8\u8fdb\u88c2\u7eb9\u7684\u6982\u7387\uff0c26.3 \u9ed8\u8ba4\u4e3a 0.002\u3002 ");
        axolotlSpawnCheckIntervalTicks = config.getInt("axolotlSpawnCheckIntervalTicks", CATEGORY_WORLDGEN, 400, 1, 72000, "\u7f8e\u897f\u8788\u81ea\u7136\u751f\u6210\u5668\u4e24\u6b21\u68c0\u67e5\u4e4b\u95f4\u7684 tick \u6570\uff1b\u9ed8\u8ba4 400\uff0c\u4e0e\u9ad8\u7248\u672c\u53cb\u597d\u751f\u7269\u751f\u6210\u8282\u594f\u4e00\u81f4\u3002");
        axolotlSpawnAttemptsPerPlayer = config.getInt("axolotlSpawnAttemptsPerPlayer", CATEGORY_WORLDGEN, 16, 0, 128, "\u6bcf\u540d\u73a9\u5bb6\u6bcf\u6b21\u7f8e\u897f\u8788\u751f\u6210\u68c0\u67e5\u9009\u62e9\u7e41\u8302\u6d1e\u7a74\u4f4d\u7f6e\u7684\u5c1d\u8bd5\u6b21\u6570\u3002\u9ed8\u8ba4 16\u3002");
        axolotlMinGroupSize = config.getInt("axolotlMinGroupSize", CATEGORY_WORLDGEN, 4, 1, 64, "\u7f8e\u897f\u8788\u81ea\u7136\u751f\u6210\u7fa4\u4f53\u7684\u6700\u5c0f\u6570\u91cf\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 4\u3002");
        axolotlMaxGroupSize = Math.max(axolotlMinGroupSize, config.getInt("axolotlMaxGroupSize", CATEGORY_WORLDGEN, 6, 1, 64, "\u7f8e\u897f\u8788\u81ea\u7136\u751f\u6210\u7fa4\u4f53\u7684\u6700\u5927\u6570\u91cf\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 6\u3002"));
        axolotlMobCap = config.getInt("axolotlMobCap", CATEGORY_WORLDGEN, 5, 0, 256, "\u6bcf 289 \u4e2a\u6709\u6548\u533a\u5757\u5141\u8bb8\u81ea\u7136\u5b58\u5728\u7684\u7f8e\u897f\u8788\u4e0a\u9650\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 5\uff1b\u4e0d\u5360\u7528 1.12 \u6c34\u751f\u751f\u7269\u4e0a\u9650\u3002");
        goatSpawnWeight = config.getInt("goatSpawnWeight", CATEGORY_WORLDGEN, 5, 0, 1000, "\u5c71\u7f8a\u5728\u73b0\u4ee3\u5c71\u5730\u7fa4\u7cfb\u4e2d\u7684\u751f\u6210\u6743\u91cd\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 5\u3002");
        goatMinGroupSize = config.getInt("goatMinGroupSize", CATEGORY_WORLDGEN, 1, 1, 64, "\u5c71\u7f8a\u81ea\u7136\u751f\u6210\u7fa4\u4f53\u7684\u6700\u5c0f\u6570\u91cf\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 1\u3002");
        goatMaxGroupSize = Math.max(goatMinGroupSize, config.getInt("goatMaxGroupSize", CATEGORY_WORLDGEN, 3, 1, 64, "\u5c71\u7f8a\u81ea\u7136\u751f\u6210\u7fa4\u4f53\u7684\u6700\u5927\u6570\u91cf\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 3\u3002"));
        legacyCherryGroveGeneration = config.getBoolean("legacyCherryGroveGeneration", CATEGORY_WORLDGEN, false, "\u5728\u975e\u6d1e\u7a74\u4e0e\u5c71\u5d16\u4e3b\u4e16\u754c\u7684\u9002\u5b9c\u5c71\u5730\u751f\u6210\u6a31\u82b1\u6811\u6797\u3002\u4fee\u6539\u540e\u91cd\u542f\u751f\u6548\u3002");
        legacyMangroveSwampGeneration = config.getBoolean("legacyMangroveSwampGeneration", CATEGORY_WORLDGEN, false, "\u5728\u666e\u901a\u4e3b\u4e16\u754c\u7684\u6e29\u6696\u6cbc\u6cfd\u533a\u57df\u751f\u6210\u7ea2\u6811\u6797\u6cbc\u6cfd\u3002\u4fee\u6539\u540e\u91cd\u542f\u751f\u6548\u3002");
        legacyTrailRuinsGeneration = config.getBoolean("legacyTrailRuinsGeneration", CATEGORY_WORLDGEN, false, "\u5728\u666e\u901a\u4e3b\u4e16\u754c\u7684\u9002\u5b9c\u7fa4\u7cfb\u751f\u6210\u53e4\u8ff9\u5e9f\u589f\u3002\u4fee\u6539\u540e\u91cd\u542f\u751f\u6548\u3002");
        beeNestAllowedLeaves = config.getStringList("beeNestAllowedLeaves", CATEGORY_WORLDGEN, (String[])DEFAULT_BEE_NEST_LEAVES.clone(), "\u5141\u8bb8\u751f\u6210\u5929\u7136\u8702\u5de2\u7684\u6811\u53f6\u3002\u652f\u6301 \u6a21\u7ec4ID:\u65b9\u5757ID\u3001\u6a21\u7ec4ID:\u65b9\u5757ID@metadata\u3001\u6a21\u7ec4ID:\u65b9\u5757ID[\u5c5e\u6027=\u503c,\u5c5e\u6027=\u503c]\u3002\u4fee\u6539\u540e\u91cd\u542f\u751f\u6548\u3002");
        beeNestPlainsChance = config.getFloat("beeNestPlainsChance", CATEGORY_WORLDGEN, 0.05f, 0.0f, 1.0f, "\u5e73\u539f\u548c\u5411\u65e5\u8475\u5e73\u539f\u4e2d\u6bcf\u68f5\u5408\u9002\u6811\u6728\u751f\u6210\u8702\u5de2\u7684\u6982\u7387\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 0.05\u3002");
        beeNestFlowerForestChance = config.getFloat("beeNestFlowerForestChance", CATEGORY_WORLDGEN, 0.02f, 0.0f, 1.0f, "\u7e41\u82b1\u68ee\u6797\u4e2d\u6bcf\u68f5\u5408\u9002\u6811\u6728\u751f\u6210\u8702\u5de2\u7684\u6982\u7387\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 0.02\u3002");
        beeNestForestChance = config.getFloat("beeNestForestChance", CATEGORY_WORLDGEN, 0.002f, 0.0f, 1.0f, "\u666e\u901a\u68ee\u6797\u4e2d\u6bcf\u68f5\u5408\u9002\u6811\u6728\u751f\u6210\u8702\u5de2\u7684\u6982\u7387\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 0.002\u3002");
        beeNestMinBees = config.getInt("beeNestMinBees", CATEGORY_WORLDGEN, 2, 0, 3, "\u81ea\u7136\u751f\u6210\u8702\u5de2\u521d\u59cb\u5bb9\u7eb3\u871c\u8702\u7684\u6700\u5c0f\u6570\u91cf\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 2\u3002");
        beeNestMaxBees = Math.max(beeNestMinBees, config.getInt("beeNestMaxBees", CATEGORY_WORLDGEN, 3, 0, 3, "\u81ea\u7136\u751f\u6210\u8702\u5de2\u521d\u59cb\u5bb9\u7eb3\u871c\u8702\u7684\u6700\u5927\u6570\u91cf\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 3\u3002"));
        lushCaveMinY = config.getInt("lushCaveMinY", CATEGORY_WORLDGEN, 8, 0, 255, "\u7e41\u8302\u6d1e\u7a74\u4e3b\u751f\u6210\u5e26\u7684\u6700\u4f4e Y \u5750\u6807\u30021.12 \u65e0\u8d1f\u9ad8\u5ea6\uff0c\u9ed8\u8ba4\u91c7\u7528 Y=8-55\u3002\u786b\u78fa\u6cc9\u4e0d\u5728\u672c\u9879\u76ee\u79fb\u690d\u8303\u56f4\u5185\u3002");
        lushCaveMaxY = Math.max(lushCaveMinY, config.getInt("lushCaveMaxY", CATEGORY_WORLDGEN, 55, 0, 255, "\u7e41\u8302\u6d1e\u7a74\u4e3b\u751f\u6210\u5e26\u7684\u6700\u9ad8 Y \u5750\u6807\u30021.12 \u65e0\u8d1f\u9ad8\u5ea6\uff0c\u9ed8\u8ba4\u91c7\u7528 Y=8-55\u3002"));
        lushCaveRegionRarity = config.getInt("lushCaveRegionRarity", CATEGORY_WORLDGEN, 24, 1, 10000, "\u6bcf\u4e2a 6x6 \u533a\u5757\u5019\u9009\u533a\u57df\u751f\u6210\u7e41\u8302\u6d1e\u7a74\u7f51\u7edc\u7684\u89e6\u53d1\u5206\u6bcd\uff0c\u9ed8\u8ba4 1/24\u3002");
        lushCaveCavernsPerRegion = config.getInt("lushCaveCavernsPerRegion", CATEGORY_WORLDGEN, 1, 1, 16, "\u6bcf\u4e2a\u547d\u4e2d\u7684 6x6 \u533a\u5757\u5019\u9009\u533a\u57df\u751f\u6210\u7684\u72ec\u7acb\u8fde\u901a\u6d1e\u7a74\u7f51\u7edc\u6570\u91cf\u3002");
        lushCaveMinRadius = config.getInt("lushCaveMinRadius", CATEGORY_WORLDGEN, 10, 2, 64, "\u7e41\u8302\u6d1e\u7a74\u6d1e\u5ba4\u7684\u6700\u5c0f\u6c34\u5e73\u534a\u5f84\u3002");
        lushCaveMaxRadius = Math.max(lushCaveMinRadius, config.getInt("lushCaveMaxRadius", CATEGORY_WORLDGEN, 18, 2, 64, "\u7e41\u8302\u6d1e\u7a74\u6d1e\u5ba4\u7684\u6700\u5927\u6c34\u5e73\u534a\u5f84\u3002"));
        lushCaveMinVerticalRadius = config.getInt("lushCaveMinVerticalRadius", CATEGORY_WORLDGEN, 8, 2, 32, "\u7e41\u8302\u6d1e\u7a74\u6d1e\u5ba4\u7684\u6700\u5c0f\u5782\u76f4\u534a\u5f84\u3002");
        lushCaveMaxVerticalRadius = Math.max(lushCaveMinVerticalRadius, config.getInt("lushCaveMaxVerticalRadius", CATEGORY_WORLDGEN, 14, 2, 32, "\u7e41\u8302\u6d1e\u7a74\u6d1e\u5ba4\u7684\u6700\u5927\u5782\u76f4\u534a\u5f84\u3002"));
        lushCaveMinRegionRadius = config.getInt("lushCaveMinRegionRadius", CATEGORY_WORLDGEN, 48, 16, 128, "\u7e41\u8302\u6d1e\u7a74\u5730\u4e0b\u7fa4\u7cfb\u533a\u57df\u7684\u6700\u5c0f\u6c34\u5e73\u534a\u5f84\u3002\u533a\u57df\u5185\u5df2\u6709\u7684\u539f\u7248\u6d1e\u7a74\u4e5f\u4f1a\u83b7\u5f97\u7e41\u8302\u88c5\u9970\u3002");
        lushCaveMaxRegionRadius = Math.max(lushCaveMinRegionRadius, config.getInt("lushCaveMaxRegionRadius", CATEGORY_WORLDGEN, 72, 16, 128, "\u7e41\u8302\u6d1e\u7a74\u5730\u4e0b\u7fa4\u7cfb\u533a\u57df\u7684\u6700\u5927\u6c34\u5e73\u534a\u5f84\u3002"));
        lushCaveMinBranches = config.getInt("lushCaveMinBranches", CATEGORY_WORLDGEN, 4, 1, 16, "\u6bcf\u4e2a\u7e41\u8302\u6d1e\u7a74\u533a\u57df\u7684\u6700\u5c11\u8fde\u901a\u5206\u652f\u6570\u3002");
        lushCaveMaxBranches = Math.max(lushCaveMinBranches, config.getInt("lushCaveMaxBranches", CATEGORY_WORLDGEN, 7, 1, 16, "\u6bcf\u4e2a\u7e41\u8302\u6d1e\u7a74\u533a\u57df\u7684\u6700\u591a\u8fde\u901a\u5206\u652f\u6570\u3002"));
        lushCaveMinBranchLength = config.getInt("lushCaveMinBranchLength", CATEGORY_WORLDGEN, 28, 8, 128, "\u7e41\u8302\u6d1e\u7a74\u8fde\u901a\u5206\u652f\u7684\u6700\u5c0f\u6c34\u5e73\u957f\u5ea6\u3002");
        lushCaveMaxBranchLength = Math.max(lushCaveMinBranchLength, config.getInt("lushCaveMaxBranchLength", CATEGORY_WORLDGEN, 52, 8, 128, "\u7e41\u8302\u6d1e\u7a74\u8fde\u901a\u5206\u652f\u7684\u6700\u5927\u6c34\u5e73\u957f\u5ea6\u3002"));
        lushCaveMinTunnelRadius = config.getInt("lushCaveMinTunnelRadius", CATEGORY_WORLDGEN, 3, 2, 16, "\u7e41\u8302\u6d1e\u7a74\u5206\u652f\u901a\u9053\u7684\u6700\u5c0f\u534a\u5f84\u3002");
        lushCaveMaxTunnelRadius = Math.max(lushCaveMinTunnelRadius, config.getInt("lushCaveMaxTunnelRadius", CATEGORY_WORLDGEN, 6, 2, 16, "\u7e41\u8302\u6d1e\u7a74\u5206\u652f\u901a\u9053\u7684\u6700\u5927\u534a\u5f84\u3002"));
        lushCaveWaterPoolChance = config.getInt("lushCaveWaterPoolChance", CATEGORY_WORLDGEN, 50, 0, 100, "\u7e41\u8302\u6d1e\u7a74\u9ecf\u571f\u6591\u5757\u751f\u6210\u6d45\u6c34\u6c60\u7684\u767e\u5206\u6bd4\u300226.3 \u5bf9\u5e94\u7279\u5f81\u4ee5\u7b49\u6982\u7387\u9009\u62e9\u6709\u6c34\u6216\u65e0\u6c34\u7248\u672c\u3002");
        lushCaveMossFloorAttempts = config.getInt("lushCaveMossFloorAttempts", CATEGORY_WORLDGEN, 125, 0, 1000, "\u6bcf\u4e2a\u7e41\u8302\u6d1e\u7a74\u751f\u6210\u533a\u57df\u7684\u5730\u9762\u82d4\u85d3\u88c5\u9970\u5c1d\u8bd5\u6b21\u6570\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 125\u3002");
        lushCaveMossCeilingAttempts = config.getInt("lushCaveMossCeilingAttempts", CATEGORY_WORLDGEN, 125, 0, 1000, "\u6bcf\u4e2a\u7e41\u8302\u6d1e\u7a74\u751f\u6210\u533a\u57df\u7684\u9876\u90e8\u82d4\u85d3\u88c5\u9970\u5c1d\u8bd5\u6b21\u6570\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 125\u3002");
        lushCaveTallGrassNoiseThreshold = config.getFloat("lushCaveTallGrassNoiseThreshold", CATEGORY_WORLDGEN, -0.8f, -1.0f, 1.0f, "\u7e41\u8302\u6d1e\u7a74\u5730\u8868\u9ad8\u8349\u6591\u5757\u7684\u7fa4\u7cfb\u4fe1\u606f\u566a\u58f0\u9608\u503c\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a -0.8\uff1b\u4f4e\u4e8e\u9608\u503c\u65f6\u4e0d\u751f\u6210\u3002");
        lushCaveTallGrassAboveNoiseCount = config.getInt("lushCaveTallGrassAboveNoiseCount", CATEGORY_WORLDGEN, 7, 0, 256, "\u566a\u58f0\u8fbe\u5230\u9608\u503c\u65f6\uff0c\u6bcf\u4e2a\u6e90\u533a\u5757\u7684\u9ad8\u8349\u6591\u5757\u5019\u9009\u6b21\u6570\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 7\u3002");
        lushCaveTallGrassRarity = config.getInt("lushCaveTallGrassRarity", CATEGORY_WORLDGEN, 32, 1, 10000, "\u6bcf\u4e2a\u9ad8\u8349\u6591\u5757\u5019\u9009\u901a\u8fc7\u7a00\u6709\u5ea6\u7b5b\u9009\u7684\u5206\u6bcd\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 32\u3002");
        lushCaveTallGrassPatchAttempts = config.getInt("lushCaveTallGrassPatchAttempts", CATEGORY_WORLDGEN, 96, 0, 4000, "\u6bcf\u4e2a\u7e41\u8302\u6d1e\u7a74\u5730\u8868\u9ad8\u8349\u6591\u5757\u7684\u653e\u7f6e\u5c1d\u8bd5\u6b21\u6570\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 96\u3002");
        lushCaveTallGrassHorizontalOffset = config.getInt("lushCaveTallGrassHorizontalOffset", CATEGORY_WORLDGEN, 7, 0, 64, "\u7e41\u8302\u6d1e\u7a74\u5730\u8868\u9ad8\u8349\u6591\u5757\u7684\u4e09\u89d2\u5206\u5e03\u6c34\u5e73\u504f\u79fb\u534a\u5f84\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 7\u3002");
        lushCaveTallGrassVerticalOffset = config.getInt("lushCaveTallGrassVerticalOffset", CATEGORY_WORLDGEN, 3, 0, 32, "\u7e41\u8302\u6d1e\u7a74\u5730\u8868\u9ad8\u8349\u6591\u5757\u7684\u4e09\u89d2\u5206\u5e03\u5782\u76f4\u504f\u79fb\u534a\u5f84\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 3\u3002");
        lushCaveMossPatchMinRadius = config.getInt("lushCaveMossPatchMinRadius", CATEGORY_WORLDGEN, 4, 1, 32, "\u7e41\u8302\u6d1e\u7a74\u82d4\u85d3\u6591\u5757\u7684\u6700\u5c0f\u57fa\u7840\u534a\u5f84\uff0c26.3 \u9ed8\u8ba4\u8303\u56f4\u4e3a 4-7\uff0c\u5b9e\u9645\u751f\u6210\u65f6\u518d\u52a0 1\u3002");
        lushCaveMossPatchMaxRadius = Math.max(lushCaveMossPatchMinRadius, config.getInt("lushCaveMossPatchMaxRadius", CATEGORY_WORLDGEN, 7, 1, 32, "\u7e41\u8302\u6d1e\u7a74\u82d4\u85d3\u6591\u5757\u7684\u6700\u5927\u57fa\u7840\u534a\u5f84\uff0c26.3 \u9ed8\u8ba4\u8303\u56f4\u4e3a 4-7\uff0c\u5b9e\u9645\u751f\u6210\u65f6\u518d\u52a0 1\u3002"));
        lushCaveMossPatchVerticalRange = config.getInt("lushCaveMossPatchVerticalRange", CATEGORY_WORLDGEN, 5, 1, 32, "\u82d4\u85d3\u6591\u5757\u9010\u5217\u5bfb\u627e\u6d1e\u7a74\u8868\u9762\u7684\u5782\u76f4\u8303\u56f4\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 5\u3002");
        lushCaveMossCeilingMinDepth = config.getInt("lushCaveMossCeilingMinDepth", CATEGORY_WORLDGEN, 1, 1, 16, "\u9876\u90e8\u82d4\u85d3\u6591\u5757\u7684\u6700\u5c0f\u66ff\u6362\u6df1\u5ea6\uff0c26.3 \u9ed8\u8ba4\u8303\u56f4\u4e3a 1-2\u3002");
        lushCaveMossCeilingMaxDepth = Math.max(lushCaveMossCeilingMinDepth, config.getInt("lushCaveMossCeilingMaxDepth", CATEGORY_WORLDGEN, 2, 1, 16, "\u9876\u90e8\u82d4\u85d3\u6591\u5757\u7684\u6700\u5927\u66ff\u6362\u6df1\u5ea6\uff0c26.3 \u9ed8\u8ba4\u8303\u56f4\u4e3a 1-2\u3002"));
        lushCaveMossEdgeColumnChance = config.getFloat("lushCaveMossEdgeColumnChance", CATEGORY_WORLDGEN, 0.3f, 0.0f, 1.0f, "\u82d4\u85d3\u6591\u5757\u975e\u89d2\u843d\u8fb9\u7f18\u5217\u7684\u4fdd\u7559\u6982\u7387\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 0.3\u3002");
        lushCaveMossFloorVegetationChance = config.getFloat("lushCaveMossFloorVegetationChance", CATEGORY_WORLDGEN, 0.8f, 0.0f, 1.0f, "\u5730\u9762\u82d4\u85d3\u8868\u9762\u751f\u6210\u690d\u88ab\u7684\u6982\u7387\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 0.8\u3002");
        lushCaveMossCeilingVineChance = config.getFloat("lushCaveMossCeilingVineChance", CATEGORY_WORLDGEN, 0.08f, 0.0f, 1.0f, "\u9876\u90e8\u82d4\u85d3\u8868\u9762\u751f\u6210\u6d1e\u7a74\u85e4\u8513\u7684\u6982\u7387\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 0.08\u3002");
        lushCaveClayAttempts = config.getInt("lushCaveClayAttempts", CATEGORY_WORLDGEN, 62, 0, 1000, "\u6bcf\u4e2a\u7e41\u8302\u6d1e\u7a74\u751f\u6210\u533a\u57df\u7684\u9ecf\u571f\u4e0e\u5782\u6ef4\u53f6\u6591\u5757\u5c1d\u8bd5\u6b21\u6570\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 62\u3002");
        lushCaveVineAttempts = config.getInt("lushCaveVineAttempts", CATEGORY_WORLDGEN, 188, 0, 1000, "\u6bcf\u4e2a\u7e41\u8302\u6d1e\u7a74\u751f\u6210\u533a\u57df\u7684\u6d1e\u7a74\u85e4\u8513\u88c5\u9970\u5c1d\u8bd5\u6b21\u6570\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 188\u3002");
        lushCaveSporeBlossomAttempts = config.getInt("lushCaveSporeBlossomAttempts", CATEGORY_WORLDGEN, 25, 0, 1000, "\u6bcf\u4e2a\u7e41\u8302\u6d1e\u7a74\u751f\u6210\u533a\u57df\u7684\u5b62\u5b50\u82b1\u88c5\u9970\u5c1d\u8bd5\u6b21\u6570\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 25\u3002");
        lushCaveGlowLichenMinAttempts = config.getInt("lushCaveGlowLichenMinAttempts", CATEGORY_WORLDGEN, 104, 0, 4000, "\u6bcf\u4e2a\u7e41\u8302\u6d1e\u7a74\u533a\u5757\u7684\u53d1\u5149\u5730\u8863\u6700\u5c11\u5c1d\u8bd5\u6b21\u6570\uff0c26.3 \u9ed8\u8ba4\u8303\u56f4\u4e3a 104-157\u3002");
        lushCaveGlowLichenMaxAttempts = Math.max(lushCaveGlowLichenMinAttempts, config.getInt("lushCaveGlowLichenMaxAttempts", CATEGORY_WORLDGEN, 157, 0, 4000, "\u6bcf\u4e2a\u7e41\u8302\u6d1e\u7a74\u533a\u5757\u7684\u53d1\u5149\u5730\u8863\u6700\u591a\u5c1d\u8bd5\u6b21\u6570\uff0c26.3 \u9ed8\u8ba4\u8303\u56f4\u4e3a 104-157\u3002"));
        lushCaveGlowLichenSearchRange = config.getInt("lushCaveGlowLichenSearchRange", CATEGORY_WORLDGEN, 20, 1, 64, "\u53d1\u5149\u5730\u8863\u7279\u5f81\u5bfb\u627e\u53ef\u9644\u7740\u4f4d\u7f6e\u7684\u6700\u5927\u8ddd\u79bb\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 20\u3002");
        lushCaveGlowLichenSpreadChance = config.getFloat("lushCaveGlowLichenSpreadChance", CATEGORY_WORLDGEN, 0.5f, 0.0f, 1.0f, "\u81ea\u7136\u751f\u6210\u7684\u53d1\u5149\u5730\u8863\u989d\u5916\u6269\u6563\u4e00\u6b21\u7684\u6982\u7387\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 0.5\u3002");
        lushCaveClassicVineAttempts = config.getInt("lushCaveClassicVineAttempts", CATEGORY_WORLDGEN, 256, 0, 4000, "\u6bcf\u4e2a\u7e41\u8302\u6d1e\u7a74\u533a\u5757\u7684\u666e\u901a\u85e4\u8513\u5c1d\u8bd5\u6b21\u6570\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 256\u3002");
        lushCaveAzaleaTreeMin = config.getInt("lushCaveAzaleaTreeMin", CATEGORY_WORLDGEN, 1, 0, 64, "\u6bcf\u4e2a\u7e41\u8302\u6d1e\u7a74\u751f\u6210\u533a\u57df\u7684\u675c\u9e43\u6811\u6700\u5c11\u5c1d\u8bd5\u6b21\u6570\uff0c26.3 \u9ed8\u8ba4\u8303\u56f4\u4e3a 1-2\u3002");
        lushCaveAzaleaTreeMax = Math.max(lushCaveAzaleaTreeMin, config.getInt("lushCaveAzaleaTreeMax", CATEGORY_WORLDGEN, 2, 0, 64, "\u6bcf\u4e2a\u7e41\u8302\u6d1e\u7a74\u751f\u6210\u533a\u57df\u7684\u675c\u9e43\u6811\u6700\u591a\u5c1d\u8bd5\u6b21\u6570\uff0c26.3 \u9ed8\u8ba4\u8303\u56f4\u4e3a 1-2\u3002"));
        lushCaveRootColumnMaxHeight = config.getInt("lushCaveRootColumnMaxHeight", CATEGORY_WORLDGEN, 100, 1, 255, "\u7f20\u6839\u675c\u9e43\u6811\u4ece\u6d1e\u7a74\u9876\u90e8\u5411\u4e0a\u5bfb\u627e\u6811\u6728\u843d\u70b9\u7684\u6700\u5927\u9ad8\u5ea6\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 100\u3002");
        lushCaveRootPlacementAttempts = config.getInt("lushCaveRootPlacementAttempts", CATEGORY_WORLDGEN, 20, 1, 256, "\u7f20\u6839\u6ce5\u571f\u5728\u6839\u7cfb\u6bcf\u4e00\u5c42\u7684\u653e\u7f6e\u5c1d\u8bd5\u6b21\u6570\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 20\u3002");
        lushCaveRootRadius = config.getInt("lushCaveRootRadius", CATEGORY_WORLDGEN, 3, 1, 64, "\u7f20\u6839\u6ce5\u571f\u56f4\u7ed5\u6839\u7cfb\u4e2d\u5fc3\u7684\u968f\u673a\u5206\u5e03\u534a\u5f84\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 3\u3002");
        lushCaveHangingRootPlacementAttempts = config.getInt("lushCaveHangingRootPlacementAttempts", CATEGORY_WORLDGEN, 20, 1, 256, "\u6bcf\u5957\u6839\u7cfb\u5728\u6d1e\u7a74\u4fa7\u653e\u7f6e\u5782\u6839\u7684\u5c1d\u8bd5\u6b21\u6570\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 20\u3002");
        lushCaveHangingRootRadius = config.getInt("lushCaveHangingRootRadius", CATEGORY_WORLDGEN, 3, 1, 64, "\u5782\u6839\u56f4\u7ed5\u6d1e\u7a74\u4fa7\u6839\u7cfb\u8d77\u70b9\u7684\u968f\u673a\u5206\u5e03\u534a\u5f84\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 3\u3002");
        lushCaveHangingRootsVerticalSpan = config.getInt("lushCaveHangingRootsVerticalSpan", CATEGORY_WORLDGEN, 2, 1, 16, "\u5782\u6839\u56f4\u7ed5\u6d1e\u7a74\u4fa7\u6839\u7cfb\u8d77\u70b9\u7684\u5782\u76f4\u968f\u673a\u8de8\u5ea6\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 2\u3002");
        lushCaveRequiredVerticalSpaceForTree = config.getInt("lushCaveRequiredVerticalSpaceForTree", CATEGORY_WORLDGEN, 3, 1, 64, "\u7f20\u6839\u675c\u9e43\u6811\u5019\u9009\u843d\u70b9\u5fc5\u987b\u5177\u5907\u7684\u5782\u76f4\u7a7a\u95f4\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 3\u3002");
        lushCaveAllowedVerticalWaterForTree = config.getInt("lushCaveAllowedVerticalWaterForTree", CATEGORY_WORLDGEN, 2, 1, 64, "\u7f20\u6839\u675c\u9e43\u6811\u5019\u9009\u843d\u70b9\u5141\u8bb8\u7684\u5782\u76f4\u6c34\u5c42\u9ad8\u5ea6\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 2\u3002");
        lushCaveClayPatchMinRadius = config.getInt("lushCaveClayPatchMinRadius", CATEGORY_WORLDGEN, 4, 1, 32, "\u7e41\u8302\u6d1e\u7a74\u9ecf\u571f\u6591\u5757\u7684\u6700\u5c0f\u6c34\u5e73\u534a\u5f84\uff0c26.3 \u9ed8\u8ba4\u8303\u56f4\u4e3a 4-7\u3002");
        lushCaveClayPatchMaxRadius = Math.max(lushCaveClayPatchMinRadius, config.getInt("lushCaveClayPatchMaxRadius", CATEGORY_WORLDGEN, 7, 1, 32, "\u7e41\u8302\u6d1e\u7a74\u9ecf\u571f\u6591\u5757\u7684\u6700\u5927\u6c34\u5e73\u534a\u5f84\uff0c26.3 \u9ed8\u8ba4\u8303\u56f4\u4e3a 4-7\u3002"));
        lushCaveClayPatchDepth = config.getInt("lushCaveClayPatchDepth", CATEGORY_WORLDGEN, 3, 1, 16, "\u7e41\u8302\u6d1e\u7a74\u9ecf\u571f\u6591\u5757\u7684\u5411\u4e0b\u8986\u76d6\u6df1\u5ea6\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 3\u3002");
        lushCaveDryClayVerticalRange = config.getInt("lushCaveDryClayVerticalRange", CATEGORY_WORLDGEN, 2, 1, 32, "\u65e0\u6c34\u9ecf\u571f\u6591\u5757\u9010\u5217\u5bfb\u627e\u6d1e\u7a74\u5730\u9762\u7684\u5782\u76f4\u8303\u56f4\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 2\u3002");
        lushCaveWaterClayVerticalRange = config.getInt("lushCaveWaterClayVerticalRange", CATEGORY_WORLDGEN, 5, 1, 32, "\u542b\u6c34\u9ecf\u571f\u6c60\u9010\u5217\u5bfb\u627e\u6d1e\u7a74\u5730\u9762\u7684\u5782\u76f4\u8303\u56f4\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 5\u3002");
        lushCaveClayExtraBottomChance = config.getFloat("lushCaveClayExtraBottomChance", CATEGORY_WORLDGEN, 0.8f, 0.0f, 1.0f, "\u9ecf\u571f\u6591\u5757\u989d\u5916\u5411\u4e0b\u66ff\u6362\u4e00\u5c42\u7684\u6982\u7387\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 0.8\u3002");
        lushCaveClayEdgeColumnChance = config.getFloat("lushCaveClayEdgeColumnChance", CATEGORY_WORLDGEN, 0.7f, 0.0f, 1.0f, "\u9ecf\u571f\u6591\u5757\u975e\u89d2\u843d\u8fb9\u7f18\u5217\u7684\u4fdd\u7559\u6982\u7387\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 0.7\u3002");
        lushCaveDryDripleafChance = config.getInt("lushCaveDryDripleafChance", CATEGORY_WORLDGEN, 5, 0, 100, "\u65e0\u6c34\u9ecf\u571f\u6591\u5757\u4e2d\u6bcf\u4e2a\u5019\u9009\u4f4d\u7f6e\u751f\u6210\u5782\u6ef4\u53f6\u7684\u767e\u5206\u6bd4\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 5\u3002");
        lushCaveWaterDripleafChance = config.getInt("lushCaveWaterDripleafChance", CATEGORY_WORLDGEN, 10, 0, 100, "\u6d45\u6c34\u9ecf\u571f\u6591\u5757\u4e2d\u6bcf\u4e2a\u5019\u9009\u4f4d\u7f6e\u751f\u6210\u5782\u6ef4\u53f6\u7684\u767e\u5206\u6bd4\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 10\u3002");
        glowLichenSurfaceOffset = config.getInt("glowLichenSurfaceOffset", CATEGORY_WORLDGEN, 13, 0, 255, "\u53d1\u5149\u5730\u8863\u5019\u9009\u4f4d\u7f6e\u5fc5\u987b\u4f4e\u4e8e\u5f53\u5730\u6d77\u5e8a\u6216\u5730\u8868\u7684\u6700\u5c0f\u683c\u6570\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 13\u3002");
        dripstoneLargeMinAttempts = config.getInt("dripstoneLargeMinAttempts", CATEGORY_WORLDGEN, 10, 0, 4000, "\u6bcf\u4e2a\u6ef4\u6c34\u77f3\u6d1e\u7a74\u533a\u5757\u751f\u6210\u5927\u578b\u6ef4\u6c34\u77f3\u7684\u6700\u5c11\u5c1d\u8bd5\u6b21\u6570\uff0c26.3 \u9ed8\u8ba4\u8303\u56f4\u4e3a 10-48\u3002");
        dripstoneLargeMaxAttempts = Math.max(dripstoneLargeMinAttempts, config.getInt("dripstoneLargeMaxAttempts", CATEGORY_WORLDGEN, 48, 0, 4000, "\u6bcf\u4e2a\u6ef4\u6c34\u77f3\u6d1e\u7a74\u533a\u5757\u751f\u6210\u5927\u578b\u6ef4\u6c34\u77f3\u7684\u6700\u591a\u5c1d\u8bd5\u6b21\u6570\uff0c26.3 \u9ed8\u8ba4\u8303\u56f4\u4e3a 10-48\u3002"));
        dripstoneClusterMinAttempts = config.getInt("dripstoneClusterMinAttempts", CATEGORY_WORLDGEN, 48, 0, 4000, "\u6bcf\u4e2a\u6ef4\u6c34\u77f3\u6d1e\u7a74\u533a\u5757\u751f\u6210\u6ef4\u6c34\u77f3\u7c07\u7684\u6700\u5c11\u5c1d\u8bd5\u6b21\u6570\uff0c26.3 \u9ed8\u8ba4\u8303\u56f4\u4e3a 48-96\u3002");
        dripstoneClusterMaxAttempts = Math.max(dripstoneClusterMinAttempts, config.getInt("dripstoneClusterMaxAttempts", CATEGORY_WORLDGEN, 96, 0, 4000, "\u6bcf\u4e2a\u6ef4\u6c34\u77f3\u6d1e\u7a74\u533a\u5757\u751f\u6210\u6ef4\u6c34\u77f3\u7c07\u7684\u6700\u591a\u5c1d\u8bd5\u6b21\u6570\uff0c26.3 \u9ed8\u8ba4\u8303\u56f4\u4e3a 48-96\u3002"));
        dripstonePointedMinAttempts = config.getInt("dripstonePointedMinAttempts", CATEGORY_WORLDGEN, 192, 0, 4000, "\u6bcf\u4e2a\u6ef4\u6c34\u77f3\u6d1e\u7a74\u533a\u5757\u751f\u6210\u96f6\u6563\u6ef4\u6c34\u77f3\u9525\u7684\u6700\u5c11\u5c1d\u8bd5\u6b21\u6570\uff0c26.3 \u9ed8\u8ba4\u8303\u56f4\u4e3a 192-256\u3002");
        dripstonePointedMaxAttempts = Math.max(dripstonePointedMinAttempts, config.getInt("dripstonePointedMaxAttempts", CATEGORY_WORLDGEN, 256, 0, 4000, "\u6bcf\u4e2a\u6ef4\u6c34\u77f3\u6d1e\u7a74\u533a\u5757\u751f\u6210\u96f6\u6563\u6ef4\u6c34\u77f3\u9525\u7684\u6700\u591a\u5c1d\u8bd5\u6b21\u6570\uff0c26.3 \u9ed8\u8ba4\u8303\u56f4\u4e3a 192-256\u3002"));
        modernNetherGenerationMode = FeatureMode.parse(config.getString("modernNetherGenerationMode", CATEGORY_WORLDGEN, "AUTO", "\u73b0\u4ee3\u4e0b\u754c\u751f\u6210\uff1aENABLED \u4f7f\u7528\u73b0\u4ee3\u751f\u6210\u5668\uff1bDISABLED \u4f7f\u7528\u539f\u751f\u6210\u5668\uff1bAUTO \u4e3a\u65b0\u4e0b\u754c\u91c7\u7528\u73b0\u4ee3\u751f\u6210\u5668\uff0c\u5e76\u4e0e\u5df2\u6709\u4e0b\u754c\u533a\u5757\u548c\u4e0b\u754c API \u751f\u6210\u5668\u8854\u63a5\u3002", new String[]{"ENABLED", "DISABLED", "AUTO"}), FeatureMode.AUTO);
        netherForestBiomeNoiseScale = config.getInt("netherForestBiomeNoiseScale", CATEGORY_WORLDGEN, 192, 32, 4096, "\u539f\u4e0b\u754c\u751f\u6210\u5668\u7684\u7eef\u7ea2\u68ee\u6797\u4e0e\u8be1\u5f02\u68ee\u6797\u533a\u57df\u566a\u58f0\u6c34\u5e73\u5c3a\u5ea6\u3002");
        netherForestBiomeThreshold = config.getFloat("netherForestBiomeThreshold", CATEGORY_WORLDGEN, 0.2f, 0.0f, 1.0f, "\u533a\u57df\u566a\u58f0\u8fbe\u5230\u6b64\u9608\u503c\u65f6\u751f\u6210\u7eef\u7ea2\u6216\u8be1\u5f02\u68ee\u6797\u3002\u6570\u503c\u8d8a\u5c0f\uff0c\u4e24\u79cd\u68ee\u6797\u8d8a\u5e38\u89c1\u3002");
        crimsonForestVegetationAttempts = config.getInt("crimsonForestVegetationAttempts", CATEGORY_WORLDGEN, 6, 0, 1000, "\u6bcf\u4e2a\u7eef\u7ea2\u68ee\u6797\u6d1e\u7a74\u5c42\u7684\u690d\u88ab\u7279\u5f81\u5c1d\u8bd5\u6b21\u6570\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 6\u3002");
        crimsonFungiAttempts = config.getInt("crimsonFungiAttempts", CATEGORY_WORLDGEN, 8, 0, 1000, "\u6bcf\u4e2a\u7eef\u7ea2\u68ee\u6797\u6d1e\u7a74\u5c42\u7684\u5de8\u578b\u83cc\u7279\u5f81\u5c1d\u8bd5\u6b21\u6570\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 8\u3002");
        warpedForestVegetationAttempts = config.getInt("warpedForestVegetationAttempts", CATEGORY_WORLDGEN, 5, 0, 1000, "\u6bcf\u4e2a\u8be1\u5f02\u68ee\u6797\u6d1e\u7a74\u5c42\u7684\u690d\u88ab\u7279\u5f81\u5c1d\u8bd5\u6b21\u6570\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 5\u3002");
        warpedFungiAttempts = config.getInt("warpedFungiAttempts", CATEGORY_WORLDGEN, 8, 0, 1000, "\u6bcf\u4e2a\u8be1\u5f02\u68ee\u6797\u6d1e\u7a74\u5c42\u7684\u5de8\u578b\u83cc\u7279\u5f81\u5c1d\u8bd5\u6b21\u6570\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 8\u3002");
        netherSproutsAttempts = config.getInt("netherSproutsAttempts", CATEGORY_WORLDGEN, 4, 0, 1000, "\u6bcf\u4e2a\u8be1\u5f02\u68ee\u6797\u6d1e\u7a74\u5c42\u7684\u4e0b\u754c\u82d7\u7279\u5f81\u5c1d\u8bd5\u6b21\u6570\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 4\u3002");
        netherHugeFungusChanceRoll = config.getInt("netherHugeFungusChanceRoll", CATEGORY_WORLDGEN, 1, 1, 1000, "\u83cc\u7c7b\u751f\u6210\u5c1d\u8bd5\u6267\u884c\u5de8\u5927\u83cc\u751f\u6210\u7684\u6982\u7387\u5206\u6bcd\uff0c26.3 \u9ed8\u8ba4\u6bcf\u6b21\u90fd\u5c1d\u8bd5\uff0c\u56e0\u6b64\u4e3a 1\u3002");
        netherVegetationSpreadWidth = config.getInt("netherVegetationSpreadWidth", CATEGORY_WORLDGEN, 8, 1, 64, "\u4e0b\u754c\u68ee\u6797\u690d\u88ab\u548c\u4e0b\u754c\u82d7\u7279\u5f81\u7684\u6c34\u5e73\u6269\u6563\u5bbd\u5ea6\uff0c\u5185\u90e8\u5c1d\u8bd5\u6b21\u6570\u4e3a\u5bbd\u5ea6\u5e73\u65b9\uff1b26.3 \u9ed8\u8ba4\u503c\u4e3a 8\u3002");
        netherVegetationSpreadHeight = config.getInt("netherVegetationSpreadHeight", CATEGORY_WORLDGEN, 4, 1, 32, "\u4e0b\u754c\u68ee\u6797\u690d\u88ab\u548c\u4e0b\u754c\u82d7\u7279\u5f81\u7684\u5782\u76f4\u6269\u6563\u9ad8\u5ea6\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 4\u3002");
        weepingVinesAttempts = config.getInt("weepingVinesAttempts", CATEGORY_WORLDGEN, 10, 0, 1000, "\u6bcf\u4e2a\u7eef\u7ea2\u68ee\u6797\u533a\u5757\u7684\u5782\u6cea\u85e4\u7279\u5f81\u5c1d\u8bd5\u6b21\u6570\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 10\u3002");
        weepingVinesWartPatchAttempts = config.getInt("weepingVinesWartPatchAttempts", CATEGORY_WORLDGEN, 200, 0, 4000, "\u5355\u6b21\u5782\u6cea\u85e4\u7279\u5f81\u6269\u6563\u4e0b\u754c\u75a3\u5757\u7684\u5c1d\u8bd5\u6b21\u6570\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 200\u3002");
        weepingVinesColumnAttempts = config.getInt("weepingVinesColumnAttempts", CATEGORY_WORLDGEN, 100, 0, 4000, "\u5355\u6b21\u5782\u6cea\u85e4\u7279\u5f81\u751f\u6210\u85e4\u8513\u5217\u7684\u5c1d\u8bd5\u6b21\u6570\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 100\u3002");
        twistingVinesAttempts = config.getInt("twistingVinesAttempts", CATEGORY_WORLDGEN, 10, 0, 1000, "\u6bcf\u4e2a\u8be1\u5f02\u68ee\u6797\u533a\u5757\u7684\u626d\u66f2\u85e4\u7279\u5f81\u5c1d\u8bd5\u6b21\u6570\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 10\u3002");
        twistingVinesSpreadWidth = config.getInt("twistingVinesSpreadWidth", CATEGORY_WORLDGEN, 8, 1, 64, "\u626d\u66f2\u85e4\u7279\u5f81\u7684\u6c34\u5e73\u6269\u6563\u5bbd\u5ea6\uff0c\u5185\u90e8\u5c1d\u8bd5\u6b21\u6570\u4e3a\u5bbd\u5ea6\u5e73\u65b9\uff1b26.3 \u9ed8\u8ba4\u503c\u4e3a 8\u3002");
        twistingVinesSpreadHeight = config.getInt("twistingVinesSpreadHeight", CATEGORY_WORLDGEN, 4, 1, 32, "\u626d\u66f2\u85e4\u7279\u5f81\u7684\u5782\u76f4\u6269\u6563\u9ad8\u5ea6\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 4\u3002");
        twistingVinesMaxHeight = config.getInt("twistingVinesMaxHeight", CATEGORY_WORLDGEN, 8, 1, 64, "\u626d\u66f2\u85e4\u7279\u5f81\u5355\u5217\u7684\u57fa\u7840\u6700\u5927\u9ad8\u5ea6\uff0c26.3 \u9ed8\u8ba4\u503c\u4e3a 8\u3002");
        FFDConfig.migrateLegacyDefaults(config, loadedConfigVersion);
        FFDPowderSnowEvents.reloadConfig();
        configVersion.set(24);
        boolean bilingualCommentsChanged = FFDConfig.applyBilingualComments(config);
        if (config.hasChanged() || bilingualCommentsChanged) {
            config.save();
        }
    }

    public static boolean canScheduledFunctionUseCommand(int permissionLevel) {
        return permissionLevel <= scheduledFunctionPermissionLevel;
    }

    private static void migrateLegacyDefaults(Configuration config, int loadedConfigVersion) {
        if (loadedConfigVersion < 24 && Arrays.equals(suspiciousStewIngredients, Arrays.copyOf(DEFAULT_SUSPICIOUS_STEW_INGREDIENTS, DEFAULT_SUSPICIOUS_STEW_INGREDIENTS.length - 1))) {
            suspiciousStewIngredients = (String[])DEFAULT_SUSPICIOUS_STEW_INGREDIENTS.clone();
            config.getCategory(CATEGORY_GAMEPLAY).get("suspiciousStewIngredients").set(suspiciousStewIngredients);
        }
        if (loadedConfigVersion < 23 && (Arrays.equals(beeNestAllowedLeaves, Arrays.copyOf(DEFAULT_BEE_NEST_LEAVES, 2)) || Arrays.equals(beeNestAllowedLeaves, Arrays.copyOf(DEFAULT_BEE_NEST_LEAVES, 3)))) {
            beeNestAllowedLeaves = (String[])DEFAULT_BEE_NEST_LEAVES.clone();
            config.getCategory(CATEGORY_WORLDGEN).get("beeNestAllowedLeaves").set(beeNestAllowedLeaves);
        }
        if (loadedConfigVersion < 22 && Arrays.equals(turtleEggDestroyingMobs, new String[]{"minecraft:zombie", "minecraft:husk", "minecraft:zombie_villager"})) {
            turtleEggDestroyingMobs = (String[])DEFAULT_TURTLE_EGG_DESTROYING_MOBS.clone();
            config.getCategory(CATEGORY_GAMEPLAY).get("turtleEggDestroyingMobs").set(turtleEggDestroyingMobs);
        }
        if (loadedConfigVersion < 12 && drownedRiverSpawnWeight == 1) {
            drownedRiverSpawnWeight = 100;
            config.get(CATEGORY_WORLDGEN, "drownedRiverSpawnWeight", 100).set(100);
        }
        if (loadedConfigVersion < 4 && axolotlSpawnAttemptsPerPlayer == 3) {
            axolotlSpawnAttemptsPerPlayer = 16;
            config.get(CATEGORY_WORLDGEN, "axolotlSpawnAttemptsPerPlayer", 16).set(16);
        }
        if (loadedConfigVersion < 2 && lushCaveMinVerticalRadius == 4 && lushCaveMaxVerticalRadius == 8) {
            lushCaveMinVerticalRadius = 8;
            lushCaveMaxVerticalRadius = 14;
            config.get(CATEGORY_WORLDGEN, "lushCaveMinVerticalRadius", 8).set(8);
            config.get(CATEGORY_WORLDGEN, "lushCaveMaxVerticalRadius", 14).set(14);
        }
        if (loadedConfigVersion < 1 && netherHugeFungusChanceRoll == 8) {
            netherHugeFungusChanceRoll = 1;
            config.get(CATEGORY_WORLDGEN, "netherHugeFungusChanceRoll", 1).set(1);
        }
    }

    private static String[] normalizeDrownedTransformationEntries(Configuration config, String[] entries) {
        if (entries == null) {
            return new String[0];
        }
        String[] normalized = (String[])entries.clone();
        boolean changed = false;
        for (int index = 0; index < normalized.length; ++index) {
            String[] parts;
            String entry = normalized[index];
            if (entry == null || (parts = entry.split(";", -1)).length != 1 || FFDConfig.parseEntityId(parts[0]) == null) continue;
            normalized[index] = parts[0].trim() + ";farmers_future_delight:drowned";
            changed = true;
        }
        if (changed) {
            config.getCategory(CATEGORY_GAMEPLAY).get("drownedTransformationMobs").set(normalized);
        }
        return normalized;
    }

    private static Map<ResourceLocation, ResourceLocation> parseDrownedTransformationTargets(String[] entries) {
        HashMap<ResourceLocation, ResourceLocation> targets = new HashMap<ResourceLocation, ResourceLocation>();
        if (entries == null) {
            return targets;
        }
        for (String entry : entries) {
            String[] parts;
            if (entry == null || (parts = entry.split(";", -1)).length != 2) continue;
            ResourceLocation source = FFDConfig.parseEntityId(parts[0]);
            ResourceLocation target = FFDConfig.parseEntityId(parts[1]);
            if (source == null || target == null || source.equals((Object)target)) continue;
            targets.put(source, target);
        }
        block1: for (ResourceLocation start : new ArrayList(targets.keySet())) {
            HashMap<ResourceLocation, Integer> visited = new HashMap<ResourceLocation, Integer>();
            ResourceLocation current = start;
            int order = 0;
            while (current != null && targets.containsKey(current)) {
                Integer previous;
                if ((previous = visited.put(current, order++)) != null) {
                    for (Map.Entry entry : visited.entrySet()) {
                        if ((Integer)entry.getValue() < previous) continue;
                        targets.remove(entry.getKey());
                    }
                    continue block1;
                }
                current = (ResourceLocation)targets.get(current);
            }
        }
        return targets;
    }

    public static void reloadDrownedTransformationRules() {
        drownedTransformationTargets = Collections.unmodifiableMap(FFDConfig.parseDrownedTransformationTargets(drownedTransformationMobs));
    }

    private static ResourceLocation parseEntityId(String value) {
        if (value == null) {
            return null;
        }
        String id = value.trim().toLowerCase(Locale.ROOT);
        if (id.isEmpty()) {
            return null;
        }
        if (id.indexOf(58) < 0) {
            id = "minecraft:" + id;
        }
        try {
            return new ResourceLocation(id);
        }
        catch (IllegalArgumentException ignored) {
            return null;
        }
    }

    private static boolean applyBilingualComments(Configuration config) {
        boolean changed = false;
        for (String categoryName : config.getCategoryNames()) {
            ConfigCategory category = config.getCategory(categoryName);
            String categoryComment = FFDConfig.bilingualCategoryComment(categoryName);
            if (!categoryComment.equals(category.getComment())) {
                category.setComment(categoryComment);
                changed = true;
            }
            for (Map.Entry entry : category.getValues().entrySet()) {
                Property property = (Property)entry.getValue();
                String comment = FFDConfig.bilingualPropertyComment(property.getComment(), categoryName, (String)entry.getKey());
                if (comment.equals(property.getComment())) continue;
                property.setComment(comment);
                changed = true;
            }
        }
        return changed;
    }

    private static String bilingualCategoryComment(String category) {
        if (CATEGORY_FEATURES.equals(category)) {
            return "\u5185\u5bb9\u5f00\u5173\u3002\nFeature toggles for the backported content.";
        }
        if (CATEGORY_GAMEPLAY.equals(category)) {
            return "\u901a\u7528\u73a9\u6cd5\u89c4\u5219\u3002\nGeneral gameplay rules.";
        }
        if (CATEGORY_WORLDGEN.equals(category)) {
            return "\u4e16\u754c\u751f\u6210\u8bbe\u7f6e\u3002\nWorld-generation settings.";
        }
        if (CATEGORY_GROWTH.equals(category)) {
            return "\u751f\u957f\u8bbe\u7f6e\u3002\nGrowth settings.";
        }
        if (CATEGORY_PARTICLES.equals(category)) {
            return "\u7c92\u5b50\u89c6\u89c9\u8bbe\u7f6e\uff0c\u4ec5\u5f71\u54cd\u5ba2\u6237\u7aef\u663e\u793a\u3002\nParticle visual settings; these affect client-side rendering only.";
        }
        if (CATEGORY_DEBUG.equals(category)) {
            return "\u8bca\u65ad\u65e5\u5fd7\u8bbe\u7f6e\u3002\nDiagnostic logging settings.";
        }
        if (CATEGORY_INTERNAL.equals(category)) {
            return "\u5185\u90e8\u8bbe\u7f6e\uff0c\u8bf7\u52ff\u624b\u52a8\u4fee\u6539\u3002\nInternal settings; do not edit manually.";
        }
        if (CATEGORY_COMPATIBILITY.equals(category)) {
            return "\u6a21\u7ec4\u8054\u52a8\u914d\u65b9\u8bbe\u7f6e\u3002\nCross-mod recipe compatibility settings.";
        }
        if (CATEGORY_COMMANDS.equals(category)) {
            return "\u51fd\u6570\u4e0e\u547d\u4ee4\u6743\u9650\u8bbe\u7f6e\u3002\nFunction and command permission settings.";
        }
        return "\u914d\u7f6e\u5206\u7c7b\uff1a" + FFDConfig.humanizeKey(category) + "\u3002\nConfiguration category: " + FFDConfig.humanizeKey(category) + ".";
    }

    private static String bilingualPropertyComment(String comment, String category, String key) {
        String primary = comment == null ? "" : comment;
        int marker = primary.indexOf("\n[English] ");
        if (marker >= 0) {
            primary = primary.substring(0, marker);
        }
        if ("autoCompatibilityToggles".equals(key)) {
            primary = AUTO_COMPATIBILITY_COMMENT;
        }
        if (primary.isEmpty()) {
            primary = "\u914d\u7f6e\u9879\uff1a" + key + "\u3002";
        }
        return primary + "\n[English] " + FFDConfig.englishDescription(category, key);
    }

    private static String englishDescription(String category, String key) {
        if ("crossbowLoadOnRelease".equals(key)) {
            return "Crossbow loading timing. False (default) loads as soon as the crossbow is fully drawn while held. True loads on release after a full draw. Restart required.";
        }
        if ("soulFireMode".equals(key)) {
            return "Feature mode for soul fire, soul soil, soul torches and soul lanterns. Defaults to AUTO. Restart required.";
        }
        if ("soulCampfireMode".equals(key)) {
            return "Feature mode for soul campfires. Defaults to AUTO. Restart required.";
        }
        if ("scheduledFunctionPermissionLevel".equals(key)) {
            return "Maximum command permission level available to functions, including vanilla game-loop functions and functions scheduled by this mod's /schedule command. Defaults to 2; valid range is 0-4. Restart required.";
        }
        if ("smokerMode".equals(key)) {
            return "Feature mode for smokers. Defaults to AUTO; yields to a supported external smoker provider. Restart required.";
        }
        if ("campfireMode".equals(key)) {
            return "Feature mode for campfires. Defaults to AUTO; yields to a supported external campfire provider. Restart required.";
        }
        if ("blastFurnaceMode".equals(key)) {
            return "Feature mode for blast furnaces. Defaults to AUTO; yields to a supported external blast furnace provider. Restart required.";
        }
        if ("composterMode".equals(key)) {
            return "Feature mode for composters. Defaults to AUTO; yields to a supported external composter provider. Restart required.";
        }
        if ("barrelMode".equals(key)) {
            return "Feature mode for barrels. Defaults to AUTO; yields to a supported external barrel provider. Restart required.";
        }
        if ("stonecutterMode".equals(key)) {
            return "Feature mode for the stonecutter. Defaults to AUTO; yields to a supported external stonecutter provider. Restart required.";
        }
        if ("loomMode".equals(key)) {
            return "Feature mode for the loom and banner patterns. Defaults to AUTO; yields to a supported external loom provider. Restart required.";
        }
        if ("lecternMode".equals(key)) {
            return "Feature mode for the lectern. Defaults to AUTO; yields to a supported external provider. Restart required.";
        }
        if ("fletchingTableMode".equals(key)) {
            return "Feature mode for the fletching table. Defaults to AUTO; yields to a supported external provider. Restart required.";
        }
        if ("smithingTableMode".equals(key)) {
            return "Feature mode for the smithing table. Defaults to AUTO; yields to a supported external provider. Restart required.";
        }
        if ("bellMode".equals(key)) {
            return "Feature mode for bells. Defaults to AUTO; yields to a supported external provider. Restart required.";
        }
        if ("bellRaidHighlightRange".equals(key)) {
            return "Range in blocks in which ringing a bell highlights raiders. Defaults to 48. Restart required.";
        }
        if ("catMode".equals(key)) {
            return "Feature mode for cats. Defaults to AUTO; yields to Future MC when it provides cats. Restart required.";
        }
        if ("foxMode".equals(key)) {
            return "Feature mode for foxes. Defaults to AUTO; yields to Future MC when it provides foxes. Restart required.";
        }
        if ("pandaMode".equals(key)) {
            return "Feature mode for pandas. Defaults to AUTO; yields to Future MC when it provides pandas. Restart required.";
        }
        if ("pillagerMode".equals(key)) {
            return "Feature mode for pillagers. Defaults to AUTO; yields to Future MC when it provides pillagers. Requires the local crossbow feature. Restart required.";
        }
        if ("ravagerMode".equals(key)) {
            return "Feature mode for ravagers. Defaults to AUTO; yields to Future MC when it provides ravagers. Restart required.";
        }
        if ("wanderingTraderMode".equals(key)) {
            return "Feature mode for wandering traders and trader llamas. Defaults to AUTO. Natural spawning follows doTraderSpawning. Restart required.";
        }
        if ("wanderingTraderCheckInterval".equals(key)) {
            return "Interval between wandering trader spawn checks in ticks. Defaults to 1200. Restart required.";
        }
        if ("wanderingTraderSpawnInterval".equals(key)) {
            return "Interval between wandering trader spawn attempts in ticks. Defaults to 24000. Restart required.";
        }
        if ("wanderingTraderInitialChance".equals(key)) {
            return "Initial wandering trader spawn chance as a percentage. Defaults to 25. Restart required.";
        }
        if ("wanderingTraderChanceStep".equals(key)) {
            return "Percentage added to the wandering trader spawn chance after an unsuccessful attempt. Defaults to 25. Restart required.";
        }
        if ("wanderingTraderMaximumChance".equals(key)) {
            return "Maximum wandering trader spawn chance as a percentage. Defaults to 75. Restart required.";
        }
        if ("wanderingTraderPositionChance".equals(key)) {
            return "Chance of accepting one wandering trader spawn position as a percentage. Defaults to 10. Restart required.";
        }
        if ("wanderingTraderSpawnRadius".equals(key)) {
            return "Wandering trader spawn radius around the reference point in blocks. Defaults to 48. Restart required.";
        }
        if ("wanderingTraderMeetingPointRange".equals(key)) {
            return "Range in which bells are searched for the wandering trader reference point in blocks. Defaults to 48. Restart required.";
        }
        if ("wanderingTraderSpawnAttempts".equals(key)) {
            return "Number of positions checked during one wandering trader spawn attempt. Defaults to 10. Restart required.";
        }
        if ("wanderingTraderDespawnDelay".equals(key)) {
            return "Wandering trader lifetime in ticks. Defaults to 48000. Restart required.";
        }
        if ("wanderingTraderLlamaCount".equals(key)) {
            return "Number of trader llamas spawned with each wandering trader. Defaults to 2. Restart required.";
        }
        if ("wanderingTraderLlamaRadius".equals(key)) {
            return "Trader llama spawn radius around the wandering trader in blocks. Defaults to 4. Restart required.";
        }
        if ("leatherHorseArmorMode".equals(key)) {
            return "Feature mode for dyeable leather horse armor. Defaults to AUTO. Restart required.";
        }
        if ("stoneDecorMode".equals(key)) {
            return "Feature mode for smooth stone blocks and additional stone stairs, slabs and walls. Defaults to AUTO; yields to supported external providers per content. Restart required.";
        }
        if ("quartzBricksMode".equals(key)) {
            return "Feature mode for quartz bricks. Defaults to AUTO; yields to Unseens Nether Backport or Netherized when either provides the block. Restart required.";
        }
        if ("basaltMode".equals(key)) {
            return "Basalt and polished basalt content mode.";
        }
        if ("netherGoldOreMode".equals(key)) {
            return "Nether gold ore content mode.";
        }
        if ("soulSpeedMode".equals(key)) {
            return "Soul Speed enchantment mode.";
        }
        if ("piglinMode".equals(key)) {
            return "Piglin content mode.";
        }
        if ("piglinBruteMode".equals(key)) {
            return "Piglin brute content mode.";
        }
        if ("zombifiedPiglinMode".equals(key)) {
            return "Zombified piglin models and sounds mode.";
        }
        if ("striderMode".equals(key)) {
            return "Strider and warped fungus on a stick content mode.";
        }
        if ("hoglinMode".equals(key)) {
            return "Feature mode for hoglins. Options: ENABLED, DISABLED, AUTO. AUTO uses supported external providers. Restart required.";
        }
        if ("zoglinMode".equals(key)) {
            return "Feature mode for zoglins. Options: ENABLED, DISABLED, AUTO. AUTO uses supported external providers. Restart required.";
        }
        if ("cryingObsidianMode".equals(key)) {
            return "Feature mode for crying obsidian. Defaults to AUTO; yields to Future MC or Netherized when either provides the block. Restart required.";
        }
        if ("suspiciousStewMode".equals(key)) {
            return "Feature mode for suspicious stew. Defaults to AUTO; yields to a supported external provider. Restart required.";
        }
        if ("scaffoldingMode".equals(key)) {
            return "Feature mode for scaffolding. Defaults to AUTO; yields to a supported external provider. Restart required.";
        }
        if ("bambooMode".equals(key)) {
            return "Feature mode for bamboo plants, shoots and potted bamboo. Defaults to AUTO; yields to supported external providers per content. Restart required.";
        }
        if ("lanternMode".equals(key)) {
            return "Feature mode for lanterns. Defaults to AUTO. ENABLED uses this mod's lantern; DISABLED turns it off; AUTO yields to a supported external lantern provider. Restart required.";
        }
        if ("flowersMode".equals(key)) {
            return "Feature mode for cornflowers, lilies of the valley, wither roses and their potted variants. Defaults to AUTO; yields to supported external providers per content. Restart required.";
        }
        if ("autoCompatibilityToggles".equals(key)) {
            return "Per-content AUTO compatibility overrides in content_path@mod_id=true or content_path@mod_id=false form. true yields to that mod when it provides the matching content; false ignores that mod for this content. All entries default to true. The list includes every supported content and mod combination, including mods that are not installed. Missing combinations use the normal AUTO decision. Use /ffd_compat preset to replace this list with the built-in agreed preset. Restart the game or server after changes.";
        }
        if ("signTextMode".equals(key)) {
            return "Enables or disables sign text dyeing and glowing. Options: ENABLED and DISABLED. Defaults to ENABLED. Restart required.";
        }
        if ("rawOreMaterialToggles".equals(key)) {
            return "Per-material raw-ore toggles in material=true or material=false form. Each entry controls that raw material, its storage block, ore-drop replacement, and compatibility recipes. Missing materials default to true. Restart required.";
        }
        if ("deepslateCompatToggles".equals(key)) {
            return "Per-source deep-ore compatibility toggles in modid:material=true or modid:material=false form. Sources for the same material share one deep-ore object. Missing entries default to true for the built-in compatibility list. Restart required.";
        }
        if ("deepslateCompatGenerationToggles".equals(key)) {
            return "Per-source deep-ore generation settings. Use modid:material=count,size or modid:material=count,size,minY,maxY,uniform|trapezoid,discardChance[,plateau]. Sources for the same material place into one shared deep-ore object. Plateau is optional and only affects trapezoid distributions. Missing entries use the built-in defaults. Restart required.";
        }
        if ("lightBlockMode".equals(key)) {
            return "Feature mode for the invisible administrator light block. ENABLED uses this mod's implementation; DISABLED turns it off; AUTO is enabled unless a compatible provider is added.";
        }
        if ("waterloggingMode".equals(key)) {
            return "Feature mode for universal waterlogging. Defaults to AUTO. ENABLED uses this mod's system; DISABLED turns it off; AUTO yields to Fluidlogged API when it is installed. Restart required.";
        }
        if ("fluidloggingScope".equals(key)) {
            return "Fluid scope for fluidlogged blocks. WATER accepts only water; ALL_FLUIDS accepts every placeable fluid; WHITELIST accepts only entries in fluidloggingFluidList; BLACKLIST accepts every placeable fluid except listed entries. Defaults to WATER. Restart required.";
        }
        if ("fluidloggingFluidList".equals(key)) {
            return "Fluid whitelist or blacklist used by fluidloggingScope. Enter one Forge fluid registry name per line, such as water or lava; a full fluid-block registry name such as minecraft:lava is also accepted. Restart required.";
        }
        if ("waterloggingAdditionalBlocks".equals(key)) {
            return "Additional fluidloggable block registry names. Empty by default; built-in support follows the corresponding Java 26.3 blocks. Confirmed legacy-world migrations add only the required blocks.";
        }
        if ("aquaAcrobaticsMode".equals(key)) {
            return "Aqua Acrobatics compatibility mode. Defaults to AUTO. ENABLED and AUTO yield to Aqua Acrobatics when it is detected; DISABLED keeps Farmer's Future Delight swimming and water rendering active. Restart required.";
        }
        if ("conduitFrameBlocks".equals(key)) {
            return "Conduit frame block list. Use namespace:block or namespace:block:metadata; omitting metadata accepts every variant of that block. The default list includes all prismarine variants and sea lanterns. Restart required.";
        }
        if ("commandCompletionMode".equals(key)) {
            return "Feature mode for the high-version-style command completion screen. ENABLED uses this mod's screen; DISABLED turns it off; AUTO yields to Cleanroom Loader when it is detected. When Salutation is installed, both ENABLED and AUTO yield to it to prevent chat-screen conflicts. Restart required.";
        }
        if ("gameModeSwitcherMode".equals(key)) {
            return "F3+F4 game mode switcher. ENABLED uses this mod's screen; DISABLED turns it off; AUTO yields when Future MC is installed. Defaults to AUTO. Client-side only. Restart required.";
        }
        if (CATEGORY_FEATURES.equals(category)) {
            String featureName = "strippedWoodMode".equals(key) ? "vanilla bark wood, stripped logs, stripped wood and overworld wood decorations" : FFDConfig.humanizeKey(key.replace("Mode", ""));
            return "Feature mode for " + featureName + ". Defaults to " + FFDConfig.defaultFeatureMode(key).name() + ". ENABLED uses this mod's implementation; DISABLED turns it off; AUTO resolves each compatible content unit independently and fills only missing units locally.";
        }
        if ("sporeBlossomParticlesEnabled".equals(key)) {
            return "Enable falling spore particles from spore blossoms. Disabled by default.";
        }
        if ("logAutoCompatibilityDecisions".equals(key)) {
            return "Log each AUTO compatibility content and world-generation decision. Disabled by default; enable only when diagnosing compatibility issues.";
        }
        if ("sporeBlossomParticleFrequency".equals(key)) {
            return "Emission frequency denominator per random display tick. 1 emits every display tick; larger values reduce the frequency.";
        }
        if ("sporeBlossomParticleDensity".equals(key)) {
            return "Number of falling spore particles emitted per burst. The default of 15 matches one primary particle plus fourteen ambient particles.";
        }
        if ("phantomSpawnMinIntervalSeconds".equals(key)) {
            return "Minimum delay in seconds between phantom spawn checks. The 26.3 default is 60 seconds.";
        }
        if ("phantomSpawnMaxIntervalSeconds".equals(key)) {
            return "Maximum delay in seconds between phantom spawn checks. The 26.3 default is 119 seconds.";
        }
        if ("phantomInsomniaThresholdTicks".equals(key)) {
            return "Time without rest before phantoms begin to gain a spawn chance, in ticks. The 26.3 default is 72000 ticks.";
        }
        if ("hostileMobsRequireZeroBlockLight".equals(key)) {
            return "Require block light level 0 for natural hostile mob spawning in every world type. Mob spawners are not affected.";
        }
        if ("cloudHeightMode".equals(key)) {
            return "Scope for the modern cloud height. DISABLED keeps the original height; CAVES_CLIFFS_ONLY changes only Caves & Cliffs worlds; ALL_WORLDS changes every world type.";
        }
        if ("smoothBiomeSkyColors".equals(key)) {
            return "Smoothly blend sky colors across biome borders. When disabled, use the sky color of the biome at the player's position. Client-side display only.";
        }
        if ("creativeInventoryMode".equals(key)) {
            return "Creative inventory categories. MOD_TAB uses the Farmer's Future Delight tab; CLASSIC places items in the classic vanilla categories; MODERN uses modern categories and ordering. Special content appears in the Farmer's Future Delight tab. Restart required.";
        }
        if ("waterVisualMode".equals(key)) {
            return "Water visual mode. MODERN uses 1.13-style grayscale water textures, biome tinting, underwater fog colors, and gradually improving underwater visibility; LEGACY preserves the 1.12.2 water visuals. Client-side only. Restart required.";
        }
        if ("modernWorldLoadingScreen".equals(key)) {
            return "Use the modern-style loading screen while creating or entering a world.";
        }
        if ("modernMenuVisuals".equals(key)) {
            return "Use modern menu backgrounds, layouts, and dimension transitions. Restart required.";
        }
        if ("modernCreateWorldScreen".equals(key)) {
            return "Use the modern Create World screen and game rule editor. Restart required.";
        }
        if ("cookingRecipeBook".equals(key)) {
            return "Show the recipe book and recipe unlock notifications for blast furnaces and smokers. Restart required.";
        }
        if ("modernVillagerSystem".equals(key)) {
            return "Use the modern villager profession system, where professions follow workstation binding and changes; when disabled, villagers keep the profession assigned at birth. Restart required.";
        }
        if ("mainMenuBackgroundBlur".equals(key)) {
            return "Whether to blur the main menu panorama background.";
        }
        if ("menuPanorama".equals(key)) {
            return "Panorama for the title screen, menu screens, and loading screens. RESOURCE_PACK follows the active resource pack; a version number selects the corresponding panorama from the FFD Additional Resource Pack.\n1.13.2, 1.14.4, 1.15.2, 1.16.5, 1.17.1, 1.18.2, 1.19.4, 1.20.6, 26.1, 26.3";
        }
        if ("modernBabyModels".equals(key)) {
            return "Whether to use modern baby mob models.";
        }
        if ("modernBedSpawn".equals(key)) {
            return "Set the respawn point by using a bed during daytime or with monsters nearby.";
        }
        if ("legacyDyeCompatibility".equals(key)) {
            return "Allow bone meal, ink sacs, lapis lazuli, and cocoa beans to act as white, black, blue, and brown dyes.";
        }
        if ("cavesAndCliffsBackgroundMusic".equals(key)) {
            return "Add the eight Minecraft 1.18 background tracks to the survival and main-menu music pools in every world type.";
        }
        if ("shovelCreatesDirtPath".equals(key)) {
            return "Allow shovels to turn dirt, coarse dirt, podzol, and mycelium into dirt paths.";
        }
        if ("shearsStopPlantGrowth".equals(key)) {
            return "Allow shears to set kelp, cave vines, weeping vines, and twisting vines to their maximum growth age.";
        }
        if ("berryHarvestToInventory".equals(key)) {
            return "Place harvested sweet berries and glow berries into the player's inventory. Excess items drop near the player.";
        }
        if ("oresDropRawMaterials".equals(key)) {
            return "Make recognized ores drop their matching raw materials with Fortune support in every world type; Silk Touch and auto-smelted outputs remain unchanged.";
        }
        if ("rawOreDropAmount".equals(key)) {
            return "Base raw-material drop amount for every supported ore except copper. The Raw Ore 1.5.4 default is 1.";
        }
        if ("denseRawOreDrop".equals(key)) {
            return "Apply the Dense Metals dense-ore multiplier to raw-material drops. Enabled by default, matching Raw Ore 1.5.4.";
        }
        if ("osvDenseRawOreMultiplier".equals(key)) {
            return "Raw-material drop multiplier for Ore Stone Variants (osv) dense ores. The default is 2.";
        }
        if ("furnaceOutputAmount".equals(key)) {
            return "Ingot output amount when a raw ore is smelted in a furnace. The Raw Ore 1.5.4 default is 1.";
        }
        if ("rawBlockSmelt".equals(key)) {
            return "Allow raw ore blocks to be smelted directly into matching metal blocks. Disabled by default, matching Raw Ore 1.5.4.";
        }
        if ("maceratorRawOutputAmount".equals(key)) {
            return "IndustrialCraft 2 Macerator raw-ore output amount. The Raw Ore 1.5.4 default is 2.";
        }
        if ("ic2BlastFurnaceSteelOutputAmount".equals(key)) {
            return "IndustrialCraft 2 Blast Furnace steel output for raw iron. The Raw Ore 1.5.4 default is 1.";
        }
        if ("ic2BlastFurnaceSlagOutputAmount".equals(key)) {
            return "IndustrialCraft 2 Blast Furnace slag output for raw iron. The Raw Ore 1.5.4 default is 1.";
        }
        if ("enrichmentOutputAmount".equals(key)) {
            return "Mekanism Enrichment Chamber raw-ore output amount. The Raw Ore 1.5.4 default is 2.";
        }
        if ("purificationOutputAmount".equals(key)) {
            return "Mekanism Purification Chamber raw-ore output amount. The Raw Ore 1.5.4 default is 3.";
        }
        if ("chemicalInjectionChamberOutputAmount".equals(key)) {
            return "Mekanism Chemical Injection Chamber raw-ore output amount. The Raw Ore 1.5.4 default is 4.";
        }
        if ("chemicalDissolutionChamberMultiple".equals(key)) {
            return "Mekanism Chemical Dissolution Chamber raw-ore processing multiplier. The Raw Ore 1.5.4 default is 1.";
        }
        if ("pulverizerOutputAmount".equals(key)) {
            return "Thermal Expansion Pulverizer raw-ore primary output amount. The Raw Ore 1.5.4 default is 2.";
        }
        if ("pulverizerSecondaryOutputAmount".equals(key)) {
            return "Thermal Expansion Pulverizer raw-ore secondary output amount. The Raw Ore 1.5.4 default is 1.";
        }
        if ("magmaCrucibleOutputMultiple".equals(key)) {
            return "Thermal Expansion Magma Crucible raw-ore fluid output multiplier. The Raw Ore 1.5.4 default is 1.";
        }
        if ("fluidMultiple".equals(key)) {
            return "Tinkers' Construct raw-ore melting fluid output multiplier. The Raw Ore 1.5.4 default is 1.";
        }
        if ("inductionSmelterSandOutputAmount".equals(key)) {
            return "Thermal Expansion Induction Smelter primary output amount when processing raw ore with sand. The Raw Ore 1.5.4 default is 2.";
        }
        if ("inductionSmelterRichSlagOutputAmount".equals(key)) {
            return "Thermal Expansion Induction Smelter primary output amount when processing raw ore with rich slag. The Raw Ore 1.5.4 default is 3.";
        }
        if ("inductionSmelterCinnabarOutputAmount".equals(key)) {
            return "Thermal Expansion Induction Smelter primary output amount when processing raw ore with cinnabar. The Raw Ore 1.5.4 default is 3.";
        }
        if ("metallurgyCrusherOutputAmount".equals(key)) {
            return "Metallurgy 4: Reforged Crusher raw-ore output amount. The Raw Ore 1.5.4 default is 2.";
        }
        if ("galacticraftCompressedOutputAmount".equals(key)) {
            return "Galacticraft Compressor compressed-material output amount. The Raw Ore 1.5.4 default is 1.";
        }
        if ("galacticraftPlateOutputAmount".equals(key)) {
            return "Galacticraft Compressor IndustrialCraft 2 plate output amount. The Raw Ore 1.5.4 default is 1.";
        }
        if ("galaxySpaceModernStorageModuleOutputAmount".equals(key)) {
            return "Galaxy Space modern storage module recipe output amount. The Raw Ore 1.5.4 default is 1.";
        }
        if ("rollingMachinePlateOutputAmount".equals(key)) {
            return "Advanced Rocketry Rolling Machine plate output amount. The Raw Ore 1.5.4 default is 1.";
        }
        if ("smallPlatePressOutputAmount".equals(key)) {
            return "Advanced Rocketry Small Plate Press plate output amount. The Raw Ore 1.5.4 default is 4.";
        }
        if ("latheRodOutputAmount".equals(key)) {
            return "Advanced Rocketry Lathe rod output amount. The Raw Ore 1.5.4 default is 2.";
        }
        if ("arcFurnaceTitaniumIridiumOutputAmount".equals(key)) {
            return "Advanced Rocketry Electric Arc Furnace titanium-iridium alloy output amount. The Raw Ore 1.5.4 default is 2.";
        }
        if ("arcFurnaceTitaniumAluminideOutputAmount".equals(key)) {
            return "Advanced Rocketry Electric Arc Furnace titanium-aluminide alloy output amount. The Raw Ore 1.5.4 default is 3.";
        }
        if ("techgunsYellowcakeOutputAmount".equals(key)) {
            return "Techguns Chemical Lab yellowcake output amount for the raw uranium recipe. The Raw Ore 1.5.4 default is 3.";
        }
        if ("techgunsTitaniumOreOutputAmount".equals(key)) {
            return "Techguns Reaction Chamber titanium ore output amount for the raw titanium recipe. The Raw Ore 1.5.4 default is 2.";
        }
        if ("techgunsRawIronOutputAmount".equals(key)) {
            return "Techguns Reaction Chamber raw iron byproduct amount for the raw titanium recipe. The Raw Ore 1.5.4 default is 1.";
        }
        if ("techgunsChemicalLabAcidAmount".equals(key)) {
            return "Techguns Chemical Lab acid input for the raw uranium recipe, in mB. The Raw Ore 1.5.4 default is 250.";
        }
        if ("techgunsReactionChamberAcidAmount".equals(key)) {
            return "Techguns Reaction Chamber acid input for the raw titanium recipe, in mB. The Raw Ore 1.5.4 default is 100.";
        }
        if ("cropariaRefinedOutputAmount".equals(key)) {
            return "Croparia fruit recipe refined-material output amount. The Raw Ore 1.5.4 default is 2.";
        }
        if ("mysticalAgricultureRefinedOutputAmount".equals(key)) {
            return "Mystical Agriculture essence recipe refined-material output amount. The Raw Ore 1.5.4 default is 4.";
        }
        if ("modernCauldronFeatures".equals(key)) {
            return "Enable lava and powder snow cauldrons, pointed dripstone filling, and precipitation accumulation in every world type.";
        }
        if ("modernFossilRarity".equals(key)) {
            return "Chunk trigger denominator for lower fossils in ffd_cac. The 26.3 default is 64.";
        }
        if ("modernVillageGeneration".equals(key)) {
            return "Whether to use modern village layouts. Turning it off uses the 1.12.2 or another mod's village generator in new chunks. Restart required.";
        }
        if ("modernVillageSpacing".equals(key)) {
            return "Village random-spread spacing in chunks for ffd_cac. The 26.3 default is 34; separation remains 8.";
        }
        if ("cavesAndCliffsAdditionalBiomeCandidates".equals(key)) {
            return "Registry names of additional Overworld biomes allowed in the ffd_cac candidate pool. Use this only for biomes that are not registered with Forge's Overworld biome lists.";
        }
        if ("enchantingTableEmitsLight".equals(key)) {
            return "Make enchanting tables emit modern light level 7 in every world type.";
        }
        if ("pistonBreakParticles".equals(key)) {
            return "Show the destroyed block's break particles when a piston destroys a block in every world type.";
        }
        if ("infestedBlocksHalfBreakTime".equals(key)) {
            return "Give infested blocks half the breaking time of their corresponding ordinary host blocks in every world type.";
        }
        if ("shulkerDuplication".equals(key)) {
            return "Allow shulkers hit by shulker bullets to duplicate using the modern nearby-shulker chance in every world type.";
        }
        if ("experienceOrbMerging".equals(key)) {
            return "Merge nearby experience orbs with the same value without losing experience, and pick up merged units one at a time.";
        }
        if ("villagerWorkstationLossParticles".equals(key)) {
            return "Show angry particles when villagers lose their workstation.";
        }
        if ("illagersIgnoreBabyVillagers".equals(key)) {
            return "Whether illagers skip baby villagers when choosing attack targets in every world type.";
        }
        if ("legacyCherryGroveGeneration".equals(key)) {
            return "Generate cherry groves in suitable highlands in non-Caves & Cliffs Overworlds. Restart required.";
        }
        if ("legacyMangroveSwampGeneration".equals(key)) {
            return "Generate mangrove swamps in warm swampland in standard Overworlds. Restart required.";
        }
        if ("legacyTrailRuinsGeneration".equals(key)) {
            return "Generate trail ruins in eligible biomes in standard Overworlds. Restart required.";
        }
        if ("beeNestAllowedLeaves".equals(key)) {
            return "Leaves that can generate natural bee nests. Supports modid:block, modid:block@metadata, and modid:block[property=value,property=value]. Restart required.";
        }
        if ("beeAdditionalPollinationTargets".equals(key)) {
            return "Additional blocks or block states that bees can pollinate. Supported formats: modid:block, modid:block@metadata, and modid:block[property=value,property=value].";
        }
        if ("powderSnowMobTransformations".equals(key)) {
            return "Powder-snow entity transformation rules. Use source entity registry name;target entity registry name, for example minecraft:pig;minecraft:creeper. Skeletons become strays by default.";
        }
        if ("powderSnowMobImmunities".equals(key)) {
            return "Entity registry names that are immune to powder-snow freezing. Spectators and entities wearing leather armor remain handled separately.";
        }
        if ("powderSnowAdditionalDamage".equals(key)) {
            return "Entity registry name;damage rules for extra damage after an entity is fully frozen in powder snow. For example minecraft:blaze;5.0.";
        }
        if ("powderSnowWalkableBoots".equals(key)) {
            return "Item registry names for boots that let their wearer walk on powder snow without sinking. Leather boots always work.";
        }
        if ("powderSnowWalkableMobs".equals(key)) {
            return "Entity registry names that can walk on powder snow without sinking. Defaults to rabbits, endermites, and silverfish; boot-based walking and freezing immunity remain independent.";
        }
        if ("powderSnowFreezingArmor".equals(key)) {
            return "Item registry names for armor that prevents powder-snow freezing. One matching item in any armor slot is enough; vanilla leather armor always works. For example twilightforest:yeti_chestplate.";
        }
        if ("turtleEggDestroyingMobs".equals(key)) {
            return "Entity registry names that actively seek and trample turtle eggs. Defaults to zombies, husks, zombie villagers, drowned, and zombified piglins. Controlled by mobGriefing.";
        }
        if ("turtleBabyPredatorMobs".equals(key)) {
            return "Entity registry names that actively attack baby turtles outside water. Defaults to zombies, husks, and zombie villagers; invalid IDs and entities without supported AI are ignored safely.";
        }
        if ("waterSinkingMobs".equals(key)) {
            return "Entity registry names that cannot actively swim and only sink in water. Defaults to the zombie and skeleton variants present in 1.12.2 that sink in 26.3; invalid IDs have no effect.";
        }
        if ("waterSinkingItems".equals(key)) {
            return "Items that do not receive FFD water buoyancy and sink with normal gravity. Use one item registry name or item registry name:metadata per line; omitting metadata accepts every variant. An empty list keeps buoyancy for all items; invalid IDs have no effect. Restart required.";
        }
        if ("waterDrowningImmuneMobs".equals(key)) {
            return "Entity registry names that do not lose air or drown in water, independently of the sinking list. Defaults to 26.3 undead types present in 1.12.2; innate underwater breathing, lava damage, and in-wall suffocation are unchanged.";
        }
        if ("drownedTransformationMobs".equals(key)) {
            return "Submerged entity transformation rules, one source entity registry name;target entity registry name per line. Defaults to minecraft:zombie;farmers_future_delight:drowned. Legacy source-only entries receive the drowned target automatically. Each step in a chain requires a new submersion countdown; cyclic rules are ignored.";
        }
        if ("impalingDamageMobs".equals(key)) {
            return "Entity registry names that receive extra Impaling damage. Each enchantment level adds 2.5 damage by default.";
        }
        if ("suspiciousStewIngredients".equals(key)) {
            return "Suspicious stew ingredient rules: item registry name;metadata;potion effect registry name;duration in ticks. 20 ticks = 1 second; instant effects also require a positive duration. Use * for all metadata; exact metadata takes priority. Rules apply to crafting and feeding brown mooshrooms. Remove entries to disable ingredients; an empty list disables all ingredients. Modded items and effects are supported; local FFD ingredients follow effective compatibility replacements. Invalid or duplicate entries are logged and skipped. Restart the game after changes.";
        }
        if ("goatScreamingChance".equals(key)) {
            return "Base chance for a spawned or bred goat to be a screaming goat. The 26.3 default is 0.02.";
        }
        if ("goatSingleHornChance".equals(key)) {
            return "Chance for a newly spawned adult goat to be missing one random horn. The 26.3 default is 0.1.";
        }
        if ("goatLongJumpCooldownMinTicks".equals(key)) {
            return "Minimum delay between goat long jumps, in ticks. The 26.3 default is 600.";
        }
        if ("goatLongJumpCooldownMaxTicks".equals(key)) {
            return "Maximum delay between goat long jumps, in ticks. The 26.3 default is 1200.";
        }
        if ("goatLongJumpHorizontalRange".equals(key)) {
            return "Maximum horizontal search range for goat long-jump landing positions. The 26.3 default is 5 blocks.";
        }
        if ("goatLongJumpVerticalRange".equals(key)) {
            return "Maximum vertical search range for goat long-jump landing positions. The 26.3 default is 5 blocks.";
        }
        if ("goatLongJumpPrepareTicks".equals(key)) {
            return "Preparation time after a goat selects a long-jump landing position, in ticks. The 26.3 default is 40.";
        }
        if ("goatLongJumpVelocityMultiplier".equals(key)) {
            return "Maximum long-jump launch velocity multiplier relative to the base jump strength. The 26.3 default is 3.5714288.";
        }
        if ("goatRamCooldownMinTicks".equals(key)) {
            return "Minimum delay between rams for a regular goat, in ticks. The 26.3 default is 600.";
        }
        if ("goatRamCooldownMaxTicks".equals(key)) {
            return "Maximum delay between rams for a regular goat, in ticks. The 26.3 default is 6000.";
        }
        if ("screamingGoatRamCooldownMinTicks".equals(key)) {
            return "Minimum delay between rams for a screaming goat, in ticks. The 26.3 default is 100.";
        }
        if ("screamingGoatRamCooldownMaxTicks".equals(key)) {
            return "Maximum delay between rams for a screaming goat, in ticks. The 26.3 default is 300.";
        }
        if ("goatRamPrepareTicks".equals(key)) {
            return "Time a goat lowers its head at the starting position before ramming, in ticks. The 26.3 default is 20.";
        }
        if ("goatRamMinDistance".equals(key)) {
            return "Minimum distance between a goat's ram starting position and its target. The 26.3 default is 4 blocks.";
        }
        if ("goatRamMaxDistance".equals(key)) {
            return "Maximum distance between a goat's ram starting position and its target. The 26.3 default is 7 blocks.";
        }
        if ("goatRamSpeedMultiplier".equals(key)) {
            return "Movement-speed multiplier used during the active ram. The 26.3 default is 3.0.";
        }
        if ("goatAdultRamKnockback".equals(key)) {
            return "Base knockback force applied by an adult goat's ram. The 26.3 default is 2.5.";
        }
        if ("goatBabyRamKnockback".equals(key)) {
            return "Base knockback force applied by a baby goat's ram. The 26.3 default is 1.0.";
        }
        if ("goatSpawnWeight".equals(key)) {
            return "Goat spawn weight in modern mountain biomes. The 26.3 default is 5.";
        }
        if ("dolphinSpawnWeight".equals(key)) {
            return "Dolphin spawn weight in neutral oceans. Warm and lukewarm oceans use twice this weight. The 1.13.2 default is 1.";
        }
        if ("dolphinMinGroupSize".equals(key)) {
            return "Minimum number of dolphins in a natural spawn group. The 1.13.2 default is 1.";
        }
        if ("dolphinMaxGroupSize".equals(key)) {
            return "Maximum number of dolphins in a natural spawn group. The 1.13.2 default is 2.";
        }
        if ("drownedOceanSpawnWeight".equals(key)) {
            return "Drowned spawn-list weight in ocean biomes. The 26.3 default is 5.";
        }
        if ("drownedRiverSpawnWeight".equals(key)) {
            return "Drowned spawn-list weight in ordinary river biomes. The 26.3 default is 100.";
        }
        if ("drownedFrozenRiverSpawnWeight".equals(key)) {
            return "Drowned spawn-list weight in frozen river biomes. The 26.3 default is 1.";
        }
        if ("drownedDripstoneCaveSpawnWeight".equals(key)) {
            return "Local drowned spawn-list weight in dripstone caves. The 26.3 default is 95.";
        }
        if ("goatMinGroupSize".equals(key)) {
            return "Minimum number of goats in a natural spawn group. The 26.3 default is 1.";
        }
        if ("goatMaxGroupSize".equals(key)) {
            return "Maximum number of goats in a natural spawn group. The 26.3 default is 3.";
        }
        if ("dripstoneGrowthChance".equals(key)) {
            return "Chance per random tick for pointed dripstone to attempt natural growth. The 26.3 default is 0.011377778.";
        }
        if ("dripstoneWaterTransferChance".equals(key)) {
            return "Chance per random tick for a stalactite to schedule water transfer into a cauldron. The 26.3 default is 0.17578125.";
        }
        if ("dripstoneLavaTransferChance".equals(key)) {
            return "Chance per random tick for a stalactite to schedule lava transfer into a cauldron. The 26.3 default is 0.05859375.";
        }
        if ("cauldronRainFillChance".equals(key)) {
            return "Chance per precipitation update for rain to add one water level to a cauldron. The 26.3 default is 0.05.";
        }
        if ("cauldronSnowFillChance".equals(key)) {
            return "Chance per precipitation update for snow to add one powder snow level to a cauldron. The 26.3 default is 0.1.";
        }
        if ("dripstoneLargeMinAttempts".equals(key)) {
            return "Minimum large-dripstone placement attempts per dripstone-cave chunk. The 26.3 default range is 10 to 48.";
        }
        if ("dripstoneLargeMaxAttempts".equals(key)) {
            return "Maximum large-dripstone placement attempts per dripstone-cave chunk. The 26.3 default range is 10 to 48.";
        }
        if ("dripstoneClusterMinAttempts".equals(key)) {
            return "Minimum dripstone-cluster placement attempts per dripstone-cave chunk. The 26.3 default range is 48 to 96.";
        }
        if ("dripstoneClusterMaxAttempts".equals(key)) {
            return "Maximum dripstone-cluster placement attempts per dripstone-cave chunk. The 26.3 default range is 48 to 96.";
        }
        if ("dripstonePointedMinAttempts".equals(key)) {
            return "Minimum scattered pointed-dripstone placement attempts per dripstone-cave chunk. The 26.3 default range is 192 to 256.";
        }
        if ("dripstonePointedMaxAttempts".equals(key)) {
            return "Maximum scattered pointed-dripstone placement attempts per dripstone-cave chunk. The 26.3 default range is 192 to 256.";
        }
        String prefix = CATEGORY_WORLDGEN.equals(category) ? "World-generation setting: " : (CATEGORY_GROWTH.equals(category) ? "Growth setting: " : (CATEGORY_PARTICLES.equals(category) ? "Particle setting: " : (CATEGORY_INTERNAL.equals(category) ? "Internal setting: " : "Configuration setting: ")));
        return prefix + FFDConfig.humanizeKey(key) + ".";
    }

    private static String humanizeKey(String key) {
        String[] words = key.replaceAll("([a-z])([A-Z])", "$1 $2").replaceAll("([A-Z])([A-Z][a-z])", "$1 $2").split(" ");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            if (word.isEmpty()) continue;
            if (result.length() > 0) {
                result.append(' ');
            }
            result.append(FFDConfig.englishWord(word));
        }
        if (result.length() > 0) {
            result.setCharAt(0, Character.toUpperCase(result.charAt(0)));
        }
        return result.toString();
    }

    private static String englishWord(String word) {
        String lower = word.toLowerCase(Locale.ROOT);
        if ("min".equals(lower)) {
            return "minimum";
        }
        if ("max".equals(lower)) {
            return "maximum";
        }
        if ("y".equals(lower)) {
            return "Y";
        }
        if ("id".equals(lower)) {
            return "ID";
        }
        if ("gui".equals(lower)) {
            return "GUI";
        }
        if (CATEGORY_WORLDGEN.equals(lower)) {
            return "world generation";
        }
        return lower;
    }

    private static FeatureMode defaultFeatureMode(String key) {
        switch (key) {
            case "barrelMode": 
            case "campfireMode": 
            case "soulFireMode": 
            case "soulCampfireMode": 
            case "smokerMode": 
            case "blastFurnaceMode": 
            case "composterMode": 
            case "stonecutterMode": 
            case "grindstoneMode": 
            case "cartographyTableMode": 
            case "loomMode": 
            case "lecternMode": 
            case "fletchingTableMode": 
            case "smithingTableMode": 
            case "bellMode": 
            case "bambooMode": 
            case "scaffoldingMode": 
            case "lanternMode": 
            case "flowersMode": 
            case "suspiciousStewMode": 
            case "stoneDecorMode": 
            case "quartzBricksMode": 
            case "cryingObsidianMode": 
            case "leatherHorseArmorMode": 
            case "kelpMode": 
            case "seagrassMode": 
            case "seaPickleMode": 
            case "coralMode": 
            case "blueIceMode": 
            case "strippedWoodMode": 
            case "prismarineDecorMode": 
            case "conduitMode": 
            case "bubbleColumnMode": 
            case "fishMode": 
            case "dolphinMode": 
            case "drownedMode": 
            case "tridentMode": 
            case "crossbowMode": 
            case "turtleMode": 
            case "axolotlMode": 
            case "catMode": 
            case "foxMode": 
            case "allayMode": 
            case "pandaMode": 
            case "pillagerMode": 
            case "ravagerMode": 
            case "wanderingTraderMode": 
            case "glowSquidMode": 
            case "glowItemFrameMode": 
            case "waterloggingMode": 
            case "aquaAcrobaticsMode": 
            case "gameModeSwitcherMode": {
                return FeatureMode.AUTO;
            }
        }
        return FeatureMode.ENABLED;
    }

    private static FeatureMode readMode(Configuration config, String key, String comment) {
        FeatureMode defaultMode = FFDConfig.defaultFeatureMode(key);
        String value = config.getString(key, CATEGORY_FEATURES, defaultMode.name(), comment + "\u3002\u9ed8\u8ba4\u503c\u4e3a " + defaultMode.name() + "\u3002\u53ef\u9009\u503c\uff1aENABLED\u3001DISABLED\u3001AUTO\u3002" + ("commandCompletionMode".equals(key) || "gameModeSwitcherMode".equals(key) ? "" : "ENABLED \u5173\u95ed\u81ea\u52a8\u907f\u8ba9\u5e76\u4f7f\u7528\u672c\u6a21\u7ec4\u5b9e\u73b0\uff1bAUTO \u4f1a\u9010\u4e2a\u8bc6\u522b\u5916\u90e8\u5185\u5bb9\u5355\u5143\uff0c\u5e76\u4ec5\u7531\u672c\u6a21\u7ec4\u8865\u9f50\u7f3a\u5931\u5185\u5bb9\u3002"), new String[]{"ENABLED", "DISABLED", "AUTO"});
        return FeatureMode.parse(value, defaultMode);
    }

    private static FeatureMode readNonAvoidingMode(Configuration config, String key, String comment) {
        Property property = config.get(CATEGORY_FEATURES, key, "ENABLED", comment + "\u3002\u9ed8\u8ba4\u503c\u4e3a ENABLED\u3002\u53ef\u9009\u503c\uff1aENABLED\u3001DISABLED\u3002");
        property.setValidValues(new String[]{"ENABLED", "DISABLED"});
        FeatureMode mode = FeatureMode.parse(property.getString());
        if (mode == FeatureMode.AUTO) {
            property.set("ENABLED");
            return FeatureMode.ENABLED;
        }
        return mode == FeatureMode.DISABLED ? FeatureMode.DISABLED : FeatureMode.ENABLED;
    }

    public static boolean isRawOreMaterialEnabled(String material) {
        if (material == null) {
            return false;
        }
        Boolean enabled = rawOreMaterialStates.get(material.trim().toLowerCase(Locale.ROOT));
        return enabled == null || enabled != false;
    }

    public static boolean isWaterloggingEnabled() {
        if (waterloggingMode == FeatureMode.DISABLED) {
            return false;
        }
        if (waterloggingMode == FeatureMode.AUTO) {
            return !Loader.isModLoaded((String)"fluidlogged_api");
        }
        return true;
    }

    public static boolean isAquaAcrobaticsCompatibilityEnabled() {
        if (!Loader.isModLoaded((String)"aquaacrobatics")) {
            return false;
        }
        return aquaAcrobaticsMode == FeatureMode.ENABLED || aquaAcrobaticsMode == FeatureMode.AUTO;
    }

    public static boolean isConduitFrameBlock(IBlockState state) {
        int metadata;
        if (state == null || state.func_177230_c() == null || state.func_177230_c().getRegistryName() == null || conduitFrameBlocks == null) {
            return false;
        }
        ResourceLocation registryName = state.func_177230_c().getRegistryName();
        try {
            metadata = state.func_177230_c().func_176201_c(state);
        }
        catch (RuntimeException ignored) {
            metadata = -1;
        }
        for (String entry : conduitFrameBlocks) {
            ResourceLocation configured;
            String value;
            if (entry == null || (value = entry.trim()).isEmpty()) continue;
            int separator = value.lastIndexOf(58);
            String id = value;
            Integer requestedMetadata = null;
            if (separator > 0 && separator < value.length() - 1) {
                String suffix = value.substring(separator + 1).trim();
                try {
                    requestedMetadata = Integer.valueOf(suffix);
                    id = value.substring(0, separator).trim();
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
            try {
                configured = new ResourceLocation(id);
            }
            catch (IllegalArgumentException ignored) {
                continue;
            }
            Block configuredBlock = (Block)ForgeRegistries.BLOCKS.getValue(configured);
            if (configuredBlock != state.func_177230_c() || requestedMetadata != null && requestedMetadata != metadata) continue;
            return true;
        }
        return false;
    }

    public static boolean isConfiguredEntity(String[] entries, Entity entity) {
        if (entries == null || entity == null) {
            return false;
        }
        ResourceLocation id = EntityList.func_191301_a((Entity)entity);
        if (id == null) {
            return false;
        }
        String normalized = id.toString().toLowerCase(Locale.ROOT);
        for (String entry : entries) {
            if (entry == null || !normalized.equals(entry.trim().toLowerCase(Locale.ROOT))) continue;
            return true;
        }
        return false;
    }

    public static boolean isConfiguredItem(String[] entries, ItemStack stack) {
        if (entries == null || stack == null || stack.func_190926_b() || stack.func_77973_b() == null || stack.func_77973_b().getRegistryName() == null) {
            return false;
        }
        int metadata = stack.func_77960_j();
        for (String entry : entries) {
            ResourceLocation configured;
            String value;
            if (entry == null || (value = entry.trim()).isEmpty()) continue;
            int separator = value.lastIndexOf(58);
            String configuredId = value;
            Integer requestedMetadata = null;
            if (separator > 0 && separator < value.length() - 1) {
                String suffix = value.substring(separator + 1).trim();
                try {
                    requestedMetadata = Integer.valueOf(suffix);
                    configuredId = value.substring(0, separator).trim();
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
            try {
                configured = new ResourceLocation(configuredId);
            }
            catch (IllegalArgumentException ignored) {
                continue;
            }
            Item configuredItem = (Item)ForgeRegistries.ITEMS.getValue(configured);
            if (configuredItem != stack.func_77973_b() || requestedMetadata != null && requestedMetadata != metadata) continue;
            return true;
        }
        return false;
    }

    public static ResourceLocation getDrownedTransformationTarget(Entity entity) {
        if (entity == null) {
            return null;
        }
        ResourceLocation source = EntityList.func_191301_a((Entity)entity);
        ResourceLocation target = source == null ? null : drownedTransformationTargets.get(source);
        Class targetClass = target == null ? null : EntityList.getClass((ResourceLocation)target);
        return targetClass != null && EntityLivingBase.class.isAssignableFrom(targetClass) ? target : null;
    }

    public static boolean isTurtleEntity(Entity entity) {
        if (entity == null) {
            return false;
        }
        ResourceLocation id = EntityList.func_191301_a((Entity)entity);
        if (id == null) {
            return false;
        }
        String path = id.func_110623_a();
        return "turtle".equals(path) || "sea_turtle".equals(path);
    }

    public static boolean isFluidAllowed(Fluid fluid) {
        FluidloggingScope scope;
        if (!FFDConfig.isWaterloggingEnabled() || fluid == null || fluid.getBlock() == null) {
            return false;
        }
        FluidloggingScope fluidloggingScope = scope = FFDConfig.fluidloggingScope == null ? FluidloggingScope.WATER : FFDConfig.fluidloggingScope;
        if (scope == FluidloggingScope.WATER) {
            return fluid == FluidRegistry.WATER;
        }
        if (scope == FluidloggingScope.ALL_FLUIDS) {
            return true;
        }
        boolean listed = FFDConfig.isFluidListed(fluid);
        return scope == FluidloggingScope.WHITELIST ? listed : !listed;
    }

    private static boolean isFluidListed(Fluid fluid) {
        if (fluidloggingFluidList == null) {
            return false;
        }
        String fluidName = fluid.getName();
        String blockName = fluid.getBlock() == null || fluid.getBlock().getRegistryName() == null ? null : fluid.getBlock().getRegistryName().toString();
        for (String entry : fluidloggingFluidList) {
            String normalized;
            if (entry == null || !(normalized = entry.trim()).equalsIgnoreCase(fluidName) && (blockName == null || !normalized.equalsIgnoreCase(blockName))) continue;
            return true;
        }
        return false;
    }

    public static boolean isAdditionalWaterloggingBlock(Block block) {
        if (block == null || block.getRegistryName() == null) {
            return false;
        }
        for (String name : waterloggingAdditionalBlocks) {
            if (name == null || !block.getRegistryName().toString().equals(name.trim())) continue;
            return true;
        }
        return false;
    }

    public static synchronized void receiveFluidPolicy(World world, NBTTagCompound policy) {
        if (world.field_72995_K) {
            remoteFluidPolicies.put(world, policy.func_74737_b());
        }
    }

    public static NBTTagCompound fluidPolicy() {
        NBTTagCompound policy = new NBTTagCompound();
        policy.func_74757_a("Enabled", FFDConfig.isWaterloggingEnabled());
        policy.func_74778_a("Scope", fluidloggingScope == null ? "WATER" : fluidloggingScope.name());
        NBTTagList blocks = new NBTTagList();
        for (String value : waterloggingAdditionalBlocks) {
            blocks.func_74742_a((NBTBase)new NBTTagString(value));
        }
        policy.func_74782_a("Blocks", (NBTBase)blocks);
        NBTTagList fluids = new NBTTagList();
        for (String value : fluidloggingFluidList) {
            fluids.func_74742_a((NBTBase)new NBTTagString(value));
        }
        policy.func_74782_a("Fluids", (NBTBase)fluids);
        return policy;
    }

    public static synchronized boolean isAdditionalWaterloggingBlock(IBlockAccess access, Block block) {
        World world = FFDFluidloggedData.resolveWorld(access);
        NBTTagCompound policy = remoteFluidPolicies.get(world);
        if (policy == null) {
            return FFDConfig.isAdditionalWaterloggingBlock(block);
        }
        if (!policy.func_74767_n("Enabled") || block.getRegistryName() == null) {
            return false;
        }
        NBTTagList list = policy.func_150295_c("Blocks", 8);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            if (!block.getRegistryName().toString().equals(list.func_150307_f(i).trim())) continue;
            return true;
        }
        return false;
    }

    public static synchronized boolean isFluidAllowed(IBlockAccess access, Fluid fluid) {
        World world = FFDFluidloggedData.resolveWorld(access);
        NBTTagCompound policy = remoteFluidPolicies.get(world);
        if (policy == null) {
            return FFDConfig.isFluidAllowed(fluid);
        }
        if (!policy.func_74767_n("Enabled") || fluid == null || fluid.getBlock() == null) {
            return false;
        }
        FluidloggingScope scope = FluidloggingScope.parse(policy.func_74779_i("Scope"));
        if (scope == FluidloggingScope.WATER) {
            return fluid == FluidRegistry.WATER;
        }
        if (scope == FluidloggingScope.ALL_FLUIDS) {
            return true;
        }
        boolean listed = false;
        NBTTagList list = policy.func_150295_c("Fluids", 8);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            String name = list.func_150307_f(i).trim();
            listed |= name.equalsIgnoreCase(fluid.getName()) || name.equalsIgnoreCase(String.valueOf(fluid.getBlock().getRegistryName()));
        }
        return scope == FluidloggingScope.WHITELIST ? listed : !listed;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static synchronized void allowMigratedFluid(Block host, Fluid fluid) throws IOException {
        FluidloggingScope scope;
        if (configurationFile == null) {
            throw new IOException("Configuration path is unavailable");
        }
        LinkedHashSet<String> blocks = new LinkedHashSet<String>(Arrays.asList(waterloggingAdditionalBlocks));
        if (!WaterloggedBlockApi.canBeWaterlogged(host.func_176223_P())) {
            blocks.add(host.getRegistryName().toString());
        }
        ArrayList<String> fluids = new ArrayList<String>(Arrays.asList(fluidloggingFluidList));
        FluidloggingScope fluidloggingScope = scope = FFDConfig.fluidloggingScope == null ? FluidloggingScope.WATER : FFDConfig.fluidloggingScope;
        if (scope == FluidloggingScope.WATER && fluid != FluidRegistry.WATER) {
            scope = FluidloggingScope.WHITELIST;
            fluids.clear();
            fluids.add("water");
            fluids.add(fluid.getName());
        } else if (scope == FluidloggingScope.WHITELIST && !FFDConfig.isFluidListed(fluid)) {
            fluids.add(fluid.getName());
        } else if (scope == FluidloggingScope.BLACKLIST) {
            String blockName = fluid.getBlock().getRegistryName().toString();
            fluids.removeIf(name -> name.trim().equalsIgnoreCase(fluid.getName()) || name.trim().equalsIgnoreCase(blockName));
        }
        Path target = configurationFile.toPath().toAbsolutePath();
        Path staged = Files.createTempFile(target.getParent(), "ffd-migration-", ".cfg", new FileAttribute[0]);
        try {
            if (Files.exists(target, new LinkOption[0])) {
                Files.copy(target, staged, StandardCopyOption.REPLACE_EXISTING);
            }
            Configuration config = new Configuration(staged.toFile());
            config.get(CATEGORY_FEATURES, "waterloggingAdditionalBlocks", new String[0]).set(blocks.toArray(new String[0]));
            config.get(CATEGORY_FEATURES, "fluidloggingScope", "WATER").set(scope.name());
            config.get(CATEGORY_FEATURES, "fluidloggingFluidList", new String[0]).set(fluids.toArray(new String[0]));
            if (waterloggingMode == FeatureMode.DISABLED) {
                config.get(CATEGORY_FEATURES, "waterloggingMode", "AUTO").set("AUTO");
            }
            config.save();
            Configuration verify = new Configuration(staged.toFile());
            if (!Arrays.equals(verify.get(CATEGORY_FEATURES, "waterloggingAdditionalBlocks", new String[0]).getStringList(), blocks.toArray(new String[0])) || !scope.name().equals(verify.get(CATEGORY_FEATURES, "fluidloggingScope", "WATER").getString()) || !Arrays.equals(verify.get(CATEGORY_FEATURES, "fluidloggingFluidList", new String[0]).getStringList(), fluids.toArray(new String[0])) || "DISABLED".equals(verify.get(CATEGORY_FEATURES, "waterloggingMode", "AUTO").getString())) {
                throw new IOException("Could not persist migration configuration");
            }
            try {
                Files.move(staged, target, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            }
            catch (AtomicMoveNotSupportedException unsupported) {
                Files.move(staged, target, StandardCopyOption.REPLACE_EXISTING);
            }
        }
        finally {
            Files.deleteIfExists(staged);
        }
        waterloggingAdditionalBlocks = blocks.toArray(new String[0]);
        FFDConfig.fluidloggingScope = scope;
        fluidloggingFluidList = fluids.toArray(new String[0]);
        if (waterloggingMode == FeatureMode.DISABLED) {
            waterloggingMode = FeatureMode.AUTO;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static synchronized int applyAgreedAutoCompatibilityPreset() throws IOException {
        Object[] preset;
        if (configurationFile == null) {
            throw new IOException("Configuration path is unavailable");
        }
        try (InputStream stream = FFDConfig.class.getResourceAsStream("/assets/farmers_future_delight/compatibility/agreed_auto_compatibility.json");){
            if (stream == null) {
                throw new IOException("Compatibility preset is unavailable");
            }
            preset = (String[])new Gson().fromJson((Reader)new InputStreamReader(stream, StandardCharsets.UTF_8), String[].class);
        }
        catch (JsonParseException invalid) {
            throw new IOException("Invalid compatibility preset", invalid);
        }
        if (preset == null || preset.length == 0) {
            throw new IOException("Compatibility preset is empty");
        }
        for (String string : preset) {
            if (FFDConfig.autoCompatibilityKey(string) != null) continue;
            throw new IOException("Invalid compatibility preset entry: " + string);
        }
        Path target = configurationFile.toPath().toAbsolutePath();
        Path staged = Files.createTempFile(target.getParent(), "ffd-compat-", ".cfg", new FileAttribute[0]);
        try {
            if (Files.exists(target, new LinkOption[0])) {
                Files.copy(target, staged, StandardCopyOption.REPLACE_EXISTING);
            }
            Configuration config = new Configuration(staged.toFile());
            config.get(CATEGORY_FEATURES, "autoCompatibilityToggles", (String[])preset, FFDConfig.bilingualPropertyComment(AUTO_COMPATIBILITY_COMMENT, CATEGORY_FEATURES, "autoCompatibilityToggles")).set((String[])preset);
            config.save();
            Configuration configuration = new Configuration(staged.toFile());
            if (!Arrays.equals(preset, configuration.get(CATEGORY_FEATURES, "autoCompatibilityToggles", new String[0]).getStringList())) {
                throw new IOException("Could not persist compatibility preset");
            }
            try {
                Files.move(staged, target, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            }
            catch (AtomicMoveNotSupportedException unsupported) {
                Files.move(staged, target, StandardCopyOption.REPLACE_EXISTING);
            }
        }
        finally {
            Files.deleteIfExists(staged);
        }
        return preset.length;
    }

    public static boolean isCommandCompletionEnabled() {
        if (commandCompletionMode == FeatureMode.DISABLED || Loader.isModLoaded((String)"salutation")) {
            return false;
        }
        if (commandCompletionMode == FeatureMode.AUTO) {
            return !FFDConfig.isCleanroomLoaderPresent();
        }
        return true;
    }

    public static boolean isGameModeSwitcherEnabled() {
        return gameModeSwitcherMode == FeatureMode.ENABLED || gameModeSwitcherMode == FeatureMode.AUTO && !Loader.isModLoaded((String)"futuremc");
    }

    private static boolean isCleanroomLoaderPresent() {
        if (Loader.isModLoaded((String)"cleanroomloader")) {
            return true;
        }
        try {
            Class.forName("com.cleanroommc.cleanmix.service.CleanMixService", false, FFDConfig.class.getClassLoader());
            return true;
        }
        catch (ClassNotFoundException | LinkageError ignored) {
            return false;
        }
    }

    public static boolean isAutoCompatibilityEnabled(String contentPath, String modId) {
        if (contentPath == null || contentPath.trim().isEmpty() || modId == null || modId.trim().isEmpty()) {
            return true;
        }
        String key = contentPath.trim().toLowerCase(Locale.ROOT) + "@" + modId.trim().toLowerCase(Locale.ROOT);
        Boolean enabled = autoCompatibilityStates.get(key);
        return enabled == null || enabled != false;
    }

    private static Map<String, Boolean> parseAutoCompatibilityStates(String[] entries) {
        HashMap<String, Boolean> states = new HashMap<String, Boolean>();
        if (entries == null) {
            return states;
        }
        for (String entry : entries) {
            if (entry == null) continue;
            int separator = entry.indexOf(61);
            int providerSeparator = entry.lastIndexOf(64, separator < 0 ? entry.length() : separator);
            if (separator <= 0 || providerSeparator <= 0 || providerSeparator >= separator - 1 || separator >= entry.length() - 1) continue;
            String contentPath = entry.substring(0, providerSeparator).trim().toLowerCase(Locale.ROOT);
            String modId = entry.substring(providerSeparator + 1, separator).trim().toLowerCase(Locale.ROOT);
            String value = entry.substring(separator + 1).trim();
            if (contentPath.isEmpty() || modId.isEmpty() || !"true".equalsIgnoreCase(value) && !"false".equalsIgnoreCase(value)) continue;
            states.put(contentPath + "@" + modId, Boolean.parseBoolean(value));
        }
        return states;
    }

    private static String[] mergeAutoCompatibilityDefaults(String[] defaults, String[] configured) {
        LinkedHashMap<String, String> merged = new LinkedHashMap<String, String>();
        FFDConfig.addAutoCompatibilityEntries(merged, defaults, false);
        FFDConfig.addAutoCompatibilityEntries(merged, configured, true);
        return merged.values().toArray(new String[0]);
    }

    private static void addAutoCompatibilityEntries(Map<String, String> entries, String[] values, boolean override) {
        if (values == null) {
            return;
        }
        for (String value : values) {
            String key = FFDConfig.autoCompatibilityKey(value);
            if (key == null || !override && entries.containsKey(key)) continue;
            entries.put(key, value.trim());
        }
    }

    private static String autoCompatibilityKey(String value) {
        if (value == null) {
            return null;
        }
        int separator = value.indexOf(61);
        int providerSeparator = value.lastIndexOf(64, separator < 0 ? value.length() : separator);
        if (separator <= 0 || providerSeparator <= 0 || providerSeparator >= separator - 1 || separator >= value.length() - 1) {
            return null;
        }
        String contentPath = value.substring(0, providerSeparator).trim().toLowerCase(Locale.ROOT);
        String modId = value.substring(providerSeparator + 1, separator).trim().toLowerCase(Locale.ROOT);
        String setting = value.substring(separator + 1).trim();
        if (contentPath.isEmpty() || modId.isEmpty() || !"true".equalsIgnoreCase(setting) && !"false".equalsIgnoreCase(setting)) {
            return null;
        }
        return contentPath + "@" + modId;
    }

    public static boolean isDeepslateCompatEnabled(String key) {
        if (key == null) {
            return true;
        }
        if (deepslateCompatToggles == null) {
            return true;
        }
        String normalized = key.trim().toLowerCase(Locale.ROOT);
        for (String entry : deepslateCompatToggles) {
            int separator;
            if (entry == null || (separator = entry.indexOf(61)) <= 0 || separator >= entry.length() - 1 || !normalized.equals(entry.substring(0, separator).trim().toLowerCase(Locale.ROOT))) continue;
            return Boolean.parseBoolean(entry.substring(separator + 1).trim());
        }
        return true;
    }

    public static DeepslateGeneration deepslateCompatGeneration(String key, int defaultCount, int defaultSize, int defaultMinY, int defaultMaxY, boolean defaultTrapezoid, float defaultDiscardChance, int defaultPlateau) {
        DeepslateGeneration result = new DeepslateGeneration(defaultCount, defaultSize, defaultMinY, defaultMaxY, defaultTrapezoid, defaultDiscardChance, defaultPlateau);
        if (key == null || deepslateCompatGenerationToggles == null) {
            return result;
        }
        String normalized = key.trim().toLowerCase(Locale.ROOT);
        for (String entry : deepslateCompatGenerationToggles) {
            int separator;
            if (entry == null || (separator = entry.indexOf(61)) <= 0 || separator >= entry.length() - 1 || !normalized.equals(entry.substring(0, separator).trim().toLowerCase(Locale.ROOT))) continue;
            String[] values = entry.substring(separator + 1).split(",");
            if (values.length != 2 && values.length != 5 && values.length != 6 && values.length != 7) {
                return result;
            }
            try {
                int count = Integer.parseInt(values[0].trim());
                int size = Integer.parseInt(values[1].trim());
                if (count >= 0 && count <= 1000 && size >= 1 && size <= 64) {
                    int minY = defaultMinY;
                    int maxY = defaultMaxY;
                    boolean trapezoid = defaultTrapezoid;
                    float discardChance = defaultDiscardChance;
                    int plateau = defaultPlateau;
                    if (values.length >= 5) {
                        minY = Integer.parseInt(values[2].trim());
                        maxY = Integer.parseInt(values[3].trim());
                        String distribution = values[4].trim().toLowerCase(Locale.ROOT);
                        if ("uniform".equals(distribution)) {
                            trapezoid = false;
                        } else if ("trapezoid".equals(distribution)) {
                            trapezoid = true;
                        } else {
                            return result;
                        }
                    }
                    if (values.length >= 6) {
                        discardChance = Float.parseFloat(values[5].trim());
                    }
                    if (values.length == 7) {
                        plateau = Integer.parseInt(values[6].trim());
                    }
                    if (minY < -320 || maxY > 319 || minY > maxY || Float.isNaN(discardChance) || Float.isInfinite(discardChance) || discardChance < 0.0f || discardChance > 1.0f || plateau < 0 || !trapezoid && plateau != 0) {
                        return result;
                    }
                    return new DeepslateGeneration(count, size, minY, maxY, trapezoid, discardChance, plateau);
                }
            }
            catch (NumberFormatException ignored) {
                return result;
            }
            return result;
        }
        return result;
    }

    private static String[] defaultRawOreMaterialToggles() {
        String[] defaults = new String[FFDRawOres.NAMES.length];
        for (int i = 0; i < FFDRawOres.NAMES.length; ++i) {
            defaults[i] = FFDRawOres.NAMES[i] + "=true";
        }
        return defaults;
    }

    private static Map<String, Boolean> defaultRawOreMaterialStates() {
        HashMap<String, Boolean> states = new HashMap<String, Boolean>();
        for (String material : FFDRawOres.NAMES) {
            states.put(material, true);
        }
        return states;
    }

    private static Map<String, Boolean> parseRawOreMaterialStates(String[] entries) {
        Map<String, Boolean> states = FFDConfig.defaultRawOreMaterialStates();
        if (entries == null) {
            return states;
        }
        for (String entry : entries) {
            int separator;
            if (entry == null || (separator = entry.indexOf(61)) <= 0 || separator >= entry.length() - 1) continue;
            String material = entry.substring(0, separator).trim().toLowerCase(Locale.ROOT);
            String value = entry.substring(separator + 1).trim().toLowerCase(Locale.ROOT);
            if (!material.matches("[a-z0-9][a-z0-9_]{0,47}") || !"true".equals(value) && !"false".equals(value)) continue;
            states.put(material, Boolean.parseBoolean(value));
        }
        return states;
    }

    private static int readSeagrassAttempts(Configuration config, String key, int defaultValue, String biome) {
        return config.getInt(key, CATEGORY_WORLDGEN, defaultValue, 0, 1000, biome + "\u6bcf\u533a\u5757\u6d77\u8349\u751f\u6210\u5c1d\u8bd5\u6b21\u6570\uff0c1.13.2 \u9ed8\u8ba4\u4e3a " + defaultValue + "\u3002");
    }

    private static int readTallPercent(Configuration config, String key, int defaultValue, String biome) {
        return config.getInt(key, CATEGORY_WORLDGEN, defaultValue, 0, 100, biome + "\u751f\u6210\u9ad8\u6d77\u8349\u7684\u767e\u5206\u6bd4\uff0c1.13.2 \u9ed8\u8ba4\u4e3a " + defaultValue + "% \u3002");
    }

    private static int oreCount(Configuration config, String key, int defaultValue, String feature) {
        return config.getInt(key, CATEGORY_WORLDGEN, defaultValue, 0, 1000, feature + "\u6bcf\u533a\u5757\u751f\u6210\u5c1d\u8bd5\u6b21\u6570\uff1b26.3 \u9ed8\u8ba4\u503c\u4e3a " + defaultValue + "\u3002");
    }

    static {
        waterloggingAdditionalBlocks = new String[0];
        gameModeSwitcherMode = FeatureMode.AUTO;
        scheduledFunctionPermissionLevel = 2;
        creativeInventoryMode = CreativeInventoryMode.MODERN;
        cookingRecipeBook = true;
        modernVillagerSystem = true;
        menuPanorama = "RESOURCE_PACK";
        modernBabyModels = true;
        modernBedSpawn = true;
        drownedTransformationTargets = Collections.emptyMap();
        modernVillageGeneration = true;
        rawOreMaterialStates = FFDConfig.defaultRawOreMaterialStates();
        autoCompatibilityStates = new HashMap<String, Boolean>();
        remoteFluidPolicies = new WeakHashMap<World, NBTTagCompound>();
    }

    public static final class DeepslateGeneration {
        private final int count;
        private final int size;
        private final int minY;
        private final int maxY;
        private final boolean trapezoid;
        private final float discardChance;
        private final int plateau;

        public DeepslateGeneration(int count, int size, int minY, int maxY, boolean trapezoid, float discardChance, int plateau) {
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

    public static enum FluidloggingScope {
        WATER,
        ALL_FLUIDS,
        WHITELIST,
        BLACKLIST;


        public static FluidloggingScope parse(String value) {
            try {
                return FluidloggingScope.valueOf(value.trim().toUpperCase(Locale.ROOT));
            }
            catch (IllegalArgumentException ex) {
                return WATER;
            }
        }
    }

    public static enum WaterVisualMode {
        MODERN,
        LEGACY;


        public static WaterVisualMode parse(String value) {
            try {
                return WaterVisualMode.valueOf(value.trim().toUpperCase(Locale.ROOT));
            }
            catch (IllegalArgumentException ex) {
                return MODERN;
            }
        }
    }

    public static enum CreativeInventoryMode {
        MOD_TAB,
        CLASSIC,
        MODERN;


        public static CreativeInventoryMode parse(String value) {
            try {
                return CreativeInventoryMode.valueOf(value.trim().toUpperCase(Locale.ROOT));
            }
            catch (IllegalArgumentException ex) {
                return MODERN;
            }
        }
    }

    public static enum CloudHeightMode {
        DISABLED,
        CAVES_CLIFFS_ONLY,
        ALL_WORLDS;


        public static CloudHeightMode parse(String value) {
            try {
                return CloudHeightMode.valueOf(value.trim().toUpperCase(Locale.ROOT));
            }
            catch (IllegalArgumentException ex) {
                return CAVES_CLIFFS_ONLY;
            }
        }
    }

    public static enum FeatureMode {
        ENABLED,
        DISABLED,
        AUTO;


        public static FeatureMode parse(String value) {
            return FeatureMode.parse(value, ENABLED);
        }

        public static FeatureMode parse(String value, FeatureMode defaultMode) {
            try {
                return FeatureMode.valueOf(value.trim().toUpperCase());
            }
            catch (IllegalArgumentException ex) {
                return defaultMode;
            }
        }
    }
}

