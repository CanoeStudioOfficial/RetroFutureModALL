/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.init.Blocks
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.pathfinding.Path
 *  net.minecraft.pathfinding.PathPoint
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraftforge.event.entity.EntityTravelToDimensionEvent
 *  net.minecraftforge.event.entity.living.BabyEntitySpawnEvent
 *  net.minecraftforge.event.entity.living.LivingDeathEvent
 *  net.minecraftforge.event.entity.living.LivingEvent$LivingUpdateEvent
 *  net.minecraftforge.event.world.BlockEvent$BreakEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package xy177.farmersfuturedelight.common.registry;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.pathfinding.Path;
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.event.entity.EntityTravelToDimensionEvent;
import net.minecraftforge.event.entity.living.BabyEntitySpawnEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.registry.FFDProfessionWorkstations;
import xy177.farmersfuturedelight.common.registry.FFDVillagerHomes;
import xy177.farmersfuturedelight.common.registry.FFDVillagerProfessionRetention;
import xy177.farmersfuturedelight.common.registry.FFDVillagerReputation;
import xy177.farmersfuturedelight.common.registry.FFDVillagerRestocking;
import xy177.farmersfuturedelight.common.registry.FFDVillagerRoutines;
import xy177.farmersfuturedelight.common.registry.FFDVillagerTypes;
import xy177.farmersfuturedelight.common.registry.FFDVillagerVillageMemory;
import xy177.farmersfuturedelight.common.registry.FFDWorkstationData;
import xy177.farmersfuturedelight.common.registry.FFDWorkstationIndex;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDWorkstationLifecycle {
    private static final String WORKSITE_TAG = "farmers_future_delight.workstation";
    private static final String NEXT_SEARCH_TAG = "farmers_future_delight.workstationSearchAt";
    private static final int SEARCH_RADIUS = 48;
    private static final int SEARCH_INTERVAL = 20;
    private static final int TRAVEL_LIMIT = 1200;
    private static final Map<EntityVillager, Map<BlockPos, Long>> FAILED_PATHS = new WeakHashMap<EntityVillager, Map<BlockPos, Long>>();

    private FFDWorkstationLifecycle() {
    }

    @SubscribeEvent
    public static void onVillagerBorn(BabyEntitySpawnEvent event) {
        if (event.getChild() != null && event.getParentA().getClass() == EntityVillager.class && event.getParentB().getClass() == EntityVillager.class && event.getChild().getClass() == EntityVillager.class && !event.getChild().field_70170_p.field_72995_K) {
            if (FFDConfig.modernVillagerSystem) {
                FFDProfessionWorkstations.markProfessionUnassigned((EntityVillager)event.getChild());
            }
            FFDVillagerTypes.inheritType((EntityVillager)event.getChild(), (EntityVillager)event.getParentA(), (EntityVillager)event.getParentB());
        }
    }

    @SubscribeEvent
    public static void onVillagerUpdate(LivingEvent.LivingUpdateEvent event) {
        if (!(event.getEntityLiving() instanceof EntityVillager)) {
            return;
        }
        EntityVillager villager = (EntityVillager)event.getEntityLiving();
        if (!FFDConfig.modernVillagerSystem) {
            return;
        }
        FFDVillagerRoutines.tick(villager);
        if (!villager.field_70170_p.field_72995_K && villager.func_70089_S()) {
            FFDVillagerReputation.tick(villager);
        }
        if (villager.field_70170_p.field_72995_K || villager.func_70631_g_() || !villager.func_70089_S()) {
            return;
        }
        FFDVillagerProfessionRetention.initialize(villager);
        FFDVillagerVillageMemory.tick(villager);
        FFDWorkstationLifecycle.validateWorkstation(villager);
        BlockPos workstation = FFDWorkstationLifecycle.getWorkstation(villager);
        FFDVillagerRestocking.tickWork(villager, workstation);
        if (Math.floorMod(villager.field_70173_aa + villager.func_145782_y(), 20) != 0) {
            return;
        }
        BlockPos potential = FFDWorkstationLifecycle.getPotentialWorkstation(villager);
        if (potential != null) {
            if (!villager.field_70170_p.func_175667_e(potential)) {
                return;
            }
            FFDProfessionWorkstations.WorkstationMapping mapping = null;
            NBTTagCompound binding = villager.getEntityData().func_74775_l("farmers_future_delight:workstation_binding");
            for (FFDProfessionWorkstations.WorkstationMapping candidate : FFDProfessionWorkstations.findMappings(villager.field_70170_p.func_180495_p(potential))) {
                if (!candidate.getProfession().toString().equals(binding.func_74779_i("profession")) || !candidate.getCareer().equals(binding.func_74779_i("career"))) continue;
                mapping = candidate;
                break;
            }
            boolean unassigned = FFDProfessionWorkstations.isProfessionUnassigned(villager);
            if (!(mapping != null && (unassigned || mapping.getProfession().equals((Object)villager.getProfessionForge().getRegistryName()) && mapping.matchesCareer(FFDProfessionWorkstations.getCareerName(villager))) && FFDWorkstationLifecycle.workstationData(villager.field_70170_p).claim(potential, villager.func_110124_au()))) {
                FFDWorkstationLifecycle.clearWorkstation(villager);
            } else if (!villager.func_175446_cd() && !villager.func_70940_q() && !FFDVillagerRoutines.isPanicking(villager) && villager.func_174831_c(potential) < 4.0) {
                if (unassigned) {
                    FFDProfessionWorkstations.assignProfession(villager, mapping, villager.func_70681_au());
                } else {
                    FFDProfessionWorkstations.completeExistingBinding(villager, mapping);
                }
                FFDWorkstationLifecycle.storeWorkstation(villager, potential, mapping, false);
                FAILED_PATHS.remove(villager);
            }
            return;
        }
        if (workstation != null && !villager.field_70170_p.func_175667_e(workstation)) {
            return;
        }
        if (workstation != null && FFDWorkstationLifecycle.isWorkstationValid(villager, workstation) && FFDWorkstationLifecycle.workstationData(villager.field_70170_p).claim(workstation, villager.func_110124_au())) {
            return;
        }
        FFDWorkstationLifecycle.loseWorkstation(villager);
        FFDProfessionWorkstations.resetUntradedAssignedProfession(villager);
        long worldTime = villager.field_70170_p.func_82737_E();
        NBTTagCompound data = villager.getEntityData();
        if (worldTime < data.func_74763_f(NEXT_SEARCH_TAG)) {
            return;
        }
        data.func_74772_a(NEXT_SEARCH_TAG, worldTime + 20L + (long)villager.func_70681_au().nextInt(20));
        FFDWorkstationLifecycle.findWorkstation(villager);
    }

    public static void validateWorkstation(EntityVillager villager) {
        if (!FFDConfig.modernVillagerSystem || villager.field_70170_p.field_72995_K || !villager.func_70089_S()) {
            return;
        }
        BlockPos position = FFDWorkstationLifecycle.getWorkstation(villager);
        if (position == null || !villager.field_70170_p.func_175667_e(position) || FFDWorkstationLifecycle.isWorkstationValid(villager, position)) {
            return;
        }
        FFDWorkstationLifecycle.loseWorkstation(villager);
        FFDProfessionWorkstations.resetUntradedAssignedProfession(villager);
        FFDVillagerTypes.sync(villager);
    }

    private static void findWorkstation(EntityVillager villager) {
        World world = villager.field_70170_p;
        BlockPos origin = villager.func_180425_c();
        ArrayList<BlockPos> chestCandidates = new ArrayList<BlockPos>();
        ArrayList<BlockPos> candidates = new ArrayList<BlockPos>();
        long now = world.func_82737_E();
        Map failures = FAILED_PATHS.computeIfAbsent(villager, ignored -> new HashMap());
        failures.values().removeIf(expires -> expires <= now);
        HashMap<IBlockState, List> stateMappings = new HashMap<IBlockState, List>();
        for (int chunkX = origin.func_177958_n() - 48 >> 4; chunkX <= origin.func_177958_n() + 48 >> 4; ++chunkX) {
            for (int chunkZ = origin.func_177952_p() - 48 >> 4; chunkZ <= origin.func_177952_p() + 48 >> 4; ++chunkZ) {
                Chunk chunk = ((WorldServer)world).func_72863_F().func_186026_b(chunkX, chunkZ);
                if (chunk == null) continue;
                for (BlockPos position : FFDWorkstationIndex.getWorkstations((WorldServer)world, chunk)) {
                    List mappings;
                    if (origin.func_177951_i((Vec3i)position) > 2304.0 || failures.containsKey(position)) continue;
                    IBlockState state = world.func_180495_p(position);
                    if (FFDWorkstationLifecycle.isClaimedByOther(villager, position) || (mappings = stateMappings.computeIfAbsent(state, candidate -> {
                        if (FFDProfessionWorkstations.isProfessionUnassigned(villager)) {
                            return FFDProfessionWorkstations.findMappings(candidate);
                        }
                        FFDProfessionWorkstations.WorkstationMapping mapping = FFDProfessionWorkstations.findMapping(villager, candidate);
                        return mapping == null ? Collections.emptyList() : Collections.singletonList(mapping);
                    })).isEmpty()) continue;
                    if (state.func_177230_c() == Blocks.field_150486_ae) {
                        chestCandidates.add(position);
                        continue;
                    }
                    candidates.add(position);
                }
            }
        }
        candidates.sort(Comparator.comparingDouble(arg_0 -> ((EntityVillager)villager).func_174831_c(arg_0)));
        chestCandidates.sort(Comparator.comparingDouble(arg_0 -> ((EntityVillager)villager).func_174831_c(arg_0)));
        if (candidates.isEmpty()) {
            candidates = chestCandidates;
        }
        for (int index = 0; index < Math.min(5, candidates.size()); ++index) {
            BlockPos position = (BlockPos)candidates.get(index);
            if (FFDWorkstationLifecycle.tryBind(villager, position, world.func_180495_p(position))) {
                return;
            }
            failures.put(position, now + 40L + (long)villager.func_70681_au().nextInt(361));
        }
    }

    private static boolean tryBind(EntityVillager villager, BlockPos position, IBlockState state, int population, int chestFallbackPopulation) {
        return FFDWorkstationLifecycle.tryBind(villager, position, state);
    }

    private static boolean tryBind(EntityVillager villager, BlockPos position, IBlockState state) {
        FFDProfessionWorkstations.WorkstationMapping mapping;
        FFDProfessionWorkstations.WorkstationMapping workstationMapping = mapping = FFDProfessionWorkstations.isProfessionUnassigned(villager) ? FFDProfessionWorkstations.getOrChooseBinding(villager, position, state, villager.func_70681_au()) : FFDProfessionWorkstations.findMapping(villager, state);
        if (mapping == null || !FFDWorkstationLifecycle.workstationData(villager.field_70170_p).claim(position, villager.func_110124_au())) {
            return false;
        }
        boolean unassigned = FFDProfessionWorkstations.isProfessionUnassigned(villager);
        if (unassigned || FFDVillagerProfessionRetention.isProtected(villager)) {
            if (villager.func_174831_c(position) >= 4.0) {
                FFDProfessionWorkstations.rememberBinding(villager, position, mapping);
                FFDWorkstationLifecycle.storeWorkstation(villager, position, mapping, true);
                return true;
            }
            if (unassigned) {
                FFDProfessionWorkstations.assignProfession(villager, mapping, villager.func_70681_au());
            } else {
                FFDProfessionWorkstations.completeExistingBinding(villager, mapping);
            }
        }
        FFDProfessionWorkstations.rememberBinding(villager, position, mapping);
        FFDWorkstationLifecycle.storeWorkstation(villager, position, mapping, false);
        FAILED_PATHS.remove(villager);
        return true;
    }

    @Nullable
    public static Path findWorkstationPath(EntityVillager villager, BlockPos position) {
        if (!FFDConfig.modernVillagerSystem) {
            return null;
        }
        if (!FFDVillagerHomes.canNavigate(villager, position)) {
            return null;
        }
        Path path = villager.func_70661_as().func_179680_a(position.func_177984_a());
        if (FFDWorkstationLifecycle.reachesWorkstation(path, position)) {
            return path;
        }
        for (EnumFacing facing : EnumFacing.field_176754_o) {
            path = villager.func_70661_as().func_179680_a(position.func_177972_a(facing));
            if (!FFDWorkstationLifecycle.reachesWorkstation(path, position)) continue;
            return path;
        }
        return null;
    }

    private static boolean reachesWorkstation(@Nullable Path path, BlockPos position) {
        double offsetZ;
        double offsetY;
        if (path == null || path.func_75870_c() == null) {
            return false;
        }
        PathPoint end = path.func_75870_c();
        double offsetX = (double)end.field_75839_a + 0.5 - ((double)position.func_177958_n() + 0.5);
        return offsetX * offsetX + (offsetY = (double)end.field_75837_b - ((double)position.func_177956_o() + 0.5)) * offsetY + (offsetZ = (double)end.field_75838_c + 0.5 - ((double)position.func_177952_p() + 0.5)) * offsetZ < 2.9929;
    }

    private static boolean isClaimedByOther(EntityVillager villager, BlockPos position) {
        return FFDWorkstationLifecycle.workstationData(villager.field_70170_p).isClaimedByOther(position, villager.func_110124_au());
    }

    private static FFDWorkstationData workstationData(World world) {
        return FFDWorkstationData.get((WorldServer)world);
    }

    public static BlockPos getWorkstation(EntityVillager villager) {
        NBTTagCompound site = villager.getEntityData().func_74775_l(WORKSITE_TAG);
        if (!site.func_74764_b("x") || site.func_74762_e("dimension") != villager.field_71093_bK || site.func_74767_n("pending")) {
            return null;
        }
        return new BlockPos(site.func_74762_e("x"), site.func_74762_e("y"), site.func_74762_e("z"));
    }

    public static BlockPos getPotentialWorkstation(EntityVillager villager) {
        NBTTagCompound site = villager.getEntityData().func_74775_l(WORKSITE_TAG);
        if (!site.func_74764_b("x") || site.func_74762_e("dimension") != villager.field_71093_bK || !site.func_74767_n("pending")) {
            return null;
        }
        return new BlockPos(site.func_74762_e("x"), site.func_74762_e("y"), site.func_74762_e("z"));
    }

    static boolean isWorkstationValid(EntityVillager villager, BlockPos position) {
        IBlockState state = villager.field_70170_p.func_180495_p(position);
        FFDProfessionWorkstations.WorkstationMapping mapping = FFDProfessionWorkstations.findMapping(villager, state);
        if (mapping == null) {
            return false;
        }
        NBTTagCompound binding = villager.getEntityData().func_74775_l("farmers_future_delight:workstation_binding");
        return binding.func_74762_e("dimension") == villager.field_71093_bK && binding.func_74762_e("x") == position.func_177958_n() && binding.func_74762_e("y") == position.func_177956_o() && binding.func_74762_e("z") == position.func_177952_p() && binding.func_74779_i("profession").equals(mapping.getProfession().toString()) && binding.func_74779_i("career").equals(mapping.getCareer());
    }

    private static void storeWorkstation(EntityVillager villager, BlockPos position, FFDProfessionWorkstations.WorkstationMapping mapping, boolean pending) {
        boolean newlyBound = !pending && !position.equals((Object)FFDWorkstationLifecycle.getWorkstation(villager));
        NBTTagCompound site = new NBTTagCompound();
        site.func_74768_a("dimension", villager.field_71093_bK);
        site.func_74768_a("x", position.func_177958_n());
        site.func_74768_a("y", position.func_177956_o());
        site.func_74768_a("z", position.func_177952_p());
        site.func_74757_a("chestFallback", mapping.usesOrdinaryChestFallback());
        site.func_74757_a("pending", pending);
        villager.getEntityData().func_74782_a(WORKSITE_TAG, (NBTBase)site);
        if (newlyBound) {
            villager.field_70170_p.func_72960_a((Entity)villager, (byte)14);
        }
        FFDVillagerTypes.sync(villager);
    }

    public static boolean tickWorkstationTravel(EntityVillager villager, BlockPos position) {
        boolean pending;
        if (!FFDConfig.modernVillagerSystem) {
            return false;
        }
        BlockPos target = FFDWorkstationLifecycle.getPotentialWorkstation(villager);
        boolean bl = pending = target != null;
        if (!pending) {
            target = FFDWorkstationLifecycle.getWorkstation(villager);
        }
        if (!position.equals((Object)target)) {
            return false;
        }
        NBTTagCompound site = villager.getEntityData().func_74775_l(WORKSITE_TAG);
        double d = villager.func_174831_c(position);
        double d2 = pending ? 4.0 : 2.9929;
        if (d < d2) {
            site.func_82580_o("travelTicks");
            return true;
        }
        if (!FFDVillagerHomes.canNavigate(villager, position)) {
            return true;
        }
        int travelTicks = site.func_74762_e("travelTicks") + 1;
        if (travelTicks < 1200) {
            site.func_74768_a("travelTicks", travelTicks);
            return true;
        }
        long retryAt = villager.field_70170_p.func_82737_E() + 400L;
        Map failures = FAILED_PATHS.computeIfAbsent(villager, ignored -> new HashMap());
        failures.replaceAll((failed, expires) -> Math.max(expires, retryAt));
        failures.put(position.func_185334_h(), retryAt);
        FFDWorkstationLifecycle.loseWorkstation(villager);
        FFDProfessionWorkstations.resetUntradedAssignedProfession(villager);
        villager.func_70661_as().func_75499_g();
        return false;
    }

    private static void loseWorkstation(EntityVillager villager) {
        boolean bound = FFDWorkstationLifecycle.getWorkstation(villager) != null;
        FFDWorkstationLifecycle.clearWorkstation(villager);
        if (bound && villager.func_70089_S() && FFDConfig.villagerWorkstationLossParticles) {
            villager.field_70170_p.func_72960_a((Entity)villager, (byte)13);
        }
    }

    public static void clearWorkstation(EntityVillager villager) {
        NBTTagCompound data = villager.getEntityData();
        if (!data.func_74764_b(WORKSITE_TAG)) {
            return;
        }
        BlockPos position = FFDWorkstationLifecycle.getWorkstation(villager);
        if (position == null) {
            position = FFDWorkstationLifecycle.getPotentialWorkstation(villager);
        }
        if (position != null) {
            FFDWorkstationLifecycle.workstationData(villager.field_70170_p).release(position, villager.func_110124_au());
        }
        data.func_82580_o(WORKSITE_TAG);
        FFDProfessionWorkstations.clearBinding(villager);
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onWorkstationBroken(BlockEvent.BreakEvent event) {
        if (!event.getWorld().field_72995_K && event.getWorld() instanceof World) {
            World world = event.getWorld();
            FFDWorkstationLifecycle.workstationData(world).releaseAt(event.getPos());
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onVillagerDeath(LivingDeathEvent event) {
        if (!(event.getEntityLiving() instanceof EntityVillager) || event.getEntityLiving().field_70170_p.field_72995_K) {
            return;
        }
        EntityVillager villager = (EntityVillager)event.getEntityLiving();
        if (villager.getClass() == EntityVillager.class) {
            FFDVillagerHomes.release(villager);
        }
        FFDWorkstationLifecycle.clearWorkstation(villager);
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onVillagerTravel(EntityTravelToDimensionEvent event) {
        if (event.getEntity() instanceof EntityVillager && !event.getEntity().field_70170_p.field_72995_K) {
            if (event.getEntity().getClass() == EntityVillager.class) {
                FFDVillagerHomes.release((EntityVillager)event.getEntity());
            }
            FFDWorkstationLifecycle.clearWorkstation((EntityVillager)event.getEntity());
        }
    }
}

