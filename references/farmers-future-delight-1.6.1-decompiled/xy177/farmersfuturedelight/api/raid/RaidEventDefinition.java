/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.BossInfo$Color
 *  net.minecraft.world.BossInfo$Overlay
 *  net.minecraft.world.EnumDifficulty
 */
package xy177.farmersfuturedelight.api.raid;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.BossInfo;
import net.minecraft.world.EnumDifficulty;
import xy177.farmersfuturedelight.api.raid.RaidEventCallbacks;
import xy177.farmersfuturedelight.api.raid.RaidEventContext;
import xy177.farmersfuturedelight.api.raid.RaidScriptRules;

public final class RaidEventDefinition {
    public static final int MAX_WAVES = 64;
    public static final int MAX_ENTITIES_PER_WAVE = 1024;
    public static final int MAX_PASSENGER_DEPTH = 16;
    private static final Pattern IDENTIFIER = Pattern.compile("[a-z0-9_.-]+:[a-z0-9/._-]+");
    private final ResourceLocation id;
    private final Trigger trigger;
    private final Map<EnumDifficulty, List<Wave>> waves;
    private final Map<EnumDifficulty, List<Wave>> bonusWaves;
    private final int bonusOmenLevel;
    private final double radius;
    private final Timing timing;
    private final BossBar bossBar;
    private final List<Reward> victoryRewards;
    private final List<Reward> defeatRewards;
    private final RaidEventCallbacks callbacks;
    private final RaidScriptRules scriptRules;

    private RaidEventDefinition(Builder builder) {
        this.id = RaidEventDefinition.identifier(builder.id);
        this.trigger = Objects.requireNonNull(builder.trigger, "trigger");
        this.waves = RaidEventDefinition.copyWaves(builder.waves);
        this.bonusWaves = RaidEventDefinition.copyWaves(builder.bonusWaves);
        if (this.waves.isEmpty()) {
            throw new IllegalArgumentException("At least one difficulty needs waves");
        }
        this.bonusOmenLevel = RaidEventDefinition.range(builder.bonusOmenLevel, 0, 255, "bonusOmenLevel");
        if (this.bonusWaves.isEmpty() != (this.bonusOmenLevel == 0)) {
            throw new IllegalArgumentException("Bonus waves require a positive bonusOmenLevel; otherwise use zero");
        }
        for (EnumDifficulty difficulty : this.bonusWaves.keySet()) {
            if (!this.waves.containsKey(difficulty)) {
                throw new IllegalArgumentException("Bonus waves need base waves");
            }
            if (this.waves.get(difficulty).size() + this.bonusWaves.get(difficulty).size() <= 64) continue;
            throw new IllegalArgumentException("Too many combined waves");
        }
        if (!Double.isFinite(builder.radius) || builder.radius <= 0.0 || builder.radius > 512.0) {
            throw new IllegalArgumentException("radius must be finite and in (0,512]");
        }
        this.radius = builder.radius;
        this.timing = Objects.requireNonNull(builder.timing, "timing");
        this.bossBar = Objects.requireNonNull(builder.bossBar, "bossBar");
        this.victoryRewards = RaidEventDefinition.immutableList(builder.victoryRewards);
        this.defeatRewards = RaidEventDefinition.immutableList(builder.defeatRewards);
        this.callbacks = Objects.requireNonNull(builder.callbacks, "callbacks");
        this.scriptRules = builder.scriptRules;
    }

    public static ResourceLocation identifier(String value) {
        if (value == null || value.length() > 256 || !IDENTIFIER.matcher(value).matches()) {
            throw new IllegalArgumentException("Expected an explicit lowercase namespace:path: " + value);
        }
        return new ResourceLocation(value);
    }

    public static ResourceLocation identifier(ResourceLocation value) {
        return RaidEventDefinition.identifier(Objects.requireNonNull(value, "identifier").toString());
    }

    public static Builder builder(ResourceLocation id) {
        return new Builder(id);
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    public ResourceLocation getId() {
        return this.id;
    }

    public Trigger getTrigger() {
        return this.trigger;
    }

    public Map<EnumDifficulty, List<Wave>> getWaves() {
        return this.waves;
    }

    public Map<EnumDifficulty, List<Wave>> getBonusWaves() {
        return this.bonusWaves;
    }

    public int getBonusOmenLevel() {
        return this.bonusOmenLevel;
    }

    public double getRadius() {
        return this.radius;
    }

    public Timing getTiming() {
        return this.timing;
    }

    public BossBar getBossBar() {
        return this.bossBar;
    }

    public List<Reward> getVictoryRewards() {
        return this.victoryRewards;
    }

    public List<Reward> getDefeatRewards() {
        return this.defeatRewards;
    }

    public RaidEventCallbacks getCallbacks() {
        return this.callbacks;
    }

    public RaidScriptRules getScriptRules() {
        return this.scriptRules;
    }

    public List<Wave> getWaves(EnumDifficulty difficulty) {
        List<Wave> result = this.waves.get(difficulty);
        return result == null ? Collections.emptyList() : result;
    }

    public List<Wave> getBonusWaves(EnumDifficulty difficulty) {
        List<Wave> result = this.bonusWaves.get(difficulty);
        return result == null ? Collections.emptyList() : result;
    }

    public boolean canTrigger(RaidEventContext context) {
        return this.id.equals((Object)context.getEventId()) && !this.getWaves(context.getDifficulty()).isEmpty() && this.trigger.matches(context) && this.callbacks.canTrigger(context);
    }

    private static Map<EnumDifficulty, List<Wave>> copyWaves(Map<EnumDifficulty, List<Wave>> source) {
        EnumMap result = new EnumMap(EnumDifficulty.class);
        for (Map.Entry<EnumDifficulty, List<Wave>> entry : source.entrySet()) {
            EnumDifficulty difficulty = Objects.requireNonNull(entry.getKey(), "difficulty");
            List value = RaidEventDefinition.immutableList((Collection)entry.getValue());
            if (difficulty == EnumDifficulty.PEACEFUL || value.isEmpty() || value.size() > 64) {
                throw new IllegalArgumentException("Expected 1-64 waves for a non-peaceful difficulty");
            }
            result.put(difficulty, value);
        }
        return Collections.unmodifiableMap(result);
    }

    private static <Value> List<Value> immutableList(Collection<? extends Value> values) {
        ArrayList<Value> copy = new ArrayList<Value>(Objects.requireNonNull(values, "values"));
        for (Object value : copy) {
            Objects.requireNonNull(value, "list member");
        }
        return Collections.unmodifiableList(copy);
    }

    private static int range(int value, int minimum, int maximum, String name) {
        if (value < minimum || value > maximum) {
            throw new IllegalArgumentException(name + " out of range");
        }
        return value;
    }

    private static String title(String value) {
        if (value == null || value.trim().isEmpty() || value.length() > 256) {
            throw new IllegalArgumentException("Expected a nonempty translation key of at most 256 characters");
        }
        return value;
    }

    public static final class Reward {
        private final Type type;
        private final Recipient recipient;
        private final ResourceLocation id;
        private final int amount;
        private final int metadata;
        private final int duration;
        private final int amplifier;
        private final NBTTagCompound nbt;

        private Reward(Type type, Recipient recipient, @Nullable ResourceLocation id, int amount, int metadata, int duration, int amplifier, NBTTagCompound nbt) {
            this.type = Objects.requireNonNull(type);
            this.recipient = Objects.requireNonNull(recipient);
            ResourceLocation resourceLocation = this.id = id == null ? null : RaidEventDefinition.identifier(id);
            if (type != Type.EXPERIENCE && id == null) {
                throw new IllegalArgumentException("Reward needs an id");
            }
            this.amount = RaidEventDefinition.range(amount, 1, type == Type.EXPERIENCE ? 1000000 : 1024, "reward amount");
            this.metadata = RaidEventDefinition.range(metadata, 0, Short.MAX_VALUE, "metadata");
            this.duration = RaidEventDefinition.range(duration, type == Type.EFFECT ? 1 : 0, Integer.MAX_VALUE, "duration");
            this.amplifier = RaidEventDefinition.range(amplifier, 0, 255, "amplifier");
            this.nbt = Objects.requireNonNull(nbt).func_74737_b();
        }

        public static Reward item(Recipient recipient, ResourceLocation id, int count, NBTTagCompound nbt) {
            return Reward.item(recipient, id, count, 0, nbt);
        }

        public static Reward item(Recipient recipient, ResourceLocation id, int count, int metadata, NBTTagCompound nbt) {
            return new Reward(Type.ITEM, recipient, id, count, metadata, 0, 0, nbt);
        }

        public static Reward lootTable(Recipient recipient, ResourceLocation id, int rolls) {
            return new Reward(Type.LOOT_TABLE, recipient, id, rolls, 0, 0, 0, new NBTTagCompound());
        }

        public static Reward effect(Recipient recipient, ResourceLocation id, int duration, int amplifier) {
            return new Reward(Type.EFFECT, recipient, id, 1, 0, duration, amplifier, new NBTTagCompound());
        }

        public static Reward experience(Recipient recipient, int amount) {
            return new Reward(Type.EXPERIENCE, recipient, null, amount, 0, 0, 0, new NBTTagCompound());
        }

        public Type getType() {
            return this.type;
        }

        public Recipient getRecipient() {
            return this.recipient;
        }

        @Nullable
        public ResourceLocation getId() {
            return this.id;
        }

        public int getAmount() {
            return this.amount;
        }

        public int getMetadata() {
            return this.metadata;
        }

        public int getDuration() {
            return this.duration;
        }

        public int getAmplifier() {
            return this.amplifier;
        }

        public NBTTagCompound getNbt() {
            return this.nbt.func_74737_b();
        }

        public static enum Recipient {
            HEROES,
            TRIGGER_PLAYER;

        }

        public static enum Type {
            ITEM,
            LOOT_TABLE,
            EFFECT,
            EXPERIENCE;

        }
    }

    public static final class BossBar {
        private final boolean enabled;
        private final String title;
        private final String victoryTitle;
        private final String defeatTitle;
        private final BossInfo.Color color;
        private final BossInfo.Overlay overlay;

        public BossBar(boolean enabled, String title, String victoryTitle, String defeatTitle, BossInfo.Color color, BossInfo.Overlay overlay) {
            this.enabled = enabled;
            this.title = RaidEventDefinition.title(title);
            this.victoryTitle = RaidEventDefinition.title(victoryTitle);
            this.defeatTitle = RaidEventDefinition.title(defeatTitle);
            this.color = Objects.requireNonNull(color, "color");
            this.overlay = Objects.requireNonNull(overlay, "overlay");
        }

        public boolean isEnabled() {
            return this.enabled;
        }

        public String getTitle() {
            return this.title;
        }

        public String getVictoryTitle() {
            return this.victoryTitle;
        }

        public String getDefeatTitle() {
            return this.defeatTitle;
        }

        public BossInfo.Color getColor() {
            return this.color;
        }

        public BossInfo.Overlay getOverlay() {
            return this.overlay;
        }
    }

    public static final class Timing {
        private final int preparationTicks;
        private final int waveDelayTicks;
        private final int victoryDelayTicks;
        private final int celebrationTicks;
        private final int timeoutTicks;

        public Timing(int preparationTicks, int waveDelayTicks, int victoryDelayTicks, int celebrationTicks, int timeoutTicks) {
            this.preparationTicks = RaidEventDefinition.range(preparationTicks, 0, Integer.MAX_VALUE, "preparationTicks");
            this.waveDelayTicks = RaidEventDefinition.range(waveDelayTicks, 0, Integer.MAX_VALUE, "waveDelayTicks");
            this.victoryDelayTicks = RaidEventDefinition.range(victoryDelayTicks, 0, Integer.MAX_VALUE, "victoryDelayTicks");
            this.celebrationTicks = RaidEventDefinition.range(celebrationTicks, 0, Integer.MAX_VALUE, "celebrationTicks");
            this.timeoutTicks = RaidEventDefinition.range(timeoutTicks, 1, Integer.MAX_VALUE, "timeoutTicks");
        }

        public int getPreparationTicks() {
            return this.preparationTicks;
        }

        public int getWaveDelayTicks() {
            return this.waveDelayTicks;
        }

        public int getVictoryDelayTicks() {
            return this.victoryDelayTicks;
        }

        public int getCelebrationTicks() {
            return this.celebrationTicks;
        }

        public int getTimeoutTicks() {
            return this.timeoutTicks;
        }
    }

    public static final class Participant {
        private final ResourceLocation entity;
        private final int count;
        private final boolean leader;
        private final NBTTagCompound nbt;
        private final List<Participant> passengers;

        public Participant(ResourceLocation entity, int count, boolean leader, NBTTagCompound nbt, Collection<Participant> passengers) {
            this.entity = RaidEventDefinition.identifier(entity);
            this.count = RaidEventDefinition.range(count, 1, 1024, "participant count");
            this.leader = leader;
            this.nbt = Objects.requireNonNull(nbt, "nbt").func_74737_b();
            for (String protectedKey : new String[]{"id", "Pos", "UUID", "UUIDMost", "UUIDLeast", "Passengers", "Riding", "Dimension"}) {
                if (!this.nbt.func_74764_b(protectedKey)) continue;
                throw new IllegalArgumentException("Participant NBT cannot override " + protectedKey);
            }
            this.passengers = RaidEventDefinition.immutableList(passengers);
            this.countTree(0, false);
        }

        private long countTree(int depth, boolean leadersOnly) {
            if (depth > 16) {
                throw new IllegalArgumentException("Passenger tree is too deep");
            }
            long total = leadersOnly ? (long)(this.leader ? 1 : 0) : 1L;
            for (Participant passenger : this.passengers) {
                if ((total += passenger.countTree(depth + 1, leadersOnly)) <= 1024L) continue;
                throw new IllegalArgumentException("Passenger tree is too large");
            }
            if ((total *= (long)this.count) > 1024L) {
                throw new IllegalArgumentException("Participant tree is too large");
            }
            return total;
        }

        public ResourceLocation getEntity() {
            return this.entity;
        }

        public int getCount() {
            return this.count;
        }

        public boolean isLeader() {
            return this.leader;
        }

        public NBTTagCompound getNbt() {
            return this.nbt.func_74737_b();
        }

        public List<Participant> getPassengers() {
            return this.passengers;
        }
    }

    public static final class Wave {
        private final List<Participant> participants;
        private final int entityCount;

        public Wave(Collection<Participant> participants) {
            this.participants = RaidEventDefinition.immutableList(participants);
            if (this.participants.isEmpty() || this.participants.size() > 1024) {
                throw new IllegalArgumentException("Expected a bounded, nonempty participant list");
            }
            long count = 0L;
            long leaders = 0L;
            for (Participant participant : this.participants) {
                count += participant.countTree(0, false);
                leaders += participant.countTree(0, true);
            }
            if (count > 1024L || leaders > 1L) {
                throw new IllegalArgumentException("Wave exceeds the entity limit or has multiple leaders");
            }
            this.entityCount = (int)count;
        }

        public List<Participant> getParticipants() {
            return this.participants;
        }

        public int getEntityCount() {
            return this.entityCount;
        }
    }

    public static final class Trigger {
        private final ResourceLocation type;
        private final Set<Integer> dimensions;
        private final Set<ResourceLocation> biomes;
        private final boolean requiresVillage;
        private final int minOmenLevel;
        private final int maxOmenLevel;

        public Trigger(ResourceLocation type, Collection<Integer> dimensions, Collection<ResourceLocation> biomes, boolean requiresVillage, int minOmenLevel, int maxOmenLevel) {
            this.type = RaidEventDefinition.identifier(type);
            LinkedHashSet<Integer> dimensionCopy = new LinkedHashSet<Integer>(Objects.requireNonNull(dimensions));
            for (Integer dimension : dimensionCopy) {
                Objects.requireNonNull(dimension, "dimension");
            }
            this.dimensions = Collections.unmodifiableSet(dimensionCopy);
            LinkedHashSet<ResourceLocation> biomeCopy = new LinkedHashSet<ResourceLocation>();
            for (ResourceLocation biome : biomes) {
                biomeCopy.add(RaidEventDefinition.identifier(biome));
            }
            this.biomes = Collections.unmodifiableSet(biomeCopy);
            this.requiresVillage = requiresVillage;
            this.minOmenLevel = RaidEventDefinition.range(minOmenLevel, 0, 255, "minOmenLevel");
            this.maxOmenLevel = RaidEventDefinition.range(maxOmenLevel, minOmenLevel, 255, "maxOmenLevel");
        }

        public ResourceLocation getType() {
            return this.type;
        }

        public Set<Integer> getDimensions() {
            return this.dimensions;
        }

        public Set<ResourceLocation> getBiomes() {
            return this.biomes;
        }

        public boolean requiresVillage() {
            return this.requiresVillage;
        }

        public int getMinOmenLevel() {
            return this.minOmenLevel;
        }

        public int getMaxOmenLevel() {
            return this.maxOmenLevel;
        }

        public boolean matches(RaidEventContext context) {
            return !(!this.type.equals((Object)context.getTriggerType()) || this.requiresVillage && !context.isVillage() || !this.dimensions.isEmpty() && !this.dimensions.contains(context.getDimension()) || !this.biomes.isEmpty() && !this.biomes.contains(context.getBiome()) || context.getOmenLevel() < this.minOmenLevel || context.getOmenLevel() > this.maxOmenLevel);
        }
    }

    public static final class Builder {
        private final ResourceLocation id;
        private Trigger trigger;
        private final Map<EnumDifficulty, List<Wave>> waves = new EnumMap<EnumDifficulty, List<Wave>>(EnumDifficulty.class);
        private final Map<EnumDifficulty, List<Wave>> bonusWaves = new EnumMap<EnumDifficulty, List<Wave>>(EnumDifficulty.class);
        private int bonusOmenLevel;
        private double radius;
        private Timing timing;
        private BossBar bossBar;
        private List<Reward> victoryRewards = Collections.emptyList();
        private List<Reward> defeatRewards = Collections.emptyList();
        private RaidEventCallbacks callbacks = RaidEventCallbacks.NONE;
        private RaidScriptRules scriptRules;

        private Builder(ResourceLocation id) {
            this.id = RaidEventDefinition.identifier(id);
        }

        private Builder(RaidEventDefinition definition) {
            this.id = definition.id;
            this.trigger = definition.trigger;
            this.waves.putAll(definition.waves);
            this.bonusWaves.putAll(definition.bonusWaves);
            this.bonusOmenLevel = definition.bonusOmenLevel;
            this.radius = definition.radius;
            this.timing = definition.timing;
            this.bossBar = definition.bossBar;
            this.victoryRewards = definition.victoryRewards;
            this.defeatRewards = definition.defeatRewards;
            this.callbacks = definition.callbacks;
            this.scriptRules = definition.scriptRules;
        }

        public Builder trigger(Trigger value) {
            this.trigger = Objects.requireNonNull(value);
            return this;
        }

        public Builder radius(double value) {
            this.radius = value;
            return this;
        }

        public Builder timing(Timing value) {
            this.timing = Objects.requireNonNull(value);
            return this;
        }

        public Builder bossBar(BossBar value) {
            this.bossBar = Objects.requireNonNull(value);
            return this;
        }

        public Builder bonusOmenLevel(int value) {
            this.bonusOmenLevel = value;
            return this;
        }

        public Builder callbacks(RaidEventCallbacks value) {
            this.callbacks = Objects.requireNonNull(value);
            return this;
        }

        public Builder scriptRules(RaidScriptRules value) {
            this.scriptRules = value;
            return this;
        }

        public Builder waves(EnumDifficulty difficulty, Collection<Wave> value) {
            this.waves.put(Objects.requireNonNull(difficulty), RaidEventDefinition.immutableList(value));
            return this;
        }

        public Builder bonusWaves(EnumDifficulty difficulty, Collection<Wave> value) {
            this.bonusWaves.put(Objects.requireNonNull(difficulty), RaidEventDefinition.immutableList(value));
            return this;
        }

        public Builder victoryRewards(Collection<Reward> value) {
            this.victoryRewards = RaidEventDefinition.immutableList(value);
            return this;
        }

        public Builder defeatRewards(Collection<Reward> value) {
            this.defeatRewards = RaidEventDefinition.immutableList(value);
            return this;
        }

        public RaidEventDefinition build() {
            return new RaidEventDefinition(this);
        }
    }
}

