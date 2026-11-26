package com.canoestudio.retrofuturecore.common.registry;

import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.nbt.NBTTagCompound;
import com.canoestudio.retrofuturecore.common.RFCConfig;

public final class RFCVillagerProfessionRetention {
    public static final String STATE_TAG = "retrofuturecore:profession_retention";
    private static final String ASSIGNED_TAG = "retrofuturecore:assigned_profession";

    private RFCVillagerProfessionRetention() {
    }

    public static void onExplicitProfession(EntityVillager villager) {
        if (!RFCConfig.modernVillagerSystem || villager.world == null || villager.world.isRemote) return;
        villager.getEntityData().setTag(STATE_TAG, new NBTTagCompound());
        villager.getEntityData().removeTag(ASSIGNED_TAG);
    }

    public static void restore(EntityVillager villager, NBTTagCompound saved) {
        if (!RFCConfig.modernVillagerSystem) return;
        NBTTagCompound data = villager.getEntityData();
        if (saved.hasKey(STATE_TAG, 10)) data.setTag(STATE_TAG, saved.getCompoundTag(STATE_TAG).copy());
        else {
            NBTTagCompound state = new NBTTagCompound();
            state.setBoolean("released", saved.hasKey(ASSIGNED_TAG, 8)
                    || saved.getBoolean("retrofuturecore:workstation_unassigned"));
            data.setTag(STATE_TAG, state);
        }
        if (saved.hasKey(ASSIGNED_TAG, 8)) data.setString(ASSIGNED_TAG, saved.getString(ASSIGNED_TAG));
        else data.removeTag(ASSIGNED_TAG);
    }

    public static void initialize(EntityVillager villager) {
        if (!RFCConfig.modernVillagerSystem) return;
        NBTTagCompound data = villager.getEntityData();
        if (!data.hasKey(STATE_TAG, 10)) {
            NBTTagCompound state = new NBTTagCompound();
            state.setBoolean("released", data.hasKey(ASSIGNED_TAG, 8)
                    || RFCProfessionWorkstations.isProfessionUnassigned(villager));
            data.setTag(STATE_TAG, state);
        }
        if (RFCProfessionWorkstations.getExistingProfessionMode() == 3
                && !RFCProfessionWorkstations.isProfessionUnassigned(villager)) release(villager);
    }

    public static boolean isProtected(EntityVillager villager) {
        return RFCConfig.modernVillagerSystem && !RFCProfessionWorkstations.isProfessionUnassigned(villager)
                && RFCProfessionWorkstations.getExistingProfessionMode() != 3
                && !villager.getEntityData().getCompoundTag(STATE_TAG).getBoolean("released");
    }

    public static void release(EntityVillager villager) {
        if (!RFCConfig.modernVillagerSystem) return;
        NBTTagCompound state = new NBTTagCompound();
        state.setBoolean("released", true);
        villager.getEntityData().setTag(STATE_TAG, state);
        if (!RFCProfessionWorkstations.isProfessionUnassigned(villager)
                && villager.getProfessionForge() != null) {
            villager.getEntityData().setString(ASSIGNED_TAG,
                    villager.getProfessionForge().getRegistryName() + "/"
                            + RFCProfessionWorkstations.getCareerName(villager));
        }
    }
}
