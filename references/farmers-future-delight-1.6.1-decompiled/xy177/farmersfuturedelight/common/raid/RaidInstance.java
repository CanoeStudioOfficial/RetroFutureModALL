/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.nbt.NBTTagString
 *  net.minecraft.potion.Potion
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraft.util.text.TextComponentTranslation
 *  net.minecraft.world.EnumDifficulty
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.storage.loot.LootContext
 *  net.minecraft.world.storage.loot.LootContext$Builder
 *  net.minecraft.world.storage.loot.LootTable
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.fml.common.eventhandler.Event
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 */
package xy177.farmersfuturedelight.common.raid;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.WorldServer;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.LootTable;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import xy177.farmersfuturedelight.api.raid.RaidEventCallbacks;
import xy177.farmersfuturedelight.api.raid.RaidEventContext;
import xy177.farmersfuturedelight.api.raid.RaidEventDefinition;
import xy177.farmersfuturedelight.api.raid.RaidEventRegistry;
import xy177.farmersfuturedelight.api.raid.RaidParticipantEvent;
import xy177.farmersfuturedelight.api.raid.RaidScriptRules;
import xy177.farmersfuturedelight.common.advancement.FFDAdvancements;
import xy177.farmersfuturedelight.common.raid.FFDRaidCaptains;
import xy177.farmersfuturedelight.common.raid.FFDRaidManager;
import xy177.farmersfuturedelight.common.raid.RaidBossBar;
import xy177.farmersfuturedelight.common.raid.RaidDefaults;
import xy177.farmersfuturedelight.common.raid.RaidEventConfiguration;
import xy177.farmersfuturedelight.common.raid.RaidParticipantAI;
import xy177.farmersfuturedelight.common.raid.RaidScriptEvents;
import xy177.farmersfuturedelight.common.raid.RaidVillages;
import xy177.farmersfuturedelight.common.raid.RaidWaveSpawner;
import xy177.farmersfuturedelight.common.registry.FFDRaidContent;

final class RaidInstance {
    final FFDRaidManager manager;
    final UUID id;
    final RaidEventDefinition definition;
    final ResourceLocation triggerType;
    final UUID triggerPlayer;
    final EnumDifficulty difficulty;
    final boolean builtIn;
    final boolean defaultWaves;
    private final String definitionJson;
    private final RaidBossBar boss;
    private final Map<UUID, Member> members = new LinkedHashMap<UUID, Member>();
    private final Set<UUID> heroes = new LinkedHashSet<UUID>();
    private final Set<String> rewardsAttempted = new HashSet<String>();
    BlockPos center;
    private ResourceLocation biome;
    int omenLevel;
    int wave;
    RaidEventCallbacks.Outcome outcome = RaidEventCallbacks.Outcome.CONTINUE;
    boolean retired;
    private long activeTicks;
    private int cooldown;
    private int victoryTicks;
    private int celebrationTicks;
    private float totalHealth;
    private boolean waveOpen;
    private boolean finishFired;
    private boolean dataRewardsAttempted;
    private boolean rewardCallbackAttempted;
    private boolean restorePending;
    private BlockPos spawnPosition;
    private int spawnRetries;
    private UUID centerPlayer;
    private int waveIteration;
    private boolean repeatPending;
    private final Map<Integer, Long> waveTimes = new LinkedHashMap<Integer, Long>();
    private final Set<UUID> enteredPlayers = new LinkedHashSet<UUID>();

    RaidInstance(FFDRaidManager manager, UUID id, RaidEventDefinition definition, ResourceLocation triggerType, BlockPos center, @Nullable UUID triggerPlayer, int omenLevel) {
        this(manager, id, definition, triggerType, center, triggerPlayer, omenLevel, manager.world().func_175659_aa(), RaidDefaults.usesDefaultWaves(definition, manager.world().func_175659_aa()), Objects.requireNonNull(manager.world().func_180494_b(center).getRegistryName()));
    }

    private RaidInstance(FFDRaidManager manager, UUID id, RaidEventDefinition definition, ResourceLocation triggerType, BlockPos center, @Nullable UUID triggerPlayer, int omenLevel, EnumDifficulty difficulty, boolean defaultWaves, ResourceLocation biome) {
        this.manager = manager;
        this.id = id;
        this.definition = definition;
        this.triggerType = RaidEventDefinition.identifier(triggerType);
        this.center = center.func_185334_h();
        this.triggerPlayer = triggerPlayer;
        this.centerPlayer = triggerPlayer;
        this.omenLevel = omenLevel;
        this.difficulty = difficulty;
        this.builtIn = RaidDefaults.ID.equals((Object)definition.getId());
        this.defaultWaves = defaultWaves;
        this.biome = biome;
        this.definitionJson = RaidEventConfiguration.serializeDefinition(definition);
        RaidEventConfiguration.parseDefinition(this.definitionJson);
        this.cooldown = definition.getTiming().getPreparationTicks();
        RaidEventDefinition.BossBar style = definition.getBossBar();
        this.boss = new RaidBossBar(style);
        this.boss.setName(this::bossTitle);
        this.boss.setVisible(false);
    }

    WorldServer world() {
        return this.manager.world();
    }

    boolean isOngoing() {
        return !this.retired && this.outcome == RaidEventCallbacks.Outcome.CONTINUE;
    }

    boolean isPreparing() {
        return this.isOngoing() && (this.wave == 0 || !this.waveOpen && this.hasMoreWaves());
    }

    Collection<UUID> memberIds() {
        return Collections.unmodifiableSet(this.members.keySet());
    }

    RaidEventContext context() {
        return new RaidEventContext(this.world(), this.id, this.definition.getId(), this.triggerType, this.center, this.biome, this.triggerPlayer, this.omenLevel, this.wave, this.activeTicks, this.members.size(), RaidVillages.isVillage(this.world(), this.center), this.heroes);
    }

    boolean prepareFirstWave() {
        int preparationSeconds;
        if (!this.builtIn) {
            return true;
        }
        for (int seconds = preparationSeconds = this.cooldown / 20; seconds > 0 && this.spawnPosition == null; seconds -= 3) {
            this.spawnPosition = RaidWaveSpawner.findPosition(this, 20, seconds);
        }
        if (this.spawnPosition == null) {
            this.spawnPosition = RaidWaveSpawner.findPosition(this, 32, 0);
        }
        return this.spawnPosition != null;
    }

    void start() {
        this.lifecycle(RaidEventCallbacks.Lifecycle.START);
        if (this.isOngoing()) {
            this.notifyEntrants();
        }
    }

    boolean contains(BlockPos position) {
        RaidScriptRules rules = this.definition.getScriptRules();
        return rules == null ? this.center.func_177951_i((Vec3i)position) < this.definition.getRadius() * this.definition.getRadius() : rules.contains(this.center, position, this.definition.getRadius());
    }

    boolean associated(EntityPlayerMP player) {
        return player.field_70170_p == this.world() && (this.contains(player.func_180425_c()) || player.func_110124_au().equals(this.triggerPlayer));
    }

    List<Integer> waveNumbers() {
        RaidScriptRules rules = this.definition.getScriptRules();
        if (rules != null) {
            return rules.numbers(this.definition, this.difficulty, this.omenLevel);
        }
        int count = this.definition.getWaves(this.difficulty).size();
        if (this.definition.getBonusOmenLevel() > 0 && this.omenLevel >= this.definition.getBonusOmenLevel()) {
            count += this.definition.getBonusWaves(this.difficulty).size();
        }
        ArrayList<Integer> result = new ArrayList<Integer>();
        for (int index = 1; index <= count; ++index) {
            result.add(index);
        }
        return result;
    }

    int displayedWave() {
        return this.wave == 0 ? 0 : this.waveNumbers().get(this.wave - 1);
    }

    boolean inWave() {
        return this.waveOpen;
    }

    long elapsed(int number) {
        return number == 0 ? this.activeTicks : this.waveTimes.getOrDefault(number, 0L);
    }

    private List<EntityPlayerMP> rangePlayers() {
        return this.world().func_175661_b(EntityPlayerMP.class, player -> player.func_70089_S() && !player.func_175149_v() && this.contains(player.func_180425_c()));
    }

    private void notifyEntrants() {
        List<EntityPlayerMP> players = this.rangePlayers();
        HashSet<UUID> present = new HashSet<UUID>();
        for (EntityPlayerMP player : players) {
            present.add(player.func_110124_au());
        }
        this.enteredPlayers.retainAll(present);
        for (EntityPlayerMP player : players) {
            if (!this.enteredPlayers.add(player.func_110124_au())) continue;
            this.manager.func_76185_a();
            RaidScriptEvents.post(player, this.context(), "enter", this.displayedWave(), "");
        }
    }

    private void scriptEvent(String phase) {
        String result = this.outcome == RaidEventCallbacks.Outcome.VICTORY ? "victory" : (this.outcome == RaidEventCallbacks.Outcome.DEFEAT ? "defeat" : "over");
        for (EntityPlayerMP player : this.rangePlayers()) {
            RaidScriptEvents.post(player, this.context(), phase, this.displayedWave(), result);
        }
    }

    private void followCenter() {
        Entity player;
        RaidScriptRules rules = this.definition.getScriptRules();
        if (rules == null || !rules.followsPlayer()) {
            return;
        }
        Entity entity = player = this.centerPlayer == null ? null : this.world().func_175733_a(this.centerPlayer);
        if (!(player instanceof EntityPlayerMP) || !player.func_70089_S() || ((EntityPlayerMP)player).func_175149_v()) {
            List<EntityPlayerMP> candidates = this.rangePlayers();
            candidates.sort(Comparator.comparingDouble(candidate -> candidate.func_174831_c(this.center)));
            player = candidates.isEmpty() ? null : (Entity)candidates.get(0);
            UUID uUID = this.centerPlayer = player == null ? null : player.func_110124_au();
        }
        if (player != null && !this.center.equals((Object)player.func_180425_c())) {
            this.center = player.func_180425_c().func_185334_h();
            this.spawnPosition = null;
            this.manager.func_76185_a();
        }
    }

    private boolean hasProtectedTargets() {
        RaidScriptRules rules = this.definition.getScriptRules();
        if (rules == null || !rules.hasTargets() || this.builtIn) {
            return true;
        }
        double radius = rules.hasGeometry() ? rules.size() / 2.0 : this.definition.getRadius();
        double vertical = rules.hasGeometry() ? rules.height() : radius;
        return !this.world().func_175647_a(EntityLivingBase.class, new AxisAlignedBB(this.center).func_72314_b(radius, vertical, radius), entity -> entity.func_70089_S() && (!(entity instanceof EntityPlayer) || !((EntityPlayer)entity).func_175149_v() && !((EntityPlayer)entity).func_184812_l_()) && this.contains(entity.func_180425_c()) && rules.isTarget((EntityLivingBase)entity) && !this.manager.owns(entity.func_110124_au())).isEmpty();
    }

    private RaidScriptRules.WaveRule currentRule() {
        return this.definition.getScriptRules() == null || this.wave == 0 ? null : this.definition.getScriptRules().rule(this.displayedWave());
    }

    private int waveDelay() {
        RaidScriptRules.WaveRule rule = this.currentRule();
        return rule != null && rule.delay >= 0 ? rule.delay : this.definition.getTiming().getWaveDelayTicks();
    }

    private void closeWave(boolean forced) {
        if (!this.waveOpen) {
            return;
        }
        this.waveOpen = false;
        RaidScriptRules.WaveRule rule = this.currentRule();
        this.repeatPending = !forced && rule != null && (rule.cycles == 0 || this.waveIteration < rule.cycles);
        this.cooldown = this.waveDelay();
        this.spawnPosition = null;
        this.manager.func_76185_a();
        this.lifecycle(RaidEventCallbacks.Lifecycle.WAVE_END);
        this.scriptEvent("wave_end");
        this.updateBoss();
    }

    void endWave(String remaining) {
        if (!this.isOngoing() || this.wave == 0 || !this.waveOpen) {
            return;
        }
        if (!"add".equals(remaining)) {
            this.releaseMembers("delete".equals(remaining));
        }
        this.closeWave(true);
    }

    void releaseMembers(boolean delete) {
        for (UUID member : new ArrayList<UUID>(this.members.keySet())) {
            Entity entity = this.world().func_175733_a(member);
            if (delete && entity == null) {
                this.manager.discard(member);
            }
            this.remove(member, true);
            if (!delete || entity == null) continue;
            entity.func_70106_y();
            this.world().func_72900_e(entity);
        }
    }

    boolean accepts(UUID player, int level) {
        if (!this.isOngoing() || level <= this.omenLevel) {
            return false;
        }
        try {
            return this.definition.canTrigger(new RaidEventContext(this.world(), this.id, this.definition.getId(), this.triggerType, this.center, this.biome, player, level, this.wave, this.activeTicks, this.members.size(), RaidVillages.isVillage(this.world(), this.center), this.heroes));
        }
        catch (RuntimeException exception) {
            this.fail(exception);
            return false;
        }
    }

    private void lifecycle(RaidEventCallbacks.Lifecycle phase) {
        this.definition.getCallbacks().onLifecycle(this.context(), phase);
    }

    void tick() {
        if (this.retired) {
            return;
        }
        if (!FFDRaidManager.enabled(this.world())) {
            if (this.isOngoing()) {
                this.finish(RaidEventCallbacks.Outcome.STOPPED);
            } else {
                this.retire();
            }
            return;
        }
        if (this.isOngoing()) {
            this.followCenter();
        }
        RaidScriptRules rules = this.definition.getScriptRules();
        boolean active = (!this.isOngoing() || rules == null || !rules.followsPlayer() || this.centerPlayer != null) && FFDRaidManager.isTicking(this.world(), this.center);
        this.boss.setVisible(active && this.definition.getBossBar().isEnabled());
        if (!active) {
            return;
        }
        this.refreshMembers();
        if (this.restorePending) {
            this.restorePending = false;
            this.lifecycle(RaidEventCallbacks.Lifecycle.RESTORE);
            if (this.retired) {
                return;
            }
            this.updateBoss();
        }
        if (!this.isOngoing()) {
            this.deliverRewards();
            if (++this.celebrationTicks >= this.definition.getTiming().getCelebrationTicks()) {
                this.retire();
            } else if (this.celebrationTicks % 20 == 0) {
                this.updateBoss();
            }
            this.manager.func_76185_a();
            return;
        }
        this.notifyEntrants();
        if (!this.hasProtectedTargets()) {
            this.finish(RaidEventCallbacks.Outcome.DEFEAT);
            return;
        }
        if (this.definition.getTrigger().requiresVillage() && !RaidVillages.isVillage(this.world(), this.center)) {
            this.relocate();
            if (!RaidVillages.isVillage(this.world(), this.center)) {
                this.finish(this.wave == 0 ? RaidEventCallbacks.Outcome.STOPPED : RaidEventCallbacks.Outcome.DEFEAT);
                return;
            }
        }
        if (!(++this.activeTicks < (long)this.definition.getTiming().getTimeoutTicks() || this.definition.getScriptRules() != null && this.definition.getScriptRules().waves().values().stream().anyMatch(rule -> rule.cycles == 0))) {
            this.finish(RaidEventCallbacks.Outcome.STOPPED);
            return;
        }
        if (this.waveOpen) {
            this.waveTimes.put(this.displayedWave(), this.waveTimes.getOrDefault(this.displayedWave(), 0L) + 1L);
        }
        this.lifecycle(RaidEventCallbacks.Lifecycle.TICK);
        if (!this.isOngoing()) {
            return;
        }
        RaidEventCallbacks.Outcome requested = Objects.requireNonNull(this.definition.getCallbacks().getOutcome(this.context()), "callback outcome");
        if (!this.isOngoing()) {
            return;
        }
        if (requested != RaidEventCallbacks.Outcome.CONTINUE) {
            this.finish(requested);
            return;
        }
        if (this.waveOpen && this.members.isEmpty()) {
            this.closeWave(false);
            return;
        }
        if (!this.waveOpen) {
            if (this.hasMoreWaves()) {
                if (this.cooldown > 0) {
                    if (this.spawnPosition != null && (!FFDRaidManager.isTicking(this.world(), this.spawnPosition) || this.builtIn && !RaidWaveSpawner.validVillagePosition(this, this.spawnPosition))) {
                        this.spawnPosition = null;
                    }
                    if (this.spawnPosition == null && this.cooldown % 5 == 0) {
                        this.spawnPosition = RaidWaveSpawner.findPosition(this, 8);
                    }
                    --this.cooldown;
                    this.updateBossProgress();
                }
                if (this.cooldown == 0) {
                    BlockPos position = this.spawnPosition;
                    for (int attempt = 0; position == null && attempt < 6; ++attempt) {
                        position = RaidWaveSpawner.findPosition(this, 20);
                    }
                    if (position == null) {
                        this.finish(RaidEventCallbacks.Outcome.STOPPED);
                    } else {
                        this.spawn(position);
                    }
                }
            } else if (this.wave > 0 && this.members.isEmpty()) {
                if (this.victoryTicks < this.definition.getTiming().getVictoryDelayTicks()) {
                    ++this.victoryTicks;
                } else {
                    this.finish(RaidEventCallbacks.Outcome.VICTORY);
                    return;
                }
            }
        }
        if (this.activeTicks % 20L == 0L) {
            this.updateBoss();
        }
        this.manager.func_76185_a();
    }

    int cooldown() {
        return this.cooldown;
    }

    private boolean hasMoreWaves() {
        return this.repeatPending || this.wave < this.waveNumbers().size();
    }

    /*
     * WARNING - void declaration
     */
    private void spawn(BlockPos position) {
        int base = this.definition.getWaves(this.difficulty).size();
        int nextIndex = this.repeatPending ? this.wave : this.wave + 1;
        int number = this.waveNumbers().get(nextIndex - 1);
        RaidScriptRules rules = this.definition.getScriptRules();
        RaidScriptRules.WaveRule rule = rules == null ? null : rules.rule(number);
        List<RaidEventDefinition.Participant> original = Collections.emptyList();
        if (rules == null || !rules.replacesWaves()) {
            if (number <= base) {
                original = this.defaultWaves ? RaidDefaults.wave(this.difficulty, number, false, this.world().field_73012_v).getParticipants() : this.definition.getWaves(this.difficulty).get(number - 1).getParticipants();
            } else if (number - base <= this.definition.getBonusWaves(this.difficulty).size()) {
                original = this.defaultWaves ? RaidDefaults.wave(this.difficulty, number, true, this.world().field_73012_v).getParticipants() : this.definition.getBonusWaves(this.difficulty).get(number - base - 1).getParticipants();
            }
        }
        List<RaidEventDefinition.Participant> participants = rule == null ? original : rule.draw(this.world().field_73012_v, original, 1024 - this.members.size());
        int budget = 1024 - this.members.size();
        ArrayList<RaidEventDefinition.Participant> limited = new ArrayList<RaidEventDefinition.Participant>();
        for (RaidEventDefinition.Participant participant : participants) {
            RaidEventDefinition.Participant participant2 = new RaidEventDefinition.Participant(participant.getEntity(), 1, participant.isLeader(), participant.getNbt(), participant.getPassengers());
            int n = new RaidEventDefinition.Wave(Collections.singletonList(participant2)).getEntityCount();
            int count = Math.min(participant.getCount(), budget / n);
            if (count <= 0) continue;
            limited.add(count == participant.getCount() ? participant : new RaidEventDefinition.Participant(participant.getEntity(), count, participant.isLeader(), participant.getNbt(), participant.getPassengers()));
            budget -= count * n;
        }
        participants = limited;
        List<Object> spawned = Collections.emptyList();
        if (!participants.isEmpty()) {
            Iterator<Object> selected = new RaidEventDefinition.Wave(participants);
            boolean bl = false;
            while (true) {
                try {
                    spawned = RaidWaveSpawner.spawn(this, (RaidEventDefinition.Wave)((Object)selected), position);
                }
                catch (RaidWaveSpawner.ObstructedSpawn | RaidWaveSpawner.RejectedSpawn illegalStateException) {
                    void var13_16;
                    BlockPos alternative;
                    BlockPos blockPos = alternative = var13_16 < 5 ? RaidWaveSpawner.findPosition(this, 20) : null;
                    if (alternative == null) {
                        this.cooldown = 20;
                        this.spawnPosition = null;
                        if (++this.spawnRetries == 1 || this.spawnRetries % 10 == 0) {
                            FFDRaidManager.LOGGER.warn("Retrying raid wave {} / {} / {}: {}", (Object)this.definition.getId(), (Object)this.id, (Object)number, (Object)illegalStateException.getMessage());
                        }
                        this.manager.func_76185_a();
                        return;
                    }
                    position = alternative;
                    ++var13_16;
                    continue;
                }
                break;
            }
        }
        this.spawnRetries = 0;
        this.waveIteration = this.repeatPending ? ++this.waveIteration : 1;
        this.repeatPending = false;
        this.wave = nextIndex;
        this.totalHealth = 0.0f;
        for (Member member : this.members.values()) {
            this.totalHealth += member.health;
        }
        this.waveOpen = true;
        this.spawnPosition = null;
        try {
            for (RaidWaveSpawner.Spawned spawned2 : spawned) {
                this.register(spawned2.entity, spawned2.leader, false);
            }
            for (RaidWaveSpawner.Spawned spawned3 : spawned) {
                this.announce(spawned3.entity);
            }
        }
        catch (RuntimeException exception) {
            for (RaidWaveSpawner.Spawned spawned4 : spawned) {
                this.remove(spawned4.entity.func_110124_au(), true);
                spawned4.entity.func_70106_y();
                this.world().func_72900_e((Entity)spawned4.entity);
            }
            throw exception;
        }
        if (!this.isOngoing()) {
            return;
        }
        RaidWaveSpawner.horn(this, position);
        this.lifecycle(RaidEventCallbacks.Lifecycle.WAVE_START);
        this.scriptEvent("wave_start");
        this.updateBoss();
    }

    boolean add(EntityLiving entity, boolean leader) {
        if (this.members.size() >= 1024 || this.manager.owns(entity.func_110124_au())) {
            return false;
        }
        this.register(entity, leader && !this.hasLeader(this.wave), true);
        return true;
    }

    private void register(EntityLiving entity, boolean leader, boolean announce) {
        if (this.manager.owns(entity.func_110124_au())) {
            throw new IllegalArgumentException("Duplicate raid participant " + entity.func_110124_au());
        }
        Member member = new Member(entity.func_110124_au(), this.wave, leader, entity.func_180425_c(), entity.func_110143_aJ());
        this.members.put(member.id, member);
        this.manager.index(this, member.id);
        this.totalHealth += member.health;
        this.bind(entity);
        if (announce) {
            this.announce(entity);
        }
    }

    void bind(EntityLiving entity) {
        Member member = this.members.get(entity.func_110124_au());
        if (member == null) {
            return;
        }
        member.position = entity.func_180425_c().func_185334_h();
        member.health = entity.func_110143_aJ();
        member.missingTicks = 0;
        NBTTagCompound tag = new NBTTagCompound();
        tag.func_186854_a("Instance", this.id);
        tag.func_74768_a("Wave", member.wave);
        tag.func_74757_a("Leader", member.leader);
        entity.getEntityData().func_74782_a("farmers_future_delight:raid_member", (NBTBase)tag);
        if (member.leader) {
            FFDRaidCaptains.setLeader(entity, true);
        }
        RaidParticipantAI.install(entity, this);
    }

    private void announce(EntityLiving entity) {
        Member member = this.members.get(entity.func_110124_au());
        if (member != null) {
            MinecraftForge.EVENT_BUS.post((Event)new RaidParticipantEvent(entity, this.context(), member.leader));
        }
    }

    boolean hasLeader(int group) {
        for (Member member : this.members.values()) {
            if (member.wave != group || !member.leader) continue;
            return true;
        }
        return false;
    }

    boolean canSucceed(EntityLiving entity) {
        Member member = this.members.get(entity.func_110124_au());
        return this.isOngoing() && member != null && !member.leader && !this.hasLeader(member.wave) && FFDRaidCaptains.canLead((EntityLivingBase)entity);
    }

    void succeed(EntityLiving entity) {
        if (!this.canSucceed(entity)) {
            return;
        }
        try {
            Member member = this.members.get(entity.func_110124_au());
            member.leader = true;
            this.bind(entity);
            this.announce(entity);
            this.manager.func_76185_a();
        }
        catch (RuntimeException exception) {
            this.fail(exception);
        }
    }

    void recordDeath(UUID entity, @Nullable UUID player) {
        Member member = this.members.get(entity);
        if (member != null) {
            member.deathObserved = true;
            member.killer = player;
            this.manager.func_76185_a();
        }
    }

    private void refreshMembers() {
        for (Member member : new ArrayList<Member>(this.members.values())) {
            Entity loaded = this.world().func_175733_a(member.id);
            if (loaded instanceof EntityLiving) {
                EntityLiving entity = (EntityLiving)loaded;
                if (!entity.func_70089_S()) {
                    if (member.killer != null) {
                        this.heroes.add(member.killer);
                    }
                    this.remove(member.id, false);
                    continue;
                }
                member.deathObserved = false;
                member.killer = null;
                if (!entity.getEntityData().func_74775_l("farmers_future_delight:raid_member").func_186855_b("Instance")) {
                    this.bind(entity);
                }
                member.position = entity.func_180425_c().func_185334_h();
                member.health = entity.func_110143_aJ();
                member.missingTicks = 0;
                double radius = this.definition.getRadius() + 16.0;
                RaidScriptRules rules = this.definition.getScriptRules();
                if (entity.field_71093_bK != this.world().field_73011_w.getDimension() || (rules == null || !rules.hasGeometry() && !rules.followsPlayer()) && member.position.func_177951_i((Vec3i)this.center) >= radius * radius) {
                    this.remove(member.id, true);
                    continue;
                }
                if (!this.builtIn || this.activeTicks % 20L != 0L || entity.field_70173_aa <= 600 || entity.func_70654_ax() <= 2400 || RaidVillages.isVillage(this.world(), member.position) || ++member.outsideChecks < 30) continue;
                this.remove(member.id, true);
                continue;
            }
            if (member.deathObserved) {
                if (member.killer != null) {
                    this.heroes.add(member.killer);
                }
                this.remove(member.id, false);
                continue;
            }
            if (FFDRaidManager.isTicking(this.world(), member.position)) {
                if (++member.missingTicks < 100) continue;
                FFDRaidManager.LOGGER.warn("Removing unresolved raid participant {} / {} after loaded-chunk grace period", (Object)this.id, (Object)member.id);
                this.remove(member.id, true);
                continue;
            }
            member.missingTicks = 0;
        }
    }

    private void remove(UUID entityId, boolean subtractHealth) {
        Member member = this.members.remove(entityId);
        if (member == null) {
            return;
        }
        if (subtractHealth) {
            this.totalHealth = Math.max(0.0f, this.totalHealth - member.health);
        }
        this.manager.unindex(entityId);
        Entity loaded = this.world().func_175733_a(entityId);
        if (loaded instanceof EntityLiving) {
            EntityLiving entity = (EntityLiving)loaded;
            entity.getEntityData().func_82580_o("farmers_future_delight:raid_member");
            RaidParticipantAI.remove(entity);
        }
    }

    private void relocate() {
        BlockPos closest = null;
        double distance = Double.MAX_VALUE;
        for (BlockPos occupied : RaidVillages.occupied(this.world(), this.center, 2)) {
            BlockPos candidate = new BlockPos((occupied.func_177958_n() >> 4) * 16 + 8, (occupied.func_177956_o() >> 4) * 16 + 8, (occupied.func_177952_p() >> 4) * 16 + 8);
            double candidateDistance = candidate.func_177951_i((Vec3i)this.center);
            if (!(candidateDistance < distance) || !this.world().func_175667_e(candidate) || !RaidVillages.isVillage(this.world(), candidate)) continue;
            closest = candidate;
            distance = candidateDistance;
        }
        if (closest != null) {
            this.center = closest;
            this.biome = Objects.requireNonNull(this.world().func_180494_b(this.center).getRegistryName());
            this.spawnPosition = null;
            this.manager.func_76185_a();
        }
    }

    void finish(RaidEventCallbacks.Outcome result) {
        if (!this.isOngoing() || result == RaidEventCallbacks.Outcome.CONTINUE) {
            return;
        }
        this.outcome = result;
        this.manager.func_76185_a();
        this.scriptEvent("result");
        if (!this.finishFired) {
            this.finishFired = true;
            this.lifecycle(RaidEventCallbacks.Lifecycle.FINISH);
        }
        if (result == RaidEventCallbacks.Outcome.STOPPED) {
            this.retire();
        } else {
            this.deliverRewards();
            this.updateBoss();
        }
    }

    private void deliverRewards() {
        if (this.outcome != RaidEventCallbacks.Outcome.VICTORY && this.outcome != RaidEventCallbacks.Outcome.DEFEAT) {
            return;
        }
        if (!this.dataRewardsAttempted) {
            this.deliverDataRewards();
            this.dataRewardsAttempted = true;
            this.manager.func_76185_a();
        }
        if (!this.rewardCallbackAttempted) {
            this.rewardCallbackAttempted = true;
            this.manager.func_76185_a();
            this.definition.getCallbacks().onReward(this.context(), this.outcome);
        }
    }

    private void deliverDataRewards() {
        List<RaidEventDefinition.Reward> rewards = this.outcome == RaidEventCallbacks.Outcome.VICTORY ? this.definition.getVictoryRewards() : this.definition.getDefeatRewards();
        for (int index = 0; index < rewards.size(); ++index) {
            RaidEventDefinition.Reward reward = rewards.get(index);
            List<UUID> recipients = reward.getRecipient() == RaidEventDefinition.Reward.Recipient.HEROES ? new ArrayList<UUID>(this.heroes) : (this.triggerPlayer == null ? Collections.emptyList() : Collections.singletonList(this.triggerPlayer));
            for (UUID recipient : recipients) {
                Entity loaded = this.world().func_175733_a(recipient);
                if (!(loaded instanceof EntityPlayerMP) || !loaded.func_70089_S() || ((EntityPlayerMP)loaded).func_175149_v()) continue;
                EntityPlayerMP player = (EntityPlayerMP)loaded;
                this.attemptReward(index + ":" + recipient, () -> this.give(player, reward));
            }
        }
        if (this.builtIn && this.outcome == RaidEventCallbacks.Outcome.VICTORY) {
            for (UUID recipient : new ArrayList<UUID>(this.heroes)) {
                Entity loaded = this.world().func_175733_a(recipient);
                if (!(loaded instanceof EntityPlayerMP) || !loaded.func_70089_S() || ((EntityPlayerMP)loaded).func_175149_v()) continue;
                EntityPlayerMP player = (EntityPlayerMP)loaded;
                this.attemptReward("hero:" + recipient, () -> {
                    player.func_70690_d(new PotionEffect(FFDRaidContent.HERO_OF_THE_VILLAGE, 48000, Math.max(0, this.omenLevel - 1), false, false));
                    FFDAdvancements.HERO_OF_THE_VILLAGE.trigger(player);
                });
            }
        }
    }

    private void attemptReward(String key, Runnable action) {
        if (!this.rewardsAttempted.add(key)) {
            return;
        }
        this.manager.func_76185_a();
        try {
            action.run();
        }
        catch (RuntimeException exception) {
            FFDRaidManager.LOGGER.error("Raid reward failed; attempt retained for {} / {} / {}", (Object)this.definition.getId(), (Object)this.id, (Object)key, (Object)exception);
        }
    }

    private void give(EntityPlayerMP player, RaidEventDefinition.Reward reward) {
        switch (reward.getType()) {
            case ITEM: {
                int count;
                Item item = (Item)Objects.requireNonNull(ForgeRegistries.ITEMS.getValue(reward.getId()), "reward item");
                for (int remaining = reward.getAmount(); remaining > 0; remaining -= count) {
                    ItemStack stack = new ItemStack(item, 1, reward.getMetadata());
                    stack.func_77982_d(reward.getNbt());
                    count = Math.min(remaining, stack.func_77976_d());
                    if (count <= 0) {
                        throw new IllegalArgumentException("Invalid reward stack limit");
                    }
                    stack.func_190920_e(count);
                    RaidInstance.giveStack(player, stack);
                }
                break;
            }
            case LOOT_TABLE: {
                LootTable table = this.world().func_184146_ak().func_186521_a(reward.getId());
                if (table == LootTable.field_186464_a) {
                    throw new IllegalArgumentException("Missing or invalid reward loot table " + reward.getId());
                }
                LootContext loot = new LootContext.Builder(this.world()).func_186469_a(player.func_184817_da()).func_186472_a((Entity)player).func_186470_a((EntityPlayer)player).func_186471_a();
                for (int roll = 0; roll < reward.getAmount(); ++roll) {
                    for (ItemStack stack : table.func_186462_a(this.world().field_73012_v, loot)) {
                        RaidInstance.giveStack(player, stack);
                    }
                }
                break;
            }
            case EFFECT: {
                Potion potion = (Potion)Objects.requireNonNull(ForgeRegistries.POTIONS.getValue(reward.getId()), "reward effect");
                player.func_70690_d(new PotionEffect(potion, reward.getDuration(), reward.getAmplifier()));
                break;
            }
            case EXPERIENCE: {
                player.func_71023_q(reward.getAmount());
                break;
            }
            default: {
                throw new IllegalArgumentException("Unsupported raid reward " + (Object)((Object)reward.getType()));
            }
        }
        player.field_71069_bz.func_75142_b();
    }

    private static void giveStack(EntityPlayerMP player, ItemStack source) {
        ItemStack remaining = source.func_77946_l();
        while (!remaining.func_190926_b()) {
            int count = Math.min(remaining.func_190916_E(), remaining.func_77976_d());
            if (count <= 0) {
                throw new IllegalArgumentException("Invalid loot stack limit");
            }
            ItemStack stack = remaining.func_77979_a(count);
            player.field_71071_by.func_70441_a(stack);
            if (stack.func_190926_b()) continue;
            player.func_71019_a(stack, false);
        }
    }

    private void updateBoss() {
        HashSet<EntityPlayerMP> viewers = new HashSet<EntityPlayerMP>();
        if (this.definition.getBossBar().isEnabled()) {
            for (EntityPlayerMP player2 : this.world().func_175661_b(EntityPlayerMP.class, player -> player.func_70089_S())) {
                if (this.manager.nearby(player2.func_180425_c(), null, true) != this) continue;
                viewers.add(player2);
            }
        }
        for (EntityPlayerMP player2 : new ArrayList<EntityPlayerMP>(this.boss.getPlayers())) {
            if (viewers.contains(player2)) continue;
            this.boss.removePlayer(player2);
        }
        for (EntityPlayerMP player2 : viewers) {
            this.boss.addPlayer(player2);
        }
        this.updateBossProgress();
    }

    private void updateBossProgress() {
        float progress;
        if (this.outcome == RaidEventCallbacks.Outcome.VICTORY || this.outcome == RaidEventCallbacks.Outcome.DEFEAT) {
            progress = this.outcome == RaidEventCallbacks.Outcome.VICTORY ? 0.0f : this.healthProgress();
        } else if (this.isPreparing()) {
            int duration = this.wave == 0 ? this.definition.getTiming().getPreparationTicks() : this.waveDelay();
            progress = duration == 0 ? 1.0f : 1.0f - (float)this.cooldown / (float)duration;
        } else {
            progress = this.healthProgress();
        }
        this.boss.setName(this::bossTitle);
        this.boss.setPercent(MathHelper.func_76131_a((float)progress, (float)0.0f, (float)1.0f));
    }

    private ITextComponent bossTitle(String language) {
        TextComponentTranslation title;
        if (this.outcome == RaidEventCallbacks.Outcome.VICTORY || this.outcome == RaidEventCallbacks.Outcome.DEFEAT) {
            return new TextComponentTranslation(this.outcome == RaidEventCallbacks.Outcome.VICTORY ? this.definition.getBossBar().getVictoryTitle() : this.definition.getBossBar().getDefeatTitle(), new Object[0]);
        }
        RaidScriptRules rules = this.definition.getScriptRules();
        Object object = title = rules == null ? new TextComponentTranslation(this.definition.getBossBar().getTitle(), new Object[0]) : rules.displayName(language, this.definition.getBossBar().getTitle());
        if (!this.isPreparing() && !this.members.isEmpty() && this.members.size() <= 2) {
            title.func_150257_a((ITextComponent)new TextComponentString(" - ")).func_150257_a((ITextComponent)new TextComponentTranslation("event.minecraft.raid.raiders_remaining", new Object[]{this.members.size()}));
        }
        return title;
    }

    private float healthProgress() {
        float health = 0.0f;
        for (Member member : this.members.values()) {
            health += member.health;
        }
        return this.totalHealth <= 0.0f ? 0.0f : MathHelper.func_76131_a((float)(health / this.totalHealth), (float)0.0f, (float)1.0f);
    }

    void hide() {
        this.boss.setVisible(false);
        for (EntityPlayerMP player : new ArrayList<EntityPlayerMP>(this.boss.getPlayers())) {
            this.boss.removePlayer(player);
        }
    }

    private void retire() {
        this.retired = true;
        this.hide();
        this.manager.func_76185_a();
    }

    void cleanup() {
        for (UUID member : new ArrayList<UUID>(this.members.keySet())) {
            this.remove(member, false);
        }
        this.manager.func_76185_a();
    }

    void fail(RuntimeException exception) {
        FFDRaidManager.LOGGER.error("Stopped faulting raid {} / {}", (Object)this.definition.getId(), (Object)this.id, (Object)exception);
        this.outcome = RaidEventCallbacks.Outcome.STOPPED;
        this.finishFired = true;
        this.retire();
    }

    NBTTagCompound write() {
        NBTTagCompound tag = new NBTTagCompound();
        tag.func_186854_a("Id", this.id);
        tag.func_74778_a("Definition", this.definitionJson);
        tag.func_74778_a("Trigger", this.triggerType.toString());
        if (this.triggerPlayer != null) {
            tag.func_186854_a("Player", this.triggerPlayer);
        }
        tag.func_74772_a("Center", this.center.func_177986_g());
        tag.func_74778_a("Biome", this.biome.toString());
        tag.func_74778_a("Difficulty", this.difficulty.name());
        tag.func_74757_a("DefaultWaves", this.defaultWaves);
        tag.func_74768_a("Omen", this.omenLevel);
        tag.func_74768_a("Wave", this.wave);
        tag.func_74768_a("WaveIteration", this.waveIteration);
        tag.func_74757_a("RepeatPending", this.repeatPending);
        if (this.centerPlayer != null) {
            tag.func_186854_a("CenterPlayer", this.centerPlayer);
        }
        NBTTagList elapsed = new NBTTagList();
        for (Map.Entry<Integer, Long> entry : this.waveTimes.entrySet()) {
            NBTTagCompound nBTTagCompound = new NBTTagCompound();
            nBTTagCompound.func_74768_a("Wave", entry.getKey().intValue());
            nBTTagCompound.func_74772_a("Ticks", entry.getValue().longValue());
            elapsed.func_74742_a((NBTBase)nBTTagCompound);
        }
        tag.func_74782_a("WaveTimes", (NBTBase)elapsed);
        NBTTagList entered = new NBTTagList();
        for (UUID uUID : this.enteredPlayers) {
            entered.func_74742_a((NBTBase)new NBTTagString(uUID.toString()));
        }
        tag.func_74782_a("EnteredPlayers", (NBTBase)entered);
        tag.func_74778_a("Outcome", this.outcome.name());
        tag.func_74772_a("ActiveTicks", this.activeTicks);
        tag.func_74768_a("Cooldown", this.cooldown);
        tag.func_74768_a("VictoryTicks", this.victoryTicks);
        tag.func_74768_a("CelebrationTicks", this.celebrationTicks);
        tag.func_74776_a("TotalHealth", this.totalHealth);
        tag.func_74757_a("WaveOpen", this.waveOpen);
        tag.func_74757_a("FinishFired", this.finishFired);
        tag.func_74757_a("DataRewardsAttempted", this.dataRewardsAttempted);
        tag.func_74757_a("RewardCallbackAttempted", this.rewardCallbackAttempted);
        NBTTagList nBTTagList = new NBTTagList();
        for (Member member : this.members.values()) {
            Entity entity = this.world().func_175733_a(member.id);
            if (entity instanceof EntityLiving) {
                member.position = entity.func_180425_c().func_185334_h();
                member.health = ((EntityLiving)entity).func_110143_aJ();
            }
            nBTTagList.func_74742_a((NBTBase)member.write());
        }
        tag.func_74782_a("Members", (NBTBase)nBTTagList);
        NBTTagList nBTTagList2 = new NBTTagList();
        for (UUID hero : this.heroes) {
            nBTTagList2.func_74742_a((NBTBase)new NBTTagString(hero.toString()));
        }
        tag.func_74782_a("Heroes", (NBTBase)nBTTagList2);
        NBTTagList nBTTagList3 = new NBTTagList();
        for (String reward : this.rewardsAttempted) {
            nBTTagList3.func_74742_a((NBTBase)new NBTTagString(reward));
        }
        tag.func_74782_a("RewardsAttempted", (NBTBase)nBTTagList3);
        return tag;
    }

    static RaidInstance read(FFDRaidManager manager, NBTTagCompound tag) {
        EnumDifficulty difficulty;
        if (!tag.func_186855_b("Id")) {
            throw new IllegalArgumentException("Missing saved raid UUID");
        }
        RaidEventDefinition saved = RaidEventConfiguration.parseDefinition(tag.func_74779_i("Definition"));
        RaidEventDefinition current = RaidEventRegistry.get(saved.getId());
        if (current == null) {
            throw new IllegalArgumentException("Missing saved raid definition " + saved.getId());
        }
        RaidEventDefinition definition = saved.toBuilder().callbacks(current.getCallbacks()).build();
        if (definition.getWaves(difficulty = EnumDifficulty.valueOf((String)tag.func_74779_i("Difficulty"))).isEmpty()) {
            throw new IllegalArgumentException("Missing saved raid difficulty");
        }
        boolean defaultWaves = tag.func_74767_n("DefaultWaves");
        if (defaultWaves && !RaidDefaults.ID.equals((Object)saved.getId())) {
            throw new IllegalArgumentException("Invalid built-in raid wave snapshot");
        }
        int omen = tag.func_74762_e("Omen");
        boolean builtIn = RaidDefaults.ID.equals((Object)saved.getId());
        if (omen < 0 || omen > 255 || builtIn && (omen < 1 || omen > 5)) {
            throw new IllegalArgumentException("Invalid saved omen");
        }
        RaidInstance instance = new RaidInstance(manager, tag.func_186857_a("Id"), definition, RaidEventDefinition.identifier(tag.func_74779_i("Trigger")), BlockPos.func_177969_a((long)tag.func_74763_f("Center")), tag.func_186855_b("Player") ? tag.func_186857_a("Player") : null, omen, difficulty, defaultWaves, RaidEventDefinition.identifier(tag.func_74779_i("Biome")));
        instance.wave = tag.func_74762_e("Wave");
        instance.waveIteration = tag.func_74764_b("WaveIteration") ? tag.func_74762_e("WaveIteration") : 1;
        instance.repeatPending = tag.func_74767_n("RepeatPending");
        instance.centerPlayer = tag.func_186855_b("CenterPlayer") ? tag.func_186857_a("CenterPlayer") : null;
        NBTTagList elapsed = tag.func_150295_c("WaveTimes", 10);
        for (int index = 0; index < elapsed.func_74745_c(); ++index) {
            NBTTagCompound value = elapsed.func_150305_b(index);
            if (value.func_74762_e("Wave") <= 0 || value.func_74763_f("Ticks") < 0L) {
                throw new IllegalArgumentException("Invalid wave timer");
            }
            instance.waveTimes.put(value.func_74762_e("Wave"), value.func_74763_f("Ticks"));
        }
        NBTTagList entered = tag.func_150295_c("EnteredPlayers", 8);
        for (int index = 0; index < entered.func_74745_c(); ++index) {
            instance.enteredPlayers.add(UUID.fromString(entered.func_150307_f(index)));
        }
        instance.outcome = RaidEventCallbacks.Outcome.valueOf(tag.func_74779_i("Outcome"));
        instance.activeTicks = tag.func_74763_f("ActiveTicks");
        instance.cooldown = tag.func_74762_e("Cooldown");
        instance.victoryTicks = tag.func_74762_e("VictoryTicks");
        instance.celebrationTicks = tag.func_74762_e("CelebrationTicks");
        instance.totalHealth = tag.func_74760_g("TotalHealth");
        instance.waveOpen = tag.func_74767_n("WaveOpen");
        instance.finishFired = tag.func_74767_n("FinishFired");
        instance.dataRewardsAttempted = tag.func_74767_n("DataRewardsAttempted");
        instance.rewardCallbackAttempted = tag.func_74767_n("RewardCallbackAttempted");
        int maximum = instance.waveNumbers().size();
        if (instance.wave < 0 || instance.wave > maximum || instance.waveIteration < 0 || instance.activeTicks < 0L || instance.cooldown < 0 || instance.victoryTicks < 0 || instance.celebrationTicks < 0 || !Float.isFinite(instance.totalHealth) || instance.totalHealth < 0.0f || instance.outcome == RaidEventCallbacks.Outcome.STOPPED || instance.outcome != RaidEventCallbacks.Outcome.CONTINUE && !instance.finishFired) {
            throw new IllegalArgumentException("Invalid saved raid state");
        }
        NBTTagList members = tag.func_150295_c("Members", 10);
        if (members.func_74745_c() > 1024) {
            throw new IllegalArgumentException("Too many saved raid participants");
        }
        for (int index = 0; index < members.func_74745_c(); ++index) {
            Member member = Member.read(members.func_150305_b(index));
            if (member.wave >= 1 && member.wave <= instance.wave && instance.members.put(member.id, member) == null) continue;
            throw new IllegalArgumentException("Invalid saved raid participant");
        }
        NBTTagList heroes = tag.func_150295_c("Heroes", 8);
        for (int index = 0; index < heroes.func_74745_c(); ++index) {
            instance.heroes.add(UUID.fromString(heroes.func_150307_f(index)));
        }
        NBTTagList attempts = tag.func_150295_c("RewardsAttempted", 8);
        for (int index = 0; index < attempts.func_74745_c(); ++index) {
            instance.rewardsAttempted.add(attempts.func_150307_f(index));
        }
        instance.restorePending = true;
        return instance;
    }

    private static final class Member {
        final UUID id;
        final int wave;
        boolean leader;
        BlockPos position;
        float health;
        int outsideChecks;
        int missingTicks;
        boolean deathObserved;
        UUID killer;

        Member(UUID id, int wave, boolean leader, BlockPos position, float health) {
            this.id = id;
            this.wave = wave;
            this.leader = leader;
            this.position = position.func_185334_h();
            this.health = health;
        }

        NBTTagCompound write() {
            NBTTagCompound tag = new NBTTagCompound();
            tag.func_186854_a("Id", this.id);
            tag.func_74768_a("Wave", this.wave);
            tag.func_74757_a("Leader", this.leader);
            tag.func_74772_a("Position", this.position.func_177986_g());
            tag.func_74776_a("Health", this.health);
            tag.func_74768_a("OutsideChecks", this.outsideChecks);
            tag.func_74768_a("MissingTicks", this.missingTicks);
            tag.func_74757_a("DeathObserved", this.deathObserved);
            if (this.killer != null) {
                tag.func_186854_a("Killer", this.killer);
            }
            return tag;
        }

        static Member read(NBTTagCompound tag) {
            if (!tag.func_186855_b("Id")) {
                throw new IllegalArgumentException("Missing participant UUID");
            }
            Member member = new Member(tag.func_186857_a("Id"), tag.func_74762_e("Wave"), tag.func_74767_n("Leader"), BlockPos.func_177969_a((long)tag.func_74763_f("Position")), tag.func_74760_g("Health"));
            member.outsideChecks = tag.func_74762_e("OutsideChecks");
            member.missingTicks = tag.func_74762_e("MissingTicks");
            member.deathObserved = tag.func_74767_n("DeathObserved");
            UUID uUID = member.killer = tag.func_186855_b("Killer") ? tag.func_186857_a("Killer") : null;
            if (!Float.isFinite(member.health) || member.health < 0.0f || member.outsideChecks < 0 || member.missingTicks < 0) {
                throw new IllegalArgumentException("Invalid saved participant counters");
            }
            member.missingTicks = 0;
            return member;
        }
    }
}

