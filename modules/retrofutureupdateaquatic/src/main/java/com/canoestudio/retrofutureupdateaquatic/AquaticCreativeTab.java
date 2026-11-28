package com.canoestudio.retrofutureupdateaquatic;

import com.canoestudio.retrofuturecore.common.block.BlockConduit;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public final class AquaticCreativeTab extends CreativeTabs {
    public static final AquaticCreativeTab INSTANCE = new AquaticCreativeTab();

    private AquaticCreativeTab() {
        super(Tags.MOD_ID);
    }

    @Override
    public ItemStack createIcon() {
        return new ItemStack(Item.getItemFromBlock(AquaticBlocks.CONDUIT));
    }
}
