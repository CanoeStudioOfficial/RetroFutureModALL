package com.canoestudio.retrofuturebuzzybees.tweaks;

import com.canoestudio.retrofuturebuzzybees.ModConfig;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.MobEffects;

public final class ElytraStart {

    private ElytraStart() {
    }

    public static boolean on() {
        return Tweaks.on() && ModConfig.tweaks.elytraJump;
    }

    public static double fallSpeed(EntityPlayerMP player) {
        if (on()) {
            return player.isPotionActive(MobEffects.LEVITATION) ? 1.0D : -1.0D;
        }
        return player.motionY;
    }
}
