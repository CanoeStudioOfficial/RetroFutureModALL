package com.canoestudio.retrofuturecore.common.entity.ai;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.AbstractIllager;
import net.minecraft.entity.passive.EntityVillager;

import com.canoestudio.retrofuturecore.common.RFCConfig;
import com.canoestudio.retrofuturecore.common.entity.EntityRavager;

public final class RFCIllagerTargets {
    private RFCIllagerTargets() {
    }

    public static boolean ignores(EntityLiving attacker, EntityLivingBase target) {
        return RFCConfig.illagersIgnoreBabyVillagers
                && attacker instanceof AbstractIllager
                && !(attacker instanceof EntityRavager)
                && target instanceof EntityVillager
                && ((EntityVillager) target).isChild();
    }

    public static boolean ignoresCurrent(EntityLiving attacker,
                                         EntityLivingBase goalTarget) {
        EntityLivingBase current = attacker.getAttackTarget();
        return ignores(attacker, current != null ? current : goalTarget);
    }
}
