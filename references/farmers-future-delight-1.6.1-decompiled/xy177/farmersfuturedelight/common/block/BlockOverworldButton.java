/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.BlockButtonWood
 *  net.minecraft.block.SoundType
 */
package xy177.farmersfuturedelight.common.block;

import net.minecraft.block.BlockButtonWood;
import net.minecraft.block.SoundType;
import xy177.farmersfuturedelight.common.FFDCreativeTab;

public class BlockOverworldButton
extends BlockButtonWood {
    public BlockOverworldButton(String name) {
        this.setRegistryName("farmers_future_delight", name);
        this.func_149663_c("farmers_future_delight." + name);
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(0.5f);
        this.func_149672_a(SoundType.field_185848_a);
    }
}

