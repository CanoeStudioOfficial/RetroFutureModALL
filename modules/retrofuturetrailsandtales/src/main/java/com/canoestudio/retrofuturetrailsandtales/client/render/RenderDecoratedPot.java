package com.canoestudio.retrofuturetrailsandtales.client.render;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.canoestudio.retrofuturetrailsandtales.block.TrailsDecoratedPotBlock;
import com.canoestudio.retrofuturetrailsandtales.Tags;
import com.canoestudio.retrofuturetrailsandtales.tile.TrailsDecoratedPotTileEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.tileentity.TileEntityItemStackRenderer;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;

public final class RenderDecoratedPot
        extends TileEntitySpecialRenderer<TrailsDecoratedPotTileEntity> {
    private static final float EDGE = 0.4375F;
    private static final ResourceLocation BASE =
            texture("decorated_pot_base");
    private static final ResourceLocation BLANK =
            texture("decorated_pot_side");
    private static final Map<Item, ResourceLocation> PATTERNS = new HashMap<>();
    private static final PotRim RIM = new PotRim();

    @Override
    public void render(TrailsDecoratedPotTileEntity tile, double x, double y,
                       double z, float partialTicks, int destroyStage,
                       float alpha) {
        GlStateManager.pushMatrix();
        try {
            GlStateManager.translate(x + 0.5D, y, z + 0.5D);
            GlStateManager.rotate(180.0F
                            - tile.getWorld().getBlockState(tile.getPos())
                            .getValue(TrailsDecoratedPotBlock.FACING)
                            .getHorizontalAngle(),
                    0.0F, 1.0F, 0.0F);
            tilt(tile.wobbleProgress(partialTicks),
                    tile.lastInsertionSucceeded());
            drawPot(tile.getDecorations());
        } finally {
            GlStateManager.popMatrix();
        }
    }

    private static void tilt(float progress, boolean success) {
        if (progress >= 1.0F) {
            return;
        }
        float radiansToDegrees = 57.295776F;
        float phase = progress * (float) Math.PI;
        if (success) {
            float amplitude = radiansToDegrees / 64.0F;
            float cycle = phase * 2.0F;
            GlStateManager.rotate(-1.5F
                    * (MathHelper.cos(cycle) + 0.5F)
                    * MathHelper.sin(phase) * amplitude, 1.0F, 0.0F, 0.0F);
            GlStateManager.rotate(MathHelper.sin(cycle) * amplitude,
                    0.0F, 0.0F, 1.0F);
        } else {
            GlStateManager.rotate(-MathHelper.sin(phase * 3.0F)
                    * (1.0F - progress) * radiansToDegrees / 8.0F,
                    0.0F, 1.0F, 0.0F);
        }
    }

    private static void drawPot(List<ItemStack> patterns) {
        drawPanel(patterns.get(3), 0.0F);
        drawPanel(patterns.get(0), 180.0F);
        drawPanel(patterns.get(1), -90.0F);
        drawPanel(patterns.get(2), 90.0F);
        Minecraft.getMinecraft().getTextureManager().bindTexture(BASE);
        drawLids();
        GlStateManager.pushMatrix();
        try {
            GlStateManager.translate(0.0F, 1.0F, 0.0F);
            GlStateManager.rotate(180.0F, 1.0F, 0.0F, 0.0F);
            RIM.render();
        } finally {
            GlStateManager.popMatrix();
        }
    }

    private static void drawPanel(ItemStack pattern, float angle) {
        Minecraft.getMinecraft().getTextureManager()
                .bindTexture(patternTexture(pattern));
        GlStateManager.pushMatrix();
        try {
            GlStateManager.rotate(angle, 0.0F, 1.0F, 0.0F);
            Tessellator tessellator = Tessellator.getInstance();
            BufferBuilder buffer = tessellator.getBuffer();
            buffer.begin(7, DefaultVertexFormats.POSITION_TEX_NORMAL);
            buffer.pos(-EDGE, 0.0D, EDGE).tex(0.0625D, 1.0D)
                    .normal(0.0F, 0.0F, 1.0F).endVertex();
            buffer.pos(EDGE, 0.0D, EDGE).tex(0.9375D, 1.0D)
                    .normal(0.0F, 0.0F, 1.0F).endVertex();
            buffer.pos(EDGE, 1.0D, EDGE).tex(0.9375D, 0.0D)
                    .normal(0.0F, 0.0F, 1.0F).endVertex();
            buffer.pos(-EDGE, 1.0D, EDGE).tex(0.0625D, 0.0D)
                    .normal(0.0F, 0.0F, 1.0F).endVertex();
            tessellator.draw();
        } finally {
            GlStateManager.popMatrix();
        }
    }

    private static void drawLids() {
        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder buffer = tessellator.getBuffer();
        buffer.begin(7, DefaultVertexFormats.POSITION_TEX_NORMAL);
        buffer.pos(-EDGE, 1.0D, EDGE).tex(0.0D, 0.84375D)
                .normal(0.0F, 1.0F, 0.0F).endVertex();
        buffer.pos(EDGE, 1.0D, EDGE).tex(0.4375D, 0.84375D)
                .normal(0.0F, 1.0F, 0.0F).endVertex();
        buffer.pos(EDGE, 1.0D, -EDGE).tex(0.4375D, 0.40625D)
                .normal(0.0F, 1.0F, 0.0F).endVertex();
        buffer.pos(-EDGE, 1.0D, -EDGE).tex(0.0D, 0.40625D)
                .normal(0.0F, 1.0F, 0.0F).endVertex();
        buffer.pos(-EDGE, 0.0D, -EDGE).tex(0.0D, 0.40625D)
                .normal(0.0F, -1.0F, 0.0F).endVertex();
        buffer.pos(EDGE, 0.0D, -EDGE).tex(0.4375D, 0.40625D)
                .normal(0.0F, -1.0F, 0.0F).endVertex();
        buffer.pos(EDGE, 0.0D, EDGE).tex(0.4375D, 0.84375D)
                .normal(0.0F, -1.0F, 0.0F).endVertex();
        buffer.pos(-EDGE, 0.0D, EDGE).tex(0.0D, 0.84375D)
                .normal(0.0F, -1.0F, 0.0F).endVertex();
        tessellator.draw();
    }

    private static ResourceLocation patternTexture(ItemStack stack) {
        if (stack.isEmpty()) {
            return BLANK;
        }
        return PATTERNS.computeIfAbsent(stack.getItem(), item -> {
            ResourceLocation id = item.getRegistryName();
            String ending = "_pottery_sherd";
            if (id == null || !Tags.MOD_ID.equals(id.getNamespace())
                    || !id.getPath().endsWith(ending)) {
                return BLANK;
            }
            String path = id.getPath();
            return texture(path.substring(0,
                    path.length() - ending.length()) + "_pottery_pattern");
        });
    }

    private static ResourceLocation texture(String name) {
        return new ResourceLocation(Tags.MOD_ID,
                "textures/entity/decorated_pot/" + name + ".png");
    }

    public static final class ItemRenderer extends TileEntityItemStackRenderer {
        @Override
        public void renderByItem(ItemStack stack, float partialTicks) {
            GlStateManager.pushMatrix();
            try {
                GlStateManager.translate(0.5F, 0.0F, 0.5F);
                drawPot(TrailsDecoratedPotTileEntity.decorationsFromStack(
                        stack));
            } finally {
                GlStateManager.popMatrix();
                Minecraft.getMinecraft().getTextureManager()
                        .bindTexture(TextureMap.LOCATION_BLOCKS_TEXTURE);
            }
        }
    }

    private static final class PotRim extends ModelBase {
        private final ModelRenderer rim;

        private PotRim() {
            textureWidth = 32;
            textureHeight = 32;
            rim = new ModelRenderer(this, 0, 0);
            rim.addBox(-4.0F, -4.0F, -4.0F, 8, 3, 8, -0.1F);
            rim.setTextureOffset(0, 5);
            rim.addBox(-3.0F, -1.0F, -3.0F, 6, 1, 6, 0.2F);
        }

        private void render() {
            rim.render(0.0625F);
        }
    }
}
