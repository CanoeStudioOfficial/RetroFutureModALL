/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.ai.EntityAIBase
 */
package xy177.farmersfuturedelight.common.entity.ai;

import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import xy177.farmersfuturedelight.common.entity.EntityFox;

public class EntityAIFoxPounce
extends EntityAIBase {
    private final EntityFox fox;
    @Nullable
    private EntityLivingBase target;
    private int ticks;
    private boolean launched;

    public EntityAIFoxPounce(EntityFox fox) {
        this.fox = fox;
        this.func_75248_a(5);
    }

    public boolean func_75250_a() {
        this.target = this.fox.func_70638_az();
        return this.target != null && this.target.func_70089_S() && this.fox.field_70122_E && !this.fox.func_70090_H() && this.fox.func_70068_e((Entity)this.target) > 4.0 && this.fox.func_70068_e((Entity)this.target) < 144.0 && this.fox.func_70681_au().nextInt(10) == 0;
    }

    public boolean func_75253_b() {
        return this.target != null && this.target.func_70089_S() && this.fox.func_70638_az() == this.target && this.ticks < 40 && (!this.launched || !this.fox.field_70122_E);
    }

    public void func_75249_e() {
        this.ticks = 0;
        this.launched = false;
        this.fox.setSleeping(false);
        this.fox.setSitting(false);
        this.fox.setCrouching(true);
        this.fox.setInterested(true);
        this.fox.func_70661_as().func_75499_g();
    }

    public void func_75246_d() {
        if (this.target == null) {
            return;
        }
        ++this.ticks;
        this.fox.func_70671_ap().func_75651_a((Entity)this.target, 30.0f, 30.0f);
        if (this.launched && this.fox.func_70068_e((Entity)this.target) <= 4.0) {
            this.fox.func_70652_k((Entity)this.target);
        }
        if (!this.launched && (this.ticks >= 20 || this.fox.func_70068_e((Entity)this.target) < 9.0)) {
            double x = this.target.field_70165_t - this.fox.field_70165_t;
            double z = this.target.field_70161_v - this.fox.field_70161_v;
            double length = Math.sqrt(x * x + z * z);
            if (length > 1.0E-5) {
                this.fox.field_70159_w = x / length * 0.8;
                this.fox.field_70179_y = z / length * 0.8;
                this.fox.field_70181_x = 0.9;
                this.fox.field_70133_I = true;
                this.fox.setPouncing(true);
                this.launched = true;
            }
        } else if (this.launched && this.fox.field_70122_E) {
            this.func_75251_c();
        }
    }

    public void func_75251_c() {
        this.fox.setPouncing(false);
        this.fox.setCrouching(false);
        this.fox.setInterested(false);
        this.target = null;
        this.ticks = 0;
        this.launched = false;
    }
}

