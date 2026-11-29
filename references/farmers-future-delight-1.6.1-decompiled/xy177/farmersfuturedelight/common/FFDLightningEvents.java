/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.BlockFire
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.effect.EntityLightningBolt
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.EnumDifficulty
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraftforge.event.entity.EntityJoinWorldEvent
 *  net.minecraftforge.event.entity.EntityStruckByLightningEvent
 *  net.minecraftforge.event.world.WorldEvent$Unload
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.common.gameevent.TickEvent$WorldTickEvent
 */
package xy177.farmersfuturedelight.common;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import net.minecraft.block.BlockFire;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.event.entity.EntityStruckByLightningEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import xy177.farmersfuturedelight.common.advancement.FFDAdvancements;
import xy177.farmersfuturedelight.common.block.BlockLightningRod;
import xy177.farmersfuturedelight.common.block.CopperWeathering;
import xy177.farmersfuturedelight.common.block.IWeatheringCopper;
import xy177.farmersfuturedelight.common.registry.FFDItems;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDLightningEvents {
    private static final Map<UUID, TrackedStrike> TRACKED_STRIKES = new HashMap<UUID, TrackedStrike>();

    private FFDLightningEvents() {
    }

    @SubscribeEvent
    public static void onLightningAdded(EntityJoinWorldEvent event) {
        if (event.getWorld().field_72995_K || !FFDItems.isCopperEnabled() || !(event.getWorld() instanceof WorldServer) || !(event.getEntity() instanceof EntityLightningBolt)) {
            return;
        }
        WorldServer world = (WorldServer)event.getWorld();
        EntityLightningBolt lightning = (EntityLightningBolt)event.getEntity();
        BlockPos strikePos = new BlockPos(lightning.field_70165_t, lightning.field_70163_u - 1.0E-6, lightning.field_70161_v);
        BlockPos firePos = new BlockPos((Entity)lightning);
        TrackedStrike strike = new TrackedStrike(world, lightning, firePos, world.func_82737_E() + 40L);
        strike.blocksSetOnFire = FFDLightningEvents.hasFreshInitialFire(world, firePos);
        TRACKED_STRIKES.put(lightning.func_110124_au(), strike);
        IBlockState strikeState = world.func_180495_p(strikePos);
        if (strikeState.func_177230_c() instanceof BlockLightningRod) {
            ((BlockLightningRod)strikeState.func_177230_c()).onLightningStrike((World)world, strikePos, strikeState);
        }
        FFDLightningEvents.cleanCopperOnLightningStrike(world, strikePos);
    }

    @SubscribeEvent(priority=EventPriority.LOWEST, receiveCanceled=true)
    public static void onEntityStruckByLightning(EntityStruckByLightningEvent event) {
        TrackedStrike strike = TRACKED_STRIKES.get(event.getLightning().func_110124_au());
        if (strike != null && !event.isCanceled()) {
            strike.hitEntities.add(event.getEntity().func_110124_au());
        }
    }

    @SubscribeEvent
    public static void onWorldTick(TickEvent.WorldTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.world.field_72995_K || !(event.world instanceof WorldServer)) {
            return;
        }
        WorldServer world = (WorldServer)event.world;
        Iterator<TrackedStrike> iterator = TRACKED_STRIKES.values().iterator();
        while (iterator.hasNext()) {
            TrackedStrike strike = iterator.next();
            if (strike.world != world) continue;
            if (FFDLightningEvents.isFreshFire(world, strike.firePos)) {
                strike.blocksSetOnFire = true;
            }
            if (!((TrackedStrike)strike).lightning.field_70128_L && world.func_82737_E() < strike.expireTime) continue;
            FFDLightningEvents.grantSurgeProtector(strike);
            iterator.remove();
        }
    }

    @SubscribeEvent
    public static void onWorldUnload(WorldEvent.Unload event) {
        if (!(event.getWorld() instanceof WorldServer)) {
            return;
        }
        WorldServer world = (WorldServer)event.getWorld();
        TRACKED_STRIKES.values().removeIf(strike -> ((TrackedStrike)strike).world == world);
    }

    private static boolean hasFreshInitialFire(WorldServer world, BlockPos center) {
        if (!world.func_82736_K().func_82766_b("doFireTick") || world.func_175659_aa() != EnumDifficulty.NORMAL && world.func_175659_aa() != EnumDifficulty.HARD || !world.func_175697_a(center, 10)) {
            return false;
        }
        for (BlockPos pos : BlockPos.func_177980_a((BlockPos)center.func_177982_a(-1, -1, -1), (BlockPos)center.func_177982_a(1, 1, 1))) {
            if (!FFDLightningEvents.isFreshFire(world, pos)) continue;
            return true;
        }
        return false;
    }

    private static boolean isFreshFire(WorldServer world, BlockPos pos) {
        IBlockState state = world.func_180495_p(pos);
        return state.func_177230_c() == Blocks.field_150480_ab && (Integer)state.func_177229_b((IProperty)BlockFire.field_176543_a) == 0;
    }

    private static void grantSurgeProtector(TrackedStrike strike) {
        if (strike.blocksSetOnFire) {
            return;
        }
        double x = ((TrackedStrike)strike).lightning.field_70165_t;
        double y = ((TrackedStrike)strike).lightning.field_70163_u;
        double z = ((TrackedStrike)strike).lightning.field_70161_v;
        AxisAlignedBB bystanderBox = new AxisAlignedBB(x - 15.0, y - 15.0, z - 15.0, x + 15.0, y + 21.0, z + 15.0);
        boolean protectedVillager = false;
        for (EntityVillager villager : strike.world.func_72872_a(EntityVillager.class, bystanderBox)) {
            if (!villager.func_70089_S() || strike.hitEntities.contains(villager.func_110124_au())) continue;
            protectedVillager = true;
            break;
        }
        if (!protectedVillager) {
            return;
        }
        for (EntityPlayer player : ((TrackedStrike)strike).world.field_73010_i) {
            if (!(player instanceof EntityPlayerMP) || !(player.func_70092_e(x, y, z) <= 900.0)) continue;
            FFDAdvancements.LIGHTNING_ROD_WITH_VILLAGER_NO_FIRE.trigger((EntityPlayerMP)player);
        }
    }

    private static void cleanCopperOnLightningStrike(WorldServer world, BlockPos strikePos) {
        IBlockState first;
        boolean weathering;
        IBlockState struckState = world.func_180495_p(strikePos);
        boolean waxed = CopperWeathering.isWaxed(struckState.func_177230_c());
        boolean bl = weathering = struckState.func_177230_c() instanceof IWeatheringCopper && !((IWeatheringCopper)struckState.func_177230_c()).isWaxed();
        if (!weathering && !waxed) {
            return;
        }
        if (weathering && (first = CopperWeathering.getFirst(struckState)) != null) {
            world.func_180501_a(strikePos, first, 3);
        }
        Random random = world.field_73012_v;
        int pathCount = random.nextInt(3) + 3;
        for (int path = 0; path < pathCount; ++path) {
            BlockPos next;
            BlockPos current = strikePos;
            int stepCount = random.nextInt(8) + 1;
            for (int step = 0; step < stepCount && (next = FFDLightningEvents.randomCleaningStep(world, current, random)) != null; ++step) {
                current = next;
            }
        }
    }

    private static BlockPos randomCleaningStep(WorldServer world, BlockPos origin, Random random) {
        for (int attempt = 0; attempt < 10; ++attempt) {
            BlockPos candidate = origin.func_177982_a(random.nextInt(3) - 1, random.nextInt(3) - 1, random.nextInt(3) - 1);
            IBlockState state = world.func_180495_p(candidate);
            if (!(state.func_177230_c() instanceof IWeatheringCopper) || ((IWeatheringCopper)state.func_177230_c()).isWaxed()) continue;
            IBlockState previous = CopperWeathering.getPrevious(state);
            if (previous != null) {
                world.func_180501_a(candidate, previous, 3);
            }
            CopperWeathering.spawnLightningCleanParticles((World)world, candidate);
            return candidate;
        }
        return null;
    }

    private static final class TrackedStrike {
        private final WorldServer world;
        private final EntityLightningBolt lightning;
        private final BlockPos firePos;
        private final long expireTime;
        private final Set<UUID> hitEntities = new HashSet<UUID>();
        private boolean blocksSetOnFire;

        private TrackedStrike(WorldServer world, EntityLightningBolt lightning, BlockPos firePos, long expireTime) {
            this.world = world;
            this.lightning = lightning;
            this.firePos = firePos;
            this.expireTime = expireTime;
        }
    }
}

