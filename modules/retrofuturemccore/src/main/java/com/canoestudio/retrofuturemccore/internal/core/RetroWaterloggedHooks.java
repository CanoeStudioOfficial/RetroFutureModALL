package com.canoestudio.retrofuturemccore.internal.core;

import java.util.Map;
import java.util.Random;

import com.canoestudio.retrofuturemccore.api.fluid.RetroWaterloggedBlock;
import com.canoestudio.retrofuturemccore.api.fluid.WaterloggedBlockApi;
import com.canoestudio.retrofuturemccore.api.fluid.WaterloggedPlantFluid;
import com.canoestudio.retrofuturemccore.internal.config.RetroWaterloggingConfig;
import com.canoestudio.retrofuturemccore.internal.fluid.RetroModernLightAccess;
import com.canoestudio.retrofuturemccore.internal.fluid.RetroStoredFluidStates;
import net.minecraft.block.*;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.*;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.*;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.common.ForgeHooks;

public final class RetroWaterloggedHooks {
    private RetroWaterloggedHooks() {
    }

    public static boolean blocksFlowingWater(Block liquid, IBlockState targetState,
                                                  World world, BlockPos pos) {
            if (targetState.getBlock() instanceof BlockSign
                    || WaterloggedBlockApi.isWaterlogged(world, pos)
                    || RetroWaterloggingConfig.isAdditionalWaterloggingBlock(world, targetState.getBlock())) return true;
            return liquid == Blocks.FLOWING_WATER && targetState != null
                    && !WaterloggedBlockApi.isWaterlogged(targetState)
                    && WaterloggedBlockApi.canBeWaterlogged(targetState);
        }

    public static IBlockState waterlogPlacedBlockState(IBlockState placedState, World world,
                                                            BlockPos pos) {
            Fluid fluid = world == null || pos == null ? null
                    : WaterloggedBlockApi.getSourceFluid(world, pos);
            if (placedState == null || fluid == null || !RetroWaterloggingConfig.isFluidAllowed(world, fluid)) {
                return placedState;
            }
            IBlockState wetState = WaterloggedBlockApi.withWaterlogged(placedState, true);
            if (wetState != null && !world.isRemote) {
                world.scheduleUpdate(pos, wetState.getBlock(),
                        WaterloggedBlockApi.fluidTickRate(world, fluid));
            }
            return wetState == null ? placedState : wetState;
        }

    public static boolean removeWaterloggedBlockByPlayer(World world, BlockPos pos,
                                                             IBlockState removedState) {
            return setBlockStateAfterRemoval(world, pos, Blocks.AIR.getDefaultState(),
                    world.isRemote ? 11 : 3, removedState);
        }

    public static boolean setBlockStateAfterRemoval(World world, BlockPos pos,
                                                         IBlockState replacement, int flags,
                                                         IBlockState removedState) {
            IBlockState next = WaterloggedBlockApi.isWaterlogged(world, pos)
                    ? WaterloggedBlockApi.getReplacementState(world, pos, removedState) : replacement;
            boolean changed = world.setBlockState(pos, next, flags);
            if (changed) {
                WaterloggedBlockApi.recordContainedFluid(world, pos, null);
            }
            return changed;
        }

    public static boolean setBlockStateAfterShearing(World world, BlockPos pos,
            IBlockState replacement, int flags) {
        return setBlockStateAfterRemoval(world, pos, replacement, flags, world.getBlockState(pos));
    }

    public static boolean setBlockToAirAfterExplosion(World world, BlockPos pos) {
            IBlockState state = world.getBlockState(pos);
            IBlockState replacement = WaterloggedBlockApi.getReplacementState(world, pos, state);
            boolean changed = world.setBlockState(pos, replacement, 3);
            if (changed) {
                WaterloggedBlockApi.recordContainedFluid(world, pos, null);
            }
            return changed;
        }

    public static void handleUniversalWaterloggedNeighborChanged(World world, BlockPos pos) {
            IBlockState state = world.getBlockState(pos);
            if (WaterloggedBlockApi.hasUniversalWaterloggedProperty(state)
                    || RetroStoredFluidStates.has(world, pos)) {
                WaterloggedBlockApi.onNeighborChanged(world, pos, state.getBlock());
            }
        }

    public static void updateBlockTickWithWaterlogging(Block block, World world, BlockPos pos,
            IBlockState state, Random random) {
        if (!world.isRemote && WaterloggedBlockApi.getFluidForBlock(block) != null) {
            boolean mixed = WaterloggedPlantFluid.tryMixFluidNeighbors(world, pos, state);
            if (mixed && WaterloggedBlockApi.getFluidForBlock(world.getBlockState(pos).getBlock()) == null) {
                return;
            }
        }
        block.updateTick(world, pos, state, random);
        IBlockState current = world.getBlockState(pos);
        if (WaterloggedBlockApi.isWaterlogged(world, pos)) {
            WaterloggedBlockApi.updateTick(world, pos, current);
        } else if (!WaterloggedBlockApi.isWaterlogged(current)) {
            WaterloggedPlantFluid.tryFormWaterSource(world, pos, current);
        }
    }

    public static Comparable<?> getLiquidLevelValue(IBlockState state, IProperty<?> property) {
            if (state == null || property == null) {
                return Integer.valueOf(0);
            }
            if (property == BlockLiquid.LEVEL
                    && !state.getPropertyKeys().contains(BlockLiquid.LEVEL)) {
                return Integer.valueOf(0);
            }
            return state.getValue(property);
        }

    public static IBlockState fluidloggedApiFluidState(IBlockState state) {
            if (state != null && state.getMaterial() == Material.WATER
                    && state.getBlock() instanceof RetroWaterloggedBlock
                    && ((RetroWaterloggedBlock) state.getBlock())
                            .isWaterloggedState(state)) {
                return Blocks.WATER.getDefaultState();
            }
            return state;
        }

    public static IBlockState farmlandFluidState(IBlockAccess world, BlockPos pos, IBlockState state) {
            if (world instanceof World && !((World) world).isBlockLoaded(pos)) {
                return state;
            }
            IBlockState stored = RetroStoredFluidStates.get(world, pos);
            if (stored != null) {
                return stored;
            }
            return WaterloggedBlockApi.isWaterlogged(state)
                    ? WaterloggedBlockApi.getFluidState(world, pos) : state;
        }

    public static boolean farmlandShouldTurnToDirt(Material aboveMaterial, World world,
            BlockPos farmlandPos) {
        if (!aboveMaterial.isSolid()) {
            return false;
        }
        return !farmlandHasMaintainingBlock(world, farmlandPos);
    }

    public static boolean farmlandHasMaintainingBlock(World world, BlockPos farmlandPos) {
        Block above = world.getBlockState(farmlandPos.up()).getBlock();
        return above == Blocks.PISTON_EXTENSION || above instanceof BlockFenceGate;
    }

    public static boolean isWaterloggedStateForLiquid(IBlockState state) {
            return WaterloggedBlockApi.isWaterlogged(state);
        }

    public static int waterloggedLiquidDepth(Block liquid) {
            return liquid.getDefaultState().getMaterial() == Material.WATER ? 0 : -1;
        }

    public static int waterloggedLiquidDepth(int depth, Block liquid, IBlockAccess world,
                BlockPos pos) {
            if (liquid == null || world == null || pos == null
                    || !WaterloggedBlockApi.isWaterlogged(world, pos)) {
                return depth;
            }
            Fluid liquidFluid = WaterloggedBlockApi.getFluidForBlock(liquid);
            return liquidFluid != null
                    && WaterloggedBlockApi.getContainedFluid(world, pos) == liquidFluid
                    ? RetroStoredFluidStates.level(world, pos) : -1;
        }

    public static boolean isContainedFluidSource(Block liquid, IBlockAccess world, BlockPos pos) {
            if (liquid == null || world == null || pos == null
                    || !WaterloggedBlockApi.isWaterlogged(world, pos)) {
                return false;
            }
            Fluid liquidFluid = WaterloggedBlockApi.getFluidForBlock(liquid);
            return liquidFluid != null
                    && WaterloggedBlockApi.getSourceFluid(world, pos) == liquidFluid;
        }

    public static boolean hasContainedFluidAlongDensity(Block liquid, IBlockAccess world,
                BlockPos pos, int densityDirection) {
            return pos != null && WaterloggedBlockApi.isWaterlogged(world, pos.down(densityDirection))
                    && WaterloggedBlockApi.getContainedFluid(world, pos.down(densityDirection))
                        == WaterloggedBlockApi.getFluidForBlock(liquid);
        }

    public static int containedFluidQuanta(int original, Block liquid, IBlockAccess world,
                                              BlockPos pos, int quanta) {
            if (!WaterloggedBlockApi.isWaterlogged(world, pos)) return original;
            return WaterloggedBlockApi.getContainedFluid(world, pos) == WaterloggedBlockApi.getFluidForBlock(liquid)
                    ? Math.max(0, quanta - RetroStoredFluidStates.level(world, pos))
                    : original;
        }

    public static boolean protectContainedHost(IBlockAccess world, BlockPos pos) {
            return WaterloggedBlockApi.isWaterlogged(world, pos)
                    || RetroWaterloggingConfig.isAdditionalWaterloggingBlock(world, world.getBlockState(pos).getBlock());
        }

    public static boolean isWaterloggedFlowOccluded(Block liquid, World world,
                BlockPos source, BlockPos neighbor) {
            Fluid liquidFluid = liquid == null ? null : WaterloggedBlockApi.getFluidForBlock(liquid);
            if (liquidFluid == null || !WaterloggedBlockApi.isWaterlogged(world, neighbor)
                    || WaterloggedBlockApi.getContainedFluid(world, neighbor) != liquidFluid) {
                return false;
            }
            EnumFacing side = EnumFacing.getFacingFromVector(neighbor.getX() - source.getX(),
                    neighbor.getY() - source.getY(), neighbor.getZ() - source.getZ());
            return !WaterloggedPlantFluid
                    .canPassThrough(world, source, neighbor, side);
        }

    public static int waterloggedDepthAbove(int depth, Block liquid, World world, BlockPos pos) {
            depth = waterloggedLiquidDepth(depth, liquid, world, pos.up());
            return depth >= 0 && isWaterloggedFlowOccluded(liquid, world, pos, pos.up()) ? -1 : depth;
        }

    public static int getFluidloggedLightValue(Block block, IBlockState state,
                                                    IBlockAccess world, BlockPos pos) {
            return getFluidloggedLightValue(block.getLightValue(state, world, pos), world, pos);
        }

    public static int getFluidloggedLightValue(int light, IBlockAccess world, BlockPos pos) {
            int prepared = RetroModernLightAccess
                    .containedLight(light, world, pos);
            if (prepared >= 0) return prepared;
            if (!WaterloggedBlockApi.isWaterlogged(world, pos) || !(world instanceof World)) {
                return light;
            }
            Fluid fluid = WaterloggedBlockApi.getContainedFluid(world, pos);
            return fluid == null ? light
                    : Math.max(light, fluid.getLuminosity((World) world, pos));
        }

    public static Boolean isEntityInsideWaterloggedMaterial(Boolean original,
                                                                 IBlockState state,
                                                                 World world,
                                                                 BlockPos pos,
                                                                 Material material) {
            return original != null ? original
                    : isContainedMaterial(state, world, pos, material) ? Boolean.TRUE : null;
        }

    public static Boolean isAABBInsideFluidloggedMaterial(Boolean original,
                                                               IBlockState state,
                                                               World world,
                                                               BlockPos pos,
                                                               Material material) {
            return original != null ? original
                    : isContainedMaterial(state, world, pos, material) ? Boolean.TRUE : null;
        }

    private static boolean isContainedMaterial(IBlockState state, World world, BlockPos pos,
                                                   Material material) {
            if (!WaterloggedBlockApi.isWaterlogged(world, pos)) {
                return false;
            }
            Fluid fluid = WaterloggedBlockApi.getContainedFluid(world, pos);
            return WaterloggedBlockApi.sourceState(fluid).getMaterial() == material;
        }

    public static Material blockReplacementMaterial(IBlockState state) {
            IBlockState dry = WaterloggedBlockApi.isWaterlogged(state)
                    ? WaterloggedBlockApi.withWaterlogged(state, false) : null;
            return dry == null ? state.getMaterial() : dry.getMaterial();
        }

    public static boolean canReplaceFluidloggedBlock(boolean allowed, World world, BlockPos pos) {
            if (!allowed) {
                return false;
            }
            IBlockState state = world.getBlockState(pos);
            return !WaterloggedBlockApi.isWaterlogged(world, pos)
                    || state.getBlock().isReplaceable(world, pos);
        }

    public static Vec3d modifyWaterloggedAcceleration(Block block, World world, BlockPos pos,
                                                           Entity entity, Vec3d motion,
                                                           Material material) {
            if (!WaterloggedBlockApi.isWaterlogged(world, pos)) {
                return block.modifyAcceleration(world, pos, entity, motion);
            }
            Fluid fluid = WaterloggedBlockApi.getContainedFluid(world, pos);
            if (WaterloggedBlockApi.sourceState(fluid).getMaterial() != material) {
                return block.modifyAcceleration(world, pos, entity, motion);
            }
            return material == Material.WATER
                    ? WaterloggedBlockApi.modifyAcceleration(world, pos, entity, motion) : motion;
        }

    public static IProperty<?>[] appendUniversalWaterloggedProperty(
                Block block, IProperty<?>[] properties) {
            return WaterloggedBlockApi.appendUniversalWaterloggedProperty(block, properties);
        }

    public static boolean hasOnlyUniversalWaterloggedProperty(IBlockState state) {
            return state.getPropertyKeys().size() == 1
                    && WaterloggedBlockApi.hasUniversalWaterloggedProperty(state);
        }

    public static int encodeUniversalWaterloggedStateId(int stateId, IBlockState state) {
            return WaterloggedBlockApi.encodeUniversalStateId(stateId, state);
        }

    public static IBlockState decodeUniversalWaterloggedStateId(IBlockState state, int stateId) {
            return WaterloggedBlockApi.decodeUniversalStateId(state, stateId);
        }

    public static Map<IProperty<?>, Comparable<?>> withoutUniversalWaterloggedProperty(
                Map<IProperty<?>, Comparable<?>> properties) {
            return WaterloggedBlockApi.withoutUniversalWaterloggedProperty(properties);
        }

    public static float adjustInfestedBlockBreakProgress(float original, IBlockState state,
            EntityPlayer player, World world, BlockPos pos) {
        if (state == null || state.getBlock() != Blocks.MONSTER_EGG || player == null || world == null) {
            return original;
        }
        BlockSilverfish.EnumType variant = state.getValue(BlockSilverfish.VARIANT);
        IBlockState hostState = variant.getModelBlock();
        return ForgeHooks.blockStrength(hostState, player, world, pos) * 2.0F;
    }
}
