/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraftforge.fluids.Fluid
 *  net.minecraftforge.fml.common.Loader
 *  org.apache.logging.log4j.LogManager
 */
package xy177.farmersfuturedelight.common.fluid;

import java.lang.reflect.Method;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fml.common.Loader;
import org.apache.logging.log4j.LogManager;

public final class FFDFluidloggedApiAccess {
    private static volatile boolean initialized;
    private static volatile Method getFluidState;
    private static Method getFluid;
    private static Method getState;

    private FFDFluidloggedApiAccess() {
    }

    @Nullable
    public static Fluid getFluid(IBlockAccess world, BlockPos pos) {
        Method reader;
        if (!initialized) {
            FFDFluidloggedApiAccess.initialize();
        }
        if ((reader = getFluidState) == null) {
            return null;
        }
        try {
            return (Fluid)getFluid.invoke(reader.invoke(null, world, pos), new Object[0]);
        }
        catch (LinkageError | ReflectiveOperationException exception) {
            getFluidState = null;
            LogManager.getLogger((String)"FFD Fluidlogged Compatibility").warn("Could not read external fluid state at {}", (Object)pos, (Object)exception);
            return null;
        }
    }

    @Nullable
    public static IBlockState getState(IBlockAccess world, BlockPos pos) {
        Method reader;
        if (!initialized) {
            FFDFluidloggedApiAccess.initialize();
        }
        if ((reader = getFluidState) == null) {
            return null;
        }
        try {
            return (IBlockState)getState.invoke(reader.invoke(null, world, pos), new Object[0]);
        }
        catch (LinkageError | ReflectiveOperationException exception) {
            getFluidState = null;
            LogManager.getLogger((String)"FFD Fluidlogged Compatibility").warn("Could not read external fluid state at {}", (Object)pos, (Object)exception);
            return null;
        }
    }

    private static synchronized void initialize() {
        if (initialized) {
            return;
        }
        if (Loader.isModLoaded((String)"fluidlogged_api")) {
            try {
                Class<?> utils = Class.forName("git.jbredwards.fluidlogged_api.api.util.FluidloggedUtils");
                Class<?> state = Class.forName("git.jbredwards.fluidlogged_api.api.util.FluidState");
                getFluid = state.getMethod("getFluid", new Class[0]);
                getState = state.getMethod("getState", new Class[0]);
                getFluidState = utils.getMethod("getFluidState", IBlockAccess.class, BlockPos.class);
            }
            catch (LinkageError | ReflectiveOperationException exception) {
                LogManager.getLogger((String)"FFD Fluidlogged Compatibility").warn("Could not access external fluid states", exception);
            }
        }
        initialized = true;
    }
}

