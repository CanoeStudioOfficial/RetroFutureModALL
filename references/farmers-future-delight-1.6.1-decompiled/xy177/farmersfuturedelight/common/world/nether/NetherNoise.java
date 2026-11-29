/*
 * Decompiled with CFR 0.152.
 */
package xy177.farmersfuturedelight.common.world.nether;

import java.util.Random;
import xy177.farmersfuturedelight.common.world.noise.FFDImprovedNoise;

public strictfp final class NetherNoise {
    private final Stack minimum;
    private final Stack maximum;
    private final Stack main;
    private final ClimateNoise temperature;
    private final ClimateNoise humidity;

    public NetherNoise(long seed) {
        Random random = new Random(seed);
        this.minimum = new Stack(random, 16, 2053.236, 0.9999847412109375);
        this.maximum = new Stack(random, 16, 2053.236, 0.9999847412109375);
        this.main = new Stack(random, 8, 34.2206, 12.75);
        this.temperature = new ClimateNoise(seed);
        this.humidity = new ClimateNoise(seed + 1L);
    }

    public float temperature(int blockX, int blockZ) {
        return this.temperature.sample((double)blockX * 0.25, 0.0, (double)blockZ * 0.25);
    }

    public float humidity(int blockX, int blockZ) {
        return this.humidity.sample((double)blockX * 0.25, 0.0, (double)blockZ * 0.25);
    }

    public float terrain(int blockX, int blockY, int blockZ) {
        double limitX = (double)blockX * 171.103;
        double limitY = (double)blockY * 256.6545;
        double limitZ = (double)blockZ * 171.103;
        float alpha = NetherNoise.clamp(this.main.sample(limitX / 80.0, limitY / 60.0, limitZ / 80.0) + 0.5f);
        return NetherNoise.lerp(alpha, this.minimum.sample(limitX, limitY, limitZ), this.maximum.sample(limitX, limitY, limitZ));
    }

    public float node(int blockX, int blockY, int blockZ) {
        float upperGradient = 1.0f + (float)(Math.max(104, Math.min(128, blockY)) - 104) * -0.041666668f;
        float top = NetherNoise.lerp(upperGradient, 0.9375f, this.terrain(blockX, blockY, blockZ));
        return NetherNoise.lerp(NetherNoise.clamp((float)(blockY + 8) / 32.0f), 2.5f, top) * 0.64f;
    }

    public float[] lattice(int chunkX, int chunkZ) {
        float[] values = new float[425];
        for (int cellZ = 0; cellZ <= 4; ++cellZ) {
            for (int cellX = 0; cellX <= 4; ++cellX) {
                for (int cellY = 0; cellY <= 16; ++cellY) {
                    values[NetherNoise.index((int)cellX, (int)cellY, (int)cellZ)] = this.node(chunkX * 16 + cellX * 4, cellY * 8, chunkZ * 16 + cellZ * 4);
                }
            }
        }
        return values;
    }

    public static float density(float[] values, int localX, int blockY, int localZ) {
        int cellX = localX >> 2;
        int cellY = blockY >> 3;
        int cellZ = localZ >> 2;
        float alphaX = (float)(localX & 3) * 0.25f;
        float alphaZ = (float)(localZ & 3) * 0.25f;
        float low = NetherNoise.plane(values, cellX, cellY, cellZ, alphaX, alphaZ);
        float high = NetherNoise.plane(values, cellX, cellY + 1, cellZ, alphaX, alphaZ);
        float increment = (high - low) * 0.125f;
        for (int offsetY = 0; offsetY < (blockY & 7); ++offsetY) {
            low += increment;
        }
        return NetherNoise.squeeze(low);
    }

    public static void column(float[] values, int localX, int localZ, float[] output) {
        int cellX = localX >> 2;
        int cellZ = localZ >> 2;
        float alphaX = (float)(localX & 3) * 0.25f;
        float alphaZ = (float)(localZ & 3) * 0.25f;
        float low = NetherNoise.plane(values, cellX, 0, cellZ, alphaX, alphaZ);
        for (int cellY = 0; cellY < 16; ++cellY) {
            float high = NetherNoise.plane(values, cellX, cellY + 1, cellZ, alphaX, alphaZ);
            float value = low;
            float increment = (high - low) * 0.125f;
            for (int offsetY = 0; offsetY < 8; ++offsetY) {
                output[cellY * 8 + offsetY] = NetherNoise.squeeze(value);
                value += increment;
            }
            low = high;
        }
    }

    private static float plane(float[] values, int cellX, int cellY, int cellZ, float alphaX, float alphaZ) {
        return NetherNoise.lerp(alphaX, NetherNoise.lerp(alphaZ, values[NetherNoise.index(cellX, cellY, cellZ)], values[NetherNoise.index(cellX, cellY, cellZ + 1)]), NetherNoise.lerp(alphaZ, values[NetherNoise.index(cellX + 1, cellY, cellZ)], values[NetherNoise.index(cellX + 1, cellY, cellZ + 1)]));
    }

    private static float squeeze(float value) {
        float clamped = Math.max(-1.0f, Math.min(1.0f, value));
        return clamped / 2.0f - clamped * clamped * clamped / 24.0f;
    }

    private static int index(int cellX, int cellY, int cellZ) {
        return (cellZ * 5 + cellX) * 17 + cellY;
    }

    private static float clamp(float value) {
        return Math.max(0.0f, Math.min(1.0f, value));
    }

    private static float lerp(float alpha, float first, float second) {
        return first + alpha * (second - first);
    }

    private strictfp static final class ClimateNoise {
        private final FFDImprovedNoise[] levels = new FFDImprovedNoise[4];
        private final float[] amplitudes = new float[4];

        private ClimateNoise(long seed) {
            Random random = new Random(seed);
            double baseAmplitude = 0.9494731054427981;
            double lower = baseAmplitude * 0.6666666666666666;
            double upper = lower * 0.5;
            double variance = Math.pow(0.2702247831245211 * lower, 2.0) + Math.pow(0.2702247831245211 * upper, 2.0);
            float factor = (float)((lower + upper) / 3.0 / (Math.sqrt(variance) * Math.sqrt(2.0)) * baseAmplitude);
            for (int stack = 0; stack < 2; ++stack) {
                new FFDImprovedNoise(random);
                for (int skipped = 6; skipped >= 2; --skipped) {
                    for (int draw = 0; draw < 262; ++draw) {
                        random.nextInt();
                    }
                }
                this.levels[stack * 2 + 1] = new FFDImprovedNoise(random);
                this.levels[stack * 2] = new FFDImprovedNoise(random);
                this.amplitudes[stack * 2] = 0.6666667f * factor;
                this.amplitudes[stack * 2 + 1] = 0.33333334f * factor;
            }
        }

        private float sample(double blockX, double blockY, double blockZ) {
            float value = 0.0f;
            for (int index = 0; index < this.levels.length; ++index) {
                double frequency = Math.pow(2.0, -7 + (index & 1));
                if (index >= 2) {
                    frequency *= 1.0181268882175227;
                }
                value += this.amplitudes[index] * this.levels[index].sampleFloat(blockX * frequency, blockY * frequency, blockZ * frequency);
            }
            return value;
        }
    }

    private strictfp static final class Stack {
        private final FFDImprovedNoise[] levels;
        private final double[] frequencies;
        private final float[] amplitudes;
        private final double smearY;

        private Stack(Random random, int count, double smearY, double amplitude) {
            this.levels = new FFDImprovedNoise[count];
            this.frequencies = new double[count];
            this.amplitudes = new float[count];
            this.smearY = smearY;
            double frequency = 1.0;
            amplitude /= Math.pow(2.0, count) - 1.0;
            for (int octave = 0; octave < count; ++octave) {
                this.levels[octave] = new FFDImprovedNoise(random);
                this.frequencies[octave] = frequency;
                this.amplitudes[octave] = (float)amplitude;
                frequency /= 2.0;
                amplitude *= 2.0;
            }
        }

        private float sample(double blockX, double blockY, double blockZ) {
            float value = 0.0f;
            for (int octave = 0; octave < this.levels.length; ++octave) {
                double frequency = this.frequencies[octave];
                value += this.amplitudes[octave] * this.levels[octave].sampleFloat(blockX * frequency, blockY * frequency, blockZ * frequency, this.smearY * frequency);
            }
            return value;
        }
    }
}

