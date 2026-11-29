/*
 * Decompiled with CFR 0.152.
 */
package xy177.farmersfuturedelight.common.world.noise;

import java.util.Arrays;
import xy177.farmersfuturedelight.common.world.noise.FFDImprovedNoise;
import xy177.farmersfuturedelight.common.world.noise.FFDPerlinNoise;
import xy177.farmersfuturedelight.common.world.noise.FFDXoroshiroRandom;

public final class FFDBlendedNoise {
    private final FFDPerlinNoise minLimitNoise;
    private final FFDPerlinNoise maxLimitNoise;
    private final FFDPerlinNoise mainNoise;
    private final double xzMultiplier;
    private final double yMultiplier;
    private final double xzFactor;
    private final double yFactor;
    private final double smearScaleMultiplier;

    public FFDBlendedNoise(FFDXoroshiroRandom random, double xzScale, double yScale, double xzFactor, double yFactor, double smearScaleMultiplier) {
        double[] limitAmplitudes = new double[16];
        double[] mainAmplitudes = new double[8];
        Arrays.fill(limitAmplitudes, 1.0);
        Arrays.fill(mainAmplitudes, 1.0);
        this.minLimitNoise = FFDPerlinNoise.createLegacy(random, -15, limitAmplitudes);
        this.maxLimitNoise = FFDPerlinNoise.createLegacy(random, -15, limitAmplitudes);
        this.mainNoise = FFDPerlinNoise.createLegacy(random, -7, mainAmplitudes);
        this.xzMultiplier = 684.412 * xzScale;
        this.yMultiplier = 684.412 * yScale;
        this.xzFactor = xzFactor;
        this.yFactor = yFactor;
        this.smearScaleMultiplier = smearScaleMultiplier;
    }

    public double sample(int blockX, int blockY, int blockZ) {
        double limitX = (double)blockX * this.xzMultiplier;
        double limitY = (double)blockY * this.yMultiplier;
        double limitZ = (double)blockZ * this.xzMultiplier;
        double mainX = limitX / this.xzFactor;
        double mainY = limitY / this.yFactor;
        double mainZ = limitZ / this.xzFactor;
        double limitSmear = this.yMultiplier * this.smearScaleMultiplier;
        double mainSmear = limitSmear / this.yFactor;
        double mainValue = 0.0;
        double octaveScale = 1.0;
        for (int i = 0; i < 8; ++i) {
            FFDImprovedNoise noise = this.mainNoise.octave(i);
            if (noise != null) {
                mainValue += noise.sample(FFDPerlinNoise.wrap(mainX * octaveScale), FFDPerlinNoise.wrap(mainY * octaveScale), FFDPerlinNoise.wrap(mainZ * octaveScale), mainSmear * octaveScale, mainY * octaveScale) / octaveScale;
            }
            octaveScale /= 2.0;
        }
        double blend = (mainValue / 10.0 + 1.0) / 2.0;
        boolean maxOnly = blend >= 1.0;
        boolean minOnly = blend <= 0.0;
        double minValue = 0.0;
        double maxValue = 0.0;
        octaveScale = 1.0;
        for (int i = 0; i < 16; ++i) {
            double x = FFDPerlinNoise.wrap(limitX * octaveScale);
            double y = FFDPerlinNoise.wrap(limitY * octaveScale);
            double z = FFDPerlinNoise.wrap(limitZ * octaveScale);
            double yScale = limitSmear * octaveScale;
            FFDImprovedNoise minNoise = this.minLimitNoise.octave(i);
            FFDImprovedNoise maxNoise = this.maxLimitNoise.octave(i);
            if (!maxOnly && minNoise != null) {
                minValue += minNoise.sample(x, y, z, yScale, limitY * octaveScale) / octaveScale;
            }
            if (!minOnly && maxNoise != null) {
                maxValue += maxNoise.sample(x, y, z, yScale, limitY * octaveScale) / octaveScale;
            }
            octaveScale /= 2.0;
        }
        return FFDBlendedNoise.clampedLerp(blend, minValue / 512.0, maxValue / 512.0) / 128.0;
    }

    private static double clampedLerp(double amount, double first, double second) {
        if (amount <= 0.0) {
            return first;
        }
        if (amount >= 1.0) {
            return second;
        }
        return first + amount * (second - first);
    }
}

