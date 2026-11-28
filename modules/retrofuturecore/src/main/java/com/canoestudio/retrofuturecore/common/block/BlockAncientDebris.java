package com.canoestudio.retrofuturecore.common.block;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.common.RFCCreativeTab;
import com.canoestudio.retrofuturecore.common.registry.RFCSounds;

public final class BlockAncientDebris extends Block {
    public BlockAncientDebris() {
        super(Material.ROCK);
        setRegistryName(com.canoestudio.retrofuturecore.api.netherupdate.NetherUpdateContentSupport.MODID, "ancient_debris");
        setTranslationKey(com.canoestudio.retrofuturecore.api.netherupdate.NetherUpdateContentSupport.MODID + ".ancient_debris");
        setCreativeTab(RFCCreativeTab.INSTANCE);
        setHardness(30.0F);
        setResistance(1200.0F);
        setHarvestLevel("pickaxe", 3);
        setSoundType(RFCSounds.ANCIENT_DEBRIS);
    }
}
