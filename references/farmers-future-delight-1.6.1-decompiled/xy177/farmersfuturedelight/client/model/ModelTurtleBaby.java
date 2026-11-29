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
import xy177.farmersfuturedelight.common.entity.EntityTurtle;

@SideOnly(value=Side.CLIENT)
public class ModelTurtleBaby
extends ModelBase {
    private final ModelRenderer body;
    private final ModelRenderer head;
    private final ModelRenderer rightHindLeg;
    private final ModelRenderer leftHindLeg;
    private final ModelRenderer rightFrontLeg;
    private final ModelRenderer leftFrontLeg;

    public ModelTurtleBaby() {
        this.field_78090_t = 16;
        this.field_78089_u = 16;
        this.body = new ModelRenderer((ModelBase)this, 0, 0);
        this.body.func_78793_a(0.0f, 22.9f, 1.0f);
        this.body.func_78790_a(-2.0f, -1.0f, -2.0f, 4, 2, 4, 0.0f);
        this.head = new ModelRenderer((ModelBase)this, 0, 6);
        this.head.func_78793_a(0.0f, 22.9f, -1.0f);
        this.head.func_78790_a(-1.5f, -2.0f, -3.0f, 3, 3, 3, 0.0f);
        this.rightHindLeg = new ModelRenderer((ModelBase)this, -1, 0);
        this.rightHindLeg.func_78793_a(-2.0f, 23.9f, 2.5f);
        this.rightHindLeg.func_78790_a(-2.0f, 0.0f, -0.5f, 2, 0, 1, 0.0f);
        this.leftHindLeg = new ModelRenderer((ModelBase)this, -1, 1);
        this.leftHindLeg.func_78793_a(2.0f, 23.9f, 2.5f);
        this.leftHindLeg.func_78790_a(0.0f, 0.0f, -0.5f, 2, 0, 1, 0.0f);
        this.rightFrontLeg = new ModelRenderer((ModelBase)this, 8, 6);
        this.rightFrontLeg.func_78793_a(-2.0f, 23.9f, -0.5f);
        this.rightFrontLeg.func_78790_a(-2.0f, 0.0f, -0.5f, 2, 0, 1, 0.0f);
        this.leftFrontLeg = new ModelRenderer((ModelBase)this, 8, 7);
        this.leftFrontLeg.func_78793_a(2.0f, 23.9f, -0.5f);
        this.leftFrontLeg.func_78790_a(0.0f, 0.0f, -0.5f, 2, 0, 1, 0.0f);
    }

    public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        this.body.func_78785_a(scale);
        this.head.func_78785_a(scale);
        this.rightHindLeg.func_78785_a(scale);
        this.leftHindLeg.func_78785_a(scale);
        this.rightFrontLeg.func_78785_a(scale);
        this.leftFrontLeg.func_78785_a(scale);
    }

    public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale, Entity entity) {
        float swing;
        EntityTurtle turtle = (EntityTurtle)entity;
        this.rightHindLeg.field_78795_f = 0.0f;
        this.leftHindLeg.field_78795_f = 0.0f;
        this.rightHindLeg.field_78796_g = 0.0f;
        this.leftHindLeg.field_78796_g = 0.0f;
        this.rightFrontLeg.field_78796_g = 0.0f;
        this.leftFrontLeg.field_78796_g = 0.0f;
        this.rightFrontLeg.field_78808_h = 0.0f;
        this.leftFrontLeg.field_78808_h = 0.0f;
        if (!turtle.func_70090_H() && turtle.field_70122_E) {
            float frontSwing = MathHelper.func_76134_b((float)(limbSwing * 5.0f)) * 8.0f * limbSwingAmount;
            float rearSwing = MathHelper.func_76134_b((float)(limbSwing * 5.0f)) * 3.0f * limbSwingAmount;
            this.rightFrontLeg.field_78796_g = -frontSwing;
            this.leftFrontLeg.field_78796_g = frontSwing;
            this.rightHindLeg.field_78796_g = -rearSwing;
            this.leftHindLeg.field_78796_g = rearSwing;
            this.head.field_78795_f = headPitch * ((float)Math.PI / 180);
            this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180);
            return;
        }
        this.rightHindLeg.field_78795_f = swing = MathHelper.func_76134_b((float)(limbSwing * 0.6662f * 0.6f)) * 0.5f * limbSwingAmount;
        this.leftHindLeg.field_78795_f = -swing;
        this.rightFrontLeg.field_78808_h = -swing;
        this.leftFrontLeg.field_78808_h = swing;
        this.head.field_78795_f = headPitch * ((float)Math.PI / 180);
        this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180);
    }
}

