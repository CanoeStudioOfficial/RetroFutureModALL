/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.block.model.BakedQuad
 *  net.minecraft.client.renderer.block.model.IBakedModel
 *  net.minecraft.client.renderer.block.model.ItemCameraTransforms
 *  net.minecraft.client.renderer.block.model.ItemOverrideList
 *  net.minecraft.client.renderer.texture.TextureAtlasSprite
 *  net.minecraft.client.renderer.vertex.DefaultVertexFormats
 *  net.minecraft.client.renderer.vertex.VertexFormat
 *  net.minecraft.client.renderer.vertex.VertexFormatElement
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.client.MinecraftForgeClient
 *  net.minecraftforge.client.model.pipeline.UnpackedBakedQuad$Builder
 *  net.minecraftforge.common.property.IExtendedBlockState
 *  net.minecraftforge.common.property.IUnlistedProperty
 *  net.minecraftforge.fluids.Fluid
 *  net.minecraftforge.fluids.FluidRegistry
 *  net.minecraftforge.fluids.FluidStack
 */
package xy177.farmersfuturedelight.client.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraftforge.client.model.pipeline.UnpackedBakedQuad;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.client.AquaAcrobaticsWaterCompat;
import xy177.farmersfuturedelight.common.block.WaterloggedPlantFluid;

public final class WaterloggedPlantBakedModel
implements IBakedModel {
    public static final int FLUID_TINT_INDEX = 0x464644;
    private static final float SOURCE_WATER_SURFACE = 14.206223f;
    private static final float FULL_WATER_SURFACE = 16.0f;
    private static final float SIDE_INSET = 0.001f;
    private final IBakedModel plantModel;
    private volatile WaterQuadCache waterQuadCache;

    public WaterloggedPlantBakedModel(IBakedModel plantModel) {
        this.plantModel = plantModel;
    }

    public IBakedModel getPlantModel() {
        return this.plantModel;
    }

    public List<BakedQuad> func_188616_a(@Nullable IBlockState state, @Nullable EnumFacing side, long rand) {
        BlockRenderLayer layer = MinecraftForgeClient.getRenderLayer();
        if (layer == BlockRenderLayer.TRANSLUCENT) {
            if (state == null || !this.containsWater(state)) {
                return this.plantModel.func_188616_a(state, side, rand);
            }
            if (side != null) {
                return Collections.emptyList();
            }
            ArrayList<BakedQuad> quads = new ArrayList<BakedQuad>();
            for (List<BakedQuad> face : this.getWaterQuads(state).values()) {
                quads.addAll(face);
            }
            if (state.func_177230_c().func_180664_k() == BlockRenderLayer.TRANSLUCENT) {
                quads.addAll(this.plantModel.func_188616_a(state, null, rand));
                for (EnumFacing face : EnumFacing.values()) {
                    quads.addAll(this.plantModel.func_188616_a(state, face, rand));
                }
            }
            return quads;
        }
        return this.plantModel.func_188616_a(state, side, rand);
    }

    public boolean func_177555_b() {
        return MinecraftForgeClient.getRenderLayer() != BlockRenderLayer.TRANSLUCENT && this.plantModel.func_177555_b();
    }

    public boolean isAmbientOcclusion(IBlockState state) {
        return (MinecraftForgeClient.getRenderLayer() != BlockRenderLayer.TRANSLUCENT || state == null || !this.containsWater(state)) && this.plantModel.isAmbientOcclusion(state);
    }

    public boolean func_177556_c() {
        return this.plantModel.func_177556_c();
    }

    public boolean func_188618_c() {
        return this.plantModel.func_188618_c();
    }

    public TextureAtlasSprite func_177554_e() {
        return this.plantModel.func_177554_e();
    }

    public ItemCameraTransforms func_177552_f() {
        return this.plantModel.func_177552_f();
    }

    public ItemOverrideList func_188617_f() {
        return this.plantModel.func_188617_f();
    }

    private boolean containsWater(IBlockState state) {
        return WaterloggedBlockApi.containsWater(state);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private Map<EnumFacing, List<BakedQuad>> getWaterQuads(IBlockState state) {
        Map<EnumFacing, List<BakedQuad>> cached;
        VertexFormat format = DefaultVertexFormats.field_176600_a;
        String fluidName = WaterloggedPlantBakedModel.getFluidName(state);
        Fluid fluid = FluidRegistry.getFluid((String)fluidName);
        if (fluid == null) {
            fluid = FluidRegistry.WATER;
            fluidName = fluid.getName();
        }
        TextureAtlasSprite stillFluid = WaterloggedPlantBakedModel.texture(fluid, false);
        TextureAtlasSprite flowingFluid = WaterloggedPlantBakedModel.texture(fluid, true);
        boolean waterAbove = WaterloggedPlantBakedModel.hasWaterAbove(state);
        float fallback = waterAbove ? 1.0f : 0.8878889f;
        float northWest = WaterloggedPlantBakedModel.getHeight(state, WaterloggedPlantFluid.WATER_NORTH_WEST, fallback);
        float southWest = WaterloggedPlantBakedModel.getHeight(state, WaterloggedPlantFluid.WATER_SOUTH_WEST, fallback);
        float southEast = WaterloggedPlantBakedModel.getHeight(state, WaterloggedPlantFluid.WATER_SOUTH_EAST, fallback);
        float northEast = WaterloggedPlantBakedModel.getHeight(state, WaterloggedPlantFluid.WATER_NORTH_EAST, fallback);
        boolean northVisible = WaterloggedPlantBakedModel.isVisible(state, WaterloggedPlantFluid.WATER_NORTH_VISIBLE);
        boolean southVisible = WaterloggedPlantBakedModel.isVisible(state, WaterloggedPlantFluid.WATER_SOUTH_VISIBLE);
        boolean westVisible = WaterloggedPlantBakedModel.isVisible(state, WaterloggedPlantFluid.WATER_WEST_VISIBLE);
        boolean eastVisible = WaterloggedPlantBakedModel.isVisible(state, WaterloggedPlantFluid.WATER_EAST_VISIBLE);
        boolean downVisible = WaterloggedPlantBakedModel.isVisible(state, WaterloggedPlantFluid.WATER_DOWN_VISIBLE);
        float offsetX = WaterloggedPlantBakedModel.getOffset(state, WaterloggedPlantFluid.WATER_MODEL_OFFSET_X);
        float offsetY = WaterloggedPlantBakedModel.getOffset(state, WaterloggedPlantFluid.WATER_MODEL_OFFSET_Y);
        float offsetZ = WaterloggedPlantBakedModel.getOffset(state, WaterloggedPlantFluid.WATER_MODEL_OFFSET_Z);
        long shapeKey = 0L;
        if (waterAbove) {
            shapeKey |= 0x100000000L;
        }
        if (northVisible) {
            shapeKey |= 0x200000000L;
        }
        if (southVisible) {
            shapeKey |= 0x400000000L;
        }
        if (westVisible) {
            shapeKey |= 0x800000000L;
        }
        if (eastVisible) {
            shapeKey |= 0x1000000000L;
        }
        if (downVisible) {
            shapeKey |= 0x2000000000L;
        }
        WaterQuadKey key = new WaterQuadKey(fluidName, shapeKey, northWest, southWest, southEast, northEast, offsetX, offsetY, offsetZ);
        WaterQuadCache cache = this.waterQuadCache;
        if (cache == null || !cache.matches(format)) {
            WaterloggedPlantBakedModel waterloggedPlantBakedModel = this;
            synchronized (waterloggedPlantBakedModel) {
                cache = this.waterQuadCache;
                if (cache == null || !cache.matches(format)) {
                    this.waterQuadCache = cache = new WaterQuadCache(format);
                }
            }
        }
        if ((cached = (Map<EnumFacing, List<BakedQuad>>)cache.quads.get(key)) == null) {
            Map<EnumFacing, List<BakedQuad>> created = this.createWaterQuads(format, northWest, southWest, southEast, northEast, waterAbove, northVisible, southVisible, westVisible, eastVisible, downVisible, offsetX, offsetY, offsetZ, stillFluid, flowingFluid);
            Map<EnumFacing, List<BakedQuad>> existing = cache.quads.putIfAbsent(key, created);
            cached = existing == null ? created : existing;
        }
        return cached;
    }

    private static String getFluidName(IBlockState state) {
        String value;
        if (state instanceof IExtendedBlockState && (value = (String)((IExtendedBlockState)state).getValue(WaterloggedPlantFluid.CONTAINED_FLUID)) != null && !value.isEmpty()) {
            return value;
        }
        return FluidRegistry.WATER.getName();
    }

    private static TextureAtlasSprite texture(Fluid fluid, boolean flowing) {
        String location;
        if (fluid == FluidRegistry.WATER) {
            location = flowing ? AquaAcrobaticsWaterCompat.flowingTexture() : AquaAcrobaticsWaterCompat.stillTexture();
        } else {
            ResourceLocation resource;
            FluidStack stack = new FluidStack(fluid, 1000);
            ResourceLocation resourceLocation = resource = flowing ? fluid.getFlowing(stack) : fluid.getStill(stack);
            location = resource == null ? (flowing ? AquaAcrobaticsWaterCompat.flowingTexture() : AquaAcrobaticsWaterCompat.stillTexture()) : resource.toString();
        }
        return Minecraft.func_71410_x().func_147117_R().func_110572_b(location);
    }

    private static float getHeight(IBlockState state, IUnlistedProperty<Float> property, float fallback) {
        Float value;
        if (state instanceof IExtendedBlockState && (value = (Float)((IExtendedBlockState)state).getValue(property)) != null) {
            return Math.max(0.0f, Math.min(1.0f, value.floatValue() - (WaterloggedPlantBakedModel.hasWaterAbove(state) ? 0.0f : 0.001f)));
        }
        return fallback;
    }

    private static boolean hasWaterAbove(IBlockState state) {
        return state instanceof IExtendedBlockState && Boolean.TRUE.equals(((IExtendedBlockState)state).getValue(WaterloggedPlantFluid.WATER_ABOVE));
    }

    private static boolean isVisible(IBlockState state, IUnlistedProperty<Boolean> property) {
        return !(state instanceof IExtendedBlockState) || !Boolean.FALSE.equals(((IExtendedBlockState)state).getValue(property));
    }

    private static float getOffset(IBlockState state, IUnlistedProperty<Float> property) {
        Float value;
        if (state instanceof IExtendedBlockState && (value = (Float)((IExtendedBlockState)state).getValue(property)) != null) {
            return value.floatValue();
        }
        return 0.0f;
    }

    private Map<EnumFacing, List<BakedQuad>> createWaterQuads(VertexFormat format, float northWest, float southWest, float southEast, float northEast, boolean waterAbove, boolean northVisible, boolean southVisible, boolean westVisible, boolean eastVisible, boolean downVisible, float offsetX, float offsetY, float offsetZ, TextureAtlasSprite stillFluid, TextureAtlasSprite flowingFluid) {
        EnumMap<EnumFacing, List<BakedQuad>> quads = new EnumMap<EnumFacing, List<BakedQuad>>(EnumFacing.class);
        float x0 = -offsetX;
        float x1 = 1.0f - offsetX;
        float y0 = -offsetY;
        float z0 = -offsetZ;
        float z1 = 1.0f - offsetZ;
        float westX = x0 + 0.001f;
        float eastX = x1 - 0.001f;
        float northZ = z0 + 0.001f;
        float southZ = z1 - 0.001f;
        Vertex topNorthWest = WaterloggedPlantBakedModel.vertex(x0, northWest - offsetY, z0, 0.0f, 0.0f);
        Vertex topSouthWest = WaterloggedPlantBakedModel.vertex(x0, southWest - offsetY, z1, 0.0f, 16.0f);
        Vertex topSouthEast = WaterloggedPlantBakedModel.vertex(x1, southEast - offsetY, z1, 16.0f, 16.0f);
        Vertex topNorthEast = WaterloggedPlantBakedModel.vertex(x1, northEast - offsetY, z0, 16.0f, 0.0f);
        if (waterAbove) {
            quads.put(EnumFacing.UP, Collections.emptyList());
        } else {
            quads.put(EnumFacing.UP, Arrays.asList(WaterloggedPlantBakedModel.createQuad(format, EnumFacing.UP, stillFluid, topNorthWest, topSouthWest, topSouthEast, topNorthEast), WaterloggedPlantBakedModel.createQuad(format, EnumFacing.DOWN, stillFluid, false, topNorthWest, topNorthEast, topSouthEast, topSouthWest)));
        }
        if (downVisible) {
            quads.put(EnumFacing.DOWN, Collections.singletonList(WaterloggedPlantBakedModel.createQuad(format, EnumFacing.DOWN, stillFluid, WaterloggedPlantBakedModel.vertex(x0, y0, z0, 0.0f, 0.0f), WaterloggedPlantBakedModel.vertex(x1, y0, z0, 16.0f, 0.0f), WaterloggedPlantBakedModel.vertex(x1, y0, z1, 16.0f, 16.0f), WaterloggedPlantBakedModel.vertex(x0, y0, z1, 0.0f, 16.0f))));
        } else {
            quads.put(EnumFacing.DOWN, Collections.emptyList());
        }
        if (northVisible) {
            quads.put(EnumFacing.NORTH, WaterloggedPlantBakedModel.createSideQuads(format, EnumFacing.NORTH, flowingFluid, WaterloggedPlantBakedModel.vertex(x0, y0, northZ, 0.0f, 8.0f), WaterloggedPlantBakedModel.vertex(x0, northWest - offsetY, northZ, 0.0f, (1.0f - northWest) * 8.0f), WaterloggedPlantBakedModel.vertex(x1, northEast - offsetY, northZ, 8.0f, (1.0f - northEast) * 8.0f), WaterloggedPlantBakedModel.vertex(x1, y0, northZ, 8.0f, 8.0f)));
        } else {
            quads.put(EnumFacing.NORTH, Collections.emptyList());
        }
        if (southVisible) {
            quads.put(EnumFacing.SOUTH, WaterloggedPlantBakedModel.createSideQuads(format, EnumFacing.SOUTH, flowingFluid, WaterloggedPlantBakedModel.vertex(x0, y0, southZ, 8.0f, 8.0f), WaterloggedPlantBakedModel.vertex(x1, y0, southZ, 0.0f, 8.0f), WaterloggedPlantBakedModel.vertex(x1, southEast - offsetY, southZ, 0.0f, (1.0f - southEast) * 8.0f), WaterloggedPlantBakedModel.vertex(x0, southWest - offsetY, southZ, 8.0f, (1.0f - southWest) * 8.0f)));
        } else {
            quads.put(EnumFacing.SOUTH, Collections.emptyList());
        }
        if (westVisible) {
            quads.put(EnumFacing.WEST, WaterloggedPlantBakedModel.createSideQuads(format, EnumFacing.WEST, flowingFluid, WaterloggedPlantBakedModel.vertex(westX, y0, z0, 8.0f, 8.0f), WaterloggedPlantBakedModel.vertex(westX, y0, z1, 0.0f, 8.0f), WaterloggedPlantBakedModel.vertex(westX, southWest - offsetY, z1, 0.0f, (1.0f - southWest) * 8.0f), WaterloggedPlantBakedModel.vertex(westX, northWest - offsetY, z0, 8.0f, (1.0f - northWest) * 8.0f)));
        } else {
            quads.put(EnumFacing.WEST, Collections.emptyList());
        }
        if (eastVisible) {
            quads.put(EnumFacing.EAST, WaterloggedPlantBakedModel.createSideQuads(format, EnumFacing.EAST, flowingFluid, WaterloggedPlantBakedModel.vertex(eastX, y0, z0, 0.0f, 8.0f), WaterloggedPlantBakedModel.vertex(eastX, northEast - offsetY, z0, 0.0f, (1.0f - northEast) * 8.0f), WaterloggedPlantBakedModel.vertex(eastX, southEast - offsetY, z1, 8.0f, (1.0f - southEast) * 8.0f), WaterloggedPlantBakedModel.vertex(eastX, y0, z1, 8.0f, 8.0f)));
        } else {
            quads.put(EnumFacing.EAST, Collections.emptyList());
        }
        return quads;
    }

    private static Vertex vertex(float x, float y, float z, float u, float v) {
        return new Vertex(x, y, z, u, v);
    }

    private static List<BakedQuad> createSideQuads(VertexFormat format, EnumFacing face, TextureAtlasSprite texture, Vertex first, Vertex second, Vertex third, Vertex fourth) {
        return Arrays.asList(WaterloggedPlantBakedModel.createQuad(format, face, texture, first, second, third, fourth), WaterloggedPlantBakedModel.createQuad(format, face.func_176734_d(), texture, fourth, third, second, first));
    }

    private static BakedQuad createQuad(VertexFormat format, EnumFacing face, TextureAtlasSprite texture, Vertex first, Vertex second, Vertex third, Vertex fourth) {
        return WaterloggedPlantBakedModel.createQuad(format, face, texture, true, first, second, third, fourth);
    }

    private static BakedQuad createQuad(VertexFormat format, EnumFacing face, TextureAtlasSprite texture, boolean diffuseLighting, Vertex first, Vertex second, Vertex third, Vertex fourth) {
        Vertex[] vertices;
        UnpackedBakedQuad.Builder builder = new UnpackedBakedQuad.Builder(format);
        builder.setQuadOrientation(face);
        builder.setQuadTint(0x464644);
        builder.setTexture(texture);
        builder.setApplyDiffuseLighting(diffuseLighting);
        for (Vertex vertex : vertices = new Vertex[]{first, second, third, fourth}) {
            WaterloggedPlantBakedModel.putVertex(builder, format, face, texture, vertex);
        }
        return builder.build();
    }

    private static void putVertex(UnpackedBakedQuad.Builder builder, VertexFormat format, EnumFacing face, TextureAtlasSprite texture, Vertex vertex) {
        block6: for (int elementIndex = 0; elementIndex < format.func_177345_h(); ++elementIndex) {
            VertexFormatElement element = format.func_177348_c(elementIndex);
            switch (element.func_177375_c()) {
                case POSITION: {
                    builder.put(elementIndex, new float[]{vertex.x, vertex.y, vertex.z, 1.0f});
                    continue block6;
                }
                case COLOR: {
                    builder.put(elementIndex, new float[]{1.0f, 1.0f, 1.0f, 1.0f});
                    continue block6;
                }
                case NORMAL: {
                    builder.put(elementIndex, new float[]{face.func_82601_c(), face.func_96559_d(), face.func_82599_e(), 0.0f});
                    continue block6;
                }
                case UV: {
                    if (element.func_177369_e() == 0) {
                        builder.put(elementIndex, new float[]{texture.func_94214_a((double)vertex.u), texture.func_94207_b((double)vertex.v), 0.0f, 1.0f});
                        continue block6;
                    }
                    builder.put(elementIndex, new float[0]);
                    continue block6;
                }
                default: {
                    builder.put(elementIndex, new float[0]);
                }
            }
        }
    }

    private static final class Vertex {
        private final float x;
        private final float y;
        private final float z;
        private final float u;
        private final float v;

        private Vertex(float x, float y, float z, float u, float v) {
            this.x = x;
            this.y = y;
            this.z = z;
            this.u = u;
            this.v = v;
        }
    }

    private static final class WaterQuadKey {
        private final String fluid;
        private final long shape;
        private final int northWest;
        private final int southWest;
        private final int southEast;
        private final int northEast;
        private final int offsetX;
        private final int offsetY;
        private final int offsetZ;

        private WaterQuadKey(String fluid, long shape, float northWest, float southWest, float southEast, float northEast, float offsetX, float offsetY, float offsetZ) {
            this.fluid = fluid;
            this.shape = shape;
            this.northWest = Float.floatToIntBits(northWest);
            this.southWest = Float.floatToIntBits(southWest);
            this.southEast = Float.floatToIntBits(southEast);
            this.northEast = Float.floatToIntBits(northEast);
            this.offsetX = Float.floatToIntBits(offsetX);
            this.offsetY = Float.floatToIntBits(offsetY);
            this.offsetZ = Float.floatToIntBits(offsetZ);
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof WaterQuadKey)) {
                return false;
            }
            WaterQuadKey other = (WaterQuadKey)object;
            return this.fluid.equals(other.fluid) && this.shape == other.shape && this.northWest == other.northWest && this.southWest == other.southWest && this.southEast == other.southEast && this.northEast == other.northEast && this.offsetX == other.offsetX && this.offsetY == other.offsetY && this.offsetZ == other.offsetZ;
        }

        public int hashCode() {
            int result = this.fluid.hashCode();
            result = 31 * result + (int)(this.shape ^ this.shape >>> 32);
            result = 31 * result + this.northWest;
            result = 31 * result + this.southWest;
            result = 31 * result + this.southEast;
            result = 31 * result + this.northEast;
            result = 31 * result + this.offsetX;
            result = 31 * result + this.offsetY;
            return 31 * result + this.offsetZ;
        }
    }

    private static final class WaterQuadCache {
        private final VertexFormat format;
        private final int elementCount;
        private final int integerSize;
        private final ConcurrentMap<WaterQuadKey, Map<EnumFacing, List<BakedQuad>>> quads = new ConcurrentHashMap<WaterQuadKey, Map<EnumFacing, List<BakedQuad>>>();

        private WaterQuadCache(VertexFormat format) {
            this.format = format;
            this.elementCount = format.func_177345_h();
            this.integerSize = format.func_181719_f();
        }

        private boolean matches(VertexFormat current) {
            return this.format == current && this.elementCount == current.func_177345_h() && this.integerSize == current.func_181719_f();
        }
    }
}

