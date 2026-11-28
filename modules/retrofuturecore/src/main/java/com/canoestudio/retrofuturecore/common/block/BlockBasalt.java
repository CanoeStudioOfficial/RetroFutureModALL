package com.canoestudio.retrofuturecore.common.block;

import net.minecraft.block.BlockRotatedPillar;
import net.minecraft.block.material.Material;
import net.minecraft.block.material.MapColor;
import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.common.RFCCreativeTab;
import com.canoestudio.retrofuturecore.common.registry.RFCSounds;

public final class BlockBasalt extends BlockRotatedPillar {
    public BlockBasalt(String name) {
        super(Material.ROCK,MapColor.BLACK);
        setDefaultState(blockState.getBaseState().withProperty(AXIS, net.minecraft.util.EnumFacing.Axis.Y));
        setRegistryName(com.canoestudio.retrofuturecore.api.netherupdate.NetherUpdateContentSupport.MODID,name);
        setTranslationKey(com.canoestudio.retrofuturecore.api.netherupdate.NetherUpdateContentSupport.MODID+"."+name);
        setCreativeTab(RFCCreativeTab.INSTANCE);
        setHardness(1.25F);setResistance(7.0F);
        setHarvestLevel("pickaxe",0);setSoundType(RFCSounds.BASALT);
    }
}
