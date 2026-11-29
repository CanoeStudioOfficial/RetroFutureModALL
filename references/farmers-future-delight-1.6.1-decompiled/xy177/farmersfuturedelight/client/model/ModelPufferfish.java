/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.math.MathHelper
 */
package xy177.farmersfuturedelight.client.model;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelPufferfish
extends ModelBase {
    private final List<ModelRenderer> parts = new ArrayList<ModelRenderer>();
    private ModelRenderer rightFin;
    private ModelRenderer leftFin;

    public ModelPufferfish(int state) {
        this.field_78090_t = 32;
        this.field_78089_u = 32;
        if (state == 0) {
            this.small();
        } else if (state == 1) {
            this.medium();
        } else {
            this.large();
        }
    }

    private void small() {
        this.part(0, 27, -1.5f, -2.0f, -1.5f, 3, 2, 3, 0.0f, 23.0f, 0.0f);
        this.part(24, 6, -1.5f, 0.0f, -1.5f, 1, 1, 1, 0.0f, 20.0f, 0.0f);
        this.part(28, 6, 0.5f, 0.0f, -1.5f, 1, 1, 1, 0.0f, 20.0f, 0.0f);
        this.part(-3, 0, -1.5f, 0.0f, 0.0f, 3, 0, 3, 0.0f, 22.0f, 1.5f);
        this.rightFin = this.part(25, 0, -1.0f, 0.0f, 0.0f, 1, 0, 2, -1.5f, 22.0f, -1.5f);
        this.leftFin = this.part(25, 0, 0.0f, 0.0f, 0.0f, 1, 0, 2, 1.5f, 22.0f, -1.5f);
    }

    private void medium() {
        this.part(12, 22, -2.5f, -5.0f, -2.5f, 5, 5, 5, 0.0f, 22.0f, 0.0f);
        this.rightFin = this.part(24, 0, -2.0f, 0.0f, 0.0f, 2, 0, 2, -2.5f, 18.0f, -1.5f);
        this.leftFin = this.part(24, 3, 0.0f, 0.0f, 0.0f, 2, 0, 2, 2.5f, 18.0f, -1.5f);
        this.rotated(19, 17, -2.5f, -1.0f, 0.0f, 5, 1, 0, 0.0f, 17.0f, -2.5f, 0.7853982f, 0.0f);
        this.rotated(11, 17, -2.5f, -1.0f, 0.0f, 5, 1, 0, 0.0f, 17.0f, 2.5f, -0.7853982f, 0.0f);
        this.rotated(5, 17, -1.0f, -5.0f, 0.0f, 1, 5, 0, -2.5f, 22.0f, -2.5f, 0.0f, -0.7853982f);
        this.rotated(9, 17, -1.0f, -5.0f, 0.0f, 1, 5, 0, -2.5f, 22.0f, 2.5f, 0.0f, 0.7853982f);
        this.rotated(1, 17, 0.0f, -5.0f, 0.0f, 1, 5, 0, 2.5f, 22.0f, 2.5f, 0.0f, -0.7853982f);
        this.rotated(1, 17, 0.0f, -5.0f, 0.0f, 1, 5, 0, 2.5f, 22.0f, -2.5f, 0.0f, 0.7853982f);
        this.rotated(18, 20, 0.0f, 0.0f, 0.0f, 5, 1, 0, -2.5f, 22.0f, 2.5f, 0.7853982f, 0.0f);
        this.rotated(17, 19, -2.5f, 0.0f, 0.0f, 5, 1, 1, 0.0f, 22.0f, -2.5f, -0.7853982f, 0.0f);
    }

    private void large() {
        this.part(0, 0, -4.0f, -8.0f, -4.0f, 8, 8, 8, 0.0f, 22.0f, 0.0f);
        this.rightFin = this.part(24, 0, -2.0f, 0.0f, -1.0f, 2, 1, 2, -4.0f, 15.0f, -2.0f);
        this.leftFin = this.part(24, 3, 0.0f, 0.0f, -1.0f, 2, 1, 2, 4.0f, 15.0f, -2.0f);
        this.rotated(15, 17, -4.0f, -1.0f, 0.0f, 8, 1, 0, 0.0f, 14.0f, -4.0f, 0.7853982f, 0.0f);
        this.part(14, 16, -4.0f, -1.0f, 0.0f, 8, 1, 1, 0.0f, 14.0f, 0.0f);
        this.rotated(23, 18, -4.0f, -1.0f, 0.0f, 8, 1, 0, 0.0f, 14.0f, 4.0f, -0.7853982f, 0.0f);
        this.rotated(5, 17, -1.0f, -8.0f, 0.0f, 1, 8, 0, -4.0f, 22.0f, -4.0f, 0.0f, -0.7853982f);
        this.rotated(1, 17, 0.0f, -8.0f, 0.0f, 1, 8, 0, 4.0f, 22.0f, -4.0f, 0.0f, 0.7853982f);
        this.rotated(15, 20, -4.0f, 0.0f, 0.0f, 8, 1, 0, 0.0f, 22.0f, -4.0f, -0.7853982f, 0.0f);
        this.part(15, 20, -4.0f, 0.0f, 0.0f, 8, 1, 0, 0.0f, 22.0f, 0.0f);
        this.rotated(15, 20, -4.0f, 0.0f, 0.0f, 8, 1, 0, 0.0f, 22.0f, 4.0f, 0.7853982f, 0.0f);
        this.rotated(9, 17, -1.0f, -8.0f, 0.0f, 1, 8, 0, -4.0f, 22.0f, 4.0f, 0.0f, 0.7853982f);
        this.rotated(9, 17, 0.0f, -8.0f, 0.0f, 1, 8, 0, 4.0f, 22.0f, 4.0f, 0.0f, -0.7853982f);
    }

    private ModelRenderer part(int u, int v, float x, float y, float z, int width, int height, int depth, float pivotX, float pivotY, float pivotZ) {
        ModelRenderer part = new ModelRenderer((ModelBase)this, u, v);
        part.func_78789_a(x, y, z, width, height, depth);
        part.func_78793_a(pivotX, pivotY, pivotZ);
        this.parts.add(part);
        return part;
    }

    private ModelRenderer rotated(int u, int v, float x, float y, float z, int width, int height, int depth, float pivotX, float pivotY, float pivotZ, float rotateX, float rotateY) {
        ModelRenderer part = this.part(u, v, x, y, z, width, height, depth, pivotX, pivotY, pivotZ);
        part.field_78795_f = rotateX;
        part.field_78796_g = rotateY;
        return part;
    }

    public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        this.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entity);
        for (ModelRenderer part : this.parts) {
            part.func_78785_a(scale);
        }
    }

    public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entity) {
        this.rightFin.field_78808_h = -0.2f + 0.4f * MathHelper.func_76126_a((float)(ageInTicks * 0.2f));
        this.leftFin.field_78808_h = 0.2f - 0.4f * MathHelper.func_76126_a((float)(ageInTicks * 0.2f));
    }
}

