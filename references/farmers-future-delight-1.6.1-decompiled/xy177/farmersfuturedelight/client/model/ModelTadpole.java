/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.math.MathHelper
 */
package xy177.farmersfuturedelight.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import xy177.farmersfuturedelight.client.model.AnimatedEntityModelParts;

public final class ModelTadpole
extends ModelBase {
    private final AnimatedEntityModelParts model = new AnimatedEntityModelParts(this, "tadpole");
    private final AnimatedEntityModelParts.Part tail = this.model.part("tail");

    public void func_78088_a(Entity entity, float swing, float amount, float age, float yaw, float pitch, float scale) {
        this.model.reset();
        this.tail.setYRotation(-(entity.func_70090_H() ? 1.0f : 1.5f) * 0.25f * MathHelper.func_76126_a((float)(0.3f * age)));
        this.model.render(scale);
    }
}

