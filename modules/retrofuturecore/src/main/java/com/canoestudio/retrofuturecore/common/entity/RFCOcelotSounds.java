package com.canoestudio.retrofuturecore.common.entity;

import net.minecraft.entity.passive.EntityOcelot;
import net.minecraft.util.SoundEvent;
import com.canoestudio.retrofuturecore.common.registry.RFCSounds;

public final class RFCOcelotSounds {
    private RFCOcelotSounds() {
    }

    private static boolean enabled(EntityOcelot ocelot) {
        return ocelot.getClass() == EntityOcelot.class
                && com.canoestudio.retrofuturecore.common.RFCConfig.catMode
                        != com.canoestudio.retrofuturecore.common.RFCConfig.FeatureMode.DISABLED;
    }

    public static SoundEvent sound(SoundEvent original, EntityOcelot ocelot, int type) {
        if (!enabled(ocelot)) return original;
        return type == 0 ? RFCSounds.OCELOT_AMBIENT
                : type == 1 ? RFCSounds.OCELOT_HURT : RFCSounds.OCELOT_DEATH;
    }

    public static float volume(float original, EntityOcelot ocelot) {
        return enabled(ocelot) ? 1.0F : original;
    }

    public static int interval(int original, EntityOcelot ocelot) {
        return enabled(ocelot) ? 900 : original;
    }
}
