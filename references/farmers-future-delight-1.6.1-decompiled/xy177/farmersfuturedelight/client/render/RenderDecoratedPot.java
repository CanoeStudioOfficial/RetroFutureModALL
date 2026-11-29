/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.client.renderer.BufferBuilder
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.client.renderer.texture.TextureMap
 *  net.minecraft.client.renderer.tileentity.TileEntityItemStackRenderer
 *  net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
 *  net.minecraft.client.renderer.vertex.DefaultVertexFormats
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.MathHelper
 */
package xy177.farmersfuturedelight.client.render;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.block.properties.IProperty;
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
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import xy177.farmersfuturedelight.common.block.BlockDecoratedPot;
import xy177.farmersfuturedelight.common.tile.TileEntityDecoratedPot;

public final class RenderDecoratedPot
extends TileEntitySpecialRenderer<TileEntityDecoratedPot> {
    private static final float EDGE = 0.4375f;
    private static final ResourceLocation BASE = RenderDecoratedPot.texture("decorated_pot_base");
    private static final ResourceLocation BLANK = RenderDecoratedPot.texture("decorated_pot_side");
    private static final Map<Item, ResourceLocation> PATTERNS = new HashMap<Item, ResourceLocation>();
    private static final PotRim RIM = new PotRim();

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void render(TileEntityDecoratedPot tile, double x, double y, double z, float partialTicks, int destroyStage, float alpha) {
        GlStateManager.func_179094_E();
        try {
            GlStateManager.func_179137_b((double)(x + 0.5), (double)y, (double)(z + 0.5));
            GlStateManager.func_179114_b((float)(180.0f - ((EnumFacing)tile.func_145831_w().func_180495_p(tile.func_174877_v()).func_177229_b((IProperty)BlockDecoratedPot.FACING)).func_185119_l()), (float)0.0f, (float)1.0f, (float)0.0f);
            RenderDecoratedPot.tilt(tile.wobbleProgress(partialTicks), tile.lastInsertionSucceeded());
            RenderDecoratedPot.drawPot(tile.getDecorations());
        }
        finally {
            GlStateManager.func_179121_F();
        }
    }

    private static void tilt(float progress, boolean success) {
        if (progress >= 1.0f) {
            return;
        }
        float degreesPerRadian = 57.295776f;
        float phase = progress * (float)Math.PI;
        if (success) {
            float amplitude = degreesPerRadian / 64.0f;
            float cycle = phase * 2.0f;
            GlStateManager.func_179114_b((float)(-1.5f * (MathHelper.func_76134_b((float)cycle) + 0.5f) * MathHelper.func_76126_a((float)phase) * amplitude), (float)1.0f, (float)0.0f, (float)0.0f);
            GlStateManager.func_179114_b((float)(MathHelper.func_76126_a((float)cycle) * amplitude), (float)0.0f, (float)0.0f, (float)1.0f);
        } else {
            GlStateManager.func_179114_b((float)(-MathHelper.func_76126_a((float)(phase * 3.0f)) * (1.0f - progress) * degreesPerRadian / 8.0f), (float)0.0f, (float)1.0f, (float)0.0f);
        }
    }

    private static void drawPot(List<ItemStack> patterns) {
        RenderDecoratedPot.drawPanel(patterns.get(3), 0.0f);
        RenderDecoratedPot.drawPanel(patterns.get(0), 180.0f);
        RenderDecoratedPot.drawPanel(patterns.get(1), -90.0f);
        RenderDecoratedPot.drawPanel(patterns.get(2), 90.0f);
        Minecraft.func_71410_x().func_110434_K().func_110577_a(BASE);
        RenderDecoratedPot.drawLids();
        GlStateManager.func_179094_E();
        try {
            GlStateManager.func_179109_b((float)0.0f, (float)1.0f, (float)0.0f);
            GlStateManager.func_179114_b((float)180.0f, (float)1.0f, (float)0.0f, (float)0.0f);
            RenderDecoratedPot.RIM.render();
        }
        finally {
            GlStateManager.func_179121_F();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void drawPanel(ItemStack pattern, float angle) {
        Minecraft.func_71410_x().func_110434_K().func_110577_a(RenderDecoratedPot.patternTexture(pattern));
        GlStateManager.func_179094_E();
        try {
            GlStateManager.func_179114_b((float)angle, (float)0.0f, (float)1.0f, (float)0.0f);
            Tessellator tessellator = Tessellator.func_178181_a();
            BufferBuilder buffer = tessellator.func_178180_c();
            buffer.func_181668_a(7, DefaultVertexFormats.field_181710_j);
            buffer.func_181662_b(-0.4375, 0.0, 0.4375).func_187315_a(0.0625, 1.0).func_181663_c(0.0f, 0.0f, 1.0f).func_181675_d();
            buffer.func_181662_b(0.4375, 0.0, 0.4375).func_187315_a(0.9375, 1.0).func_181663_c(0.0f, 0.0f, 1.0f).func_181675_d();
            buffer.func_181662_b(0.4375, 1.0, 0.4375).func_187315_a(0.9375, 0.0).func_181663_c(0.0f, 0.0f, 1.0f).func_181675_d();
            buffer.func_181662_b(-0.4375, 1.0, 0.4375).func_187315_a(0.0625, 0.0).func_181663_c(0.0f, 0.0f, 1.0f).func_181675_d();
            tessellator.func_78381_a();
        }
        finally {
            GlStateManager.func_179121_F();
        }
    }

    private static void drawLids() {
        Tessellator tessellator = Tessellator.func_178181_a();
        BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181710_j);
        buffer.func_181662_b(-0.4375, 1.0, 0.4375).func_187315_a(0.0, 0.84375).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
        buffer.func_181662_b(0.4375, 1.0, 0.4375).func_187315_a(0.4375, 0.84375).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
        buffer.func_181662_b(0.4375, 1.0, -0.4375).func_187315_a(0.4375, 0.40625).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
        buffer.func_181662_b(-0.4375, 1.0, -0.4375).func_187315_a(0.0, 0.40625).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
        buffer.func_181662_b(-0.4375, 0.0, -0.4375).func_187315_a(0.0, 0.40625).func_181663_c(0.0f, -1.0f, 0.0f).func_181675_d();
        buffer.func_181662_b(0.4375, 0.0, -0.4375).func_187315_a(0.4375, 0.40625).func_181663_c(0.0f, -1.0f, 0.0f).func_181675_d();
        buffer.func_181662_b(0.4375, 0.0, 0.4375).func_187315_a(0.4375, 0.84375).func_181663_c(0.0f, -1.0f, 0.0f).func_181675_d();
        buffer.func_181662_b(-0.4375, 0.0, 0.4375).func_187315_a(0.0, 0.84375).func_181663_c(0.0f, -1.0f, 0.0f).func_181675_d();
        tessellator.func_78381_a();
    }

    private static ResourceLocation patternTexture(ItemStack stack) {
        if (stack.func_190926_b()) {
            return BLANK;
        }
        return PATTERNS.computeIfAbsent(stack.func_77973_b(), item -> {
            ResourceLocation id = item.getRegistryName();
            String ending = "_pottery_sherd";
            if (id == null || !"farmers_future_delight".equals(id.func_110624_b()) || !id.func_110623_a().endsWith(ending)) {
                return BLANK;
            }
            String path = id.func_110623_a();
            return RenderDecoratedPot.texture(path.substring(0, path.length() - ending.length()) + "_pottery_pattern");
        });
    }

    private static ResourceLocation texture(String name) {
        return new ResourceLocation("farmers_future_delight", "textures/entity/decorated_pot/" + name + ".png");
    }

    public static final class ItemRenderer
    extends TileEntityItemStackRenderer {
        public void func_192838_a(ItemStack stack, float partialTicks) {
            GlStateManager.func_179094_E();
            try {
                GlStateManager.func_179109_b((float)0.5f, (float)0.0f, (float)0.5f);
                RenderDecoratedPot.drawPot(TileEntityDecoratedPot.decorationsFromStack(stack));
            }
            finally {
                GlStateManager.func_179121_F();
                Minecraft.func_71410_x().func_110434_K().func_110577_a(TextureMap.field_110575_b);
            }
        }
    }

    private static final class PotRim
    extends ModelBase {
        private final ModelRenderer rim;

        private PotRim() {
            this.field_78089_u = 32;
            this.field_78090_t = 32;
            this.rim = new ModelRenderer((ModelBase)this, 0, 0);
            this.rim.func_78790_a(-4.0f, -4.0f, -4.0f, 8, 3, 8, -0.1f);
            this.rim.func_78784_a(0, 5);
            this.rim.func_78790_a(-3.0f, -1.0f, -3.0f, 6, 1, 6, 0.2f);
        }

        private void render() {
            this.rim.func_78785_a(0.0625f);
        }
    }
}

