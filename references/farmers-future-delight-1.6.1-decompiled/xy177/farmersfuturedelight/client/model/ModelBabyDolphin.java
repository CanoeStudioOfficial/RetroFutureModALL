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

public class ModelBabyDolphin
extends ModelBase {
    private final ModelRenderer body;
    private final ModelRenderer tail;
    private final ModelRenderer tailFin;

    public ModelBabyDolphin() {
        this.field_78090_t = 64;
        this.field_78089_u = 64;
        this.body = new ModelRenderer((ModelBase)this, 20, 0);
        this.body.func_78789_a(-3.0f, -2.5f, -4.0f, 6, 5, 8);
        this.body.func_78793_a(0.0f, 21.5f, 0.0f);
        ModelRenderer head = new ModelRenderer((ModelBase)this, 0, 0);
        head.func_78789_a(-3.0f, -3.5f, -4.0f, 6, 5, 4);
        head.func_78793_a(0.0f, 1.0f, -4.0f);
        this.body.func_78792_a(head);
        ModelRenderer nose = new ModelRenderer((ModelBase)this, 0, 9);
        nose.func_78789_a(-1.0f, -1.0f, -2.0f, 2, 2, 2);
        nose.func_78793_a(0.0f, 0.5f, -4.0f);
        head.func_78792_a(nose);
        ModelRenderer leftFin = new ModelRenderer((ModelBase)this, 34, 18);
        leftFin.func_78789_a(-0.5f, -1.5f, -0.5f, 1, 3, 6);
        leftFin.func_78793_a(1.8f, 0.85f, -2.6f);
        leftFin.field_78795_f = 0.8727f;
        leftFin.field_78808_h = 1.7017f;
        this.body.func_78792_a(leftFin);
        ModelRenderer rightFin = new ModelRenderer((ModelBase)this, 48, 18);
        rightFin.field_78809_i = true;
        rightFin.func_78789_a(-0.5f, -1.5f, -0.5f, 1, 3, 6);
        rightFin.func_78793_a(-1.8f, 0.85f, -2.6f);
        rightFin.field_78795_f = 0.8727f;
        rightFin.field_78808_h = -1.7017f;
        this.body.func_78792_a(rightFin);
        this.tail = new ModelRenderer((ModelBase)this, 0, 13);
        this.tail.func_78789_a(-2.0f, -1.5f, 0.0f, 4, 3, 7);
        this.tail.func_78793_a(0.0f, 1.0f, 4.0f);
        this.body.func_78792_a(this.tail);
        this.tailFin = new ModelRenderer((ModelBase)this, 22, 13);
        this.tailFin.func_78789_a(-4.0f, -0.5f, -1.0f, 8, 1, 4);
        this.tailFin.func_78793_a(0.0f, 0.0f, 6.0f);
        this.tail.func_78792_a(this.tailFin);
        ModelRenderer dorsalFin = new ModelRenderer((ModelBase)this, 42, 0);
        dorsalFin.func_78789_a(-0.5f, -1.0f, 1.0f, 1, 3, 4);
        dorsalFin.func_78793_a(0.0f, -1.0f, -2.7f);
        dorsalFin.field_78795_f = 0.8727f;
        this.body.func_78792_a(dorsalFin);
    }

    public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        this.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entity);
        this.body.func_78785_a(scale);
    }

    public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entity) {
        this.body.field_78795_f = headPitch * ((float)Math.PI / 180);
        this.body.field_78796_g = netHeadYaw * ((float)Math.PI / 180);
        this.tail.field_78795_f = 0.0f;
        this.tailFin.field_78795_f = 0.0f;
        if (entity.field_70159_w * entity.field_70159_w + entity.field_70179_y * entity.field_70179_y > 1.0E-7) {
            float wave = MathHelper.func_76134_b((float)(ageInTicks * 0.3f));
            this.body.field_78795_f += -0.05f - 0.05f * wave;
            this.tail.field_78795_f = -0.1f * wave;
            this.tailFin.field_78795_f = -0.2f * wave;
        }
    }
}

