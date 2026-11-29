/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.particle.Particle
 *  net.minecraft.client.particle.ParticleDigging
 *  net.minecraft.client.particle.ParticleManager
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.client.particle;

import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleDigging;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class ParticlePowderSnow
extends ParticleDigging {
    private static final ResourceLocation TEXTURE = new ResourceLocation("farmers_future_delight", "block/powder_snow");

    private ParticlePowderSnow(World world, double x, double y, double z, double motionX, double motionY, double motionZ, IBlockState state, BlockPos pos) {
        super(world, x, y, z, motionX, motionY, motionZ, state);
        this.func_187117_a(Minecraft.func_71410_x().func_147117_R().func_110572_b(TEXTURE.toString()));
        this.func_174846_a(pos);
    }

    public static void addDestroyEffects(World world, BlockPos pos, IBlockState state, ParticleManager manager) {
        for (int x = 0; x < 4; ++x) {
            for (int y = 0; y < 4; ++y) {
                for (int z = 0; z < 4; ++z) {
                    double offsetX = ((double)x + 0.5) / 4.0;
                    double offsetY = ((double)y + 0.5) / 4.0;
                    double offsetZ = ((double)z + 0.5) / 4.0;
                    manager.func_78873_a((Particle)new ParticlePowderSnow(world, (double)pos.func_177958_n() + offsetX, (double)pos.func_177956_o() + offsetY, (double)pos.func_177952_p() + offsetZ, offsetX - 0.5, offsetY - 0.5, offsetZ - 0.5, state, pos));
                }
            }
        }
    }
}

