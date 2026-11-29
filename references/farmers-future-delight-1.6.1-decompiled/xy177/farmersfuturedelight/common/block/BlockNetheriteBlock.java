/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 */
package xy177.farmersfuturedelight.common.block;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public final class BlockNetheriteBlock
extends Block {
    public BlockNetheriteBlock() {
        super(Material.field_151573_f);
        this.setRegistryName("farmers_future_delight", "netherite_block");
        this.func_149663_c("farmers_future_delight.netherite_block");
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(50.0f);
        this.func_149752_b(1200.0f);
        this.setHarvestLevel("pickaxe", 3);
        this.func_149672_a(FFDSounds.NETHERITE_BLOCK);
    }

    public boolean isBeaconBase(IBlockAccess world, BlockPos pos, BlockPos beacon) {
        return true;
    }
}

