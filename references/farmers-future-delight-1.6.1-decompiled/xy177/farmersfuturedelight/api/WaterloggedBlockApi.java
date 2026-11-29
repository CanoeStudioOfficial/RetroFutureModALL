/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockBarrier
 *  net.minecraft.block.BlockChest
 *  net.minecraft.block.BlockEnderChest
 *  net.minecraft.block.BlockFence
 *  net.minecraft.block.BlockLadder
 *  net.minecraft.block.BlockLeaves
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.block.BlockPane
 *  net.minecraft.block.BlockRailBase
 *  net.minecraft.block.BlockSign
 *  net.minecraft.block.BlockSlab
 *  net.minecraft.block.BlockStairs
 *  net.minecraft.block.BlockTrapDoor
 *  net.minecraft.block.BlockWall
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyBool
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Plane
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.property.IUnlistedProperty
 *  net.minecraftforge.fluids.Fluid
 *  net.minecraftforge.fluids.FluidRegistry
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 *  net.minecraftforge.registries.IForgeRegistry
 *  net.minecraftforge.registries.IForgeRegistryEntry
 */
package xy177.farmersfuturedelight.api;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBarrier;
import net.minecraft.block.BlockChest;
import net.minecraft.block.BlockEnderChest;
import net.minecraft.block.BlockFence;
import net.minecraft.block.BlockLadder;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockPane;
import net.minecraft.block.BlockRailBase;
import net.minecraft.block.BlockSign;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.BlockTrapDoor;
import net.minecraft.block.BlockWall;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.IBlockState;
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
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.IForgeRegistryEntry;
import xy177.farmersfuturedelight.api.IWaterloggableBlock;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.block.BlockLight;
import xy177.farmersfuturedelight.common.block.BlockPointedDripstone;
import xy177.farmersfuturedelight.common.block.BlockWaterloggedStateCarrier;
import xy177.farmersfuturedelight.common.block.WaterloggedPlantFluid;
import xy177.farmersfuturedelight.common.fluid.FFDFluidloggedData;
import xy177.farmersfuturedelight.common.fluid.FFDStoredFluidStates;

public final class WaterloggedBlockApi {
    public static final PropertyBool UNIVERSAL_WATERLOGGED = new UniversalWaterloggedProperty();
    private static final Set<Block> RENDERED_BLOCKS = Collections.newSetFromMap(new IdentityHashMap());
    private static final Set<Block> WATER_COLOR_BLOCKS = Collections.newSetFromMap(new IdentityHashMap());
    private static final Set<ResourceLocation> RENDERED_MODELS = new LinkedHashSet<ResourceLocation>();
    private static final Map<Block, Block> STATE_CARRIERS = new IdentityHashMap<Block, Block>();
    private static final Map<IBlockState, Integer> WET_LEGACY_IDS = new IdentityHashMap<IBlockState, Integer>();
    private static final Map<Integer, IBlockState> WET_STATES_BY_LEGACY_ID = new LinkedHashMap<Integer, IBlockState>();

    private WaterloggedBlockApi() {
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
        if (block != null && (block instanceof IWaterloggableBlock || FFDConfig.isWaterloggingEnabled())) {
            RENDERED_BLOCKS.add(block);
        }
    }

    public static synchronized void unregisterRenderedBlock(Block block) {
        RENDERED_BLOCKS.remove(block);
    }

    public static synchronized void registerWaterColorBlock(Block block) {
        if (block != null && (block instanceof IWaterloggableBlock || FFDConfig.isWaterloggingEnabled())) {
            WATER_COLOR_BLOCKS.add(block);
        }
    }

    public static synchronized void unregisterWaterColorBlock(Block block) {
        WATER_COLOR_BLOCKS.remove(block);
    }

    public static synchronized void registerRenderedModel(ResourceLocation model) {
        if (model != null) {
            RENDERED_MODELS.add(model);
        }
    }

    public static synchronized void unregisterRenderedModel(ResourceLocation model) {
        RENDERED_MODELS.remove(model);
    }

    public static synchronized List<Block> renderedBlocks() {
        return new ArrayList<Block>(RENDERED_BLOCKS);
    }

    public static synchronized List<Block> waterColorBlocks() {
        return new ArrayList<Block>(WATER_COLOR_BLOCKS);
    }

    public static synchronized boolean isRenderedModel(ResourceLocation model) {
        if (model == null) {
            return false;
        }
        if (RENDERED_MODELS.contains(new ResourceLocation(model.func_110624_b(), model.func_110623_a()))) {
            return true;
        }
        for (Block block : RENDERED_BLOCKS) {
            ResourceLocation registryName = block.getRegistryName();
            if (registryName == null || !registryName.func_110624_b().equals(model.func_110624_b()) || !registryName.func_110623_a().equals(model.func_110623_a())) continue;
            return true;
        }
        return false;
    }

    public static boolean isWaterlogged(IBlockState state) {
        return WaterloggedPlantFluid.isWaterloggedBlock(state);
    }

    public static boolean hasUniversalWaterloggedProperty(IBlockState state) {
        if (state == null) {
            return false;
        }
        if (!state.func_177228_b().containsKey((Object)UNIVERSAL_WATERLOGGED)) {
            return false;
        }
        for (IProperty property : state.func_177227_a()) {
            if (property != UNIVERSAL_WATERLOGGED) continue;
            return true;
        }
        return false;
    }

    public static IProperty<?>[] appendUniversalWaterloggedProperty(Block block, IProperty<?>[] properties) {
        if (!FFDConfig.isWaterloggingEnabled() || !WaterloggedBlockApi.supportsUniversalWaterlogging(block) || properties == null) {
            return properties;
        }
        for (IProperty<?> property : properties) {
            if (!"waterlogged".equals(property.func_177701_a())) continue;
            return properties;
        }
        IProperty<?>[] expanded = Arrays.copyOf(properties, properties.length + 1);
        expanded[properties.length] = UNIVERSAL_WATERLOGGED;
        return expanded;
    }

    public static synchronized void prepareUniversalStateCarriers(IForgeRegistry<Block> registry) {
        if (!FFDConfig.isWaterloggingEnabled()) {
            return;
        }
        ArrayList<Block> sources = new ArrayList<Block>();
        for (Block block : registry.getValuesCollection()) {
            if (!WaterloggedBlockApi.hasUniversalWaterloggedProperty(block.func_176223_P()) || !WaterloggedBlockApi.requiresStateCarrier(block)) continue;
            sources.add(block);
        }
        for (Block source : sources) {
            if (STATE_CARRIERS.containsKey(source) || source.getRegistryName() == null) continue;
            ResourceLocation sourceName = source.getRegistryName();
            BlockWaterloggedStateCarrier carrier = new BlockWaterloggedStateCarrier();
            carrier.setRegistryName("farmers_future_delight", "waterlogged_state/" + sourceName.func_110624_b() + "/" + sourceName.func_110623_a());
            registry.register((IForgeRegistryEntry)carrier);
            STATE_CARRIERS.put(source, carrier);
        }
    }

    public static synchronized void initializeUniversalStateMappings() {
        WET_LEGACY_IDS.clear();
        WET_STATES_BY_LEGACY_ID.clear();
        if (!FFDConfig.isWaterloggingEnabled()) {
            return;
        }
        for (Block source : ForgeRegistries.BLOCKS) {
            Block aliasBlock;
            if (!WaterloggedBlockApi.hasUniversalWaterloggedProperty(source.func_176223_P())) continue;
            List<IBlockState> dryStates = WaterloggedBlockApi.persistedDryStates(source);
            List<Integer> freeMetas = WaterloggedBlockApi.freeMetadataValues(source, dryStates);
            Block block = aliasBlock = freeMetas.size() >= dryStates.size() ? source : STATE_CARRIERS.get(source);
            if (aliasBlock == null) continue;
            int aliasBlockId = Block.func_149682_b((Block)aliasBlock);
            for (int index = 0; index < dryStates.size(); ++index) {
                IBlockState wetState = dryStates.get(index).func_177226_a((IProperty)UNIVERSAL_WATERLOGGED, (Comparable)Boolean.valueOf(true));
                int aliasMeta = aliasBlock == source ? freeMetas.get(index) : index;
                int paletteId = aliasBlockId << 4 | aliasMeta;
                int legacyId = aliasBlockId | aliasMeta << 12;
                int sourceMeta = source.func_176201_c(dryStates.get(index)) & 0xF;
                for (IBlockState variant : source.func_176194_O().func_177619_a()) {
                    if (!((Boolean)variant.func_177229_b((IProperty)UNIVERSAL_WATERLOGGED)).booleanValue() || (source.func_176201_c(variant) & 0xF) != sourceMeta) continue;
                    Block.field_176229_d.func_148746_a((Object)variant, paletteId);
                    WET_LEGACY_IDS.put(variant, legacyId);
                }
                Block.field_176229_d.func_148746_a((Object)wetState, paletteId);
                WET_LEGACY_IDS.put(wetState, legacyId);
                WET_STATES_BY_LEGACY_ID.put(legacyId, wetState);
            }
        }
    }

    public static synchronized int encodeUniversalStateId(int stateId, IBlockState state) {
        if (!FFDConfig.isWaterloggingEnabled()) {
            return stateId;
        }
        Integer encoded = WET_LEGACY_IDS.get(state);
        return encoded == null ? stateId : encoded;
    }

    public static synchronized IBlockState decodeUniversalStateId(IBlockState state, int stateId) {
        if (!FFDConfig.isWaterloggingEnabled()) {
            return state;
        }
        IBlockState decoded = WET_STATES_BY_LEGACY_ID.get(stateId);
        return decoded == null ? state : decoded;
    }

    public static Map<IProperty<?>, Comparable<?>> withoutUniversalWaterloggedProperty(Map<IProperty<?>, Comparable<?>> properties) {
        if (properties == null) {
            return properties;
        }
        boolean found = false;
        for (IProperty<?> property : properties.keySet()) {
            if (property != UNIVERSAL_WATERLOGGED) continue;
            found = true;
            break;
        }
        if (!found) {
            return properties;
        }
        LinkedHashMap filtered = new LinkedHashMap();
        for (Map.Entry<IProperty<?>, Comparable<?>> entry : properties.entrySet()) {
            if (entry.getKey() == UNIVERSAL_WATERLOGGED) continue;
            filtered.put(entry.getKey(), entry.getValue());
        }
        return filtered;
    }

    private static boolean supportsUniversalWaterlogging(Block block) {
        if (block instanceof BlockStairs || block instanceof BlockFence || block instanceof BlockWall || block instanceof BlockPane || block instanceof BlockTrapDoor || block instanceof BlockLadder || block instanceof BlockSign || block instanceof BlockChest || block instanceof BlockLeaves || block instanceof BlockRailBase || block instanceof BlockEnderChest || block instanceof BlockBarrier || block instanceof BlockLight || block instanceof BlockPointedDripstone) {
            return true;
        }
        return block instanceof BlockSlab && !((BlockSlab)block).func_176552_j();
    }

    private static boolean requiresStateCarrier(Block block) {
        List<IBlockState> dryStates = WaterloggedBlockApi.persistedDryStates(block);
        return WaterloggedBlockApi.freeMetadataValues(block, dryStates).size() < dryStates.size();
    }

    private static List<IBlockState> persistedDryStates(Block block) {
        ArrayList<IBlockState> states = new ArrayList<IBlockState>();
        for (int meta = 0; meta < 16; ++meta) {
            IBlockState state;
            try {
                state = block.func_176203_a(meta);
            }
            catch (RuntimeException ignored) {
                continue;
            }
            if (WaterloggedBlockApi.hasUniversalWaterloggedProperty(state)) {
                state = state.func_177226_a((IProperty)UNIVERSAL_WATERLOGGED, (Comparable)Boolean.valueOf(false));
            }
            if (states.contains(state)) continue;
            states.add(state);
        }
        return states;
    }

    private static List<Integer> freeMetadataValues(Block block, List<IBlockState> dryStates) {
        boolean[] occupied = new boolean[16];
        for (IBlockState state : dryStates) {
            occupied[block.func_176201_c((IBlockState)state) & 0xF] = true;
        }
        ArrayList<Integer> values = new ArrayList<Integer>();
        for (int meta = 0; meta < occupied.length; ++meta) {
            if (occupied[meta]) continue;
            values.add(meta);
        }
        return values;
    }

    public static boolean canBeWaterlogged(IBlockState state) {
        return WaterloggedPlantFluid.withWaterlogged(state, true) != null;
    }

    public static boolean isWaterlogged(IBlockAccess world, BlockPos pos) {
        return WaterloggedBlockApi.isWaterlogged(world.func_180495_p(pos)) || FFDStoredFluidStates.has(world, pos);
    }

    public static boolean containsWater(IBlockState state) {
        return WaterloggedPlantFluid.containsWater(state);
    }

    public static boolean containsWater(IBlockAccess world, BlockPos pos) {
        return WaterloggedBlockApi.getContainedFluid(world, pos) == FluidRegistry.WATER;
    }

    public static boolean isWaterSource(IBlockState state) {
        return WaterloggedPlantFluid.isSourceWater(state);
    }

    public static boolean isWaterSource(IBlockAccess world, BlockPos pos) {
        return WaterloggedBlockApi.getSourceFluid(world, pos) == FluidRegistry.WATER;
    }

    public static IBlockState withWaterlogged(IBlockState state, boolean waterlogged) {
        return WaterloggedPlantFluid.withWaterlogged(state, waterlogged);
    }

    public static boolean setContainedFluid(World world, BlockPos pos, IBlockState state, Fluid fluid, int flags) {
        if (!FFDConfig.isFluidAllowed((IBlockAccess)world, fluid) || WaterloggedBlockApi.isWaterlogged((IBlockAccess)world, pos)) {
            return false;
        }
        IBlockState wetState = WaterloggedBlockApi.withWaterlogged(state, true);
        if (wetState == null && FFDConfig.isAdditionalWaterloggingBlock((IBlockAccess)world, state.func_177230_c())) {
            FFDStoredFluidStates.set(world, pos, WaterloggedBlockApi.sourceState(fluid));
            world.func_175685_c(pos, state.func_177230_c(), false);
            world.func_175684_a(pos, state.func_177230_c(), WaterloggedBlockApi.fluidTickRate(world, fluid));
            return true;
        }
        if (wetState == null) {
            return false;
        }
        if (!world.func_180501_a(pos, wetState, flags)) {
            return false;
        }
        WaterloggedBlockApi.recordContainedFluid(world, pos, fluid);
        world.func_175684_a(pos, wetState.func_177230_c(), WaterloggedBlockApi.fluidTickRate(world, fluid));
        return true;
    }

    public static void recordContainedFluid(World world, BlockPos pos, Fluid fluid) {
        FFDStoredFluidStates.remove(world, pos);
        FFDFluidloggedData.set(world, pos, fluid);
    }

    public static Fluid getContainedFluid(IBlockAccess world, BlockPos pos) {
        IBlockState storedState = FFDStoredFluidStates.get(world, pos);
        if (storedState != null) {
            return WaterloggedBlockApi.getFluidForBlock(storedState.func_177230_c());
        }
        IBlockState state = world.func_180495_p(pos);
        if (WaterloggedBlockApi.isWaterlogged(state)) {
            Fluid stored = FFDFluidloggedData.get(world, pos);
            return stored == null ? FluidRegistry.WATER : stored;
        }
        return WaterloggedBlockApi.getFluidForBlock(state.func_177230_c());
    }

    public static boolean containsFluid(IBlockAccess world, BlockPos pos, Fluid fluid) {
        return fluid != null && WaterloggedBlockApi.getContainedFluid(world, pos) == fluid;
    }

    public static boolean isFluidSource(IBlockAccess world, BlockPos pos) {
        return WaterloggedBlockApi.getSourceFluid(world, pos) != null;
    }

    public static Fluid getSourceFluid(IBlockAccess world, BlockPos pos) {
        IBlockState stored = FFDStoredFluidStates.get(world, pos);
        if (stored != null) {
            return WaterloggedPlantFluid.isSourceFluid(stored) ? WaterloggedBlockApi.getFluidForBlock(stored.func_177230_c()) : null;
        }
        IBlockState state = world.func_180495_p(pos);
        if (WaterloggedBlockApi.isWaterlogged(state)) {
            return WaterloggedBlockApi.getContainedFluid(world, pos);
        }
        Fluid fluid = WaterloggedBlockApi.getFluidForBlock(state.func_177230_c());
        return fluid != null && WaterloggedPlantFluid.isSourceFluid(state) ? fluid : null;
    }

    public static IBlockState getFluidState(IBlockState state) {
        return WaterloggedPlantFluid.getFluidState(state);
    }

    public static IBlockState getFluidState(IBlockAccess world, BlockPos pos) {
        IBlockState stored = FFDStoredFluidStates.get(world, pos);
        if (stored != null) {
            return stored;
        }
        IBlockState state = world.func_180495_p(pos);
        if (WaterloggedBlockApi.isWaterlogged(state)) {
            return WaterloggedBlockApi.sourceState(WaterloggedBlockApi.getContainedFluid(world, pos));
        }
        if (WaterloggedBlockApi.getFluidForBlock(state.func_177230_c()) != null) {
            return state;
        }
        return WaterloggedBlockApi.getFluidState(state);
    }

    public static IBlockState getReplacementState(IBlockState state) {
        return WaterloggedBlockApi.isWaterlogged(state) ? Blocks.field_150355_j.func_176223_P() : Blocks.field_150350_a.func_176223_P();
    }

    public static IBlockState getReplacementState(IBlockAccess world, BlockPos pos, IBlockState state) {
        return WaterloggedBlockApi.isWaterlogged(world, pos) ? WaterloggedBlockApi.getFluidState(world, pos) : Blocks.field_150350_a.func_176223_P();
    }

    public static boolean restoreFluid(World world, BlockPos pos, IBlockState state, int flags) {
        boolean changed;
        IBlockState replacement = WaterloggedBlockApi.getReplacementState((IBlockAccess)world, pos, state);
        Block block = replacement.func_177230_c();
        if (block == Blocks.field_150355_j || block == Blocks.field_150353_l) {
            replacement = BlockLiquid.func_176361_a((Material)replacement.func_185904_a()).func_176223_P().func_177226_a((IProperty)BlockLiquid.field_176367_b, replacement.func_177229_b((IProperty)BlockLiquid.field_176367_b));
        }
        if (changed = world.func_180501_a(pos, replacement, flags)) {
            FFDFluidloggedData.set(world, pos, null);
        }
        return changed;
    }

    public static Vec3d modifyAcceleration(World world, BlockPos pos, Entity entity, Vec3d motion) {
        IBlockState state = world.func_180495_p(pos);
        if (!WaterloggedBlockApi.isWaterlogged((IBlockAccess)world, pos)) {
            return WaterloggedBlockApi.containsWater(state) ? Blocks.field_150355_j.func_176197_a(world, pos, entity, motion) : motion;
        }
        int currentDepth = WaterloggedBlockApi.getRenderedWaterDepth(WaterloggedBlockApi.getFluidState((IBlockAccess)world, pos));
        Vec3d flow = Vec3d.field_186680_a;
        for (EnumFacing direction : EnumFacing.Plane.HORIZONTAL) {
            int lowerDepth;
            BlockPos target = pos.func_177972_a(direction);
            IBlockState targetState = world.func_180495_p(target);
            int targetDepth = WaterloggedBlockApi.getRenderedWaterDepth(WaterloggedBlockApi.getFluidState((IBlockAccess)world, target));
            if (targetDepth >= 0) {
                flow = WaterloggedBlockApi.addFlow(flow, direction, targetDepth - currentDepth);
                continue;
            }
            if (targetState.func_185904_a().func_76230_c() || (lowerDepth = WaterloggedBlockApi.getRenderedWaterDepth(WaterloggedBlockApi.getFluidState((IBlockAccess)world, target.func_177977_b()))) < 0) continue;
            flow = WaterloggedBlockApi.addFlow(flow, direction, lowerDepth - (currentDepth - 8));
        }
        return motion.func_178787_e(flow.func_72432_b());
    }

    private static int getRenderedWaterDepth(IBlockState state) {
        if (WaterloggedBlockApi.isWaterlogged(state)) {
            return 0;
        }
        if (state == null || state.func_185904_a() != Material.field_151586_h || !state.func_177227_a().contains(BlockLiquid.field_176367_b)) {
            return -1;
        }
        int depth = (Integer)state.func_177229_b((IProperty)BlockLiquid.field_176367_b);
        return depth >= 8 ? 0 : depth;
    }

    private static Vec3d addFlow(Vec3d flow, EnumFacing direction, int depthDifference) {
        return flow.func_72441_c((double)(direction.func_82601_c() * depthDifference), (double)(direction.func_96559_d() * depthDifference), (double)(direction.func_82599_e() * depthDifference));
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
            return Blocks.field_150350_a.func_176223_P();
        }
        try {
            return fluid.getBlock().func_176203_a(0);
        }
        catch (RuntimeException ignored) {
            return fluid.getBlock().func_176223_P();
        }
    }

    public static Fluid getFluidForBlock(Block block) {
        if (block == Blocks.field_150355_j || block == Blocks.field_150358_i) {
            return FluidRegistry.WATER;
        }
        if (block == Blocks.field_150353_l || block == Blocks.field_150356_k) {
            return FluidRegistry.LAVA;
        }
        return FluidRegistry.lookupFluidForBlock((Block)block);
    }

    public static int fluidTickRate(World world, Fluid fluid) {
        if (fluid == null || fluid.getBlock() == null) {
            return 5;
        }
        return Math.max(1, fluid.getBlock().func_149738_a(world));
    }

    private static final class UniversalWaterloggedProperty
    extends PropertyBool {
        private UniversalWaterloggedProperty() {
            super("waterlogged");
        }

        public Collection<Boolean> func_177700_c() {
            return Arrays.asList(Boolean.FALSE, Boolean.TRUE);
        }
    }

    public static interface FluidMixRule {
        public boolean matches(Fluid var1, Fluid var2);

        public IBlockState getResult(World var1, BlockPos var2, BlockPos var3, EnumFacing var4, IBlockState var5, IBlockState var6);
    }

    public static interface Adapter {
        public boolean matches(IBlockState var1);

        public boolean isWaterlogged(IBlockState var1);

        public IBlockState withWaterlogged(IBlockState var1, boolean var2);
    }
}

