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

public final class ParticleCryingObsidian
extends Particle {
    private static final int HANGING = 0;
    private static final int FALLING = 1;
    private static final int LANDED = 2;
    private final int stage;

    private ParticleCryingObsidian(World world, double x, double y, double z, int stage) {
        super(world, x, y, z);
        this.stage = stage;
        this.func_187115_a(0.01f, 0.01f);
        float f = stage == 0 ? 1.2E-5f : (this.field_70545_g = stage == 1 ? 0.01f : 0.06f);
        this.field_70547_e = stage == 0 ? 100 : (int)((stage == 1 ? 64.0 : 28.0) / ((double)this.field_187136_p.nextFloat() * 0.8 + 0.2));
        this.field_70544_f = (this.field_187136_p.nextFloat() * 0.5f + 0.5f) * 2.0f;
        this.field_187129_i = 0.0;
        this.field_187130_j = 0.0;
        this.field_187131_k = 0.0;
        this.func_70538_b(0.51171875f, 0.03125f, 0.890625f);
        ResourceLocation texture = new ResourceLocation("farmers_future_delight", "particle/" + (stage == 0 ? "drip_hang" : (stage == 1 ? "drip_fall" : "drip_land")));
        this.func_187117_a(Minecraft.func_71410_x().func_147117_R().func_110572_b(texture.toString()));
    }

    public static ParticleCryingObsidian create(World world, double x, double y, double z) {
        return new ParticleCryingObsidian(world, x, y, z, 0);
    }

    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        if (this.field_70546_d++ >= this.field_70547_e) {
            this.func_187112_i();
            if (this.stage == 0) {
                this.spawnNextStage(1);
            }
            return;
        }
        this.field_187130_j -= (double)this.field_70545_g;
        this.func_187110_a(this.field_187129_i, this.field_187130_j, this.field_187131_k);
        if (this.stage == 1 && this.field_187132_l) {
            this.func_187112_i();
            this.spawnNextStage(2);
            return;
        }
        if (this.stage == 0) {
            this.field_187129_i *= 0.02;
            this.field_187130_j *= 0.02;
            this.field_187131_k *= 0.02;
        }
        this.field_187129_i *= 0.98;
        this.field_187130_j *= 0.98;
        this.field_187131_k *= 0.98;
    }

    private void spawnNextStage(int nextStage) {
        Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)new ParticleCryingObsidian(this.field_187122_b, this.field_187126_f, this.field_187127_g, this.field_187128_h, nextStage));
    }

    public int func_189214_a(float partialTicks) {
        return super.func_189214_a(partialTicks) & 0xFFFF0000 | 0xF0;
    }

    public int func_70537_b() {
        return 1;
    }
}

