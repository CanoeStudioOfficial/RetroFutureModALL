package com.canoestudio.retrofuturecore.common.block;

import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.common.RFCCreativeTab;

public class BlockFutureMetal extends Block {
    public BlockFutureMetal(String name, int harvestLevel) {
        super(Material.IRON);
        setRegistryName(RetrofutureCore.MODID, name);
        setTranslationKey(RetrofutureCore.MODID + "." + name);
        setCreativeTab(RFCCreativeTab.INSTANCE);
        setHardness(5.0F);
        setResistance(6.0F / 3.0F);
        setSoundType(SoundType.STONE);
        setHarvestLevel("pickaxe", harvestLevel);
    }
}
