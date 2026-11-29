/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLiving$SpawnPlacementType
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAITasks$EntityAITaskEntry
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.pathfinding.PathNodeType
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.EnumDifficulty
 *  net.minecraft.world.EnumSkyBlock
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldEntitySpawner
 *  net.minecraft.world.WorldServer
 *  net.minecraftforge.event.ForgeEventFactory
 *  net.minecraftforge.event.entity.EntityJoinWorldEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.Event$Result
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.common.gameevent.TickEvent$WorldTickEvent
 *  org.apache.logging.log4j.LogManager
 */
package xy177.farmersfuturedelight.common.raid;

import java.util.Arrays;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAITasks;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.pathfinding.PathNodeType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldEntitySpawner;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import org.apache.logging.log4j.LogManager;
import xy177.farmersfuturedelight.common.entity.EntityPillager;
import xy177.farmersfuturedelight.common.entity.ai.EntityAIPillagerPatrol;
import xy177.farmersfuturedelight.common.raid.FFDRaidCaptains;
import xy177.farmersfuturedelight.common.raid.RaidGameRules;
import xy177.farmersfuturedelight.common.raid.RaidVillages;
import xy177.farmersfuturedelight.common.raid.RaiderSpawnConfiguration;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDPatrolSpawner {
    private static final Map<WorldServer, Integer> DELAYS = new WeakHashMap<WorldServer, Integer>();

    private FFDPatrolSpawner() {
    }

    static void clearDelays() {
        DELAYS.clear();
    }

    @SubscribeEvent
    public static void onEntityJoin(EntityJoinWorldEvent event) {
        if (event.getWorld().field_72995_K || !(event.getEntity() instanceof EntityLiving) || event.getEntity() instanceof EntityPillager) {
            return;
        }
        EntityLiving entity = (EntityLiving)event.getEntity();
        if (!EntityAIPillagerPatrol.isPatrolling(entity)) {
            return;
        }
        for (EntityAITasks.EntityAITaskEntry entry : entity.field_70714_bg.field_75782_a) {
            if (!(entry.field_75733_a instanceof EntityAIPillagerPatrol)) continue;
            return;
        }
        entity.field_70714_bg.func_75776_a(4, (EntityAIBase)new EntityAIPillagerPatrol(entity));
    }

    @SubscribeEvent
    public static void onWorldTick(TickEvent.WorldTickEvent event) {
        int radius;
        RaiderSpawnConfiguration.Patrol settings = RaiderSpawnConfiguration.patrol();
        if (event.phase != TickEvent.Phase.END || !(event.world instanceof WorldServer) || !settings.enabled || settings.members.isEmpty() || !settings.dimensions.contains(event.world.field_73011_w.getDimension())) {
            return;
        }
        WorldServer world = (WorldServer)event.world;
        RaidGameRules.ensure(world.func_82736_K());
        if (!world.func_82736_K().func_82766_b("minecraft:spawn_patrols") || !world.func_82736_K().func_82766_b("doMobSpawning") || world.func_175659_aa() == EnumDifficulty.PEACEFUL) {
            return;
        }
        int delay = DELAYS.getOrDefault(world, 0) - 1;
        if (delay > 0) {
            DELAYS.put(world, delay);
            return;
        }
        DELAYS.put(world, RaiderSpawnConfiguration.between(world.field_73012_v, settings.intervalMin, settings.intervalMax));
        if (settings.daytimeOnly && !world.func_72935_r() || world.field_73012_v.nextDouble() >= settings.chance || world.field_73010_i.isEmpty()) {
            return;
        }
        EntityPlayer player = (EntityPlayer)world.field_73010_i.get(world.field_73012_v.nextInt(world.field_73010_i.size()));
        if (player.func_175149_v() || RaidVillages.isCloseToVillage(world, player.func_180425_c(), settings.villageDistance)) {
            return;
        }
        BlockPos column = player.func_180425_c().func_177982_a(RaiderSpawnConfiguration.between(world.field_73012_v, settings.offsetMin, settings.offsetMax) * (world.field_73012_v.nextBoolean() ? -1 : 1), 0, RaiderSpawnConfiguration.between(world.field_73012_v, settings.offsetMin, settings.offsetMax) * (world.field_73012_v.nextBoolean() ? -1 : 1));
        if (!world.func_175707_a(column.func_177982_a(-(radius = settings.loadedAreaRadius), 0, -radius), column.func_177982_a(radius, 0, radius)) || world.func_72820_D() < settings.minimumWorldTime || settings.excludedBiomes.contains(world.func_180494_b(column).getRegistryName())) {
            return;
        }
        BlockPos target = null;
        boolean leaderSpawned = false;
        int difficulty = (int)Math.ceil(world.func_175649_E(column).func_180168_b());
        for (RaiderSpawnConfiguration.Member entry : settings.members) {
            int count = RaiderSpawnConfiguration.between(world.field_73012_v, entry.minCount, entry.maxCount) + (entry.addLocalDifficulty ? difficulty : 0);
            for (int index = 0; index < count; ++index) {
                if (!world.func_175667_e(column)) continue;
                EntityLiving member = FFDPatrolSpawner.spawnMember(world, world.func_175672_r(column), entry, !leaderSpawned && entry.leader, target, settings);
                if (target == null) {
                    if (member == null) {
                        return;
                    }
                    target = EntityAIPillagerPatrol.getPatrolTarget(member);
                }
                if (member != null && FFDRaidCaptains.isLeader((EntityLivingBase)member)) {
                    leaderSpawned = true;
                }
                column = column.func_177982_a(world.field_73012_v.nextInt(settings.memberSpread + 1) - world.field_73012_v.nextInt(settings.memberSpread + 1), 0, world.field_73012_v.nextInt(settings.memberSpread + 1) - world.field_73012_v.nextInt(settings.memberSpread + 1));
            }
        }
    }

    private static EntityLiving spawnMember(WorldServer world, BlockPos position, RaiderSpawnConfiguration.Member entry, boolean leader, BlockPos target, RaiderSpawnConfiguration.Patrol settings) {
        if (!world.func_175707_a(position.func_177982_a(-1, -1, -1), position.func_177982_a(1, 2, 1)) || world.func_175642_b(EnumSkyBlock.BLOCK, position) > settings.maxBlockLight || !WorldEntitySpawner.func_180267_a((EntityLiving.SpawnPlacementType)EntityLiving.SpawnPlacementType.ON_GROUND, (World)world, (BlockPos)position) || FFDPatrolSpawner.isDangerousSpawnBlock(world, position)) {
            return null;
        }
        try {
            Entity created = entry.entity.newInstance((World)world);
            if (!(created instanceof EntityLiving)) {
                return null;
            }
            EntityLiving member = (EntityLiving)created;
            leader &= FFDRaidCaptains.canLead((EntityLivingBase)member);
            member.func_70012_b((double)position.func_177958_n(), (double)position.func_177956_o(), (double)position.func_177952_p(), 0.0f, 0.0f);
            FFDRaidCaptains.prepareSpawn(member, "patrol");
            if (!world.func_184144_a((Entity)member, member.func_174813_aQ()).isEmpty() || !world.func_72855_b(member.func_174813_aQ()) || world.func_72953_d(member.func_174813_aQ()) || ForgeEventFactory.canEntitySpawn((EntityLiving)member, (World)world, (float)((float)member.field_70165_t), (float)((float)member.field_70163_u), (float)((float)member.field_70161_v), (boolean)false) == Event.Result.DENY) {
                return null;
            }
            FFDRaidCaptains.setLeader(member, leader);
            member.func_180482_a(world.func_175649_E(position), null);
            if (!entry.nbt.func_82582_d()) {
                NBTTagCompound data = member.func_189511_e(new NBTTagCompound());
                NBTTagCompound overrides = entry.nbt.func_74737_b();
                for (String key : Arrays.asList("id", "Pos", "Motion", "Rotation", "UUIDMost", "UUIDLeast", "Dimension")) {
                    overrides.func_82580_o(key);
                }
                data.func_179237_a(overrides);
                member.func_70020_e(data);
            }
            if (!(member.func_70089_S() && Float.isFinite(member.func_110143_aJ()) && world.func_184144_a((Entity)member, member.func_174813_aQ()).isEmpty() && world.func_72855_b(member.func_174813_aQ()) && !world.func_72953_d(member.func_174813_aQ()))) {
                return null;
            }
            FFDRaidCaptains.setLeader(member, leader);
            if (target == null) {
                EntityAIPillagerPatrol.findPatrolTarget(member);
            } else {
                EntityAIPillagerPatrol.setPatrolTarget(member, target);
            }
            FFDRaidCaptains.markToroQuestRaidOrPatrol(member);
            return world.func_72838_d((Entity)member) ? member : null;
        }
        catch (RuntimeException exception) {
            LogManager.getLogger((String)"FFD Raider Spawning").warn("Could not create patrol entity {}", (Object)entry.entity.getRegistryName(), (Object)exception);
            return null;
        }
    }

    private static boolean isDangerousSpawnBlock(WorldServer world, BlockPos position) {
        IBlockState state = world.func_180495_p(position);
        PathNodeType pathNodeType = state.func_177230_c().getAiPathNodeType(state, (IBlockAccess)world, position);
        return state.func_177230_c() == Blocks.field_150480_ab || state.func_177230_c() == Blocks.field_150434_aF || pathNodeType == PathNodeType.DAMAGE_FIRE || pathNodeType == PathNodeType.DAMAGE_CACTUS || pathNodeType == PathNodeType.DAMAGE_OTHER;
    }
}

