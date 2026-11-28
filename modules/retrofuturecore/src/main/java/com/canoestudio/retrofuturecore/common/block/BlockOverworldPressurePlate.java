package com.canoestudio.retrofuturecore.common.block;

import net.minecraft.block.BlockPressurePlate;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;

import com.canoestudio.retrofuturecore.RetrofutureCore;

public class BlockOverworldPressurePlate extends BlockPressurePlate {
    public BlockOverworldPressurePlate(String name) {
        super(Material.WOOD, Sensitivity.EVERYTHING);
        setRegistryName(RetrofutureCore.MODID, name);
        setTranslationKey(RetrofutureCore.MODID + "." + name);
        setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
        setHardness(0.5F);
        setSoundType(SoundType.WOOD);
    }
}
