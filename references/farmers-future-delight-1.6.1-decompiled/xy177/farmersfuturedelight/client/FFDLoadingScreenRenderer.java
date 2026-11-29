/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.LoadingScreenRenderer
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.ScaledResolution
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.OpenGlHelper
 *  net.minecraft.client.shader.Framebuffer
 *  net.minecraft.server.integrated.IntegratedServer
 *  net.minecraft.util.math.MathHelper
 *  net.minecraftforge.fml.client.FMLClientHandler
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 */
package xy177.farmersfuturedelight.client;

import java.io.IOException;
import net.minecraft.client.LoadingScreenRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import xy177.farmersfuturedelight.client.FFDLoadingPanoramaRenderer;
import xy177.farmersfuturedelight.client.FFDLoadingProgress;

public final class FFDLoadingScreenRenderer
extends LoadingScreenRenderer {
    private final Minecraft minecraft;
    private final Framebuffer framebuffer;
    private final FFDLoadingPanoramaRenderer panoramaRenderer = new FFDLoadingPanoramaRenderer();
    private long lastDrawTime;
    private int lastProgress;

    public FFDLoadingScreenRenderer(Minecraft minecraft) {
        super(minecraft);
        this.minecraft = minecraft;
        this.framebuffer = (Framebuffer)ObfuscationReflectionHelper.getPrivateValue(LoadingScreenRenderer.class, (Object)((Object)this), (String)"field_146588_g");
        this.framebuffer.func_147607_a(9728);
    }

    public static void beginWorldLoad() {
        FFDLoadingProgress.begin();
    }

    public static void endWorldLoad() {
        FFDLoadingProgress.end();
    }

    public void close() {
        this.panoramaRenderer.close();
        this.framebuffer.func_147608_a();
    }

    public void finish() {
        this.lastDrawTime = 0L;
        this.func_73718_a(-1);
    }

    public void renderWhileWaiting(long millis) throws InterruptedException {
        long until = Minecraft.func_71386_F() + millis;
        while (Minecraft.func_71386_F() < until) {
            this.func_73718_a(-1);
            Thread.sleep(Math.min(16L, Math.max(1L, until - Minecraft.func_71386_F())));
        }
    }

    public void func_73721_b(String message) {
        this.func_73718_a(-1);
    }

    public void func_73720_a(String message) {
        this.func_73718_a(-1);
    }

    public void func_73719_c(String message) {
        this.lastDrawTime = 0L;
        this.func_73718_a(-1);
    }

    public void func_73718_a(int suppliedProgress) {
        long now = Minecraft.func_71386_F();
        if (now - this.lastDrawTime < 16L) {
            return;
        }
        this.lastDrawTime = now;
        int progress = suppliedProgress;
        IntegratedServer server = this.minecraft.func_71401_C();
        if (server != null && server.field_71302_d != null) {
            progress = server.field_71303_e;
        }
        if (server != null && server.func_71200_ad()) {
            progress = 100;
        }
        this.lastProgress = Math.max(this.lastProgress, MathHelper.func_76125_a((int)progress, (int)0, (int)100));
        this.render(this.lastProgress);
    }

    private void render(int progress) {
        boolean forgeHandled;
        ScaledResolution resolution = new ScaledResolution(this.minecraft);
        int scale = resolution.func_78325_e();
        int width = resolution.func_78326_a();
        int height = resolution.func_78328_b();
        if (this.framebuffer.field_147621_c != this.minecraft.field_71443_c || this.framebuffer.field_147618_d != this.minecraft.field_71440_d) {
            this.framebuffer.func_147613_a(this.minecraft.field_71443_c, this.minecraft.field_71440_d);
        }
        if (OpenGlHelper.func_148822_b()) {
            this.framebuffer.func_147614_f();
        } else {
            GlStateManager.func_179086_m((int)256);
        }
        this.framebuffer.func_147610_a(false);
        GlStateManager.func_179128_n((int)5889);
        GlStateManager.func_179096_D();
        GlStateManager.func_179130_a((double)0.0, (double)resolution.func_78327_c(), (double)resolution.func_78324_d(), (double)0.0, (double)100.0, (double)300.0);
        GlStateManager.func_179128_n((int)5888);
        GlStateManager.func_179096_D();
        GlStateManager.func_179109_b((float)0.0f, (float)0.0f, (float)-200.0f);
        if (!OpenGlHelper.func_148822_b()) {
            GlStateManager.func_179086_m((int)16640);
        }
        try {
            forgeHandled = FMLClientHandler.instance().handleLoadingScreen(resolution);
        }
        catch (IOException failure) {
            throw new RuntimeException(failure);
        }
        if (!forgeHandled) {
            this.panoramaRenderer.render(this.minecraft, width, height, this.framebuffer);
            int centerX = width / 2;
            int centerY = height / 2;
            GlStateManager.func_179090_x();
            FFDLoadingProgress.draw(centerX, centerY, progress);
            GlStateManager.func_179098_w();
            String percent = MathHelper.func_76125_a((int)progress, (int)0, (int)100) + "%";
            int percentY = centerY - FFDLoadingProgress.textOffset(this.minecraft.field_71466_p.field_78288_b);
            this.minecraft.field_71466_p.func_175063_a(percent, (float)(width - this.minecraft.field_71466_p.func_78256_a(percent)) / 2.0f, (float)percentY, 0xFFFFFF);
        }
        this.framebuffer.func_147609_e();
        if (OpenGlHelper.func_148822_b()) {
            this.framebuffer.func_147615_c(width * scale, height * scale);
        }
        this.minecraft.func_175601_h();
        Thread.yield();
    }

    public void func_146586_a() {
    }
}

