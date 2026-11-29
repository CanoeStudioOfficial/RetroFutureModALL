/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.math.MathHelper
 */
package xy177.farmersfuturedelight.client.model;

import com.google.common.collect.ImmutableSet;
import java.util.Set;
import net.minecraft.client.model.ModelBase;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import xy177.farmersfuturedelight.client.model.AnimatedEntityModelParts;
import xy177.farmersfuturedelight.common.entity.EntityCamel;

public final class ModelCamel
extends ModelBase {
    private static final float RADIANS = (float)Math.PI / 180;
    private static final Set<String> BODY = ImmutableSet.of((Object)"body", (Object)"hump", (Object)"tail", (Object)"head", (Object)"left_ear", (Object)"right_ear", (Object[])new String[]{"left_front_leg", "right_front_leg", "left_hind_leg", "right_hind_leg"});
    private static final Set<String> EQUIPMENT = ImmutableSet.of((Object)"saddle", (Object)"bridle", (Object)"reins");
    private final AnimatedEntityModelParts parts;
    private final AnimatedEntityModelParts.Animation walk;
    private final AnimatedEntityModelParts.Animation sit;
    private final AnimatedEntityModelParts.Animation sitting;
    private final AnimatedEntityModelParts.Animation stand;
    private final AnimatedEntityModelParts.Animation idle;
    private final AnimatedEntityModelParts.Animation dash;

    public ModelCamel(boolean baby) {
        this.field_78089_u = baby ? 64 : 128;
        this.field_78090_t = this.field_78089_u;
        String name = baby ? "baby" : "adult";
        this.parts = new AnimatedEntityModelParts(this, "camel", name);
        this.walk = this.parts.animation(name + "_walk");
        this.sit = this.parts.animation(name + "_sit");
        this.sitting = this.parts.animation(name + "_sit_pose");
        this.stand = this.parts.animation(name + "_standup");
        this.idle = this.parts.animation(name + "_idle");
        this.dash = this.parts.animation(name + "_dash");
    }

    public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float age, float yaw, float pitch, float scale) {
        EntityCamel camel = (EntityCamel)entity;
        this.pose(camel, age, yaw, pitch);
        this.parts.render(scale, BODY);
    }

    public void renderEquipment(EntityCamel camel, float age, float yaw, float pitch, float scale) {
        this.pose(camel, age, yaw, pitch);
        this.parts.part((String)"reins").visible = camel.func_184207_aI();
        this.parts.render(scale, EQUIPMENT);
    }

    private void pose(EntityCamel camel, float age, float yaw, float pitch) {
        this.parts.reset();
        float partial = MathHelper.func_76131_a((float)(age - (float)camel.field_70173_aa), (float)0.0f, (float)1.0f);
        yaw = MathHelper.func_76131_a((float)yaw, (float)-30.0f, (float)30.0f);
        pitch = MathHelper.func_76131_a((float)pitch, (float)-25.0f, (float)45.0f);
        if (camel.getDashCooldown() > 0) {
            pitch = MathHelper.func_76131_a((float)(pitch + 45.0f * (float)camel.getDashCooldown() / 55.0f), (float)-25.0f, (float)70.0f);
        }
        this.parts.part("head").addRotation(pitch * ((float)Math.PI / 180), yaw * ((float)Math.PI / 180), 0.0f);
        this.walk.apply(camel.getStride(partial) * 2.0f, Math.min(1.0f, camel.getStrideAmount(partial) * 2.5f));
        float poseTicks = camel.getPoseAnimationTicks(age);
        switch (camel.getPoseAnimation()) {
            case SIT_DOWN: {
                this.sit.apply(poseTicks, 1.0f);
                break;
            }
            case SITTING: {
                this.sitting.apply(poseTicks, 1.0f);
                break;
            }
            case STAND_UP: {
                this.stand.apply(poseTicks, 1.0f);
                break;
            }
        }
        this.idle.apply(age - (float)camel.idleAnimationStart(), 1.0f);
        if (camel.isDashing()) {
            this.dash.apply(age - (float)camel.dashAnimationStart(), 1.0f);
        }
    }
}

