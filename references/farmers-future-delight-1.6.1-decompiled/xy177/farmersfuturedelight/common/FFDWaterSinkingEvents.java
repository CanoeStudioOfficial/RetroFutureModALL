/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.pathfinding.PathNavigateGround
 *  net.minecraftforge.event.entity.living.LivingEvent$LivingUpdateEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package xy177.farmersfuturedelight.common;

import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xy177.farmersfuturedelight.core.FFDGameplayHooks;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDWaterSinkingEvents {
    private static final Map<PathNavigateGround, Boolean> SWIMMING_NAVIGATORS = new WeakHashMap<PathNavigateGround, Boolean>();

    private FFDWaterSinkingEvents() {
    }

    @SubscribeEvent
    public static void onLivingUpdate(LivingEvent.LivingUpdateEvent event) {
        EntityLivingBase entity = event.getEntityLiving();
        if (entity.field_70170_p.field_72995_K || !(entity instanceof EntityLiving)) {
            return;
        }
        EntityLiving living = (EntityLiving)entity;
        if (!(living.func_70661_as() instanceof PathNavigateGround)) {
            return;
        }
        PathNavigateGround navigator = (PathNavigateGround)living.func_70661_as();
        if (FFDGameplayHooks.shouldSinkInWater(entity)) {
            if (!SWIMMING_NAVIGATORS.containsKey(navigator)) {
                SWIMMING_NAVIGATORS.put(navigator, navigator.func_179684_h());
                navigator.func_75499_g();
            }
            navigator.func_179693_d(false);
        } else {
            Boolean canSwim = SWIMMING_NAVIGATORS.remove(navigator);
            if (canSwim != null) {
                navigator.func_179693_d(canSwim.booleanValue());
                navigator.func_75499_g();
            }
        }
    }
}

