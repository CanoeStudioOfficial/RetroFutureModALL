package com.canoestudio.retrofuturemccore.api.fluid;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.canoestudio.retrofuturemccore.Tags;
import com.canoestudio.retrofuturemccore.internal.fluid.RetroFluidloggedData;
import com.canoestudio.retrofuturemccore.internal.fluid.WaterloggedStateCarrier;
import net.minecraft.block.Block;
import net.minecraft.block.BlockChest;
import net.minecraft.block.BlockButton;
import net.minecraft.block.BlockEnderChest;
import net.minecraft.block.BlockBarrier;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.BlockFence;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockLadder;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockPane;
import net.minecraft.block.BlockPressurePlate;
import net.minecraft.block.BlockRailBase;
import net.minecraft.block.BlockSign;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.BlockTrapDoor;
import net.minecraft.block.BlockWall;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.fml.common.Mod;

/** Shared waterlogging API migrated from Farmer's Future Delight. */
@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class WaterloggedBlockApi {
    public static final PropertyBool UNIVERSAL_WATERLOGGED = new UniversalWaterloggedProperty();

    private static final Set<Block> RENDERED_BLOCKS =
            Collections.newSetFromMap(new IdentityHashMap<Block, Boolean>());
    private static final Set<Block> WATER_COLOR_BLOCKS =
            Collections.newSetFromMap(new IdentityHashMap<Block, Boolean>());
    private static final Set<ResourceLocation> RENDERED_MODELS =
            Collections.newSetFromMap(new HashMap<ResourceLocation, Boolean>());
    private static final Map<Block, Block> STATE_CARRIERS = new IdentityHashMap<>();
    private static final Map<IBlockState, Integer> WET_LEGACY_IDS = new IdentityHashMap<>();
    private static final Map<Integer, IBlockState> WET_STATES_BY_LEGACY_ID =
            new LinkedHashMap<>();

    private WaterloggedBlockApi() {
    }

    public interface Adapter {
        boolean matches(IBlockState state);

        boolean isWaterlogged(IBlockState state);

        IBlockState withWaterlogged(IBlockState state, boolean waterlogged);
    }

    public interface FluidMixRule {
        boolean matches(Fluid source, Fluid target);

        IBlockState getResult(World world, BlockPos targetPos, BlockPos sourcePos,
                EnumFacing side, IBlockState sourceState, IBlockState targetState);
    }

    public static boolean isWaterloggingEnabled() {
        return true;
    }

    public static void registerAdapter(Adapter adapter) {
        WaterloggedPlantFluid.registerAdapter(adapter);
    }

    public static void unregisterAdapter(Adapter adapter) {
        WaterloggedPlantFluid.unregisterAdapter(adapter);
    }

    public static void registerFluidMixRule(FluidMixRule rule) {
        WaterloggedPlantFluid.registerFluidMixRule(rule);
    }

    public static void unregisterFluidMixRule(FluidMixRule rule) {
        WaterloggedPlantFluid.unregisterFluidMixRule(rule);
    }

    public static synchronized void registerRenderedBlock(Block block) {
        if (block != null && (hasUniversalWaterloggedProperty(block.getDefaultState())
                || block instanceof RetroWaterloggedBlock)) {
            RENDERED_BLOCKS.add(block);
        }
    }

    public static synchronized void registerWaterColorBlock(Block block) {
        if (block != null && (hasUniversalWaterloggedProperty(block.getDefaultState())
                || block instanceof RetroWaterloggedBlock)) {
            WATER_COLOR_BLOCKS.add(block);
        }
    }

    public static synchronized void registerRenderedModel(ResourceLocation model) {
        if (model != null) {
            RENDERED_MODELS.add(new ResourceLocation(model.getNamespace(), model.getPath()));
        }
    }

    public static synchronized List<Block> renderedBlocks() {
        return new ArrayList<>(RENDERED_BLOCKS);
    }

    public static synchronized List<Block> waterColorBlocks() {
        return new ArrayList<>(WATER_COLOR_BLOCKS);
    }

    public static synchronized boolean isRenderedModel(ResourceLocation model) {
        if (model == null) {
            return false;
        }
        ResourceLocation plain = new ResourceLocation(model.getNamespace(), model.getPath());
        if (RENDERED_MODELS.contains(plain)) {
            return true;
        }
        for (Block block : RENDERED_BLOCKS) {
            ResourceLocation name = block.getRegistryName();
            if (name != null && name.equals(plain)) {
                return true;
            }
        }
        return false;
    }

    public static boolean hasUniversalWaterloggedProperty(IBlockState state) {
        if (state == null) {
            return false;
        }
        for (IProperty<?> property : state.getPropertyKeys()) {
            if (property == UNIVERSAL_WATERLOGGED) {
                return true;
            }
        }
        return false;
    }

    public static IProperty<?>[] appendUniversalWaterloggedProperty(Block block,
            IProperty<?>[] properties) {
        if (!isWaterloggingEnabled() || block == null || properties == null
                || !supportsUniversalWaterlogging(block)) {
            return properties;
        }
        for (IProperty<?> property : properties) {
            if (property == UNIVERSAL_WATERLOGGED || "waterlogged".equals(property.getName())) {
                return properties;
            }
        }
        IProperty<?>[] expanded = Arrays.copyOf(properties, properties.length + 1);
        expanded[properties.length] = UNIVERSAL_WATERLOGGED;
        return expanded;
    }

    public static synchronized void prepareUniversalStateCarriers(IForgeRegistry<Block> registry) {
        if (registry == null) {
            return;
        }
        List<Block> sources = new ArrayList<>();
        for (Block block : registry.getValuesCollection()) {
            if (hasUniversalWaterloggedProperty(block.getDefaultState())) {
                registerRenderedBlock(block);
                registerWaterColorBlock(block);
                if (requiresStateCarrier(block) && block.getRegistryName() != null) {
                    sources.add(block);
                }
            }
        }
        for (Block source : sources) {
            if (STATE_CARRIERS.containsKey(source)) {
                continue;
            }
            ResourceLocation name = source.getRegistryName();
            Block carrier = new WaterloggedStateCarrier();
            carrier.setRegistryName(new ResourceLocation("retrofuturemccore",
                    "waterlogged_state/" + name.getNamespace() + "/" + name.getPath()));
            registry.register(carrier);
            STATE_CARRIERS.put(source, carrier);
        }
    }

    @SubscribeEvent
    public static void onBlockRegistry(RegistryEvent.Register<Block> event) {
        prepareUniversalStateCarriers(event.getRegistry());
    }

    public static synchronized void initializeUniversalStateMappings() {
        WET_LEGACY_IDS.clear();
        WET_STATES_BY_LEGACY_ID.clear();
        if (!isWaterloggingEnabled()) {
            return;
        }
        for (Block source : ForgeRegistries.BLOCKS.getValuesCollection()) {
            if (!hasUniversalWaterloggedProperty(source.getDefaultState())) {
                continue;
            }
            registerRenderedBlock(source);
            registerWaterColorBlock(source);
            List<IBlockState> dryStates = persistedDryStates(source);
            List<Integer> freeMetas = freeMetadataValues(source, dryStates);
            Block alias = freeMetas.size() >= dryStates.size() ? source : STATE_CARRIERS.get(source);
            if (alias == null) {
                continue;
            }
            int aliasId = Block.getIdFromBlock(alias);
            if (aliasId < 0) {
                continue;
            }
            for (int index = 0; index < dryStates.size(); index++) {
                IBlockState wet = dryStates.get(index).withProperty(UNIVERSAL_WATERLOGGED, true);
                int aliasMeta = alias == source ? freeMetas.get(index) : index;
                int paletteId = aliasId << 4 | aliasMeta;
                int legacyId = aliasId | aliasMeta << 12;
                int sourceMeta = source.getMetaFromState(dryStates.get(index)) & 15;
                for (IBlockState variant : source.getBlockState().getValidStates()) {
                    if (hasUniversalWaterloggedProperty(variant)
                            && Boolean.TRUE.equals(variant.getValue(UNIVERSAL_WATERLOGGED)
                            ) && (source.getMetaFromState(variant) & 15) == sourceMeta) {
                        Block.BLOCK_STATE_IDS.put(variant, paletteId);
                        WET_LEGACY_IDS.put(variant, legacyId);
                    }
                }
                Block.BLOCK_STATE_IDS.put(wet, paletteId);
                WET_LEGACY_IDS.put(wet, legacyId);
                WET_STATES_BY_LEGACY_ID.put(legacyId, wet);
            }
        }
    }

    public static synchronized int encodeUniversalStateId(int stateId, IBlockState state) {
        Integer encoded = WET_LEGACY_IDS.get(state);
        return encoded == null ? stateId : encoded;
    }

    public static synchronized IBlockState decodeUniversalStateId(IBlockState state, int stateId) {
        IBlockState decoded = WET_STATES_BY_LEGACY_ID.get(stateId);
        return decoded == null ? state : decoded;
    }

    public static Map<IProperty<?>, Comparable<?>> withoutUniversalWaterloggedProperty(
            Map<IProperty<?>, Comparable<?>> properties) {
        if (properties == null || !properties.containsKey(UNIVERSAL_WATERLOGGED)) {
            return properties;
        }
        Map<IProperty<?>, Comparable<?>> filtered = new LinkedHashMap<>();
        for (Map.Entry<IProperty<?>, Comparable<?>> entry : properties.entrySet()) {
            if (entry.getKey() != UNIVERSAL_WATERLOGGED) {
                filtered.put(entry.getKey(), entry.getValue());
            }
        }
        return filtered;
    }

    public static boolean canBeWaterlogged(IBlockState state) {
        return WaterloggedPlantFluid.withWaterlogged(state, true) != null;
    }

    public static boolean isWaterlogged(IBlockState state) {
        return WaterloggedPlantFluid.isWaterloggedBlock(state);
    }

    public static boolean isWaterlogged(IBlockAccess world, BlockPos pos) {
        if (world == null || pos == null) {
            return false;
        }
        IBlockState state = world.getBlockState(pos);
        return isWaterlogged(state) || RetroFluidloggedData.has(world, pos);
    }

    public static boolean containsWater(IBlockState state) {
        return WaterloggedPlantFluid.containsWater(state);
    }

    public static boolean containsWater(IBlockAccess world, BlockPos pos) {
        return getContainedFluid(world, pos) == FluidRegistry.WATER;
    }

    public static boolean isWaterSource(IBlockState state) {
        return WaterloggedPlantFluid.isSourceWater(state);
    }

    public static boolean isWaterSource(IBlockAccess world, BlockPos pos) {
        return getSourceFluid(world, pos) == FluidRegistry.WATER;
    }

    public static boolean isWater(IBlockAccess world, BlockPos pos) {
        return RetroFluidCompat.isWater(world, pos);
    }

    public static Fluid getContainedFluid(IBlockAccess world, BlockPos pos) {
        Fluid stored = RetroFluidloggedData.get(world, pos);
        if (stored != null) {
            return stored;
        }
        return isWaterlogged(world, pos) ? FluidRegistry.WATER : getFluidForBlock(world.getBlockState(pos).getBlock());
    }

    public static boolean containsFluid(IBlockAccess world, BlockPos pos, Fluid fluid) {
        return fluid != null && getContainedFluid(world, pos) == fluid;
    }

    public static Fluid getSourceFluid(IBlockAccess world, BlockPos pos) {
        if (isWaterlogged(world, pos)) {
            return getContainedFluid(world, pos);
        }
        IBlockState state = world.getBlockState(pos);
        Fluid fluid = getFluidForBlock(state.getBlock());
        return fluid != null && WaterloggedPlantFluid.isSourceFluid(state) ? fluid : null;
    }

    public static boolean isFluidSource(IBlockAccess world, BlockPos pos) {
        return getSourceFluid(world, pos) != null;
    }

    public static IBlockState withWaterlogged(IBlockState state, boolean waterlogged) {
        return WaterloggedPlantFluid.withWaterlogged(state, waterlogged);
    }

    public static boolean setContainedFluid(World world, BlockPos pos, IBlockState state,
            Fluid fluid, int flags) {
        if (world == null || pos == null || fluid == null || isWaterlogged(world, pos)) {
            return false;
        }
        IBlockState wet = withWaterlogged(state, true);
        if (wet == null) {
            return false;
        }
        if (!world.setBlockState(pos, wet, flags)) {
            return false;
        }
        recordContainedFluid(world, pos, fluid, 0);
        world.scheduleUpdate(pos, wet.getBlock(), fluidTickRate(world, fluid));
        return true;
    }

    public static void recordContainedFluid(World world, BlockPos pos, Fluid fluid) {
        recordContainedFluid(world, pos, fluid, 0);
    }

    public static void recordContainedFluid(World world, BlockPos pos, Fluid fluid, int level) {
        RetroFluidloggedData.set(world, pos, fluid == FluidRegistry.WATER ? null : fluid, level);
    }

    public static IBlockState getFluidState(IBlockAccess world, BlockPos pos) {
        return WaterloggedPlantFluid.getFluidState(world, pos);
    }

    public static IBlockState getFluidState(IBlockState state) {
        return WaterloggedPlantFluid.getFluidState(state);
    }

    public static IBlockState getReplacementState(IBlockAccess world, BlockPos pos, IBlockState state) {
        return isWaterlogged(world, pos) ? getFluidState(world, pos) : Blocks.AIR.getDefaultState();
    }

    public static IBlockState getReplacementState(IBlockState state) {
        return isWaterlogged(state) ? Blocks.WATER.getDefaultState() : Blocks.AIR.getDefaultState();
    }

    public static boolean restoreFluid(World world, BlockPos pos, IBlockState state, int flags) {
        IBlockState replacement = getReplacementState(world, pos, state);
        boolean changed = world.setBlockState(pos, replacement, flags);
        if (changed) {
            recordContainedFluid(world, pos, null);
        }
        return changed;
    }

    public static Vec3d modifyAcceleration(World world, BlockPos pos, Entity entity, Vec3d motion) {
        IBlockState state = world.getBlockState(pos);
        if (!isWaterlogged(world, pos)) {
            return containsWater(state)
                    ? Blocks.WATER.modifyAcceleration(world, pos, entity, motion) : motion;
        }
        int currentDepth = renderedDepth(getFluidState(world, pos));
        Vec3d flow = Vec3d.ZERO;
        for (EnumFacing direction : EnumFacing.Plane.HORIZONTAL) {
            BlockPos target = pos.offset(direction);
            IBlockState targetState = world.getBlockState(target);
            int targetDepth = renderedDepth(getFluidState(world, target));
            if (targetDepth >= 0) {
                flow = addFlow(flow, direction, targetDepth - currentDepth);
            } else if (!targetState.getMaterial().blocksMovement()) {
                int lowerDepth = renderedDepth(getFluidState(world, target.down()));
                if (lowerDepth >= 0) {
                    flow = addFlow(flow, direction, lowerDepth - (currentDepth - 8));
                }
            }
        }
        return flow.lengthSquared() == 0.0D ? motion : motion.add(flow.normalize());
    }

    private static int renderedDepth(IBlockState state) {
        if (isWaterlogged(state)) {
            return 0;
        }
        if (state == null || state.getMaterial() != Material.WATER
                || !state.getPropertyKeys().contains(BlockLiquid.LEVEL)) {
            return -1;
        }
        int level = state.getValue(BlockLiquid.LEVEL);
        return level >= 8 ? 0 : level;
    }

    private static Vec3d addFlow(Vec3d flow, EnumFacing direction, int depthDifference) {
        return flow.add(direction.getXOffset() * depthDifference,
                direction.getYOffset() * depthDifference,
                direction.getZOffset() * depthDifference);
    }

    public static IUnlistedProperty<?>[] extendedProperties() {
        return WaterloggedPlantFluid.extendedProperties();
    }

    public static IBlockState getExtendedState(IBlockState state, IBlockAccess world, BlockPos pos) {
        return WaterloggedPlantFluid.getExtendedState(state, world, pos);
    }

    public static void onBlockAdded(World world, BlockPos pos, Block block) {
        WaterloggedPlantFluid.onBlockAdded(world, pos, block);
    }

    public static void onNeighborChanged(World world, BlockPos pos, Block block) {
        WaterloggedPlantFluid.onNeighborChanged(world, pos, block);
    }

    public static void updateTick(World world, BlockPos pos, IBlockState state) {
        WaterloggedPlantFluid.updateTick(world, pos, state);
    }

    public static IBlockState sourceState(Fluid fluid) {
        if (fluid == null || fluid.getBlock() == null) {
            return Blocks.AIR.getDefaultState();
        }
        try {
            return fluid.getBlock().getStateFromMeta(0);
        } catch (RuntimeException ignored) {
            return fluid.getBlock().getDefaultState();
        }
    }

    public static Fluid getFluidForBlock(Block block) {
        if (block == Blocks.WATER || block == Blocks.FLOWING_WATER) {
            return FluidRegistry.WATER;
        }
        if (block == Blocks.LAVA || block == Blocks.FLOWING_LAVA) {
            return FluidRegistry.LAVA;
        }
        return FluidRegistry.lookupFluidForBlock(block);
    }

    public static int fluidTickRate(World world, Fluid fluid) {
        return fluid == null || fluid.getBlock() == null ? 5 : Math.max(1, fluid.getBlock().tickRate(world));
    }

    private static boolean supportsUniversalWaterlogging(Block block) {
        if (block instanceof BlockLiquid || block instanceof BlockDoor) {
            return false;
        }
        return block instanceof RetroFluidloggableBlock
                || block instanceof BlockStairs
                || block instanceof BlockSlab && !((BlockSlab) block).isDouble()
                || block instanceof BlockFence || block instanceof BlockFenceGate
                || block instanceof BlockWall || block instanceof BlockPane
                || block instanceof BlockTrapDoor || block instanceof BlockLadder
                || block instanceof BlockSign || block instanceof BlockChest || block instanceof BlockLeaves
                || block instanceof BlockRailBase || block instanceof BlockEnderChest
                || block instanceof BlockBarrier || block instanceof BlockPressurePlate
                || block instanceof BlockButton;
    }

    private static boolean requiresStateCarrier(Block block) {
        List<IBlockState> dry = persistedDryStates(block);
        return freeMetadataValues(block, dry).size() < dry.size();
    }

    private static List<IBlockState> persistedDryStates(Block block) {
        List<IBlockState> result = new ArrayList<>();
        for (int meta = 0; meta < 16; meta++) {
            try {
                IBlockState state = block.getStateFromMeta(meta);
                if (hasUniversalWaterloggedProperty(state)) {
                    state = state.withProperty(UNIVERSAL_WATERLOGGED, false);
                }
                if (!result.contains(state)) {
                    result.add(state);
                }
            } catch (RuntimeException ignored) {
                // Some blocks reject metadata values outside their compact range.
            }
        }
        return result;
    }

    private static List<Integer> freeMetadataValues(Block block, List<IBlockState> dryStates) {
        boolean[] occupied = new boolean[16];
        for (IBlockState state : dryStates) {
            occupied[block.getMetaFromState(state) & 15] = true;
        }
        List<Integer> free = new ArrayList<>();
        for (int meta = 0; meta < occupied.length; meta++) {
            if (!occupied[meta]) {
                free.add(meta);
            }
        }
        return free;
    }

    private static final class UniversalWaterloggedProperty extends PropertyBool {
        private UniversalWaterloggedProperty() {
            super("waterlogged");
        }

        @Override
        public Collection<Boolean> getAllowedValues() {
            return Arrays.asList(Boolean.FALSE, Boolean.TRUE);
        }
    }
}
