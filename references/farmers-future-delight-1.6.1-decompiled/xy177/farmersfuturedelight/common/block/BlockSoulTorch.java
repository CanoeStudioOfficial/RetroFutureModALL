/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.BlockTorch
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.BlockTorch;
import net.minecraft.block.SoundType;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.FarmerFutureDelight;
import xy177.farmersfuturedelight.common.FFDCreativeTab;

public final class BlockSoulTorch
extends BlockTorch {
    public BlockSoulTorch() {
        this.setRegistryName("farmers_future_delight", "soul_torch");
        this.func_149663_c("farmers_future_delight.soul_torch");
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(0.0f);
        this.func_149672_a(SoundType.field_185848_a);
        this.func_149715_a(0.6666667f);
    }

    public void func_180655_c(IBlockState state, World world, BlockPos pos, Random random) {
        EnumFacing facing = (EnumFacing)state.func_177229_b((IProperty)field_176596_a);
        double x = (double)pos.func_177958_n() + 0.5;
        double y = (double)pos.func_177956_o() + 0.7;
        double z = (double)pos.func_177952_p() + 0.5;
        if (facing.func_176740_k().func_176722_c()) {
            x -= (double)facing.func_82601_c() * 0.27;
            y += 0.22;
            z -= (double)facing.func_82599_e() * 0.27;
        }
        world.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, x, y, z, 0.0, 0.0, 0.0, new int[0]);
        FarmerFutureDelight.proxy.spawnSoulFlameParticle(world, x, y, z);
    }
}

