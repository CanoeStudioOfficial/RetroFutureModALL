/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.passive.EntityBat
 */
package xy177.farmersfuturedelight.client.model;

import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.model.ModelBase;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.EntityBat;
import xy177.farmersfuturedelight.client.model.AnimatedEntityModelParts;

public final class ModelCaveBat
extends ModelBase {
    private final AnimatedEntityModelParts parts;
    private final AnimatedEntityModelParts.Animation flying;
    private final AnimatedEntityModelParts.Animation resting;
    private final Map<EntityBat, Integer> flightStartTicks = new WeakHashMap<EntityBat, Integer>();

    public ModelCaveBat() {
        this.field_78090_t = 32;
        this.field_78089_u = 32;
        this.parts = new AnimatedEntityModelParts(this, "bat", "bat");
        this.flying = this.parts.animation("flying");
        this.resting = this.parts.animation("resting");
    }

    public void func_78088_a(Entity entity, float swing, float amount, float age, float yaw, float pitch, float scale) {
        EntityBat bat = (EntityBat)entity;
        this.parts.reset();
        if (bat.func_82235_h()) {
            this.flightStartTicks.remove(bat);
            this.parts.part("head").setYRotation(yaw * ((float)Math.PI / 180));
            this.resting.apply(0.0f, 1.0f);
        } else {
            int startTick = this.flightStartTicks.computeIfAbsent(bat, key -> key.field_70173_aa);
            this.flying.apply(age - (float)startTick, 1.0f);
        }
        this.parts.render(scale);
    }
}

