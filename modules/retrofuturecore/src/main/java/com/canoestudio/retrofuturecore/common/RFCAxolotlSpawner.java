package com.canoestudio.retrofuturecore.common;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.WorldServer;
import net.minecraft.world.gen.ChunkProviderServer;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.registry.EntityEntry;

import com.canoestudio.retrofuturecore.common.entity.EntityAxolotl;
import com.canoestudio.retrofuturecore.common.registry.RFCEntities;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;
import com.canoestudio.retrofuturecore.common.worldgen.MapGenLushCaves;
import com.canoestudio.retrofuturecore.core.RFCHeightHooks;

public final class RFCAxolotlSpawner {
    private static final int SPAWN_RADIUS_CHUNKS = 8;
    private static final int TROPICAL_FISH_SPAWN_INTERVAL_TICKS = 400;
    private static final int TROPICAL_FISH_SPAWN_ATTEMPTS_PER_PLAYER = 16;
    private static final int TROPICAL_FISH_MOB_CAP = 20;

    private RFCAxolotlSpawner() {
    }

    @SubscribeEvent
    public static void onWorldTick(TickEvent.WorldTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.world.isRemote
                || !(event.world instanceof WorldServer)) {
            return;
        }
        WorldServer world = (WorldServer) event.world;
        if (!RFCItems.isLushCaveEnabled() || !world.getGameRules().getBoolean("doMobSpawning")
                || world.provider.getDimension() != 0) {
            return;
        }

        boolean spawnAxolotls = RFCEntities.isLocalAxolotlEnabled()
                && RFCConfig.axolotlMobCap > 0
                && world.getTotalWorldTime() % RFCConfig.axolotlSpawnCheckIntervalTicks == 0L;
        boolean spawnTropicalFish = RFCItems.isFishEnabled() && hasTropicalFishEntity()
                && world.getTotalWorldTime() % TROPICAL_FISH_SPAWN_INTERVAL_TICKS == 0L;
        if (!spawnAxolotls && !spawnTropicalFish) {
            return;
        }

        List<Long> eligibleChunks = collectEligibleChunks(world);
        if (eligibleChunks.isEmpty()) {
            return;
        }
        if (spawnAxolotls) {
            spawnAxolotls(world, eligibleChunks);
        }
        if (spawnTropicalFish) {
            spawnTropicalFish(world, eligibleChunks);
        }
    }

    private static void spawnAxolotls(WorldServer world, List<Long> eligibleChunks) {
        int cap = RFCConfig.axolotlMobCap * eligibleChunks.size() / 289;
        if (cap <= 0) {
            return;
        }
        int count = countAxolotls(world);
        if (count >= cap) {
            return;
        }

        for (EntityPlayer player : world.playerEntities) {
            if (player.isSpectator()) {
                continue;
            }
            for (int attempt = 0; attempt < RFCConfig.axolotlSpawnAttemptsPerPlayer
                    && count < cap; attempt++) {
                BlockPos origin = findSpawnOrigin(world, eligibleChunks);
                if (origin == null || world.getClosestPlayer(origin.getX() + 0.5D,
                        origin.getY() + 0.5D, origin.getZ() + 0.5D, 24.0D, false) != null) {
                    continue;
                }
                count += spawnGroup(world, origin, cap - count);
            }
        }
    }

    private static void spawnTropicalFish(WorldServer world, List<Long> eligibleChunks) {
        int cap = Math.max(1, TROPICAL_FISH_MOB_CAP * eligibleChunks.size() / 289);
        int count = countTropicalFish(world);
        if (count >= cap) {
            return;
        }
        for (EntityPlayer player : world.playerEntities) {
            if (player.isSpectator()) {
                continue;
            }
            for (int attempt = 0; attempt < TROPICAL_FISH_SPAWN_ATTEMPTS_PER_PLAYER
                    && count < cap; attempt++) {
                BlockPos origin = findTropicalFishSpawnOrigin(world, eligibleChunks);
                if (origin == null || world.getClosestPlayer(origin.getX() + 0.5D,
                        origin.getY() + 0.5D, origin.getZ() + 0.5D, 24.0D, false) != null) {
                    continue;
                }
                count += spawnTropicalFishGroup(world, origin, cap - count);
            }
        }
    }

    private static List<Long> collectEligibleChunks(WorldServer world) {
        Set<Long> seen = new HashSet<>();
        List<Long> chunks = new ArrayList<>();
        ChunkProviderServer provider = world.getChunkProvider();
        for (EntityPlayer player : world.playerEntities) {
            if (player.isSpectator()) {
                continue;
            }
            int centerX = MathHelper.floor(player.posX / 16.0D);
            int centerZ = MathHelper.floor(player.posZ / 16.0D);
            for (int x = centerX - SPAWN_RADIUS_CHUNKS;
                    x <= centerX + SPAWN_RADIUS_CHUNKS; x++) {
                for (int z = centerZ - SPAWN_RADIUS_CHUNKS;
                        z <= centerZ + SPAWN_RADIUS_CHUNKS; z++) {
                    if (provider.getLoadedChunk(x, z) != null) {
                        long packed = ChunkPos.asLong(x, z);
                        if (seen.add(packed)) {
                            chunks.add(packed);
                        }
                    }
                }
            }
        }
        return chunks;
    }

    private static int countAxolotls(WorldServer world) {
        int count = 0;
        for (net.minecraft.entity.Entity entity : world.loadedEntityList) {
            if (entity instanceof EntityAxolotl && entity.isEntityAlive()) {
                count++;
            }
        }
        return count;
    }

    private static int countTropicalFish(WorldServer world) {
        int count = 0;
        for (Entity entity : world.loadedEntityList) {
            ResourceLocation id = EntityList.getKey(entity);
            if (entity.isEntityAlive() && id != null
                    && "tropical_fish".equals(id.getPath())) {
                count++;
            }
        }
        return count;
    }

    private static BlockPos findSpawnOrigin(WorldServer world, List<Long> eligibleChunks) {
        long packed = eligibleChunks.get(world.rand.nextInt(eligibleChunks.size()));
        int chunkX = (int) packed;
        int chunkZ = (int) (packed >>> 32);
        int x = chunkX * 16 + world.rand.nextInt(16);
        int z = chunkZ * 16 + world.rand.nextInt(16);
        int minY = RFCHeightHooks.isExtended(world)
                ? RFCHeightHooks.minY(world) + 1
                : Math.max(1, RFCConfig.lushCaveMinY);
        int maxY = RFCHeightHooks.isExtended(world)
                ? RFCHeightHooks.maxYExclusive(world) - 2
                : Math.min(254, RFCConfig.lushCaveMaxY);
        if (maxY < minY) {
            return null;
        }
        int range = maxY - minY + 1;
        int start = world.rand.nextInt(range);
        for (int offset = 0; offset < range; offset++) {
            int y = minY + (start + offset) % range;
            BlockPos pos = new BlockPos(x, y, z);
            if (isSpawnWater(world, pos)) {
                return pos;
            }
        }
        return null;
    }

    private static BlockPos findTropicalFishSpawnOrigin(WorldServer world,
                                                         List<Long> eligibleChunks) {
        long packed = eligibleChunks.get(world.rand.nextInt(eligibleChunks.size()));
        int chunkX = (int) packed;
        int chunkZ = (int) (packed >>> 32);
        int x = chunkX * 16 + world.rand.nextInt(16);
        int z = chunkZ * 16 + world.rand.nextInt(16);
        int minY = RFCHeightHooks.isExtended(world)
                ? RFCHeightHooks.minY(world) + 1
                : Math.max(1, RFCConfig.lushCaveMinY);
        int maxY = RFCHeightHooks.isExtended(world)
                ? RFCHeightHooks.maxYExclusive(world) - 2
                : Math.min(254, RFCConfig.lushCaveMaxY);
        if (maxY < minY) {
            return null;
        }
        int range = maxY - minY + 1;
        int start = world.rand.nextInt(range);
        for (int offset = 0; offset < range; offset++) {
            BlockPos pos = new BlockPos(x, minY + (start + offset) % range, z);
            if (isTropicalFishSpawnWater(world, pos)) {
                return pos;
            }
        }
        return null;
    }

    private static int spawnGroup(WorldServer world, BlockPos origin, int remainingCap) {
        int requested = RFCConfig.axolotlMinGroupSize + world.rand.nextInt(
                RFCConfig.axolotlMaxGroupSize - RFCConfig.axolotlMinGroupSize + 1);
        int targetCount = Math.min(requested, remainingCap);
        int spawned = 0;
        IEntityLivingData groupData = null;
        for (int index = 0; index < targetCount; index++) {
            BlockPos pos = index == 0 ? origin : nearbySpawnWater(world, origin);
            if (pos == null) {
                continue;
            }
            EntityAxolotl axolotl = new EntityAxolotl(world);
            axolotl.setLocationAndAngles(pos.getX() + 0.5D, pos.getY() + 0.1D,
                    pos.getZ() + 0.5D, world.rand.nextFloat() * 360.0F, 0.0F);
            Event.Result result = ForgeEventFactory.canEntitySpawn(axolotl, world,
                    (float) axolotl.posX, (float) axolotl.posY, (float) axolotl.posZ, false);
            if (result == Event.Result.DENY || result == Event.Result.DEFAULT
                    && (!axolotl.getCanSpawnHere() || !axolotl.isNotColliding())) {
                continue;
            }
            groupData = axolotl.onInitialSpawn(world.getDifficultyForLocation(pos), groupData);
            if (world.spawnEntity(axolotl)) {
                spawned++;
            }
        }
        return spawned;
    }

    private static int spawnTropicalFishGroup(WorldServer world, BlockPos origin,
                                               int remainingCap) {
        int targetCount = Math.min(8, remainingCap);
        int spawned = 0;
        IEntityLivingData groupData = null;
        for (int index = 0; index < targetCount; index++) {
            BlockPos pos = index == 0 ? origin : nearbyTropicalFishSpawnWater(world, origin);
            if (pos == null) {
                continue;
            }
            EntityLiving fish = createTropicalFish(world);
            if (fish == null) {
                return spawned;
            }
            fish.setLocationAndAngles(pos.getX() + 0.5D, pos.getY() + 0.1D,
                    pos.getZ() + 0.5D, world.rand.nextFloat() * 360.0F, 0.0F);
            Event.Result result = ForgeEventFactory.canEntitySpawn(fish, world,
                    (float) fish.posX, (float) fish.posY, (float) fish.posZ, false);
            if (result == Event.Result.DENY || result == Event.Result.DEFAULT
                    && !fish.isNotColliding()) {
                continue;
            }
            groupData = fish.onInitialSpawn(world.getDifficultyForLocation(pos), groupData);
            targetCount = Math.min(targetCount, Math.max(1, fish.getMaxSpawnedInChunk()));
            if (world.spawnEntity(fish)) {
                spawned++;
            }
        }
        return spawned;
    }

    private static boolean hasTropicalFishEntity() {
        return tropicalFishEntry() != null
                || RFCCompat.getExternalEntityEntry(RFCCompat.Feature.FISH,
                        "tropical_fish") != null;
    }

    private static EntityLiving createTropicalFish(WorldServer world) {
        EntityEntry entry = tropicalFishEntry();
        if (entry == null) {
            entry = RFCCompat.getExternalEntityEntry(
                    RFCCompat.Feature.FISH, "tropical_fish");
        }
        Entity entity = entry == null ? null : entry.newInstance(world);
        return entity instanceof EntityLiving ? (EntityLiving) entity : null;
    }

    private static EntityEntry tropicalFishEntry() {
        return net.minecraftforge.fml.common.registry.ForgeRegistries.ENTITIES.getValue(
                new net.minecraft.util.ResourceLocation(
                        "retrofutureupdateaquatic", "tropical_fish"));
    }

    private static BlockPos nearbySpawnWater(WorldServer world, BlockPos origin) {
        for (int attempt = 0; attempt < 12; attempt++) {
            BlockPos pos = origin.add(world.rand.nextInt(7) - 3,
                    world.rand.nextInt(3) - 1, world.rand.nextInt(7) - 3);
            if (isSpawnWater(world, pos)) {
                return pos;
            }
        }
        return null;
    }

    private static BlockPos nearbyTropicalFishSpawnWater(WorldServer world, BlockPos origin) {
        for (int attempt = 0; attempt < 12; attempt++) {
            BlockPos pos = origin.add(world.rand.nextInt(7) - 3,
                    world.rand.nextInt(3) - 1, world.rand.nextInt(7) - 3);
            if (isTropicalFishSpawnWater(world, pos)) {
                return pos;
            }
        }
        return null;
    }

    private static boolean isSpawnWater(WorldServer world, BlockPos pos) {
        return world.getBlockState(pos).getMaterial() == Material.WATER
                && world.getBlockState(pos.down()).getBlock() == Blocks.CLAY
                && MapGenLushCaves.isPositionInLushCave(world, pos);
    }

    private static boolean isTropicalFishSpawnWater(WorldServer world, BlockPos pos) {
        return world.getBlockState(pos).getMaterial() == Material.WATER
                && world.getBlockState(pos.down()).getMaterial() == Material.WATER
                && world.getBlockState(pos.up()).getMaterial() == Material.WATER
                && MapGenLushCaves.isPositionInLushCave(world, pos);
    }
}
