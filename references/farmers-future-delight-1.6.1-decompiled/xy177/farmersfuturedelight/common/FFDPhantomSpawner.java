/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.IEntityLivingData
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayer$SleepResult
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.DifficultyInstance
 *  net.minecraft.world.EnumDifficulty
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraftforge.event.entity.living.LivingDeathEvent
 *  net.minecraftforge.event.entity.player.PlayerEvent$Clone
 *  net.minecraftforge.event.entity.player.PlayerWakeUpEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.common.gameevent.TickEvent$PlayerTickEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$WorldTickEvent
 *  net.minecraftforge.fml.relauncher.Side
 */
package xy177.farmersfuturedelight.common;

import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerWakeUpEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.entity.EntityPhantom;
import xy177.farmersfuturedelight.common.registry.FFDEntities;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDPhantomSpawner {
    private static final String REST_TICKS = "farmers_future_delight.phantomRestTicks";
    private static final Map<WorldServer, Integer> NEXT_TICKS = new WeakHashMap<WorldServer, Integer>();

    private FFDPhantomSpawner() {
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.side != Side.SERVER || event.phase != TickEvent.Phase.END || !(event.player instanceof EntityPlayerMP) || !FFDEntities.isLocalPhantomEnabled()) {
            return;
        }
        NBTTagCompound data = event.player.getEntityData();
        if (event.player.func_70608_bn()) {
            data.func_74768_a(REST_TICKS, 0);
            return;
        }
        int ticks = data.func_74762_e(REST_TICKS);
        if (ticks < Integer.MAX_VALUE) {
            data.func_74768_a(REST_TICKS, ticks + 1);
        }
    }

    public static EntityPlayer.SleepResult onSleepResult(EntityPlayer.SleepResult result, EntityPlayer player) {
        if (result == EntityPlayer.SleepResult.OK && !player.field_70170_p.field_72995_K && FFDEntities.isLocalPhantomEnabled()) {
            player.getEntityData().func_74768_a(REST_TICKS, 0);
        }
        return result;
    }

    @SubscribeEvent
    public static void onPlayerWake(PlayerWakeUpEvent event) {
        if (!FFDEntities.isLocalPhantomEnabled()) {
            return;
        }
        event.getEntityPlayer().getEntityData().func_74768_a(REST_TICKS, 0);
    }

    @SubscribeEvent
    public static void onPlayerDeath(LivingDeathEvent event) {
        if (FFDEntities.isLocalPhantomEnabled() && event.getEntityLiving() instanceof EntityPlayer) {
            event.getEntityLiving().getEntityData().func_74768_a(REST_TICKS, 0);
        }
    }

    @SubscribeEvent
    public static void onPlayerClone(PlayerEvent.Clone event) {
        if (!FFDEntities.isLocalPhantomEnabled()) {
            return;
        }
        int restTicks = event.isWasDeath() ? 0 : event.getOriginal().getEntityData().func_74762_e(REST_TICKS);
        event.getEntityPlayer().getEntityData().func_74768_a(REST_TICKS, restTicks);
    }

    @SubscribeEvent
    public static void onWorldTick(TickEvent.WorldTickEvent event) {
        int nextTick;
        if (event.side != Side.SERVER || event.phase != TickEvent.Phase.END || !(event.world instanceof WorldServer) || !FFDEntities.isLocalPhantomEnabled()) {
            return;
        }
        WorldServer world = (WorldServer)event.world;
        if (world.field_73011_w.getDimension() != 0 || world.func_175659_aa() == EnumDifficulty.PEACEFUL || !world.func_82736_K().func_82766_b("doMobSpawning") || !world.func_82736_K().func_82766_b("minecraft:spawn_phantoms")) {
            return;
        }
        int n = nextTick = NEXT_TICKS.containsKey(world) ? NEXT_TICKS.get(world) - 1 : -1;
        if (nextTick > 0) {
            NEXT_TICKS.put(world, nextTick);
            return;
        }
        int minimum = Math.min(FFDConfig.phantomSpawnMinIntervalSeconds, FFDConfig.phantomSpawnMaxIntervalSeconds);
        int maximum = Math.max(FFDConfig.phantomSpawnMinIntervalSeconds, FFDConfig.phantomSpawnMaxIntervalSeconds);
        NEXT_TICKS.put(world, nextTick += (minimum + world.field_73012_v.nextInt(maximum - minimum + 1)) * 20);
        if (world.field_73011_w.func_191066_m() && world.func_175657_ab() < 5) {
            return;
        }
        for (EntityPlayer player : world.field_73010_i) {
            BlockPos spawnPos;
            int restTicks;
            DifficultyInstance difficulty;
            if (!(player instanceof EntityPlayerMP) || player.func_175149_v()) continue;
            BlockPos playerPos = player.func_180425_c();
            if (world.field_73011_w.func_191066_m() && (playerPos.func_177956_o() < world.func_181545_F() || !world.func_175678_i(playerPos)) || !(difficulty = world.func_175649_E(playerPos)).func_193845_a(world.field_73012_v.nextFloat() * 3.0f) || world.field_73012_v.nextInt(restTicks = Math.max(1, player.getEntityData().func_74762_e(REST_TICKS))) < FFDConfig.phantomInsomniaThresholdTicks || !FFDPhantomSpawner.isValidSpawnBlock(world, spawnPos = playerPos.func_177981_b(20 + world.field_73012_v.nextInt(15)).func_177982_a(-10 + world.field_73012_v.nextInt(21), 0, -10 + world.field_73012_v.nextInt(21)))) continue;
            IEntityLivingData groupData = null;
            int groupSize = 1 + world.field_73012_v.nextInt(world.func_175659_aa().func_151525_a() + 1);
            for (int i = 0; i < groupSize; ++i) {
                EntityPhantom phantom = new EntityPhantom((World)world);
                phantom.func_70012_b((double)spawnPos.func_177958_n() + 0.5, spawnPos.func_177956_o(), (double)spawnPos.func_177952_p() + 0.5, 0.0f, 0.0f);
                groupData = phantom.func_180482_a(difficulty, groupData);
                world.func_72838_d((Entity)phantom);
            }
        }
    }

    private static boolean isValidSpawnBlock(WorldServer world, BlockPos pos) {
        IBlockState state = world.func_180495_p(pos);
        return !state.func_185917_h() && !state.func_185904_a().func_76224_d() && !state.func_177230_c().func_149744_f(state);
    }
}

