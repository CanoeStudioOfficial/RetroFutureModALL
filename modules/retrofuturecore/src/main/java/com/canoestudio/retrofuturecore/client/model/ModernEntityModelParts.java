package com.canoestudio.retrofuturecore.client.model;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.PositionTextureVertex;
import net.minecraft.client.model.TexturedQuad;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;

final class ModernEntityModelParts {
    private static final String ASSETS = "/assets/retrofuturecore/";
    private static final float DEGREES = 57.295776F;
    private final String directory;
    private final Map<String, Part> parts = new LinkedHashMap<>();
    private final Part root;

    ModernEntityModelParts(ModelBase model, String directory, String name) {
        this.directory = directory;
        root = load(model, "",
                read("models/entity/" + directory + "/" + name));
    }

    private Part load(ModelBase model, String name, JsonObject geometry) {
        Part part = new Part(model, name, geometry);
        int index = 0;
        for (Map.Entry<String, JsonElement> entry
                : geometry.getAsJsonObject("children").entrySet()) {
            Part child = load(model, entry.getKey(), entry.getValue().getAsJsonObject());
            part.children[index++] = child;
            parts.put(entry.getKey(), child);
        }
        return part;
    }

    Part part(String name) {
        Part part = parts.get(name);
        if (part == null && "root".equals(name)) {
            return root;
        }
        if (part == null) {
            throw new IllegalArgumentException("Unknown " + directory
                    + " model part: " + name);
        }
        return part;
    }

    void reset() {
        root.reset();
        for (Part part : parts.values()) {
            part.reset();
        }
    }

    void render(float scale) {
        render(scale, null);
    }

    void render(float scale, Set<String> meshes) {
        root.render(scale, meshes);
    }

    private static JsonObject read(String path) {
        try (InputStream stream = ModernEntityModelParts.class
                .getResourceAsStream(ASSETS + path + ".json")) {
            if (stream == null) {
                throw new IllegalArgumentException("Missing model data: " + path);
            }
            return new JsonParser().parse(new InputStreamReader(
                    stream, StandardCharsets.UTF_8)).getAsJsonObject();
        } catch (IOException exception) {
            throw new IllegalStateException("Cannot read entity model data: "
                    + path, exception);
        }
    }

    private static float[] values(JsonArray array) {
        float[] values = new float[array.size()];
        for (int index = 0; index < values.length; index++) {
            values[index] = array.get(index).getAsFloat();
        }
        return values;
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
            mesh = new ModelRenderer(model);
            if (data.has("cubes")) {
                for (JsonElement cube : data.getAsJsonArray("cubes")) {
                    mesh.cubeList.add(new BakedBox(mesh, cube.getAsJsonArray()));
                }
            }
            if (data.has("boxes")) {
                for (JsonElement boxElement : data.getAsJsonArray("boxes")) {
                    JsonArray box = boxElement.getAsJsonArray();
                    mesh.setTextureOffset(box.get(0).getAsInt(), box.get(1).getAsInt());
                    mesh.mirror = box.get(9).getAsBoolean();
                    mesh.addBox(box.get(2).getAsFloat(), box.get(3).getAsFloat(),
                            box.get(4).getAsFloat(), box.get(5).getAsInt(),
                            box.get(6).getAsInt(), box.get(7).getAsInt(),
                            box.get(8).getAsFloat());
                    mesh.mirror = false;
                }
            }
            children = new Part[data.getAsJsonObject("children").size()];
            pose = values(data.getAsJsonArray("pose"));
            reset();
        }

        private void reset() {
            System.arraycopy(pose, 0, transform, 0, pose.length);
            Arrays.fill(transform, pose.length, transform.length, 1.0F);
        }

        void setYRotation(float angle) {
            transform[4] = angle;
        }

        void setXRotation(float angle) {
            transform[3] = angle;
        }

        void offsetPosition(float x, float y, float z) {
            transform[0] += x;
            transform[1] += y;
            transform[2] += z;
        }

        void addRotation(float pitch, float yaw, float roll) {
            transform[3] += pitch;
            transform[4] += yaw;
            transform[5] += roll;
        }

        void applyTransform(float scale) {
            GlStateManager.translate(transform[0] * scale, transform[1] * scale,
                    transform[2] * scale);
            if (transform[5] != 0.0F) {
                GlStateManager.rotate(transform[5] * DEGREES, 0.0F, 0.0F, 1.0F);
            }
            if (transform[4] != 0.0F) {
                GlStateManager.rotate(transform[4] * DEGREES, 0.0F, 1.0F, 0.0F);
            }
            if (transform[3] != 0.0F) {
                GlStateManager.rotate(transform[3] * DEGREES, 1.0F, 0.0F, 0.0F);
            }
            GlStateManager.scale(transform[6], transform[7], transform[8]);
        }

        private void render(float scale, Set<String> meshes) {
            GlStateManager.pushMatrix();
            applyTransform(scale);
            if (visible && !mesh.cubeList.isEmpty()
                    && (meshes == null || meshes.contains(name))) {
                mesh.render(scale);
            }
            for (Part child : children) {
                child.render(scale, meshes);
            }
            GlStateManager.popMatrix();
        }
    }

    private static final class BakedBox extends ModelBox {
        private final TexturedQuad[] faces;

        private BakedBox(ModelRenderer renderer, JsonArray data) {
            super(renderer, 0, 0, 0.0F, 0.0F, 0.0F, 0, 0, 0, 0.0F);
            faces = new TexturedQuad[data.size()];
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
                faces[faceIndex] = new TexturedQuad(quad);
            }
        }

        @Override
        public void render(BufferBuilder buffer, float scale) {
            for (TexturedQuad face : faces) {
                face.draw(buffer, scale);
            }
        }
    }
}
