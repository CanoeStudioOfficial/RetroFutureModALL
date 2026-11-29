/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.texture.ITextureObject
 *  net.minecraft.client.renderer.texture.LayeredTexture
 *  net.minecraft.entity.passive.EntityHorse
 *  net.minecraft.util.ResourceLocation
 */
package xy177.farmersfuturedelight.client.render;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.LayeredTexture;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.util.ResourceLocation;

final class FFDModernHorseTextures {
    private static final String[] COATS = new String[]{"white", "creamy", "chestnut", "brown", "black", "gray", "darkbrown"};
    private static final String[] MARKINGS = new String[]{"", "white", "whitefield", "whitedots", "blackdots"};
    private static final Map<Integer, ResourceLocation> TEXTURES = new HashMap<Integer, ResourceLocation>();

    private FFDModernHorseTextures() {
    }

    static ResourceLocation get(EntityHorse horse, boolean baby) {
        int coat = (horse.func_110202_bQ() & 0xFF) % COATS.length;
        int marking = (horse.func_110202_bQ() >> 8 & 0xFF) % MARKINGS.length;
        String suffix = baby ? "_baby" : "";
        ResourceLocation base = FFDModernHorseTextures.texture("horse_" + COATS[coat] + suffix);
        if (marking == 0) {
            return base;
        }
        int key = (baby ? COATS.length * MARKINGS.length : 0) + coat * MARKINGS.length + marking;
        ResourceLocation combined = TEXTURES.get(key);
        if (combined == null) {
            combined = FFDModernHorseTextures.texture("combined/" + COATS[coat] + "_" + MARKINGS[marking] + suffix);
            Minecraft.func_71410_x().func_110434_K().func_110579_a(combined, (ITextureObject)new LayeredTexture(new String[]{base.toString(), FFDModernHorseTextures.texture("horse_markings_" + MARKINGS[marking] + suffix).toString()}));
            TEXTURES.put(key, combined);
        }
        return combined;
    }

    private static ResourceLocation texture(String name) {
        return new ResourceLocation("farmers_future_delight", "textures/entity/horse/" + name + ".png");
    }
}

