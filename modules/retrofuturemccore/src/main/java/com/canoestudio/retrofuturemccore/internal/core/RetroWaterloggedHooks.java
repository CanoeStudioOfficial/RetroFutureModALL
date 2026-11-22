package com.canoestudio.retrofuturemccore.internal.core;

import java.util.Map;
import java.util.Random;

import com.canoestudio.retrofuturemccore.api.fluid.WaterloggedBlockApi;
import com.canoestudio.retrofuturemccore.api.fluid.WaterloggedPlantFluid;
import com.canoestudio.retrofuturemccore.internal.fluid.RetroFluidloggedData;
import net.minecraft.block.Block;
import net.minecraft.block.BlockSign;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;

/** Server safe hooks called by the universal waterlogging ASM transformer. */
public final class RetroWaterloggedHooks {
    private RetroWaterloggedHooks() {
    }

    public static IProperty<?>[] appendUniversalWaterloggedProperty(Block block,
            IProperty<?>[] properties) {
        return WaterloggedBlockApi.appendUniversalWaterloggedProperty(block, properties);
    }

    public static Map<IProperty<?>, Comparable<?>> withoutUniversalWaterloggedProperty(
            Map<IProperty<?>, Comparable<?>> properties) {
        return WaterloggedBlockApi.withoutUniversalWaterloggedProperty(properties);
    }

    public static int encodeUniversalWaterloggedStateId(int stateId, IBlockState state) {
        return WaterloggedBlockApi.encodeUniversalStateId(stateId, state);
    }

    public static IBlockState decodeUniversalWaterloggedStateId(IBlockState state, int stateId) {
        return WaterloggedBlockApi.decodeUniversalStateId(state, stateId);
    }

    public static boolean hasOnlyUniversalWaterloggedProperty(IBlockState state) {
        return state != null && state.getPropertyKeys().size() == 1
                && WaterloggedBlockApi.hasUniversalWaterloggedProperty(state);
    }

    public static IBlockState waterlogPlacedBlockState(IBlockState state, World world, BlockPos pos) {
        if (state == null || world == null || pos == null) {
            return state;
        }
        if (!WaterloggedBlockApi.isWater(world, pos)) {
            return state;
        }
        IBlockState wet = WaterloggedBlockApi.withWaterlogged(state, true);
        if (wet != null && !world.isRemote) {
            world.scheduleUpdate(pos, wet.getBlock(), 5);
        }
        return wet == null ? state : wet;
    }

    public static boolean removeWaterloggedBlockByPlayer(World world, BlockPos pos,
            IBlockState removedState) {
        return setBlockStateAfterRemoval(world, pos, Blocks.AIR.getDefaultState(),
                world.isRemote ? 11 : 3, removedState);
    }

    public static boolean setBlockStateAfterRemoval(World world, BlockPos pos,
            IBlockState replacement, int flags, IBlockState removedState) {
        IBlockState next = WaterloggedBlockApi.isWaterlogged(world, pos)
                ? WaterloggedBlockApi.getReplacementState(world, pos, removedState) : replacement;
        boolean changed = world.setBlockState(pos, next, flags);
        if (changed) {
            WaterloggedBlockApi.recordContainedFluid(world, pos, null);
        }
        return changed;
    }

    public static boolean setBlockToAirAfterExplosion(World world, BlockPos pos) {
        IBlockState state = world.getBlockState(pos);
        return setBlockStateAfterRemoval(world, pos,
                Blocks.AIR.getDefaultState(), 3, state);
    }

    public static void handleUniversalWaterloggedNeighborChanged(World world, BlockPos pos) {
        IBlockState state = world.getBlockState(pos);
        WaterloggedBlockApi.onNeighborChanged(world, pos, state.getBlock());
    }

    public static void onUniversalWaterloggedBlockAdded(Block block, World world,
            BlockPos pos) {
        WaterloggedBlockApi.onBlockAdded(world, pos, block);
    }

    public static void updateUniversalWaterloggedTick(World world, BlockPos pos,
            IBlockState state) {
        if (WaterloggedBlockApi.isWaterlogged(world, pos)) {
            WaterloggedBlockApi.updateTick(world, pos, state);
        }
    }

    public static void updateBlockTickWithWaterlogging(Block block, World world, BlockPos pos,
            IBlockState state, Random random) {
        block.updateTick(world, pos, state, random);
        IBlockState current = world.getBlockState(pos);
        if (WaterloggedBlockApi.isWaterlogged(world, pos)) {
            WaterloggedBlockApi.updateTick(world, pos, current);
        }
    }

    public static boolean blocksFlowingWater(Block liquid, IBlockState targetState,
            World world, BlockPos pos) {
        if (targetState == null) {
            return false;
        }
        if (targetState.getBlock() instanceof BlockSign
                || WaterloggedBlockApi.isWaterlogged(world, pos)) {
            return true;
        }
        return liquid == Blocks.FLOWING_WATER
                && !WaterloggedBlockApi.isWaterlogged(targetState)
                && WaterloggedBlockApi.canBeWaterlogged(targetState);
    }

    public static int liquidDepth(int original, Block liquid, IBlockState state) {
        if (state != null && WaterloggedBlockApi.isWaterlogged(state)) {
            Fluid fluid = WaterloggedBlockApi.getFluidForBlock(liquid);
            return fluid == FluidRegistry.WATER ? 0 : -1;
        }
        return original;
    }

    public static boolean isWaterloggedStateForLiquid(IBlockState state) {
        return WaterloggedBlockApi.isWaterlogged(state);
    }

    public static Comparable<?> getLiquidLevelValue(IBlockState state, IProperty<?> property) {
        if (state == null || property == null || !state.getPropertyKeys().contains(property)) {
            return Integer.valueOf(0);
        }
        return state.getValue(property);
    }

    public static Material blockReplacementMaterial(IBlockState state) {
        IBlockState dry = WaterloggedBlockApi.isWaterlogged(state)
                ? WaterloggedBlockApi.withWaterlogged(state, false) : null;
        return dry == null ? state.getMaterial() : dry.getMaterial();
    }

    public static Boolean isEntityInsideWaterloggedMaterial(Boolean original,
            IBlockState state, IBlockAccess world, BlockPos pos, Material material) {
        if (original != null) {
            return original;
        }
        return WaterloggedBlockApi.isWaterlogged(world, pos) && material == Material.WATER
                ? Boolean.TRUE : null;
    }

    public static Boolean isAABBInsideFluidloggedMaterial(Boolean original,
            World world, BlockPos pos, Material material) {
        if (original != null) {
            return original;
        }
        return WaterloggedBlockApi.isWaterlogged(world, pos) && material == Material.WATER
                ? Boolean.TRUE : null;
    }

    public static Vec3d modifyWaterloggedAcceleration(Block block, World world, BlockPos pos,
            Entity entity, Vec3d motion, Material material) {
        if (!WaterloggedBlockApi.isWaterlogged(world, pos) || material != Material.WATER) {
            return block.modifyAcceleration(world, pos, entity, motion);
        }
        return WaterloggedBlockApi.modifyAcceleration(world, pos, entity, motion);
    }

    public static IBlockState fluidloggedApiFluidState(IBlockState state) {
        return state != null && WaterloggedBlockApi.isWaterlogged(state)
                ? Blocks.WATER.getDefaultState() : state;
    }

    public static int waterloggedLiquidDepth(int depth, Block liquid, IBlockAccess world,
            BlockPos pos) {
        if (liquid == null || world == null || pos == null
                || !WaterloggedBlockApi.isWaterlogged(world, pos)) {
            return depth;
        }
        return WaterloggedBlockApi.getFluidForBlock(liquid) == FluidRegistry.WATER ? 0 : -1;
    }

    public static int waterloggedDepthAbove(int depth, Block liquid, World world, BlockPos pos) {
        int above = waterloggedLiquidDepth(depth, liquid, world, pos.up());
        return above >= 0 && isWaterloggedFlowOccluded(liquid, world, pos, pos.up())
                ? -1 : above;
    }

    public static boolean isWaterloggedFlowOccluded(Block liquid, World world,
            BlockPos source, BlockPos neighbor) {
        Fluid liquidFluid = liquid == null ? null : WaterloggedBlockApi.getFluidForBlock(liquid);
        if (liquidFluid == null || world == null || source == null || neighbor == null
                || !WaterloggedBlockApi.isWaterlogged(world, neighbor)
                || WaterloggedBlockApi.getContainedFluid(world, neighbor) != liquidFluid) {
            return false;
        }
        EnumFacing side = EnumFacing.getFacingFromVector(neighbor.getX() - source.getX(),
                neighbor.getY() - source.getY(), neighbor.getZ() - source.getZ());
        return !WaterloggedPlantFluid.canPassThrough(world, source, neighbor, side);
    }

    public static boolean canReplaceFluidloggedBlock(boolean allowed, World world, BlockPos pos) {
        return allowed && (!WaterloggedBlockApi.isWaterlogged(world, pos)
                || world.getBlockState(pos).getBlock().isReplaceable(world, pos));
    }

    public static int getFluidloggedLightValue(int light, IBlockAccess world, BlockPos pos) {
        return light;
    }

    public static IBlockState farmlandFluidState(IBlockAccess world, BlockPos pos, IBlockState state) {
        return WaterloggedBlockApi.isWaterlogged(world, pos)
                ? WaterloggedBlockApi.getFluidState(world, pos) : state;
    }

    public static IBlockState applyChunkState(Chunk chunk, BlockPos pos, IBlockState state) {
        IBlockState old = chunk.setBlockState(pos, state);
        if (old != null) {
            RetroFluidloggedData.onBlockStateChanged(chunk.getWorld(), pos, old, state);
        }
        return old;
    }

    public static boolean isContainedFluidSource(Block liquid, IBlockAccess world, BlockPos pos) {
        return WaterloggedBlockApi.isWaterlogged(world, pos)
                && WaterloggedBlockApi.getFluidForBlock(liquid) == WaterloggedBlockApi.getContainedFluid(world, pos);
    }
}
