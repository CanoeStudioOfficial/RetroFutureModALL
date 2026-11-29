/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelBox
 *  net.minecraft.client.model.ModelHorse
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.client.model.PositionTextureVertex
 *  net.minecraft.client.model.TexturedQuad
 *  net.minecraft.util.math.Vec3d
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 */
package xy177.farmersfuturedelight.client.render;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelHorse;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.PositionTextureVertex;
import net.minecraft.client.model.TexturedQuad;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;

public final class ModelHorseArmor
extends ModelHorse {
    private final Set<ModelRenderer> armoredParts = Collections.newSetFromMap(new IdentityHashMap());

    public ModelHorseArmor() {
        this.remap("field_110715_k", ModelHorseArmor.source(0, 32, -5.0f, -8.0f, -17.0f, 10, 10, 22, 0.05f, false), 0.0f, 1.0f);
        this.remap("field_110716_h", ModelHorseArmor.source(0, 35, -2.05f, -6.0f, -2.0f, 4, 12, 7, 0.0f, false), 0.0f, 1.0f);
        this.remap("field_110709_a", ModelHorseArmor.source(0, 13, -3.0f, -11.0f, -2.0f, 6, 5, 7, 0.1f, false), 0.0f, 1.0f);
        ModelBox mouth = ModelHorseArmor.source(0, 25, -2.0f, -11.0f, -7.0f, 4, 5, 5, 0.1f, false);
        this.remap("field_178711_b", mouth, 0.0f, 0.6f);
        this.remap("field_178712_c", mouth, 0.6f, 1.0f);
        this.remap("field_110705_d", ModelHorseArmor.source(19, 16, 0.55f, -13.0f, 4.0f, 2, 3, 1, -0.001f, false), 0.0f, 1.0f);
        this.remap("field_110706_e", ModelHorseArmor.source(19, 16, -2.55f, -13.0f, 4.0f, 2, 3, 1, -0.001f, false), 0.0f, 1.0f);
        this.remap("field_110714_j", ModelHorseArmor.source(56, 36, -1.0f, -11.0f, 5.01f, 2, 16, 2, 0.1f, false), 0.0f, 1.0f);
        this.leg("field_110688_A", "field_110689_B", "field_110690_C", true, true);
        this.leg("field_110684_D", "field_110685_E", "field_110686_F", true, false);
        this.leg("field_110711_o", "field_110719_v", "field_110718_w", false, true);
        this.leg("field_110722_x", "field_110721_y", "field_110720_z", false, false);
        for (ModelRenderer part : this.field_78092_r) {
            if (this.armoredParts.contains(part)) continue;
            part.field_78804_l.clear();
        }
    }

    private void leg(String upper, String shin, String hoof, boolean front, boolean left) {
        ModelBox template = ModelHorseArmor.source(48, 21, left ? -3.0f : -1.0f, -1.01f, front ? -1.9f : -1.0f, 4, 11, 4, 0.1f, left);
        float upperLength = front ? 8.0f : 9.0f;
        float length = upperLength + 8.1f;
        this.remap(upper, template, 0.0f, upperLength / length);
        this.remap(shin, template, upperLength / length, (upperLength + 5.0f) / length);
        this.remap(hoof, template, (upperLength + 5.1f) / length, 1.0f);
    }

    private static ModelBox source(int horizontal, int vertical, float positionX, float positionY, float positionZ, int width, int height, int depth, float deformation, boolean mirrored) {
        ModelBase atlas = new ModelBase(){};
        atlas.field_78089_u = 64;
        atlas.field_78090_t = 64;
        ModelRenderer part = new ModelRenderer(atlas, horizontal, vertical);
        return new ModelBox(part, horizontal, vertical, positionX, positionY, positionZ, width, height, depth, deformation, mirrored);
    }

    private void remap(String field, ModelBox template, float start, float end) {
        ModelRenderer part = (ModelRenderer)ObfuscationReflectionHelper.getPrivateValue(ModelHorse.class, (Object)((Object)this), (String)field);
        this.armoredParts.add(part);
        ModelBox original = (ModelBox)part.field_78804_l.get(0);
        ModelBox replacement = new ModelBox(part, 0, 0, original.field_78252_a, original.field_78250_b, original.field_78251_c, Math.round(original.field_78248_d - original.field_78252_a), Math.round(original.field_78249_e - original.field_78250_b), Math.round(original.field_78246_f - original.field_78251_c), 0.04f);
        TexturedQuad[] targetFaces = ModelHorseArmor.faces(replacement);
        TexturedQuad[] sourceFaces = ModelHorseArmor.faces(template);
        double[][] targetBounds = ModelHorseArmor.bounds(targetFaces);
        double[][] sourceBounds = ModelHorseArmor.bounds(sourceFaces);
        for (TexturedQuad face : targetFaces) {
            Vec3d normal = ModelHorseArmor.normal(face);
            TexturedQuad sourceFace = null;
            for (TexturedQuad candidate : sourceFaces) {
                if (!(normal.func_72430_b(ModelHorseArmor.normal(candidate)) > 0.99)) continue;
                sourceFace = candidate;
            }
            if (sourceFace == null) {
                throw new IllegalStateException("Missing horse armor face: " + field);
            }
            PositionTextureVertex first = sourceFace.field_78239_a[0];
            Vec3d across = sourceFace.field_78239_a[1].field_78243_a.func_178788_d(first.field_78243_a);
            Vec3d down = sourceFace.field_78239_a[3].field_78243_a.func_178788_d(first.field_78243_a);
            for (int index = 0; index < face.field_78239_a.length; ++index) {
                PositionTextureVertex vertex = face.field_78239_a[index];
                double[] values = new double[]{vertex.field_78243_a.field_72450_a, vertex.field_78243_a.field_72448_b, vertex.field_78243_a.field_72449_c};
                for (int axis = 0; axis < 3; ++axis) {
                    double fraction = (values[axis] - targetBounds[0][axis]) / (targetBounds[1][axis] - targetBounds[0][axis]);
                    if (axis == 1) {
                        fraction = (double)start + fraction * (double)(end - start);
                    }
                    values[axis] = sourceBounds[0][axis] + fraction * (sourceBounds[1][axis] - sourceBounds[0][axis]);
                }
                Vec3d offset = new Vec3d(values[0], values[1], values[2]).func_178788_d(first.field_78243_a);
                double horizontal = offset.func_72430_b(across) / across.func_189985_c();
                double vertical = offset.func_72430_b(down) / down.func_189985_c();
                float textureX = (float)((double)first.field_78241_b + horizontal * (double)(sourceFace.field_78239_a[1].field_78241_b - first.field_78241_b) + vertical * (double)(sourceFace.field_78239_a[3].field_78241_b - first.field_78241_b));
                float textureY = (float)((double)first.field_78242_c + horizontal * (double)(sourceFace.field_78239_a[1].field_78242_c - first.field_78242_c) + vertical * (double)(sourceFace.field_78239_a[3].field_78242_c - first.field_78242_c));
                face.field_78239_a[index] = vertex.func_78240_a(textureX, textureY);
            }
        }
        part.field_78804_l.set(0, replacement);
    }

    private static TexturedQuad[] faces(ModelBox box) {
        return (TexturedQuad[])ObfuscationReflectionHelper.getPrivateValue(ModelBox.class, (Object)box, (String)"field_78254_i");
    }

    private static Vec3d normal(TexturedQuad face) {
        Vec3d origin = face.field_78239_a[0].field_78243_a;
        return face.field_78239_a[1].field_78243_a.func_178788_d(origin).func_72431_c(face.field_78239_a[3].field_78243_a.func_178788_d(origin)).func_72432_b();
    }

    private static double[][] bounds(TexturedQuad[] faces) {
        double[][] result = new double[][]{{Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY}, {Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY}};
        for (TexturedQuad face : faces) {
            for (PositionTextureVertex vertex : face.field_78239_a) {
                double[] values = new double[]{vertex.field_78243_a.field_72450_a, vertex.field_78243_a.field_72448_b, vertex.field_78243_a.field_72449_c};
                for (int axis = 0; axis < 3; ++axis) {
                    result[0][axis] = Math.min(result[0][axis], values[axis]);
                    result[1][axis] = Math.max(result[1][axis], values[axis]);
                }
            }
        }
        return result;
    }
}

