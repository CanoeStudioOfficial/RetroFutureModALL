package com.canoestudio.retrofutureupdateaquatic;

import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID, value = Side.CLIENT)
public final class BubbleColumnClientEvents {
    private static EntityPlayerSP lastPlayer;
    private static boolean wasInColumn;

    private BubbleColumnClientEvents() {
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        Minecraft minecraft = Minecraft.getMinecraft();
        if (event.phase != TickEvent.Phase.END || minecraft.isGamePaused()) {
            return;
        }
        EntityPlayerSP player = minecraft.player;
        boolean firstTick = player != lastPlayer;
        if (firstTick || player == null) {
            wasInColumn = false;
            lastPlayer = player;
        }
        if (player == null || minecraft.world == null) {
            return;
        }
        AxisAlignedBB box = player.getEntityBoundingBox().grow(0.0D, -0.4F, 0.0D)
                .shrink(1.0E-6D);
        BlockPos min = new BlockPos(box.minX, box.minY, box.minZ);
        BlockPos max = new BlockPos(box.maxX, box.maxY, box.maxZ);
        IBlockState column = null;
        if (player.world.isAreaLoaded(min, max)) {
            for (BlockPos pos : BlockPos.getAllInBox(min, max)) {
                IBlockState state = player.world.getBlockState(pos);
                if (state.getBlock() == AquaticBlocks.BUBBLE_COLUMN) {
                    column = state;
                    break;
                }
            }
        }
        if (column != null && !wasInColumn && !firstTick && !player.isSpectator()) {
            player.playSound(column.getValue(BubbleColumnBlock.DRAG)
                    ? AquaticSounds.BUBBLE_COLUMN_WHIRLPOOL_INSIDE
                    : AquaticSounds.BUBBLE_COLUMN_UPWARDS_INSIDE, 1.0F, 1.0F);
        }
        wasInColumn = column != null;
    }
}
