package com.canoestudio.retrofuturecore.common.block;

import net.minecraft.block.BlockPressurePlate;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;

import com.canoestudio.retrofuturecore.RetroFutureCore;

public class BlockOverworldPressurePlate extends BlockPressurePlate {
    public BlockOverworldPressurePlate(String name) {
        super(Material.WOOD, Sensitivity.EVERYTHING);
        setRegistryName(RetroFutureCore.MODID, name);
        setTranslationKey(RetroFutureCore.MODID + "." + name);
        setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
        setHardness(0.5F);
        setSoundType(SoundType.WOOD);
    }
}
