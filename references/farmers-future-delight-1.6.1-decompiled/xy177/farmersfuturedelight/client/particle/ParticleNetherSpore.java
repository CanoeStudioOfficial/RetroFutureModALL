/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.particle.Particle
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.client.particle;

import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.Particle;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public final class ParticleNetherSpore
extends Particle {
    private static final ResourceLocation TEXTURE = new ResourceLocation("farmers_future_delight", "particle/generic_0");

    private ParticleNetherSpore(World world, double x, double y, double z, double motionX, double motionY, double motionZ, boolean warped) {
        super(world, x, y - 0.125, z, motionX, motionY, motionZ);
        this.field_190017_n = false;
        this.field_70545_g = 0.0f;
        this.field_70544_f *= this.field_187136_p.nextFloat() * 0.6f + 0.6f;
        this.field_70547_e = (int)(16.0 / ((double)this.field_187136_p.nextFloat() * 0.8 + 0.2));
        this.func_187115_a(warped ? 0.001f : 0.01f, warped ? 0.001f : 0.01f);
        this.func_70538_b(warped ? 0.1f : 0.9f, warped ? 0.1f : 0.4f, warped ? 0.3f : 0.5f);
        this.func_187117_a(Minecraft.func_71410_x().func_147117_R().func_110572_b(TEXTURE.toString()));
    }

    public static ParticleNetherSpore create(World world, double x, double y, double z, boolean warped) {
        if (warped) {
            double motionY = (double)world.field_73012_v.nextFloat() * -1.9 * (double)world.field_73012_v.nextFloat() * 0.1;
            return new ParticleNetherSpore(world, x, y, z, 0.0, motionY, 0.0, true);
        }
        return new ParticleNetherSpore(world, x, y, z, world.field_73012_v.nextGaussian() * 1.0E-6, world.field_73012_v.nextGaussian() * 1.0E-4, world.field_73012_v.nextGaussian() * 1.0E-6, false);
    }

    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        if (this.field_70546_d++ >= this.field_70547_e) {
            this.func_187112_i();
            return;
        }
        this.func_187110_a(this.field_187129_i, this.field_187130_j, this.field_187131_k);
    }

    public int func_70537_b() {
        return 1;
    }
}

