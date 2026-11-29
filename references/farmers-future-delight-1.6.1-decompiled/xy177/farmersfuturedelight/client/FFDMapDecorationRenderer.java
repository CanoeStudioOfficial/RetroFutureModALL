/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.FontRenderer
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.client.renderer.BufferBuilder
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.client.renderer.vertex.DefaultVertexFormats
 *  net.minecraft.item.EnumDyeColor
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.storage.MapData
 *  net.minecraft.world.storage.MapDecoration
 *  net.minecraft.world.storage.MapDecoration$Type
 *  net.minecraft.world.storage.WorldSavedData
 */
package xy177.farmersfuturedelight.client;

import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.storage.MapData;
import net.minecraft.world.storage.MapDecoration;
import net.minecraft.world.storage.WorldSavedData;
import xy177.farmersfuturedelight.common.item.FFDMapDecorationData;
import xy177.farmersfuturedelight.common.item.FFDMapDecorations;

public final class FFDMapDecorationRenderer {
    private static final ResourceLocation[] BANNER_TEXTURES = new ResourceLocation[EnumDyeColor.values().length];

    private FFDMapDecorationRenderer() {
    }

    public static void receive(String mapName, NBTTagCompound decorations) {
        Minecraft minecraft = Minecraft.func_71410_x();
        if (minecraft.field_71441_e == null) {
            return;
        }
        MapData data = (MapData)minecraft.field_71441_e.func_72943_a(MapData.class, mapName);
        if (data == null) {
            data = new MapData(mapName);
            minecraft.field_71441_e.func_72823_a(mapName, (WorldSavedData)data);
        }
        ((FFDMapDecorationData)data).ffd$setDecorations(decorations.func_74737_b());
    }

    /*
     * WARNING - void declaration
     */
    public static void prepare(MapData data) {
        void var3_5;
        NBTTagCompound decorations = FFDMapDecorations.get(data);
        if (decorations.func_82582_d()) {
            return;
        }
        for (Map.Entry entry : data.field_76203_h.entrySet()) {
            MapDecoration original;
            ResourceLocation texture = FFDMapDecorations.texture(decorations.func_74779_i((String)entry.getKey()));
            if (texture == null || (original = (MapDecoration)entry.getValue()) instanceof Decoration && texture.equals((Object)((Decoration)original).texture)) continue;
            entry.setValue(new Decoration(original, texture));
        }
        NBTTagList banners = decorations.func_150295_c("Banners", 10);
        boolean bl = false;
        while (var3_5 < banners.func_74745_c()) {
            String key;
            MapDecoration decoration;
            NBTTagCompound marker = banners.func_150305_b((int)var3_5);
            if (marker.func_150297_b("Index", 3) && (decoration = (MapDecoration)data.field_76203_h.get(key = "icon-" + marker.func_74762_e("Index"))) != null && decoration.func_191179_b() == MapDecoration.Type.TARGET_POINT && decoration.func_176112_b() == marker.func_74771_c("X") && decoration.func_176113_c() == marker.func_74771_c("Y")) {
                ResourceLocation texture = BANNER_TEXTURES[EnumDyeColor.func_176764_b((int)marker.func_74771_c("Color")).func_176765_a()];
                String label = marker.func_74779_i("Name");
                if (!(decoration instanceof BannerDecoration) || !((BannerDecoration)decoration).matches(texture, label)) {
                    data.field_76203_h.put(key, new BannerDecoration(decoration, texture, label));
                }
            }
            ++var3_5;
        }
    }

    public static void renderBannerLabels(MapData data) {
        FontRenderer font = Minecraft.func_71410_x().field_71466_p;
        for (MapDecoration decoration : data.field_76203_h.values()) {
            String label;
            int width;
            if (!(decoration instanceof BannerDecoration) || (width = font.func_78256_a(label = ((BannerDecoration)decoration).label)) <= 0) continue;
            float scale = Math.min(0.6666667f, 25.0f / (float)width);
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)(64.0f + (float)decoration.func_176112_b() / 2.0f - (float)width * scale / 2.0f), (float)(68.0f + (float)decoration.func_176113_c() / 2.0f), (float)-0.125f);
            GlStateManager.func_179152_a((float)scale, (float)scale, (float)1.0f);
            GlStateManager.func_179109_b((float)0.0f, (float)0.0f, (float)0.01f);
            Gui.func_73734_a((int)-1, (int)-1, (int)width, (int)font.field_78288_b, (int)Integer.MIN_VALUE);
            GlStateManager.func_179109_b((float)0.0f, (float)0.0f, (float)-0.01f);
            font.func_175065_a(label, 0.0f, 0.0f, -1, false);
            GlStateManager.func_179121_F();
            GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        }
    }

    static {
        for (EnumDyeColor color : EnumDyeColor.values()) {
            String name = color == EnumDyeColor.SILVER ? "light_gray" : color.func_176610_l();
            FFDMapDecorationRenderer.BANNER_TEXTURES[color.func_176765_a()] = new ResourceLocation("farmers_future_delight", "textures/map/decorations/" + name + "_banner.png");
        }
    }

    private static class Decoration
    extends MapDecoration {
        private final ResourceLocation texture;

        private Decoration(MapDecoration original, ResourceLocation texture) {
            super(original.func_191179_b(), original.func_176112_b(), original.func_176113_c(), original.func_176111_d());
            this.texture = texture;
        }

        public boolean func_191180_f() {
            return true;
        }

        public boolean render(int index) {
            Minecraft.func_71410_x().func_110434_K().func_110577_a(this.texture);
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)((float)this.func_176112_b() / 2.0f + 64.0f), (float)((float)this.func_176113_c() / 2.0f + 64.0f), (float)-0.02f);
            GlStateManager.func_179114_b((float)((float)this.func_176111_d() * 360.0f / 16.0f), (float)0.0f, (float)0.0f, (float)1.0f);
            GlStateManager.func_179152_a((float)4.0f, (float)4.0f, (float)3.0f);
            GlStateManager.func_179109_b((float)-0.125f, (float)0.125f, (float)0.0f);
            Tessellator tessellator = Tessellator.func_178181_a();
            BufferBuilder buffer = tessellator.func_178180_c();
            double depth = (double)index * -0.001;
            buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
            buffer.func_181662_b(-1.0, 1.0, depth).func_187315_a(0.0, 0.0).func_181675_d();
            buffer.func_181662_b(1.0, 1.0, depth).func_187315_a(1.0, 0.0).func_181675_d();
            buffer.func_181662_b(1.0, -1.0, depth).func_187315_a(1.0, 1.0).func_181675_d();
            buffer.func_181662_b(-1.0, -1.0, depth).func_187315_a(0.0, 1.0).func_181675_d();
            tessellator.func_78381_a();
            GlStateManager.func_179121_F();
            return true;
        }
    }

    private static final class BannerDecoration
    extends Decoration {
        private final String label;

        private BannerDecoration(MapDecoration original, ResourceLocation texture, String label) {
            super(original, texture);
            this.label = label;
        }

        private boolean matches(ResourceLocation texture, String label) {
            return ((Decoration)this).texture.equals((Object)texture) && this.label.equals(label);
        }
    }
}

