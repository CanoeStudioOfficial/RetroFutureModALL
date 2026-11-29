/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.MapMaker
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockCauldron
 *  net.minecraft.block.BlockFenceGate
 *  net.minecraft.block.BlockJukebox$TileEntityJukebox
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.block.BlockSign
 *  net.minecraft.block.BlockSilverfish
 *  net.minecraft.block.BlockSilverfish$EnumType
 *  net.minecraft.block.BlockSponge
 *  net.minecraft.block.BlockStone
 *  net.minecraft.block.BlockStone$EnumType
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.material.EnumPushReaction
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.enchantment.EnchantmentHelper
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityAgeable
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.IEntityLivingData
 *  net.minecraft.entity.IJumpingMount
 *  net.minecraft.entity.MoverType
 *  net.minecraft.entity.item.EntityBoat
 *  net.minecraft.entity.item.EntityFireworkRocket
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.item.EntityMinecartTNT
 *  net.minecraft.entity.item.EntityTNTPrimed
 *  net.minecraft.entity.item.EntityXPOrb
 *  net.minecraft.entity.monster.AbstractSkeleton
 *  net.minecraft.entity.monster.EntityCreeper
 *  net.minecraft.entity.monster.EntityShulker
 *  net.minecraft.entity.monster.EntitySkeleton
 *  net.minecraft.entity.passive.EntityBat
 *  net.minecraft.entity.passive.EntitySkeletonHorse
 *  net.minecraft.entity.passive.EntityWaterMob
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.entity.projectile.EntityArrow
 *  net.minecraft.entity.projectile.EntityEgg
 *  net.minecraft.entity.projectile.EntityFireball
 *  net.minecraft.entity.projectile.EntityShulkerBullet
 *  net.minecraft.entity.projectile.EntitySnowball
 *  net.minecraft.entity.projectile.EntityThrowable
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.init.MobEffects
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.ItemWritableBook
 *  net.minecraft.item.ItemWrittenBook
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.pathfinding.Path
 *  net.minecraft.pathfinding.PathNodeType
 *  net.minecraft.pathfinding.PathPoint
 *  net.minecraft.pathfinding.WalkNodeProcessor
 *  net.minecraft.potion.Potion
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.tileentity.TileEntityBeacon
 *  net.minecraft.tileentity.TileEntityPiston
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Axis
 *  net.minecraft.util.EnumFacing$Plane
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.util.math.RayTraceResult$Type
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.GameRules
 *  net.minecraft.world.GameRules$ValueType
 *  net.minecraft.world.GameType
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.storage.loot.LootContext
 *  net.minecraftforge.common.ForgeHooks
 *  net.minecraftforge.event.entity.living.LivingDropsEvent
 *  net.minecraftforge.fluids.Fluid
 *  net.minecraftforge.fml.common.Loader
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.core;

import com.google.common.collect.MapMaker;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockCauldron;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockJukebox;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockSign;
import net.minecraft.block.BlockSilverfish;
import net.minecraft.block.BlockSponge;
import net.minecraft.block.BlockStone;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.IJumpingMount;
import net.minecraft.entity.MoverType;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.item.EntityFireworkRocket;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityMinecartTNT;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.monster.AbstractSkeleton;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityShulker;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.passive.EntityBat;
import net.minecraft.entity.passive.EntitySkeletonHorse;
import net.minecraft.entity.passive.EntityWaterMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityEgg;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.entity.projectile.EntityShulkerBullet;
import net.minecraft.entity.projectile.EntitySnowball;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.init.MobEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemWritableBook;
import net.minecraft.item.ItemWrittenBook;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.pathfinding.Path;
import net.minecraft.pathfinding.PathNodeType;
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.pathfinding.WalkNodeProcessor;
import net.minecraft.potion.Potion;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityBeacon;
import net.minecraft.tileentity.TileEntityPiston;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.GameRules;
import net.minecraft.world.GameType;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xy177.farmersfuturedelight.api.IWaterloggableBlock;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.FFDEntityLootTables;
import xy177.farmersfuturedelight.common.FFDPowderSnowEvents;
import xy177.farmersfuturedelight.common.block.BlockAbstractCandle;
import xy177.farmersfuturedelight.common.block.BlockLightningRod;
import xy177.farmersfuturedelight.common.block.BlockNoFacePumpkin;
import xy177.farmersfuturedelight.common.block.BlockPowderSnow;
import xy177.farmersfuturedelight.common.block.WaterloggedPlantFluid;
import xy177.farmersfuturedelight.common.compat.FFDWingsCompat;
import xy177.farmersfuturedelight.common.entity.EntityCamel;
import xy177.farmersfuturedelight.common.entity.EntityDolphin;
import xy177.farmersfuturedelight.common.fluid.FFDFluidloggedApiAccess;
import xy177.farmersfuturedelight.common.fluid.FFDStoredFluidStates;
import xy177.farmersfuturedelight.common.item.INetheriteItem;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDPotions;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.world.FFDWorldgenFluidUpdates;
import xy177.farmersfuturedelight.common.world.modern.ModernGenerationLifecycle;
import xy177.farmersfuturedelight.common.world.modern.ModernLightAccess;
import xy177.farmersfuturedelight.core.FFDFireworkHooks;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public final class FFDGameplayHooks {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Gameplay Hooks");
    public static final String PLAYERS_SLEEPING_PERCENTAGE_RULE = "playersSleepingPercentage";
    private static final int DEFAULT_SLEEPING_PERCENTAGE = 100;
    private static final float MODERN_CLOUD_HEIGHT = 192.0f;
    private static final int LIGHTNING_ROD_RANGE = 128;
    private static final String XP_MERGE_COUNT_TAG = "ffdExperienceOrbCount";
    private static final int MAX_BOOK_PAGES = 100;
    private static final int MAX_BOOK_PAGE_LENGTH = 1024;
    private static final Map<Entity, Boolean> SWEET_BERRY_SLOWDOWN = new MapMaker().weakKeys().makeMap();
    private static final DamageSource SWEET_BERRY_DAMAGE = new DamageSource("sweetBerryBush");
    private static Method shulkerTeleportMethod;
    private static DataParameter<Byte> entityFlags;
    private static boolean entityFlagsResolved;
    private static Block blockFlowerChorus;
    private static final ThreadLocal<FFDSpawnGroupData> NATURAL_SPAWN_GROUP;

    private FFDGameplayHooks() {
    }

    public static boolean canControlMountJump(IJumpingMount mount, EntityPlayer rider) {
        return (!(mount instanceof EntityCamel) || ((Entity)mount).func_184179_bs() == rider) && mount.func_184776_b();
    }

    public static boolean isWritableBookEditValid(NBTTagCompound tag) {
        return ItemWritableBook.func_150930_a((NBTTagCompound)tag) && FFDGameplayHooks.isBookPageContentValid(tag);
    }

    public static boolean isWrittenBookSignValid(NBTTagCompound tag) {
        return ItemWrittenBook.func_77828_a((NBTTagCompound)tag) && FFDGameplayHooks.isBookPageContentValid(tag);
    }

    private static boolean isBookPageContentValid(NBTTagCompound tag) {
        NBTTagList pages = tag.func_150295_c("pages", 8);
        if (pages.func_74745_c() > 100) {
            return false;
        }
        for (int index = 0; index < pages.func_74745_c(); ++index) {
            if (pages.func_150307_f(index).length() <= 1024) continue;
            return false;
        }
        return true;
    }

    public static boolean canEatFood(boolean original, EntityPlayer player) {
        return original || player.field_71075_bZ.field_75102_a;
    }

    public static boolean canPistonBlocksStick(IBlockState first, IBlockState second) {
        Block firstBlock = first.func_177230_c();
        Block secondBlock = second.func_177230_c();
        return !(firstBlock == FFDBlocks.HONEY_BLOCK && secondBlock == Blocks.field_180399_cE || firstBlock == Blocks.field_180399_cE && secondBlock == FFDBlocks.HONEY_BLOCK);
    }

    public static boolean pistonAcceleratesEntities(boolean sticky, IBlockState state) {
        return sticky && state.func_177230_c() != FFDBlocks.HONEY_BLOCK;
    }

    public static boolean canPistonPullBlock(boolean allowed, IBlockState first, IBlockState second) {
        return allowed && FFDGameplayHooks.canPistonBlocksStick(first, second);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void moveHoneyPistonEntities(TileEntityPiston piston, float progress, float newProgress, ThreadLocal<EnumFacing> movingEntity) {
        EnumFacing movement;
        if (piston.func_174927_b().func_177230_c() != FFDBlocks.HONEY_BLOCK) {
            return;
        }
        EnumFacing facing = piston.func_174930_e();
        EnumFacing enumFacing = movement = piston.func_145868_b() ? facing : facing.func_176734_d();
        if (movement.func_176740_k() == EnumFacing.Axis.Y) {
            return;
        }
        World world = piston.func_145831_w();
        BlockPos pos = piston.func_174877_v();
        double offset = piston.func_145868_b() ? (double)progress - 1.0 : 1.0 - (double)progress;
        AxisAlignedBB box = new AxisAlignedBB(0.0, 0.9375, 0.0, 1.0, 1.500001, 1.0).func_186670_a(pos).func_72317_d(offset * (double)facing.func_82601_c(), 0.0, offset * (double)facing.func_82599_e());
        double distance = newProgress - progress;
        for (Entity entity : world.func_72839_b(null, box)) {
            boolean supported = new BlockPos(entity.field_70165_t, entity.func_174813_aQ().field_72338_b - 0.2, entity.field_70161_v).equals((Object)pos);
            if (entity.func_184192_z() != EnumPushReaction.NORMAL || !entity.field_70122_E || !supported && (entity.field_70165_t < box.field_72340_a || entity.field_70165_t > box.field_72336_d || entity.field_70161_v < box.field_72339_c || entity.field_70161_v > box.field_72334_f)) continue;
            EnumFacing previous = movingEntity.get();
            movingEntity.set(movement);
            try {
                entity.func_70091_d(MoverType.PISTON, distance * (double)movement.func_82601_c(), 0.0, distance * (double)movement.func_82599_e());
            }
            finally {
                movingEntity.set(previous);
            }
        }
    }

    public static IEntityLivingData prepareNaturalSpawnGroupData(IEntityLivingData data) {
        FFDSpawnGroupData group = data instanceof FFDSpawnGroupData ? (FFDSpawnGroupData)data : new FFDSpawnGroupData(data);
        NATURAL_SPAWN_GROUP.set(group);
        return group.delegate;
    }

    public static IEntityLivingData finishNaturalSpawn(EntityLiving entity, IEntityLivingData data) {
        FFDSpawnGroupData group = NATURAL_SPAWN_GROUP.get();
        NATURAL_SPAWN_GROUP.remove();
        if (group == null) {
            return data;
        }
        group.delegate = data;
        if (entity instanceof EntityAgeable && group.groupSize > 0 && entity.field_70170_p.field_73012_v.nextFloat() < 0.05f) {
            ((EntityAgeable)entity).func_70873_a(-24000);
        }
        group.groupSize++;
        return group;
    }

    public static boolean holdClimbingPosition(boolean sneaking, EntityLivingBase entity) {
        return sneaking && entity.field_70170_p.func_180495_p(new BlockPos(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v)).func_177230_c() != FFDBlocks.SCAFFOLDING;
    }

    public static float explosionDropChance(float original, Entity source, World world) {
        if (!(source instanceof EntityTNTPrimed) && !(source instanceof EntityMinecartTNT)) {
            return original;
        }
        return world.func_82736_K().func_82766_b("tntExplosionDropDecay") ? original : 1.0f;
    }

    public static void ensurePortingGameRules(GameRules rules) {
        if (!rules.func_82765_e("tntExplosionDropDecay")) {
            rules.func_180262_a("tntExplosionDropDecay", "false", GameRules.ValueType.BOOLEAN_VALUE);
        }
        if (!rules.func_82765_e("projectilesCanBreakBlocks")) {
            rules.func_180262_a("projectilesCanBreakBlocks", "true", GameRules.ValueType.BOOLEAN_VALUE);
        }
    }

    public static boolean isBlockBreakingProjectile(Entity projectile) {
        return projectile.field_70170_p.func_82736_K().func_82766_b("projectilesCanBreakBlocks") && (projectile instanceof EntityArrow || projectile instanceof EntityFireball || projectile instanceof EntitySnowball || projectile instanceof EntityEgg || projectile instanceof EntityFireworkRocket);
    }

    public static boolean breakChorusFlowerOnProjectile(Entity projectile, RayTraceResult hit) {
        if (projectile.field_70170_p.field_72995_K || hit == null || hit.field_72313_a != RayTraceResult.Type.BLOCK || !FFDGameplayHooks.isBlockBreakingProjectile(projectile)) {
            return false;
        }
        BlockPos pos = hit.func_178782_a();
        if (blockFlowerChorus == null) {
            blockFlowerChorus = (Block)Block.field_149771_c.func_82594_a((Object)new ResourceLocation("minecraft:chorus_flower"));
        }
        if (projectile.field_70170_p.func_180495_p(pos).func_177230_c() != blockFlowerChorus) {
            return false;
        }
        Entity owner = FFDGameplayHooks.getImpactProjectileOwner(projectile);
        if (owner != null && !(owner instanceof EntityPlayer) && !projectile.field_70170_p.func_82736_K().func_82766_b("mobGriefing")) {
            return false;
        }
        Block block = projectile.field_70170_p.func_180495_p(pos).func_177230_c();
        if (owner == null && projectile.field_70170_p.func_72912_H().func_76077_q() == GameType.ADVENTURE && !FFDGameplayHooks.canProjectileBreak(projectile, block)) {
            return false;
        }
        if (owner instanceof EntityPlayer) {
            boolean adventure;
            EntityPlayer player = (EntityPlayer)owner;
            boolean bl = player instanceof EntityPlayerMP ? ((EntityPlayerMP)player).field_71134_c.func_73081_b() == GameType.ADVENTURE : (adventure = !player.field_71075_bZ.field_75099_e);
            if (adventure && !FFDGameplayHooks.canProjectileBreak(projectile, block) || !projectile.field_70170_p.func_175660_a(player, pos)) {
                return false;
            }
        }
        return projectile.field_70170_p.func_175655_b(pos, true);
    }

    public static Entity getImpactProjectileOwner(Entity projectile) {
        if (projectile instanceof EntityArrow) {
            return ((EntityArrow)projectile).field_70250_c;
        }
        if (projectile instanceof EntityFireball) {
            return ((EntityFireball)projectile).field_70235_a;
        }
        if (projectile instanceof EntityFireworkRocket) {
            return FFDFireworkHooks.getShooter((EntityFireworkRocket)projectile);
        }
        return projectile instanceof EntityThrowable ? ((EntityThrowable)projectile).func_85052_h() : null;
    }

    public static void captureProjectileCanDestroy(Entity projectile, ItemStack ammunition) {
        if (projectile == null || ammunition == null || !ammunition.func_77942_o() || !ammunition.func_77978_p().func_150297_b("CanDestroy", 9)) {
            return;
        }
        NBTTagList canDestroy = ammunition.func_77978_p().func_150295_c("CanDestroy", 8);
        projectile.getEntityData().func_74782_a("ffdCanDestroy", (NBTBase)canDestroy.func_74737_b());
    }

    private static boolean canProjectileBreak(Entity projectile, Block block) {
        NBTTagCompound data = projectile.getEntityData();
        if (!data.func_150297_b("ffdCanDestroy", 9)) {
            return false;
        }
        ItemStack permissions = new ItemStack(Items.field_151032_g);
        NBTTagCompound tag = new NBTTagCompound();
        tag.func_74782_a("CanDestroy", (NBTBase)data.func_150295_c("ffdCanDestroy", 8).func_74737_b());
        permissions.func_77982_d(tag);
        return permissions.func_179544_c(block);
    }

    public static void dropCreeperDiscs(LivingDropsEvent event) {
        EntityLivingBase victim = event.getEntityLiving();
        Entity attacker = event.getSource().func_76346_g();
        if (!(victim instanceof EntityCreeper) || !(attacker instanceof AbstractSkeleton) && !(attacker instanceof EntitySkeletonHorse) || attacker instanceof EntitySkeleton || !victim.field_70170_p.func_82736_K().func_82766_b("doMobLoot")) {
            return;
        }
        WorldServer world = (WorldServer)victim.field_70170_p;
        LootContext context = FFDEntityLootTables.deathContext(world, victim, event.getSource(), event.isRecentlyHit());
        for (ItemStack stack : world.func_184146_ak().func_186521_a(FFDEntityLootTables.CREEPER_MUSIC_DISCS).func_186462_a(victim.func_70681_au(), context)) {
            event.getDrops().add(new EntityItem((World)world, victim.field_70165_t, victim.field_70163_u, victim.field_70161_v, stack));
        }
    }

    public static boolean dryPlacedSponge(World world, BlockPos pos, IBlockState state) {
        if (!((Boolean)state.func_177229_b((IProperty)BlockSponge.field_176313_a)).booleanValue() || !world.field_73011_w.func_177500_n()) {
            return false;
        }
        if (!world.field_72995_K) {
            world.func_180501_a(pos, Blocks.field_150360_v.func_176223_P(), 3);
            if (world instanceof WorldServer) {
                for (int particle = 0; particle < 8; ++particle) {
                    ((WorldServer)world).func_175739_a(EnumParticleTypes.CLOUD, (double)pos.func_177958_n() + world.field_73012_v.nextDouble(), (double)pos.func_177956_o() + 1.2, (double)pos.func_177952_p() + world.field_73012_v.nextDouble(), 1, 0.0, 0.0, 0.0, 0.0, new int[0]);
                }
            }
            world.func_184133_a(null, pos, FFDSounds.WET_SPONGE_DRIES, SoundCategory.BLOCKS, 1.0f, (1.0f + world.field_73012_v.nextFloat() * 0.2f) * 0.7f);
        }
        return true;
    }

    public static void consumeFood(ItemStack stack, int count, EntityLivingBase consumer) {
        if (!(consumer instanceof EntityPlayer) || !((EntityPlayer)consumer).field_71075_bZ.field_75098_d) {
            stack.func_190918_g(count);
        }
    }

    public static ItemStack foodRemainder(ItemStack remainder, ItemStack original, EntityLivingBase consumer) {
        if (consumer instanceof EntityPlayer) {
            EntityPlayer player = (EntityPlayer)consumer;
            if (player.field_71075_bZ.field_75098_d) {
                return original;
            }
            if (!original.func_190926_b()) {
                if (!player.field_71071_by.func_70441_a(remainder)) {
                    player.func_71019_a(remainder, false);
                }
                return original;
            }
        }
        return remainder;
    }

    public static boolean cannotBePickedUpByBoat(Entity entity) {
        return entity instanceof EntityWaterMob || entity instanceof EntityDolphin;
    }

    public static int biomeCreatureTypeSwitch(int[] switchTable, int ordinal) {
        return ordinal < switchTable.length ? switchTable[ordinal] : 0;
    }

    public static void onArrowImpact(EntityArrow arrow, RayTraceResult hit) {
        BlockAbstractCandle candle;
        if (arrow.field_70170_p.field_72995_K || !FFDItems.isCandleEnabled() || !arrow.func_70027_ad() || hit.field_72313_a != RayTraceResult.Type.BLOCK) {
            return;
        }
        IBlockState state = arrow.field_70170_p.func_180495_p(hit.func_178782_a());
        if (state.func_177230_c() instanceof BlockAbstractCandle && (candle = (BlockAbstractCandle)state.func_177230_c()).canLight(state)) {
            candle.setLit(arrow.field_70170_p, hit.func_178782_a(), state, true);
        }
    }

    public static SoundEvent playerHurtSound(SoundEvent original, DamageSource source) {
        return "sweetBerryBush".equals(source.field_76373_n) ? FFDSounds.PLAYER_HURT_SWEET_BERRY_BUSH : original;
    }

    public static SoundEvent playerSwimSound(SoundEvent original) {
        return FFDSounds.PLAYER_SWIM;
    }

    public static boolean canBatSpawn(EntityBat bat) {
        int top;
        World world = bat.field_70170_p;
        BlockPos pos = new BlockPos(bat.field_70165_t, bat.func_174813_aQ().field_72338_b, bat.field_70161_v);
        if (bat.func_70681_au().nextBoolean() || world.func_175671_l(pos) > bat.func_70681_au().nextInt(4)) {
            return false;
        }
        IBlockState ground = world.func_180495_p(pos.func_177977_b());
        Block block = ground.func_177230_c();
        if (block == Blocks.field_150348_b ? !((BlockStone.EnumType)ground.func_177229_b((IProperty)BlockStone.field_176247_a)).func_190912_e() : block != FFDBlocks.DEEPSLATE && block != FFDBlocks.TUFF) {
            return false;
        }
        if (world.func_175645_m(pos).func_177956_o() > pos.func_177956_o()) {
            return true;
        }
        for (int y = top = Math.min(FFDHeightHooks.maxYInclusive(world), world.func_175726_f(pos).func_76625_h() + 15); y >= pos.func_177956_o(); --y) {
            if (world.func_175623_d(new BlockPos(pos.func_177958_n(), y, pos.func_177952_p()))) continue;
            return true;
        }
        return false;
    }

    public static SoundEvent playerSplashSound(SoundEvent original, EntityPlayer player) {
        Entity passenger = player.func_184179_bs();
        EntityPlayer moving = player.func_184207_aI() && passenger != null ? passenger : player;
        float multiplier = moving == player ? 0.2f : 0.9f;
        float volume = Math.min(1.0f, MathHelper.func_76133_a((double)(moving.field_70159_w * moving.field_70159_w * (double)0.2f + moving.field_70181_x * moving.field_70181_x + moving.field_70179_y * moving.field_70179_y * (double)0.2f)) * multiplier);
        return volume < 0.25f ? FFDSounds.PLAYER_SPLASH : FFDSounds.PLAYER_SPLASH_HIGH_SPEED;
    }

    public static byte sweetBerryHurtStatus(byte status, EntityLivingBase entity, DamageSource source) {
        return (byte)(status == 2 && entity instanceof EntityPlayer && "sweetBerryBush".equals(source.field_76373_n) ? 44 : status);
    }

    public static byte normalizeSweetBerryHurtStatus(byte status) {
        return status == 44 ? (byte)2 : (byte)status;
    }

    public static DamageSource sweetBerryHurtSource(DamageSource original, byte status) {
        return status == 44 ? SWEET_BERRY_DAMAGE : original;
    }

    public static void markSweetBerrySlowdown(Entity entity) {
        entity.field_70143_R = 0.0f;
        SWEET_BERRY_SLOWDOWN.put(entity, Boolean.TRUE);
    }

    public static double consumeSweetBerrySlowdown(Entity entity, MoverType type) {
        if (!SWEET_BERRY_SLOWDOWN.containsKey(entity) || SWEET_BERRY_SLOWDOWN.remove(entity) == null) {
            return 1.0;
        }
        entity.field_70159_w = 0.0;
        entity.field_70181_x = 0.0;
        entity.field_70179_y = 0.0;
        return type != MoverType.PISTON && (!(entity instanceof EntityPlayerMP) || type != MoverType.PLAYER) ? (double)0.8f : 1.0;
    }

    public static double sweetBerryVerticalMultiplier(double horizontal) {
        return horizontal < 1.0 ? 0.75 : 1.0;
    }

    public static boolean hasEnoughFullySleepingPlayers(WorldServer world) {
        if (world == null || world.field_72995_K) {
            return false;
        }
        GameRules rules = world.func_82736_K();
        FFDGameplayHooks.ensureSleepingPercentageRule(rules);
        int eligiblePlayers = 0;
        int sleepingPlayers = 0;
        for (EntityPlayer player : world.field_73010_i) {
            if (player.func_175149_v()) continue;
            ++eligiblePlayers;
            if (!player.func_71026_bH()) continue;
            ++sleepingPlayers;
        }
        if (eligiblePlayers == 0 || sleepingPlayers == 0) {
            return false;
        }
        int percentage = Math.max(0, Math.min(100, rules.func_180263_c(PLAYERS_SLEEPING_PERCENTAGE_RULE)));
        int requiredPlayers = Math.max(1, (eligiblePlayers * percentage + 99) / 100);
        return sleepingPlayers >= requiredPlayers;
    }

    public static void ensureSleepingPercentageRule(GameRules rules) {
        if (!rules.func_82765_e(PLAYERS_SLEEPING_PERCENTAGE_RULE)) {
            rules.func_180262_a(PLAYERS_SLEEPING_PERCENTAGE_RULE, Integer.toString(100), GameRules.ValueType.NUMERICAL_VALUE);
        }
    }

    public static float adjustCloudHeight(float originalHeight, World world) {
        if (world == null || world.field_73011_w == null || world.field_73011_w.getDimension() != 0) {
            return originalHeight;
        }
        FFDConfig.CloudHeightMode mode = FFDConfig.cloudHeightMode;
        if (mode == FFDConfig.CloudHeightMode.ALL_WORLDS || mode != FFDConfig.CloudHeightMode.DISABLED && FFDHeightHooks.isExtended(world)) {
            return 192.0f;
        }
        return originalHeight;
    }

    public static BlockPos findLightningTarget(WorldServer world, BlockPos pos, int emptyPrecipitationHeight) {
        BlockPos surface = world.func_175725_q(pos);
        BlockPos rod = FFDGameplayHooks.findClosestLightningRod(world, surface);
        if (rod != null) {
            return rod.func_177984_a();
        }
        AxisAlignedBB search = new AxisAlignedBB(surface, new BlockPos(surface.func_177958_n(), FFDHeightHooks.maxYExclusive((World)world), surface.func_177952_p())).func_186662_g(3.0);
        List entities = world.func_175647_a(EntityLivingBase.class, search, entity -> entity != null && entity.func_70089_S() && world.func_175678_i(entity.func_180425_c()));
        if (!entities.isEmpty()) {
            return ((EntityLivingBase)entities.get(world.field_73012_v.nextInt(entities.size()))).func_180425_c();
        }
        int sentinel = FFDHeightHooks.isExtended((World)world) ? FFDHeightHooks.minY((World)world) - 1 : emptyPrecipitationHeight;
        return surface.func_177956_o() == sentinel ? surface.func_177981_b(2) : surface;
    }

    public static boolean isLightningRodStrikeTarget(WorldServer world, BlockPos strikePos) {
        return world != null && strikePos != null && FFDItems.isCopperEnabled() && world.func_180495_p(strikePos.func_177977_b()).func_177230_c() instanceof BlockLightningRod;
    }

    public static boolean handleCauldronPrecipitation(BlockCauldron cauldron, World world, BlockPos pos) {
        if (!FFDConfig.modernCauldronFeatures) {
            return false;
        }
        IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c() != Blocks.field_150383_bp) {
            return true;
        }
        int level = (Integer)state.func_177229_b((IProperty)BlockCauldron.field_176591_a);
        float temperature = world.func_180494_b(pos).func_180626_a(pos);
        temperature = world.func_72959_q().func_76939_a(temperature, pos.func_177956_o());
        if (temperature >= 0.15f) {
            if (level < 3 && world.field_73012_v.nextFloat() < FFDConfig.cauldronRainFillChance) {
                world.func_180501_a(pos, state.func_177226_a((IProperty)BlockCauldron.field_176591_a, (Comparable)Integer.valueOf(level + 1)), 2);
                world.func_175666_e(pos, (Block)cauldron);
            }
        } else if (level == 0 && FFDItems.isPowderSnowEnabled() && world.field_73012_v.nextFloat() < FFDConfig.cauldronSnowFillChance) {
            world.func_180501_a(pos, FFDBlocks.POWDER_SNOW_CAULDRON.func_176223_P().func_177226_a((IProperty)BlockCauldron.field_176591_a, (Comparable)Integer.valueOf(1)), 2);
            world.func_175666_e(pos, (Block)FFDBlocks.POWDER_SNOW_CAULDRON);
        }
        return true;
    }

    public static int adjustJukeboxComparatorOutput(int original, World world, BlockPos pos) {
        if (world == null || pos == null) {
            return original;
        }
        TileEntity tile = world.func_175625_s(pos);
        if (!(tile instanceof BlockJukebox.TileEntityJukebox)) {
            return original;
        }
        ItemStack record = ((BlockJukebox.TileEntityJukebox)tile).func_145856_a();
        if (record.func_190926_b()) {
            return original;
        }
        if (record.func_77973_b() == FFDItems.MUSIC_DISC_OTHERSIDE || record.func_77973_b() == FFDItems.MUSIC_DISC_RELIC) {
            return 14;
        }
        if (record.func_77973_b() == FFDItems.MUSIC_DISC_5) {
            return 15;
        }
        return record.func_77973_b() == FFDItems.MUSIC_DISC_PIGSTEP ? 13 : original;
    }

    public static boolean updateBeaconSounds(TileEntityBeacon beacon, boolean active, boolean wasActive) {
        if (beacon == null || beacon.func_145831_w() == null || beacon.func_145831_w().field_72995_K) {
            return active;
        }
        World world = beacon.func_145831_w();
        BlockPos pos = beacon.func_174877_v();
        if (active && world.func_82737_E() % 80L == 0L) {
            world.func_184133_a(null, pos, FFDSounds.BEACON_AMBIENT, SoundCategory.BLOCKS, 1.0f, 1.0f);
        }
        if (active != wasActive) {
            world.func_184133_a(null, pos, active ? FFDSounds.BEACON_ACTIVATE : FFDSounds.BEACON_DEACTIVATE, SoundCategory.BLOCKS, 1.0f, 1.0f);
        }
        return active;
    }

    public static void handleBeaconFieldUpdate(TileEntityBeacon beacon, int fieldId, boolean active) {
        if (fieldId != 1 || !active || beacon == null || beacon.func_145831_w() == null || beacon.func_145831_w().field_72995_K) {
            return;
        }
        beacon.func_145831_w().func_184133_a(null, beacon.func_174877_v(), FFDSounds.BEACON_POWER_SELECT, SoundCategory.BLOCKS, 1.0f, 1.0f);
    }

    public static void applyModernBlockProperties() {
        Blocks.field_150355_j.func_149713_g(1);
        Blocks.field_150358_i.func_149713_g(1);
        FFDGameplayHooks.modernSound(Blocks.field_150424_aL, FFDSounds.NETHERRACK);
        FFDGameplayHooks.modernSound(Blocks.field_150449_bY, FFDSounds.NETHER_ORE);
        FFDGameplayHooks.modernSound(Blocks.field_150425_aM, FFDSounds.SOUL_SAND);
        FFDGameplayHooks.modernSound(Blocks.field_150385_bj, FFDSounds.NETHER_BRICKS);
        FFDGameplayHooks.modernSound(Blocks.field_150386_bk, FFDSounds.NETHER_BRICKS);
        FFDGameplayHooks.modernSound(Blocks.field_150387_bl, FFDSounds.NETHER_BRICKS);
        FFDGameplayHooks.modernSound(Blocks.field_189879_dh, FFDSounds.NETHER_BRICKS);
        FFDGameplayHooks.modernSound(Blocks.field_150388_bm, FFDSounds.NETHER_WART);
        if (Blocks.field_150381_bn != null) {
            Blocks.field_150381_bn.func_149715_a(FFDConfig.enchantingTableEmitsLight ? 0.46666667f : 0.0f);
        }
        if (FFDItems.isCrimsonEnabled() && Blocks.field_189878_dg != null) {
            ObfuscationReflectionHelper.setPrivateValue(Block.class, (Object)Blocks.field_189878_dg, (Object)FFDSounds.WART_BLOCK, (String[])new String[]{"blockSoundType", "field_149762_H"});
        }
    }

    private static void modernSound(Block block, SoundType sound) {
        ObfuscationReflectionHelper.setPrivateValue(Block.class, (Object)block, (Object)sound, (String[])new String[]{"blockSoundType", "field_149762_H"});
    }

    public static boolean canTickGrass(boolean areaLoaded, World world, BlockPos pos) {
        if (!areaLoaded) {
            return false;
        }
        if (FFDGameplayHooks.grassNeedsDecay(world, pos)) {
            world.func_175656_a(pos, Blocks.field_150346_d.func_176223_P());
            return false;
        }
        return true;
    }

    public static boolean grassNeedsDecay(World world, BlockPos pos) {
        if (world.func_180495_p(pos).func_177230_c() != Blocks.field_150349_c) {
            return false;
        }
        BlockPos abovePos = pos.func_177984_a();
        IBlockState above = world.func_180495_p(abovePos);
        return WaterloggedBlockApi.isWaterlogged(above) || WaterloggedBlockApi.isFluidSource((IBlockAccess)world, abovePos) || above.func_177230_c() instanceof BlockLiquid && (Integer)above.func_177229_b((IProperty)BlockLiquid.field_176367_b) >= 8;
    }

    public static boolean setGrassTickState(World world, BlockPos pos, IBlockState state) {
        if (state.func_177230_c() == Blocks.field_150349_c && !FFDGameplayHooks.canGrassSpreadAt(world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p())) {
            return false;
        }
        return world.func_175656_a(pos, state);
    }

    public static boolean canGrassSpreadAt(World world, int x, int y, int z) {
        IBlockState above = world.func_180495_p(new BlockPos(x, y + 1, z));
        return !above.func_185904_a().func_76224_d() && !WaterloggedBlockApi.isWaterlogged(above) && WaterloggedBlockApi.getFluidForBlock(above.func_177230_c()) == null;
    }

    public static boolean blocksFlowingWater(Block liquid, IBlockState targetState, World world, BlockPos pos) {
        if (targetState.func_177230_c() instanceof BlockSign || WaterloggedBlockApi.isWaterlogged((IBlockAccess)world, pos) || FFDConfig.isAdditionalWaterloggingBlock((IBlockAccess)world, targetState.func_177230_c())) {
            return true;
        }
        return liquid == Blocks.field_150358_i && targetState != null && !WaterloggedBlockApi.isWaterlogged(targetState) && WaterloggedBlockApi.canBeWaterlogged(targetState);
    }

    public static IBlockState waterlogPlacedBlockState(IBlockState placedState, World world, BlockPos pos) {
        Fluid fluid;
        Fluid fluid2 = fluid = world == null || pos == null ? null : WaterloggedBlockApi.getSourceFluid((IBlockAccess)world, pos);
        if (placedState == null || fluid == null || !FFDConfig.isFluidAllowed((IBlockAccess)world, fluid)) {
            return placedState;
        }
        IBlockState wetState = WaterloggedBlockApi.withWaterlogged(placedState, true);
        if (wetState != null && !world.field_72995_K) {
            world.func_175684_a(pos, wetState.func_177230_c(), WaterloggedBlockApi.fluidTickRate(world, fluid));
        }
        return wetState == null ? placedState : wetState;
    }

    public static boolean removeWaterloggedBlockByPlayer(World world, BlockPos pos, IBlockState removedState) {
        return WaterloggedBlockApi.restoreFluid(world, pos, removedState, world.field_72995_K ? 11 : 3);
    }

    public static boolean setBlockStateAfterRemoval(World world, BlockPos pos, IBlockState replacement, int flags, IBlockState removedState) {
        if (WaterloggedBlockApi.isWaterlogged((IBlockAccess)world, pos)) {
            return WaterloggedBlockApi.restoreFluid(world, pos, removedState, flags);
        }
        if (replacement.func_177230_c() == Blocks.field_150350_a && FFDFluidloggedApiAccess.getFluid((IBlockAccess)world, pos) != null) {
            return world.func_175698_g(pos);
        }
        boolean changed = world.func_180501_a(pos, replacement, flags);
        if (changed) {
            WaterloggedBlockApi.recordContainedFluid(world, pos, null);
        }
        return changed;
    }

    public static boolean setBlockStateAfterShearing(World world, BlockPos pos, IBlockState replacement, int flags) {
        return FFDGameplayHooks.setBlockStateAfterRemoval(world, pos, replacement, flags, world.func_180495_p(pos));
    }

    public static boolean setBlockToAirRestoringFluid(World world, BlockPos pos) {
        IBlockState state = world.func_180495_p(pos);
        return WaterloggedBlockApi.isWaterlogged((IBlockAccess)world, pos) ? WaterloggedBlockApi.restoreFluid(world, pos, state, 3) : world.func_175698_g(pos);
    }

    public static void handleUniversalWaterloggedNeighborChanged(World world, BlockPos pos) {
        IBlockState state = world.func_180495_p(pos);
        if (WaterloggedBlockApi.hasUniversalWaterloggedProperty(state) || FFDStoredFluidStates.has((IBlockAccess)world, pos)) {
            WaterloggedBlockApi.onNeighborChanged(world, pos, state.func_177230_c());
        }
    }

    public static void updateBlockTickWithWaterlogging(Block block, World world, BlockPos pos, IBlockState state, Random random) {
        if (!world.field_72995_K && WaterloggedBlockApi.getFluidForBlock(block) != null) {
            if (ModernGenerationLifecycle.deferFluidTick(world, pos, block)) {
                return;
            }
            boolean mixed = WaterloggedPlantFluid.tryMixFluidNeighbors(world, pos, state);
            if (mixed && WaterloggedBlockApi.getFluidForBlock(world.func_180495_p(pos).func_177230_c()) == null) {
                return;
            }
        }
        block.func_180650_b(world, pos, state, random);
        IBlockState current = world.func_180495_p(pos);
        if (pos.func_177956_o() == 0 && FFDHeightHooks.isExtended(world) && FFDHeightHooks.minY(world) == 0) {
            FFDWorldgenFluidUpdates.queue(world, pos);
        }
        if (WaterloggedBlockApi.isWaterlogged((IBlockAccess)world, pos)) {
            WaterloggedBlockApi.updateTick(world, pos, current);
        } else if (!WaterloggedBlockApi.isWaterlogged(current)) {
            WaterloggedPlantFluid.tryFormWaterSource(world, pos, current);
        }
    }

    public static Comparable<?> getLiquidLevelValue(IBlockState state, IProperty<?> property) {
        if (state == null || property == null) {
            return 0;
        }
        if (property == BlockLiquid.field_176367_b && !state.func_177227_a().contains(BlockLiquid.field_176367_b)) {
            return 0;
        }
        return state.func_177229_b(property);
    }

    public static IBlockState fluidloggedApiFluidState(IBlockState state) {
        if (state != null && state.func_185904_a() == Material.field_151586_h && state.func_177230_c() instanceof IWaterloggableBlock && ((IWaterloggableBlock)state.func_177230_c()).isWaterloggedState(state)) {
            return Blocks.field_150355_j.func_176223_P();
        }
        return state;
    }

    public static Block snowCoverBlock(Block block) {
        return block instanceof BlockPowderSnow ? Blocks.field_150433_aE : block;
    }

    public static IBlockState farmlandFluidState(IBlockAccess world, BlockPos pos, IBlockState state) {
        if (world instanceof World && !((World)world).func_175667_e(pos)) {
            return state;
        }
        IBlockState stored = FFDStoredFluidStates.get(world, pos);
        if (stored != null) {
            return stored;
        }
        return WaterloggedBlockApi.isWaterlogged(state) ? WaterloggedBlockApi.getFluidState(world, pos) : state;
    }

    public static Integer plantWaterLevel(IBlockState state, IBlockAccess world, BlockPos pos, boolean aboveSupport) {
        if (state.func_177227_a().contains(BlockLiquid.field_176367_b)) {
            return (Integer)state.func_177229_b((IProperty)BlockLiquid.field_176367_b);
        }
        return WaterloggedBlockApi.isWaterSource(world, aboveSupport ? pos.func_177977_b() : pos) ? 0 : 1;
    }

    public static boolean farmlandShouldTurnToDirt(Material aboveMaterial, World world, BlockPos farmlandPos) {
        if (!aboveMaterial.func_76220_a()) {
            return false;
        }
        return !FFDGameplayHooks.farmlandHasMaintainingBlock(world, farmlandPos);
    }

    public static boolean farmlandHasMaintainingBlock(World world, BlockPos farmlandPos) {
        Block above = world.func_180495_p(farmlandPos.func_177984_a()).func_177230_c();
        return above == Blocks.field_180384_M || above instanceof BlockFenceGate;
    }

    public static boolean isWaterloggedStateForLiquid(IBlockState state) {
        return WaterloggedBlockApi.isWaterlogged(state);
    }

    public static int waterloggedLiquidDepth(Block liquid) {
        return liquid.func_176223_P().func_185904_a() == Material.field_151586_h ? 0 : -1;
    }

    public static int waterloggedLiquidDepth(int depth, Block liquid, IBlockAccess world, BlockPos pos) {
        if (liquid == null || world == null || pos == null || !WaterloggedBlockApi.isWaterlogged(world, pos)) {
            return depth;
        }
        Fluid liquidFluid = WaterloggedBlockApi.getFluidForBlock(liquid);
        return liquidFluid != null && WaterloggedBlockApi.getContainedFluid(world, pos) == liquidFluid ? FFDStoredFluidStates.level(world, pos) : -1;
    }

    public static boolean isContainedFluidSource(Block liquid, IBlockAccess world, BlockPos pos) {
        if (liquid == null || world == null || pos == null || !WaterloggedBlockApi.isWaterlogged(world, pos)) {
            return false;
        }
        Fluid liquidFluid = WaterloggedBlockApi.getFluidForBlock(liquid);
        return liquidFluid != null && WaterloggedBlockApi.getSourceFluid(world, pos) == liquidFluid;
    }

    public static boolean hasContainedFluidAlongDensity(Block liquid, IBlockAccess world, BlockPos pos, int densityDirection) {
        return pos != null && WaterloggedBlockApi.isWaterlogged(world, pos.func_177979_c(densityDirection)) && WaterloggedBlockApi.getContainedFluid(world, pos.func_177979_c(densityDirection)) == WaterloggedBlockApi.getFluidForBlock(liquid);
    }

    public static int containedFluidQuanta(int original, Block liquid, IBlockAccess world, BlockPos pos, int quanta) {
        if (!WaterloggedBlockApi.isWaterlogged(world, pos)) {
            return original;
        }
        return WaterloggedBlockApi.getContainedFluid(world, pos) == WaterloggedBlockApi.getFluidForBlock(liquid) ? Math.max(0, quanta - FFDStoredFluidStates.level(world, pos)) : original;
    }

    public static boolean protectContainedHost(IBlockAccess world, BlockPos pos) {
        return WaterloggedBlockApi.isWaterlogged(world, pos) || FFDConfig.isAdditionalWaterloggingBlock(world, world.func_180495_p(pos).func_177230_c());
    }

    public static boolean isWaterloggedFlowOccluded(Block liquid, World world, BlockPos source, BlockPos neighbor) {
        Fluid liquidFluid;
        Fluid fluid = liquidFluid = liquid == null ? null : WaterloggedBlockApi.getFluidForBlock(liquid);
        if (liquidFluid == null || !WaterloggedBlockApi.isWaterlogged((IBlockAccess)world, neighbor) || WaterloggedBlockApi.getContainedFluid((IBlockAccess)world, neighbor) != liquidFluid) {
            return false;
        }
        EnumFacing side = EnumFacing.func_176737_a((float)(neighbor.func_177958_n() - source.func_177958_n()), (float)(neighbor.func_177956_o() - source.func_177956_o()), (float)(neighbor.func_177952_p() - source.func_177952_p()));
        return !WaterloggedPlantFluid.canPassThrough(world, source, neighbor, side);
    }

    public static int waterloggedDepthAbove(int depth, Block liquid, World world, BlockPos pos) {
        return (depth = FFDGameplayHooks.waterloggedLiquidDepth(depth, liquid, (IBlockAccess)world, pos.func_177984_a())) >= 0 && FFDGameplayHooks.isWaterloggedFlowOccluded(liquid, world, pos, pos.func_177984_a()) ? -1 : depth;
    }

    public static int getFluidloggedLightValue(Block block, IBlockState state, IBlockAccess world, BlockPos pos) {
        return FFDGameplayHooks.getFluidloggedLightValue(block.getLightValue(state, world, pos), world, pos);
    }

    public static int getFluidloggedLightValue(int light, IBlockAccess world, BlockPos pos) {
        int prepared = ModernLightAccess.containedLight(light, world, pos);
        if (prepared >= 0) {
            return prepared;
        }
        if (!WaterloggedBlockApi.isWaterlogged(world, pos) || !(world instanceof World)) {
            return light;
        }
        Fluid fluid = WaterloggedBlockApi.getContainedFluid(world, pos);
        return fluid == null ? light : Math.max(light, fluid.getLuminosity((World)world, pos));
    }

    public static Boolean isEntityInsideWaterloggedMaterial(Boolean original, IBlockState state, World world, BlockPos pos, Material material) {
        return original != null ? original : (FFDGameplayHooks.isContainedMaterial(state, world, pos, material) ? Boolean.TRUE : null);
    }

    public static Boolean isAABBInsideFluidloggedMaterial(Boolean original, IBlockState state, World world, BlockPos pos, Material material) {
        return original != null ? original : (FFDGameplayHooks.isContainedMaterial(state, world, pos, material) ? Boolean.TRUE : null);
    }

    private static boolean isContainedMaterial(IBlockState state, World world, BlockPos pos, Material material) {
        if (!WaterloggedBlockApi.isWaterlogged((IBlockAccess)world, pos)) {
            return false;
        }
        Fluid fluid = WaterloggedBlockApi.getContainedFluid((IBlockAccess)world, pos);
        return WaterloggedBlockApi.sourceState(fluid).func_185904_a() == material;
    }

    public static boolean hasWaterBreathingOrConduit(EntityLivingBase entity, Potion potion) {
        return entity != null && (entity.func_70644_a(potion) || potion == MobEffects.field_76427_o && (FFDPotions.hasConduitPower(entity) || FFDConfig.isConfiguredEntity(FFDConfig.waterDrowningImmuneMobs, (Entity)entity)));
    }

    public static boolean isSubmergedForBreathing(EntityLivingBase entity, Material material) {
        return entity.func_70055_a(material) && (material != Material.field_151586_h || !FFDGameplayHooks.isInBubbleColumn(entity));
    }

    private static boolean isInBubbleColumn(EntityLivingBase entity) {
        return entity.field_70170_p.func_180495_p(new BlockPos(entity.field_70165_t, entity.field_70163_u + (double)entity.func_70047_e(), entity.field_70161_v)).func_177230_c() == FFDBlocks.BUBBLE_COLUMN;
    }

    public static int recoverAirSupply(int original, EntityLivingBase entity) {
        return entity instanceof EntityPlayer && (FFDGameplayHooks.isSwimmingSystemEnabled() || FFDGameplayHooks.isInBubbleColumn(entity)) ? Math.min(original, entity.func_70086_ai() + 4) : original;
    }

    public static boolean updateBreathingInWater(boolean submerged, EntityLivingBase entity) {
        if (submerged && FFDGameplayHooks.isInBubbleColumn(entity)) {
            return false;
        }
        if (submerged && entity instanceof EntityPlayer && entity.func_70089_S() && entity.func_70086_ai() < 300 && (((EntityPlayer)entity).field_71075_bZ.field_75102_a || FFDGameplayHooks.hasWaterBreathingOrConduit(entity, MobEffects.field_76427_o))) {
            entity.func_70050_g(Math.min(300, entity.func_70086_ai() + 4));
        }
        return submerged;
    }

    public static boolean isFenceConnectionException(boolean original, Block block) {
        return original || block instanceof BlockNoFacePumpkin;
    }

    public static Material blockReplacementMaterial(IBlockState state) {
        IBlockState dry = WaterloggedBlockApi.isWaterlogged(state) ? WaterloggedBlockApi.withWaterlogged(state, false) : null;
        return dry == null ? state.func_185904_a() : dry.func_185904_a();
    }

    public static boolean canReplaceFluidloggedBlock(boolean allowed, World world, BlockPos pos) {
        if (!allowed) {
            return false;
        }
        IBlockState state = world.func_180495_p(pos);
        return !WaterloggedBlockApi.isWaterlogged((IBlockAccess)world, pos) || state.func_177230_c().func_176200_f((IBlockAccess)world, pos);
    }

    public static float dolphinsGraceWaterDrag(EntityLivingBase entity, float drag) {
        return FFDPotions.hasDolphinsGrace(entity) ? 0.96f : drag;
    }

    public static boolean shouldSinkInWater(EntityLivingBase entity) {
        return entity != null && entity.field_70170_p != null && !entity.field_70170_p.field_72995_K && entity.func_70090_H() && FFDConfig.isConfiguredEntity(FFDConfig.waterSinkingMobs, (Entity)entity);
    }

    public static float waterSinkingVertical(EntityLivingBase entity, float vertical) {
        if (!FFDGameplayHooks.shouldSinkInWater(entity)) {
            return vertical;
        }
        return 0.0f;
    }

    public static int waterSinkingPathY(PathPoint point, WalkNodeProcessor processor, IBlockAccess access, EntityLiving entity) {
        if (point == null) {
            return 0;
        }
        if (point.field_186287_m != PathNodeType.WATER || processor.func_186322_e() || !FFDGameplayHooks.shouldSinkInWater((EntityLivingBase)entity)) {
            return point.field_75837_b;
        }
        int lowestY = point.field_75837_b;
        int minimumY = FFDHeightHooks.minY((Entity)entity);
        int width = MathHelper.func_76141_d((float)(entity.field_70130_N + 1.0f));
        int height = MathHelper.func_76141_d((float)(entity.field_70131_O + 1.0f));
        while (lowestY - 1 > minimumY && processor.func_186319_a(access, point.field_75839_a, lowestY - 1, point.field_75838_c, entity, width, height, width, processor.func_186324_d(), processor.func_186323_c()) == PathNodeType.WATER) {
            --lowestY;
        }
        return lowestY;
    }

    public static void advanceWaterSinkingPath(EntityLiving entity) {
        if (!FFDGameplayHooks.shouldSinkInWater((EntityLivingBase)entity) || !entity.field_70122_E || entity.func_70661_as().func_189566_q().func_186322_e()) {
            return;
        }
        Path path = entity.func_70661_as().func_75505_d();
        if (path == null || path.func_75873_e() + 1 >= path.func_75874_d()) {
            return;
        }
        PathPoint current = path.func_75877_a(path.func_75873_e());
        PathPoint next = path.func_75877_a(path.func_75873_e() + 1);
        if (current.field_186287_m != PathNodeType.WATER || next.field_186287_m != PathNodeType.WATER) {
            return;
        }
        Vec3d towardCurrent = new Vec3d((double)current.field_75839_a + 0.5 - entity.field_70165_t, (double)current.field_75837_b - entity.field_70163_u, (double)current.field_75838_c + 0.5 - entity.field_70161_v);
        double currentDistance = towardCurrent.func_189985_c();
        if (currentDistance >= 4.0) {
            return;
        }
        Vec3d towardNext = new Vec3d((double)next.field_75839_a + 0.5 - entity.field_70165_t, (double)next.field_75837_b - entity.field_70163_u, (double)next.field_75838_c + 0.5 - entity.field_70161_v);
        if ((currentDistance < 0.5 || towardNext.func_189985_c() < currentDistance) && towardNext.func_72432_b().func_72430_b(towardCurrent.func_72432_b()) < 0.0) {
            path.func_75875_a();
        }
    }

    public static Block pumpkinStemFruit(Block original) {
        return original == Blocks.field_150423_aK && FFDItems.isPumpkinEnabled() && FFDItems.isItemRegistered(FFDItems.PUMPKIN) ? FFDBlocks.PUMPKIN : original;
    }

    public static boolean generateUncarvedPumpkin(World world, BlockPos pos, IBlockState state, int flags) {
        Block fruit = FFDGameplayHooks.pumpkinStemFruit(state.func_177230_c());
        return world.func_180501_a(pos, fruit == state.func_177230_c() ? state : fruit.func_176223_P(), flags);
    }

    public static double waterJumpImpulse(double original, EntityLivingBase entity) {
        return FFDGameplayHooks.shouldSinkInWater(entity) ? 0.0 : original;
    }

    public static double waterSinkingGravity(double original, EntityLivingBase entity) {
        return FFDGameplayHooks.shouldSinkInWater(entity) ? 0.005 : original;
    }

    public static void applyLavaCurrent(Entity entity) {
        int maxZ;
        if (!entity.func_96092_aw()) {
            return;
        }
        World world = entity.field_70170_p;
        AxisAlignedBB box = entity.func_174813_aQ().func_186664_h(0.001);
        Entity vehicle = entity.func_184187_bx();
        if (vehicle instanceof EntityBoat && !vehicle.func_70090_H()) {
            double minimumY = Math.max(box.field_72338_b, vehicle.func_174813_aQ().field_72337_e);
            if (minimumY >= box.field_72337_e) {
                return;
            }
            box = new AxisAlignedBB(box.field_72340_a, minimumY, box.field_72339_c, box.field_72336_d, box.field_72337_e, box.field_72334_f);
        }
        int minX = MathHelper.func_76128_c((double)box.field_72340_a);
        int maxX = MathHelper.func_76143_f((double)box.field_72336_d) - 1;
        int minY = MathHelper.func_76128_c((double)box.field_72338_b);
        int maxY = MathHelper.func_76143_f((double)box.field_72337_e) - 1;
        int minZ = MathHelper.func_76128_c((double)box.field_72339_c);
        if (!world.func_175706_a(new BlockPos(minX - 1, minY - 1, minZ - 1), new BlockPos(maxX + 1, maxY + 1, (maxZ = MathHelper.func_76143_f((double)box.field_72334_f) - 1) + 1), true)) {
            return;
        }
        Vec3d current = Vec3d.field_186680_a;
        double depth = 0.0;
        int count = 0;
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        for (int blockX = minX; blockX <= maxX; ++blockX) {
            for (int blockY = minY; blockY <= maxY; ++blockY) {
                for (int blockZ = minZ; blockZ <= maxZ; ++blockZ) {
                    pos.func_181079_c(blockX, blockY, blockZ);
                    IBlockState state = FFDGameplayHooks.lavaCurrentState(world, (BlockPos)pos);
                    if (!(state.func_177230_c() instanceof BlockLiquid) || state.func_185904_a() != Material.field_151587_i) continue;
                    double surface = (double)blockY + (FFDGameplayHooks.lavaCurrentState(world, pos.func_177984_a()).func_185904_a() == Material.field_151587_i ? 1.0 : (double)(1.0f - BlockLiquid.func_149801_b((int)((Integer)state.func_177229_b((IProperty)BlockLiquid.field_176367_b)))));
                    if (surface < box.field_72338_b) continue;
                    depth = Math.max(depth, surface - entity.func_174813_aQ().field_72338_b);
                    Vec3d flow = FFDGameplayHooks.lavaCurrentFlow(world, (BlockPos)pos, state, entity);
                    current = current.func_178787_e(depth < 0.4 ? flow.func_186678_a(depth) : flow);
                    ++count;
                }
            }
        }
        if (count == 0 || current.func_189985_c() < (double)1.0E-5f) {
            return;
        }
        Vec3d impulse = (entity instanceof EntityPlayer ? current.func_186678_a(1.0 / (double)count) : current.func_72432_b()).func_186678_a(world.field_73011_w.func_177500_n() ? 0.007 : 0.0023333333333333335);
        if (Math.abs(entity.field_70159_w) < 0.003 && Math.abs(entity.field_70179_y) < 0.003 && impulse.func_72433_c() < 0.0045) {
            impulse = impulse.func_72432_b().func_186678_a(0.0045);
        }
        entity.field_70159_w += impulse.field_72450_a;
        entity.field_70181_x += impulse.field_72448_b;
        entity.field_70179_y += impulse.field_72449_c;
    }

    private static IBlockState lavaCurrentState(World world, BlockPos pos) {
        IBlockState state = world.func_180495_p(pos);
        if (state.func_185904_a() == Material.field_151587_i || state.func_185904_a() == Material.field_151586_h || state.func_185904_a() == Material.field_151579_a) {
            return state;
        }
        IBlockState contained = WaterloggedBlockApi.getFluidState((IBlockAccess)world, pos);
        if (contained.func_185904_a() == Material.field_151587_i) {
            return contained;
        }
        IBlockState external = FFDFluidloggedApiAccess.getState((IBlockAccess)world, pos);
        return external != null && external.func_185904_a() == Material.field_151587_i ? external : state;
    }

    private static Vec3d lavaCurrentFlow(World world, BlockPos pos, IBlockState state, Entity entity) {
        if (world.func_180495_p(pos).func_177230_c() instanceof BlockLiquid || state.equals(FFDFluidloggedApiAccess.getState((IBlockAccess)world, pos))) {
            return state.func_177230_c().func_176197_a(world, pos, entity, Vec3d.field_186680_a);
        }
        int level = (Integer)state.func_177229_b((IProperty)BlockLiquid.field_176367_b);
        int depth = level >= 8 ? 0 : level;
        double flowX = 0.0;
        double flowZ = 0.0;
        for (EnumFacing facing : EnumFacing.Plane.HORIZONTAL) {
            IBlockState below;
            BlockPos neighbor = pos.func_177972_a(facing);
            IBlockState target = FFDGameplayHooks.lavaCurrentState(world, neighbor);
            if (target.func_185904_a() == Material.field_151587_i && target.func_177230_c() instanceof BlockLiquid) {
                int targetLevel = (Integer)target.func_177229_b((IProperty)BlockLiquid.field_176367_b);
                int difference = (targetLevel >= 8 ? 0 : targetLevel) - depth;
                flowX += (double)(facing.func_82601_c() * difference);
                flowZ += (double)(facing.func_82599_e() * difference);
                continue;
            }
            if (target.func_185904_a().func_76230_c() || (below = FFDGameplayHooks.lavaCurrentState(world, neighbor.func_177977_b())).func_185904_a() != Material.field_151587_i || !(below.func_177230_c() instanceof BlockLiquid)) continue;
            int belowLevel = (Integer)below.func_177229_b((IProperty)BlockLiquid.field_176367_b);
            int difference = (belowLevel >= 8 ? 0 : belowLevel) - depth + 8;
            flowX += (double)(facing.func_82601_c() * difference);
            flowZ += (double)(facing.func_82599_e() * difference);
        }
        Vec3d flow = new Vec3d(flowX, 0.0, flowZ);
        if (level >= 8) {
            for (EnumFacing facing : EnumFacing.Plane.HORIZONTAL) {
                BlockPos neighbor = pos.func_177972_a(facing);
                if (!world.func_180495_p(neighbor).isSideSolid((IBlockAccess)world, neighbor, facing) && !world.func_180495_p(neighbor.func_177984_a()).isSideSolid((IBlockAccess)world, neighbor.func_177984_a(), facing)) continue;
                flow = flow.func_72432_b().func_72441_c(0.0, -6.0, 0.0);
                break;
            }
        }
        return flow.func_72432_b();
    }

    public static boolean itemWaterBuoyancy(boolean noGravity, EntityItem item) {
        if (FFDGameplayHooks.isNetheriteItemEntity(item) && FFDGameplayHooks.isItemSubmerged(item, Material.field_151587_i)) {
            FFDGameplayHooks.applyItemFluidMovement(item, 0.95f);
            return true;
        }
        if (Loader.isModLoaded((String)"aquaacrobatics")) {
            return noGravity;
        }
        if (!FFDGameplayHooks.isItemSubmerged(item, Material.field_151586_h)) {
            return noGravity;
        }
        if (FFDConfig.isConfiguredItem(FFDConfig.waterSinkingItems, item.func_92059_d())) {
            return noGravity;
        }
        FFDGameplayHooks.applyItemFluidMovement(item, 0.99f);
        return true;
    }

    private static boolean isItemSubmerged(EntityItem item, Material material) {
        double y = item.func_174813_aQ().field_72338_b + (double)0.1f;
        BlockPos pos = new BlockPos(item.field_70165_t, y, item.field_70161_v);
        IBlockState state = item.field_70170_p.func_180495_p(pos);
        if (state.func_177230_c() instanceof BlockLiquid && state.func_185904_a() == Material.field_151587_i && material == Material.field_151587_i) {
            float height = item.field_70170_p.func_180495_p(pos.func_177984_a()).func_185904_a() == Material.field_151587_i ? 1.0f : 1.0f - BlockLiquid.func_149801_b((int)((Integer)state.func_177229_b((IProperty)BlockLiquid.field_176367_b)));
            return y < (double)((float)pos.func_177956_o() + height);
        }
        if (state.func_177230_c() instanceof BlockLiquid && state.func_185904_a() == material && y >= (double)((float)pos.func_177956_o() + BlockLiquid.func_190973_f((IBlockState)state, (IBlockAccess)item.field_70170_p, (BlockPos)pos))) {
            return false;
        }
        AxisAlignedBB slice = new AxisAlignedBB(item.field_70165_t - 0.001, y, item.field_70161_v - 0.001, item.field_70165_t + 0.001, y + 0.001, item.field_70161_v + 0.001);
        return item.field_70170_p.func_72875_a(slice, material);
    }

    private static void applyItemFluidMovement(EntityItem item, double drag) {
        if (item.field_70181_x < (double)0.06f) {
            item.field_70181_x += (double)5.0E-4f;
        }
        item.field_70159_w *= drag;
        item.field_70179_y *= drag;
    }

    public static void updateNetheriteItemFireImmunity(EntityItem item) {
        if (FFDGameplayHooks.isNetheriteItemEntity(item)) {
            if (!item.func_70045_F()) {
                ObfuscationReflectionHelper.setPrivateValue(Entity.class, (Object)item, (Object)true, (String[])new String[]{"field_70178_ae", "isImmuneToFire"});
            }
            item.func_70066_B();
        }
    }

    public static boolean cancelNetheriteItemFireDamage(EntityItem entityItem, DamageSource source) {
        return source.func_76347_k() && FFDGameplayHooks.isNetheriteItemEntity(entityItem);
    }

    public static boolean isNetheriteItemEntity(EntityItem entityItem) {
        if (entityItem == null) {
            return false;
        }
        ItemStack stack = entityItem.func_92059_d();
        return stack != null && !stack.func_190926_b() && stack.func_77973_b() instanceof INetheriteItem;
    }

    public static boolean isClimbableStep(Block block, Block ladder, Entity entity) {
        BlockPos pos = new BlockPos(entity.field_70165_t, entity.func_174813_aQ().field_72338_b - 0.2, entity.field_70161_v);
        return block == ladder || entity instanceof EntityLivingBase && block.isLadder(entity.field_70170_p.func_180495_p(pos), (IBlockAccess)entity.field_70170_p, pos, (EntityLivingBase)entity);
    }

    public static SoundEvent climbingStepSound(SoundEvent original, Block block) {
        return block == Blocks.field_150395_bd ? FFDSounds.VINE_STEP : original;
    }

    public static Vec3d modifyWaterloggedAcceleration(Block block, World world, BlockPos pos, Entity entity, Vec3d motion, Material material) {
        if (!WaterloggedBlockApi.isWaterlogged((IBlockAccess)world, pos)) {
            return block.func_176197_a(world, pos, entity, motion);
        }
        Fluid fluid = WaterloggedBlockApi.getContainedFluid((IBlockAccess)world, pos);
        if (WaterloggedBlockApi.sourceState(fluid).func_185904_a() != material) {
            return block.func_176197_a(world, pos, entity, motion);
        }
        return material == Material.field_151586_h ? WaterloggedBlockApi.modifyAcceleration(world, pos, entity, motion) : motion;
    }

    public static IProperty<?>[] appendUniversalWaterloggedProperty(Block block, IProperty<?>[] properties) {
        return WaterloggedBlockApi.appendUniversalWaterloggedProperty(block, properties);
    }

    public static boolean hasOnlyUniversalWaterloggedProperty(IBlockState state) {
        return state.func_177227_a().size() == 1 && WaterloggedBlockApi.hasUniversalWaterloggedProperty(state);
    }

    public static int encodeUniversalWaterloggedStateId(int stateId, IBlockState state) {
        return WaterloggedBlockApi.encodeUniversalStateId(stateId, state);
    }

    public static IBlockState decodeUniversalWaterloggedStateId(IBlockState state, int stateId) {
        return WaterloggedBlockApi.decodeUniversalStateId(state, stateId);
    }

    public static Map<IProperty<?>, Comparable<?>> withoutUniversalWaterloggedProperty(Map<IProperty<?>, Comparable<?>> properties) {
        return WaterloggedBlockApi.withoutUniversalWaterloggedProperty(properties);
    }

    public static boolean isSwimmingSystemEnabled() {
        return !FFDConfig.isAquaAcrobaticsCompatibilityEnabled();
    }

    public static boolean isSwimming(EntityPlayer player) {
        if (!FFDGameplayHooks.isSwimmingSystemEnabled() || player == null || player.field_71075_bZ.field_75100_b || player.func_175149_v()) {
            return false;
        }
        DataParameter<Byte> flags = FFDGameplayHooks.entityFlags();
        return flags != null && ((Byte)player.func_184212_Q().func_187225_a(flags) & 0x10) != 0;
    }

    public static void updateSwimmingState(EntityPlayer player) {
        if (!FFDGameplayHooks.isSwimmingSystemEnabled() || player == null) {
            return;
        }
        boolean swimming = FFDGameplayHooks.isSwimming(player);
        boolean next = player.field_71075_bZ.field_75100_b || player.func_175149_v() || player.func_184218_aH() || player.func_70608_bn() ? false : (player.func_70090_H() ? (swimming ? player.func_70051_ag() : player.func_70051_ag() && player.func_70055_a(Material.field_151586_h)) : false);
        FFDGameplayHooks.setSwimming(player, next);
    }

    public static boolean useSwimmingSize(EntityPlayer player) {
        if (player == null || !FFDGameplayHooks.isSwimmingSystemEnabled() || player.func_70608_bn() || player.func_175149_v() || player.func_184218_aH()) {
            return false;
        }
        if (!FFDGameplayHooks.canPlayerFitAtHeight(player, 0.6)) {
            return FFDGameplayHooks.hasSwimmingPose(player);
        }
        return FFDGameplayHooks.isSwimming(player) || !player.func_184613_cA() && !FFDGameplayHooks.canPlayerFitAtHeight(player, 1.8) && !FFDGameplayHooks.canPlayerFitAtHeight(player, 1.5);
    }

    public static boolean hasSwimmingPose(EntityPlayer player) {
        return FFDGameplayHooks.isSwimmingSystemEnabled() && player.field_70131_O == 0.6f && !FFDGameplayHooks.shouldUseElytraPose((EntityLivingBase)player) && !player.func_70608_bn() && !FFDWingsCompat.hasFlightPose(player);
    }

    public static boolean shouldUseElytraPose(EntityLivingBase entity) {
        return entity.func_184613_cA() && (!(entity instanceof EntityPlayer) || !FFDGameplayHooks.isSwimming((EntityPlayer)entity));
    }

    public static float crouchingHeight(float original) {
        return FFDGameplayHooks.isSwimmingSystemEnabled() ? 1.5f : original;
    }

    public static float playerEyeHeight(float original, EntityPlayer player) {
        if (player == null || !FFDGameplayHooks.isSwimmingSystemEnabled() || player.func_70608_bn() || player.func_184218_aH()) {
            return original;
        }
        if (player.func_184613_cA() || FFDGameplayHooks.hasSwimmingPose(player)) {
            return 0.4f;
        }
        return player.field_70131_O == 1.5f ? 1.27f : original;
    }

    public static boolean shouldUseCrouchingPose(boolean sneaking, EntityPlayer player) {
        if (player == null || !FFDGameplayHooks.isSwimmingSystemEnabled()) {
            return sneaking;
        }
        return sneaking && !player.field_71075_bZ.field_75100_b || !player.func_184613_cA() && !player.func_70608_bn() && !player.func_175149_v() && !player.func_184218_aH() && !FFDGameplayHooks.canPlayerFitAtHeight(player, 1.8) && FFDGameplayHooks.canPlayerFitAtHeight(player, 1.5);
    }

    public static boolean shouldUseCrouchingModelPose(boolean sneaking, Entity entity) {
        return entity instanceof EntityPlayer && FFDGameplayHooks.isSwimmingSystemEnabled() ? entity.field_70131_O == 1.5f : sneaking;
    }

    private static boolean canPlayerFitAtHeight(EntityPlayer player, double height) {
        AxisAlignedBB bounds = player.func_174813_aQ();
        AxisAlignedBB candidate = new AxisAlignedBB(bounds.field_72340_a, bounds.field_72338_b, bounds.field_72339_c, bounds.field_72336_d, bounds.field_72338_b + height, bounds.field_72334_f).func_186664_h(1.0E-7);
        return player.field_70170_p.func_184144_a((Entity)player, candidate).isEmpty();
    }

    public static boolean handleSwimmingTravel(EntityPlayer player, float strafe, float vertical, float forward) {
        if (!FFDGameplayHooks.isSwimmingSystemEnabled() || player == null) {
            return false;
        }
        FFDGameplayHooks.updateSwimmingState(player);
        if (!FFDGameplayHooks.isSwimming(player) || player.func_184218_aH() || player.field_71075_bZ.field_75100_b || !player.func_70090_H() || !player.func_70613_aW() && !player.func_184186_bw()) {
            return false;
        }
        double startX = player.field_70165_t;
        double startY = player.field_70163_u;
        double startZ = player.field_70161_v;
        Vec3d look = player.func_70040_Z();
        double lookY = look.field_72448_b;
        double verticalResponse = lookY < -0.2 ? 0.085 : 0.06;
        BlockPos upperPos = new BlockPos(player.field_70165_t, player.field_70163_u + 0.9, player.field_70161_v);
        if (lookY <= 0.0 || player.field_70181_x > 0.0 || WaterloggedBlockApi.containsWater((IBlockAccess)player.field_70170_p, upperPos)) {
            player.field_70181_x += (lookY - player.field_70181_x) * verticalResponse;
        }
        double waterStartY = player.field_70163_u;
        float drag = player.func_70051_ag() ? 0.9f : 0.8f;
        float acceleration = 0.02f;
        float depthStrider = EnchantmentHelper.func_185294_d((EntityLivingBase)player);
        depthStrider = Math.min(depthStrider, 3.0f);
        if (!player.field_70122_E) {
            depthStrider *= 0.5f;
        }
        if (depthStrider > 0.0f) {
            drag += (0.54600006f - drag) * depthStrider / 3.0f;
            acceleration += (player.func_70689_ay() - acceleration) * depthStrider / 3.0f;
        }
        drag = FFDGameplayHooks.dolphinsGraceWaterDrag((EntityLivingBase)player, drag);
        player.func_191958_b(strafe, vertical, forward, acceleration);
        player.func_70091_d(MoverType.SELF, player.field_70159_w, player.field_70181_x, player.field_70179_y);
        if (player.field_70123_F && player.func_70617_f_()) {
            player.field_70181_x = 0.2;
        }
        player.field_70159_w *= (double)drag;
        player.field_70181_x *= 0.8;
        player.field_70179_y *= (double)drag;
        if (!player.func_189652_ae() && !player.func_70051_ag()) {
            player.field_70181_x -= 0.005;
        }
        if (player.field_70123_F && player.func_70038_c(player.field_70159_w, player.field_70181_x + 0.6 - player.field_70163_u + waterStartY, player.field_70179_y)) {
            player.field_70181_x = 0.3;
        }
        player.field_184618_aE = player.field_70721_aZ;
        double movedX = player.field_70165_t - player.field_70169_q;
        double movedZ = player.field_70161_v - player.field_70166_s;
        float limbSpeed = MathHelper.func_76133_a((double)(movedX * movedX + movedZ * movedZ)) * 4.0f;
        limbSpeed = Math.min(limbSpeed, 1.0f);
        player.field_70721_aZ += (limbSpeed - player.field_70721_aZ) * 0.4f;
        player.field_184619_aG += player.field_70721_aZ;
        player.func_71000_j(player.field_70165_t - startX, player.field_70163_u - startY, player.field_70161_v - startZ);
        return true;
    }

    private static void setSwimming(EntityPlayer player, boolean swimming) {
        byte updated;
        DataParameter<Byte> flags = FFDGameplayHooks.entityFlags();
        if (flags == null) {
            return;
        }
        byte value = (Byte)player.func_184212_Q().func_187225_a(flags);
        byte by = updated = swimming ? (byte)(value | 0x10) : (byte)(value & 0xFFFFFFEF);
        if (value != updated) {
            player.func_184212_Q().func_187227_b(flags, (Object)updated);
        }
    }

    private static DataParameter<Byte> entityFlags() {
        String[] names;
        if (entityFlagsResolved) {
            return entityFlags;
        }
        entityFlagsResolved = true;
        for (String name : names = new String[]{"FLAGS", "field_184240_ax"}) {
            try {
                Field field = Entity.class.getDeclaredField(name);
                field.setAccessible(true);
                entityFlags = (DataParameter)field.get(null);
                break;
            }
            catch (ReflectiveOperationException reflectiveOperationException) {
            }
        }
        return entityFlags;
    }

    public static double powderSnowHorizontalMovementMultiplier(Entity entity, MoverType type) {
        if (entity == null || type == MoverType.PISTON || entity.field_70170_p == null || !FFDItems.isPowderSnowEnabled()) {
            return 1.0;
        }
        return entity.field_70170_p.func_180495_p(new BlockPos(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v)).func_177230_c() == FFDBlocks.POWDER_SNOW ? 0.9 : 1.0;
    }

    public static void finishPowderSnowMovement(Entity entity, double horizontalMultiplier) {
        if (horizontalMultiplier >= 1.0) {
            return;
        }
        entity.field_70143_R = 0.0f;
        entity.field_70159_w = 0.0;
        entity.field_70181_x = 0.0;
        entity.field_70179_y = 0.0;
    }

    public static void handlePowderSnowJump(EntityLivingBase entity) {
        if (!(entity != null && FFDItems.isPowderSnowEnabled() && BlockPowderSnow.canEntityWalkOnPowderSnow((Entity)entity) && FFDPowderSnowEvents.isInsidePowderSnow(entity))) {
            return;
        }
        entity.field_70181_x = Math.max(entity.field_70181_x, 0.2);
    }

    public static float adjustInfestedBlockBreakProgress(float original, IBlockState state, EntityPlayer player, World world, BlockPos pos) {
        if (!FFDConfig.infestedBlocksHalfBreakTime || state == null || state.func_177230_c() != Blocks.field_150418_aU || player == null || world == null) {
            return original;
        }
        BlockSilverfish.EnumType variant = (BlockSilverfish.EnumType)state.func_177229_b((IProperty)BlockSilverfish.field_176378_a);
        IBlockState hostState = variant.func_176883_d();
        return ForgeHooks.blockStrength((IBlockState)hostState, (EntityPlayer)player, (World)world, (BlockPos)pos) * 2.0f;
    }

    public static void spawnPistonDestroyParticles(World world, BlockPos pos, IBlockState state) {
        if (!FFDConfig.pistonBreakParticles || world == null || !world.field_72995_K || pos == null || state == null || state.func_177230_c() == Blocks.field_150480_ab) {
            return;
        }
        world.func_175718_b(2001, pos, Block.func_176210_f((IBlockState)state));
    }

    public static void handleShulkerBulletHit(EntityShulker shulker, DamageSource source) {
        if (!FFDConfig.shulkerDuplication || shulker == null || source == null || shulker.field_70170_p == null || shulker.field_70170_p.field_72995_K || !(source.func_76364_f() instanceof EntityShulkerBullet) || shulker.func_184684_db() == 0) {
            return;
        }
        double oldX = shulker.field_70165_t;
        double oldY = shulker.field_70163_u;
        double oldZ = shulker.field_70161_v;
        AxisAlignedBB oldBox = shulker.func_174813_aQ();
        if (!FFDGameplayHooks.tryShulkerTeleport(shulker)) {
            return;
        }
        int nearby = shulker.field_70170_p.func_175647_a(EntityShulker.class, oldBox.func_186662_g(8.0), candidate -> candidate != null && candidate.func_70089_S()).size();
        float chance = (float)(nearby - 1) / 5.0f;
        if (shulker.field_70170_p.field_73012_v.nextFloat() < chance) {
            return;
        }
        EntityShulker copy = new EntityShulker(shulker.field_70170_p);
        FFDGameplayHooks.copyShulkerColor(shulker, copy);
        copy.func_70107_b(oldX, oldY, oldZ);
        shulker.field_70170_p.func_72838_d((Entity)copy);
    }

    private static void copyShulkerColor(EntityShulker source, EntityShulker target) {
        NBTTagCompound sourceData = new NBTTagCompound();
        NBTTagCompound targetData = new NBTTagCompound();
        source.func_70014_b(sourceData);
        target.func_70014_b(targetData);
        targetData.func_74774_a("Color", sourceData.func_74771_c("Color"));
        target.func_70037_a(targetData);
    }

    private static boolean tryShulkerTeleport(EntityShulker shulker) {
        if (shulkerTeleportMethod == null) {
            String[] names;
            for (String name : names = new String[]{"tryTeleportToNewPosition", "func_184689_o"}) {
                try {
                    shulkerTeleportMethod = EntityShulker.class.getDeclaredMethod(name, new Class[0]);
                    shulkerTeleportMethod.setAccessible(true);
                    break;
                }
                catch (ReflectiveOperationException reflectiveOperationException) {
                }
            }
        }
        if (shulkerTeleportMethod == null) {
            return false;
        }
        try {
            return Boolean.TRUE.equals(shulkerTeleportMethod.invoke((Object)shulker, new Object[0]));
        }
        catch (ReflectiveOperationException ex) {
            return false;
        }
    }

    public static void mergeNearbyExperienceOrbs(EntityXPOrb orb) {
        if (!FFDConfig.experienceOrbMerging || orb == null || orb.field_70170_p == null || orb.field_70170_p.field_72995_K || !orb.func_70089_S() || orb.field_70173_aa % 20 != 1) {
            return;
        }
        int value = orb.field_70530_e;
        List nearby = orb.field_70170_p.func_175647_a(EntityXPOrb.class, orb.func_174813_aQ().func_186662_g(0.5), candidate -> candidate != null && candidate != orb && candidate.func_70089_S() && candidate.field_70530_e == value && (candidate.func_145782_y() - orb.func_145782_y()) % 40 == 0);
        for (EntityXPOrb candidate2 : nearby) {
            FFDGameplayHooks.setExperienceOrbCount(orb, FFDGameplayHooks.getExperienceOrbCount(orb) + FFDGameplayHooks.getExperienceOrbCount(candidate2));
            orb.field_70531_b = Math.min(orb.field_70531_b, candidate2.field_70531_b);
            candidate2.func_70106_y();
        }
    }

    public static void finishExperienceOrbPickup(EntityXPOrb orb) {
        if (orb == null) {
            return;
        }
        int count = FFDGameplayHooks.getExperienceOrbCount(orb);
        if (count > 1) {
            FFDGameplayHooks.setExperienceOrbCount(orb, count - 1);
        } else {
            orb.func_70106_y();
        }
    }

    private static int getExperienceOrbCount(EntityXPOrb orb) {
        int count = orb.getEntityData().func_74762_e(XP_MERGE_COUNT_TAG);
        return count > 0 ? count : 1;
    }

    private static void setExperienceOrbCount(EntityXPOrb orb, int count) {
        orb.getEntityData().func_74768_a(XP_MERGE_COUNT_TAG, Math.max(1, count));
    }

    private static BlockPos findClosestLightningRod(WorldServer world, BlockPos center) {
        if (!FFDItems.isCopperEnabled()) {
            return null;
        }
        BlockPos closest = null;
        double closestDistance = Double.MAX_VALUE;
        int minX = center.func_177958_n() - 128;
        int maxX = center.func_177958_n() + 128;
        int minZ = center.func_177952_p() - 128;
        int maxZ = center.func_177952_p() + 128;
        BlockPos.MutableBlockPos column = new BlockPos.MutableBlockPos();
        for (int x = minX; x <= maxX; ++x) {
            for (int z = minZ; z <= maxZ; ++z) {
                double distance;
                BlockPos candidate;
                column.func_181079_c(x, center.func_177956_o(), z);
                if (!world.func_175668_a((BlockPos)column, false) || !(world.func_180495_p(candidate = world.func_175645_m((BlockPos)column).func_177977_b()).func_177230_c() instanceof BlockLightningRod) || !((distance = candidate.func_177951_i((Vec3i)center)) <= 16384.0) || !(distance < closestDistance)) continue;
                closestDistance = distance;
                closest = candidate;
            }
        }
        return closest;
    }

    static {
        NATURAL_SPAWN_GROUP = new ThreadLocal();
    }

    private static final class FFDSpawnGroupData
    implements IEntityLivingData {
        private IEntityLivingData delegate;
        private int groupSize;

        private FFDSpawnGroupData(IEntityLivingData delegate) {
            this.delegate = delegate;
        }
    }
}

