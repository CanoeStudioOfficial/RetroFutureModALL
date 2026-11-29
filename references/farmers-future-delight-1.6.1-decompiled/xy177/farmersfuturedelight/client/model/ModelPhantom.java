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
import xy177.farmersfuturedelight.common.entity.EntityPhantom;

@SideOnly(value=Side.CLIENT)
public class ModelPhantom
extends ModelBase {
    private final ModelRenderer body;
    private final ModelRenderer leftWingBase;
    private final ModelRenderer leftWingTip;
    private final ModelRenderer rightWingBase;
    private final ModelRenderer rightWingTip;
    private final ModelRenderer tailBase;
    private final ModelRenderer tailTip;

    public ModelPhantom() {
        this.field_78090_t = 64;
        this.field_78089_u = 64;
        this.body = new ModelRenderer((ModelBase)this, 0, 8);
        this.body.func_78790_a(-3.0f, -2.0f, -8.0f, 5, 3, 9, 0.0f);
        this.body.field_78795_f = -0.1f;
        this.tailBase = new ModelRenderer((ModelBase)this, 3, 20);
        this.tailBase.func_78793_a(0.0f, -2.0f, 1.0f);
        this.tailBase.func_78790_a(-2.0f, 0.0f, 0.0f, 3, 2, 6, 0.0f);
        this.body.func_78792_a(this.tailBase);
        this.tailTip = new ModelRenderer((ModelBase)this, 4, 29);
        this.tailTip.func_78793_a(0.0f, 0.5f, 6.0f);
        this.tailTip.func_78790_a(-1.0f, 0.0f, 0.0f, 1, 1, 6, 0.0f);
        this.tailBase.func_78792_a(this.tailTip);
        this.leftWingBase = new ModelRenderer((ModelBase)this, 23, 12);
        this.leftWingBase.func_78793_a(2.0f, -2.0f, -8.0f);
        this.leftWingBase.func_78790_a(0.0f, 0.0f, 0.0f, 6, 2, 9, 0.0f);
        this.body.func_78792_a(this.leftWingBase);
        this.leftWingTip = new ModelRenderer((ModelBase)this, 16, 24);
        this.leftWingTip.func_78793_a(6.0f, 0.0f, 0.0f);
        this.leftWingTip.func_78790_a(0.0f, 0.0f, 0.0f, 13, 1, 9, 0.0f);
        this.leftWingBase.func_78792_a(this.leftWingTip);
        this.rightWingBase = new ModelRenderer((ModelBase)this, 23, 12);
        this.rightWingBase.field_78809_i = true;
        this.rightWingBase.func_78793_a(-3.0f, -2.0f, -8.0f);
        this.rightWingBase.func_78790_a(-6.0f, 0.0f, 0.0f, 6, 2, 9, 0.0f);
        this.body.func_78792_a(this.rightWingBase);
        this.rightWingTip = new ModelRenderer((ModelBase)this, 16, 24);
        this.rightWingTip.field_78809_i = true;
        this.rightWingTip.func_78793_a(-6.0f, 0.0f, 0.0f);
        this.rightWingTip.func_78790_a(-13.0f, 0.0f, 0.0f, 13, 1, 9, 0.0f);
        this.rightWingBase.func_78792_a(this.rightWingTip);
        ModelRenderer head = new ModelRenderer((ModelBase)this, 0, 0);
        head.func_78793_a(0.0f, 1.0f, -7.0f);
        head.func_78790_a(-4.0f, -2.0f, -5.0f, 7, 3, 5, 0.0f);
        head.field_78795_f = 0.2f;
        this.body.func_78792_a(head);
    }

    public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        this.body.func_78785_a(scale);
    }

    public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entity) {
        float tailAngle;
        float wingAngle;
        EntityPhantom phantom = (EntityPhantom)entity;
        this.body.field_78795_f = -0.1f;
        float animation = ((float)phantom.getUniqueFlapTickOffset() + ageInTicks) * 7.448451f * ((float)Math.PI / 180);
        this.leftWingBase.field_78808_h = wingAngle = MathHelper.func_76134_b((float)animation) * 16.0f * ((float)Math.PI / 180);
        this.leftWingTip.field_78808_h = wingAngle;
        this.rightWingBase.field_78808_h = -wingAngle;
        this.rightWingTip.field_78808_h = -wingAngle;
        this.tailBase.field_78795_f = tailAngle = -(5.0f + MathHelper.func_76134_b((float)(animation * 2.0f)) * 5.0f) * ((float)Math.PI / 180);
        this.tailTip.field_78795_f = tailAngle;
    }
}

