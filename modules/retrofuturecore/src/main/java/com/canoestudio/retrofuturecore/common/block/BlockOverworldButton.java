package com.canoestudio.retrofuturecore.common.block;

import net.minecraft.block.BlockButtonWood;
import net.minecraft.block.SoundType;

import com.canoestudio.retrofuturecore.RetrofutureCore;

public class BlockOverworldButton extends BlockButtonWood {
    public BlockOverworldButton(String name) {
        super();
        setRegistryName(RetrofutureCore.MODID, name);
        setTranslationKey(RetrofutureCore.MODID + "." + name);
        setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
        setHardness(0.5F);
        setSoundType(SoundType.WOOD);
    }
}
