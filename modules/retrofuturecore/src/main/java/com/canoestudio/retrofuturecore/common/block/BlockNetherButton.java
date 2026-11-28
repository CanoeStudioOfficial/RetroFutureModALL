package com.canoestudio.retrofuturecore.common.block;

import net.minecraft.block.BlockButtonWood;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import javax.annotation.Nullable;

import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.common.RFCCreativeTab;
import com.canoestudio.retrofuturecore.common.registry.RFCSounds;

public class BlockNetherButton extends BlockButtonWood {
    public BlockNetherButton(String name) {
        super();
        setRegistryName(com.canoestudio.retrofuturecore.api.netherupdate.NetherUpdateContentSupport.MODID, name);
        setTranslationKey(com.canoestudio.retrofuturecore.api.netherupdate.NetherUpdateContentSupport.MODID + "." + name);
        setCreativeTab(RFCCreativeTab.INSTANCE);
        setHardness(0.5F);
        setSoundType(RFCSounds.NETHER_WOOD);
    }

    @Override
    protected void playClickSound(@Nullable EntityPlayer player, World world, BlockPos pos) {
        world.playSound(player, pos, RFCSounds.NETHER_WOOD_BUTTON_CLICK_ON,
                SoundCategory.BLOCKS, 1.0F, 1.0F);
    }

    @Override
    protected void playReleaseSound(World world, BlockPos pos) {
        world.playSound(null, pos, RFCSounds.NETHER_WOOD_BUTTON_CLICK_OFF,
                SoundCategory.BLOCKS, 1.0F, 1.0F);
    }
}
