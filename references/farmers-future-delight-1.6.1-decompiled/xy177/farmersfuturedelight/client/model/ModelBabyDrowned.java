/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.entity.Entity
 */
package xy177.farmersfuturedelight.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import xy177.farmersfuturedelight.client.model.ModelDrowned;

public class ModelBabyDrowned
extends ModelDrowned {
    public ModelBabyDrowned(float modelSize) {
        super(modelSize, 0.0f, 64, 64);
        this.field_78115_e = new ModelRenderer((ModelBase)this, 16, 16);
        this.field_78115_e.func_78790_a(-2.0f, -2.5f, -1.0f, 4, 5, 2, modelSize);
        this.field_78115_e.func_78793_a(0.0f, 17.5f, 0.0f);
        this.field_78116_c = new ModelRenderer((ModelBase)this, 3, 3);
        this.field_78116_c.func_78789_a(-3.0f, -6.25f, -3.0f, 6, 6, 6);
        this.field_78116_c.func_78784_a(35, 3);
        this.field_78116_c.func_78790_a(-3.0f, -6.15f, -3.0f, 6, 6, 6, 0.25f);
        this.field_78116_c.func_78793_a(0.0f, 15.25f, 0.0f);
        this.field_178720_f = new ModelRenderer((ModelBase)this, 0, 0);
        this.field_178720_f.func_78793_a(0.0f, 15.25f, 0.0f);
        this.field_178723_h = new ModelRenderer((ModelBase)this, 36, 16);
        this.field_178723_h.func_78790_a(-1.0f, -0.5f, -1.0f, 2, 5, 2, modelSize);
        this.field_178723_h.func_78793_a(-3.0f, 15.5f, 0.0f);
        this.field_178724_i = new ModelRenderer((ModelBase)this, 28, 16);
        this.field_178724_i.func_78790_a(-1.0f, -0.5f, -1.0f, 2, 5, 2, modelSize);
        this.field_178724_i.func_78793_a(3.0f, 15.5f, 0.0f);
        this.field_178721_j = new ModelRenderer((ModelBase)this, 8, 16);
        this.field_178721_j.func_78790_a(-1.0f, 0.0f, -1.0f, 2, 4, 2, modelSize);
        this.field_178721_j.func_78793_a(-1.0f, 20.0f, 0.0f);
        this.field_178722_k = new ModelRenderer((ModelBase)this, 0, 16);
        this.field_178722_k.func_78790_a(-1.0f, 0.0f, -1.0f, 2, 4, 2, modelSize);
        this.field_178722_k.func_78793_a(1.0f, 20.0f, 0.0f);
    }

    public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        boolean child = this.field_78091_s;
        this.field_78091_s = false;
        super.func_78088_a(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
        this.field_78091_s = child;
    }
}

