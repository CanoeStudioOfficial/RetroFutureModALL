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

public final class ParticleCurrentDown
extends Particle {
    private static final ResourceLocation TEXTURE = new ResourceLocation("farmers_future_delight", "particle/bubble");
    private float angle;

    private ParticleCurrentDown(World world, double x, double y, double z) {
        super(world, x, y, z);
        this.field_70547_e = (int)(this.field_187136_p.nextFloat() * 60.0f) + 30;
        this.field_190017_n = false;
        this.field_187129_i = 0.0;
        this.field_187130_j = -0.05;
        this.field_187131_k = 0.0;
        this.func_187115_a(0.02f, 0.02f);
        this.field_70544_f *= this.field_187136_p.nextFloat() * 0.6f + 0.2f;
        this.field_70545_g = 0.002f;
        this.func_187117_a(Minecraft.func_71410_x().func_147117_R().func_110572_b(TEXTURE.toString()));
    }

    public static ParticleCurrentDown create(World world, double x, double y, double z) {
        return new ParticleCurrentDown(world, x, y, z);
    }

    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        if (this.field_70546_d++ >= this.field_70547_e) {
            this.func_187112_i();
            return;
        }
        this.field_187129_i += 0.6 * Math.cos(this.angle);
        this.field_187131_k += 0.6 * Math.sin(this.angle);
        this.field_187129_i *= 0.07;
        this.field_187131_k *= 0.07;
        this.func_187110_a(this.field_187129_i, this.field_187130_j, this.field_187131_k);
        if (!this.isInWater() || this.field_187132_l) {
            this.func_187112_i();
        }
        this.angle += 0.08f;
    }

    private boolean isInWater() {
        IBlockState state = this.field_187122_b.func_180495_p(new BlockPos(this.field_187126_f, this.field_187127_g, this.field_187128_h));
        return state.func_185904_a() == Material.field_151586_h || WaterloggedBlockApi.containsWater(state);
    }

    public int func_70537_b() {
        return 1;
    }
}

