/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.particle.Particle
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.client.particle;

import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.Particle;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public final class ParticleDripstone
extends Particle {
    private static final ResourceLocation HANG_TEXTURE = ParticleDripstone.id("particle/drip_hang");
    private static final ResourceLocation FALL_TEXTURE = ParticleDripstone.id("particle/drip_fall");
    private static final ResourceLocation LAND_TEXTURE = ParticleDripstone.id("particle/drip_land");
    private final boolean lava;
    private Phase phase = Phase.HANG;

    private ParticleDripstone(World world, double x, double y, double z, boolean lava) {
        super(world, x, y, z);
        this.lava = lava;
        this.func_187115_a(0.01f, 0.01f);
        this.field_70547_e = 40;
        this.field_70545_g = 0.0011999999f;
        this.setTexture(HANG_TEXTURE);
        this.updateColor();
    }

    public static ParticleDripstone create(World world, double x, double y, double z, boolean lava) {
        return new ParticleDripstone(world, x, y, z, lava);
    }

    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        this.updateColor();
        if (this.field_70546_d++ >= this.field_70547_e) {
            if (this.phase == Phase.HANG) {
                this.phase = Phase.FALL;
                this.resetPhase((int)(64.0 / (double)(this.field_187136_p.nextFloat() * 0.8f + 0.2f)), FALL_TEXTURE);
                this.field_70545_g = 0.06f;
            } else {
                this.func_187112_i();
            }
            return;
        }
        this.field_187130_j -= (double)this.field_70545_g;
        this.func_187110_a(this.field_187129_i, this.field_187130_j, this.field_187131_k);
        if (this.phase == Phase.HANG) {
            this.field_187129_i *= 0.0196;
            this.field_187130_j *= 0.0196;
            this.field_187131_k *= 0.0196;
        } else {
            this.field_187129_i *= 0.98;
            this.field_187130_j *= 0.98;
            this.field_187131_k *= 0.98;
            if (this.phase == Phase.FALL && this.field_187132_l) {
                this.land();
            }
        }
    }

    private void land() {
        this.field_187122_b.func_184134_a(this.field_187126_f, this.field_187127_g, this.field_187128_h, this.lava ? FFDSounds.POINTED_DRIPSTONE_DRIP_LAVA : FFDSounds.POINTED_DRIPSTONE_DRIP_WATER, SoundCategory.BLOCKS, 0.3f + this.field_187136_p.nextFloat() * 0.7f, 1.0f, false);
        if (!this.lava) {
            this.field_187122_b.func_175688_a(EnumParticleTypes.WATER_SPLASH, this.field_187126_f, this.field_187127_g, this.field_187128_h, 0.0, 0.0, 0.0, new int[0]);
            this.func_187112_i();
            return;
        }
        this.phase = Phase.LAND;
        this.resetPhase((int)(16.0 / (double)(this.field_187136_p.nextFloat() * 0.8f + 0.2f)), LAND_TEXTURE);
        this.field_187129_i = 0.0;
        this.field_187130_j = 0.0;
        this.field_187131_k = 0.0;
        this.field_70545_g = 0.06f;
    }

    private void resetPhase(int maxAge, ResourceLocation texture) {
        this.field_70546_d = 0;
        this.field_70547_e = maxAge;
        this.field_70544_f = (this.field_187136_p.nextFloat() * 0.5f + 0.5f) * 2.0f;
        this.setTexture(texture);
    }

    private void updateColor() {
        if (!this.lava) {
            this.func_70538_b(0.2f, 0.3f, 1.0f);
            return;
        }
        if (this.phase == Phase.HANG) {
            this.func_70538_b(1.0f, 16.0f / (40.0f - (float)this.field_70547_e + (float)this.field_70546_d + 16.0f), 4.0f / (40.0f - (float)this.field_70547_e + (float)this.field_70546_d + 8.0f));
        } else {
            this.func_70538_b(1.0f, 0.2857143f, 0.083333336f);
        }
    }

    private void setTexture(ResourceLocation texture) {
        this.func_187117_a(Minecraft.func_71410_x().func_147117_R().func_110572_b(texture.toString()));
    }

    public int func_70537_b() {
        return 1;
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

