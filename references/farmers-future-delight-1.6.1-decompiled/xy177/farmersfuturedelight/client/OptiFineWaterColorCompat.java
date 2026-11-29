/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.client.Minecraft
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.client;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xy177.farmersfuturedelight.client.AquaAcrobaticsWaterCompat;

final class OptiFineWaterColorCompat {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD OptiFine Water Color");
    private static final int BLEND_RADIUS = 1;
    private static final Accessor UNAVAILABLE = new Accessor();
    private static volatile Accessor accessor;

    private OptiFineWaterColorCompat() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    static int getColor(IBlockAccess world, BlockPos pos, int fallback) {
        if (AquaAcrobaticsWaterCompat.isEnabled()) {
            return fallback;
        }
        Accessor current = accessor;
        if (current != null) return current.getColor(world, pos, fallback);
        Class<OptiFineWaterColorCompat> clazz = OptiFineWaterColorCompat.class;
        synchronized (OptiFineWaterColorCompat.class) {
            current = accessor;
            if (current != null) return current.getColor(world, pos, fallback);
            accessor = current = OptiFineWaterColorCompat.resolve();
            // ** MonitorExit[var4_4] (shouldn't be in output)
            return current.getColor(world, pos, fallback);
        }
    }

    private static Accessor resolve() {
        try {
            ClassLoader loader = OptiFineWaterColorCompat.class.getClassLoader();
            Class<?> customColors = Class.forName("net.optifine.CustomColors", true, loader);
            Class<?> colorizerType = Class.forName("net.optifine.CustomColors$IColorizer", false, loader);
            Field waterColorizerField = customColors.getDeclaredField("COLORIZER_WATER");
            waterColorizerField.setAccessible(true);
            Field waterColors = customColors.getDeclaredField("waterColors");
            waterColors.setAccessible(true);
            Object waterColorizer = waterColorizerField.get(null);
            Field smoothBiomes = OptiFineWaterColorCompat.findSmoothBiomesField();
            Method isColorConstant = colorizerType.getMethod("isColorConstant", new Class[0]);
            Method getColor = colorizerType.getMethod("getColor", IBlockState.class, IBlockAccess.class, BlockPos.class);
            isColorConstant.setAccessible(true);
            getColor.setAccessible(true);
            LOGGER.info("Using OptiFine final water colormap for waterlogged blocks");
            return new Accessor(waterColorizer, waterColors, smoothBiomes, isColorConstant, getColor);
        }
        catch (ClassNotFoundException exception) {
            return UNAVAILABLE;
        }
        catch (LinkageError | ReflectiveOperationException exception) {
            LOGGER.warn("OptiFine water colormap API is unavailable; using biome water color", exception);
            return UNAVAILABLE;
        }
    }

    private static Field findSmoothBiomesField() {
        try {
            Field field = Minecraft.func_71410_x().field_71474_y.getClass().getField("ofSmoothBiomes");
            field.setAccessible(true);
            return field;
        }
        catch (ReflectiveOperationException | RuntimeException exception) {
            return null;
        }
    }

    private static final class Accessor {
        private final Object waterColorizer;
        private final Field waterColors;
        private final Field smoothBiomes;
        private final Method isColorConstant;
        private final Method getColor;
        private volatile boolean failed;

        private Accessor() {
            this.waterColorizer = null;
            this.waterColors = null;
            this.smoothBiomes = null;
            this.isColorConstant = null;
            this.getColor = null;
        }

        private Accessor(Object waterColorizer, Field waterColors, Field smoothBiomes, Method isColorConstant, Method getColor) {
            this.waterColorizer = waterColorizer;
            this.waterColors = waterColors;
            this.smoothBiomes = smoothBiomes;
            this.isColorConstant = isColorConstant;
            this.getColor = getColor;
        }

        private int getColor(IBlockAccess world, BlockPos pos, int fallback) {
            if (this.waterColorizer == null || this.failed) {
                return fallback;
            }
            try {
                if (this.waterColors.get(null) == null) {
                    return fallback;
                }
                boolean smooth = this.smoothBiomes == null || this.smoothBiomes.getBoolean(Minecraft.func_71410_x().field_71474_y);
                boolean constant = (Boolean)this.isColorConstant.invoke(this.waterColorizer, new Object[0]);
                if (!smooth || constant) {
                    return this.colorAt(world, pos);
                }
                int red = 0;
                int green = 0;
                int blue = 0;
                for (int x = -1; x <= 1; ++x) {
                    for (int z = -1; z <= 1; ++z) {
                        int color = this.colorAt(world, pos.func_177982_a(x, 0, z));
                        red += color >> 16 & 0xFF;
                        green += color >> 8 & 0xFF;
                        blue += color & 0xFF;
                    }
                }
                int samples = 9;
                return red / samples << 16 | green / samples << 8 | blue / samples;
            }
            catch (LinkageError | ReflectiveOperationException | RuntimeException exception) {
                this.failed = true;
                LOGGER.warn("OptiFine water colormap call failed; using biome water color", exception);
                return fallback;
            }
        }

        private int colorAt(IBlockAccess world, BlockPos pos) throws ReflectiveOperationException {
            return (Integer)this.getColor.invoke(this.waterColorizer, Blocks.field_150355_j.func_176223_P(), world, pos);
        }
    }
}

