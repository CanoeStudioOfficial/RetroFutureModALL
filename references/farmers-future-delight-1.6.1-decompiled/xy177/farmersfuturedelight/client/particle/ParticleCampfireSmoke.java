/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.particle.Particle
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.client.particle;

import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.Particle;
import net.minecraft.world.World;

public final class ParticleCampfireSmoke
extends Particle {
    private ParticleCampfireSmoke(World world, double x, double y, double z, boolean signalFire) {
        super(world, x, y, z);
        this.func_187115_a(0.25f, 0.25f);
        this.field_70544_f *= 3.0f;
        this.field_70547_e = (signalFire ? 280 : 80) + this.field_187136_p.nextInt(50);
        this.field_82339_as = signalFire ? 0.95f : 0.9f;
        this.field_187129_i = 0.0;
        this.field_187130_j = 0.07 + (double)(this.field_187136_p.nextFloat() / 500.0f);
        this.field_187131_k = 0.0;
        this.func_187117_a(Minecraft.func_71410_x().func_147117_R().func_110572_b("farmers_future_delight:particle/big_smoke_" + this.field_187136_p.nextInt(12)));
    }

    public static ParticleCampfireSmoke create(World world, double x, double y, double z, boolean signalFire) {
        return new ParticleCampfireSmoke(world, x, y, z, signalFire);
    }

    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        if (this.field_70546_d++ >= this.field_70547_e || this.field_82339_as <= 0.0f) {
            this.func_187112_i();
            return;
        }
        this.field_187129_i += (double)(this.field_187136_p.nextFloat() / 5000.0f * (float)(this.field_187136_p.nextBoolean() ? 1 : -1));
        this.field_187131_k += (double)(this.field_187136_p.nextFloat() / 5000.0f * (float)(this.field_187136_p.nextBoolean() ? 1 : -1));
        this.field_187130_j -= (double)3.0E-6f;
        this.func_187110_a(this.field_187129_i, this.field_187130_j, this.field_187131_k);
        if (this.field_70546_d >= this.field_70547_e - 60 && this.field_82339_as > 0.01f) {
            this.field_82339_as -= 0.015f;
        }
    }

    public int func_70537_b() {
        return 1;
    }
}

