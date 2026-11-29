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

public final class ParticleComposter
extends Particle {
    private static final ResourceLocation TEXTURE = new ResourceLocation("farmers_future_delight", "particle/glint");

    private ParticleComposter(World world, double x, double y, double z, double motionX, double motionY, double motionZ) {
        super(world, x, y, z, motionX, motionY, motionZ);
        this.func_187115_a(0.02f, 0.02f);
        this.field_187129_i *= 0.02;
        this.field_187130_j *= 0.02;
        this.field_187131_k *= 0.02;
        this.field_70544_f *= this.field_187136_p.nextFloat() * 0.6f + 0.5f;
        this.field_70547_e = 3 + this.field_187136_p.nextInt(5);
        this.func_70538_b(1.0f, 1.0f, 1.0f);
        this.func_187117_a(Minecraft.func_71410_x().func_147117_R().func_110572_b(TEXTURE.toString()));
    }

    public static ParticleComposter create(World world, double x, double y, double z, double motionX, double motionY, double motionZ) {
        return new ParticleComposter(world, x, y, z, motionX, motionY, motionZ);
    }

    public void func_187110_a(double x, double y, double z) {
        this.func_187108_a(this.func_187116_l().func_72317_d(x, y, z));
        this.func_187118_j();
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
        this.field_187129_i *= 0.99;
        this.field_187130_j *= 0.99;
        this.field_187131_k *= 0.99;
    }

    public int func_70537_b() {
        return 1;
    }
}

