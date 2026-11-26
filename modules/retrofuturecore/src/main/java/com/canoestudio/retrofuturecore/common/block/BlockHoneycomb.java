package com.canoestudio.retrofuturecore.common.block;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;

import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.common.RFCCreativeTab;
import com.canoestudio.retrofuturecore.common.registry.RFCSounds;

public class BlockHoneycomb extends Block {
    public BlockHoneycomb() {
        super(Material.WOOD);
        setRegistryName(RetrofutureCore.MODID, "honeycomb_block");
        setTranslationKey(RetrofutureCore.MODID + ".honeycomb_block");
        setCreativeTab(RFCCreativeTab.INSTANCE);
        setHardness(0.6F);
        setSoundType(RFCSounds.CORAL);
    }
}
