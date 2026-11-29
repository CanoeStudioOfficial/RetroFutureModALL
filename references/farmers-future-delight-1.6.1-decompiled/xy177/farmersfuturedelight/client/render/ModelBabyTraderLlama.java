/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelLlama
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.math.MathHelper
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelLlama;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(value=Side.CLIENT)
public class ModelBabyTraderLlama
extends ModelLlama {
    public ModelBabyTraderLlama(float inflation) {
        super(inflation);
        this.field_78090_t = 64;
        this.field_78089_u = 64;
        this.field_78150_a = new ModelRenderer((ModelBase)this, 0, 0);
        this.field_78150_a.func_78790_a(-3.0f, -9.0f, -4.0f, 6, 11, 4, inflation);
        this.field_78150_a.func_78784_a(0, 15).func_78790_a(-1.5f, -7.0f, -7.0f, 3, 3, 3, inflation);
        this.field_78150_a.func_78784_a(20, 4).func_78790_a(0.5f, -11.0f, -3.0f, 2, 2, 2, inflation);
        this.field_78150_a.func_78784_a(20, 0).func_78790_a(-2.5f, -11.0f, -3.0f, 2, 2, 2, inflation);
        this.field_78150_a.func_78793_a(0.0f, 12.0f, -4.0f);
        this.field_78148_b = new ModelRenderer((ModelBase)this, 0, 15);
        this.field_78148_b.func_78790_a(-4.0f, -3.0f, -8.5f, 8, 6, 13, inflation);
        this.field_78148_b.func_78793_a(0.0f, 14.0f, 2.5f);
        this.field_78149_c = this.leg(0, 45, -1.4f, -2.5f, 4.5f, inflation);
        this.field_78146_d = this.leg(12, 45, -1.6f, 2.5f, 4.5f, inflation);
        this.field_78147_e = this.leg(0, 34, -1.4f, -2.5f, -3.5f, inflation);
        this.field_78144_f = this.leg(12, 34, -1.6f, 2.5f, -3.5f, inflation);
    }

    private ModelRenderer leg(int textureX, int textureY, float boxX, float pivotX, float pivotZ, float inflation) {
        ModelRenderer leg = new ModelRenderer((ModelBase)this, textureX, textureY);
        leg.func_78790_a(boxX, -0.5f, -1.5f, 3, 8, 3, inflation);
        leg.func_78793_a(pivotX, 16.5f, pivotZ);
        return leg;
    }

    public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        this.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entity);
        this.field_78150_a.func_78785_a(scale);
        this.field_78148_b.func_78785_a(scale);
        this.field_78149_c.func_78785_a(scale);
        this.field_78146_d.func_78785_a(scale);
        this.field_78147_e.func_78785_a(scale);
        this.field_78144_f.func_78785_a(scale);
    }

    public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale, Entity entity) {
        this.field_78150_a.field_78796_g = netHeadYaw * (float)Math.PI / 180.0f;
        this.field_78150_a.field_78795_f = headPitch * (float)Math.PI / 180.0f;
        this.field_78149_c.field_78795_f = MathHelper.func_76134_b((float)(limbSwing * 0.6662f)) * 1.4f * limbSwingAmount;
        this.field_78147_e.field_78795_f = this.field_78146_d.field_78795_f = MathHelper.func_76134_b((float)(limbSwing * 0.6662f + (float)Math.PI)) * 1.4f * limbSwingAmount;
        this.field_78144_f.field_78795_f = this.field_78149_c.field_78795_f;
    }
}

