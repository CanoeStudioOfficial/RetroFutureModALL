package com.canoestudio.retrofutureupdateaquatic.item;

import com.canoestudio.retrofutureupdateaquatic.block.BlockSeagrass;
import com.canoestudio.retrofutureupdateaquatic.AquaticItems;

public class ItemSeagrass extends ItemUnderwaterPlant {
    public ItemSeagrass(BlockSeagrass block) {
        super(block);
    }

    @Override
    protected boolean isFeatureEnabled() {
        return AquaticItems.isSeagrassEnabled();
    }
}
