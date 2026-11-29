/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.particle.ParticleEnchantmentTable
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.client.particle;

import net.minecraft.client.particle.ParticleEnchantmentTable;
import net.minecraft.world.World;

public final class ParticleConduit
extends ParticleEnchantmentTable {
    private ParticleConduit(World world, double x, double y, double z, double motionX, double motionY, double motionZ) {
        super(world, x, y, z, motionX, motionY, motionZ);
        this.func_70536_a(208);
    }

    public static ParticleConduit create(World world, double x, double y, double z, double motionX, double motionY, double motionZ) {
        return new ParticleConduit(world, x, y, z, motionX, motionY, motionZ);
    }
}

