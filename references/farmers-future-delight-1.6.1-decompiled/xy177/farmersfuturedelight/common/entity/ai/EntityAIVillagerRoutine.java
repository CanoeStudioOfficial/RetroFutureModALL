/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.util.math.BlockPos
 */
package xy177.farmersfuturedelight.common.entity.ai;

import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.util.math.BlockPos;
import xy177.farmersfuturedelight.common.registry.FFDVillagerHomes;
import xy177.farmersfuturedelight.common.registry.FFDVillagerRoutines;
import xy177.farmersfuturedelight.common.registry.FFDWorkstationLifecycle;

public final class EntityAIVillagerRoutine
extends EntityAIBase {
    private final EntityVillager villager;
    private BlockPos target;
    private FFDVillagerRoutines.Activity activity;
    private int nextPath;
    private int remaining;
    private long nextWorkVisit;
    private boolean seekingWork;

    public EntityAIVillagerRoutine(EntityVillager villager) {
        this.villager = villager;
        this.func_75248_a(3);
    }

    public boolean func_75250_a() {
        double range;
        if (this.villager.func_70940_q() || this.villager.func_175446_cd() || this.villager.func_70090_H() || this.villager.func_184218_aH()) {
            return false;
        }
        this.activity = FFDVillagerRoutines.getActivity(this.villager);
        boolean bl = this.seekingWork = (this.activity == FFDVillagerRoutines.Activity.IDLE || this.activity == FFDVillagerRoutines.Activity.WORK) && FFDWorkstationLifecycle.getPotentialWorkstation(this.villager) != null;
        if (this.activity == FFDVillagerRoutines.Activity.WORK && this.villager.field_70170_p.func_82737_E() < this.nextWorkVisit) {
            return false;
        }
        Object object = this.activity == FFDVillagerRoutines.Activity.REST ? FFDVillagerHomes.getHome(this.villager) : (this.seekingWork ? FFDWorkstationLifecycle.getPotentialWorkstation(this.villager) : (this.activity == FFDVillagerRoutines.Activity.WORK ? FFDWorkstationLifecycle.getWorkstation(this.villager) : (this.target = this.activity == FFDVillagerRoutines.Activity.MEET ? FFDVillagerRoutines.getMeeting(this.villager) : null)));
        if (this.target == null || !this.villager.field_70170_p.func_175667_e(this.target)) {
            return false;
        }
        double d = this.seekingWork ? 2.0 : (this.activity == FFDVillagerRoutines.Activity.MEET ? 6.0 : (range = this.activity == FFDVillagerRoutines.Activity.WORK ? 1.73 : 0.0));
        return this.activity == FFDVillagerRoutines.Activity.REST || (this.seekingWork ? this.villager.func_174831_c(this.target) >= range * range : this.villager.func_174831_c(this.target) > range * range);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean func_75253_b() {
        if (this.activity != FFDVillagerRoutines.Activity.WORK && !this.seekingWork) {
            if (--this.remaining <= 0) return false;
        }
        if (this.villager.func_70940_q()) return false;
        if (!this.villager.func_70089_S()) return false;
        if (this.villager.func_70090_H()) return false;
        if (this.villager.func_184218_aH()) return false;
        if (this.activity != FFDVillagerRoutines.getActivity(this.villager)) {
            return false;
        }
        BlockPos current = this.activity == FFDVillagerRoutines.Activity.REST ? FFDVillagerHomes.getHome(this.villager) : (this.seekingWork ? FFDWorkstationLifecycle.getPotentialWorkstation(this.villager) : (this.activity == FFDVillagerRoutines.Activity.WORK ? FFDWorkstationLifecycle.getWorkstation(this.villager) : FFDVillagerRoutines.getMeeting(this.villager)));
        if (!this.target.equals((Object)current)) return false;
        if (!this.villager.field_70170_p.func_175667_e(this.target)) {
            return false;
        }
        if (this.activity == FFDVillagerRoutines.Activity.REST) return true;
        if (this.seekingWork) {
            if (!(this.villager.func_174831_c(this.target) >= 4.0)) return false;
            return true;
        } else {
            double d = this.villager.func_174831_c(this.target);
            double d2 = this.activity == FFDVillagerRoutines.Activity.MEET ? 36.0 : 2.9929;
            if (!(d > d2)) return false;
        }
        return true;
    }

    public void func_75249_e() {
        this.remaining = 1200;
        this.nextPath = 0;
    }

    public void func_75246_d() {
        if (this.activity == FFDVillagerRoutines.Activity.REST && FFDVillagerHomes.isSleeping(this.villager)) {
            return;
        }
        if (this.activity == FFDVillagerRoutines.Activity.REST && FFDVillagerHomes.startSleeping(this.villager)) {
            return;
        }
        if ((this.activity == FFDVillagerRoutines.Activity.WORK || this.seekingWork) && !FFDWorkstationLifecycle.tickWorkstationTravel(this.villager, this.target)) {
            return;
        }
        if (--this.nextPath > 0 || !FFDVillagerHomes.canNavigate(this.villager, this.target)) {
            return;
        }
        this.nextPath = 40 + this.villager.func_70681_au().nextInt(40);
        if (this.activity == FFDVillagerRoutines.Activity.WORK || this.seekingWork) {
            this.villager.func_70661_as().func_75484_a(FFDWorkstationLifecycle.findWorkstationPath(this.villager, this.target), 0.5);
            return;
        }
        this.villager.func_70661_as().func_75492_a((double)this.target.func_177958_n() + 0.5, (double)this.target.func_177956_o(), (double)this.target.func_177952_p() + 0.5, 0.5);
    }

    public void func_75251_c() {
        this.villager.func_70661_as().func_75499_g();
        if (this.activity == FFDVillagerRoutines.Activity.REST && this.remaining <= 0 && this.target != null) {
            FFDVillagerHomes.abandonUnreachableHome(this.villager, this.target);
        }
        if (this.activity == FFDVillagerRoutines.Activity.WORK) {
            this.nextWorkVisit = this.villager.field_70170_p.func_82737_E() + 300L;
        }
        if (this.activity == FFDVillagerRoutines.Activity.REST && FFDVillagerRoutines.getActivity(this.villager) != FFDVillagerRoutines.Activity.REST) {
            FFDVillagerHomes.wake(this.villager);
        }
        this.target = null;
    }
}

