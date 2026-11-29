/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.resources.IResourceManager
 *  net.minecraft.util.ResourceLocation
 */
package xy177.farmersfuturedelight.client;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.HashMap;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;

public final class ArmorTrimTextures {
    private static final ResourceLocation BASE = ArmorTrimTextures.texture("palettes/trim_base");

    private ArmorTrimTextures() {
    }

    public static ResourceLocation texture(String path) {
        return new ResourceLocation("farmers_future_delight", "textures/" + path + ".png");
    }

    public static BufferedImage colorize(IResourceManager resources, ResourceLocation mask, ResourceLocation palette) throws IOException {
        BufferedImage source = ArmorTrimTextures.read(resources, mask);
        BufferedImage base = ArmorTrimTextures.read(resources, BASE);
        BufferedImage target = ArmorTrimTextures.read(resources, palette);
        if (base.getWidth() != target.getWidth() || base.getHeight() != target.getHeight()) {
            throw new IOException("Invalid armor trim palette dimensions: " + palette);
        }
        HashMap<Integer, Integer> colors = new HashMap<Integer, Integer>();
        for (int y = 0; y < base.getHeight(); ++y) {
            for (int x = 0; x < base.getWidth(); ++x) {
                colors.put(ArmorTrimTextures.pixel(base, x, y) & 0xFFFFFF, ArmorTrimTextures.pixel(target, x, y));
            }
        }
        BufferedImage result = new BufferedImage(source.getWidth(), source.getHeight(), 2);
        for (int y = 0; y < source.getHeight(); ++y) {
            for (int x = 0; x < source.getWidth(); ++x) {
                int color = ArmorTrimTextures.pixel(source, x, y);
                int alpha = color >>> 24;
                if (alpha == 0) continue;
                Integer mapped = (Integer)colors.get(color & 0xFFFFFF);
                result.setRGB(x, y, mapped == null ? color : alpha * (mapped >>> 24) / 255 << 24 | mapped & 0xFFFFFF);
            }
        }
        return result;
    }

    private static int pixel(BufferedImage image, int x, int y) {
        int argb = image.getRGB(x, y);
        if (image.getColorModel().getColorSpace().getType() == 6 && image.getRaster().getTransferType() == 0) {
            int gray = image.getRaster().getSample(x, y, 0);
            return argb & 0xFF000000 | gray * 65793;
        }
        return argb;
    }

    /*
     * Exception decompiling
     */
    private static BufferedImage read(IResourceManager resources, ResourceLocation path) throws IOException {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 7[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }
}

