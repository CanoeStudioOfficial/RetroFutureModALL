package com.canoestudio.retrofuturethewildupdate;

import com.canoestudio.retrofuturethewildupdate.block.WildMudBlock;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.items.ItemHandlerHelper;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class WildMudInteractions {
    private WildMudInteractions() {
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onDirtMoistened(PlayerInteractEvent.RightClickBlock event) {
        EnumFacing face = event.getFace();
        if (face == null || face == EnumFacing.DOWN
                || event.getUseBlock() == Event.Result.DENY
                || event.getUseItem() == Event.Result.DENY
                || !WildMudBlock.moisten(event.getWorld(), event.getPos(),
                        event.getItemStack())) {
            return;
        }
        if (!event.getWorld().isRemote) {
            consumeWaterBottle(event);
        }
        event.setCanceled(true);
        event.setCancellationResult(EnumActionResult.SUCCESS);
    }

    private static void consumeWaterBottle(
            PlayerInteractEvent.RightClickBlock event) {
        EntityPlayer player = event.getEntityPlayer();
        if (player.capabilities.isCreativeMode) {
            return;
        }
        ItemStack held = event.getItemStack();
        held.shrink(1);
        ItemStack bottle = new ItemStack(Items.GLASS_BOTTLE);
        if (held.isEmpty()) {
            player.setHeldItem(event.getHand(), bottle);
        } else {
            ItemHandlerHelper.giveItemToPlayer(player, bottle);
        }
    }
}
