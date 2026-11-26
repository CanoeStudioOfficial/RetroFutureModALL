package com.canoestudio.retrofuturecore.common.item;

import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import com.canoestudio.retrofuturecore.common.RFCCreativeTab;

public final class ItemNetheriteBlock extends ItemBlock implements INetheriteItem {
    public ItemNetheriteBlock(Block block) {
        super(block);
        setCreativeTab(RFCCreativeTab.INSTANCE);
    }

}
