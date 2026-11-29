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
import xy177.farmersfuturedelight.common.entity.EntityGoat;

@SideOnly(value=Side.CLIENT)
public class ModelGoat
extends ModelBase {
    protected final ModelRenderer head;
    protected final ModelRenderer leftHorn;
    protected final ModelRenderer rightHorn;
    protected final ModelRenderer body;
    protected final ModelRenderer leftHindLeg;
    protected final ModelRenderer rightHindLeg;
    protected final ModelRenderer leftFrontLeg;
    protected final ModelRenderer rightFrontLeg;

    public ModelGoat() {
        this.field_78090_t = 64;
        this.field_78089_u = 64;
        this.head = new ModelRenderer((ModelBase)this);
        this.head.func_78793_a(1.0f, 14.0f, 0.0f);
        ModelRenderer rightEar = new ModelRenderer((ModelBase)this, 2, 61);
        rightEar.func_78789_a(-6.0f, -11.0f, -10.0f, 3, 2, 1);
        this.head.func_78792_a(rightEar);
        ModelRenderer leftEar = new ModelRenderer((ModelBase)this, 2, 61);
        leftEar.field_78809_i = true;
        leftEar.func_78789_a(2.0f, -11.0f, -10.0f, 3, 2, 1);
        this.head.func_78792_a(leftEar);
        ModelRenderer goatee = new ModelRenderer((ModelBase)this, 23, 52);
        goatee.func_78789_a(-0.5f, -3.0f, -14.0f, 0, 7, 5);
        this.head.func_78792_a(goatee);
        this.leftHorn = new ModelRenderer((ModelBase)this, 12, 55);
        this.leftHorn.func_78789_a(-0.01f, -16.0f, -10.0f, 2, 7, 2);
        this.head.func_78792_a(this.leftHorn);
        this.rightHorn = new ModelRenderer((ModelBase)this, 12, 55);
        this.rightHorn.func_78789_a(-2.99f, -16.0f, -10.0f, 2, 7, 2);
        this.head.func_78792_a(this.rightHorn);
        ModelRenderer nose = new ModelRenderer((ModelBase)this, 34, 46);
        nose.func_78793_a(0.0f, -8.0f, -8.0f);
        nose.field_78795_f = 0.9599f;
        nose.func_78789_a(-3.0f, -4.0f, -8.0f, 5, 7, 10);
        this.head.func_78792_a(nose);
        this.body = new ModelRenderer((ModelBase)this, 1, 1);
        this.body.func_78793_a(0.0f, 24.0f, 0.0f);
        this.body.func_78789_a(-4.0f, -17.0f, -7.0f, 9, 11, 16);
        this.body.func_78784_a(0, 28);
        this.body.func_78789_a(-5.0f, -18.0f, -8.0f, 11, 14, 11);
        this.leftHindLeg = new ModelRenderer((ModelBase)this, 36, 29);
        this.leftHindLeg.func_78793_a(1.0f, 14.0f, 4.0f);
        this.leftHindLeg.func_78789_a(0.0f, 4.0f, 0.0f, 3, 6, 3);
        this.rightHindLeg = new ModelRenderer((ModelBase)this, 49, 29);
        this.rightHindLeg.func_78793_a(-3.0f, 14.0f, 4.0f);
        this.rightHindLeg.func_78789_a(0.0f, 4.0f, 0.0f, 3, 6, 3);
        this.leftFrontLeg = new ModelRenderer((ModelBase)this, 49, 2);
        this.leftFrontLeg.func_78793_a(1.0f, 14.0f, -6.0f);
        this.leftFrontLeg.func_78789_a(0.0f, 0.0f, 0.0f, 3, 10, 3);
        this.rightFrontLeg = new ModelRenderer((ModelBase)this, 35, 2);
        this.rightFrontLeg.func_78793_a(-3.0f, 14.0f, -6.0f);
        this.rightFrontLeg.func_78789_a(0.0f, 0.0f, 0.0f, 3, 10, 3);
    }

    public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        this.head.func_78785_a(scale);
        this.body.func_78785_a(scale);
        this.leftHindLeg.func_78785_a(scale);
        this.rightHindLeg.func_78785_a(scale);
        this.leftFrontLeg.func_78785_a(scale);
        this.rightFrontLeg.func_78785_a(scale);
    }

    public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale, Entity entity) {
        EntityGoat goat = (EntityGoat)entity;
        this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180);
        float rammingRotation = goat.getRammingXHeadRot();
        this.head.field_78795_f = rammingRotation == 0.0f ? headPitch * ((float)Math.PI / 180) : rammingRotation;
        this.rightHindLeg.field_78795_f = MathHelper.func_76134_b((float)(limbSwing * 0.6662f)) * 1.4f * limbSwingAmount;
        this.leftHindLeg.field_78795_f = MathHelper.func_76134_b((float)(limbSwing * 0.6662f + (float)Math.PI)) * 1.4f * limbSwingAmount;
        this.rightFrontLeg.field_78795_f = MathHelper.func_76134_b((float)(limbSwing * 0.6662f + (float)Math.PI)) * 1.4f * limbSwingAmount;
        this.leftFrontLeg.field_78795_f = MathHelper.func_76134_b((float)(limbSwing * 0.6662f)) * 1.4f * limbSwingAmount;
        this.leftHorn.field_78806_j = goat.hasLeftHorn();
        this.rightHorn.field_78806_j = goat.hasRightHorn();
    }
}

