/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.EnumDifficulty
 *  net.minecraft.world.WorldServer
 */
package xy177.farmersfuturedelight.api.raid;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.WorldServer;
import xy177.farmersfuturedelight.api.raid.RaidEventDefinition;

public final class RaidEventContext {
    private final WorldServer world;
    private final UUID instanceId;
    private final ResourceLocation eventId;
    private final ResourceLocation triggerType;
    private final BlockPos center;
    private final ResourceLocation biome;
    private final UUID triggerPlayerId;
    private final EnumDifficulty difficulty;
    private final int dimension;
    private final int omenLevel;
    private final int wave;
    private final long activeTicks;
    private final int remainingParticipants;
    private final boolean village;
    private final Set<UUID> heroes;

    public RaidEventContext(WorldServer world, UUID instanceId, ResourceLocation eventId, ResourceLocation triggerType, BlockPos center, ResourceLocation biome, @Nullable UUID triggerPlayerId, int omenLevel, int wave, long activeTicks, int remainingParticipants, boolean village, Collection<UUID> heroes) {
        this.world = Objects.requireNonNull(world, "world");
        this.instanceId = Objects.requireNonNull(instanceId, "instanceId");
        this.eventId = RaidEventDefinition.identifier(eventId);
        this.triggerType = RaidEventDefinition.identifier(triggerType);
        this.center = Objects.requireNonNull(center, "center").func_185334_h();
        this.biome = RaidEventDefinition.identifier(biome);
        this.triggerPlayerId = triggerPlayerId;
        this.difficulty = world.func_175659_aa();
        this.dimension = world.field_73011_w.getDimension();
        if (omenLevel < 0 || omenLevel > 255 || wave < 0 || wave > 64 || activeTicks < 0L || remainingParticipants < 0) {
            throw new IllegalArgumentException("Invalid raid context counters");
        }
        this.omenLevel = omenLevel;
        this.wave = wave;
        this.activeTicks = activeTicks;
        this.remainingParticipants = remainingParticipants;
        this.village = village;
        LinkedHashSet<UUID> heroCopy = new LinkedHashSet<UUID>(Objects.requireNonNull(heroes, "heroes"));
        for (UUID hero : heroCopy) {
            Objects.requireNonNull(hero, "hero");
        }
        this.heroes = Collections.unmodifiableSet(heroCopy);
    }

    public WorldServer getWorld() {
        return this.world;
    }

    public UUID getInstanceId() {
        return this.instanceId;
    }

    public ResourceLocation getEventId() {
        return this.eventId;
    }

    public ResourceLocation getTriggerType() {
        return this.triggerType;
    }

    public BlockPos getCenter() {
        return this.center;
    }

    public ResourceLocation getBiome() {
        return this.biome;
    }

    @Nullable
    public UUID getTriggerPlayerId() {
        return this.triggerPlayerId;
    }

    public EnumDifficulty getDifficulty() {
        return this.difficulty;
    }

    public int getDimension() {
        return this.dimension;
    }

    public int getOmenLevel() {
        return this.omenLevel;
    }

    public int getWave() {
        return this.wave;
    }

    public long getActiveTicks() {
        return this.activeTicks;
    }

    public int getRemainingParticipants() {
        return this.remainingParticipants;
    }

    public boolean isVillage() {
        return this.village;
    }

    public Set<UUID> getHeroes() {
        return this.heroes;
    }
}

