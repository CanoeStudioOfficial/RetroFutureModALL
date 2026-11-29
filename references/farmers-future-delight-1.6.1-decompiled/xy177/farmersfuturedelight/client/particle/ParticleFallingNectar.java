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

public final class ParticleFallingNectar
extends Particle {
    private static final ResourceLocation TEXTURE = new ResourceLocation("farmers_future_delight", "particle/drip_fall");

    private ParticleFallingNectar(World world, double x, double y, double z) {
        super(world, x, y, z);
        this.func_187115_a(0.01f, 0.01f);
        this.func_70538_b(0.92f, 0.782f, 0.72f);
        this.field_70544_f = 1.0f + this.field_187136_p.nextFloat();
        this.field_70547_e = (int)(16.0 / (double)(this.field_187136_p.nextFloat() * 0.8f + 0.2f));
        this.field_70545_g = 0.007f;
        this.func_187117_a(Minecraft.func_71410_x().func_147117_R().func_110572_b(TEXTURE.toString()));
    }

    public static ParticleFallingNectar create(World world, double x, double y, double z) {
        return new ParticleFallingNectar(world, x, y, z);
    }

    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        if (this.field_70546_d++ >= this.field_70547_e) {
            this.func_187112_i();
            return;
        }
        this.field_187130_j -= (double)this.field_70545_g;
        this.func_187110_a(this.field_187129_i, this.field_187130_j, this.field_187131_k);
        if (this.field_187132_l) {
            this.func_187112_i();
            return;
        }
        this.field_187129_i *= (double)0.98f;
        this.field_187130_j *= (double)0.98f;
        this.field_187131_k *= (double)0.98f;
    }

    public int func_70537_b() {
        return 1;
    }
}

