package com.canoestudio.retrofuturecore.client;

import java.lang.reflect.Field;
import java.nio.IntBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.*;
import net.minecraft.client.gui.advancements.GuiScreenAdvancements;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraft.client.resources.I18n;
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
import com.canoestudio.retrofuturecore.RetroFutureCore;
import com.canoestudio.retrofuturecore.common.RFCConfig;

public final class RFCModernMenus {
    private static final RFCLoadingPanoramaRenderer RENDERER = new RFCLoadingPanoramaRenderer();
    private static final Set<String> EXCLUDED = new HashSet<>(Arrays.asList("GuiChat", "GuiSleepMP",
            "GuiScreenBook", "GuiEditSign", "GuiCommandBlock", "GuiCommandBlockMinecart", "GuiWinGame",
            "GuiDownloadTerrain", "GuiScreenWorking", "GuiMemoryError", "GuiGameOver", "GuiScreenDemo"));
    private static final Field LEFT = field("field_148152_e");
    private static final Field RIGHT = field("field_148151_d");
    private static final Field TOP = field("field_148153_b");
    private static final Field BOTTOM = field("field_148154_c");
    private static final Field VIDEO_OPTIONS = optionalField(GuiVideoSettings.class, "field_146501_h");
    private static final Field OPTION_ROWS = optionalField(GuiOptionsRowList.class, "field_148184_k");
    private static final IntBuffer SCISSOR = BufferUtils.createIntBuffer(16);
    private static boolean scissoring;
    private static boolean previousScissor;
    private static boolean rendered;
    private static boolean installed;

    private RFCModernMenus() { }

    public static void install() {
        if (installed) return;
        installed = true;
        MinecraftForge.EVENT_BUS.register(new RFCModernMenus());
        ((IReloadableResourceManager) Minecraft.getMinecraft().getResourceManager())
                .registerReloadListener(new RFCMenuPanoramas());
    }

    public static void release() {
        RENDERER.close();
        RFCMenuTransitions.release();
        rendered = false;
    }

    public static boolean supported(GuiScreen screen) {
        if (screen == null || screen instanceof net.minecraft.client.gui.inventory.GuiContainer
                || screen instanceof GuiScreenAdvancements) return false;
        String name = screen.getClass().getName();
        return name.startsWith("net.minecraft.client.gui.") && !EXCLUDED.contains(screen.getClass().getSimpleName())
                || name.equals("com.canoestudio.retrofuturecore.client.gui.RFCGuiAccessibility")
                || name.equals("com.canoestudio.retrofuturecore.client.gui.RFCGuiGameRules")
                || name.equals("com.canoestudio.retrofuturecore.client.gui.RFCGuiFriendsSettings");
    }

    public static boolean background(GuiScreen screen) {
        if (RFCConfig.modernMenuVisuals && screen.getClass() == GuiDownloadTerrain.class)
            return RFCMenuTransitions.vanillaTerrain(screen);
        if (!RFCConfig.modernMenuVisuals || !supported(screen)) return false;
        if (!rendered) {
            Minecraft mc = Minecraft.getMinecraft();
            if (mc.world == null) RENDERER.render(mc, screen.width, screen.height, mc.getFramebuffer(), false);
            else RENDERER.renderWorld(mc, screen.width, screen.height, mc.getFramebuffer());
            int top = RFCConfig.modernCreateWorldScreen && screen.getClass() == GuiCreateWorld.class ? 24 : 0;
            GlStateManager.pushMatrix();
            GlStateManager.translate(0, top, 0);
            tile("menu_background", 0, 0, screen.width, screen.height - top, 32, 32);
            GlStateManager.popMatrix();
            rendered = true;
        }
        return true;
    }

    public static boolean titleBackground(GuiScreen screen) {
        if (RFCConfig.mainMenuBackgroundBlur && !RFCConfig.modernMenuVisuals && !RFCMenuPanoramas.custom()) return false;
        Minecraft mc = Minecraft.getMinecraft();
        RENDERER.render(mc, screen.width, screen.height, mc.getFramebuffer(), false, RFCConfig.mainMenuBackgroundBlur);
        return true;
    }

    public static void blurOverlay(GuiScreen screen) {
        Minecraft mc = Minecraft.getMinecraft();
        RENDERER.renderWorld(mc, screen.width, screen.height, mc.getFramebuffer());
    }

    private static boolean modernList() {
        return RFCConfig.modernMenuVisuals && supported(Minecraft.getMinecraft().currentScreen);
    }

    public static boolean listBackground(GuiSlot list) {
        if (!modernList()) return false;
        background(Minecraft.getMinecraft().currentScreen);
        int left = value(LEFT, list), right = value(RIGHT, list);
        int top = value(TOP, list), bottom = value(BOTTOM, list);
        tile("menu_list_background", left, top, right, bottom, 32, 32);
        if (!scissoring) {
            previousScissor = GL11.glIsEnabled(GL11.GL_SCISSOR_TEST);
            SCISSOR.clear();
            GL11.glGetInteger(GL11.GL_SCISSOR_BOX, SCISSOR);
            ScaledResolution size = new ScaledResolution(Minecraft.getMinecraft());
            int scale = size.getScaleFactor();
            int x = left * scale, y = Minecraft.getMinecraft().displayHeight - bottom * scale;
            int w = (right - left) * scale, h = (bottom - top) * scale;
            if (previousScissor) {
                int endX = Math.min(x + w, SCISSOR.get(0) + SCISSOR.get(2));
                int endY = Math.min(y + h, SCISSOR.get(1) + SCISSOR.get(3));
                x = Math.max(x, SCISSOR.get(0));
                y = Math.max(y, SCISSOR.get(1));
                w = Math.max(0, endX - x);
                h = Math.max(0, endY - y);
            }
            GL11.glEnable(GL11.GL_SCISSOR_TEST);
            GL11.glScissor(x, y, Math.max(0, w), Math.max(0, h));
            scissoring = true;
        }
        return true;
    }

    public static boolean listOverlay(GuiSlot list, int start, int end, int startAlpha, int endAlpha) {
        if (!modernList()) return false;
        restoreScissor();
        int left = value(LEFT, list), right = value(RIGHT, list);
        int border = start == 0 ? end - 2 : start;
        tile(start == 0 ? "header_separator" : "footer_separator", left, border, right, border + 2, 32, 2);
        return true;
    }

    public static void listFade(Tessellator tessellator) {
        if (modernList()) {
            tessellator.getBuffer().finishDrawing();
            tessellator.getBuffer().reset();
        } else tessellator.draw();
    }

    public static void tile(String texture, int left, int top, int right, int bottom, int tileWidth, int tileHeight) {
        Minecraft mc = Minecraft.getMinecraft();
        String prefix = mc.world != null && !texture.startsWith("tab_") ? "inworld_" : "";
        mc.getTextureManager().bindTexture(new ResourceLocation(RetroFutureCore.MODID,
                "textures/gui/" + prefix + texture + ".png"));
        GlStateManager.enableTexture2D();
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.color(1, 1, 1, 1);
        BufferBuilder b = Tessellator.getInstance().getBuffer();
        b.begin(7, DefaultVertexFormats.POSITION_TEX);
        b.pos(left, bottom, 0).tex((double) left / tileWidth, (double) bottom / tileHeight).endVertex();
        b.pos(right, bottom, 0).tex((double) right / tileWidth, (double) bottom / tileHeight).endVertex();
        b.pos(right, top, 0).tex((double) right / tileWidth, (double) top / tileHeight).endVertex();
        b.pos(left, top, 0).tex((double) left / tileWidth, (double) top / tileHeight).endVertex();
        Tessellator.getInstance().draw();
        GlStateManager.disableBlend();
    }

    private static void restoreScissor() {
        if (!scissoring) return;
        GL11.glScissor(SCISSOR.get(0), SCISSOR.get(1), SCISSOR.get(2), SCISSOR.get(3));
        if (!previousScissor) GL11.glDisable(GL11.GL_SCISSOR_TEST);
        scissoring = false;
    }

    private static Field field(String name) {
        return ObfuscationReflectionHelper.findField(GuiSlot.class, name);
    }

    private static Field optionalField(Class<?> type, String name) {
        try { return ObfuscationReflectionHelper.findField(type, name); }
        catch (ReflectionHelper.UnableToFindFieldException ex) { return null; }
    }

    private static int value(Field field, GuiSlot list) {
        try { return field.getInt(list); }
        catch (IllegalAccessException ex) { throw new IllegalStateException(ex); }
    }

    public static GuiSlider blurSlider(int id, int x, int y, int width) {
        return new GuiSlider(id, x, y, width, 20, I18n.format("rfc.options.menu_blur") + ": ", "",
                0, 10, RFCClientOptions.menuBackgroundBlur(), false, true,
                slider -> RFCClientOptions.setMenuBackgroundBlur(slider.getValueInt()));
    }

    public static void drawTitle(GuiScreen screen, FontRenderer font, String text, int x, int y, int color) {
        if (RFCConfig.modernMenuVisuals && supported(screen) && !(screen instanceof GuiMainMenu) && y <= 20)
            y = 12;
        screen.drawCenteredString(font, text, x, y, color);
    }

    @SubscribeEvent(priority = EventPriority.LOW)
    public void layout(GuiScreenEvent.InitGuiEvent.Post event) {
        GuiScreen screen = event.getGui();
        if (!RFCConfig.modernMenuVisuals || !supported(screen) || screen instanceof GuiMainMenu
                || screen instanceof GuiCreateWorld) return;
        for (GuiButton button : event.getButtonList())
            if (button.getClass().getName().startsWith("net.minecraft.") && button.y == screen.height - 27)
                button.y = screen.height - 28;
        for (Class<?> type = screen.getClass(); type != GuiScreen.class && type != null; type = type.getSuperclass()) {
            for (Field field : type.getDeclaredFields()) {
                if (!GuiSlot.class.isAssignableFrom(field.getType())) continue;
                try {
                    field.setAccessible(true);
                    GuiSlot slot = (GuiSlot) field.get(screen);
                    if (slot != null && value(TOP, slot) == 32 && value(BOTTOM, slot) == screen.height - 32) {
                        TOP.setInt(slot, 33);
                        BOTTOM.setInt(slot, screen.height - 33);
                    }
                } catch (IllegalAccessException ex) { throw new IllegalStateException(ex); }
            }
        }
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void beforeDraw(GuiScreenEvent.DrawScreenEvent.Pre event) {
        restoreScissor();
        rendered = false;
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void afterDraw(GuiScreenEvent.DrawScreenEvent.Post event) {
        restoreScissor();
        rendered = false;
    }

    @SubscribeEvent
    @SuppressWarnings("unchecked")
    public void videoOptions(GuiScreenEvent.InitGuiEvent.Post event) {
        if (!RFCConfig.modernMenuVisuals || !(event.getGui() instanceof GuiVideoSettings)
                || VIDEO_OPTIONS == null || OPTION_ROWS == null) return;
        GuiScreen screen = event.getGui();
        try {
            Object list = VIDEO_OPTIONS.get(screen);
            if (!(list instanceof GuiOptionsRowList)) return;
            Object options = OPTION_ROWS.get(list);
            if (!(options instanceof java.util.List)) return;
            java.util.List<GuiOptionsRowList.Row> rows = (java.util.List<GuiOptionsRowList.Row>) options;
            rows.add(new GuiOptionsRowList.Row(blurSlider(19731, screen.width / 2 - 155, 0, 310), null));
        } catch (IllegalAccessException ex) { return; }
    }
}
