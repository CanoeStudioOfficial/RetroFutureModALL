/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.math.MathHelper
 */
package xy177.farmersfuturedelight.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public final class ModelStrider
extends ModelBase {
    private final boolean baby;
    private final ModelRenderer body;
    private final ModelRenderer rightLeg;
    private final ModelRenderer leftLeg;
    private final ModelRenderer[] bristles;

    public ModelStrider(boolean baby, float inflate) {
        this.baby = baby;
        this.field_78090_t = baby ? 32 : 64;
        int n = this.field_78089_u = baby ? 32 : 128;
        if (baby) {
            this.body = this.part(0, 0, 0.0f, 16.75f, 0.0f);
            this.body.func_78790_a(-3.5f, -3.75f, -4.0f, 7, 7, 8, inflate);
            this.rightLeg = this.part(0, 24, -1.5f, 20.0f, 0.0f);
            this.rightLeg.func_78790_a(-1.0f, 0.0f, -1.0f, 2, 4, 2, inflate);
            this.leftLeg = this.part(8, 24, 1.5f, 20.0f, 0.0f);
            this.leftLeg.func_78790_a(-1.0f, 0.0f, -1.0f, 2, 4, 2, inflate);
            this.bristles = new ModelRenderer[3];
            for (int index = 0; index < this.bristles.length; ++index) {
                this.bristles[index] = this.part(0, 15 + index * 3, 0.0f, -4.25f, -2 + index * 2);
                this.bristles[index].func_78789_a(-3.5f, -2.5f, 0.0f, 7, 3, 0);
                this.body.func_78792_a(this.bristles[index]);
            }
        } else {
            this.body = this.part(0, 0, 0.0f, 1.0f, 0.0f);
            this.body.func_78790_a(-8.0f, -6.0f, -8.0f, 16, 14, 16, inflate);
            this.rightLeg = this.part(0, 32, -4.0f, 8.0f, 0.0f);
            this.rightLeg.func_78790_a(-2.0f, 0.0f, -2.0f, 4, 16, 4, inflate);
            this.leftLeg = this.part(0, 55, 4.0f, 8.0f, 0.0f);
            this.leftLeg.func_78790_a(-2.0f, 0.0f, -2.0f, 4, 16, 4, inflate);
            this.bristles = new ModelRenderer[6];
            int[] offsets = new int[]{33, 49, 65};
            for (int side = 0; side < 2; ++side) {
                for (int index = 0; index < 3; ++index) {
                    ModelRenderer bristle = this.part(16, offsets[index], side == 0 ? -8.0f : 8.0f, (float)(side == 0 ? -5 : -6) + (float)index * 4.5f, -8.0f);
                    bristle.field_78809_i = side == 0;
                    bristle.func_78789_a(side == 0 ? -12.0f : 0.0f, 0.0f, 0.0f, 12, 0, 16);
                    this.body.func_78792_a(bristle);
                    this.bristles[side * 3 + index] = bristle;
                }
            }
            this.bristles[1].field_78797_d = -1.0f;
            this.bristles[2].field_78797_d = 4.0f;
            this.bristles[4].field_78797_d = -2.0f;
            this.bristles[5].field_78797_d = 3.0f;
        }
    }

    private ModelRenderer part(int textureX, int textureY, float posX, float posY, float posZ) {
        ModelRenderer part = new ModelRenderer((ModelBase)this, textureX, textureY);
        part.func_78793_a(posX, posY, posZ);
        return part;
    }

    public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        this.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entity);
        this.body.func_78785_a(scale);
        this.rightLeg.func_78785_a(scale);
        this.leftLeg.func_78785_a(scale);
    }

    public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale, Entity entity) {
        float speed = Math.min(limbSwingAmount, 0.25f);
        this.body.field_78795_f = entity.func_184207_aI() ? 0.0f : headPitch * ((float)Math.PI / 180);
        this.body.field_78796_g = entity.func_184207_aI() ? 0.0f : netHeadYaw * ((float)Math.PI / 180);
        this.body.field_78808_h = 0.1f * MathHelper.func_76126_a((float)(limbSwing * 1.5f)) * 4.0f * speed;
        this.leftLeg.field_78795_f = MathHelper.func_76126_a((float)(limbSwing * 0.75f)) * 2.0f * speed;
        this.rightLeg.field_78795_f = MathHelper.func_76126_a((float)(limbSwing * 0.75f + (float)Math.PI)) * 2.0f * speed;
        this.leftLeg.field_78808_h = 0.17453292f * MathHelper.func_76134_b((float)(limbSwing * 0.75f)) * speed;
        this.rightLeg.field_78808_h = 0.17453292f * MathHelper.func_76134_b((float)(limbSwing * 0.75f + (float)Math.PI)) * speed;
        this.body.field_78797_d = (this.baby ? 17.25f : 2.0f) - (float)(this.baby ? 1 : 2) * MathHelper.func_76134_b((float)(limbSwing * 1.5f)) * 2.0f * speed;
        this.leftLeg.field_78797_d = (float)(this.baby ? 20 : 8) + 2.0f * MathHelper.func_76126_a((float)(limbSwing * 0.75f + (float)Math.PI)) * 2.0f * speed;
        this.rightLeg.field_78797_d = (float)(this.baby ? 20 : 8) + 2.0f * MathHelper.func_76126_a((float)(limbSwing * 0.75f)) * 2.0f * speed;
        float flow = MathHelper.func_76134_b((float)(limbSwing * 1.5f + (float)Math.PI)) * speed;
        float[] positions = new float[]{0.87266463f, 1.134464f, 1.2217305f};
        float[] amplitudes = new float[]{0.6f, 1.2f, 1.3f};
        float[] rates = new float[]{0.4f, 0.2f, -0.4f};
        for (int index = 0; index < this.bristles.length; ++index) {
            int partIndex = index % 3;
            float motion = flow * amplitudes[partIndex] + (partIndex == 2 ? 0.05f : 0.1f) * MathHelper.func_76126_a((float)(ageInTicks * rates[partIndex]));
            if (this.baby) {
                this.bristles[index].field_78795_f = motion;
                continue;
            }
            this.bristles[index].field_78808_h = (float)(index < 3 ? -1 : 1) * positions[partIndex] + motion;
        }
    }
}

