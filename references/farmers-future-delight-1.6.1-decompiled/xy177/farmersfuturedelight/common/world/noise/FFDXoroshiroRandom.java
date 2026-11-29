/*
 * Decompiled with CFR 0.152.
 */
package xy177.farmersfuturedelight.common.world.noise;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import xy177.farmersfuturedelight.common.world.noise.FFDSeed128;

public final class FFDXoroshiroRandom {
    private long seedLow;
    private long seedHigh;

    public FFDXoroshiroRandom(long seed) {
        this(FFDSeed128.upgrade(seed));
    }

    FFDXoroshiroRandom(FFDSeed128 seed) {
        this(seed.low, seed.high);
    }

    FFDXoroshiroRandom(long seedLow, long seedHigh) {
        this.seedLow = seedLow;
        this.seedHigh = seedHigh;
        if ((seedLow | seedHigh) == 0L) {
            this.seedLow = -7046029254386353131L;
            this.seedHigh = 7640891576956012809L;
        }
    }

    public long nextLong() {
        long low = this.seedLow;
        long high = this.seedHigh;
        long result = Long.rotateLeft(low + high, 17) + low;
        this.seedLow = Long.rotateLeft(low, 49) ^ (high ^= low) ^ high << 21;
        this.seedHigh = Long.rotateLeft(high, 28);
        return result;
    }

    public int nextInt() {
        return (int)this.nextLong();
    }

    public int nextInt(int bound) {
        if (bound <= 0) {
            throw new IllegalArgumentException("Bound must be positive");
        }
        long randomBits = Integer.toUnsignedLong(this.nextInt());
        long multiplied = randomBits * (long)bound;
        long fractional = multiplied & 0xFFFFFFFFL;
        if (fractional < (long)bound) {
            int unbiasedStart = Integer.remainderUnsigned(~bound + 1, bound);
            while (fractional < Integer.toUnsignedLong(unbiasedStart)) {
                randomBits = Integer.toUnsignedLong(this.nextInt());
                multiplied = randomBits * (long)bound;
                fractional = multiplied & 0xFFFFFFFFL;
            }
        }
        return (int)(multiplied >>> 32);
    }

    public double nextDouble() {
        return (double)(this.nextLong() >>> 11) * (double)1.110223E-16f;
    }

    public float nextFloat() {
        return (float)(this.nextLong() >>> 40) * 5.9604645E-8f;
    }

    public boolean nextBoolean() {
        return (this.nextLong() & 1L) != 0L;
    }

    public void consume(int count) {
        for (int i = 0; i < count; ++i) {
            this.nextLong();
        }
    }

    public FFDXoroshiroRandom fork() {
        return new FFDXoroshiroRandom(this.nextLong(), this.nextLong());
    }

    public PositionalFactory forkPositional() {
        return new PositionalFactory(this.nextLong(), this.nextLong());
    }

    public static final class PositionalFactory {
        private final long seedLow;
        private final long seedHigh;

        private PositionalFactory(long seedLow, long seedHigh) {
            this.seedLow = seedLow;
            this.seedHigh = seedHigh;
        }

        public FFDXoroshiroRandom fromHashOf(String name) {
            FFDSeed128 hash = PositionalFactory.hash(name);
            return new FFDXoroshiroRandom(hash.xor(this.seedLow, this.seedHigh));
        }

        public FFDXoroshiroRandom fromSeed(long seed) {
            return new FFDXoroshiroRandom(seed ^ this.seedLow, seed ^ this.seedHigh);
        }

        public FFDXoroshiroRandom at(int x, int y, int z) {
            long positionalSeed = (long)(x * 3129871) ^ (long)z * 116129781L ^ (long)y;
            positionalSeed = positionalSeed * positionalSeed * 42317861L + positionalSeed * 11L;
            return new FFDXoroshiroRandom(positionalSeed >> 16 ^ this.seedLow, this.seedHigh);
        }

        private static FFDSeed128 hash(String name) {
            try {
                byte[] bytes = MessageDigest.getInstance("MD5").digest(name.getBytes(StandardCharsets.UTF_8));
                ByteBuffer buffer = ByteBuffer.wrap(bytes).order(ByteOrder.BIG_ENDIAN);
                return new FFDSeed128(buffer.getLong(), buffer.getLong());
            }
            catch (NoSuchAlgorithmException exception) {
                throw new IllegalStateException("MD5 is unavailable", exception);
            }
        }
    }
}

