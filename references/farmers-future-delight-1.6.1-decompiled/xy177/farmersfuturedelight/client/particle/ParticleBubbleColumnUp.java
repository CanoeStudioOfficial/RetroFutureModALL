/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.particle.Particle
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.client.particle;

import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.Particle;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;

public final class ParticleBubbleColumnUp
extends Particle {
    private static final ResourceLocation TEXTURE = new ResourceLocation("farmers_future_delight", "particle/bubble");

    private ParticleBubbleColumnUp(World world, double x, double y, double z, double motionX, double motionY, double motionZ) {
        super(world, x, y, z);
        this.field_70545_g = -0.125f;
        this.func_187115_a(0.02f, 0.02f);
        this.field_70544_f *= this.field_187136_p.nextFloat() * 0.6f + 0.2f;
        this.field_187129_i = motionX * 0.2 + (double)((this.field_187136_p.nextFloat() * 2.0f - 1.0f) * 0.02f);
        this.field_187130_j = motionY * 0.2 + (double)((this.field_187136_p.nextFloat() * 2.0f - 1.0f) * 0.02f);
        this.field_187131_k = motionZ * 0.2 + (double)((this.field_187136_p.nextFloat() * 2.0f - 1.0f) * 0.02f);
        this.field_70547_e = (int)(40.0 / ((double)this.field_187136_p.nextFloat() * 0.8 + 0.2));
        this.func_187117_a(Minecraft.func_71410_x().func_147117_R().func_110572_b(TEXTURE.toString()));
    }

    public static ParticleBubbleColumnUp create(World world, double x, double y, double z, double motionX, double motionY, double motionZ) {
        return new ParticleBubbleColumnUp(world, x, y, z, motionX, motionY, motionZ);
    }

    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        if (this.field_70546_d++ >= this.field_70547_e) {
            this.func_187112_i();
            return;
        }
        this.field_187130_j -= 0.04 * (double)this.field_70545_g;
        this.func_187110_a(this.field_187129_i, this.field_187130_j, this.field_187131_k);
        this.field_187129_i *= 0.85;
        this.field_187130_j *= 0.85;
        this.field_187131_k *= 0.85;
        if (this.field_187132_l) {
            this.field_187129_i *= 0.7;
            this.field_187131_k *= 0.7;
        }
        if (!this.isInWater()) {
            this.func_187112_i();
        }
    }

    private boolean isInWater() {
        IBlockState state = this.field_187122_b.func_180495_p(new BlockPos(this.field_187126_f, this.field_187127_g, this.field_187128_h));
        return state.func_185904_a() == Material.field_151586_h || WaterloggedBlockApi.containsWater(state);
    }

    public int func_70537_b() {
        return 1;
    }
}

