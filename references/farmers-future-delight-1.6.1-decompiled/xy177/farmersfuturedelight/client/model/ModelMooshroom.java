/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelCow
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.passive.EntityMooshroom
 */
package xy177.farmersfuturedelight.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelCow;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.EntityMooshroom;
import xy177.farmersfuturedelight.common.entity.FFDMooshroomData;

public class ModelMooshroom
extends ModelCow {
    private final ModelCow red = new ModelCow();
    private final BrownModel adult = new BrownModel(false);
    private final BrownModel baby = new BrownModel(true);

    public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float age, float yaw, float pitch, float scale) {
        ModelCow selected = entity instanceof EntityMooshroom && FFDMooshroomData.isBrown((EntityMooshroom)entity) ? (this.field_78091_s ? this.baby : this.adult) : this.red;
        selected.func_178686_a((ModelBase)this);
        selected.func_78088_a(entity, limbSwing, limbSwingAmount, age, yaw, pitch, scale);
        this.field_78150_a = selected.field_78150_a;
    }

    private static final class BrownModel
    extends ModelCow {
        private final boolean baby;

        private BrownModel(boolean baby) {
            this.baby = baby;
            this.field_78090_t = 64;
            this.field_78089_u = 64;
            if (baby) {
                this.field_78150_a = new ModelRenderer((ModelBase)this, 0, 18);
                this.field_78150_a.func_78789_a(-3.0f, -4.569f, -4.8333f, 6, 6, 5);
                this.field_78150_a.func_78784_a(8, 29).func_78789_a(3.0f, -5.569f, -3.8333f, 1, 2, 1);
                this.field_78150_a.func_78784_a((int)4, (int)29).field_78809_i = true;
                this.field_78150_a.func_78789_a(-4.0f, -5.569f, -3.8333f, 1, 2, 1);
                this.field_78150_a.field_78809_i = false;
                this.field_78150_a.func_78784_a(12, 29).func_78789_a(-2.0f, -1.569f, -5.8333f, 4, 3, 1);
                this.field_78150_a.func_78793_a(0.0f, 13.569f, -5.1667f);
                this.field_78148_b = new ModelRenderer((ModelBase)this, 0, 0);
                this.field_78148_b.func_78789_a(-7.0f, -7.0f, -1.0f, 8, 6, 12);
                this.field_78148_b.func_78793_a(3.0f, 19.0f, -5.0f);
                this.field_78149_c = this.leg(22, 27, -2.5f, 18.0f, 3.5f, true, false);
                this.field_78146_d = this.leg(34, 27, 2.5f, 18.0f, 3.5f, true, false);
                this.field_78147_e = this.leg(22, 18, -2.5f, 18.0f, -3.5f, true, false);
                this.field_78144_f = this.leg(34, 18, 2.5f, 18.0f, -3.5f, true, false);
            } else {
                this.field_78150_a = new ModelRenderer((ModelBase)this, 0, 0);
                this.field_78150_a.func_78789_a(-4.0f, -4.0f, -6.0f, 8, 8, 6);
                this.field_78150_a.func_78784_a(1, 33).func_78789_a(-3.0f, 1.0f, -7.0f, 6, 3, 1);
                this.field_78150_a.func_78784_a(22, 0).func_78789_a(-5.0f, -5.0f, -5.0f, 1, 3, 1);
                this.field_78150_a.func_78784_a(22, 0).func_78789_a(4.0f, -5.0f, -5.0f, 1, 3, 1);
                this.field_78150_a.func_78793_a(0.0f, 4.0f, -8.0f);
                this.field_78148_b = new ModelRenderer((ModelBase)this, 18, 4);
                this.field_78148_b.func_78789_a(-6.0f, -10.0f, -7.0f, 12, 18, 10);
                this.field_78148_b.func_78793_a(0.0f, 5.0f, 2.0f);
                this.field_78148_b.func_78784_a(52, 0).func_78789_a(-2.0f, 2.0f, -8.0f, 4, 6, 1);
                this.field_78149_c = this.leg(0, 16, -4.0f, 12.0f, 7.0f, false, false);
                this.field_78146_d = this.leg(0, 16, 4.0f, 12.0f, 7.0f, false, true);
                this.field_78147_e = this.leg(0, 16, -4.0f, 12.0f, -5.0f, false, false);
                this.field_78144_f = this.leg(0, 16, 4.0f, 12.0f, -5.0f, false, true);
            }
        }

        private ModelRenderer leg(int u, int v, float x, float y, float z, boolean small, boolean mirror) {
            ModelRenderer leg = new ModelRenderer((ModelBase)this, u, v);
            leg.field_78809_i = mirror;
            float radius = small ? 1.5f : 2.0f;
            leg.func_78789_a(-radius, 0.0f, -radius, small ? 3 : 4, small ? 6 : 12, small ? 3 : 4);
            leg.func_78793_a(x, y, z);
            return leg;
        }

        public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float age, float yaw, float pitch, float scale) {
            this.func_78087_a(limbSwing, limbSwingAmount, age, yaw, pitch, scale, entity);
            if (this.baby) {
                this.field_78148_b.field_78795_f = 0.0f;
            }
            this.field_78150_a.func_78785_a(scale);
            this.field_78148_b.func_78785_a(scale);
            this.field_78149_c.func_78785_a(scale);
            this.field_78146_d.func_78785_a(scale);
            this.field_78147_e.func_78785_a(scale);
            this.field_78144_f.func_78785_a(scale);
        }
    }
}

