/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.particle.Particle
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.client.particle;

import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.Particle;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;

public class ParticleGlowSquid
extends Particle {
    private static final ResourceLocation GLOW_TEXTURE = ParticleGlowSquid.id("particle/glow");
    private static final ResourceLocation[] INK_TEXTURES = new ResourceLocation[]{ParticleGlowSquid.id("particle/generic_7"), ParticleGlowSquid.id("particle/generic_6"), ParticleGlowSquid.id("particle/generic_5"), ParticleGlowSquid.id("particle/generic_4"), ParticleGlowSquid.id("particle/generic_3"), ParticleGlowSquid.id("particle/generic_2"), ParticleGlowSquid.id("particle/generic_1"), ParticleGlowSquid.id("particle/generic_0")};
    private final boolean ink;
    private final boolean glowInk;

    private ParticleGlowSquid(World world, double x, double y, double z, double motionX, double motionY, double motionZ, boolean ink, boolean glowInk) {
        super(world, x, y, z, motionX, motionY, motionZ);
        this.ink = ink;
        this.glowInk = glowInk;
        this.field_190017_n = false;
        this.field_70545_g = 0.0f;
        if (ink) {
            this.field_187129_i = motionX;
            this.field_187130_j = motionY;
            this.field_187131_k = motionZ;
            this.field_70544_f = 5.0f;
            this.field_70547_e = (int)(6.0f / (this.field_187136_p.nextFloat() * 0.8f + 0.2f));
            this.func_70538_b(glowInk ? 0.2f : 0.0f, glowInk ? 0.8f : 0.0f, glowInk ? 0.6f : 0.0f);
            this.setTexture(INK_TEXTURES[0]);
        } else {
            this.field_187129_i *= 0.1;
            this.field_187130_j *= 0.2;
            this.field_187131_k *= 0.1;
            this.field_70544_f *= 0.75f;
            this.field_70547_e = (int)(8.0 / (this.field_187136_p.nextDouble() * 0.8 + 0.2));
            if (this.field_187136_p.nextBoolean()) {
                this.func_70538_b(0.6f, 1.0f, 0.8f);
            } else {
                this.func_70538_b(0.08f, 0.4f, 0.4f);
            }
            this.setTexture(GLOW_TEXTURE);
        }
    }

    public static ParticleGlowSquid ambient(World world, double x, double y, double z) {
        return new ParticleGlowSquid(world, x, y, z, 0.5 - world.field_73012_v.nextDouble(), 0.0, 0.5 - world.field_73012_v.nextDouble(), false, true);
    }

    public static ParticleGlowSquid ink(World world, double x, double y, double z, double motionX, double motionY, double motionZ) {
        return new ParticleGlowSquid(world, x, y, z, motionX, motionY, motionZ, true, true);
    }

    public static ParticleGlowSquid normalInk(World world, double x, double y, double z, double motionX, double motionY, double motionZ) {
        return new ParticleGlowSquid(world, x, y, z, motionX, motionY, motionZ, true, false);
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
        if (!this.ink && this.field_187127_g == this.field_187124_d) {
            this.field_187129_i *= 1.1;
            this.field_187131_k *= 1.1;
        }
        double friction = this.ink ? (double)0.92f : 0.96;
        this.field_187129_i *= friction;
        this.field_187130_j *= friction;
        this.field_187131_k *= friction;
        if (!this.ink && this.field_187132_l) {
            this.field_187129_i *= 0.7;
            this.field_187131_k *= 0.7;
        }
        if (this.ink) {
            int frame = Math.min(INK_TEXTURES.length - 1, this.field_70546_d * (INK_TEXTURES.length - 1) / Math.max(1, this.field_70547_e));
            this.setTexture(INK_TEXTURES[frame]);
            if (this.field_70546_d > this.field_70547_e / 2) {
                this.field_82339_as = 1.0f - (float)(this.field_70546_d - this.field_70547_e / 2) / (float)this.field_70547_e;
            }
            if (this.field_187122_b.func_175623_d(new BlockPos(this.field_187126_f, this.field_187127_g, this.field_187128_h))) {
                this.field_187130_j -= (double)0.0074f;
            }
        }
    }

    public int func_70537_b() {
        return 1;
    }

    public int func_189214_a(float partialTick) {
        if (this.ink && this.glowInk) {
            return 0xF000F0;
        }
        float progress = MathHelper.func_76131_a((float)(((float)this.field_70546_d + partialTick) / (float)Math.max(1, this.field_70547_e)), (float)0.0f, (float)1.0f);
        int brightness = super.func_189214_a(partialTick);
        int block = brightness & 0xFF;
        int sky = brightness >> 16 & 0xFF;
        block = Math.min(240, block + (int)(progress * 240.0f));
        return block | sky << 16;
    }

    private void setTexture(ResourceLocation texture) {
        this.func_187117_a(Minecraft.func_71410_x().func_147117_R().func_110572_b(texture.toString()));
    }

    private static ResourceLocation id(String path) {
        return new ResourceLocation("farmers_future_delight", path);
    }
}

