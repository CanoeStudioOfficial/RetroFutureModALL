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
public class ModelGoatBaby
extends ModelBase {
    private final ModelRenderer head;
    private final ModelRenderer leftHorn;
    private final ModelRenderer rightHorn;
    private final ModelRenderer body;
    private final ModelRenderer leftHindLeg;
    private final ModelRenderer rightHindLeg;
    private final ModelRenderer leftFrontLeg;
    private final ModelRenderer rightFrontLeg;

    public ModelGoatBaby() {
        this.field_78090_t = 64;
        this.field_78089_u = 64;
        this.leftHindLeg = new ModelRenderer((ModelBase)this, 29, 12);
        this.leftHindLeg.func_78793_a(1.5f, 19.5f, 3.0f);
        this.leftHindLeg.func_78789_a(-1.0f, -0.5f, -1.0f, 2, 5, 2);
        this.rightHindLeg = new ModelRenderer((ModelBase)this, 21, 12);
        this.rightHindLeg.func_78793_a(-1.5f, 19.5f, 3.0f);
        this.rightHindLeg.func_78789_a(-1.0f, -0.5f, -1.0f, 2, 5, 2);
        this.rightFrontLeg = new ModelRenderer((ModelBase)this, 21, 5);
        this.rightFrontLeg.func_78793_a(-1.5f, 19.5f, -2.0f);
        this.rightFrontLeg.func_78789_a(-1.0f, -0.5f, -1.0f, 2, 5, 2);
        this.leftFrontLeg = new ModelRenderer((ModelBase)this, 29, 5);
        this.leftFrontLeg.func_78793_a(1.5f, 19.5f, -2.0f);
        this.leftFrontLeg.func_78789_a(-1.0f, -0.5f, -1.0f, 2, 5, 2);
        this.body = new ModelRenderer((ModelBase)this, 0, 10);
        this.body.func_78793_a(0.0f, 17.8f, 0.0f);
        this.body.func_78789_a(-3.0f, -2.3f, -4.5f, 6, 5, 9);
        this.body.func_78784_a(0, 24);
        this.body.func_78789_a(-2.5f, -2.2f, -4.0f, 5, 4, 8);
        this.head = new ModelRenderer((ModelBase)this, 0, 0);
        this.head.func_78793_a(0.0f, 15.5f, -3.0f);
        this.head.field_78795_f = 0.4363f;
        this.head.func_78789_a(-2.0f, -3.8126f, -5.1548f, 4, 4, 6);
        this.rightHorn = new ModelRenderer((ModelBase)this, 24, 0);
        this.rightHorn.field_78809_i = true;
        this.rightHorn.func_78793_a(-1.5f, -1.5f, -1.0f);
        this.rightHorn.field_78795_f = -0.3926991f;
        this.rightHorn.func_78789_a(0.0f, -4.5f, 0.0f, 1, 2, 1);
        this.head.func_78792_a(this.rightHorn);
        this.leftHorn = new ModelRenderer((ModelBase)this, 24, 0);
        this.leftHorn.field_78809_i = true;
        this.leftHorn.func_78793_a(-1.5f, -1.5f, -1.0f);
        this.leftHorn.field_78795_f = -0.3926991f;
        this.leftHorn.func_78789_a(2.0f, -4.5f, 0.0f, 1, 2, 1);
        this.head.func_78792_a(this.leftHorn);
        ModelRenderer rightEar = new ModelRenderer((ModelBase)this, 0, 12);
        rightEar.field_78809_i = true;
        rightEar.func_78793_a(-1.7f, -2.3126f, 0.1452f);
        rightEar.field_78796_g = -0.5236f;
        rightEar.func_78789_a(-2.0f, -0.5f, -0.5f, 2, 1, 1);
        this.head.func_78792_a(rightEar);
        ModelRenderer leftEar = new ModelRenderer((ModelBase)this, 0, 12);
        leftEar.func_78793_a(1.7f, -2.3126f, 0.1452f);
        leftEar.field_78796_g = 0.5236f;
        leftEar.func_78789_a(0.0f, -0.5f, -0.5f, 2, 1, 1);
        this.head.func_78792_a(leftEar);
        ModelRenderer headMain = new ModelRenderer((ModelBase)this, 0, 0);
        headMain.func_78793_a(0.0f, -1.3126f, -1.1548f);
        headMain.func_78789_a(-2.0f, -2.5f, -4.0f, 4, 4, 6);
        this.head.func_78792_a(headMain);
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
        this.head.field_78795_f = rammingRotation == 0.0f ? 0.3926991f : rammingRotation;
        this.rightHindLeg.field_78795_f = MathHelper.func_76134_b((float)(limbSwing * 0.6662f)) * 1.4f * limbSwingAmount;
        this.leftHindLeg.field_78795_f = MathHelper.func_76134_b((float)(limbSwing * 0.6662f + (float)Math.PI)) * 1.4f * limbSwingAmount;
        this.rightFrontLeg.field_78795_f = MathHelper.func_76134_b((float)(limbSwing * 0.6662f + (float)Math.PI)) * 1.4f * limbSwingAmount;
        this.leftFrontLeg.field_78795_f = MathHelper.func_76134_b((float)(limbSwing * 0.6662f)) * 1.4f * limbSwingAmount;
        this.leftHorn.field_78806_j = goat.hasLeftHorn();
        this.rightHorn.field_78806_j = goat.hasRightHorn();
    }
}

