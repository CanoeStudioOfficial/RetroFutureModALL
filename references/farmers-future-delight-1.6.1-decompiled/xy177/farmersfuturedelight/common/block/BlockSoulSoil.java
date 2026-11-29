/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.material.MapColor
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 */
package xy177.farmersfuturedelight.common.block;

import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import xy177.farmersfuturedelight.common.block.BlockNetherBlock;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public final class BlockSoulSoil
extends BlockNetherBlock {
    public BlockSoulSoil() {
        super("soul_soil", Material.field_151595_p, FFDSounds.SOUL_SOIL, 0.5f);
        this.func_149752_b(0.16666667f);
        this.setHarvestLevel("shovel", 0);
    }

    public MapColor func_180659_g(IBlockState state, IBlockAccess world, BlockPos pos) {
        return Blocks.field_150425_aM.func_176223_P().func_185909_g(world, pos);
    }
}

