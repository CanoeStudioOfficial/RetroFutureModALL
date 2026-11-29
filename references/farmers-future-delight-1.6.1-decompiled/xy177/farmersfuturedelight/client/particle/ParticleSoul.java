/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.particle.Particle
 *  net.minecraft.entity.EntityLivingBase
 */
package xy177.farmersfuturedelight.client.particle;

import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.Particle;
import net.minecraft.entity.EntityLivingBase;

public final class ParticleSoul
extends Particle {
    public ParticleSoul(EntityLivingBase entity) {
        super(entity.field_70170_p, entity.field_70165_t + (entity.func_70681_au().nextDouble() - 0.5) * (double)entity.field_70130_N, entity.field_70163_u + 0.1, entity.field_70161_v + (entity.func_70681_au().nextDouble() - 0.5) * (double)entity.field_70130_N, -entity.field_70159_w * 0.2, 0.1, -entity.field_70179_y * 0.2);
        this.field_187129_i = -entity.field_70159_w * 0.2;
        this.field_187130_j = 0.1;
        this.field_187131_k = -entity.field_70179_y * 0.2;
        this.field_70544_f *= 1.5f;
        this.field_70547_e = 20 + this.field_187136_p.nextInt(13);
        this.setFrame();
    }

    private void setFrame() {
        int frame = Math.min(10, this.field_70546_d * 11 / this.field_70547_e);
        this.func_187117_a(Minecraft.func_71410_x().func_147117_R().func_110572_b("farmers_future_delight:particle/soul_" + frame));
    }

    public int func_70537_b() {
        return 1;
    }

    public int func_189214_a(float partialTicks) {
        return 240;
    }

    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        if (this.field_70546_d++ >= this.field_70547_e) {
            this.func_187112_i();
        }
        this.func_187110_a(this.field_187129_i, this.field_187130_j, this.field_187131_k);
        this.field_187129_i *= 0.96;
        this.field_187130_j *= 0.96;
        this.field_187131_k *= 0.96;
        this.setFrame();
    }
}

