package com.canoestudio.retrofuturecore.common.world.terrain;

public interface RFCDensityFunction {
    double sample(int blockX, int blockY, int blockZ);
}
