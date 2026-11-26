package com.canoestudio.retrofuturecore.common.block;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import com.canoestudio.retrofuturecore.common.registry.RFCStats;
import net.minecraft.world.World;
import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.common.network.RFCGuiHandler;

public class BlockSmithingTable extends BlockWorkstation {
    public BlockSmithingTable() {
        super("smithing_table");
    }

    @Override
    public boolean onBlockActivated(World world, BlockPos pos,
                                    net.minecraft.block.state.IBlockState state,
                                    EntityPlayer player, EnumHand hand, EnumFacing facing,
                                    float hitX, float hitY, float hitZ) {
        if (!world.isRemote) {
            player.openGui(RetrofutureCore.instance, RFCGuiHandler.SMITHING_TABLE,
                    world, pos.getX(), pos.getY(), pos.getZ());
            player.addStat(RFCStats.SMITHING_TABLE_INTERACTION);
        }
        return true;
    }
}
