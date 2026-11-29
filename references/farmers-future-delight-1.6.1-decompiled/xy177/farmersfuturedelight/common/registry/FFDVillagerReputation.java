/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.potion.Potion
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.village.MerchantRecipe
 *  net.minecraft.village.MerchantRecipeList
 *  net.minecraftforge.event.entity.living.LivingDeathEvent
 *  net.minecraftforge.event.entity.living.LivingHurtEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package xy177.farmersfuturedelight.common.registry;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.math.MathHelper;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.village.MerchantRecipeList;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xy177.farmersfuturedelight.common.registry.FFDModernMerchantRecipe;
import xy177.farmersfuturedelight.common.registry.FFDVillagerGolems;
import xy177.farmersfuturedelight.common.registry.FFDVillagerHomes;
import xy177.farmersfuturedelight.common.registry.FFDVillagerRestocking;
import xy177.farmersfuturedelight.common.registry.FFDVillagerRoutines;
import xy177.farmersfuturedelight.common.registry.FFDVillagerWork;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDVillagerReputation {
    private static final String GOSSIP_TAG = "farmers_future_delight:gossips";
    private static final String DECAY_TAG = "farmers_future_delight:gossip_decay";
    private static final String SHARED_TAG = "farmers_future_delight:gossip_shared";
    private static final String TRADED_TAG = "farmers_future_delight:traded_player";
    private static final String FOOD_SHARED_TAG = "farmers_future_delight:food_shared_at";

    private FFDVillagerReputation() {
    }

    public static void add(EntityVillager villager, UUID player, Type type, int amount) {
        String key;
        NBTTagCompound all = FFDVillagerReputation.gossip(villager);
        NBTTagCompound entries = all.func_74775_l(key = player.toString());
        int value = MathHelper.func_76125_a((int)(entries.func_74762_e(type.name()) + amount), (int)0, (int)type.maximum);
        if (value >= 2) {
            entries.func_74768_a(type.name(), value);
        } else {
            entries.func_82580_o(type.name());
        }
        if (entries.func_82582_d()) {
            all.func_82580_o(key);
        } else {
            all.func_74782_a(key, (NBTBase)entries);
        }
        villager.getEntityData().func_74782_a(GOSSIP_TAG, (NBTBase)all);
        if (villager.func_70931_l_() != null && player.equals(villager.func_70931_l_().func_110124_au())) {
            FFDVillagerRestocking.refreshPrices(villager);
        }
    }

    public static int getReputation(EntityVillager villager, UUID player) {
        NBTTagCompound entries = FFDVillagerReputation.gossip(villager).func_74775_l(player.toString());
        int result = 0;
        for (Type type : Type.values()) {
            result += entries.func_74762_e(type.name()) * type.weight;
        }
        return result;
    }

    private static NBTTagCompound gossip(EntityVillager villager) {
        return villager.getEntityData().func_74775_l(GOSSIP_TAG);
    }

    public static void traded(EntityVillager villager) {
        if (villager.func_70931_l_() != null) {
            villager.getEntityData().func_186854_a(TRADED_TAG, villager.func_70931_l_().func_110124_au());
        }
    }

    public static void tick(EntityVillager villager) {
        if (villager.getClass() != EntityVillager.class || villager.field_70170_p.field_72995_K) {
            return;
        }
        NBTTagCompound data = villager.getEntityData();
        if (data.func_186855_b(TRADED_TAG)) {
            UUID player = data.func_186857_a(TRADED_TAG);
            data.func_82580_o("farmers_future_delight:traded_playerMost");
            data.func_82580_o("farmers_future_delight:traded_playerLeast");
            FFDVillagerReputation.add(villager, player, Type.TRADING, 2);
        }
        long now = villager.field_70170_p.func_82737_E();
        if (!data.func_150297_b(DECAY_TAG, 99)) {
            data.func_74772_a(DECAY_TAG, now);
        }
        if (now >= data.func_74763_f(DECAY_TAG) + 24000L) {
            NBTTagCompound all = FFDVillagerReputation.gossip(villager);
            for (String key : new ArrayList(all.func_150296_c())) {
                NBTTagCompound entries = all.func_74775_l(key);
                for (Type type : Type.values()) {
                    int value = entries.func_74762_e(type.name()) - type.dailyDecay;
                    if (value < 2) {
                        entries.func_82580_o(type.name());
                        continue;
                    }
                    entries.func_74768_a(type.name(), value);
                }
                if (!entries.func_82582_d()) continue;
                all.func_82580_o(key);
            }
            data.func_74772_a(DECAY_TAG, now);
            FFDVillagerRestocking.refreshPrices(villager);
        }
        if (villager.func_70631_g_() || villager.func_70940_q() || villager.func_175446_cd() || Math.floorMod(villager.field_70173_aa + villager.func_145782_y(), 80) != 0) {
            return;
        }
        FFDVillagerRoutines.Activity activity = FFDVillagerRoutines.getActivity(villager);
        if (activity != FFDVillagerRoutines.Activity.MEET && activity != FFDVillagerRoutines.Activity.IDLE) {
            return;
        }
        for (EntityVillager other : villager.field_70170_p.func_72872_a(EntityVillager.class, villager.func_174813_aQ().func_186662_g(4.0))) {
            if (other == villager || other.getClass() != EntityVillager.class || !other.func_70089_S() || other.func_70940_q() || other.func_175446_cd() || other.func_70631_g_() || villager.func_70068_e((Entity)other) > 5.0 || !villager.func_70685_l((Entity)other)) continue;
            FFDVillagerReputation.socialize(villager, other);
            break;
        }
    }

    public static void socialize(EntityVillager villager, EntityVillager other) {
        if (villager == other || villager.getClass() != EntityVillager.class || other.getClass() != EntityVillager.class || villager.field_70170_p.field_72995_K || other.field_70170_p != villager.field_70170_p || villager.func_70631_g_() || other.func_70631_g_() || villager.func_70940_q() || other.func_70940_q() || FFDVillagerHomes.isSleeping(villager) || FFDVillagerHomes.isSleeping(other) || villager.func_70068_e((Entity)other) > 5.0 || !villager.func_70685_l((Entity)other)) {
            return;
        }
        long now = villager.field_70170_p.func_82737_E();
        NBTTagCompound own = villager.getEntityData();
        NBTTagCompound target = other.getEntityData();
        if (now >= own.func_74763_f(SHARED_TAG) + 1200L && now >= target.func_74763_f(SHARED_TAG) + 1200L) {
            FFDVillagerReputation.transfer(villager, other);
            FFDVillagerGolems.summon(villager, 5);
            own.func_74772_a(SHARED_TAG, now);
            target.func_74772_a(SHARED_TAG, now);
        }
        if (!own.func_150297_b(FOOD_SHARED_TAG, 99) || now != own.func_74763_f(FOOD_SHARED_TAG)) {
            FFDVillagerWork.shareFood(villager, other);
            own.func_74772_a(FOOD_SHARED_TAG, now);
        }
    }

    private static void transfer(EntityVillager destination, EntityVillager source) {
        NBTTagCompound original = FFDVillagerReputation.gossip(source);
        ArrayList<Entry> entries = new ArrayList<Entry>();
        int total = 0;
        for (String player : original.func_150296_c()) {
            NBTTagCompound values = original.func_74775_l(player);
            for (Type type : Type.values()) {
                int value = MathHelper.func_76125_a((int)values.func_74762_e(type.name()), (int)0, (int)type.maximum);
                if (value < 2) continue;
                entries.add(new Entry(player, type, value, total += Math.abs(value * type.weight)));
            }
        }
        if (total == 0) {
            return;
        }
        HashSet<Entry> selected = new HashSet<Entry>();
        block2: for (int attempt = 0; attempt < 10; ++attempt) {
            int choice = destination.func_70681_au().nextInt(total);
            for (Entry entry : entries) {
                if (choice >= entry.upperBound) continue;
                selected.add(entry);
                continue block2;
            }
        }
        NBTTagCompound received = FFDVillagerReputation.gossip(destination);
        for (Entry entry : selected) {
            int value = entry.value - entry.type.transferDecay;
            if (value < 2) continue;
            NBTTagCompound values = received.func_74775_l(entry.player);
            values.func_74768_a(entry.type.name(), Math.max(value, values.func_74762_e(entry.type.name())));
            received.func_74782_a(entry.player, (NBTBase)values);
        }
        destination.getEntityData().func_74782_a(GOSSIP_TAG, (NBTBase)received);
        FFDVillagerRestocking.refreshPrices(destination);
    }

    public static void applyPrices(EntityVillager villager, MerchantRecipeList recipes, @Nullable EntityPlayer player) {
        int reputation = player == null ? 0 : FFDVillagerReputation.getReputation(villager, player.func_110124_au());
        Potion hero = Potion.func_180142_b((String)"farmers_future_delight:hero_of_the_village");
        PotionEffect effect = player == null || hero == null ? null : player.func_70660_b(hero);
        double discount = effect == null ? 0.0 : (double)(0.3f + 0.0625f * (float)effect.func_76458_c());
        for (MerchantRecipe recipe : recipes) {
            if (!(recipe instanceof FFDModernMerchantRecipe)) continue;
            FFDModernMerchantRecipe offer = (FFDModernMerchantRecipe)recipe;
            int adjustment = -MathHelper.func_76141_d((float)((float)reputation * offer.getPriceMultiplier()));
            if (discount > 0.0) {
                adjustment -= Math.max(1, (int)Math.floor(discount * (double)offer.getBaseCost().func_190916_E()));
            }
            offer.setSpecialPrice(adjustment);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onVillagerHurt(LivingHurtEvent event) {
        if (event.getAmount() <= 0.0f || event.getEntityLiving().getClass() != EntityVillager.class || !(event.getSource().func_76346_g() instanceof EntityPlayer) || event.getEntityLiving().field_70170_p.field_72995_K) {
            return;
        }
        EntityVillager villager = (EntityVillager)event.getEntityLiving();
        if (FFDVillagerRestocking.isManaged(villager)) {
            FFDVillagerReputation.add(villager, event.getSource().func_76346_g().func_110124_au(), Type.MINOR_NEGATIVE, 25);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onVillagerKilled(LivingDeathEvent event) {
        if (event.getEntityLiving().getClass() != EntityVillager.class || !(event.getSource().func_76346_g() instanceof EntityPlayer) || event.getEntityLiving().field_70170_p.field_72995_K) {
            return;
        }
        EntityVillager victim = (EntityVillager)event.getEntityLiving();
        for (EntityVillager witness : victim.field_70170_p.func_72872_a(EntityVillager.class, victim.func_174813_aQ().func_186662_g(16.0))) {
            if (witness == victim || !witness.func_70089_S() || !FFDVillagerRestocking.isManaged(witness) || !victim.func_70685_l((Entity)witness)) continue;
            FFDVillagerReputation.add(witness, event.getSource().func_76346_g().func_110124_au(), Type.MAJOR_NEGATIVE, 25);
        }
    }

    private static final class Entry {
        private final String player;
        private final Type type;
        private final int value;
        private final int upperBound;

        private Entry(String player, Type type, int value, int upperBound) {
            this.player = player;
            this.type = type;
            this.value = value;
            this.upperBound = upperBound;
        }
    }

    public static enum Type {
        MAJOR_NEGATIVE(-5, 100, 10, 10),
        MINOR_NEGATIVE(-1, 200, 20, 20),
        MINOR_POSITIVE(1, 25, 1, 5),
        MAJOR_POSITIVE(5, 20, 0, 20),
        TRADING(1, 25, 2, 20);

        private final int weight;
        private final int maximum;
        private final int dailyDecay;
        private final int transferDecay;

        private Type(int weight, int maximum, int dailyDecay, int transferDecay) {
            this.weight = weight;
            this.maximum = maximum;
            this.dailyDecay = dailyDecay;
            this.transferDecay = transferDecay;
        }
    }
}

