/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.village.Village
 *  net.minecraft.world.WorldServer
 */
package xy177.farmersfuturedelight.common.registry;

import java.util.HashSet;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.village.Village;
import net.minecraft.world.WorldServer;
import xy177.farmersfuturedelight.common.raid.RaidVillages;
import xy177.farmersfuturedelight.common.registry.FFDProfessionWorkstations;
import xy177.farmersfuturedelight.common.registry.FFDVillagerHomes;
import xy177.farmersfuturedelight.common.registry.FFDVillagerProfessionRetention;
import xy177.farmersfuturedelight.common.registry.FFDWorkstationLifecycle;

public final class FFDVillagerVillageMemory {
    public static final String MEMORY_TAG = "farmers_future_delight:village_memory";

    private FFDVillagerVillageMemory() {
    }

    public static void tick(EntityVillager villager) {
        NBTTagCompound nearby;
        int refreshInterval;
        if (villager.getClass() != EntityVillager.class || !(villager.field_70170_p instanceof WorldServer)) {
            return;
        }
        NBTTagCompound data = villager.getEntityData();
        NBTTagCompound memory = data.func_74775_l(MEMORY_TAG);
        int n = refreshInterval = memory.func_150297_b("dimension", 99) && FFDVillagerVillageMemory.distanceSq(villager, memory) <= 1024.0 ? 100 : 20;
        if (Math.floorMod(villager.field_70173_aa + villager.func_145782_y(), refreshInterval) == 0 && (nearby = FFDVillagerVillageMemory.nearbyVillage(villager)) != null) {
            memory = nearby;
            data.func_74782_a(MEMORY_TAG, (NBTBase)memory);
        }
        if (!memory.func_150297_b("dimension", 99)) {
            return;
        }
        boolean away = memory.func_74762_e("dimension") != villager.field_71093_bK || FFDVillagerVillageMemory.distanceSq(villager, memory) > 1024.0;
        int awayTicks = away ? memory.func_74762_e("awayTicks") + 1 : 0;
        memory.func_74768_a("awayTicks", awayTicks);
        if (awayTicks < 120) {
            return;
        }
        FFDVillagerHomes.release(villager);
        FFDWorkstationLifecycle.clearWorkstation(villager);
        data.func_82580_o("farmers_future_delight:meeting");
        data.func_82580_o(MEMORY_TAG);
        if (FFDProfessionWorkstations.getExistingProfessionMode() == 2) {
            FFDVillagerProfessionRetention.release(villager);
        }
        villager.func_110177_bN();
    }

    private static NBTTagCompound nearbyVillage(EntityVillager villager) {
        WorldServer world = (WorldServer)villager.field_70170_p;
        NBTTagCompound memory = new NBTTagCompound();
        memory.func_74768_a("dimension", villager.field_71093_bK);
        Village village = world.func_175714_ae().func_176056_a(villager.func_180425_c(), 32);
        if (village != null && Math.sqrt(villager.func_174818_b(village.func_180608_a())) > (double)village.func_75568_b() + 32.0) {
            village = null;
        }
        if (village != null) {
            memory.func_74772_a("legacyCenter", village.func_180608_a().func_177986_g());
            memory.func_74768_a("legacyRadius", village.func_75568_b());
        }
        NBTTagList sections = new NBTTagList();
        HashSet<BlockPos> unique = new HashSet<BlockPos>();
        for (BlockPos position : RaidVillages.occupied(world, villager.func_180425_c(), 3)) {
            BlockPos section = new BlockPos(position.func_177958_n() >> 4, position.func_177956_o() >> 4, position.func_177952_p() >> 4);
            if (FFDVillagerVillageMemory.sectionDistanceSq(villager, section) > 1024.0 || !unique.add(section)) continue;
            NBTTagCompound source = new NBTTagCompound();
            source.func_74772_a("section", section.func_177986_g());
            sections.func_74742_a((NBTBase)source);
        }
        memory.func_74782_a("sections", (NBTBase)sections);
        return village == null && sections.func_74745_c() == 0 ? null : memory;
    }

    private static double distanceSq(EntityVillager villager, NBTTagCompound memory) {
        double distance = Double.POSITIVE_INFINITY;
        if (memory.func_150297_b("legacyCenter", 99)) {
            BlockPos center = BlockPos.func_177969_a((long)memory.func_74763_f("legacyCenter"));
            double outside = Math.max(0.0, Math.sqrt(villager.func_174818_b(center)) - (double)memory.func_74762_e("legacyRadius"));
            distance = outside * outside;
        }
        NBTTagList sections = memory.func_150295_c("sections", 10);
        for (int index = 0; index < sections.func_74745_c(); ++index) {
            BlockPos section = BlockPos.func_177969_a((long)sections.func_150305_b(index).func_74763_f("section"));
            distance = Math.min(distance, FFDVillagerVillageMemory.sectionDistanceSq(villager, section));
        }
        return distance;
    }

    private static double sectionDistanceSq(EntityVillager villager, BlockPos section) {
        double offsetX = FFDVillagerVillageMemory.outside(villager.field_70165_t, (double)(section.func_177958_n() - 1) * 16.0, (double)(section.func_177958_n() + 2) * 16.0);
        double offsetY = FFDVillagerVillageMemory.outside(villager.field_70163_u, (double)(section.func_177956_o() - 1) * 16.0, (double)(section.func_177956_o() + 2) * 16.0);
        double offsetZ = FFDVillagerVillageMemory.outside(villager.field_70161_v, (double)(section.func_177952_p() - 1) * 16.0, (double)(section.func_177952_p() + 2) * 16.0);
        return offsetX * offsetX + offsetY * offsetY + offsetZ * offsetZ;
    }

    private static double outside(double value, double min, double max) {
        return Math.max(0.0, Math.max(min - value, value - max));
    }
}

