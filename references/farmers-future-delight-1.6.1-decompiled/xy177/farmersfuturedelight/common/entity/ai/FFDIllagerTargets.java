/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.monster.AbstractIllager
 *  net.minecraft.entity.passive.EntityVillager
 */
package xy177.farmersfuturedelight.common.entity.ai;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.AbstractIllager;
import net.minecraft.entity.passive.EntityVillager;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.entity.EntityRavager;

public final class FFDIllagerTargets {
    private FFDIllagerTargets() {
    }

    public static boolean ignores(EntityLiving attacker, EntityLivingBase target) {
        return FFDConfig.illagersIgnoreBabyVillagers && attacker instanceof AbstractIllager && !(attacker instanceof EntityRavager) && target instanceof EntityVillager && ((EntityVillager)target).func_70631_g_();
    }

    public static boolean ignoresCurrent(EntityLiving attacker, EntityLivingBase goalTarget) {
        EntityLivingBase current = attacker.func_70638_az();
        return FFDIllagerTargets.ignores(attacker, current != null ? current : goalTarget);
    }
}

