/*
 * Decompiled with CFR 0.152.
 */
package xy177.farmersfuturedelight.common.world.noise;

import java.util.Random;
import xy177.farmersfuturedelight.common.world.noise.FFDXoroshiroRandom;

public final class FFDImprovedNoise {
    private static final int[] GRADIENT_X = new int[]{1, -1, 1, -1, 1, -1, 1, -1, 0, 0, 0, 0, 1, 0, -1, 0};
    private static final int[] GRADIENT_Y = new int[]{1, 1, -1, -1, 0, 0, 0, 0, 1, -1, 1, -1, 1, -1, 1, -1};
    private static final int[] GRADIENT_Z = new int[]{0, 0, 0, 0, 1, 1, -1, -1, 1, 1, -1, -1, 0, 1, 0, -1};
    private final int[] permutations = new int[256];
    private final double offsetX;
    private final double offsetY;
    private final double offsetZ;

    FFDImprovedNoise(FFDXoroshiroRandom random) {
        int i;
        this.offsetX = random.nextDouble() * 256.0;
        this.offsetY = random.nextDouble() * 256.0;
        this.offsetZ = random.nextDouble() * 256.0;
        for (i = 0; i < 256; ++i) {
            this.permutations[i] = i;
        }
        for (i = 0; i < 256; ++i) {
            int offset = random.nextInt(256 - i);
            int value = this.permutations[i];
            this.permutations[i] = this.permutations[i + offset];
            this.permutations[i + offset] = value;
        }
    }

    public FFDImprovedNoise(Random random) {
        int i;
        this.offsetX = random.nextDouble() * 256.0;
        this.offsetY = random.nextDouble() * 256.0;
        this.offsetZ = random.nextDouble() * 256.0;
        for (i = 0; i < 256; ++i) {
            this.permutations[i] = i;
        }
        for (i = 0; i < 256; ++i) {
            int offset = random.nextInt(256 - i);
            int value = this.permutations[i];
            this.permutations[i] = this.permutations[i + offset];
            this.permutations[i + offset] = value;
        }
    }

    public double sample(double x, double y, double z) {
        return this.sample(x, y, z, 0.0, 0.0);
    }

    public strictfp float sampleFloat(double inputX, double inputY, double inputZ) {
        return this.sampleFloat(inputX, inputY, inputZ, 0.0);
    }

    public strictfp float sampleFloat(double inputX, double inputY, double inputZ, double smearY) {
        float localY;
        double x = FFDImprovedNoise.wrap(inputX) + this.offsetX;
        double y = FFDImprovedNoise.wrap(inputY) + this.offsetY;
        double z = FFDImprovedNoise.wrap(inputZ) + this.offsetZ;
        int floorX = FFDImprovedNoise.floor(x);
        int floorY = FFDImprovedNoise.floor(y);
        int floorZ = FFDImprovedNoise.floor(z);
        float localX = (float)(x - (double)floorX);
        float originalY = localY = (float)(y - (double)floorY);
        if (smearY != 0.0) {
            double relativeY = y - (double)floorY;
            double limit = inputY >= 0.0 && inputY < relativeY ? inputY : relativeY;
            localY = (float)(relativeY - Math.floor(limit / smearY + (double)1.0E-7f) * smearY);
        }
        float localZ = (float)(z - (double)floorZ);
        int x0 = this.permutations[floorX & 0xFF];
        int x1 = this.permutations[floorX + 1 & 0xFF];
        int xy00 = this.permutations[x0 + floorY & 0xFF];
        int xy01 = this.permutations[x0 + floorY + 1 & 0xFF];
        int xy10 = this.permutations[x1 + floorY & 0xFF];
        int xy11 = this.permutations[x1 + floorY + 1 & 0xFF];
        float d000 = FFDImprovedNoise.gradientFloat(this.permutations[xy00 + floorZ & 0xFF], localX, localY, localZ);
        float d100 = FFDImprovedNoise.gradientFloat(this.permutations[xy10 + floorZ & 0xFF], localX - 1.0f, localY, localZ);
        float d010 = FFDImprovedNoise.gradientFloat(this.permutations[xy01 + floorZ & 0xFF], localX, localY - 1.0f, localZ);
        float d110 = FFDImprovedNoise.gradientFloat(this.permutations[xy11 + floorZ & 0xFF], localX - 1.0f, localY - 1.0f, localZ);
        float d001 = FFDImprovedNoise.gradientFloat(this.permutations[xy00 + floorZ + 1 & 0xFF], localX, localY, localZ - 1.0f);
        float d101 = FFDImprovedNoise.gradientFloat(this.permutations[xy10 + floorZ + 1 & 0xFF], localX - 1.0f, localY, localZ - 1.0f);
        float d011 = FFDImprovedNoise.gradientFloat(this.permutations[xy01 + floorZ + 1 & 0xFF], localX, localY - 1.0f, localZ - 1.0f);
        float d111 = FFDImprovedNoise.gradientFloat(this.permutations[xy11 + floorZ + 1 & 0xFF], localX - 1.0f, localY - 1.0f, localZ - 1.0f);
        float alphaX = FFDImprovedNoise.smoothstepFloat(localX);
        float alphaY = FFDImprovedNoise.smoothstepFloat(originalY);
        float alphaZ = FFDImprovedNoise.smoothstepFloat(localZ);
        return FFDImprovedNoise.lerpFloat(alphaZ, FFDImprovedNoise.lerpFloat(alphaY, FFDImprovedNoise.lerpFloat(alphaX, d000, d100), FFDImprovedNoise.lerpFloat(alphaX, d010, d110)), FFDImprovedNoise.lerpFloat(alphaY, FFDImprovedNoise.lerpFloat(alphaX, d001, d101), FFDImprovedNoise.lerpFloat(alphaX, d011, d111)));
    }

    private static double wrap(double value) {
        return value - Math.floor(value / 3.3554432E7 + 0.5) * 3.3554432E7;
    }

    private static float gradientFloat(int hash, float x, float y, float z) {
        int index = hash & 0xF;
        return (float)GRADIENT_X[index] * x + (float)GRADIENT_Y[index] * y + (float)GRADIENT_Z[index] * z;
    }

    private static float smoothstepFloat(float value) {
        return value * value * value * (value * (value * 6.0f - 15.0f) + 10.0f);
    }

    private static float lerpFloat(float amount, float first, float second) {
        return first + amount * (second - first);
    }

    public double sample(double inputX, double inputY, double inputZ, double yScale, double yFudge) {
        double x = inputX + this.offsetX;
        double y = inputY + this.offsetY;
        double z = inputZ + this.offsetZ;
        int floorX = FFDImprovedNoise.floor(x);
        int floorY = FFDImprovedNoise.floor(y);
        int floorZ = FFDImprovedNoise.floor(z);
        double localX = x - (double)floorX;
        double localY = y - (double)floorY;
        double localZ = z - (double)floorZ;
        double adjustedY = 0.0;
        if (yScale != 0.0) {
            double limit = yFudge >= 0.0 && yFudge < localY ? yFudge : localY;
            adjustedY = Math.floor(limit / yScale + 1.0E-7) * yScale;
        }
        return this.sampleAndLerp(floorX, floorY, floorZ, localX, localY - adjustedY, localZ, localY);
    }

    private double sampleAndLerp(int x, int y, int z, double localX, double localY, double localZ, double originalY) {
        int x0 = this.permutations[x & 0xFF];
        int x1 = this.permutations[x + 1 & 0xFF];
        int xy00 = this.permutations[x0 + y & 0xFF];
        int xy01 = this.permutations[x0 + y + 1 & 0xFF];
        int xy10 = this.permutations[x1 + y & 0xFF];
        int xy11 = this.permutations[x1 + y + 1 & 0xFF];
        double d000 = FFDImprovedNoise.gradient(this.permutations[xy00 + z & 0xFF], localX, localY, localZ);
        double d100 = FFDImprovedNoise.gradient(this.permutations[xy10 + z & 0xFF], localX - 1.0, localY, localZ);
        double d010 = FFDImprovedNoise.gradient(this.permutations[xy01 + z & 0xFF], localX, localY - 1.0, localZ);
        double d110 = FFDImprovedNoise.gradient(this.permutations[xy11 + z & 0xFF], localX - 1.0, localY - 1.0, localZ);
        double d001 = FFDImprovedNoise.gradient(this.permutations[xy00 + z + 1 & 0xFF], localX, localY, localZ - 1.0);
        double d101 = FFDImprovedNoise.gradient(this.permutations[xy10 + z + 1 & 0xFF], localX - 1.0, localY, localZ - 1.0);
        double d011 = FFDImprovedNoise.gradient(this.permutations[xy01 + z + 1 & 0xFF], localX, localY - 1.0, localZ - 1.0);
        double d111 = FFDImprovedNoise.gradient(this.permutations[xy11 + z + 1 & 0xFF], localX - 1.0, localY - 1.0, localZ - 1.0);
        return FFDImprovedNoise.lerp3(FFDImprovedNoise.smoothstep(localX), FFDImprovedNoise.smoothstep(originalY), FFDImprovedNoise.smoothstep(localZ), d000, d100, d010, d110, d001, d101, d011, d111);
    }

    private static double gradient(int hash, double x, double y, double z) {
        int index = hash & 0xF;
        return (double)GRADIENT_X[index] * x + (double)GRADIENT_Y[index] * y + (double)GRADIENT_Z[index] * z;
    }

    private static int floor(double value) {
        return (int)Math.floor(value);
    }

    private static double smoothstep(double value) {
        return value * value * value * (value * (value * 6.0 - 15.0) + 10.0);
    }

    private static double lerp(double amount, double first, double second) {
        return first + amount * (second - first);
    }

    private static double lerp2(double x, double y, double x0y0, double x1y0, double x0y1, double x1y1) {
        return FFDImprovedNoise.lerp(y, FFDImprovedNoise.lerp(x, x0y0, x1y0), FFDImprovedNoise.lerp(x, x0y1, x1y1));
    }

    private static double lerp3(double x, double y, double z, double d000, double d100, double d010, double d110, double d001, double d101, double d011, double d111) {
        return FFDImprovedNoise.lerp(z, FFDImprovedNoise.lerp2(x, y, d000, d100, d010, d110), FFDImprovedNoise.lerp2(x, y, d001, d101, d011, d111));
    }
}

