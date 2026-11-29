/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.util.math.MathHelper
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xy177.farmersfuturedelight.common.entity.EntityBee;

@SideOnly(value=Side.CLIENT)
public class ModelBeeBaby
extends ModelBase {
    private final ModelRenderer bone;
    private final ModelRenderer leftWing;
    private final ModelRenderer rightWing;
    private final ModelRenderer frontLeg;
    private final ModelRenderer middleLeg;
    private final ModelRenderer backLeg;
    private final ModelRenderer stinger;
    private float rollAmount;
    private boolean angry;

    public ModelBeeBaby() {
        this.field_78090_t = 32;
        this.field_78089_u = 32;
        this.bone = new ModelRenderer((ModelBase)this);
        this.bone.func_78793_a(0.0f, 19.6667f, -1.8567f);
        this.bone.func_78784_a(6, 12).func_78789_a(1.0f, -1.6667f, -2.1633f, 1, 2, 2);
        this.bone.func_78784_a(0, 12).func_78789_a(-2.0f, -1.6667f, -2.1933f, 1, 2, 2);
        ModelRenderer body = new ModelRenderer((ModelBase)this, 0, 0);
        body.func_78793_a(0.0f, 1.3333f, 2.3567f);
        body.func_78789_a(-2.0f, -2.0f, -2.5f, 4, 4, 5);
        this.bone.func_78792_a(body);
        this.stinger = new ModelRenderer((ModelBase)this, 13, 2);
        this.stinger.func_78793_a(0.0f, 0.5f, 2.5f);
        this.stinger.func_78789_a(0.0f, -0.5f, 0.0f, 0, 1, 1);
        body.func_78792_a(this.stinger);
        this.rightWing = new ModelRenderer((ModelBase)this, 3, 9);
        this.rightWing.func_78793_a(-1.0f, -0.6667f, 0.8567f);
        this.rightWing.func_78789_a(-3.0f, 0.0f, 0.0f, 3, 0, 3);
        this.bone.func_78792_a(this.rightWing);
        this.leftWing = new ModelRenderer((ModelBase)this, -3, 9);
        this.leftWing.field_78809_i = true;
        this.leftWing.func_78793_a(1.0f, -0.6667f, 0.8567f);
        this.leftWing.func_78789_a(0.0f, 0.0f, 0.0f, 3, 0, 3);
        this.bone.func_78792_a(this.leftWing);
        this.frontLeg = this.leg(1.8567f, 0);
        this.middleLeg = this.leg(2.8567f, 1);
        this.backLeg = this.leg(3.8567f, 2);
    }

    private ModelRenderer leg(float z, int textureY) {
        ModelRenderer leg = new ModelRenderer((ModelBase)this, 13, textureY);
        leg.func_78793_a(0.0f, 3.3333f, z);
        leg.func_78789_a(-1.5f, 0.0f, 0.0f, 3, 1, 0);
        this.bone.func_78792_a(leg);
        return leg;
    }

    public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        this.bone.func_78785_a(scale);
    }

    public void func_78086_a(EntityLivingBase entity, float limbSwing, float limbSwingAmount, float partialTickTime) {
        if (entity instanceof EntityBee) {
            EntityBee bee = (EntityBee)entity;
            this.stinger.field_78806_j = !bee.hasStung();
            this.rollAmount = bee.getRollAmount(partialTickTime);
            this.angry = bee.getAnger() > 0;
        } else {
            this.stinger.field_78806_j = true;
            this.rollAmount = 0.0f;
            this.angry = false;
        }
    }

    public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entity) {
        float legAngle;
        boolean flying = !entity.field_70122_E || entity.field_70159_w * entity.field_70159_w + entity.field_70181_x * entity.field_70181_x + entity.field_70179_y * entity.field_70179_y >= 1.0E-7;
        this.bone.field_78797_d = 19.6667f;
        this.bone.field_78795_f = 0.0f;
        float wingAngle = flying ? MathHelper.func_76134_b((float)(ageInTicks * 2.1f)) * 0.4712f : 0.0f;
        this.rightWing.field_78795_f = 0.2182f;
        this.leftWing.field_78795_f = 0.2182f;
        this.rightWing.field_78796_g = flying ? 0.0f : 0.3491f;
        this.leftWing.field_78796_g = flying ? 0.0f : -0.3491f;
        this.rightWing.field_78808_h = wingAngle;
        this.leftWing.field_78808_h = -wingAngle;
        this.frontLeg.field_78795_f = legAngle = flying ? 0.7854f : 0.0f;
        this.middleLeg.field_78795_f = legAngle;
        this.backLeg.field_78795_f = legAngle;
        if (!this.angry && flying) {
            float speed = MathHelper.func_76134_b((float)(ageInTicks * 0.18f));
            this.bone.field_78795_f = 0.1f + speed * (float)Math.PI * 0.025f;
            this.bone.field_78797_d -= MathHelper.func_76134_b((float)(ageInTicks * 0.18f)) * 0.9f;
            this.frontLeg.field_78795_f = -speed * (float)Math.PI * 0.1f + 0.3926991f;
            this.backLeg.field_78795_f = -speed * (float)Math.PI * 0.05f + 0.7853982f;
        }
        this.bone.field_78795_f = ModelBeeBaby.lerpRotation(this.rollAmount, this.bone.field_78795_f, 3.0915928f);
    }

    private static float lerpRotation(float amount, float start, float end) {
        float difference = (end - start) % ((float)Math.PI * 2);
        if (difference < (float)(-Math.PI)) {
            difference += (float)Math.PI * 2;
        } else if (difference >= (float)Math.PI) {
            difference -= (float)Math.PI * 2;
        }
        return start + amount * difference;
    }
}

