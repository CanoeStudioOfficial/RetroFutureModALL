/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockDoor
 *  net.minecraft.block.BlockLeaves
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.block.BlockSign
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.SoundEvents
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Axis
 *  net.minecraft.util.EnumFacing$AxisDirection
 *  net.minecraft.util.EnumFacing$Plane
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.property.ExtendedBlockState
 *  net.minecraftforge.common.property.IExtendedBlockState
 *  net.minecraftforge.common.property.IUnlistedProperty
 *  net.minecraftforge.event.ForgeEventFactory
 *  net.minecraftforge.fluids.BlockFluidBase
 *  net.minecraftforge.fluids.Fluid
 *  net.minecraftforge.fluids.FluidRegistry
 */
package xy177.farmersfuturedelight.common.block;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockSign;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.fluids.BlockFluidBase;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import xy177.farmersfuturedelight.api.IWaterloggableBlock;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.fluid.FFDStoredFluidStates;

public final class WaterloggedPlantFluid {
    private static final int WATER_TICK_RATE = 5;
    private static Field quantaPerBlockField;
    private static boolean quantaPerBlockFieldResolved;
    private static final List<WaterloggedBlockApi.Adapter> ADAPTERS;
    private static volatile WaterloggedBlockApi.Adapter[] adapterSnapshot;
    private static final List<WaterloggedBlockApi.FluidMixRule> FLUID_MIX_RULES;
    private static final ThreadLocal<Boolean> IN_ADAPTER_CALLBACK;
    private static final ThreadLocal<Integer> WORLDGEN_DEPTH;
    private static final Map<Block, ExtendedBlockState> RENDER_STATES;
    public static final IUnlistedProperty<Boolean> WATER_ABOVE;
    public static final IUnlistedProperty<Boolean> WATER_NORTH_VISIBLE;
    public static final IUnlistedProperty<Boolean> WATER_SOUTH_VISIBLE;
    public static final IUnlistedProperty<Boolean> WATER_WEST_VISIBLE;
    public static final IUnlistedProperty<Boolean> WATER_EAST_VISIBLE;
    public static final IUnlistedProperty<Boolean> WATER_DOWN_VISIBLE;
    public static final IUnlistedProperty<Float> WATER_NORTH_WEST;
    public static final IUnlistedProperty<Float> WATER_SOUTH_WEST;
    public static final IUnlistedProperty<Float> WATER_SOUTH_EAST;
    public static final IUnlistedProperty<Float> WATER_NORTH_EAST;
    public static final IUnlistedProperty<Float> WATER_MODEL_OFFSET_X;
    public static final IUnlistedProperty<Float> WATER_MODEL_OFFSET_Y;
    public static final IUnlistedProperty<Float> WATER_MODEL_OFFSET_Z;
    public static final IUnlistedProperty<String> CONTAINED_FLUID;

    private WaterloggedPlantFluid() {
    }

    public static synchronized void registerAdapter(WaterloggedBlockApi.Adapter adapter) {
        if (adapter != null && !ADAPTERS.contains(adapter)) {
            ADAPTERS.add(adapter);
            adapterSnapshot = ADAPTERS.toArray(new WaterloggedBlockApi.Adapter[0]);
        }
    }

    public static boolean hasRegisteredAdapters() {
        return adapterSnapshot.length != 0;
    }

    public static synchronized void unregisterAdapter(WaterloggedBlockApi.Adapter adapter) {
        if (ADAPTERS.remove(adapter)) {
            adapterSnapshot = ADAPTERS.toArray(new WaterloggedBlockApi.Adapter[0]);
        }
    }

    public static synchronized void registerFluidMixRule(WaterloggedBlockApi.FluidMixRule rule) {
        if (rule != null && !FLUID_MIX_RULES.contains(rule)) {
            FLUID_MIX_RULES.add(rule);
        }
    }

    public static synchronized void unregisterFluidMixRule(WaterloggedBlockApi.FluidMixRule rule) {
        FLUID_MIX_RULES.remove(rule);
    }

    public static WorldgenScope enterWorldgen() {
        Integer depth = WORLDGEN_DEPTH.get();
        WORLDGEN_DEPTH.set(depth == null ? 1 : depth + 1);
        return new WorldgenScope();
    }

    private static boolean isWorldgen() {
        Integer depth = WORLDGEN_DEPTH.get();
        return depth != null && depth > 0;
    }

    public static boolean isSourceWater(IBlockAccess world, BlockPos pos) {
        return WaterloggedBlockApi.getSourceFluid(world, pos) == FluidRegistry.WATER;
    }

    public static boolean containsWater(IBlockAccess world, BlockPos pos) {
        return WaterloggedBlockApi.getContainedFluid(world, pos) == FluidRegistry.WATER;
    }

    public static boolean containsWater(IBlockState state) {
        if (state == null) {
            return false;
        }
        if (WaterloggedPlantFluid.isWaterloggedBlock(state)) {
            return true;
        }
        Block block = state.func_177230_c();
        return block == Blocks.field_150355_j || block == Blocks.field_150358_i;
    }

    public static boolean isSourceWater(IBlockState state) {
        if (state == null) {
            return false;
        }
        if (WaterloggedPlantFluid.isWaterloggedBlock(state)) {
            return true;
        }
        if (state.func_185904_a() != Material.field_151586_h || !state.func_177227_a().contains(BlockLiquid.field_176367_b) || (Integer)state.func_177229_b((IProperty)BlockLiquid.field_176367_b) != 0) {
            return false;
        }
        Block block = state.func_177230_c();
        return block == Blocks.field_150355_j || block == Blocks.field_150358_i;
    }

    public static boolean isWaterloggedBlock(IBlockState state) {
        if (state == null) {
            return false;
        }
        if (state instanceof IExtendedBlockState && ((IExtendedBlockState)state).getUnlistedNames().contains(CONTAINED_FLUID) && ((IExtendedBlockState)state).getValue(CONTAINED_FLUID) != null) {
            return !((String)((IExtendedBlockState)state).getValue(CONTAINED_FLUID)).isEmpty();
        }
        Block block = state.func_177230_c();
        if (block instanceof IWaterloggableBlock) {
            return ((IWaterloggableBlock)block).isWaterloggedState(state);
        }
        boolean universal = WaterloggedBlockApi.hasUniversalWaterloggedProperty(state);
        if (!universal && adapterSnapshot.length == 0 || !FFDConfig.isWaterloggingEnabled()) {
            return false;
        }
        if (universal) {
            return (Boolean)state.func_177229_b((IProperty)WaterloggedBlockApi.UNIVERSAL_WATERLOGGED);
        }
        return WaterloggedPlantFluid.adapterIsWaterlogged(state);
    }

    public static boolean isWaterlogged(IBlockState state) {
        return WaterloggedPlantFluid.isWaterloggedBlock(state);
    }

    public static boolean hasWaterAbove(IBlockAccess world, BlockPos pos) {
        return WaterloggedBlockApi.containsWater(world, pos.func_177984_a());
    }

    public static IUnlistedProperty<?>[] extendedProperties() {
        return new IUnlistedProperty[]{WATER_ABOVE, WATER_NORTH_VISIBLE, WATER_SOUTH_VISIBLE, WATER_WEST_VISIBLE, WATER_EAST_VISIBLE, WATER_DOWN_VISIBLE, WATER_NORTH_WEST, WATER_SOUTH_WEST, WATER_SOUTH_EAST, WATER_NORTH_EAST, WATER_MODEL_OFFSET_X, WATER_MODEL_OFFSET_Y, WATER_MODEL_OFFSET_Z, CONTAINED_FLUID};
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static IBlockState getExtendedState(IBlockState state, IBlockAccess world, BlockPos pos) {
        if (!WaterloggedBlockApi.isWaterlogged(world, pos)) {
            return state;
        }
        if (!(state instanceof IExtendedBlockState) || !((IExtendedBlockState)state).getUnlistedNames().contains(WATER_ABOVE)) {
            ExtendedBlockState container;
            IBlockState original = state;
            Iterator iterator = RENDER_STATES;
            synchronized (iterator) {
                container = RENDER_STATES.get(state.func_177230_c());
                if (container == null) {
                    ArrayList unlisted = new ArrayList();
                    if (state instanceof IExtendedBlockState) {
                        unlisted.addAll(((IExtendedBlockState)state).getUnlistedNames());
                    }
                    for (IUnlistedProperty<?> property : WaterloggedPlantFluid.extendedProperties()) {
                        if (unlisted.contains(property)) continue;
                        unlisted.add(property);
                    }
                    container = new ExtendedBlockState(state.func_177230_c(), state.func_177227_a().toArray(new IProperty[0]), unlisted.toArray(new IUnlistedProperty[0]));
                    RENDER_STATES.put(state.func_177230_c(), container);
                }
            }
            state = container.func_177621_b();
            for (IProperty property : original.func_177227_a()) {
                state = WaterloggedPlantFluid.copyListedProperty(state, original, property);
            }
            if (original instanceof IExtendedBlockState) {
                for (IProperty property : ((IExtendedBlockState)original).getUnlistedNames()) {
                    state = WaterloggedPlantFluid.copyUnlistedProperty((IExtendedBlockState)state, (IExtendedBlockState)original, property);
                }
            }
        }
        IExtendedBlockState extended = (IExtendedBlockState)state;
        Fluid fluid = WaterloggedBlockApi.getContainedFluid(world, pos);
        if (fluid == null) {
            return extended.withProperty(CONTAINED_FLUID, (Object)"");
        }
        float northWest = WaterloggedPlantFluid.getFluidHeight(world, pos, fluid);
        float southWest = WaterloggedPlantFluid.getFluidHeight(world, pos.func_177968_d(), fluid);
        float southEast = WaterloggedPlantFluid.getFluidHeight(world, pos.func_177974_f().func_177968_d(), fluid);
        float northEast = WaterloggedPlantFluid.getFluidHeight(world, pos.func_177974_f(), fluid);
        Vec3d offset = state.func_191059_e(world, pos);
        return extended.withProperty(WATER_ABOVE, (Object)WaterloggedPlantFluid.containsFluid(world, pos.func_177984_a(), fluid)).withProperty(WATER_NORTH_VISIBLE, (Object)WaterloggedPlantFluid.isFluidFaceVisible(state, world, pos, EnumFacing.NORTH)).withProperty(WATER_SOUTH_VISIBLE, (Object)WaterloggedPlantFluid.isFluidFaceVisible(state, world, pos, EnumFacing.SOUTH)).withProperty(WATER_WEST_VISIBLE, (Object)WaterloggedPlantFluid.isFluidFaceVisible(state, world, pos, EnumFacing.WEST)).withProperty(WATER_EAST_VISIBLE, (Object)WaterloggedPlantFluid.isFluidFaceVisible(state, world, pos, EnumFacing.EAST)).withProperty(WATER_DOWN_VISIBLE, (Object)WaterloggedPlantFluid.isFluidFaceVisible(state, world, pos, EnumFacing.DOWN)).withProperty(WATER_NORTH_WEST, (Object)Float.valueOf(northWest)).withProperty(WATER_SOUTH_WEST, (Object)Float.valueOf(southWest)).withProperty(WATER_SOUTH_EAST, (Object)Float.valueOf(southEast)).withProperty(WATER_NORTH_EAST, (Object)Float.valueOf(northEast)).withProperty(WATER_MODEL_OFFSET_X, (Object)Float.valueOf((float)offset.field_72450_a)).withProperty(WATER_MODEL_OFFSET_Y, (Object)Float.valueOf((float)offset.field_72448_b)).withProperty(WATER_MODEL_OFFSET_Z, (Object)Float.valueOf((float)offset.field_72449_c)).withProperty(CONTAINED_FLUID, (Object)fluid.getName());
    }

    private static <T extends Comparable<T>> IBlockState copyListedProperty(IBlockState target, IBlockState source, IProperty<T> property) {
        return target.func_177226_a(property, source.func_177229_b(property));
    }

    private static <T> IBlockState copyUnlistedProperty(IExtendedBlockState target, IExtendedBlockState source, IUnlistedProperty<T> property) {
        return target.withProperty(property, source.getValue(property));
    }

    private static boolean isFluidFaceVisible(IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing face) {
        IBlockState neighbor = world.func_180495_p(pos.func_177972_a(face));
        Fluid fluid = WaterloggedBlockApi.getContainedFluid(world, pos);
        return !WaterloggedPlantFluid.containsFluid(world, pos.func_177972_a(face), fluid) && (state.func_177230_c() instanceof BlockLeaves || !state.isSideSolid(world, pos, face)) && !neighbor.func_185914_p();
    }

    public static IBlockState getFluidState(IBlockState state) {
        if (state == null) {
            return Blocks.field_150350_a.func_176223_P();
        }
        if (WaterloggedPlantFluid.isSourceWater(state)) {
            return Blocks.field_150355_j.func_176223_P();
        }
        if (state.func_185904_a() == Material.field_151586_h && state.func_177227_a().contains(BlockLiquid.field_176367_b)) {
            return Blocks.field_150358_i.func_176223_P().func_177226_a((IProperty)BlockLiquid.field_176367_b, state.func_177229_b((IProperty)BlockLiquid.field_176367_b));
        }
        return Blocks.field_150350_a.func_176223_P();
    }

    private static float getFluidHeight(IBlockAccess world, BlockPos pos, Fluid fluid) {
        int count = 0;
        float total = 0.0f;
        for (int index = 0; index < 4; ++index) {
            int level;
            IBlockState stored;
            BlockPos sample = pos.func_177982_a(-(index & 1), 0, -(index >> 1 & 1));
            if (WaterloggedPlantFluid.containsFluid(world, sample.func_177984_a(), fluid)) {
                return 1.0f;
            }
            IBlockState state = world.func_180495_p(sample);
            Material material = state.func_185904_a();
            if (!WaterloggedPlantFluid.containsFluid(world, sample, fluid)) {
                Fluid sampleFluid = WaterloggedBlockApi.getContainedFluid(world, sample);
                if (sampleFluid != null || material.func_76220_a()) continue;
                ++count;
                continue;
            }
            float height = WaterloggedPlantFluid.fluidHeight(world, sample, stored == null ? state : stored, level = WaterloggedPlantFluid.fluidLevel((stored = FFDStoredFluidStates.get(world, sample)) == null ? state : stored));
            if (height >= 0.999f || level == 0) {
                total += height * 10.0f;
                count += 10;
            }
            total += height;
            ++count;
        }
        return count == 0 ? 0.0f : total / (float)count;
    }

    private static boolean isWaterState(IBlockState state) {
        return state != null && (state.func_185904_a() == Material.field_151586_h || WaterloggedPlantFluid.isSourceWater(state));
    }

    public static boolean isSourceFluid(IBlockState state) {
        if (state == null || WaterloggedBlockApi.getFluidForBlock(state.func_177230_c()) == null) {
            return false;
        }
        return WaterloggedPlantFluid.fluidLevel(state) == 0;
    }

    private static boolean containsFluid(IBlockAccess world, BlockPos pos, Fluid fluid) {
        return fluid != null && WaterloggedBlockApi.getContainedFluid(world, pos) == fluid;
    }

    private static int fluidLevel(IBlockState state) {
        if (state == null || WaterloggedPlantFluid.isWaterloggedBlock(state)) {
            return 0;
        }
        if (state.func_177227_a().contains(BlockLiquid.field_176367_b)) {
            return (Integer)state.func_177229_b((IProperty)BlockLiquid.field_176367_b);
        }
        if (state.func_177227_a().contains(BlockFluidBase.LEVEL)) {
            return (Integer)state.func_177229_b((IProperty)BlockFluidBase.LEVEL);
        }
        return state.func_177230_c().func_176201_c(state) & 0xF;
    }

    private static float fluidHeight(IBlockAccess world, BlockPos pos, IBlockState state, int level) {
        if (WaterloggedPlantFluid.isWaterloggedBlock(state)) {
            return 1.0f - BlockLiquid.func_149801_b((int)0);
        }
        if (state.func_177230_c() instanceof BlockFluidBase) {
            return Math.max(0.0f, Math.min(1.0f, ((BlockFluidBase)state.func_177230_c()).getFluidHeightForRender(world, pos, world.func_180495_p(pos.func_177984_a()))));
        }
        return 1.0f - BlockLiquid.func_149801_b((int)level);
    }

    public static void onBlockAdded(World world, BlockPos pos, Block block) {
        if (world.field_72995_K || WaterloggedPlantFluid.isWorldgen()) {
            return;
        }
        if (!world.func_175648_a(pos, 1, false)) {
            IBlockState state = world.func_180495_p(pos);
            if (WaterloggedPlantFluid.isWaterloggedBlock(state)) {
                world.func_175684_a(pos, state.func_177230_c(), 5);
            }
            return;
        }
        IBlockState state = world.func_180495_p(pos);
        if (WaterloggedPlantFluid.isWaterloggedBlock(state)) {
            Block currentBlock = state.func_177230_c();
            Fluid fluid = WaterloggedBlockApi.getContainedFluid((IBlockAccess)world, pos);
            world.func_175684_a(pos, currentBlock, WaterloggedBlockApi.fluidTickRate(world, fluid));
            world.func_175685_c(pos, currentBlock, false);
        }
    }

    public static void onNeighborChanged(World world, BlockPos pos, Block block) {
        if (world.field_72995_K) {
            return;
        }
        IBlockState state = world.func_180495_p(pos);
        if (WaterloggedBlockApi.isWaterlogged((IBlockAccess)world, pos) || WaterloggedPlantFluid.canFormWaterSource(world, pos, state)) {
            Fluid fluid = WaterloggedBlockApi.isWaterlogged((IBlockAccess)world, pos) ? WaterloggedBlockApi.getContainedFluid((IBlockAccess)world, pos) : FluidRegistry.WATER;
            world.func_175684_a(pos, state.func_177230_c(), WaterloggedBlockApi.fluidTickRate(world, fluid));
        }
    }

    public static void updateTick(World world, BlockPos pos, IBlockState state) {
        Fluid contained;
        if (world.field_72995_K || !world.func_175697_a(pos, 4)) {
            return;
        }
        if (!WaterloggedBlockApi.isWaterlogged((IBlockAccess)world, pos)) {
            if (!WaterloggedPlantFluid.tryFormWaterSource(world, pos, state)) {
                return;
            }
            state = world.func_180495_p(pos);
        }
        if (!WaterloggedPlantFluid.updateImportedFlow(world, pos, state, contained = WaterloggedBlockApi.getContainedFluid((IBlockAccess)world, pos))) {
            return;
        }
        WaterloggedPlantFluid.tryMixContainedFluidNeighbors(world, pos, state, contained);
        WaterloggedPlantFluid.flowContainedFluid(world, pos, contained);
    }

    private static boolean updateImportedFlow(World world, BlockPos pos, IBlockState host, Fluid fluid) {
        EnumFacing vertical;
        BlockPos feeder;
        int next;
        int level;
        IBlockState stored = FFDStoredFluidStates.get((IBlockAccess)world, pos);
        if (stored == null || fluid == null || WaterloggedPlantFluid.fluidLevel(stored) == 0) {
            return true;
        }
        int current = WaterloggedPlantFluid.fluidLevel(stored);
        boolean forge = stored.func_177230_c() instanceof BlockFluidBase;
        int quanta = forge ? WaterloggedPlantFluid.fluidQuanta(fluid) : 8;
        int minimum = Integer.MAX_VALUE;
        int sources = 0;
        for (EnumFacing side : EnumFacing.Plane.HORIZONTAL) {
            BlockPos neighbor = pos.func_177972_a(side);
            if (!WaterloggedPlantFluid.containsFluid((IBlockAccess)world, neighbor, fluid) || !WaterloggedPlantFluid.canPassThrough(world, neighbor, pos, side.func_176734_d())) continue;
            level = WaterloggedPlantFluid.fluidLevel(WaterloggedBlockApi.getFluidState((IBlockAccess)world, neighbor));
            if (level == 0) {
                ++sources;
            }
            if (!forge && level >= 8) {
                level = 0;
            }
            minimum = Math.min(minimum, level);
        }
        int n = next = minimum == Integer.MAX_VALUE ? -1 : minimum + WaterloggedPlantFluid.horizontalFlowLevel(world, fluid);
        if (next >= quanta) {
            next = -1;
        }
        if (WaterloggedPlantFluid.containsFluid((IBlockAccess)world, feeder = pos.func_177972_a((vertical = fluid.isLighterThanAir() ? EnumFacing.UP : EnumFacing.DOWN).func_176734_d()), fluid) && WaterloggedPlantFluid.canPassThrough(world, feeder, pos, vertical)) {
            level = WaterloggedPlantFluid.fluidLevel(WaterloggedBlockApi.getFluidState((IBlockAccess)world, feeder));
            next = forge ? 1 : (level >= 8 ? level : level + 8);
        }
        BlockPos floor = pos.func_177972_a(vertical);
        if (sources >= 2 && (world.func_180495_p(floor).func_185904_a().func_76220_a() || WaterloggedBlockApi.getSourceFluid((IBlockAccess)world, floor) == fluid) && ForgeEventFactory.canCreateFluidSource((World)world, (BlockPos)pos, (IBlockState)stored, (fluid == FluidRegistry.WATER ? 1 : 0) != 0)) {
            next = 0;
        }
        if (next == current) {
            return true;
        }
        if (next < 0) {
            WaterloggedBlockApi.recordContainedFluid(world, pos, null);
            IBlockState dry = WaterloggedPlantFluid.withWaterlogged(host, false);
            if (dry != null && dry != host) {
                world.func_180501_a(pos, dry, 3);
            }
            world.func_175685_c(pos, host.func_177230_c(), false);
            return false;
        }
        FFDStoredFluidStates.set(world, pos, WaterloggedPlantFluid.flowState(fluid, next));
        int delay = WaterloggedBlockApi.fluidTickRate(world, fluid);
        if (fluid == FluidRegistry.LAVA && current < 8 && next < 8 && next > current && world.field_73012_v.nextInt(4) != 0) {
            delay *= 4;
        }
        world.func_175684_a(pos, host.func_177230_c(), delay);
        world.func_175685_c(pos, host.func_177230_c(), false);
        return true;
    }

    private static boolean tryMixContainedFluidNeighbors(World world, BlockPos sourcePos, IBlockState sourceState, Fluid source) {
        if (source == null || !WaterloggedBlockApi.isWaterlogged((IBlockAccess)world, sourcePos)) {
            return false;
        }
        return WaterloggedPlantFluid.tryMixFluidNeighbors(world, sourcePos, sourceState, source);
    }

    public static boolean tryMixFluidNeighbors(World world, BlockPos sourcePos, IBlockState sourceState) {
        if (world == null || sourcePos == null || sourceState == null || world.field_72995_K) {
            return false;
        }
        Fluid source = WaterloggedBlockApi.getFluidForBlock(sourceState.func_177230_c());
        if (source == null) {
            return false;
        }
        return WaterloggedPlantFluid.tryMixFluidNeighbors(world, sourcePos, sourceState, source);
    }

    private static boolean tryMixFluidNeighbors(World world, BlockPos sourcePos, IBlockState sourceState, Fluid source) {
        boolean mixed = false;
        for (EnumFacing side : EnumFacing.field_82609_l) {
            BlockPos targetPos = sourcePos.func_177972_a(side);
            IBlockState targetState = world.func_180495_p(targetPos);
            Fluid target = WaterloggedBlockApi.getContainedFluid((IBlockAccess)world, targetPos);
            if (target == null || target == source || !WaterloggedPlantFluid.canFluidsMeet(world, sourcePos, sourceState, targetPos, targetState, side)) continue;
            mixed |= WaterloggedPlantFluid.mixFluids(world, sourcePos, targetPos, side, sourceState, targetState, source, target);
        }
        return mixed;
    }

    private static void flowContainedFluid(World world, BlockPos pos, Fluid fluid) {
        int verticalLevel;
        if (fluid == null || fluid.getBlock() == null) {
            return;
        }
        EnumFacing vertical = fluid.isLighterThanAir() ? EnumFacing.UP : EnumFacing.DOWN;
        BlockPos verticalPos = pos.func_177972_a(vertical);
        int current = WaterloggedPlantFluid.fluidLevel(WaterloggedBlockApi.getFluidState((IBlockAccess)world, pos));
        boolean forge = fluid.getBlock() instanceof BlockFluidBase;
        int n = forge ? 1 : (verticalLevel = current >= 8 ? current : current + 8);
        if (WaterloggedPlantFluid.canFlowInto(world, verticalPos, fluid) && WaterloggedPlantFluid.canPassThrough(world, pos, verticalPos, vertical) && WaterloggedPlantFluid.placeFlow(world, pos, verticalPos, vertical, verticalLevel, fluid)) {
            return;
        }
        int horizontalLevel = (forge || current < 8 ? current : 0) + WaterloggedPlantFluid.horizontalFlowLevel(world, fluid);
        if (horizontalLevel >= (forge ? WaterloggedPlantFluid.fluidQuanta(fluid) : 8)) {
            return;
        }
        int slopeDistance = WaterloggedPlantFluid.slopeDistance(world, fluid);
        for (EnumFacing direction : WaterloggedPlantFluid.getPossibleFlowDirections(world, pos, vertical, fluid, slopeDistance)) {
            WaterloggedPlantFluid.placeFlow(world, pos, pos.func_177972_a(direction), direction, horizontalLevel, fluid);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static IBlockState withWaterlogged(IBlockState state, boolean waterlogged) {
        if (state == null) {
            return null;
        }
        Block block = state.func_177230_c();
        if (block instanceof IWaterloggableBlock) {
            return ((IWaterloggableBlock)block).setWaterloggedState(state, waterlogged);
        }
        if (!FFDConfig.isWaterloggingEnabled()) {
            return null;
        }
        if (WaterloggedBlockApi.hasUniversalWaterloggedProperty(state)) {
            return state.func_177226_a((IProperty)WaterloggedBlockApi.UNIVERSAL_WATERLOGGED, (Comparable)Boolean.valueOf(waterlogged));
        }
        WaterloggedBlockApi.Adapter[] adapters = adapterSnapshot;
        if (adapters.length == 0 || Boolean.TRUE.equals(IN_ADAPTER_CALLBACK.get())) {
            return null;
        }
        IN_ADAPTER_CALLBACK.set(true);
        try {
            for (WaterloggedBlockApi.Adapter adapter : adapters) {
                if (!adapter.matches(state)) continue;
                IBlockState iBlockState = adapter.withWaterlogged(state, waterlogged);
                return iBlockState;
            }
        }
        finally {
            IN_ADAPTER_CALLBACK.remove();
        }
        return null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static boolean adapterIsWaterlogged(IBlockState state) {
        WaterloggedBlockApi.Adapter[] adapters = adapterSnapshot;
        if (adapters.length == 0 || Boolean.TRUE.equals(IN_ADAPTER_CALLBACK.get())) {
            return false;
        }
        IN_ADAPTER_CALLBACK.set(true);
        try {
            for (WaterloggedBlockApi.Adapter adapter : adapters) {
                if (!adapter.matches(state)) continue;
                boolean bl = adapter.isWaterlogged(state);
                return bl;
            }
        }
        finally {
            IN_ADAPTER_CALLBACK.remove();
        }
        return false;
    }

    private static Set<EnumFacing> getPossibleFlowDirections(World world, BlockPos pos, EnumFacing vertical, Fluid fluid, int maximumDistance) {
        int shortestSlope = Integer.MAX_VALUE;
        EnumSet<EnumFacing> directions = EnumSet.noneOf(EnumFacing.class);
        for (EnumFacing direction : EnumFacing.Plane.HORIZONTAL) {
            int slope;
            BlockPos target = pos.func_177972_a(direction);
            if (!WaterloggedPlantFluid.canFlowInto(world, target, fluid) || !WaterloggedPlantFluid.canPassThrough(world, pos, target, direction)) continue;
            BlockPos verticalTarget = target.func_177972_a(vertical);
            int n = slope = !WaterloggedPlantFluid.canFlowInto(world, verticalTarget, fluid) || !WaterloggedPlantFluid.canPassThrough(world, target, verticalTarget, vertical) ? WaterloggedPlantFluid.getSlopeDistance(world, target, 1, direction.func_176734_d(), vertical, fluid, maximumDistance) : 0;
            if (slope < shortestSlope) {
                directions.clear();
                shortestSlope = slope;
            }
            if (slope != shortestSlope) continue;
            directions.add(direction);
        }
        return directions;
    }

    private static int getSlopeDistance(World world, BlockPos pos, int distance, EnumFacing excludedDirection, EnumFacing vertical, Fluid fluid, int maximumDistance) {
        int shortest = 1000;
        for (EnumFacing direction : EnumFacing.Plane.HORIZONTAL) {
            BlockPos target;
            if (direction == excludedDirection || !WaterloggedPlantFluid.canFlowInto(world, target = pos.func_177972_a(direction), fluid) || !WaterloggedPlantFluid.canPassThrough(world, pos, target, direction)) continue;
            BlockPos verticalTarget = target.func_177972_a(vertical);
            if (WaterloggedPlantFluid.canFlowInto(world, verticalTarget, fluid) && WaterloggedPlantFluid.canPassThrough(world, target, verticalTarget, vertical)) {
                return distance;
            }
            if (distance >= maximumDistance) continue;
            shortest = Math.min(shortest, WaterloggedPlantFluid.getSlopeDistance(world, target, distance + 1, direction.func_176734_d(), vertical, fluid, maximumDistance));
        }
        return shortest;
    }

    private static boolean canFlowInto(World world, BlockPos pos, Fluid fluid) {
        Material sourceMaterial;
        Block fluidBlock;
        IBlockState state = world.func_180495_p(pos);
        Fluid contained = WaterloggedBlockApi.getContainedFluid((IBlockAccess)world, pos);
        if (contained == fluid) {
            return false;
        }
        if (WaterloggedPlantFluid.isVanillaMix(fluid, contained)) {
            return true;
        }
        IBlockState wetState = WaterloggedPlantFluid.withWaterlogged(state, true);
        if (wetState != null || FFDConfig.isAdditionalWaterloggingBlock((IBlockAccess)world, state.func_177230_c()) || WaterloggedBlockApi.isWaterlogged((IBlockAccess)world, pos)) {
            return false;
        }
        Block block = fluidBlock = fluid == null ? null : fluid.getBlock();
        if (fluidBlock instanceof BlockFluidBase) {
            return ((BlockFluidBase)fluidBlock).canDisplace((IBlockAccess)world, pos);
        }
        Material material = state.func_185904_a();
        return material != (sourceMaterial = WaterloggedBlockApi.sourceState(fluid).func_185904_a()) && material != Material.field_151587_i && !WaterloggedPlantFluid.isFlowBlocked(world, pos);
    }

    private static boolean isFlowBlocked(World world, BlockPos pos) {
        IBlockState state = world.func_180495_p(pos);
        Block block = state.func_177230_c();
        Material material = state.func_185904_a();
        if (block instanceof BlockDoor || block instanceof BlockSign || block == Blocks.field_150468_ap || block == Blocks.field_150436_aH) {
            return true;
        }
        return material == Material.field_151567_E || material == Material.field_189963_J || material.func_76230_c();
    }

    private static boolean placeFlow(World world, BlockPos sourcePos, BlockPos pos, EnumFacing direction, int level, Fluid fluid) {
        IBlockState flowState;
        IBlockState oldState = world.func_180495_p(pos);
        if (fluid == FluidRegistry.WATER && WaterloggedPlantFluid.tryFormWaterSource(world, pos, oldState)) {
            return true;
        }
        Fluid existingFluid = WaterloggedBlockApi.getContainedFluid((IBlockAccess)world, pos);
        if (existingFluid == fluid) {
            return false;
        }
        if (WaterloggedPlantFluid.mixFluids(world, sourcePos, pos, direction, WaterloggedPlantFluid.flowState(fluid, level), oldState, fluid, existingFluid)) {
            return true;
        }
        if (WaterloggedBlockApi.isWaterlogged((IBlockAccess)world, pos)) {
            return false;
        }
        if (!WaterloggedPlantFluid.canFlowInto(world, pos, fluid)) {
            return false;
        }
        Block fluidBlock = fluid.getBlock();
        if (fluidBlock instanceof BlockFluidBase && !((BlockFluidBase)fluidBlock).displaceIfPossible(world, pos)) {
            return false;
        }
        if (!(fluidBlock instanceof BlockFluidBase) && oldState.func_185904_a() != Material.field_151579_a && oldState.func_177230_c() != Blocks.field_150431_aC) {
            oldState.func_177230_c().func_176226_b(world, pos, oldState, 0);
        }
        if ((flowState = WaterloggedPlantFluid.flowState(fluid, level)).func_177230_c() != Blocks.field_150350_a) {
            IBlockState placedState = ForgeEventFactory.fireFluidPlaceBlockEvent((World)world, (BlockPos)pos, (BlockPos)sourcePos, (IBlockState)flowState);
            if (WaterloggedPlantFluid.isWaterloggedBlock(oldState)) {
                WaterloggedBlockApi.recordContainedFluid(world, pos, null);
            }
            if (world.func_180501_a(pos, placedState, 3)) {
                Fluid placedFluid = WaterloggedBlockApi.getFluidForBlock(placedState.func_177230_c());
                if (placedFluid != null) {
                    world.func_175684_a(pos, placedState.func_177230_c(), WaterloggedBlockApi.fluidTickRate(world, placedFluid));
                }
                return true;
            }
        }
        return false;
    }

    private static boolean canFluidsMeet(World world, BlockPos sourcePos, IBlockState sourceState, BlockPos targetPos, IBlockState targetState, EnumFacing direction) {
        return WaterloggedPlantFluid.canPassThrough(world, sourcePos, targetPos, direction) || sourceState.func_177230_c() instanceof BlockLeaves && WaterloggedPlantFluid.isWaterloggedBlock(sourceState) || targetState.func_177230_c() instanceof BlockLeaves && WaterloggedPlantFluid.isWaterloggedBlock(targetState);
    }

    private static boolean mixFluids(World world, BlockPos sourcePos, BlockPos pos, EnumFacing direction, IBlockState sourceState, IBlockState targetState, Fluid source, Fluid target) {
        BlockPos resultPos;
        if (source == null || target == null || source == target) {
            return false;
        }
        IBlockState result = WaterloggedPlantFluid.getMixResult(world, pos, sourcePos, direction, sourceState, targetState, source, target);
        if (result == null) {
            return false;
        }
        BlockPos blockPos = resultPos = WaterloggedBlockApi.isWaterlogged((IBlockAccess)world, pos) ? sourcePos : pos;
        if (WaterloggedBlockApi.isWaterlogged((IBlockAccess)world, resultPos)) {
            return false;
        }
        BlockPos otherPos = resultPos.equals((Object)pos) ? sourcePos : pos;
        result = ForgeEventFactory.fireFluidPlaceBlockEvent((World)world, (BlockPos)resultPos, (BlockPos)otherPos, (IBlockState)result);
        if (!world.func_180501_a(resultPos, result, 3)) {
            return false;
        }
        WaterloggedBlockApi.recordContainedFluid(world, resultPos, null);
        if (WaterloggedPlantFluid.isVanillaMix(source, target)) {
            WaterloggedPlantFluid.playMixEffects(world, resultPos);
        }
        return true;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static IBlockState getMixResult(World world, BlockPos targetPos, BlockPos sourcePos, EnumFacing side, IBlockState sourceState, IBlockState targetState, Fluid source, Fluid target) {
        IBlockState result = WaterloggedPlantFluid.vanillaMixResult(world, targetPos, sourcePos, side, sourceState, targetState, source, target);
        if (result != null) {
            return result;
        }
        Class<WaterloggedPlantFluid> clazz = WaterloggedPlantFluid.class;
        synchronized (WaterloggedPlantFluid.class) {
            ArrayList<WaterloggedBlockApi.FluidMixRule> rules = new ArrayList<WaterloggedBlockApi.FluidMixRule>(FLUID_MIX_RULES);
            // ** MonitorExit[var10_9] (shouldn't be in output)
            for (WaterloggedBlockApi.FluidMixRule rule : rules) {
                if (!rule.matches(source, target) || (result = rule.getResult(world, targetPos, sourcePos, side, sourceState, targetState)) == null) continue;
                return result;
            }
            return null;
        }
    }

    private static IBlockState vanillaMixResult(World world, BlockPos targetPos, BlockPos sourcePos, EnumFacing side, IBlockState sourceState, IBlockState targetState, Fluid source, Fluid target) {
        if (!WaterloggedPlantFluid.isVanillaMix(source, target)) {
            return null;
        }
        if (WaterloggedPlantFluid.isFlowingFluidState(sourceState) && WaterloggedPlantFluid.isFlowingFluidState(targetState)) {
            return Blocks.field_150348_b.func_176223_P();
        }
        Material sourceMaterial = WaterloggedBlockApi.sourceState(source).func_185904_a();
        if (sourceMaterial == Material.field_151587_i) {
            int sourceLevel = WaterloggedPlantFluid.fluidLevel(sourceState);
            if (WaterloggedPlantFluid.isWaterloggedBlock(targetState)) {
                return sourceLevel == 0 ? Blocks.field_150343_Z.func_176223_P() : Blocks.field_150348_b.func_176223_P();
            }
            return side == EnumFacing.DOWN ? Blocks.field_150348_b.func_176223_P() : (sourceLevel == 0 ? Blocks.field_150343_Z.func_176223_P() : Blocks.field_150347_e.func_176223_P());
        }
        int targetLevel = WaterloggedPlantFluid.fluidLevel(targetState);
        if (targetLevel > 4) {
            return null;
        }
        return targetLevel == 0 ? Blocks.field_150343_Z.func_176223_P() : Blocks.field_150347_e.func_176223_P();
    }

    private static boolean isFlowingFluidState(IBlockState state) {
        return WaterloggedPlantFluid.isWaterloggedBlock(state) || WaterloggedPlantFluid.fluidLevel(state) > 0;
    }

    private static boolean isVanillaMix(Fluid first, Fluid second) {
        if (first == null || second == null || first == second) {
            return false;
        }
        Material firstMaterial = WaterloggedBlockApi.sourceState(first).func_185904_a();
        Material secondMaterial = WaterloggedBlockApi.sourceState(second).func_185904_a();
        return firstMaterial == Material.field_151586_h && secondMaterial == Material.field_151587_i || firstMaterial == Material.field_151587_i && secondMaterial == Material.field_151586_h;
    }

    private static void playMixEffects(World world, BlockPos pos) {
        world.func_184133_a(null, pos, SoundEvents.field_187659_cY, SoundCategory.BLOCKS, 0.5f, 2.6f + (world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat()) * 0.8f);
        for (int index = 0; index < 8; ++index) {
            world.func_175688_a(EnumParticleTypes.SMOKE_LARGE, (double)pos.func_177958_n() + world.field_73012_v.nextDouble(), (double)pos.func_177956_o() + 1.2, (double)pos.func_177952_p() + world.field_73012_v.nextDouble(), 0.0, 0.0, 0.0, new int[0]);
        }
    }

    private static int horizontalFlowLevel(World world, Fluid fluid) {
        if (fluid.getBlock() instanceof BlockFluidBase) {
            return 1;
        }
        Material material = WaterloggedBlockApi.sourceState(fluid).func_185904_a();
        return material == Material.field_151587_i && !world.field_73011_w.func_177500_n() ? 2 : 1;
    }

    private static int slopeDistance(World world, Fluid fluid) {
        Material material = WaterloggedBlockApi.sourceState(fluid).func_185904_a();
        if (!(fluid.getBlock() instanceof BlockFluidBase)) {
            return material == Material.field_151587_i && !world.field_73011_w.func_177500_n() ? 2 : 4;
        }
        return Math.max(1, WaterloggedPlantFluid.fluidQuanta(fluid) / 2);
    }

    private static int fluidQuanta(Fluid fluid) {
        int quanta = 8;
        try {
            Field field = WaterloggedPlantFluid.quantaPerBlockField();
            if (field != null) {
                quanta = field.getInt(fluid.getBlock());
            }
        }
        catch (IllegalAccessException illegalAccessException) {
            // empty catch block
        }
        return Math.max(1, quanta);
    }

    private static Field quantaPerBlockField() {
        if (!quantaPerBlockFieldResolved) {
            quantaPerBlockFieldResolved = true;
            try {
                quantaPerBlockField = BlockFluidBase.class.getDeclaredField("quantaPerBlock");
                quantaPerBlockField.setAccessible(true);
            }
            catch (ReflectiveOperationException ignored) {
                quantaPerBlockField = null;
            }
        }
        return quantaPerBlockField;
    }

    private static IBlockState flowState(Fluid fluid, int level) {
        if (fluid == null || fluid.getBlock() == null) {
            return Blocks.field_150350_a.func_176223_P();
        }
        IBlockState state = fluid == FluidRegistry.WATER ? Blocks.field_150358_i.func_176223_P() : (fluid == FluidRegistry.LAVA ? Blocks.field_150356_k.func_176223_P() : fluid.getBlock().func_176223_P());
        if (state.func_177227_a().contains(BlockLiquid.field_176367_b)) {
            return state.func_177226_a((IProperty)BlockLiquid.field_176367_b, (Comparable)Integer.valueOf(Math.max(0, Math.min(15, level))));
        }
        if (state.func_177227_a().contains(BlockFluidBase.LEVEL)) {
            return state.func_177226_a((IProperty)BlockFluidBase.LEVEL, (Comparable)Integer.valueOf(Math.max(0, Math.min(15, level))));
        }
        return state;
    }

    public static boolean tryFormWaterSource(World world, BlockPos pos, IBlockState state) {
        if (!WaterloggedPlantFluid.canFormWaterSource(world, pos, state)) {
            return false;
        }
        IBlockState wet = WaterloggedPlantFluid.withWaterlogged(state, true);
        if (world.func_180501_a(pos, wet, 3)) {
            world.func_175684_a(pos, wet.func_177230_c(), 5);
            return true;
        }
        return false;
    }

    private static boolean canFormWaterSource(World world, BlockPos pos, IBlockState state) {
        if (WaterloggedBlockApi.isWaterlogged((IBlockAccess)world, pos) || WaterloggedPlantFluid.withWaterlogged(state, true) == null || !world.func_175648_a(pos, 1, false)) {
            return false;
        }
        IBlockState below = world.func_180495_p(pos.func_177977_b());
        if (!below.func_185904_a().func_76220_a() && !WaterloggedPlantFluid.isSourceWater(below)) {
            return false;
        }
        int sources = 0;
        for (EnumFacing side : EnumFacing.Plane.HORIZONTAL) {
            BlockPos neighbor = pos.func_177972_a(side);
            if (!WaterloggedPlantFluid.isSourceWater((IBlockAccess)world, neighbor) || !WaterloggedPlantFluid.canPassThrough(world, pos, neighbor, side) || ++sources < 2) continue;
            return ForgeEventFactory.canCreateFluidSource((World)world, (BlockPos)pos, (IBlockState)state, (boolean)true);
        }
        return false;
    }

    public static boolean canPassThrough(World world, BlockPos source, BlockPos target, EnumFacing direction) {
        ArrayList<double[]> rectangles = new ArrayList<double[]>();
        WaterloggedPlantFluid.collectFaceRectangles(world, source, direction, rectangles);
        WaterloggedPlantFluid.collectFaceRectangles(world, target, direction.func_176734_d(), rectangles);
        if (rectangles.isEmpty()) {
            return true;
        }
        TreeSet<Double> x = new TreeSet<Double>();
        TreeSet<Double> y = new TreeSet<Double>();
        x.add(0.0);
        x.add(1.0);
        y.add(0.0);
        y.add(1.0);
        for (double[] rectangle : rectangles) {
            x.add(rectangle[0]);
            x.add(rectangle[2]);
            y.add(rectangle[1]);
            y.add(rectangle[3]);
        }
        Double[] xs = x.toArray(new Double[0]);
        Double[] ys = y.toArray(new Double[0]);
        for (int i = 1; i < xs.length; ++i) {
            for (int j = 1; j < ys.length; ++j) {
                double cx = (xs[i - 1] + xs[i]) * 0.5;
                double cy = (ys[j - 1] + ys[j]) * 0.5;
                boolean covered = false;
                for (double[] rectangle : rectangles) {
                    if (!(cx > rectangle[0]) || !(cx < rectangle[2]) || !(cy > rectangle[1]) || !(cy < rectangle[3])) continue;
                    covered = true;
                    break;
                }
                if (covered) continue;
                return true;
            }
        }
        return false;
    }

    private static void collectFaceRectangles(World world, BlockPos pos, EnumFacing side, List<double[]> rectangles) {
        IBlockState state = world.func_180495_p(pos);
        ArrayList boxes = new ArrayList();
        state.func_185908_a(world, pos, new AxisAlignedBB(pos).func_186662_g(0.001), boxes, null, false);
        for (AxisAlignedBB box : boxes) {
            int axis;
            double[] min = new double[]{box.field_72340_a - (double)pos.func_177958_n(), box.field_72338_b - (double)pos.func_177956_o(), box.field_72339_c - (double)pos.func_177952_p()};
            double[] max = new double[]{box.field_72336_d - (double)pos.func_177958_n(), box.field_72337_e - (double)pos.func_177956_o(), box.field_72334_f - (double)pos.func_177952_p()};
            int n = side.func_176740_k() == EnumFacing.Axis.X ? 0 : (axis = side.func_176740_k() == EnumFacing.Axis.Y ? 1 : 2);
            boolean bl = side.func_176743_c() == EnumFacing.AxisDirection.POSITIVE ? max[axis] >= 1.0 && min[axis] < 1.0 : min[axis] <= 0.0 && max[axis] > 0.0;
            boolean touches = bl;
            if (!touches) continue;
            int a = axis == 0 ? 1 : 0;
            int b = axis == 2 ? 1 : 2;
            double x0 = Math.max(0.0, min[a]);
            double y0 = Math.max(0.0, min[b]);
            double x1 = Math.min(1.0, max[a]);
            double y1 = Math.min(1.0, max[b]);
            if (!(x0 < x1) || !(y0 < y1)) continue;
            rectangles.add(new double[]{x0, y0, x1, y1});
        }
    }

    static {
        ADAPTERS = new ArrayList<WaterloggedBlockApi.Adapter>();
        adapterSnapshot = new WaterloggedBlockApi.Adapter[0];
        FLUID_MIX_RULES = new ArrayList<WaterloggedBlockApi.FluidMixRule>();
        IN_ADAPTER_CALLBACK = new ThreadLocal();
        WORLDGEN_DEPTH = new ThreadLocal();
        RENDER_STATES = new LinkedHashMap<Block, ExtendedBlockState>();
        WATER_ABOVE = new BooleanProperty("water_above");
        WATER_NORTH_VISIBLE = new BooleanProperty("water_north_visible");
        WATER_SOUTH_VISIBLE = new BooleanProperty("water_south_visible");
        WATER_WEST_VISIBLE = new BooleanProperty("water_west_visible");
        WATER_EAST_VISIBLE = new BooleanProperty("water_east_visible");
        WATER_DOWN_VISIBLE = new BooleanProperty("water_down_visible");
        WATER_NORTH_WEST = new FloatProperty("water_north_west");
        WATER_SOUTH_WEST = new FloatProperty("water_south_west");
        WATER_SOUTH_EAST = new FloatProperty("water_south_east");
        WATER_NORTH_EAST = new FloatProperty("water_north_east");
        WATER_MODEL_OFFSET_X = new FloatProperty("water_model_offset_x", -1.0f, 1.0f);
        WATER_MODEL_OFFSET_Y = new FloatProperty("water_model_offset_y", -1.0f, 1.0f);
        WATER_MODEL_OFFSET_Z = new FloatProperty("water_model_offset_z", -1.0f, 1.0f);
        CONTAINED_FLUID = new StringProperty("contained_fluid");
    }

    public static final class WorldgenScope
    implements AutoCloseable {
        private boolean closed;

        private WorldgenScope() {
        }

        @Override
        public void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            Integer depth = (Integer)WORLDGEN_DEPTH.get();
            if (depth == null || depth <= 1) {
                WORLDGEN_DEPTH.remove();
            } else {
                WORLDGEN_DEPTH.set(depth - 1);
            }
        }
    }

    private static final class StringProperty
    implements IUnlistedProperty<String> {
        private final String name;

        private StringProperty(String name) {
            this.name = name;
        }

        public String getName() {
            return this.name;
        }

        public boolean isValid(String value) {
            return value != null;
        }

        public Class<String> getType() {
            return String.class;
        }

        public String valueToString(String value) {
            return value;
        }
    }

    private static final class FloatProperty
    implements IUnlistedProperty<Float> {
        private final String name;
        private final float minimum;
        private final float maximum;

        private FloatProperty(String name) {
            this(name, 0.0f, 1.0f);
        }

        private FloatProperty(String name, float minimum, float maximum) {
            this.name = name;
            this.minimum = minimum;
            this.maximum = maximum;
        }

        public String getName() {
            return this.name;
        }

        public boolean isValid(Float value) {
            return value != null && !value.isNaN() && !value.isInfinite() && value.floatValue() >= this.minimum && value.floatValue() <= this.maximum;
        }

        public Class<Float> getType() {
            return Float.class;
        }

        public String valueToString(Float value) {
            return String.valueOf(value);
        }
    }

    private static final class BooleanProperty
    implements IUnlistedProperty<Boolean> {
        private final String name;

        private BooleanProperty(String name) {
            this.name = name;
        }

        public String getName() {
            return this.name;
        }

        public boolean isValid(Boolean value) {
            return value != null;
        }

        public Class<Boolean> getType() {
            return Boolean.class;
        }

        public String valueToString(Boolean value) {
            return String.valueOf(value);
        }
    }
}

