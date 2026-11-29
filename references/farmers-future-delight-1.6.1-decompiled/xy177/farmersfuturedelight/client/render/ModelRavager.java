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
import xy177.farmersfuturedelight.common.entity.EntityRavager;

public class ModelRavager
extends ModelBase {
    private final ModelRenderer body;
    private final ModelRenderer neck;
    private final ModelRenderer head;
    private final ModelRenderer mouth;
    private final ModelRenderer rightHindLeg;
    private final ModelRenderer leftHindLeg;
    private final ModelRenderer rightFrontLeg;
    private final ModelRenderer leftFrontLeg;
    private float partialTicks;

    public ModelRavager() {
        this.field_78090_t = 128;
        this.field_78089_u = 128;
        this.body = new ModelRenderer((ModelBase)this, 0, 55);
        this.body.func_78789_a(-7.0f, -10.0f, -7.0f, 14, 16, 20);
        this.body.func_78784_a(0, 91);
        this.body.func_78789_a(-6.0f, 6.0f, -7.0f, 12, 13, 18);
        this.body.func_78793_a(0.0f, 1.0f, 2.0f);
        this.body.field_78795_f = 1.5707964f;
        this.neck = new ModelRenderer((ModelBase)this, 68, 73);
        this.neck.func_78789_a(-5.0f, -1.0f, -18.0f, 10, 10, 18);
        this.neck.func_78793_a(0.0f, -7.0f, 5.5f);
        this.head = new ModelRenderer((ModelBase)this, 0, 0);
        this.head.func_78789_a(-8.0f, -20.0f, -14.0f, 16, 20, 16);
        this.head.func_78789_a(-2.0f, -6.0f, -18.0f, 4, 8, 4);
        this.head.func_78793_a(0.0f, 16.0f, -17.0f);
        this.neck.func_78792_a(this.head);
        ModelRenderer rightHorn = new ModelRenderer((ModelBase)this, 74, 55);
        rightHorn.func_78789_a(0.0f, -14.0f, -2.0f, 2, 14, 4);
        rightHorn.func_78793_a(-10.0f, -14.0f, -8.0f);
        rightHorn.field_78795_f = 1.0995574f;
        this.head.func_78792_a(rightHorn);
        ModelRenderer leftHorn = new ModelRenderer((ModelBase)this, 74, 55);
        leftHorn.field_78809_i = true;
        leftHorn.func_78789_a(0.0f, -14.0f, -2.0f, 2, 14, 4);
        leftHorn.func_78793_a(8.0f, -14.0f, -8.0f);
        leftHorn.field_78795_f = 1.0995574f;
        this.head.func_78792_a(leftHorn);
        this.mouth = new ModelRenderer((ModelBase)this, 0, 36);
        this.mouth.func_78789_a(-8.0f, 0.0f, -16.0f, 16, 3, 16);
        this.mouth.func_78793_a(0.0f, -2.0f, 2.0f);
        this.head.func_78792_a(this.mouth);
        this.rightHindLeg = this.createLeg(96, 0, false, -8.0f, -13.0f, 18.0f);
        this.leftHindLeg = this.createLeg(96, 0, true, 8.0f, -13.0f, 18.0f);
        this.rightFrontLeg = this.createLeg(64, 0, false, -8.0f, -13.0f, -5.0f);
        this.leftFrontLeg = this.createLeg(64, 0, true, 8.0f, -13.0f, -5.0f);
    }

    private ModelRenderer createLeg(int textureX, int textureY, boolean mirror, float x, float y, float z) {
        ModelRenderer leg = new ModelRenderer((ModelBase)this, textureX, textureY);
        leg.field_78809_i = mirror;
        leg.func_78789_a(-4.0f, 0.0f, -4.0f, 8, 37, 8);
        leg.func_78793_a(x, y, z);
        return leg;
    }

    public void func_78086_a(EntityLivingBase entity, float limbSwing, float limbSwingAmount, float partialTickTime) {
        this.partialTicks = partialTickTime;
    }

    public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        this.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entity);
        this.body.func_78785_a(scale);
        this.neck.func_78785_a(scale);
        this.rightHindLeg.func_78785_a(scale);
        this.leftHindLeg.func_78785_a(scale);
        this.rightFrontLeg.func_78785_a(scale);
        this.leftFrontLeg.func_78785_a(scale);
    }

    public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale, Entity entity) {
        EntityRavager ravager = (EntityRavager)entity;
        float attackTick = Math.max(0.0f, (float)ravager.getAttackTick() - this.partialTicks);
        float stunTick = Math.max(0.0f, (float)ravager.getStunTick() - this.partialTicks);
        float roarTick = Math.max(0.0f, (float)ravager.getRoarTick() - this.partialTicks);
        if (attackTick > 0.0f) {
            float wave = MathHelper.func_76126_a((float)((1.0f - attackTick / 10.0f) * (float)Math.PI));
            float headPosition = (float)Math.pow((1.0f + wave) * 0.5f, 3.0) * 12.0f;
            this.neck.field_78798_e = -6.5f + headPosition;
            this.neck.field_78797_d = -7.0f - headPosition * MathHelper.func_76126_a((float)this.neck.field_78795_f);
            this.mouth.field_78795_f = attackTick > 5.0f ? MathHelper.func_76126_a((float)((-4.0f + attackTick) / 4.0f)) * (float)Math.PI * 0.4f : 0.15707964f * MathHelper.func_76126_a((float)((float)Math.PI * attackTick / 10.0f));
        } else {
            this.neck.field_78800_c = 0.0f;
            this.neck.field_78797_d = -7.0f;
            this.neck.field_78798_e = 5.5f;
            boolean stunned = stunTick > 0.0f;
            this.neck.field_78795_f = stunned ? 0.21991149f : 0.0f;
            this.mouth.field_78795_f = (float)Math.PI * (stunned ? 0.05f : 0.01f);
            if (stunned) {
                this.neck.field_78800_c = MathHelper.func_76126_a((float)(stunTick / 40.0f * 10.0f)) * 3.0f;
            } else if (roarTick > 0.0f) {
                float roarProgress = (20.0f - roarTick) / 20.0f;
                this.mouth.field_78795_f = 1.5707964f * MathHelper.func_76126_a((float)(roarProgress * (float)Math.PI * 0.25f));
            }
        }
        this.head.field_78795_f = headPitch * ((float)Math.PI / 180);
        this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180);
        float legRotation = 0.4f * limbSwingAmount;
        this.rightHindLeg.field_78795_f = MathHelper.func_76134_b((float)(limbSwing * 0.6662f)) * legRotation;
        this.leftHindLeg.field_78795_f = MathHelper.func_76134_b((float)(limbSwing * 0.6662f + (float)Math.PI)) * legRotation;
        this.rightFrontLeg.field_78795_f = MathHelper.func_76134_b((float)(limbSwing * 0.6662f + (float)Math.PI)) * legRotation;
        this.leftFrontLeg.field_78795_f = MathHelper.func_76134_b((float)(limbSwing * 0.6662f)) * legRotation;
    }
}

