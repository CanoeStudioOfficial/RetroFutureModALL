/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.material.Material
 */
package xy177.farmersfuturedelight.common.block;

import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import xy177.farmersfuturedelight.common.FFDCreativeTab;

public class BlockWorkstation
extends Block {
    public BlockWorkstation(String name) {
        super(Material.field_151575_d);
        this.setRegistryName("farmers_future_delight", name);
        this.func_149663_c("farmers_future_delight." + name);
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(2.5f);
        this.func_149752_b(2.5f);
        this.func_149672_a(SoundType.field_185848_a);
    }
}

