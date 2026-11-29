/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.entity.Entity
 */
package com.canoestudio.retrofuturethewildupdate.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.entity.Entity;
import com.canoestudio.retrofuturethewildupdate.client.model.AnimatedEntityModelParts;
import com.canoestudio.retrofuturethewildupdate.common.entity.EntityFrog;

public final class ModelFrog
extends ModelBase {
    private final AnimatedEntityModelParts model = new AnimatedEntityModelParts(this, "frog");
    private final AnimatedEntityModelParts.Part croakingBody = this.model.part("croaking_body");
    private final AnimatedEntityModelParts.Animation jump = this.model.animation("jump");
    private final AnimatedEntityModelParts.Animation croak = this.model.animation("croak");
    private final AnimatedEntityModelParts.Animation tongue = this.model.animation("tongue");
    private final AnimatedEntityModelParts.Animation walk = this.model.animation("walk");
    private final AnimatedEntityModelParts.Animation swim = this.model.animation("swim");
    private final AnimatedEntityModelParts.Animation idleWater = this.model.animation("idle_water");

    public void render(Entity entity, float swing, float amount, float age, float yaw, float pitch, float scale) {
        EntityFrog frog = (EntityFrog)entity;
        this.model.reset();
        float partial = age - (float)frog.ticksExisted;
        float actionTicks = frog.getActionTicks(partial);
        int action = frog.getFrogAction();
        if (action == 3) {
            this.jump.apply(actionTicks, 1.0f);
        }
        if (action == 1) {
            this.croak.apply(actionTicks, 1.0f);
        }
        if (action == 2) {
            this.tongue.apply(actionTicks, 1.0f);
        }
        float weight = Math.min(amount * 2.5f, 1.0f);
        if (frog.isInWater()) {
            this.swim.apply(swing, weight);
        } else {
            this.walk.apply(swing * 1.5f, weight);
        }
        float idleTicks = frog.getIdleSwimTicks(partial);
        if (idleTicks >= 0.0f) {
            this.idleWater.apply(idleTicks, 1.0f);
        }
        this.croakingBody.visible = action == 1;
        this.model.render(scale);
    }
}

