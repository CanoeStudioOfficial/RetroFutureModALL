/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyInteger
 *  net.minecraft.block.state.IBlockState
 */
package xy177.farmersfuturedelight.common.block;

import net.minecraft.block.BlockLiquid;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.IBlockState;
import xy177.farmersfuturedelight.common.block.BlockKelpHead;

public class BlockKelp
extends BlockKelpHead {
    public static final PropertyInteger AGE = PropertyInteger.func_177719_a((String)"age", (int)0, (int)9);

    public BlockKelp() {
        this.setRegistryName("farmers_future_delight", "kelp");
        this.func_149663_c("farmers_future_delight.kelp");
    }

    @Override
    protected PropertyInteger getAgeProperty() {
        return AGE;
    }

    @Override
    protected int getDefaultAgeValue() {
        return 0;
    }

    @Override
    public IBlockState stateForAge(int age) {
        return this.func_176223_P().func_177226_a((IProperty)BlockLiquid.field_176367_b, (Comparable)Integer.valueOf(0)).func_177226_a((IProperty)AGE, (Comparable)Integer.valueOf(Math.max(0, Math.min(9, age - 16))));
    }

    @Override
    protected int ageFromState(IBlockState state) {
        return (Integer)state.func_177229_b((IProperty)AGE) + 16;
    }

    @Override
    protected int metadataAge(IBlockState state) {
        return (Integer)state.func_177229_b((IProperty)AGE);
    }

    @Override
    protected IBlockState stateFromMetadataAge(int meta) {
        return this.stateForAge(16 + Math.max(0, Math.min(9, meta)));
    }
}

