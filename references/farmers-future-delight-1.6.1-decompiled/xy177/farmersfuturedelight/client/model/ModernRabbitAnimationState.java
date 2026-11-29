/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.passive.EntityRabbit
 *  net.minecraftforge.event.entity.living.LivingEvent$LivingUpdateEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.relauncher.Side
 */
package xy177.farmersfuturedelight.client.model;

import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.entity.passive.EntityRabbit;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;

@Mod.EventBusSubscriber(modid="farmers_future_delight", value={Side.CLIENT})
public final class ModernRabbitAnimationState {
    private static final Map<EntityRabbit, ModernRabbitAnimationState> STATES = new WeakHashMap<EntityRabbit, ModernRabbitAnimationState>();
    private int lastTick = -1;
    private int idleTimeout;
    int idleStart = -1;
    boolean hopping;

    private ModernRabbitAnimationState(EntityRabbit rabbit) {
        this.idleTimeout = rabbit.func_70681_au().nextInt(40) + 180;
    }

    @SubscribeEvent
    public static void tick(LivingEvent.LivingUpdateEvent event) {
        if (event.getEntityLiving().field_70170_p.field_72995_K && event.getEntityLiving().getClass() == EntityRabbit.class && !event.getEntityLiving().func_70631_g_()) {
            ModernRabbitAnimationState.get((EntityRabbit)event.getEntityLiving());
        }
    }

    static ModernRabbitAnimationState get(EntityRabbit rabbit) {
        ModernRabbitAnimationState state = STATES.computeIfAbsent(rabbit, ModernRabbitAnimationState::new);
        if (state.lastTick != rabbit.field_70173_aa) {
            if (state.idleTimeout <= 0 && !rabbit.func_110167_bD() && !rabbit.func_175446_cd()) {
                state.idleTimeout = rabbit.func_70681_au().nextInt(40) + 180;
                state.idleStart = rabbit.field_70173_aa;
            } else if (rabbit.func_175521_o(0.0f) > 0.0f) {
                state.hopping = true;
                state.idleStart = -1;
            } else {
                --state.idleTimeout;
                state.hopping = false;
            }
            state.lastTick = rabbit.field_70173_aa;
        }
        if (rabbit.func_110167_bD()) {
            state.idleStart = -1;
        }
        return state;
    }
}

