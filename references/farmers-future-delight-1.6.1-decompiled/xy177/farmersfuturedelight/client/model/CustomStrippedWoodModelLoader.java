/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  net.minecraft.block.Block
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.block.model.BakedQuad
 *  net.minecraft.client.renderer.block.model.IBakedModel
 *  net.minecraft.client.renderer.block.model.ModelBlock
 *  net.minecraft.client.renderer.block.model.ModelResourceLocation
 *  net.minecraft.client.renderer.block.model.ModelRotation
 *  net.minecraft.client.renderer.texture.TextureAtlasSprite
 *  net.minecraft.client.renderer.vertex.VertexFormat
 *  net.minecraft.client.resources.IResourceManager
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.client.model.ICustomModelLoader
 *  net.minecraftforge.client.model.IModel
 *  net.minecraftforge.client.model.ModelLoaderRegistry
 *  net.minecraftforge.common.model.IModelState
 *  net.minecraftforge.common.model.TRSRTransformation
 */
package xy177.farmersfuturedelight.client.model;

import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ModelBlock;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.model.ModelRotation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.ICustomModelLoader;
import net.minecraftforge.client.model.IModel;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraftforge.common.model.IModelState;
import net.minecraftforge.common.model.TRSRTransformation;
import xy177.farmersfuturedelight.common.registry.FFDCustomStrippedWoods;

public final class CustomStrippedWoodModelLoader
implements ICustomModelLoader {
    public static final CustomStrippedWoodModelLoader INSTANCE = new CustomStrippedWoodModelLoader();
    private static final String LOG_PREFIX = "custom_stripped_wood_log/";
    private static final String WOOD_PREFIX = "custom_stripped_wood_wood/";
    private IResourceManager resourceManager;

    private CustomStrippedWoodModelLoader() {
    }

    public void func_110549_a(IResourceManager resourceManager) {
        this.resourceManager = resourceManager;
        FFDCustomStrippedWoods.resetDerivedColors();
    }

    public boolean accepts(ResourceLocation modelLocation) {
        if (!"farmers_future_delight".equals(modelLocation.func_110624_b())) {
            return false;
        }
        String path = modelLocation.func_110623_a();
        return path.startsWith(LOG_PREFIX) || path.startsWith(WOOD_PREFIX);
    }

    public IModel loadModel(ResourceLocation modelLocation) throws Exception {
        String path;
        boolean wood = (path = modelLocation.func_110623_a()).startsWith(WOOD_PREFIX);
        String material = path.substring(wood ? WOOD_PREFIX.length() : LOG_PREFIX.length());
        FFDCustomStrippedWoods.Entry entry = FFDCustomStrippedWoods.get(material);
        if (entry == null) {
            throw new IllegalArgumentException("Unknown custom stripped wood model " + modelLocation);
        }
        Block source = entry.sourceBlock(wood);
        if (source == null || source.getRegistryName() == null) {
            throw new IllegalArgumentException("Missing custom stripped wood source " + modelLocation);
        }
        IModel base = ModelLoaderRegistry.getModel((ResourceLocation)new ResourceLocation("farmers_future_delight", "block/custom_stripped_wood_base"));
        ResourceLocation end = this.sourceTexture(source, wood ? "all" : "end", wood ? "all" : "top");
        if (end == null) {
            end = this.fallbackTexture(source, wood);
        }
        IModel retextured = base.retexture(ImmutableMap.of((Object)"end", (Object)end.toString(), (Object)"side", (Object)new ResourceLocation("farmers_future_delight", "block/custom_stripped_wood_side").toString()));
        return this.rotated(retextured, this.rotation(modelLocation));
    }

    private ModelRotation rotation(ResourceLocation modelLocation) {
        if (!(modelLocation instanceof ModelResourceLocation)) {
            return ModelRotation.X0_Y0;
        }
        String variant = ((ModelResourceLocation)modelLocation).func_177518_c();
        if ("axis=z".equals(variant)) {
            return ModelRotation.X90_Y0;
        }
        if ("axis=x".equals(variant)) {
            return ModelRotation.X90_Y90;
        }
        return ModelRotation.X0_Y0;
    }

    private IModel rotated(final IModel model, ModelRotation rotation) {
        if (rotation == ModelRotation.X0_Y0) {
            return model;
        }
        final TRSRTransformation transformation = TRSRTransformation.from((ModelRotation)rotation);
        return new IModel(){

            public Collection<ResourceLocation> getDependencies() {
                return model.getDependencies();
            }

            public Collection<ResourceLocation> getTextures() {
                return model.getTextures();
            }

            public IBakedModel bake(IModelState state, VertexFormat format, Function<ResourceLocation, TextureAtlasSprite> textureGetter) {
                return model.bake((IModelState)transformation, format, textureGetter);
            }

            public IModelState getDefaultState() {
                return transformation;
            }
        };
    }

    public int color(FFDCustomStrippedWoods.Entry entry, int tintIndex) {
        if (tintIndex != 0) {
            return 0xFFFFFF;
        }
        if (!entry.isColorResolved()) {
            entry.setDerivedColor(this.deriveColor(entry));
        }
        return entry.tintColor();
    }

    private ResourceLocation sourceTexture(Block source, String preferred, String fallback) {
        try {
            ResourceLocation name = source.getRegistryName();
            IModel model = ModelLoaderRegistry.getModel((ResourceLocation)new ResourceLocation(name.func_110624_b(), "block/" + name.func_110623_a()));
            Optional vanilla = model.asVanillaModel();
            if (vanilla.isPresent()) {
                ModelBlock block = (ModelBlock)vanilla.get();
                ResourceLocation texture = this.resolve(block, preferred);
                if (texture == null) {
                    texture = this.resolve(block, fallback);
                }
                if (texture == null) {
                    texture = this.resolve(block, "all");
                }
                if (texture != null) {
                    return texture;
                }
            }
            for (ResourceLocation texture : model.getTextures()) {
                if (texture == null || "missingno".equals(texture.func_110623_a())) continue;
                return texture;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private ResourceLocation resolve(ModelBlock model, String key) {
        String texture = model.func_178308_c("#" + key);
        if (texture == null || texture.startsWith("#") || "missingno".equals(texture)) {
            return null;
        }
        try {
            return new ResourceLocation(texture);
        }
        catch (IllegalArgumentException ignored) {
            return null;
        }
    }

    private ResourceLocation fallbackTexture(Block source, boolean wood) {
        ResourceLocation name = source.getRegistryName();
        String path = "block/" + name.func_110623_a();
        if (!wood) {
            path = path + "_top";
        }
        return new ResourceLocation(name.func_110624_b(), path);
    }

    private int deriveColor(FFDCustomStrippedWoods.Entry entry) {
        ItemStack source = entry.sourceStack();
        if (source.func_190926_b()) {
            return 0xFFFFFF;
        }
        Minecraft minecraft = Minecraft.func_71410_x();
        IBakedModel model = minecraft.func_175599_af().func_184393_a(source, null, null);
        HashMap<Integer, Bucket> colors = new HashMap<Integer, Bucket>();
        this.collect(colors, model.func_188616_a(null, null, 0L), source, minecraft);
        for (EnumFacing face : EnumFacing.values()) {
            this.collect(colors, model.func_188616_a(null, face, 0L), source, minecraft);
        }
        if (colors.isEmpty()) {
            return 0xFFFFFF;
        }
        ArrayList buckets = new ArrayList(colors.values());
        buckets.sort(Comparator.comparingInt(rec$ -> ((Bucket)rec$).count()).reversed());
        int representatives = Math.min(4, buckets.size());
        int red = 0;
        int green = 0;
        int blue = 0;
        for (int index = 0; index < representatives; ++index) {
            red += ((Bucket)buckets.get(index)).red();
            green += ((Bucket)buckets.get(index)).green();
            blue += ((Bucket)buckets.get(index)).blue();
        }
        return red / representatives << 16 | green / representatives << 8 | blue / representatives;
    }

    private void collect(Map<Integer, Bucket> colors, List<BakedQuad> quads, ItemStack stack, Minecraft minecraft) {
        for (BakedQuad quad : quads) {
            int[][] frame;
            int tint;
            TextureAtlasSprite sprite = quad.func_187508_a();
            if (sprite == null || "missingno".equals(sprite.func_94215_i()) || sprite.func_110970_k() == 0) continue;
            int n = tint = quad.func_178212_b() ? minecraft.getItemColors().func_186728_a(stack, quad.func_178211_c()) : 0xFFFFFF;
            if (tint < 0) {
                tint = 0xFFFFFF;
            }
            if ((frame = sprite.func_147965_a(0)).length == 0 || frame[0] == null) continue;
            for (int pixel : frame[0]) {
                if (pixel >>> 24 == 0) continue;
                int red = (pixel >> 16 & 0xFF) * (tint >> 16 & 0xFF) / 255;
                int green = (pixel >> 8 & 0xFF) * (tint >> 8 & 0xFF) / 255;
                int blue = (pixel & 0xFF) * (tint & 0xFF) / 255;
                int key = red >> 3 << 10 | green >> 3 << 5 | blue >> 3;
                colors.computeIfAbsent(key, ignored -> new Bucket()).add(red, green, blue);
            }
        }
    }

    private static final class Bucket {
        private int count;
        private long red;
        private long green;
        private long blue;

        private Bucket() {
        }

        private void add(int red, int green, int blue) {
            ++this.count;
            this.red += (long)red;
            this.green += (long)green;
            this.blue += (long)blue;
        }

        private int count() {
            return this.count;
        }

        private int red() {
            return (int)(this.red / (long)this.count);
        }

        private int green() {
            return (int)(this.green / (long)this.count);
        }

        private int blue() {
            return (int)(this.blue / (long)this.count);
        }
    }
}

