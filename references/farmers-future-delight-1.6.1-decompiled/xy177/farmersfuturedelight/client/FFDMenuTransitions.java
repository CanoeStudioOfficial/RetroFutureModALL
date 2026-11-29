/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.gui.GuiWinGame
 *  net.minecraft.client.renderer.BufferBuilder
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.OpenGlHelper
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.client.renderer.texture.TextureAtlasSprite
 *  net.minecraft.client.renderer.texture.TextureMap
 *  net.minecraft.client.renderer.vertex.DefaultVertexFormats
 *  net.minecraft.client.shader.ShaderManager
 *  net.minecraft.network.play.server.SPacketRespawn
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 *  org.apache.logging.log4j.LogManager
 *  org.lwjgl.opengl.GL11
 */
package xy177.farmersfuturedelight.client;

import java.io.IOException;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiWinGame;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.shader.ShaderManager;
import net.minecraft.network.play.server.SPacketRespawn;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import org.apache.logging.log4j.LogManager;
import org.lwjgl.opengl.GL11;
import xy177.farmersfuturedelight.client.FFDLoadingPanoramaRenderer;
import xy177.farmersfuturedelight.client.FFDModernMenus;
import xy177.farmersfuturedelight.common.FFDConfig;

public final class FFDMenuTransitions {
    private static final ResourceLocation SKY = FFDMenuTransitions.resource("textures/environment/end_sky.png");
    private static final ResourceLocation PORTAL = FFDMenuTransitions.resource("textures/entity/end_portal/end_portal.png");
    private static final FFDLoadingPanoramaRenderer BACKGROUND = new FFDLoadingPanoramaRenderer();
    private static ShaderManager shader;
    private static boolean shaderUnavailable;
    private static int pending;
    private static final Map<GuiScreen, Integer> REASONS;

    private FFDMenuTransitions() {
    }

    public static void changeDimension(SPacketRespawn packet) {
        Minecraft mc = Minecraft.func_71410_x();
        int target = packet.func_149082_c();
        if (mc.field_71441_e == null || mc.field_71439_g == null || !mc.field_71439_g.func_70089_S() || mc.field_71441_e.field_73011_w.getDimension() == target) {
            pending = 0;
            return;
        }
        int source = mc.field_71441_e.field_73011_w.getDimension();
        pending = source == -1 || target == -1 ? 1 : (source == 1 || target == 1 ? 2 : 0);
    }

    static int consume() {
        int result = pending;
        pending = 0;
        return result;
    }

    static boolean vanillaTerrain(GuiScreen screen) {
        int reason = REASONS.computeIfAbsent(screen, key -> FFDMenuTransitions.consume());
        if (!FFDMenuTransitions.terrain(reason, screen.field_146294_l, screen.field_146295_m)) {
            Minecraft mc = Minecraft.func_71410_x();
            BACKGROUND.render(mc, screen.field_146294_l, screen.field_146295_m, mc.func_147110_a(), false);
            FFDModernMenus.tile("menu_background", 0, 0, screen.field_146294_l, screen.field_146295_m, 32, 32);
        }
        return true;
    }

    public static void release() {
        BACKGROUND.close();
        if (shader != null) {
            shader.func_147988_a();
            shader = null;
        }
        shaderUnavailable = false;
    }

    public static boolean credits(GuiWinGame screen) {
        if (!FFDConfig.modernMenuVisuals) {
            return false;
        }
        boolean poem = (Boolean)ObfuscationReflectionHelper.getPrivateValue(GuiWinGame.class, (Object)screen, (String)"field_193980_h");
        Minecraft mc = Minecraft.func_71410_x();
        if (poem) {
            FFDMenuTransitions.endPortal(screen.field_146294_l, screen.field_146295_m);
        } else {
            if (mc.field_71441_e == null) {
                BACKGROUND.render(mc, screen.field_146294_l, screen.field_146295_m, mc.func_147110_a(), false);
            } else {
                BACKGROUND.renderWorld(mc, screen.field_146294_l, screen.field_146295_m, mc.func_147110_a());
            }
            FFDModernMenus.tile("menu_background", 0, 0, screen.field_146294_l, screen.field_146295_m, 32, 32);
        }
        return true;
    }

    public static ResourceLocation vignette(ResourceLocation original) {
        return FFDConfig.modernMenuVisuals && original.toString().equals("minecraft:textures/misc/vignette.png") ? FFDMenuTransitions.resource("textures/misc/credits_vignette.png") : original;
    }

    static boolean terrain(int reason, int width, int height) {
        if (!FFDConfig.modernMenuVisuals || reason == 0) {
            return false;
        }
        if (reason == 2) {
            FFDMenuTransitions.endPortal(width, height);
        } else {
            Minecraft mc = Minecraft.func_71410_x();
            TextureAtlasSprite portal = mc.func_147117_R().func_110572_b("minecraft:blocks/portal");
            mc.func_110434_K().func_110577_a(TextureMap.field_110575_b);
            GlStateManager.func_179098_w();
            GlStateManager.func_179084_k();
            GlStateManager.func_179118_c();
            GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
            GlStateManager.func_179140_f();
            FFDMenuTransitions.quad(width, height, portal.func_94209_e(), portal.func_94206_g(), portal.func_94212_f(), portal.func_94210_h());
            GlStateManager.func_179141_d();
        }
        return true;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void endPortal(int width, int height) {
        Minecraft mc = Minecraft.func_71410_x();
        GlStateManager.func_179098_w();
        GlStateManager.func_179140_f();
        GlStateManager.func_179084_k();
        GlStateManager.func_179118_c();
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        if (!shaderUnavailable && OpenGlHelper.func_153193_b()) {
            try {
                if (shader == null) {
                    shader = new ShaderManager(mc.func_110442_L(), "farmers_future_delight:menu_end_portal");
                }
                mc.func_110434_K().func_110577_a(SKY);
                shader.func_147992_a("Sky", (Object)mc.func_110434_K().func_110581_b(SKY).func_110552_b());
                mc.func_110434_K().func_110577_a(PORTAL);
                shader.func_147992_a("Portal", (Object)mc.func_110434_K().func_110581_b(PORTAL).func_110552_b());
                shader.func_147984_b("Size").func_148087_a((float)width, (float)height);
                shader.func_147984_b("GameTime").func_148090_a((float)(Minecraft.func_71386_F() % 1200000L) / 1200000.0f);
                GlStateManager.func_179138_g((int)OpenGlHelper.field_77476_b);
                boolean secondTexture = GL11.glIsEnabled((int)3553);
                GlStateManager.func_179138_g((int)OpenGlHelper.field_77478_a);
                try {
                    shader.func_147995_c();
                    FFDMenuTransitions.quad(width, height, 0.0, 0.0, 1.0, 1.0);
                }
                finally {
                    shader.func_147993_b();
                    GlStateManager.func_179138_g((int)OpenGlHelper.field_77476_b);
                    if (!secondTexture) {
                        GlStateManager.func_179090_x();
                    }
                    GlStateManager.func_179138_g((int)OpenGlHelper.field_77478_a);
                }
                GlStateManager.func_179141_d();
                return;
            }
            catch (IOException | RuntimeException ex) {
                shaderUnavailable = true;
                if (shader != null) {
                    shader.func_147988_a();
                    shader = null;
                }
                LogManager.getLogger().warn("Unable to initialize end-portal menu shader", (Throwable)ex);
            }
        }
        mc.func_110434_K().func_110577_a(SKY);
        Gui.func_146110_a((int)0, (int)0, (float)0.0f, (float)0.0f, (int)width, (int)height, (float)64.0f, (float)64.0f);
        GlStateManager.func_179141_d();
    }

    private static void quad(int width, int height, double u0, double v0, double u1, double v1) {
        BufferBuilder b = Tessellator.func_178181_a().func_178180_c();
        b.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        b.func_181662_b(0.0, (double)height, 0.0).func_187315_a(u0, v1).func_181675_d();
        b.func_181662_b((double)width, (double)height, 0.0).func_187315_a(u1, v1).func_181675_d();
        b.func_181662_b((double)width, 0.0, 0.0).func_187315_a(u1, v0).func_181675_d();
        b.func_181662_b(0.0, 0.0, 0.0).func_187315_a(u0, v0).func_181675_d();
        Tessellator.func_178181_a().func_78381_a();
    }

    private static ResourceLocation resource(String path) {
        return new ResourceLocation("farmers_future_delight", path);
    }

    static {
        REASONS = new WeakHashMap<GuiScreen, Integer>();
    }
}

