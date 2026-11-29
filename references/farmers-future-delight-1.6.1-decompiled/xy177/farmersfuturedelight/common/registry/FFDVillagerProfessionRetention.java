/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 */
package xy177.farmersfuturedelight.common.registry;

import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.registry.FFDProfessionWorkstations;

public final class FFDVillagerProfessionRetention {
    public static final String STATE_TAG = "farmers_future_delight:profession_retention";
    private static final String ASSIGNED_TAG = "farmers_future_delight:assigned_profession";

    private FFDVillagerProfessionRetention() {
    }

    public static void onExplicitProfession(EntityVillager villager) {
        if (!FFDConfig.modernVillagerSystem || villager.field_70170_p == null || villager.field_70170_p.field_72995_K) {
            return;
        }
        villager.getEntityData().func_74782_a(STATE_TAG, (NBTBase)new NBTTagCompound());
        villager.getEntityData().func_82580_o(ASSIGNED_TAG);
    }

    public static void restore(EntityVillager villager, NBTTagCompound saved) {
        if (!FFDConfig.modernVillagerSystem) {
            return;
        }
        NBTTagCompound data = villager.getEntityData();
        if (saved.func_150297_b(STATE_TAG, 10)) {
            data.func_74782_a(STATE_TAG, (NBTBase)saved.func_74775_l(STATE_TAG).func_74737_b());
        } else {
            NBTTagCompound state = new NBTTagCompound();
            state.func_74757_a("released", saved.func_150297_b(ASSIGNED_TAG, 8) || saved.func_74767_n("farmers_future_delight:workstation_unassigned"));
            data.func_74782_a(STATE_TAG, (NBTBase)state);
        }
        if (saved.func_150297_b(ASSIGNED_TAG, 8)) {
            data.func_74778_a(ASSIGNED_TAG, saved.func_74779_i(ASSIGNED_TAG));
        } else {
            data.func_82580_o(ASSIGNED_TAG);
        }
    }

    public static void initialize(EntityVillager villager) {
        if (!FFDConfig.modernVillagerSystem) {
            return;
        }
        NBTTagCompound data = villager.getEntityData();
        if (!data.func_150297_b(STATE_TAG, 10)) {
            NBTTagCompound state = new NBTTagCompound();
            state.func_74757_a("released", data.func_150297_b(ASSIGNED_TAG, 8) || FFDProfessionWorkstations.isProfessionUnassigned(villager));
            data.func_74782_a(STATE_TAG, (NBTBase)state);
        }
        if (FFDProfessionWorkstations.getExistingProfessionMode() == 3 && !FFDProfessionWorkstations.isProfessionUnassigned(villager)) {
            FFDVillagerProfessionRetention.release(villager);
        }
    }

    public static boolean isProtected(EntityVillager villager) {
        return FFDConfig.modernVillagerSystem && !FFDProfessionWorkstations.isProfessionUnassigned(villager) && FFDProfessionWorkstations.getExistingProfessionMode() != 3 && !villager.getEntityData().func_74775_l(STATE_TAG).func_74767_n("released");
    }

    public static void release(EntityVillager villager) {
        if (!FFDConfig.modernVillagerSystem) {
            return;
        }
        NBTTagCompound state = new NBTTagCompound();
        state.func_74757_a("released", true);
        villager.getEntityData().func_74782_a(STATE_TAG, (NBTBase)state);
        if (!FFDProfessionWorkstations.isProfessionUnassigned(villager) && villager.getProfessionForge() != null) {
            villager.getEntityData().func_74778_a(ASSIGNED_TAG, villager.getProfessionForge().getRegistryName() + "/" + FFDProfessionWorkstations.getCareerName(villager));
        }
    }
}

