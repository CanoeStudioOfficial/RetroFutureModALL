/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.init.Biomes
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.gen.NoiseGeneratorImproved
 *  net.minecraft.world.gen.layer.GenLayer
 *  net.minecraft.world.gen.layer.IntCache
 *  net.minecraftforge.common.BiomeDictionary
 *  net.minecraftforge.common.BiomeDictionary$Type
 */
package xy177.farmersfuturedelight.common.world.biome;

import java.util.Random;
import net.minecraft.init.Biomes;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.NoiseGeneratorImproved;
import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.IntCache;
import net.minecraftforge.common.BiomeDictionary;
import xy177.farmersfuturedelight.common.registry.FFDBiomes;

public final class GenLayerModernOcean
extends GenLayer {
    private static final int WARM = 0;
    private static final int LUKEWARM = 1;
    private static final int NORMAL = 2;
    private static final int COLD = 3;
    private static final int FROZEN = 4;
    private static final int TEMPERATURE_GRID_SHIFT = 5;
    private static final int TEMPERATURE_GRID_SIZE = 32;
    private static final int TEMPERATURE_GRID_MASK = 31;
    private static final double TEMPERATURE_FREQUENCY = 4.8828125E-4;
    private static final int[] NO_COAST = new int[0];
    private final NoiseGeneratorImproved temperatureNoise;
    private final int coordinateScale;

    public GenLayerModernOcean(long layerSeed, long worldSeed, GenLayer parent, int coordinateScale) {
        super(layerSeed);
        if (coordinateScale != 1 && coordinateScale != 4) {
            throw new IllegalArgumentException("Unsupported ocean coordinate scale: " + coordinateScale);
        }
        this.field_75909_a = parent;
        this.coordinateScale = coordinateScale;
        this.temperatureNoise = new NoiseGeneratorImproved(new Random(worldSeed ^ 0x6A09E667F3BCC909L));
    }

    public int[] func_75904_a(int areaX, int areaZ, int areaWidth, int areaHeight) {
        int coastRadius = Math.max(1, 32 / this.coordinateScale);
        int radiusSquared = coastRadius * coastRadius;
        int parentX = areaX - coastRadius;
        int parentZ = areaZ - coastRadius;
        int parentWidth = areaWidth + coastRadius * 2;
        int parentHeight = areaHeight + coastRadius * 2;
        int[] parentBiomes = this.field_75909_a.func_75904_a(parentX, parentZ, parentWidth, parentHeight);
        int startX = areaX * this.coordinateScale;
        int startZ = areaZ * this.coordinateScale;
        int gridX = startX >> 5;
        int gridZ = startZ >> 5;
        int gridWidth = (startX + (areaWidth - 1) * this.coordinateScale >> 5) - gridX + 2;
        int gridHeight = (startZ + (areaHeight - 1) * this.coordinateScale >> 5) - gridZ + 2;
        double[] temperatures = null;
        int[] coastDistances = null;
        int[] result = IntCache.func_76445_a((int)(areaWidth * areaHeight));
        int oceanId = Biome.func_185362_a((Biome)Biomes.field_76771_b);
        int deepOceanId = Biome.func_185362_a((Biome)Biomes.field_150575_M);
        int frozenOceanId = Biome.func_185362_a((Biome)Biomes.field_76776_l);
        for (int z = 0; z < areaHeight; ++z) {
            int blockZ = startZ + z * this.coordinateScale;
            int sampleZ = (blockZ >> 5) - gridZ;
            double fractionZ = (double)(blockZ & 0x1F) / 32.0;
            for (int x = 0; x < areaWidth; ++x) {
                double south;
                double fractionX;
                int east;
                int blockX;
                int sampleX;
                int west;
                double north;
                double value;
                int parentIndex = x + coastRadius + (z + coastRadius) * parentWidth;
                int original = parentBiomes[parentIndex];
                if (original != oceanId && original != deepOceanId && original != frozenOceanId) {
                    result[x + z * areaWidth] = original;
                    continue;
                }
                if (temperatures == null) {
                    temperatures = new double[gridWidth * gridHeight];
                    double gridFrequency = 0.015625;
                    this.temperatureNoise.func_76308_a(temperatures, (double)gridX * gridFrequency, 0.0, (double)gridZ * gridFrequency, gridWidth, 1, gridHeight, gridFrequency, 1.0, gridFrequency, 1.0);
                }
                if (Math.abs(value = GenLayerModernOcean.lerp(north = GenLayerModernOcean.lerp(temperatures[west = (sampleX = ((blockX = startX + x * this.coordinateScale) >> 5) - gridX) * gridHeight + sampleZ], temperatures[east = west + gridHeight], fractionX = (double)(blockX & 0x1F) / 32.0), south = GenLayerModernOcean.lerp(temperatures[west + 1], temperatures[east + 1], fractionX), fractionZ)) > 0.4) {
                    if (coastDistances == null) {
                        coastDistances = GenLayerModernOcean.horizontalCoastDistances(parentBiomes, parentWidth, parentHeight, coastRadius, oceanId, deepOceanId, frozenOceanId);
                    }
                    if (coastDistances != NO_COAST) {
                        int distanceSquared = GenLayerModernOcean.closestCoastSquared(coastDistances, parentWidth, x + coastRadius, z + coastRadius, coastRadius, radiusSquared);
                        double magnitude = GenLayerModernOcean.lerp(0.3, Math.abs(value), (double)distanceSquared / (double)radiusSquared);
                        value = Math.copySign(magnitude, value);
                    }
                }
                result[x + z * areaWidth] = GenLayerModernOcean.biomeId(GenLayerModernOcean.classify(value), original == deepOceanId);
            }
        }
        return result;
    }

    private static double lerp(double first, double second, double fraction) {
        return first + (second - first) * fraction;
    }

    private static int classify(double value) {
        if (value > 0.4) {
            return 0;
        }
        if (value > 0.2) {
            return 1;
        }
        if (value < -0.4) {
            return 4;
        }
        return value < -0.2 ? 3 : 2;
    }

    private static int biomeId(int temperature, boolean deep) {
        if (temperature == 0) {
            return Biome.func_185362_a((Biome)FFDBiomes.WARM_OCEAN);
        }
        if (temperature == 1) {
            return Biome.func_185362_a((Biome)(deep ? FFDBiomes.DEEP_LUKEWARM_OCEAN : FFDBiomes.LUKEWARM_OCEAN));
        }
        if (temperature == 3) {
            return Biome.func_185362_a((Biome)(deep ? FFDBiomes.DEEP_COLD_OCEAN : FFDBiomes.COLD_OCEAN));
        }
        if (temperature == 4) {
            return Biome.func_185362_a((Biome)(deep ? FFDBiomes.DEEP_FROZEN_OCEAN : FFDBiomes.FROZEN_OCEAN));
        }
        return Biome.func_185362_a((Biome)(deep ? Biomes.field_150575_M : Biomes.field_76771_b));
    }

    private static int[] horizontalCoastDistances(int[] biomes, int width, int height, int radius, int oceanId, int deepOceanId, int frozenOceanId) {
        int[] distances = IntCache.func_76445_a((int)(width * height));
        boolean hasCoast = false;
        for (int z = 0; z < height; ++z) {
            int x;
            int row = z * width;
            int distance = radius;
            boolean hasLand = false;
            for (x = 0; x < width; ++x) {
                int id = biomes[row + x];
                if (id != oceanId && id != deepOceanId && id != frozenOceanId && !GenLayerModernOcean.isAnyOcean(id)) {
                    distance = 0;
                    hasLand = true;
                } else if (distance < radius) {
                    // empty if block
                }
                distances[row + x] = ++distance;
            }
            if (!hasLand) continue;
            hasCoast = true;
            distance = radius;
            for (x = width - 1; x >= 0; --x) {
                int previous = distances[row + x];
                distances[row + x] = distance = Math.min(previous, distance + 1);
            }
        }
        return hasCoast ? distances : NO_COAST;
    }

    private static int closestCoastSquared(int[] distances, int width, int x, int z, int radius, int radiusSquared) {
        int verticalSquared;
        int center = x + z * width;
        int horizontal = distances[center];
        int best = horizontal * horizontal;
        for (int offset = 1; offset < radius && (verticalSquared = offset * offset) < best; ++offset) {
            horizontal = Math.min(distances[center - offset * width], distances[center + offset * width]);
            best = Math.min(best, horizontal * horizontal + verticalSquared);
        }
        return Math.min(best, radiusSquared);
    }

    private static boolean isAnyOcean(int id) {
        Biome biome = Biome.func_150568_d((int)id);
        return biome != null && BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.OCEAN);
    }
}

