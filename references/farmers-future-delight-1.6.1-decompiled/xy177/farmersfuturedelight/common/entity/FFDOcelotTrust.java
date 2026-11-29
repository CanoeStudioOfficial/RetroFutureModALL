/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.passive.EntityOcelot
 */
package xy177.farmersfuturedelight.common.entity;

import net.minecraft.entity.passive.EntityOcelot;

public final class FFDOcelotTrust {
    private static final String TRUSTING = "FFDTrusting";

    private FFDOcelotTrust() {
    }

    public static boolean isTrusting(EntityOcelot ocelot) {
        return ocelot.getEntityData().func_74767_n(TRUSTING);
    }

    public static void setTrusting(EntityOcelot ocelot, boolean trusting) {
        ocelot.getEntityData().func_74757_a(TRUSTING, trusting);
    }
}

