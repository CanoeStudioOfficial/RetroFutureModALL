/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockDynamicLiquid
 *  net.minecraft.entity.EnumCreatureType
 *  net.minecraft.init.Biomes
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.biome.Biome$SpawnListEntry
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraft.world.chunk.storage.ExtendedBlockStorage
 *  net.minecraft.world.gen.IChunkGenerator
 */
package xy177.farmersfuturedelight.common.world.deep;

import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDynamicLiquid;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.init.Biomes;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraft.world.gen.IChunkGenerator;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeManager;
import xy177.farmersfuturedelight.common.world.deep.DeepCaves;
import xy177.farmersfuturedelight.common.world.modern.ModernGenerationLifecycle;
import xy177.farmersfuturedelight.common.world.modern.ModernGenerationScheduler;
import xy177.farmersfuturedelight.common.world.modern.ModernProtoChunk;
import xy177.farmersfuturedelight.common.worldgen.FFDModernStoneProvider;
import xy177.farmersfuturedelight.common.worldgen.MapGenFFDAncientCity;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

final class ChunkGeneratorDeepCaves
implements IChunkGenerator {
    private final World world;
    private final ModernGenerationScheduler scheduler;

    ChunkGeneratorDeepCaves(World world) {
        this.world = world;
        this.scheduler = ModernGenerationScheduler.deepCaves(world.func_72905_C(), new FFDModernStoneProvider(), (chunkX, chunkZ) -> MapGenFFDAncientCity.deepCavesTerrain(world, chunkX, chunkZ));
        ModernGenerationLifecycle.attach(world, this.scheduler);
    }

    public Chunk func_185932_a(int chunkX, int chunkZ) {
        ModernProtoChunk prepared = this.scheduler.take(chunkX, chunkZ);
        this.scheduler.prefetch(chunkX, chunkZ);
        Chunk chunk = new Chunk(this.world, chunkX, chunkZ);
        prepared.commitDeepCaves(chunk);
        FFDVerticalBiomeManager.put(this.world, chunkX, chunkZ, prepared.verticalBiomes());
        Arrays.fill(chunk.func_76605_m(), (byte)Biome.func_185362_a((Biome)Biomes.field_76772_c));
        if (chunkX == DeepCaves.ENTRANCE.func_177958_n() >> 4 && chunkZ == DeepCaves.ENTRANCE.func_177952_p() >> 4) {
            ChunkGeneratorDeepCaves.buildEntrance(chunk);
        }
        ExtendedBlockStorage[] sections = chunk.func_76587_i();
        for (int packed : prepared.fluidUpdates()) {
            int localZ;
            int localX;
            Block fluid;
            ExtendedBlockStorage section;
            int targetY = FFDHeightHooks.unpackLocalBlockY(packed) + 64;
            if (targetY < 0 || targetY >= 126 || (section = sections[targetY >> 4]) == null || (fluid = section.func_177485_a(localX = packed >> 12 & 0xF, targetY & 0xF, localZ = packed >> 8 & 0xF).func_177230_c()) != Blocks.field_150355_j && fluid != Blocks.field_150353_l) continue;
            BlockDynamicLiquid flowing = fluid == Blocks.field_150355_j ? Blocks.field_150358_i : Blocks.field_150356_k;
            section.func_177484_a(localX, targetY & 0xF, localZ, flowing.func_176223_P());
        }
        chunk.func_76603_b();
        return chunk;
    }

    private static void buildEntrance(Chunk chunk) {
        int feet = DeepCaves.ENTRANCE.func_177956_o();
        ExtendedBlockStorage section = chunk.func_76587_i()[feet >> 4];
        for (int localZ = 5; localZ <= 11; ++localZ) {
            for (int localX = 5; localX <= 11; ++localX) {
                boolean wall = localX == 5 || localX == 11 || localZ == 5 || localZ == 11;
                section.func_177484_a(localX, feet - 1 & 0xF, localZ, Blocks.field_150348_b.func_176223_P());
                section.func_177484_a(localX, feet & 0xF, localZ, wall ? Blocks.field_150348_b.func_176223_P() : Blocks.field_150350_a.func_176223_P());
                section.func_177484_a(localX, feet + 1 & 0xF, localZ, wall ? Blocks.field_150348_b.func_176223_P() : Blocks.field_150350_a.func_176223_P());
            }
        }
    }

    public void func_185931_b(int chunkX, int chunkZ) {
        MapGenFFDAncientCity.populate(this.world, chunkX, chunkZ);
        Chunk chunk = this.world.func_72964_e(chunkX, chunkZ);
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        for (ExtendedBlockStorage section : chunk.func_76587_i()) {
            if (section == null || section.func_76663_a() || section.func_76662_d() >= 126) continue;
            for (int layer = 0; layer < 16; ++layer) {
                for (int localZ = 0; localZ < 16; ++localZ) {
                    for (int localX = 0; localX < 16; ++localX) {
                        Block block = section.func_177485_a(localX, layer, localZ).func_177230_c();
                        if (block != Blocks.field_150358_i && block != Blocks.field_150356_k) continue;
                        pos.func_181079_c((chunkX << 4) + localX, section.func_76662_d() + layer, (chunkZ << 4) + localZ);
                        this.world.func_175684_a(pos.func_185334_h(), block, block.func_149738_a(this.world));
                    }
                }
            }
        }
    }

    public List<Biome.SpawnListEntry> func_177458_a(EnumCreatureType type, BlockPos pos) {
        return this.world.func_180494_b(pos).func_76747_a(type);
    }

    @Nullable
    public BlockPos func_180513_a(World world, String name, BlockPos pos, boolean unexplored) {
        return MapGenFFDAncientCity.matches(name) ? MapGenFFDAncientCity.locate(world, pos, unexplored) : null;
    }

    public boolean func_185933_a(Chunk chunk, int chunkX, int chunkZ) {
        return false;
    }

    public void func_180514_a(Chunk chunk, int chunkX, int chunkZ) {
    }

    public boolean func_193414_a(World world, String name, BlockPos pos) {
        return MapGenFFDAncientCity.matches(name) && MapGenFFDAncientCity.inside(world, pos);
    }
}

