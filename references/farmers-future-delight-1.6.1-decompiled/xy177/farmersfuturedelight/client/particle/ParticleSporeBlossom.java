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

import java.lang.ref.WeakReference;
import java.util.PriorityQueue;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.Particle;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public final class ParticleSporeBlossom
extends Particle {
    private static final int AMBIENT_LIMIT = 1000;
    private static final PriorityQueue<Long> AMBIENT_EXPIRATIONS = new PriorityQueue();
    private static final ResourceLocation TEXTURE = new ResourceLocation("farmers_future_delight", "particle/drip_fall");
    private static WeakReference<World> ambientWorld = new WeakReference<Object>(null);
    private final boolean ambient;

    private ParticleSporeBlossom(World world, double x, double y, double z, boolean ambient) {
        super(world, x, y, z);
        this.ambient = ambient;
        this.func_187115_a(0.01f, 0.01f);
        this.func_70538_b(0.32f, 0.5f, 0.22f);
        this.func_187117_a(Minecraft.func_71410_x().func_147117_R().func_110572_b(TEXTURE.toString()));
        if (ambient) {
            this.field_190017_n = false;
            this.field_187130_j = -0.003;
            this.field_70544_f *= this.field_187136_p.nextFloat() * 0.6f + 0.6f;
            this.field_70547_e = 500 + this.field_187136_p.nextInt(501);
        } else {
            this.field_190017_n = true;
            this.field_70547_e = (int)(64.0f / (0.1f + this.field_187136_p.nextFloat() * 0.8f));
        }
    }

    public static ParticleSporeBlossom create(World world, double x, double y, double z, boolean ambient) {
        ParticleSporeBlossom particle = new ParticleSporeBlossom(world, x, y, z, ambient);
        if (ambient && !ParticleSporeBlossom.reserveAmbient(world, particle.field_70547_e)) {
            return null;
        }
        return particle;
    }

    private static synchronized boolean reserveAmbient(World world, int maxAge) {
        if (ambientWorld.get() != world) {
            ambientWorld = new WeakReference<World>(world);
            AMBIENT_EXPIRATIONS.clear();
        }
        long now = world.func_82737_E();
        while (!AMBIENT_EXPIRATIONS.isEmpty() && AMBIENT_EXPIRATIONS.peek() <= now) {
            AMBIENT_EXPIRATIONS.poll();
        }
        if (AMBIENT_EXPIRATIONS.size() >= 1000) {
            return false;
        }
        AMBIENT_EXPIRATIONS.add(now + (long)maxAge + 1L);
        return true;
    }

    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        if (this.field_70546_d++ >= this.field_70547_e) {
            this.func_187112_i();
            return;
        }
        this.field_187130_j -= this.ambient ? 4.0E-4 : 0.005;
        this.func_187110_a(this.field_187129_i, this.field_187130_j, this.field_187131_k);
        if (!this.ambient && this.field_187132_l) {
            this.func_187112_i();
        }
        this.field_187129_i *= 0.98;
        this.field_187130_j *= 0.98;
        this.field_187131_k *= 0.98;
    }

    public int func_70537_b() {
        return 1;
    }
}

