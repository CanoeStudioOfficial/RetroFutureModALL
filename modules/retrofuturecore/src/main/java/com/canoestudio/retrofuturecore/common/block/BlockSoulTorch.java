package com.canoestudio.retrofuturecore.common.block;

import java.util.Random;
import net.minecraft.block.BlockTorch;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.common.RFCCreativeTab;

public final class BlockSoulTorch extends BlockTorch {
    public BlockSoulTorch() {
        setRegistryName(com.canoestudio.retrofuturecore.api.netherupdate.NetherUpdateContentSupport.MODID, "soul_torch");
        setTranslationKey(com.canoestudio.retrofuturecore.api.netherupdate.NetherUpdateContentSupport.MODID + ".soul_torch");
        setCreativeTab(RFCCreativeTab.INSTANCE);
        setHardness(0.0F);
        setSoundType(net.minecraft.block.SoundType.WOOD);
        setLightLevel(10.0F / 15.0F);
    }

    @Override
    public void randomDisplayTick(IBlockState state, World world, BlockPos pos, Random random) {
        EnumFacing facing = state.getValue(FACING);
        double x = pos.getX() + 0.5D;
        double y = pos.getY() + 0.7D;
        double z = pos.getZ() + 0.5D;
        if (facing.getAxis().isHorizontal()) {
            x -= facing.getXOffset() * 0.27D;
            y += 0.22D;
            z -= facing.getZOffset() * 0.27D;
        }
        world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, x, y, z, 0.0D, 0.0D, 0.0D);
        RetrofutureCore.proxy.spawnSoulFlameParticle(world, x, y, z);
    }
}
