/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.particle.Particle
 *  net.minecraft.client.renderer.BufferBuilder
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.client.particle;

import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;

public final class ParticleSoulFlame
extends Particle {
    private final float flameScale;

    private ParticleSoulFlame(World world, double x, double y, double z) {
        super(world, x, y, z, 0.0, 0.0, 0.0);
        this.field_187129_i *= 0.01;
        this.field_187130_j *= 0.01;
        this.field_187131_k *= 0.01;
        this.field_187126_f += (double)((this.field_187136_p.nextFloat() - this.field_187136_p.nextFloat()) * 0.05f);
        this.field_187127_g += (double)((this.field_187136_p.nextFloat() - this.field_187136_p.nextFloat()) * 0.05f);
        this.field_187128_h += (double)((this.field_187136_p.nextFloat() - this.field_187136_p.nextFloat()) * 0.05f);
        this.flameScale = this.field_70544_f;
        this.field_70547_e = (int)(8.0 / (this.field_187136_p.nextDouble() * 0.8 + 0.2)) + 4;
        this.func_187117_a(Minecraft.func_71410_x().func_147117_R().func_110572_b("farmers_future_delight:particle/soul_fire_flame"));
    }

    public static ParticleSoulFlame create(World world, double x, double y, double z) {
        return new ParticleSoulFlame(world, x, y, z);
    }

    public int func_70537_b() {
        return 1;
    }

    public void func_187110_a(double x, double y, double z) {
        this.func_187108_a(this.func_187116_l().func_72317_d(x, y, z));
        this.func_187118_j();
    }

    public void func_180434_a(BufferBuilder buffer, Entity entity, float partialTicks, float rotationX, float rotationZ, float rotationYZ, float rotationXY, float rotationXZ) {
        float progress = ((float)this.field_70546_d + partialTicks) / (float)this.field_70547_e;
        this.field_70544_f = this.flameScale * (1.0f - progress * progress * 0.5f);
        super.func_180434_a(buffer, entity, partialTicks, rotationX, rotationZ, rotationYZ, rotationXY, rotationXZ);
    }

    public int func_189214_a(float partialTicks) {
        float progress = MathHelper.func_76131_a((float)(((float)this.field_70546_d + partialTicks) / (float)this.field_70547_e), (float)0.0f, (float)1.0f);
        int brightness = super.func_189214_a(partialTicks);
        return Math.min(240, (brightness & 0xFF) + (int)(progress * 240.0f)) | brightness & 0xFF0000;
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
        if (this.field_187132_l) {
            this.field_187129_i *= 0.7;
            this.field_187131_k *= 0.7;
        }
    }
}

