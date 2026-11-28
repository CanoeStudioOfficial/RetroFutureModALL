package com.canoestudio.retrofuturecore.common.block;

import net.minecraft.block.BlockPressurePlate;
import net.minecraft.block.material.Material;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.common.RFCCreativeTab;
import com.canoestudio.retrofuturecore.common.registry.RFCSounds;

public class BlockNetherPressurePlate extends BlockPressurePlate {
    public BlockNetherPressurePlate(String name) {
        super(Material.WOOD, Sensitivity.EVERYTHING);
        setRegistryName(com.canoestudio.retrofuturecore.api.netherupdate.NetherUpdateContentSupport.MODID, name);
        setTranslationKey(com.canoestudio.retrofuturecore.api.netherupdate.NetherUpdateContentSupport.MODID + "." + name);
        setCreativeTab(RFCCreativeTab.INSTANCE);
        setHardness(0.5F);
        setSoundType(RFCSounds.NETHER_WOOD);
    }

    @Override
    protected void playClickOnSound(World world, BlockPos pos) {
        world.playSound(null, pos, RFCSounds.NETHER_WOOD_PRESSURE_PLATE_CLICK_ON,
                SoundCategory.BLOCKS, 1.0F, 1.0F);
    }

    @Override
    protected void playClickOffSound(World world, BlockPos pos) {
        world.playSound(null, pos, RFCSounds.NETHER_WOOD_PRESSURE_PLATE_CLICK_OFF,
                SoundCategory.BLOCKS, 1.0F, 1.0F);
    }
}
