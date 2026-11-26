package com.canoestudio.retrofutureupdateaquatic.item;

import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.canoestudio.retrofutureupdateaquatic.block.BlockKelp;
import com.canoestudio.retrofutureupdateaquatic.block.BlockKelpHead;
import com.canoestudio.retrofutureupdateaquatic.AquaticItems;

public class ItemKelp extends ItemUnderwaterPlant {
    public ItemKelp(BlockKelp block) {
        super(block);
    }

    @Override
    protected boolean isFeatureEnabled() {
        return AquaticItems.isKelpEnabled();
    }

    @Override
    protected IBlockState getPlacementState(World world, BlockPos pos) {
        return BlockKelpHead.stateForAgeValue(world.rand.nextInt(25));
    }
}
