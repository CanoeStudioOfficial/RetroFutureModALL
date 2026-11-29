/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.material.MapColor
 *  net.minecraft.block.material.Material
 */
package xy177.farmersfuturedelight.common.block;

import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import xy177.farmersfuturedelight.common.FFDCreativeTab;

public final class BlockSurfacePlanks
extends Block {
    public BlockSurfacePlanks(String name, MapColor color) {
        this(name, color, SoundType.field_185848_a);
    }

    public BlockSurfacePlanks(String name, MapColor color, SoundType sound) {
        super(Material.field_151575_d, color);
        this.setRegistryName("farmers_future_delight", name);
        this.func_149663_c("farmers_future_delight." + name);
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(2.0f);
        this.func_149752_b(3.0f);
        this.func_149672_a(sound);
    }
}

