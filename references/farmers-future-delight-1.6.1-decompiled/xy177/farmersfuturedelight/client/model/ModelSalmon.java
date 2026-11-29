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

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelSalmon
extends ModelBase {
    private final ModelRenderer frontBody;
    private final ModelRenderer rearBody;
    private final ModelRenderer head;
    private final ModelRenderer rightFin;
    private final ModelRenderer leftFin;

    public ModelSalmon() {
        this.field_78090_t = 32;
        this.field_78089_u = 32;
        this.frontBody = this.part(0, 0, -1.5f, -2.5f, 0.0f, 3, 5, 8, 0.0f, 20.0f, -7.2f);
        this.rearBody = this.part(0, 13, -1.5f, -2.5f, 0.0f, 3, 5, 8, 0.0f, 20.0f, 0.8f);
        this.head = this.part(22, 0, -1.0f, -2.0f, -3.0f, 2, 4, 3, 0.0f, 20.0f, -7.2f);
        ModelRenderer tail = this.part(20, 10, 0.0f, -2.5f, 0.0f, 0, 5, 6, 0.0f, 0.0f, 8.0f);
        this.rearBody.func_78792_a(tail);
        ModelRenderer frontTopFin = this.part(2, 1, 0.0f, 0.0f, 0.0f, 0, 2, 3, 0.0f, -4.5f, 5.0f);
        this.frontBody.func_78792_a(frontTopFin);
        ModelRenderer rearTopFin = this.part(0, 2, 0.0f, 0.0f, 0.0f, 0, 2, 4, 0.0f, -4.5f, -1.0f);
        this.rearBody.func_78792_a(rearTopFin);
        this.rightFin = this.part(-4, 0, -2.0f, 0.0f, 0.0f, 2, 0, 2, -1.5f, 21.5f, -7.2f);
        this.rightFin.field_78808_h = -0.7853982f;
        this.leftFin = this.part(0, 0, 0.0f, 0.0f, 0.0f, 2, 0, 2, 1.5f, 21.5f, -7.2f);
        this.leftFin.field_78808_h = 0.7853982f;
    }

    private ModelRenderer part(int u, int v, float x, float y, float z, int width, int height, int depth, float pivotX, float pivotY, float pivotZ) {
        ModelRenderer part = new ModelRenderer((ModelBase)this, u, v);
        part.func_78789_a(x, y, z, width, height, depth);
        part.func_78793_a(pivotX, pivotY, pivotZ);
        return part;
    }

    public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        this.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entity);
        this.frontBody.func_78785_a(scale);
        this.rearBody.func_78785_a(scale);
        this.head.func_78785_a(scale);
        this.rightFin.func_78785_a(scale);
        this.leftFin.func_78785_a(scale);
    }

    public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entity) {
        float amplitude = entity.func_70090_H() ? 1.0f : 1.3f;
        float speed = entity.func_70090_H() ? 1.0f : 1.7f;
        this.rearBody.field_78796_g = -amplitude * 0.25f * MathHelper.func_76126_a((float)(speed * 0.6f * ageInTicks));
    }
}

