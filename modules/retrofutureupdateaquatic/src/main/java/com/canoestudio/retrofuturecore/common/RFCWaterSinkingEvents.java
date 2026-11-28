package com.canoestudio.retrofuturecore.common;

import java.util.Map;
import java.util.WeakHashMap;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraftforge.event.entity.living.LivingEvent.LivingUpdateEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.core.RFCGameplayHooks;
import com.canoestudio.retrofutureupdateaquatic.Tags;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class RFCWaterSinkingEvents {
    private static final Map<PathNavigateGround, Boolean> SWIMMING_NAVIGATORS = new WeakHashMap<>();

    private RFCWaterSinkingEvents() {
    }

    @SubscribeEvent
    public static void onLivingUpdate(LivingUpdateEvent event) {
        EntityLivingBase entity = event.getEntityLiving();
        if (entity.world.isRemote || !(entity instanceof EntityLiving)) {
            return;
        }
        EntityLiving living = (EntityLiving) entity;
        if (!(living.getNavigator() instanceof PathNavigateGround)) {
            return;
        }
        PathNavigateGround navigator = (PathNavigateGround) living.getNavigator();
        if (RFCGameplayHooks.shouldSinkInWater(entity)) {
            if (!SWIMMING_NAVIGATORS.containsKey(navigator)) {
                SWIMMING_NAVIGATORS.put(navigator, navigator.getCanSwim());
                navigator.clearPath();
            }
            navigator.setCanSwim(false);
        } else {
            Boolean canSwim = SWIMMING_NAVIGATORS.remove(navigator);
            if (canSwim != null) {
                navigator.setCanSwim(canSwim);
                navigator.clearPath();
            }
        }
    }
}
