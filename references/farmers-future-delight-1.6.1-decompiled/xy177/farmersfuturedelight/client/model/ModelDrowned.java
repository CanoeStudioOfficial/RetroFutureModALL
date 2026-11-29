/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelBiped
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.EnumHandSide
 *  net.minecraft.util.math.MathHelper
 */
package xy177.farmersfuturedelight.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumHandSide;
import net.minecraft.util.math.MathHelper;
import xy177.farmersfuturedelight.client.model.ModelBabyDrowned;
import xy177.farmersfuturedelight.common.entity.EntityDrowned;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public class ModelDrowned
extends ModelBiped {
    private float swimAmount;

    public ModelDrowned(float modelSize, float yOffset, int textureWidth, int textureHeight) {
        super(modelSize, yOffset, textureWidth, textureHeight);
        this.field_178724_i = new ModelRenderer((ModelBase)this, 32, 48);
        this.field_178724_i.func_78790_a(-1.0f, -2.0f, -2.0f, 4, 12, 4, modelSize);
        this.field_178724_i.func_78793_a(5.0f, 2.0f + yOffset, 0.0f);
        this.field_178722_k = new ModelRenderer((ModelBase)this, 16, 48);
        this.field_178722_k.func_78790_a(-2.0f, 0.0f, -2.0f, 4, 12, 4, modelSize);
        this.field_178722_k.func_78793_a(1.9f, 12.0f + yOffset, 0.0f);
    }

    public ModelDrowned(float modelSize, boolean armor) {
        super(modelSize, 0.0f, 64, armor ? 32 : 64);
    }

    public void func_78086_a(EntityLivingBase entity, float limbSwing, float limbSwingAmount, float partialTickTime) {
        super.func_78086_a(entity, limbSwing, limbSwingAmount, partialTickTime);
        this.swimAmount = entity instanceof EntityDrowned ? ((EntityDrowned)entity).getSwimAmount(partialTickTime) : 0.0f;
    }

    public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entity) {
        super.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor, entity);
        if (!(entity instanceof EntityDrowned)) {
            return;
        }
        EntityDrowned drowned = (EntityDrowned)entity;
        boolean throwing = FFDItems.isTridentStack(drowned.func_184614_ca()) && drowned.func_184734_db();
        boolean throwingRight = throwing && drowned.func_184591_cq() == EnumHandSide.RIGHT;
        boolean throwingLeft = throwing && drowned.func_184591_cq() == EnumHandSide.LEFT;
        this.restorePivots(drowned);
        if (throwingRight || throwingLeft) {
            this.prepareThrowingArm(drowned, throwingRight, limbSwing, limbSwingAmount);
        }
        this.applySwimmingCycle(drowned, limbSwing);
        this.animateZombieArms(drowned, throwingRight, throwingLeft);
        if (this.field_78117_n) {
            this.field_178723_h.field_78795_f += 0.4f;
            this.field_178724_i.field_78795_f += 0.4f;
        }
        this.bobArms(ageInTicks);
        if (throwingRight) {
            this.field_178723_h.field_78795_f = this.field_178723_h.field_78795_f * 0.5f - (float)Math.PI;
            this.field_178723_h.field_78796_g = 0.0f;
        }
        if (throwingLeft) {
            this.field_178724_i.field_78795_f = this.field_178724_i.field_78795_f * 0.5f - (float)Math.PI;
            this.field_178724_i.field_78796_g = 0.0f;
        }
        if (this.swimAmount > 0.0f) {
            float wave = this.swimAmount * 0.35f * MathHelper.func_76126_a((float)(0.1f * ageInTicks));
            this.field_178723_h.field_78795_f = ModelDrowned.rotLerp(this.swimAmount, this.field_178723_h.field_78795_f, -2.5132742f) + wave;
            this.field_178724_i.field_78795_f = ModelDrowned.rotLerp(this.swimAmount, this.field_178724_i.field_78795_f, -2.5132742f) - wave;
            this.field_178723_h.field_78808_h = ModelDrowned.rotLerp(this.swimAmount, this.field_178723_h.field_78808_h, -0.15f);
            this.field_178724_i.field_78808_h = ModelDrowned.rotLerp(this.swimAmount, this.field_178724_i.field_78808_h, 0.15f);
            float legWave = this.swimAmount * 0.55f * MathHelper.func_76126_a((float)(0.1f * ageInTicks));
            this.field_178722_k.field_78795_f -= legWave;
            this.field_178721_j.field_78795_f += legWave;
            this.field_78116_c.field_78795_f = 0.0f;
        }
        ModelDrowned.func_178685_a((ModelRenderer)this.field_78116_c, (ModelRenderer)this.field_178720_f);
    }

    private void prepareThrowingArm(EntityDrowned drowned, boolean right, float limbSwing, float limbSwingAmount) {
        float speed = 1.0f;
        if (drowned.func_184599_cB() > 4) {
            speed = (float)(drowned.field_70159_w * drowned.field_70159_w + drowned.field_70181_x * drowned.field_70181_x + drowned.field_70179_y * drowned.field_70179_y) / 0.2f;
            speed = Math.max(speed * speed * speed, 1.0f);
        }
        ModelRenderer arm = right ? this.field_178723_h : this.field_178724_i;
        float phase = right ? (float)Math.PI : 0.0f;
        arm.field_78795_f = MathHelper.func_76134_b((float)(limbSwing * 0.6662f + phase)) * limbSwingAmount / speed;
        if (this.field_78093_q) {
            arm.field_78795_f -= 0.62831855f;
        }
        if (this.field_78095_p > 0.0f) {
            EnumHandSide swingingSide = drowned.field_184622_au == EnumHand.MAIN_HAND ? drowned.func_184591_cq() : drowned.func_184591_cq().func_188468_a();
            float bodyYaw = this.field_78115_e.field_78796_g;
            arm.field_78796_g += bodyYaw;
            if (!right) {
                arm.field_78795_f += bodyYaw;
            }
            if (right && swingingSide == EnumHandSide.RIGHT || !right && swingingSide == EnumHandSide.LEFT) {
                float eased = 1.0f - this.field_78095_p;
                eased *= eased;
                eased *= eased;
                eased = MathHelper.func_76126_a((float)((1.0f - eased) * (float)Math.PI));
                float head = MathHelper.func_76126_a((float)(this.field_78095_p * (float)Math.PI)) * -(this.field_78116_c.field_78795_f - 0.7f) * 0.75f;
                arm.field_78795_f -= eased * 1.2f + head;
                arm.field_78796_g += bodyYaw * 2.0f;
                arm.field_78808_h -= MathHelper.func_76126_a((float)(this.field_78095_p * (float)Math.PI)) * 0.4f;
            }
        }
    }

    private void animateZombieArms(EntityDrowned drowned, boolean throwingRight, boolean throwingLeft) {
        float swing = MathHelper.func_76126_a((float)(this.field_78095_p * (float)Math.PI));
        float eased = MathHelper.func_76126_a((float)((1.0f - (1.0f - this.field_78095_p) * (1.0f - this.field_78095_p)) * (float)Math.PI));
        boolean raised = !drowned.func_70631_g_() || drowned.func_184614_ca().func_190926_b();
        float direction = raised ? 1.0f : -1.0f;
        float attack = direction * swing;
        float drop = raised ? (float)(-Math.PI) / (drowned.func_184734_db() ? 1.5f : 2.25f) : 0.0f;
        float x = drop + attack * 1.2f - eased * 0.4f;
        float y = 0.1f - attack * 0.6f;
        if (!throwingRight) {
            this.field_178723_h.field_78795_f = x;
            this.field_178723_h.field_78796_g = raised ? -y : y;
            this.field_178723_h.field_78808_h = 0.0f;
        }
        if (!throwingLeft) {
            this.field_178724_i.field_78795_f = x;
            this.field_178724_i.field_78796_g = raised ? y : -y;
            this.field_178724_i.field_78808_h = 0.0f;
        }
    }

    private void bobArms(float ageInTicks) {
        float z = MathHelper.func_76134_b((float)(ageInTicks * 0.09f)) * 0.05f + 0.05f;
        float x = MathHelper.func_76126_a((float)(ageInTicks * 0.067f)) * 0.05f;
        this.field_178723_h.field_78808_h += z;
        this.field_178724_i.field_78808_h -= z;
        this.field_178723_h.field_78795_f += x;
        this.field_178724_i.field_78795_f -= x;
    }

    private void applySwimmingCycle(EntityDrowned drowned, float limbSwing) {
        float leftAmount;
        if (this.swimAmount <= 0.0f || drowned.func_184587_cr()) {
            if (this.swimAmount > 0.0f) {
                this.applySwimmingLegs(limbSwing);
            }
            return;
        }
        float cycle = limbSwing % 26.0f;
        if (cycle < 0.0f) {
            cycle += 26.0f;
        }
        EnumHandSide swingingSide = this.field_78095_p > 0.0f ? (drowned.field_184622_au == EnumHand.MAIN_HAND ? drowned.func_184591_cq() : drowned.func_184591_cq().func_188468_a()) : null;
        float rightAmount = swingingSide == EnumHandSide.RIGHT ? 0.0f : this.swimAmount;
        float f = leftAmount = swingingSide == EnumHandSide.LEFT ? 0.0f : this.swimAmount;
        if (cycle < 14.0f) {
            ModelDrowned.applySwimArm(this.field_178724_i, leftAmount, 0.0f, (float)Math.PI, (float)Math.PI + 1.8707964f * ModelDrowned.armAngle(cycle) / ModelDrowned.armAngle(14.0f), true);
            ModelDrowned.applySwimArm(this.field_178723_h, rightAmount, 0.0f, (float)Math.PI, (float)Math.PI - 1.8707964f * ModelDrowned.armAngle(cycle) / ModelDrowned.armAngle(14.0f), false);
        } else if (cycle < 22.0f) {
            float progress = (cycle - 14.0f) / 8.0f;
            ModelDrowned.applySwimArm(this.field_178724_i, leftAmount, 1.5707964f * progress, (float)Math.PI, 5.012389f - 1.8707964f * progress, true);
            ModelDrowned.applySwimArm(this.field_178723_h, rightAmount, 1.5707964f * progress, (float)Math.PI, 1.2707963f + 1.8707964f * progress, false);
        } else {
            float progress = (cycle - 22.0f) / 4.0f;
            ModelDrowned.applySwimArm(this.field_178724_i, leftAmount, 1.5707964f * (1.0f - progress), (float)Math.PI, (float)Math.PI, true);
            ModelDrowned.applySwimArm(this.field_178723_h, rightAmount, 1.5707964f * (1.0f - progress), (float)Math.PI, (float)Math.PI, false);
        }
        this.applySwimmingLegs(limbSwing);
    }

    private void applySwimmingLegs(float limbSwing) {
        this.field_178722_k.field_78795_f = ModelDrowned.lerp(this.swimAmount, this.field_178722_k.field_78795_f, 0.3f * MathHelper.func_76134_b((float)(limbSwing * 0.33333334f + (float)Math.PI)));
        this.field_178721_j.field_78795_f = ModelDrowned.lerp(this.swimAmount, this.field_178721_j.field_78795_f, 0.3f * MathHelper.func_76134_b((float)(limbSwing * 0.33333334f)));
    }

    private static void applySwimArm(ModelRenderer arm, float amount, float x, float y, float z, boolean rotational) {
        arm.field_78795_f = rotational ? ModelDrowned.rotLerp(amount, arm.field_78795_f, x) : ModelDrowned.lerp(amount, arm.field_78795_f, x);
        arm.field_78796_g = rotational ? ModelDrowned.rotLerp(amount, arm.field_78796_g, y) : ModelDrowned.lerp(amount, arm.field_78796_g, y);
        arm.field_78808_h = rotational ? ModelDrowned.rotLerp(amount, arm.field_78808_h, z) : ModelDrowned.lerp(amount, arm.field_78808_h, z);
    }

    private void restorePivots(EntityDrowned drowned) {
        boolean child = this instanceof ModelBabyDrowned;
        float ageScale = child ? 0.5f : 1.0f;
        float headY = child ? 15.25f : 0.0f;
        float bodyY = child ? 17.5f : 0.0f;
        float armY = child ? 15.5f : 2.0f;
        float legY = child ? 20.0f : 12.0f;
        this.field_78116_c.field_78797_d = headY + (this.field_78117_n ? 4.2f : 0.0f);
        this.field_78115_e.field_78797_d = bodyY + (this.field_78117_n ? 3.2f : 0.0f);
        this.field_178723_h.field_78797_d = armY + (this.field_78117_n ? 3.2f : 0.0f);
        this.field_178724_i.field_78797_d = armY + (this.field_78117_n ? 3.2f : 0.0f);
        this.field_178721_j.field_78797_d = legY;
        this.field_178722_k.field_78797_d = legY;
        this.field_178721_j.field_78798_e = this.field_78117_n ? 4.0f : 0.0f;
        float f = this.field_178722_k.field_78798_e = this.field_78117_n ? 4.0f : 0.0f;
        if (this.field_78095_p > 0.0f) {
            float radius = 5.0f * ageScale;
            this.field_178723_h.field_78798_e = MathHelper.func_76126_a((float)this.field_78115_e.field_78796_g) * radius;
            this.field_178723_h.field_78800_c = -MathHelper.func_76134_b((float)this.field_78115_e.field_78796_g) * radius;
            this.field_178724_i.field_78798_e = -MathHelper.func_76126_a((float)this.field_78115_e.field_78796_g) * radius;
            this.field_178724_i.field_78800_c = MathHelper.func_76134_b((float)this.field_78115_e.field_78796_g) * radius;
        } else {
            this.field_178723_h.field_78798_e = 0.0f;
            this.field_178724_i.field_78798_e = 0.0f;
            this.field_178723_h.field_78800_c = child ? -3.0f : -5.0f;
            this.field_178724_i.field_78800_c = child ? 3.0f : 5.0f;
        }
    }

    private static float armAngle(float value) {
        return -65.0f * value + value * value;
    }

    private static float rotLerp(float amount, float from, float to) {
        float delta = (to - from) % ((float)Math.PI * 2);
        if (delta < (float)(-Math.PI)) {
            delta += (float)Math.PI * 2;
        }
        if (delta >= (float)Math.PI) {
            delta -= (float)Math.PI * 2;
        }
        return from + amount * delta;
    }

    private static float lerp(float amount, float from, float to) {
        return from + amount * (to - from);
    }
}

