/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.Biome$BiomeProperties
 *  net.minecraft.world.biome.BiomeOcean
 *  net.minecraft.world.chunk.ChunkPrimer
 *  net.minecraft.world.gen.NoiseGeneratorPerlin
 */
package xy177.farmersfuturedelight.common.biome;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeOcean;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.world.gen.NoiseGeneratorPerlin;
import xy177.farmersfuturedelight.common.biome.ModernWaterBiome;

public final class BiomeModernOcean
extends BiomeOcean
implements ModernWaterBiome {
    private final Type type;
    private final int modernWaterColor;
    private final int modernWaterFogColor;
    private long frozenNoiseSeed = Long.MIN_VALUE;
    private NoiseGeneratorPerlin frozenIceNoise;
    private NoiseGeneratorPerlin frozenPillarNoise;

    public BiomeModernOcean(String registryName, String displayName, Type type, int modernWaterColor, int modernWaterFogColor) {
        super(BiomeModernOcean.properties(displayName, type));
        this.type = type;
        this.modernWaterColor = modernWaterColor;
        this.modernWaterFogColor = modernWaterFogColor;
        this.field_76752_A = this.topState();
        this.field_76753_B = this.fillerState();
        this.setRegistryName("farmers_future_delight", registryName);
    }

    private static Biome.BiomeProperties properties(String name, Type type) {
        Biome.BiomeProperties properties = new Biome.BiomeProperties(name).func_185398_c(type.isDeep() ? -1.8f : -1.0f).func_185400_d(0.1f).func_185410_a(type.isFrozen() ? 0.0f : 0.5f).func_185395_b(0.5f).func_185402_a(0xFFFFFF);
        return type.isFrozen() ? properties.func_185411_b() : properties;
    }

    public Type getType() {
        return this.type;
    }

    public void func_180622_a(World world, Random random, ChunkPrimer primer, int x, int z, double noiseValue) {
        if (this.type.isFrozen()) {
            this.ensureFrozenNoise(world.func_72905_C());
        }
        int seaLevel = world.func_181545_F();
        int localX = x & 0xF;
        int localZ = z & 0xF;
        int worldX = x - localX + localZ;
        int worldZ = z - localZ + localX;
        IBlockState top = this.topState();
        IBlockState filler = this.fillerState();
        IBlockState underwater = this.underwaterState();
        int remainingDepth = -1;
        int surfaceDepth = (int)(noiseValue / 3.0 + 3.0 + random.nextDouble() * 0.25);
        double upperIce = 0.0;
        double lowerIce = 0.0;
        int snowCaps = 0;
        int snowCapLimit = 0;
        int snowCapMinimumY = 0;
        if (this.type.isFrozen()) {
            double iceNoise = Math.min(Math.abs(noiseValue), this.frozenIceNoise.func_151601_a((double)worldX * 0.1, (double)worldZ * 0.1));
            if (iceNoise > 1.8) {
                double pillarNoise = Math.abs(this.frozenPillarNoise.func_151601_a((double)worldX * 0.09765625, (double)worldZ * 0.09765625));
                upperIce = iceNoise * iceNoise * 1.2;
                upperIce = Math.min(upperIce, Math.ceil(pillarNoise * 40.0) + 14.0);
                BlockPos blockPos = new BlockPos(worldX, 63, worldZ);
                if (this.func_180626_a(blockPos) > 0.1f) {
                    upperIce -= 2.0;
                }
                if (upperIce > 2.0) {
                    lowerIce = (double)seaLevel - upperIce - 7.0;
                    upperIce += (double)seaLevel;
                } else {
                    upperIce = 0.0;
                }
            }
            snowCapLimit = 2 + random.nextInt(4);
            snowCapMinimumY = seaLevel + 18 + random.nextInt(10);
        }
        for (int y = Math.max(255, (int)upperIce + 1); y >= 0; --y) {
            if (y <= 4 && y <= random.nextInt(5)) {
                primer.func_177855_a(localZ, y, localX, Blocks.field_150357_h.func_176223_P());
                continue;
            }
            IBlockState state = primer.func_177856_a(localZ, y, localX);
            if (this.type.isFrozen()) {
                if (state.func_185904_a() == Material.field_151579_a && y < (int)upperIce && random.nextDouble() > 0.01) {
                    primer.func_177855_a(localZ, y, localX, Blocks.field_150403_cj.func_176223_P());
                } else if (state.func_185904_a() == Material.field_151586_h && y > (int)lowerIce && y < seaLevel && lowerIce != 0.0 && random.nextDouble() > 0.15) {
                    primer.func_177855_a(localZ, y, localX, Blocks.field_150403_cj.func_176223_P());
                }
                state = primer.func_177856_a(localZ, y, localX);
                if (state.func_185904_a() == Material.field_151579_a) {
                    remainingDepth = -1;
                    continue;
                }
                if (state.func_177230_c() == Blocks.field_150403_cj && snowCaps <= snowCapLimit && y > snowCapMinimumY) {
                    primer.func_177855_a(localZ, y, localX, Blocks.field_150433_aE.func_176223_P());
                    ++snowCaps;
                    continue;
                }
                if (state.func_177230_c() != Blocks.field_150348_b) continue;
            }
            if (state.func_185904_a() == Material.field_151579_a) {
                remainingDepth = -1;
                continue;
            }
            if (state.func_177230_c() != Blocks.field_150348_b) continue;
            if (remainingDepth == -1) {
                IBlockState currentTop = top;
                IBlockState currentFiller = filler;
                if (surfaceDepth <= 0) {
                    currentTop = Blocks.field_150350_a.func_176223_P();
                    currentFiller = Blocks.field_150348_b.func_176223_P();
                } else if (y < seaLevel - 4 || y > seaLevel + 1) {
                    currentTop = top;
                    currentFiller = filler;
                }
                if (y < seaLevel && currentTop.func_185904_a() == Material.field_151579_a) {
                    currentTop = this.func_180626_a(new BlockPos(worldX, y, worldZ)) < 0.15f ? Blocks.field_150432_aD.func_176223_P() : Blocks.field_150355_j.func_176223_P();
                }
                remainingDepth = surfaceDepth;
                if (y >= seaLevel - 1) {
                    if (currentTop.func_177230_c() == Blocks.field_150349_c && primer.func_177856_a(localZ, y + 1, localX).func_185904_a() == Material.field_151586_h) {
                        currentTop = underwater;
                    }
                    primer.func_177855_a(localZ, y, localX, currentTop);
                    continue;
                }
                if (y < seaLevel - 7 - surfaceDepth) {
                    top = Blocks.field_150350_a.func_176223_P();
                    filler = Blocks.field_150348_b.func_176223_P();
                    primer.func_177855_a(localZ, y, localX, underwater);
                    continue;
                }
                primer.func_177855_a(localZ, y, localX, currentFiller);
                continue;
            }
            if (remainingDepth <= 0) continue;
            primer.func_177855_a(localZ, y, localX, filler);
            if (--remainingDepth != 0 || filler.func_177230_c() != Blocks.field_150354_m || surfaceDepth <= 1) continue;
            remainingDepth = random.nextInt(4) + Math.max(0, y - 63);
            filler = Blocks.field_150322_A.func_176223_P();
        }
    }

    private IBlockState topState() {
        return this.type == Type.WARM ? Blocks.field_150354_m.func_176223_P() : Blocks.field_150349_c.func_176223_P();
    }

    private IBlockState fillerState() {
        return this.type == Type.WARM ? Blocks.field_150354_m.func_176223_P() : Blocks.field_150346_d.func_176223_P();
    }

    private IBlockState underwaterState() {
        return this.type == Type.WARM || this.type == Type.LUKEWARM || this.type == Type.DEEP_LUKEWARM ? Blocks.field_150354_m.func_176223_P() : Blocks.field_150351_n.func_176223_P();
    }

    private synchronized void ensureFrozenNoise(long seed) {
        if (this.frozenNoiseSeed == seed && this.frozenIceNoise != null && this.frozenPillarNoise != null) {
            return;
        }
        Random random = new Random(seed);
        this.frozenIceNoise = new NoiseGeneratorPerlin(random, 4);
        this.frozenPillarNoise = new NoiseGeneratorPerlin(random, 1);
        this.frozenNoiseSeed = seed;
    }

    @Override
    public int getModernWaterColor() {
        return this.modernWaterColor;
    }

    @Override
    public int getModernWaterFogColor() {
        return this.modernWaterFogColor;
    }

    public static enum Type {
        WARM(false, false),
        LUKEWARM(false, false),
        COLD(false, false),
        FROZEN(false, true),
        DEEP_LUKEWARM(true, false),
        DEEP_COLD(true, false),
        DEEP_FROZEN(true, true);

        private final boolean deep;
        private final boolean frozen;

        private Type(boolean deep, boolean frozen) {
            this.deep = deep;
            this.frozen = frozen;
        }

        public boolean isDeep() {
            return this.deep;
        }

        public boolean isFrozen() {
            return this.frozen;
        }
    }
}

