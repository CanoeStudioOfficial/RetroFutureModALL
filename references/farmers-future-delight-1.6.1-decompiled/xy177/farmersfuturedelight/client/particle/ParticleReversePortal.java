/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.particle.Particle
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.client.particle;

import net.minecraft.client.particle.Particle;
import net.minecraft.world.World;

public final class ParticleReversePortal
extends Particle {
    private final float initialScale;

    public ParticleReversePortal(World world, double x, double y, double z, double speed) {
        super(world, x, y, z);
        this.field_187130_j = speed;
        this.initialScale = this.field_70544_f = (this.field_187136_p.nextFloat() * 0.5f + 0.2f) * 1.5f;
        float tint = this.field_187136_p.nextFloat() * 0.6f + 0.4f;
        this.func_70538_b(tint * 0.9f, tint * 0.3f, tint);
        this.field_70547_e = 60 + this.field_187136_p.nextInt(2);
        this.func_70536_a(this.field_187136_p.nextInt(8));
        this.field_190017_n = false;
    }

    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        if (this.field_70546_d++ >= this.field_70547_e) {
            this.func_187112_i();
            return;
        }
        float elapsed = (float)this.field_70546_d / (float)this.field_70547_e;
        this.func_187110_a(0.0, this.field_187130_j * (double)elapsed, 0.0);
        this.field_70544_f = this.initialScale * (1.0f - elapsed / 1.5f);
    }

    public int func_189214_a(float partialTicks) {
        int original = super.func_189214_a(partialTicks);
        float elapsed = ((float)this.field_70546_d + partialTicks) / (float)this.field_70547_e;
        elapsed *= elapsed;
        elapsed *= elapsed;
        return original & 0xFF | Math.min(240, (original >> 16 & 0xFF) + (int)(elapsed * 240.0f)) << 16;
    }
}

