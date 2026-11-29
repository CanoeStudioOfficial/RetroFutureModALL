/*
 * Decompiled with CFR 0.152.
 */
package xy177.farmersfuturedelight.common.world.noise;

import java.util.Arrays;
import xy177.farmersfuturedelight.common.world.noise.FFDImprovedNoise;
import xy177.farmersfuturedelight.common.world.noise.FFDXoroshiroRandom;

public final class FFDPerlinNoise {
    private final FFDImprovedNoise[] levels;
    private final double[] amplitudes;
    private final double lowestFrequencyInputFactor;
    private final double lowestFrequencyValueFactor;
    private final double maxValue;

    private FFDPerlinNoise(FFDXoroshiroRandom random, int firstOctave, double[] amplitudes, boolean newInitialization) {
        this.amplitudes = Arrays.copyOf(amplitudes, amplitudes.length);
        this.levels = new FFDImprovedNoise[amplitudes.length];
        int zeroOctaveIndex = -firstOctave;
        if (newInitialization) {
            FFDXoroshiroRandom.PositionalFactory positional = random.forkPositional();
            for (int i = 0; i < amplitudes.length; ++i) {
                if (amplitudes[i] == 0.0) continue;
                this.levels[i] = new FFDImprovedNoise(positional.fromHashOf("octave_" + (firstOctave + i)));
            }
        } else {
            FFDImprovedNoise zeroOctave = new FFDImprovedNoise(random);
            if (zeroOctaveIndex >= 0 && zeroOctaveIndex < amplitudes.length && amplitudes[zeroOctaveIndex] != 0.0) {
                this.levels[zeroOctaveIndex] = zeroOctave;
            }
            for (int i = zeroOctaveIndex - 1; i >= 0; --i) {
                if (i < amplitudes.length && amplitudes[i] != 0.0) {
                    this.levels[i] = new FFDImprovedNoise(random);
                    continue;
                }
                random.consume(262);
            }
            if (zeroOctaveIndex < amplitudes.length - 1) {
                throw new IllegalArgumentException("Positive octaves are not supported by legacy initialization");
            }
        }
        this.lowestFrequencyInputFactor = Math.pow(2.0, -zeroOctaveIndex);
        this.lowestFrequencyValueFactor = Math.pow(2.0, amplitudes.length - 1) / (Math.pow(2.0, amplitudes.length) - 1.0);
        this.maxValue = this.edgeValue(2.0);
    }

    public static FFDPerlinNoise create(FFDXoroshiroRandom random, int firstOctave, double[] amplitudes) {
        return new FFDPerlinNoise(random, firstOctave, amplitudes, true);
    }

    public static FFDPerlinNoise createLegacy(FFDXoroshiroRandom random, int firstOctave, double[] amplitudes) {
        return new FFDPerlinNoise(random, firstOctave, amplitudes, false);
    }

    public double sample(double x, double y, double z) {
        return this.sample(x, y, z, 0.0, 0.0);
    }

    public double sample(double x, double y, double z, double yScale, double yFudge) {
        double value = 0.0;
        double inputFactor = this.lowestFrequencyInputFactor;
        double valueFactor = this.lowestFrequencyValueFactor;
        for (int i = 0; i < this.levels.length; ++i) {
            FFDImprovedNoise noise = this.levels[i];
            if (noise != null) {
                value += this.amplitudes[i] * noise.sample(FFDPerlinNoise.wrap(x * inputFactor), FFDPerlinNoise.wrap(y * inputFactor), FFDPerlinNoise.wrap(z * inputFactor), yScale * inputFactor, yFudge * inputFactor) * valueFactor;
            }
            inputFactor *= 2.0;
            valueFactor /= 2.0;
        }
        return value;
    }

    public FFDImprovedNoise octave(int octave) {
        return this.levels[this.levels.length - 1 - octave];
    }

    public double maxValue() {
        return this.maxValue;
    }

    public double maxBrokenValue(double yScale) {
        return this.edgeValue(yScale + 2.0);
    }

    private double edgeValue(double noiseValue) {
        double value = 0.0;
        double factor = this.lowestFrequencyValueFactor;
        for (int i = 0; i < this.levels.length; ++i) {
            if (this.levels[i] != null) {
                value += this.amplitudes[i] * noiseValue * factor;
            }
            factor /= 2.0;
        }
        return value;
    }

    public static double wrap(double value) {
        return value - Math.floor(value / 3.3554432E7 + 0.5) * 3.3554432E7;
    }
}

