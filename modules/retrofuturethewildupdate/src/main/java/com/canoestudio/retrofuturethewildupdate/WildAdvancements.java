package com.canoestudio.retrofuturethewildupdate;

import java.util.Map;
import java.util.Set;

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.advancements.ICriterionTrigger;
import net.minecraft.advancements.PlayerAdvancements;
import net.minecraft.advancements.critereon.AbstractCriterionInstance;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.ResourceLocation;

public final class WildAdvancements {
    public static final SimpleTrigger TACTICAL_FISHING = register("tactical_fishing");
    public static final SimpleTrigger TADPOLE_IN_A_BUCKET = register("tadpole_in_a_bucket");
    public static final SimpleTrigger AVOID_VIBRATION = register("avoid_vibration");
    public static final SimpleTrigger ALLAY_DELIVER_ITEM_TO_PLAYER =
            register("allay_deliver_item_to_player");
    public static final SimpleTrigger ALLAY_DELIVER_CAKE_TO_NOTE_BLOCK =
            register("allay_deliver_cake_to_note_block");
    public static final SimpleTrigger LEASH_FROG_VARIANT =
            register("leash_frog_variant");
    public static final SimpleTrigger KILL_MOB_NEAR_SCULK_CATALYST =
            register("kill_mob_near_sculk_catalyst");

    private WildAdvancements() {
    }

    public static void init() {
    }

    private static SimpleTrigger register(String name) {
        return CriteriaTriggers.register(new SimpleTrigger(
                new ResourceLocation(Tags.MOD_ID, name)));
    }

    public static final class SimpleTrigger
            implements ICriterionTrigger<SimpleTrigger.Instance> {
        private final ResourceLocation id;
        private final Map<PlayerAdvancements, Listeners> listeners = Maps.newHashMap();

        private SimpleTrigger(ResourceLocation id) {
            this.id = id;
        }

        @Override
        public ResourceLocation getId() {
            return this.id;
        }

        @Override
        public void addListener(PlayerAdvancements advancements,
                                ICriterionTrigger.Listener<Instance> listener) {
            this.listeners.computeIfAbsent(advancements, Listeners::new).add(listener);
        }

        @Override
        public void removeListener(PlayerAdvancements advancements,
                                   ICriterionTrigger.Listener<Instance> listener) {
            Listeners playerListeners = this.listeners.get(advancements);
            if (playerListeners != null) {
                playerListeners.remove(listener);
                if (playerListeners.isEmpty()) {
                    this.listeners.remove(advancements);
                }
            }
        }

        @Override
        public void removeAllListeners(PlayerAdvancements advancements) {
            this.listeners.remove(advancements);
        }

        @Override
        public Instance deserializeInstance(JsonObject json,
                                            JsonDeserializationContext context) {
            return new Instance(this.id, json.has("value")
                    ? JsonUtils.getString(json, "value") : null);
        }

        public boolean hasListeners(EntityPlayerMP player) {
            return this.listeners.containsKey(player.getAdvancements());
        }

        public void trigger(EntityPlayerMP player) {
            trigger(player, null);
        }

        public void trigger(EntityPlayerMP player, String value) {
            Listeners playerListeners = this.listeners.get(player.getAdvancements());
            if (playerListeners != null) {
                playerListeners.trigger(value);
            }
        }

        public static final class Instance extends AbstractCriterionInstance {
            private final String value;

            private Instance(ResourceLocation id, String value) {
                super(id);
                this.value = value;
            }
        }

        private static final class Listeners {
            private final PlayerAdvancements advancements;
            private final Set<ICriterionTrigger.Listener<Instance>> listeners =
                    Sets.newHashSet();

            private Listeners(PlayerAdvancements advancements) {
                this.advancements = advancements;
            }

            private void add(ICriterionTrigger.Listener<Instance> listener) {
                this.listeners.add(listener);
            }

            private void remove(ICriterionTrigger.Listener<Instance> listener) {
                this.listeners.remove(listener);
            }

            private boolean isEmpty() {
                return this.listeners.isEmpty();
            }

            private void trigger(String value) {
                for (ICriterionTrigger.Listener<Instance> listener
                        : Sets.newHashSet(this.listeners)) {
                    String expected = listener.getCriterionInstance().value;
                    if (expected == null || expected.equals(value)) {
                        listener.grantCriterion(this.advancements);
                    }
                }
            }
        }
    }
}
