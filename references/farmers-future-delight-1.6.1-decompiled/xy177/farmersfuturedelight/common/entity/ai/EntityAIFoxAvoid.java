/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityCreature
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.RandomPositionGenerator
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.pathfinding.Path
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.Vec3d
 */
package xy177.farmersfuturedelight.common.entity.ai;

import java.util.List;
import java.util.function.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.RandomPositionGenerator;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.pathfinding.Path;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.Vec3d;
import xy177.farmersfuturedelight.common.entity.EntityFox;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class EntityAIFoxAvoid
extends EntityAIBase {
    private final EntityFox fox;
    private final Class<? extends EntityLivingBase> targetClass;
    private final double distance;
    private final double farSpeed;
    private final double nearSpeed;
    private final Predicate<EntityLivingBase> targetFilter;
    private EntityLivingBase target;
    private Path path;

    public EntityAIFoxAvoid(EntityFox fox, Class<? extends EntityLivingBase> targetClass, double distance, double farSpeed, double nearSpeed, Predicate<EntityLivingBase> targetFilter) {
        this.fox = fox;
        this.targetClass = targetClass;
        this.distance = distance;
        this.farSpeed = farSpeed;
        this.nearSpeed = nearSpeed;
        this.targetFilter = targetFilter;
        this.func_75248_a(1);
    }

    public boolean func_75250_a() {
        if (this.fox.isDefending() || this.fox.isSleeping()) {
            return false;
        }
        this.target = null;
        double nearestDistance = this.distance * this.distance;
        AxisAlignedBB bounds = this.fox.func_174813_aQ().func_72314_b(this.distance, 6.0, this.distance);
        List candidates = this.fox.field_70170_p.func_72872_a(this.targetClass, bounds);
        for (EntityLivingBase candidate : candidates) {
            double candidateDistance = this.fox.func_70068_e((Entity)candidate);
            if (!candidate.func_70089_S() || candidateDistance > nearestDistance || !this.fox.func_70635_at().func_75522_a((Entity)candidate) || !this.targetFilter.test(candidate)) continue;
            this.target = candidate;
            nearestDistance = candidateDistance;
        }
        if (this.target == null) {
            return false;
        }
        Vec3d away = RandomPositionGenerator.func_75461_b((EntityCreature)this.fox, (int)16, (int)7, (Vec3d)new Vec3d(this.target.field_70165_t, this.target.field_70163_u, this.target.field_70161_v));
        if (away == null || this.target.func_70092_e(away.field_72450_a, away.field_72448_b, away.field_72449_c) < this.target.func_70068_e((Entity)this.fox)) {
            return false;
        }
        this.path = this.fox.func_70661_as().func_75488_a(away.field_72450_a, away.field_72448_b, away.field_72449_c);
        return this.path != null;
    }

    public boolean func_75253_b() {
        return this.target != null && !this.fox.isDefending() && this.target.func_70089_S() && !this.fox.func_70661_as().func_75500_f() && this.fox.func_70068_e((Entity)this.target) < this.distance * this.distance * 2.0 && this.targetFilter.test(this.target);
    }

    public void func_75249_e() {
        this.fox.setSleeping(false);
        this.fox.setSitting(false);
        this.fox.func_70661_as().func_75484_a(this.path, this.farSpeed);
        if (this.targetClass == EntityPlayer.class) {
            this.fox.playFoxSound(FFDSounds.FOX_SCREECH);
        }
    }

    public void func_75246_d() {
        this.fox.func_70661_as().func_75489_a(this.fox.func_70068_e((Entity)this.target) < 49.0 ? this.nearSpeed : this.farSpeed);
    }

    public void func_75251_c() {
        this.target = null;
        this.path = null;
    }
}

