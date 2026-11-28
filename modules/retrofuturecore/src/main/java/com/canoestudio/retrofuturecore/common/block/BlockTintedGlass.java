package com.canoestudio.retrofuturecore.common.block;

import java.util.Random;

import net.minecraft.block.BlockGlass;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLiving;
import net.minecraft.item.Item;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.api.lushcave.LushCavesContentSupport;
import com.canoestudio.retrofuturecore.common.RFCCreativeTab;

public class BlockTintedGlass extends BlockGlass {
    public BlockTintedGlass() {
        super(Material.GLASS, false);
        setRegistryName(LushCavesContentSupport.MODID, "tinted_glass");
        setTranslationKey(LushCavesContentSupport.MODID + ".tinted_glass");
        setCreativeTab(RFCCreativeTab.INSTANCE);
        setHardness(0.3F);
        setSoundType(SoundType.GLASS);
        setLightOpacity(255);
    }

    @Override
    public Item getItemDropped(IBlockState state, Random random, int fortune) {
        return Item.getItemFromBlock(this);
    }

    @Override
    public int quantityDropped(Random random) {
        return 1;
    }

    @Override
    public BlockRenderLayer getRenderLayer() {
        return BlockRenderLayer.TRANSLUCENT;
    }

    @Override
    public boolean canCreatureSpawn(IBlockState state, IBlockAccess world, BlockPos pos,
                                    EntityLiving.SpawnPlacementType type) {
        return false;
    }
}
