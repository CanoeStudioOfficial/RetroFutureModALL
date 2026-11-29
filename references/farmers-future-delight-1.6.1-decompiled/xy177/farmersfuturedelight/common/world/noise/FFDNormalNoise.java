/*
 * Decompiled with CFR 0.152.
 */
package xy177.farmersfuturedelight.common.world.noise;

import xy177.farmersfuturedelight.common.world.noise.FFDPerlinNoise;
import xy177.farmersfuturedelight.common.world.noise.FFDXoroshiroRandom;

public final class FFDNormalNoise {
    private static final double SECOND_INPUT_FACTOR = 1.0181268882175227;
    private final FFDPerlinNoise first;
    private final FFDPerlinNoise second;
    private final double valueFactor;
    private final double maxValue;

    public FFDNormalNoise(FFDXoroshiroRandom random, int firstOctave, double[] amplitudes) {
        this.first = FFDPerlinNoise.create(random, firstOctave, amplitudes);
        this.second = FFDPerlinNoise.create(random, firstOctave, amplitudes);
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < amplitudes.length; ++i) {
            if (amplitudes[i] == 0.0) continue;
            min = Math.min(min, i);
            max = Math.max(max, i);
        }
        if (min == Integer.MAX_VALUE) {
            throw new IllegalArgumentException("Normal noise needs at least one non-zero amplitude");
        }
        this.valueFactor = 0.16666666666666666 / FFDNormalNoise.expectedDeviation(max - min);
        this.maxValue = (this.first.maxValue() + this.second.maxValue()) * this.valueFactor;
    }

    public double sample(double x, double y, double z) {
        return (this.first.sample(x, y, z) + this.second.sample(x * 1.0181268882175227, y * 1.0181268882175227, z * 1.0181268882175227)) * this.valueFactor;
    }

    public double maxValue() {
        return this.maxValue;
    }

    private static double expectedDeviation(int octaveSpan) {
        return 0.1 * (1.0 + 1.0 / ((double)octaveSpan + 1.0));
    }
}

