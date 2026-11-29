/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 */
package xy177.farmersfuturedelight.common.world.biome;

import java.util.Objects;
import java.util.Random;
import java.util.function.Consumer;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import xy177.farmersfuturedelight.api.biome.VerticalBiomeDefinition;
import xy177.farmersfuturedelight.api.biome.VerticalBiomeGenerationContext;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiome;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeData;
import xy177.farmersfuturedelight.common.worldgen.WorldGenVerticalCaveBiomes;

public final class FFDVerticalBiomeGeneration
implements VerticalBiomeGenerationContext {
    private final WorldGenVerticalCaveBiomes generator;
    private final long worldSeed;
    private final int chunkX;
    private final int chunkZ;
    private final FFDVerticalBiomeData biomes;
    private final WorldGenVerticalCaveBiomes.Access access;
    private final VerticalBiomeDefinition biome;
    private final VerticalBiomeDefinition.Stage stage;
    private final long featureSeed;
    private final Random random;

    private FFDVerticalBiomeGeneration(WorldGenVerticalCaveBiomes generator, long worldSeed, int chunkX, int chunkZ, FFDVerticalBiomeData biomes, WorldGenVerticalCaveBiomes.Access access, VerticalBiomeDefinition biome, VerticalBiomeDefinition.Stage stage) {
        this.generator = generator;
        this.worldSeed = worldSeed;
        this.chunkX = chunkX;
        this.chunkZ = chunkZ;
        this.biomes = biomes;
        this.access = access;
        this.biome = biome;
        this.stage = stage;
        long salt = 1125899906842597L;
        String name = biome.getRegistryName().toString();
        for (int index = 0; index < name.length(); ++index) {
            salt = salt * 31L + (long)name.charAt(index);
        }
        this.featureSeed = worldSeed ^ salt ^ (long)stage.ordinal() * -7046029254386353131L;
        this.random = this.featureRandom(chunkX, chunkZ);
    }

    private Random featureRandom(int sourceChunkX, int sourceChunkZ) {
        return new Random(this.featureSeed ^ (long)sourceChunkX * 341873128712L ^ (long)sourceChunkZ * 132897987541L);
    }

    public static void generate(WorldGenVerticalCaveBiomes generator, long worldSeed, int chunkX, int chunkZ, FFDVerticalBiomeData biomes, WorldGenVerticalCaveBiomes.Access access, VerticalBiomeDefinition.Stage stage) {
        for (FFDVerticalBiome entry : FFDVerticalBiome.featureEntries()) {
            Consumer<VerticalBiomeGenerationContext> feature;
            VerticalBiomeDefinition definition = entry.definition();
            Consumer<VerticalBiomeGenerationContext> consumer = feature = definition == null ? null : definition.getFeature(stage);
            if (feature == null) continue;
            feature.accept(new FFDVerticalBiomeGeneration(generator, worldSeed, chunkX, chunkZ, biomes, access, definition, stage));
        }
    }

    public void generateLushVegetation() {
        this.generator.generateLushVegetation(this.chunkX, this.chunkZ, this.biomes, this.access);
    }

    public void generateDeepDarkSculk() {
        this.generator.generateDeepDarkSculk(this.chunkX, this.chunkZ, this.access, this::featureRandom);
    }

    @Override
    public long getWorldSeed() {
        return this.worldSeed;
    }

    @Override
    public int getChunkX() {
        return this.chunkX;
    }

    @Override
    public int getChunkZ() {
        return this.chunkZ;
    }

    @Override
    public int getMinY() {
        return -64;
    }

    @Override
    public int getMaxYExclusive() {
        return 320;
    }

    @Override
    public VerticalBiomeDefinition getBiome() {
        return this.biome;
    }

    @Override
    public VerticalBiomeDefinition.Stage getStage() {
        return this.stage;
    }

    @Override
    public Random getRandom() {
        return this.random;
    }

    @Override
    public IBlockState getBlockState(int x, int y, int z) {
        return this.validY(y) ? this.access.getState(x, y, z) : Blocks.field_150350_a.func_176223_P();
    }

    @Override
    public boolean setBlockState(int x, int y, int z, IBlockState state) {
        Objects.requireNonNull(state, "state");
        if (!this.validY(y) || !this.isTargetChunk(x, z)) {
            return false;
        }
        this.access.setState(x, y, z, state);
        Material material = state.func_185904_a();
        if (material == Material.field_151586_h || material == Material.field_151587_i) {
            this.access.markFluidUpdate(x, y, z);
        }
        return true;
    }

    @Override
    public boolean isTargetChunk(int x, int z) {
        return this.access.isTargetChunk(x, z);
    }

    @Override
    public VerticalBiomeDefinition getBiome(int x, int y, int z) {
        return this.validY(y) ? this.access.getBiome(x, y, z).definition() : null;
    }

    @Override
    public void markFluidUpdate(int x, int y, int z) {
        if (this.validY(y) && this.isTargetChunk(x, z)) {
            this.access.markFluidUpdate(x, y, z);
        }
    }

    @Override
    public int getOceanFloorY(int x, int z) {
        return this.access.getOceanFloorY(x, z);
    }

    private boolean validY(int y) {
        return y >= this.getMinY() && y < this.getMaxYExclusive();
    }
}

