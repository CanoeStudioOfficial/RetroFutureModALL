/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.WorldClient
 *  net.minecraft.client.particle.Particle
 *  net.minecraft.client.renderer.texture.TextureMap
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Axis
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.client.particle;

import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.client.particle.ParticleSculkShriek;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public final class ParticleSculk
extends Particle {
    private final Kind kind;

    private ParticleSculk(World world, Kind kind, double x, double y, double z, double dx, double dy, double dz, float angle) {
        super(world, x, y, z, dx, dy, dz);
        this.kind = kind;
        if (kind == Kind.SONIC) {
            this.field_190017_n = false;
            this.field_187131_k = 0.0;
            this.field_187130_j = 0.0;
            this.field_187129_i = 0.0;
            this.field_70547_e = 16;
            this.field_70544_f = 15.0f;
        } else if (kind == Kind.SOUL) {
            this.field_187129_i = this.field_187129_i * 0.01 + dx;
            this.field_187130_j = this.field_187130_j * 0.01 + dy;
            this.field_187131_k = this.field_187131_k * 0.01 + dz;
            this.func_187109_b(x + (double)((this.field_187136_p.nextFloat() - this.field_187136_p.nextFloat()) * 0.05f), y + (double)((this.field_187136_p.nextFloat() - this.field_187136_p.nextFloat()) * 0.05f), z + (double)((this.field_187136_p.nextFloat() - this.field_187136_p.nextFloat()) * 0.05f));
            this.field_70547_e = (int)(8.0 / ((double)this.field_187136_p.nextFloat() * 0.8 + 0.2)) + 4;
        } else {
            this.field_190017_n = false;
            this.field_187129_i = dx;
            this.field_187130_j = dy;
            this.field_187131_k = dz;
            int n = this.field_70547_e = kind == Kind.POP ? this.field_187136_p.nextInt(4) + 6 : this.field_187136_p.nextInt(12) + 8;
        }
        if (kind == Kind.SOUL || kind == Kind.CHARGE) {
            this.field_70544_f *= 1.5f;
        }
        this.field_190014_F = this.field_190015_G = angle;
        this.frame();
    }

    public static void stitchSprites(TextureMap map) {
        map.func_174942_a(ParticleSculkShriek.SPRITE);
        for (Kind kind : Kind.values()) {
            for (ResourceLocation sprite : kind.sprites) {
                map.func_174942_a(sprite);
            }
        }
    }

    public static void spawn(Minecraft client, BlockPos pos, int effect) {
        WorldClient world = client.field_71441_e;
        Random random = world.field_73012_v;
        double x = (double)pos.func_177958_n() + 0.5;
        double y = (double)pos.func_177956_o() + 0.5;
        double z = (double)pos.func_177952_p() + 0.5;
        if (effect == -2) {
            for (int index = 0; index < 10; ++index) {
                if (!ParticleSculk.showParticle(client, x, y, z)) continue;
                client.field_71452_i.func_78873_a((Particle)new ParticleSculkShriek((World)world, x, y, z, index * 5));
            }
            return;
        }
        if (effect == -1) {
            for (int index = 0; index < 2; ++index) {
                ParticleSculk.add(client, Kind.SOUL, x + random.nextGaussian() * 0.2, y + 0.65, z + random.nextGaussian() * 0.2, 0.0, 0.0, 0.0, 0.0f);
            }
            return;
        }
        if (effect == 0) {
            world.func_184134_a(x, y, z, FFDSounds.SCULK_CHARGE, SoundCategory.BLOCKS, 1.0f, 1.0f, false);
            boolean solid = world.func_180495_p(pos).func_185917_h();
            int count = solid ? 40 : 20;
            double width = solid ? 0.45 : 0.25;
            for (int index = 0; index < count; ++index) {
                double dx = (double)random.nextFloat() * 2.0 - 1.0;
                double dy = (double)random.nextFloat() * 2.0 - 1.0;
                double dz = (double)random.nextFloat() * 2.0 - 1.0;
                ParticleSculk.add(client, Kind.POP, x + dx * width, y + dy * width, z + dz * width, dx * 0.07, dy * 0.07, dz * 0.07, 0.0f);
            }
            return;
        }
        int count = effect >> 6;
        int faces = effect & 0x3F;
        if (random.nextFloat() < 0.3f + (float)count * 0.1f) {
            float volume = 0.15f + 0.02f * (float)count * (float)count * random.nextFloat();
            float pitch = 0.4f + 0.3f * (float)count * random.nextFloat();
            world.func_184134_a(x, y, z, FFDSounds.SCULK_CHARGE, SoundCategory.BLOCKS, volume, pitch, false);
        }
        for (EnumFacing face : EnumFacing.field_82609_l) {
            if (faces != 0 && (faces & 1 << face.func_176745_a()) == 0) continue;
            double offset = faces != 0 ? 0.35 : (face.func_176740_k() == EnumFacing.Axis.Y ? 0.65 : 0.57);
            float angle = face == (faces == 0 ? EnumFacing.DOWN : EnumFacing.UP) ? (float)Math.PI : 0.0f;
            int repetitions = random.nextInt(count + 1);
            for (int index = 0; index < repetitions; ++index) {
                ParticleSculk.add(client, Kind.CHARGE, x + ParticleSculk.axis(random, face.func_82601_c(), offset), y + ParticleSculk.axis(random, face.func_96559_d(), offset), z + ParticleSculk.axis(random, face.func_82599_e(), offset), ParticleSculk.speed(random), ParticleSculk.speed(random), ParticleSculk.speed(random), angle);
            }
        }
    }

    public static void spawnSonicBoom(Minecraft client, Vec3d origin, Vec3d direction) {
        int count = MathHelper.func_76128_c((double)direction.func_72433_c()) + 7;
        Vec3d step = direction.func_72432_b();
        for (int offset = 1; offset < count; ++offset) {
            Vec3d point = origin.func_178787_e(step.func_186678_a((double)offset));
            ParticleSculk.add(client, Kind.SONIC, point.field_72450_a, point.field_72448_b, point.field_72449_c, 0.0, 0.0, 0.0, 0.0f);
        }
    }

    private static double axis(Random random, int direction, double offset) {
        return direction == 0 ? random.nextDouble() - 0.5 : (double)direction * offset;
    }

    private static double speed(Random random) {
        return random.nextDouble() * 0.01 - 0.005;
    }

    private static void add(Minecraft client, Kind kind, double x, double y, double z, double dx, double dy, double dz, float angle) {
        if (ParticleSculk.showParticle(client, x, y, z)) {
            client.field_71452_i.func_78873_a((Particle)new ParticleSculk((World)client.field_71441_e, kind, x, y, z, dx, dy, dz, angle));
        }
    }

    private static boolean showParticle(Minecraft client, double x, double y, double z) {
        int setting = client.field_71474_y.field_74362_aa;
        return setting < 2 && (setting == 0 || client.field_71441_e.field_73012_v.nextInt(3) != 0) && client.func_175606_aa() != null && client.func_175606_aa().func_70092_e(x, y, z) <= 1024.0;
    }

    private void frame() {
        int index = Math.min(this.kind.sprites.length - 1, this.field_70546_d * (this.kind.sprites.length - 1) / this.field_70547_e);
        this.func_187117_a(Minecraft.func_71410_x().func_147117_R().func_110572_b(this.kind.sprites[index].toString()));
    }

    public int func_70537_b() {
        return 1;
    }

    public int func_189214_a(float partialTicks) {
        if (this.kind == Kind.SONIC) {
            return 0xF000F0;
        }
        return super.func_189214_a(partialTicks) & 0xFFFF0000 | 0xF0;
    }

    public void func_189213_a() {
        super.func_189213_a();
        if (this.func_187113_k()) {
            this.frame();
        }
    }

    private static enum Kind {
        SOUL("sculk_soul", 11),
        CHARGE("sculk_charge", 7),
        POP("sculk_charge_pop", 4),
        SONIC("sonic_boom", 16);

        private final ResourceLocation[] sprites;

        private Kind(String name, int count) {
            this.sprites = new ResourceLocation[count];
            for (int index = 0; index < count; ++index) {
                this.sprites[index] = new ResourceLocation("farmers_future_delight", "particle/" + name + "_" + index);
            }
        }
    }
}

