/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.FontRenderer
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.resources.IResource
 *  net.minecraft.client.resources.IResourceManager
 *  net.minecraft.util.ResourceLocation
 */
package xy177.farmersfuturedelight.client.friends;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;

final class FFDFriendsFont
extends FontRenderer {
    private static final ResourceLocation ASCII = FFDFriendsFont.resource("ascii.png");
    private static final ResourceLocation UNICODE = FFDFriendsFont.resource("unicode.png");
    private static final ResourceLocation METRICS = FFDFriendsFont.resource("glyphs.json");
    private final Minecraft mc;
    private final Map<Character, Glyph> glyphs = new HashMap<Character, Glyph>();
    private int atlasWidth;
    private int atlasHeight;

    FFDFriendsFont(Minecraft mc) {
        super(mc.field_71474_y, ASCII, mc.func_110434_K(), mc.field_71474_y.field_151455_aw);
        this.mc = mc;
    }

    private static ResourceLocation resource(String file) {
        return new ResourceLocation("farmers_future_delight", "textures/gui/friends/font/" + file);
    }

    public void func_110549_a(IResourceManager manager) {
        super.func_110549_a(manager);
        this.glyphs.clear();
        try (IResource resource = manager.func_110536_a(METRICS);
             InputStreamReader reader = new InputStreamReader(resource.func_110527_b(), StandardCharsets.UTF_8);){
            JsonObject data = new JsonParser().parse((Reader)reader).getAsJsonObject();
            this.atlasWidth = data.get("width").getAsInt();
            this.atlasHeight = data.get("height").getAsInt();
            for (Map.Entry item : data.getAsJsonObject("glyphs").entrySet()) {
                char character = (char)Integer.parseInt((String)item.getKey());
                JsonArray values = ((JsonElement)item.getValue()).getAsJsonArray();
                Glyph glyph = new Glyph(values.get(0).getAsInt(), values.get(1).getAsInt(), values.get(2).getAsInt(), values.get(3).getAsInt());
                this.glyphs.put(Character.valueOf(character), glyph);
                this.field_78287_e[character] = (byte)(glyph.left << 4 | glyph.right);
            }
        }
        catch (IOException | RuntimeException ignored) {
            this.glyphs.clear();
        }
    }

    protected float func_78277_a(char character, boolean italic) {
        Glyph glyph = this.glyphs.get(Character.valueOf(character));
        if (glyph == null) {
            return super.func_78277_a(character, italic);
        }
        this.mc.func_110434_K().func_110577_a(UNICODE);
        float skew = italic ? 1.0f : 0.0f;
        float width = (float)(glyph.right - glyph.left + 1) / 2.0f;
        float u0 = (float)(glyph.x + glyph.left) / (float)this.atlasWidth;
        float u1 = ((float)(glyph.x + glyph.right + 1) - 0.02f) / (float)this.atlasWidth;
        float v0 = (float)glyph.y / (float)this.atlasHeight;
        float v1 = ((float)glyph.y + 15.98f) / (float)this.atlasHeight;
        GlStateManager.func_187447_r((int)5);
        GlStateManager.func_187426_b((float)u0, (float)v0);
        GlStateManager.func_187435_e((float)(this.field_78295_j + skew), (float)this.field_78296_k, (float)0.0f);
        GlStateManager.func_187426_b((float)u0, (float)v1);
        GlStateManager.func_187435_e((float)(this.field_78295_j - skew), (float)(this.field_78296_k + 7.99f), (float)0.0f);
        GlStateManager.func_187426_b((float)u1, (float)v0);
        GlStateManager.func_187435_e((float)(this.field_78295_j + width - 0.01f + skew), (float)this.field_78296_k, (float)0.0f);
        GlStateManager.func_187426_b((float)u1, (float)v1);
        GlStateManager.func_187435_e((float)(this.field_78295_j + width - 0.01f - skew), (float)(this.field_78296_k + 7.99f), (float)0.0f);
        GlStateManager.func_187437_J();
        return (glyph.right - glyph.left + 1) / 2 + 1;
    }

    private static final class Glyph {
        final int x;
        final int y;
        final int left;
        final int right;

        Glyph(int x, int y, int left, int right) {
            this.x = x;
            this.y = y;
            this.left = left;
            this.right = right;
        }
    }
}

