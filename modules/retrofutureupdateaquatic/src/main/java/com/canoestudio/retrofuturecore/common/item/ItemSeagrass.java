package com.canoestudio.retrofuturecore.common.item;

import com.canoestudio.retrofuturecore.common.block.BlockSeagrass;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;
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
