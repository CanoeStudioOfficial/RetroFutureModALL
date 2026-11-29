/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.client.util.ITooltipFlag
 *  net.minecraft.item.ItemBlock
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.text.TextFormatting
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.item;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.tile.TileEntityDecoratedPot;

public final class ItemDecoratedPot
extends ItemBlock {
    public ItemDecoratedPot(Block block) {
        super(block);
        this.func_77625_d(64);
    }

    public void func_77624_a(ItemStack stack, @Nullable World world, List<String> tooltip, ITooltipFlag flag) {
        NonNullList<ItemStack> decorations = TileEntityDecoratedPot.decorationsFromStack(stack);
        if (decorations.stream().allMatch(ItemStack::func_190926_b)) {
            return;
        }
        tooltip.add("");
        for (int side : new int[]{3, 1, 2, 0}) {
            ItemStack decoration = (ItemStack)decorations.get(side);
            if (decoration.func_190926_b()) continue;
            tooltip.add(TextFormatting.GRAY + decoration.func_82833_r());
        }
    }
}

