/*
 * Decompiled with CFR 0.152.
 */
package xy177.farmersfuturedelight.api.biome;

public interface VerticalBiomeSample {
    default public int getDimension() {
        return 0;
    }

    public long getWorldSeed();

    public int getX();

    public int getY();

    public int getZ();

    public int getSurfaceY();

    public double getTemperature();

    public double getHumidity();

    public double getContinentalness();

    public double getErosion();

    public double getWeirdness();

    public double getDepth();
}

