/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumHand
 */
package xy177.farmersfuturedelight.common.entity.ai;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import xy177.farmersfuturedelight.common.entity.EntityPillager;
import xy177.farmersfuturedelight.common.item.ItemCrossbow;

public class EntityAIPillagerCrossbowAttack
extends EntityAIBase {
    private final EntityPillager pillager;
    private final double moveSpeed;
    private final float rangeSquared;
    private CrossbowState state = CrossbowState.UNCHARGED;
    private int attackDelay;
    private int visibilityTicks;
    private int updatePathDelay;

    public EntityAIPillagerCrossbowAttack(EntityPillager pillager, double moveSpeed, float range) {
        this.pillager = pillager;
        this.moveSpeed = moveSpeed;
        this.rangeSquared = range * range;
        this.func_75248_a(3);
    }

    public boolean func_75250_a() {
        EntityLivingBase target = this.pillager.func_70638_az();
        return target != null && target.func_70089_S() && this.holdsCrossbow();
    }

    public boolean func_75253_b() {
        return this.func_75250_a();
    }

    public void func_75249_e() {
        this.state = CrossbowState.UNCHARGED;
        this.visibilityTicks = 0;
        this.attackDelay = 0;
        this.updatePathDelay = 0;
        this.pillager.setChargingCrossbow(false);
    }

    public void func_75251_c() {
        this.pillager.setChargingCrossbow(false);
        this.pillager.func_70624_b(null);
        if (this.pillager.func_184587_cr()) {
            this.pillager.func_184602_cy();
        }
        this.pillager.func_70661_as().func_75499_g();
        this.state = CrossbowState.UNCHARGED;
        this.visibilityTicks = 0;
        this.attackDelay = 0;
        this.updatePathDelay = 0;
    }

    public void func_75246_d() {
        boolean needsToMove;
        EntityLivingBase target = this.pillager.func_70638_az();
        if (target == null) {
            return;
        }
        boolean visible = this.pillager.func_70635_at().func_75522_a((Entity)target);
        if (visible != this.visibilityTicks > 0) {
            this.visibilityTicks = 0;
        }
        this.visibilityTicks += visible ? 1 : -1;
        double distanceSquared = this.pillager.func_70068_e((Entity)target);
        boolean bl = needsToMove = (distanceSquared > (double)this.rangeSquared || this.visibilityTicks < 5) && this.attackDelay == 0;
        if (needsToMove) {
            if (--this.updatePathDelay <= 0) {
                this.pillager.func_70661_as().func_75497_a((Entity)target, this.state == CrossbowState.UNCHARGED ? this.moveSpeed : this.moveSpeed * 0.5);
                this.updatePathDelay = 20 + this.pillager.func_70681_au().nextInt(21);
            }
        } else {
            this.updatePathDelay = 0;
            this.pillager.func_70661_as().func_75499_g();
        }
        this.pillager.func_70671_ap().func_75651_a((Entity)target, 30.0f, 30.0f);
        if (this.state == CrossbowState.UNCHARGED) {
            if (!needsToMove) {
                this.pillager.func_184598_c(this.pillager.func_184614_ca().func_77973_b() instanceof ItemCrossbow ? EnumHand.MAIN_HAND : EnumHand.OFF_HAND);
                this.state = CrossbowState.CHARGING;
                this.pillager.setChargingCrossbow(true);
            }
        } else if (this.state == CrossbowState.CHARGING) {
            if (!this.pillager.func_184587_cr()) {
                this.state = CrossbowState.UNCHARGED;
                this.pillager.setChargingCrossbow(false);
            } else {
                ItemStack weapon = this.pillager.func_184607_cu();
                if (ItemCrossbow.isCharged(weapon)) {
                    this.pillager.func_184597_cx();
                    this.state = CrossbowState.CHARGED;
                    this.attackDelay = 20 + this.pillager.func_70681_au().nextInt(20);
                    this.pillager.setChargingCrossbow(false);
                }
            }
        } else if (this.state == CrossbowState.CHARGED) {
            if (--this.attackDelay == 0) {
                this.state = CrossbowState.READY_TO_ATTACK;
            }
        } else if (visible) {
            this.pillager.fireCrossbow();
            this.state = CrossbowState.UNCHARGED;
        }
    }

    private boolean holdsCrossbow() {
        return this.pillager.func_184614_ca().func_77973_b() instanceof ItemCrossbow || this.pillager.func_184592_cb().func_77973_b() instanceof ItemCrossbow;
    }

    private static enum CrossbowState {
        UNCHARGED,
        CHARGING,
        CHARGED,
        READY_TO_ATTACK;

    }
}

