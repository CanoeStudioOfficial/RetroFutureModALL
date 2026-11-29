/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.nbt.NBTTagString
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.ChunkPos
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.EnumDifficulty
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraft.world.gen.ChunkProviderServer
 *  net.minecraft.world.storage.WorldSavedData
 *  net.minecraftforge.event.entity.EntityJoinWorldEvent
 *  net.minecraftforge.event.entity.living.LivingDeathEvent
 *  net.minecraftforge.event.entity.living.LivingSpawnEvent$AllowDespawn
 *  net.minecraftforge.event.world.WorldEvent$Unload
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.Event$Result
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.common.gameevent.TickEvent$WorldTickEvent
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.common.raid;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.WorldServer;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.gen.ChunkProviderServer;
import net.minecraft.world.storage.WorldSavedData;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingSpawnEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xy177.farmersfuturedelight.api.raid.RaidEventCallbacks;
import xy177.farmersfuturedelight.api.raid.RaidEventContext;
import xy177.farmersfuturedelight.api.raid.RaidEventDefinition;
import xy177.farmersfuturedelight.api.raid.RaidEventRegistry;
import xy177.farmersfuturedelight.api.raid.RaidScriptRules;
import xy177.farmersfuturedelight.common.raid.FFDRaidCaptains;
import xy177.farmersfuturedelight.common.raid.RaidDefaults;
import xy177.farmersfuturedelight.common.raid.RaidEventConfiguration;
import xy177.farmersfuturedelight.common.raid.RaidGameRules;
import xy177.farmersfuturedelight.common.raid.RaidInstance;
import xy177.farmersfuturedelight.common.raid.RaidParticipantAI;
import xy177.farmersfuturedelight.common.raid.RaidVillages;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDRaidManager
extends WorldSavedData {
    static final Logger LOGGER = LogManager.getLogger((String)"FFD Raids");
    static final String MEMBER_TAG = "farmers_future_delight:raid_member";
    private static final String DATA_NAME = "farmers_future_delight_raids";
    private static final Map<WorldServer, Boolean> MANAGER_CACHE = new WeakHashMap<WorldServer, Boolean>();
    private final Map<UUID, RaidInstance> instances = new LinkedHashMap<UUID, RaidInstance>();
    private final Map<UUID, RaidInstance> members = new LinkedHashMap<UUID, RaidInstance>();
    private final Set<UUID> discarded = new LinkedHashSet<UUID>();
    private NBTTagList pending = new NBTTagList();
    private WorldServer world;

    public FFDRaidManager() {
        super(DATA_NAME);
    }

    public FFDRaidManager(String name) {
        super(name);
    }

    public static Collection<RaidEventDefinition> defaultDefinitions() {
        RaidEventDefinition definition = RaidDefaults.definition();
        return definition == null ? Collections.emptyList() : Collections.singletonList(definition);
    }

    public static boolean canAcceptOmen(WorldServer world, BlockPos position) {
        RaidInstance existing;
        FFDRaidManager.requireThread(world);
        Objects.requireNonNull(position, "position");
        if (!(RaidEventConfiguration.isLoaded() && FFDRaidManager.enabled(world) && world.func_175667_e(position) && RaidVillages.isVillage(world, position) && world.func_175723_af().func_177746_a(position))) {
            return false;
        }
        FFDRaidManager manager = FFDRaidManager.getIfPresent(world);
        RaidInstance raidInstance = existing = manager == null ? null : manager.nearby(RaidVillages.center(world, position), RaidDefaults.ID, true);
        if (existing != null) {
            return existing.isOngoing() && existing.omenLevel < 5;
        }
        RaidEventDefinition definition = RaidEventRegistry.get(RaidDefaults.ID);
        if (definition == null) {
            return false;
        }
        int minimum = Math.max(1, definition.getTrigger().getMinOmenLevel());
        return minimum <= Math.min(5, definition.getTrigger().getMaxOmenLevel()) && !definition.getWaves(world.func_175659_aa()).isEmpty() && definition.getTrigger().matches(FFDRaidManager.context(world, UUID.randomUUID(), definition, RaidDefaults.OMEN, RaidVillages.center(world, position), null, minimum));
    }

    public static boolean createOrExtend(EntityPlayerMP player, BlockPos position, int omenLevel) {
        BlockPos center;
        Objects.requireNonNull(player, "player");
        WorldServer world = player.func_71121_q();
        FFDRaidManager.requireThread(world);
        if (omenLevel < 1 || omenLevel > 5 || player.func_175149_v() || !player.func_70089_S() || !FFDRaidManager.canAcceptOmen(world, position)) {
            return false;
        }
        FFDRaidManager manager = FFDRaidManager.get(world);
        RaidInstance existing = manager.nearby(center = RaidVillages.center(world, position), RaidDefaults.ID, true);
        if (existing != null) {
            int nextLevel = Math.min(5, existing.omenLevel + omenLevel);
            if (!existing.accepts(player.func_110124_au(), nextLevel)) {
                return false;
            }
            existing.omenLevel = nextLevel;
            manager.func_76185_a();
            return true;
        }
        return FFDRaidManager.trigger(world, RaidDefaults.ID, RaidDefaults.OMEN, center, player.func_110124_au(), omenLevel) != null;
    }

    @Nullable
    public static UUID trigger(WorldServer world, ResourceLocation eventId, ResourceLocation triggerType, BlockPos center, @Nullable UUID triggerPlayer, int omenLevel) {
        RaidInstance instance;
        FFDRaidManager manager;
        FFDRaidManager.requireThread(world);
        RaidEventDefinition.identifier(eventId);
        RaidEventDefinition.identifier(triggerType);
        Objects.requireNonNull(center, "center");
        if (!(RaidEventConfiguration.isLoaded() && FFDRaidManager.enabled(world) && world.func_175667_e(center) && world.func_175723_af().func_177746_a(center) && omenLevel >= 0 && omenLevel <= 255)) {
            return null;
        }
        RaidEventDefinition definition = RaidEventRegistry.get(eventId);
        if (definition == null) {
            return null;
        }
        RaidScriptRules rules = definition.getScriptRules();
        if (rules != null && rules.hasFixedCenter()) {
            if (rules.hasDimension() && rules.dimension() != world.field_73011_w.getDimension()) {
                return null;
            }
            center = rules.fixedCenter();
            if (!world.func_175667_e(center) || !world.func_175723_af().func_177746_a(center)) {
                return null;
            }
        }
        if ((manager = FFDRaidManager.getIfPresent(world)) != null && manager.nearby(center, eventId, RaidDefaults.ID.equals((Object)eventId)) != null) {
            return null;
        }
        UUID id = UUID.randomUUID();
        try {
            if (!definition.canTrigger(FFDRaidManager.context(world, id, definition, triggerType, center, triggerPlayer, omenLevel))) {
                return null;
            }
        }
        catch (RuntimeException exception) {
            LOGGER.error("Raid trigger callback failed for {} / {}", (Object)eventId, (Object)id, (Object)exception);
            return null;
        }
        manager = FFDRaidManager.get(world);
        if (manager.nearby(center, eventId, RaidDefaults.ID.equals((Object)eventId)) != null) {
            return null;
        }
        try {
            instance = new RaidInstance(manager, id, definition, triggerType, center, triggerPlayer, omenLevel);
        }
        catch (RuntimeException exception) {
            LOGGER.error("Rejected non-persistable raid definition {} / {}", (Object)eventId, (Object)id, (Object)exception);
            return null;
        }
        if (!instance.prepareFirstWave()) {
            return null;
        }
        manager.instances.put(id, instance);
        manager.func_76185_a();
        try {
            instance.start();
        }
        catch (RuntimeException exception) {
            instance.fail(exception);
            return null;
        }
        return id;
    }

    public static boolean isParticipant(EntityLivingBase entity) {
        if (entity == null || !(entity.field_70170_p instanceof WorldServer)) {
            return false;
        }
        WorldServer world = (WorldServer)entity.field_70170_p;
        FFDRaidManager.requireThread(world);
        FFDRaidManager manager = RaidEventConfiguration.isLoaded() ? FFDRaidManager.getIfPresent(world) : null;
        return manager != null && manager.members.containsKey(entity.func_110124_au());
    }

    public static boolean join(EntityLiving entity) {
        if (entity == null || !(entity.field_70170_p instanceof WorldServer)) {
            return false;
        }
        WorldServer world = (WorldServer)entity.field_70170_p;
        FFDRaidManager.requireThread(world);
        if (!RaidEventConfiguration.isLoaded() || entity.func_70654_ax() > 2400 || !FFDRaidCaptains.isRaider((EntityLivingBase)entity)) {
            return false;
        }
        FFDRaidManager manager = FFDRaidManager.getIfPresent(world);
        if (manager == null) {
            return false;
        }
        RaidInstance instance = manager.nearby(entity.func_180425_c(), RaidDefaults.ID, false);
        return instance != null && FFDRaidManager.addParticipant(instance.id, entity, FFDRaidCaptains.isLeader((EntityLivingBase)entity));
    }

    public static boolean addParticipant(UUID instanceId, EntityLiving entity, boolean leader) {
        Objects.requireNonNull(instanceId, "instanceId");
        if (entity == null || !(entity.field_70170_p instanceof WorldServer)) {
            return false;
        }
        WorldServer world = (WorldServer)entity.field_70170_p;
        FFDRaidManager.requireThread(world);
        if (!(RaidEventConfiguration.isLoaded() && FFDRaidManager.enabled(world) && entity.func_70089_S() && world.func_175733_a(entity.func_110124_au()) == entity)) {
            return false;
        }
        FFDRaidManager manager = FFDRaidManager.getIfPresent(world);
        if (manager == null) {
            return false;
        }
        RaidInstance instance = manager.instances.get(instanceId);
        if (instance == null || !instance.isOngoing() || instance.wave == 0 || manager.members.containsKey(entity.func_110124_au())) {
            return false;
        }
        try {
            return instance.add(entity, leader);
        }
        catch (RuntimeException exception) {
            instance.fail(exception);
            return false;
        }
    }

    public static boolean hasActiveRaid(WorldServer world, BlockPos position) {
        FFDRaidManager.requireThread(world);
        if (!RaidEventConfiguration.isLoaded()) {
            return false;
        }
        FFDRaidManager manager = FFDRaidManager.getIfPresent(world);
        RaidInstance instance = manager == null ? null : manager.nearby(position, null, true);
        return instance != null && instance.isOngoing();
    }

    public static boolean hasWonRaid(WorldServer world, BlockPos position) {
        FFDRaidManager.requireThread(world);
        if (!RaidEventConfiguration.isLoaded()) {
            return false;
        }
        FFDRaidManager manager = FFDRaidManager.getIfPresent(world);
        RaidInstance instance = manager == null ? null : manager.nearby(position, null, true);
        return instance != null && instance.outcome == RaidEventCallbacks.Outcome.VICTORY;
    }

    public static boolean isPreparingRaid(WorldServer world, BlockPos position) {
        FFDRaidManager.requireThread(world);
        if (!RaidEventConfiguration.isLoaded()) {
            return false;
        }
        FFDRaidManager manager = FFDRaidManager.getIfPresent(world);
        RaidInstance instance = manager == null ? null : manager.nearby(position, null, true);
        return instance != null && instance.isOngoing() && instance.isPreparing();
    }

    @Nullable
    public static RaidEventContext getContext(EntityLivingBase entity) {
        if (entity == null || !(entity.field_70170_p instanceof WorldServer)) {
            return null;
        }
        WorldServer world = (WorldServer)entity.field_70170_p;
        FFDRaidManager.requireThread(world);
        if (!RaidEventConfiguration.isLoaded()) {
            return null;
        }
        FFDRaidManager manager = FFDRaidManager.getIfPresent(world);
        RaidInstance instance = manager == null ? null : manager.members.get(entity.func_110124_au());
        return instance == null ? null : instance.context();
    }

    public static Map<UUID, RaidEventContext> snapshot(WorldServer world) {
        FFDRaidManager manager;
        FFDRaidManager.requireThread(world);
        LinkedHashMap<UUID, RaidEventContext> result = new LinkedHashMap<UUID, RaidEventContext>();
        if (RaidEventConfiguration.isLoaded() && (manager = FFDRaidManager.getIfPresent(world)) != null) {
            for (RaidInstance instance : manager.instances.values()) {
                result.put(instance.id, instance.context());
            }
        }
        return Collections.unmodifiableMap(result);
    }

    public static boolean stop(WorldServer world, UUID instanceId) {
        RaidInstance instance;
        FFDRaidManager.requireThread(world);
        if (!RaidEventConfiguration.isLoaded()) {
            return false;
        }
        FFDRaidManager manager = FFDRaidManager.getIfPresent(world);
        RaidInstance raidInstance = instance = manager == null ? null : manager.instances.get(Objects.requireNonNull(instanceId, "instanceId"));
        if (instance == null || !instance.isOngoing()) {
            return false;
        }
        try {
            instance.finish(RaidEventCallbacks.Outcome.STOPPED);
        }
        catch (RuntimeException exception) {
            instance.fail(exception);
        }
        return true;
    }

    static void requireThread(WorldServer world) {
        Objects.requireNonNull(world, "world");
        if (!world.func_152345_ab()) {
            throw new IllegalStateException("Raid world access requires the server thread");
        }
    }

    static boolean enabled(WorldServer world) {
        RaidGameRules.ensure(world.func_82736_K());
        return world.func_82736_K().func_82766_b("minecraft:raids") && world.func_175659_aa() != EnumDifficulty.PEACEFUL;
    }

    static FFDRaidManager get(WorldServer world) {
        FFDRaidManager.requireThread(world);
        FFDRaidManager data = FFDRaidManager.getIfPresent(world);
        if (data == null) {
            data = new FFDRaidManager();
            data.attach(world);
            world.getPerWorldStorage().func_75745_a(DATA_NAME, (WorldSavedData)data);
            MANAGER_CACHE.put(world, true);
        }
        return data;
    }

    @Nullable
    private static FFDRaidManager getIfPresent(WorldServer world) {
        FFDRaidManager.requireThread(world);
        Boolean known = MANAGER_CACHE.get(world);
        if (Boolean.FALSE.equals(known)) {
            return null;
        }
        FFDRaidManager data = (FFDRaidManager)world.getPerWorldStorage().func_75742_a(FFDRaidManager.class, DATA_NAME);
        if (data == null) {
            MANAGER_CACHE.put(world, false);
            return null;
        }
        MANAGER_CACHE.put(world, true);
        if (data.world == null) {
            data.attach(world);
        }
        return data;
    }

    WorldServer world() {
        return this.world;
    }

    boolean owns(UUID entity) {
        return this.members.containsKey(entity);
    }

    void index(RaidInstance instance, UUID entity) {
        RaidInstance previous = this.members.get(entity);
        if (previous != null && previous != instance) {
            throw new IllegalStateException("Entity already belongs to another raid " + entity);
        }
        this.members.put(entity, instance);
        this.func_76185_a();
    }

    void unindex(UUID entity) {
        this.members.remove(entity);
        this.func_76185_a();
    }

    void discard(UUID entity) {
        this.discarded.add(entity);
        this.func_76185_a();
    }

    static List<RaidInstance> forPlayer(EntityPlayerMP player, @Nullable ResourceLocation eventId) {
        FFDRaidManager manager;
        WorldServer world = player.func_71121_q();
        FFDRaidManager.requireThread(world);
        ArrayList<RaidInstance> result = new ArrayList<RaidInstance>();
        FFDRaidManager fFDRaidManager = manager = RaidEventConfiguration.isLoaded() ? FFDRaidManager.getIfPresent(world) : null;
        if (manager != null) {
            for (RaidInstance instance : manager.instances.values()) {
                if (!instance.isOngoing() || eventId != null && !eventId.equals((Object)instance.definition.getId()) || !instance.associated(player)) continue;
                result.add(instance);
            }
        }
        return result;
    }

    @Nullable
    RaidInstance nearby(BlockPos position, @Nullable ResourceLocation eventId, boolean includeFinished) {
        RaidInstance closest = null;
        double distance = Double.MAX_VALUE;
        for (RaidInstance instance : this.instances.values()) {
            if (instance.retired || instance.outcome == RaidEventCallbacks.Outcome.STOPPED || !this.world.func_175667_e(instance.center) || !includeFinished && !instance.isOngoing() || eventId != null && !instance.definition.getId().equals((Object)eventId)) continue;
            double candidate = instance.center.func_177951_i((Vec3i)position);
            double radius = instance.definition.getRadius();
            if (!instance.contains(position) || !(candidate < distance)) continue;
            closest = instance;
            distance = candidate;
        }
        return closest;
    }

    static boolean isTicking(WorldServer world, BlockPos position) {
        int chunkX = position.func_177958_n() >> 4;
        int chunkZ = position.func_177952_p() >> 4;
        ChunkProviderServer provider = world.func_72863_F();
        Chunk chunk = (Chunk)provider.field_73244_f.get(ChunkPos.func_77272_a((int)chunkX, (int)chunkZ));
        if (chunk == null) {
            return false;
        }
        boolean unloadQueued = chunk.field_189550_d;
        chunk = provider.func_186026_b(chunkX, chunkZ);
        if (chunk == null) {
            return false;
        }
        chunk.field_189550_d = unloadQueued;
        return chunk.func_177410_o() && chunk.func_186035_j() && !chunk.field_189550_d;
    }

    private static RaidEventContext context(WorldServer world, UUID id, RaidEventDefinition definition, ResourceLocation trigger, BlockPos center, @Nullable UUID player, int level) {
        return new RaidEventContext(world, id, definition.getId(), trigger, center, Objects.requireNonNull(world.func_180494_b(center).getRegistryName()), player, level, 0, 0L, 0, RaidVillages.isVillage(world, center), Collections.emptySet());
    }

    private void attach(WorldServer target) {
        this.world = target;
        for (int index = 0; index < this.pending.func_74745_c(); ++index) {
            try {
                RaidInstance instance = RaidInstance.read(this, this.pending.func_150305_b(index));
                if (this.instances.containsKey(instance.id)) {
                    throw new IllegalArgumentException("Duplicate saved raid " + instance.id);
                }
                for (UUID member : instance.memberIds()) {
                    if (!this.members.containsKey(member)) continue;
                    throw new IllegalArgumentException("Duplicate saved participant " + member);
                }
                this.instances.put(instance.id, instance);
                for (UUID member : instance.memberIds()) {
                    this.members.put(member, instance);
                }
                continue;
            }
            catch (RuntimeException exception) {
                LOGGER.error("Stopped invalid or missing-definition saved raid at entry {}", (Object)index, (Object)exception);
                this.func_76185_a();
            }
        }
        this.pending = new NBTTagList();
    }

    public void func_76184_a(NBTTagCompound tag) {
        if (this.world != null) {
            throw new IllegalStateException("Cannot replace a live raid manager");
        }
        if (tag.func_74762_e("Version") != 1) {
            LOGGER.error("Unsupported raid save version {}; entries were not loaded", (Object)tag.func_74762_e("Version"));
            return;
        }
        this.pending = tag.func_150295_c("Instances", 10).func_74737_b();
        NBTTagList removed = tag.func_150295_c("Discarded", 8);
        for (int index = 0; index < removed.func_74745_c(); ++index) {
            try {
                this.discarded.add(UUID.fromString(removed.func_150307_f(index)));
                continue;
            }
            catch (IllegalArgumentException exception) {
                LOGGER.error("Invalid discarded raid participant", (Throwable)exception);
            }
        }
    }

    public NBTTagCompound func_189551_b(NBTTagCompound tag) {
        tag.func_74768_a("Version", 1);
        NBTTagList entries = new NBTTagList();
        if (this.world == null) {
            entries = this.pending.func_74737_b();
        } else {
            for (RaidInstance instance : this.instances.values()) {
                if (instance.retired) continue;
                entries.func_74742_a((NBTBase)instance.write());
            }
        }
        tag.func_74782_a("Instances", (NBTBase)entries);
        NBTTagList removed = new NBTTagList();
        for (UUID entity : this.discarded) {
            removed.func_74742_a((NBTBase)new NBTTagString(entity.toString()));
        }
        tag.func_74782_a("Discarded", (NBTBase)removed);
        return tag;
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onWorldTick(TickEvent.WorldTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.world instanceof WorldServer) || !RaidEventConfiguration.isLoaded()) {
            return;
        }
        FFDRaidManager manager = FFDRaidManager.getIfPresent((WorldServer)event.world);
        if (manager == null) {
            return;
        }
        for (RaidInstance instance : new ArrayList<RaidInstance>(manager.instances.values())) {
            try {
                instance.tick();
            }
            catch (RuntimeException exception) {
                instance.fail(exception);
            }
            if (!instance.retired) continue;
            instance.cleanup();
            manager.instances.remove(instance.id);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onEntityJoin(EntityJoinWorldEvent event) {
        if (!(event.getWorld() instanceof WorldServer && event.getEntity() instanceof EntityLiving && RaidEventConfiguration.isLoaded())) {
            return;
        }
        EntityLiving entity = (EntityLiving)event.getEntity();
        FFDRaidManager manager = FFDRaidManager.getIfPresent((WorldServer)event.getWorld());
        if (manager != null && manager.discarded.remove(entity.func_110124_au())) {
            entity.func_70106_y();
            event.setCanceled(true);
            manager.func_76185_a();
            return;
        }
        if (manager == null) {
            entity.getEntityData().func_82580_o(MEMBER_TAG);
            RaidParticipantAI.remove(entity);
            return;
        }
        RaidInstance instance = manager.members.get(entity.func_110124_au());
        if (instance == null) {
            entity.getEntityData().func_82580_o(MEMBER_TAG);
            RaidParticipantAI.remove(entity);
            return;
        }
        try {
            instance.bind(entity);
        }
        catch (RuntimeException exception) {
            instance.fail(exception);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onDeath(LivingDeathEvent event) {
        RaidInstance instance;
        if (!(event.getEntityLiving().field_70170_p instanceof WorldServer) || !RaidEventConfiguration.isLoaded()) {
            return;
        }
        EntityLivingBase entity = event.getEntityLiving();
        FFDRaidManager manager = FFDRaidManager.getIfPresent((WorldServer)entity.field_70170_p);
        RaidInstance raidInstance = instance = manager == null ? null : manager.members.get(entity.func_110124_au());
        if (instance != null) {
            Entity killer = event.getSource().func_76346_g();
            instance.recordDeath(entity.func_110124_au(), killer instanceof EntityPlayerMP ? killer.func_110124_au() : null);
        }
    }

    @SubscribeEvent
    public static void onDespawn(LivingSpawnEvent.AllowDespawn event) {
        if (FFDRaidManager.isParticipant(event.getEntityLiving())) {
            event.setResult(Event.Result.DENY);
        }
    }

    @SubscribeEvent
    public static void onWorldUnload(WorldEvent.Unload event) {
        if (!(event.getWorld() instanceof WorldServer) || !RaidEventConfiguration.isLoaded()) {
            return;
        }
        WorldServer world = (WorldServer)event.getWorld();
        FFDRaidManager manager = FFDRaidManager.getIfPresent(world);
        if (manager != null) {
            for (RaidInstance instance : manager.instances.values()) {
                instance.hide();
            }
        }
        MANAGER_CACHE.remove(world);
    }
}

