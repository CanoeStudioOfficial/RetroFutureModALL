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
package xy177.farmersfuturedelight.common.vibration;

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
import xy177.farmersfuturedelight.common.vibration.FFDVibrations;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDVibrationEvents {
    private FFDVibrationEvents() {
    }

    public static void onStep(Entity entity, BlockPos ground) {
        World world = entity.field_70170_p;
        if (!FFDVibrations.hasReceivers(world) || entity.func_70093_af()) {
            return;
        }
        IBlockState state = world.func_180495_p(ground);
        if (!FFDVibrations.dampens(world.func_180495_p(ground.func_177984_a()))) {
            FFDVibrations.emit(world, FFDVibrations.Event.STEP, entity.func_174791_d(), entity, state);
        }
    }

    public static void onSneakingMovementStep(Entity entity, boolean grounded, double verticalMovement) {
        if (grounded || !(entity instanceof EntityPlayerMP) || !entity.func_70093_af() || !FFDVibrations.hasReceivers(entity.field_70170_p)) {
            return;
        }
        EntityPlayerMP player = (EntityPlayerMP)entity;
        if (player.field_71075_bZ.field_75100_b || player.func_175149_v()) {
            return;
        }
        if (verticalMovement == 0.0 || player.func_70617_f_()) {
            FFDVibrations.emit(player.field_70170_p, FFDVibrations.Event.STEP, player.func_174791_d(), (Entity)player, null);
        } else if (player.func_70090_H()) {
            FFDVibrations.emit(player.field_70170_p, FFDVibrations.Event.SWIM, player.func_174791_d(), (Entity)player, null);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onPlace(BlockEvent.EntityPlaceEvent event) {
        World world = event.getWorld();
        if (!FFDVibrations.hasReceivers(world)) {
            return;
        }
        if (event instanceof BlockEvent.EntityMultiPlaceEvent) {
            for (BlockSnapshot snapshot : ((BlockEvent.EntityMultiPlaceEvent)event).getReplacedBlockSnapshots()) {
                FFDVibrations.emit(world, FFDVibrations.Event.BLOCK_PLACE, snapshot.getPos(), event.getEntity(), snapshot.getCurrentBlock());
            }
        } else {
            FFDVibrations.emit(world, FFDVibrations.Event.BLOCK_PLACE, event.getPos(), event.getEntity(), event.getPlacedBlock());
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onBreak(BlockEvent.BreakEvent event) {
        FFDVibrations.emit(event.getWorld(), FFDVibrations.Event.BLOCK_DESTROY, event.getPos(), (Entity)event.getPlayer(), event.getState());
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onNote(NoteBlockEvent.Play event) {
        FFDVibrations.emit(event.getWorld(), FFDVibrations.Event.NOTE_BLOCK_PLAY, event.getPos(), null, event.getState());
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onProjectileLand(ProjectileImpactEvent event) {
        Entity source;
        Entity projectile = event.getEntity();
        if (!FFDVibrations.hasReceivers(projectile.field_70170_p)) {
            return;
        }
        RayTraceResult hit = event.getRayTraceResult();
        if (hit == null || hit.field_72313_a == RayTraceResult.Type.MISS) {
            return;
        }
        Object object = projectile instanceof EntityArrow ? ((EntityArrow)projectile).field_70250_c : (projectile instanceof EntityThrowable ? ((EntityThrowable)projectile).func_85052_h() : (source = projectile instanceof EntityFireball ? ((EntityFireball)projectile).field_70235_a : projectile));
        if (hit.field_72313_a == RayTraceResult.Type.BLOCK) {
            FFDVibrations.emit(projectile.field_70170_p, FFDVibrations.Event.PROJECTILE_LAND, hit.func_178782_a(), source, projectile.field_70170_p.func_180495_p(hit.func_178782_a()));
        } else if (hit.field_72308_g != null) {
            FFDVibrations.emit(projectile.field_70170_p, FFDVibrations.Event.PROJECTILE_LAND, hit.field_72308_g.func_174791_d(), source, null);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onFall(LivingFallEvent event) {
        EntityLivingBase entity = event.getEntityLiving();
        if (!FFDVibrations.hasReceivers(entity.field_70170_p) || event.getDistance() <= 0.0f) {
            return;
        }
        BlockPos ground = new BlockPos(entity.field_70165_t, entity.field_70163_u - 0.2, entity.field_70161_v);
        if (entity.func_70093_af() || !FFDVibrations.dampens(entity.field_70170_p.func_180495_p(ground.func_177984_a()))) {
            FFDVibrations.emit(entity.field_70170_p, FFDVibrations.Event.HIT_GROUND, entity.func_174791_d(), (Entity)entity, entity.field_70170_p.func_180495_p(ground));
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onDamage(LivingDamageEvent event) {
        if (event.getAmount() > 0.0f) {
            FFDVibrationEvents.emit((Entity)event.getEntityLiving(), FFDVibrations.Event.ENTITY_DAMAGE);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onDeath(LivingDeathEvent event) {
        FFDVibrationEvents.emit((Entity)event.getEntityLiving(), FFDVibrations.Event.ENTITY_DIE);
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onConsumption(LivingEntityUseItemEvent.Finish event) {
        EnumAction action = event.getItem().func_77975_n();
        if (action == EnumAction.EAT || action == EnumAction.DRINK) {
            FFDVibrationEvents.emit((Entity)event.getEntityLiving(), action == EnumAction.EAT ? FFDVibrations.Event.EAT : FFDVibrations.Event.DRINK);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onEquipment(LivingEquipmentChangeEvent event) {
        if (event.getSlot().func_188453_a() == EntityEquipmentSlot.Type.ARMOR) {
            FFDVibrationEvents.emit((Entity)event.getEntityLiving(), event.getTo().func_190926_b() ? FFDVibrations.Event.UNEQUIP : FFDVibrations.Event.EQUIP);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onMount(EntityMountEvent event) {
        FFDVibrationEvents.emit(event.getEntityMounting(), event.isMounting() ? FFDVibrations.Event.ENTITY_MOUNT : FFDVibrations.Event.ENTITY_DISMOUNT);
    }

    @SubscribeEvent
    public static void onExplosion(ExplosionEvent.Detonate event) {
        World world = event.getWorld();
        if (FFDVibrations.hasReceivers(world)) {
            FFDVibrations.emit(world, FFDVibrations.Event.EXPLODE, event.getExplosion().getPosition(), (Entity)event.getExplosion().func_94613_c(), null);
        }
    }

    public static void emit(Entity source, FFDVibrations.Event event) {
        if (FFDVibrations.hasReceivers(source.field_70170_p)) {
            FFDVibrations.emit(source.field_70170_p, event, source.func_174791_d(), source, null);
        }
    }
}

