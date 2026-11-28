package com.canoestudio.retrofuturecore.common.block;

import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;


public class BlockHoneycomb extends Block {
    public BlockHoneycomb() {
        super(Material.WOOD);
        setRegistryName(com.canoestudio.retrofuturecore.api.buzzybees
                .BuzzyBeesContentSupport.MODID, "honeycomb_block");
        setTranslationKey(com.canoestudio.retrofuturecore.api.buzzybees
                .BuzzyBeesContentSupport.MODID + ".honeycomb_block");
        setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
        setHardness(0.6F);
        setSoundType(SoundType.WOOD);
    }
}
