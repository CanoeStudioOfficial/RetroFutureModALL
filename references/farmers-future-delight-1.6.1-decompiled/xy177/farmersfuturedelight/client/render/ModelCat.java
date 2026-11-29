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

public class ModelCat
extends ModelBase {
    private final ModelRenderer head;
    private final ModelRenderer body;
    private final ModelRenderer tail1;
    private final ModelRenderer tail2;
    private final ModelRenderer backLeftLeg;
    private final ModelRenderer backRightLeg;
    private final ModelRenderer frontLeftLeg;
    private final ModelRenderer frontRightLeg;
    private float partialTicks;

    public ModelCat() {
        this.field_78090_t = 64;
        this.field_78089_u = 32;
        this.func_78085_a("head.main", 0, 0);
        this.func_78085_a("head.nose", 0, 24);
        this.func_78085_a("head.ear1", 0, 10);
        this.func_78085_a("head.ear2", 6, 10);
        this.head = new ModelRenderer((ModelBase)this, "head");
        this.head.func_78786_a("main", -2.5f, -2.0f, -3.0f, 5, 4, 5);
        this.head.func_78786_a("nose", -1.5f, 0.0f, -4.0f, 3, 2, 2);
        this.head.func_78786_a("ear1", -2.0f, -3.0f, 0.0f, 1, 1, 2);
        this.head.func_78786_a("ear2", 1.0f, -3.0f, 0.0f, 1, 1, 2);
        this.head.func_78793_a(0.0f, 15.0f, -9.0f);
        this.body = new ModelRenderer((ModelBase)this, 20, 0);
        this.body.func_78790_a(-2.0f, 3.0f, -8.0f, 4, 16, 6, 0.0f);
        this.body.func_78793_a(0.0f, 12.0f, -10.0f);
        this.tail1 = new ModelRenderer((ModelBase)this, 0, 15);
        this.tail1.func_78789_a(-0.5f, 0.0f, 0.0f, 1, 8, 1);
        this.tail1.field_78795_f = 0.9f;
        this.tail1.func_78793_a(0.0f, 15.0f, 8.0f);
        this.tail2 = new ModelRenderer((ModelBase)this, 4, 15);
        this.tail2.func_78789_a(-0.5f, 0.0f, 0.0f, 1, 8, 1);
        this.tail2.func_78793_a(0.0f, 20.0f, 14.0f);
        this.backLeftLeg = new ModelRenderer((ModelBase)this, 8, 13);
        this.backLeftLeg.func_78789_a(-1.0f, 0.0f, 1.0f, 2, 6, 2);
        this.backLeftLeg.func_78793_a(1.1f, 18.0f, 5.0f);
        this.backRightLeg = new ModelRenderer((ModelBase)this, 8, 13);
        this.backRightLeg.func_78789_a(-1.0f, 0.0f, 1.0f, 2, 6, 2);
        this.backRightLeg.func_78793_a(-1.1f, 18.0f, 5.0f);
        this.frontLeftLeg = new ModelRenderer((ModelBase)this, 40, 0);
        this.frontLeftLeg.func_78789_a(-1.0f, 0.0f, 0.0f, 2, 10, 2);
        this.frontLeftLeg.func_78793_a(1.2f, 14.1f, -5.0f);
        this.frontRightLeg = new ModelRenderer((ModelBase)this, 40, 0);
        this.frontRightLeg.func_78789_a(-1.0f, 0.0f, 0.0f, 2, 10, 2);
        this.frontRightLeg.func_78793_a(-1.2f, 14.1f, -5.0f);
    }

    public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        this.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entity);
        this.head.func_78785_a(scale);
        this.renderBody(scale);
    }

    private void renderBody(float scale) {
        this.body.func_78785_a(scale);
        this.tail1.func_78785_a(scale);
        this.tail2.func_78785_a(scale);
        this.backLeftLeg.func_78785_a(scale);
        this.backRightLeg.func_78785_a(scale);
        this.frontLeftLeg.func_78785_a(scale);
        this.frontRightLeg.func_78785_a(scale);
    }

    public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale, Entity entity) {
        float lying;
        EntityOcelot cat = (EntityOcelot)entity;
        this.head.field_78795_f = headPitch * ((float)Math.PI / 180);
        this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180);
        if (!cat.func_70906_o()) {
            this.body.field_78795_f = 1.5707964f;
            if (cat.func_70051_ag()) {
                this.backLeftLeg.field_78795_f = MathHelper.func_76134_b((float)(limbSwing * 0.6662f)) * limbSwingAmount;
                this.backRightLeg.field_78795_f = MathHelper.func_76134_b((float)(limbSwing * 0.6662f + 0.3f)) * limbSwingAmount;
                this.frontLeftLeg.field_78795_f = MathHelper.func_76134_b((float)(limbSwing * 0.6662f + (float)Math.PI + 0.3f)) * limbSwingAmount;
                this.frontRightLeg.field_78795_f = MathHelper.func_76134_b((float)(limbSwing * 0.6662f + (float)Math.PI)) * limbSwingAmount;
                this.tail2.field_78795_f = 1.7278761f + 0.31415927f * MathHelper.func_76134_b((float)limbSwing) * limbSwingAmount;
            } else {
                this.backLeftLeg.field_78795_f = MathHelper.func_76134_b((float)(limbSwing * 0.6662f)) * limbSwingAmount;
                this.backRightLeg.field_78795_f = MathHelper.func_76134_b((float)(limbSwing * 0.6662f + (float)Math.PI)) * limbSwingAmount;
                this.frontLeftLeg.field_78795_f = MathHelper.func_76134_b((float)(limbSwing * 0.6662f + (float)Math.PI)) * limbSwingAmount;
                this.frontRightLeg.field_78795_f = MathHelper.func_76134_b((float)(limbSwing * 0.6662f)) * limbSwingAmount;
                this.tail2.field_78795_f = 1.7278761f + 0.7853982f * MathHelper.func_76134_b((float)limbSwing) * limbSwingAmount;
            }
        }
        float f = lying = cat instanceof EntityCat ? ((EntityCat)cat).getLieDownAmount(this.partialTicks) : 0.0f;
        if (lying > 0.0f) {
            this.head.field_78808_h = ModelCat.lerpAngle(lying, this.head.field_78808_h, -1.2707963f);
            this.head.field_78796_g = ModelCat.lerpAngle(lying, this.head.field_78796_g, 1.2707963f);
            this.frontLeftLeg.field_78795_f = -1.2707963f;
            this.frontRightLeg.field_78795_f = -0.47079635f;
            this.frontRightLeg.field_78808_h = -0.2f;
            this.frontRightLeg.field_78800_c += 1.0f;
            this.backLeftLeg.field_78795_f = -0.4f;
            this.backRightLeg.field_78795_f = 0.5f;
            this.backRightLeg.field_78808_h = -0.5f;
            this.backRightLeg.field_78800_c += 0.8f;
            this.backRightLeg.field_78797_d += 2.0f;
            this.tail1.field_78795_f = ModelCat.lerpAngle(cat instanceof EntityCat ? ((EntityCat)cat).getLieDownTailAmount(this.partialTicks) : 0.0f, this.tail1.field_78795_f, 0.8f);
            this.tail2.field_78795_f = ModelCat.lerpAngle(cat instanceof EntityCat ? ((EntityCat)cat).getLieDownTailAmount(this.partialTicks) : 0.0f, this.tail2.field_78795_f, -0.4f);
        }
        float relaxed = cat instanceof EntityCat ? ((EntityCat)cat).getRelaxStateOneAmount(this.partialTicks) : 0.0f;
        this.head.field_78795_f = ModelCat.lerpAngle(relaxed, this.head.field_78795_f, -0.58177644f);
    }

    public void func_78086_a(EntityLivingBase entity, float limbSwing, float limbSwingAmount, float partialTickTime) {
        EntityOcelot cat = (EntityOcelot)entity;
        this.partialTicks = partialTickTime;
        this.body.field_78797_d = 12.0f;
        this.body.field_78798_e = -10.0f;
        this.head.field_78797_d = 15.0f;
        this.head.field_78798_e = -9.0f;
        this.tail1.field_78797_d = 15.0f;
        this.tail1.field_78798_e = 8.0f;
        this.tail2.field_78797_d = 20.0f;
        this.tail2.field_78798_e = 14.0f;
        this.frontLeftLeg.field_78797_d = 14.1f;
        this.frontLeftLeg.field_78798_e = -5.0f;
        this.frontRightLeg.field_78797_d = 14.1f;
        this.frontRightLeg.field_78798_e = -5.0f;
        this.backLeftLeg.field_78797_d = 18.0f;
        this.backLeftLeg.field_78798_e = 5.0f;
        this.backRightLeg.field_78797_d = 18.0f;
        this.frontRightLeg.field_78800_c = -1.2f;
        this.backRightLeg.field_78800_c = -1.1f;
        this.backRightLeg.field_78798_e = 5.0f;
        this.head.field_78796_g = 0.0f;
        this.head.field_78808_h = 0.0f;
        this.body.field_78795_f = 1.5707964f;
        this.tail1.field_78795_f = 0.9f;
        this.tail2.field_78795_f = 0.0f;
        this.frontLeftLeg.field_78795_f = 0.0f;
        this.frontLeftLeg.field_78808_h = 0.0f;
        this.frontRightLeg.field_78795_f = 0.0f;
        this.frontRightLeg.field_78808_h = 0.0f;
        this.backLeftLeg.field_78795_f = 0.0f;
        this.backRightLeg.field_78795_f = 0.0f;
        this.backRightLeg.field_78808_h = 0.0f;
        this.frontLeftLeg.field_78800_c = 1.2f;
        this.frontRightLeg.field_78800_c = -1.2f;
        this.backLeftLeg.field_78800_c = 1.1f;
        this.backRightLeg.field_78800_c = -1.1f;
        this.backRightLeg.field_78797_d = 18.0f;
        if (cat.func_70093_af()) {
            this.body.field_78797_d += 1.0f;
            this.head.field_78797_d += 2.0f;
            this.tail1.field_78797_d += 1.0f;
            this.tail2.field_78797_d -= 4.0f;
            this.tail2.field_78798_e += 2.0f;
            this.tail1.field_78795_f = 1.5707964f;
            this.tail2.field_78795_f = 1.5707964f;
        } else if (cat.func_70051_ag()) {
            this.tail2.field_78797_d = this.tail1.field_78797_d;
            this.tail2.field_78798_e += 2.0f;
            this.tail1.field_78795_f = 1.5707964f;
            this.tail2.field_78795_f = 1.5707964f;
        } else if (cat.func_70906_o()) {
            this.body.field_78795_f = 0.7853982f;
            this.body.field_78797_d -= 4.0f;
            this.body.field_78798_e += 5.0f;
            this.head.field_78797_d -= 3.3f;
            this.head.field_78798_e += 1.0f;
            this.tail1.field_78797_d += 8.0f;
            this.tail1.field_78798_e -= 2.0f;
            this.tail2.field_78797_d += 2.0f;
            this.tail2.field_78798_e -= 0.8f;
            this.tail1.field_78795_f = 1.7278761f;
            this.tail2.field_78795_f = 2.670354f;
            this.frontLeftLeg.field_78795_f = -0.15707964f;
            this.frontLeftLeg.field_78797_d = 16.1f;
            this.frontLeftLeg.field_78798_e = -7.0f;
            this.frontRightLeg.field_78795_f = -0.15707964f;
            this.frontRightLeg.field_78797_d = 16.1f;
            this.frontRightLeg.field_78798_e = -7.0f;
            this.backLeftLeg.field_78795_f = -1.5707964f;
            this.backLeftLeg.field_78797_d = 21.0f;
            this.backLeftLeg.field_78798_e = 1.0f;
            this.backRightLeg.field_78795_f = -1.5707964f;
            this.backRightLeg.field_78797_d = 21.0f;
            this.backRightLeg.field_78798_e = 1.0f;
        }
    }

    private static float lerpAngle(float amount, float start, float end) {
        return start + MathHelper.func_76142_g((float)(end - start)) * amount;
    }
}

