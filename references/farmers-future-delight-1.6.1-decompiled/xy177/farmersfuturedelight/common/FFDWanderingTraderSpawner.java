/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLiving$SpawnPlacementType
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Biomes
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.GameRules
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldEntitySpawner
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraft.world.storage.MapStorage
 *  net.minecraft.world.storage.WorldSavedData
 *  net.minecraftforge.event.ForgeEventFactory
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.Event$Result
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.common.gameevent.TickEvent$WorldTickEvent
 *  net.minecraftforge.fml.relauncher.Side
 */
package xy177.farmersfuturedelight.common;

import java.util.ArrayList;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Biomes;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.GameRules;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldEntitySpawner;
import net.minecraft.world.WorldServer;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.storage.MapStorage;
import net.minecraft.world.storage.WorldSavedData;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.entity.EntityTraderLlama;
import xy177.farmersfuturedelight.common.entity.EntityWanderingTrader;
import xy177.farmersfuturedelight.common.raid.RaidGameRules;
import xy177.farmersfuturedelight.common.registry.FFDEntities;
import xy177.farmersfuturedelight.common.tile.TileEntityBell;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDWanderingTraderSpawner {
    private static final String RULE = "minecraft:spawn_wandering_traders";
    private static final String DATA_NAME = "farmers_future_delight_wandering_trader";

    private FFDWanderingTraderSpawner() {
    }

    @SubscribeEvent
    public static void onWorldTick(TickEvent.WorldTickEvent event) {
        if (event.side != Side.SERVER || event.phase != TickEvent.Phase.END || !(event.world instanceof WorldServer) || event.world.field_73011_w.getDimension() != 0 || !FFDEntities.isLocalWanderingTraderEnabled()) {
            return;
        }
        WorldServer world = (WorldServer)event.world;
        GameRules rules = world.func_82736_K();
        RaidGameRules.ensure(rules);
        if (!rules.func_82766_b(RULE)) {
            return;
        }
        TraderData data = FFDWanderingTraderSpawner.getData(world);
        if (--data.tickDelay > 0) {
            return;
        }
        data.tickDelay = FFDConfig.wanderingTraderCheckInterval;
        TraderData traderData = data;
        traderData.spawnDelay = traderData.spawnDelay - FFDConfig.wanderingTraderCheckInterval;
        data.func_76185_a();
        if (data.spawnDelay > 0) {
            return;
        }
        data.spawnDelay = FFDConfig.wanderingTraderSpawnInterval;
        int chance = MathHelper.func_76125_a((int)data.spawnChance, (int)FFDConfig.wanderingTraderInitialChance, (int)FFDConfig.wanderingTraderMaximumChance);
        data.spawnChance = MathHelper.func_76125_a((int)(chance + FFDConfig.wanderingTraderChanceStep), (int)FFDConfig.wanderingTraderInitialChance, (int)FFDConfig.wanderingTraderMaximumChance);
        if (world.field_73012_v.nextInt(100) >= chance) {
            return;
        }
        if (FFDWanderingTraderSpawner.spawn(world)) {
            data.spawnChance = FFDConfig.wanderingTraderInitialChance;
        }
    }

    public static TraderData getData(WorldServer world) {
        MapStorage storage = world.getPerWorldStorage();
        TraderData data = (TraderData)storage.func_75742_a(TraderData.class, DATA_NAME);
        if (data == null) {
            data = new TraderData(DATA_NAME);
            storage.func_75745_a(DATA_NAME, (WorldSavedData)data);
            data.func_76185_a();
        }
        return data;
    }

    public static boolean spawn(WorldServer world) {
        ArrayList<EntityPlayer> players = new ArrayList<EntityPlayer>();
        for (EntityPlayer player : world.field_73010_i) {
            if (player.func_175149_v()) continue;
            players.add(player);
        }
        if (players.isEmpty()) {
            return true;
        }
        EntityPlayer player = (EntityPlayer)players.get(world.field_73012_v.nextInt(players.size()));
        if (world.field_73012_v.nextInt(100) >= FFDConfig.wanderingTraderPositionChance) {
            return false;
        }
        BlockPos reference = FFDWanderingTraderSpawner.findMeetingPoint(world, player.func_180425_c(), FFDConfig.wanderingTraderMeetingPointRange);
        BlockPos position = FFDWanderingTraderSpawner.findSpawnPosition(world, reference, FFDConfig.wanderingTraderSpawnRadius, FFDConfig.wanderingTraderSpawnAttempts);
        if (position == null || world.func_180494_b(position) == Biomes.field_185440_P || !FFDWanderingTraderSpawner.hasEnoughSpace(world, position)) {
            return false;
        }
        EntityWanderingTrader trader = new EntityWanderingTrader((World)world);
        trader.func_70012_b((double)position.func_177958_n() + 0.5, position.func_177956_o(), (double)position.func_177952_p() + 0.5, world.field_73012_v.nextFloat() * 360.0f, 0.0f);
        if (ForgeEventFactory.canEntitySpawn((EntityLiving)trader, (World)world, (float)((float)trader.field_70165_t), (float)((float)trader.field_70163_u), (float)((float)trader.field_70161_v), (boolean)false) == Event.Result.DENY) {
            return false;
        }
        trader.func_180482_a(world.func_175649_E(position), null);
        trader.func_70873_a(0);
        trader.setDespawnDelay(FFDConfig.wanderingTraderDespawnDelay);
        trader.setWanderTarget(reference);
        trader.func_175449_a(reference, 16);
        if (!world.func_72838_d((Entity)trader)) {
            return false;
        }
        if (FFDEntities.isLocalTraderLlamaEnabled()) {
            for (int index = 0; index < FFDConfig.wanderingTraderLlamaCount; ++index) {
                FFDWanderingTraderSpawner.spawnLlama(world, trader);
            }
        }
        return true;
    }

    private static BlockPos findMeetingPoint(WorldServer world, BlockPos player, int range) {
        BlockPos nearest = player;
        double nearestDistance = Double.MAX_VALUE;
        for (int chunkX = player.func_177958_n() - range >> 4; chunkX <= player.func_177958_n() + range >> 4; ++chunkX) {
            for (int chunkZ = player.func_177952_p() - range >> 4; chunkZ <= player.func_177952_p() + range >> 4; ++chunkZ) {
                Chunk chunk = world.func_72863_F().func_186026_b(chunkX, chunkZ);
                if (chunk == null) continue;
                for (TileEntity tile : chunk.func_177434_r().values()) {
                    double distance;
                    if (!(tile instanceof TileEntityBell) || tile.func_145837_r() || !((distance = tile.func_174877_v().func_177951_i((Vec3i)player)) <= (double)range * (double)range) || !(distance < nearestDistance)) continue;
                    nearest = tile.func_174877_v();
                    nearestDistance = distance;
                }
            }
        }
        return nearest;
    }

    private static void spawnLlama(WorldServer world, EntityWanderingTrader trader) {
        BlockPos position = FFDWanderingTraderSpawner.findSpawnPosition(world, trader.func_180425_c(), FFDConfig.wanderingTraderLlamaRadius, FFDConfig.wanderingTraderSpawnAttempts);
        if (position == null) {
            return;
        }
        EntityTraderLlama llama = new EntityTraderLlama((World)world);
        llama.func_70012_b((double)position.func_177958_n() + 0.5, position.func_177956_o(), (double)position.func_177952_p() + 0.5, world.field_73012_v.nextFloat() * 360.0f, 0.0f);
        if (ForgeEventFactory.canEntitySpawn((EntityLiving)llama, (World)world, (float)((float)llama.field_70165_t), (float)((float)llama.field_70163_u), (float)((float)llama.field_70161_v), (boolean)false) == Event.Result.DENY) {
            return;
        }
        llama.func_180482_a(world.func_175649_E(position), null);
        llama.func_70873_a(0);
        if (!world.func_184144_a((Entity)llama, llama.func_174813_aQ()).isEmpty()) {
            return;
        }
        if (world.func_72838_d((Entity)llama)) {
            llama.func_110162_b((Entity)trader, true);
        }
    }

    @Nullable
    private static BlockPos findSpawnPosition(WorldServer world, BlockPos reference, int radius, int attempts) {
        for (int attempt = 0; attempt < attempts; ++attempt) {
            BlockPos position;
            BlockPos column = reference.func_177982_a(world.field_73012_v.nextInt(radius * 2) - radius, 0, world.field_73012_v.nextInt(radius * 2) - radius);
            if (!world.func_175667_e(column) || !world.func_175707_a((position = world.func_175672_r(column)).func_177982_a(-1, -1, -1), position.func_177982_a(2, 3, 2)) || !WorldEntitySpawner.func_180267_a((EntityLiving.SpawnPlacementType)EntityLiving.SpawnPlacementType.ON_GROUND, (World)world, (BlockPos)position)) continue;
            return position;
        }
        return null;
    }

    private static boolean hasEnoughSpace(WorldServer world, BlockPos position) {
        for (BlockPos sample : BlockPos.func_177980_a((BlockPos)position, (BlockPos)position.func_177982_a(1, 2, 1))) {
            IBlockState state = world.func_180495_p(sample);
            if (state.func_185890_d((IBlockAccess)world, sample) == null) continue;
            return false;
        }
        return true;
    }

    public static final class TraderData
    extends WorldSavedData {
        private int tickDelay = FFDConfig.wanderingTraderCheckInterval;
        private int spawnDelay = FFDConfig.wanderingTraderSpawnInterval;
        private int spawnChance = FFDConfig.wanderingTraderInitialChance;

        public TraderData(String name) {
            super(name);
        }

        public void func_76184_a(NBTTagCompound compound) {
            this.spawnDelay = compound.func_150297_b("SpawnDelay", 99) ? compound.func_74762_e("SpawnDelay") : FFDConfig.wanderingTraderSpawnInterval;
            this.spawnChance = compound.func_150297_b("SpawnChance", 99) ? MathHelper.func_76125_a((int)compound.func_74762_e("SpawnChance"), (int)0, (int)100) : FFDConfig.wanderingTraderInitialChance;
        }

        public NBTTagCompound func_189551_b(NBTTagCompound compound) {
            compound.func_74768_a("SpawnDelay", this.spawnDelay);
            compound.func_74768_a("SpawnChance", this.spawnChance);
            return compound;
        }
    }
}

