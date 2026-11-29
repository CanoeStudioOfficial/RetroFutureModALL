/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.math.MathHelper
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xy177.farmersfuturedelight.common.entity.EntityAxolotl;

@SideOnly(value=Side.CLIENT)
public class ModelAxolotl
extends ModelBase {
    private final ModelRenderer body;
    private final ModelRenderer head;
    private final ModelRenderer topGills;
    private final ModelRenderer leftGills;
    private final ModelRenderer rightGills;
    private final ModelRenderer rightHindLeg;
    private final ModelRenderer leftHindLeg;
    private final ModelRenderer rightFrontLeg;
    private final ModelRenderer leftFrontLeg;
    private final ModelRenderer tail;

    public ModelAxolotl() {
        this.field_78090_t = 64;
        this.field_78089_u = 64;
        this.body = new ModelRenderer((ModelBase)this, 0, 11);
        this.body.func_78793_a(0.0f, 19.5f, 5.0f);
        this.body.func_78790_a(-4.0f, -2.0f, -9.0f, 8, 4, 10, 0.0f);
        this.body.func_78784_a(2, 17);
        this.body.func_78790_a(0.0f, -3.0f, -8.0f, 0, 5, 9, 0.001f);
        this.head = new ModelRenderer((ModelBase)this, 0, 1);
        this.head.func_78793_a(0.0f, 0.0f, -9.0f);
        this.head.func_78790_a(-4.0f, -3.0f, -5.0f, 8, 5, 5, 0.001f);
        this.body.func_78792_a(this.head);
        this.topGills = new ModelRenderer((ModelBase)this, 3, 37);
        this.topGills.func_78793_a(0.0f, -3.0f, -1.0f);
        this.topGills.func_78790_a(-4.0f, -3.0f, 0.0f, 8, 3, 0, 0.001f);
        this.head.func_78792_a(this.topGills);
        this.leftGills = new ModelRenderer((ModelBase)this, 0, 40);
        this.leftGills.func_78793_a(-4.0f, 0.0f, -1.0f);
        this.leftGills.func_78790_a(-3.0f, -5.0f, 0.0f, 3, 7, 0, 0.001f);
        this.head.func_78792_a(this.leftGills);
        this.rightGills = new ModelRenderer((ModelBase)this, 11, 40);
        this.rightGills.func_78793_a(4.0f, 0.0f, -1.0f);
        this.rightGills.func_78790_a(0.0f, -5.0f, 0.0f, 3, 7, 0, 0.001f);
        this.head.func_78792_a(this.rightGills);
        this.rightHindLeg = this.rightLeg(-3.5f, -1.0f);
        this.leftHindLeg = this.leftLeg(3.5f, -1.0f);
        this.rightFrontLeg = this.rightLeg(-3.5f, -8.0f);
        this.leftFrontLeg = this.leftLeg(3.5f, -8.0f);
        this.tail = new ModelRenderer((ModelBase)this, 2, 19);
        this.tail.func_78793_a(0.0f, 0.0f, 1.0f);
        this.tail.func_78790_a(0.0f, -3.0f, 0.0f, 0, 5, 12, 0.0f);
        this.body.func_78792_a(this.tail);
    }

    private ModelRenderer rightLeg(float x, float z) {
        ModelRenderer leg = new ModelRenderer((ModelBase)this, 2, 13);
        leg.func_78793_a(x, 1.0f, z);
        leg.func_78790_a(-2.0f, 0.0f, 0.0f, 3, 5, 0, 0.001f);
        this.body.func_78792_a(leg);
        return leg;
    }

    private ModelRenderer leftLeg(float x, float z) {
        ModelRenderer leg = new ModelRenderer((ModelBase)this, 2, 13);
        leg.func_78793_a(x, 1.0f, z);
        leg.func_78790_a(-1.0f, 0.0f, 0.0f, 3, 5, 0, 0.001f);
        this.body.func_78792_a(leg);
        return leg;
    }

    public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        this.body.func_78785_a(scale);
    }

    public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entity) {
        EntityAxolotl axolotl = (EntityAxolotl)entity;
        this.resetPose();
        float partialTicks = MathHelper.func_76131_a((float)(ageInTicks - (float)axolotl.field_70173_aa), (float)0.0f, (float)1.0f);
        float playingDeadFactor = axolotl.getPlayingDeadAnimationFactor(partialTicks);
        float inWaterFactor = axolotl.getInWaterAnimationFactor(partialTicks);
        float onGroundFactor = axolotl.getOnGroundAnimationFactor(partialTicks);
        float movingFactor = axolotl.getMovingAnimationFactor(partialTicks);
        float notMovingFactor = 1.0f - movingFactor;
        float mirroredLegsFactor = 1.0f - Math.min(onGroundFactor, movingFactor);
        this.body.field_78796_g += netHeadYaw * ((float)Math.PI / 180);
        this.setSwimmingPose(ageInTicks, headPitch, Math.min(movingFactor, inWaterFactor));
        this.setHoveringPose(ageInTicks, Math.min(notMovingFactor, inWaterFactor));
        this.setCrawlingPose(ageInTicks, Math.min(movingFactor, onGroundFactor));
        this.setGroundIdlePose(ageInTicks, Math.min(notMovingFactor, onGroundFactor));
        this.setPlayDeadPose(playingDeadFactor);
        this.mirrorLegs(mirroredLegsFactor);
    }

    private void resetPose() {
        this.body.field_78797_d = 19.5f;
        this.body.field_78795_f = 0.0f;
        this.body.field_78796_g = 0.0f;
        this.body.field_78808_h = 0.0f;
        this.head.field_78795_f = 0.0f;
        this.head.field_78796_g = 0.0f;
        this.head.field_78808_h = 0.0f;
        this.topGills.field_78795_f = 0.0f;
        this.leftGills.field_78796_g = 0.0f;
        this.rightGills.field_78796_g = 0.0f;
        this.tail.field_78796_g = 0.0f;
        ModelAxolotl.resetLeg(this.leftHindLeg);
        ModelAxolotl.resetLeg(this.rightHindLeg);
        ModelAxolotl.resetLeg(this.leftFrontLeg);
        ModelAxolotl.resetLeg(this.rightFrontLeg);
    }

    private static void resetLeg(ModelRenderer leg) {
        leg.field_78795_f = 0.0f;
        leg.field_78796_g = 0.0f;
        leg.field_78808_h = 0.0f;
    }

    private void setSwimmingPose(float age, float headPitch, float factor) {
        if (factor <= 1.0E-5f) {
            return;
        }
        float time = age * 0.33f;
        float sine = MathHelper.func_76126_a((float)time);
        float cosine = MathHelper.func_76134_b((float)time);
        float bodySway = 0.13f * sine;
        this.body.field_78795_f += (headPitch * ((float)Math.PI / 180) + bodySway) * factor;
        this.body.field_78797_d -= 0.45f * cosine * factor;
        this.head.field_78795_f -= bodySway * 1.8f * factor;
        this.topGills.field_78795_f += (-0.5f * sine - 0.8f) * factor;
        float gillY = (0.3f * sine + 0.9f) * factor;
        this.leftGills.field_78796_g += gillY;
        this.rightGills.field_78796_g -= gillY;
        this.tail.field_78796_g += 0.3f * MathHelper.func_76134_b((float)(time * 0.9f)) * factor;
        this.leftHindLeg.field_78795_f += 1.8849558f * factor;
        this.leftHindLeg.field_78796_g -= 0.4f * sine * factor;
        this.leftHindLeg.field_78808_h += 1.5707964f * factor;
        this.leftFrontLeg.field_78795_f += 1.8849558f * factor;
        this.leftFrontLeg.field_78796_g += (-0.2f * cosine - 0.1f) * factor;
        this.leftFrontLeg.field_78808_h += 1.5707964f * factor;
    }

    private void setHoveringPose(float age, float factor) {
        if (factor <= 1.0E-5f) {
            return;
        }
        float cosine = MathHelper.func_76134_b((float)(age * 0.075f));
        float sine = MathHelper.func_76126_a((float)(age * 0.075f)) * 0.15f;
        float bodyX = (-0.15f + 0.075f * cosine) * factor;
        this.body.field_78795_f += bodyX;
        this.body.field_78797_d -= sine * factor;
        this.head.field_78795_f -= bodyX;
        this.topGills.field_78795_f += 0.2f * cosine * factor;
        float gillY = (-0.3f * cosine - 0.19f) * factor;
        this.leftGills.field_78796_g += gillY;
        this.rightGills.field_78796_g -= gillY;
        this.leftHindLeg.field_78795_f += (2.3561945f - cosine * 0.11f) * factor;
        this.leftHindLeg.field_78796_g += 0.47123894f * factor;
        this.leftHindLeg.field_78808_h += 1.7278761f * factor;
        this.leftFrontLeg.field_78795_f += (0.7853982f - cosine * 0.2f) * factor;
        this.leftFrontLeg.field_78796_g += 2.042035f * factor;
        this.tail.field_78796_g += 0.5f * cosine * factor;
    }

    private void setCrawlingPose(float age, float factor) {
        if (factor <= 1.0E-5f) {
            return;
        }
        float cosine = MathHelper.func_76134_b((float)(age * 0.11f));
        float hindSway = (cosine * cosine - 2.0f * cosine) / 5.0f;
        float frontSway = 0.7f * cosine;
        float headAndTailY = 0.09f * cosine * factor;
        this.head.field_78796_g += headAndTailY;
        this.tail.field_78796_g += headAndTailY;
        float gill = 0.6f - 0.08f * (cosine * cosine + 2.0f * MathHelper.func_76126_a((float)(age * 0.11f)));
        this.topGills.field_78795_f += gill * factor;
        this.leftGills.field_78796_g -= gill * factor;
        this.rightGills.field_78796_g += gill * factor;
        this.leftHindLeg.field_78795_f += 0.9424779f * factor;
        this.leftHindLeg.field_78796_g += (1.5f - hindSway) * factor;
        this.leftHindLeg.field_78808_h -= 0.1f * factor;
        this.leftFrontLeg.field_78795_f += 1.0995574f * factor;
        this.leftFrontLeg.field_78796_g += (1.5707964f - frontSway) * factor;
        this.rightHindLeg.field_78795_f += 0.9424779f * factor;
        this.rightHindLeg.field_78796_g += (-1.0f - hindSway) * factor;
        this.rightFrontLeg.field_78795_f += 1.0995574f * factor;
        this.rightFrontLeg.field_78796_g += (-1.5707964f - frontSway) * factor;
    }

    private void setGroundIdlePose(float age, float factor) {
        if (factor <= 1.0E-5f) {
            return;
        }
        float sine = MathHelper.func_76126_a((float)(age * 0.09f));
        float cosine = MathHelper.func_76134_b((float)(age * 0.09f));
        float movement = sine * sine - 2.0f * sine;
        float movement2 = cosine * cosine - 3.0f * sine;
        this.head.field_78795_f -= 0.09f * movement * factor;
        this.head.field_78808_h -= 0.2f * factor;
        this.tail.field_78796_g += (-0.1f + 0.1f * movement) * factor;
        float gill = (0.6f + 0.05f * movement2) * factor;
        this.topGills.field_78795_f += gill;
        this.leftGills.field_78796_g -= gill;
        this.rightGills.field_78796_g += gill;
        this.leftHindLeg.field_78795_f += 1.1f * factor;
        this.leftHindLeg.field_78796_g += 1.0f * factor;
        this.leftFrontLeg.field_78795_f += 0.8f * factor;
        this.leftFrontLeg.field_78796_g += 2.3f * factor;
        this.leftFrontLeg.field_78808_h -= 0.5f * factor;
    }

    private void setPlayDeadPose(float factor) {
        if (factor <= 1.0E-5f) {
            return;
        }
        this.leftHindLeg.field_78795_f += 1.4137167f * factor;
        this.leftHindLeg.field_78796_g += 1.0995574f * factor;
        this.leftHindLeg.field_78808_h += 0.7853982f * factor;
        this.leftFrontLeg.field_78795_f += 0.7853982f * factor;
        this.leftFrontLeg.field_78796_g += 2.042035f * factor;
        this.body.field_78795_f -= 0.15f * factor;
        this.body.field_78808_h += 0.35f * factor;
    }

    private void mirrorLegs(float factor) {
        if (factor <= 1.0E-5f) {
            return;
        }
        this.rightHindLeg.field_78795_f += this.leftHindLeg.field_78795_f * factor;
        this.rightHindLeg.field_78796_g -= this.leftHindLeg.field_78796_g * factor;
        this.rightHindLeg.field_78808_h -= this.leftHindLeg.field_78808_h * factor;
        this.rightFrontLeg.field_78795_f += this.leftFrontLeg.field_78795_f * factor;
        this.rightFrontLeg.field_78796_g -= this.leftFrontLeg.field_78796_g * factor;
        this.rightFrontLeg.field_78808_h -= this.leftFrontLeg.field_78808_h * factor;
    }
}

