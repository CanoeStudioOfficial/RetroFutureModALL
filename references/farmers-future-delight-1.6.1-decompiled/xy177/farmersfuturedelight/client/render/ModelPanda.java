/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.util.math.MathHelper
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.MathHelper;
import xy177.farmersfuturedelight.common.entity.EntityPanda;

public class ModelPanda
extends ModelBase {
    public final ModelRenderer head;
    private final ModelRenderer body;
    private final ModelRenderer rightHindLeg;
    private final ModelRenderer leftHindLeg;
    private final ModelRenderer rightFrontLeg;
    private final ModelRenderer leftFrontLeg;
    private final boolean baby;
    private float partialTicks;

    public ModelPanda() {
        this(false);
    }

    ModelPanda(boolean baby) {
        this.baby = baby;
        this.field_78090_t = 64;
        this.field_78089_u = 64;
        if (baby) {
            this.head = new ModelRenderer((ModelBase)this, 0, 0);
            this.head.func_78789_a(-3.5f, -3.0f, -5.0f, 7, 6, 5);
            this.head.func_78784_a(24, 6).func_78789_a(-2.0f, 1.0f, -6.0f, 4, 2, 1);
            this.head.func_78784_a(24, 0).func_78789_a(-4.5f, -4.0f, -3.5f, 3, 3, 1);
            this.head.func_78784_a(33, 0).func_78789_a(1.5f, -4.0f, -3.5f, 3, 3, 1);
            this.body = new ModelRenderer((ModelBase)this, 0, 11);
            this.body.func_78789_a(-4.5f, -3.5f, -5.5f, 9, 7, 11);
        } else {
            this.head = new ModelRenderer((ModelBase)this, 0, 6);
            this.head.func_78789_a(-6.5f, -5.0f, -4.0f, 13, 10, 9);
            this.head.func_78784_a(45, 16).func_78789_a(-3.5f, 0.0f, -6.0f, 7, 5, 2);
            this.head.func_78784_a(52, 25).func_78789_a(3.5f, -8.0f, -1.0f, 5, 4, 1);
            this.head.func_78784_a(52, 25).func_78789_a(-8.5f, -8.0f, -1.0f, 5, 4, 1);
            this.body = new ModelRenderer((ModelBase)this, 0, 25);
            this.body.func_78789_a(-9.5f, -13.0f, -6.5f, 19, 26, 13);
        }
        this.rightHindLeg = this.createLeg(false, false);
        this.leftHindLeg = this.createLeg(true, false);
        this.rightFrontLeg = this.createLeg(false, true);
        this.leftFrontLeg = this.createLeg(true, true);
    }

    private ModelRenderer createLeg(boolean left, boolean front) {
        ModelRenderer leg = new ModelRenderer((ModelBase)this, this.baby ? (left ? 12 : 0) : 40, this.baby ? (front ? 29 : 34) : 0);
        if (this.baby) {
            leg.func_78789_a(-1.5f, 0.0f, -1.5f, 3, 2, 3);
        } else {
            leg.func_78789_a(-3.0f, 0.0f, -3.0f, 6, 9, 6);
        }
        return leg;
    }

    public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        this.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entity);
        this.head.func_78785_a(scale);
        this.body.func_78785_a(scale);
        this.rightHindLeg.func_78785_a(scale);
        this.leftHindLeg.func_78785_a(scale);
        this.rightFrontLeg.func_78785_a(scale);
        this.leftFrontLeg.func_78785_a(scale);
    }

    public void func_78086_a(EntityLivingBase entity, float limbSwing, float limbSwingAmount, float partialTickTime) {
        this.partialTicks = partialTickTime;
    }

    public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale, Entity entity) {
        float walk;
        EntityPanda panda = (EntityPanda)entity;
        float sitting = panda.getSitAmount(this.partialTicks);
        float onBack = panda.getOnBackAmount(this.partialTicks);
        float rolling = this.baby ? 0.0f : panda.getRollAmount(this.partialTicks);
        this.head.func_78793_a(0.0f, this.baby ? 19.0f : 11.5f, this.baby ? -3.0f : -17.0f);
        this.body.func_78793_a(0.0f, this.baby ? 18.5f : 10.0f, this.baby ? 2.5f : 0.0f);
        this.body.field_78795_f = this.baby ? 0.0f : 1.5707964f;
        this.rightHindLeg.func_78793_a(this.baby ? -3.0f : -5.5f, this.baby ? 22.0f : 15.0f, this.baby ? 6.5f : 9.0f);
        this.leftHindLeg.func_78793_a(this.baby ? 3.0f : 5.5f, this.baby ? 22.0f : 15.0f, this.baby ? 6.5f : 9.0f);
        this.rightFrontLeg.func_78793_a(this.baby ? -3.0f : -5.5f, this.baby ? 22.0f : 15.0f, this.baby ? -1.5f : -9.0f);
        this.leftFrontLeg.func_78793_a(this.baby ? 3.0f : 5.5f, this.baby ? 22.0f : 15.0f, this.baby ? -1.5f : -9.0f);
        this.head.field_78795_f = headPitch * ((float)Math.PI / 180);
        this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180);
        this.head.field_78808_h = 0.0f;
        this.rightHindLeg.field_78795_f = walk = MathHelper.func_76134_b((float)(limbSwing * 0.6662f)) * 1.4f * limbSwingAmount;
        this.leftHindLeg.field_78795_f = MathHelper.func_76134_b((float)(limbSwing * 0.6662f + (float)Math.PI)) * 1.4f * limbSwingAmount;
        this.rightFrontLeg.field_78795_f = MathHelper.func_76134_b((float)(limbSwing * 0.6662f + (float)Math.PI)) * 1.4f * limbSwingAmount;
        this.leftFrontLeg.field_78795_f = walk;
        this.rightHindLeg.field_78808_h = 0.0f;
        this.leftHindLeg.field_78808_h = 0.0f;
        this.rightFrontLeg.field_78808_h = 0.0f;
        this.leftFrontLeg.field_78808_h = 0.0f;
        if (panda.isSneezing()) {
            int sneezeTicks = panda.getSneezeTicks();
            if (sneezeTicks < 15) {
                this.head.field_78795_f = -0.7853982f * (float)sneezeTicks / 14.0f;
            } else if (sneezeTicks < 20) {
                this.head.field_78795_f = -0.7853982f + 0.7853982f * (float)(sneezeTicks - 15) / 5.0f;
            }
        }
        if (panda.getUnhappyTicks() > 0) {
            this.head.field_78796_g = 0.35f * MathHelper.func_76126_a((float)(0.6f * ageInTicks));
            this.head.field_78808_h = 0.35f * MathHelper.func_76126_a((float)(0.6f * ageInTicks));
            this.rightFrontLeg.field_78795_f = -0.75f * MathHelper.func_76126_a((float)(0.3f * ageInTicks));
            this.leftFrontLeg.field_78795_f = 0.75f * MathHelper.func_76126_a((float)(0.3f * ageInTicks));
        }
        if (sitting > 0.0f) {
            this.body.field_78795_f = ModelPanda.lerp(sitting, this.body.field_78795_f, this.baby ? 0.17453292f : 1.7407963f);
            if (this.baby) {
                this.body.field_78798_e = ModelPanda.lerp(sitting, this.body.field_78798_e, -1.5f);
                this.head.field_78798_e = ModelPanda.lerp(sitting, this.head.field_78798_e, -11.5f);
                this.head.field_78797_d = ModelPanda.lerp(sitting, this.head.field_78797_d, 17.5f);
                this.rightFrontLeg.field_78798_e = ModelPanda.lerp(sitting, this.rightFrontLeg.field_78798_e, -5.0f);
                this.leftFrontLeg.field_78798_e = ModelPanda.lerp(sitting, this.leftFrontLeg.field_78798_e, -5.0f);
                this.rightHindLeg.field_78798_e = ModelPanda.lerp(sitting, this.rightHindLeg.field_78798_e, 3.0f);
                this.leftHindLeg.field_78798_e = ModelPanda.lerp(sitting, this.leftHindLeg.field_78798_e, 3.0f);
            } else {
                this.head.field_78795_f = ModelPanda.lerp(sitting, this.head.field_78795_f, 1.5707964f);
            }
            this.rightFrontLeg.field_78808_h = -0.27079642f;
            this.leftFrontLeg.field_78808_h = 0.27079642f;
            this.rightHindLeg.field_78808_h = 0.5707964f;
            this.leftHindLeg.field_78808_h = -0.5707964f;
            if (panda.isEating()) {
                this.head.field_78795_f = 1.5707964f + 0.2f * MathHelper.func_76126_a((float)(ageInTicks * 0.6f));
                this.rightFrontLeg.field_78795_f = -0.4f - 0.2f * MathHelper.func_76126_a((float)(ageInTicks * 0.6f));
                this.leftFrontLeg.field_78795_f = -0.4f - 0.2f * MathHelper.func_76126_a((float)(ageInTicks * 0.6f));
            }
            if (panda.isScared()) {
                this.head.field_78795_f = 2.1707964f;
                this.rightFrontLeg.field_78795_f = -0.9f;
                this.leftFrontLeg.field_78795_f = -0.9f;
            }
        }
        if (onBack > 0.0f) {
            float movement = MathHelper.func_76126_a((float)(ageInTicks * 0.15f));
            this.rightHindLeg.field_78795_f = -0.6f * movement;
            this.leftHindLeg.field_78795_f = 0.6f * movement;
            this.rightFrontLeg.field_78795_f = 0.3f * MathHelper.func_76126_a((float)(ageInTicks * 0.25f));
            this.leftFrontLeg.field_78795_f = -0.3f * MathHelper.func_76126_a((float)(ageInTicks * 0.25f));
            this.head.field_78795_f = ModelPanda.lerp(onBack, this.head.field_78795_f, 1.5707964f);
        }
        if (rolling > 0.0f) {
            this.head.field_78795_f = ModelPanda.lerp(rolling, this.head.field_78795_f, 2.0561945f);
            float movement = MathHelper.func_76126_a((float)(ageInTicks * 0.5f));
            this.rightHindLeg.field_78795_f = -0.5f * movement;
            this.leftHindLeg.field_78795_f = 0.5f * movement;
            this.rightFrontLeg.field_78795_f = 0.5f * movement;
            this.leftFrontLeg.field_78795_f = -0.5f * movement;
        }
    }

    private static float lerp(float amount, float start, float end) {
        return start + (end - start) * amount;
    }
}

