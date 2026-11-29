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
public class ModelTurtle
extends ModelBase {
    private static final float HALF_PI = 1.5707964f;
    private final ModelRenderer head;
    private final ModelRenderer body;
    private final ModelRenderer eggBelly;
    private final ModelRenderer frontLeftFlipper;
    private final ModelRenderer frontRightFlipper;
    private final ModelRenderer rearLeftFlipper;
    private final ModelRenderer rearRightFlipper;

    public ModelTurtle() {
        this.field_78090_t = 128;
        this.field_78089_u = 64;
        this.head = new ModelRenderer((ModelBase)this, 3, 0);
        this.head.func_78793_a(0.0f, 19.0f, -10.0f);
        this.head.func_78790_a(-3.0f, -1.0f, -3.0f, 6, 5, 6, 0.0f);
        this.body = new ModelRenderer((ModelBase)this, 7, 37);
        this.body.func_78793_a(0.0f, 11.0f, -10.0f);
        this.body.field_78795_f = 1.5707964f;
        this.body.func_78790_a(-9.5f, 3.0f, -10.0f, 19, 20, 6, 0.0f);
        this.body.func_78784_a(31, 1);
        this.body.func_78790_a(-5.5f, 3.0f, -13.0f, 11, 18, 3, 0.0f);
        this.eggBelly = new ModelRenderer((ModelBase)this, 70, 33);
        this.eggBelly.func_78793_a(0.0f, 11.0f, -10.0f);
        this.eggBelly.field_78795_f = 1.5707964f;
        this.eggBelly.func_78790_a(-4.5f, 3.0f, -14.0f, 9, 18, 1, 0.0f);
        this.rearRightFlipper = new ModelRenderer((ModelBase)this, 1, 23);
        this.rearRightFlipper.func_78793_a(-3.5f, 22.0f, 11.0f);
        this.rearRightFlipper.func_78790_a(-2.0f, 0.0f, 0.0f, 4, 1, 10, 0.0f);
        this.rearLeftFlipper = new ModelRenderer((ModelBase)this, 1, 12);
        this.rearLeftFlipper.func_78793_a(3.5f, 22.0f, 11.0f);
        this.rearLeftFlipper.func_78790_a(-2.0f, 0.0f, 0.0f, 4, 1, 10, 0.0f);
        this.frontRightFlipper = new ModelRenderer((ModelBase)this, 27, 30);
        this.frontRightFlipper.func_78793_a(-5.0f, 21.0f, -4.0f);
        this.frontRightFlipper.func_78790_a(-13.0f, 0.0f, -2.0f, 13, 1, 5, 0.0f);
        this.frontLeftFlipper = new ModelRenderer((ModelBase)this, 27, 24);
        this.frontLeftFlipper.func_78793_a(5.0f, 21.0f, -4.0f);
        this.frontLeftFlipper.func_78790_a(0.0f, 0.0f, -2.0f, 13, 1, 5, 0.0f);
    }

    public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        this.head.func_78785_a(scale);
        this.body.func_78785_a(scale);
        this.eggBelly.func_78785_a(scale);
        this.rearRightFlipper.func_78785_a(scale);
        this.rearLeftFlipper.func_78785_a(scale);
        this.frontRightFlipper.func_78785_a(scale);
        this.frontLeftFlipper.func_78785_a(scale);
    }

    public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale, Entity entity) {
        float swing;
        EntityTurtle turtle = (EntityTurtle)entity;
        float verticalOffset = turtle.hasEgg() ? -1.0f : 0.0f;
        this.head.field_78797_d = 19.0f + verticalOffset;
        this.body.field_78797_d = 11.0f + verticalOffset;
        this.eggBelly.field_78797_d = 11.0f + verticalOffset;
        this.rearRightFlipper.field_78797_d = 22.0f + verticalOffset;
        this.rearLeftFlipper.field_78797_d = 22.0f + verticalOffset;
        this.frontRightFlipper.field_78797_d = 21.0f + verticalOffset;
        this.frontLeftFlipper.field_78797_d = 21.0f + verticalOffset;
        this.eggBelly.field_78806_j = turtle.hasEgg();
        this.head.field_78795_f = headPitch * ((float)Math.PI / 180);
        this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180);
        this.frontLeftFlipper.field_78796_g = 0.0f;
        this.frontRightFlipper.field_78796_g = 0.0f;
        this.frontLeftFlipper.field_78808_h = 0.0f;
        this.frontRightFlipper.field_78808_h = 0.0f;
        this.rearLeftFlipper.field_78795_f = 0.0f;
        this.rearRightFlipper.field_78795_f = 0.0f;
        this.rearLeftFlipper.field_78796_g = 0.0f;
        this.rearRightFlipper.field_78796_g = 0.0f;
        if (!turtle.func_70090_H() && turtle.field_70122_E) {
            float layEggScale = turtle.isLayingEgg() ? 4.0f : 1.0f;
            float layEggAmplitude = turtle.isLayingEgg() ? 2.0f : 1.0f;
            float frontSwing = MathHelper.func_76134_b((float)(limbSwing * 5.0f * layEggScale)) * 8.0f * limbSwingAmount * layEggAmplitude;
            float rearSwing = MathHelper.func_76134_b((float)(limbSwing * 5.0f)) * 3.0f * limbSwingAmount;
            this.frontRightFlipper.field_78796_g = -frontSwing;
            this.frontLeftFlipper.field_78796_g = frontSwing;
            this.rearRightFlipper.field_78796_g = -rearSwing;
            this.rearLeftFlipper.field_78796_g = rearSwing;
            return;
        }
        this.rearRightFlipper.field_78795_f = swing = MathHelper.func_76134_b((float)(limbSwing * 0.6662f * 0.6f)) * 0.5f * limbSwingAmount;
        this.rearLeftFlipper.field_78795_f = -swing;
        this.frontRightFlipper.field_78808_h = -swing;
        this.frontLeftFlipper.field_78808_h = swing;
    }
}

