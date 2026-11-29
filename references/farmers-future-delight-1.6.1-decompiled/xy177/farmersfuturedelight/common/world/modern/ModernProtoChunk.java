/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.IntArrayList
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraft.world.chunk.storage.ExtendedBlockStorage
 */
package xy177.farmersfuturedelight.common.world.modern;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeData;
import xy177.farmersfuturedelight.common.world.modern.ModernNoiseChunk;
import xy177.farmersfuturedelight.common.world.modern.ModernNoiseContext;
import xy177.farmersfuturedelight.common.world.terrain.FFDModernAquifer;
import xy177.farmersfuturedelight.common.worldgen.FFDStructureBeard;
import xy177.farmersfuturedelight.common.worldgen.WorldGenModernOreVeins;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public final class ModernProtoChunk {
    public static final int DEEP_CAVES_ROOF = 62;
    public static final int DEEP_CAVES_TOP = 64;
    public static final int DEEP_CAVES_OFFSET = 64;
    public final ModernNoiseChunk noise;
    private final ExtendedBlockStorage[] sections;
    private final int[] surfaceHeights;
    private int[] fluidUpdates;
    private FFDVerticalBiomeData verticalBiomes;
    private boolean committed;

    private ModernProtoChunk(ModernNoiseChunk noise, ExtendedBlockStorage[] sections, int[] surfaceHeights, int[] fluidUpdates) {
        this.noise = noise;
        this.sections = sections;
        this.surfaceHeights = surfaceHeights;
        this.fluidUpdates = fluidUpdates;
    }

    static ModernProtoChunk generate(ModernNoiseContext context, int chunkX, int chunkZ, boolean skylight, FFDStructureBeard structureTerrain) {
        ModernNoiseChunk noise = context.sample(chunkX, chunkZ);
        ExtendedBlockStorage[] sections = new ExtendedBlockStorage[24];
        int[] surfaces = new int[256];
        Arrays.fill(surfaces, -65);
        IntArrayList fluids = new IntArrayList();
        FFDModernAquifer aquifer = context.aquifer(chunkX, chunkZ);
        int startX = chunkX << 4;
        int startZ = chunkZ << 4;
        boolean adaptTerrain = !structureTerrain.isEmpty();
        int structureYOffset = context.deepCaves ? 64 : 0;
        WorldGenModernOreVeins.Sampler veins = context.veins.sampler(startX, startZ);
        for (int localX = 0; localX < 16; ++localX) {
            if (Thread.currentThread().isInterrupted()) {
                throw new CancellationException("Modern generation interrupted");
            }
            for (int localZ = 0; localZ < 16; ++localZ) {
                int blockX = startX + localX;
                int blockZ = startZ + localZ;
                ModernNoiseChunk.Column density = noise.column(localX, localZ);
                int endY = context.deepCaves ? 65 : 320;
                int naturalSurface = context.deepCaves ? context.preliminaryHeight(blockX, blockZ) : endY;
                for (int blockY = -64; blockY < endY; ++blockY) {
                    IBlockState state;
                    IBlockState iBlockState = state = context.deepCaves ? context.deepCavesBoundary(blockX, blockY, blockZ) : null;
                    if (state == null && blockY < naturalSurface) {
                        double rockDensity = density.sample(blockY);
                        if (adaptTerrain) {
                            rockDensity += (double)structureTerrain.sample(blockX, blockY + structureYOffset, blockZ);
                        }
                        state = aquifer.computeSubstance(blockX, blockY, blockZ, rockDensity);
                        if (aquifer.shouldScheduleFluidUpdate() && state != null && ModernProtoChunk.isFluid(state)) {
                            fluids.add(FFDHeightHooks.packLocalBlockChange(localX, blockY, localZ));
                        }
                    }
                    if (state == null) {
                        state = veins.stateAt(blockX, blockY, blockZ);
                    }
                    if (state == null) {
                        IBlockState iBlockState2 = state = blockY < 0 ? context.stoneAt(blockX, blockY, blockZ) : Blocks.field_150348_b.func_176223_P();
                    }
                    if (state.func_185904_a().func_76220_a()) {
                        surfaces[localZ * 16 + localX] = blockY;
                    }
                    if (state.func_185904_a() == Material.field_151579_a) continue;
                    int sectionIndex = blockY - -64 >> 4;
                    ExtendedBlockStorage section = sections[sectionIndex];
                    if (section == null) {
                        sections[sectionIndex] = section = new ExtendedBlockStorage(-64 + (sectionIndex << 4), skylight);
                    }
                    section.func_177484_a(localX, blockY & 0xF, localZ, state);
                }
            }
        }
        return new ModernProtoChunk(noise, sections, surfaces, fluids.toIntArray());
    }

    public int[] surfaceHeights() {
        return (int[])this.surfaceHeights.clone();
    }

    ExtendedBlockStorage[] sections() {
        if (this.committed) {
            throw new IllegalStateException("Modern prototype chunk was already committed");
        }
        return this.sections;
    }

    void completeTerrain(FFDVerticalBiomeData biomes, List<Integer> updates) {
        if (this.committed || this.verticalBiomes != null) {
            throw new IllegalStateException("Modern terrain was already completed");
        }
        this.verticalBiomes = Objects.requireNonNull(biomes);
        this.fluidUpdates = new int[updates.size()];
        for (int index = 0; index < this.fluidUpdates.length; ++index) {
            this.fluidUpdates[index] = updates.get(index);
        }
    }

    public boolean hasTerrain() {
        return this.verticalBiomes != null;
    }

    public FFDVerticalBiomeData verticalBiomes() {
        if (this.verticalBiomes == null) {
            throw new IllegalStateException("Modern terrain is incomplete");
        }
        return this.verticalBiomes;
    }

    public int[] fluidUpdates() {
        return (int[])this.fluidUpdates.clone();
    }

    public void commitTo(Chunk chunk) {
        if (this.committed) {
            throw new IllegalStateException("Modern prototype chunk was already committed");
        }
        ExtendedBlockStorage[] target = chunk.func_76587_i();
        if (target.length != this.sections.length) {
            throw new IllegalStateException("Modern chunk section count mismatch");
        }
        for (int logical = 0; logical < this.sections.length; ++logical) {
            int blockY = -64 + (logical << 4);
            int storage = FFDHeightHooks.storageIndexForChunk(blockY, chunk);
            if (storage < 0 || storage >= target.length) {
                throw new IllegalStateException("Modern chunk storage mapping is invalid at " + blockY);
            }
            target[storage] = this.sections[logical];
        }
        this.committed = true;
    }

    public void commitDeepCaves(Chunk chunk) {
        ExtendedBlockStorage[] target = chunk.func_76587_i();
        int lastSection = 8;
        for (int index = 0; index <= lastSection; ++index) {
            ExtendedBlockStorage source = this.sections[index];
            if (source == null) continue;
            ExtendedBlockStorage section = new ExtendedBlockStorage(index << 4, false);
            int maximumLayer = index == lastSection ? 0 : 15;
            for (int layer = 0; layer <= maximumLayer; ++layer) {
                for (int localZ = 0; localZ < 16; ++localZ) {
                    for (int localX = 0; localX < 16; ++localX) {
                        section.func_177484_a(localX, layer, localZ, source.func_177485_a(localX, layer, localZ));
                    }
                }
            }
            target[index] = section;
        }
    }

    private static boolean isFluid(IBlockState state) {
        Material material = state.func_185904_a();
        return material == Material.field_151586_h || material == Material.field_151587_i;
    }
}

