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

public class BlockDriedKelp
extends Block {
    public BlockDriedKelp() {
        super(Material.field_151575_d, MapColor.field_151651_C);
        this.setRegistryName("farmers_future_delight", "dried_kelp_block");
        this.func_149663_c("farmers_future_delight.dried_kelp_block");
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(0.5f);
        this.func_149752_b(4.1666665f);
        this.func_149672_a(SoundType.field_185850_c);
    }
}

