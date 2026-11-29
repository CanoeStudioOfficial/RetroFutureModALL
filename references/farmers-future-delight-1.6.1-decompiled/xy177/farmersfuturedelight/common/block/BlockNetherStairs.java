/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.state.IBlockState
 */
package xy177.farmersfuturedelight.common.block;

import net.minecraft.block.state.IBlockState;
import xy177.farmersfuturedelight.common.block.BlockFutureStairs;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class BlockNetherStairs
extends BlockFutureStairs {
    public BlockNetherStairs(String name, IBlockState modelState) {
        super(name, modelState, FFDSounds.NETHER_WOOD);
        this.func_149711_c(2.0f);
        this.func_149752_b(3.0f);
    }
}

