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
import xy177.farmersfuturedelight.common.entity.EntityDolphin;

public class ModelDolphin
extends ModelBase {
    private final ModelRenderer body;
    private final ModelRenderer tail;
    private final ModelRenderer tailFin;

    public ModelDolphin() {
        this.field_78090_t = 64;
        this.field_78089_u = 64;
        this.body = new ModelRenderer((ModelBase)this, 22, 0);
        this.body.func_78789_a(-4.0f, -7.0f, 0.0f, 8, 7, 13);
        this.body.func_78793_a(0.0f, 22.0f, -5.0f);
        ModelRenderer dorsalFin = new ModelRenderer((ModelBase)this, 51, 0);
        dorsalFin.func_78789_a(-0.5f, 0.0f, 8.0f, 1, 4, 5);
        dorsalFin.field_78795_f = 1.0471976f;
        this.body.func_78792_a(dorsalFin);
        ModelRenderer rightFin = new ModelRenderer((ModelBase)this, 48, 20);
        rightFin.field_78809_i = true;
        rightFin.func_78789_a(-0.5f, -4.0f, 0.0f, 1, 4, 7);
        rightFin.func_78793_a(2.0f, -2.0f, 4.0f);
        rightFin.field_78795_f = 1.0471976f;
        rightFin.field_78808_h = 2.0943952f;
        this.body.func_78792_a(rightFin);
        ModelRenderer leftFin = new ModelRenderer((ModelBase)this, 48, 20);
        leftFin.func_78789_a(-0.5f, -4.0f, 0.0f, 1, 4, 7);
        leftFin.func_78793_a(-2.0f, -2.0f, 4.0f);
        leftFin.field_78795_f = 1.0471976f;
        leftFin.field_78808_h = -2.0943952f;
        this.body.func_78792_a(leftFin);
        this.tail = new ModelRenderer((ModelBase)this, 0, 19);
        this.tail.func_78789_a(-2.0f, -2.5f, 0.0f, 4, 5, 11);
        this.tail.func_78793_a(0.0f, -2.5f, 11.0f);
        this.tail.field_78795_f = -0.10471976f;
        this.body.func_78792_a(this.tail);
        this.tailFin = new ModelRenderer((ModelBase)this, 19, 20);
        this.tailFin.func_78789_a(-5.0f, -0.5f, 0.0f, 10, 1, 6);
        this.tailFin.func_78793_a(0.0f, 0.0f, 9.0f);
        this.tail.func_78792_a(this.tailFin);
        ModelRenderer head = new ModelRenderer((ModelBase)this, 0, 0);
        head.func_78789_a(-4.0f, -3.0f, -3.0f, 8, 7, 6);
        head.func_78793_a(0.0f, -4.0f, -3.0f);
        ModelRenderer nose = new ModelRenderer((ModelBase)this, 0, 13);
        nose.func_78789_a(-1.0f, 2.0f, -7.0f, 2, 2, 4);
        head.func_78792_a(nose);
        this.body.func_78792_a(head);
    }

    public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        this.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entity);
        this.body.func_78785_a(scale);
    }

    public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entity) {
        this.body.field_78795_f = headPitch * ((float)Math.PI / 180);
        this.body.field_78796_g = netHeadYaw * ((float)Math.PI / 180);
        this.tail.field_78795_f = -0.10471976f;
        this.tailFin.field_78795_f = 0.0f;
        if (entity instanceof EntityDolphin && entity.field_70159_w * entity.field_70159_w + entity.field_70179_y * entity.field_70179_y > 1.0E-7) {
            float wave = MathHelper.func_76134_b((float)(ageInTicks * 0.3f));
            this.body.field_78795_f += -0.05f - 0.05f * wave;
            this.tail.field_78795_f = -0.1f * wave;
            this.tailFin.field_78795_f = -0.2f * wave;
        }
    }
}

