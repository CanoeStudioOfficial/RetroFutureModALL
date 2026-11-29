/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.item.ItemBlock
 */
package xy177.farmersfuturedelight.common.item;

import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.item.INetheriteItem;

public final class ItemNetheriteBlock
extends ItemBlock
implements INetheriteItem {
    public ItemNetheriteBlock(Block block) {
        super(block);
        this.func_77637_a(FFDCreativeTab.INSTANCE);
    }
}

