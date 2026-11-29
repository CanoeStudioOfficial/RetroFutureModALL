/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.EnumPushReaction
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.FarmerFutureDelight;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class BlockSporeBlossom
extends Block {
    private static final AxisAlignedBB BLOSSOM_AABB = new AxisAlignedBB(0.125, 0.8125, 0.125, 0.875, 1.0, 0.875);

    public BlockSporeBlossom() {
        super(Material.field_151585_k);
        this.setRegistryName("farmers_future_delight", "spore_blossom");
        this.func_149663_c("farmers_future_delight.spore_blossom");
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(0.0f);
        this.func_149672_a(FFDSounds.SPORE_BLOSSOM);
        this.func_149713_g(0);
    }

    public boolean func_176196_c(World world, BlockPos pos) {
        return FFDItems.isSporeBlossomEnabled() && world.func_180495_p(pos).func_185904_a() != Material.field_151586_h && BlockSporeBlossom.canStay(world, pos);
    }

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block blockIn, BlockPos fromPos) {
        if (!world.field_72995_K && !BlockSporeBlossom.canStay(world, pos)) {
            world.func_175655_b(pos, true);
        }
    }

    public void func_180655_c(IBlockState state, World world, BlockPos pos, Random random) {
        if (!FFDConfig.sporeBlossomParticlesEnabled || random.nextInt(FFDConfig.sporeBlossomParticleFrequency) != 0) {
            return;
        }
        for (int i = 0; i < FFDConfig.sporeBlossomParticleDensity; ++i) {
            if (i == 0) {
                FarmerFutureDelight.proxy.spawnSporeBlossomParticle(world, (double)pos.func_177958_n() + random.nextDouble(), (double)pos.func_177956_o() + 0.7, (double)pos.func_177952_p() + random.nextDouble(), false);
                continue;
            }
            BlockPos particlePos = pos.func_177982_a(random.nextInt(21) - 10, -random.nextInt(10), random.nextInt(21) - 10);
            if (world.func_180495_p(particlePos).func_185917_h()) continue;
            FarmerFutureDelight.proxy.spawnSporeBlossomParticle(world, (double)particlePos.func_177958_n() + random.nextDouble(), (double)particlePos.func_177956_o() + random.nextDouble(), (double)particlePos.func_177952_p() + random.nextDouble(), true);
        }
    }

    private static boolean canStay(World world, BlockPos pos) {
        return world.func_180495_p(pos.func_177984_a()).isSideSolid((IBlockAccess)world, pos.func_177984_a(), EnumFacing.DOWN);
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess source, BlockPos pos) {
        return BLOSSOM_AABB;
    }

    @Nullable
    public AxisAlignedBB func_180646_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        return field_185506_k;
    }

    public boolean func_149662_c(IBlockState state) {
        return false;
    }

    public boolean func_149686_d(IBlockState state) {
        return false;
    }

    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }

    public EnumPushReaction func_149656_h(IBlockState state) {
        return EnumPushReaction.DESTROY;
    }
}

