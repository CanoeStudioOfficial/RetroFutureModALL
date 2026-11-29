/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.util.EnumBlockRenderType
 */
package xy177.farmersfuturedelight.common.block;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumBlockRenderType;

public final class BlockWaterloggedStateCarrier
extends Block {
    public BlockWaterloggedStateCarrier() {
        super(Material.field_175972_I);
        this.func_149722_s();
        this.func_149752_b(6000000.0f);
        this.func_149649_H();
    }

    public EnumBlockRenderType func_149645_b(IBlockState state) {
        return EnumBlockRenderType.INVISIBLE;
    }
}

