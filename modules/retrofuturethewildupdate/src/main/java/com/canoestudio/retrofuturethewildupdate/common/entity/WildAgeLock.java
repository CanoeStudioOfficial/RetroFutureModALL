package com.canoestudio.retrofuturethewildupdate.common.entity;

import net.minecraft.entity.EntityLivingBase;

public final class WildAgeLock {
    private static final String LOCKED = "retrofuturethewildupdate:age_locked";

    private WildAgeLock() {
    }

    public static boolean isLocked(EntityLivingBase entity) {
        return entity.getEntityData().getBoolean(LOCKED);
    }

    public static void applyState(EntityLivingBase entity, boolean locked, int timer) {
        entity.getEntityData().setBoolean(LOCKED, locked);
        entity.getEntityData().setInteger("retrofuturethewildupdate:age_lock_feedback",
                Math.max(0, Math.min(40, timer)));
    }
}
