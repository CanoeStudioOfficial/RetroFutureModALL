/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.IEntityLivingData
 *  net.minecraft.entity.monster.EntityZombieVillager
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.world.DifficultyInstance
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 *  net.minecraftforge.fml.common.registry.VillagerRegistry$VillagerProfession
 */
package xy177.farmersfuturedelight.common.registry;

import java.util.Random;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.monster.EntityZombieVillager;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.DifficultyInstance;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.common.registry.VillagerRegistry;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.registry.FFDProfessionWorkstations;
import xy177.farmersfuturedelight.common.registry.FFDTradeConfiguration;
import xy177.farmersfuturedelight.common.registry.FFDVillagerReputation;
import xy177.farmersfuturedelight.common.registry.FFDVillagerTypes;
import xy177.farmersfuturedelight.common.registry.FFDZombieVillagerState;

public final class FFDVillagerConversion {
    private static final String SNAPSHOT_TAG = "farmers_future_delight:villager_snapshot";
    private static final ThreadLocal<CureInitialization> CURING = new ThreadLocal();
    private static final String[] VILLAGER_FIELDS = new String[]{"Profession", "ProfessionName", "Career", "CareerLevel", "Offers", "farmers_future_delight:modern_trades"};
    private static final String[] ENTITY_FIELDS = new String[]{"farmers_future_delight:villager_variant", "farmers_future_delight:modern_trades", "farmers_future_delight:gossips", "farmers_future_delight:gossip_decay", "farmers_future_delight:has_traded", "farmers_future_delight:legacy_trade_history_unknown", "farmers_future_delight:assigned_profession", "farmers_future_delight:profession_retention", "farmers_future_delight:village_memory", "farmers_future_delight:food_level", "farmers_future_delight:workstation_unassigned", FFDTradeConfiguration.getAppliedTag()};

    private FFDVillagerConversion() {
    }

    public static Entity onInfection(Entity replacement, EntityLivingBase original) {
        if (!FFDConfig.modernVillagerSystem || replacement.getClass() != EntityZombieVillager.class || original.getClass() != EntityVillager.class || original.field_70170_p.field_72995_K) {
            return replacement;
        }
        EntityVillager villager = (EntityVillager)original;
        FFDZombieVillagerState.capture(villager, (EntityZombieVillager)replacement);
        NBTTagCompound saved = new NBTTagCompound();
        villager.func_70014_b(saved);
        NBTTagCompound snapshot = new NBTTagCompound();
        for (String field : VILLAGER_FIELDS) {
            FFDVillagerConversion.copy(saved, snapshot, field);
        }
        NBTTagCompound data = new NBTTagCompound();
        for (String field : ENTITY_FIELDS) {
            FFDVillagerConversion.copy(villager.getEntityData(), data, field);
        }
        snapshot.func_74782_a("ForgeData", (NBTBase)data);
        replacement.getEntityData().func_74782_a(SNAPSHOT_TAG, (NBTBase)snapshot);
        return replacement;
    }

    public static Entity onCure(Entity replacement, EntityZombieVillager original) {
        if (!FFDConfig.modernVillagerSystem || replacement.getClass() != EntityVillager.class || original.getClass() != EntityZombieVillager.class || original.field_70170_p.field_72995_K) {
            return replacement;
        }
        EntityVillager villager = (EntityVillager)replacement;
        NBTTagCompound snapshot = FFDVillagerConversion.getMatchingSnapshot(original);
        if (snapshot != null) {
            NBTTagCompound saved = new NBTTagCompound();
            villager.func_70014_b(saved);
            saved.func_179237_a(snapshot);
            villager.func_70037_a(saved);
            NBTTagCompound data = snapshot.func_74775_l("ForgeData");
            for (String field : ENTITY_FIELDS) {
                FFDVillagerConversion.copy(data, villager.getEntityData(), field);
            }
        }
        FFDVillagerTypes.ensureType(villager);
        NBTTagCompound zombie = new NBTTagCompound();
        original.func_70014_b(zombie);
        if (zombie.func_186855_b("ConversionPlayer") && original.field_70170_p.func_152378_a(zombie.func_186857_a("ConversionPlayer")) instanceof EntityPlayerMP) {
            UUID player = zombie.func_186857_a("ConversionPlayer");
            FFDVillagerReputation.add(villager, player, FFDVillagerReputation.Type.MAJOR_POSITIVE, 20);
            FFDVillagerReputation.add(villager, player, FFDVillagerReputation.Type.MINOR_POSITIVE, 25);
        }
        return replacement;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static IEntityLivingData initializeCure(EntityVillager villager, DifficultyInstance difficulty, IEntityLivingData livingData, boolean randomProfession, EntityZombieVillager original) {
        if (!FFDConfig.modernVillagerSystem) {
            return villager.func_190672_a(difficulty, livingData, randomProfession);
        }
        if (villager.getClass() != EntityVillager.class || original.getClass() != EntityZombieVillager.class || original.field_70170_p.field_72995_K) {
            return villager.func_190672_a(difficulty, livingData, randomProfession);
        }
        FFDZombieVillagerState.prepareCure(villager, original);
        CureInitialization previous = CURING.get();
        CURING.set(new CureInitialization(villager, FFDVillagerConversion.getMatchingSnapshot(original) != null, FFDZombieVillagerState.ensureState(original).func_74767_n("modern")));
        try {
            IEntityLivingData iEntityLivingData = villager.func_190672_a(difficulty, livingData, randomProfession);
            return iEntityLivingData;
        }
        finally {
            if (previous == null) {
                CURING.remove();
            } else {
                CURING.set(previous);
            }
        }
    }

    public static boolean preserveCureOffers(EntityVillager villager) {
        if (!FFDConfig.modernVillagerSystem) {
            return false;
        }
        CureInitialization current = CURING.get();
        return current != null && current.villager == villager && current.snapshot;
    }

    public static boolean useLegacyCureOffers(EntityVillager villager) {
        if (!FFDConfig.modernVillagerSystem) {
            return true;
        }
        CureInitialization current = CURING.get();
        return current != null && current.villager == villager && !current.modern;
    }

    public static int selectCureCareer(VillagerRegistry.VillagerProfession profession, Random random, EntityVillager villager) {
        int career;
        if (!FFDConfig.modernVillagerSystem) {
            return profession.getRandomCareer(random);
        }
        CureInitialization current = CURING.get();
        if (current != null && current.villager == villager && (career = ((Integer)ObfuscationReflectionHelper.getPrivateValue(EntityVillager.class, (Object)villager, (String)"field_175563_bv")).intValue()) > 0) {
            return career - 1;
        }
        return FFDProfessionWorkstations.selectBoundCareer(profession, random, villager);
    }

    static NBTTagCompound getMatchingSnapshot(EntityZombieVillager zombie) {
        if (!zombie.getEntityData().func_150297_b(SNAPSHOT_TAG, 10)) {
            return null;
        }
        NBTTagCompound snapshot = zombie.getEntityData().func_74775_l(SNAPSHOT_TAG);
        if (snapshot.func_150297_b("ProfessionName", 8)) {
            if (zombie.getForgeProfession() == null) {
                return null;
            }
            return snapshot.func_74779_i("ProfessionName").equals(String.valueOf(zombie.getForgeProfession().getRegistryName())) ? snapshot : null;
        }
        return snapshot.func_74762_e("Profession") == zombie.func_190736_dl() ? snapshot : null;
    }

    private static void copy(NBTTagCompound source, NBTTagCompound target, String field) {
        NBTBase value = source.func_74781_a(field);
        if (value != null) {
            target.func_74782_a(field, value.func_74737_b());
        }
    }

    private static final class CureInitialization {
        private final EntityVillager villager;
        private final boolean snapshot;
        private final boolean modern;

        private CureInitialization(EntityVillager villager, boolean snapshot, boolean modern) {
            this.villager = villager;
            this.snapshot = snapshot;
            this.modern = modern;
        }
    }
}

