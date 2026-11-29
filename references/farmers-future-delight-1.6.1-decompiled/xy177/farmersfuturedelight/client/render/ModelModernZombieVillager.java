/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelBiped
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.monster.EntityZombieVillager
 *  net.minecraft.util.math.MathHelper
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.client.render;

import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.EntityZombieVillager;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(value=Side.CLIENT)
public class ModelModernZombieVillager
extends ModelBiped {
    protected final boolean baby;
    private final Map<ModelRenderer, float[]> pivots = new LinkedHashMap<ModelRenderer, float[]>();

    public ModelModernZombieVillager(boolean baby) {
        super(0.0f, 0.0f, 64, 64);
        this.baby = baby;
        this.field_78116_c = new ModelRenderer((ModelBase)this, 0, 0);
        this.field_178720_f = new ModelRenderer((ModelBase)this);
        if (baby) {
            this.field_78116_c.func_78789_a(-4.0f, -8.0f, -3.5f, 8, 8, 7);
            this.field_78116_c.func_78793_a(0.0f, 16.0f, 0.0f);
            ModelRenderer hat = new ModelRenderer((ModelBase)this, 0, 31);
            hat.func_78790_a(-4.0f, -4.0f, -3.5f, 8, 8, 7, 0.3f);
            hat.func_78793_a(0.0f, -4.0f, 0.0f);
            this.field_78116_c.func_78792_a(hat);
            ModelRenderer rim = new ModelRenderer((ModelBase)this, 0, 46);
            rim.func_78789_a(-7.0f, -0.5f, -6.0f, 14, 1, 12);
            rim.func_78793_a(0.0f, -4.5f, 0.0f);
            this.field_78116_c.func_78792_a(rim);
            ModelRenderer nose = new ModelRenderer((ModelBase)this, 23, 0);
            nose.func_78789_a(-1.0f, -1.0f, -0.5f, 2, 2, 1);
            nose.func_78793_a(0.0f, -1.0f, -4.0f);
            this.field_78116_c.func_78792_a(nose);
            this.field_78115_e = new ModelRenderer((ModelBase)this, 0, 15);
            this.field_78115_e.func_78789_a(-2.0f, -2.75f, -1.5f, 4, 5, 3);
            this.field_78115_e.func_78784_a(16, 22).func_78790_a(-2.0f, -2.75f, -1.5f, 4, 6, 3, 0.1f);
            this.field_78115_e.func_78793_a(0.0f, 18.75f, 0.0f);
            this.field_178723_h = new ModelRenderer((ModelBase)this, 24, 15);
            this.field_178723_h.func_78789_a(-1.0f, -0.5f, -1.0f, 2, 5, 2);
            this.field_178723_h.func_78793_a(-3.0f, 15.5f, 0.0f);
            this.field_178724_i = new ModelRenderer((ModelBase)this, 16, 15);
            this.field_178724_i.func_78789_a(-1.0f, -0.5f, -1.0f, 2, 5, 2);
            this.field_178724_i.func_78793_a(3.0f, 15.5f, 0.0f);
            this.field_178721_j = new ModelRenderer((ModelBase)this, 8, 23);
            this.field_178721_j.func_78789_a(-1.0f, -0.5f, -1.0f, 2, 3, 2);
            this.field_178721_j.func_78793_a(-1.0f, 21.5f, 0.0f);
            this.field_178722_k = new ModelRenderer((ModelBase)this, 0, 23);
            this.field_178722_k.func_78789_a(-1.0f, -0.5f, -1.0f, 2, 3, 2);
            this.field_178722_k.func_78793_a(1.0f, 21.5f, 0.0f);
        } else {
            this.field_78116_c.func_78789_a(-4.0f, -10.0f, -4.0f, 8, 10, 8);
            this.field_78116_c.func_78784_a(24, 0).func_78789_a(-1.0f, -3.0f, -6.0f, 2, 4, 2);
            ModelRenderer hat = new ModelRenderer((ModelBase)this, 32, 0);
            hat.func_78790_a(-4.0f, -10.0f, -4.0f, 8, 10, 8, 0.5f);
            this.field_78116_c.func_78792_a(hat);
            ModelRenderer rim = new ModelRenderer((ModelBase)this, 30, 47);
            rim.func_78789_a(-8.0f, -8.0f, -6.0f, 16, 16, 1);
            rim.field_78795_f = -1.5707964f;
            hat.func_78792_a(rim);
            this.field_78115_e = new ModelRenderer((ModelBase)this, 16, 20);
            this.field_78115_e.func_78789_a(-4.0f, 0.0f, -3.0f, 8, 12, 6);
            this.field_78115_e.func_78784_a(0, 38).func_78790_a(-4.0f, 0.0f, -3.0f, 8, 20, 6, 0.05f);
            this.field_178723_h = new ModelRenderer((ModelBase)this, 44, 22);
            this.field_178723_h.func_78789_a(-3.0f, -2.0f, -2.0f, 4, 12, 4);
            this.field_178723_h.func_78793_a(-5.0f, 2.0f, 0.0f);
            this.field_178724_i = new ModelRenderer((ModelBase)this, 44, 22);
            this.field_178724_i.field_78809_i = true;
            this.field_178724_i.func_78789_a(-1.0f, -2.0f, -2.0f, 4, 12, 4);
            this.field_178724_i.func_78793_a(5.0f, 2.0f, 0.0f);
            this.field_178721_j = new ModelRenderer((ModelBase)this, 0, 22);
            this.field_178721_j.func_78789_a(-2.0f, 0.0f, -2.0f, 4, 12, 4);
            this.field_178721_j.func_78793_a(-2.0f, 12.0f, 0.0f);
            this.field_178722_k = new ModelRenderer((ModelBase)this, 0, 22);
            this.field_178722_k.field_78809_i = true;
            this.field_178722_k.func_78789_a(-2.0f, 0.0f, -2.0f, 4, 12, 4);
            this.field_178722_k.func_78793_a(2.0f, 12.0f, 0.0f);
        }
        this.rememberPivots();
    }

    protected final void rememberPivots() {
        this.pivots.clear();
        for (ModelRenderer part : new ModelRenderer[]{this.field_78116_c, this.field_178720_f, this.field_78115_e, this.field_178723_h, this.field_178724_i, this.field_178721_j, this.field_178722_k}) {
            this.pivots.put(part, new float[]{part.field_78800_c, part.field_78797_d, part.field_78798_e});
        }
    }

    private void resetPivots() {
        for (Map.Entry<ModelRenderer, float[]> entry : this.pivots.entrySet()) {
            float[] position = entry.getValue();
            entry.getKey().func_78793_a(position[0], position[1], position[2]);
        }
    }

    public void func_78088_a(Entity entity, float limbSwing, float limbAmount, float age, float yaw, float pitch, float scale) {
        this.func_78087_a(limbSwing, limbAmount, age, yaw, pitch, scale, entity);
        this.field_78116_c.func_78785_a(scale);
        this.field_78115_e.func_78785_a(scale);
        this.field_178723_h.func_78785_a(scale);
        this.field_178724_i.func_78785_a(scale);
        this.field_178721_j.func_78785_a(scale);
        this.field_178722_k.func_78785_a(scale);
        this.field_178720_f.func_78785_a(scale);
    }

    public void func_78087_a(float limbSwing, float limbAmount, float age, float yaw, float pitch, float scale, Entity entity) {
        this.resetPivots();
        this.field_78117_n = entity.func_70093_af();
        super.func_78087_a(limbSwing, limbAmount, age, yaw, pitch, scale, entity);
        this.resetPivots();
        EntityZombieVillager zombie = (EntityZombieVillager)entity;
        if (!this.field_78093_q) {
            this.field_178721_j.field_78796_g = 0.005f;
            this.field_178722_k.field_78796_g = -0.005f;
            this.field_178721_j.field_78808_h = 0.005f;
            this.field_178722_k.field_78808_h = -0.005f;
        }
        if (this.field_78095_p > 0.0f) {
            float armScale = this.baby ? 2.5f : 5.0f;
            this.field_178723_h.field_78798_e = MathHelper.func_76126_a((float)this.field_78115_e.field_78796_g) * armScale;
            this.field_178723_h.field_78800_c = -MathHelper.func_76134_b((float)this.field_78115_e.field_78796_g) * armScale;
            this.field_178724_i.field_78798_e = -MathHelper.func_76126_a((float)this.field_78115_e.field_78796_g) * armScale;
            this.field_178724_i.field_78800_c = MathHelper.func_76134_b((float)this.field_78115_e.field_78796_g) * armScale;
        }
        boolean raised = !this.baby || zombie.func_184614_ca().func_190926_b();
        float attackYaw = (raised ? 1.0f : -1.0f) * MathHelper.func_76126_a((float)(this.field_78095_p * (float)Math.PI));
        float attackPitch = MathHelper.func_76126_a((float)((1.0f - (1.0f - this.field_78095_p) * (1.0f - this.field_78095_p)) * (float)Math.PI));
        float armPitch = (raised ? (float)(-Math.PI) / (zombie.func_184734_db() ? 1.5f : 2.25f) : 0.0f) + attackYaw * 1.2f - attackPitch * 0.4f;
        float armYaw = 0.1f - attackYaw * 0.6f;
        this.field_178723_h.field_78795_f = armPitch;
        this.field_178724_i.field_78795_f = armPitch;
        this.field_178723_h.field_78796_g = raised ? -armYaw : armYaw;
        this.field_178724_i.field_78796_g = raised ? armYaw : -armYaw;
        this.field_178723_h.field_78808_h = MathHelper.func_76134_b((float)(age * 0.09f)) * 0.05f + 0.05f;
        this.field_178724_i.field_78808_h = -MathHelper.func_76134_b((float)(age * 0.09f)) * 0.05f - 0.05f;
        this.field_178723_h.field_78795_f += MathHelper.func_76126_a((float)(age * 0.067f)) * 0.05f;
        this.field_178724_i.field_78795_f -= MathHelper.func_76126_a((float)(age * 0.067f)) * 0.05f;
        if (entity.func_70093_af()) {
            this.field_78116_c.field_78797_d += 4.2f;
            this.field_78115_e.field_78797_d += 3.2f;
            this.field_178723_h.field_78797_d += 3.2f;
            this.field_178724_i.field_78797_d += 3.2f;
            this.field_178721_j.field_78798_e += 4.0f;
            this.field_178722_k.field_78798_e += 4.0f;
            this.field_178723_h.field_78795_f += 0.4f;
            this.field_178724_i.field_78795_f += 0.4f;
        }
        ModelModernZombieVillager.func_178685_a((ModelRenderer)this.field_78116_c, (ModelRenderer)this.field_178720_f);
    }
}

