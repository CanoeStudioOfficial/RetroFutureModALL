/*
 * Decompiled with CFR 0.152.
 */
package xy177.farmersfuturedelight.common.world.noise;

import java.util.Random;
import xy177.farmersfuturedelight.common.world.noise.FFDImprovedNoise;

public final class FFDLegacyNormalNoise {
    private static final double SECOND_INPUT_FACTOR = 1.0181268882175227;
    private static final double INPUT_FACTOR = 0.0625;
    private static final double VALUE_FACTOR = 0.8333333333333334;
    private static final int OCTAVE_HASH = "octave_-4".hashCode();
    private final FFDImprovedNoise first;
    private final FFDImprovedNoise second;

    public FFDLegacyNormalNoise(long seed) {
        Random source = new Random(seed);
        this.first = FFDLegacyNormalNoise.octave(source.nextLong());
        this.second = FFDLegacyNormalNoise.octave(source.nextLong());
    }

    public double sample(double x, double y, double z) {
        double firstValue = this.first.sample(x * 0.0625, y * 0.0625, z * 0.0625);
        double secondValue = this.second.sample(x * 1.0181268882175227 * 0.0625, y * 1.0181268882175227 * 0.0625, z * 1.0181268882175227 * 0.0625);
        return (firstValue + secondValue) * 0.8333333333333334;
    }

    private static FFDImprovedNoise octave(long positionalSeed) {
        return new FFDImprovedNoise(new Random(positionalSeed ^ (long)OCTAVE_HASH));
    }
}

