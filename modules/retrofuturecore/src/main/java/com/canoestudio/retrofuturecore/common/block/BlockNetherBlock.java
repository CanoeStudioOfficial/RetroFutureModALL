package com.canoestudio.retrofuturecore.common.block;

import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;

import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.common.RFCCreativeTab;

public class BlockNetherBlock extends Block {
    public BlockNetherBlock(String name, Material material, SoundType sound, float hardness) {
        super(material);
        setRegistryName(com.canoestudio.retrofuturecore.api.netherupdate.NetherUpdateContentSupport.MODID, name);
        setTranslationKey(com.canoestudio.retrofuturecore.api.netherupdate.NetherUpdateContentSupport.MODID + "." + name);
        setCreativeTab(RFCCreativeTab.INSTANCE);
        setHardness(hardness);
        setSoundType(sound);
    }
}
