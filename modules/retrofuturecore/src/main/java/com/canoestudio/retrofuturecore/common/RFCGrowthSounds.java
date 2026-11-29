package com.canoestudio.retrofuturecore.common;

import com.canoestudio.retrofuturecore.common.registry.RFCSounds;
import net.minecraft.block.SoundType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class RFCGrowthSounds {
    private RFCGrowthSounds() {
    }

    public static boolean onPlant(boolean placed, World world, BlockPos soil,
                                  EntityPlayer player) {
        if (!placed) {
            return false;
        }
        BlockPos pos = soil.up();
        IBlockState state = world.getBlockState(pos);
        SoundType sound = state.getBlock().getSoundType(state, world, pos, player);
        world.playSound(player, pos, sound.getPlaceSound(), SoundCategory.BLOCKS,
                (sound.getVolume() + 1.0F) / 2.0F, sound.getPitch() * 0.8F);
        return true;
    }

    public static boolean onBonemeal(boolean success, World world, BlockPos pos) {
        if (success && !world.isRemote) {
            world.playSound(null, pos, RFCSounds.BONE_MEAL_USE,
                    SoundCategory.BLOCKS, 1.0F, 1.0F);
        }
        return success;
    }
}
