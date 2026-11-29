/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityCreature
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.RandomPositionGenerator
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 */
package xy177.farmersfuturedelight.common.entity.ai;

import java.lang.ref.WeakReference;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.RandomPositionGenerator;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import xy177.farmersfuturedelight.common.registry.FFDVillagerHomes;
import xy177.farmersfuturedelight.common.registry.FFDVillagerReputation;
import xy177.farmersfuturedelight.common.registry.FFDVillagerRoutines;
import xy177.farmersfuturedelight.common.registry.FFDWorkstationLifecycle;

public final class EntityAIVillagerSocial
extends EntityAIBase {
    private static final Map<EntityVillager, WeakReference<EntityVillager>> CHASING = new WeakHashMap<EntityVillager, WeakReference<EntityVillager>>();
    private final EntityVillager villager;
    private EntityVillager target;
    private Vec3d escape;
    private FFDVillagerRoutines.Activity activity;
    private long expires;
    private int nextPath;

    public EntityAIVillagerSocial(EntityVillager villager) {
        this.villager = villager;
        this.func_75248_a(3);
    }

    public boolean func_75250_a() {
        boolean playing;
        this.activity = FFDVillagerRoutines.getActivity(this.villager);
        if (!EntityAIVillagerSocial.available(this.villager) || !this.villager.func_70661_as().func_75500_f()) {
            return false;
        }
        boolean bl = playing = this.villager.func_70631_g_() && this.activity == FFDVillagerRoutines.Activity.PLAY;
        if (!playing && this.activity != FFDVillagerRoutines.Activity.IDLE && this.activity != FFDVillagerRoutines.Activity.MEET) {
            return false;
        }
        if (this.villager.func_70681_au().nextInt(playing ? 10 : (this.activity == FFDVillagerRoutines.Activity.MEET ? 100 : 10)) != 0) {
            return false;
        }
        BlockPos meeting = FFDVillagerRoutines.getMeeting(this.villager);
        if (!playing && this.activity == FFDVillagerRoutines.Activity.MEET && (meeting == null || this.villager.func_174831_c(meeting) >= 16.0)) {
            return false;
        }
        double range = playing ? 16.0 : 8.0;
        List peers = this.villager.field_70170_p.func_175647_a(EntityVillager.class, this.villager.func_174813_aQ().func_186662_g(range), other -> other != this.villager && other.getClass() == EntityVillager.class && EntityAIVillagerSocial.available(other) && other.func_70631_g_() == this.villager.func_70631_g_() && this.villager.func_70685_l((Entity)other));
        if (!playing && this.activity == FFDVillagerRoutines.Activity.MEET) {
            peers.removeIf(other -> this.villager.func_70068_e((Entity)other) > 32.0);
        }
        if (peers.isEmpty() || !FFDVillagerHomes.canNavigate(this.villager, this.villager.func_180425_c())) {
            return false;
        }
        peers.sort(Comparator.comparingDouble(arg_0 -> ((EntityVillager)this.villager).func_70068_e(arg_0)));
        this.target = null;
        this.escape = null;
        if (playing) {
            for (EntityVillager peer : peers) {
                if (EntityAIVillagerSocial.chasedBy(peer) != this.villager) continue;
                for (int attempt = 0; attempt < 10; ++attempt) {
                    Vec3d candidate = RandomPositionGenerator.func_75463_a((EntityCreature)this.villager, (int)20, (int)8);
                    if (candidate == null || !this.nearVillage(new BlockPos(candidate))) continue;
                    this.escape = candidate;
                    return true;
                }
                return false;
            }
            HashMap<EntityVillager, Integer> chasers = new HashMap<EntityVillager, Integer>();
            for (EntityVillager peer : peers) {
                EntityVillager chased = EntityAIVillagerSocial.chasedBy(peer);
                if (chased == null || chased == this.villager || !peers.contains(chased)) continue;
                chasers.merge(chased, 1, Integer::sum);
            }
            this.target = chasers.entrySet().stream().filter(entry -> (Integer)entry.getValue() <= 5).min(Comparator.comparingInt(Map.Entry::getValue)).map(Map.Entry::getKey).orElse(null);
        }
        if (this.target == null) {
            this.target = (EntityVillager)peers.get(0);
        }
        return true;
    }

    private static EntityVillager chasedBy(EntityVillager chaser) {
        WeakReference<EntityVillager> reference = CHASING.get(chaser);
        return reference == null ? null : (EntityVillager)reference.get();
    }

    private boolean nearVillage(BlockPos position) {
        BlockPos[] remembered;
        for (BlockPos poi : remembered = new BlockPos[]{FFDVillagerHomes.getHome(this.villager), FFDWorkstationLifecycle.getWorkstation(this.villager), FFDVillagerRoutines.getMeeting(this.villager)}) {
            int distance;
            if (poi == null || (distance = Math.abs((position.func_177958_n() >> 4) - (poi.func_177958_n() >> 4)) + Math.abs((position.func_177956_o() >> 4) - (poi.func_177956_o() >> 4)) + Math.abs((position.func_177952_p() >> 4) - (poi.func_177952_p() >> 4))) > 1) continue;
            return true;
        }
        return this.villager.field_70170_p.func_175714_ae().func_176056_a(position, 0) != null;
    }

    private static boolean available(EntityVillager entity) {
        return entity.func_70089_S() && !entity.func_175446_cd() && !entity.func_70940_q() && !entity.func_184218_aH() && !entity.func_70090_H() && !FFDVillagerHomes.isSleeping(entity) && !FFDVillagerRoutines.isPanicking(entity);
    }

    public void func_75249_e() {
        this.expires = this.villager.field_70170_p.func_82737_E() + (this.villager.func_70631_g_() ? 120L : 60L);
        this.nextPath = 0;
        if (this.villager.func_70631_g_() && this.target != null) {
            CHASING.put(this.villager, new WeakReference<EntityVillager>(this.target));
        }
    }

    public boolean func_75253_b() {
        return this.villager.field_70170_p.func_82737_E() <= this.expires && EntityAIVillagerSocial.available(this.villager) && this.activity == FFDVillagerRoutines.getActivity(this.villager) && (this.escape != null ? !this.villager.func_70661_as().func_75500_f() : this.target != null && EntityAIVillagerSocial.available(this.target) && this.target.field_70170_p == this.villager.field_70170_p && this.villager.func_70068_e((Entity)this.target) <= 256.0 && this.villager.func_70685_l((Entity)this.target));
    }

    public void func_75246_d() {
        if (this.target != null) {
            this.villager.func_70671_ap().func_75651_a((Entity)this.target, 10.0f, (float)this.villager.func_70646_bf());
            if (!this.villager.func_70631_g_()) {
                FFDVillagerReputation.socialize(this.villager, this.target);
            }
        }
        if (--this.nextPath > 0) {
            return;
        }
        this.nextPath = 10;
        if (this.escape != null) {
            this.villager.func_70661_as().func_75492_a(this.escape.field_72450_a, this.escape.field_72448_b, this.escape.field_72449_c, 0.6);
        } else if (this.target != null) {
            double range;
            double d = range = this.villager.func_70631_g_() ? 1.0 : 2.0;
            if (this.villager.func_70068_e((Entity)this.target) > range * range) {
                this.villager.func_70661_as().func_75497_a((Entity)this.target, this.villager.func_70631_g_() ? 0.6 : 0.5);
            } else {
                this.villager.func_70661_as().func_75499_g();
            }
        }
    }

    public void func_75251_c() {
        CHASING.remove(this.villager);
        this.villager.func_70661_as().func_75499_g();
        this.target = null;
        this.escape = null;
    }
}

