/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.FontRenderer
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.client.gui.GuiButton
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.client.resources.IReloadableResourceManager
 *  net.minecraft.client.resources.IResourceManagerReloadListener
 *  net.minecraft.util.ResourceLocation
 *  org.lwjgl.opengl.GL11
 */
package xy177.farmersfuturedelight.client.friends;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;
import xy177.farmersfuturedelight.client.friends.FFDFriendsFont;

public final class FFDFriendsWidgets {
    private static FFDFriendsFont font;

    private FFDFriendsWidgets() {
    }

    public static FontRenderer font() {
        Minecraft mc = Minecraft.func_71410_x();
        if (font == null) {
            font = new FFDFriendsFont(mc);
            ((IReloadableResourceManager)mc.func_110442_L()).func_110542_a((IResourceManagerReloadListener)font);
        }
        font.func_78264_a(mc.field_71474_y.field_151455_aw);
        font.func_78275_b(mc.field_71466_p.func_78260_a());
        return font;
    }

    public static String text(String key, Object ... args) {
        return I18n.func_135052_a((String)("ffd.friends.vanilla." + key), (Object[])args).replace("\\n", "\n");
    }

    public static ResourceLocation texture(String key) {
        return new ResourceLocation("farmers_future_delight", "textures/gui/friends/" + key + ".png");
    }

    public static void sprite(String key, int x, int y, int w, int h, int sourceW, int sourceH) {
        Minecraft.func_71410_x().func_110434_K().func_110577_a(FFDFriendsWidgets.texture(key));
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GlStateManager.func_179147_l();
        GlStateManager.func_179120_a((int)770, (int)771, (int)1, (int)0);
        Gui.func_152125_a((int)x, (int)y, (float)0.0f, (float)0.0f, (int)sourceW, (int)sourceH, (int)w, (int)h, (float)sourceW, (float)sourceH);
    }

    public static void panel(String key, int x, int y, int width, int height, int sourceWidth, int sourceHeight, int border) {
        FFDFriendsWidgets.panel(key, x, y, width, height, sourceWidth, sourceHeight, border, false);
    }

    private static void panel(String key, int x, int y, int width, int height, int sourceWidth, int sourceHeight, int border, boolean stretch) {
        Minecraft.func_71410_x().func_110434_K().func_110577_a(FFDFriendsWidgets.texture(key));
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GlStateManager.func_179147_l();
        GlStateManager.func_179120_a((int)770, (int)771, (int)1, (int)0);
        int[] dx = new int[]{x, x + border, x + width - border, x + width};
        int[] dy = new int[]{y, y + border, y + height - border, y + height};
        int[] sx = new int[]{0, border, sourceWidth - border, sourceWidth};
        int[] sy = new int[]{0, border, sourceHeight - border, sourceHeight};
        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 3; ++col) {
                int tw = sx[col + 1] - sx[col];
                int th = sy[row + 1] - sy[row];
                if (stretch) {
                    Gui.func_152125_a((int)dx[col], (int)dy[row], (float)sx[col], (float)sy[row], (int)tw, (int)th, (int)(dx[col + 1] - dx[col]), (int)(dy[row + 1] - dy[row]), (float)sourceWidth, (float)sourceHeight);
                    continue;
                }
                for (int py = dy[row]; py < dy[row + 1]; py += th) {
                    for (int px = dx[col]; px < dx[col + 1]; px += tw) {
                        int w = Math.min(tw, dx[col + 1] - px);
                        int h = Math.min(th, dy[row + 1] - py);
                        Gui.func_152125_a((int)px, (int)py, (float)sx[col], (float)sy[row], (int)w, (int)h, (int)w, (int)h, (float)sourceWidth, (float)sourceHeight);
                    }
                }
            }
        }
    }

    public static void tooltip(GuiScreen screen, String message, int mouseX, int mouseY, GuiButton button) {
        FFDFriendsWidgets.tooltip(screen, message, mouseX, mouseY, button.field_146129_i, button.field_146121_g);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void tooltip(GuiScreen screen, String message, int mouseX, int mouseY, int widgetY, int widgetHeight) {
        if (message == null || message.isEmpty()) {
            return;
        }
        FontRenderer renderer = FFDFriendsWidgets.font();
        List lines = renderer.func_78271_c(message, Math.min(170, Math.max(1, screen.field_146294_l - 24)));
        int textWidth = 0;
        for (String line : lines) {
            textWidth = Math.max(textWidth, renderer.func_78256_a(line));
        }
        int textHeight = lines.size() * 10 - 2;
        int x = mouseX + 12;
        if (x + textWidth > screen.field_146294_l - 5) {
            x = Math.max(mouseX - 12 - textWidth, 9);
        }
        int y = mouseY + 3;
        y = widgetY + widgetHeight + 3 + widgetHeight - 3 + textHeight + 6 <= screen.field_146295_m - 5 ? (y += FFDFriendsWidgets.tooltipOffset(y, widgetY, widgetHeight)) : (y -= textHeight + 6 + FFDFriendsWidgets.tooltipOffset(y, widgetY + widgetHeight, widgetHeight));
        y = Math.max(4, Math.min(y, screen.field_146295_m - textHeight - 4));
        boolean depth = GL11.glIsEnabled((int)2929);
        boolean lighting = GL11.glIsEnabled((int)2896);
        boolean alpha = GL11.glIsEnabled((int)3008);
        boolean blend = GL11.glIsEnabled((int)3042);
        boolean texture = GL11.glIsEnabled((int)3553);
        boolean depthMask = GL11.glGetBoolean((int)2930);
        int srcRgb = GL11.glGetInteger((int)32969);
        int dstRgb = GL11.glGetInteger((int)32968);
        int srcAlpha = GL11.glGetInteger((int)32971);
        int dstAlpha = GL11.glGetInteger((int)32970);
        GlStateManager.func_179097_i();
        GlStateManager.func_179132_a((boolean)false);
        GlStateManager.func_179140_f();
        GlStateManager.func_179118_c();
        GlStateManager.func_179098_w();
        try {
            FFDFriendsWidgets.panel("tooltip_background", x - 12, y - 12, textWidth + 24, textHeight + 24, 100, 100, 9);
            FFDFriendsWidgets.panel("tooltip_frame", x - 12, y - 12, textWidth + 24, textHeight + 24, 100, 100, 10, true);
            for (String line : lines) {
                renderer.func_175063_a(line, (float)x, (float)y, 0xFFFFFF);
                y += 10;
            }
        }
        finally {
            if (depth) {
                GlStateManager.func_179126_j();
            } else {
                GlStateManager.func_179097_i();
            }
            GlStateManager.func_179132_a((boolean)depthMask);
            if (lighting) {
                GlStateManager.func_179145_e();
            } else {
                GlStateManager.func_179140_f();
            }
            if (alpha) {
                GlStateManager.func_179141_d();
            } else {
                GlStateManager.func_179118_c();
            }
            if (blend) {
                GlStateManager.func_179147_l();
            } else {
                GlStateManager.func_179084_k();
            }
            if (texture) {
                GlStateManager.func_179098_w();
            } else {
                GlStateManager.func_179090_x();
            }
            GlStateManager.func_179120_a((int)srcRgb, (int)dstRgb, (int)srcAlpha, (int)dstAlpha);
            GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        }
    }

    private static int tooltipOffset(int mouseY, int widgetY, int height) {
        float distance = (float)Math.min(Math.abs(mouseY - widgetY), height) / (float)Math.max(1, height);
        return Math.round((float)(height - 3) + distance * (float)(8 - height));
    }

    public static final class Tab
    extends GuiButton {
        public boolean selected;

        public Tab(int id, int x, int y, int width, String text) {
            super(id, x, y, width, 20, text);
        }

        public void func_191745_a(Minecraft mc, int mouseX, int mouseY, float partialTicks) {
            if (!this.field_146125_m) {
                return;
            }
            boolean bl = this.field_146123_n = mouseX >= this.field_146128_h && mouseX < this.field_146128_h + this.field_146120_f && mouseY >= this.field_146129_i && mouseY < this.field_146129_i + this.field_146121_g;
            FFDFriendsWidgets.panel(this.field_146123_n ? "button_highlighted" : (this.selected ? "button" : "button_disabled"), this.field_146128_h, this.field_146129_i, this.field_146120_f, this.field_146121_g, 200, 20, !this.field_146123_n && !this.selected ? 1 : 3);
            this.func_73732_a(FFDFriendsWidgets.font(), this.field_146126_j, this.field_146128_h + this.field_146120_f / 2, this.field_146129_i + (this.selected ? 6 : 7), 0xFFFFFF);
            if (this.selected) {
                int length = Math.min(this.field_146120_f - 4, FFDFriendsWidgets.font().func_78256_a(this.field_146126_j));
                Gui.func_73734_a((int)(this.field_146128_h + (this.field_146120_f - length) / 2), (int)(this.field_146129_i + this.field_146121_g - 2), (int)(this.field_146128_h + (this.field_146120_f + length) / 2), (int)(this.field_146129_i + this.field_146121_g - 1), (int)-1);
            }
        }
    }

    public static final class MenuButton
    extends Button {
        public MenuButton(int id, int x, int y, int width, String text, String icon, int iconW, int iconH) {
            super(id, x, y, width, text, icon, iconW, iconH);
        }

        @Override
        protected String backgroundKey(String state) {
            return "menu_" + state;
        }
    }

    public static class Button
    extends GuiButton {
        private final String icon;
        private final int iconW;
        private final int iconH;

        public Button(int id, int x, int y, int width, String text) {
            this(id, x, y, width, text, null, 0, 0);
        }

        public Button(int id, int x, int y, int width, String text, String icon, int iconW, int iconH) {
            super(id, x, y, width, 20, text);
            this.icon = icon;
            this.iconW = iconW;
            this.iconH = iconH;
        }

        protected String backgroundKey(String state) {
            return state;
        }

        public void func_191745_a(Minecraft mc, int mouseX, int mouseY, float partialTicks) {
            if (!this.field_146125_m) {
                return;
            }
            boolean bl = this.field_146123_n = mouseX >= this.field_146128_h && mouseX < this.field_146128_h + this.field_146120_f && mouseY >= this.field_146129_i && mouseY < this.field_146129_i + this.field_146121_g;
            String state = !this.field_146124_l ? "button_disabled" : (this.field_146123_n ? "button_highlighted" : "button");
            FFDFriendsWidgets.panel(this.backgroundKey(state), this.field_146128_h, this.field_146129_i, this.field_146120_f, this.field_146121_g, 200, 20, this.field_146124_l ? 3 : 1);
            if (this.icon == null) {
                this.func_73732_a(FFDFriendsWidgets.font(), this.field_146126_j, this.field_146128_h + this.field_146120_f / 2, this.field_146129_i + 6, this.field_146124_l ? 0xFFFFFF : 0xA0A0A0);
            } else {
                int sourceW;
                String sprite = this.icon;
                if (this.field_146123_n && this.field_146124_l && (this.icon.equals("accept") || this.icon.equals("reject"))) {
                    sprite = sprite + "_highlighted";
                }
                int n = this.icon.equals("remove") ? 14 : (sourceW = this.icon.equals("cancel") ? 16 : this.iconW);
                int sourceH = this.icon.equals("remove") ? 13 : (this.icon.equals("cancel") ? 16 : this.iconH);
                FFDFriendsWidgets.sprite(sprite, this.field_146128_h + (this.field_146120_f - this.iconW) / 2, this.field_146129_i + (this.field_146121_g - this.iconH) / 2, this.iconW, this.iconH, sourceW, sourceH);
                if (!this.field_146124_l) {
                    Gui.func_73734_a((int)this.field_146128_h, (int)this.field_146129_i, (int)(this.field_146128_h + this.field_146120_f), (int)(this.field_146129_i + this.field_146121_g), (int)0x66000000);
                }
            }
        }
    }
}

