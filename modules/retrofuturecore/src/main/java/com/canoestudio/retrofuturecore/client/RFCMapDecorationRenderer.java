package com.canoestudio.retrofuturecore.client;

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
import com.canoestudio.retrofuturecore.common.item.RFCMapBanners;
import com.canoestudio.retrofuturecore.common.item.RFCMapDecorationData;
import com.canoestudio.retrofuturecore.common.item.RFCMapDecorations;

public final class RFCMapDecorationRenderer {
    private static final ResourceLocation[] BANNER_TEXTURES =
            new ResourceLocation[EnumDyeColor.values().length];

    private RFCMapDecorationRenderer() {
    }

    public static void receive(String mapName, NBTTagCompound decorations) {
        Minecraft minecraft = Minecraft.getMinecraft();
        if (minecraft.world == null) return;
        MapData data = (MapData) minecraft.world.loadData(MapData.class, mapName);
        if (data == null) {
            data = new MapData(mapName);
            minecraft.world.setData(mapName, data);
        }
        ((RFCMapDecorationData) data).rfc$setDecorations(decorations.copy());
    }

    public static void prepare(MapData data) {
        NBTTagCompound decorations = RFCMapDecorations.get(data);
        for (Map.Entry<String, MapDecoration> entry : data.mapDecorations.entrySet()) {
            ResourceLocation texture = RFCMapDecorations.texture(decorations.getString(entry.getKey()));
            if (texture == null) continue;
            MapDecoration original = entry.getValue();
            if (!(original instanceof Decoration) || !texture.equals(((Decoration) original).texture))
                entry.setValue(new Decoration(original, texture));
        }
        NBTTagList banners = decorations.getTagList(RFCMapBanners.BANNERS_KEY, 10);
        for (int index = 0; index < banners.tagCount(); index++) {
            NBTTagCompound marker = banners.getCompoundTagAt(index);
            if (!marker.hasKey("Index", 3)) continue;
            String key = "icon-" + marker.getInteger("Index");
            MapDecoration original = data.mapDecorations.get(key);
            if (original == null
                    || original.getType() != MapDecoration.Type.TARGET_POINT
                    || original.getX() != marker.getByte("X")
                    || original.getY() != marker.getByte("Y")) {
                continue;
            }
            int colorIndex = EnumDyeColor.byDyeDamage(
                    marker.getByte("Color")).getDyeDamage();
            ResourceLocation texture = BANNER_TEXTURES[colorIndex];
            String label = marker.getString("Name");
            if (!(original instanceof BannerDecoration)
                    || !((BannerDecoration) original).matches(texture, label)) {
                data.mapDecorations.put(key,
                        new BannerDecoration(original, texture, label));
            }
        }
    }

    public static void renderBannerLabels(MapData data) {
        FontRenderer font = Minecraft.getMinecraft().fontRenderer;
        for (MapDecoration decoration : data.mapDecorations.values()) {
            if (!(decoration instanceof BannerDecoration)) continue;
            String label = ((BannerDecoration) decoration).label;
            int width = font.getStringWidth(label);
            if (width <= 0) continue;
            float scale = Math.min(0.6666667F, 25.0F / width);
            GlStateManager.pushMatrix();
            GlStateManager.translate(64.0F + decoration.getX() / 2.0F
                            - width * scale / 2.0F,
                    68.0F + decoration.getY() / 2.0F, -0.125F);
            GlStateManager.scale(scale, scale, 1.0F);
            GlStateManager.translate(0.0F, 0.0F, 0.01F);
            Gui.drawRect(-1, -1, width, font.FONT_HEIGHT, Integer.MIN_VALUE);
            GlStateManager.translate(0.0F, 0.0F, -0.01F);
            font.drawString(label, 0, 0, -1, false);
            GlStateManager.popMatrix();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        }
    }

    private static class Decoration extends MapDecoration {
        protected final ResourceLocation texture;

        private Decoration(MapDecoration original, ResourceLocation texture) {
            super(original.getType(), original.getX(), original.getY(), original.getRotation());
            this.texture = texture;
        }

        @Override
        public boolean renderOnFrame() {
            return true;
        }

        @Override
        public boolean render(int index) {
            Minecraft.getMinecraft().getTextureManager().bindTexture(texture);
            GlStateManager.pushMatrix();
            GlStateManager.translate(getX() / 2.0F + 64.0F, getY() / 2.0F + 64.0F, -0.02F);
            GlStateManager.rotate(getRotation() * 360.0F / 16.0F, 0.0F, 0.0F, 1.0F);
            GlStateManager.scale(4.0F, 4.0F, 3.0F);
            GlStateManager.translate(-0.125F, 0.125F, 0.0F);
            Tessellator tessellator = Tessellator.getInstance();
            BufferBuilder buffer = tessellator.getBuffer();
            double depth = index * -0.001D;
            buffer.begin(7, DefaultVertexFormats.POSITION_TEX);
            buffer.pos(-1.0D, 1.0D, depth).tex(0.0D, 0.0D).endVertex();
            buffer.pos(1.0D, 1.0D, depth).tex(1.0D, 0.0D).endVertex();
            buffer.pos(1.0D, -1.0D, depth).tex(1.0D, 1.0D).endVertex();
            buffer.pos(-1.0D, -1.0D, depth).tex(0.0D, 1.0D).endVertex();
            tessellator.draw();
            GlStateManager.popMatrix();
            return true;
        }
    }

    private static final class BannerDecoration extends Decoration {
        private final String label;

        private BannerDecoration(MapDecoration original, ResourceLocation texture,
                                 String label) {
            super(original, texture);
            this.label = label;
        }

        private boolean matches(ResourceLocation texture, String label) {
            return this.texture.equals(texture) && this.label.equals(label);
        }
    }

    static {
        for (EnumDyeColor color : EnumDyeColor.values()) {
            String name = color == EnumDyeColor.SILVER ? "light_gray"
                    : color.getName();
            BANNER_TEXTURES[color.getDyeDamage()] =
                    new ResourceLocation("retrofuturecore",
                            "textures/map/decorations/" + name + "_banner.png");
        }
    }
}
