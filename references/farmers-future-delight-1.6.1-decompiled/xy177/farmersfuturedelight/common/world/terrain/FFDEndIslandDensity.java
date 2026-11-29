/*
 * Decompiled with CFR 0.152.
 */
package xy177.farmersfuturedelight.common.world.terrain;

import java.util.Random;
import xy177.farmersfuturedelight.common.world.noise.FFDSimplexNoise;
import xy177.farmersfuturedelight.common.world.terrain.FFDDensityFunction;

final class FFDEndIslandDensity
implements FFDDensityFunction {
    private final FFDSimplexNoise islandNoise;

    FFDEndIslandDensity(long seed) {
        Random random = new Random(seed);
        for (int i = 0; i < 17292; ++i) {
            random.nextInt();
        }
        this.islandNoise = new FFDSimplexNoise(random);
    }

    @Override
    public double sample(int x, int y, int z) {
        return ((double)this.heightValue(x / 8, z / 8) - 8.0) / 128.0;
    }

    private float heightValue(int x, int z) {
        int halfX = x / 2;
        int halfZ = z / 2;
        int remainderX = x % 2;
        int remainderZ = z % 2;
        float height = FFDEndIslandDensity.clamp(100.0f - (float)Math.sqrt(x * x + z * z) * 8.0f, -100.0f, 80.0f);
        for (int offsetX = -12; offsetX <= 12; ++offsetX) {
            for (int offsetZ = -12; offsetZ <= 12; ++offsetZ) {
                long sampleX = halfX + offsetX;
                long sampleZ = halfZ + offsetZ;
                if (sampleX * sampleX + sampleZ * sampleZ <= 4096L || this.islandNoise.sample(sampleX, sampleZ) >= (double)-0.9f) continue;
                float scale = ((float)Math.abs(sampleX) * 3439.0f + (float)Math.abs(sampleZ) * 147.0f) % 13.0f + 9.0f;
                float dx = (float)remainderX - (float)offsetX * 2.0f;
                float dz = (float)remainderZ - (float)offsetZ * 2.0f;
                float candidate = FFDEndIslandDensity.clamp(100.0f - (float)Math.sqrt(dx * dx + dz * dz) * scale, -100.0f, 80.0f);
                height = Math.max(height, candidate);
            }
        }
        return height;
    }

    private static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }
}

