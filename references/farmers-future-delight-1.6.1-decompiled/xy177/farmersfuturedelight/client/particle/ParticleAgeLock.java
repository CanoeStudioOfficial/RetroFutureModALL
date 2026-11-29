/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.particle.Particle
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.util.ResourceLocation
 */
package xy177.farmersfuturedelight.client.particle;

import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.Particle;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;

public final class ParticleAgeLock
extends Particle {
    public ParticleAgeLock(EntityLivingBase entity, boolean locked) {
        super(entity.field_70170_p, entity.field_70165_t + (entity.func_70681_au().nextDouble() * 2.0 - 1.0) * (double)entity.field_70130_N, entity.field_70163_u + entity.func_70681_au().nextDouble() * (double)entity.field_70131_O * 0.2 + (double)entity.field_70131_O + (locked ? 0.2 : 0.0), entity.field_70161_v + (entity.func_70681_au().nextDouble() * 2.0 - 1.0) * (double)entity.field_70130_N);
        this.field_187129_i = 0.0;
        this.field_187130_j = locked ? -0.03 : 0.03;
        this.field_187131_k = 0.0;
        this.field_70545_g = 0.0f;
        this.field_70544_f *= this.field_187136_p.nextFloat() * 0.6f + 0.5f;
        this.field_70547_e = 8;
        this.func_187117_a(Minecraft.func_71410_x().func_147117_R().func_110572_b(new ResourceLocation("farmers_future_delight", "particle/age_lock_glint").toString()));
    }

    public int func_70537_b() {
        return 1;
    }
}

