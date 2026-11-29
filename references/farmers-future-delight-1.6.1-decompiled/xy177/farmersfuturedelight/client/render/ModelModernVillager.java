/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.client.model.ModelVillager
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.math.MathHelper
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelVillager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(value=Side.CLIENT)
public final class ModelModernVillager
extends ModelVillager {
    private final ModelRenderer jacket;

    public ModelModernVillager(boolean baby) {
        super(0.0f);
        this.field_78090_t = 64;
        this.field_78089_u = 64;
        this.field_78191_a = new ModelRenderer((ModelBase)this, 0, 0);
        this.field_78190_c = new ModelRenderer((ModelBase)this);
        if (baby) {
            this.field_78191_a.func_78789_a(-4.0f, -8.0f, -3.5f, 8, 8, 7);
            this.field_78191_a.func_78793_a(0.0f, 16.0f, 0.0f);
            ModelRenderer hat = new ModelRenderer((ModelBase)this, 0, 30);
            hat.func_78790_a(-4.0f, -4.0f, -3.5f, 8, 8, 7, 0.3f);
            hat.func_78793_a(0.0f, -4.0f, 0.0f);
            this.field_78191_a.func_78792_a(hat);
            ModelRenderer rim = new ModelRenderer((ModelBase)this, 0, 45);
            rim.func_78789_a(-7.0f, -0.5f, -6.0f, 14, 1, 12);
            rim.func_78793_a(0.0f, -4.5f, 0.0f);
            this.field_78191_a.func_78792_a(rim);
            this.field_82898_f = new ModelRenderer((ModelBase)this, 23, 0);
            this.field_82898_f.func_78789_a(-1.0f, 0.0f, -0.5f, 2, 2, 1);
            this.field_82898_f.func_78793_a(0.0f, -2.0f, -4.0f);
            this.field_78191_a.func_78792_a(this.field_82898_f);
            this.field_78189_b = new ModelRenderer((ModelBase)this, 0, 15);
            this.field_78189_b.func_78789_a(-2.0f, -2.75f, -1.5f, 4, 5, 3);
            this.field_78189_b.func_78793_a(0.0f, 18.75f, 0.0f);
            this.jacket = new ModelRenderer((ModelBase)this, 16, 21);
            this.jacket.func_78790_a(-2.5f, -8.0f, -1.5f, 4, 6, 3, 0.2f);
            this.jacket.func_78793_a(0.5f, 24.0f, 0.0f);
            this.field_78190_c.func_78793_a(0.0f, 17.5f, 0.0f);
            ModelRenderer hands = new ModelRenderer((ModelBase)this, 36, 15);
            hands.func_78789_a(-1.0f, -2.4925f, -1.8401f, 2, 4, 2);
            hands.func_78784_a(16, 15).func_78789_a(5.0f, -2.4925f, -1.8401f, 2, 4, 2);
            hands.func_78793_a(-3.0f, 1.4025f, -0.9599f);
            hands.field_78795_f = -1.0472f;
            this.field_78190_c.func_78792_a(hands);
            ModelRenderer middle = new ModelRenderer((ModelBase)this, 24, 17);
            middle.func_78789_a(-2.0f, -0.9924f, -0.9825f, 4, 2, 2);
            middle.func_78793_a(0.0f, 0.9024f, -1.8175f);
            middle.field_78795_f = -1.0472f;
            this.field_78190_c.func_78792_a(middle);
            this.field_78187_d = new ModelRenderer((ModelBase)this, 8, 23);
            this.field_78187_d.func_78789_a(-1.0f, -0.5f, -1.0f, 2, 3, 2);
            this.field_78187_d.func_78793_a(-1.0f, 21.5f, 0.0f);
            this.field_78188_e = new ModelRenderer((ModelBase)this, 0, 23);
            this.field_78188_e.func_78789_a(-1.0f, -0.5f, -1.0f, 2, 3, 2);
            this.field_78188_e.func_78793_a(1.0f, 21.5f, 0.0f);
        } else {
            this.field_78191_a.func_78789_a(-4.0f, -10.0f, -4.0f, 8, 10, 8);
            this.field_82898_f = new ModelRenderer((ModelBase)this, 24, 0);
            this.field_82898_f.func_78789_a(-1.0f, -1.0f, -6.0f, 2, 4, 2);
            this.field_82898_f.func_78793_a(0.0f, -2.0f, 0.0f);
            this.field_78191_a.func_78792_a(this.field_82898_f);
            ModelRenderer hat = new ModelRenderer((ModelBase)this, 32, 0);
            hat.func_78790_a(-4.0f, -10.0f, -4.0f, 8, 10, 8, 0.51f);
            this.field_78191_a.func_78792_a(hat);
            ModelRenderer rim = new ModelRenderer((ModelBase)this, 30, 47);
            rim.func_78789_a(-8.0f, -8.0f, -6.0f, 16, 16, 1);
            rim.field_78795_f = -1.5707964f;
            hat.func_78792_a(rim);
            this.field_78189_b = new ModelRenderer((ModelBase)this, 16, 20);
            this.field_78189_b.func_78789_a(-4.0f, 0.0f, -3.0f, 8, 12, 6);
            this.jacket = new ModelRenderer((ModelBase)this, 0, 38);
            this.jacket.func_78790_a(-4.0f, 0.0f, -3.0f, 8, 20, 6, 0.5f);
            this.field_78190_c.func_78784_a(44, 22).func_78789_a(-8.0f, -2.0f, -2.0f, 4, 8, 4);
            ModelRenderer leftArm = new ModelRenderer((ModelBase)this, 44, 22);
            leftArm.field_78809_i = true;
            leftArm.func_78789_a(4.0f, -2.0f, -2.0f, 4, 8, 4);
            this.field_78190_c.func_78792_a(leftArm);
            this.field_78190_c.func_78784_a(40, 38).func_78789_a(-4.0f, 2.0f, -2.0f, 8, 4, 4);
            this.field_78190_c.func_78793_a(0.0f, 3.0f, -1.0f);
            this.field_78190_c.field_78795_f = -0.75f;
            this.field_78187_d = new ModelRenderer((ModelBase)this, 0, 22);
            this.field_78187_d.func_78789_a(-2.0f, 0.0f, -2.0f, 4, 12, 4);
            this.field_78187_d.func_78793_a(-2.0f, 12.0f, 0.0f);
            this.field_78188_e = new ModelRenderer((ModelBase)this, 0, 22);
            this.field_78188_e.field_78809_i = true;
            this.field_78188_e.func_78789_a(-2.0f, 0.0f, -2.0f, 4, 12, 4);
            this.field_78188_e.func_78793_a(2.0f, 12.0f, 0.0f);
        }
    }

    public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float age, float yaw, float pitch, float scale) {
        this.func_78087_a(limbSwing, limbSwingAmount, age, yaw, pitch, scale, entity);
        this.field_78191_a.func_78785_a(scale);
        this.field_78189_b.func_78785_a(scale);
        this.field_78190_c.func_78785_a(scale);
        this.jacket.func_78785_a(scale);
        this.field_78187_d.func_78785_a(scale);
        this.field_78188_e.func_78785_a(scale);
    }

    public void func_78087_a(float limbSwing, float limbSwingAmount, float age, float yaw, float pitch, float scale, Entity entity) {
        this.field_78191_a.field_78796_g = yaw * (float)Math.PI / 180.0f;
        this.field_78191_a.field_78795_f = pitch * (float)Math.PI / 180.0f;
        this.field_78191_a.field_78808_h = 0.0f;
        if (entity.getEntityData().func_74763_f("farmers_future_delight:unhappy_until") > entity.field_70170_p.func_82737_E()) {
            this.field_78191_a.field_78808_h = 0.3f * MathHelper.func_76126_a((float)(0.45f * age));
            this.field_78191_a.field_78795_f = 0.4f;
        }
        this.field_78187_d.field_78795_f = MathHelper.func_76134_b((float)(limbSwing * 0.6662f)) * 0.7f * limbSwingAmount;
        this.field_78188_e.field_78795_f = MathHelper.func_76134_b((float)(limbSwing * 0.6662f + (float)Math.PI)) * 0.7f * limbSwingAmount;
        this.field_78187_d.field_78796_g = 0.0f;
        this.field_78188_e.field_78796_g = 0.0f;
        if (entity.getEntityData().func_74767_n("farmers_future_delight:sleeping")) {
            this.field_78191_a.field_78795_f = 0.0f;
            this.field_78191_a.field_78796_g = 0.0f;
            this.field_78187_d.field_78795_f = 0.0f;
            this.field_78188_e.field_78795_f = 0.0f;
        }
    }
}

