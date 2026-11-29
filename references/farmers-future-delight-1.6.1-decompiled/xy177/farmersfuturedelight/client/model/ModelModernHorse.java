/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.passive.AbstractHorse
 *  net.minecraft.util.math.MathHelper
 */
package xy177.farmersfuturedelight.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.AbstractHorse;
import net.minecraft.util.math.MathHelper;

public final class ModelModernHorse
extends ModelBase {
    private final ModelRenderer body;
    private final ModelRenderer neck;
    private final ModelRenderer leftHind;
    private final ModelRenderer rightHind;
    private final ModelRenderer leftFront;
    private final ModelRenderer rightFront;
    private final ModelRenderer tail;
    private ModelRenderer leftRein;
    private ModelRenderer rightRein;
    private float partialTicks;

    public ModelModernHorse(float inflation, boolean saddle) {
        this.field_78089_u = 64;
        this.field_78090_t = 64;
        this.body = this.box(0, 32, -5.0f, -8.0f, -17.0f, 10, 10, 22, 0.05f, false, 0.0f, 11.0f, 5.0f);
        this.neck = this.box(0, 35, -2.05f, -6.0f, -2.0f, 4, 12, 7, 0.0f, false, 0.0f, 4.0f, -12.0f);
        ModelRenderer head = this.box(0, 13, -3.0f, -11.0f, -2.0f, 6, 5, 7, inflation, false, 0.0f, 0.0f, 0.0f);
        this.neck.func_78792_a(head);
        this.neck.func_78792_a(this.box(56, 36, -1.0f, -11.0f, 5.01f, 2, 16, 2, inflation, false, 0.0f, 0.0f, 0.0f));
        this.neck.func_78792_a(this.box(0, 25, -2.0f, -11.0f, -7.0f, 4, 5, 5, inflation, false, 0.0f, 0.0f, 0.0f));
        head.func_78792_a(this.box(19, 16, 0.55f, -13.0f, 4.0f, 2, 3, 1, -0.001f, false, 0.0f, 0.0f, 0.0f));
        head.func_78792_a(this.box(19, 16, -2.55f, -13.0f, 4.0f, 2, 3, 1, -0.001f, false, 0.0f, 0.0f, 0.0f));
        this.leftHind = this.box(48, 21, -3.0f, -1.01f, -1.0f, 4, 11, 4, inflation, true, 4.0f, 14.0f, 7.0f);
        this.rightHind = this.box(48, 21, -1.0f, -1.01f, -1.0f, 4, 11, 4, inflation, false, -4.0f, 14.0f, 7.0f);
        this.leftFront = this.box(48, 21, -3.0f, -1.01f, -1.9f, 4, 11, 4, inflation, true, 4.0f, 14.0f, -10.0f);
        this.rightFront = this.box(48, 21, -1.0f, -1.01f, -1.9f, 4, 11, 4, inflation, false, -4.0f, 14.0f, -10.0f);
        this.tail = this.box(42, 36, -1.5f, 0.0f, 0.0f, 3, 14, 4, inflation, false, 0.0f, -5.0f, 2.0f);
        this.body.func_78792_a(this.tail);
        if (saddle) {
            this.body.func_78792_a(this.box(26, 0, -5.0f, -8.0f, -9.0f, 10, 9, 9, 0.5f, false, 0.0f, 0.0f, 0.0f));
            this.neck.func_78792_a(this.box(29, 5, 2.0f, -9.0f, -6.0f, 1, 2, 2, 0.0f, false, 0.0f, 0.0f, 0.0f));
            this.neck.func_78792_a(this.box(29, 5, -3.0f, -9.0f, -6.0f, 1, 2, 2, 0.0f, false, 0.0f, 0.0f, 0.0f));
            this.leftRein = this.box(32, 2, 3.1f, -6.0f, -8.0f, 0, 3, 16, 0.0f, false, 0.0f, 0.0f, 0.0f);
            this.rightRein = this.box(32, 2, -3.1f, -6.0f, -8.0f, 0, 3, 16, 0.0f, false, 0.0f, 0.0f, 0.0f);
            this.rightRein.field_78795_f = -0.5235988f;
            this.leftRein.field_78795_f = -0.5235988f;
            this.neck.func_78792_a(this.leftRein);
            this.neck.func_78792_a(this.rightRein);
            this.neck.func_78792_a(this.box(1, 1, -3.0f, -11.0f, -1.9f, 6, 5, 6, 0.22f, false, 0.0f, 0.0f, 0.0f));
            this.neck.func_78792_a(this.box(19, 0, -2.0f, -11.0f, -4.0f, 4, 5, 2, 0.2f, false, 0.0f, 0.0f, 0.0f));
        }
    }

    private ModelRenderer box(int textureX, int textureY, float x, float y, float z, int width, int height, int depth, float inflation, boolean mirror, float pivotX, float pivotY, float pivotZ) {
        ModelRenderer part = new ModelRenderer((ModelBase)this, textureX, textureY);
        part.field_78809_i = mirror;
        part.func_78790_a(x, y, z, width, height, depth, inflation);
        part.func_78793_a(pivotX, pivotY, pivotZ);
        return part;
    }

    public void func_78086_a(EntityLivingBase entity, float swing, float amount, float partial) {
        this.partialTicks = partial;
    }

    public void func_78087_a(float swing, float amount, float age, float yaw, float pitch, float scale, Entity entity) {
        AbstractHorse horse = (AbstractHorse)entity;
        float eating = horse.func_110258_o(this.partialTicks);
        float standing = horse.func_110223_p(this.partialTicks);
        float feeding = horse.func_110201_q(this.partialTicks);
        float inverse = 1.0f - standing;
        float headPitch = pitch * ((float)Math.PI / 180);
        if (amount > 0.2f) {
            headPitch += MathHelper.func_76134_b((float)(swing * 0.8f)) * 0.15f * amount;
        }
        float headYaw = MathHelper.func_76131_a((float)yaw, (float)-20.0f, (float)20.0f) * ((float)Math.PI / 180);
        this.neck.field_78795_f = standing * (0.2617994f + headPitch) + eating * (2.1816616f + MathHelper.func_76126_a((float)age) * 0.05f) + (1.0f - Math.max(standing, eating)) * (0.5235988f + headPitch + feeding * MathHelper.func_76126_a((float)age) * 0.05f);
        this.neck.field_78796_g = (standing + 1.0f - Math.max(standing, eating)) * headYaw;
        this.neck.field_78797_d = 4.0f - 8.0f * standing * (1.0f - eating) + 7.0f * eating;
        this.neck.field_78798_e = -12.0f + 8.0f * standing;
        this.body.field_78795_f = -0.7853982f * standing;
        this.leftFront.field_78797_d = this.rightFront.field_78797_d = 14.0f - 12.0f * standing;
        this.leftFront.field_78798_e = this.rightFront.field_78798_e = -10.0f + 4.0f * standing;
        float leg = MathHelper.func_76134_b((float)((horse.func_70090_H() ? 0.2f : 1.0f) * swing * 0.6662f + (float)Math.PI));
        float bob = MathHelper.func_76134_b((float)(age * 0.6f + (float)Math.PI));
        this.leftHind.field_78795_f = 0.2617994f * standing - leg * 0.5f * amount * inverse;
        this.rightHind.field_78795_f = 0.2617994f * standing + leg * 0.5f * amount * inverse;
        this.leftFront.field_78795_f = (-1.0471976f + bob) * standing + leg * 0.8f * amount * inverse;
        this.rightFront.field_78795_f = (-1.0471976f - bob) * standing - leg * 0.8f * amount * inverse;
        this.tail.field_78795_f = 0.5235988f + amount * 0.75f;
        this.tail.field_78797_d = -5.0f + amount;
        this.tail.field_78798_e = 2.0f + amount * 2.0f;
        float f = this.tail.field_78796_g = horse.field_110278_bp > 0 ? MathHelper.func_76134_b((float)(age * 0.7f)) : 0.0f;
        if (this.leftRein != null) {
            this.leftRein.field_78806_j = this.rightRein.field_78806_j = horse.func_184207_aI();
        }
    }

    public void func_78088_a(Entity entity, float swing, float amount, float age, float yaw, float pitch, float scale) {
        this.func_78087_a(swing, amount, age, yaw, pitch, scale, entity);
        this.body.func_78785_a(scale);
        this.neck.func_78785_a(scale);
        this.leftHind.func_78785_a(scale);
        this.rightHind.func_78785_a(scale);
        this.leftFront.func_78785_a(scale);
        this.rightFront.func_78785_a(scale);
    }
}

