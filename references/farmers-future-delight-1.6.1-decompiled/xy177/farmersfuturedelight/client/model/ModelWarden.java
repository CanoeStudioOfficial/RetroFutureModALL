/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.math.MathHelper
 */
package xy177.farmersfuturedelight.client.model;

import java.util.EnumMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.model.ModelBase;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import xy177.farmersfuturedelight.client.model.AnimatedEntityModelParts;
import xy177.farmersfuturedelight.common.entity.EntityWarden;

public final class ModelWarden
extends ModelBase {
    private static final float RADIANS = (float)Math.PI / 180;
    private final AnimatedEntityModelParts parts;
    private final AnimatedEntityModelParts.Part body;
    private final AnimatedEntityModelParts.Part head;
    private final AnimatedEntityModelParts.Part leftLeg;
    private final AnimatedEntityModelParts.Part rightLeg;
    private final AnimatedEntityModelParts.Part leftArm;
    private final AnimatedEntityModelParts.Part rightArm;
    private final AnimatedEntityModelParts.Part leftTendril;
    private final AnimatedEntityModelParts.Part rightTendril;
    private final Map<EntityWarden.Action, AnimatedEntityModelParts.Animation> actions = new EnumMap<EntityWarden.Action, AnimatedEntityModelParts.Animation>(EntityWarden.Action.class);

    public ModelWarden() {
        this.field_78089_u = 128;
        this.field_78090_t = 128;
        this.parts = new AnimatedEntityModelParts(this, "warden", "warden");
        this.body = this.parts.part("body");
        this.head = this.parts.part("head");
        this.leftLeg = this.parts.part("left_leg");
        this.rightLeg = this.parts.part("right_leg");
        this.leftArm = this.parts.part("left_arm");
        this.rightArm = this.parts.part("right_arm");
        this.leftTendril = this.parts.part("left_tendril");
        this.rightTendril = this.parts.part("right_tendril");
        this.actions.put(EntityWarden.Action.EMERGING, this.parts.animation("emerge"));
        this.actions.put(EntityWarden.Action.DIGGING, this.parts.animation("dig"));
        this.actions.put(EntityWarden.Action.SNIFFING, this.parts.animation("sniff"));
        this.actions.put(EntityWarden.Action.ROARING, this.parts.animation("roar"));
        this.actions.put(EntityWarden.Action.MELEE, this.parts.animation("attack"));
        this.actions.put(EntityWarden.Action.SONIC, this.parts.animation("sonic_boom"));
    }

    public void func_78088_a(Entity entity, float swing, float amount, float age, float yaw, float pitch, float scale) {
        this.pose((EntityWarden)entity, swing, amount, age, yaw, pitch);
        this.parts.render(scale);
    }

    private void pose(EntityWarden warden, float swing, float amount, float age, float yaw, float pitch) {
        this.parts.reset();
        float phase = swing * 0.8662f;
        float walkWeight = Math.min(0.5f, amount * 3.0f);
        float leanWeight = Math.min(0.35f, walkWeight);
        float walkSin = MathHelper.func_76126_a((float)phase);
        float walkCos = MathHelper.func_76134_b((float)phase);
        float idleSin = MathHelper.func_76126_a((float)(age * 0.1f));
        float idleCos = MathHelper.func_76134_b((float)(age * 0.1f));
        this.head.addRotation(pitch * ((float)Math.PI / 180) - 1.2f * walkSin * leanWeight + 0.06f * idleSin, yaw * ((float)Math.PI / 180), 0.3f * walkSin * walkWeight + 0.06f * idleCos);
        this.body.addRotation(walkCos * leanWeight + 0.025f * idleCos, 0.0f, 0.1f * walkSin * walkWeight + 0.025f * idleSin);
        this.leftLeg.addRotation(walkCos * walkWeight, 0.0f, 0.0f);
        this.rightLeg.addRotation(-walkCos * walkWeight, 0.0f, 0.0f);
        this.leftArm.addRotation(-0.8f * walkCos * walkWeight, 0.0f, 0.0f);
        this.rightArm.addRotation(-0.8f * walkSin * walkWeight, 0.0f, 0.0f);
        float partialTicks = age - (float)warden.field_70173_aa;
        float tendril = warden.getTendrilAnimation(partialTicks) * MathHelper.func_76134_b((float)(age * 2.25f)) * (float)Math.PI * 0.1f;
        this.leftTendril.addRotation(tendril, 0.0f, 0.0f);
        this.rightTendril.addRotation(-tendril, 0.0f, 0.0f);
        AnimatedEntityModelParts.Animation action = this.actions.get((Object)warden.getAction());
        if (action != null) {
            action.apply(warden.getActionAge(partialTicks), 1.0f);
        }
    }

    public void renderGlow(float scale, Set<String> meshes) {
        this.parts.render(scale, meshes);
    }
}

