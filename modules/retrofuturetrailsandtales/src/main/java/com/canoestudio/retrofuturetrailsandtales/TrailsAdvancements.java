package com.canoestudio.retrofuturetrailsandtales;

import java.util.Map;
import java.util.Set;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.advancements.ICriterionTrigger;
import net.minecraft.advancements.PlayerAdvancements;
import net.minecraft.advancements.critereon.AbstractCriterionInstance;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.advancements.critereon.ItemPredicates;

public final class TrailsAdvancements {
    public static final SimpleTrigger FEED_SNIFFLET = register("feed_snifflet");
    public static final SimpleTrigger SNIFFER_DIGS = register("sniffer_digs");
    public static final SimpleTrigger BRUSH_LOOT = register("brush_loot");
    public static final SimpleTrigger CRAFT_SHERD_POT =
            register("craft_sherd_pot");
    public static final SimpleTrigger READ_CHISELED_BOOKSHELF =
            register("read_chiseled_bookshelf");
    public static final SimpleTrigger SMITHING_RECIPE_CRAFTED =
            register("smithing_recipe_crafted");

    private TrailsAdvancements() {
    }

    public static void init() {
        ItemPredicates.register(new ResourceLocation(
                Tags.MOD_ID, "pottery_sherd"), json -> new
                net.minecraft.advancements.critereon.ItemPredicate() {
                    @Override
                    public boolean test(ItemStack stack) {
                        return !stack.isEmpty()
                                && TrailsItems.isPotterySherd(
                                stack.getItem());
                    }
                });
    }

    private static SimpleTrigger register(String name) {
        return (SimpleTrigger) CriteriaTriggers.register(
                new SimpleTrigger(new ResourceLocation(
                        Tags.MOD_ID, name)));
    }

    public static final class SimpleTrigger
            implements ICriterionTrigger<SimpleTrigger.Instance> {
        private final ResourceLocation id;
        private final Map<PlayerAdvancements, Listeners> listeners =
                Maps.newHashMap();

        private SimpleTrigger(ResourceLocation id) {
            this.id = id;
        }

        @Override
        public ResourceLocation getId() {
            return id;
        }

        @Override
        public void addListener(PlayerAdvancements advancements,
                                Listener<Instance> listener) {
            listeners.computeIfAbsent(advancements,
                    Listeners::new).add(listener);
        }

        @Override
        public void removeListener(PlayerAdvancements advancements,
                                   Listener<Instance> listener) {
            Listeners playerListeners = listeners.get(advancements);
            if (playerListeners != null) {
                playerListeners.remove(listener);
                if (playerListeners.isEmpty()) {
                    listeners.remove(advancements);
                }
            }
        }

        @Override
        public void removeAllListeners(PlayerAdvancements advancements) {
            listeners.remove(advancements);
        }

        @Override
        public Instance deserializeInstance(JsonObject json,
                                            JsonDeserializationContext context) {
            return new Instance(id,
                    JsonUtils.getString(json, "value", null));
        }

        public boolean hasListeners(EntityPlayerMP player) {
            return listeners.containsKey(player.getAdvancements());
        }

        public void trigger(EntityPlayerMP player) {
            trigger(player, null);
        }

        public void trigger(EntityPlayerMP player, String value) {
            Listeners playerListeners =
                    listeners.get(player.getAdvancements());
            if (playerListeners != null) {
                playerListeners.trigger(value);
            }
        }

        private static final class Listeners {
            private final PlayerAdvancements advancements;
            private final Set<Listener<Instance>> listeners =
                    Sets.newHashSet();

            private Listeners(PlayerAdvancements advancements) {
                this.advancements = advancements;
            }

            private void add(Listener<Instance> listener) {
                listeners.add(listener);
            }

            private void remove(Listener<Instance> listener) {
                listeners.remove(listener);
            }

            private boolean isEmpty() {
                return listeners.isEmpty();
            }

            private void trigger(String value) {
                for (Listener<Instance> listener
                        : Lists.newArrayList(listeners)) {
                    String expected =
                            listener.getCriterionInstance().value;
                    if (expected != null && !expected.equals(value)) {
                        continue;
                    }
                    listener.grantCriterion(advancements);
                }
            }
        }

        public static final class Instance
                extends AbstractCriterionInstance {
            private final String value;

            private Instance(ResourceLocation id, String value) {
                super(id);
                this.value = value;
            }
        }
    }
}
