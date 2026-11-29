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

@SideOnly(value=Side.CLIENT)
public class ModelGlowSquidBaby
extends ModelBase {
    private final ModelRenderer body;
    private final ModelRenderer[] tentacles = new ModelRenderer[8];

    public ModelGlowSquidBaby() {
        this.field_78090_t = 32;
        this.field_78089_u = 32;
        this.body = new ModelRenderer((ModelBase)this, 0, 0);
        this.body.func_78789_a(-4.0f, -5.0f, -4.0f, 8, 10, 8);
        this.body.func_78793_a(0.0f, 13.0f, 0.0f);
        for (int i = 0; i < this.tentacles.length; ++i) {
            double angle = (double)i * Math.PI * 2.0 / (double)this.tentacles.length;
            this.tentacles[i] = new ModelRenderer((ModelBase)this, 0, 18);
            this.tentacles[i].func_78789_a(-1.0f, -0.5f, -1.0f, 2, 6, 2);
            this.tentacles[i].func_78793_a((float)Math.cos(angle) * 3.0f, 18.5f, (float)Math.sin(angle) * 3.0f);
            this.tentacles[i].field_78796_g = (float)((double)i * Math.PI * -2.0 / (double)this.tentacles.length + 1.5707963267948966);
        }
    }

    public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        this.body.func_78785_a(scale);
        for (ModelRenderer tentacle : this.tentacles) {
            tentacle.func_78785_a(scale);
        }
    }

    public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entity) {
        for (ModelRenderer tentacle : this.tentacles) {
            tentacle.field_78795_f = ageInTicks;
        }
    }
}

