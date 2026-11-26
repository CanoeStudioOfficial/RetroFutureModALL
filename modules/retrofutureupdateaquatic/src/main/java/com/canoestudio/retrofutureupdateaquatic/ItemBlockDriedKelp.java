package com.canoestudio.retrofutureupdateaquatic;

import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;

final class ItemBlockDriedKelp extends ItemBlock {
    ItemBlockDriedKelp() {
        super(AquaticBlocks.DRIED_KELP_BLOCK);
        setMaxDamage(0);
    }

    @Override
    public int getItemBurnTime(ItemStack stack) {
        return 4000;
    }
}
