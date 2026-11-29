/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.EntityAgeable
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.passive.AbstractHorse
 *  net.minecraft.entity.passive.EntityAnimal
 *  net.minecraft.entity.passive.EntitySkeletonHorse
 *  net.minecraft.entity.passive.EntitySquid
 *  net.minecraft.entity.passive.EntityTameable
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.entity.passive.EntityZombieHorse
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.SoundCategory
 *  net.minecraftforge.event.entity.EntityJoinWorldEvent
 *  net.minecraftforge.event.entity.living.LivingEvent$LivingUpdateEvent
 *  net.minecraftforge.event.entity.player.PlayerEvent$StartTracking
 *  net.minecraftforge.event.entity.player.PlayerInteractEvent$EntityInteract
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package xy177.farmersfuturedelight.common.entity;

import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.AbstractHorse;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntitySkeletonHorse;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.passive.EntityTameable;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.passive.EntityZombieHorse;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.SoundCategory;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xy177.farmersfuturedelight.FarmerFutureDelight;
import xy177.farmersfuturedelight.common.entity.EntityGlowSquid;
import xy177.farmersfuturedelight.common.entity.EntityTadpole;
import xy177.farmersfuturedelight.common.network.FFDNetwork;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.core.FFDSquidAgeHooks;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDAgeLock {
    private static final String LOCKED = "ffdAgeLocked";
    private static final String TIMER = "ffdAgeLockFeedback";

    private FFDAgeLock() {
    }

    public static boolean isLocked(EntityLivingBase entity) {
        return entity.getEntityData().func_74767_n(LOCKED);
    }

    public static int feedbackTicks(EntityLivingBase entity) {
        return entity.getEntityData().func_74762_e(TIMER);
    }

    public static void applyState(EntityLivingBase entity, boolean locked, int timer) {
        entity.getEntityData().func_74757_a(LOCKED, locked);
        entity.getEntityData().func_74768_a(TIMER, Math.max(0, Math.min(40, timer)));
    }

    public static void advanceAge(EntityAgeable entity, int age) {
        if (!FFDAgeLock.isLocked((EntityLivingBase)entity) || entity.func_70874_b() >= 0) {
            entity.func_70873_a(age);
        }
    }

    public static boolean canGrow(EntityAgeable entity) {
        return entity.func_70631_g_() && !FFDAgeLock.isLocked((EntityLivingBase)entity);
    }

    public static boolean canLock(EntityLivingBase entity) {
        return entity.func_70089_S() && entity.func_70631_g_() && !entity.func_70662_br() && !(entity instanceof EntityVillager) && !(entity instanceof EntityZombieHorse) && !(entity instanceof EntitySkeletonHorse) && (entity instanceof EntityAgeable || entity instanceof EntityTadpole || entity.getClass() == EntitySquid.class || entity.getClass() == EntityGlowSquid.class);
    }

    public static void setAge(EntityLivingBase entity, int age) {
        if (entity instanceof EntityAgeable) {
            ((EntityAgeable)entity).func_70873_a(age);
        } else if (entity instanceof EntityGlowSquid) {
            ((EntityGlowSquid)entity).setGrowingAge(age);
        } else if (entity instanceof EntityTadpole) {
            ((EntityTadpole)entity).setAge(24000 + age);
        } else if (entity.getClass() == EntitySquid.class) {
            FFDSquidAgeHooks.setAge((EntitySquid)entity, age);
        }
    }

    @SubscribeEvent(priority=EventPriority.HIGH)
    public static void interact(PlayerInteractEvent.EntityInteract event) {
        if (!(event.getTarget() instanceof EntityLiving)) {
            return;
        }
        EntityLiving entity = (EntityLiving)event.getTarget();
        ItemStack held = event.getItemStack();
        if (!held.func_190926_b() && held.func_77973_b() == FFDItems.effectiveItem(FFDItems.GOLDEN_DANDELION) && FFDAgeLock.canLock((EntityLivingBase)entity) && FFDAgeLock.feedbackTicks((EntityLivingBase)entity) == 0) {
            if (!entity.field_70170_p.field_72995_K) {
                boolean locked = !FFDAgeLock.isLocked((EntityLivingBase)entity);
                FFDAgeLock.setAge((EntityLivingBase)entity, -24000);
                FFDAgeLock.applyState((EntityLivingBase)entity, locked, 40);
                if (locked) {
                    entity.func_110163_bv();
                }
                if (!event.getEntityPlayer().field_71075_bZ.field_75098_d) {
                    held.func_190918_g(1);
                }
                entity.field_70170_p.func_184148_a(null, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, locked ? FFDSounds.GOLDEN_DANDELION_USE : FFDSounds.GOLDEN_DANDELION_UNUSE, SoundCategory.PLAYERS, 1.0f, 1.0f);
                FFDNetwork.sendAgeLockState((EntityLivingBase)entity);
            }
            event.setCanceled(true);
            event.setCancellationResult(EnumActionResult.SUCCESS);
        } else if (FFDAgeLock.isLocked((EntityLivingBase)entity) && entity instanceof EntityAnimal && !(entity instanceof AbstractHorse) && !(entity instanceof EntityTameable) && ((EntityAnimal)entity).func_70877_b(held)) {
            event.setCanceled(true);
            event.setCancellationResult(EnumActionResult.PASS);
        }
    }

    @SubscribeEvent
    public static void tick(LivingEvent.LivingUpdateEvent event) {
        EntityLivingBase entity = event.getEntityLiving();
        int timer = FFDAgeLock.feedbackTicks(entity);
        if (timer > 0) {
            if (entity.field_70170_p.field_72995_K && timer % 2 == 0) {
                FarmerFutureDelight.proxy.spawnAgeLockParticle(entity, FFDAgeLock.isLocked(entity));
            }
            entity.getEntityData().func_74768_a(TIMER, timer - 1);
        }
    }

    @SubscribeEvent
    public static void join(EntityJoinWorldEvent event) {
        if (event.getEntity() instanceof EntityLivingBase) {
            event.getEntity().getEntityData().func_82580_o(TIMER);
        }
    }

    @SubscribeEvent
    public static void track(PlayerEvent.StartTracking event) {
        if (event.getEntityPlayer() instanceof EntityPlayerMP && event.getTarget() instanceof EntityLivingBase && FFDAgeLock.isLocked((EntityLivingBase)event.getTarget())) {
            FFDNetwork.sendAgeLockState((EntityPlayerMP)event.getEntityPlayer(), (EntityLivingBase)event.getTarget());
        }
    }
}

