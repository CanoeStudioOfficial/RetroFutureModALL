/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.particle.Particle
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.client.particle;

import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.Particle;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.proxy.ClientProxy;

public final class ParticleHoneyDrip
extends Particle {
    private static final ResourceLocation HANG_TEXTURE = ParticleHoneyDrip.id("particle/drip_hang");
    private static final ResourceLocation FALL_TEXTURE = ParticleHoneyDrip.id("particle/drip_fall");
    private static final ResourceLocation LAND_TEXTURE = ParticleHoneyDrip.id("particle/drip_land");
    private Phase phase = Phase.HANG;

    private ParticleHoneyDrip(World world, double x, double y, double z) {
        super(world, x, y, z);
        this.func_187115_a(0.01f, 0.01f);
        this.field_70547_e = 100;
        this.field_70545_g = 1.19999995E-5f;
        this.field_70544_f = 1.0f + this.field_187136_p.nextFloat();
        this.setTexture(HANG_TEXTURE);
        this.func_70538_b(0.622f, 0.508f, 0.082f);
    }

    public static ParticleHoneyDrip create(World world, double x, double y, double z) {
        return new ParticleHoneyDrip(world, x, y, z);
    }

    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        if (this.field_70546_d++ >= this.field_70547_e) {
            if (this.phase == Phase.HANG && ClientProxy.shouldSpawnBeeParticle(this.field_187122_b, this.field_187126_f, this.field_187127_g, this.field_187128_h)) {
                this.phase = Phase.FALL;
                this.field_70546_d = 0;
                this.field_70547_e = (int)(64.0 / (double)(this.field_187136_p.nextFloat() * 0.8f + 0.2f));
                this.field_70545_g = 0.01f;
                this.field_70544_f = 1.0f + this.field_187136_p.nextFloat();
                this.field_187129_i = 0.0;
                this.field_187130_j = 0.0;
                this.field_187131_k = 0.0;
                this.setTexture(FALL_TEXTURE);
                this.func_70538_b(0.582f, 0.448f, 0.082f);
            } else {
                this.func_187112_i();
            }
            return;
        }
        this.field_187130_j -= (double)this.field_70545_g;
        this.func_187110_a(this.field_187129_i, this.field_187130_j, this.field_187131_k);
        if (this.phase == Phase.HANG) {
            this.field_187129_i *= 0.019600000381469727;
            this.field_187130_j *= 0.019600000381469727;
            this.field_187131_k *= 0.019600000381469727;
        } else {
            this.field_187129_i *= (double)0.98f;
            this.field_187130_j *= (double)0.98f;
            this.field_187131_k *= (double)0.98f;
            if (this.phase == Phase.FALL && this.field_187132_l) {
                this.field_187122_b.func_184134_a(this.field_187126_f, this.field_187127_g, this.field_187128_h, FFDSounds.BEEHIVE_DRIP, SoundCategory.BLOCKS, 0.3f + this.field_187136_p.nextFloat() * 0.7f, 1.0f, false);
                if (!ClientProxy.shouldSpawnBeeParticle(this.field_187122_b, this.field_187126_f, this.field_187127_g, this.field_187128_h)) {
                    this.func_187112_i();
                    return;
                }
                this.phase = Phase.LAND;
                this.field_70546_d = 0;
                this.field_70547_e = (int)(128.0 / (double)(this.field_187136_p.nextFloat() * 0.8f + 0.2f));
                this.field_70545_g = 0.0f;
                this.field_70544_f = 1.0f + this.field_187136_p.nextFloat();
                this.field_187129_i = 0.0;
                this.field_187130_j = 0.0;
                this.field_187131_k = 0.0;
                this.setTexture(LAND_TEXTURE);
                this.func_70538_b(0.522f, 0.408f, 0.082f);
            }
        }
    }

    public int func_70537_b() {
        return 1;
    }

    private void setTexture(ResourceLocation texture) {
        this.func_187117_a(Minecraft.func_71410_x().func_147117_R().func_110572_b(texture.toString()));
    }

    private static ResourceLocation id(String path) {
        return new ResourceLocation("farmers_future_delight", path);
    }

    private static enum Phase {
        HANG,
        FALL,
        LAND;

    }
}

