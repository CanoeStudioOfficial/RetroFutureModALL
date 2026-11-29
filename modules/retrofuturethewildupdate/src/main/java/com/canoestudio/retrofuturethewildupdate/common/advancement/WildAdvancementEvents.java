package com.canoestudio.retrofuturethewildupdate.common.advancement;

import java.util.UUID;

import com.canoestudio.retrofuturethewildupdate.Tags;
import com.canoestudio.retrofuturethewildupdate.WildAdvancements;
import com.canoestudio.retrofuturethewildupdate.common.entity.EntityAllay;
import com.canoestudio.retrofuturethewildupdate.common.entity.EntityFrog;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Items;
import net.minecraft.util.EnumActionResult;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class WildAdvancementEvents {
    private WildAdvancementEvents() {
    }

    @SubscribeEvent
    public static void onItemPickup(EntityItemPickupEvent event) {
        if (!(event.getEntityPlayer() instanceof EntityPlayerMP)
                || !(event.getEntityPlayer().world instanceof WorldServer)
                || event.getItem().getItem().isEmpty()) {
            return;
        }
        EntityPlayerMP player = (EntityPlayerMP) event.getEntityPlayer();
        EntityItem item = event.getItem();
        String thrower = item == null ? null : item.getThrower();
        if (thrower == null || thrower.length() != 36) {
            return;
        }
        try {
            Entity entity = ((WorldServer) player.world)
                    .getEntityFromUuid(UUID.fromString(thrower));
            if (entity instanceof EntityAllay) {
                WildAdvancements.ALLAY_DELIVER_ITEM_TO_PLAYER.trigger(
                        player);
            }
        } catch (IllegalArgumentException ignored) {
        }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onFrogLeash(PlayerInteractEvent.EntityInteract event) {
        if (!(event.getTarget() instanceof EntityFrog)
                || event.getItemStack().getItem() != Items.LEAD
                || !(event.getEntityPlayer() instanceof EntityPlayerMP)) {
            return;
        }
        EntityFrog frog = (EntityFrog) event.getTarget();
        if (frog.isEntityAlive() && !frog.getLeashed()) {
            WildAdvancements.LEASH_FROG_VARIANT.trigger(
                    (EntityPlayerMP) event.getEntityPlayer(),
                    frog.getVariant().id);
        }
    }
}
