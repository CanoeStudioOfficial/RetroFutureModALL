package com.canoestudio.retrofuturecore.common.block;

import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import com.canoestudio.retrofuturecore.RetrofutureCore;

public class BlockWorkstation extends Block {
    public BlockWorkstation(String name) {
        super(Material.WOOD);
        setRegistryName(com.canoestudio.retrofuturecore.api.village.VillageContentSupport.MODID, name);
        setTranslationKey(com.canoestudio.retrofuturecore.api.village.VillageContentSupport.MODID + "." + name);
        setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
        setHardness(2.5F);
        setResistance(2.5F);
        setSoundType(SoundType.WOOD);
    }
}
