/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.hash.Hashing
 */
package xy177.farmersfuturedelight.common.world.biome;

import com.google.common.hash.Hashing;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiome;

public final class FFDVerticalBiomeZoomer {
    private static final long MULTIPLIER = 6364136223846793005L;
    private static final long INCREMENT = 1442695040888963407L;

    private FFDVerticalBiomeZoomer() {
    }

    public static long obfuscateSeed(long seed) {
        return Hashing.sha256().hashLong(seed).asLong();
    }

    public static FFDVerticalBiome getBiome(long zoomSeed, int blockX, int blockY, int blockZ, Source source) {
        int corner = FFDVerticalBiomeZoomer.nearestCorner(zoomSeed, blockX, blockY, blockZ);
        int quartX = (blockX - 2 >> 2) + ((corner & 4) == 0 ? 0 : 1);
        int quartY = (blockY - 2 >> 2) + ((corner & 2) == 0 ? 0 : 1);
        int quartZ = (blockZ - 2 >> 2) + ((corner & 1) == 0 ? 0 : 1);
        return source.getNoiseBiome(quartX, quartY, quartZ);
    }

    public static long nearestQuartXZ(long zoomSeed, int blockX, int blockY, int blockZ) {
        int corner = FFDVerticalBiomeZoomer.nearestCorner(zoomSeed, blockX, blockY, blockZ);
        int offsetX = blockX - 2;
        int offsetZ = blockZ - 2;
        int parentX = offsetX >> 2;
        int parentZ = offsetZ >> 2;
        int quartX = (corner & 4) == 0 ? parentX : parentX + 1;
        int quartZ = (corner & 1) == 0 ? parentZ : parentZ + 1;
        return (long)quartX << 32 | (long)quartZ & 0xFFFFFFFFL;
    }

    private static int nearestCorner(long zoomSeed, int blockX, int blockY, int blockZ) {
        int offsetX = blockX - 2;
        int offsetY = blockY - 2;
        int offsetZ = blockZ - 2;
        int parentX = offsetX >> 2;
        int parentY = offsetY >> 2;
        int parentZ = offsetZ >> 2;
        double fractionX = (double)(offsetX & 3) / 4.0;
        double fractionY = (double)(offsetY & 3) / 4.0;
        double fractionZ = (double)(offsetZ & 3) / 4.0;
        int nearestCorner = 0;
        double nearestDistance = Double.POSITIVE_INFINITY;
        for (int corner = 0; corner < 8; ++corner) {
            boolean lowZ;
            int quartZ;
            boolean lowY;
            int quartY;
            boolean lowX = (corner & 4) == 0;
            int quartX = lowX ? parentX : parentX + 1;
            double distance = FFDVerticalBiomeZoomer.fiddledDistance(zoomSeed, quartX, quartY = (lowY = (corner & 2) == 0) ? parentY : parentY + 1, quartZ = (lowZ = (corner & 1) == 0) ? parentZ : parentZ + 1, lowX ? fractionX : fractionX - 1.0, lowY ? fractionY : fractionY - 1.0, lowZ ? fractionZ : fractionZ - 1.0);
            if (!(nearestDistance > distance)) continue;
            nearestCorner = corner;
            nearestDistance = distance;
        }
        return nearestCorner;
    }

    private static double fiddledDistance(long seed, int x, int y, int z, double distanceX, double distanceY, double distanceZ) {
        long random = seed;
        random = FFDVerticalBiomeZoomer.next(random, x);
        random = FFDVerticalBiomeZoomer.next(random, y);
        random = FFDVerticalBiomeZoomer.next(random, z);
        random = FFDVerticalBiomeZoomer.next(random, x);
        random = FFDVerticalBiomeZoomer.next(random, y);
        random = FFDVerticalBiomeZoomer.next(random, z);
        double fiddleX = FFDVerticalBiomeZoomer.fiddle(random);
        random = FFDVerticalBiomeZoomer.next(random, seed);
        double fiddleY = FFDVerticalBiomeZoomer.fiddle(random);
        random = FFDVerticalBiomeZoomer.next(random, seed);
        double fiddleZ = FFDVerticalBiomeZoomer.fiddle(random);
        return FFDVerticalBiomeZoomer.square(distanceZ + fiddleZ) + FFDVerticalBiomeZoomer.square(distanceY + fiddleY) + FFDVerticalBiomeZoomer.square(distanceX + fiddleX);
    }

    private static long next(long value, long salt) {
        value *= value * 6364136223846793005L + 1442695040888963407L;
        return value + salt;
    }

    private static double fiddle(long value) {
        double uniform = (double)Math.floorMod(value >> 24, 1024L) / 1024.0;
        return (uniform - 0.5) * 0.9;
    }

    private static double square(double value) {
        return value * value;
    }

    public static interface Source {
        public FFDVerticalBiome getNoiseBiome(int var1, int var2, int var3);
    }
}

