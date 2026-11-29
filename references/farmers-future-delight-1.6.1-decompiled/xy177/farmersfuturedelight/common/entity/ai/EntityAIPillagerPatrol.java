/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 */
package xy177.farmersfuturedelight.common.entity.ai;

import java.util.List;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import xy177.farmersfuturedelight.common.entity.EntityPillager;
import xy177.farmersfuturedelight.common.raid.FFDRaidCaptains;
import xy177.farmersfuturedelight.common.raid.FFDRaidManager;

public final class EntityAIPillagerPatrol
extends EntityAIBase {
    private static final String PATROL_TAG = "farmers_future_delight:configured_patrol";
    private final EntityLiving pillager;
    private long cooldownUntil = -1L;

    public EntityAIPillagerPatrol(EntityPillager pillager) {
        this((EntityLiving)pillager);
    }

    public EntityAIPillagerPatrol(EntityLiving pillager) {
        this.pillager = pillager;
        this.func_75248_a(1);
    }

    public boolean func_75250_a() {
        return EntityAIPillagerPatrol.isPatrolling(this.pillager) && EntityAIPillagerPatrol.getPatrolTarget(this.pillager) != null && this.pillager.func_70638_az() == null && this.pillager.func_184179_bs() == null && !FFDRaidManager.isParticipant((EntityLivingBase)this.pillager) && this.pillager.field_70170_p.func_82737_E() >= this.cooldownUntil;
    }

    public void func_75246_d() {
        if (!this.pillager.func_70661_as().func_75500_f()) {
            return;
        }
        List companions = this.pillager.field_70170_p.func_175647_a(EntityLiving.class, this.pillager.func_174813_aQ().func_186662_g(16.0), candidate -> candidate != this.pillager && (candidate instanceof EntityPillager || EntityAIPillagerPatrol.isPatrolling(candidate)) && candidate.func_70089_S() && !FFDRaidManager.isParticipant((EntityLivingBase)candidate));
        if (companions.isEmpty()) {
            EntityAIPillagerPatrol.setPatrolling(this.pillager, false);
            return;
        }
        boolean leader = FFDRaidCaptains.isLeader((EntityLivingBase)this.pillager);
        BlockPos patrolTarget = EntityAIPillagerPatrol.getPatrolTarget(this.pillager);
        if (leader && this.pillager.func_174831_c(patrolTarget) < 100.0) {
            EntityAIPillagerPatrol.findPatrolTarget(this.pillager);
            return;
        }
        Vec3d destination = new Vec3d((double)patrolTarget.func_177958_n() + 0.5, (double)patrolTarget.func_177956_o(), (double)patrolTarget.func_177952_p() + 0.5);
        Vec3d current = this.pillager.func_174791_d();
        Vec3d offset = current.func_178788_d(destination);
        destination = offset.func_178785_b(90.0f).func_186678_a(0.4).func_178787_e(destination);
        Vec3d movement = destination.func_178788_d(current).func_72432_b().func_186678_a(10.0).func_178787_e(current);
        BlockPos column = new BlockPos(movement);
        if (!this.pillager.field_70170_p.func_175667_e(column)) {
            return;
        }
        BlockPos pathTarget = this.pillager.field_70170_p.func_175672_r(column);
        if (!this.pillager.func_70661_as().func_75492_a((double)pathTarget.func_177958_n(), (double)pathTarget.func_177956_o(), (double)pathTarget.func_177952_p(), leader ? 0.595 : 0.7)) {
            BlockPos alternative = this.pillager.func_180425_c().func_177982_a(-8 + this.pillager.func_70681_au().nextInt(16), 0, -8 + this.pillager.func_70681_au().nextInt(16));
            if (this.pillager.field_70170_p.func_175667_e(alternative)) {
                BlockPos randomTarget = this.pillager.field_70170_p.func_175672_r(alternative);
                this.pillager.func_70661_as().func_75492_a((double)randomTarget.func_177958_n(), (double)randomTarget.func_177956_o(), (double)randomTarget.func_177952_p(), 0.7);
            }
            this.cooldownUntil = this.pillager.field_70170_p.func_82737_E() + 200L;
        } else if (leader) {
            for (EntityLiving companion : companions) {
                EntityAIPillagerPatrol.setPatrolTarget(companion, pathTarget);
            }
        }
    }

    public static boolean isPatrolling(EntityLiving entity) {
        return entity instanceof EntityPillager ? ((EntityPillager)entity).isPatrolling() : entity.getEntityData().func_74775_l(PATROL_TAG).func_74767_n("active");
    }

    public static BlockPos getPatrolTarget(EntityLiving entity) {
        if (entity instanceof EntityPillager) {
            return ((EntityPillager)entity).getPatrolTarget();
        }
        NBTTagCompound data = entity.getEntityData().func_74775_l(PATROL_TAG);
        return data.func_150297_b("target", 4) ? BlockPos.func_177969_a((long)data.func_74763_f("target")) : null;
    }

    public static void setPatrolTarget(EntityLiving entity, BlockPos target) {
        if (entity instanceof EntityPillager) {
            ((EntityPillager)entity).setPatrolTarget(target);
        } else {
            NBTTagCompound data = entity.getEntityData().func_74775_l(PATROL_TAG);
            data.func_74772_a("target", target.func_177986_g());
            data.func_74757_a("active", true);
            entity.getEntityData().func_74782_a(PATROL_TAG, (NBTBase)data);
        }
    }

    public static void findPatrolTarget(EntityLiving entity) {
        if (entity instanceof EntityPillager) {
            ((EntityPillager)entity).findPatrolTarget();
        } else {
            EntityAIPillagerPatrol.setPatrolTarget(entity, entity.func_180425_c().func_177982_a(-500 + entity.func_70681_au().nextInt(1000), 0, -500 + entity.func_70681_au().nextInt(1000)));
        }
    }

    private static void setPatrolling(EntityLiving entity, boolean active) {
        if (entity instanceof EntityPillager) {
            ((EntityPillager)entity).setPatrolling(active);
        } else {
            NBTTagCompound data = entity.getEntityData().func_74775_l(PATROL_TAG);
            data.func_74757_a("active", active);
            entity.getEntityData().func_74782_a(PATROL_TAG, (NBTBase)data);
        }
    }
}

