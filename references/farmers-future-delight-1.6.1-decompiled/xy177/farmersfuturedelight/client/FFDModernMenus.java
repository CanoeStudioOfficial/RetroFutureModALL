/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.FontRenderer
 *  net.minecraft.client.gui.GuiButton
 *  net.minecraft.client.gui.GuiCreateWorld
 *  net.minecraft.client.gui.GuiDownloadTerrain
 *  net.minecraft.client.gui.GuiMainMenu
 *  net.minecraft.client.gui.GuiOptionsRowList
 *  net.minecraft.client.gui.GuiOptionsRowList$Row
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.gui.GuiSlot
 *  net.minecraft.client.gui.GuiVideoSettings
 *  net.minecraft.client.gui.ScaledResolution
 *  net.minecraft.client.gui.advancements.GuiScreenAdvancements
 *  net.minecraft.client.gui.inventory.GuiContainer
 *  net.minecraft.client.renderer.BufferBuilder
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.client.renderer.vertex.DefaultVertexFormats
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.client.resources.IReloadableResourceManager
 *  net.minecraft.client.resources.IResourceManagerReloadListener
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.client.event.GuiScreenEvent$DrawScreenEvent$Post
 *  net.minecraftforge.client.event.GuiScreenEvent$DrawScreenEvent$Pre
 *  net.minecraftforge.client.event.GuiScreenEvent$InitGuiEvent$Post
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.fml.client.config.GuiSlider
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.relauncher.ReflectionHelper$UnableToFindFieldException
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 */
package xy177.farmersfuturedelight.client;

import java.lang.reflect.Field;
import java.nio.IntBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiCreateWorld;
import net.minecraft.client.gui.GuiDownloadTerrain;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.client.gui.GuiOptionsRowList;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiSlot;
import net.minecraft.client.gui.GuiVideoSettings;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.advancements.GuiScreenAdvancements;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.client.config.GuiSlider;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import xy177.farmersfuturedelight.client.FFDClientOptions;
import xy177.farmersfuturedelight.client.FFDLoadingPanoramaRenderer;
import xy177.farmersfuturedelight.client.FFDMenuPanoramas;
import xy177.farmersfuturedelight.client.FFDMenuTransitions;
import xy177.farmersfuturedelight.common.FFDConfig;

public final class FFDModernMenus {
    private static final FFDLoadingPanoramaRenderer RENDERER = new FFDLoadingPanoramaRenderer();
    private static final Set<String> EXCLUDED = new HashSet<String>(Arrays.asList("GuiChat", "GuiSleepMP", "GuiScreenBook", "GuiEditSign", "GuiCommandBlock", "GuiCommandBlockMinecart", "GuiWinGame", "GuiDownloadTerrain", "GuiScreenWorking", "GuiMemoryError", "GuiGameOver", "GuiScreenDemo"));
    private static final Field LEFT = FFDModernMenus.field("field_148152_e");
    private static final Field RIGHT = FFDModernMenus.field("field_148151_d");
    private static final Field TOP = FFDModernMenus.field("field_148153_b");
    private static final Field BOTTOM = FFDModernMenus.field("field_148154_c");
    private static final Field VIDEO_OPTIONS = FFDModernMenus.optionalField(GuiVideoSettings.class, "field_146501_h");
    private static final Field OPTION_ROWS = FFDModernMenus.optionalField(GuiOptionsRowList.class, "field_148184_k");
    private static final IntBuffer SCISSOR = BufferUtils.createIntBuffer((int)16);
    private static boolean scissoring;
    private static boolean previousScissor;
    private static boolean rendered;
    private static boolean installed;

    private FFDModernMenus() {
    }

    public static void install() {
        if (installed) {
            return;
        }
        installed = true;
        MinecraftForge.EVENT_BUS.register((Object)new FFDModernMenus());
        ((IReloadableResourceManager)Minecraft.func_71410_x().func_110442_L()).func_110542_a((IResourceManagerReloadListener)new FFDMenuPanoramas());
    }

    public static void release() {
        RENDERER.close();
        FFDMenuTransitions.release();
        rendered = false;
    }

    public static boolean supported(GuiScreen screen) {
        if (screen == null || screen instanceof GuiContainer || screen instanceof GuiScreenAdvancements) {
            return false;
        }
        String name = screen.getClass().getName();
        return name.startsWith("net.minecraft.client.gui.") && !EXCLUDED.contains(screen.getClass().getSimpleName()) || name.equals("xy177.farmersfuturedelight.client.gui.FFDGuiAccessibility") || name.equals("xy177.farmersfuturedelight.client.gui.FFDGuiGameRules") || name.equals("xy177.farmersfuturedelight.client.gui.FFDGuiFriendsSettings");
    }

    public static boolean background(GuiScreen screen) {
        if (FFDConfig.modernMenuVisuals && screen.getClass() == GuiDownloadTerrain.class) {
            return FFDMenuTransitions.vanillaTerrain(screen);
        }
        if (!FFDConfig.modernMenuVisuals || !FFDModernMenus.supported(screen)) {
            return false;
        }
        if (!rendered) {
            Minecraft mc = Minecraft.func_71410_x();
            if (mc.field_71441_e == null) {
                RENDERER.render(mc, screen.field_146294_l, screen.field_146295_m, mc.func_147110_a(), false);
            } else {
                RENDERER.renderWorld(mc, screen.field_146294_l, screen.field_146295_m, mc.func_147110_a());
            }
            int top = FFDConfig.modernCreateWorldScreen && screen.getClass() == GuiCreateWorld.class ? 24 : 0;
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)0.0f, (float)top, (float)0.0f);
            FFDModernMenus.tile("menu_background", 0, 0, screen.field_146294_l, screen.field_146295_m - top, 32, 32);
            GlStateManager.func_179121_F();
            rendered = true;
        }
        return true;
    }

    public static boolean titleBackground(GuiScreen screen) {
        if (FFDConfig.mainMenuBackgroundBlur && !FFDConfig.modernMenuVisuals && !FFDMenuPanoramas.custom()) {
            return false;
        }
        Minecraft mc = Minecraft.func_71410_x();
        RENDERER.render(mc, screen.field_146294_l, screen.field_146295_m, mc.func_147110_a(), false, FFDConfig.mainMenuBackgroundBlur);
        return true;
    }

    public static void blurOverlay(GuiScreen screen) {
        Minecraft mc = Minecraft.func_71410_x();
        RENDERER.renderWorld(mc, screen.field_146294_l, screen.field_146295_m, mc.func_147110_a());
    }

    private static boolean modernList() {
        return FFDConfig.modernMenuVisuals && FFDModernMenus.supported(Minecraft.func_71410_x().field_71462_r);
    }

    public static boolean listBackground(GuiSlot list) {
        if (!FFDModernMenus.modernList()) {
            return false;
        }
        FFDModernMenus.background(Minecraft.func_71410_x().field_71462_r);
        int left = FFDModernMenus.value(LEFT, list);
        int right = FFDModernMenus.value(RIGHT, list);
        int top = FFDModernMenus.value(TOP, list);
        int bottom = FFDModernMenus.value(BOTTOM, list);
        FFDModernMenus.tile("menu_list_background", left, top, right, bottom, 32, 32);
        if (!scissoring) {
            previousScissor = GL11.glIsEnabled((int)3089);
            SCISSOR.clear();
            GL11.glGetInteger((int)3088, (IntBuffer)SCISSOR);
            ScaledResolution size = new ScaledResolution(Minecraft.func_71410_x());
            int scale = size.func_78325_e();
            int x = left * scale;
            int y = Minecraft.func_71410_x().field_71440_d - bottom * scale;
            int w = (right - left) * scale;
            int h = (bottom - top) * scale;
            if (previousScissor) {
                int endX = Math.min(x + w, SCISSOR.get(0) + SCISSOR.get(2));
                int endY = Math.min(y + h, SCISSOR.get(1) + SCISSOR.get(3));
                x = Math.max(x, SCISSOR.get(0));
                y = Math.max(y, SCISSOR.get(1));
                w = Math.max(0, endX - x);
                h = Math.max(0, endY - y);
            }
            GL11.glEnable((int)3089);
            GL11.glScissor((int)x, (int)y, (int)Math.max(0, w), (int)Math.max(0, h));
            scissoring = true;
        }
        return true;
    }

    public static boolean listOverlay(GuiSlot list, int start, int end, int startAlpha, int endAlpha) {
        if (!FFDModernMenus.modernList()) {
            return false;
        }
        FFDModernMenus.restoreScissor();
        int left = FFDModernMenus.value(LEFT, list);
        int right = FFDModernMenus.value(RIGHT, list);
        int border = start == 0 ? end - 2 : start;
        FFDModernMenus.tile(start == 0 ? "header_separator" : "footer_separator", left, border, right, border + 2, 32, 2);
        return true;
    }

    public static void listFade(Tessellator tessellator) {
        if (FFDModernMenus.modernList()) {
            tessellator.func_178180_c().func_178977_d();
            tessellator.func_178180_c().func_178965_a();
        } else {
            tessellator.func_78381_a();
        }
    }

    public static void tile(String texture, int left, int top, int right, int bottom, int tileWidth, int tileHeight) {
        Minecraft mc = Minecraft.func_71410_x();
        String prefix = mc.field_71441_e != null && !texture.startsWith("tab_") ? "inworld_" : "";
        mc.func_110434_K().func_110577_a(new ResourceLocation("farmers_future_delight", "textures/gui/" + prefix + texture + ".png"));
        GlStateManager.func_179098_w();
        GlStateManager.func_179147_l();
        GlStateManager.func_179120_a((int)770, (int)771, (int)1, (int)0);
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        BufferBuilder b = Tessellator.func_178181_a().func_178180_c();
        b.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        b.func_181662_b((double)left, (double)bottom, 0.0).func_187315_a((double)left / (double)tileWidth, (double)bottom / (double)tileHeight).func_181675_d();
        b.func_181662_b((double)right, (double)bottom, 0.0).func_187315_a((double)right / (double)tileWidth, (double)bottom / (double)tileHeight).func_181675_d();
        b.func_181662_b((double)right, (double)top, 0.0).func_187315_a((double)right / (double)tileWidth, (double)top / (double)tileHeight).func_181675_d();
        b.func_181662_b((double)left, (double)top, 0.0).func_187315_a((double)left / (double)tileWidth, (double)top / (double)tileHeight).func_181675_d();
        Tessellator.func_178181_a().func_78381_a();
        GlStateManager.func_179084_k();
    }

    private static void restoreScissor() {
        if (!scissoring) {
            return;
        }
        GL11.glScissor((int)SCISSOR.get(0), (int)SCISSOR.get(1), (int)SCISSOR.get(2), (int)SCISSOR.get(3));
        if (!previousScissor) {
            GL11.glDisable((int)3089);
        }
        scissoring = false;
    }

    private static Field field(String name) {
        return ObfuscationReflectionHelper.findField(GuiSlot.class, (String)name);
    }

    private static Field optionalField(Class<?> type, String name) {
        try {
            return ObfuscationReflectionHelper.findField(type, (String)name);
        }
        catch (ReflectionHelper.UnableToFindFieldException ex) {
            return null;
        }
    }

    private static int value(Field field, GuiSlot list) {
        try {
            return field.getInt(list);
        }
        catch (IllegalAccessException ex) {
            throw new IllegalStateException(ex);
        }
    }

    public static GuiSlider blurSlider(int id, int x, int y, int width) {
        return new GuiSlider(id, x, y, width, 20, I18n.func_135052_a((String)"ffd.options.menu_blur", (Object[])new Object[0]) + ": ", "", 0.0, 10.0, (double)FFDClientOptions.menuBackgroundBlur(), false, true, slider -> FFDClientOptions.setMenuBackgroundBlur(slider.getValueInt()));
    }

    public static void drawTitle(GuiScreen screen, FontRenderer font, String text, int x, int y, int color) {
        if (FFDConfig.modernMenuVisuals && FFDModernMenus.supported(screen) && !(screen instanceof GuiMainMenu) && y <= 20) {
            y = 12;
        }
        screen.func_73732_a(font, text, x, y, color);
    }

    @SubscribeEvent(priority=EventPriority.LOW)
    public void layout(GuiScreenEvent.InitGuiEvent.Post event) {
        GuiScreen screen = event.getGui();
        if (!FFDConfig.modernMenuVisuals || !FFDModernMenus.supported(screen) || screen instanceof GuiMainMenu || screen instanceof GuiCreateWorld) {
            return;
        }
        for (GuiButton button : event.getButtonList()) {
            if (!button.getClass().getName().startsWith("net.minecraft.") || button.field_146129_i != screen.field_146295_m - 27) continue;
            button.field_146129_i = screen.field_146295_m - 28;
        }
        for (Class<?> type = screen.getClass(); type != GuiScreen.class && type != null; type = type.getSuperclass()) {
            for (Field field : type.getDeclaredFields()) {
                if (!GuiSlot.class.isAssignableFrom(field.getType())) continue;
                try {
                    field.setAccessible(true);
                    GuiSlot slot = (GuiSlot)field.get(screen);
                    if (slot == null || FFDModernMenus.value(TOP, slot) != 32 || FFDModernMenus.value(BOTTOM, slot) != screen.field_146295_m - 32) continue;
                    TOP.setInt(slot, 33);
                    BOTTOM.setInt(slot, screen.field_146295_m - 33);
                }
                catch (IllegalAccessException ex) {
                    throw new IllegalStateException(ex);
                }
            }
        }
    }

    @SubscribeEvent(priority=EventPriority.HIGHEST)
    public void beforeDraw(GuiScreenEvent.DrawScreenEvent.Pre event) {
        FFDModernMenus.restoreScissor();
        rendered = false;
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public void afterDraw(GuiScreenEvent.DrawScreenEvent.Post event) {
        FFDModernMenus.restoreScissor();
        rendered = false;
    }

    @SubscribeEvent
    public void videoOptions(GuiScreenEvent.InitGuiEvent.Post event) {
        if (!FFDConfig.modernMenuVisuals || !(event.getGui() instanceof GuiVideoSettings) || VIDEO_OPTIONS == null || OPTION_ROWS == null) {
            return;
        }
        GuiScreen screen = event.getGui();
        try {
            Object list = VIDEO_OPTIONS.get(screen);
            if (!(list instanceof GuiOptionsRowList)) {
                return;
            }
            Object options = OPTION_ROWS.get(list);
            if (!(options instanceof List)) {
                return;
            }
            List rows = (List)options;
            rows.add(new GuiOptionsRowList.Row((GuiButton)FFDModernMenus.blurSlider(19731, screen.field_146294_l / 2 - 155, 0, 310), null));
        }
        catch (IllegalAccessException ex) {
            return;
        }
    }
}

