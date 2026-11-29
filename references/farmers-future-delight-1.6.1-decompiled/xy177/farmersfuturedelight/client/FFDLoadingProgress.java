/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.client.renderer.texture.TextureUtil
 *  net.minecraft.client.resources.IResource
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.MathHelper
 *  org.apache.logging.log4j.LogManager
 */
package xy177.farmersfuturedelight.client;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import org.apache.logging.log4j.LogManager;

public final class FFDLoadingProgress {
    private static final int RADIUS = 15;
    private static final int DIAMETER = 31;
    private static final int CELL_SIZE = 2;
    private static final int CENTER_CELL_COUNT = 49;
    private static final ResourceLocation STAGES = new ResourceLocation("farmers_future_delight", "textures/gui/loading/stages_1_20_6.png");
    private static volatile ProgressState active;

    private FFDLoadingProgress() {
    }

    static void begin() {
        active = new ProgressState();
    }

    static void end() {
        active = null;
    }

    static void draw(int centerX, int centerY, int percentage) {
        ProgressState state = active;
        int width = 62;
        int left = centerX - width / 2;
        int top = centerY - width / 2;
        if (state == null) {
            Gui.func_73734_a((int)left, (int)top, (int)(left + width), (int)(top + width), (int)-16777216);
            return;
        }
        state.frame = ((MathHelper.func_76125_a((int)percentage, (int)0, (int)100) + 1) * 49 - 1) / 100;
        int frameOffset = state.frame * 31 * 31;
        for (int row = 0; row < 31; ++row) {
            int rowOffset = frameOffset + row * 31;
            int start = 0;
            while (start < 31) {
                int end;
                int color = state.colors[rowOffset + start] | 0xFF000000;
                for (end = start + 1; end < 31 && (state.colors[rowOffset + end] | 0xFF000000) == color; ++end) {
                }
                Gui.func_73734_a((int)(left + start * 2), (int)(top + row * 2), (int)(left + end * 2), (int)(top + (row + 1) * 2), (int)color);
                start = end;
            }
        }
    }

    static int textOffset(int fontHeight) {
        return 31 + fontHeight + 2;
    }

    private static final class ProgressState {
        private final int[] colors = new int[48050];
        private int frame;

        private ProgressState() {
            try (IResource resource = Minecraft.func_71410_x().func_110442_L().func_110536_a(STAGES);){
                BufferedImage image = TextureUtil.func_177053_a((InputStream)resource.func_110527_b());
                if (image.getWidth() != 31 || image.getHeight() != 1550) {
                    throw new IOException("Invalid loading visualization dimensions");
                }
                image.getRGB(0, 0, image.getWidth(), image.getHeight(), this.colors, 0, 31);
            }
            catch (IOException | RuntimeException failure) {
                LogManager.getLogger().warn("Unable to load the world-loading visualization", (Throwable)failure);
            }
        }
    }
}

