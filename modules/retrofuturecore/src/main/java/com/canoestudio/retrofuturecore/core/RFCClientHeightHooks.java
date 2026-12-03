package com.canoestudio.retrofuturecore.core;

import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.Properties;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicBoolean;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.LoadingScreenRenderer;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.RegionRenderCacheBuilder;
import net.minecraft.client.renderer.ViewFrustum;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fml.common.Loader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.canoestudio.retrofuturecore.client.AquaAcrobaticsWaterCompat;
import com.canoestudio.retrofuturecore.client.RFCLoadingScreenRenderer;
import com.canoestudio.retrofuturecore.client.ModernWaterRendering;
import com.canoestudio.retrofuturecore.common.RFCConfig;
import com.canoestudio.retrofuturecore.api.WaterloggedBlockApi;
import com.canoestudio.retrofuturecore.client.model.WaterloggedPlantBakedModel;
import com.canoestudio.retrofuturecore.common.world.WorldTypeExtended;
import com.canoestudio.retrofuturecore.common.world.modern.ModernGenerationSettings;

public final class RFCClientHeightHooks {
    private static final Logger LOGGER = LogManager.getLogger("RFC Height Core");
    private static final Object SHADER_ALIAS_LOCK = new Object();
    private static final AtomicBoolean MODERN_CONNECTION_PREPARED = new AtomicBoolean();
    private static LoadingScreenRenderer previousIntegratedWorldLoadingScreen;
    private static RFCLoadingScreenRenderer integratedWorldLoadingScreen;
    private static float previousTerrainFov = Float.NaN;
    private static volatile Object shaderAliasPack;
    private static volatile boolean shaderAliasesResolved;
    private static volatile int shaderDrySeaPickleAlias = -1;
    private static volatile int shaderWaterloggedSeaPickleAlias = -1;
    private static final Semaphore NOTHIRIUM_BUFFER_PERMITS =
            new Semaphore(defaultNothiriumBufferPermits(), true);

    private RFCClientHeightHooks() {
    }

    public static boolean hideBlockOutlineInMaterial(net.minecraft.entity.Entity entity,
                                                      Material material) {
        return material == Material.WATER
                ? ModernWaterRendering.isCameraInMaterial(entity, material)
                : entity.isInsideOfMaterial(material);
    }

    public static float refreshTerrainFov(float fov, boolean worldProjection) {
        if (worldProjection) {
            Minecraft minecraft = Minecraft.getMinecraft();
            if (Float.compare(previousTerrainFov, fov) != 0 && minecraft.renderGlobal != null) {
                minecraft.renderGlobal.setDisplayListEntitiesDirty();
            }
            previousTerrainFov = fov;
        }
        return fov;
    }

    public static IBlockState shaderWaterloggedState(IBlockState state) {
        if (state != null && MinecraftForgeClient.getRenderLayer() == BlockRenderLayer.TRANSLUCENT
                && WaterloggedBlockApi.isWaterlogged(state)) {
            Fluid fluid = containedFluid(state);
            return WaterloggedBlockApi.sourceState(fluid == null ? FluidRegistry.WATER : fluid);
        }
        return state;
    }

    public static boolean canRenderWaterloggedLayer(boolean original, IBlockState state,
                                                     BlockRenderLayer layer) {
        return original || layer == BlockRenderLayer.TRANSLUCENT
                && (WaterloggedBlockApi.isWaterlogged(state)
                    || com.canoestudio.retrofuturecore.common.fluid.RFCStoredFluidStates.mayContain(state.getBlock()));
    }

    public static boolean canRenderWaterloggedBlockLayer(Block block, IBlockState state,
            BlockRenderLayer layer) {
        return canRenderWaterloggedLayer(block.canRenderInLayer(state, layer), state, layer);
    }

    public static IBlockState extendedWaterloggedRenderState(IBlockState state,
            net.minecraft.world.IBlockAccess world, BlockPos pos) {
        return MinecraftForgeClient.getRenderLayer() == BlockRenderLayer.TRANSLUCENT
                && !(Loader.isModLoaded("fluidlogged_api")
                    && WaterloggedBlockApi.getFluidForBlock(state.getBlock()) != null)
                ? WaterloggedBlockApi.getExtendedState(state, world, pos) : state;
    }

    public static boolean isWaterloggedSpecialRender(IBlockState state,
            net.minecraft.world.IBlockAccess world, BlockPos pos) {
        return MinecraftForgeClient.getRenderLayer() == BlockRenderLayer.TRANSLUCENT
                && WaterloggedBlockApi.getFluidForBlock(state.getBlock()) == null
                && WaterloggedBlockApi.isWaterlogged(world, pos);
    }

    public static boolean renderWaterloggedSpecial(BlockRendererDispatcher renderer,
            IBlockState state, BlockPos pos, net.minecraft.world.IBlockAccess world,
            BufferBuilder buffer) {
        boolean rendered = false;
        if (state.getRenderType() == EnumBlockRenderType.MODEL
                && state.getBlock().getRenderLayer() == BlockRenderLayer.TRANSLUCENT) {
            IBlockState actual = state.getActualState(world, pos);
            net.minecraft.client.renderer.block.model.IBakedModel model = renderer.getModelForState(actual);
            if (model instanceof WaterloggedPlantBakedModel) {
                model = ((WaterloggedPlantBakedModel) model).getPlantModel();
            }
            rendered = renderer.getBlockModelRenderer().renderModel(world, model,
                    actual.getBlock().getExtendedState(actual, world, pos), pos, buffer, true);
        }
        IBlockState fluid = WaterloggedBlockApi.getFluidState(world, pos);
        return renderer.renderBlock(fluid, pos, world, buffer) || rendered;
    }

    public static Material renderedFluidMaterial(IBlockState state) {
        if (!WaterloggedBlockApi.isWaterlogged(state)) {
            return state.getMaterial();
        }
        Fluid fluid = containedFluid(state);
        IBlockState fluidState = WaterloggedBlockApi.sourceState(
                fluid == null ? FluidRegistry.WATER : fluid);
        return fluidState.getMaterial();
    }

    public static IBlockState fluidRenderState(net.minecraft.world.IBlockAccess world,
            BlockPos pos) {
        IBlockState state = world.getBlockState(pos);
        return WaterloggedBlockApi.isWaterlogged(world, pos)
                ? WaterloggedBlockApi.getExtendedState(state, world, pos) : state;
    }

    public static boolean fluidSideVisible(boolean original, IBlockState state,
            net.minecraft.world.IBlockAccess world, BlockPos pos, EnumFacing side) {
        Fluid fluid = FluidRegistry.lookupFluidForBlock(state.getBlock());
        return original && !(fluid != null
                && WaterloggedBlockApi.containsFluid(world, pos.offset(side), fluid));
    }

    public static boolean waterTopFaceVisible(boolean original,
            net.minecraft.world.IBlockAccess world, IBlockState state,
            BlockPos pos, float northWest, float southWest,
            float southEast, float northEast) {
        if (!original || northWest < 1.0F || southWest < 1.0F
                || southEast < 1.0F || northEast < 1.0F
                || state.getMaterial() != Material.WATER) {
            return original;
        }
        BlockPos above = pos.up();
        return !world.getBlockState(above).doesSideBlockRendering(
                world, above, EnumFacing.DOWN);
    }

    private static Fluid containedFluid(IBlockState state) {
        if (state instanceof IExtendedBlockState) {
            String name = ((IExtendedBlockState) state)
                    .getValue(com.canoestudio.retrofuturecore.common.block.WaterloggedPlantFluid
                            .CONTAINED_FLUID);
            if (name != null) {
                return FluidRegistry.getFluid(name);
            }
        }
        return null;
    }

    public static IBlockState waterloggedDestroyParticleState(Block block, int meta, int data) {
        IBlockState decoded = WaterloggedBlockApi.decodeUniversalStateId(null, data);
        if (decoded != null) {
            return decoded;
        }
        if (block == null) {
            return Blocks.AIR.getDefaultState();
        }
        try {
            return block.getStateFromMeta(meta);
        } catch (RuntimeException ignored) {
            return block.getDefaultState();
        }
    }

    public static IBlockState waterloggedDestroyParticleState(IBlockState original, int data) {
        IBlockState decoded = WaterloggedBlockApi.decodeUniversalStateId(null, data);
        return decoded == null ? original : decoded;
    }

    public static boolean hwylaTreatAsLiquid(boolean originalIsLiquid, IBlockState state) {
        boolean waterloggedPlant = state != null
                && state.getBlock() != Blocks.WATER
                && state.getBlock() != Blocks.FLOWING_WATER
                && WaterloggedBlockApi.isWaterlogged(state);
        return originalIsLiquid && !waterloggedPlant;
    }

    public static float fluidBottomColorComponent(float original, int color, int shift,
            IBlockState state) {
        if (!ModernWaterRendering.usesModernWaterTextures() || AquaAcrobaticsWaterCompat.isEnabled()
                || state == null || state.getMaterial() != Material.WATER) {
            return original;
        }
        return original * (color >> shift & 255) / 255.0F;
    }

    public static int shaderBlockAlias(IBlockState state, int mappedId) {
        if (state == null || state.getBlock().getRegistryName() == null
                || !"sea_pickle".equals(state.getBlock().getRegistryName().getPath())) {
            return mappedId;
        }
        boolean waterlogged = false;
        for (net.minecraft.block.properties.IProperty<?> property : state.getPropertyKeys()) {
            if ("waterlogged".equals(property.getName())) {
                waterlogged = Boolean.TRUE.equals(state.getValue(
                        (net.minecraft.block.properties.IProperty<Boolean>) property));
                break;
            }
        }
        int alias = getSeaPickleShaderAlias(waterlogged);
        return alias >= 0 ? alias : mappedId;
    }

    private static int getSeaPickleShaderAlias(boolean waterlogged) {
        Object pack = getActiveShaderPack();
        if (!shaderAliasesResolved || shaderAliasPack != pack) {
            synchronized (SHADER_ALIAS_LOCK) {
                if (!shaderAliasesResolved || shaderAliasPack != pack) {
                    int[] aliases = readSeaPickleShaderAliases(pack);
                    shaderDrySeaPickleAlias = aliases[0];
                    shaderWaterloggedSeaPickleAlias = aliases[1];
                    shaderAliasPack = pack;
                    shaderAliasesResolved = true;
                    if (aliases[0] >= 0 || aliases[1] >= 0) {
                        LOGGER.info("Resolved shader sea-pickle aliases: dry={}, waterlogged={}",
                                aliases[0], aliases[1]);
                    }
                }
            }
        }
        return waterlogged ? shaderWaterloggedSeaPickleAlias : shaderDrySeaPickleAlias;
    }

    private static Object getActiveShaderPack() {
        try {
            Class<?> shaders = Class.forName("net.optifine.shaders.Shaders", false,
                    RFCClientHeightHooks.class.getClassLoader());
            Method getter = shaders.getMethod("getShaderPack");
            return getter.invoke(null);
        } catch (ReflectiveOperationException | LinkageError ignored) {
            return null;
        }
    }

    private static int[] readSeaPickleShaderAliases(Object pack) {
        int[] aliases = {-1, -1};
        if (pack == null) {
            return aliases;
        }
        try {
            Method resourceGetter = pack.getClass().getMethod("getResourceAsStream", String.class);
            try (InputStream input = (InputStream) resourceGetter.invoke(pack,
                    "/shaders/block.properties")) {
                if (input == null) {
                    return aliases;
                }
                Properties properties = new Properties();
                properties.load(input);
                aliases[0] = findSeaPickleShaderAlias(properties, false);
                aliases[1] = findSeaPickleShaderAlias(properties, true);
            }
        } catch (ReflectiveOperationException | LinkageError | java.io.IOException ignored) {
            return new int[] {-1, -1};
        }
        return aliases;
    }

    private static int findSeaPickleShaderAlias(Properties properties, boolean waterlogged) {
        int genericAlias = -1;
        String stateProperty = "waterlogged=" + waterlogged;
        for (String propertyName : properties.stringPropertyNames()) {
            if (!propertyName.startsWith("block.")) {
                continue;
            }
            int alias;
            try {
                alias = Integer.parseInt(propertyName.substring("block.".length()));
            } catch (NumberFormatException ignored) {
                continue;
            }
            String value = properties.getProperty(propertyName, "");
            for (String token : value.toLowerCase(Locale.ROOT).split("\\s+")) {
                if (!(token.equals("sea_pickle") || token.startsWith("sea_pickle:")
                        || token.equals("minecraft:sea_pickle")
                        || token.startsWith("minecraft:sea_pickle:"))) {
                    continue;
                }
                if (token.contains(stateProperty)) {
                    return alias;
                }
                if (!token.contains("waterlogged=")) {
                    genericAlias = alias;
                }
            }
        }
        return genericAlias;
    }

    public static void prepareIntegratedConnection(WorldSettings settings) {
        if (settings == null) return;
        if (settings.getTerrainType() instanceof WorldTypeExtended) {
            String options = settings.getGeneratorOptions();
            if (options == null || options.trim().isEmpty()) {
                settings.setGeneratorOptions("{\"rfcGenerator\":\"" + ModernGenerationSettings.ENGINE + "\"}");
            }
            if (ModernGenerationSettings.read(settings.getGeneratorOptions()) == null) return;
        }
        if (!MODERN_CONNECTION_PREPARED.compareAndSet(false, true)) return;
        Thread preparation = new Thread(() -> {
            try {
                Class.forName("io.netty.channel.DefaultChannelId", true,
                        RFCClientHeightHooks.class.getClassLoader());
            } catch (ClassNotFoundException | LinkageError | RuntimeException failure) {
                LOGGER.debug("Integrated connection preparation deferred to connection setup", failure);
            }
        }, "RFC Connection Preparation");
        preparation.setDaemon(true);
        preparation.start();
    }

    public static void beginIntegratedWorldLoad(Minecraft minecraft, WorldSettings settings) {
        if (!RFCConfig.modernWorldLoadingScreen
                || minecraft.loadingScreen instanceof RFCLoadingScreenRenderer) {
            return;
        }
        previousIntegratedWorldLoadingScreen = minecraft.loadingScreen;
        integratedWorldLoadingScreen =
                new RFCLoadingScreenRenderer(minecraft, settings != null);
        minecraft.loadingScreen = integratedWorldLoadingScreen;
    }

    public static void endIntegratedWorldLoad(Minecraft minecraft) {
        try {
            if (integratedWorldLoadingScreen != null
                    && minecraft.loadingScreen == integratedWorldLoadingScreen) {
                integratedWorldLoadingScreen.finish();
            }
        } finally {
            cancelIntegratedWorldLoad(minecraft);
        }
    }

    public static void cancelIntegratedWorldLoad(Minecraft minecraft) {
        if (integratedWorldLoadingScreen == null) {
            return;
        }
        RFCLoadingScreenRenderer renderer = integratedWorldLoadingScreen;
        if (minecraft.loadingScreen == integratedWorldLoadingScreen) {
            minecraft.loadingScreen = previousIntegratedWorldLoadingScreen == null
                    ? new LoadingScreenRenderer(minecraft) : previousIntegratedWorldLoadingScreen;
        }
        integratedWorldLoadingScreen = null;
        previousIntegratedWorldLoadingScreen = null;
        renderer.close();
    }

    public static long waitIntegratedWorldLoad(long millis) throws InterruptedException {
        if (integratedWorldLoadingScreen == null) {
            return millis;
        }
        integratedWorldLoadingScreen.renderWhileWaiting(millis);
        return 0L;
    }

    public static void resizeIntegratedWorldLoad(Minecraft minecraft) {
        if (integratedWorldLoadingScreen != null
                && minecraft.loadingScreen != null
                && minecraft.loadingScreen.getClass() == LoadingScreenRenderer.class) {
            previousIntegratedWorldLoadingScreen = minecraft.loadingScreen;
            minecraft.loadingScreen = integratedWorldLoadingScreen;
        }
    }

    public static RenderChunk getRenderChunkOffset(World world, ViewFrustum viewFrustum,
            int renderDistanceChunks, BlockPos playerPos, RenderChunk renderChunkBase, EnumFacing facing) {
        BlockPos offset = renderChunkBase.getBlockPosOffset16(facing);
        if (MathHelper.abs(playerPos.getX() - offset.getX()) > renderDistanceChunks * 16
                || RFCHeightHooks.isOutsideBuildHeight(world, offset)
                || MathHelper.abs(playerPos.getZ() - offset.getZ()) > renderDistanceChunks * 16) {
            return null;
        }
        return ((RFCViewFrustumAccess) viewFrustum).rfc$getRenderChunk(offset);
    }

    public static int storageIndexForClientSectionY(int sectionY) {
        World world = Minecraft.getMinecraft().world;
        return world == null ? Math.max(0, sectionY)
                : RFCHeightHooks.storageIndexForSectionY(sectionY, world);
    }

    public static int currentWorldMinY() {
        return RFCHeightHooks.minY(Minecraft.getMinecraft().world);
    }

    public static int currentWorldMaxYInclusive() {
        return RFCHeightHooks.maxYInclusive(Minecraft.getMinecraft().world);
    }

    public static boolean shouldUseVoxelMapWaypointFallback(int waypointY) {
        World world = Minecraft.getMinecraft().world;
        return !RFCHeightHooks.isExtended(world) && waypointY <= 0;
    }

    public static int decodeXaeroMinimapHeight(int encodedHeight, int caveStart,
            int chunkX, int chunkZ, int localX, int localZ) {
        if (caveStart != -1) {
            return RFCHeightHooks.decodeXaeroHeightNearReference(encodedHeight, caveStart);
        }
        return RFCHeightHooks.decodeXaeroSurfaceHeight(encodedHeight,
                Minecraft.getMinecraft().world, chunkX, chunkZ, localX, localZ);
    }

    public static int resolveXaeroFullMapCaveStart(int debouncedCaveStart,
            boolean isMapScreen, int configuredCaveStart, int detectedCaveStart, World world) {
        if (isMapScreen && configuredCaveStart == Integer.MAX_VALUE
                && RFCHeightHooks.isExtended(world)) {
            return detectedCaveStart;
        }
        return debouncedCaveStart;
    }

    public static int prepareXaeroFullMapAutoCaveStart(int candidateCaveStart,
            boolean isMapScreen, int configuredCaveStart, World world) {
        if (isMapScreen && configuredCaveStart == Integer.MAX_VALUE
                && RFCHeightHooks.isExtended(world)) {
            return Integer.MIN_VALUE;
        }
        return candidateCaveStart;
    }

    public static String resolveXaeroCacheFolderName(String originalName, World world) {
        return RFCHeightHooks.isExtended(world)
                ? originalName + "_rfc_ext_height_v2" : originalName;
    }

    public static void markBlockRangeForRenderUpdate(World world, RenderGlobal renderGlobal,
            ViewFrustum viewFrustum,
            int x1, int y1, int z1, int x2, int y2, int z2) {
        if (RFCHeightHooks.isExtended(world) && viewFrustum != null
                && !hasExtendedVerticalSections(viewFrustum)) {
            renderGlobal.loadRenderers();
            return;
        }
        if (RFCHeightHooks.isExtended(world) && y1 == 0 && (y2 == 255 || y2 == 256)) {
            y1 = RFCHeightHooks.minY(world);
            y2 = RFCHeightHooks.maxYInclusive(world);
        }
        if (RFCHeightHooks.isExtended(world)) {
            int minY = RFCHeightHooks.minY(world);
            int maxY = RFCHeightHooks.maxYInclusive(world);
            if (y2 < minY || y1 > maxY) {
                return;
            }
            y1 = Math.max(minY, y1 - 1);
            y2 = Math.min(maxY, y2 + 1);
            ((RFCRenderGlobalAccess) renderGlobal).rfc$markBlocksForUpdate(
                    x1 - 1, y1, z1 - 1,
                    x2 + 1, y2, z2 + 1, false);
            return;
        }
        ((RFCRenderGlobalAccess) renderGlobal).rfc$markBlocksForUpdate(
                x1 - 1, y1 - 1, z1 - 1,
                x2 + 1, y2 + 1, z2 + 1, false);
    }

    public static int renderSectionIndex(int sectionY, int countChunksY, World world) {
        if (countChunksY <= 0) {
            return 0;
        }
        if (RFCHeightHooks.isExtended(world)
                && countChunksY == RFCHeightHooks.EXTENDED_SECTION_COUNT) {
            int index = RFCHeightHooks.storageIndexForSectionY(sectionY, world);
            if (index >= 0 && index < countChunksY) {
                return index;
            }
        }
        return Math.floorMod(sectionY, countChunksY);
    }

    public static int optiFineDefaultMaxChunkY(int original, World world) {
        return RFCHeightHooks.isExtended(world)
                ? RFCHeightHooks.maxYInclusive(world) : original;
    }

    public static int optiFineDynamicMaxChunkY(int original, World world) {
        return RFCHeightHooks.isExtended(world)
                ? RFCHeightHooks.maxYInclusive(world) : original;
    }

    private static boolean hasExtendedVerticalSections(ViewFrustum viewFrustum) {
        RFCViewFrustumAccess access = (RFCViewFrustumAccess) viewFrustum;
        RenderChunk bottom = access.rfc$getRenderChunk(new BlockPos(0, RFCHeightHooks.MIN_Y, 0));
        RenderChunk top = access.rfc$getRenderChunk(
                new BlockPos(0, RFCHeightHooks.MAX_Y_EXCLUSIVE - 16, 0));
        return bottom != null && bottom.getPosition().getY() == RFCHeightHooks.MIN_Y
                && top != null
                && top.getPosition().getY() == RFCHeightHooks.MAX_Y_EXCLUSIVE - 16;
    }

    public static int topRenderSectionCenter(World world) {
        return RFCHeightHooks.maxYExclusive(world) - 8;
    }

    public static int bottomRenderSectionCenter(World world) {
        return RFCHeightHooks.minY(world) + 8;
    }

    public static double worldBorderTop(World world) {
        return RFCHeightHooks.maxYExclusive(world);
    }

    public static double worldBorderBottom(World world) {
        return RFCHeightHooks.minY(world);
    }

    public static float worldBorderTextureSpan(World world) {
        return (RFCHeightHooks.maxYExclusive(world) - RFCHeightHooks.minY(world)) * 0.5F;
    }

    public static int getDirectBiomeSkyColour(World world, BlockPos pos) {
        Biome biome = world.getBiome(pos);
        return biome.getSkyColorByTemp(biome.getTemperature(pos));
    }

    public static ExtendedBlockStorage getNothiriumSection(World world, int sectionX,
            int sectionY, int sectionZ) {
        if (world == null) {
            return null;
        }
        int storageIndex = RFCHeightHooks.storageIndexForSectionY(sectionY, world);
        if (storageIndex < 0) {
            return null;
        }
        Chunk chunk = world.getChunk(sectionX, sectionZ);
        if (chunk == null) {
            return null;
        }
        ExtendedBlockStorage[] storage = chunk.getBlockStorageArray();
        return storageIndex < storage.length ? storage[storageIndex] : null;
    }

    public static boolean isNothiriumSectionInWorld(int sectionY) {
        World world = Minecraft.getMinecraft().world;
        if (world == null) {
            return sectionY >= 0 && sectionY < RFCHeightHooks.LEGACY_SECTION_COUNT;
        }
        return sectionY >= RFCHeightHooks.minSectionY(world)
                && sectionY < RFCHeightHooks.maxSectionYExclusive(world);
    }

    public static int currentWorldMinSectionY() {
        World world = Minecraft.getMinecraft().world;
        return world == null ? 0 : RFCHeightHooks.minSectionY(world);
    }

    public static int currentWorldMaxSectionYExclusive() {
        World world = Minecraft.getMinecraft().world;
        return world == null ? RFCHeightHooks.LEGACY_SECTION_COUNT
                : RFCHeightHooks.maxSectionYExclusive(world);
    }

    public static int nothiriumVerticalRenderDistance(int horizontalRenderDistance) {
        World world = Minecraft.getMinecraft().world;
        if (!isExtendedHeightWorld(world)) {
            return horizontalRenderDistance;
        }
        return Math.min(horizontalRenderDistance, RFCHeightHooks.EXTENDED_SECTION_COUNT / 2);
    }

    public static int nothiriumTotalSections(int horizontalRenderDistance) {
        int horizontalSize = horizontalRenderDistance * 2 + 1;
        World world = Minecraft.getMinecraft().world;
        if (isExtendedHeightWorld(world)) {
            return horizontalSize * horizontalSize * Math.min(horizontalSize,
                    RFCHeightHooks.EXTENDED_SECTION_COUNT);
        }
        return horizontalSize * horizontalSize * Math.min(horizontalSize,
                RFCHeightHooks.LEGACY_SECTION_COUNT);
    }

    public static boolean acquireNothiriumBufferPermit() {
        try {
            NOTHIRIUM_BUFFER_PERMITS.acquire();
            return true;
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            return false;
        }
    }

    public static void releaseNothiriumBuffer(BlockingQueue<RegionRenderCacheBuilder> queue,
            RegionRenderCacheBuilder buffer) {
        try {
            if (queue != null && buffer != null) {
                queue.add(buffer);
            }
        } finally {
            NOTHIRIUM_BUFFER_PERMITS.release();
        }
    }

    public static int nothiriumBufferPermitLimit() {
        return NOTHIRIUM_BUFFER_PERMITS.availablePermits();
    }

    private static boolean isExtendedHeightWorld(World world) {
        return world != null && RFCHeightHooks.sectionCount(world)
                > RFCHeightHooks.LEGACY_SECTION_COUNT;
    }

    private static int defaultNothiriumBufferPermits() {
        int workers = Math.max(Runtime.getRuntime().availableProcessors() - 2, 1);
        return Math.max(2, Math.min(workers, 8));
    }
}
