/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.BlockPressurePlate
 *  net.minecraft.block.BlockPressurePlate$Sensitivity
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.material.Material
 */
package xy177.farmersfuturedelight.common.block;

import net.minecraft.block.BlockPressurePlate;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import xy177.farmersfuturedelight.common.FFDCreativeTab;

public class BlockOverworldPressurePlate
extends BlockPressurePlate {
    public BlockOverworldPressurePlate(String name) {
        this(name, SoundType.field_185848_a);
    }

    public BlockOverworldPressurePlate(String name, SoundType sound) {
        super(Material.field_151575_d, BlockPressurePlate.Sensitivity.EVERYTHING);
        this.setRegistryName("farmers_future_delight", name);
        this.func_149663_c("farmers_future_delight." + name);
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(0.5f);
        this.func_149672_a(sound);
    }
}

