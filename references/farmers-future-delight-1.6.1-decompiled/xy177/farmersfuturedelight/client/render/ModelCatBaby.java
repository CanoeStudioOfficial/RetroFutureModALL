/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.passive.EntityOcelot
 *  net.minecraft.util.math.MathHelper
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityOcelot;
import net.minecraft.util.math.MathHelper;
import xy177.farmersfuturedelight.common.entity.EntityCat;

public class ModelCatBaby
extends ModelBase {
    private final ModelRenderer head;
    private final ModelRenderer body;
    private final ModelRenderer tail;
    private final ModelRenderer leftHindLeg;
    private final ModelRenderer rightHindLeg;
    private final ModelRenderer leftFrontLeg;
    private final ModelRenderer rightFrontLeg;
    private float partialTicks;

    public ModelCatBaby() {
        this.field_78090_t = 32;
        this.field_78089_u = 32;
        this.head = new ModelRenderer((ModelBase)this, 0, 0);
        this.head.func_78789_a(-2.5f, -3.0f, -2.875f, 5, 4, 4);
        this.head.func_78793_a(0.0f, 20.0f, -3.125f);
        ModelRenderer leftEar = new ModelRenderer((ModelBase)this, 18, 0);
        leftEar.func_78789_a(-2.0f, -4.0f, -0.875f, 1, 1, 2);
        this.head.func_78792_a(leftEar);
        ModelRenderer rightEar = new ModelRenderer((ModelBase)this, 24, 0);
        rightEar.func_78789_a(1.0f, -4.0f, -0.875f, 1, 1, 2);
        this.head.func_78792_a(rightEar);
        ModelRenderer nose = new ModelRenderer((ModelBase)this, 18, 3);
        nose.func_78789_a(-1.5f, -1.0f, -3.875f, 3, 2, 1);
        this.head.func_78792_a(nose);
        this.leftFrontLeg = this.leg(18, 18, 1.0f, 22.0f, -1.5f);
        this.rightFrontLeg = this.leg(12, 18, -1.0f, 22.0f, -1.5f);
        this.leftHindLeg = this.leg(18, 22, 1.0f, 22.0f, 2.5f);
        this.rightHindLeg = this.leg(12, 22, -1.0f, 22.0f, 2.5f);
        this.body = new ModelRenderer((ModelBase)this, 0, 8);
        this.body.func_78789_a(-2.0f, -1.5f, -3.5f, 4, 3, 7);
        this.body.func_78793_a(0.0f, 20.5f, 0.5f);
        this.tail = new ModelRenderer((ModelBase)this, 0, 18);
        this.tail.func_78789_a(-0.5f, -0.107f, 0.0849f, 1, 1, 5);
        this.tail.func_78793_a(0.0f, 19.107f, 3.9151f);
        this.tail.field_78795_f = -0.567232f;
    }

    private ModelRenderer leg(int textureX, int textureY, float x, float y, float z) {
        ModelRenderer leg = new ModelRenderer((ModelBase)this, textureX, textureY);
        leg.func_78789_a(-0.5f, 0.0f, -1.0f, 1, 2, 2);
        leg.func_78793_a(x, y, z);
        return leg;
    }

    public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        this.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entity);
        this.head.func_78785_a(scale);
        this.body.func_78785_a(scale);
        this.tail.func_78785_a(scale);
        this.leftHindLeg.func_78785_a(scale);
        this.rightHindLeg.func_78785_a(scale);
        this.leftFrontLeg.func_78785_a(scale);
        this.rightFrontLeg.func_78785_a(scale);
    }

    public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale, Entity entity) {
        float lying;
        EntityOcelot cat = (EntityOcelot)entity;
        this.head.field_78795_f = headPitch * ((float)Math.PI / 180);
        this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180);
        if (!cat.func_70906_o()) {
            this.leftHindLeg.field_78795_f = MathHelper.func_76134_b((float)(limbSwing * 0.6662f)) * limbSwingAmount;
            this.rightHindLeg.field_78795_f = MathHelper.func_76134_b((float)(limbSwing * 0.6662f + (float)Math.PI)) * limbSwingAmount;
            this.leftFrontLeg.field_78795_f = MathHelper.func_76134_b((float)(limbSwing * 0.6662f + (float)Math.PI)) * limbSwingAmount;
            this.rightFrontLeg.field_78795_f = MathHelper.func_76134_b((float)(limbSwing * 0.6662f)) * limbSwingAmount;
            this.tail.field_78795_f = -0.567232f + 0.7853982f * MathHelper.func_76134_b((float)limbSwing) * limbSwingAmount;
        }
        float f = lying = cat instanceof EntityCat ? ((EntityCat)cat).getLieDownAmount(this.partialTicks) : 0.0f;
        if (lying > 0.0f) {
            this.body.field_78800_c += 1.0f;
            this.head.field_78795_f = ModelCatBaby.lerpAngle(lying, this.head.field_78795_f, 0.17453292f);
            this.head.field_78808_h = ModelCatBaby.lerpAngle(lying, this.head.field_78808_h, -1.3089969f);
            this.head.field_78800_c += 1.5f;
            this.head.field_78797_d += 0.75f;
            this.head.field_78798_e -= 0.5f;
            this.rightFrontLeg.field_78795_f = -0.7853982f;
            this.rightFrontLeg.field_78800_c += 3.5f;
            this.rightFrontLeg.field_78797_d -= 0.5f;
            this.leftFrontLeg.field_78795_f = -1.5707964f;
            this.leftFrontLeg.field_78800_c += 1.5f;
            this.leftFrontLeg.field_78797_d -= 1.0f;
            this.leftFrontLeg.field_78798_e -= 2.0f;
            this.rightHindLeg.field_78795_f = 0.6981317f;
            this.rightHindLeg.field_78796_g = 0.34906584f;
            this.rightHindLeg.field_78808_h = -0.34906584f;
            this.rightHindLeg.field_78800_c += 2.5f;
            this.rightHindLeg.field_78797_d -= 0.25f;
            this.rightHindLeg.field_78798_e += 0.5f;
            this.leftHindLeg.field_78800_c += 1.5f;
            this.leftHindLeg.field_78798_e -= 1.0f;
            this.tail.field_78795_f = this.tail.field_78795_f + ModelCatBaby.lerpAngle(cat instanceof EntityCat ? ((EntityCat)cat).getLieDownTailAmount(this.partialTicks) : 0.0f, this.tail.field_78795_f, -0.5235988f);
            this.tail.field_78808_h -= 0.17453292f * lying;
            this.tail.field_78800_c += lying;
            this.tail.field_78797_d += 0.5f * lying;
            this.tail.field_78798_e -= 0.25f * lying;
        }
        this.head.field_78795_f = ModelCatBaby.lerpAngle(cat instanceof EntityCat ? ((EntityCat)cat).getRelaxStateOneAmount(this.partialTicks) : 0.0f, this.head.field_78795_f, -0.58177644f);
    }

    public void func_78086_a(EntityLivingBase entity, float limbSwing, float limbSwingAmount, float partialTickTime) {
        EntityOcelot cat = (EntityOcelot)entity;
        this.partialTicks = partialTickTime;
        this.head.field_78800_c = 0.0f;
        this.head.field_78797_d = 20.0f;
        this.head.field_78798_e = -3.125f;
        this.body.field_78800_c = 0.0f;
        this.body.field_78797_d = 20.5f;
        this.body.field_78798_e = 0.5f;
        this.tail.field_78800_c = 0.0f;
        this.tail.field_78797_d = 19.107f;
        this.tail.field_78798_e = 3.9151f;
        this.leftFrontLeg.field_78800_c = 1.0f;
        this.leftFrontLeg.field_78797_d = 22.0f;
        this.leftFrontLeg.field_78798_e = -1.5f;
        this.rightFrontLeg.field_78800_c = -1.0f;
        this.rightFrontLeg.field_78797_d = 22.0f;
        this.rightFrontLeg.field_78798_e = -1.5f;
        this.leftHindLeg.field_78800_c = 1.0f;
        this.leftHindLeg.field_78797_d = 22.0f;
        this.leftHindLeg.field_78798_e = 2.5f;
        this.rightHindLeg.field_78800_c = -1.0f;
        this.rightHindLeg.field_78797_d = 22.0f;
        this.rightHindLeg.field_78798_e = 2.5f;
        this.head.field_78796_g = 0.0f;
        this.head.field_78808_h = 0.0f;
        this.body.field_78795_f = 0.0f;
        this.tail.field_78795_f = -0.567232f;
        this.tail.field_78796_g = 0.0f;
        this.tail.field_78808_h = 0.0f;
        this.leftFrontLeg.field_78795_f = 0.0f;
        this.rightFrontLeg.field_78795_f = 0.0f;
        this.leftHindLeg.field_78795_f = 0.0f;
        this.rightHindLeg.field_78795_f = 0.0f;
        this.rightHindLeg.field_78796_g = 0.0f;
        this.rightHindLeg.field_78808_h = 0.0f;
        if (cat.func_70906_o()) {
            this.body.field_78795_f -= 0.43633232f;
            this.body.field_78797_d += 1.25f;
            this.head.field_78798_e += 0.75f;
            this.tail.field_78795_f += 0.5454154f;
            this.tail.field_78797_d += 4.0f;
            this.tail.field_78798_e -= 0.9f;
            this.leftHindLeg.field_78798_e -= 0.9f;
            this.rightHindLeg.field_78798_e -= 0.9f;
        }
    }

    private static float lerpAngle(float amount, float start, float end) {
        return start + MathHelper.func_76142_g((float)(end - start)) * amount;
    }
}

