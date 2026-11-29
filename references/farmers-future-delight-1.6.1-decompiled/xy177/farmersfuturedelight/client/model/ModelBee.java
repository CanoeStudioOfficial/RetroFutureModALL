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
public class ModelBee
extends ModelBase {
    private final ModelRenderer body;
    private final ModelRenderer leftWing;
    private final ModelRenderer rightWing;
    private final ModelRenderer frontLeg;
    private final ModelRenderer middleLeg;
    private final ModelRenderer backLeg;
    private final ModelRenderer stinger;
    private final ModelRenderer leftAntenna;
    private final ModelRenderer rightAntenna;
    private float rollAmount;
    private boolean angry;

    public ModelBee() {
        this.field_78090_t = 64;
        this.field_78089_u = 64;
        this.body = new ModelRenderer((ModelBase)this);
        this.body.func_78793_a(0.0f, 19.0f, 0.0f);
        ModelRenderer mainBody = new ModelRenderer((ModelBase)this, 0, 0);
        mainBody.func_78790_a(-3.5f, -4.0f, -5.0f, 7, 7, 10, 0.0f);
        this.body.func_78792_a(mainBody);
        this.stinger = new ModelRenderer((ModelBase)this, 26, 7);
        this.stinger.func_78790_a(0.0f, -1.0f, 5.0f, 0, 1, 2, 0.0f);
        mainBody.func_78792_a(this.stinger);
        this.leftAntenna = new ModelRenderer((ModelBase)this, 2, 0);
        this.leftAntenna.func_78793_a(0.0f, -2.0f, -5.0f);
        this.leftAntenna.func_78790_a(1.5f, -2.0f, -3.0f, 1, 2, 3, 0.0f);
        mainBody.func_78792_a(this.leftAntenna);
        this.rightAntenna = new ModelRenderer((ModelBase)this, 2, 3);
        this.rightAntenna.func_78793_a(0.0f, -2.0f, -5.0f);
        this.rightAntenna.func_78790_a(-2.5f, -2.0f, -3.0f, 1, 2, 3, 0.0f);
        mainBody.func_78792_a(this.rightAntenna);
        this.leftWing = new ModelRenderer((ModelBase)this, 0, 18);
        this.leftWing.func_78793_a(-1.5f, -4.0f, -3.0f);
        this.leftWing.func_78790_a(-9.0f, 0.0f, 0.0f, 9, 0, 6, 0.001f);
        this.body.func_78792_a(this.leftWing);
        this.rightWing = new ModelRenderer((ModelBase)this, 0, 18);
        this.rightWing.func_78793_a(1.5f, -4.0f, -3.0f);
        this.rightWing.field_78809_i = true;
        this.rightWing.func_78790_a(0.0f, 0.0f, 0.0f, 9, 0, 6, 0.001f);
        this.body.func_78792_a(this.rightWing);
        this.frontLeg = this.leg(-2.0f);
        this.middleLeg = this.leg(0.0f);
        this.backLeg = this.leg(2.0f);
    }

    private ModelRenderer leg(float z) {
        ModelRenderer leg = new ModelRenderer((ModelBase)this, 26, z < 0.0f ? 1 : (z > 0.0f ? 5 : 3));
        leg.func_78793_a(1.5f, 3.0f, z);
        leg.func_78790_a(-5.0f, 0.0f, 0.0f, 7, 2, 0, 0.0f);
        this.body.func_78792_a(leg);
        return leg;
    }

    public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        this.body.func_78785_a(scale);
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
        float wingAngle;
        boolean flying = !entity.field_70122_E || entity.field_70159_w * entity.field_70159_w + entity.field_70181_x * entity.field_70181_x + entity.field_70179_y * entity.field_70179_y >= 1.0E-7;
        this.body.field_78797_d = 19.0f;
        this.body.field_78795_f = 0.0f;
        this.leftAntenna.field_78795_f = 0.0f;
        this.rightAntenna.field_78795_f = 0.0f;
        this.leftWing.field_78795_f = 0.0f;
        this.rightWing.field_78795_f = 0.0f;
        this.leftWing.field_78796_g = flying ? 0.0f : -0.2618f;
        this.rightWing.field_78796_g = flying ? 0.0f : 0.2618f;
        this.leftWing.field_78808_h = wingAngle = flying ? MathHelper.func_76134_b((float)(ageInTicks * 2.1f)) * 0.4712f : 0.0f;
        this.rightWing.field_78808_h = -wingAngle;
        this.frontLeg.field_78795_f = legAngle = flying ? 0.7854f : 0.0f;
        this.middleLeg.field_78795_f = legAngle;
        this.backLeg.field_78795_f = legAngle;
        if (!this.angry && flying) {
            float speed = MathHelper.func_76134_b((float)(ageInTicks * 0.18f));
            this.body.field_78795_f = 0.1f + speed * (float)Math.PI * 0.025f;
            this.body.field_78797_d -= MathHelper.func_76134_b((float)(ageInTicks * 0.18f)) * 0.9f;
            this.frontLeg.field_78795_f = -speed * (float)Math.PI * 0.1f + 0.3926991f;
            this.backLeg.field_78795_f = -speed * (float)Math.PI * 0.05f + 0.7853982f;
            this.rightAntenna.field_78795_f = this.leftAntenna.field_78795_f = speed * (float)Math.PI * 0.03f;
        }
        this.body.field_78795_f = ModelBee.lerpRotation(this.rollAmount, this.body.field_78795_f, 3.0915928f);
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

