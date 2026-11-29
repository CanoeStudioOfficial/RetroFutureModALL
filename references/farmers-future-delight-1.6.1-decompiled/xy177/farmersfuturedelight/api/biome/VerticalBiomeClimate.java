/*
 * Decompiled with CFR 0.152.
 */
package xy177.farmersfuturedelight.api.biome;

import java.util.function.ToDoubleFunction;
import xy177.farmersfuturedelight.api.biome.VerticalBiomeSample;

public final class VerticalBiomeClimate
implements ToDoubleFunction<VerticalBiomeSample> {
    private final double[] minimums;
    private final double[] maximums;
    private final int minY;
    private final int maxY;
    private final int surfaceBuffer;

    private VerticalBiomeClimate(Builder builder) {
        this.minimums = (double[])builder.minimums.clone();
        this.maximums = (double[])builder.maximums.clone();
        this.minY = builder.minY;
        this.maxY = builder.maxY;
        this.surfaceBuffer = builder.surfaceBuffer;
    }

    public static Builder cave() {
        return new Builder();
    }

    @Override
    public double applyAsDouble(VerticalBiomeSample sample) {
        if (sample.getY() < this.minY || sample.getY() > this.maxY || (long)sample.getY() > (long)sample.getSurfaceY() - (long)this.surfaceBuffer) {
            return Double.POSITIVE_INFINITY;
        }
        return this.squaredDistance(sample.getDepth(), 0) + this.squaredDistance(sample.getHumidity(), 1) + this.squaredDistance(sample.getContinentalness(), 2) + this.squaredDistance(sample.getTemperature(), 3) + this.squaredDistance(sample.getErosion(), 4) + this.squaredDistance(sample.getWeirdness(), 5);
    }

    private double squaredDistance(double value, int index) {
        double distance = value < this.minimums[index] ? this.minimums[index] - value : (value > this.maximums[index] ? value - this.maximums[index] : 0.0);
        return distance * distance;
    }

    public static final class Builder {
        private final double[] minimums = new double[]{0.2, Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY};
        private final double[] maximums = new double[]{0.9, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY};
        private int minY = Integer.MIN_VALUE;
        private int maxY = Integer.MAX_VALUE;
        private int surfaceBuffer = 12;

        private Builder() {
        }

        public Builder depth(double minimum, double maximum) {
            return this.range(0, minimum, maximum);
        }

        public Builder humidity(double minimum, double maximum) {
            return this.range(1, minimum, maximum);
        }

        public Builder continentalness(double minimum, double maximum) {
            return this.range(2, minimum, maximum);
        }

        public Builder temperature(double minimum, double maximum) {
            return this.range(3, minimum, maximum);
        }

        public Builder erosion(double minimum, double maximum) {
            return this.range(4, minimum, maximum);
        }

        public Builder weirdness(double minimum, double maximum) {
            return this.range(5, minimum, maximum);
        }

        public Builder heightRange(int minimum, int maximum) {
            if (minimum > maximum) {
                throw new IllegalArgumentException("Minimum height exceeds maximum height");
            }
            this.minY = minimum;
            this.maxY = maximum;
            return this;
        }

        public Builder surfaceBuffer(int value) {
            if (value < 0) {
                throw new IllegalArgumentException("Surface buffer must be nonnegative");
            }
            this.surfaceBuffer = value;
            return this;
        }

        private Builder range(int index, double minimum, double maximum) {
            if (!Double.isFinite(minimum) || !Double.isFinite(maximum) || minimum > maximum) {
                throw new IllegalArgumentException("Climate range requires finite ordered bounds");
            }
            this.minimums[index] = minimum;
            this.maximums[index] = maximum;
            return this;
        }

        public VerticalBiomeClimate build() {
            return new VerticalBiomeClimate(this);
        }
    }
}

