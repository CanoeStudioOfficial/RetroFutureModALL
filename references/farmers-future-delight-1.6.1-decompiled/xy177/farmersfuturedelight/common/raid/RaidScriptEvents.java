/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.world.WorldServer
 *  net.minecraftforge.fml.common.FMLCommonHandler
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.common.gameevent.TickEvent$ServerTickEvent
 */
package xy177.farmersfuturedelight.common.raid;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import xy177.farmersfuturedelight.api.raid.RaidEventContext;
import xy177.farmersfuturedelight.common.raid.FFDRaidManager;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class RaidScriptEvents {
    private static final List<Listener> LISTENERS = new ArrayList<Listener>();
    private static final List<Deferred> DEFERRED = new ArrayList<Deferred>();
    private static int dispatchDepth;

    private RaidScriptEvents() {
    }

    public static synchronized void listen(Listener listener) {
        LISTENERS.add(listener);
    }

    public static boolean isDispatching() {
        return dispatchDepth > 0;
    }

    static synchronized void defer(WorldServer world, Runnable action) {
        DEFERRED.add(new Deferred(world, action));
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @SubscribeEvent
    public static void tick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.START) {
            return;
        }
        Class<RaidScriptEvents> clazz = RaidScriptEvents.class;
        synchronized (RaidScriptEvents.class) {
            if (DEFERRED.isEmpty()) {
                // ** MonitorExit[var2_1] (shouldn't be in output)
                return;
            }
            ArrayList<Deferred> pending = new ArrayList<Deferred>(DEFERRED);
            DEFERRED.clear();
            // ** MonitorExit[var2_1] (shouldn't be in output)
            MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
            for (Deferred deferred : pending) {
                if (server == null || deferred.world.func_73046_m() != server || server.func_71218_a(((Deferred)deferred).world.field_73011_w.getDimension()) != deferred.world) continue;
                try {
                    deferred.action.run();
                }
                catch (RuntimeException exception) {
                    FFDRaidManager.LOGGER.error("Deferred raid script operation failed", (Throwable)exception);
                }
            }
            return;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static void post(EntityPlayerMP player, RaidEventContext context, String phase, int wave, String result) {
        Class<RaidScriptEvents> clazz = RaidScriptEvents.class;
        synchronized (RaidScriptEvents.class) {
            ArrayList<Listener> listeners = new ArrayList<Listener>(LISTENERS);
            // ** MonitorExit[var6_5] (shouldn't be in output)
            ++dispatchDepth;
            try {
                for (Listener listener : listeners) {
                    try {
                        listener.accept(player, context, phase, wave, result);
                    }
                    catch (RuntimeException exception) {
                        FFDRaidManager.LOGGER.error("Raid script callback failed for {} / {} / {}", (Object)context.getEventId(), (Object)context.getInstanceId(), (Object)phase, (Object)exception);
                    }
                }
            }
            finally {
                --dispatchDepth;
            }
            return;
        }
    }

    private static final class Deferred {
        private final WorldServer world;
        private final Runnable action;

        private Deferred(WorldServer world, Runnable action) {
            this.world = world;
            this.action = action;
        }
    }

    public static interface Listener {
        public void accept(EntityPlayerMP var1, RaidEventContext var2, String var3, int var4, String var5);
    }
}

