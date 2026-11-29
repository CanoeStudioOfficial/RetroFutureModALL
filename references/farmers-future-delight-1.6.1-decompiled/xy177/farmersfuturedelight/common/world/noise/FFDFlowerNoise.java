/*
 * Decompiled with CFR 0.152.
 */
package xy177.farmersfuturedelight.common.world.noise;

import java.util.Random;
import xy177.farmersfuturedelight.common.world.noise.FFDImprovedNoise;

public strictfp final class FFDFlowerNoise {
    private static final double SECOND_INPUT_FACTOR = 1.0181268882175227;
    private static final float VALUE_FACTOR = (float)(0.955388882960065 / (0.8106743493735633 * Math.sqrt(2.0)));
    private static final int OCTAVE_HASH = "octave_0".hashCode();
    private final FFDImprovedNoise first;
    private final FFDImprovedNoise second;

    public FFDFlowerNoise(long seed) {
        Random random = new Random(seed);
        this.first = new FFDImprovedNoise(new Random(random.nextLong() ^ (long)OCTAVE_HASH));
        this.second = new FFDImprovedNoise(new Random(random.nextLong() ^ (long)OCTAVE_HASH));
    }

    public float sample(double x, double y, double z) {
        float value = VALUE_FACTOR * this.first.sampleFloat(x, y, z);
        return value += VALUE_FACTOR * this.second.sampleFloat(x * 1.0181268882175227, y * 1.0181268882175227, z * 1.0181268882175227);
    }
}

