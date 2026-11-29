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
import xy177.farmersfuturedelight.common.entity.EntityHoglin;

public final class ModelHoglin
extends ModelBase {
    private final boolean baby;
    private final ModelRenderer head;
    private final ModelRenderer body;
    private final ModelRenderer rightEar;
    private final ModelRenderer leftEar;
    private final ModelRenderer rightFrontLeg;
    private final ModelRenderer leftFrontLeg;
    private final ModelRenderer rightHindLeg;
    private final ModelRenderer leftHindLeg;

    public ModelHoglin(boolean baby) {
        this.baby = baby;
        this.field_78090_t = baby ? 64 : 128;
        this.field_78089_u = 64;
        if (baby) {
            this.head = this.part(0, 0, 0.0f, 13.0f, -7.0f);
            this.head.func_78789_a(-5.0f, -2.2605f, -10.547f, 10, 4, 12);
            this.head.func_78784_a(44, 29).func_78789_a(-7.0f, -4.0981f, -8.4879f, 2, 5, 2);
            this.head.func_78784_a(52, 29).func_78789_a(5.0f, -4.0981f, -8.4879f, 2, 5, 2);
            this.body = this.part(0, 16, 0.0f, 24.0f, 0.0f);
            this.body.func_78790_a(-4.0f, -14.0f, -7.0f, 8, 8, 14, 0.02f);
            this.body.func_78784_a(24, 39).func_78790_a(0.0f, -18.0f, -8.0f, 0, 6, 11, 0.02f);
            this.rightEar = this.part(32, 5, -5.0f, -1.0f, -1.5f);
            this.rightEar.func_78789_a(-5.1f, -0.5f, -2.0f, 6, 1, 4);
            this.leftEar = this.part(32, 0, 5.0f, -1.0f, -1.5f);
            this.leftEar.field_78809_i = true;
            this.leftEar.func_78789_a(-0.9f, -0.5f, -2.0f, 6, 1, 4);
            this.rightFrontLeg = this.leg(0, 38, -2.5f, 18.0f, -4.5f, 3, 6);
            this.leftFrontLeg = this.leg(12, 38, 2.5f, 18.0f, -4.5f, 3, 6);
            this.rightHindLeg = this.leg(0, 47, -2.5f, 18.0f, 4.5f, 3, 6);
            this.leftHindLeg = this.leg(12, 47, 2.5f, 18.0f, 4.5f, 3, 6);
        } else {
            this.body = this.part(1, 1, 0.0f, 7.0f, 0.0f);
            this.body.func_78789_a(-8.0f, -7.0f, -13.0f, 16, 14, 26);
            ModelRenderer mane = this.part(90, 33, 0.0f, -14.0f, -7.0f);
            mane.func_78790_a(0.0f, 0.0f, -9.0f, 0, 10, 19, 0.001f);
            this.body.func_78792_a(mane);
            this.head = this.part(61, 1, 0.0f, 2.0f, -12.0f);
            this.head.func_78789_a(-7.0f, -3.0f, -19.0f, 14, 6, 19);
            this.rightEar = this.part(1, 1, -6.0f, -2.0f, -3.0f);
            this.rightEar.func_78789_a(-6.0f, -1.0f, -2.0f, 6, 1, 4);
            this.leftEar = this.part(1, 6, 6.0f, -2.0f, -3.0f);
            this.leftEar.func_78789_a(0.0f, -1.0f, -2.0f, 6, 1, 4);
            ModelRenderer rightHorn = this.part(10, 13, -7.0f, 2.0f, -12.0f);
            rightHorn.func_78789_a(-1.0f, -11.0f, -1.0f, 2, 11, 2);
            this.head.func_78792_a(rightHorn);
            ModelRenderer leftHorn = this.part(1, 13, 7.0f, 2.0f, -12.0f);
            leftHorn.func_78789_a(-1.0f, -11.0f, -1.0f, 2, 11, 2);
            this.head.func_78792_a(leftHorn);
            this.rightFrontLeg = this.leg(66, 42, -4.0f, 10.0f, -8.5f, 6, 14);
            this.leftFrontLeg = this.leg(41, 42, 4.0f, 10.0f, -8.5f, 6, 14);
            this.rightHindLeg = this.leg(21, 45, -5.0f, 13.0f, 10.0f, 5, 11);
            this.leftHindLeg = this.leg(0, 45, 5.0f, 13.0f, 10.0f, 5, 11);
        }
        this.head.func_78792_a(this.rightEar);
        this.head.func_78792_a(this.leftEar);
    }

    private ModelRenderer part(int textureX, int textureY, float posX, float posY, float posZ) {
        ModelRenderer part = new ModelRenderer((ModelBase)this, textureX, textureY);
        part.func_78793_a(posX, posY, posZ);
        return part;
    }

    private ModelRenderer leg(int textureX, int textureY, float posX, float posY, float posZ, int width, int height) {
        ModelRenderer leg = this.part(textureX, textureY, posX, posY, posZ);
        leg.func_78789_a((float)(-width) / 2.0f, 0.0f, (float)(-width) / 2.0f, width, height, width);
        return leg;
    }

    public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        this.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entity);
        this.body.func_78785_a(scale);
        this.head.func_78785_a(scale);
        this.rightFrontLeg.func_78785_a(scale);
        this.leftFrontLeg.func_78785_a(scale);
        this.rightHindLeg.func_78785_a(scale);
        this.leftHindLeg.func_78785_a(scale);
    }

    public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale, Entity entity) {
        EntityHoglin hoglin = (EntityHoglin)entity;
        this.rightEar.field_78808_h = -0.6981317f - limbSwingAmount * MathHelper.func_76126_a((float)limbSwing);
        this.leftEar.field_78808_h = 0.6981317f + limbSwingAmount * MathHelper.func_76126_a((float)limbSwing);
        this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180);
        float attack = 1.0f - (float)MathHelper.func_76130_a((int)(10 - 2 * hoglin.getAttackAnimationRemainingTicks())) / 10.0f;
        this.head.field_78795_f = 0.87266463f + attack * -1.2217305f;
        this.head.field_78797_d = this.baby ? 13.0f + attack * 2.5f : 2.0f;
        this.rightFrontLeg.field_78795_f = MathHelper.func_76134_b((float)limbSwing) * 1.2f * limbSwingAmount;
        this.rightHindLeg.field_78795_f = this.leftFrontLeg.field_78795_f = MathHelper.func_76134_b((float)(limbSwing + (float)Math.PI)) * 1.2f * limbSwingAmount;
        this.leftHindLeg.field_78795_f = this.rightFrontLeg.field_78795_f;
    }
}

