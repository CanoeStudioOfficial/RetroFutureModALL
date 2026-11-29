/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.monster.EntityVex
 *  net.minecraft.util.EnumHandSide
 *  net.minecraft.util.math.MathHelper
 */
package xy177.farmersfuturedelight.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.EntityVex;
import net.minecraft.util.EnumHandSide;
import net.minecraft.util.math.MathHelper;
import xy177.farmersfuturedelight.client.model.AnimatedEntityModelParts;

public final class ModelModernVex
extends ModelBase {
    private static final float RADIANS = (float)Math.PI / 180;
    private final AnimatedEntityModelParts parts;
    private final AnimatedEntityModelParts.Part root;
    private final AnimatedEntityModelParts.Part body;
    private final AnimatedEntityModelParts.Part head;
    private final AnimatedEntityModelParts.Part rightArm;
    private final AnimatedEntityModelParts.Part leftArm;
    private final AnimatedEntityModelParts.Part rightWing;
    private final AnimatedEntityModelParts.Part leftWing;

    public ModelModernVex() {
        this.field_78090_t = 32;
        this.field_78089_u = 32;
        this.parts = new AnimatedEntityModelParts(this, "vex", "vex");
        this.root = this.parts.part("root");
        this.body = this.parts.part("body");
        this.head = this.parts.part("head");
        this.rightArm = this.parts.part("right_arm");
        this.leftArm = this.parts.part("left_arm");
        this.rightWing = this.parts.part("right_wing");
        this.leftWing = this.parts.part("left_wing");
    }

    public void func_78087_a(float swing, float amount, float age, float yaw, float pitch, float scale, Entity entity) {
        EntityVex vex = (EntityVex)entity;
        this.parts.reset();
        this.head.addRotation(pitch * ((float)Math.PI / 180), yaw * ((float)Math.PI / 180), 0.0f);
        float armSway = MathHelper.func_76134_b((float)(age * 5.5f * ((float)Math.PI / 180))) * 0.1f;
        this.rightArm.addRotation(0.0f, 0.0f, 0.62831855f + armSway);
        this.leftArm.addRotation(0.0f, 0.0f, -0.62831855f - armSway);
        if (vex.func_190647_dj()) {
            float armPitch;
            boolean mainHand = !vex.func_184614_ca().func_190926_b();
            boolean offHand = !vex.func_184592_cb().func_190926_b();
            boolean unarmed = !mainHand && !offHand;
            boolean rightIsPrimary = vex.func_184591_cq() == EnumHandSide.RIGHT;
            float f = armPitch = unarmed ? -1.2217305f : 3.6651914f;
            if (unarmed || (rightIsPrimary ? mainHand : offHand)) {
                this.rightArm.addRotation(armPitch, 0.2617994f, -1.0995574f - 2.0f * armSway);
            }
            if (unarmed || (rightIsPrimary ? offHand : mainHand)) {
                this.leftArm.addRotation(armPitch, -0.2617994f, 1.0995574f + 2.0f * armSway);
            }
        } else {
            this.body.addRotation(0.15707964f, 0.0f, 0.0f);
        }
        float wingYaw = 1.0995574f + MathHelper.func_76134_b((float)(age * 45.836624f * ((float)Math.PI / 180))) * ((float)Math.PI / 180) * 16.2f;
        this.leftWing.addRotation(0.47123888f, wingYaw, -0.47123888f);
        this.rightWing.addRotation(0.47123888f, -wingYaw, 0.47123888f);
    }

    public void func_78088_a(Entity entity, float swing, float amount, float age, float yaw, float pitch, float scale) {
        this.func_78087_a(swing, amount, age, yaw, pitch, scale, entity);
        this.parts.render(scale);
    }

    public void translateToHand(EnumHandSide hand, float scale) {
        boolean right = hand == EnumHandSide.RIGHT;
        this.root.applyTransform(scale);
        this.body.applyTransform(scale);
        (right ? this.rightArm : this.leftArm).applyTransform(scale);
        GlStateManager.func_179152_a((float)0.55f, (float)0.55f, (float)0.55f);
        GlStateManager.func_179137_b((double)(right ? 0.046875 : -0.046875), (double)-0.15625, (double)0.078125);
    }
}

