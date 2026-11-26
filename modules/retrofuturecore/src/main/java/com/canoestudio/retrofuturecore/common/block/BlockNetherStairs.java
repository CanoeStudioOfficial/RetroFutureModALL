package com.canoestudio.retrofuturecore.common.block;

import net.minecraft.block.state.IBlockState;

import com.canoestudio.retrofuturecore.common.registry.RFCSounds;

public class BlockNetherStairs extends BlockFutureStairs {
    public BlockNetherStairs(String name, IBlockState modelState) {
        super(name, modelState, RFCSounds.NETHER_WOOD);
        setHardness(2.0F);
        setResistance(3.0F);
    }
}
