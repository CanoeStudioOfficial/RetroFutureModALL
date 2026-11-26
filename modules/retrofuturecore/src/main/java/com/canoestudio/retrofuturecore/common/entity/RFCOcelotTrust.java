package com.canoestudio.retrofuturecore.common.entity;

import net.minecraft.entity.passive.EntityOcelot;

public final class RFCOcelotTrust {
    private static final String TRUSTING = "RFCTrusting";

    private RFCOcelotTrust() {
    }

    public static boolean isTrusting(EntityOcelot ocelot) {
        return ocelot.getEntityData().getBoolean(TRUSTING);
    }

    public static void setTrusting(EntityOcelot ocelot, boolean trusting) {
        ocelot.getEntityData().setBoolean(TRUSTING, trusting);
    }
}
