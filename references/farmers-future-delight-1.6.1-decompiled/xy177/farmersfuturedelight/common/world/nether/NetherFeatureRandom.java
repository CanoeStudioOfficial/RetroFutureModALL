/*
 * Decompiled with CFR 0.152.
 */
package xy177.farmersfuturedelight.common.world.nether;

import java.util.Random;
import xy177.farmersfuturedelight.common.world.noise.FFDXoroshiroRandom;

final class NetherFeatureRandom
extends Random {
    private FFDXoroshiroRandom source;

    NetherFeatureRandom(long seed) {
        super(seed);
    }

    @Override
    public void setSeed(long seed) {
        this.source = new FFDXoroshiroRandom(seed);
    }

    @Override
    protected int next(int bits) {
        return (int)(this.source.nextLong() >>> 64 - bits);
    }

    @Override
    public int nextInt() {
        return this.source.nextInt();
    }

    @Override
    public int nextInt(int bound) {
        return this.source.nextInt(bound);
    }

    @Override
    public long nextLong() {
        return this.source.nextLong();
    }

    @Override
    public float nextFloat() {
        return this.source.nextFloat();
    }

    @Override
    public double nextDouble() {
        return this.source.nextDouble();
    }

    @Override
    public boolean nextBoolean() {
        return this.source.nextBoolean();
    }

    long decorationSeed(long worldSeed, int blockX, int blockZ) {
        this.setSeed(worldSeed);
        long first = this.nextLong() | 1L;
        long second = this.nextLong() | 1L;
        long result = (long)blockX * first + (long)blockZ * second ^ worldSeed;
        this.setSeed(result);
        return result;
    }
}

