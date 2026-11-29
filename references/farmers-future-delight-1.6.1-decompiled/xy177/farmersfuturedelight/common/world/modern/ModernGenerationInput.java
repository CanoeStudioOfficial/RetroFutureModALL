/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.biome.Biome
 */
package xy177.farmersfuturedelight.common.world.modern;

import java.util.Arrays;
import java.util.Objects;
import net.minecraft.world.biome.Biome;
import xy177.farmersfuturedelight.common.worldgen.FFDStructureBeard;

public final class ModernGenerationInput {
    public final int chunkX;
    public final int chunkZ;
    private final Biome[] biomes;
    private final int radius;
    private final int width;
    private final Biome uniformBiome;
    final FFDStructureBeard structureTerrain;

    ModernGenerationInput(int chunkX, int chunkZ, Biome biome, FFDStructureBeard structureTerrain) {
        this.chunkX = chunkX;
        this.chunkZ = chunkZ;
        this.uniformBiome = Objects.requireNonNull(biome);
        this.structureTerrain = structureTerrain;
        this.biomes = null;
        this.radius = 0;
        this.width = 16;
    }

    public ModernGenerationInput(int chunkX, int chunkZ, Biome[] biomes) {
        this(chunkX, chunkZ, 0, biomes);
    }

    public ModernGenerationInput(int chunkX, int chunkZ, int radius, Biome[] biomes) {
        if (radius < 0 || radius > 8) {
            throw new IllegalArgumentException("Modern biome radius must be in 0..8");
        }
        this.radius = radius;
        this.width = (radius * 2 + 1) * 16;
        if (biomes.length != this.width * this.width) {
            throw new IllegalArgumentException("Modern biome snapshot size mismatch");
        }
        this.chunkX = chunkX;
        this.chunkZ = chunkZ;
        this.biomes = (Biome[])biomes.clone();
        this.uniformBiome = null;
        this.structureTerrain = FFDStructureBeard.EMPTY;
    }

    public Biome[] biomes() {
        Object[] result = new Biome[256];
        if (this.uniformBiome != null) {
            Arrays.fill(result, this.uniformBiome);
            return result;
        }
        for (int localZ = 0; localZ < 16; ++localZ) {
            System.arraycopy(this.biomes, (localZ + this.radius * 16) * this.width + this.radius * 16, result, localZ * 16, 16);
        }
        return result;
    }

    public Biome biomeAt(int blockX, int blockZ) {
        if (this.uniformBiome != null) {
            return this.uniformBiome;
        }
        int localX = blockX - (this.chunkX - this.radius << 4);
        int localZ = blockZ - (this.chunkZ - this.radius << 4);
        if (localX < 0 || localX >= this.width || localZ < 0 || localZ >= this.width) {
            throw new IllegalArgumentException("Biome query outside modern input snapshot: " + blockX + "," + blockZ);
        }
        return this.biomes[localZ * this.width + localX];
    }
}

