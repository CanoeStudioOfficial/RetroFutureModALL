package com.canoestudio.retrofuturecore.common.item;

import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public final class ItemNetheriteBlock extends ItemBlock implements INetheriteItem {
    public ItemNetheriteBlock(Block block) {
        super(block);
        setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    }

}
