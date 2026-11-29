/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.monster.EntityPigZombie
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.inventory.ContainerChest
 *  net.minecraft.inventory.ContainerShulkerBox
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraftforge.event.entity.PlaySoundAtEntityEvent
 *  net.minecraftforge.event.entity.living.LivingEvent$LivingUpdateEvent
 *  net.minecraftforge.event.entity.player.PlayerContainerEvent$Open
 *  net.minecraftforge.event.world.BlockEvent$BreakEvent
 *  net.minecraftforge.fml.common.Loader
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package xy177.farmersfuturedelight.common;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ContainerChest;
import net.minecraft.inventory.ContainerShulkerBox;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.event.entity.PlaySoundAtEntityEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.player.PlayerContainerEvent;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.entity.EntityPiglin;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDPiglinEvents {
    private FFDPiglinEvents() {
    }

    public static boolean modernZombified() {
        if (FFDConfig.zombifiedPiglinMode == null || FFDConfig.zombifiedPiglinMode == FFDConfig.FeatureMode.DISABLED) {
            return false;
        }
        if (FFDConfig.zombifiedPiglinMode == FFDConfig.FeatureMode.ENABLED) {
            return true;
        }
        for (String provider : new String[]{"nb", "netherized"}) {
            if (!Loader.isModLoaded((String)provider) || !FFDConfig.isAutoCompatibilityEnabled("zombified_piglin", provider)) continue;
            return false;
        }
        return true;
    }

    public static float eyeHeight(float original, EntityPigZombie entity) {
        return FFDPiglinEvents.modernZombified() ? (entity.func_70631_g_() ? 0.78f : 1.79f) : original;
    }

    @SubscribeEvent
    public static void updateZombified(LivingEvent.LivingUpdateEvent event) {
        float height;
        if (!(event.getEntityLiving() instanceof EntityPigZombie) || !FFDPiglinEvents.modernZombified()) {
            return;
        }
        EntityPigZombie entity = (EntityPigZombie)event.getEntityLiving();
        float width = entity.func_70631_g_() ? 0.49f : 0.6f;
        float f = height = entity.func_70631_g_() ? 0.98f : 1.95f;
        if (entity.field_70130_N == width && entity.field_70131_O == height) {
            return;
        }
        entity.field_70130_N = width;
        entity.field_70131_O = height;
        double radius = (double)width / 2.0;
        entity.func_174826_a(new AxisAlignedBB(entity.field_70165_t - radius, entity.field_70163_u, entity.field_70161_v - radius, entity.field_70165_t + radius, entity.field_70163_u + (double)height, entity.field_70161_v + radius));
    }

    public static void angerNearby(EntityPlayer player, boolean sight) {
        if (player.field_70170_p.field_72995_K || player.func_184812_l_() || player.func_175149_v()) {
            return;
        }
        for (EntityPiglin piglin : player.field_70170_p.func_175647_a(EntityPiglin.class, player.func_174813_aQ().func_186662_g(16.0), entity -> !entity.func_70631_g_())) {
            if (sight && !piglin.func_70635_at().func_75522_a((Entity)player)) continue;
            piglin.angerAt((EntityLivingBase)player, true);
        }
    }

    @SubscribeEvent
    public static void open(PlayerContainerEvent.Open event) {
        if (event.getEntityPlayer().field_70170_p.field_72995_K) {
            return;
        }
        if (event.getContainer() instanceof ContainerChest || event.getContainer() instanceof ContainerShulkerBox) {
            FFDPiglinEvents.angerNearby(event.getEntityPlayer(), false);
        }
    }

    @SubscribeEvent
    public static void mine(BlockEvent.BreakEvent event) {
        if (event.isCanceled() || event.getWorld().field_72995_K) {
            return;
        }
        ResourceLocation id = event.getState().func_177230_c().getRegistryName();
        if (id == null) {
            return;
        }
        String path = id.func_110623_a();
        if (path.contains("gold_ore") || path.equals("gold_block") || path.equals("gilded_blackstone") || path.contains("chest") || path.equals("barrel") || path.contains("shulker_box")) {
            FFDPiglinEvents.angerNearby(event.getPlayer(), false);
        }
    }

    @SubscribeEvent
    public static void sound(PlaySoundAtEntityEvent event) {
        if (!(event.getEntity() instanceof EntityPigZombie) || !FFDPiglinEvents.modernZombified() || event.getSound() == null) {
            return;
        }
        String path = event.getSound().func_187503_a().func_110623_a();
        if (path.equals("entity.zombie_pig.ambient")) {
            event.setSound(FFDSounds.ZOMBIFIED_PIGLIN_AMBIENT);
        } else if (path.equals("entity.zombie_pig.angry")) {
            event.setSound(FFDSounds.ZOMBIFIED_PIGLIN_ANGRY);
        } else if (path.equals("entity.zombie_pig.hurt")) {
            event.setSound(FFDSounds.ZOMBIFIED_PIGLIN_HURT);
        } else if (path.equals("entity.zombie_pig.death")) {
            event.setSound(FFDSounds.ZOMBIFIED_PIGLIN_DEATH);
        }
    }
}

