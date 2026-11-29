/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 */
package xy177.farmersfuturedelight.common.block;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class BlockHoneycomb
extends Block {
    public BlockHoneycomb() {
        super(Material.field_151575_d);
        this.setRegistryName("farmers_future_delight", "honeycomb_block");
        this.func_149663_c("farmers_future_delight.honeycomb_block");
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(0.6f);
        this.func_149672_a(FFDSounds.CORAL);
    }
}

