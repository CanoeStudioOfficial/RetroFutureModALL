/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.entity.projectile.EntityArrow
 *  net.minecraft.entity.projectile.EntityFireball
 *  net.minecraft.entity.projectile.EntityThrowable
 *  net.minecraft.inventory.EntityEquipmentSlot$Type
 *  net.minecraft.item.EnumAction
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.util.math.RayTraceResult$Type
 *  net.minecraft.world.World
 *  net.minecraftforge.common.util.BlockSnapshot
 *  net.minecraftforge.event.entity.EntityMountEvent
 *  net.minecraftforge.event.entity.ProjectileImpactEvent
 *  net.minecraftforge.event.entity.living.LivingDamageEvent
 *  net.minecraftforge.event.entity.living.LivingDeathEvent
 *  net.minecraftforge.event.entity.living.LivingEntityUseItemEvent$Finish
 *  net.minecraftforge.event.entity.living.LivingEquipmentChangeEvent
 *  net.minecraftforge.event.entity.living.LivingFallEvent
 *  net.minecraftforge.event.world.BlockEvent$BreakEvent
 *  net.minecraftforge.event.world.BlockEvent$EntityMultiPlaceEvent
 *  net.minecraftforge.event.world.BlockEvent$EntityPlaceEvent
 *  net.minecraftforge.event.world.ExplosionEvent$Detonate
 *  net.minecraftforge.event.world.NoteBlockEvent$Play
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package com.canoestudio.retrofuturethewildupdate.common.vibration;

import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.EnumAction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraftforge.common.util.BlockSnapshot;
import net.minecraftforge.event.entity.EntityMountEvent;
import net.minecraftforge.event.entity.ProjectileImpactEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.minecraftforge.event.entity.living.LivingEquipmentChangeEvent;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.event.world.ExplosionEvent;
import net.minecraftforge.event.world.NoteBlockEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.canoestudio.retrofuturethewildupdate.common.vibration.WildVibrations;

@Mod.EventBusSubscriber(modid="retrofuturethewildupdate")
public final class WildVibrationEvents {
    private WildVibrationEvents() {
    }

    public static void onStep(Entity entity, BlockPos ground) {
        World world = entity.world;
        if (!WildVibrations.hasReceivers(world) || entity.isSneaking()) {
            return;
        }
        IBlockState state = world.getBlockState(ground);
        if (!WildVibrations.dampens(world.getBlockState(ground.up()))) {
            WildVibrations.emit(world, WildVibrations.Event.STEP, entity.getPositionVector(), entity, state);
        }
    }

    public static void onSneakingMovementStep(Entity entity, boolean grounded, double verticalMovement) {
        if (grounded || !(entity instanceof EntityPlayerMP) || !entity.isSneaking() || !WildVibrations.hasReceivers(entity.world)) {
            return;
        }
        EntityPlayerMP player = (EntityPlayerMP)entity;
        if (player.capabilities.isFlying || player.isSpectator()) {
            return;
        }
        if (verticalMovement == 0.0 || player.isOnLadder()) {
            WildVibrations.emit(player.world, WildVibrations.Event.STEP, player.getPositionVector(), (Entity)player, null);
        } else if (player.isInWater()) {
            WildVibrations.emit(player.world, WildVibrations.Event.SWIM, player.getPositionVector(), (Entity)player, null);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onPlace(BlockEvent.EntityPlaceEvent event) {
        World world = event.getWorld();
        if (!WildVibrations.hasReceivers(world)) {
            return;
        }
        if (event instanceof BlockEvent.EntityMultiPlaceEvent) {
            for (BlockSnapshot snapshot : ((BlockEvent.EntityMultiPlaceEvent)event).getReplacedBlockSnapshots()) {
                WildVibrations.emit(world, WildVibrations.Event.BLOCK_PLACE, snapshot.getPos(), event.getEntity(), snapshot.getCurrentBlock());
            }
        } else {
            WildVibrations.emit(world, WildVibrations.Event.BLOCK_PLACE, event.getPos(), event.getEntity(), event.getPlacedBlock());
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onBreak(BlockEvent.BreakEvent event) {
        WildVibrations.emit(event.getWorld(), WildVibrations.Event.BLOCK_DESTROY, event.getPos(), (Entity)event.getPlayer(), event.getState());
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onNote(NoteBlockEvent.Play event) {
        WildVibrations.emit(event.getWorld(), WildVibrations.Event.NOTE_BLOCK_PLAY, event.getPos(), null, event.getState());
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onProjectileLand(ProjectileImpactEvent event) {
        Entity source;
        Entity projectile = event.getEntity();
        if (!WildVibrations.hasReceivers(projectile.world)) {
            return;
        }
        RayTraceResult hit = event.getRayTraceResult();
        if (hit == null || hit.typeOfHit == RayTraceResult.Type.MISS) {
            return;
        }
        source = projectile instanceof EntityArrow
                ? ((EntityArrow) projectile).shootingEntity
                : projectile instanceof EntityThrowable
                        ? ((EntityThrowable) projectile).getThrower()
                        : projectile instanceof EntityFireball
                                ? ((EntityFireball) projectile).shootingEntity
                                : projectile;
        if (hit.typeOfHit == RayTraceResult.Type.BLOCK) {
            WildVibrations.emit(projectile.world, WildVibrations.Event.PROJECTILE_LAND, hit.getBlockPos(), source, projectile.world.getBlockState(hit.getBlockPos()));
        } else if (hit.entityHit != null) {
            WildVibrations.emit(projectile.world, WildVibrations.Event.PROJECTILE_LAND, hit.entityHit.getPositionVector(), source, null);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onFall(LivingFallEvent event) {
        EntityLivingBase entity = event.getEntityLiving();
        if (!WildVibrations.hasReceivers(entity.world) || event.getDistance() <= 0.0f) {
            return;
        }
        BlockPos ground = new BlockPos(entity.posX, entity.posY - 0.2, entity.posZ);
        if (entity.isSneaking() || !WildVibrations.dampens(entity.world.getBlockState(ground.up()))) {
            WildVibrations.emit(entity.world, WildVibrations.Event.HIT_GROUND, entity.getPositionVector(), (Entity)entity, entity.world.getBlockState(ground));
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onDamage(LivingDamageEvent event) {
        if (event.getAmount() > 0.0f) {
            WildVibrationEvents.emit((Entity)event.getEntityLiving(), WildVibrations.Event.ENTITY_DAMAGE);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onDeath(LivingDeathEvent event) {
        WildVibrationEvents.emit((Entity)event.getEntityLiving(), WildVibrations.Event.ENTITY_DIE);
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onConsumption(LivingEntityUseItemEvent.Finish event) {
        EnumAction action = event.getItem().getItemUseAction();
        if (action == EnumAction.EAT || action == EnumAction.DRINK) {
            WildVibrationEvents.emit((Entity)event.getEntityLiving(), action == EnumAction.EAT ? WildVibrations.Event.EAT : WildVibrations.Event.DRINK);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onEquipment(LivingEquipmentChangeEvent event) {
        if (event.getSlot().getSlotType() == EntityEquipmentSlot.Type.ARMOR) {
            WildVibrationEvents.emit((Entity)event.getEntityLiving(), event.getTo().isEmpty() ? WildVibrations.Event.UNEQUIP : WildVibrations.Event.EQUIP);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onMount(EntityMountEvent event) {
        WildVibrationEvents.emit(event.getEntityMounting(), event.isMounting() ? WildVibrations.Event.ENTITY_MOUNT : WildVibrations.Event.ENTITY_DISMOUNT);
    }

    @SubscribeEvent
    public static void onExplosion(ExplosionEvent.Detonate event) {
        World world = event.getWorld();
        if (WildVibrations.hasReceivers(world)) {
            WildVibrations.emit(world, WildVibrations.Event.EXPLODE, event.getExplosion().getPosition(), (Entity)event.getExplosion().getExplosivePlacedBy(), null);
        }
    }

    public static void emit(Entity source, WildVibrations.Event event) {
        if (WildVibrations.hasReceivers(source.world)) {
            WildVibrations.emit(source.world, event, source.getPositionVector(), source, null);
        }
    }
}

