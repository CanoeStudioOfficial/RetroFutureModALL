/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.BlockRotatedPillar
 *  net.minecraft.block.material.MapColor
 *  net.minecraft.block.material.Material
 */
package xy177.farmersfuturedelight.common.block;

import net.minecraft.block.BlockRotatedPillar;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public final class BlockFroglight
extends BlockRotatedPillar {
    public BlockFroglight(String name, MapColor color) {
        super(Material.field_151592_s, color);
        this.setRegistryName("farmers_future_delight", name);
        this.func_149663_c("farmers_future_delight." + name);
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(0.3f);
        this.func_149752_b(0.3f);
        this.func_149715_a(1.0f);
        this.func_149672_a(FFDSounds.FROGLIGHT);
    }
}

