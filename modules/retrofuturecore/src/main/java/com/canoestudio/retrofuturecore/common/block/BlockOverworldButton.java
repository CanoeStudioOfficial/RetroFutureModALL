package com.canoestudio.retrofuturecore.common.block;

import net.minecraft.block.BlockButtonWood;
import net.minecraft.block.SoundType;

import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.common.RFCCreativeTab;

public class BlockOverworldButton extends BlockButtonWood {
    public BlockOverworldButton(String name) {
        super();
        setRegistryName(RetrofutureCore.MODID, name);
        setTranslationKey(RetrofutureCore.MODID + "." + name);
        setCreativeTab(RFCCreativeTab.INSTANCE);
        setHardness(0.5F);
        setSoundType(SoundType.WOOD);
    }
}
