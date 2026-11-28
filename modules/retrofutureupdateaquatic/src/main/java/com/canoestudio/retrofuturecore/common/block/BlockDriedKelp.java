package com.canoestudio.retrofuturecore.common.block;

import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.common.RFCCreativeTab;
import com.canoestudio.retrofutureupdateaquatic.AquaticCreativeTab;
import com.canoestudio.retrofutureupdateaquatic.Tags;

public class BlockDriedKelp extends Block {
    public BlockDriedKelp() {
        super(Material.WOOD, MapColor.GREEN);
        setRegistryName(Tags.MOD_ID, "dried_kelp_block");
        setTranslationKey(Tags.MOD_ID + ".dried_kelp_block");
        setCreativeTab(AquaticCreativeTab.INSTANCE);
        setHardness(0.5F);
        setResistance(25.0F / 6.0F);
        setSoundType(SoundType.PLANT);
    }
}
