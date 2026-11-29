/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.block.model.BakedQuad
 *  net.minecraft.client.renderer.block.model.IBakedModel
 *  net.minecraft.client.renderer.texture.TextureAtlasSprite
 *  net.minecraft.client.resources.IResourceManager
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.client.model.ICustomModelLoader
 *  net.minecraftforge.client.model.IModel
 *  net.minecraftforge.client.model.ModelLoaderRegistry
 */
package xy177.farmersfuturedelight.client.model;

import com.google.common.collect.ImmutableMap;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.ICustomModelLoader;
import net.minecraftforge.client.model.IModel;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import xy177.farmersfuturedelight.common.registry.FFDCustomDeepslateOres;

public final class CustomDeepslateOreModelLoader
implements ICustomModelLoader {
    public static final CustomDeepslateOreModelLoader INSTANCE = new CustomDeepslateOreModelLoader();
    private static final String PREFIX = "custom_deepslate_ore/";
    private IResourceManager resourceManager;

    private CustomDeepslateOreModelLoader() {
    }

    public void func_110549_a(IResourceManager resourceManager) {
        this.resourceManager = resourceManager;
        FFDCustomDeepslateOres.resetDerivedColors();
    }

    public boolean accepts(ResourceLocation modelLocation) {
        return "farmers_future_delight".equals(modelLocation.func_110624_b()) && modelLocation.func_110623_a().startsWith(PREFIX);
    }

    public IModel loadModel(ResourceLocation modelLocation) throws Exception {
        String material = modelLocation.func_110623_a().substring(PREFIX.length());
        FFDCustomDeepslateOres.Entry entry = FFDCustomDeepslateOres.get(material);
        if (entry == null) {
            throw new IOException("Unknown custom deepslate ore model " + modelLocation);
        }
        if (this.hasSpecificTexture(entry)) {
            IModel model = ModelLoaderRegistry.getModel((ResourceLocation)new ResourceLocation("minecraft", "block/cube_all"));
            return model.retexture(ImmutableMap.of((Object)"all", (Object)this.texture(entry).toString()));
        }
        return ModelLoaderRegistry.getModel((ResourceLocation)new ResourceLocation("farmers_future_delight", "block/deepslate_compat_ore"));
    }

    public int color(FFDCustomDeepslateOres.Entry entry, int tintIndex) {
        if (tintIndex != 0 || this.hasSpecificTexture(entry)) {
            return 0xFFFFFF;
        }
        if (!entry.isColorResolved()) {
            entry.setDerivedColor(this.deriveColor(entry));
        }
        return entry.tintColor();
    }

    public boolean hasSpecificTexture(FFDCustomDeepslateOres.Entry entry) {
        IResourceManager manager = this.resourceManager == null ? Minecraft.func_71410_x().func_110442_L() : this.resourceManager;
        try {
            return manager.func_110536_a(this.textureFile(entry)) != null;
        }
        catch (IOException ignored) {
            return false;
        }
    }

    private ResourceLocation texture(FFDCustomDeepslateOres.Entry entry) {
        return new ResourceLocation("farmers_future_delight", "block/custom_deepslate_ores/" + entry.material());
    }

    private ResourceLocation textureFile(FFDCustomDeepslateOres.Entry entry) {
        return new ResourceLocation("farmers_future_delight", "textures/block/custom_deepslate_ores/" + entry.material() + ".png");
    }

    private int deriveColor(FFDCustomDeepslateOres.Entry entry) {
        ItemStack source = entry.colorSource();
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
        Bucket background = (Bucket)buckets.get(0);
        ArrayList<Object> oreColors = new ArrayList();
        for (Bucket bucket : buckets) {
            if (bucket.distance(background) < 24) continue;
            oreColors.add(bucket);
        }
        if (oreColors.isEmpty()) {
            oreColors = buckets;
        }
        int representatives = Math.min(4, oreColors.size());
        int red = 0;
        int green = 0;
        int blue = 0;
        for (int index = 0; index < representatives; ++index) {
            red += ((Bucket)oreColors.get(index)).red();
            green += ((Bucket)oreColors.get(index)).green();
            blue += ((Bucket)oreColors.get(index)).blue();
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

        private int distance(Bucket other) {
            int dr = this.red() - other.red();
            int dg = this.green() - other.green();
            int db = this.blue() - other.blue();
            return (int)Math.sqrt(dr * dr + dg * dg + db * db);
        }
    }
}

