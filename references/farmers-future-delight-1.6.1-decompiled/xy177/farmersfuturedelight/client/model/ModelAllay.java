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
import xy177.farmersfuturedelight.common.entity.EntityAllay;

@SideOnly(value=Side.CLIENT)
public class ModelAllay
extends ModelBase {
    private final ModelRenderer root;
    private final ModelRenderer body;
    private final ModelRenderer head;
    private final ModelRenderer leftArm;
    private final ModelRenderer rightArm;
    final ModelRenderer leftWing;
    final ModelRenderer rightWing;

    public ModelAllay() {
        this.field_78090_t = 32;
        this.field_78089_u = 32;
        this.root = new ModelRenderer((ModelBase)this, "root");
        this.root.func_78793_a(0.0f, 23.5f, 0.0f);
        this.head = new ModelRenderer((ModelBase)this, "head");
        this.head.func_78784_a(0, 0);
        this.head.func_78793_a(0.0f, -3.99f, 0.0f);
        this.head.func_78789_a(-2.5f, -5.0f, -2.5f, 5, 5, 5);
        this.body = new ModelRenderer((ModelBase)this, "body");
        this.body.func_78793_a(0.0f, -4.0f, 0.0f);
        this.body.func_78784_a(0, 10);
        this.body.func_78789_a(-1.5f, 0.0f, -1.0f, 3, 4, 2);
        this.body.func_78784_a(0, 16);
        this.body.func_78790_a(-1.5f, 0.0f, -1.0f, 3, 5, 2, -0.2f);
        this.rightArm = new ModelRenderer((ModelBase)this, "right_arm");
        this.rightArm.func_78784_a(23, 0);
        this.rightArm.func_78793_a(-1.75f, 0.5f, 0.0f);
        this.rightArm.func_78790_a(-0.75f, -0.5f, -1.0f, 1, 4, 2, -0.01f);
        this.leftArm = new ModelRenderer((ModelBase)this, "left_arm");
        this.leftArm.func_78784_a(23, 6);
        this.leftArm.func_78793_a(1.75f, 0.5f, 0.0f);
        this.leftArm.func_78790_a(-0.25f, -0.5f, -1.0f, 1, 4, 2, -0.01f);
        this.rightWing = new ModelRenderer((ModelBase)this, "right_wing");
        this.rightWing.func_78784_a(16, 14);
        this.rightWing.func_78793_a(-0.5f, 0.0f, 0.6f);
        this.rightWing.func_78789_a(0.0f, 1.0f, 0.0f, 0, 5, 8);
        this.leftWing = new ModelRenderer((ModelBase)this, "left_wing");
        this.leftWing.func_78784_a(16, 14);
        this.leftWing.func_78793_a(0.5f, 0.0f, 0.6f);
        this.leftWing.func_78789_a(0.0f, 1.0f, 0.0f, 0, 5, 8);
        this.body.func_78792_a(this.rightArm);
        this.body.func_78792_a(this.leftArm);
        this.body.func_78792_a(this.rightWing);
        this.body.func_78792_a(this.leftWing);
        this.root.func_78792_a(this.head);
        this.root.func_78792_a(this.body);
    }

    public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        this.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entity);
        this.root.func_78785_a(scale);
    }

    public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale, Entity entity) {
        float armIdleBobAmount;
        float armPitch;
        EntityAllay allay = (EntityAllay)entity;
        float animationSpeed = limbSwingAmount;
        float animationPos = limbSwing;
        float flapSpeed = ageInTicks * 0.34906584f + animationPos;
        float flapAmount = MathHelper.func_76134_b((float)flapSpeed) * 0.4712389f + animationSpeed;
        float idleBobSpeed = ageInTicks * 0.15707964f;
        float flyingFactor = MathHelper.func_76131_a((float)(animationSpeed / 0.3f), (float)0.0f, (float)1.0f);
        float idleBobFactor = 1.0f - flyingFactor;
        float holding = allay.getHoldingItemAnimation(ageInTicks - (float)allay.field_70173_aa);
        float spinning = allay.getSpinningProgress(ageInTicks - (float)allay.field_70173_aa);
        this.root.field_78797_d = 23.5f + MathHelper.func_76134_b((float)idleBobSpeed) * 0.25f * idleBobFactor;
        this.root.field_78795_f = 0.0f;
        this.root.field_78796_g = 0.0f;
        this.root.field_78808_h = 0.0f;
        this.head.field_78795_f = 0.0f;
        this.head.field_78796_g = 0.0f;
        this.head.field_78808_h = 0.0f;
        if (allay.isDancing()) {
            float danceSpeed = ageInTicks * 0.13962634f + animationSpeed;
            float danceFrequency = MathHelper.func_76134_b((float)danceSpeed) * 0.27925268f;
            float headTiltZ = MathHelper.func_76134_b((float)danceSpeed) * 0.2443461f;
            float headTiltY = MathHelper.func_76134_b((float)danceSpeed) * 0.5235988f;
            this.root.field_78796_g = allay.isSpinning() ? (float)Math.PI * 4 * spinning : 0.0f;
            this.root.field_78808_h = danceFrequency * (1.0f - spinning);
            this.head.field_78796_g = headTiltY * (1.0f - spinning);
            this.head.field_78808_h = headTiltZ * (1.0f - spinning);
        } else {
            this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180);
            this.head.field_78795_f = headPitch * ((float)Math.PI / 180);
        }
        this.body.field_78795_f = flyingFactor * 0.7853982f;
        this.body.field_78796_g = 0.0f;
        this.body.field_78808_h = 0.0f;
        this.rightWing.field_78795_f = 0.43633232f * (1.0f - flyingFactor);
        this.rightWing.field_78796_g = -0.7853982f + flapAmount;
        this.leftWing.field_78795_f = 0.43633232f * (1.0f - flyingFactor);
        this.leftWing.field_78796_g = 0.7853982f - flapAmount;
        this.rightArm.field_78795_f = armPitch = holding * (-1.0471976f + -0.087266445f * flyingFactor);
        this.leftArm.field_78795_f = armPitch;
        float armIdleBobFactor = idleBobFactor * (1.0f - holding);
        this.rightArm.field_78808_h = armIdleBobAmount = 0.43633232f - MathHelper.func_76134_b((float)(idleBobSpeed + 4.712389f)) * 0.23561946f * armIdleBobFactor;
        this.leftArm.field_78808_h = -armIdleBobAmount;
        this.rightArm.field_78796_g = holding * 0.27925268f;
        this.leftArm.field_78796_g = -holding * 0.27925268f;
    }

    public void postRenderHoldingArm(float scale) {
        this.root.func_78794_c(scale);
        this.body.func_78794_c(scale);
    }

    public float getRightArmRotateAngleX() {
        return this.rightArm.field_78795_f;
    }
}

