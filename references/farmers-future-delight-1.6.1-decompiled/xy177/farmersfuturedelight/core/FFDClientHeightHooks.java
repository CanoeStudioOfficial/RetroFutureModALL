/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.client.LoadingScreenRenderer
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.WorldClient
 *  net.minecraft.client.renderer.BlockRendererDispatcher
 *  net.minecraft.client.renderer.BufferBuilder
 *  net.minecraft.client.renderer.RegionRenderCacheBuilder
 *  net.minecraft.client.renderer.RenderGlobal
 *  net.minecraft.client.renderer.ViewFrustum
 *  net.minecraft.client.renderer.block.model.IBakedModel
 *  net.minecraft.client.renderer.chunk.RenderChunk
 *  net.minecraft.entity.Entity
 *  net.minecraft.init.Blocks
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.EnumBlockRenderType
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldSettings
 *  net.minecraft.world.WorldType
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraft.world.chunk.storage.ExtendedBlockStorage
 *  net.minecraftforge.client.MinecraftForgeClient
 *  net.minecraftforge.common.property.IExtendedBlockState
 *  net.minecraftforge.fluids.Fluid
 *  net.minecraftforge.fluids.FluidRegistry
 *  net.minecraftforge.fml.common.Loader
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.core;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.Properties;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.LoadingScreenRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.RegionRenderCacheBuilder;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.ViewFrustum;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.WorldType;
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
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.client.AquaAcrobaticsWaterCompat;
import xy177.farmersfuturedelight.client.FFDLoadingScreenRenderer;
import xy177.farmersfuturedelight.client.ModernWaterRendering;
import xy177.farmersfuturedelight.client.model.WaterloggedPlantBakedModel;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.block.BlockSeaPickle;
import xy177.farmersfuturedelight.common.block.WaterloggedPlantFluid;
import xy177.farmersfuturedelight.common.fluid.FFDStoredFluidStates;
import xy177.farmersfuturedelight.common.world.WorldTypeExtended;
import xy177.farmersfuturedelight.common.world.modern.ModernGenerationSettings;
import xy177.farmersfuturedelight.core.FFDHeightHooks;
import xy177.farmersfuturedelight.core.FFDRenderGlobalAccess;
import xy177.farmersfuturedelight.core.FFDViewFrustumAccess;

public final class FFDClientHeightHooks {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Height Core");
    private static final Object SHADER_ALIAS_LOCK = new Object();
    private static final AtomicBoolean MODERN_CONNECTION_PREPARED = new AtomicBoolean();
    private static LoadingScreenRenderer previousIntegratedWorldLoadingScreen;
    private static FFDLoadingScreenRenderer integratedWorldLoadingScreen;
    private static float previousTerrainFov;
    private static volatile Object shaderAliasPack;
    private static volatile boolean shaderAliasesResolved;
    private static volatile int shaderDrySeaPickleAlias;
    private static volatile int shaderWaterloggedSeaPickleAlias;
    private static final Semaphore NOTHIRIUM_BUFFER_PERMITS;

    private FFDClientHeightHooks() {
    }

    public static boolean hideBlockOutlineInMaterial(Entity entity, Material material) {
        return material == Material.field_151586_h ? ModernWaterRendering.isCameraInMaterial(entity, material) : entity.func_70055_a(material);
    }

    public static float refreshTerrainFov(float fov, boolean worldProjection) {
        if (worldProjection) {
            Minecraft minecraft = Minecraft.func_71410_x();
            if (Float.compare(previousTerrainFov, fov) != 0 && minecraft.field_71438_f != null) {
                minecraft.field_71438_f.func_174979_m();
            }
            previousTerrainFov = fov;
        }
        return fov;
    }

    public static IBlockState shaderWaterloggedState(IBlockState state) {
        if (state != null && MinecraftForgeClient.getRenderLayer() == BlockRenderLayer.TRANSLUCENT && WaterloggedBlockApi.isWaterlogged(state)) {
            Fluid fluid = FFDClientHeightHooks.containedFluid(state);
            return WaterloggedBlockApi.sourceState(fluid == null ? FluidRegistry.WATER : fluid);
        }
        return state;
    }

    public static boolean canRenderWaterloggedLayer(boolean original, IBlockState state, BlockRenderLayer layer) {
        return original || layer == BlockRenderLayer.TRANSLUCENT && (WaterloggedBlockApi.isWaterlogged(state) || FFDStoredFluidStates.mayContain(state.func_177230_c()));
    }

    public static boolean canRenderWaterloggedBlockLayer(Block block, IBlockState state, BlockRenderLayer layer) {
        return FFDClientHeightHooks.canRenderWaterloggedLayer(block.canRenderInLayer(state, layer), state, layer);
    }

    public static IBlockState extendedWaterloggedRenderState(IBlockState state, IBlockAccess world, BlockPos pos) {
        return MinecraftForgeClient.getRenderLayer() == BlockRenderLayer.TRANSLUCENT && (!Loader.isModLoaded((String)"fluidlogged_api") || WaterloggedBlockApi.getFluidForBlock(state.func_177230_c()) == null) ? WaterloggedBlockApi.getExtendedState(state, world, pos) : state;
    }

    public static boolean isWaterloggedSpecialRender(IBlockState state, IBlockAccess world, BlockPos pos) {
        return MinecraftForgeClient.getRenderLayer() == BlockRenderLayer.TRANSLUCENT && WaterloggedBlockApi.getFluidForBlock(state.func_177230_c()) == null && WaterloggedBlockApi.isWaterlogged(world, pos);
    }

    public static boolean renderWaterloggedSpecial(BlockRendererDispatcher renderer, IBlockState state, BlockPos pos, IBlockAccess world, BufferBuilder buffer) {
        IBlockState fluid;
        boolean rendered = false;
        if (state.func_185901_i() == EnumBlockRenderType.MODEL && state.func_177230_c().func_180664_k() == BlockRenderLayer.TRANSLUCENT) {
            IBlockState actual = state.func_185899_b(world, pos);
            IBakedModel model = renderer.func_184389_a(actual);
            if (model instanceof WaterloggedPlantBakedModel) {
                model = ((WaterloggedPlantBakedModel)model).getPlantModel();
            }
            rendered = renderer.func_175019_b().func_178267_a(world, model, actual.func_177230_c().getExtendedState(actual, world, pos), pos, buffer, true);
        }
        return renderer.func_175018_a(fluid = WaterloggedBlockApi.getFluidState(world, pos), pos, world, buffer) || rendered;
    }

    public static Material renderedFluidMaterial(IBlockState state) {
        if (!WaterloggedBlockApi.isWaterlogged(state)) {
            return state.func_185904_a();
        }
        Fluid fluid = FFDClientHeightHooks.containedFluid(state);
        IBlockState fluidState = WaterloggedBlockApi.sourceState(fluid == null ? FluidRegistry.WATER : fluid);
        return fluidState.func_185904_a();
    }

    public static IBlockState fluidRenderState(IBlockAccess world, BlockPos pos) {
        IBlockState state = world.func_180495_p(pos);
        return WaterloggedBlockApi.isWaterlogged(world, pos) ? WaterloggedBlockApi.getExtendedState(state, world, pos) : state;
    }

    public static IBlockAccess modeledLiquidRenderAccess(IBlockAccess world, IBlockState state) {
        return state.func_177230_c() instanceof BlockLiquid && state.func_185901_i() == EnumBlockRenderType.MODEL ? new LiquidRenderAccess(world) : world;
    }

    public static boolean fluidSideVisible(boolean original, IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing side) {
        Fluid fluid = FluidRegistry.lookupFluidForBlock((Block)state.func_177230_c());
        return original && (fluid == null || !WaterloggedBlockApi.containsFluid(world, pos.func_177972_a(side), fluid));
    }

    public static boolean waterTopFaceVisible(boolean original, IBlockAccess world, IBlockState state, BlockPos pos, float northWest, float southWest, float southEast, float northEast) {
        if (!original || northWest < 1.0f || southWest < 1.0f || southEast < 1.0f || northEast < 1.0f || state.func_185904_a() != Material.field_151586_h) {
            return original;
        }
        BlockPos above = pos.func_177984_a();
        return !world.func_180495_p(above).doesSideBlockRendering(world, above, EnumFacing.DOWN);
    }

    private static Fluid containedFluid(IBlockState state) {
        String name;
        if (state instanceof IExtendedBlockState && (name = (String)((IExtendedBlockState)state).getValue(WaterloggedPlantFluid.CONTAINED_FLUID)) != null) {
            return FluidRegistry.getFluid((String)name);
        }
        return null;
    }

    public static IBlockState waterloggedDestroyParticleState(Block block, int meta, int data) {
        IBlockState decoded = WaterloggedBlockApi.decodeUniversalStateId(null, data);
        if (decoded != null) {
            return decoded;
        }
        if (block == null) {
            return Blocks.field_150350_a.func_176223_P();
        }
        try {
            return block.func_176203_a(meta);
        }
        catch (RuntimeException ignored) {
            return block.func_176223_P();
        }
    }

    public static IBlockState waterloggedDestroyParticleState(IBlockState original, int data) {
        IBlockState decoded = WaterloggedBlockApi.decodeUniversalStateId(null, data);
        return decoded == null ? original : decoded;
    }

    public static boolean hwylaTreatAsLiquid(boolean originalIsLiquid, IBlockState state) {
        boolean waterloggedPlant = state != null && state.func_177230_c() != Blocks.field_150355_j && state.func_177230_c() != Blocks.field_150358_i && WaterloggedBlockApi.isWaterlogged(state);
        return originalIsLiquid && !waterloggedPlant;
    }

    public static float fluidBottomColorComponent(float original, int color, int shift, IBlockState state) {
        if (!ModernWaterRendering.usesModernWaterTextures() || AquaAcrobaticsWaterCompat.isEnabled() || state == null || state.func_185904_a() != Material.field_151586_h) {
            return original;
        }
        return original * (float)(color >> shift & 0xFF) / 255.0f;
    }

    public static int shaderBlockAlias(IBlockState state, int mappedId) {
        if (state == null || !(state.func_177230_c() instanceof BlockSeaPickle)) {
            return mappedId;
        }
        boolean waterlogged = (Boolean)state.func_177229_b((IProperty)BlockSeaPickle.WATERLOGGED);
        int alias = FFDClientHeightHooks.getSeaPickleShaderAlias(waterlogged);
        return alias >= 0 ? alias : mappedId;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static int getSeaPickleShaderAlias(boolean waterlogged) {
        Object pack = FFDClientHeightHooks.getActiveShaderPack();
        if (!shaderAliasesResolved || shaderAliasPack != pack) {
            Object object = SHADER_ALIAS_LOCK;
            synchronized (object) {
                if (!shaderAliasesResolved || shaderAliasPack != pack) {
                    int[] aliases = FFDClientHeightHooks.readSeaPickleShaderAliases(pack);
                    shaderDrySeaPickleAlias = aliases[0];
                    shaderWaterloggedSeaPickleAlias = aliases[1];
                    shaderAliasPack = pack;
                    shaderAliasesResolved = true;
                    if (aliases[0] >= 0 || aliases[1] >= 0) {
                        LOGGER.info("Resolved shader sea-pickle aliases: dry={}, waterlogged={}", (Object)aliases[0], (Object)aliases[1]);
                    }
                }
            }
        }
        return waterlogged ? shaderWaterloggedSeaPickleAlias : shaderDrySeaPickleAlias;
    }

    private static Object getActiveShaderPack() {
        try {
            Class<?> shaders = Class.forName("net.optifine.shaders.Shaders", false, FFDClientHeightHooks.class.getClassLoader());
            Method getter = shaders.getMethod("getShaderPack", new Class[0]);
            return getter.invoke(null, new Object[0]);
        }
        catch (LinkageError | ReflectiveOperationException ignored) {
            return null;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static int[] readSeaPickleShaderAliases(Object pack) {
        int[] aliases = new int[]{-1, -1};
        if (pack == null) {
            return aliases;
        }
        try {
            Method resourceGetter = pack.getClass().getMethod("getResourceAsStream", String.class);
            try (InputStream input = (InputStream)resourceGetter.invoke(pack, "/shaders/block.properties");){
                if (input == null) {
                    int[] nArray = aliases;
                    return nArray;
                }
                Properties properties = new Properties();
                properties.load(input);
                aliases[0] = FFDClientHeightHooks.findSeaPickleShaderAlias(properties, false);
                aliases[1] = FFDClientHeightHooks.findSeaPickleShaderAlias(properties, true);
                return aliases;
            }
        }
        catch (IOException | LinkageError | ReflectiveOperationException ignored) {
            return new int[]{-1, -1};
        }
    }

    private static int findSeaPickleShaderAlias(Properties properties, boolean waterlogged) {
        int genericAlias = -1;
        String stateProperty = "waterlogged=" + waterlogged;
        for (String propertyName : properties.stringPropertyNames()) {
            int alias;
            if (!propertyName.startsWith("block.")) continue;
            try {
                alias = Integer.parseInt(propertyName.substring("block.".length()));
            }
            catch (NumberFormatException ignored) {
                continue;
            }
            String value = properties.getProperty(propertyName, "");
            for (String token : value.toLowerCase(Locale.ROOT).split("\\s+")) {
                if (!token.equals("sea_pickle") && !token.startsWith("sea_pickle:") && !token.equals("minecraft:sea_pickle") && !token.startsWith("minecraft:sea_pickle:")) continue;
                if (token.contains(stateProperty)) {
                    return alias;
                }
                if (token.contains("waterlogged=")) continue;
                genericAlias = alias;
            }
        }
        return genericAlias;
    }

    public static void prepareIntegratedConnection(WorldSettings settings) {
        if (settings == null) {
            return;
        }
        if (settings.func_77165_h() instanceof WorldTypeExtended) {
            String options = settings.func_82749_j();
            if (options == null || options.trim().isEmpty()) {
                settings.func_82750_a("{\"ffdGenerator\":\"modern_v1\"}");
            }
            if (ModernGenerationSettings.read(settings.func_82749_j()) == null) {
                return;
            }
        }
        if (!MODERN_CONNECTION_PREPARED.compareAndSet(false, true)) {
            return;
        }
        Thread preparation = new Thread(() -> {
            try {
                Class.forName("io.netty.channel.DefaultChannelId", true, FFDClientHeightHooks.class.getClassLoader());
            }
            catch (ClassNotFoundException | LinkageError | RuntimeException failure) {
                LOGGER.debug("Integrated connection preparation deferred to connection setup", failure);
            }
        }, "FFD Connection Preparation");
        preparation.setDaemon(true);
        preparation.start();
    }

    public static void beginIntegratedWorldLoad(Minecraft minecraft) {
        if (!FFDConfig.modernWorldLoadingScreen || minecraft.field_71461_s instanceof FFDLoadingScreenRenderer) {
            return;
        }
        previousIntegratedWorldLoadingScreen = minecraft.field_71461_s;
        integratedWorldLoadingScreen = new FFDLoadingScreenRenderer(minecraft);
        FFDLoadingScreenRenderer.beginWorldLoad();
        minecraft.field_71461_s = integratedWorldLoadingScreen;
    }

    public static void endIntegratedWorldLoad(Minecraft minecraft) {
        try {
            if (integratedWorldLoadingScreen != null && minecraft.field_71461_s == integratedWorldLoadingScreen) {
                integratedWorldLoadingScreen.finish();
            }
        }
        finally {
            FFDClientHeightHooks.cancelIntegratedWorldLoad(minecraft);
        }
    }

    public static void cancelIntegratedWorldLoad(Minecraft minecraft) {
        if (integratedWorldLoadingScreen == null) {
            return;
        }
        FFDLoadingScreenRenderer renderer = integratedWorldLoadingScreen;
        if (minecraft.field_71461_s == integratedWorldLoadingScreen) {
            minecraft.field_71461_s = previousIntegratedWorldLoadingScreen == null ? new LoadingScreenRenderer(minecraft) : previousIntegratedWorldLoadingScreen;
        }
        integratedWorldLoadingScreen = null;
        previousIntegratedWorldLoadingScreen = null;
        FFDLoadingScreenRenderer.endWorldLoad();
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
        if (integratedWorldLoadingScreen != null && minecraft.field_71461_s != null && minecraft.field_71461_s.getClass() == LoadingScreenRenderer.class) {
            previousIntegratedWorldLoadingScreen = minecraft.field_71461_s;
            minecraft.field_71461_s = integratedWorldLoadingScreen;
        }
    }

    public static RenderChunk getRenderChunkOffset(World world, ViewFrustum viewFrustum, int renderDistanceChunks, BlockPos playerPos, RenderChunk renderChunkBase, EnumFacing facing) {
        BlockPos offset = renderChunkBase.func_181701_a(facing);
        if (MathHelper.func_76130_a((int)(playerPos.func_177958_n() - offset.func_177958_n())) > renderDistanceChunks * 16 || FFDHeightHooks.isOutsideBuildHeight(world, offset) || MathHelper.func_76130_a((int)(playerPos.func_177952_p() - offset.func_177952_p())) > renderDistanceChunks * 16) {
            return null;
        }
        return ((FFDViewFrustumAccess)viewFrustum).ffd$getRenderChunk(offset);
    }

    public static int storageIndexForClientSectionY(int sectionY) {
        WorldClient world = Minecraft.func_71410_x().field_71441_e;
        return world == null ? Math.max(0, sectionY) : FFDHeightHooks.storageIndexForSectionY(sectionY, (World)world);
    }

    public static int currentWorldMinY() {
        return FFDHeightHooks.minY((World)Minecraft.func_71410_x().field_71441_e);
    }

    public static int currentWorldMaxYInclusive() {
        return FFDHeightHooks.maxYInclusive((World)Minecraft.func_71410_x().field_71441_e);
    }

    public static boolean shouldUseVoxelMapWaypointFallback(int waypointY) {
        WorldClient world = Minecraft.func_71410_x().field_71441_e;
        return !FFDHeightHooks.isExtended((World)world) && waypointY <= 0;
    }

    public static int decodeXaeroMinimapHeight(int encodedHeight, int caveStart, int chunkX, int chunkZ, int localX, int localZ) {
        if (caveStart != -1) {
            return FFDHeightHooks.decodeXaeroHeightNearReference(encodedHeight, caveStart);
        }
        return FFDHeightHooks.decodeXaeroSurfaceHeight(encodedHeight, (World)Minecraft.func_71410_x().field_71441_e, chunkX, chunkZ, localX, localZ);
    }

    public static int resolveXaeroFullMapCaveStart(int debouncedCaveStart, boolean isMapScreen, int configuredCaveStart, int detectedCaveStart, World world) {
        if (isMapScreen && configuredCaveStart == Integer.MAX_VALUE && FFDHeightHooks.isExtended(world)) {
            return detectedCaveStart;
        }
        return debouncedCaveStart;
    }

    public static int prepareXaeroFullMapAutoCaveStart(int candidateCaveStart, boolean isMapScreen, int configuredCaveStart, World world) {
        if (isMapScreen && configuredCaveStart == Integer.MAX_VALUE && FFDHeightHooks.isExtended(world)) {
            return Integer.MIN_VALUE;
        }
        return candidateCaveStart;
    }

    public static String resolveXaeroCacheFolderName(String originalName, World world) {
        return FFDHeightHooks.isExtended(world) ? originalName + "_ffd_ext_height_v2" : originalName;
    }

    public static void markBlockRangeForRenderUpdate(World world, RenderGlobal renderGlobal, ViewFrustum viewFrustum, int x1, int y1, int z1, int x2, int y2, int z2) {
        if (FFDHeightHooks.isExtended(world) && viewFrustum != null && !FFDClientHeightHooks.hasExtendedVerticalSections(viewFrustum)) {
            renderGlobal.func_72712_a();
            return;
        }
        if (FFDHeightHooks.isExtended(world) && y1 == 0 && (y2 == 255 || y2 == 256)) {
            y1 = FFDHeightHooks.minY(world);
            y2 = FFDHeightHooks.maxYInclusive(world);
        }
        if (FFDHeightHooks.isExtended(world)) {
            int minY = FFDHeightHooks.minY(world);
            int maxY = FFDHeightHooks.maxYInclusive(world);
            if (y2 < minY || y1 > maxY) {
                return;
            }
            y1 = Math.max(minY, y1 - 1);
            y2 = Math.min(maxY, y2 + 1);
            ((FFDRenderGlobalAccess)renderGlobal).ffd$markBlocksForUpdate(x1 - 1, y1, z1 - 1, x2 + 1, y2, z2 + 1, false);
            return;
        }
        ((FFDRenderGlobalAccess)renderGlobal).ffd$markBlocksForUpdate(x1 - 1, y1 - 1, z1 - 1, x2 + 1, y2 + 1, z2 + 1, false);
    }

    public static int renderSectionIndex(int sectionY, int countChunksY, World world) {
        int index;
        if (countChunksY <= 0) {
            return 0;
        }
        if (FFDHeightHooks.isExtended(world) && countChunksY == 24 && (index = FFDHeightHooks.storageIndexForSectionY(sectionY, world)) >= 0 && index < countChunksY) {
            return index;
        }
        return Math.floorMod(sectionY, countChunksY);
    }

    public static int optiFineDefaultMaxChunkY(int original, World world) {
        return FFDHeightHooks.isExtended(world) ? FFDHeightHooks.maxYInclusive(world) : original;
    }

    public static int optiFineDynamicMaxChunkY(int original, World world) {
        return FFDHeightHooks.isExtended(world) ? FFDHeightHooks.maxYInclusive(world) : original;
    }

    private static boolean hasExtendedVerticalSections(ViewFrustum viewFrustum) {
        FFDViewFrustumAccess access = (FFDViewFrustumAccess)viewFrustum;
        RenderChunk bottom = access.ffd$getRenderChunk(new BlockPos(0, -64, 0));
        RenderChunk top = access.ffd$getRenderChunk(new BlockPos(0, 304, 0));
        return bottom != null && bottom.func_178568_j().func_177956_o() == -64 && top != null && top.func_178568_j().func_177956_o() == 304;
    }

    public static int topRenderSectionCenter(World world) {
        return FFDHeightHooks.maxYExclusive(world) - 8;
    }

    public static int bottomRenderSectionCenter(World world) {
        return FFDHeightHooks.minY(world) + 8;
    }

    public static double worldBorderTop(World world) {
        return FFDHeightHooks.maxYExclusive(world);
    }

    public static double worldBorderBottom(World world) {
        return FFDHeightHooks.minY(world);
    }

    public static float worldBorderTextureSpan(World world) {
        return (float)(FFDHeightHooks.maxYExclusive(world) - FFDHeightHooks.minY(world)) * 0.5f;
    }

    public static int getDirectBiomeSkyColour(World world, BlockPos pos) {
        Biome biome = world.func_180494_b(pos);
        return biome.func_76731_a(biome.func_180626_a(pos));
    }

    public static ExtendedBlockStorage getNothiriumSection(World world, int sectionX, int sectionY, int sectionZ) {
        if (world == null) {
            return null;
        }
        int storageIndex = FFDHeightHooks.storageIndexForSectionY(sectionY, world);
        if (storageIndex < 0) {
            return null;
        }
        Chunk chunk = world.func_72964_e(sectionX, sectionZ);
        if (chunk == null) {
            return null;
        }
        ExtendedBlockStorage[] storage = chunk.func_76587_i();
        return storageIndex < storage.length ? storage[storageIndex] : null;
    }

    public static boolean isNothiriumSectionInWorld(int sectionY) {
        WorldClient world = Minecraft.func_71410_x().field_71441_e;
        if (world == null) {
            return sectionY >= 0 && sectionY < 16;
        }
        return sectionY >= FFDHeightHooks.minSectionY((World)world) && sectionY < FFDHeightHooks.maxSectionYExclusive((World)world);
    }

    public static int currentWorldMinSectionY() {
        WorldClient world = Minecraft.func_71410_x().field_71441_e;
        return world == null ? 0 : FFDHeightHooks.minSectionY((World)world);
    }

    public static int currentWorldMaxSectionYExclusive() {
        WorldClient world = Minecraft.func_71410_x().field_71441_e;
        return world == null ? 16 : FFDHeightHooks.maxSectionYExclusive((World)world);
    }

    public static int nothiriumVerticalRenderDistance(int horizontalRenderDistance) {
        WorldClient world = Minecraft.func_71410_x().field_71441_e;
        if (!FFDClientHeightHooks.isExtendedHeightWorld((World)world)) {
            return horizontalRenderDistance;
        }
        return Math.min(horizontalRenderDistance, 12);
    }

    public static int nothiriumTotalSections(int horizontalRenderDistance) {
        int horizontalSize = horizontalRenderDistance * 2 + 1;
        WorldClient world = Minecraft.func_71410_x().field_71441_e;
        if (FFDClientHeightHooks.isExtendedHeightWorld((World)world)) {
            return horizontalSize * horizontalSize * Math.min(horizontalSize, 24);
        }
        return horizontalSize * horizontalSize * Math.min(horizontalSize, 16);
    }

    public static boolean acquireNothiriumBufferPermit() {
        try {
            NOTHIRIUM_BUFFER_PERMITS.acquire();
            return true;
        }
        catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            return false;
        }
    }

    public static void releaseNothiriumBuffer(BlockingQueue<RegionRenderCacheBuilder> queue, RegionRenderCacheBuilder buffer) {
        try {
            if (queue != null && buffer != null) {
                queue.add(buffer);
            }
        }
        finally {
            NOTHIRIUM_BUFFER_PERMITS.release();
        }
    }

    public static int nothiriumBufferPermitLimit() {
        return NOTHIRIUM_BUFFER_PERMITS.availablePermits();
    }

    private static boolean isExtendedHeightWorld(World world) {
        return world != null && FFDHeightHooks.sectionCount(world) > 16;
    }

    private static int defaultNothiriumBufferPermits() {
        int workers = Math.max(Runtime.getRuntime().availableProcessors() - 2, 1);
        return Math.max(2, Math.min(workers, 8));
    }

    static {
        previousTerrainFov = Float.NaN;
        shaderDrySeaPickleAlias = -1;
        shaderWaterloggedSeaPickleAlias = -1;
        NOTHIRIUM_BUFFER_PERMITS = new Semaphore(FFDClientHeightHooks.defaultNothiriumBufferPermits(), true);
    }

    private static final class LiquidRenderAccess
    implements IBlockAccess {
        private final IBlockAccess world;

        private LiquidRenderAccess(IBlockAccess world) {
            this.world = world;
        }

        public IBlockState func_180495_p(BlockPos pos) {
            IBlockState fluid;
            IBlockState state = this.world.func_180495_p(pos);
            if ((WaterloggedBlockApi.isWaterlogged(state) || FFDStoredFluidStates.mayContain(state.func_177230_c())) && (fluid = WaterloggedBlockApi.getFluidState(this.world, pos)).func_177230_c() instanceof BlockLiquid) {
                return fluid;
            }
            return state;
        }

        public TileEntity func_175625_s(BlockPos pos) {
            return this.world.func_175625_s(pos);
        }

        public int func_175626_b(BlockPos pos, int lightValue) {
            return this.world.func_175626_b(pos, lightValue);
        }

        public boolean func_175623_d(BlockPos pos) {
            return this.world.func_175623_d(pos);
        }

        public Biome func_180494_b(BlockPos pos) {
            return this.world.func_180494_b(pos);
        }

        public int func_175627_a(BlockPos pos, EnumFacing direction) {
            return this.world.func_175627_a(pos, direction);
        }

        public WorldType func_175624_G() {
            return this.world.func_175624_G();
        }

        public boolean isSideSolid(BlockPos pos, EnumFacing side, boolean defaultValue) {
            return this.world.isSideSolid(pos, side, defaultValue);
        }
    }
}

