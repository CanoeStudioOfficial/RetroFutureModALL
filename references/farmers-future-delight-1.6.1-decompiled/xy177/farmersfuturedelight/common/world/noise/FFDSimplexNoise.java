/*
 * Decompiled with CFR 0.152.
 */
package xy177.farmersfuturedelight.common.world.noise;

import java.util.Random;

public final class FFDSimplexNoise {
    private static final int[][] GRADIENTS = new int[][]{{1, 1}, {-1, 1}, {1, -1}, {-1, -1}, {1, 0}, {-1, 0}, {1, 0}, {-1, 0}, {0, 1}, {0, -1}, {0, 1}, {0, -1}};
    private static final double SQRT_THREE = Math.sqrt(3.0);
    private static final double F2 = 0.5 * (SQRT_THREE - 1.0);
    private static final double G2 = (3.0 - SQRT_THREE) / 6.0;
    private final int[] permutations = new int[512];

    public FFDSimplexNoise(Random random) {
        int i;
        random.nextDouble();
        random.nextDouble();
        random.nextDouble();
        for (i = 0; i < 256; ++i) {
            this.permutations[i] = i;
        }
        for (i = 0; i < 256; ++i) {
            int swap = random.nextInt(256 - i) + i;
            int value = this.permutations[i];
            this.permutations[i] = this.permutations[swap];
            this.permutations[swap] = value;
            this.permutations[i + 256] = this.permutations[i];
        }
    }

    public double sample(double x, double z) {
        double localZ;
        int cellZ;
        double unskew;
        double skew = (x + z) * F2;
        int cellX = FFDSimplexNoise.fastFloor(x + skew);
        double localX = x - ((double)cellX - (unskew = (double)(cellX + (cellZ = FFDSimplexNoise.fastFloor(z + skew))) * G2));
        int offsetX = localX > (localZ = z - ((double)cellZ - unskew)) ? 1 : 0;
        int offsetZ = localX > localZ ? 0 : 1;
        double middleX = localX - (double)offsetX + G2;
        double middleZ = localZ - (double)offsetZ + G2;
        double lastX = localX - 1.0 + 2.0 * G2;
        double lastZ = localZ - 1.0 + 2.0 * G2;
        int wrappedX = cellX & 0xFF;
        int wrappedZ = cellZ & 0xFF;
        int firstGradient = this.permutations[wrappedX + this.permutations[wrappedZ]] % 12;
        int middleGradient = this.permutations[wrappedX + offsetX + this.permutations[wrappedZ + offsetZ]] % 12;
        int lastGradient = this.permutations[wrappedX + 1 + this.permutations[wrappedZ + 1]] % 12;
        return 70.0 * (FFDSimplexNoise.contribution(firstGradient, localX, localZ) + FFDSimplexNoise.contribution(middleGradient, middleX, middleZ) + FFDSimplexNoise.contribution(lastGradient, lastX, lastZ));
    }

    private static double contribution(int gradient, double x, double z) {
        double attenuation = 0.5 - x * x - z * z;
        if (attenuation < 0.0) {
            return 0.0;
        }
        attenuation *= attenuation;
        int[] vector = GRADIENTS[gradient];
        return attenuation * attenuation * ((double)vector[0] * x + (double)vector[1] * z);
    }

    private static int fastFloor(double value) {
        int integer = (int)value;
        return value < (double)integer ? integer - 1 : integer;
    }
}

