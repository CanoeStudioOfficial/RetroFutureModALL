package com.canoestudio.retrofuturecore.common.world.terrain;

public final class RFCNoiseRouter {
    public final RFCDensityFunction barrier;
    public final RFCDensityFunction fluidLevelFloodedness;
    public final RFCDensityFunction fluidLevelSpread;
    public final RFCDensityFunction lava;
    public final RFCDensityFunction temperature;
    public final RFCDensityFunction vegetation;
    public final RFCDensityFunction continents;
    public final RFCDensityFunction erosion;
    public final RFCDensityFunction depth;
    public final RFCDensityFunction ridges;
    public final RFCDensityFunction preliminarySurfaceLevel;
    public final RFCDensityFunction finalDensity;
    public final RFCDensityFunction veinToggle;
    public final RFCDensityFunction veinRidged;
    public final RFCDensityFunction veinGap;

    RFCNoiseRouter(RFCDensityFunction barrier, RFCDensityFunction fluidLevelFloodedness,
                   RFCDensityFunction fluidLevelSpread, RFCDensityFunction lava,
                   RFCDensityFunction temperature, RFCDensityFunction vegetation,
                   RFCDensityFunction continents, RFCDensityFunction erosion,
                   RFCDensityFunction depth, RFCDensityFunction ridges,
                   RFCDensityFunction preliminarySurfaceLevel, RFCDensityFunction finalDensity,
                   RFCDensityFunction veinToggle, RFCDensityFunction veinRidged,
                   RFCDensityFunction veinGap) {
        this.barrier = barrier;
        this.fluidLevelFloodedness = fluidLevelFloodedness;
        this.fluidLevelSpread = fluidLevelSpread;
        this.lava = lava;
        this.temperature = temperature;
        this.vegetation = vegetation;
        this.continents = continents;
        this.erosion = erosion;
        this.depth = depth;
        this.ridges = ridges;
        this.preliminarySurfaceLevel = preliminarySurfaceLevel;
        this.finalDensity = finalDensity;
        this.veinToggle = veinToggle;
        this.veinRidged = veinRidged;
        this.veinGap = veinGap;
    }
}
