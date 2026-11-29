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
package com.canoestudio.retrofuturethewildupdate.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.canoestudio.retrofuturethewildupdate.common.entity.EntityAllay;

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
        this.textureWidth = 32;
        this.textureHeight = 32;
        this.root = new ModelRenderer((ModelBase)this, "root");
        this.root.setRotationPoint(0.0f, 23.5f, 0.0f);
        this.head = new ModelRenderer((ModelBase)this, "head");
        this.head.setTextureOffset(0, 0);
        this.head.setRotationPoint(0.0f, -3.99f, 0.0f);
        this.head.addBox(-2.5f, -5.0f, -2.5f, 5, 5, 5);
        this.body = new ModelRenderer((ModelBase)this, "body");
        this.body.setRotationPoint(0.0f, -4.0f, 0.0f);
        this.body.setTextureOffset(0, 10);
        this.body.addBox(-1.5f, 0.0f, -1.0f, 3, 4, 2);
        this.body.setTextureOffset(0, 16);
        this.body.addBox(-1.5f, 0.0f, -1.0f, 3, 5, 2, -0.2f);
        this.rightArm = new ModelRenderer((ModelBase)this, "right_arm");
        this.rightArm.setTextureOffset(23, 0);
        this.rightArm.setRotationPoint(-1.75f, 0.5f, 0.0f);
        this.rightArm.addBox(-0.75f, -0.5f, -1.0f, 1, 4, 2, -0.01f);
        this.leftArm = new ModelRenderer((ModelBase)this, "left_arm");
        this.leftArm.setTextureOffset(23, 6);
        this.leftArm.setRotationPoint(1.75f, 0.5f, 0.0f);
        this.leftArm.addBox(-0.25f, -0.5f, -1.0f, 1, 4, 2, -0.01f);
        this.rightWing = new ModelRenderer((ModelBase)this, "right_wing");
        this.rightWing.setTextureOffset(16, 14);
        this.rightWing.setRotationPoint(-0.5f, 0.0f, 0.6f);
        this.rightWing.addBox(0.0f, 1.0f, 0.0f, 0, 5, 8);
        this.leftWing = new ModelRenderer((ModelBase)this, "left_wing");
        this.leftWing.setTextureOffset(16, 14);
        this.leftWing.setRotationPoint(0.5f, 0.0f, 0.6f);
        this.leftWing.addBox(0.0f, 1.0f, 0.0f, 0, 5, 8);
        this.body.addChild(this.rightArm);
        this.body.addChild(this.leftArm);
        this.body.addChild(this.rightWing);
        this.body.addChild(this.leftWing);
        this.root.addChild(this.head);
        this.root.addChild(this.body);
    }

    public void render(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        this.setRotationAngles(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entity);
        this.root.render(scale);
    }

    public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale, Entity entity) {
        float armIdleBobAmount;
        float armPitch;
        EntityAllay allay = (EntityAllay)entity;
        float animationSpeed = limbSwingAmount;
        float animationPos = limbSwing;
        float flapSpeed = ageInTicks * 0.34906584f + animationPos;
        float flapAmount = MathHelper.cos((float)flapSpeed) * 0.4712389f + animationSpeed;
        float idleBobSpeed = ageInTicks * 0.15707964f;
        float flyingFactor = MathHelper.clamp((float)(animationSpeed / 0.3f), (float)0.0f, (float)1.0f);
        float idleBobFactor = 1.0f - flyingFactor;
        float holding = allay.getHoldingItemAnimation(ageInTicks - (float)allay.ticksExisted);
        float spinning = allay.getSpinningProgress(ageInTicks - (float)allay.ticksExisted);
        this.root.rotationPointY = 23.5f + MathHelper.cos((float)idleBobSpeed) * 0.25f * idleBobFactor;
        this.root.rotateAngleX = 0.0f;
        this.root.rotateAngleY = 0.0f;
        this.root.rotateAngleZ = 0.0f;
        this.head.rotateAngleX = 0.0f;
        this.head.rotateAngleY = 0.0f;
        this.head.rotateAngleZ = 0.0f;
        if (allay.isDancing()) {
            float danceSpeed = ageInTicks * 0.13962634f + animationSpeed;
            float danceFrequency = MathHelper.cos((float)danceSpeed) * 0.27925268f;
            float headTiltZ = MathHelper.cos((float)danceSpeed) * 0.2443461f;
            float headTiltY = MathHelper.cos((float)danceSpeed) * 0.5235988f;
            this.root.rotateAngleY = allay.isSpinning() ? (float)Math.PI * 4 * spinning : 0.0f;
            this.root.rotateAngleZ = danceFrequency * (1.0f - spinning);
            this.head.rotateAngleY = headTiltY * (1.0f - spinning);
            this.head.rotateAngleZ = headTiltZ * (1.0f - spinning);
        } else {
            this.head.rotateAngleY = netHeadYaw * ((float)Math.PI / 180);
            this.head.rotateAngleX = headPitch * ((float)Math.PI / 180);
        }
        this.body.rotateAngleX = flyingFactor * 0.7853982f;
        this.body.rotateAngleY = 0.0f;
        this.body.rotateAngleZ = 0.0f;
        this.rightWing.rotateAngleX = 0.43633232f * (1.0f - flyingFactor);
        this.rightWing.rotateAngleY = -0.7853982f + flapAmount;
        this.leftWing.rotateAngleX = 0.43633232f * (1.0f - flyingFactor);
        this.leftWing.rotateAngleY = 0.7853982f - flapAmount;
        this.rightArm.rotateAngleX = armPitch = holding * (-1.0471976f + -0.087266445f * flyingFactor);
        this.leftArm.rotateAngleX = armPitch;
        float armIdleBobFactor = idleBobFactor * (1.0f - holding);
        this.rightArm.rotateAngleZ = armIdleBobAmount = 0.43633232f - MathHelper.cos((float)(idleBobSpeed + 4.712389f)) * 0.23561946f * armIdleBobFactor;
        this.leftArm.rotateAngleZ = -armIdleBobAmount;
        this.rightArm.rotateAngleY = holding * 0.27925268f;
        this.leftArm.rotateAngleY = -holding * 0.27925268f;
    }

    public void postRenderHoldingArm(float scale) {
        this.root.postRender(scale);
        this.body.postRender(scale);
    }

    public float getRightArmRotateAngleX() {
        return this.rightArm.rotateAngleX;
    }
}

