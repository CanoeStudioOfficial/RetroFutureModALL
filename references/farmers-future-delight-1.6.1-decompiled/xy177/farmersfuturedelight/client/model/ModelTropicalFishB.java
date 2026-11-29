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

public class ModelTropicalFishB
extends ModelBase {
    private final ModelRenderer body;
    private final ModelRenderer tail;
    private final ModelRenderer rightFin;
    private final ModelRenderer leftFin;
    private final ModelRenderer topFin;
    private final ModelRenderer bottomFin;

    public ModelTropicalFishB() {
        this(0.0f);
    }

    public ModelTropicalFishB(float scale) {
        this.field_78090_t = 32;
        this.field_78089_u = 32;
        this.body = this.part(0, 20, -1.0f, -3.0f, -3.0f, 2, 6, 6, scale, 0.0f, 19.0f, 0.0f);
        this.tail = this.part(21, 16, 0.0f, -3.0f, 0.0f, 0, 6, 5, scale, 0.0f, 19.0f, 3.0f);
        this.rightFin = this.part(2, 16, -2.0f, 0.0f, 0.0f, 2, 2, 0, scale, -1.0f, 20.0f, 0.0f);
        this.rightFin.field_78796_g = 0.7853982f;
        this.leftFin = this.part(2, 12, 0.0f, 0.0f, 0.0f, 2, 2, 0, scale, 1.0f, 20.0f, 0.0f);
        this.leftFin.field_78796_g = -0.7853982f;
        this.topFin = this.part(20, 11, 0.0f, -4.0f, 0.0f, 0, 4, 6, scale, 0.0f, 16.0f, -3.0f);
        this.bottomFin = this.part(20, 21, 0.0f, 0.0f, 0.0f, 0, 4, 6, scale, 0.0f, 22.0f, -3.0f);
    }

    private ModelRenderer part(int u, int v, float x, float y, float z, int width, int height, int depth, float scale, float pivotX, float pivotY, float pivotZ) {
        ModelRenderer part = new ModelRenderer((ModelBase)this, u, v);
        part.func_78790_a(x, y, z, width, height, depth, scale);
        part.func_78793_a(pivotX, pivotY, pivotZ);
        return part;
    }

    public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        this.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entity);
        this.body.func_78785_a(scale);
        this.tail.func_78785_a(scale);
        this.rightFin.func_78785_a(scale);
        this.leftFin.func_78785_a(scale);
        this.topFin.func_78785_a(scale);
        this.bottomFin.func_78785_a(scale);
    }

    public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entity) {
        float speed = entity.func_70090_H() ? 1.0f : 1.5f;
        this.tail.field_78796_g = -speed * 0.45f * MathHelper.func_76126_a((float)(0.6f * ageInTicks));
    }
}

