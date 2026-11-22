package com.canoestudio.retrofuturemccore.api.fluid;

import com.canoestudio.retrofuturemccore.RetroFutureMCCore;
import java.lang.reflect.Method;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.launchwrapper.Launch;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fml.common.Loader;
import com.canoestudio.retrofuturemccore.internal.fluid.RetroFluidloggedData;

public final class RetroFluidCompat {

    private static boolean initialized;
    private static boolean fluidloggedAvailable;
    private static Method apiGetFluidState;
    private static Method apiSetFluidState;
    private static Method apiIsCompatibleWater;

    private RetroFluidCompat() {
    }

    public static void init() {
        if (initialized) {
            return;
        }
        initialized = true;
        if (!Loader.isModLoaded("fluidlogged_api")) {
            fluidloggedAvailable = false;
            return;
        }

        try {
            Class.forName("git.jbredwards.fluidlogged_api.api.util.FluidloggedUtils");
            Class.forName("git.jbredwards.fluidlogged_api.api.util.FluidState");
            Class<?> bridge = Class.forName(
                "com.canoestudio.retrofuturemccore.internal.fluid.FluidloggedApiBridge");
            apiGetFluidState = bridge.getMethod("getFluidState", IBlockAccess.class,
                BlockPos.class, IBlockState.class);
            apiSetFluidState = bridge.getMethod("setFluidState", World.class, BlockPos.class,
                IBlockState.class, RetroFluidState.class, int.class);
            apiIsCompatibleWater = bridge.getMethod("isCompatibleWater", Fluid.class);
            fluidloggedAvailable = true;
            RetroFutureMCCore.LOGGER.info("Fluidlogged API detected; RetroFuture fluid bridge is enabled.");
        } catch (ReflectiveOperationException | LinkageError e) {
            fluidloggedAvailable = false;
            RetroFutureMCCore.LOGGER.warn("Fluidlogged API was detected but its bridge could not initialize; "
                + "falling back to RetroFuture waterlogged simulation.", e);
        }
    }

    public static boolean isFluidloggedAvailable() {
        init();
        return fluidloggedAvailable;
    }

    public static boolean isFluidloggedModPresent() {
        return Loader.isModLoaded("fluidlogged_api");
    }

    public static boolean isFluidloggedBlockPluginPresent() {
        return hasFluidloggedPlugin("git/jbredwards/fluidlogged_api/mod/asm/plugins/vanilla/block/PluginBlock.class");
    }

    public static boolean isFluidloggedRendererPluginPresent() {
        return hasFluidloggedPlugin("git/jbredwards/fluidlogged_api/mod/asm/plugins/vanilla/client/PluginBlockFluidRenderer.class");
    }

    public static boolean isFluidloggedEntityRendererPluginPresent() {
        return hasFluidloggedPlugin("git/jbredwards/fluidlogged_api/mod/asm/plugins/vanilla/client/PluginEntityRenderer.class");
    }

    private static boolean hasFluidloggedPlugin(String resource) {
        try {
            return Launch.classLoader != null && Launch.classLoader.getResource(resource) != null;
        } catch (Throwable ignored) {
            return false;
        }
    }

    public static boolean isWater(IBlockAccess world, BlockPos pos) {
        return getFluidState(world, pos).isWater();
    }

    public static boolean isWater(RetroFluidState fluidState) {
        return fluidState != null && fluidState.isWater();
    }

    public static boolean isWater(Fluid fluid) {
        if (fluid == null) {
            return false;
        }
        if (isFluidloggedAvailable()) {
            try {
                return Boolean.TRUE.equals(apiIsCompatibleWater.invoke(null, fluid));
            } catch (ReflectiveOperationException | RuntimeException | LinkageError e) {
                RetroFutureMCCore.LOGGER.debug("Failed to query Fluidlogged API fluid compatibility.", e);
                return false;
            }
        }
        return fluid == FluidRegistry.WATER;
    }

    public static RetroFluidState getFluidState(IBlockAccess world, BlockPos pos) {
        return getFluidState(world, pos, world.getBlockState(pos));
    }

    public static RetroFluidState getFluidState(IBlockAccess world, BlockPos pos, IBlockState state) {
        Fluid storedFluid = RetroFluidloggedData.get(world, pos);
        if (storedFluid != null) {
            return RetroFluidState.ofNative(false, false,
                    WaterloggedBlockApi.getFluidState(world, pos), null);
        }
        if (WaterloggedBlockApi.isWaterlogged(state)
                || WaterloggedBlockApi.containsWater(state)) {
            return RetroFluidState.ofWater(Blocks.WATER.getDefaultState());
        }
        if (isFluidloggedAvailable()) {
            return queryFluidloggedState(world, pos, state);
        }

        if (isWaterBlock(state)) {
            return RetroFluidState.ofWater(state);
        }

        if (state.getMaterial() == Material.WATER) {
            return RetroFluidState.ofWater(state);
        }

        return RetroFluidState.EMPTY;
    }

    public static boolean setFluidState(World world, BlockPos pos, IBlockState here, RetroFluidState fluidState,
            int flags) {
        if (fluidState == null) {
            return false;
        }

        if (isFluidloggedAvailable()) {
            return setFluidloggedState(world, pos, here, fluidState, flags);
        }

        IBlockState current = world.getBlockState(pos);
        if (fluidState.isEmpty()) {
            IBlockState dry = WaterloggedPlantFluid.withWaterlogged(current, false);
            if (dry == null) {
                return false;
            }
            world.setBlockState(pos, dry, flags);
            RetroFluidloggedData.set(world, pos, null);
            return true;
        }
        IBlockState waterlogged = WaterloggedPlantFluid.withWaterlogged(current, true);
        if (waterlogged != null) {
            if (!world.setBlockState(pos, waterlogged, flags)) {
                return false;
            }
            Fluid contained = WaterloggedBlockApi.getFluidForBlock(fluidState.getState().getBlock());
            RetroFluidloggedData.set(world, pos,
                    contained == FluidRegistry.WATER ? null : contained, 0);
            return true;
        }
        return false;
    }

    public static void ensureWaterlogged(World world, BlockPos pos, IBlockState state, PropertyBool property,
            int flags) {
        boolean waterlogged = state.getPropertyKeys().contains(property) && state.getValue(property);
        if (!waterlogged && state.getBlock() instanceof RetroWaterloggedBlock) {
            waterlogged = ((RetroWaterloggedBlock) state.getBlock()).isWaterloggedState(state);
        }
        if (!world.isRemote && waterlogged
                && !world.provider.doesWaterVaporize()
                && !getFluidState(world, pos, state).isWater()) {
            setFluidState(world, pos, state, RetroFluidState.ofWater(Blocks.WATER.getDefaultState()), flags);
        }
    }

    public static boolean isWaterlogged(IBlockState state, IBlockAccess world, BlockPos pos, PropertyBool property) {
        if (isFluidloggedAvailable()) {
            return getFluidState(world, pos, state).isWater();
        }

        boolean waterlogged = state.getPropertyKeys().contains(property) && state.getValue(property);
        if (!waterlogged && state.getBlock() instanceof RetroWaterloggedBlock) {
            waterlogged = ((RetroWaterloggedBlock) state.getBlock()).isWaterloggedState(state);
        }
        return waterlogged
                || getFluidState(world, pos, state).isWater();
    }

    public static IBlockState withActualWaterlogged(IBlockState state, IBlockAccess world, BlockPos pos,
            PropertyBool property) {
        return state.getPropertyKeys().contains(property)
                ? state.withProperty(property, isWaterlogged(state, world, pos, property)) : state;
    }

    public static void setWaterloggedProperty(World world, BlockPos pos, IBlockState state, PropertyBool property,
            boolean waterlogged, int flags) {
        if (state.getPropertyKeys().contains(property) && state.getValue(property) != waterlogged) {
            world.setBlockState(pos, state.withProperty(property, waterlogged), flags);
        }
    }

    public static void restoreWater(World world, BlockPos pos, IBlockState replacedState, int flags) {
        if (world.provider.doesWaterVaporize()) {
            world.setBlockToAir(pos);
            return;
        }

        if (isFluidloggedAvailable()) {
            RetroFluidState fluidState = getFluidState(world, pos, replacedState);
            IBlockState restored = restoredFluidState(replacedState, fluidState);
            world.setBlockState(pos, restored, flags);
            if (fluidState.isWater()) {
                world.scheduleUpdate(pos, restored.getBlock(), restored.getBlock().tickRate(world));
            }
            return;
        }

        world.setBlockState(pos, WaterloggedBlockApi.isWaterlogged(replacedState)
            ? Blocks.WATER.getDefaultState() : Blocks.AIR.getDefaultState(), flags);
        RetroFluidloggedData.set(world, pos, null);
    }

    public static IBlockState restoredFluidState(IBlockState replacedState, RetroFluidState fluidState) {
        if (fluidState == null || !fluidState.isWater()) {
            return Blocks.AIR.getDefaultState();
        }
        if (!isFluidloggedAvailable()) {
            return Blocks.WATER.getDefaultState();
        }
        return replacedState != null && replacedState.getMaterial() == Material.WATER
            && !isWaterBlock(replacedState) ? Blocks.WATER.getDefaultState() : fluidState.getState();
    }

    public static void scheduleFluidTick(World world, BlockPos pos, IBlockState state) {
        RetroFluidState fluidState = getFluidState(world, pos, state);
        if (fluidState.isWater()) {
            if (isFluidloggedAvailable()) {
                BlockStateTick.schedule(world, pos, fluidState.getState().getBlock());
            } else {
                WaterloggedPlantFluid.onNeighborChanged(world, pos, fluidState.getState().getBlock());
            }
        }
    }

    public static boolean isVanillaWater(IBlockState state) {
        return isWaterBlock(state) || state.getMaterial() == Material.WATER;
    }

    public static boolean isWaterBlock(IBlockState state) {
        return state.getBlock() == Blocks.WATER
            || state.getBlock() == Blocks.FLOWING_WATER;
    }

    private static RetroFluidState queryFluidloggedState(IBlockAccess world, BlockPos pos,
            IBlockState state) {
        try {
            Object result = apiGetFluidState.invoke(null, world, pos, state);
            return result instanceof RetroFluidState ? (RetroFluidState) result : RetroFluidState.EMPTY;
        } catch (ReflectiveOperationException | RuntimeException | LinkageError e) {
            RetroFutureMCCore.LOGGER.debug("Failed to query Fluidlogged API state at {}", pos, e);
            return RetroFluidState.EMPTY;
        }
    }

    private static Boolean setFluidloggedState(World world, BlockPos pos, IBlockState here,
            RetroFluidState fluidState, int flags) {
        try {
            Object result = apiSetFluidState.invoke(null, world, pos, here, fluidState, flags);
            return result instanceof Boolean && (Boolean) result;
        } catch (ReflectiveOperationException | RuntimeException | LinkageError e) {
            RetroFutureMCCore.LOGGER.debug("Failed to set Fluidlogged API state at {}", pos, e);
            return false;
        }
    }

    private static final class BlockStateTick {
        private BlockStateTick() {
        }

        private static void schedule(World world, BlockPos pos, Block block) {
            world.scheduleUpdate(pos, block, block.tickRate(world));
        }
    }
}
