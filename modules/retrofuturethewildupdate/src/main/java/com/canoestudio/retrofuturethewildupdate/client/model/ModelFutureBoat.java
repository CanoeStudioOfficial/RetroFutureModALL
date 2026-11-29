package com.canoestudio.retrofuturethewildupdate.client.model;

import net.minecraft.client.model.IMultipassModel;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.util.math.MathHelper;

public final class ModelFutureBoat extends ModelBase
        implements IMultipassModel {
    private final ModelRenderer[] hull;
    private final ModelRenderer[] paddles = new ModelRenderer[2];
    private final ModelRenderer waterPatch;

    public ModelFutureBoat(boolean raft, boolean chest) {
        textureWidth = 128;
        textureHeight = chest ? 128 : 64;
        hull = new ModelRenderer[(raft ? 1 : 5) + (chest ? 3 : 0)];
        if (raft) {
            hull[0] = box(0, 0, -14.0F, -11.0F, -4.0F,
                    28, 20, 4, 0.0F, -2.1F, 1.0F,
                    (float) Math.PI / 2.0F, 0.0F);
            hull[0].addBox(-14.0F, -9.0F, -8.0F, 28, 16, 4);
            waterPatch = null;
        } else {
            hull[0] = box(0, 0, -14.0F, -9.0F, -3.0F,
                    28, 16, 3, 0.0F, 3.0F, 1.0F,
                    (float) Math.PI / 2.0F, 0.0F);
            hull[1] = box(0, 19, -13.0F, -7.0F, -1.0F,
                    18, 6, 2, -15.0F, 4.0F, 4.0F,
                    0.0F, 3.0F * (float) Math.PI / 2.0F);
            hull[2] = box(0, 27, -8.0F, -7.0F, -1.0F,
                    16, 6, 2, 15.0F, 4.0F, 0.0F,
                    0.0F, (float) Math.PI / 2.0F);
            hull[3] = box(0, 35, -14.0F, -7.0F, -1.0F,
                    28, 6, 2, 0.0F, 4.0F, -9.0F,
                    0.0F, (float) Math.PI);
            hull[4] = box(0, 43, -14.0F, -7.0F, -1.0F,
                    28, 6, 2, 0.0F, 4.0F, 9.0F, 0.0F, 0.0F);
            waterPatch = box(0, 0, -14.0F, -9.0F, -3.0F,
                    28, 16, 3, 0.0F, -3.0F, 1.0F,
                    (float) Math.PI / 2.0F, 0.0F);
        }
        if (chest) {
            int first = raft ? 1 : 5;
            float base = raft ? -10.1F : -5.0F;
            hull[first] = box(0, 76, 0.0F, 0.0F, 0.0F,
                    12, 8, 12, -2.0F, base, -6.0F,
                    0.0F, -(float) Math.PI / 2.0F);
            hull[first + 1] = box(0, 59, 0.0F, 0.0F, 0.0F,
                    12, 4, 12, -2.0F, base - 4.0F, -6.0F,
                    0.0F, -(float) Math.PI / 2.0F);
            hull[first + 2] = box(0, 59, 0.0F, 0.0F, 0.0F,
                    2, 4, 1, -1.0F, base - 1.0F, -1.0F,
                    0.0F, -(float) Math.PI / 2.0F);
        }
        for (int paddle = 0; paddle < paddles.length; ++paddle) {
            boolean left = paddle == 0;
            paddles[paddle] = box(raft ? 40 : 62,
                    raft ? (left ? 0 : 24) : paddle * 20,
                    -1.0F, 0.0F, -5.0F, 2, 2, 18,
                    raft ? 0.0F : 3.0F, raft ? -4.0F : -5.0F,
                    left ? 9.0F : -9.0F, 0.0F, 0.0F);
            paddles[paddle].addBox(left ? -1.001F : 0.001F,
                    -3.0F, 8.0F, 1, 6, 7);
            paddles[paddle].rotateAngleZ = 0.19634955F;
        }
    }

    private ModelRenderer box(int textureX, int textureY,
                              float x, float y, float z,
                              int width, int height, int depth,
                              float pivotX, float pivotY, float pivotZ,
                              float rotationX, float rotationY) {
        ModelRenderer renderer = new ModelRenderer(this, textureX, textureY);
        renderer.addBox(x, y, z, width, height, depth);
        renderer.setRotationPoint(pivotX, pivotY, pivotZ);
        renderer.rotateAngleX = rotationX;
        renderer.rotateAngleY = rotationY;
        return renderer;
    }

    @Override
    public void render(Entity entity, float limbSwing, float limbSwingAmount,
                       float ageInTicks, float netHeadYaw, float headPitch,
                       float scale) {
        GlStateManager.rotate(90.0F, 0.0F, 1.0F, 0.0F);
        for (ModelRenderer part : hull) {
            part.render(scale);
        }
        EntityBoat boat = (EntityBoat) entity;
        for (int index = 0; index < paddles.length; ++index) {
            float phase = boat.getRowingTime(index, limbSwing);
            ModelRenderer paddle = paddles[index];
            paddle.rotateAngleX = (float) MathHelper.clampedLerp(
                    -1.0471975511965976D, -0.2617993877991494D,
                    (MathHelper.sin(-phase) + 1.0F) * 0.5F);
            float turn = (float) MathHelper.clampedLerp(
                    -0.7853981633974483D, 0.7853981633974483D,
                    (MathHelper.sin(-phase + 1.0F) + 1.0F) * 0.5F);
            paddle.rotateAngleY = index == 0 ? turn : (float) Math.PI - turn;
            paddle.render(scale);
        }
    }

    @Override
    public void renderMultipass(Entity entity, float limbSwing,
                                float limbSwingAmount, float ageInTicks,
                                float netHeadYaw, float headPitch,
                                float scale) {
        if (waterPatch == null) {
            return;
        }
        GlStateManager.rotate(90.0F, 0.0F, 1.0F, 0.0F);
        GlStateManager.colorMask(false, false, false, false);
        waterPatch.render(scale);
        GlStateManager.colorMask(true, true, true, true);
    }
}
