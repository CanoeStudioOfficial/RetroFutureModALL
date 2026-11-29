/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.world.nether;

import java.util.Objects;
import java.util.Random;
import java.util.function.Consumer;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.api.biome.VerticalBiomeDefinition;
import xy177.farmersfuturedelight.api.biome.VerticalBiomeGenerationContext;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiome;
import xy177.farmersfuturedelight.common.world.nether.NetherBiomeSource;

final class NetherBiomeFeatures
implements VerticalBiomeGenerationContext {
    private final World world;
    private final NetherBiomeSource source;
    private final int chunkX;
    private final int chunkZ;
    private final VerticalBiomeDefinition biome;
    private final VerticalBiomeDefinition.Stage stage;
    private final Random random;

    private NetherBiomeFeatures(World world, NetherBiomeSource source, int chunkX, int chunkZ, VerticalBiomeDefinition biome, VerticalBiomeDefinition.Stage stage) {
        this.world = world;
        this.source = source;
        this.chunkX = chunkX;
        this.chunkZ = chunkZ;
        this.biome = biome;
        this.stage = stage;
        long salt = 1125899906842597L;
        String name = biome.getRegistryName().toString();
        for (int index = 0; index < name.length(); ++index) {
            salt = salt * 31L + (long)name.charAt(index);
        }
        this.random = new Random(world.func_72905_C() ^ salt ^ (long)chunkX * 341873128712L ^ (long)chunkZ * 132897987541L ^ (long)stage.ordinal() * -7046029254386353131L);
    }

    static void generate(World world, NetherBiomeSource source, int chunkX, int chunkZ, VerticalBiomeDefinition.Stage stage) {
        for (FFDVerticalBiome entry : FFDVerticalBiome.featureEntries()) {
            Consumer<VerticalBiomeGenerationContext> feature;
            VerticalBiomeDefinition definition = entry.definition();
            if (definition == null || definition.getCategory() != VerticalBiomeDefinition.Category.NETHER || (feature = definition.getFeature(stage)) == null) continue;
            feature.accept(new NetherBiomeFeatures(world, source, chunkX, chunkZ, definition, stage));
        }
    }

    @Override
    public long getWorldSeed() {
        return this.world.func_72905_C();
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
        return 0;
    }

    @Override
    public int getMaxYExclusive() {
        return 256;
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
    public boolean isTargetChunk(int x, int z) {
        return x >> 4 == this.chunkX && z >> 4 == this.chunkZ;
    }

    @Override
    public IBlockState getBlockState(int x, int y, int z) {
        BlockPos pos = new BlockPos(x, y, z);
        return this.validY(y) && this.world.func_175668_a(pos, false) ? this.world.func_180495_p(pos) : Blocks.field_150350_a.func_176223_P();
    }

    @Override
    public boolean setBlockState(int x, int y, int z, IBlockState state) {
        Objects.requireNonNull(state, "state");
        BlockPos pos = new BlockPos(x, y, z);
        if (!(this.validY(y) && this.isTargetChunk(x, z) && this.world.func_175668_a(pos, false))) {
            return false;
        }
        boolean changed = this.world.func_180501_a(pos, state, 18);
        if (changed && (state.func_185904_a() == Material.field_151587_i || state.func_185904_a() == Material.field_151586_h)) {
            this.markFluidUpdate(x, y, z);
        }
        return changed;
    }

    @Override
    public VerticalBiomeDefinition getBiome(int x, int y, int z) {
        return this.validY(y) ? this.source.get(x, y, z).definition() : null;
    }

    @Override
    public void markFluidUpdate(int x, int y, int z) {
        if (this.validY(y) && this.isTargetChunk(x, z)) {
            IBlockState state = this.getBlockState(x, y, z);
            this.world.func_175684_a(new BlockPos(x, y, z), state.func_177230_c(), state.func_177230_c().func_149738_a(this.world));
        }
    }

    @Override
    public int getOceanFloorY(int x, int z) {
        for (int y = this.getMaxYExclusive() - 1; y >= 0; --y) {
            IBlockState state = this.getBlockState(x, y, z);
            if (!state.func_185904_a().func_76230_c()) continue;
            return y + 1;
        }
        return 0;
    }

    private boolean validY(int y) {
        return y >= 0 && y < this.getMaxYExclusive();
    }
}

