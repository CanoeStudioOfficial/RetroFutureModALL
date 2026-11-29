/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.item;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.block.BlockKelp;
import xy177.farmersfuturedelight.common.block.BlockKelpHead;
import xy177.farmersfuturedelight.common.item.ItemUnderwaterPlant;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public class ItemKelp
extends ItemUnderwaterPlant {
    public ItemKelp(BlockKelp block) {
        super((Block)block);
    }

    @Override
    protected boolean isFeatureEnabled() {
        return FFDItems.isKelpEnabled();
    }

    @Override
    protected IBlockState getPlacementState(World world, BlockPos pos) {
        return BlockKelpHead.stateForAgeValue(world.field_73012_v.nextInt(25));
    }
}

