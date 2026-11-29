/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraftforge.fml.common.Loader
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.common.compat;

import java.lang.reflect.Method;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.Loader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class FFDWingsCompat {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Wings Compat");

    private FFDWingsCompat() {
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean hasFlightPose(EntityPlayer player) {
        FlightAccess access = Wings.access;
        if (access == null) {
            return false;
        }
        try {
            Object flight = access.getFlight.invoke(null, player);
            if (flight == null) return false;
            if ((Boolean)access.isFlying.invoke(flight, new Object[0]) != false) return true;
            if (((Float)access.flyingAmount.invoke(flight, Float.valueOf(0.0f))).floatValue() > 0.0f) return true;
            Object[] objectArray = new Object[]{Float.valueOf(1.0f)};
            if (!(((Float)access.flyingAmount.invoke(flight, objectArray)).floatValue() > 0.0f)) return false;
            return true;
        }
        catch (LinkageError | ReflectiveOperationException | RuntimeException exception) {
            Wings.access = null;
            LOGGER.warn("Unable to read Wings flight pose", exception);
            return false;
        }
    }

    private static final class FlightAccess {
        private final Method getFlight;
        private final Method isFlying;
        private final Method flyingAmount;

        private FlightAccess() throws ReflectiveOperationException {
            Class<?> flights = Class.forName("me.paulf.wings.server.flight.Flights");
            Class<?> flight = Class.forName("me.paulf.wings.server.flight.Flight");
            this.getFlight = flights.getMethod("get", EntityPlayer.class);
            this.isFlying = flight.getMethod("isFlying", new Class[0]);
            this.flyingAmount = flight.getMethod("getFlyingAmount", Float.TYPE);
        }
    }

    private static final class Wings {
        private static volatile FlightAccess access = Wings.findFlightAccess();

        private Wings() {
        }

        private static FlightAccess findFlightAccess() {
            if (!Loader.isModLoaded((String)"wings")) {
                return null;
            }
            try {
                return new FlightAccess();
            }
            catch (LinkageError | ReflectiveOperationException | RuntimeException exception) {
                LOGGER.warn("Unable to initialize Wings flight pose compatibility", exception);
                return null;
            }
        }
    }
}

