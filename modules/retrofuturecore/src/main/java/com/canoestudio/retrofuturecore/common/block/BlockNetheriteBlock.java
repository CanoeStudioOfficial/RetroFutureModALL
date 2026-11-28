package com.canoestudio.retrofuturecore.common.block;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.common.RFCCreativeTab;

public final class BlockNetheriteBlock extends Block {
    public BlockNetheriteBlock() {
        super(Material.IRON);
        setRegistryName(com.canoestudio.retrofuturecore.api.netherupdate.NetherUpdateContentSupport.MODID, "netherite_block");
        setTranslationKey(com.canoestudio.retrofuturecore.api.netherupdate.NetherUpdateContentSupport.MODID + ".netherite_block");
        setCreativeTab(RFCCreativeTab.INSTANCE);
        setHardness(50.0F);
        setResistance(1200.0F);
        setHarvestLevel("pickaxe", 3);
        setSoundType(com.canoestudio.retrofuturecore.common.registry.RFCSounds.NETHERITE_BLOCK);
    }

    @Override
    public boolean isBeaconBase(IBlockAccess world, BlockPos pos, BlockPos beacon) {
        return true;
    }
}
