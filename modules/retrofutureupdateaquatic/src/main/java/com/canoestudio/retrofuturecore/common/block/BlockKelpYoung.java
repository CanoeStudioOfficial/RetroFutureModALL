package com.canoestudio.retrofuturecore.common.block;

import net.minecraft.block.BlockLiquid;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.IBlockState;
import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofutureupdateaquatic.Tags;

public class BlockKelpYoung extends BlockKelpHead {
    public static final PropertyInteger AGE = PropertyInteger.create("age", 0, 15);

    public BlockKelpYoung() {
        setRegistryName(Tags.MOD_ID, "kelp_young");
        setTranslationKey(Tags.MOD_ID + ".kelp_young");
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
        return getDefaultState().withProperty(BlockLiquid.LEVEL, 0).withProperty(AGE, Math.max(0, Math.min(15, age)));
    }

    @Override
    protected int ageFromState(IBlockState state) {
        return state.getValue(AGE);
    }

    @Override
    protected int metadataAge(IBlockState state) {
        return state.getValue(AGE);
    }

    @Override
    protected IBlockState stateFromMetadataAge(int meta) {
        return stateForAge(meta);
    }
}
