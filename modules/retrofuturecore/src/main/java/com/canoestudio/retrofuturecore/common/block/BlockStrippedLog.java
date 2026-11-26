package com.canoestudio.retrofuturecore.common.block;

import net.minecraft.block.BlockRotatedPillar;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.util.EnumFacing;

import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.common.RFCCreativeTab;

public class BlockStrippedLog extends BlockRotatedPillar {
    public BlockStrippedLog(String name, MapColor mapColor) {
        super(Material.WOOD, mapColor);
        setRegistryName(RetrofutureCore.MODID, name);
        setTranslationKey(RetrofutureCore.MODID + "." + name);
        setCreativeTab(RFCCreativeTab.INSTANCE);
        setHardness(2.0F);
        setResistance(10.0F / 3.0F);
        setSoundType(SoundType.WOOD);
        setDefaultState(blockState.getBaseState().withProperty(AXIS, EnumFacing.Axis.Y));
    }
}
