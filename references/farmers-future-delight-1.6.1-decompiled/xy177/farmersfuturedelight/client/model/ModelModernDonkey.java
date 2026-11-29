/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.passive.AbstractChestHorse
 *  net.minecraft.util.math.MathHelper
 */
package xy177.farmersfuturedelight.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.AbstractChestHorse;
import net.minecraft.util.math.MathHelper;
import xy177.farmersfuturedelight.client.model.AnimatedEntityModelParts;

public final class ModelModernDonkey
extends ModelBase {
    private final AnimatedEntityModelParts model;
    private final boolean saddle;
    private final AnimatedEntityModelParts.Part body;
    private final AnimatedEntityModelParts.Part neck;
    private final AnimatedEntityModelParts.Part leftFront;
    private final AnimatedEntityModelParts.Part rightFront;
    private final AnimatedEntityModelParts.Part leftHind;
    private final AnimatedEntityModelParts.Part rightHind;
    private final AnimatedEntityModelParts.Part tail;
    private final AnimatedEntityModelParts.Part leftChest;
    private final AnimatedEntityModelParts.Part rightChest;
    private final AnimatedEntityModelParts.Part leftRein;
    private final AnimatedEntityModelParts.Part rightRein;
    private float partialTicks;

    public ModelModernDonkey(String variant, boolean saddle) {
        this.saddle = saddle;
        this.field_78089_u = 64;
        this.field_78090_t = 64;
        this.model = new AnimatedEntityModelParts(this, "equine", saddle ? variant + "_saddle" : variant);
        this.body = this.model.part("body");
        this.neck = this.model.part("head_parts");
        this.leftFront = this.model.part("left_front_leg");
        this.rightFront = this.model.part("right_front_leg");
        this.leftHind = this.model.part("left_hind_leg");
        this.rightHind = this.model.part("right_hind_leg");
        this.tail = this.model.part("tail");
        this.leftChest = this.model.part("left_chest");
        this.rightChest = this.model.part("right_chest");
        this.leftRein = saddle ? this.model.part("left_saddle_line") : null;
        this.rightRein = saddle ? this.model.part("right_saddle_line") : null;
    }

    public void func_78086_a(EntityLivingBase entity, float swing, float amount, float partial) {
        this.partialTicks = partial;
    }

    public void func_78087_a(float swing, float amount, float age, float yaw, float pitch, float scale, Entity entity) {
        AbstractChestHorse horse = (AbstractChestHorse)entity;
        this.model.reset();
        float eating = horse.func_110258_o(this.partialTicks);
        float standing = horse.func_110223_p(this.partialTicks);
        float feeding = horse.func_110201_q(this.partialTicks);
        float idle = 1.0f - Math.max(standing, eating);
        float headPitch = pitch * ((float)Math.PI / 180);
        if (amount > 0.2f) {
            headPitch += MathHelper.func_76134_b((float)(swing * 0.8f)) * 0.15f * amount;
        }
        float headYaw = MathHelper.func_76131_a((float)yaw, (float)-20.0f, (float)20.0f) * ((float)Math.PI / 180);
        float bob = MathHelper.func_76126_a((float)age) * 0.05f;
        this.neck.setXRotation(standing * (0.2617994f + headPitch) + eating * (2.1816616f + bob) + idle * (0.5235988f + headPitch + feeding * bob));
        this.neck.setYRotation((standing + idle) * headYaw);
        this.neck.offsetPosition(0.0f, -8.0f * standing * (1.0f - eating) + 7.0f * eating, 8.0f * standing);
        this.body.setXRotation(-0.7853982f * standing);
        float leg = MathHelper.func_76134_b((float)((horse.func_70090_H() ? 0.2f : 1.0f) * swing * 0.6662f + (float)Math.PI));
        float stride = leg * amount * (1.0f - standing);
        float rearBob = MathHelper.func_76134_b((float)(age * 0.6f + (float)Math.PI));
        this.leftHind.setXRotation(0.2617994f * standing - stride * 0.5f);
        this.rightHind.setXRotation(0.2617994f * standing + stride * 0.5f);
        this.leftFront.setXRotation((-1.0471976f + rearBob) * standing + stride * 0.8f);
        this.rightFront.setXRotation((-1.0471976f - rearBob) * standing - stride * 0.8f);
        this.leftFront.offsetPosition(0.0f, -12.0f * standing, 4.0f * standing);
        this.rightFront.offsetPosition(0.0f, -12.0f * standing, 4.0f * standing);
        this.tail.setXRotation(0.5235988f + amount * 0.75f);
        this.tail.setYRotation(horse.field_110278_bp > 0 ? MathHelper.func_76134_b((float)(age * 0.7f)) : 0.0f);
        this.tail.offsetPosition(0.0f, amount, amount * 2.0f);
        this.rightChest.visible = !this.saddle && horse.func_190695_dh();
        this.leftChest.visible = this.rightChest.visible;
        if (this.saddle) {
            this.leftRein.visible = this.rightRein.visible = horse.func_184207_aI();
        }
    }

    public void func_78088_a(Entity entity, float swing, float amount, float age, float yaw, float pitch, float scale) {
        this.func_78087_a(swing, amount, age, yaw, pitch, scale, entity);
        this.model.render(scale);
    }
}

