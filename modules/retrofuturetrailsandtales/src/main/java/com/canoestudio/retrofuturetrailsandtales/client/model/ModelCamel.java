/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.math.MathHelper
 */
package com.canoestudio.retrofuturetrailsandtales.client.model;

import com.google.common.collect.ImmutableSet;
import java.util.Set;
import net.minecraft.client.model.ModelBase;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import com.canoestudio.retrofuturetrailsandtales.client.model.AnimatedEntityModelParts;
import com.canoestudio.retrofuturetrailsandtales.common.entity.EntityCamel;

public final class ModelCamel
extends ModelBase {
    private static final float RADIANS = (float)Math.PI / 180;
    private static final Set<String> BODY = ImmutableSet.<String>builder()
            .add("body", "hump", "tail", "head", "left_ear", "right_ear",
                    "left_front_leg", "right_front_leg", "left_hind_leg",
                    "right_hind_leg").build();
    private static final Set<String> EQUIPMENT = ImmutableSet.of("saddle", "bridle", "reins");
    private final AnimatedEntityModelParts parts;
    private final AnimatedEntityModelParts.Animation walk;
    private final AnimatedEntityModelParts.Animation sit;
    private final AnimatedEntityModelParts.Animation sitting;
    private final AnimatedEntityModelParts.Animation stand;
    private final AnimatedEntityModelParts.Animation idle;
    private final AnimatedEntityModelParts.Animation dash;

    public ModelCamel(boolean baby) {
        this.textureHeight = baby ? 64 : 128;
        this.textureWidth = this.textureHeight;
        String name = baby ? "baby" : "adult";
        this.parts = new AnimatedEntityModelParts(this, "camel", name);
        this.walk = this.parts.animation(name + "_walk");
        this.sit = this.parts.animation(name + "_sit");
        this.sitting = this.parts.animation(name + "_sit_pose");
        this.stand = this.parts.animation(name + "_standup");
        this.idle = this.parts.animation(name + "_idle");
        this.dash = this.parts.animation(name + "_dash");
    }

    public void render(Entity entity, float limbSwing, float limbSwingAmount, float age, float yaw, float pitch, float scale) {
        EntityCamel camel = (EntityCamel)entity;
        this.pose(camel, age, yaw, pitch);
        this.parts.render(scale, BODY);
    }

    public void renderEquipment(EntityCamel camel, float age, float yaw, float pitch, float scale) {
        this.pose(camel, age, yaw, pitch);
        this.parts.part((String)"reins").visible = camel.isBeingRidden();
        this.parts.render(scale, EQUIPMENT);
    }

    private void pose(EntityCamel camel, float age, float yaw, float pitch) {
        this.parts.reset();
        float partial = MathHelper.clamp((float)(age - (float)camel.ticksExisted), (float)0.0f, (float)1.0f);
        yaw = MathHelper.clamp((float)yaw, (float)-30.0f, (float)30.0f);
        pitch = MathHelper.clamp((float)pitch, (float)-25.0f, (float)45.0f);
        if (camel.getDashCooldown() > 0) {
            pitch = MathHelper.clamp((float)(pitch + 45.0f * (float)camel.getDashCooldown() / 55.0f), (float)-25.0f, (float)70.0f);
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

