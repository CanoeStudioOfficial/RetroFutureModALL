package com.canoestudio.retrofuturecore.common.item;

import com.canoestudio.retrofuturecore.common.block.BlockSeagrass;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;

public class ItemSeagrass extends ItemUnderwaterPlant {
    public ItemSeagrass(BlockSeagrass block) {
        super(block);
    }

    @Override
    protected boolean isFeatureEnabled() {
        return RFCItems.isSeagrassEnabled();
    }
}
