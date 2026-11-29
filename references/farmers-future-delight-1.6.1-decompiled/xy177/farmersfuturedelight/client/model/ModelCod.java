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

public class ModelCod
extends ModelBase {
    private final ModelRenderer body;
    private final ModelRenderer head;
    private final ModelRenderer headFront;
    private final ModelRenderer rightFin;
    private final ModelRenderer leftFin;
    private final ModelRenderer tail;
    private final ModelRenderer topFin;

    public ModelCod() {
        this.field_78090_t = 32;
        this.field_78089_u = 32;
        this.body = this.part(0, 0, -1.0f, -2.0f, 0.0f, 2, 4, 7, 0.0f, 22.0f, 0.0f);
        this.head = this.part(11, 0, -1.0f, -2.0f, -3.0f, 2, 4, 3, 0.0f, 22.0f, 0.0f);
        this.headFront = this.part(0, 0, -1.0f, -2.0f, -1.0f, 2, 3, 1, 0.0f, 22.0f, -3.0f);
        this.rightFin = this.part(22, 1, -2.0f, 0.0f, -1.0f, 2, 0, 2, -1.0f, 23.0f, 0.0f);
        this.rightFin.field_78808_h = -0.7853982f;
        this.leftFin = this.part(22, 4, 0.0f, 0.0f, -1.0f, 2, 0, 2, 1.0f, 23.0f, 0.0f);
        this.leftFin.field_78808_h = 0.7853982f;
        this.tail = this.part(22, 3, 0.0f, -2.0f, 0.0f, 0, 4, 4, 0.0f, 22.0f, 7.0f);
        this.topFin = this.part(20, -6, 0.0f, -1.0f, -1.0f, 0, 1, 6, 0.0f, 20.0f, 0.0f);
    }

    private ModelRenderer part(int u, int v, float x, float y, float z, int width, int height, int depth, float pivotX, float pivotY, float pivotZ) {
        ModelRenderer part = new ModelRenderer((ModelBase)this, u, v);
        part.func_78789_a(x, y, z, width, height, depth);
        part.func_78793_a(pivotX, pivotY, pivotZ);
        return part;
    }

    public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        this.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entity);
        this.body.func_78785_a(scale);
        this.head.func_78785_a(scale);
        this.headFront.func_78785_a(scale);
        this.rightFin.func_78785_a(scale);
        this.leftFin.func_78785_a(scale);
        this.tail.func_78785_a(scale);
        this.topFin.func_78785_a(scale);
    }

    public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entity) {
        float speed = entity.func_70090_H() ? 1.0f : 1.5f;
        this.tail.field_78796_g = -speed * 0.45f * MathHelper.func_76126_a((float)(0.6f * ageInTicks));
    }
}

