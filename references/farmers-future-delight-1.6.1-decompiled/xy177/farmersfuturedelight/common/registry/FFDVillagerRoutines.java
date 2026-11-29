/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.BlockBed
 *  net.minecraft.block.BlockBed$EnumPartType
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityCreature
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.ai.EntityAIAvoidEntity
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAIFollowGolem
 *  net.minecraft.entity.ai.EntityAIHarvestFarmland
 *  net.minecraft.entity.ai.EntityAIMoveIndoors
 *  net.minecraft.entity.ai.EntityAIMoveTowardsRestriction
 *  net.minecraft.entity.ai.EntityAIPlay
 *  net.minecraft.entity.ai.EntityAIRestrictOpenDoor
 *  net.minecraft.entity.ai.EntityAITasks$EntityAITaskEntry
 *  net.minecraft.entity.ai.EntityAIVillagerInteract
 *  net.minecraft.entity.ai.EntityAIVillagerMate
 *  net.minecraft.entity.monster.EntityIllusionIllager
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.pathfinding.PathPoint
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraftforge.event.entity.EntityJoinWorldEvent
 *  net.minecraftforge.event.entity.living.LivingHurtEvent
 *  net.minecraftforge.event.world.BlockEvent$BreakEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package xy177.farmersfuturedelight.common.registry;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import javax.annotation.Nullable;
import net.minecraft.block.BlockBed;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIAvoidEntity;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAIFollowGolem;
import net.minecraft.entity.ai.EntityAIHarvestFarmland;
import net.minecraft.entity.ai.EntityAIMoveIndoors;
import net.minecraft.entity.ai.EntityAIMoveTowardsRestriction;
import net.minecraft.entity.ai.EntityAIPlay;
import net.minecraft.entity.ai.EntityAIRestrictOpenDoor;
import net.minecraft.entity.ai.EntityAITasks;
import net.minecraft.entity.ai.EntityAIVillagerInteract;
import net.minecraft.entity.ai.EntityAIVillagerMate;
import net.minecraft.entity.monster.EntityIllusionIllager;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.WorldServer;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.block.BlockBell;
import xy177.farmersfuturedelight.common.entity.EntityDrowned;
import xy177.farmersfuturedelight.common.entity.EntityPillager;
import xy177.farmersfuturedelight.common.entity.EntityRavager;
import xy177.farmersfuturedelight.common.entity.ai.EntityAIVillagerBreed;
import xy177.farmersfuturedelight.common.entity.ai.EntityAIVillagerFarm;
import xy177.farmersfuturedelight.common.entity.ai.EntityAIVillagerJumpOnBed;
import xy177.farmersfuturedelight.common.entity.ai.EntityAIVillagerRoutine;
import xy177.farmersfuturedelight.common.entity.ai.EntityAIVillagerShowTrades;
import xy177.farmersfuturedelight.common.entity.ai.EntityAIVillagerSocial;
import xy177.farmersfuturedelight.common.registry.FFDModernVillagerTrades;
import xy177.farmersfuturedelight.common.registry.FFDProfessionWorkstations;
import xy177.farmersfuturedelight.common.registry.FFDVillagerGolems;
import xy177.farmersfuturedelight.common.registry.FFDVillagerHomes;
import xy177.farmersfuturedelight.common.registry.FFDVillagerRestocking;
import xy177.farmersfuturedelight.common.registry.FFDVillagerTypes;
import xy177.farmersfuturedelight.common.registry.FFDWorkstationData;
import xy177.farmersfuturedelight.common.registry.FFDWorkstationLifecycle;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDVillagerRoutines {
    private static final Set<EntityVillager> INSTALLED = Collections.newSetFromMap(new WeakHashMap());
    private static final String NEXT_HOME_SEARCH = "farmers_future_delight:home_search_at";
    private static final String MEETING_TAG = "farmers_future_delight:meeting";
    private static final String NEXT_MEETING_SEARCH = "farmers_future_delight:meeting_search_at";
    private static final String HURT_UNTIL = "farmers_future_delight:hurt_until";

    private FFDVillagerRoutines() {
    }

    public static float navigationRange(EntityLiving entity, float original) {
        if (!FFDConfig.modernVillagerSystem || entity.getClass() != EntityVillager.class || original >= 48.0f) {
            return original;
        }
        BlockPos position = entity.func_180425_c();
        return entity.field_70170_p.func_175707_a(position.func_177982_a(-56, -56, -56), position.func_177982_a(56, 56, 56)) ? 48.0f : original;
    }

    public static int navigationBudget(EntityLiving entity, float range) {
        if (!FFDConfig.modernVillagerSystem) {
            return 200;
        }
        return entity.getClass() == EntityVillager.class ? Math.max(256, (int)(range * 16.0f)) : 200;
    }

    public static float navigationStep(PathPoint from, PathPoint to, int budget) {
        if (!FFDConfig.modernVillagerSystem) {
            return from.func_186281_c(to);
        }
        return budget == 200 ? from.func_186281_c(to) : from.func_75829_a(to);
    }

    public static void onRemoved(EntityVillager villager) {
        if (!FFDConfig.modernVillagerSystem || villager.getClass() != EntityVillager.class || !(villager.field_70170_p instanceof WorldServer)) {
            return;
        }
        FFDVillagerHomes.release(villager);
        FFDWorkstationLifecycle.clearWorkstation(villager);
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onJoin(EntityJoinWorldEvent event) {
        if (!event.getWorld().field_72995_K && event.getEntity().getClass() == EntityVillager.class) {
            EntityVillager villager = (EntityVillager)event.getEntity();
            if (!FFDConfig.modernVillagerSystem) {
                FFDProfessionWorkstations.restoreLegacyState(villager);
                FFDWorkstationLifecycle.clearWorkstation(villager);
                return;
            }
            FFDVillagerRoutines.install(villager);
        }
    }

    private static void install(EntityVillager villager) {
        if (!FFDConfig.modernVillagerSystem) {
            return;
        }
        if (!INSTALLED.add(villager)) {
            return;
        }
        for (EntityAITasks.EntityAITaskEntry task : new ArrayList(villager.field_70714_bg.field_75782_a)) {
            Class<?> type = task.field_75733_a.getClass();
            if (type != EntityAIMoveIndoors.class && type != EntityAIRestrictOpenDoor.class && type != EntityAIMoveTowardsRestriction.class && type != EntityAIVillagerMate.class && type != EntityAIFollowGolem.class && (type != EntityAIHarvestFarmland.class && type != EntityAIPlay.class || !FFDModernVillagerTrades.canManage(villager) && !FFDProfessionWorkstations.isProfessionUnassigned(villager)) && (type != EntityAIVillagerInteract.class || !FFDVillagerRestocking.isManaged(villager))) continue;
            villager.field_70714_bg.func_85156_a(task.field_75733_a);
        }
        villager.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIAvoidEntity((EntityCreature)villager, EntityPillager.class, 15.0f, 0.75, 0.75));
        villager.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIAvoidEntity((EntityCreature)villager, EntityRavager.class, 12.0f, 0.75, 0.75));
        villager.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIAvoidEntity((EntityCreature)villager, EntityDrowned.class, 8.0f, 0.75, 0.75));
        villager.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIAvoidEntity((EntityCreature)villager, EntityIllusionIllager.class, 12.0f, 0.75, 0.75));
        villager.field_70714_bg.func_75776_a(4, (EntityAIBase)new EntityAIVillagerShowTrades(villager));
        villager.field_70714_bg.func_75776_a(5, (EntityAIBase)new EntityAIVillagerRoutine(villager));
        villager.field_70714_bg.func_75776_a(6, (EntityAIBase)new EntityAIVillagerBreed(villager));
        villager.field_70714_bg.func_75776_a(6, (EntityAIBase)new EntityAIVillagerFarm(villager));
        villager.field_70714_bg.func_75776_a(7, (EntityAIBase)new EntityAIVillagerSocial(villager));
        villager.field_70714_bg.func_75776_a(8, (EntityAIBase)new EntityAIVillagerJumpOnBed(villager));
    }

    public static Activity getActivity(EntityVillager villager) {
        if (FFDVillagerRoutines.isPanicking(villager)) {
            return Activity.PANIC;
        }
        if (!villager.field_70170_p.field_73011_w.func_76569_d()) {
            return Activity.IDLE;
        }
        long time = Math.floorMod(villager.field_70170_p.func_72820_D(), 24000L);
        if (time >= 12000L || time < 10L) {
            return Activity.REST;
        }
        if (villager.func_70631_g_()) {
            return time >= 3000L && time < 6000L || time >= 10000L ? Activity.PLAY : Activity.IDLE;
        }
        if (time >= 2000L && time < 9000L && !FFDProfessionWorkstations.isProfessionUnassigned(villager)) {
            return Activity.WORK;
        }
        if (time >= 9000L && time < 11000L) {
            return Activity.MEET;
        }
        return Activity.IDLE;
    }

    public static boolean isPanicking(EntityVillager villager) {
        if (FFDVillagerGolems.isHostileNearby(villager)) {
            return true;
        }
        long now = villager.field_70170_p.func_82737_E();
        if (now < villager.getEntityData().func_74763_f(HURT_UNTIL)) {
            return true;
        }
        EntityLivingBase attacker = villager.func_70643_av();
        return attacker != null && attacker.func_70089_S() && villager.func_70068_e((Entity)attacker) <= 36.0;
    }

    public static void tick(EntityVillager villager) {
        if (!FFDConfig.modernVillagerSystem || villager.getClass() != EntityVillager.class || !villager.func_70089_S()) {
            return;
        }
        if (villager.field_70170_p.field_72995_K) {
            FFDVillagerHomes.clientPose(villager);
            return;
        }
        if (villager.func_175446_cd()) {
            if (FFDVillagerHomes.isSleeping(villager)) {
                FFDVillagerHomes.wake(villager);
            }
            if (Math.floorMod(villager.field_70173_aa + villager.func_145782_y(), 20) == 0) {
                FFDVillagerTypes.sync(villager);
            }
            return;
        }
        FFDVillagerRoutines.install(villager);
        long now = villager.field_70170_p.func_82737_E();
        NBTTagCompound data = villager.getEntityData();
        if (FFDVillagerHomes.isSleeping(villager)) {
            if (FFDVillagerRoutines.getActivity(villager) != Activity.REST || !FFDVillagerHomes.validateHome(villager) || villager.func_70940_q() || villager.func_70090_H() || villager.func_184218_aH()) {
                FFDVillagerHomes.wake(villager);
            } else {
                FFDVillagerHomes.holdSleeping(villager);
            }
        }
        if (Math.floorMod(villager.field_70173_aa + villager.func_145782_y(), 20) != 0) {
            return;
        }
        FFDVillagerTypes.sync(villager);
        if (FFDModernVillagerTrades.canManage(villager) || FFDProfessionWorkstations.isProfessionUnassigned(villager)) {
            for (EntityAITasks.EntityAITaskEntry task : new ArrayList(villager.field_70714_bg.field_75782_a)) {
                if (task.field_75733_a.getClass() != EntityAIHarvestFarmland.class && task.field_75733_a.getClass() != EntityAIPlay.class && (task.field_75733_a.getClass() != EntityAIVillagerInteract.class || !FFDVillagerRestocking.isManaged(villager))) continue;
                villager.field_70714_bg.func_85156_a(task.field_75733_a);
            }
        }
        if (!FFDVillagerHomes.validateHome(villager) && now >= data.func_74763_f(NEXT_HOME_SEARCH)) {
            data.func_74772_a(NEXT_HOME_SEARCH, now + 200L + (long)villager.func_70681_au().nextInt(200));
            BlockPos bed = FFDVillagerHomes.findVacantBed(villager);
            if (bed != null) {
                FFDVillagerHomes.bind(villager, bed);
            }
        }
        if (FFDVillagerRoutines.getActivity(villager) == Activity.MEET) {
            FFDVillagerRoutines.findMeeting(villager, now);
        }
        FFDVillagerGolems.tick(villager);
    }

    @Nullable
    public static BlockPos getMeeting(EntityVillager villager) {
        NBTTagCompound meeting = villager.getEntityData().func_74775_l(MEETING_TAG);
        if (!meeting.func_150297_b("position", 99) || meeting.func_74762_e("dimension") != villager.field_71093_bK) {
            return null;
        }
        BlockPos position = BlockPos.func_177969_a((long)meeting.func_74763_f("position"));
        if (!villager.field_70170_p.func_175667_e(position)) {
            return null;
        }
        return villager.field_70170_p.func_180495_p(position).func_177230_c() instanceof BlockBell ? position : null;
    }

    private static void findMeeting(EntityVillager villager, long now) {
        NBTTagCompound data = villager.getEntityData();
        if (FFDVillagerRoutines.getMeeting(villager) != null || now < data.func_74763_f(NEXT_MEETING_SEARCH)) {
            return;
        }
        data.func_74772_a(NEXT_MEETING_SEARCH, now + 200L + (long)villager.func_70681_au().nextInt(200));
        WorldServer world = (WorldServer)villager.field_70170_p;
        BlockPos origin = villager.func_180425_c();
        BlockPos nearest = null;
        double distance = 2304.0;
        for (int chunkX = origin.func_177958_n() - 48 >> 4; chunkX <= origin.func_177958_n() + 48 >> 4; ++chunkX) {
            for (int chunkZ = origin.func_177952_p() - 48 >> 4; chunkZ <= origin.func_177952_p() + 48 >> 4; ++chunkZ) {
                Chunk chunk = world.func_72863_F().func_186026_b(chunkX, chunkZ);
                if (chunk == null) continue;
                for (BlockPos position : chunk.func_177434_r().keySet()) {
                    double candidateDistance = origin.func_177951_i((Vec3i)position);
                    if (candidateDistance >= distance || !(chunk.func_177435_g(position).func_177230_c() instanceof BlockBell)) continue;
                    nearest = position;
                    distance = candidateDistance;
                }
            }
        }
        if (nearest == null || !FFDVillagerHomes.canReach(villager, nearest, 6.0)) {
            return;
        }
        NBTTagCompound meeting = new NBTTagCompound();
        meeting.func_74768_a("dimension", villager.field_71093_bK);
        meeting.func_74772_a("position", nearest.func_177986_g());
        data.func_74782_a(MEETING_TAG, (NBTBase)meeting);
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onHurt(LivingHurtEvent event) {
        if (event.getAmount() <= 0.0f || event.getEntityLiving().getClass() != EntityVillager.class || event.getEntityLiving().field_70170_p.field_72995_K) {
            return;
        }
        EntityVillager villager = (EntityVillager)event.getEntityLiving();
        villager.getEntityData().func_74772_a(HURT_UNTIL, villager.field_70170_p.func_82737_E() + 100L);
        FFDVillagerHomes.wake(villager);
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onBedBroken(BlockEvent.BreakEvent event) {
        if (!(event.getWorld() instanceof WorldServer) || !(event.getState().func_177230_c() instanceof BlockBed)) {
            return;
        }
        IBlockState bed = event.getState();
        BlockPos head = bed.func_177229_b((IProperty)BlockBed.field_176472_a) == BlockBed.EnumPartType.HEAD ? event.getPos() : event.getPos().func_177972_a((EnumFacing)bed.func_177229_b((IProperty)BlockBed.field_185512_D));
        FFDWorkstationData.getHomes((WorldServer)event.getWorld()).releaseAt(head);
    }

    public static enum Activity {
        IDLE,
        WORK,
        MEET,
        REST,
        PLAY,
        PANIC;

    }
}

