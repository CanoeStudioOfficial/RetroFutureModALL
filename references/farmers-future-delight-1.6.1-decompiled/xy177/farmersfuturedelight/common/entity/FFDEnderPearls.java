/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.item.EntityEnderPearl
 *  net.minecraft.entity.monster.EntityEndermite
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.SoundEvents
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.ChunkPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.world.EnumDifficulty
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraftforge.common.ForgeChunkManager
 *  net.minecraftforge.common.ForgeChunkManager$Ticket
 *  net.minecraftforge.common.ForgeChunkManager$Type
 *  net.minecraftforge.common.ForgeHooks
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.event.entity.EntityJoinWorldEvent
 *  net.minecraftforge.event.entity.living.EnderTeleportEvent
 *  net.minecraftforge.event.entity.living.LivingDeathEvent
 *  net.minecraftforge.event.world.WorldEvent$Unload
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.Event
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.PlayerEvent$PlayerLoggedInEvent
 *  net.minecraftforge.fml.common.gameevent.PlayerEvent$PlayerLoggedOutEvent
 */
package xy177.farmersfuturedelight.common.entity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityEnderPearl;
import net.minecraft.entity.monster.EntityEndermite;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.SoundEvents;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.ForgeChunkManager;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.event.entity.living.EnderTeleportEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import xy177.farmersfuturedelight.FarmerFutureDelight;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDEnderPearls {
    private static final String OWNER = "FFDThrower";
    private static final String PEARLS = "FFDEnderPearls";
    private static final Map<EntityEnderPearl, Flight> ACTIVE = new HashMap<EntityEnderPearl, Flight>();

    private FFDEnderPearls() {
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void join(EntityJoinWorldEvent event) {
        if (event.getEntity().getClass() == EntityEnderPearl.class && event.getWorld() instanceof WorldServer) {
            WorldServer world;
            EntityPlayerMP online;
            UUID id;
            EntityEnderPearl pearl = (EntityEnderPearl)event.getEntity();
            EntityLivingBase thrower = pearl.func_85052_h();
            if (thrower instanceof EntityPlayerMP) {
                pearl.getEntityData().func_186854_a(OWNER, thrower.func_110124_au());
            }
            if ((id = FFDEnderPearls.ownerId(pearl)) != null && (online = (world = (WorldServer)event.getWorld()).func_73046_m().func_184103_al().func_177451_a(id)) != null) {
                FFDEnderPearls.track(pearl, world, id);
            }
        }
    }

    private static void track(EntityEnderPearl pearl, WorldServer world, UUID id) {
        if (ACTIVE.containsKey(pearl)) {
            return;
        }
        ForgeChunkManager.Ticket ticket = ForgeChunkManager.requestTicket((Object)FarmerFutureDelight.instance, (World)world, (ForgeChunkManager.Type)ForgeChunkManager.Type.NORMAL);
        if (ticket == null) {
            return;
        }
        if (ticket.getChunkListDepth() < 1) {
            ForgeChunkManager.releaseTicket((ForgeChunkManager.Ticket)ticket);
            return;
        }
        Flight flight = new Flight(world, ticket, id);
        ACTIVE.put(pearl, flight);
        FFDEnderPearls.moveTicket(pearl, flight);
    }

    private static void moveTicket(EntityEnderPearl pearl, Flight flight) {
        ChunkPos chunk = new ChunkPos(MathHelper.func_76128_c((double)pearl.field_70165_t) >> 4, MathHelper.func_76128_c((double)pearl.field_70161_v) >> 4);
        if (chunk.equals((Object)flight.chunk)) {
            return;
        }
        if (flight.chunk != null) {
            ForgeChunkManager.unforceChunk((ForgeChunkManager.Ticket)flight.ticket, (ChunkPos)flight.chunk);
        }
        ForgeChunkManager.forceChunk((ForgeChunkManager.Ticket)flight.ticket, (ChunkPos)chunk);
        flight.world.func_72863_F().func_186025_d(chunk.field_77276_a, chunk.field_77275_b);
        flight.chunk = chunk;
    }

    public static void afterTick(EntityEnderPearl pearl) {
        if (pearl.field_70170_p.field_72995_K) {
            return;
        }
        Flight flight = ACTIVE.get(pearl);
        if (flight == null) {
            return;
        }
        if (pearl.field_70128_L) {
            FFDEnderPearls.release(pearl);
        } else {
            FFDEnderPearls.moveTicket(pearl, flight);
        }
    }

    public static void release(EntityEnderPearl pearl) {
        if (pearl.field_70170_p.field_72995_K) {
            return;
        }
        Flight flight = ACTIVE.remove(pearl);
        if (flight != null) {
            ForgeChunkManager.releaseTicket((ForgeChunkManager.Ticket)flight.ticket);
        }
    }

    public static boolean saveWithOwner(EntityEnderPearl pearl) {
        return !pearl.field_70170_p.field_72995_K && ACTIVE.containsKey(pearl);
    }

    @Nullable
    private static UUID ownerId(EntityEnderPearl pearl) {
        NBTTagCompound data = pearl.getEntityData();
        return data.func_186855_b(OWNER) ? data.func_186857_a(OWNER) : null;
    }

    @Nullable
    public static EntityPlayerMP findOwner(EntityEnderPearl pearl) {
        if (!(pearl.field_70170_p instanceof WorldServer)) {
            return null;
        }
        UUID id = FFDEnderPearls.ownerId(pearl);
        return id == null ? null : pearl.func_184102_h().func_184103_al().func_177451_a(id);
    }

    public static int throwerDimension(@Nullable EntityLivingBase thrower, int destination) {
        return thrower == null ? destination : thrower.field_71093_bK;
    }

    @Nullable
    public static EntityLivingBase resolveThrower(@Nullable EntityLivingBase original, EntityEnderPearl pearl) {
        EntityPlayerMP player = FFDEnderPearls.findOwner(pearl);
        return player != null ? player : original;
    }

    public static void writePlayer(EntityPlayerMP player, NBTTagCompound tag) {
        NBTTagList snapshot = FFDEnderPearls.snapshot(player);
        if (snapshot.func_74745_c() == 0) {
            return;
        }
        NBTTagCompound forgeData = tag.func_74775_l("ForgeData").func_74737_b();
        forgeData.func_74782_a(PEARLS, (NBTBase)snapshot);
        tag.func_74782_a("ForgeData", (NBTBase)forgeData);
    }

    private static NBTTagList snapshot(EntityPlayerMP player) {
        NBTTagList snapshot = player.getEntityData().func_150295_c(PEARLS, 10).func_74737_b();
        for (Map.Entry<EntityEnderPearl, Flight> entry : ACTIVE.entrySet()) {
            EntityEnderPearl pearl = entry.getKey();
            if (pearl.field_70128_L || !entry.getValue().owner.equals(player.func_110124_au())) continue;
            NBTTagCompound record = pearl.func_189511_e(new NBTTagCompound());
            record.func_74768_a("Dimension", entry.getValue().world.field_73011_w.getDimension());
            snapshot.func_74742_a((NBTBase)record);
        }
        return snapshot;
    }

    @SubscribeEvent
    public static void logout(PlayerEvent.PlayerLoggedOutEvent event) {
        if (!(event.player instanceof EntityPlayerMP)) {
            return;
        }
        EntityPlayerMP player = (EntityPlayerMP)event.player;
        NBTTagList snapshot = FFDEnderPearls.snapshot(player);
        if (snapshot.func_74745_c() > 0) {
            player.getEntityData().func_74782_a(PEARLS, (NBTBase)snapshot);
        }
        FFDEnderPearls.discardFlights(player);
    }

    @SubscribeEvent
    public static void login(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.player instanceof EntityPlayerMP)) {
            return;
        }
        EntityPlayerMP player = (EntityPlayerMP)event.player;
        NBTTagList snapshot = player.getEntityData().func_150295_c(PEARLS, 10);
        NBTTagList pending = new NBTTagList();
        for (int index = 0; index < snapshot.func_74745_c(); ++index) {
            NBTTagCompound record = snapshot.func_150305_b(index);
            WorldServer world = player.func_184102_h().func_71218_a(record.func_74762_e("Dimension"));
            if (world == null) {
                pending.func_74742_a((NBTBase)record.func_74737_b());
                continue;
            }
            EntityEnderPearl pearl = new EntityEnderPearl((World)world);
            pearl.func_70020_e(record);
            pearl.field_98038_p = true;
            if (!world.func_72838_d((Entity)pearl)) {
                pending.func_74742_a((NBTBase)record.func_74737_b());
            }
            pearl.field_98038_p = false;
        }
        if (pending.func_74745_c() == 0) {
            player.getEntityData().func_82580_o(PEARLS);
        } else {
            player.getEntityData().func_74782_a(PEARLS, (NBTBase)pending);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void death(LivingDeathEvent event) {
        if (event.getEntityLiving() instanceof EntityPlayerMP) {
            FFDEnderPearls.discardFlights((EntityPlayerMP)event.getEntityLiving());
        }
    }

    private static void discardFlights(EntityPlayerMP player) {
        for (Map.Entry<EntityEnderPearl, Flight> entry : new ArrayList<Map.Entry<EntityEnderPearl, Flight>>(ACTIVE.entrySet())) {
            if (!entry.getValue().owner.equals(player.func_110124_au())) continue;
            entry.getKey().func_70106_y();
        }
    }

    @SubscribeEvent
    public static void unload(WorldEvent.Unload event) {
        for (Map.Entry<EntityEnderPearl, Flight> entry : new ArrayList<Map.Entry<EntityEnderPearl, Flight>>(ACTIVE.entrySet())) {
            if (entry.getValue().world != event.getWorld()) continue;
            FFDEnderPearls.release(entry.getKey());
        }
    }

    public static void playTeleportSound(EntityLivingBase player) {
        player.field_70170_p.func_184148_a(null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187534_aX, SoundCategory.PLAYERS, 1.0f, 1.0f);
    }

    public static boolean crossDimensionImpact(EntityEnderPearl pearl, RayTraceResult impact) {
        EnderTeleportEvent event;
        EntityPlayerMP player = FFDEnderPearls.findOwner(pearl);
        if (player == null || player.field_70170_p == pearl.field_70170_p) {
            return false;
        }
        WorldServer target = (WorldServer)pearl.field_70170_p;
        if (impact.field_72308_g != null) {
            impact.field_72308_g.func_70097_a(DamageSource.func_76356_a((Entity)pearl, (Entity)player), 0.0f);
        }
        for (int index = 0; index < 32; ++index) {
            target.func_175739_a(EnumParticleTypes.PORTAL, pearl.field_70165_t, pearl.field_70163_u, pearl.field_70161_v, 1, 0.0, 0.5, 0.0, 0.3, new int[0]);
        }
        int dimension = target.field_73011_w.getDimension();
        if (player.func_70089_S() && !player.func_70608_bn() && player.field_71135_a != null && player.field_71135_a.func_147362_b().func_150724_d() && ForgeHooks.onTravelToDimension((Entity)player, (int)dimension) && !MinecraftForge.EVENT_BUS.post((Event)(event = new EnderTeleportEvent((EntityLivingBase)player, pearl.field_70165_t, pearl.field_70163_u, pearl.field_70161_v, 5.0f)))) {
            if (target.func_175659_aa() != EnumDifficulty.PEACEFUL && target.func_82736_K().func_82766_b("doMobSpawning") && target.field_73012_v.nextFloat() < 0.05f) {
                EntityEndermite mite = new EntityEndermite((World)target);
                mite.func_175496_a(true);
                mite.func_70107_b(pearl.field_70165_t, pearl.field_70163_u, pearl.field_70161_v);
                target.func_72838_d((Entity)mite);
            }
            if (player.func_184218_aH()) {
                player.func_184210_p();
            }
            player.func_184102_h().func_184103_al().transferPlayerToDimension(player, dimension, (world, entity, yaw) -> entity.func_70080_a(event.getTargetX(), event.getTargetY(), event.getTargetZ(), entity.field_70177_z, entity.field_70125_A));
            player.func_70634_a(event.getTargetX(), event.getTargetY(), event.getTargetZ());
            player.field_70143_R = 0.0f;
            player.func_70097_a(DamageSource.field_76379_h, event.getAttackDamage());
            FFDEnderPearls.playTeleportSound((EntityLivingBase)player);
        }
        pearl.func_70106_y();
        return true;
    }

    private static final class Flight {
        final WorldServer world;
        final ForgeChunkManager.Ticket ticket;
        final UUID owner;
        ChunkPos chunk;

        Flight(WorldServer world, ForgeChunkManager.Ticket ticket, UUID owner) {
            this.world = world;
            this.ticket = ticket;
            this.owner = owner;
        }
    }
}

