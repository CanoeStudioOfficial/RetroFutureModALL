/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.BlockOre
 *  net.minecraft.block.material.MapColor
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.BlockOre;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public final class BlockNetherGoldOre
extends BlockOre {
    public BlockNetherGoldOre() {
        super(MapColor.field_151655_K);
        this.setRegistryName("farmers_future_delight", "nether_gold_ore");
        this.func_149663_c("farmers_future_delight.nether_gold_ore");
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(3.0f);
        this.func_149752_b(5.0f);
        this.setHarvestLevel("pickaxe", 0);
        this.func_149672_a(FFDSounds.NETHER_GOLD_ORE);
    }

    public Item func_180660_a(IBlockState state, Random random, int fortune) {
        return Items.field_151074_bl;
    }

    public int func_149745_a(Random random) {
        return 2 + random.nextInt(5);
    }

    public int getExpDrop(IBlockState state, IBlockAccess world, BlockPos pos, int fortune) {
        return RANDOM.nextInt(2);
    }
}

