package com.canoestudio.retrofuturecore.client;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;

import com.canoestudio.retrofuturecore.RetrofutureCore;

public final class ArmorTrimTextures {
    private static final ResourceLocation BASE =
            texture("palettes/trim_base");

    private ArmorTrimTextures() {
    }

    public static ResourceLocation texture(String path) {
        return new ResourceLocation(RetrofutureCore.MODID,
                "textures/" + path + ".png");
    }

    public static BufferedImage colorize(IResourceManager resources,
                                         ResourceLocation mask,
                                         ResourceLocation palette)
            throws IOException {
        BufferedImage source = read(resources, mask);
        BufferedImage base = read(resources, BASE);
        BufferedImage target = read(resources, palette);
        if (base.getWidth() != target.getWidth()
                || base.getHeight() != target.getHeight()) {
            throw new IOException("Invalid armor trim palette dimensions: "
                    + palette);
        }
        Map<Integer, Integer> colors = new HashMap<>();
        for (int y = 0; y < base.getHeight(); y++) {
            for (int x = 0; x < base.getWidth(); x++) {
                colors.put(pixel(base, x, y) & 0xFFFFFF,
                        pixel(target, x, y));
            }
        }
        BufferedImage result = new BufferedImage(source.getWidth(),
                source.getHeight(), BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < source.getHeight(); y++) {
            for (int x = 0; x < source.getWidth(); x++) {
                int color = pixel(source, x, y);
                int alpha = color >>> 24;
                if (alpha == 0) {
                    continue;
                }
                Integer mapped = colors.get(color & 0xFFFFFF);
                result.setRGB(x, y, mapped == null ? color
                        : alpha * (mapped >>> 24) / 255 << 24
                        | mapped & 0xFFFFFF);
            }
        }
        return result;
    }

    private static int pixel(BufferedImage image, int x, int y) {
        int argb = image.getRGB(x, y);
        if (image.getColorModel().getColorSpace().getType() == 6
                && image.getRaster().getTransferType() == 0) {
            int gray = image.getRaster().getSample(x, y, 0);
            return argb & 0xFF000000 | gray * 65793;
        }
        return argb;
    }

    private static BufferedImage read(IResourceManager resources,
                                      ResourceLocation path)
            throws IOException {
        return javax.imageio.ImageIO.read(
                resources.getResource(path).getInputStream());
    }
}
