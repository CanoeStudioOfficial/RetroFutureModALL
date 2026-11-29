/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.MapColor
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyBool
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.block.BlockSculk;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.tile.TileEntitySculkCatalyst;

public final class BlockSculkCatalyst
extends BlockSculk {
    public static final PropertyBool BLOOM = PropertyBool.func_177716_a((String)"bloom");
    public static final int BLOOM_TICKS = 8;

    public BlockSculkCatalyst() {
        super("sculk_catalyst", MapColor.field_151646_E, 3.0f, FFDSounds.SCULK_CATALYST, 5);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BLOOM, (Comparable)Boolean.valueOf(false)));
        this.func_149715_a(0.4f);
    }

    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[]{BLOOM});
    }

    public IBlockState func_176203_a(int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BLOOM, (Comparable)Boolean.valueOf((meta & 1) != 0));
    }

    public int func_176201_c(IBlockState state) {
        return (Boolean)state.func_177229_b((IProperty)BLOOM) != false ? 1 : 0;
    }

    public boolean hasTileEntity(IBlockState state) {
        return true;
    }

    public TileEntity createTileEntity(World world, IBlockState state) {
        return new TileEntitySculkCatalyst();
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        if (!world.field_72995_K && ((Boolean)state.func_177229_b((IProperty)BLOOM)).booleanValue()) {
            world.func_180501_a(pos, state.func_177226_a((IProperty)BLOOM, (Comparable)Boolean.valueOf(false)), 3);
        }
    }
}

