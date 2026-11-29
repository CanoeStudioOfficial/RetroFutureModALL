/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonObject
 *  net.minecraft.advancements.CriteriaTriggers
 *  net.minecraft.advancements.ICriterionTrigger
 *  net.minecraft.advancements.ICriterionTrigger$Listener
 *  net.minecraft.advancements.PlayerAdvancements
 *  net.minecraft.advancements.critereon.AbstractCriterionInstance
 *  net.minecraft.advancements.critereon.ItemPredicate
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.boss.EntityDragon
 *  net.minecraft.entity.monster.EntityGhast
 *  net.minecraft.entity.passive.EntityParrot
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.JsonUtils
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.util.math.Vec3d
 *  net.minecraftforge.advancements.critereon.ItemPredicates
 */
package xy177.farmersfuturedelight.common.advancement;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.advancements.ICriterionTrigger;
import net.minecraft.advancements.PlayerAdvancements;
import net.minecraft.advancements.critereon.AbstractCriterionInstance;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.entity.Entity;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.entity.passive.EntityParrot;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.advancements.critereon.ItemPredicates;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiome;

public final class FFDAdvancements {
    public static final SimpleTrigger WAX_ON = FFDAdvancements.register("wax_on");
    public static final SimpleTrigger WAX_OFF = FFDAdvancements.register("wax_off");
    public static final SimpleTrigger SPYGLASS_AT_PARROT = FFDAdvancements.register("spyglass_at_parrot");
    public static final SimpleTrigger SPYGLASS_AT_GHAST = FFDAdvancements.register("spyglass_at_ghast");
    public static final SimpleTrigger SPYGLASS_AT_DRAGON = FFDAdvancements.register("spyglass_at_dragon");
    public static final SimpleTrigger LIGHTNING_ROD_WITH_VILLAGER_NO_FIRE = FFDAdvancements.register("lightning_rod_with_villager_no_fire");
    public static final SimpleTrigger AXOLOTL_IN_A_BUCKET = FFDAdvancements.register("axolotl_in_a_bucket");
    public static final SimpleTrigger TADPOLE_IN_A_BUCKET = FFDAdvancements.register("tadpole_in_a_bucket");
    public static final SimpleTrigger FEED_SNIFFLET = FFDAdvancements.register("feed_snifflet");
    public static final SimpleTrigger SMITHING_RECIPE_CRAFTED = FFDAdvancements.register("smithing_recipe_crafted");
    public static final SimpleTrigger BRUSH_LOOT = FFDAdvancements.register("brush_loot");
    public static final SimpleTrigger CRAFT_SHERD_POT = FFDAdvancements.register("craft_sherd_pot");
    public static final SimpleTrigger READ_CHISELED_BOOKSHELF = FFDAdvancements.register("read_chiseled_bookshelf");
    public static final SimpleTrigger ALLAY_DELIVER_ITEM_TO_PLAYER = FFDAdvancements.register("allay_deliver_item_to_player");
    public static final SimpleTrigger ALLAY_DELIVER_CAKE_TO_NOTE_BLOCK = FFDAdvancements.register("allay_deliver_cake_to_note_block");
    public static final SimpleTrigger LEASH_FROG_VARIANT = FFDAdvancements.register("leash_frog_variant");
    public static final SimpleTrigger KILL_MOB_NEAR_SCULK_CATALYST = FFDAdvancements.register("kill_mob_near_sculk_catalyst");
    public static final SimpleTrigger AVOID_VIBRATION = FFDAdvancements.register("avoid_vibration");
    public static final SimpleTrigger KILL_AXOLOTL_TARGET = FFDAdvancements.register("kill_axolotl_target");
    public static final SimpleTrigger WALK_ON_POWDER_SNOW_WITH_LEATHER_BOOTS = FFDAdvancements.register("walk_on_powder_snow_with_leather_boots");
    public static final SimpleTrigger RIDE_A_BOAT_WITH_A_GOAT = FFDAdvancements.register("ride_a_boat_with_a_goat");
    public static final SimpleTrigger FALL_FROM_WORLD_HEIGHT = FFDAdvancements.register("fall_from_world_height");
    public static final SimpleTrigger PLAY_JUKEBOX_IN_MEADOWS = FFDAdvancements.register("play_jukebox_in_meadows");
    public static final SimpleTrigger TRADE_AT_WORLD_HEIGHT = FFDAdvancements.register("trade_at_world_height");
    public static final SimpleTrigger CONSUME_SWEET_BERRIES = FFDAdvancements.register("consume_sweet_berries");
    public static final SimpleTrigger CONSUME_GLOW_BERRIES = FFDAdvancements.register("consume_glow_berries");
    public static final SimpleTrigger CONSUME_HONEY_BOTTLE = FFDAdvancements.register("consume_honey_bottle");
    public static final SimpleTrigger CONSUME_DRIED_KELP = FFDAdvancements.register("consume_dried_kelp");
    public static final SimpleTrigger BRED_BEE = FFDAdvancements.register("bred_bee");
    public static final SimpleTrigger BRED_CAT = FFDAdvancements.register("bred_cat");
    public static final SimpleTrigger BRED_FOX = FFDAdvancements.register("bred_fox");
    public static final SimpleTrigger BRED_PANDA = FFDAdvancements.register("bred_panda");
    public static final SimpleTrigger KILL_PILLAGER = FFDAdvancements.register("kill_pillager");
    public static final SimpleTrigger KILL_RAVAGER = FFDAdvancements.register("kill_ravager");
    public static final SimpleTrigger BEE_OUR_GUEST = FFDAdvancements.register("bee_our_guest");
    public static final SimpleTrigger TOTAL_BEELOCATION = FFDAdvancements.register("total_beelocation");
    public static final SimpleTrigger STICKY_SITUATION = FFDAdvancements.register("sticky_situation");
    public static final SimpleTrigger VOLUNTARY_EXILE = FFDAdvancements.register("voluntary_exile");
    public static final SimpleTrigger HERO_OF_THE_VILLAGE = FFDAdvancements.register("hero_of_the_village");
    public static final SimpleTrigger SHOT_CROSSBOW = FFDAdvancements.register("shot_crossbow");
    public static final SimpleTrigger TWO_BIRDS_ONE_ARROW = FFDAdvancements.register("two_birds_one_arrow");
    public static final SimpleTrigger ARBALISTIC = FFDAdvancements.register("arbalistic");
    private static final Map<String, SimpleTrigger> CAT_VARIANTS = FFDAdvancements.createCatTriggers();
    public static final SimpleTrigger BRED_TURTLE = FFDAdvancements.register("bred_turtle");
    public static final SimpleTrigger BRED_GOAT = FFDAdvancements.register("bred_goat");
    public static final SimpleTrigger BRED_AXOLOTL = FFDAdvancements.register("bred_axolotl");
    public static final SimpleTrigger KILL_PHANTOM = FFDAdvancements.register("kill_phantom");
    public static final SimpleTrigger VISIT_LUSH_CAVES = FFDAdvancements.register("visit_lush_caves");
    public static final SimpleTrigger VISIT_DRIPSTONE_CAVES = FFDAdvancements.register("visit_dripstone_caves");
    public static final SimpleTrigger VISIT_MEADOW = FFDAdvancements.register("visit_meadow");
    public static final SimpleTrigger VISIT_GROVE = FFDAdvancements.register("visit_grove");
    public static final SimpleTrigger VISIT_SNOWY_SLOPES = FFDAdvancements.register("visit_snowy_slopes");
    public static final SimpleTrigger VISIT_JAGGED_PEAKS = FFDAdvancements.register("visit_jagged_peaks");
    public static final SimpleTrigger VISIT_FROZEN_PEAKS = FFDAdvancements.register("visit_frozen_peaks");
    public static final SimpleTrigger VISIT_STONY_PEAKS = FFDAdvancements.register("visit_stony_peaks");
    public static final SimpleTrigger FISHY_BUSINESS = FFDAdvancements.register("fishy_business");
    public static final SimpleTrigger TACTICAL_FISHING = FFDAdvancements.register("tactical_fishing");
    public static final SimpleTrigger THROW_TRIDENT = FFDAdvancements.register("throw_trident");
    public static final SimpleTrigger VERY_VERY_FRIGHTENING = FFDAdvancements.register("very_very_frightening");
    public static final SimpleTrigger BULLSEYE = FFDAdvancements.register("bullseye");
    public static final SimpleTrigger OBTAIN_ANCIENT_DEBRIS = FFDAdvancements.register("obtain_ancient_debris");
    public static final SimpleTrigger NETHERITE_ARMOR = FFDAdvancements.register("netherite_armor");
    public static final SimpleTrigger USE_LODESTONE = FFDAdvancements.register("use_lodestone");
    public static final SimpleTrigger OBTAIN_CRYING_OBSIDIAN = FFDAdvancements.register("obtain_crying_obsidian");
    public static final SimpleTrigger CHARGE_RESPAWN_ANCHOR = FFDAdvancements.register("charge_respawn_anchor");
    public static final SimpleTrigger RIDE_STRIDER = FFDAdvancements.register("ride_strider");
    public static final SimpleTrigger EXPLORE_NETHER = FFDAdvancements.register("explore_nether");
    public static final SimpleTrigger VISIT_NETHER_WASTES = FFDAdvancements.register("visit_nether_wastes");
    public static final SimpleTrigger VISIT_SOUL_SAND_VALLEY = FFDAdvancements.register("visit_soul_sand_valley");
    public static final SimpleTrigger VISIT_CRIMSON_FOREST = FFDAdvancements.register("visit_crimson_forest");
    public static final SimpleTrigger VISIT_WARPED_FOREST = FFDAdvancements.register("visit_warped_forest");
    public static final SimpleTrigger VISIT_BASALT_DELTAS = FFDAdvancements.register("visit_basalt_deltas");
    public static final SimpleTrigger FIND_BASTION = FFDAdvancements.register("find_bastion");
    public static final SimpleTrigger LOOT_BASTION = FFDAdvancements.register("loot_bastion");
    public static final SimpleTrigger DISTRACT_PIGLIN = FFDAdvancements.register("distract_piglin");
    public static final SimpleTrigger OBTAIN_NETHERITE_HOE = FFDAdvancements.register("obtain_netherite_hoe");
    public static final SimpleTrigger OBTAIN_BLACKSTONE = FFDAdvancements.register("obtain_blackstone");
    public static final SimpleTrigger BRED_HOGLIN = FFDAdvancements.register("bred_hoglin");
    public static final SimpleTrigger BRED_STRIDER = FFDAdvancements.register("bred_strider");
    public static final SimpleTrigger KILL_PIGLIN = FFDAdvancements.register("kill_piglin");
    public static final SimpleTrigger KILL_HOGLIN = FFDAdvancements.register("kill_hoglin");
    public static final SimpleTrigger KILL_ZOGLIN = FFDAdvancements.register("kill_zoglin");

    private FFDAdvancements() {
    }

    public static void init() {
        ItemPredicates.register((ResourceLocation)new ResourceLocation("farmers_future_delight", "pottery_sherd"), json -> new ItemPredicate(){

            public boolean func_192493_a(ItemStack stack) {
                return !stack.func_190926_b() && FFDItems.isPotterySherd(stack.func_77973_b());
            }
        });
    }

    public static void tamedCat(EntityPlayerMP player, String variant) {
        SimpleTrigger trigger = CAT_VARIANTS.get(variant);
        if (trigger != null) {
            trigger.trigger(player);
        }
    }

    public static void completeCatCatalogue(EntityPlayerMP player) {
        for (SimpleTrigger trigger : CAT_VARIANTS.values()) {
            trigger.trigger(player);
        }
    }

    private static Map<String, SimpleTrigger> createCatTriggers() {
        LinkedHashMap triggers = Maps.newLinkedHashMap();
        for (String variant : new String[]{"all_black", "black", "british_shorthair", "calico", "jellie", "persian", "ragdoll", "red", "siamese", "tabby", "white"}) {
            triggers.put(variant, FFDAdvancements.register("tame_cat_" + variant));
        }
        return triggers;
    }

    public static void triggerVerticalBiome(EntityPlayerMP player, FFDVerticalBiome biome) {
        if (biome == FFDVerticalBiome.LUSH_CAVES) {
            VISIT_LUSH_CAVES.trigger(player);
        } else if (biome == FFDVerticalBiome.DRIPSTONE_CAVES) {
            VISIT_DRIPSTONE_CAVES.trigger(player);
        } else if (biome == FFDVerticalBiome.MEADOW) {
            VISIT_MEADOW.trigger(player);
        } else if (biome == FFDVerticalBiome.GROVE) {
            VISIT_GROVE.trigger(player);
        } else if (biome == FFDVerticalBiome.SNOWY_SLOPES) {
            VISIT_SNOWY_SLOPES.trigger(player);
        } else if (biome == FFDVerticalBiome.JAGGED_PEAKS) {
            VISIT_JAGGED_PEAKS.trigger(player);
        } else if (biome == FFDVerticalBiome.FROZEN_PEAKS) {
            VISIT_FROZEN_PEAKS.trigger(player);
        } else if (biome == FFDVerticalBiome.STONY_PEAKS) {
            VISIT_STONY_PEAKS.trigger(player);
        }
    }

    public static void checkSpyglassTarget(EntityPlayerMP player) {
        if (!(SPYGLASS_AT_PARROT.hasListeners(player) || SPYGLASS_AT_GHAST.hasListeners(player) || SPYGLASS_AT_DRAGON.hasListeners(player))) {
            return;
        }
        Entity target = FFDAdvancements.findLookTarget(player, 100.0);
        if (target instanceof EntityParrot) {
            SPYGLASS_AT_PARROT.trigger(player);
        } else if (target instanceof EntityGhast) {
            SPYGLASS_AT_GHAST.trigger(player);
        } else if (target instanceof EntityDragon) {
            SPYGLASS_AT_DRAGON.trigger(player);
        }
    }

    private static Entity findLookTarget(EntityPlayerMP player, double range) {
        Vec3d start = player.func_174824_e(1.0f);
        Vec3d look = player.func_70676_i(1.0f);
        Vec3d end = start.func_72441_c(look.field_72450_a * range, look.field_72448_b * range, look.field_72449_c * range);
        RayTraceResult blockHit = player.field_70170_p.func_147447_a(start, end, false, true, false);
        double closestDistance = blockHit == null ? range * range : start.func_72436_e(blockHit.field_72307_f);
        Entity closest = null;
        AxisAlignedBB searchBox = player.func_174813_aQ().func_72321_a(look.field_72450_a * range, look.field_72448_b * range, look.field_72449_c * range).func_186662_g(1.0);
        List candidates = player.field_70170_p.func_175674_a((Entity)player, searchBox, FFDAdvancements::isSpyglassTarget);
        for (Entity candidate : candidates) {
            double distance;
            AxisAlignedBB bounds = candidate.func_174813_aQ().func_186662_g((double)candidate.func_70111_Y());
            RayTraceResult intercept = bounds.func_72327_a(start, end);
            if (bounds.func_72318_a(start)) {
                if (!(closestDistance >= 0.0)) continue;
                closest = candidate;
                closestDistance = 0.0;
                continue;
            }
            if (intercept == null || !((distance = start.func_72436_e(intercept.field_72307_f)) < closestDistance)) continue;
            closest = candidate;
            closestDistance = distance;
        }
        return closest;
    }

    private static boolean isSpyglassTarget(Entity entity) {
        return entity.func_70089_S() && (entity instanceof EntityParrot || entity instanceof EntityGhast || entity instanceof EntityDragon);
    }

    private static SimpleTrigger register(String name) {
        return (SimpleTrigger)CriteriaTriggers.func_192118_a((ICriterionTrigger)new SimpleTrigger(new ResourceLocation("farmers_future_delight", name)));
    }

    public static final class SimpleTrigger
    implements ICriterionTrigger<Instance> {
        private final ResourceLocation id;
        private final Map<PlayerAdvancements, Listeners> listeners = Maps.newHashMap();

        private SimpleTrigger(ResourceLocation id) {
            this.id = id;
        }

        public ResourceLocation func_192163_a() {
            return this.id;
        }

        public void func_192165_a(PlayerAdvancements advancements, ICriterionTrigger.Listener<Instance> listener) {
            this.listeners.computeIfAbsent(advancements, x$0 -> new Listeners((PlayerAdvancements)x$0)).add((ICriterionTrigger.Listener<Instance>)listener);
        }

        public void func_192164_b(PlayerAdvancements advancements, ICriterionTrigger.Listener<Instance> listener) {
            Listeners playerListeners = this.listeners.get(advancements);
            if (playerListeners != null) {
                playerListeners.remove((ICriterionTrigger.Listener<Instance>)listener);
                if (playerListeners.isEmpty()) {
                    this.listeners.remove(advancements);
                }
            }
        }

        public void func_192167_a(PlayerAdvancements advancements) {
            this.listeners.remove(advancements);
        }

        public Instance deserializeInstance(JsonObject json, JsonDeserializationContext context) {
            return new Instance(this.id, JsonUtils.func_151219_a((JsonObject)json, (String)"value", null));
        }

        public boolean hasListeners(EntityPlayerMP player) {
            return this.listeners.containsKey(player.func_192039_O());
        }

        public void trigger(EntityPlayerMP player) {
            this.trigger(player, null);
        }

        public void trigger(EntityPlayerMP player, String value) {
            Listeners playerListeners = this.listeners.get(player.func_192039_O());
            if (playerListeners != null) {
                playerListeners.trigger(value);
            }
        }

        private static final class Listeners {
            private final PlayerAdvancements advancements;
            private final Set<ICriterionTrigger.Listener<Instance>> listeners = Sets.newHashSet();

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
                for (ICriterionTrigger.Listener listener : Lists.newArrayList(this.listeners)) {
                    String expected = ((Instance)listener.func_192158_a()).value;
                    if (expected != null && !expected.equals(value)) continue;
                    listener.func_192159_a(this.advancements);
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

