/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.FontRenderer
 */
package xy177.farmersfuturedelight.client;

import net.minecraft.client.gui.FontRenderer;

public final class SignTextRendering {
    private SignTextRendering() {
    }

    public static int darkColor(int color, boolean glowing) {
        if (color == 0 && glowing) {
            return 15789004;
        }
        return (int)((float)(color >> 16 & 0xFF) * 0.4f) << 16 | (int)((float)(color >> 8 & 0xFF) * 0.4f) << 8 | (int)((float)(color & 0xFF) * 0.4f);
    }

    public static void draw(FontRenderer font, String text, int left, int top, int color, boolean glowing, boolean outline) {
        int dark = SignTextRendering.darkColor(color, glowing);
        if (glowing && outline) {
            for (int offsetX = -1; offsetX <= 1; ++offsetX) {
                for (int offsetY = -1; offsetY <= 1; ++offsetY) {
                    if (offsetX == 0 && offsetY == 0) continue;
                    font.func_78276_b(text, left + offsetX, top + offsetY, 0xFF000000 | dark);
                }
            }
        }
        font.func_78276_b(text, left, top, 0xFF000000 | (glowing ? color : dark));
    }
}

