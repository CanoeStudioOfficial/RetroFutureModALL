/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.util.math.MathHelper
 */
package xy177.farmersfuturedelight.client.model;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.util.math.MathHelper;
import xy177.farmersfuturedelight.client.model.ModelModernBaby;

final class BabyKeyframeAnimation {
    private final JsonArray channels;
    private final float duration;
    private final boolean looping;

    BabyKeyframeAnimation(String name) {
        this("baby", name);
    }

    BabyKeyframeAnimation(String directory, String name) {
        try (InputStream stream = BabyKeyframeAnimation.class.getResourceAsStream("/assets/farmers_future_delight/keyframes/entity/" + directory + "/" + name + ".json");){
            if (stream == null) {
                throw new IllegalArgumentException("Missing entity animation: " + name);
            }
            JsonObject data = new JsonParser().parse((Reader)new InputStreamReader(stream, StandardCharsets.UTF_8)).getAsJsonObject();
            this.channels = data.getAsJsonArray("channels");
            this.duration = data.get("length").getAsFloat();
            this.looping = data.has("looping") && data.get("looping").getAsBoolean();
        }
        catch (IOException exception) {
            throw new IllegalStateException("Failed to load baby animation: " + name, exception);
        }
    }

    void apply(ModelModernBaby model, float elapsedTicks) {
        float time = Math.max(0.0f, elapsedTicks / 20.0f);
        time = this.looping && this.duration > 0.0f ? time % this.duration : Math.min(time, this.duration);
        for (int channelIndex = 0; channelIndex < this.channels.size(); ++channelIndex) {
            int next;
            JsonObject channel = this.channels.get(channelIndex).getAsJsonObject();
            JsonArray frames = channel.getAsJsonArray("frames");
            for (next = 0; next < frames.size() - 1 && time > BabyKeyframeAnimation.frame(frames, next).get("time").getAsFloat(); ++next) {
            }
            int previous = Math.max(0, next - 1);
            JsonObject start = BabyKeyframeAnimation.frame(frames, previous);
            JsonObject end = BabyKeyframeAnimation.frame(frames, next);
            float span = end.get("time").getAsFloat() - start.get("time").getAsFloat();
            float blend = span == 0.0f ? 0.0f : MathHelper.func_76131_a((float)((time - start.get("time").getAsFloat()) / span), (float)0.0f, (float)1.0f);
            ModelRenderer part = model.part(channel.get("part").getAsString());
            String target = channel.get("target").getAsString();
            for (int axis = 0; axis < 3; ++axis) {
                float result;
                float from = BabyKeyframeAnimation.value(start, "post", axis);
                float to = BabyKeyframeAnimation.value(end, "pre", axis);
                if (end.get("cubic").getAsBoolean()) {
                    float before = BabyKeyframeAnimation.value(BabyKeyframeAnimation.frame(frames, Math.max(0, previous - 1)), "post", axis);
                    float after = BabyKeyframeAnimation.value(BabyKeyframeAnimation.frame(frames, Math.min(frames.size() - 1, next + 1)), "pre", axis);
                    result = 0.5f * (2.0f * from + (to - before) * blend + (2.0f * before - 5.0f * from + 4.0f * to - after) * blend * blend + (3.0f * from - before - 3.0f * to + after) * blend * blend * blend);
                } else {
                    result = from + (to - from) * blend;
                }
                if ("rotation".equals(target)) {
                    if (axis == 0) {
                        part.field_78795_f += result;
                        continue;
                    }
                    if (axis == 1) {
                        part.field_78796_g += result;
                        continue;
                    }
                    part.field_78808_h += result;
                    continue;
                }
                if (!"position".equals(target)) continue;
                if (axis == 0) {
                    part.field_78800_c += result;
                    continue;
                }
                if (axis == 1) {
                    part.field_78797_d += result;
                    continue;
                }
                part.field_78798_e += result;
            }
        }
    }

    private static JsonObject frame(JsonArray frames, int index) {
        return frames.get(index).getAsJsonObject();
    }

    private static float value(JsonObject frame, String side, int axis) {
        return frame.getAsJsonArray(side).get(axis).getAsFloat();
    }
}

