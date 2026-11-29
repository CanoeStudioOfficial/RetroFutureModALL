/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraft.world.gen.NoiseGeneratorPerlin
 *  net.minecraftforge.event.terraingen.PopulateChunkEvent$Post
 *  net.minecraftforge.event.terraingen.PopulateChunkEvent$Pre
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import java.util.WeakHashMap;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.gen.NoiseGeneratorPerlin;
import net.minecraftforge.event.terraingen.PopulateChunkEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xy177.farmersfuturedelight.common.FFDCompat;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.registry.FFDBiomes;
import xy177.farmersfuturedelight.common.world.nether.NetherApiCompat;
import xy177.farmersfuturedelight.common.world.nether.NetherGeneration;
import xy177.farmersfuturedelight.common.worldgen.NetherForestFeatures;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class NetherForestWorldgenEvents {
    private static final double FOREST_EDGE_BLEND_WIDTH = 0.15;
    private static long biomeNoiseSeed = Long.MIN_VALUE;
    private static NoiseGeneratorPerlin biomeNoise;
    private static final ThreadLocal<Boolean> GENERATING_FOREST;
    private static final Map<World, Map<Long, ForestColumnMap>> FOREST_MAP_CACHE;

    private NetherForestWorldgenEvents() {
    }

    @SubscribeEvent
    public static void assignForestBiome(PopulateChunkEvent.Pre event) {
        World world = event.getWorld();
        if (NetherGeneration.isModern(world) || NetherApiCompat.isWorld(world)) {
            return;
        }
        int chunkX = event.getChunkX();
        int chunkZ = event.getChunkZ();
        ForestColumnMap forestMap = NetherForestWorldgenEvents.getForestMap(world, chunkX, chunkZ);
        NetherForestWorldgenEvents.cacheForestMap(world, chunkX, chunkZ, forestMap);
        if (!forestMap.hasForest()) {
            return;
        }
        Chunk chunk = world.func_72964_e(chunkX, chunkZ);
        byte[] biomes = chunk.func_76605_m();
        byte crimsonId = (byte)Biome.func_185362_a((Biome)FFDBiomes.CRIMSON_FOREST);
        byte warpedId = (byte)Biome.func_185362_a((Biome)FFDBiomes.WARPED_FOREST);
        boolean modified = false;
        for (int index = 0; index < biomes.length; ++index) {
            byte biomeId;
            ForestType type = forestMap.getType(index);
            if (type == ForestType.NONE) continue;
            byte by = biomeId = type == ForestType.CRIMSON ? crimsonId : warpedId;
            if (biomes[index] == biomeId) continue;
            biomes[index] = biomeId;
            modified = true;
        }
        if (modified) {
            chunk.func_177427_f(true);
        }
    }

    @SubscribeEvent
    public static void generateForest(PopulateChunkEvent.Post event) {
        int chunkZ;
        int chunkX;
        if (NetherGeneration.isModern(event.getWorld()) || NetherApiCompat.isWorld(event.getWorld())) {
            return;
        }
        if (Boolean.TRUE.equals(GENERATING_FOREST.get())) {
            return;
        }
        World world = event.getWorld();
        ForestColumnMap forestMap = NetherForestWorldgenEvents.takeForestMap(world, chunkX = event.getChunkX(), chunkZ = event.getChunkZ());
        if (forestMap == null) {
            forestMap = NetherForestWorldgenEvents.getForestMap(world, chunkX, chunkZ);
        }
        NetherForestWorldgenEvents.decorate(world, event.getRand(), chunkX, chunkZ, forestMap);
    }

    public static void decorateNetherApiForests(World world, Random random, int chunkX, int chunkZ) {
        Chunk chunk = world.func_72964_e(chunkX, chunkZ);
        ForestColumnMap forestMap = new ForestColumnMap();
        BlockPos origin = new BlockPos(chunkX << 4, 0, chunkZ << 4);
        for (int index = 0; index < 256; ++index) {
            Biome biome = chunk.func_177411_a(origin.func_177982_a(index & 0xF, 0, index >> 4), world.func_72959_q());
            if (biome == FFDBiomes.CRIMSON_FOREST) {
                forestMap.set(index, ForestType.CRIMSON, 1.0f);
                continue;
            }
            if (biome != FFDBiomes.WARPED_FOREST) continue;
            forestMap.set(index, ForestType.WARPED, 1.0f);
        }
        NetherForestWorldgenEvents.decorate(world, random, chunkX, chunkZ, forestMap);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void decorate(World world, Random random, int chunkX, int chunkZ, ForestColumnMap forestMap) {
        if (!forestMap.hasForest()) {
            return;
        }
        GENERATING_FOREST.set(Boolean.TRUE);
        try {
            NetherForestWorldgenEvents.removeVanillaFire(world, chunkX, chunkZ, forestMap);
            if (forestMap.hasCrimson()) {
                NetherForestFeatures.generateForest(world, random, chunkX, chunkZ, false, forestMap.getStrengths(false));
            }
            if (forestMap.hasWarped()) {
                NetherForestFeatures.generateForest(world, random, chunkX, chunkZ, true, forestMap.getStrengths(true));
            }
        }
        finally {
            GENERATING_FOREST.remove();
        }
    }

    private static void removeVanillaFire(World world, int chunkX, int chunkZ, ForestColumnMap forestMap) {
        Chunk chunk = world.func_72964_e(chunkX, chunkZ);
        int startX = chunkX << 4;
        int startZ = chunkZ << 4;
        int maxY = NetherForestFeatures.getNetherTopY(world);
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        for (int localZ = 0; localZ < 16; ++localZ) {
            for (int localX = 0; localX < 16; ++localX) {
                if (forestMap.getType(localZ << 4 | localX) == ForestType.NONE) continue;
                int x = startX + localX;
                int z = startZ + localZ;
                for (int y = 0; y < maxY; ++y) {
                    pos.func_181079_c(x, y, z);
                    IBlockState state = chunk.func_177435_g((BlockPos)pos);
                    if (state.func_177230_c() != Blocks.field_150480_ab) continue;
                    world.func_180501_a((BlockPos)pos, Blocks.field_150350_a.func_176223_P(), 18);
                }
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void cacheForestMap(World world, int chunkX, int chunkZ, ForestColumnMap forestMap) {
        Map<World, Map<Long, ForestColumnMap>> map = FOREST_MAP_CACHE;
        synchronized (map) {
            LinkedHashMap<Long, ForestColumnMap> worldCache = FOREST_MAP_CACHE.get(world);
            if (worldCache == null) {
                worldCache = new LinkedHashMap<Long, ForestColumnMap>(64, 0.75f, true){

                    @Override
                    protected boolean removeEldestEntry(Map.Entry<Long, ForestColumnMap> eldest) {
                        return this.size() > 256;
                    }
                };
                FOREST_MAP_CACHE.put(world, (Map<Long, ForestColumnMap>)worldCache);
            }
            worldCache.put(NetherForestWorldgenEvents.chunkKey(chunkX, chunkZ), forestMap);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static ForestColumnMap takeForestMap(World world, int chunkX, int chunkZ) {
        Map<World, Map<Long, ForestColumnMap>> map = FOREST_MAP_CACHE;
        synchronized (map) {
            Map<Long, ForestColumnMap> worldCache = FOREST_MAP_CACHE.get(world);
            return worldCache == null ? null : worldCache.remove(NetherForestWorldgenEvents.chunkKey(chunkX, chunkZ));
        }
    }

    private static long chunkKey(int chunkX, int chunkZ) {
        return (long)chunkX & 0xFFFFFFFFL | (long)chunkZ << 32;
    }

    private static ForestColumnMap getForestMap(World world, int chunkX, int chunkZ) {
        ForestColumnMap forestMap = new ForestColumnMap();
        if (world.field_73011_w.getDimension() != -1) {
            return forestMap;
        }
        boolean crimson = FFDCompat.shouldGenerateNetherForest(false);
        boolean warped = FFDCompat.shouldGenerateNetherForest(true);
        if (!crimson && !warped) {
            return forestMap;
        }
        NoiseGeneratorPerlin noiseGenerator = NetherForestWorldgenEvents.biomeNoise(world);
        int startX = chunkX << 4;
        int startZ = chunkZ << 4;
        double threshold = FFDConfig.netherForestBiomeThreshold;
        for (int localZ = 0; localZ < 16; ++localZ) {
            for (int localX = 0; localX < 16; ++localX) {
                double noise = noiseGenerator.func_151601_a((double)(startX + localX) / (double)FFDConfig.netherForestBiomeNoiseScale, (double)(startZ + localZ) / (double)FFDConfig.netherForestBiomeNoiseScale);
                int index = localZ << 4 | localX;
                if (crimson && noise <= -threshold) {
                    forestMap.set(index, ForestType.CRIMSON, NetherForestWorldgenEvents.edgeStrength(-threshold - noise));
                    continue;
                }
                if (!warped || !(noise >= threshold)) continue;
                forestMap.set(index, ForestType.WARPED, NetherForestWorldgenEvents.edgeStrength(noise - threshold));
            }
        }
        return forestMap;
    }

    private static float edgeStrength(double distancePastThreshold) {
        double linear = Math.min(1.0, distancePastThreshold / 0.15);
        return (float)(linear * linear * (3.0 - 2.0 * linear));
    }

    private static synchronized NoiseGeneratorPerlin biomeNoise(World world) {
        if (biomeNoise == null || biomeNoiseSeed != world.func_72905_C()) {
            biomeNoiseSeed = world.func_72905_C();
            biomeNoise = new NoiseGeneratorPerlin(new Random(world.func_72905_C() ^ 0x5EED5EEDL), 2);
        }
        return biomeNoise;
    }

    static {
        GENERATING_FOREST = new ThreadLocal();
        FOREST_MAP_CACHE = Collections.synchronizedMap(new WeakHashMap());
    }

    private static final class ForestColumnMap {
        private final ForestType[] types = new ForestType[256];
        private final float[] crimsonStrengths = new float[256];
        private final float[] warpedStrengths = new float[256];
        private boolean hasCrimson;
        private boolean hasWarped;

        private ForestColumnMap() {
            for (int index = 0; index < this.types.length; ++index) {
                this.types[index] = ForestType.NONE;
            }
        }

        private void set(int index, ForestType type, float strength) {
            this.types[index] = type;
            if (type == ForestType.CRIMSON) {
                this.crimsonStrengths[index] = strength;
                this.hasCrimson = true;
            } else if (type == ForestType.WARPED) {
                this.warpedStrengths[index] = strength;
                this.hasWarped = true;
            }
        }

        private ForestType getType(int index) {
            return this.types[index];
        }

        private boolean hasForest() {
            return this.hasCrimson || this.hasWarped;
        }

        private boolean hasCrimson() {
            return this.hasCrimson;
        }

        private boolean hasWarped() {
            return this.hasWarped;
        }

        private float[] getStrengths(boolean warped) {
            return warped ? this.warpedStrengths : this.crimsonStrengths;
        }
    }

    private static enum ForestType {
        NONE,
        CRIMSON,
        WARPED;

    }
}

