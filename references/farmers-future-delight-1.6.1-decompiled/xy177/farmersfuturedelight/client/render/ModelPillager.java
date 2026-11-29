/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelIllager
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.monster.AbstractIllager$IllagerArmPose
 *  net.minecraft.util.math.MathHelper
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.model.ModelIllager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.AbstractIllager;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xy177.farmersfuturedelight.common.entity.EntityPillager;
import xy177.farmersfuturedelight.common.item.ItemCrossbow;

@SideOnly(value=Side.CLIENT)
public class ModelPillager
extends ModelIllager {
    private float partialTicks;

    public ModelPillager() {
        super(0.0f, 0.0f, 64, 64);
        this.field_191218_b.field_78804_l.clear();
        this.field_191218_b.func_78784_a(16, 20).func_78790_a(-4.0f, 0.0f, -3.0f, 8, 12, 6, 0.0f);
        this.field_191218_b.func_78784_a(0, 38).func_78790_a(-4.0f, 0.0f, -3.0f, 8, 20, 6, 0.5f);
    }

    public void func_78086_a(EntityLivingBase entity, float limbSwing, float limbSwingAmount, float partialTicks) {
        super.func_78086_a(entity, limbSwing, limbSwingAmount, partialTicks);
        this.partialTicks = partialTicks;
    }

    public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        this.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entity);
        this.field_191217_a.func_78785_a(scale);
        this.field_191218_b.func_78785_a(scale);
        this.field_191220_d.func_78785_a(scale);
        this.field_191221_e.func_78785_a(scale);
        this.field_191223_g.func_78785_a(scale);
        this.field_191224_h.func_78785_a(scale);
    }

    public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale, Entity entity) {
        EntityPillager pillager;
        this.field_191223_g.field_78808_h = 0.0f;
        this.field_191224_h.field_78808_h = 0.0f;
        super.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entity);
        this.field_191220_d.field_78796_g = this.field_78093_q ? 0.31415927f : 0.0f;
        this.field_191220_d.field_78808_h = this.field_78093_q ? 0.07853982f : 0.0f;
        this.field_191221_e.field_78796_g = this.field_78093_q ? -0.31415927f : 0.0f;
        float f = this.field_191221_e.field_78808_h = this.field_78093_q ? -0.07853982f : 0.0f;
        if (this.field_78093_q) {
            this.field_191220_d.field_78795_f = -1.4137167f;
            this.field_191221_e.field_78795_f = -1.4137167f;
        }
        if ((pillager = (EntityPillager)entity).isChargingCrossbow()) {
            this.field_191223_g.field_78796_g = -0.8f;
            this.field_191223_g.field_78795_f = -0.97079635f;
            float duration = ItemCrossbow.getChargeDuration(pillager.func_184607_cu());
            float progress = MathHelper.func_76131_a((float)(((float)pillager.func_184612_cw() + this.partialTicks) / duration), (float)0.0f, (float)1.0f);
            this.field_191224_h.field_78796_g = 0.4f + 0.45000002f * progress;
            this.field_191224_h.field_78795_f = -0.97079635f + -0.6f * progress;
            this.field_191224_h.field_78808_h = 0.0f;
        } else if (pillager.func_193077_p() == AbstractIllager.IllagerArmPose.BOW_AND_ARROW) {
            this.field_191223_g.field_78796_g = -0.3f + this.field_191217_a.field_78796_g;
            this.field_191224_h.field_78796_g = 0.6f + this.field_191217_a.field_78796_g;
            this.field_191223_g.field_78795_f = -1.5707964f + this.field_191217_a.field_78795_f + 0.1f;
            this.field_191224_h.field_78795_f = -1.5f + this.field_191217_a.field_78795_f;
            this.field_191224_h.field_78808_h = 0.0f;
        } else if (pillager.func_193077_p() == AbstractIllager.IllagerArmPose.CROSSED) {
            this.field_191223_g.field_78795_f = this.field_78093_q ? -0.62831855f : MathHelper.func_76134_b((float)(limbSwing * 0.6662f + (float)Math.PI)) * limbSwingAmount;
            this.field_191224_h.field_78795_f = this.field_78093_q ? -0.62831855f : MathHelper.func_76134_b((float)(limbSwing * 0.6662f)) * limbSwingAmount;
            this.field_191223_g.field_78796_g = 0.0f;
            this.field_191224_h.field_78796_g = 0.0f;
        }
    }
}

