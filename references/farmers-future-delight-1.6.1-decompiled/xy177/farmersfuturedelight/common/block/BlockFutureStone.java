/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.material.MapColor
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 */
package xy177.farmersfuturedelight.common.block;

import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import xy177.farmersfuturedelight.common.FFDCreativeTab;

public class BlockFutureStone
extends Block {
    private MapColor mapColor = MapColor.field_151665_m;

    public BlockFutureStone setMapColor(MapColor color) {
        this.mapColor = color;
        return this;
    }

    public MapColor func_180659_g(IBlockState state, IBlockAccess world, BlockPos pos) {
        return this.mapColor;
    }

    public BlockFutureStone(String name, float hardness, float resistance, SoundType soundType) {
        this(name, hardness, resistance, soundType, 0);
    }

    public BlockFutureStone(String name, float hardness, float resistance, SoundType soundType, int harvestLevel) {
        super(Material.field_151576_e);
        this.setRegistryName("farmers_future_delight", name);
        this.func_149663_c("farmers_future_delight." + name);
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(hardness);
        this.func_149752_b(resistance / 3.0f);
        this.func_149672_a(soundType);
        this.setHarvestLevel("pickaxe", harvestLevel);
    }
}

