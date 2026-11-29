package com.canoestudio.retrofuturetrailsandtales.item;

import java.util.List;

import com.canoestudio.retrofuturetrailsandtales.tile.TrailsDecoratedPotTileEntity;
import net.minecraft.block.Block;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;

public final class ItemTrailsDecoratedPot extends ItemBlock {
    public ItemTrailsDecoratedPot(Block block) {
        super(block);
        setMaxStackSize(64);
    }

    @Override
    public void addInformation(ItemStack stack, World world,
                               List<String> tooltip, ITooltipFlag flag) {
        NonNullList<ItemStack> decorations =
                TrailsDecoratedPotTileEntity.decorationsFromStack(stack);
        boolean hasDecoration = false;
        for (ItemStack decoration : decorations) {
            hasDecoration |= !decoration.isEmpty();
        }
        if (!hasDecoration) {
            return;
        }
        tooltip.add("");
        for (int side : new int[] {3, 1, 2, 0}) {
            ItemStack decoration = decorations.get(side);
            if (!decoration.isEmpty()) {
                tooltip.add(TextFormatting.GRAY
                        + decoration.getDisplayName());
            }
        }
    }
}
