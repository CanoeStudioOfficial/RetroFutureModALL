/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelBiped
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.monster.EntityPigZombie
 *  net.minecraft.util.EnumHandSide
 *  net.minecraft.util.math.MathHelper
 */
package xy177.farmersfuturedelight.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.util.EnumHandSide;
import net.minecraft.util.math.MathHelper;
import xy177.farmersfuturedelight.common.entity.EntityPiglin;
import xy177.farmersfuturedelight.common.item.ItemCrossbow;

public final class ModelPiglin
extends ModelBiped {
    private final boolean baby;
    private final ModelRenderer leftEar;
    private final ModelRenderer rightEar;
    private final ModelRenderer[] outerLayers;

    public ModelPiglin(boolean baby) {
        super(0.0f, 0.0f, 64, 64);
        this.baby = baby;
        if (baby) {
            this.field_78115_e = this.part(0, 13, 0.0f, 18.0f, -0.5f);
            this.field_78115_e.func_78789_a(-3.0f, -3.0f, -1.0f, 6, 5, 3);
            this.field_78116_c = this.part(0, 0, 0.0f, 15.0f, 0.0f);
            this.field_78116_c.func_78789_a(-4.5f, -6.0f, -3.5f, 9, 6, 7);
            this.field_78116_c.func_78784_a(21, 30).func_78789_a(-1.5f, -3.0f, -4.5f, 3, 3, 1);
            this.leftEar = this.part(0, 0, 4.2f, -4.0f, 0.0f);
            this.rightEar = this.part(0, 0, -4.2f, -4.0f, 0.0f);
            ModelRenderer leftShape = this.part(0, 21, 1.0f, 1.75f, 0.0f);
            leftShape.func_78789_a(-0.5f, -3.0f, -2.0f, 1, 6, 4);
            leftShape.field_78808_h = -0.6109f;
            this.leftEar.func_78792_a(leftShape);
            ModelRenderer rightShape = this.part(18, 13, -1.0f, 1.75f, 0.0f);
            rightShape.func_78789_a(-0.5f, -3.0f, -2.0f, 1, 6, 4);
            rightShape.field_78808_h = 0.6109f;
            this.rightEar.func_78792_a(rightShape);
            this.field_178724_i = this.part(28, 13, 4.0f, 15.0f, 0.0f);
            this.field_178724_i.func_78789_a(-1.0f, 0.0f, -1.5f, 2, 5, 3);
            this.field_178723_h = this.part(10, 30, -4.0f, 15.0f, 0.0f);
            this.field_178723_h.func_78789_a(-1.0f, 0.0f, -1.5f, 2, 5, 3);
            this.field_178721_j = this.part(22, 23, -1.5f, 20.0f, 0.0f);
            this.field_178721_j.func_78789_a(-1.5f, 0.0f, -1.5f, 3, 4, 3);
            this.field_178722_k = this.part(10, 23, 1.5f, 20.0f, 0.0f);
            this.field_178722_k.func_78789_a(-1.5f, 0.0f, -1.5f, 3, 4, 3);
            this.outerLayers = new ModelRenderer[0];
        } else {
            this.field_78116_c = this.part(0, 0, 0.0f, 0.0f, 0.0f);
            this.field_78116_c.func_78789_a(-5.0f, -8.0f, -4.0f, 10, 8, 8);
            this.field_78116_c.func_78784_a(31, 1).func_78789_a(-2.0f, -4.0f, -5.0f, 4, 4, 1);
            this.field_78116_c.func_78784_a(2, 4).func_78789_a(2.0f, -2.0f, -5.0f, 1, 2, 1);
            this.field_78116_c.func_78784_a(2, 0).func_78789_a(-3.0f, -2.0f, -5.0f, 1, 2, 1);
            this.leftEar = this.part(51, 6, 4.5f, -6.0f, 0.0f);
            this.leftEar.func_78789_a(0.0f, 0.0f, -2.0f, 1, 5, 4);
            this.rightEar = this.part(39, 6, -4.5f, -6.0f, 0.0f);
            this.rightEar.func_78789_a(-1.0f, 0.0f, -2.0f, 1, 5, 4);
            this.field_178724_i = this.part(32, 48, 5.0f, 2.0f, 0.0f);
            this.field_178724_i.func_78789_a(-1.0f, -2.0f, -2.0f, 4, 12, 4);
            this.field_178722_k = this.part(16, 48, 1.9f, 12.0f, 0.0f);
            this.field_178722_k.func_78789_a(-2.0f, 0.0f, -2.0f, 4, 12, 4);
            ModelRenderer jacket = this.part(16, 32, 0.0f, 0.0f, 0.0f);
            jacket.func_78790_a(-4.0f, 0.0f, -2.0f, 8, 12, 4, 0.25f);
            ModelRenderer rightSleeve = this.part(40, 32, -5.0f, 2.0f, 0.0f);
            rightSleeve.func_78790_a(-3.0f, -2.0f, -2.0f, 4, 12, 4, 0.25f);
            ModelRenderer leftSleeve = this.part(48, 48, 5.0f, 2.0f, 0.0f);
            leftSleeve.func_78790_a(-1.0f, -2.0f, -2.0f, 4, 12, 4, 0.25f);
            ModelRenderer rightPants = this.part(0, 32, -1.9f, 12.0f, 0.0f);
            rightPants.func_78790_a(-2.0f, 0.0f, -2.0f, 4, 12, 4, 0.25f);
            ModelRenderer leftPants = this.part(0, 48, 1.9f, 12.0f, 0.0f);
            leftPants.func_78790_a(-2.0f, 0.0f, -2.0f, 4, 12, 4, 0.25f);
            this.outerLayers = new ModelRenderer[]{jacket, rightSleeve, leftSleeve, rightPants, leftPants};
        }
        this.field_78116_c.func_78792_a(this.leftEar);
        this.field_78116_c.func_78792_a(this.rightEar);
        this.field_178720_f.field_78806_j = false;
    }

    private ModelRenderer part(int textureX, int textureY, float posX, float posY, float posZ) {
        ModelRenderer part = new ModelRenderer((ModelBase)this, textureX, textureY);
        part.func_78793_a(posX, posY, posZ);
        return part;
    }

    public void renderHead(float yaw, float animation) {
        this.field_78116_c.field_78796_g = yaw * ((float)Math.PI / 180);
        float phase = animation * (float)Math.PI * 0.2f;
        this.leftEar.field_78808_h = -(MathHelper.func_76134_b((float)(phase * 1.2f)) + 2.5f) * 0.2f;
        this.rightEar.field_78808_h = (MathHelper.func_76134_b((float)phase) + 2.5f) * 0.2f;
        this.field_78116_c.func_78785_a(0.0625f);
    }

    public void func_78088_a(Entity entity, float swing, float amount, float age, float headYaw, float pitch, float scale) {
        this.func_78087_a(swing, amount, age, headYaw, pitch, scale, entity);
        this.field_78116_c.func_78785_a(scale);
        this.field_78115_e.func_78785_a(scale);
        this.field_178723_h.func_78785_a(scale);
        this.field_178724_i.func_78785_a(scale);
        this.field_178721_j.func_78785_a(scale);
        this.field_178722_k.func_78785_a(scale);
        if (!this.baby) {
            ModelPiglin.func_178685_a((ModelRenderer)this.field_78115_e, (ModelRenderer)this.outerLayers[0]);
            ModelPiglin.func_178685_a((ModelRenderer)this.field_178723_h, (ModelRenderer)this.outerLayers[1]);
            ModelPiglin.func_178685_a((ModelRenderer)this.field_178724_i, (ModelRenderer)this.outerLayers[2]);
            ModelPiglin.func_178685_a((ModelRenderer)this.field_178721_j, (ModelRenderer)this.outerLayers[3]);
            ModelPiglin.func_178685_a((ModelRenderer)this.field_178722_k, (ModelRenderer)this.outerLayers[4]);
            for (ModelRenderer layer : this.outerLayers) {
                layer.func_78785_a(scale);
            }
        }
    }

    public void func_78087_a(float swing, float amount, float age, float headYaw, float pitch, float scale, Entity entity) {
        this.field_78091_s = false;
        this.field_78117_n = false;
        super.func_78087_a(swing, amount, age, headYaw, pitch, scale, entity);
        this.field_78116_c.func_78793_a(0.0f, this.baby ? 15.0f : 0.0f, 0.0f);
        this.field_78115_e.func_78793_a(0.0f, this.baby ? 18.0f : 0.0f, this.baby ? -0.5f : 0.0f);
        this.field_178723_h.func_78793_a(this.baby ? -4.0f : -5.0f, this.baby ? 15.0f : 2.0f, 0.0f);
        this.field_178724_i.func_78793_a(this.baby ? 4.0f : 5.0f, this.baby ? 15.0f : 2.0f, 0.0f);
        this.field_178721_j.func_78793_a(this.baby ? -1.5f : -1.9f, this.baby ? 20.0f : 12.0f, 0.0f);
        this.field_178722_k.func_78793_a(this.baby ? 1.5f : 1.9f, this.baby ? 20.0f : 12.0f, 0.0f);
        float angle = this.baby ? 0.08726646f : 0.5235988f;
        float frequency = age * 0.1f + swing * 0.5f;
        float amplitude = 0.08f + amount * 0.4f;
        this.leftEar.field_78808_h = -angle - MathHelper.func_76134_b((float)(frequency * 1.2f)) * amplitude;
        this.rightEar.field_78808_h = angle + MathHelper.func_76134_b((float)frequency) * amplitude;
        if (entity instanceof EntityPiglin) {
            EntityPiglin piglin = (EntityPiglin)entity;
            if (piglin.isDancing()) {
                float phase = age / 60.0f;
                this.field_78116_c.field_78800_c += MathHelper.func_76126_a((float)(phase * 10.0f));
                this.field_78116_c.field_78797_d += MathHelper.func_76126_a((float)(phase * 40.0f)) + 0.4f;
                this.field_178723_h.field_78808_h = (float)Math.PI / 180 * (70.0f + MathHelper.func_76134_b((float)(phase * 40.0f)) * 10.0f);
                this.field_178724_i.field_78808_h = -this.field_178723_h.field_78808_h;
                this.field_178723_h.field_78797_d += MathHelper.func_76126_a((float)(phase * 40.0f)) * 0.5f - 0.5f;
                this.field_178724_i.field_78797_d += MathHelper.func_76126_a((float)(phase * 40.0f)) * 0.5f + 0.5f;
                this.field_78115_e.field_78797_d += MathHelper.func_76126_a((float)(phase * 40.0f)) * 0.35f;
            } else if (piglin.isAdmiring()) {
                this.field_78116_c.field_78795_f = 0.5f;
                this.field_78116_c.field_78796_g = 0.0f;
                this.field_178724_i.field_78796_g = 0.5f;
                this.field_178724_i.field_78795_f = -0.9f;
            } else if (piglin.hasCrossbow() && (piglin.isChargingCrossbow() || ItemCrossbow.isCharged(piglin.func_184614_ca()))) {
                float side;
                boolean rightHanded = piglin.func_184591_cq() == EnumHandSide.RIGHT;
                ModelRenderer mainArm = rightHanded ? this.field_178723_h : this.field_178724_i;
                ModelRenderer otherArm = rightHanded ? this.field_178724_i : this.field_178723_h;
                float f = side = rightHanded ? 1.0f : -1.0f;
                if (piglin.isChargingCrossbow()) {
                    mainArm.field_78796_g = -0.8f * side;
                    otherArm.field_78795_f = mainArm.field_78795_f = -0.97079635f;
                    float partialTicks = MathHelper.func_76131_a((float)(age - (float)piglin.field_70173_aa), (float)0.0f, (float)1.0f);
                    int duration = Math.max(5, ItemCrossbow.getChargeDuration(piglin.func_184614_ca()));
                    float fraction = MathHelper.func_76131_a((float)(((float)piglin.func_184612_cw() + partialTicks) / (float)duration), (float)0.0f, (float)1.0f);
                    otherArm.field_78796_g = (0.4f + 0.45f * fraction) * side;
                    otherArm.field_78795_f = -0.97079635f - 0.6000442f * fraction;
                } else {
                    mainArm.field_78796_g = -0.3f * side + this.field_78116_c.field_78796_g;
                    otherArm.field_78796_g = 0.6f * side + this.field_78116_c.field_78796_g;
                    mainArm.field_78795_f = -1.5707964f + this.field_78116_c.field_78795_f + 0.1f;
                    otherArm.field_78795_f = -1.5f + this.field_78116_c.field_78795_f;
                }
            } else if (piglin.isAggressive() && piglin.isHoldingMeleeWeapon() && this.field_78095_p == 0.0f) {
                if (piglin.func_184591_cq() == EnumHandSide.LEFT) {
                    this.field_178724_i.field_78795_f = -1.8f;
                } else {
                    this.field_178723_h.field_78795_f = -1.8f;
                }
            }
        } else if (entity instanceof EntityPigZombie) {
            float angleX;
            EntityPigZombie zombie = (EntityPigZombie)entity;
            boolean raised = !this.baby || zombie.func_184614_ca().func_190926_b();
            float attack = MathHelper.func_76126_a((float)(this.field_78095_p * (float)Math.PI)) * (float)(raised ? 1 : -1);
            float recovery = MathHelper.func_76126_a((float)((1.0f - (1.0f - this.field_78095_p) * (1.0f - this.field_78095_p)) * (float)Math.PI));
            this.field_178723_h.field_78795_f = angleX = (raised ? (float)(-Math.PI) / (zombie.func_184734_db() ? 1.5f : 2.25f) : 0.0f) + attack * 1.2f - recovery * 0.4f;
            this.field_178724_i.field_78795_f = angleX;
            this.field_178723_h.field_78796_g = (0.1f - attack * 0.6f) * (float)(raised ? -1 : 1);
            this.field_178724_i.field_78796_g = -this.field_178723_h.field_78796_g;
            this.field_178723_h.field_78808_h = 0.0f;
            this.field_178724_i.field_78808_h = 0.0f;
        }
    }
}

