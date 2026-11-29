/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 */
package xy177.farmersfuturedelight.common.item;

import net.minecraft.block.Block;
import xy177.farmersfuturedelight.common.block.BlockSeagrass;
import xy177.farmersfuturedelight.common.item.ItemUnderwaterPlant;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public class ItemSeagrass
extends ItemUnderwaterPlant {
    public ItemSeagrass(BlockSeagrass block) {
        super((Block)block);
    }

    @Override
    protected boolean isFeatureEnabled() {
        return FFDItems.isSeagrassEnabled();
    }
}

