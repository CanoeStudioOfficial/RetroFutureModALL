/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.material.Material
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import xy177.farmersfuturedelight.common.FFDCreativeTab;

public class BlockBlueIce
extends Block {
    public BlockBlueIce() {
        super(Material.field_151598_x);
        this.setRegistryName("farmers_future_delight", "blue_ice");
        this.func_149663_c("farmers_future_delight.blue_ice");
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(2.8f);
        this.func_149752_b(4.6666665f);
        this.func_149672_a(SoundType.field_185853_f);
        this.setHarvestLevel("pickaxe", 0);
        this.field_149765_K = 0.989f;
    }

    public int func_149745_a(Random random) {
        return 0;
    }

    protected boolean func_149700_E() {
        return true;
    }
}

