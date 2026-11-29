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

public final class ParticleNetherAsh
extends Particle {
    private static final ResourceLocation TEXTURE = new ResourceLocation("farmers_future_delight", "particle/generic_0");
    private final float initialScale;

    private ParticleNetherAsh(World world, double x, double y, double z, boolean white) {
        super(world, x, y, z, 0.0, 0.0, 0.0);
        this.field_187129_i *= 0.1;
        this.field_187130_j *= -0.1;
        this.field_187131_k *= 0.1;
        if (white) {
            this.field_187129_i += (double)world.field_73012_v.nextFloat() * -1.9 * (double)world.field_73012_v.nextFloat() * 0.1;
            this.field_187130_j += (double)world.field_73012_v.nextFloat() * -0.5 * (double)world.field_73012_v.nextFloat() * 0.5;
            this.field_187131_k += (double)world.field_73012_v.nextFloat() * -1.9 * (double)world.field_73012_v.nextFloat() * 0.1;
        }
        float shade = this.field_187136_p.nextFloat() * (white ? 0.0f : 0.5f);
        this.func_70538_b(white ? 0.7294118f : shade, white ? 0.69411767f : shade, white ? 0.7607843f : shade);
        this.field_70544_f *= 0.75f;
        this.initialScale = this.field_70544_f;
        this.field_70547_e = Math.max(1, (int)(20.0 / ((double)this.field_187136_p.nextFloat() * 0.8 + 0.2)));
        this.field_70545_g = white ? 0.0125f : 0.1f;
        this.field_190017_n = false;
        this.func_187117_a(Minecraft.func_71410_x().func_147117_R().func_110572_b(TEXTURE.toString()));
    }

    public static ParticleNetherAsh create(World world, double x, double y, double z, boolean white) {
        return new ParticleNetherAsh(world, x, y, z, white);
    }

    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        if (this.field_70546_d++ >= this.field_70547_e) {
            this.func_187112_i();
            return;
        }
        this.field_187130_j -= 0.04 * (double)this.field_70545_g;
        this.func_187110_a(this.field_187129_i, this.field_187130_j, this.field_187131_k);
        this.field_187129_i *= 0.96;
        this.field_187130_j *= 0.96;
        this.field_187131_k *= 0.96;
        this.field_70544_f = this.initialScale * Math.min(1.0f, (float)this.field_70546_d * 32.0f / (float)this.field_70547_e);
    }

    public int func_70537_b() {
        return 1;
    }
}

