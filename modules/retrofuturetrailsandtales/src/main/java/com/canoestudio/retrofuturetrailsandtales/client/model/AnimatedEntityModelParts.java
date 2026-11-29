/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.util.math.MathHelper
 */
package com.canoestudio.retrofuturetrailsandtales.client.model;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.PositionTextureVertex;
import net.minecraft.client.model.TexturedQuad;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.math.MathHelper;

final class AnimatedEntityModelParts {
    private static final String ASSETS = "/assets/retrofuturetrailsandtales/";
    private static final float DEGREES = 57.295776f;
    private final String directory;
    private final Map<String, Part> parts = new LinkedHashMap<String, Part>();
    private final Part root;

    AnimatedEntityModelParts(ModelBase model, String name) {
        this(model, "frog", name);
    }

    AnimatedEntityModelParts(ModelBase model, String directory, String name) {
        this.directory = directory;
        this.root = this.load(model, "", AnimatedEntityModelParts.read("models/entity/" + directory + "/" + name));
    }

    private Part load(ModelBase model, String name, JsonObject geometry) {
        Part part = new Part(model, name, geometry);
        int index = 0;
        for (Map.Entry entry : geometry.getAsJsonObject("children").entrySet()) {
            Part child = this.load(model, (String)entry.getKey(), ((JsonElement)entry.getValue()).getAsJsonObject());
            ((Part)part).children[index++] = child;
            this.parts.put((String)entry.getKey(), child);
        }
        return part;
    }

    Part part(String name) {
        Part part = this.parts.get(name);
        if (part == null && "root".equals(name)) {
            return this.root;
        }
        if (part == null) {
            throw new IllegalArgumentException("Unknown " + this.directory + " model part: " + name);
        }
        return part;
    }

    void reset() {
        this.root.reset();
        for (Part part : this.parts.values()) {
            part.reset();
        }
    }

    void render(float scale) {
        this.root.render(scale, null);
    }

    void render(float scale, Set<String> meshes) {
        this.root.render(scale, meshes);
    }

    Animation animation(String name) {
        return new Animation(AnimatedEntityModelParts.read("keyframes/entity/" + this.directory + "/" + name));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static JsonObject read(String path) {
        try (InputStream stream = AnimatedEntityModelParts.class.getResourceAsStream(ASSETS + path + ".json");){
            if (stream == null) {
                throw new IllegalArgumentException("Missing model data: " + path);
            }
            JsonObject jsonObject = new JsonParser().parse((Reader)new InputStreamReader(stream, StandardCharsets.UTF_8)).getAsJsonObject();
            return jsonObject;
        }
        catch (IOException error) {
            throw new IllegalStateException("Cannot read entity model data: " + path, error);
        }
    }

    private static float[] values(JsonArray array) {
        float[] values = new float[array.size()];
        for (int index = 0; index < values.length; ++index) {
            values[index] = array.get(index).getAsFloat();
        }
        return values;
    }

    private static final class Frame {
        private final float time;
        private final float[] pre;
        private final float[] post;
        private final boolean cubic;

        private Frame(JsonObject data) {
            this.time = data.get("time").getAsFloat();
            this.pre = AnimatedEntityModelParts.values(data.getAsJsonArray("pre"));
            this.post = AnimatedEntityModelParts.values(data.getAsJsonArray("post"));
            this.cubic = data.get("cubic").getAsBoolean();
        }
    }

    private static final class Channel {
        private final Part part;
        private final int offset;
        private final Frame[] frames;

        private Channel(Part part, JsonObject data) {
            this.part = part;
            this.offset = 3 * Target.valueOf(data.get("target").getAsString().toUpperCase(Locale.ROOT)).ordinal();
            JsonArray entries = data.getAsJsonArray("frames");
            this.frames = new Frame[entries.size()];
            for (int index = 0; index < this.frames.length; ++index) {
                this.frames[index] = new Frame(entries.get(index).getAsJsonObject());
            }
        }

        private void apply(float time, float weight) {
            int next;
            for (next = 0; next < this.frames.length - 1 && time > this.frames[next].time; ++next) {
            }
            int previous = time > this.frames[next].time ? next : Math.max(0, next - 1);
            next = Math.min(this.frames.length - 1, previous + 1);
            Frame start = this.frames[previous];
            Frame end = this.frames[next];
            float span = end.time - start.time;
            float blend = span == 0.0f ? 0.0f : MathHelper.clamp((float)((time - start.time) / span), (float)0.0f, (float)1.0f);
            for (int axis = 0; axis < 3; ++axis) {
                float value;
                float from = start.post[axis];
                float to = end.pre[axis];
                if (end.cubic) {
                    float before = this.frames[Math.max(0, previous - 1)].post[axis];
                    float after = this.frames[Math.min(this.frames.length - 1, next + 1)].post[axis];
                    to = end.post[axis];
                    value = 0.5f * (2.0f * from + (to - before) * blend + (2.0f * before - 5.0f * from + 4.0f * to - after) * blend * blend + (3.0f * from - before - to * 3.0f + after) * blend * blend * blend);
                } else {
                    value = from + (to - from) * blend;
                }
                float[] fArray = this.part.transform;
                int n = this.offset + axis;
                fArray[n] = fArray[n] + weight * value;
            }
        }
    }

    private static enum Target {
        POSITION,
        ROTATION,
        SCALE;

    }

    final class Animation {
        private final Channel[] channels;
        private final float duration;
        private final boolean looping;

        private Animation(JsonObject data) {
            JsonArray entries = data.getAsJsonArray("channels");
            this.channels = new Channel[entries.size()];
            for (int index = 0; index < this.channels.length; ++index) {
                JsonObject entry = entries.get(index).getAsJsonObject();
                this.channels[index] = new Channel(AnimatedEntityModelParts.this.part(entry.get("part").getAsString()), entry);
            }
            this.duration = data.get("length").getAsFloat();
            this.looping = data.get("looping").getAsBoolean();
        }

        void apply(float ticks, float weight) {
            if (weight == 0.0f) {
                return;
            }
            float seconds = (float)((long)(Math.max(0.0f, ticks) * 50.0f)) / 1000.0f;
            if (this.looping) {
                seconds %= this.duration;
            }
            for (Channel channel : this.channels) {
                channel.apply(seconds, weight);
            }
        }
    }

    static final class Part {
        private final String name;
        private final ModelRenderer mesh;
        private final Part[] children;
        private final float[] pose;
        private final float[] transform = new float[9];
        boolean visible = true;

        private Part(ModelBase model, String name, JsonObject data) {
            this.name = name;
            this.mesh = new ModelRenderer(model);
            if (data.has("cubes")) {
                for (JsonElement cube : data.getAsJsonArray("cubes")) {
                    this.mesh.cubeList.add(new BakedBox(this.mesh, cube.getAsJsonArray()));
                }
            }
            if (data.has("boxes")) {
                for (JsonElement boxElement : data.getAsJsonArray("boxes")) {
                    JsonArray box = boxElement.getAsJsonArray();
                    this.mesh.setTextureOffset(box.get(0).getAsInt(), box.get(1).getAsInt());
                    this.mesh.mirror = box.get(9).getAsBoolean();
                    this.mesh.addBox(box.get(2).getAsFloat(), box.get(3).getAsFloat(), box.get(4).getAsFloat(), box.get(5).getAsInt(), box.get(6).getAsInt(), box.get(7).getAsInt(), box.get(8).getAsFloat());
                    this.mesh.mirror = false;
                }
            }
            this.children = new Part[data.getAsJsonObject("children").size()];
            this.pose = AnimatedEntityModelParts.values(data.getAsJsonArray("pose"));
            this.reset();
        }

        private void reset() {
            System.arraycopy(this.pose, 0, this.transform, 0, this.pose.length);
            Arrays.fill(this.transform, this.pose.length, this.transform.length, 1.0f);
        }

        void setYRotation(float angle) {
            this.transform[4] = angle;
        }

        void setXRotation(float angle) {
            this.transform[3] = angle;
        }

        void offsetPosition(float x, float y, float z) {
            this.transform[0] = this.transform[0] + x;
            this.transform[1] = this.transform[1] + y;
            this.transform[2] = this.transform[2] + z;
        }

        void addRotation(float pitch, float yaw, float roll) {
            this.transform[3] = this.transform[3] + pitch;
            this.transform[4] = this.transform[4] + yaw;
            this.transform[5] = this.transform[5] + roll;
        }

        void applyTransform(float scale) {
            GlStateManager.translate((float)(this.transform[0] * scale), (float)(this.transform[1] * scale), (float)(this.transform[2] * scale));
            if (this.transform[5] != 0.0f) {
                GlStateManager.rotate((float)(this.transform[5] * 57.295776f), (float)0.0f, (float)0.0f, (float)1.0f);
            }
            if (this.transform[4] != 0.0f) {
                GlStateManager.rotate((float)(this.transform[4] * 57.295776f), (float)0.0f, (float)1.0f, (float)0.0f);
            }
            if (this.transform[3] != 0.0f) {
                GlStateManager.rotate((float)(this.transform[3] * 57.295776f), (float)1.0f, (float)0.0f, (float)0.0f);
            }
            GlStateManager.scale((float)this.transform[6], (float)this.transform[7], (float)this.transform[8]);
        }

        private void render(float scale, Set<String> meshes) {
            GlStateManager.pushMatrix();
            this.applyTransform(scale);
            if (this.visible && !this.mesh.cubeList.isEmpty() && (meshes == null || meshes.contains(this.name))) {
                this.mesh.render(scale);
            }
            for (Part child : this.children) {
                child.render(scale, meshes);
            }
            GlStateManager.popMatrix();
        }
    }

    private static final class BakedBox extends ModelBox {
        private final TexturedQuad[] faces;

        private BakedBox(ModelRenderer renderer, JsonArray data) {
            super(renderer, 0, 0, 0.0F, 0.0F, 0.0F, 0, 0, 0, 0.0F);
            this.faces = new TexturedQuad[data.size()];
            for (int faceIndex = 0; faceIndex < data.size(); faceIndex++) {
                JsonArray vertices = data.get(faceIndex).getAsJsonObject()
                        .getAsJsonArray("vertices");
                PositionTextureVertex[] quad = new PositionTextureVertex[4];
                for (int vertexIndex = 0; vertexIndex < 4; vertexIndex++) {
                    JsonArray vertex = vertices.get(vertexIndex).getAsJsonArray();
                    quad[vertexIndex] = new PositionTextureVertex(
                            vertex.get(0).getAsFloat(), vertex.get(1).getAsFloat(),
                            vertex.get(2).getAsFloat(), vertex.get(3).getAsFloat(),
                            vertex.get(4).getAsFloat());
                }
                this.faces[faceIndex] = new TexturedQuad(quad);
            }
        }

        @Override
        public void render(BufferBuilder buffer, float scale) {
            for (TexturedQuad face : this.faces) {
                face.draw(buffer, scale);
            }
        }
    }
}

