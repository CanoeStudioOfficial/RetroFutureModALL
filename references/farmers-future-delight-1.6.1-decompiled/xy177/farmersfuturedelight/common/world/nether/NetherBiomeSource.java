/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.init.Biomes
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.Biome
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 */
package xy177.farmersfuturedelight.common.world.nether;

import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.init.Biomes;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import xy177.farmersfuturedelight.api.biome.VerticalBiomeDefinition;
import xy177.farmersfuturedelight.api.biome.VerticalBiomeSample;
import xy177.farmersfuturedelight.common.registry.FFDBiomes;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiome;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeData;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeZoomer;
import xy177.farmersfuturedelight.common.world.nether.NetherApiCompat;
import xy177.farmersfuturedelight.common.world.nether.NetherNoise;

public final class NetherBiomeSource {
    private final long seed;
    private final long zoomSeed;
    private final NetherNoise noise;
    private final World apiWorld;
    private final ThreadLocal<Map<Long, double[]>> climates = ThreadLocal.withInitial(() -> new LinkedHashMap<Long, double[]>(4096, 0.75f, true){

        @Override
        protected boolean removeEldestEntry(Map.Entry<Long, double[]> eldest) {
            return this.size() > 4096;
        }
    });

    public NetherBiomeSource(long seed) {
        this(seed, null);
    }

    public NetherBiomeSource(World world) {
        this(world.func_72905_C(), world);
    }

    private NetherBiomeSource(long seed, World apiWorld) {
        this.seed = seed;
        this.apiWorld = apiWorld;
        this.zoomSeed = FFDVerticalBiomeZoomer.obfuscateSeed(seed);
        this.noise = new NetherNoise(seed);
    }

    public NetherNoise noise() {
        return this.noise;
    }

    public FFDVerticalBiome sample(int quartX, int quartY, int quartZ) {
        if (this.apiWorld != null) {
            return this.get(quartX * 4, quartY * 4, quartZ * 4);
        }
        Climate sample = new Climate(quartX * 4, quartY * 4, quartZ * 4);
        double best = Double.POSITIVE_INFINITY;
        int priority = Integer.MIN_VALUE;
        FFDVerticalBiome selected = FFDVerticalBiome.NETHER_WASTES;
        for (FFDVerticalBiome biome : FFDVerticalBiome.samplingEntries()) {
            double fitness;
            VerticalBiomeDefinition definition = biome.definition();
            if (definition.getCategory() != VerticalBiomeDefinition.Category.NETHER || !NetherBiomeSource.available(biome) || !Double.isFinite(fitness = definition.getSelectionRule().applyAsDouble(sample)) || fitness < 0.0 || definition.getPriority() <= priority && (definition.getPriority() != priority || !(fitness < best))) continue;
            best = fitness;
            priority = definition.getPriority();
            selected = biome;
        }
        return selected;
    }

    public FFDVerticalBiome get(int blockX, int blockY, int blockZ) {
        if (this.apiWorld != null) {
            return NetherApiCompat.ownedBiome(this.apiWorld.func_180494_b(new BlockPos(blockX, blockY, blockZ)));
        }
        return FFDVerticalBiomeZoomer.getBiome(this.zoomSeed, blockX, blockY, blockZ, this::sample);
    }

    public FFDVerticalBiomeData sampleChunk(int chunkX, int chunkZ) {
        int[] cells = new int[1536];
        for (int cellX = 0; cellX < 4; ++cellX) {
            for (int cellZ = 0; cellZ < 4; ++cellZ) {
                for (int cellY = 16; cellY < 80; ++cellY) {
                    cells[(cellY * 4 + cellZ) * 4 + cellX] = this.sample(chunkX * 4 + cellX, cellY - 16, chunkZ * 4 + cellZ).id();
                }
            }
        }
        return new FFDVerticalBiomeData(cells);
    }

    private static boolean available(FFDVerticalBiome biome) {
        if (biome == FFDVerticalBiome.CRIMSON_FOREST) {
            return NetherBiomeSource.registered(FFDBiomes.CRIMSON_FOREST);
        }
        if (biome == FFDVerticalBiome.WARPED_FOREST) {
            return NetherBiomeSource.registered(FFDBiomes.WARPED_FOREST);
        }
        return true;
    }

    private static boolean registered(Biome biome) {
        return biome.getRegistryName() != null && ForgeRegistries.BIOMES.getValue(biome.getRegistryName()) == biome;
    }

    public static Biome legacy(FFDVerticalBiome biome) {
        if (biome == FFDVerticalBiome.CRIMSON_FOREST && NetherBiomeSource.registered(FFDBiomes.CRIMSON_FOREST)) {
            return FFDBiomes.CRIMSON_FOREST;
        }
        if (biome == FFDVerticalBiome.WARPED_FOREST && NetherBiomeSource.registered(FFDBiomes.WARPED_FOREST)) {
            return FFDBiomes.WARPED_FOREST;
        }
        if (biome == FFDVerticalBiome.SOUL_SAND_VALLEY && NetherBiomeSource.registered(FFDBiomes.SOUL_SAND_VALLEY)) {
            return FFDBiomes.SOUL_SAND_VALLEY;
        }
        if (biome == FFDVerticalBiome.BASALT_DELTAS && NetherBiomeSource.registered(FFDBiomes.BASALT_DELTAS)) {
            return FFDBiomes.BASALT_DELTAS;
        }
        return Biomes.field_76778_j;
    }

    private final class Climate
    implements VerticalBiomeSample {
        private final int blockX;
        private final int blockY;
        private final int blockZ;
        private final double temperature;
        private final double humidity;

        private Climate(int blockX, int blockY, int blockZ) {
            this.blockX = blockX;
            this.blockY = blockY;
            this.blockZ = blockZ;
            long key = (long)blockX & 0xFFFFFFFFL | (long)blockZ << 32;
            double[] values = (double[])((Map)NetherBiomeSource.this.climates.get()).get(key);
            if (values == null) {
                values = new double[]{(double)((long)(NetherBiomeSource.this.noise.temperature(blockX, blockZ) * 10000.0f)) / 10000.0, (double)((long)(NetherBiomeSource.this.noise.humidity(blockX, blockZ) * 10000.0f)) / 10000.0};
                ((Map)NetherBiomeSource.this.climates.get()).put(key, values);
            }
            this.temperature = values[0];
            this.humidity = values[1];
        }

        @Override
        public int getDimension() {
            return -1;
        }

        @Override
        public long getWorldSeed() {
            return NetherBiomeSource.this.seed;
        }

        @Override
        public int getX() {
            return this.blockX;
        }

        @Override
        public int getY() {
            return this.blockY;
        }

        @Override
        public int getZ() {
            return this.blockZ;
        }

        @Override
        public int getSurfaceY() {
            return 128;
        }

        @Override
        public double getTemperature() {
            return this.temperature;
        }

        @Override
        public double getHumidity() {
            return this.humidity;
        }

        @Override
        public double getContinentalness() {
            return 0.0;
        }

        @Override
        public double getErosion() {
            return 0.0;
        }

        @Override
        public double getWeirdness() {
            return 0.0;
        }

        @Override
        public double getDepth() {
            return 0.0;
        }
    }
}

