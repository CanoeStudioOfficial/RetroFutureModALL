/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockCake
 *  net.minecraft.block.BlockDirt
 *  net.minecraft.block.BlockDirt$DirtType
 *  net.minecraft.block.BlockFire
 *  net.minecraft.block.BlockLog
 *  net.minecraft.block.BlockLog$EnumAxis
 *  net.minecraft.block.BlockRotatedPillar
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityAgeable
 *  net.minecraft.entity.EntityCreature
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.EnumCreatureType
 *  net.minecraft.entity.ai.EntityAIAvoidEntity
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAINearestAttackableTarget
 *  net.minecraft.entity.ai.EntityAITasks$EntityAITaskEntry
 *  net.minecraft.entity.ai.EntityAITempt
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.monster.EntityCreeper
 *  net.minecraft.entity.monster.EntityGuardian
 *  net.minecraft.entity.monster.EntityIronGolem
 *  net.minecraft.entity.monster.EntityPigZombie
 *  net.minecraft.entity.passive.EntityChicken
 *  net.minecraft.entity.passive.EntityOcelot
 *  net.minecraft.entity.passive.EntityParrot
 *  net.minecraft.entity.passive.EntitySheep
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.entity.passive.EntityWolf
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.entity.projectile.EntityArrow
 *  net.minecraft.entity.projectile.EntityFireball
 *  net.minecraft.entity.projectile.EntityPotion
 *  net.minecraft.entity.projectile.EntityThrowable
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.init.MobEffects
 *  net.minecraft.init.PotionTypes
 *  net.minecraft.init.SoundEvents
 *  net.minecraft.inventory.ContainerRepair
 *  net.minecraft.item.EnumDyeColor
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemAxe
 *  net.minecraft.item.ItemBlock
 *  net.minecraft.item.ItemHoe
 *  net.minecraft.item.ItemShears
 *  net.minecraft.item.ItemSpade
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.potion.PotionUtils
 *  net.minecraft.stats.StatList
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.tileentity.TileEntityFlowerPot
 *  net.minecraft.tileentity.TileEntitySign
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Axis
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.util.math.RayTraceResult$Type
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.village.MerchantRecipe
 *  net.minecraft.village.MerchantRecipeList
 *  net.minecraft.world.EnumSkyBlock
 *  net.minecraft.world.GameRules
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.Biome$SpawnListEntry
 *  net.minecraftforge.event.AnvilUpdateEvent
 *  net.minecraftforge.event.ForgeEventFactory
 *  net.minecraftforge.event.entity.EntityJoinWorldEvent
 *  net.minecraftforge.event.entity.PlaySoundAtEntityEvent
 *  net.minecraftforge.event.entity.ProjectileImpactEvent
 *  net.minecraftforge.event.entity.living.LivingDamageEvent
 *  net.minecraftforge.event.entity.living.LivingDropsEvent
 *  net.minecraftforge.event.entity.living.LivingEvent$LivingJumpEvent
 *  net.minecraftforge.event.entity.living.LivingEvent$LivingUpdateEvent
 *  net.minecraftforge.event.entity.living.LivingSpawnEvent$CheckSpawn
 *  net.minecraftforge.event.entity.player.FillBucketEvent
 *  net.minecraftforge.event.entity.player.PlayerContainerEvent$Open
 *  net.minecraftforge.event.entity.player.PlayerEvent$BreakSpeed
 *  net.minecraftforge.event.entity.player.PlayerEvent$StartTracking
 *  net.minecraftforge.event.entity.player.PlayerInteractEvent$EntityInteract
 *  net.minecraftforge.event.entity.player.PlayerInteractEvent$LeftClickBlock
 *  net.minecraftforge.event.entity.player.PlayerInteractEvent$RightClickBlock
 *  net.minecraftforge.event.furnace.FurnaceFuelBurnTimeEvent
 *  net.minecraftforge.event.world.BlockEvent$HarvestDropsEvent
 *  net.minecraftforge.event.world.BlockEvent$PlaceEvent
 *  net.minecraftforge.event.world.ChunkDataEvent$Load
 *  net.minecraftforge.event.world.ChunkDataEvent$Save
 *  net.minecraftforge.event.world.ExplosionEvent$Detonate
 *  net.minecraftforge.event.world.WorldEvent$Load
 *  net.minecraftforge.event.world.WorldEvent$PotentialSpawns
 *  net.minecraftforge.fluids.Fluid
 *  net.minecraftforge.fluids.FluidActionResult
 *  net.minecraftforge.fluids.FluidStack
 *  net.minecraftforge.fluids.FluidTank
 *  net.minecraftforge.fluids.FluidUtil
 *  net.minecraftforge.fluids.capability.IFluidHandler
 *  net.minecraftforge.fluids.capability.IFluidHandlerItem
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 *  net.minecraftforge.fml.common.eventhandler.Event$Result
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.common.gameevent.TickEvent$WorldTickEvent
 *  net.minecraftforge.items.ItemHandlerHelper
 *  net.minecraftforge.oredict.OreDictionary
 */
package xy177.farmersfuturedelight.common;

import com.google.common.base.Predicate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockCake;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.BlockFire;
import net.minecraft.block.BlockLog;
import net.minecraft.block.BlockRotatedPillar;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.entity.ai.EntityAIAvoidEntity;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAITasks;
import net.minecraft.entity.ai.EntityAITempt;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityGuardian;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.passive.EntityChicken;
import net.minecraft.entity.passive.EntityOcelot;
import net.minecraft.entity.passive.EntityParrot;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.init.MobEffects;
import net.minecraft.init.PotionTypes;
import net.minecraft.init.SoundEvents;
import net.minecraft.inventory.ContainerRepair;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemHoe;
import net.minecraft.item.ItemShears;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionUtils;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityFlowerPot;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.village.MerchantRecipeList;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.GameRules;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.event.AnvilUpdateEvent;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.event.entity.PlaySoundAtEntityEvent;
import net.minecraftforge.event.entity.ProjectileImpactEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.LivingSpawnEvent;
import net.minecraftforge.event.entity.player.FillBucketEvent;
import net.minecraftforge.event.entity.player.PlayerContainerEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.furnace.FurnaceFuelBurnTimeEvent;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.event.world.ChunkDataEvent;
import net.minecraftforge.event.world.ExplosionEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidActionResult;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidTank;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.oredict.OreDictionary;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.FFDBlockLootTables;
import xy177.farmersfuturedelight.common.FFDCompat;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.FFDPortingGameRules;
import xy177.farmersfuturedelight.common.FFDSignText;
import xy177.farmersfuturedelight.common.advancement.FFDAdvancements;
import xy177.farmersfuturedelight.common.block.BlockAmethyst;
import xy177.farmersfuturedelight.common.block.BlockBell;
import xy177.farmersfuturedelight.common.block.BlockBigDripleaf;
import xy177.farmersfuturedelight.common.block.BlockCampfire;
import xy177.farmersfuturedelight.common.block.BlockCaveVines;
import xy177.farmersfuturedelight.common.block.BlockCoralPlant;
import xy177.farmersfuturedelight.common.block.BlockCoralWallFan;
import xy177.farmersfuturedelight.common.block.BlockKelpHead;
import xy177.farmersfuturedelight.common.block.BlockMud;
import xy177.farmersfuturedelight.common.block.BlockNetherVine;
import xy177.farmersfuturedelight.common.block.BlockRespawnAnchor;
import xy177.farmersfuturedelight.common.block.BlockUnderwaterPlant;
import xy177.farmersfuturedelight.common.block.CopperWeathering;
import xy177.farmersfuturedelight.common.block.WaterloggedPlantFluid;
import xy177.farmersfuturedelight.common.entity.EntityAxolotl;
import xy177.farmersfuturedelight.common.entity.EntityCat;
import xy177.farmersfuturedelight.common.entity.EntityDrowned;
import xy177.farmersfuturedelight.common.entity.EntityPiglin;
import xy177.farmersfuturedelight.common.entity.EntityTurtle;
import xy177.farmersfuturedelight.common.entity.FFDOcelotTrust;
import xy177.farmersfuturedelight.common.entity.ai.EntityAIOcelotAvoidUntrustedPlayer;
import xy177.farmersfuturedelight.common.entity.ai.EntityAITrampleTurtleEgg;
import xy177.farmersfuturedelight.common.fluid.FFDStoredFluidStates;
import xy177.farmersfuturedelight.common.item.INetheriteItem;
import xy177.farmersfuturedelight.common.network.FFDNetwork;
import xy177.farmersfuturedelight.common.raid.FFDRaidCaptains;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDCustomRawOres;
import xy177.farmersfuturedelight.common.registry.FFDCustomStrippedWoods;
import xy177.farmersfuturedelight.common.registry.FFDEntities;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDModernVillagerTrades;
import xy177.farmersfuturedelight.common.registry.FFDPotions;
import xy177.farmersfuturedelight.common.registry.FFDProfessionWorkstations;
import xy177.farmersfuturedelight.common.registry.FFDRawOreDropHooks;
import xy177.farmersfuturedelight.common.registry.FFDRawOres;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.registry.FFDStats;
import xy177.farmersfuturedelight.common.registry.FFDTradeConfiguration;
import xy177.farmersfuturedelight.common.registry.FFDVillagerHomes;
import xy177.farmersfuturedelight.common.registry.FFDVillagerTypes;
import xy177.farmersfuturedelight.common.registry.FFDWorkstationLifecycle;
import xy177.farmersfuturedelight.common.tile.TileEntityHangingSign;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiome;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeManager;
import xy177.farmersfuturedelight.common.world.deep.DeepCaves;
import xy177.farmersfuturedelight.core.FFDGameplayHooks;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDGameplayEvents {
    private static final ResourceLocation DEEPER_DEPTHS_COPPER_ORE = new ResourceLocation("deeperdepths", "copper_ore");
    private static final String AXOLOTL_GUARDIAN_AI_TAG = "farmers_future_delight.axolotlGuardianAi";
    private static final String DROWNED_SUBMERGED_TICKS_TAG = "farmers_future_delight.drownedSubmergedTicks";
    private static final String DROWNED_CONVERSION_TICKS_TAG = "farmers_future_delight.drownedConversionTicks";
    public static final String DROWNED_CONVERTING_TAG = "farmers_future_delight.drownedConverting";
    private static final String PORTAL_ARROW_SHOOTER = "ffdPortalArrowShooter";
    private static final double SLOW_FALLING_GRAVITY_COMPENSATION = 0.07;
    private static Biome.SpawnListEntry dripstoneDrownedSpawn;

    @SubscribeEvent(priority=EventPriority.HIGHEST)
    public static void onAnchorExplosion(ExplosionEvent.Detonate event) {
        BlockRespawnAnchor.protectWaterloggedExplosion(event);
    }

    @SubscribeEvent
    public static void onAnvilContainerOpen(PlayerContainerEvent.Open event) {
        if (!event.getEntityPlayer().field_70170_p.field_72995_K && event.getContainer() instanceof ContainerRepair && ((ContainerRepair)event.getContainer()).func_75145_c(event.getEntityPlayer())) {
            event.getEntityPlayer().func_71029_a(FFDStats.ANVIL_INTERACTION);
        }
    }

    @SubscribeEvent
    public static void onNetheriteItemEntityJoin(EntityJoinWorldEvent event) {
        if (!(event.getEntity() instanceof EntityItem)) {
            return;
        }
        ItemStack stack = ((EntityItem)event.getEntity()).func_92059_d();
        if (!stack.func_190926_b() && stack.func_77973_b() instanceof INetheriteItem) {
            ObfuscationReflectionHelper.setPrivateValue(Entity.class, (Object)event.getEntity(), (Object)true, (String[])new String[]{"field_70178_ae", "isImmuneToFire"});
        }
    }

    public static void registerSeedFoods() {
        Set chickenFoods = (Set)ObfuscationReflectionHelper.getPrivateValue(EntityChicken.class, null, (String[])new String[]{"field_184761_bD", "TEMPTATION_ITEMS"});
        Set parrotFoods = (Set)ObfuscationReflectionHelper.getPrivateValue(EntityParrot.class, null, (String[])new String[]{"field_192016_bJ", "TAME_ITEMS"});
        Collections.addAll(chickenFoods, FFDItems.TORCHFLOWER_SEEDS, FFDItems.PITCHER_POD);
        Collections.addAll(parrotFoods, FFDItems.TORCHFLOWER_SEEDS, FFDItems.PITCHER_POD);
    }

    private FFDGameplayEvents() {
    }

    @SubscribeEvent
    public static void onWaterLightingLoad(ChunkDataEvent.Load event) {
        FFDHeightHooks.loadWaterLighting(event.getChunk(), event.getData());
    }

    @SubscribeEvent
    public static void onWaterLightingSave(ChunkDataEvent.Save event) {
        FFDHeightHooks.saveWaterLighting(event.getChunk(), event.getData());
    }

    @SubscribeEvent
    public static void onWaterLightingTick(TickEvent.WorldTickEvent event) {
        if (event.phase == TickEvent.Phase.END && !event.world.field_72995_K) {
            FFDHeightHooks.syncWaterLighting(event.world);
        }
    }

    @SubscribeEvent
    public static void onWorldLoad(WorldEvent.Load event) {
        if (event.getWorld().field_72995_K) {
            return;
        }
        GameRules rules = event.getWorld().func_82736_K();
        FFDGameplayHooks.ensureSleepingPercentageRule(rules);
        FFDGameplayHooks.ensurePortingGameRules(rules);
        FFDPortingGameRules.ensure(rules);
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onCreeperDropRecord(LivingDropsEvent event) {
        FFDGameplayHooks.dropCreeperDiscs(event);
    }

    @SubscribeEvent
    public static void onPotentialSpawns(WorldEvent.PotentialSpawns event) {
        if (event.getType() != EnumCreatureType.MONSTER || !FFDEntities.isLocalDrownedEnabled() || FFDConfig.drownedDripstoneCaveSpawnWeight <= 0 || FFDVerticalBiomeManager.getBiome(event.getWorld(), event.getPos()) != FFDVerticalBiome.DRIPSTONE_CAVES) {
            return;
        }
        Iterator iterator = event.getList().iterator();
        while (iterator.hasNext()) {
            if (((Biome.SpawnListEntry)iterator.next()).field_76300_b != EntityDrowned.class) continue;
            iterator.remove();
        }
        event.getList().add(FFDGameplayEvents.dripstoneDrownedSpawn());
    }

    private static synchronized Biome.SpawnListEntry dripstoneDrownedSpawn() {
        if (dripstoneDrownedSpawn == null || FFDGameplayEvents.dripstoneDrownedSpawn.field_76292_a != FFDConfig.drownedDripstoneCaveSpawnWeight) {
            dripstoneDrownedSpawn = new Biome.SpawnListEntry(EntityDrowned.class, FFDConfig.drownedDripstoneCaveSpawnWeight, 4, 4);
        }
        return dripstoneDrownedSpawn;
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onDeepDarkPotentialSpawns(WorldEvent.PotentialSpawns event) {
        World world = event.getWorld();
        if (!event.getList().isEmpty() && (FFDHeightHooks.isExtended(world) || DeepCaves.isDeepCaves(world)) && FFDVerticalBiomeManager.isBiome(world, event.getPos(), FFDVerticalBiome.DEEP_DARK)) {
            event.getList().clear();
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onNaturalHostileSpawn(LivingSpawnEvent.CheckSpawn event) {
        if (!FFDConfig.hostileMobsRequireZeroBlockLight || event.isSpawner() || event.getWorld().field_73011_w.func_177495_o() || FFDRaidCaptains.isEventSpawn(event.getEntityLiving()) || FFDRaidCaptains.isPatrolSpawn(event.getEntityLiving()) || event.getWorld().field_72995_K || !event.getEntityLiving().isCreatureType(EnumCreatureType.MONSTER, false)) {
            return;
        }
        BlockPos pos = new BlockPos((double)event.getX(), (double)event.getY(), (double)event.getZ());
        if (event.getWorld().func_175642_b(EnumSkyBlock.BLOCK, pos) > 0) {
            event.setResult(Event.Result.DENY);
        }
    }

    @SubscribeEvent(priority=EventPriority.HIGH)
    public static void onFireExtinguished(PlayerInteractEvent.LeftClickBlock event) {
        BlockPos pos;
        World world = event.getWorld();
        if (!(world.func_180495_p(pos = event.getPos()).func_177230_c() instanceof BlockFire) || event.getEntityPlayer().func_175149_v()) {
            return;
        }
        world.func_180498_a(event.getEntityPlayer(), 1009, pos, 0);
        world.func_175698_g(pos);
        event.setCanceled(true);
    }

    @SubscribeEvent(priority=EventPriority.HIGH)
    public static void onVanillaOreHarvested(BlockEvent.HarvestDropsEvent event) {
        int count;
        if (!FFDConfig.oresDropRawMaterials || event.isSilkTouching() || FFDBlockLootTables.hasLootTable(event.getWorld(), event.getState())) {
            return;
        }
        ItemStack ore = FFDGameplayEvents.blockStack(event.getState());
        FFDCustomRawOres.Entry custom = FFDCustomRawOres.findSource(ore);
        if (custom != null) {
            FFDGameplayEvents.replaceCustomRawOreDrop(event, ore, custom);
            return;
        }
        int index = FFDGameplayEvents.rawOreIndex(ore);
        if (index < 0 || !FFDItems.isRawOreMaterialEnabled(FFDRawOres.NAMES[index])) {
            return;
        }
        String material = FFDRawOres.NAMES[index];
        ItemStack rawStack = FFDItems.effectiveStack(FFDItems.RAW_ORE_ITEMS[index]);
        if (rawStack.func_190926_b() || FFDGameplayEvents.containsRefinedDrop(event, material) || !FFDGameplayEvents.removeOreDrops(event, ore, material)) {
            return;
        }
        int n = count = FFDRawOres.isCopper(material) ? 2 + event.getWorld().field_73012_v.nextInt(4) : FFDConfig.rawOreDropAmount;
        if (FFDConfig.denseRawOreDrop && FFDGameplayEvents.isDenseOre(ore)) {
            count *= FFDRawOreDropHooks.denseOreMultiplier(ore);
        }
        if (event.getFortuneLevel() > 0) {
            int multiplier = event.getWorld().field_73012_v.nextInt(event.getFortuneLevel() + 2) - 1;
            count *= Math.max(0, multiplier) + 1;
        }
        rawStack.func_190920_e(count);
        event.getDrops().add(rawStack);
    }

    private static void replaceCustomRawOreDrop(BlockEvent.HarvestDropsEvent event, ItemStack ore, FFDCustomRawOres.Entry entry) {
        ItemStack raw = entry.rawStack();
        if (raw.func_190926_b()) {
            return;
        }
        for (ItemStack drop : event.getDrops()) {
            if (!entry.matchesSmeltResult(drop)) continue;
            return;
        }
        boolean removed = false;
        Iterator iterator = event.getDrops().iterator();
        while (iterator.hasNext()) {
            ItemStack drop = (ItemStack)iterator.next();
            if (!ItemStack.func_179545_c((ItemStack)drop, (ItemStack)ore) && !entry.matchesSource(drop)) continue;
            iterator.remove();
            removed = true;
        }
        if (!removed) {
            return;
        }
        int count = FFDConfig.rawOreDropAmount;
        if (FFDConfig.denseRawOreDrop && FFDGameplayEvents.isDenseOre(ore)) {
            count *= FFDRawOreDropHooks.denseOreMultiplier(ore);
        }
        if (event.getFortuneLevel() > 0) {
            int multiplier = event.getWorld().field_73012_v.nextInt(event.getFortuneLevel() + 2) - 1;
            count *= Math.max(0, multiplier) + 1;
        }
        raw.func_190920_e(count);
        event.getDrops().add(raw);
    }

    private static ItemStack blockStack(IBlockState state) {
        if (state == null) {
            return ItemStack.field_190927_a;
        }
        return new ItemStack(Item.func_150898_a((Block)state.func_177230_c()), 1, state.func_177230_c().func_176201_c(state));
    }

    private static int rawOreIndex(ItemStack stack) {
        if (stack.func_190926_b()) {
            return -1;
        }
        for (int oreId : OreDictionary.getOreIDs((ItemStack)stack)) {
            String oreName = OreDictionary.getOreName((int)oreId);
            String normalized = oreName.endsWith("Dense") ? oreName.substring(0, oreName.length() - "Dense".length()) : oreName;
            for (int i = 0; i < FFDRawOres.NAMES.length; ++i) {
                for (String refined : FFDRawOres.refinedOreNames(FFDRawOres.NAMES[i])) {
                    String suffix;
                    String string = suffix = refined.startsWith("ingot") ? refined.substring("ingot".length()) : FFDRawOres.capitalize(FFDRawOres.NAMES[i]);
                    if (!("ore" + suffix).equals(normalized)) continue;
                    return i;
                }
            }
        }
        return -1;
    }

    private static boolean containsRefinedDrop(BlockEvent.HarvestDropsEvent event, String material) {
        for (ItemStack drop : event.getDrops()) {
            for (String refined : FFDRawOres.refinedOreNames(material)) {
                int target = OreDictionary.getOreID((String)refined);
                for (int oreId : OreDictionary.getOreIDs((ItemStack)drop)) {
                    if (oreId != target) continue;
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean removeOreDrops(BlockEvent.HarvestDropsEvent event, ItemStack ore, String material) {
        boolean removed = false;
        Iterator iterator = event.getDrops().iterator();
        while (iterator.hasNext()) {
            ItemStack drop = (ItemStack)iterator.next();
            if (!ItemStack.func_179545_c((ItemStack)drop, (ItemStack)ore) && !FFDGameplayEvents.isMaterialOre(drop, material)) continue;
            iterator.remove();
            removed = true;
        }
        return removed;
    }

    private static boolean isMaterialOre(ItemStack stack, String material) {
        int index = FFDGameplayEvents.rawOreIndex(stack);
        return index >= 0 && material.equals(FFDRawOres.NAMES[index]);
    }

    private static boolean isDenseOre(ItemStack stack) {
        for (int oreId : OreDictionary.getOreIDs((ItemStack)stack)) {
            if (!OreDictionary.getOreName((int)oreId).endsWith("Dense")) continue;
            return true;
        }
        return false;
    }

    @SubscribeEvent(priority=EventPriority.HIGH)
    public static void preventUnusableCampfireIgnition(PlayerInteractEvent.RightClickBlock event) {
        Item item = event.getItemStack().func_77973_b();
        if (event.getFace() == null || item != Items.field_151033_d && item != Items.field_151059_bz) {
            return;
        }
        IBlockState state = event.getWorld().func_180495_p(event.getPos());
        if (!(state.func_177230_c() instanceof BlockCampfire) || !((Boolean)state.func_177229_b((IProperty)BlockCampfire.LIT)).booleanValue() && !BlockCampfire.hasContainedFluid((IBlockAccess)event.getWorld(), event.getPos())) {
            return;
        }
        BlockPos adjacent = event.getPos().func_177972_a(event.getFace());
        if (event.getWorld().func_175623_d(adjacent) && Blocks.field_150480_ab.func_176196_c(event.getWorld(), adjacent)) {
            return;
        }
        event.setCancellationResult(EnumActionResult.FAIL);
        event.setCanceled(true);
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onDirtMoistened(PlayerInteractEvent.RightClickBlock event) {
        EnumFacing face = event.getFace();
        if (face == null || face == EnumFacing.DOWN || event.getUseBlock() == Event.Result.DENY || event.getUseItem() == Event.Result.DENY || !event.getEntityPlayer().func_175151_a(event.getPos().func_177972_a(face), face, event.getItemStack())) {
            return;
        }
        if (BlockMud.moisten(event.getWorld(), event.getPos(), event.getItemStack())) {
            if (!event.getWorld().field_72995_K) {
                FFDGameplayEvents.consumeFluidContainer(event, new ItemStack(Items.field_151069_bo));
            }
            event.setCanceled(true);
            event.setCancellationResult(EnumActionResult.SUCCESS);
        }
    }

    @SubscribeEvent(priority=EventPriority.HIGH)
    public static void onShovelCreatesDirtPath(PlayerInteractEvent.RightClickBlock event) {
        EnumFacing face;
        if (!FFDConfig.shovelCreatesDirtPath || !(event.getItemStack().func_77973_b() instanceof ItemSpade) || event.getFace() == EnumFacing.DOWN || event.getWorld().func_180495_p(event.getPos().func_177984_a()).func_185904_a() != Material.field_151579_a) {
            return;
        }
        IBlockState state = event.getWorld().func_180495_p(event.getPos());
        if (!FFDGameplayEvents.isDirtPathConvertible(state)) {
            return;
        }
        EnumFacing enumFacing = face = event.getFace() == null ? EnumFacing.UP : event.getFace();
        if (!event.getEntityPlayer().func_175151_a(event.getPos().func_177972_a(face), face, event.getItemStack())) {
            return;
        }
        event.getWorld().func_184133_a(event.getEntityPlayer(), event.getPos(), SoundEvents.field_187771_eN, SoundCategory.BLOCKS, 1.0f, 1.0f);
        if (!event.getWorld().field_72995_K) {
            event.getWorld().func_180501_a(event.getPos(), Blocks.field_185774_da.func_176223_P(), 11);
            if (!event.getEntityPlayer().field_71075_bZ.field_75098_d) {
                event.getItemStack().func_77972_a(1, (EntityLivingBase)event.getEntityPlayer());
            }
        }
        event.setCanceled(true);
        event.setCancellationResult(EnumActionResult.SUCCESS);
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onExternalBambooPotted(PlayerInteractEvent.RightClickBlock event) {
        EnumFacing face;
        if (!FFDItems.isBlockRegistered(FFDBlocks.POTTED_BAMBOO) || event.getItemStack().func_190926_b() || event.getItemStack().func_77973_b() == FFDItems.BAMBOO || event.getUseBlock() == Event.Result.DENY || event.getUseItem() == Event.Result.DENY || event.getWorld().func_180495_p(event.getPos()).func_177230_c() != Blocks.field_150457_bL) {
            return;
        }
        ItemStack bamboo = FFDItems.effectiveStack(FFDItems.BAMBOO);
        if (bamboo.func_190926_b() || !ItemStack.func_179545_c((ItemStack)bamboo, (ItemStack)event.getItemStack())) {
            return;
        }
        TileEntity tile = event.getWorld().func_175625_s(event.getPos());
        EnumFacing enumFacing = face = event.getFace() == null ? EnumFacing.UP : event.getFace();
        if (!(tile instanceof TileEntityFlowerPot && ((TileEntityFlowerPot)tile).func_184403_b().func_190926_b() && event.getEntityPlayer().func_175151_a(event.getPos(), face, event.getItemStack()))) {
            return;
        }
        if (!event.getWorld().field_72995_K) {
            FFDItems.BAMBOO.func_180614_a(event.getEntityPlayer(), event.getWorld(), event.getPos(), event.getHand(), face, 0.5f, 0.5f, 0.5f);
        }
        event.setCanceled(true);
        event.setCancellationResult(EnumActionResult.SUCCESS);
    }

    @SubscribeEvent(priority=EventPriority.HIGH)
    public static void onVanillaRedstoneOreActivated(PlayerInteractEvent.RightClickBlock event) {
        EnumFacing face;
        IBlockState state = event.getWorld().func_180495_p(event.getPos());
        if (state.func_177230_c() != Blocks.field_150450_ax && state.func_177230_c() != Blocks.field_150439_ay) {
            return;
        }
        ItemStack held = event.getItemStack();
        EnumFacing enumFacing = face = event.getFace() == null ? EnumFacing.UP : event.getFace();
        if (held.func_77973_b() instanceof ItemBlock) {
            BlockPos target;
            BlockPos blockPos = target = state.func_177230_c().func_176200_f((IBlockAccess)event.getWorld(), event.getPos()) ? event.getPos() : event.getPos().func_177972_a(face);
            if (event.getWorld().func_180495_p(target).func_177230_c().func_176200_f((IBlockAccess)event.getWorld(), target)) {
                return;
            }
        }
        state.func_177230_c().func_180639_a(event.getWorld(), event.getPos(), state, event.getEntityPlayer(), event.getHand(), face, 0.5f, 0.5f, 0.5f);
        event.setCanceled(true);
        event.setCancellationResult(EnumActionResult.SUCCESS);
    }

    private static boolean isDirtPathConvertible(IBlockState state) {
        Block block = state.func_177230_c();
        if (block == Blocks.field_150391_bh) {
            return true;
        }
        return block == Blocks.field_150346_d && (state.func_177229_b((IProperty)BlockDirt.field_176386_a) == BlockDirt.DirtType.DIRT || state.func_177229_b((IProperty)BlockDirt.field_176386_a) == BlockDirt.DirtType.COARSE_DIRT || state.func_177229_b((IProperty)BlockDirt.field_176386_a) == BlockDirt.DirtType.PODZOL);
    }

    @SubscribeEvent(priority=EventPriority.HIGH)
    public static void onShearsStopPlantGrowth(PlayerInteractEvent.RightClickBlock event) {
        boolean changed;
        if (!FFDConfig.shearsStopPlantGrowth || !(event.getItemStack().func_77973_b() instanceof ItemShears) || event.getWorld().field_72995_K) {
            return;
        }
        IBlockState state = event.getWorld().func_180495_p(event.getPos());
        if (state.func_177230_c() instanceof BlockKelpHead) {
            changed = BlockKelpHead.stopGrowth(event.getWorld(), event.getPos(), state);
        } else if (state.func_177230_c() instanceof BlockCaveVines) {
            changed = BlockCaveVines.stopGrowth(event.getWorld(), event.getPos());
        } else if (state.func_177230_c() instanceof BlockNetherVine) {
            changed = BlockNetherVine.stopGrowth(event.getWorld(), event.getPos());
        } else {
            return;
        }
        if (!changed) {
            return;
        }
        event.getWorld().func_184133_a(null, event.getPos(), SoundEvents.field_187763_eJ, SoundCategory.BLOCKS, 1.0f, 1.0f);
        if (!event.getEntityPlayer().field_71075_bZ.field_75098_d) {
            event.getItemStack().func_77972_a(1, (EntityLivingBase)event.getEntityPlayer());
        }
        event.setCanceled(true);
        event.setCancellationResult(EnumActionResult.SUCCESS);
    }

    @SubscribeEvent(priority=EventPriority.HIGH)
    public static void onSignTextDyeOrGlow(PlayerInteractEvent.RightClickBlock event) {
        SoundEvent sound;
        boolean changed;
        boolean honeycomb;
        ItemStack held = event.getItemStack();
        boolean glowInk = FFDCompat.isCompatibleGlowInkSac(held);
        EnumDyeColor dyeColor = FFDGameplayEvents.signDyeColor(held);
        boolean dye = dyeColor != null;
        boolean bl = honeycomb = held.func_77973_b() == FFDItems.HONEYCOMB;
        if (!(glowInk || dye || honeycomb)) {
            return;
        }
        TileEntity tile = event.getWorld().func_175625_s(event.getPos());
        if (!(tile instanceof TileEntitySign) || !FFDItems.isSignTextEnabled() && !honeycomb && !(tile instanceof TileEntityHangingSign)) {
            return;
        }
        if (event.getWorld().field_72995_K) {
            return;
        }
        event.setCanceled(true);
        event.setCancellationResult(EnumActionResult.SUCCESS);
        TileEntitySign sign = (TileEntitySign)tile;
        if (FFDSignText.isWaxed(sign)) {
            return;
        }
        boolean back = FFDSignText.isBackSide(sign, event.getEntityPlayer());
        if (honeycomb) {
            changed = FFDSignText.setWaxed(sign, true);
            sound = FFDSounds.HONEYCOMB_WAX_ON;
        } else if (glowInk) {
            changed = FFDSignText.setGlowing(sign, true, back);
            sound = FFDSounds.GLOW_INK_SAC_USE;
        } else if (held.func_77973_b() == Items.field_151100_aR && held.func_77960_j() == EnumDyeColor.BLACK.func_176767_b() && FFDSignText.isGlowing(sign, back)) {
            changed = FFDSignText.setGlowing(sign, false, back);
            sound = FFDSounds.INK_SAC_USE;
        } else {
            changed = FFDSignText.applyDye(sign, dyeColor, back);
            sound = FFDSounds.DYE_USE;
        }
        if (!changed) {
            return;
        }
        event.getWorld().func_184138_a(event.getPos(), event.getWorld().func_180495_p(event.getPos()), event.getWorld().func_180495_p(event.getPos()), 3);
        event.getWorld().func_184133_a(null, event.getPos(), sound, SoundCategory.BLOCKS, 1.0f, 1.0f);
        if (!event.getEntityPlayer().field_71075_bZ.field_75098_d) {
            held.func_190918_g(1);
        }
    }

    @SubscribeEvent
    public static void onPiglinHeadDrop(LivingDropsEvent event) {
        if (!(event.getEntityLiving() instanceof EntityPiglin) || event.getEntityLiving().field_70170_p.field_72995_K || !(event.getSource().func_76346_g() instanceof EntityCreeper)) {
            return;
        }
        EntityCreeper creeper = (EntityCreeper)event.getSource().func_76346_g();
        if (!creeper.func_70830_n() || !creeper.func_70650_aV()) {
            return;
        }
        creeper.func_175493_co();
        EntityLivingBase piglin = event.getEntityLiving();
        EntityItem drop = new EntityItem(piglin.field_70170_p, piglin.field_70165_t, piglin.field_70163_u, piglin.field_70161_v, new ItemStack(FFDItems.PIGLIN_HEAD));
        drop.func_174869_p();
        event.getDrops().add(drop);
    }

    @SubscribeEvent(priority=EventPriority.HIGHEST)
    public static void preventEditingWaxedSign(PlayerInteractEvent.RightClickBlock event) {
        TileEntity tile = event.getWorld().func_175625_s(event.getPos());
        if (tile instanceof TileEntitySign && !(tile instanceof TileEntityHangingSign) && FFDSignText.isWaxed((TileEntitySign)tile)) {
            event.setUseBlock(Event.Result.DENY);
        }
    }

    private static EnumDyeColor signDyeColor(ItemStack stack) {
        if (stack.func_77973_b() == FFDItems.WHITE_DYE) {
            return EnumDyeColor.WHITE;
        }
        if (stack.func_77973_b() == FFDItems.BLACK_DYE) {
            return EnumDyeColor.BLACK;
        }
        if (stack.func_77973_b() == FFDItems.BLUE_DYE) {
            return EnumDyeColor.BLUE;
        }
        if (stack.func_77973_b() == FFDItems.BROWN_DYE) {
            return EnumDyeColor.BROWN;
        }
        if (stack.func_77973_b() == Items.field_151100_aR && stack.func_77960_j() >= 0 && stack.func_77960_j() < EnumDyeColor.values().length) {
            EnumDyeColor color = EnumDyeColor.func_176766_a((int)stack.func_77960_j());
            if (FFDConfig.legacyDyeCompatibility || color != EnumDyeColor.WHITE && color != EnumDyeColor.BLACK && color != EnumDyeColor.BLUE && color != EnumDyeColor.BROWN) {
                return color;
            }
        }
        return null;
    }

    @SubscribeEvent(priority=EventPriority.HIGH)
    public static void onLegacySeparatedDyeSheepInteraction(PlayerInteractEvent.EntityInteract event) {
        ItemStack held = event.getItemStack();
        if (!(FFDConfig.legacyDyeCompatibility || held.func_77973_b() != Items.field_151100_aR || held.func_77960_j() != EnumDyeColor.WHITE.func_176767_b() && held.func_77960_j() != EnumDyeColor.BLACK.func_176767_b() && held.func_77960_j() != EnumDyeColor.BLUE.func_176767_b() && held.func_77960_j() != EnumDyeColor.BROWN.func_176767_b() || !(event.getTarget() instanceof EntitySheep) && !(event.getTarget() instanceof EntityWolf))) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent(priority=EventPriority.HIGH)
    public static void onCandleAddedToCake(PlayerInteractEvent.RightClickBlock event) {
        EnumFacing face;
        if (!FFDItems.isCandleEnabled()) {
            return;
        }
        int candleIndex = FFDItems.getCandleIndex(event.getItemStack());
        if (candleIndex < 0 || !FFDItems.isBlockRegistered(FFDBlocks.CANDLE_CAKES[candleIndex])) {
            return;
        }
        IBlockState state = event.getWorld().func_180495_p(event.getPos());
        if (state.func_177230_c() != Blocks.field_150414_aQ || (Integer)state.func_177229_b((IProperty)BlockCake.field_176589_a) != 0) {
            return;
        }
        EnumFacing enumFacing = face = event.getFace() == null ? EnumFacing.UP : event.getFace();
        if (!event.getEntityPlayer().func_175151_a(event.getPos(), face, event.getItemStack())) {
            event.setCanceled(true);
            event.setCancellationResult(EnumActionResult.FAIL);
            return;
        }
        event.getWorld().func_184133_a(event.getEntityPlayer(), event.getPos(), FFDSounds.CAKE_ADD_CANDLE, SoundCategory.BLOCKS, 1.0f, 1.0f);
        if (!event.getWorld().field_72995_K) {
            event.getWorld().func_180501_a(event.getPos(), FFDBlocks.CANDLE_CAKES[candleIndex].func_176223_P(), 11);
            event.getEntityPlayer().func_71029_a(StatList.func_188057_b((Item)event.getItemStack().func_77973_b()));
            if (!event.getEntityPlayer().field_71075_bZ.field_75098_d) {
                event.getItemStack().func_190918_g(1);
            }
        }
        event.setCanceled(true);
        event.setCancellationResult(EnumActionResult.SUCCESS);
    }

    @SubscribeEvent(priority=EventPriority.HIGH)
    public static void onHoneycombWaxInteraction(PlayerInteractEvent.RightClickBlock event) {
        if (!FFDItems.isCopperEnabled() || !FFDCompat.isCompatibleHoneycomb(event.getItemStack())) {
            return;
        }
        EnumActionResult result = CopperWeathering.tryWax(event.getEntityPlayer(), event.getWorld(), event.getPos(), event.getHand(), event.getFace());
        if (result != EnumActionResult.PASS) {
            event.setCanceled(true);
            event.setCancellationResult(result);
        }
    }

    @SubscribeEvent
    public static void onCopperAxeInteraction(PlayerInteractEvent.RightClickBlock event) {
        EnumFacing face;
        if (!FFDItems.isCopperEnabled() || !(event.getItemStack().func_77973_b() instanceof ItemAxe)) {
            return;
        }
        IBlockState oldState = event.getWorld().func_180495_p(event.getPos());
        IBlockState changedState = CopperWeathering.getPrevious(oldState);
        SoundEvent sound = FFDSounds.AXE_SCRAPE;
        if (changedState == null) {
            changedState = CopperWeathering.getUnwaxed(oldState);
            sound = FFDSounds.AXE_WAX_OFF;
        }
        if (changedState == null) {
            return;
        }
        EnumFacing enumFacing = face = event.getFace() == null ? EnumFacing.UP : event.getFace();
        if (!event.getEntityPlayer().func_175151_a(event.getPos(), face, event.getItemStack())) {
            event.setCanceled(true);
            event.setCancellationResult(EnumActionResult.FAIL);
            return;
        }
        event.setCanceled(true);
        event.setCancellationResult(EnumActionResult.SUCCESS);
        if (!event.getWorld().field_72995_K) {
            event.getWorld().func_180501_a(event.getPos(), changedState, 11);
            event.getWorld().func_184133_a(null, event.getPos(), sound, SoundCategory.BLOCKS, 1.0f, 1.0f);
            CopperWeathering.spawnBlockParticles(event.getWorld(), event.getPos(), oldState);
            if (!event.getEntityPlayer().field_71075_bZ.field_75098_d) {
                event.getItemStack().func_77972_a(1, (EntityLivingBase)event.getEntityPlayer());
            }
            event.getEntityPlayer().func_71029_a(StatList.func_188057_b((Item)event.getItemStack().func_77973_b()));
            if (sound == FFDSounds.AXE_WAX_OFF && event.getEntityPlayer() instanceof EntityPlayerMP) {
                FFDAdvancements.WAX_OFF.trigger((EntityPlayerMP)event.getEntityPlayer());
            }
        }
    }

    @SubscribeEvent
    public static void onAnvilUpdate(AnvilUpdateEvent event) {
        int membranesUsed;
        if (FFDItems.isBlackstoneEnabled() && event.getRight().func_77973_b() == FFDItems.BLACKSTONE && FFDGameplayEvents.isStoneTool(event.getLeft().func_77973_b())) {
            ItemStack output = event.getLeft().func_77946_l();
            int repair = Math.max(1, output.func_77958_k() / 4);
            output.func_77964_b(Math.max(0, output.func_77952_i() - repair));
            event.setOutput(output);
            event.setMaterialCost(1);
            event.setCost(1);
            return;
        }
        ItemStack membrane = FFDItems.effectiveStack(FFDItems.PHANTOM_MEMBRANE);
        if (!FFDItems.isPhantomEnabled() || event.getLeft().func_77973_b() != Items.field_185160_cR || membrane.func_190926_b() || !ItemStack.func_179545_c((ItemStack)event.getRight(), (ItemStack)membrane)) {
            return;
        }
        ItemStack output = event.getLeft().func_77946_l();
        int repairPerMembrane = output.func_77958_k() / 4;
        if (output.func_77952_i() <= 0 || repairPerMembrane <= 0) {
            return;
        }
        for (membranesUsed = 0; output.func_77952_i() > 0 && membranesUsed < event.getRight().func_190916_E(); ++membranesUsed) {
            output.func_77964_b(Math.max(0, output.func_77952_i() - repairPerMembrane));
        }
        int workCost = membranesUsed;
        String repairedName = event.getName();
        if (repairedName == null || repairedName.trim().isEmpty()) {
            if (output.func_82837_s()) {
                output.func_135074_t();
                ++workCost;
            }
        } else if (!repairedName.equals(event.getLeft().func_82833_r())) {
            output.func_151001_c(repairedName);
            ++workCost;
        }
        int repairCost = Math.max(event.getLeft().func_82838_A(), event.getRight().func_82838_A());
        output.func_82841_c(repairCost * 2 + 1);
        event.setMaterialCost(membranesUsed);
        event.setCost(event.getCost() + workCost);
        event.setOutput(output);
    }

    private static boolean isStoneTool(Item item) {
        return item == Items.field_151052_q || item == Items.field_151050_s || item == Items.field_151049_t || item == Items.field_151051_r || item == Items.field_151018_J;
    }

    @SubscribeEvent
    public static void onSlowFallingLivingUpdate(LivingEvent.LivingUpdateEvent event) {
        EntityLivingBase entity = event.getEntityLiving();
        if (!FFDGameplayEvents.hasSlowFallingForUpcomingTravel(entity)) {
            return;
        }
        entity.field_70143_R = 0.0f;
        if (entity.func_189652_ae() || entity.func_70644_a(MobEffects.field_188424_y)) {
            return;
        }
        if (!entity.func_184613_cA()) {
            if (!(entity.func_184218_aH() || entity.func_70090_H() || entity.func_180799_ab() || entity instanceof EntityPlayer && ((EntityPlayer)entity).field_71075_bZ.field_75100_b || !(entity.field_70181_x <= 1.0E-7))) {
                entity.field_70181_x += 0.07;
            }
            return;
        }
        if (entity.field_70181_x > 0.0) {
            return;
        }
        Vec3d look = entity.func_70040_Z();
        float pitch = entity.field_70125_A * ((float)Math.PI / 180);
        double lift = Math.cos(pitch);
        lift = lift * lift * Math.min(1.0, look.func_72433_c() / 0.4);
        entity.field_70181_x += 0.07 - 0.0525 * lift;
    }

    @SubscribeEvent
    public static void onZombieDrownedConversion(LivingEvent.LivingUpdateEvent event) {
        if (event.getEntityLiving().field_70170_p.field_72995_K) {
            return;
        }
        EntityLivingBase source = event.getEntityLiving();
        if (!source.func_70089_S() || source instanceof EntityLiving && ((EntityLiving)source).func_175446_cd()) {
            return;
        }
        ResourceLocation targetId = FFDConfig.getDrownedTransformationTarget((Entity)source);
        if (targetId == null || FFDEntities.DROWNED_ID.equals((Object)targetId) && !FFDEntities.isLocalDrownedEnabled()) {
            FFDGameplayEvents.syncDrownedConverting(source, false);
            return;
        }
        NBTTagCompound data = source.getEntityData();
        if (!source.func_70055_a(Material.field_151586_h)) {
            data.func_74768_a(DROWNED_SUBMERGED_TICKS_TAG, -1);
            data.func_82580_o(DROWNED_CONVERSION_TICKS_TAG);
            FFDGameplayEvents.syncDrownedConverting(source, false);
            return;
        }
        if (data.func_150297_b(DROWNED_CONVERSION_TICKS_TAG, 3)) {
            FFDGameplayEvents.syncDrownedConverting(source, true);
            int conversionTicks = data.func_74762_e(DROWNED_CONVERSION_TICKS_TAG) - 1;
            if (conversionTicks < 0) {
                if (EntityDrowned.convertFrom(source, targetId)) {
                    if (!source.func_174814_R()) {
                        source.field_70170_p.func_184133_a(null, new BlockPos((Entity)source), FFDSounds.ZOMBIE_CONVERTED_TO_DROWNED, SoundCategory.HOSTILE, 2.0f, 1.0f);
                    }
                } else {
                    data.func_74768_a(DROWNED_CONVERSION_TICKS_TAG, conversionTicks);
                }
            } else {
                data.func_74768_a(DROWNED_CONVERSION_TICKS_TAG, conversionTicks);
            }
            return;
        }
        int submergedTicks = data.func_74762_e(DROWNED_SUBMERGED_TICKS_TAG) + 1;
        data.func_74768_a(DROWNED_SUBMERGED_TICKS_TAG, submergedTicks);
        if (submergedTicks >= 600) {
            data.func_74768_a(DROWNED_CONVERSION_TICKS_TAG, 300);
            FFDGameplayEvents.syncDrownedConverting(source, true);
        } else {
            FFDGameplayEvents.syncDrownedConverting(source, false);
        }
    }

    private static void syncDrownedConverting(EntityLivingBase entity, boolean converting) {
        if (entity.getEntityData().func_74767_n(DROWNED_CONVERTING_TAG) != converting) {
            entity.getEntityData().func_74757_a(DROWNED_CONVERTING_TAG, converting);
            FFDNetwork.sendDrownedConverting(entity, converting);
        }
    }

    @SubscribeEvent
    public static void onTrackDrownedConversion(PlayerEvent.StartTracking event) {
        if (event.getEntityPlayer() instanceof EntityPlayerMP && event.getTarget() instanceof EntityLivingBase) {
            FFDNetwork.sendDrownedConverting((EntityPlayerMP)event.getEntityPlayer(), (EntityLivingBase)event.getTarget(), event.getTarget().getEntityData().func_74767_n(DROWNED_CONVERTING_TAG));
        }
    }

    @SubscribeEvent
    public static void onConduitPowerBreakSpeed(PlayerEvent.BreakSpeed event) {
        int hasteAmplifier;
        EntityPlayer player = event.getEntityPlayer();
        int conduitAmplifier = FFDPotions.conduitPowerAmplifier((EntityLivingBase)player);
        if (conduitAmplifier < 0) {
            return;
        }
        int n = hasteAmplifier = player.func_70644_a(MobEffects.field_76422_e) ? player.func_70660_b(MobEffects.field_76422_e).func_76458_c() : -1;
        if (conduitAmplifier <= hasteAmplifier) {
            return;
        }
        float currentMultiplier = hasteAmplifier < 0 ? 1.0f : 1.0f + (float)(hasteAmplifier + 1) * 0.2f;
        float targetMultiplier = 1.0f + (float)(conduitAmplifier + 1) * 0.2f;
        event.setNewSpeed(event.getNewSpeed() * targetMultiplier / currentMultiplier);
    }

    private static boolean hasSlowFalling(EntityLivingBase entity) {
        return FFDItems.isPhantomEnabled() && entity.func_70644_a(FFDPotions.SLOW_FALLING);
    }

    private static boolean hasSlowFallingForUpcomingTravel(EntityLivingBase entity) {
        return FFDGameplayEvents.hasSlowFalling(entity) && entity.func_70660_b(FFDPotions.SLOW_FALLING).func_76459_b() > 1;
    }

    @SubscribeEvent
    public static void onPlaySoundAtEntity(PlaySoundAtEntityEvent event) {
        if (event.getSound() != SoundEvents.field_187664_bz || !(event.getEntity() instanceof EntityLivingBase)) {
            return;
        }
        ItemStack activeStack = ((EntityLivingBase)event.getEntity()).func_184607_cu();
        if (!activeStack.func_190926_b() && activeStack.func_77973_b() == FFDItems.HONEY_BOTTLE) {
            event.setSound(FFDSounds.HONEY_BOTTLE_DRINK);
        }
    }

    @SubscribeEvent
    public static void onFillBucket(FillBucketEvent event) {
        EnumFacing side;
        RayTraceResult target = event.getTarget();
        if (target == null || target.field_72313_a != RayTraceResult.Type.BLOCK) {
            return;
        }
        BlockPos pos = target.func_178782_a();
        IBlockState state = event.getWorld().func_180495_p(pos);
        if (state.func_177230_c() instanceof BlockUnderwaterPlant) {
            event.setCanceled(true);
            return;
        }
        IBlockState dryState = FFDGameplayEvents.withWaterlogged(state, false);
        boolean stored = FFDStoredFluidStates.has((IBlockAccess)event.getWorld(), pos);
        if (stored && dryState == null) {
            dryState = state;
        }
        Fluid fluid = WaterloggedBlockApi.getContainedFluid((IBlockAccess)event.getWorld(), pos);
        if (dryState == null || fluid == null || WaterloggedBlockApi.getSourceFluid((IBlockAccess)event.getWorld(), pos) == null) {
            return;
        }
        FluidActionResult filled = FluidUtil.tryFillContainer((ItemStack)event.getEmptyBucket(), (IFluidHandler)new FluidTank(new FluidStack(fluid, 1000), 1000), (int)1000, null, (boolean)true);
        if (!filled.isSuccess()) {
            return;
        }
        EntityPlayer player = event.getEntityPlayer();
        EnumFacing enumFacing = side = target.field_178784_b == null ? EnumFacing.UP : target.field_178784_b;
        if (!event.getWorld().func_175660_a(player, pos) || !player.func_175151_a(pos.func_177972_a(side), side, event.getEmptyBucket())) {
            event.setCanceled(true);
            return;
        }
        event.getWorld().func_180501_a(pos, dryState, 11);
        WaterloggedBlockApi.recordContainedFluid(event.getWorld(), pos, null);
        if (dryState.func_177230_c() instanceof BlockCoralPlant) {
            ((BlockCoralPlant)dryState.func_177230_c()).scheduleDeath(event.getWorld(), pos);
        } else if (dryState.func_177230_c() instanceof BlockCoralWallFan) {
            ((BlockCoralWallFan)dryState.func_177230_c()).scheduleDeath(event.getWorld(), pos);
        }
        player.func_71029_a(StatList.func_188057_b((Item)Items.field_151133_ar));
        player.func_184185_a(fluid.getFillSound(new FluidStack(fluid, 1000)), 1.0f, 1.0f);
        event.setFilledBucket(filled.getResult());
        event.setResult(Event.Result.ALLOW);
    }

    @SubscribeEvent
    public static void onWaterBucketUse(PlayerInteractEvent.RightClickBlock event) {
        FluidStack contained = FluidUtil.getFluidContained((ItemStack)event.getItemStack());
        if (contained == null || contained.amount < 1000 || !FFDConfig.isFluidAllowed((IBlockAccess)event.getWorld(), contained.getFluid())) {
            return;
        }
        BlockPos clickedPos = event.getPos();
        EnumFacing side = event.getFace() == null ? EnumFacing.UP : event.getFace();
        IBlockState state = event.getWorld().func_180495_p(clickedPos);
        BlockPos targetPos = clickedPos;
        IBlockState wetState = FFDGameplayEvents.withWaterlogged(state, true);
        if (wetState == null) {
            if (FFDGameplayEvents.tryExtraFluidBucket(event, clickedPos, contained, side)) {
                return;
            }
            boolean replaceable = state.func_177230_c().func_176200_f((IBlockAccess)event.getWorld(), clickedPos);
            targetPos = replaceable && side == EnumFacing.UP ? clickedPos : clickedPos.func_177972_a(side);
            wetState = FFDGameplayEvents.withWaterlogged(event.getWorld().func_180495_p(targetPos), true);
            if (wetState == null && FFDGameplayEvents.tryExtraFluidBucket(event, targetPos, contained, side)) {
                return;
            }
        }
        if (wetState == null) {
            return;
        }
        ItemStack drainedContainer = null;
        if (!event.getEntityPlayer().field_71075_bZ.field_75098_d && (drainedContainer = FFDGameplayEvents.drainFluidContainer(event.getItemStack(), contained)) == null) {
            return;
        }
        if (!event.getWorld().func_175660_a(event.getEntityPlayer(), targetPos) || !event.getEntityPlayer().func_175151_a(targetPos, side, event.getItemStack())) {
            event.setCanceled(true);
            event.setCancellationResult(EnumActionResult.FAIL);
            return;
        }
        event.setCanceled(true);
        event.setCancellationResult(EnumActionResult.SUCCESS);
        if (event.getWorld().field_72995_K) {
            return;
        }
        if (!event.getWorld().func_180501_a(targetPos, wetState, 11)) {
            return;
        }
        Fluid fluid = contained.getFluid();
        WaterloggedBlockApi.recordContainedFluid(event.getWorld(), targetPos, fluid);
        event.getWorld().func_175684_a(targetPos, wetState.func_177230_c(), WaterloggedBlockApi.fluidTickRate(event.getWorld(), fluid));
        event.getEntityPlayer().func_71029_a(StatList.func_188057_b((Item)event.getItemStack().func_77973_b()));
        FFDGameplayEvents.consumeFluidContainer(event, drainedContainer);
        event.getWorld().func_184133_a(null, targetPos, fluid.getEmptySound(contained), SoundCategory.BLOCKS, 1.0f, 1.0f);
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onFluidloggedBlockPlace(BlockEvent.PlaceEvent event) {
        if (event.getWorld().field_72995_K || !WaterloggedBlockApi.isWaterlogged(event.getState())) {
            return;
        }
        IBlockState replaced = event.getBlockSnapshot().getReplacedBlock();
        Fluid fluid = WaterloggedBlockApi.getFluidForBlock(replaced.func_177230_c());
        if (fluid != null && FFDConfig.isFluidAllowed(fluid) && WaterloggedPlantFluid.isSourceFluid(replaced)) {
            WaterloggedBlockApi.recordContainedFluid(event.getWorld(), event.getPos(), fluid);
        }
    }

    @SubscribeEvent
    public static void onModernFuel(FurnaceFuelBurnTimeEvent event) {
        if (event.getBurnTime() >= 0) {
            return;
        }
        Item item = event.getItemStack().func_77973_b();
        if (item == Items.field_151124_az || item == Items.field_185150_aH || item == Items.field_185151_aI || item == Items.field_185152_aJ || item == Items.field_185153_aK || item == Items.field_185154_aL) {
            event.setBurnTime(1200);
        } else if (item == Item.func_150898_a((Block)Blocks.field_150330_I)) {
            event.setBurnTime(100);
        }
    }

    @SubscribeEvent
    public static void onVanillaLeavesHarvested(BlockEvent.HarvestDropsEvent event) {
        Block block = event.getState().func_177230_c();
        if (event.getWorld().field_72995_K || block != Blocks.field_150362_t && block != Blocks.field_150361_u || event.isSilkTouching() || FFDBlockLootTables.hasLootTable(event.getWorld(), event.getState())) {
            return;
        }
        EntityPlayer player = event.getHarvester();
        if (player != null && player.func_184614_ca().func_77973_b() instanceof ItemShears) {
            return;
        }
        float[] chances = new float[]{0.02f, 0.022222223f, 0.025f, 0.033333335f, 0.1f};
        int fortune = Math.max(0, Math.min(event.getFortuneLevel(), chances.length - 1));
        if (event.getWorld().field_73012_v.nextFloat() < chances[fortune]) {
            event.getDrops().add(new ItemStack(Items.field_151055_y, 1 + event.getWorld().field_73012_v.nextInt(2)));
        }
    }

    private static boolean tryExtraFluidBucket(PlayerInteractEvent.RightClickBlock event, BlockPos pos, FluidStack fluid, EnumFacing side) {
        IBlockState state = event.getWorld().func_180495_p(pos);
        if (!FFDConfig.isAdditionalWaterloggingBlock((IBlockAccess)event.getWorld(), state.func_177230_c()) || WaterloggedBlockApi.isWaterlogged((IBlockAccess)event.getWorld(), pos)) {
            return false;
        }
        if (!event.getWorld().func_175660_a(event.getEntityPlayer(), pos) || !event.getEntityPlayer().func_175151_a(pos, side, event.getItemStack())) {
            return false;
        }
        ItemStack emptied = null;
        if (!event.getEntityPlayer().field_71075_bZ.field_75098_d && (emptied = FFDGameplayEvents.drainFluidContainer(event.getItemStack(), fluid)) == null) {
            return false;
        }
        event.setCanceled(true);
        event.setCancellationResult(EnumActionResult.SUCCESS);
        if (!event.getWorld().field_72995_K) {
            FFDStoredFluidStates.set(event.getWorld(), pos, WaterloggedBlockApi.sourceState(fluid.getFluid()));
            event.getWorld().func_175684_a(pos, state.func_177230_c(), WaterloggedBlockApi.fluidTickRate(event.getWorld(), fluid.getFluid()));
            event.getWorld().func_175685_c(pos, state.func_177230_c(), false);
            FFDGameplayEvents.consumeFluidContainer(event, emptied);
            event.getWorld().func_184133_a(null, pos, fluid.getFluid().getEmptySound(fluid), SoundCategory.BLOCKS, 1.0f, 1.0f);
        }
        return true;
    }

    @Nullable
    private static ItemStack drainFluidContainer(ItemStack stack, FluidStack fluid) {
        ItemStack single = stack.func_77946_l();
        single.func_190920_e(1);
        IFluidHandlerItem handler = FluidUtil.getFluidHandler((ItemStack)single);
        if (handler == null) {
            return null;
        }
        FluidStack requested = new FluidStack(fluid.getFluid(), 1000);
        FluidStack simulated = handler.drain(requested, false);
        if (simulated == null || simulated.amount != 1000 || !simulated.isFluidEqual(requested)) {
            return null;
        }
        FluidStack drained = handler.drain(requested, true);
        return drained != null && drained.amount == 1000 && drained.isFluidEqual(requested) ? handler.getContainer() : null;
    }

    private static void consumeFluidContainer(PlayerInteractEvent.RightClickBlock event, @Nullable ItemStack result) {
        EntityPlayer player = event.getEntityPlayer();
        if (player.field_71075_bZ.field_75098_d) {
            return;
        }
        ItemStack held = event.getItemStack();
        held.func_190918_g(1);
        if (held.func_190926_b()) {
            player.func_184611_a(event.getHand(), result == null ? ItemStack.field_190927_a : result);
        } else if (result != null && !result.func_190926_b()) {
            ItemHandlerHelper.giveItemToPlayer((EntityPlayer)player, (ItemStack)result);
        }
    }

    private static IBlockState withWaterlogged(IBlockState state, boolean waterlogged) {
        IBlockState result = WaterloggedBlockApi.withWaterlogged(state, waterlogged);
        return result == null || WaterloggedBlockApi.isWaterlogged(state) == waterlogged ? null : result;
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onBlockProjectileImpact(ProjectileImpactEvent event) {
        Entity projectile = event.getEntity();
        RayTraceResult hit = event.getRayTraceResult();
        if (event.isCanceled() || projectile.field_70170_p.field_72995_K || hit == null || hit.field_72313_a != RayTraceResult.Type.BLOCK) {
            return;
        }
        if (projectile instanceof EntityArrow && projectile.field_70170_p.func_180495_p(hit.func_178782_a()).func_177230_c() == Blocks.field_150427_aO) {
            Entity shooter = ((EntityArrow)projectile).field_70250_c;
            if (shooter instanceof EntityPlayer) {
                projectile.getEntityData().func_186854_a(PORTAL_ARROW_SHOOTER, shooter.func_110124_au());
            }
            projectile.func_181015_d(hit.func_178782_a());
            event.setCanceled(true);
            return;
        }
        FFDGameplayHooks.breakChorusFlowerOnProjectile(projectile, hit);
    }

    @SubscribeEvent
    public static void onProjectileImpact(ProjectileImpactEvent event) {
        EntityPotion potion;
        ItemStack stack;
        if (event.isCanceled() || event.getEntity().field_70170_p.field_72995_K) {
            return;
        }
        if (FFDItems.isAxolotlEnabled() && event.getEntity() instanceof EntityPotion && PotionUtils.func_185191_c((ItemStack)(stack = (potion = (EntityPotion)event.getEntity()).func_184543_l())) == PotionTypes.field_185230_b && PotionUtils.func_185189_a((ItemStack)stack).isEmpty()) {
            AxisAlignedBB area = potion.func_174813_aQ().func_72314_b(4.0, 2.0, 4.0);
            for (EntityAxolotl axolotl : potion.field_70170_p.func_72872_a(EntityAxolotl.class, area)) {
                if (!(potion.func_70068_e((Entity)axolotl) < 16.0)) continue;
                axolotl.rehydrate();
            }
        }
        RayTraceResult hit = event.getRayTraceResult();
        if (hit.field_72313_a != RayTraceResult.Type.BLOCK) {
            return;
        }
        IBlockState state = event.getEntity().field_70170_p.func_180495_p(hit.func_178782_a());
        if (state.func_177230_c() == FFDBlocks.TARGET) {
            FFDBlocks.TARGET.hit(event.getEntity().field_70170_p, state, hit, event.getEntity());
        }
        if (state.func_177230_c() instanceof BlockCampfire && event.getEntity().func_70027_ad() && !((Boolean)state.func_177229_b((IProperty)BlockCampfire.LIT)).booleanValue() && !BlockCampfire.hasContainedFluid((IBlockAccess)event.getEntity().field_70170_p, hit.func_178782_a())) {
            boolean mayInteract;
            Entity owner;
            Entity projectile = event.getEntity();
            Object object = projectile instanceof EntityArrow ? ((EntityArrow)projectile).field_70250_c : (projectile instanceof EntityThrowable ? ((EntityThrowable)projectile).func_85052_h() : (owner = projectile instanceof EntityFireball ? ((EntityFireball)projectile).field_70235_a : null));
            boolean bl = owner instanceof EntityPlayer ? ((EntityPlayer)owner).field_71075_bZ.field_75099_e && projectile.field_70170_p.func_175660_a((EntityPlayer)owner, hit.func_178782_a()) : (mayInteract = owner == null || ForgeEventFactory.getMobGriefingEvent((World)projectile.field_70170_p, (Entity)owner));
            if (mayInteract) {
                projectile.field_70170_p.func_180501_a(hit.func_178782_a(), state.func_177226_a((IProperty)BlockCampfire.LIT, (Comparable)Boolean.valueOf(true)), 11);
            }
        }
        if (state.func_177230_c() instanceof BlockBell) {
            ((BlockBell)state.func_177230_c()).onHit(event.getEntity().field_70170_p, hit.func_178782_a(), state, hit.field_178784_b, hit.field_72307_f.field_72448_b - (double)hit.func_178782_a().func_177956_o());
        }
        if (BlockBigDripleaf.isBigDripleaf(state)) {
            BlockBigDripleaf.tiltFully(event.getEntity().field_70170_p, hit.func_178782_a(), state);
        }
        if (FFDItems.isAmethystEnabled() && state.func_177230_c() instanceof BlockAmethyst) {
            event.getEntity().field_70170_p.func_184133_a(null, hit.func_178782_a(), FFDSounds.AMETHYST_BLOCK_CHIME, SoundCategory.BLOCKS, 1.0f, 0.5f + event.getEntity().field_70170_p.field_73012_v.nextFloat() * 1.2f);
        }
    }

    @SubscribeEvent
    public static void onLivingJump(LivingEvent.LivingJumpEvent event) {
        EntityLivingBase entity = event.getEntityLiving();
        BlockPos below = new BlockPos(entity.field_70165_t, entity.func_174813_aQ().field_72338_b - 0.01, entity.field_70161_v);
        if (entity.field_70170_p.func_180495_p(below).func_177230_c() == FFDBlocks.HONEY_BLOCK) {
            entity.field_70181_x *= 0.5;
        }
    }

    @SubscribeEvent
    public static void onLogStripped(PlayerInteractEvent.RightClickBlock event) {
        if (!(event.getItemStack().func_77973_b() instanceof ItemAxe && event.getFace() != null && event.getEntityPlayer().func_175151_a(event.getPos(), event.getFace(), event.getItemStack()) && event.getWorld().func_175660_a(event.getEntityPlayer(), event.getPos()))) {
            return;
        }
        IBlockState state = event.getWorld().func_180495_p(event.getPos());
        IBlockState strippedState = FFDGameplayEvents.strippedVariant(state);
        if (strippedState == null) {
            return;
        }
        if (event.getWorld().field_72995_K) {
            event.setCanceled(true);
            event.setCancellationResult(EnumActionResult.SUCCESS);
            return;
        }
        if (!event.getWorld().func_180501_a(event.getPos(), strippedState, 11)) {
            return;
        }
        ItemStack held = event.getItemStack();
        if (!event.getEntityPlayer().field_71075_bZ.field_75098_d) {
            held.func_77972_a(1, (EntityLivingBase)event.getEntityPlayer());
        }
        event.getWorld().func_184133_a(null, event.getPos(), FFDSounds.AXE_STRIP, SoundCategory.BLOCKS, 1.0f, 1.0f);
        event.setCanceled(true);
        event.setCancellationResult(EnumActionResult.SUCCESS);
    }

    @SubscribeEvent
    public static void onRootedDirtTilled(PlayerInteractEvent.RightClickBlock event) {
        if (event.getWorld().field_72995_K || !(event.getItemStack().func_77973_b() instanceof ItemHoe) || event.getWorld().func_180495_p(event.getPos()).func_177230_c() != FFDBlocks.ROOTED_DIRT || event.getFace() == EnumFacing.DOWN || !event.getWorld().func_175623_d(event.getPos().func_177984_a())) {
            return;
        }
        event.getWorld().func_180501_a(event.getPos(), Blocks.field_150346_d.func_176223_P(), 11);
        ItemStack roots = FFDItems.effectiveStack(FFDItems.HANGING_ROOTS);
        if (!roots.func_190926_b()) {
            Block.func_180635_a((World)event.getWorld(), (BlockPos)event.getPos().func_177972_a(event.getFace()), (ItemStack)roots);
        }
        if (!event.getEntityPlayer().field_71075_bZ.field_75098_d) {
            event.getItemStack().func_77972_a(1, (EntityLivingBase)event.getEntityPlayer());
        }
        event.getWorld().func_184133_a(null, event.getPos(), SoundEvents.field_187693_cj, SoundCategory.BLOCKS, 1.0f, 1.0f);
        event.setCanceled(true);
        event.setCancellationResult(EnumActionResult.SUCCESS);
    }

    private static IBlockState strippedVariant(IBlockState state) {
        IBlockState custom;
        Block block = state.func_177230_c();
        FFDCustomStrippedWoods.Entry customEntry = FFDCustomStrippedWoods.findSource(state);
        IBlockState iBlockState = custom = customEntry == null ? null : customEntry.strippedState(state);
        if (custom != null) {
            return custom;
        }
        if (block == FFDBlocks.CHERRY_LOG || block == FFDBlocks.CHERRY_WOOD) {
            return FFDGameplayEvents.strippedState((Block)(block == FFDBlocks.CHERRY_LOG ? FFDBlocks.STRIPPED_CHERRY_LOG : FFDBlocks.STRIPPED_CHERRY_WOOD), (EnumFacing.Axis)state.func_177229_b((IProperty)BlockRotatedPillar.field_176298_M));
        }
        if (block == FFDBlocks.MANGROVE_LOG || block == FFDBlocks.MANGROVE_WOOD) {
            return FFDGameplayEvents.strippedState((Block)(block == FFDBlocks.MANGROVE_LOG ? FFDBlocks.STRIPPED_MANGROVE_LOG : FFDBlocks.STRIPPED_MANGROVE_WOOD), (EnumFacing.Axis)state.func_177229_b((IProperty)BlockRotatedPillar.field_176298_M));
        }
        if (block == FFDBlocks.BAMBOO_BLOCK) {
            return FFDGameplayEvents.strippedState((Block)FFDBlocks.STRIPPED_BAMBOO_BLOCK, (EnumFacing.Axis)state.func_177229_b((IProperty)BlockRotatedPillar.field_176298_M));
        }
        if (block == FFDBlocks.CRIMSON_STEM) {
            return FFDGameplayEvents.strippedState(FFDItems.effectiveBlock((Block)FFDBlocks.STRIPPED_CRIMSON_STEM), (EnumFacing.Axis)state.func_177229_b((IProperty)BlockRotatedPillar.field_176298_M));
        }
        if (block == FFDBlocks.CRIMSON_HYPHAE) {
            return FFDGameplayEvents.strippedState(FFDItems.effectiveBlock((Block)FFDBlocks.STRIPPED_CRIMSON_HYPHAE), (EnumFacing.Axis)state.func_177229_b((IProperty)BlockRotatedPillar.field_176298_M));
        }
        if (block == FFDBlocks.WARPED_STEM) {
            return FFDGameplayEvents.strippedState(FFDItems.effectiveBlock((Block)FFDBlocks.STRIPPED_WARPED_STEM), (EnumFacing.Axis)state.func_177229_b((IProperty)BlockRotatedPillar.field_176298_M));
        }
        if (block == FFDBlocks.WARPED_HYPHAE) {
            return FFDGameplayEvents.strippedState(FFDItems.effectiveBlock((Block)FFDBlocks.STRIPPED_WARPED_HYPHAE), (EnumFacing.Axis)state.func_177229_b((IProperty)BlockRotatedPillar.field_176298_M));
        }
        if (!FFDItems.isStrippedWoodEnabled()) {
            return null;
        }
        for (int index = 0; index < FFDBlocks.WOODS.length; ++index) {
            if (block != FFDBlocks.WOODS[index]) continue;
            return FFDGameplayEvents.strippedState(FFDItems.effectiveBlock((Block)FFDBlocks.STRIPPED_WOODS[index]), (EnumFacing.Axis)state.func_177229_b((IProperty)BlockRotatedPillar.field_176298_M));
        }
        if (block != Blocks.field_150364_r && block != Blocks.field_150363_s) {
            return null;
        }
        int metadata = block.func_176201_c(state);
        int index = block == Blocks.field_150364_r ? metadata & 3 : 4 + (metadata & 1);
        BlockLog.EnumAxis oldAxis = (BlockLog.EnumAxis)state.func_177229_b((IProperty)BlockLog.field_176299_a);
        Block target = FFDItems.effectiveBlock((Block)(oldAxis == BlockLog.EnumAxis.NONE ? FFDBlocks.STRIPPED_WOODS[index] : FFDBlocks.STRIPPED_LOGS[index]));
        EnumFacing.Axis axis = oldAxis == BlockLog.EnumAxis.X ? EnumFacing.Axis.X : (oldAxis == BlockLog.EnumAxis.Z ? EnumFacing.Axis.Z : EnumFacing.Axis.Y);
        return FFDGameplayEvents.strippedState(target, axis);
    }

    private static IBlockState strippedState(Block block, EnumFacing.Axis axis) {
        if (block == null) {
            return null;
        }
        IBlockState state = block.func_176223_P();
        if (state.func_177227_a().contains(BlockRotatedPillar.field_176298_M)) {
            return state.func_177226_a((IProperty)BlockRotatedPillar.field_176298_M, (Comparable)axis);
        }
        if (state.func_177227_a().contains(BlockLog.field_176299_a)) {
            BlockLog.EnumAxis oldAxis = axis == EnumFacing.Axis.X ? BlockLog.EnumAxis.X : (axis == EnumFacing.Axis.Z ? BlockLog.EnumAxis.Z : BlockLog.EnumAxis.Y);
            return state.func_177226_a((IProperty)BlockLog.field_176299_a, (Comparable)oldAxis);
        }
        return state;
    }

    @SubscribeEvent
    public static void onEntityJoinWorld(EntityJoinWorldEvent event) {
        if (event.getWorld().field_72995_K) {
            return;
        }
        if (event.getEntity() instanceof EntityArrow) {
            EntityArrow arrow = (EntityArrow)event.getEntity();
            if (arrow.field_70250_c == null && arrow.getEntityData().func_186855_b(PORTAL_ARROW_SHOOTER)) {
                arrow.field_70250_c = event.getWorld().func_73046_m().func_184103_al().func_177451_a(arrow.getEntityData().func_186857_a(PORTAL_ARROW_SHOOTER));
            }
        }
        if (FFDEntities.isLocalCatEnabled() && event.getEntity().getClass() == EntityOcelot.class && ((EntityOcelot)event.getEntity()).func_70909_n()) {
            NBTTagCompound legacyData = new NBTTagCompound();
            event.getEntity().func_189511_e(legacyData);
            EntityCat cat = new EntityCat(event.getWorld());
            cat.func_70020_e(legacyData);
            event.setCanceled(true);
            event.getWorld().func_72838_d((Entity)cat);
            return;
        }
        if (FFDEntities.isLocalCatEnabled() && event.getEntity().getClass() == EntityOcelot.class) {
            EntityOcelot ocelot = (EntityOcelot)event.getEntity();
            ArrayList<EntityAIBase> vanillaAvoidTasks = new ArrayList<EntityAIBase>();
            for (EntityAITasks.EntityAITaskEntry entityAITaskEntry : ocelot.field_70714_bg.field_75782_a) {
                if (entityAITaskEntry.field_75731_b != 4 || entityAITaskEntry.field_75733_a.getClass() != EntityAIAvoidEntity.class) continue;
                vanillaAvoidTasks.add(entityAITaskEntry.field_75733_a);
            }
            for (EntityAIBase entityAIBase : vanillaAvoidTasks) {
                ocelot.field_70714_bg.func_85156_a(entityAIBase);
            }
            boolean hasTrustAvoidTask = false;
            for (EntityAITasks.EntityAITaskEntry task : ocelot.field_70714_bg.field_75782_a) {
                if (!(task.field_75733_a instanceof EntityAIOcelotAvoidUntrustedPlayer)) continue;
                hasTrustAvoidTask = true;
                break;
            }
            if (!hasTrustAvoidTask) {
                ocelot.field_70714_bg.func_75776_a(4, (EntityAIBase)new EntityAIOcelotAvoidUntrustedPlayer(ocelot));
            }
        }
        if (FFDItems.isTurtleEnabled() && event.getEntity() instanceof EntityCreature) {
            FFDGameplayEvents.addTurtleTargeting((EntityCreature)event.getEntity());
        }
        if (FFDEntities.isLocalAxolotlEnabled() && event.getEntity() instanceof EntityGuardian) {
            FFDGameplayEvents.addAxolotlTargeting((EntityGuardian)event.getEntity());
        }
    }

    @SubscribeEvent(priority=EventPriority.HIGH)
    public static void onOcelotTrustInteraction(PlayerInteractEvent.EntityInteract event) {
        boolean trusted;
        if (event.isCanceled() || !FFDEntities.isLocalCatEnabled() || event.getTarget().getClass() != EntityOcelot.class || event.getItemStack().func_77973_b() != Items.field_151115_aP || event.getEntityPlayer().func_70068_e(event.getTarget()) > 9.0) {
            return;
        }
        EntityOcelot ocelot = (EntityOcelot)event.getTarget();
        boolean temptTaskRunning = false;
        for (EntityAITasks.EntityAITaskEntry task : ocelot.field_70714_bg.field_75782_a) {
            if (!(task.field_75733_a instanceof EntityAITempt) || !((EntityAITempt)task.field_75733_a).func_75277_f()) continue;
            temptTaskRunning = true;
            break;
        }
        if (!temptTaskRunning) {
            return;
        }
        ItemStack fish = event.getItemStack();
        boolean rawCodOrSalmon = fish.func_77960_j() == 0 || fish.func_77960_j() == 1;
        event.setCanceled(true);
        event.setCancellationResult(rawCodOrSalmon ? EnumActionResult.SUCCESS : EnumActionResult.FAIL);
        if (event.getWorld().field_72995_K || !rawCodOrSalmon || FFDOcelotTrust.isTrusting(ocelot)) {
            return;
        }
        EntityPlayer player = event.getEntityPlayer();
        if (!player.field_71075_bZ.field_75098_d) {
            fish.func_190918_g(1);
        }
        boolean bl = trusted = ocelot.func_70681_au().nextInt(3) == 0;
        if (trusted) {
            FFDOcelotTrust.setTrusting(ocelot, true);
        }
        event.getWorld().func_72960_a((Entity)ocelot, (byte)(trusted ? 7 : 6));
    }

    @SubscribeEvent(priority=EventPriority.HIGH)
    public static void onIronGolemRepair(PlayerInteractEvent.EntityInteract event) {
        if (event.isCanceled() || !(event.getTarget() instanceof EntityIronGolem) || event.getItemStack().func_77973_b() != Items.field_151042_j) {
            return;
        }
        EntityIronGolem golem = (EntityIronGolem)event.getTarget();
        if (golem.func_110143_aJ() >= golem.func_110138_aP()) {
            return;
        }
        event.setCanceled(true);
        event.setCancellationResult(EnumActionResult.SUCCESS);
        event.getEntityPlayer().func_184609_a(event.getHand());
        if (event.getWorld().field_72995_K) {
            return;
        }
        golem.func_70691_i(25.0f);
        golem.func_184185_a(FFDSounds.IRON_GOLEM_REPAIR, 1.0f, 1.0f + (golem.func_70681_au().nextFloat() - golem.func_70681_au().nextFloat()) * 0.2f);
        if (!event.getEntityPlayer().field_71075_bZ.field_75098_d) {
            event.getItemStack().func_190918_g(1);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onIronGolemDamage(LivingDamageEvent event) {
        if (event.isCanceled() || event.getEntityLiving().field_70170_p.field_72995_K || !(event.getEntityLiving() instanceof EntityIronGolem) || event.getAmount() <= 0.0f) {
            return;
        }
        EntityIronGolem golem = (EntityIronGolem)event.getEntityLiving();
        if (FFDGameplayEvents.golemCrackStage(golem.func_110143_aJ(), golem.func_110138_aP()) != FFDGameplayEvents.golemCrackStage(Math.max(0.0f, golem.func_110143_aJ() - event.getAmount()), golem.func_110138_aP())) {
            golem.func_184185_a(FFDSounds.IRON_GOLEM_DAMAGE, 1.0f, 1.0f);
        }
    }

    private static int golemCrackStage(float health, float maximum) {
        float ratio = health / maximum;
        return ratio < 0.25f ? 3 : (ratio < 0.5f ? 2 : (ratio < 0.75f ? 1 : 0));
    }

    @SubscribeEvent(priority=EventPriority.HIGH)
    public static void onVillagerTradeListCreate(PlayerInteractEvent.EntityInteract event) {
        boolean newTrades;
        if (!FFDConfig.modernVillagerSystem || event.isCanceled() || event.getWorld().field_72995_K || event.getEntityPlayer().func_70093_af() || !(event.getTarget() instanceof EntityVillager)) {
            return;
        }
        EntityVillager villager = (EntityVillager)event.getTarget();
        ItemStack interactionItem = event.getEntityPlayer().func_184586_b(event.getHand());
        if (!villager.func_70089_S() || villager.func_70940_q() || FFDVillagerHomes.isSleeping(villager) || interactionItem.func_77973_b() == Items.field_151063_bx || interactionItem.func_77973_b() == Items.field_151057_cb) {
            return;
        }
        if (villager.func_70631_g_()) {
            FFDVillagerTypes.refuseTrade(villager);
            event.setCancellationResult(EnumActionResult.SUCCESS);
            event.setCanceled(true);
            return;
        }
        FFDWorkstationLifecycle.validateWorkstation(villager);
        FFDModernVillagerTrades.refreshUntradedProfile(villager);
        if (FFDProfessionWorkstations.isProfessionUnassigned(villager)) {
            if (event.getHand() == EnumHand.MAIN_HAND) {
                FFDVillagerTypes.refuseTrade(villager);
            }
            event.setCancellationResult(EnumActionResult.SUCCESS);
            event.setCanceled(true);
            return;
        }
        if (villager.getEntityData().func_74767_n("farmers_future_delight:has_traded")) {
            return;
        }
        String appliedTag = FFDTradeConfiguration.getAppliedTag();
        if (villager.getEntityData().func_74767_n(appliedTag) || !FFDTradeConfiguration.hasProfile(villager)) {
            return;
        }
        Object currentTrades = ObfuscationReflectionHelper.getPrivateValue(EntityVillager.class, (Object)villager, (String)"field_70963_i");
        boolean bl = newTrades = currentTrades == null;
        if (!newTrades && villager.getEntityData().func_74767_n("farmers_future_delight:legacy_trade_history_unknown")) {
            return;
        }
        if (!newTrades && !FFDTradeConfiguration.shouldUpdateExistingUntradedVillagers()) {
            return;
        }
        MerchantRecipeList recipes = villager.func_70934_b(event.getEntityPlayer());
        if (recipes == null) {
            return;
        }
        if (villager.getEntityData().func_74767_n(appliedTag)) {
            return;
        }
        if (!newTrades) {
            for (MerchantRecipe recipe : recipes) {
                if (recipe.func_180321_e() <= 0) continue;
                return;
            }
        }
        if (FFDTradeConfiguration.apply(villager, recipes)) {
            villager.getEntityData().func_74757_a(appliedTag, true);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onVillagerEmptyTradeList(PlayerInteractEvent.EntityInteract event) {
        if (!FFDConfig.modernVillagerSystem || event.isCanceled() || event.getWorld().field_72995_K || event.getEntityPlayer().func_70093_af() || event.getTarget().getClass() != EntityVillager.class) {
            return;
        }
        EntityVillager villager = (EntityVillager)event.getTarget();
        ItemStack held = event.getEntityPlayer().func_184586_b(event.getHand());
        if (!villager.func_70089_S() || villager.func_70940_q() || FFDVillagerHomes.isSleeping(villager) || held.func_77973_b() == Items.field_151063_bx || held.func_77973_b() == Items.field_151057_cb) {
            return;
        }
        MerchantRecipeList offers = villager.func_70934_b(event.getEntityPlayer());
        if (offers == null || !offers.isEmpty()) {
            return;
        }
        if (event.getHand() == EnumHand.MAIN_HAND) {
            FFDVillagerTypes.refuseTrade(villager);
        }
        event.setCancellationResult(EnumActionResult.SUCCESS);
        event.setCanceled(true);
    }

    private static void addTurtleTargeting(EntityCreature creature) {
        if (FFDConfig.isConfiguredEntity(FFDConfig.turtleEggDestroyingMobs, (Entity)creature) && !(creature instanceof EntityTurtle) && !FFDConfig.isTurtleEntity((Entity)creature) && creature.field_70714_bg.field_75782_a.stream().noneMatch(task -> task.field_75733_a instanceof EntityAITrampleTurtleEgg)) {
            creature.field_70714_bg.func_75776_a(4, (EntityAIBase)new EntityAITrampleTurtleEgg(creature));
        }
        if (!(creature instanceof EntityPigZombie) && FFDConfig.isConfiguredEntity(FFDConfig.turtleBabyPredatorMobs, (Entity)creature) && creature.field_70715_bh.field_75782_a.stream().noneMatch(task -> task.field_75733_a instanceof BabyTurtleTarget)) {
            creature.field_70715_bh.func_75776_a(5, (EntityAIBase)new BabyTurtleTarget(creature));
        }
    }

    private static boolean isBabyTurtleTarget(EntityLivingBase entity) {
        return FFDConfig.isTurtleEntity((Entity)entity) && entity instanceof EntityAgeable && ((EntityAgeable)entity).func_70631_g_() && !entity.func_70090_H();
    }

    private static void addAxolotlTargeting(final EntityGuardian guardian) {
        if (guardian.getEntityData().func_74767_n(AXOLOTL_GUARDIAN_AI_TAG)) {
            return;
        }
        guardian.field_70715_bh.func_75776_a(1, (EntityAIBase)new EntityAINearestAttackableTarget<EntityAxolotl>((EntityCreature)guardian, EntityAxolotl.class, 10, true, false, (Predicate)new Predicate<EntityAxolotl>(){

            public boolean apply(EntityAxolotl axolotl) {
                return axolotl != null && !axolotl.isPlayingDead() && axolotl.func_70068_e((Entity)guardian) > 9.0;
            }
        }){

            public boolean func_75253_b() {
                EntityLivingBase target = guardian.func_70638_az();
                return target instanceof EntityAxolotl && !((EntityAxolotl)target).isPlayingDead() && target.func_70068_e((Entity)guardian) > 9.0 && super.func_75253_b();
            }
        });
        guardian.getEntityData().func_74757_a(AXOLOTL_GUARDIAN_AI_TAG, true);
    }

    private static final class BabyTurtleTarget
    extends EntityAINearestAttackableTarget<EntityLivingBase> {
        private BabyTurtleTarget(EntityCreature creature) {
            super(creature, EntityLivingBase.class, 10, true, false, x$0 -> FFDGameplayEvents.isBabyTurtleTarget(x$0));
        }
    }
}

