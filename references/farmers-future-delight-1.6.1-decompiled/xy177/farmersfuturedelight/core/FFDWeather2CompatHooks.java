/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.core;

import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public final class FFDWeather2CompatHooks {
    private FFDWeather2CompatHooks() {
    }

    public static IBlockState getLoadedBlockState(World world, BlockPos pos) {
        if (!FFDHeightHooks.isExtended(world) || world.func_175668_a(pos, false)) {
            return world.func_180495_p(pos);
        }
        return Blocks.field_150350_a.func_176223_P();
    }
}

