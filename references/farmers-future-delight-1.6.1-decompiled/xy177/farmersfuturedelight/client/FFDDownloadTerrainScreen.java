/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.FontRenderer
 *  net.minecraft.client.gui.GuiDownloadTerrain
 *  net.minecraft.client.renderer.BufferBuilder
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.GlStateManager$DestFactor
 *  net.minecraft.client.renderer.GlStateManager$SourceFactor
 *  net.minecraft.client.renderer.RenderGlobal
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.client.renderer.ViewFrustum
 *  net.minecraft.client.renderer.chunk.CompiledChunk
 *  net.minecraft.client.renderer.chunk.RenderChunk
 *  net.minecraft.client.renderer.vertex.DefaultVertexFormats
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 */
package xy177.farmersfuturedelight.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiDownloadTerrain;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.ViewFrustum;
import net.minecraft.client.renderer.chunk.CompiledChunk;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import xy177.farmersfuturedelight.client.FFDLoadingPanoramaRenderer;
import xy177.farmersfuturedelight.client.FFDMenuTransitions;
import xy177.farmersfuturedelight.core.FFDHeightHooks;
import xy177.farmersfuturedelight.core.FFDViewFrustumAccess;

public final class FFDDownloadTerrainScreen
extends GuiDownloadTerrain {
    private static final long MAX_WAIT_MILLIS = 30000L;
    private static final String LOADING_GLYPHS = "\u52a0\u8f7d\u5730\u5f62\u4e2d\u2026";
    private static final ResourceLocation LOADING_GLYPH_TEXTURE = new ResourceLocation("farmers_future_delight", "textures/gui/loading/chinese_1_20_6.png");
    private final long createdAt = Minecraft.func_71386_F();
    private final int transition = FFDMenuTransitions.consume();
    private boolean positionReceived;
    private boolean closing;
    private FontRenderer latinFont;
    private final FFDLoadingPanoramaRenderer panoramaRenderer = new FFDLoadingPanoramaRenderer();

    public void func_73866_w_() {
        super.func_73866_w_();
        this.latinFont = new FontRenderer(this.field_146297_k.field_71474_y, new ResourceLocation("farmers_future_delight", "textures/gui/loading/ascii_1_20_6.png"), this.field_146297_k.func_110434_K(), false);
        this.latinFont.func_110549_a(this.field_146297_k.func_110442_L());
        this.latinFont.func_78275_b(this.field_146289_q.func_78260_a());
    }

    boolean holdUntilChunksReady() {
        if (this.closing) {
            return false;
        }
        this.positionReceived = true;
        return true;
    }

    public void func_73876_c() {
        super.func_73876_c();
        if (this.closing) {
            return;
        }
        Minecraft minecraft = Minecraft.func_71410_x();
        if (this.positionReceived && FFDDownloadTerrainScreen.isPlayerSectionReady(minecraft) || Minecraft.func_71386_F() - this.createdAt >= 30000L) {
            this.closing = true;
            minecraft.func_147108_a(null);
        }
    }

    private static boolean isPlayerSectionReady(Minecraft minecraft) {
        if (minecraft.field_71441_e == null || minecraft.field_71439_g == null) {
            return false;
        }
        BlockPos position = minecraft.field_71439_g.func_180425_c();
        if (FFDHeightHooks.isOutsideBuildHeight((World)minecraft.field_71441_e, position) || minecraft.field_71439_g.func_175149_v() || !minecraft.field_71439_g.func_70089_S()) {
            return true;
        }
        if (minecraft.field_71441_e.func_72863_F().func_186026_b(position.func_177958_n() >> 4, position.func_177952_p() >> 4) == null) {
            return false;
        }
        ViewFrustum frustum = (ViewFrustum)ObfuscationReflectionHelper.getPrivateValue(RenderGlobal.class, (Object)minecraft.field_71438_f, (String)"field_175008_n");
        if (!(frustum instanceof FFDViewFrustumAccess)) {
            return minecraft.field_71438_f.func_184384_n();
        }
        RenderChunk chunk = ((FFDViewFrustumAccess)frustum).ffd$getRenderChunk(position);
        return chunk != null && chunk.func_178571_g() != CompiledChunk.field_178502_a;
    }

    public void func_146281_b() {
        this.panoramaRenderer.close();
    }

    protected void func_73869_a(char typedChar, int keyCode) {
    }

    public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
        String text;
        Minecraft minecraft = Minecraft.func_71410_x();
        if (!FFDMenuTransitions.terrain(this.transition, this.field_146294_l, this.field_146295_m)) {
            this.panoramaRenderer.render(minecraft, this.field_146294_l, this.field_146295_m, minecraft.func_147110_a());
        }
        if (this.drawLoadingGlyphs(text = I18n.func_135052_a((String)"ffd.loading.terrain", (Object[])new Object[0]), this.field_146294_l / 2, this.field_146295_m / 2 - 50)) {
            return;
        }
        FontRenderer font = !this.field_146289_q.func_82883_a() && text.chars().allMatch(character -> character >= 32 && character <= 126) ? this.latinFont : this.field_146289_q;
        this.func_73732_a(font, text, this.field_146294_l / 2, this.field_146295_m / 2 - 50, 0xFFFFFF);
    }

    private boolean drawLoadingGlyphs(String text, int centerX, int top) {
        int textWidth = 0;
        for (int index = 0; index < text.length(); ++index) {
            int glyph = LOADING_GLYPHS.indexOf(text.charAt(index));
            if (glyph < 0) {
                return false;
            }
            textWidth += glyph == 5 ? 8 : 9;
        }
        this.field_146297_k.func_110434_K().func_110577_a(LOADING_GLYPH_TEXTURE);
        GlStateManager.func_179141_d();
        GlStateManager.func_179147_l();
        GlStateManager.func_187428_a((GlStateManager.SourceFactor)GlStateManager.SourceFactor.SRC_ALPHA, (GlStateManager.DestFactor)GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, (GlStateManager.SourceFactor)GlStateManager.SourceFactor.ONE, (GlStateManager.DestFactor)GlStateManager.DestFactor.ZERO);
        Tessellator tessellator = Tessellator.func_178181_a();
        BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
        for (int pass = 0; pass < 2; ++pass) {
            float cursor = centerX - textWidth / 2;
            int color = pass == 0 ? 63 : 255;
            for (int index = 0; index < text.length(); ++index) {
                int glyph = LOADING_GLYPHS.indexOf(text.charAt(index));
                float shadow = pass == 0 ? (glyph == 5 ? 1.0f : 0.5f) : 0.0f;
                float left = cursor + shadow;
                float upper = (float)top + shadow;
                float startU = (float)glyph / 6.0f;
                float endU = (float)(glyph + 1) / 6.0f;
                buffer.func_181662_b((double)left, (double)(upper + 8.0f), 0.0).func_187315_a((double)startU, 1.0).func_181669_b(color, color, color, 255).func_181675_d();
                buffer.func_181662_b((double)(left + 8.0f), (double)(upper + 8.0f), 0.0).func_187315_a((double)endU, 1.0).func_181669_b(color, color, color, 255).func_181675_d();
                buffer.func_181662_b((double)(left + 8.0f), (double)upper, 0.0).func_187315_a((double)endU, 0.0).func_181669_b(color, color, color, 255).func_181675_d();
                buffer.func_181662_b((double)left, (double)upper, 0.0).func_187315_a((double)startU, 0.0).func_181669_b(color, color, color, 255).func_181675_d();
                cursor += glyph == 5 ? 8.0f : 9.0f;
            }
        }
        tessellator.func_78381_a();
        GlStateManager.func_179084_k();
        return true;
    }

    public boolean func_73868_f() {
        return false;
    }
}

