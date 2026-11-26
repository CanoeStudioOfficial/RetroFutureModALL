package com.canoestudio.retrofuturecore.core;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.canoestudio.retrofuturecore.common.registry.RFCBlocks;
import com.canoestudio.retrofuturecore.common.registry.RFCSounds;

public final class RFCNoteBlockHooks {
    private RFCNoteBlockHooks() {
    }

    public static SoundEvent instrument(SoundEvent original, World world, BlockPos pos, int instrument) {
        Block base = world.getBlockState(pos.down()).getBlock();
        if (base == Blocks.IRON_BLOCK && instrument == 0) {
            return RFCSounds.NOTE_IRON_XYLOPHONE;
        }
        if (base == Blocks.SOUL_SAND && instrument == 2) {
            return RFCSounds.NOTE_COW_BELL;
        }
        if (base == RFCBlocks.PUMPKIN && instrument == 0) {
            return RFCSounds.NOTE_DIDGERIDOO;
        }
        if (base == Blocks.EMERALD_BLOCK && instrument == 0) {
            return RFCSounds.NOTE_BIT;
        }
        if (base == Blocks.HAY_BLOCK && instrument == 0) {
            return RFCSounds.NOTE_BANJO;
        }
        if (base == Blocks.GLOWSTONE && instrument == 3) {
            return RFCSounds.NOTE_PLING;
        }
        return original;
    }
}
