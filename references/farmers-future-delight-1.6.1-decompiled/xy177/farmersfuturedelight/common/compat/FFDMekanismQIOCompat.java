/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.MinecraftServer
 *  net.minecraftforge.fml.common.Loader
 *  net.minecraftforge.fml.common.ModContainer
 *  net.minecraftforge.fml.common.event.FMLServerStoppingEvent
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.common.compat;

import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.event.FMLServerStoppingEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class FFDMekanismQIOCompat {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Mekanism QIO Compat");

    private FFDMekanismQIOCompat() {
    }

    public static void stopRemainingServices(MinecraftServer server) {
        if (!server.func_152345_ab()) {
            return;
        }
        ModContainer container = (ModContainer)Loader.instance().getIndexedModList().get("mekanismqioprocessing");
        if (container == null || !"10.0.5.221".equals(container.getVersion()) && !"10.0.5.222".equals(container.getVersion())) {
            return;
        }
        Object qio = container.getMod();
        if (qio == null) {
            return;
        }
        try {
            Class<?> planning = Class.forName("mekanism.qioprocessing.common.planning.QIOPlanningService", false, qio.getClass().getClassLoader());
            Object service = planning.getField("INSTANCE").get(null);
            if (planning.getMethod("getExecutor", new Class[0]).invoke(service, new Object[0]) != null) {
                qio.getClass().getMethod("serverStopping", FMLServerStoppingEvent.class).invoke(qio, new FMLServerStoppingEvent(new Object[0]));
                LOGGER.info("Stopped remaining Mekanism QIO services before saving the world");
            }
        }
        catch (ReflectiveOperationException exception) {
            LOGGER.warn("Could not stop the remaining Mekanism QIO services", (Throwable)exception);
        }
    }
}

