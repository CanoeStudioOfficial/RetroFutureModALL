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

public final class BlockAncientDebris
extends Block {
    public BlockAncientDebris() {
        super(Material.field_151576_e);
        this.setRegistryName("farmers_future_delight", "ancient_debris");
        this.func_149663_c("farmers_future_delight.ancient_debris");
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(30.0f);
        this.func_149752_b(1200.0f);
        this.setHarvestLevel("pickaxe", 3);
        this.func_149672_a(FFDSounds.ANCIENT_DEBRIS);
    }
}

