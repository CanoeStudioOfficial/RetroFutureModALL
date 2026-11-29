/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.client.renderer.BufferBuilder
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.GlStateManager$DestFactor
 *  net.minecraft.client.renderer.GlStateManager$SourceFactor
 *  net.minecraft.client.renderer.OpenGlHelper
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.client.renderer.vertex.DefaultVertexFormats
 *  net.minecraft.client.shader.Framebuffer
 *  net.minecraft.client.shader.Shader
 *  net.minecraft.client.shader.ShaderGroup
 *  net.minecraft.client.shader.ShaderUniform
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.util.glu.Project
 */
package xy177.farmersfuturedelight.client;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.client.shader.Shader;
import net.minecraft.client.shader.ShaderGroup;
import net.minecraft.client.shader.ShaderUniform;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.glu.Project;
import xy177.farmersfuturedelight.client.FFDClientOptions;
import xy177.farmersfuturedelight.client.FFDMenuPanoramas;

final class FFDLoadingPanoramaRenderer {
    private static final Logger LOGGER = LogManager.getLogger();
    private static final ResourceLocation PANORAMA_OVERLAY = FFDLoadingPanoramaRenderer.id("textures/gui/title/background/panorama_overlay.png");
    private static final ResourceLocation BLUR_SHADER = FFDLoadingPanoramaRenderer.id("shaders/post/loading_blur.json");
    private static final Field SHADER_PASSES = ObfuscationReflectionHelper.findField(ShaderGroup.class, (String)"field_148031_d");
    private ShaderGroup blurShader;
    private Framebuffer blurTarget;
    private int blurWidth = -1;
    private int blurHeight = -1;
    private boolean blurUnavailable;
    private long lastTime = -1L;
    private static float rotation;

    FFDLoadingPanoramaRenderer() {
    }

    void render(Minecraft minecraft, int width, int height, Framebuffer target) {
        this.render(minecraft, width, height, target, true);
    }

    void render(Minecraft minecraft, int width, int height, Framebuffer target, boolean darken) {
        this.render(minecraft, width, height, target, darken, true);
    }

    void render(Minecraft minecraft, int width, int height, Framebuffer target, boolean darken, boolean blur) {
        this.advanceRotation();
        GlStateManager.func_179098_w();
        GlStateManager.func_179140_f();
        GlStateManager.func_179106_n();
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GlStateManager.func_179083_b((int)0, (int)0, (int)target.field_147621_c, (int)target.field_147618_d);
        this.drawCube(minecraft, target.field_147621_c, target.field_147618_d);
        FFDLoadingPanoramaRenderer.setupGuiProjection(width, height);
        this.drawPanoramaOverlay(minecraft, width, height);
        if (blur) {
            this.applyBlur(minecraft, target);
        }
        FFDLoadingPanoramaRenderer.setupGuiProjection(width, height);
        if (darken) {
            Gui.func_73734_a((int)0, (int)0, (int)width, (int)height, (int)0x40000000);
        }
        GlStateManager.func_179141_d();
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
    }

    void close() {
        if (this.blurShader != null) {
            this.blurShader.func_148021_a();
            this.blurShader = null;
        }
        this.blurTarget = null;
        this.blurWidth = -1;
        this.blurHeight = -1;
        this.blurUnavailable = false;
    }

    void renderWorld(Minecraft minecraft, int width, int height, Framebuffer target) {
        this.applyBlur(minecraft, target);
        FFDLoadingPanoramaRenderer.setupGuiProjection(width, height);
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
    }

    private void advanceRotation() {
        long now = Minecraft.func_71386_F();
        float delta = this.lastTime < 0L ? 0.0f : (float)(now - this.lastTime) / 50.0f;
        this.lastTime = now;
        if (delta > 7.0f) {
            delta = 0.5f;
        }
        if ((rotation += delta * 0.1f) > 360.0f) {
            rotation -= 360.0f;
        }
    }

    private void drawCube(Minecraft minecraft, int framebufferWidth, int framebufferHeight) {
        Tessellator tessellator = Tessellator.func_178181_a();
        BufferBuilder buffer = tessellator.func_178180_c();
        GlStateManager.func_179128_n((int)5889);
        GlStateManager.func_179094_E();
        GlStateManager.func_179096_D();
        Project.gluPerspective((float)85.0f, (float)((float)framebufferWidth / (float)framebufferHeight), (float)0.05f, (float)10.0f);
        GlStateManager.func_179128_n((int)5888);
        GlStateManager.func_179094_E();
        GlStateManager.func_179096_D();
        GlStateManager.func_179114_b((float)180.0f, (float)1.0f, (float)0.0f, (float)0.0f);
        GlStateManager.func_179147_l();
        GlStateManager.func_179118_c();
        GlStateManager.func_179129_p();
        GlStateManager.func_179097_i();
        GlStateManager.func_179132_a((boolean)false);
        GlStateManager.func_187428_a((GlStateManager.SourceFactor)GlStateManager.SourceFactor.SRC_ALPHA, (GlStateManager.DestFactor)GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, (GlStateManager.SourceFactor)GlStateManager.SourceFactor.ONE, (GlStateManager.DestFactor)GlStateManager.DestFactor.ZERO);
        for (int sample = 0; sample < 4; ++sample) {
            GlStateManager.func_179094_E();
            float offsetX = ((float)(sample % 2) / 2.0f - 0.5f) / 256.0f;
            float offsetY = ((float)(sample / 2) / 2.0f - 0.5f) / 256.0f;
            GlStateManager.func_179109_b((float)offsetX, (float)offsetY, (float)0.0f);
            GlStateManager.func_179114_b((float)10.0f, (float)1.0f, (float)0.0f, (float)0.0f);
            GlStateManager.func_179114_b((float)(-rotation), (float)0.0f, (float)1.0f, (float)0.0f);
            int alpha = Math.round(255.0f) / (sample + 1);
            for (int face = 0; face < 6; ++face) {
                minecraft.func_110434_K().func_110577_a(FFDMenuPanoramas.face(face));
                buffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
                FFDLoadingPanoramaRenderer.addFace(buffer, face, alpha);
                tessellator.func_78381_a();
            }
            GlStateManager.func_179121_F();
            GlStateManager.func_179135_a((boolean)true, (boolean)true, (boolean)true, (boolean)false);
        }
        GlStateManager.func_179135_a((boolean)true, (boolean)true, (boolean)true, (boolean)true);
        GlStateManager.func_179128_n((int)5889);
        GlStateManager.func_179121_F();
        GlStateManager.func_179128_n((int)5888);
        GlStateManager.func_179121_F();
        GlStateManager.func_179132_a((boolean)true);
        GlStateManager.func_179089_o();
        GlStateManager.func_179126_j();
        GlStateManager.func_179141_d();
    }

    private static void addFace(BufferBuilder buffer, int face, int alpha) {
        switch (face) {
            case 0: {
                FFDLoadingPanoramaRenderer.vertex(buffer, -1.0, -1.0, 1.0, 0.0, 0.0, alpha);
                FFDLoadingPanoramaRenderer.vertex(buffer, -1.0, 1.0, 1.0, 0.0, 1.0, alpha);
                FFDLoadingPanoramaRenderer.vertex(buffer, 1.0, 1.0, 1.0, 1.0, 1.0, alpha);
                FFDLoadingPanoramaRenderer.vertex(buffer, 1.0, -1.0, 1.0, 1.0, 0.0, alpha);
                break;
            }
            case 1: {
                FFDLoadingPanoramaRenderer.vertex(buffer, 1.0, -1.0, 1.0, 0.0, 0.0, alpha);
                FFDLoadingPanoramaRenderer.vertex(buffer, 1.0, 1.0, 1.0, 0.0, 1.0, alpha);
                FFDLoadingPanoramaRenderer.vertex(buffer, 1.0, 1.0, -1.0, 1.0, 1.0, alpha);
                FFDLoadingPanoramaRenderer.vertex(buffer, 1.0, -1.0, -1.0, 1.0, 0.0, alpha);
                break;
            }
            case 2: {
                FFDLoadingPanoramaRenderer.vertex(buffer, 1.0, -1.0, -1.0, 0.0, 0.0, alpha);
                FFDLoadingPanoramaRenderer.vertex(buffer, 1.0, 1.0, -1.0, 0.0, 1.0, alpha);
                FFDLoadingPanoramaRenderer.vertex(buffer, -1.0, 1.0, -1.0, 1.0, 1.0, alpha);
                FFDLoadingPanoramaRenderer.vertex(buffer, -1.0, -1.0, -1.0, 1.0, 0.0, alpha);
                break;
            }
            case 3: {
                FFDLoadingPanoramaRenderer.vertex(buffer, -1.0, -1.0, -1.0, 0.0, 0.0, alpha);
                FFDLoadingPanoramaRenderer.vertex(buffer, -1.0, 1.0, -1.0, 0.0, 1.0, alpha);
                FFDLoadingPanoramaRenderer.vertex(buffer, -1.0, 1.0, 1.0, 1.0, 1.0, alpha);
                FFDLoadingPanoramaRenderer.vertex(buffer, -1.0, -1.0, 1.0, 1.0, 0.0, alpha);
                break;
            }
            case 4: {
                FFDLoadingPanoramaRenderer.vertex(buffer, -1.0, -1.0, -1.0, 0.0, 0.0, alpha);
                FFDLoadingPanoramaRenderer.vertex(buffer, -1.0, -1.0, 1.0, 0.0, 1.0, alpha);
                FFDLoadingPanoramaRenderer.vertex(buffer, 1.0, -1.0, 1.0, 1.0, 1.0, alpha);
                FFDLoadingPanoramaRenderer.vertex(buffer, 1.0, -1.0, -1.0, 1.0, 0.0, alpha);
                break;
            }
            default: {
                FFDLoadingPanoramaRenderer.vertex(buffer, -1.0, 1.0, 1.0, 0.0, 0.0, alpha);
                FFDLoadingPanoramaRenderer.vertex(buffer, -1.0, 1.0, -1.0, 0.0, 1.0, alpha);
                FFDLoadingPanoramaRenderer.vertex(buffer, 1.0, 1.0, -1.0, 1.0, 1.0, alpha);
                FFDLoadingPanoramaRenderer.vertex(buffer, 1.0, 1.0, 1.0, 1.0, 0.0, alpha);
            }
        }
    }

    private static void vertex(BufferBuilder buffer, double x, double y, double z, double u, double v, int alpha) {
        buffer.func_181662_b(x, y, z).func_187315_a(u, v).func_181669_b(255, 255, 255, alpha).func_181675_d();
    }

    private void drawPanoramaOverlay(Minecraft minecraft, int width, int height) {
        GlStateManager.func_179147_l();
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        minecraft.func_110434_K().func_110577_a(PANORAMA_OVERLAY);
        Gui.func_152125_a((int)0, (int)0, (float)0.0f, (float)0.0f, (int)16, (int)128, (int)width, (int)height, (float)16.0f, (float)128.0f);
        GlStateManager.func_179084_k();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void applyBlur(Minecraft minecraft, Framebuffer target) {
        int radius = FFDClientOptions.menuBackgroundBlur();
        if (radius == 0) {
            return;
        }
        if (this.blurUnavailable || !OpenGlHelper.func_148822_b() || !OpenGlHelper.func_153193_b()) {
            return;
        }
        int previousFilter = target.field_147623_j;
        GlStateManager.func_179144_i((int)target.field_147617_g);
        int previousWrapS = GL11.glGetTexParameteri((int)3553, (int)10242);
        int previousWrapT = GL11.glGetTexParameteri((int)3553, (int)10243);
        GlStateManager.func_179144_i((int)0);
        try {
            if (this.blurShader == null || this.blurTarget != target) {
                if (this.blurShader != null) {
                    this.blurShader.func_148021_a();
                }
                this.blurTarget = target;
                this.blurShader = new ShaderGroup(minecraft.func_110434_K(), minecraft.func_110442_L(), target, BLUR_SHADER);
                this.blurWidth = -1;
                this.blurHeight = -1;
            }
            if (this.blurWidth != target.field_147621_c || this.blurHeight != target.field_147618_d) {
                this.blurWidth = target.field_147621_c;
                this.blurHeight = target.field_147618_d;
                this.blurShader.func_148026_a(this.blurWidth, this.blurHeight);
                FFDLoadingPanoramaRenderer.configureBlurFramebuffer(this.blurShader.func_177066_a("swap"));
            }
            FFDLoadingPanoramaRenderer.configureBlurFramebuffer(target);
            List passes = (List)SHADER_PASSES.get(this.blurShader);
            for (Shader shader : passes) {
                ShaderUniform uniform = shader.func_148043_c().func_147991_a("Radius");
                if (uniform == null) continue;
                uniform.func_148090_a((float)radius);
            }
            this.blurShader.func_148018_a(0.0f);
        }
        catch (IOException | IllegalAccessException | RuntimeException exception) {
            LOGGER.warn("Unable to initialize the modern loading-screen blur", (Throwable)exception);
            this.close();
            this.blurUnavailable = true;
        }
        finally {
            target.func_147607_a(previousFilter);
            GlStateManager.func_179144_i((int)target.field_147617_g);
            GlStateManager.func_187421_b((int)3553, (int)10242, (int)previousWrapS);
            GlStateManager.func_187421_b((int)3553, (int)10243, (int)previousWrapT);
            GlStateManager.func_179144_i((int)0);
            target.func_147610_a(false);
            GlStateManager.func_179083_b((int)0, (int)0, (int)target.field_147621_c, (int)target.field_147618_d);
        }
    }

    private static void configureBlurFramebuffer(Framebuffer framebuffer) {
        framebuffer.func_147607_a(9729);
        GlStateManager.func_179144_i((int)framebuffer.field_147617_g);
        GlStateManager.func_187421_b((int)3553, (int)10242, (int)33071);
        GlStateManager.func_187421_b((int)3553, (int)10243, (int)33071);
        GlStateManager.func_179144_i((int)0);
    }

    private static void setupGuiProjection(int width, int height) {
        GlStateManager.func_179128_n((int)5889);
        GlStateManager.func_179096_D();
        GlStateManager.func_179130_a((double)0.0, (double)width, (double)height, (double)0.0, (double)1000.0, (double)3000.0);
        GlStateManager.func_179128_n((int)5888);
        GlStateManager.func_179096_D();
        GlStateManager.func_179109_b((float)0.0f, (float)0.0f, (float)-2000.0f);
    }

    private static ResourceLocation id(String path) {
        return new ResourceLocation("farmers_future_delight", path);
    }
}

