/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.longs.Long2ObjectMap
 *  it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap
 *  javax.annotation.Nullable
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.monster.IMob
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.ChunkPos
 *  net.minecraft.world.World
 *  net.minecraftforge.event.entity.living.LivingDeathEvent
 *  net.minecraftforge.event.entity.living.LivingExperienceDropEvent
 *  net.minecraftforge.event.world.WorldEvent$Unload
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package xy177.farmersfuturedelight.common.vibration;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingExperienceDropEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xy177.farmersfuturedelight.common.advancement.FFDAdvancements;
import xy177.farmersfuturedelight.common.tile.TileEntitySculkCatalyst;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDSculkEvents {
    private static final int RADIUS = 8;
    private static final String CONSUMED = "FFDSculkExperienceConsumed";
    private static final Map<World, Long2ObjectMap<Set<TileEntitySculkCatalyst>>> CATALYSTS = new WeakHashMap<World, Long2ObjectMap<Set<TileEntitySculkCatalyst>>>();

    private FFDSculkEvents() {
    }

    public static void track(World world, TileEntitySculkCatalyst catalyst) {
        if (world.field_72995_K) {
            return;
        }
        ((Set)CATALYSTS.computeIfAbsent(world, ignored -> new Long2ObjectOpenHashMap()).computeIfAbsent((Object)FFDSculkEvents.chunkKey(catalyst.func_174877_v()), ignored -> new LinkedHashSet())).add(catalyst);
    }

    public static void untrack(World world, TileEntitySculkCatalyst catalyst) {
        if (world == null || world.field_72995_K) {
            return;
        }
        Long2ObjectMap<Set<TileEntitySculkCatalyst>> chunks = CATALYSTS.get(world);
        if (chunks == null) {
            return;
        }
        long key = FFDSculkEvents.chunkKey(catalyst.func_174877_v());
        Set nearby = (Set)chunks.get(key);
        if (nearby == null) {
            return;
        }
        nearby.remove((Object)catalyst);
        if (nearby.isEmpty()) {
            chunks.remove(key);
        }
        if (chunks.isEmpty()) {
            CATALYSTS.remove(world);
        }
    }

    @SubscribeEvent
    public static void onWorldUnload(WorldEvent.Unload event) {
        if (!event.getWorld().field_72995_K) {
            CATALYSTS.remove(event.getWorld());
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onDeath(LivingDeathEvent event) {
        EntityLivingBase entity = event.getEntityLiving();
        if (entity.field_70170_p.field_72995_K || entity.getEntityData().func_74767_n(CONSUMED)) {
            return;
        }
        TileEntitySculkCatalyst catalyst = FFDSculkEvents.nearest(entity);
        if (catalyst == null) {
            return;
        }
        Entity killer = event.getSource().func_76346_g();
        EntityPlayer player = killer instanceof EntityPlayer ? (EntityPlayer)killer : null;
        int charge = entity.func_70631_g_() && !(entity instanceof IMob) ? 0 : Experience.reward(entity, player);
        entity.getEntityData().func_74757_a(CONSUMED, true);
        catalyst.bloom(new BlockPos(entity.field_70165_t, entity.field_70163_u + 0.5, entity.field_70161_v), charge);
        EntityLivingBase lastAttacker = entity.func_70643_av();
        if (charge > 0 && lastAttacker instanceof EntityPlayerMP) {
            FFDAdvancements.KILL_MOB_NEAR_SCULK_CATALYST.trigger((EntityPlayerMP)lastAttacker);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST, receiveCanceled=true)
    public static void onExperience(LivingExperienceDropEvent event) {
        if (event.getEntityLiving().getEntityData().func_74767_n(CONSUMED)) {
            event.setDroppedExperience(0);
        }
    }

    @Nullable
    private static TileEntitySculkCatalyst nearest(EntityLivingBase entity) {
        Long2ObjectMap<Set<TileEntitySculkCatalyst>> chunks = CATALYSTS.get(entity.field_70170_p);
        if (chunks == null) {
            return null;
        }
        BlockPos origin = entity.func_180425_c();
        TileEntitySculkCatalyst closest = null;
        double distance = 64.0;
        for (int chunkX = origin.func_177958_n() - 8 >> 4; chunkX <= origin.func_177958_n() + 8 >> 4; ++chunkX) {
            for (int chunkZ = origin.func_177952_p() - 8 >> 4; chunkZ <= origin.func_177952_p() + 8 >> 4; ++chunkZ) {
                Set nearby = (Set)chunks.get(ChunkPos.func_77272_a((int)chunkX, (int)chunkZ));
                if (nearby == null) continue;
                for (TileEntitySculkCatalyst catalyst : nearby) {
                    BlockPos pos;
                    double candidate;
                    if (catalyst.func_145837_r() || !((candidate = entity.func_70092_e((double)(pos = catalyst.func_174877_v()).func_177958_n() + 0.5, (double)pos.func_177956_o() + 0.5, (double)pos.func_177952_p() + 0.5)) <= distance) || !(candidate < distance) && closest != null) continue;
                    closest = catalyst;
                    distance = candidate;
                }
            }
        }
        return closest;
    }

    private static long chunkKey(BlockPos pos) {
        return ChunkPos.func_77272_a((int)(pos.func_177958_n() >> 4), (int)(pos.func_177952_p() >> 4));
    }

    private static final class Experience {
        private static final Method REWARD = ObfuscationReflectionHelper.findMethod(EntityLivingBase.class, (String)"func_70693_a", Integer.TYPE, (Class[])new Class[]{EntityPlayer.class});

        private Experience() {
        }

        private static int reward(EntityLivingBase entity, @Nullable EntityPlayer player) {
            try {
                return (Integer)REWARD.invoke((Object)entity, player);
            }
            catch (ReflectiveOperationException exception) {
                throw new IllegalStateException("Cannot read sculk experience reward", exception);
            }
        }
    }
}

