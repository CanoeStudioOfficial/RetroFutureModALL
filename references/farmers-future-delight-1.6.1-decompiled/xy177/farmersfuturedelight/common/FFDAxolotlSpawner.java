/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityList
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.IEntityLivingData
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.ChunkPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.gen.ChunkProviderServer
 *  net.minecraftforge.event.ForgeEventFactory
 *  net.minecraftforge.fml.common.eventhandler.Event$Result
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.common.gameevent.TickEvent$WorldTickEvent
 *  net.minecraftforge.fml.common.registry.EntityEntry
 */
package xy177.farmersfuturedelight.common;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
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
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.gen.ChunkProviderServer;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.registry.EntityEntry;
import xy177.farmersfuturedelight.common.FFDCompat;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.entity.EntityAxolotl;
import xy177.farmersfuturedelight.common.entity.EntityTropicalFish;
import xy177.farmersfuturedelight.common.registry.FFDEntities;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.worldgen.MapGenLushCaves;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public final class FFDAxolotlSpawner {
    private static final int SPAWN_RADIUS_CHUNKS = 8;
    private static final int TROPICAL_FISH_SPAWN_INTERVAL_TICKS = 400;
    private static final int TROPICAL_FISH_SPAWN_ATTEMPTS_PER_PLAYER = 16;
    private static final int TROPICAL_FISH_MOB_CAP = 20;

    private FFDAxolotlSpawner() {
    }

    @SubscribeEvent
    public static void onWorldTick(TickEvent.WorldTickEvent event) {
        boolean spawnTropicalFish;
        if (event.phase != TickEvent.Phase.END || event.world.field_72995_K || !(event.world instanceof WorldServer)) {
            return;
        }
        WorldServer world = (WorldServer)event.world;
        if (!FFDItems.isLushCaveEnabled() || !world.func_82736_K().func_82766_b("doMobSpawning") || world.field_73011_w.getDimension() != 0) {
            return;
        }
        boolean spawnAxolotls = FFDEntities.isLocalAxolotlEnabled() && FFDConfig.axolotlMobCap > 0 && world.func_82737_E() % (long)FFDConfig.axolotlSpawnCheckIntervalTicks == 0L;
        boolean bl = spawnTropicalFish = FFDItems.isFishEnabled() && FFDAxolotlSpawner.hasTropicalFishEntity() && world.func_82737_E() % 400L == 0L;
        if (!spawnAxolotls && !spawnTropicalFish) {
            return;
        }
        List<Long> eligibleChunks = FFDAxolotlSpawner.collectEligibleChunks(world);
        if (eligibleChunks.isEmpty()) {
            return;
        }
        if (spawnAxolotls) {
            FFDAxolotlSpawner.spawnAxolotls(world, eligibleChunks);
        }
        if (spawnTropicalFish) {
            FFDAxolotlSpawner.spawnTropicalFish(world, eligibleChunks);
        }
    }

    private static void spawnAxolotls(WorldServer world, List<Long> eligibleChunks) {
        int cap = FFDConfig.axolotlMobCap * eligibleChunks.size() / 289;
        if (cap <= 0) {
            return;
        }
        int count = FFDAxolotlSpawner.countAxolotls(world);
        if (count >= cap) {
            return;
        }
        for (EntityPlayer player : world.field_73010_i) {
            if (player.func_175149_v()) continue;
            for (int attempt = 0; attempt < FFDConfig.axolotlSpawnAttemptsPerPlayer && count < cap; ++attempt) {
                BlockPos origin = FFDAxolotlSpawner.findSpawnOrigin(world, eligibleChunks);
                if (origin == null || world.func_184137_a((double)origin.func_177958_n() + 0.5, (double)origin.func_177956_o() + 0.5, (double)origin.func_177952_p() + 0.5, 24.0, false) != null) continue;
                count += FFDAxolotlSpawner.spawnGroup(world, origin, cap - count);
            }
        }
    }

    private static void spawnTropicalFish(WorldServer world, List<Long> eligibleChunks) {
        int cap = Math.max(1, 20 * eligibleChunks.size() / 289);
        int count = FFDAxolotlSpawner.countTropicalFish(world);
        if (count >= cap) {
            return;
        }
        for (EntityPlayer player : world.field_73010_i) {
            if (player.func_175149_v()) continue;
            for (int attempt = 0; attempt < 16 && count < cap; ++attempt) {
                BlockPos origin = FFDAxolotlSpawner.findTropicalFishSpawnOrigin(world, eligibleChunks);
                if (origin == null || world.func_184137_a((double)origin.func_177958_n() + 0.5, (double)origin.func_177956_o() + 0.5, (double)origin.func_177952_p() + 0.5, 24.0, false) != null) continue;
                count += FFDAxolotlSpawner.spawnTropicalFishGroup(world, origin, cap - count);
            }
        }
    }

    private static List<Long> collectEligibleChunks(WorldServer world) {
        HashSet<Long> seen = new HashSet<Long>();
        ArrayList<Long> chunks = new ArrayList<Long>();
        ChunkProviderServer provider = world.func_72863_F();
        for (EntityPlayer player : world.field_73010_i) {
            if (player.func_175149_v()) continue;
            int centerX = MathHelper.func_76128_c((double)(player.field_70165_t / 16.0));
            int centerZ = MathHelper.func_76128_c((double)(player.field_70161_v / 16.0));
            for (int x = centerX - 8; x <= centerX + 8; ++x) {
                for (int z = centerZ - 8; z <= centerZ + 8; ++z) {
                    long packed;
                    if (provider.func_186026_b(x, z) == null || !seen.add(packed = ChunkPos.func_77272_a((int)x, (int)z))) continue;
                    chunks.add(packed);
                }
            }
        }
        return chunks;
    }

    private static int countAxolotls(WorldServer world) {
        int count = 0;
        for (Entity entity : world.field_72996_f) {
            if (!(entity instanceof EntityAxolotl) || !entity.func_70089_S()) continue;
            ++count;
        }
        return count;
    }

    private static int countTropicalFish(WorldServer world) {
        int count = 0;
        for (Entity entity : world.field_72996_f) {
            ResourceLocation id = EntityList.func_191301_a((Entity)entity);
            if (!entity.func_70089_S() || id == null || !"tropical_fish".equals(id.func_110623_a())) continue;
            ++count;
        }
        return count;
    }

    private static BlockPos findSpawnOrigin(WorldServer world, List<Long> eligibleChunks) {
        int maxY;
        long packed = eligibleChunks.get(world.field_73012_v.nextInt(eligibleChunks.size()));
        int chunkX = (int)packed;
        int chunkZ = (int)(packed >>> 32);
        int x = chunkX * 16 + world.field_73012_v.nextInt(16);
        int z = chunkZ * 16 + world.field_73012_v.nextInt(16);
        int minY = FFDHeightHooks.isExtended((World)world) ? FFDHeightHooks.minY((World)world) + 1 : Math.max(1, FFDConfig.lushCaveMinY);
        int n = maxY = FFDHeightHooks.isExtended((World)world) ? FFDHeightHooks.maxYExclusive((World)world) - 2 : Math.min(254, FFDConfig.lushCaveMaxY);
        if (maxY < minY) {
            return null;
        }
        int range = maxY - minY + 1;
        int start = world.field_73012_v.nextInt(range);
        for (int offset = 0; offset < range; ++offset) {
            int y = minY + (start + offset) % range;
            BlockPos pos = new BlockPos(x, y, z);
            if (!FFDAxolotlSpawner.isSpawnWater(world, pos)) continue;
            return pos;
        }
        return null;
    }

    private static BlockPos findTropicalFishSpawnOrigin(WorldServer world, List<Long> eligibleChunks) {
        int maxY;
        long packed = eligibleChunks.get(world.field_73012_v.nextInt(eligibleChunks.size()));
        int chunkX = (int)packed;
        int chunkZ = (int)(packed >>> 32);
        int x = chunkX * 16 + world.field_73012_v.nextInt(16);
        int z = chunkZ * 16 + world.field_73012_v.nextInt(16);
        int minY = FFDHeightHooks.isExtended((World)world) ? FFDHeightHooks.minY((World)world) + 1 : Math.max(1, FFDConfig.lushCaveMinY);
        int n = maxY = FFDHeightHooks.isExtended((World)world) ? FFDHeightHooks.maxYExclusive((World)world) - 2 : Math.min(254, FFDConfig.lushCaveMaxY);
        if (maxY < minY) {
            return null;
        }
        int range = maxY - minY + 1;
        int start = world.field_73012_v.nextInt(range);
        for (int offset = 0; offset < range; ++offset) {
            BlockPos pos = new BlockPos(x, minY + (start + offset) % range, z);
            if (!FFDAxolotlSpawner.isTropicalFishSpawnWater(world, pos)) continue;
            return pos;
        }
        return null;
    }

    private static int spawnGroup(WorldServer world, BlockPos origin, int remainingCap) {
        int requested = FFDConfig.axolotlMinGroupSize + world.field_73012_v.nextInt(FFDConfig.axolotlMaxGroupSize - FFDConfig.axolotlMinGroupSize + 1);
        int targetCount = Math.min(requested, remainingCap);
        int spawned = 0;
        IEntityLivingData groupData = null;
        for (int index = 0; index < targetCount; ++index) {
            BlockPos pos;
            BlockPos blockPos = pos = index == 0 ? origin : FFDAxolotlSpawner.nearbySpawnWater(world, origin);
            if (pos == null) continue;
            EntityAxolotl axolotl = new EntityAxolotl((World)world);
            axolotl.func_70012_b((double)pos.func_177958_n() + 0.5, (double)pos.func_177956_o() + 0.1, (double)pos.func_177952_p() + 0.5, world.field_73012_v.nextFloat() * 360.0f, 0.0f);
            Event.Result result = ForgeEventFactory.canEntitySpawn((EntityLiving)axolotl, (World)world, (float)((float)axolotl.field_70165_t), (float)((float)axolotl.field_70163_u), (float)((float)axolotl.field_70161_v), (boolean)false);
            if (result == Event.Result.DENY || result == Event.Result.DEFAULT && (!axolotl.func_70601_bi() || !axolotl.func_70058_J())) continue;
            groupData = axolotl.func_180482_a(world.func_175649_E(pos), groupData);
            if (!world.func_72838_d((Entity)axolotl)) continue;
            ++spawned;
        }
        return spawned;
    }

    private static int spawnTropicalFishGroup(WorldServer world, BlockPos origin, int remainingCap) {
        int targetCount = Math.min(8, remainingCap);
        int spawned = 0;
        IEntityLivingData groupData = null;
        for (int index = 0; index < targetCount; ++index) {
            BlockPos pos;
            BlockPos blockPos = pos = index == 0 ? origin : FFDAxolotlSpawner.nearbyTropicalFishSpawnWater(world, origin);
            if (pos == null) continue;
            EntityLiving fish = FFDAxolotlSpawner.createTropicalFish(world);
            if (fish == null) {
                return spawned;
            }
            fish.func_70012_b((double)pos.func_177958_n() + 0.5, (double)pos.func_177956_o() + 0.1, (double)pos.func_177952_p() + 0.5, world.field_73012_v.nextFloat() * 360.0f, 0.0f);
            Event.Result result = ForgeEventFactory.canEntitySpawn((EntityLiving)fish, (World)world, (float)((float)fish.field_70165_t), (float)((float)fish.field_70163_u), (float)((float)fish.field_70161_v), (boolean)false);
            if (result == Event.Result.DENY || result == Event.Result.DEFAULT && !fish.func_70058_J()) continue;
            groupData = fish.func_180482_a(world.func_175649_E(pos), groupData);
            targetCount = Math.min(targetCount, Math.max(1, fish.func_70641_bl()));
            if (!world.func_72838_d((Entity)fish)) continue;
            ++spawned;
        }
        return spawned;
    }

    private static boolean hasTropicalFishEntity() {
        return FFDEntities.isLocalTropicalFishEnabled() || FFDCompat.getExternalEntityEntry(FFDCompat.Feature.FISH, "tropical_fish") != null;
    }

    private static EntityLiving createTropicalFish(WorldServer world) {
        if (FFDEntities.isLocalTropicalFishEnabled()) {
            return new EntityTropicalFish((World)world);
        }
        EntityEntry entry = FFDCompat.getExternalEntityEntry(FFDCompat.Feature.FISH, "tropical_fish");
        Entity entity = entry == null ? null : entry.newInstance((World)world);
        return entity instanceof EntityLiving ? (EntityLiving)entity : null;
    }

    private static BlockPos nearbySpawnWater(WorldServer world, BlockPos origin) {
        for (int attempt = 0; attempt < 12; ++attempt) {
            BlockPos pos = origin.func_177982_a(world.field_73012_v.nextInt(7) - 3, world.field_73012_v.nextInt(3) - 1, world.field_73012_v.nextInt(7) - 3);
            if (!FFDAxolotlSpawner.isSpawnWater(world, pos)) continue;
            return pos;
        }
        return null;
    }

    private static BlockPos nearbyTropicalFishSpawnWater(WorldServer world, BlockPos origin) {
        for (int attempt = 0; attempt < 12; ++attempt) {
            BlockPos pos = origin.func_177982_a(world.field_73012_v.nextInt(7) - 3, world.field_73012_v.nextInt(3) - 1, world.field_73012_v.nextInt(7) - 3);
            if (!FFDAxolotlSpawner.isTropicalFishSpawnWater(world, pos)) continue;
            return pos;
        }
        return null;
    }

    private static boolean isSpawnWater(WorldServer world, BlockPos pos) {
        return world.func_180495_p(pos).func_185904_a() == Material.field_151586_h && world.func_180495_p(pos.func_177977_b()).func_177230_c() == Blocks.field_150435_aG && MapGenLushCaves.isPositionInLushCave((World)world, pos);
    }

    private static boolean isTropicalFishSpawnWater(WorldServer world, BlockPos pos) {
        return world.func_180495_p(pos).func_185904_a() == Material.field_151586_h && world.func_180495_p(pos.func_177977_b()).func_185904_a() == Material.field_151586_h && world.func_180495_p(pos.func_177984_a()).func_185904_a() == Material.field_151586_h && MapGenLushCaves.isPositionInLushCave((World)world, pos);
    }
}

