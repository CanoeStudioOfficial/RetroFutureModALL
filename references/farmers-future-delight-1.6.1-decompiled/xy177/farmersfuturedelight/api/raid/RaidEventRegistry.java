/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.fml.common.registry.EntityEntry
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 */
package xy177.farmersfuturedelight.api.raid;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityLiving;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import xy177.farmersfuturedelight.api.raid.RaidEventDefinition;

public final class RaidEventRegistry {
    private static volatile Map<ResourceLocation, RaidEventDefinition> definitions = Collections.emptyMap();

    private RaidEventRegistry() {
    }

    public static synchronized void register(RaidEventDefinition definition) {
        Objects.requireNonNull(definition, "definition");
        RaidEventRegistry.validateReferences(definition);
        LinkedHashMap<ResourceLocation, RaidEventDefinition> next = new LinkedHashMap<ResourceLocation, RaidEventDefinition>(definitions);
        next.put(definition.getId(), definition);
        definitions = Collections.unmodifiableMap(next);
    }

    public static synchronized void registerData(RaidEventDefinition definition) {
        Objects.requireNonNull(definition, "definition");
        RaidEventDefinition previous = definitions.get(definition.getId());
        RaidEventRegistry.register(previous == null ? definition : definition.toBuilder().callbacks(previous.getCallbacks()).build());
    }

    public static synchronized boolean remove(ResourceLocation id) {
        ResourceLocation key = RaidEventDefinition.identifier(id);
        if (!definitions.containsKey(key)) {
            return false;
        }
        LinkedHashMap<ResourceLocation, RaidEventDefinition> next = new LinkedHashMap<ResourceLocation, RaidEventDefinition>(definitions);
        next.remove(key);
        definitions = Collections.unmodifiableMap(next);
        return true;
    }

    @Nullable
    public static RaidEventDefinition get(ResourceLocation id) {
        return definitions.get(RaidEventDefinition.identifier(id));
    }

    public static Map<ResourceLocation, RaidEventDefinition> snapshot() {
        return definitions;
    }

    private static void validateReferences(RaidEventDefinition definition) {
        if (definition.getScriptRules() != null) {
            definition.getScriptRules().validateReferences(definition);
        }
        for (List<RaidEventDefinition.Wave> waves : definition.getWaves().values()) {
            RaidEventRegistry.validateWaves(waves);
        }
        for (List<RaidEventDefinition.Wave> waves : definition.getBonusWaves().values()) {
            RaidEventRegistry.validateWaves(waves);
        }
        for (ResourceLocation biome : definition.getTrigger().getBiomes()) {
            if (ForgeRegistries.BIOMES.containsKey(biome)) continue;
            throw new IllegalArgumentException("Unknown trigger biome " + biome);
        }
        for (RaidEventDefinition.Reward reward : definition.getVictoryRewards()) {
            RaidEventRegistry.validateReward(reward);
        }
        for (RaidEventDefinition.Reward reward : definition.getDefeatRewards()) {
            RaidEventRegistry.validateReward(reward);
        }
    }

    private static void validateWaves(List<RaidEventDefinition.Wave> waves) {
        for (RaidEventDefinition.Wave wave : waves) {
            for (RaidEventDefinition.Participant participant : wave.getParticipants()) {
                RaidEventRegistry.validateParticipant(participant);
            }
        }
    }

    private static void validateParticipant(RaidEventDefinition.Participant participant) {
        EntityEntry entry = (EntityEntry)ForgeRegistries.ENTITIES.getValue(participant.getEntity());
        if (entry == null || entry.getEntityClass() == null || !EntityLiving.class.isAssignableFrom(entry.getEntityClass())) {
            throw new IllegalArgumentException("Expected a registered living mob: " + participant.getEntity());
        }
        for (RaidEventDefinition.Participant passenger : participant.getPassengers()) {
            RaidEventRegistry.validateParticipant(passenger);
        }
    }

    private static void validateReward(RaidEventDefinition.Reward reward) {
        if (reward.getType() == RaidEventDefinition.Reward.Type.ITEM) {
            Item item = (Item)ForgeRegistries.ITEMS.getValue(reward.getId());
            if (item == null || item == Items.field_190931_a) {
                throw new IllegalArgumentException("Unknown reward item " + reward.getId());
            }
        } else if (reward.getType() == RaidEventDefinition.Reward.Type.EFFECT && !ForgeRegistries.POTIONS.containsKey(reward.getId())) {
            throw new IllegalArgumentException("Unknown reward effect " + reward.getId());
        }
    }
}

