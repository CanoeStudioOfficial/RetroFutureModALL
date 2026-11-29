/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.entity.Entity
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xy177.farmersfuturedelight.client.model.BabyAxolotlAnimationSet;
import xy177.farmersfuturedelight.common.entity.EntityAxolotl;

@SideOnly(value=Side.CLIENT)
public class ModelAxolotlBaby
extends ModelBase {
    private final ModelRenderer root;
    private final ModelRenderer body;
    private final ModelRenderer head;
    private final ModelRenderer topGills;
    private final ModelRenderer leftGills;
    private final ModelRenderer rightGills;
    private final ModelRenderer tail;
    private final ModelRenderer rightFrontLeg;
    private final ModelRenderer leftFrontLeg;
    private final ModelRenderer rightHindLeg;
    private final ModelRenderer leftHindLeg;
    private final ModelRenderer[] animatedParts;

    public ModelAxolotlBaby() {
        this.field_78090_t = 32;
        this.field_78089_u = 32;
        this.root = new ModelRenderer((ModelBase)this);
        this.root.func_78793_a(0.0f, 24.0f, 0.0f);
        this.body = new ModelRenderer((ModelBase)this, 0, 0);
        this.body.func_78793_a(0.0f, -1.25f, 1.75f);
        this.body.func_78790_a(-2.0f, -0.75f, -2.75f, 4, 2, 6, 0.0f);
        this.body.func_78784_a(0, 12);
        this.body.func_78790_a(0.0f, -1.75f, -2.75f, 0, 3, 5, 0.0f);
        this.root.func_78792_a(this.body);
        this.head = new ModelRenderer((ModelBase)this, 0, 8);
        this.head.func_78793_a(0.0f, 0.25f, -2.75f);
        this.head.func_78790_a(-3.0f, -2.0f, -4.0f, 6, 3, 4, 0.0f);
        this.body.func_78792_a(this.head);
        this.topGills = new ModelRenderer((ModelBase)this, 20, 0);
        this.topGills.func_78793_a(0.0f, -2.0f, -2.0f);
        this.topGills.func_78790_a(-3.0f, -3.0f, 0.0f, 6, 3, 0, 0.0f);
        this.head.func_78792_a(this.topGills);
        this.leftGills = new ModelRenderer((ModelBase)this, 20, 8);
        this.leftGills.func_78793_a(3.0f, -0.5f, -2.0f);
        this.leftGills.func_78790_a(0.0f, -3.5f, 0.0f, 3, 5, 0, 0.0f);
        this.head.func_78792_a(this.leftGills);
        this.rightGills = new ModelRenderer((ModelBase)this, 20, 3);
        this.rightGills.func_78793_a(-3.0f, -0.5f, -2.0f);
        this.rightGills.func_78790_a(-3.0f, -3.5f, 0.0f, 3, 5, 0, 0.0f);
        this.head.func_78792_a(this.rightGills);
        this.rightFrontLeg = this.flatLeg(20, 16, -2.0f, -1.25f, true);
        this.leftFrontLeg = this.flatLeg(20, 13, 2.0f, -1.25f, false);
        this.leftHindLeg = this.flatLeg(20, 14, 2.0f, 1.75f, false);
        this.rightHindLeg = new ModelRenderer((ModelBase)this);
        this.rightHindLeg.func_78793_a(-2.0f, 0.25f, 1.75f);
        this.rightHindLeg.field_78796_g = 1.5708f;
        this.rightHindLeg.field_78808_h = 1.5708f;
        ModelRenderer rightHindLegCube = new ModelRenderer((ModelBase)this, 20, 14);
        rightHindLegCube.field_78795_f = -1.5708f;
        rightHindLegCube.field_78808_h = 1.5708f;
        rightHindLegCube.func_78790_a(0.0f, 0.0f, -0.5f, 3, 0, 1, 0.0f);
        this.rightHindLeg.func_78792_a(rightHindLegCube);
        this.body.func_78792_a(this.rightHindLeg);
        this.tail = new ModelRenderer((ModelBase)this, 10, 9);
        this.tail.func_78793_a(0.0f, -0.25f, 3.25f);
        this.tail.func_78790_a(0.0f, -1.5f, -1.0f, 0, 3, 8, 0.0f);
        this.body.func_78792_a(this.tail);
        this.animatedParts = new ModelRenderer[]{this.root, this.body, this.head, this.topGills, this.leftGills, this.rightGills, this.tail, this.rightFrontLeg, this.leftFrontLeg, this.rightHindLeg, this.leftHindLeg};
    }

    private ModelRenderer flatLeg(int u, int v, float x, float z, boolean right) {
        ModelRenderer leg = new ModelRenderer((ModelBase)this, u, v);
        leg.func_78793_a(x, 0.25f, z);
        leg.func_78790_a(right ? -3.0f : 0.0f, 0.0f, -0.5f, 3, 0, 1, 0.0f);
        this.body.func_78792_a(leg);
        return leg;
    }

    public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        this.root.func_78785_a(scale);
    }

    public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entity) {
        EntityAxolotl axolotl = (EntityAxolotl)entity;
        this.resetPose();
        int animation = axolotl.getBabyAnimationState();
        float time = axolotl.getBabyAnimationTime(Math.max(0.0f, Math.min(1.0f, ageInTicks - (float)axolotl.field_70173_aa)));
        float weight = 1.0f;
        if (animation == 4) {
            time = limbSwing * 0.75f;
            weight = Math.min(limbSwingAmount * 30.0f, 1.0f);
        }
        BabyAxolotlAnimationSet.apply(animation, time, weight, this.animatedParts);
    }

    private void resetPose() {
        ModelAxolotlBaby.resetPart(this.root, 0.0f, 24.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        ModelAxolotlBaby.resetPart(this.body, 0.0f, -1.25f, 1.75f, 0.0f, 0.0f, 0.0f);
        ModelAxolotlBaby.resetPart(this.head, 0.0f, 0.25f, -2.75f, 0.0f, 0.0f, 0.0f);
        ModelAxolotlBaby.resetPart(this.topGills, 0.0f, -2.0f, -2.0f, 0.0f, 0.0f, 0.0f);
        ModelAxolotlBaby.resetPart(this.leftGills, 3.0f, -0.5f, -2.0f, 0.0f, 0.0f, 0.0f);
        ModelAxolotlBaby.resetPart(this.rightGills, -3.0f, -0.5f, -2.0f, 0.0f, 0.0f, 0.0f);
        ModelAxolotlBaby.resetPart(this.tail, 0.0f, -0.25f, 3.25f, 0.0f, 0.0f, 0.0f);
        ModelAxolotlBaby.resetPart(this.rightFrontLeg, -2.0f, 0.25f, -1.25f, 0.0f, 0.0f, 0.0f);
        ModelAxolotlBaby.resetPart(this.leftFrontLeg, 2.0f, 0.25f, -1.25f, 0.0f, 0.0f, 0.0f);
        ModelAxolotlBaby.resetPart(this.rightHindLeg, -2.0f, 0.25f, 1.75f, 0.0f, 1.5708f, 1.5708f);
        ModelAxolotlBaby.resetPart(this.leftHindLeg, 2.0f, 0.25f, 1.75f, 0.0f, 0.0f, 0.0f);
    }

    private static void resetPart(ModelRenderer part, float x, float y, float z, float angleX, float angleY, float angleZ) {
        part.func_78793_a(x, y, z);
        part.field_78795_f = angleX;
        part.field_78796_g = angleY;
        part.field_78808_h = angleZ;
    }
}

