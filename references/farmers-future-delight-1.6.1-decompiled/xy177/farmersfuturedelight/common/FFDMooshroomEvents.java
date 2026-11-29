/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.passive.EntityMooshroom
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Items
 *  net.minecraft.init.SoundEvents
 *  net.minecraft.item.ItemStack
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.world.WorldServer
 *  net.minecraftforge.event.entity.EntityStruckByLightningEvent
 *  net.minecraftforge.event.entity.living.BabyEntitySpawnEvent
 *  net.minecraftforge.event.entity.player.PlayerEvent$StartTracking
 *  net.minecraftforge.event.entity.player.PlayerInteractEvent$EntityInteract
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package xy177.farmersfuturedelight.common;

import net.minecraft.entity.passive.EntityMooshroom;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Items;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.entity.EntityStruckByLightningEvent;
import net.minecraftforge.event.entity.living.BabyEntitySpawnEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xy177.farmersfuturedelight.common.entity.FFDMooshroomData;
import xy177.farmersfuturedelight.common.network.FFDNetwork;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDMooshroomEvents {
    private FFDMooshroomEvents() {
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onLightningStrike(EntityStruckByLightningEvent event) {
        if (event.isCanceled() || !(event.getEntity() instanceof EntityMooshroom)) {
            return;
        }
        EntityMooshroom mooshroom = (EntityMooshroom)event.getEntity();
        if (FFDMooshroomData.wasStruckBy(mooshroom, event.getLightning().func_110124_au())) {
            return;
        }
        FFDMooshroomData.setBrown(mooshroom, !FFDMooshroomData.isBrown(mooshroom));
        FFDNetwork.sendMooshroomState(mooshroom, FFDMooshroomData.isBrown(mooshroom));
        mooshroom.func_184185_a(FFDSounds.MOOSHROOM_CONVERT, 2.0f, 1.0f);
    }

    @SubscribeEvent
    public static void onBabyMooshroomSpawn(BabyEntitySpawnEvent event) {
        boolean secondBrown;
        if (!(event.getChild() instanceof EntityMooshroom && event.getParentA() instanceof EntityMooshroom && event.getParentB() instanceof EntityMooshroom)) {
            return;
        }
        EntityMooshroom child = (EntityMooshroom)event.getChild();
        EntityMooshroom first = (EntityMooshroom)event.getParentA();
        EntityMooshroom second = (EntityMooshroom)event.getParentB();
        boolean firstBrown = FFDMooshroomData.isBrown(first);
        boolean childBrown = firstBrown == (secondBrown = FFDMooshroomData.isBrown(second)) ? (first.func_70681_au().nextInt(1024) == 0 ? !firstBrown : firstBrown) : (first.func_70681_au().nextBoolean() ? firstBrown : secondBrown);
        FFDMooshroomData.setBrown(child, childBrown);
    }

    @SubscribeEvent
    public static void onStartTrackingMooshroom(PlayerEvent.StartTracking event) {
        if (event.getEntityPlayer() instanceof EntityPlayerMP && event.getTarget() instanceof EntityMooshroom) {
            EntityMooshroom mooshroom = (EntityMooshroom)event.getTarget();
            FFDNetwork.sendMooshroomState((EntityPlayerMP)event.getEntityPlayer(), mooshroom, FFDMooshroomData.isBrown(mooshroom));
        }
    }

    @SubscribeEvent(priority=EventPriority.HIGH)
    public static void onMooshroomInteraction(PlayerInteractEvent.EntityInteract event) {
        if (!(event.getTarget() instanceof EntityMooshroom)) {
            return;
        }
        EntityMooshroom mooshroom = (EntityMooshroom)event.getTarget();
        EntityPlayer player = event.getEntityPlayer();
        ItemStack held = event.getItemStack();
        if (held.func_77973_b() == Items.field_151054_z && mooshroom.func_70874_b() >= 0) {
            event.setCanceled(true);
            event.setCancellationResult(EnumActionResult.SUCCESS);
            if (!event.getWorld().field_72995_K) {
                boolean suspicious;
                PotionEffect stored = FFDMooshroomData.getStewEffect(mooshroom);
                ItemStack result = stored == null ? ItemStack.field_190927_a : FFDMooshroomData.createStew(stored);
                boolean bl = suspicious = !result.func_190926_b();
                if (result.func_190926_b()) {
                    result = new ItemStack(Items.field_151009_A);
                }
                FFDMooshroomData.clearStewEffect(mooshroom);
                FFDMooshroomEvents.giveStew(player, event.getHand(), held, result);
                if (suspicious) {
                    mooshroom.func_184185_a(FFDSounds.MOOSHROOM_SUSPICIOUS_MILK, 1.0f, 1.0f);
                } else {
                    mooshroom.func_184185_a(SoundEvents.field_187564_an, 1.0f, 1.0f);
                }
            }
            return;
        }
        if (!FFDMooshroomData.isBrown(mooshroom) || mooshroom.func_70874_b() < 0) {
            return;
        }
        PotionEffect effect = FFDMooshroomData.getFlowerEffect(held);
        if (effect == null || FFDItems.effectiveItem(FFDItems.SUSPICIOUS_STEW) == null) {
            return;
        }
        event.setCanceled(true);
        event.setCancellationResult(EnumActionResult.SUCCESS);
        if (event.getWorld().field_72995_K) {
            return;
        }
        if (FFDMooshroomData.getStewEffect(mooshroom) != null) {
            WorldServer world = (WorldServer)event.getWorld();
            FFDMooshroomEvents.spawnMooshroomParticles(world, mooshroom, EnumParticleTypes.SMOKE_NORMAL, 2, 0);
            return;
        }
        if (!player.field_71075_bZ.field_75098_d) {
            held.func_190918_g(1);
        }
        FFDMooshroomData.setStewEffect(mooshroom, effect);
        FFDMooshroomEvents.spawnMooshroomParticles((WorldServer)event.getWorld(), mooshroom, EnumParticleTypes.SPELL_MOB, 4, -1);
        mooshroom.func_184185_a(FFDSounds.MOOSHROOM_EAT, 2.0f, 1.0f);
    }

    private static void spawnMooshroomParticles(WorldServer world, EntityMooshroom mooshroom, EnumParticleTypes type, int count, int color) {
        for (int i = 0; i < count; ++i) {
            double x = mooshroom.field_70165_t + mooshroom.func_70681_au().nextDouble() / 2.0;
            double y = mooshroom.field_70163_u + (double)mooshroom.field_70131_O * 0.5;
            double z = mooshroom.field_70161_v + mooshroom.func_70681_au().nextDouble() / 2.0;
            double verticalSpeed = mooshroom.func_70681_au().nextDouble() / 5.0;
            if (type == EnumParticleTypes.SPELL_MOB) {
                world.func_175739_a(type, x, y, z, 0, 0.0, verticalSpeed, 0.0, 1.0, new int[]{color});
                continue;
            }
            world.func_175739_a(type, x, y, z, 0, 0.0, verticalSpeed, 0.0, 1.0, new int[0]);
        }
    }

    private static void giveStew(EntityPlayer player, EnumHand hand, ItemStack bowl, ItemStack stew) {
        if (player.field_71075_bZ.field_75098_d) {
            if (!player.field_71071_by.func_70441_a(stew)) {
                player.func_71019_a(stew, false);
            }
            return;
        }
        if (bowl.func_190916_E() == 1) {
            player.func_184611_a(hand, stew);
            return;
        }
        bowl.func_190918_g(1);
        if (!player.field_71071_by.func_70441_a(stew)) {
            player.func_71019_a(stew, false);
        }
    }
}

