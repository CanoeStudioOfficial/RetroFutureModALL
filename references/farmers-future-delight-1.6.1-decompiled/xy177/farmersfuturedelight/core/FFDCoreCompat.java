/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.launchwrapper.Launch
 */
package xy177.farmersfuturedelight.core;

import java.lang.reflect.Method;
import net.minecraft.launchwrapper.Launch;

public final class FFDCoreCompat {
    private static final String CAVE_BIOMES_HEIGHT_API = "net/celestiald/cavebiomes/api/WorldHeightAPI.class";
    private static final String DEPTHS_UPDATE_HEIGHT_API = "sayys/depthsupdate/core/HeightManager.class";
    private static final String CAVES_NOT_CLIFFS_CORE = "net/celestiald/cavesnotcliffs/core/CavesNotCliffsCorePlugin.class";
    private static final boolean CAVE_BIOMES_API_PRESENT = FFDCoreCompat.detect("net/celestiald/cavebiomes/api/WorldHeightAPI.class");
    private static final boolean DEPTHS_UPDATE_HEIGHT_CORE_PRESENT = FFDCoreCompat.detect("sayys/depthsupdate/core/HeightManager.class");
    private static final boolean CAVES_NOT_CLIFFS_PRESENT = FFDCoreCompat.detect("net/celestiald/cavesnotcliffs/core/CavesNotCliffsCorePlugin.class");

    private FFDCoreCompat() {
    }

    public static boolean isCaveBiomesApiPresent() {
        return CAVE_BIOMES_API_PRESENT;
    }

    public static boolean isDepthsUpdateHeightCorePresent() {
        return DEPTHS_UPDATE_HEIGHT_CORE_PRESENT;
    }

    public static boolean isCavesNotCliffsPresent() {
        return CAVES_NOT_CLIFFS_PRESENT;
    }

    public static boolean isFutureMcCorePresent() {
        return FFDCoreCompat.detect("thedarkcolour/futuremc/asm/CoreTransformer.class");
    }

    public static boolean isFluidloggedRendererPluginPresent() {
        return FFDCoreCompat.detect("git/jbredwards/fluidlogged_api/mod/asm/plugins/vanilla/client/PluginBlockFluidRenderer.class");
    }

    public static boolean isFluidloggedBlockPluginPresent() {
        return FFDCoreCompat.detect("git/jbredwards/fluidlogged_api/mod/asm/plugins/vanilla/block/PluginBlock.class");
    }

    public static boolean isFluidloggedEntityRendererPluginPresent() {
        return FFDCoreCompat.detect("git/jbredwards/fluidlogged_api/mod/asm/plugins/vanilla/client/PluginEntityRenderer.class");
    }

    public static boolean isFutureMcBlockOutlinePresent() {
        return FFDCoreCompat.isFutureMcCorePresent() && !FFDCoreCompat.detect("org/vivecraft/main/VivecraftMain.class");
    }

    public static void validateCaveBiomesHeightRange(int expectedMinY, int expectedMaxY) {
        if (!CAVE_BIOMES_API_PRESENT) {
            return;
        }
        try {
            Class<?> api = Class.forName("net.celestiald.cavebiomes.api.WorldHeightAPI", true, (ClassLoader)Launch.classLoader);
            Method getMinY = api.getMethod("getMinY", new Class[0]);
            Method getMaxY = api.getMethod("getMaxY", new Class[0]);
            int actualMinY = ((Number)getMinY.invoke(null, new Object[0])).intValue();
            int actualMaxY = ((Number)getMaxY.invoke(null, new Object[0])).intValue();
            if (actualMinY != expectedMinY || actualMaxY != expectedMaxY) {
                throw new IllegalStateException("Farmer's Future Delight requires Cave Biomes API world height " + expectedMinY + ".." + expectedMaxY + ", but config/cavebiomesapi.cfg currently selects " + actualMinY + ".." + actualMaxY + '.');
            }
        }
        catch (ReflectiveOperationException exception) {
            throw new IllegalStateException("Farmer's Future Delight could not read the Cave Biomes API world height.", exception);
        }
    }

    public static void validateDepthsUpdateHeightRange(int expectedMinY, int expectedMaxY) {
        if (!DEPTHS_UPDATE_HEIGHT_CORE_PRESENT) {
            return;
        }
        try {
            Class<?> manager = Class.forName("sayys.depthsupdate.core.HeightManager", true, (ClassLoader)Launch.classLoader);
            Method isExtended = manager.getMethod("isExtended", Integer.TYPE);
            if (!((Boolean)isExtended.invoke(null, 0)).booleanValue()) {
                throw new IllegalStateException("Farmer's Future Delight requires Depths Update height extension to include dimension 0.");
            }
            Object context = manager.getMethod("get", Integer.TYPE).invoke(null, 0);
            int actualMinY = ((Number)context.getClass().getMethod("minY", new Class[0]).invoke(context, new Object[0])).intValue();
            int actualMaxY = ((Number)context.getClass().getMethod("maxY", new Class[0]).invoke(context, new Object[0])).intValue();
            if (actualMinY != expectedMinY || actualMaxY != expectedMaxY) {
                throw new IllegalStateException("Farmer's Future Delight requires Depths Update world height " + expectedMinY + ".." + expectedMaxY + ", but config/depthsupdate.cfg currently selects " + actualMinY + ".." + actualMaxY + '.');
            }
        }
        catch (ReflectiveOperationException exception) {
            throw new IllegalStateException("Farmer's Future Delight could not read the Depths Update world height.", exception);
        }
    }

    private static boolean detect(String resource) {
        try {
            return Launch.classLoader != null && Launch.classLoader.getResource(resource) != null;
        }
        catch (Throwable ignored) {
            return false;
        }
    }
}

