/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.math.MathHelper
 */
package com.canoestudio.retrofuturethewildupdate.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import com.canoestudio.retrofuturethewildupdate.client.model.AnimatedEntityModelParts;

public final class ModelTadpole
extends ModelBase {
    private final AnimatedEntityModelParts model = new AnimatedEntityModelParts(this, "tadpole");
    private final AnimatedEntityModelParts.Part tail = this.model.part("tail");

    public void render(Entity entity, float swing, float amount, float age, float yaw, float pitch, float scale) {
        this.model.reset();
        this.tail.setYRotation(-(entity.isInWater() ? 1.0f : 1.5f) * 0.25f * MathHelper.sin((float)(0.3f * age)));
        this.model.render(scale);
    }
}

