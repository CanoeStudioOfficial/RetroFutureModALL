/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.util.math.MathHelper
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.MathHelper;
import xy177.farmersfuturedelight.common.entity.EntityFox;

public class ModelFox
extends ModelBase {
    final ModelRenderer head;
    private final ModelRenderer body;
    private final ModelRenderer tail;
    private final ModelRenderer[] legs = new ModelRenderer[4];
    private final boolean baby;
    private float partialTicks;
    private float babyLegStretch = 1.0f;

    public ModelFox() {
        this(false);
    }

    ModelFox(boolean baby) {
        this.baby = baby;
        this.field_78090_t = baby ? 32 : 48;
        this.field_78089_u = 32;
        if (baby) {
            this.head = new ModelRenderer((ModelBase)this, 0, 0);
            this.head.func_78789_a(-3.0f, -2.125f, -5.125f, 6, 5, 5);
            this.head.func_78784_a(18, 20).func_78789_a(-1.0f, 0.875f, -7.125f, 2, 2, 2);
            this.head.func_78784_a(22, 8).func_78789_a(-3.0f, -4.125f, -4.125f, 2, 2, 1);
            this.head.func_78784_a(22, 11).func_78789_a(1.0f, -4.125f, -4.125f, 2, 2, 1);
            this.body = new ModelRenderer((ModelBase)this, 0, 10);
            this.body.func_78789_a(-2.5f, -2.0f, -3.0f, 5, 4, 6);
            this.tail = new ModelRenderer((ModelBase)this, 0, 20);
            this.tail.func_78789_a(-1.5f, -1.48f, -1.0f, 3, 3, 6);
        } else {
            this.head = new ModelRenderer((ModelBase)this, 1, 5);
            this.head.func_78789_a(-3.0f, -2.0f, -5.0f, 8, 6, 6);
            this.head.func_78784_a(8, 1).func_78789_a(-3.0f, -4.0f, -4.0f, 2, 2, 1);
            this.head.func_78784_a(15, 1).func_78789_a(3.0f, -4.0f, -4.0f, 2, 2, 1);
            this.head.func_78784_a(6, 18).func_78789_a(-1.0f, 2.01f, -8.0f, 4, 2, 3);
            this.body = new ModelRenderer((ModelBase)this, 24, 15);
            this.body.func_78789_a(-3.0f, 3.999f, -3.5f, 6, 11, 6);
            this.tail = new ModelRenderer((ModelBase)this, 30, 0);
            this.tail.func_78789_a(2.0f, 0.0f, -1.0f, 4, 9, 5);
        }
        this.body.func_78792_a(this.tail);
        for (int index = 0; index < this.legs.length; ++index) {
            if (baby) {
                this.legs[index] = new ModelRenderer((ModelBase)this);
                BabyLeg foot = new BabyLeg(22, index % 2 == 0 ? 4 : 0);
                foot.func_78789_a(-1.0f, 0.0f, -1.0f, 2, 2, 2);
                this.legs[index].func_78792_a((ModelRenderer)foot);
                continue;
            }
            this.legs[index] = new ModelRenderer((ModelBase)this, index % 2 == 0 ? 13 : 4, 24);
            this.legs[index].func_78790_a(2.0f, 0.5f, -1.0f, 2, 6, 2, 0.001f);
        }
        this.resetPose();
    }

    public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        this.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entity);
        this.head.func_78785_a(scale);
        this.body.func_78785_a(scale);
        for (ModelRenderer leg : this.legs) {
            leg.func_78785_a(scale);
        }
    }

    public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale, Entity entity) {
        EntityFox fox = (EntityFox)entity;
        this.resetPose();
        this.head.field_78808_h = fox.getInterestedAngle(this.partialTicks) * 0.11f * (float)Math.PI;
        if (this.baby) {
            this.animateBabyWalk(limbSwing, limbSwingAmount);
        } else {
            float gait;
            this.legs[0].field_78795_f = gait = MathHelper.func_76134_b((float)(limbSwing * 0.6662f)) * 1.4f * limbSwingAmount;
            this.legs[2].field_78795_f = this.legs[1].field_78795_f = MathHelper.func_76134_b((float)(limbSwing * 0.6662f + (float)Math.PI)) * 1.4f * limbSwingAmount;
            this.legs[3].field_78795_f = gait;
        }
        float crouch = fox.getCrouchAmount(this.partialTicks);
        if (fox.isCrouching()) {
            float wiggle;
            this.body.field_78795_f += 0.10471976f;
            this.body.field_78797_d = this.body.field_78797_d + (this.baby ? crouch / 6.0f : crouch);
            this.head.field_78797_d = this.head.field_78797_d + crouch * (this.baby ? 0.5f : 1.0f);
            this.body.field_78796_g = wiggle = MathHelper.func_76134_b((float)ageInTicks) * 0.05f;
            for (int index = 0; index < this.legs.length; ++index) {
                this.legs[index].field_78808_h = index < 2 ? wiggle : wiggle / 2.0f;
            }
        } else if (fox.isSleeping()) {
            this.body.field_78808_h = -1.5707963f;
            if (this.baby) {
                this.body.field_78795_f = -0.17453292f;
                this.body.field_78797_d += 1.5f;
                this.body.field_78798_e -= 1.5f;
                this.body.field_78800_c -= 1.5f;
                this.tail.field_78795_f = -2.1816616f;
                this.tail.field_78800_c -= 0.7f;
                this.tail.field_78798_e += 0.6f;
                this.tail.field_78797_d += 0.9f;
                this.head.field_78800_c -= 2.0f;
                this.head.field_78797_d += 2.8f;
                this.head.field_78798_e -= 4.0f;
            } else {
                this.body.field_78797_d += 5.0f;
                this.tail.field_78795_f = -2.6179938f;
                this.head.field_78800_c += 2.0f;
                this.head.field_78797_d += 2.99f;
            }
            for (ModelRenderer leg : this.legs) {
                leg.field_78806_j = false;
            }
        } else if (fox.isSitting()) {
            if (this.baby) {
                this.body.field_78795_f = -0.959931f;
                this.body.field_78798_e -= 2.25f;
                this.body.field_78797_d += 1.5f;
                this.tail.field_78797_d -= 0.6f;
                this.tail.field_78798_e -= 1.0f;
                this.tail.field_78795_f = 0.95993114f;
                this.head.field_78797_d -= 0.75f;
                for (int index = 0; index < this.legs.length; ++index) {
                    this.legs[index].field_78798_e = this.legs[index].field_78798_e - (index < 2 ? 3.75f : 1.5f);
                    this.legs[index].field_78800_c = this.legs[index].field_78800_c + (index % 2 == 0 ? 0.01f : -0.01f);
                }
            } else {
                this.body.field_78795_f = 0.5235988f;
                this.body.field_78797_d -= 7.0f;
                this.body.field_78798_e += 3.0f;
                this.tail.field_78795_f = 0.7853982f;
                this.tail.field_78798_e -= 1.0f;
                this.head.field_78797_d -= 6.5f;
                this.head.field_78798_e += 2.75f;
                for (int index = 0; index < 2; ++index) {
                    this.legs[index].field_78795_f = -1.3089969f;
                    this.legs[index].field_78797_d += 4.0f;
                    this.legs[index].field_78798_e -= 0.25f;
                }
            }
            this.legs[2].field_78795_f = -0.2617994f;
            this.legs[3].field_78795_f = -0.2617994f;
        }
        if (fox.isPouncing() && !this.baby) {
            this.body.field_78797_d -= crouch / 2.0f;
            this.head.field_78797_d -= crouch / 2.0f;
        }
        if (!fox.isSleeping() && !fox.isCrouching()) {
            this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180);
            this.head.field_78795_f = headPitch * ((float)Math.PI / 180);
        }
        if (fox.isSleeping()) {
            this.head.field_78796_g = -2.0943952f;
            this.head.field_78808_h = MathHelper.func_76134_b((float)(ageInTicks * 0.027f)) / 22.0f;
        }
    }

    public void func_78086_a(EntityLivingBase entity, float limbSwing, float limbSwingAmount, float partialTickTime) {
        this.partialTicks = partialTickTime;
    }

    private void animateBabyWalk(float limbSwing, float limbSwingAmount) {
        float weight = Math.min(limbSwingAmount * 2.5f, 1.0f);
        float elapsed = (float)((long)(limbSwing * 50.0f)) / 1000.0f % 0.5f;
        float segment = elapsed <= 0.25f ? elapsed / 0.25f : (elapsed - 0.25f) / 0.25f;
        float angle = 0.61086524f * (elapsed <= 0.25f ? -1.0f + 2.0f * segment : 1.0f - 5.0f * segment * segment + 3.0f * segment * segment * segment);
        this.legs[0].field_78795_f = angle * weight;
        this.legs[1].field_78795_f = -angle * weight;
        this.legs[2].field_78795_f = -angle * weight;
        this.legs[3].field_78795_f = angle * weight;
        for (int index = 0; index < this.legs.length; ++index) {
            this.legs[index].field_78800_c = this.legs[index].field_78800_c + (index % 2 == 0 ? 0.05f : -0.05f) * weight;
            this.legs[index].field_78797_d -= 0.6f * weight;
            this.legs[index].field_78798_e = this.legs[index].field_78798_e - (index < 2 ? 0.02f : 0.4f) * weight;
        }
        this.babyLegStretch = 1.0f + 0.15f * weight;
        this.head.field_78797_d += 1.025f * weight;
        this.tail.field_78795_f -= 0.04363323f * weight;
        this.tail.field_78797_d += 0.05f * weight;
    }

    private void resetPose() {
        this.babyLegStretch = 1.0f;
        this.head.func_78793_a(this.baby ? 0.0f : -1.0f, this.baby ? 18.125f : 16.5f, this.baby ? 0.125f : -3.0f);
        this.body.func_78793_a(0.0f, this.baby ? 20.0f : 16.0f, this.baby ? 2.0f : -6.0f);
        this.tail.func_78793_a(this.baby ? 0.0f : -4.0f, this.baby ? -0.5f : 15.0f, this.baby ? 3.0f : -1.0f);
        this.head.field_78808_h = 0.0f;
        this.head.field_78796_g = 0.0f;
        this.head.field_78795_f = 0.0f;
        this.body.field_78795_f = this.baby ? 0.0f : 1.5707964f;
        this.body.field_78808_h = 0.0f;
        this.body.field_78796_g = 0.0f;
        this.tail.field_78795_f = this.baby ? 0.0f : -0.05235988f;
        this.tail.field_78808_h = 0.0f;
        this.tail.field_78796_g = 0.0f;
        for (int index = 0; index < this.legs.length; ++index) {
            this.legs[index].func_78793_a(this.baby ? (index % 2 == 0 ? -1.5f : 1.5f) : (index % 2 == 0 ? -5.0f : -1.0f), this.baby ? 22.0f : 17.5f, index < 2 ? (this.baby ? 4.0f : 7.0f) : 0.0f);
            this.legs[index].field_78808_h = 0.0f;
            this.legs[index].field_78796_g = 0.0f;
            this.legs[index].field_78795_f = 0.0f;
            this.legs[index].field_78806_j = true;
        }
    }

    private final class BabyLeg
    extends ModelRenderer {
        private BabyLeg(int textureX, int textureY) {
            super((ModelBase)ModelFox.this, textureX, textureY);
        }

        public void func_78785_a(float scale) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179152_a((float)1.0f, (float)ModelFox.this.babyLegStretch, (float)1.0f);
            super.func_78785_a(scale);
            GlStateManager.func_179121_F();
        }
    }
}

