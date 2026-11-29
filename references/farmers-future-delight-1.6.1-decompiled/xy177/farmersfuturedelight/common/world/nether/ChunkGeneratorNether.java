/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.BlockFalling
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.EnumCreatureType
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.ChunkPos
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.biome.Biome$SpawnListEntry
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraft.world.chunk.ChunkPrimer
 *  net.minecraft.world.gen.IChunkGenerator
 *  net.minecraft.world.gen.MapGenBase
 *  net.minecraft.world.gen.structure.MapGenNetherBridge
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.event.terraingen.InitMapGenEvent$EventType
 *  net.minecraftforge.event.terraingen.PopulateChunkEvent$Post
 *  net.minecraftforge.event.terraingen.PopulateChunkEvent$Pre
 *  net.minecraftforge.event.terraingen.TerrainGen
 *  net.minecraftforge.fml.common.eventhandler.Event
 */
package xy177.farmersfuturedelight.common.world.nether;

import java.util.List;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.gen.MapGenBase;
import net.minecraft.world.gen.structure.MapGenNetherBridge;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.terraingen.InitMapGenEvent;
import net.minecraftforge.event.terraingen.PopulateChunkEvent;
import net.minecraftforge.event.terraingen.TerrainGen;
import net.minecraftforge.fml.common.eventhandler.Event;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeManager;
import xy177.farmersfuturedelight.common.world.nether.NetherBiomeSource;
import xy177.farmersfuturedelight.common.world.nether.NetherCarvers;
import xy177.farmersfuturedelight.common.world.nether.NetherChunkLighting;
import xy177.farmersfuturedelight.common.world.nether.NetherDecoration;
import xy177.farmersfuturedelight.common.world.nether.NetherFossils;
import xy177.farmersfuturedelight.common.world.nether.NetherNoise;
import xy177.farmersfuturedelight.common.world.nether.NetherSpawns;
import xy177.farmersfuturedelight.common.world.nether.NetherSurface;
import xy177.farmersfuturedelight.common.worldgen.FFDNetherStructures;
import xy177.farmersfuturedelight.common.worldgen.MapGenFFDRuinedPortal;

public final class ChunkGeneratorNether
implements IChunkGenerator {
    private final World world;
    private final long seed;
    private final boolean structures;
    private final NetherBiomeSource biomes;
    private final MapGenNetherBridge fortress;
    private final NetherSurface surface;
    private final NetherCarvers carvers;
    private final NetherDecoration decoration;
    private final NetherFossils fossils;

    public ChunkGeneratorNether(World world, boolean structures, long seed, NetherBiomeSource biomes) {
        this.world = world;
        this.structures = structures;
        this.seed = seed;
        this.biomes = biomes;
        this.surface = new NetherSurface(seed, biomes);
        this.carvers = new NetherCarvers(seed);
        this.decoration = new NetherDecoration(world, biomes, false);
        this.fossils = new NetherFossils(seed, biomes);
        this.fortress = (MapGenNetherBridge)TerrainGen.getModdedMapGen((MapGenBase)FFDNetherStructures.fortress(), (InitMapGenEvent.EventType)InitMapGenEvent.EventType.NETHER_BRIDGE);
        world.func_181544_b(32);
    }

    public Chunk func_185932_a(int chunkX, int chunkZ) {
        ChunkPrimer primer = new ChunkPrimer();
        float[] density = this.biomes.noise().lattice(chunkX, chunkZ);
        float[] column = new float[128];
        for (int localZ = 0; localZ < 16; ++localZ) {
            for (int localX = 0; localX < 16; ++localX) {
                NetherNoise.column(density, localX, localZ, column);
                for (int blockY = 0; blockY < 128; ++blockY) {
                    IBlockState state;
                    IBlockState iBlockState = column[blockY] > 0.0f ? Blocks.field_150424_aL.func_176223_P() : (state = blockY < 32 ? Blocks.field_150353_l.func_176223_P() : Blocks.field_150350_a.func_176223_P());
                    if (state.func_177230_c() == Blocks.field_150350_a) continue;
                    primer.func_177855_a(localX, blockY, localZ, state);
                }
            }
        }
        this.surface.apply(primer, chunkX, chunkZ);
        this.carvers.apply(primer, chunkX, chunkZ);
        if (this.structures) {
            this.fossils.apply(primer, chunkX, chunkZ);
        }
        if (this.structures) {
            this.fortress.func_186125_a(this.world, chunkX, chunkZ, primer);
        }
        if (this.structures) {
            FFDNetherStructures.prepare(this.world, chunkX, chunkZ);
        }
        Chunk chunk = new Chunk(this.world, primer, chunkX, chunkZ);
        byte[] legacy = chunk.func_76605_m();
        for (int localZ = 0; localZ < 16; ++localZ) {
            for (int localX = 0; localX < 16; ++localX) {
                legacy[localZ * 16 + localX] = (byte)Biome.func_185362_a((Biome)NetherBiomeSource.legacy(this.biomes.get(chunkX * 16 + localX, 64, chunkZ * 16 + localZ)));
            }
        }
        FFDVerticalBiomeManager.put(this.world, chunkX, chunkZ, this.biomes.sampleChunk(chunkX, chunkZ));
        chunk.func_76603_b();
        NetherChunkLighting.initialize(chunk);
        return chunk;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void func_185931_b(int chunkX, int chunkZ) {
        Random random = this.decorationRandom(chunkX, chunkZ);
        boolean previous = BlockFalling.field_149832_M;
        BlockFalling.field_149832_M = true;
        try {
            MinecraftForge.EVENT_BUS.post((Event)new PopulateChunkEvent.Pre((IChunkGenerator)this, this.world, random, chunkX, chunkZ, false));
            if (this.structures) {
                this.fortress.func_175794_a(this.world, random, new ChunkPos(chunkX, chunkZ));
            }
            if (this.structures) {
                FFDNetherStructures.populate(this.world, chunkX, chunkZ, random);
            }
            if (this.structures) {
                MapGenFFDRuinedPortal.generate(this.world, chunkX, chunkZ);
            }
            this.decoration.generate(chunkX, chunkZ);
            MinecraftForge.EVENT_BUS.post((Event)new PopulateChunkEvent.Post((IChunkGenerator)this, this.world, random, chunkX, chunkZ, false));
        }
        finally {
            BlockFalling.field_149832_M = previous;
        }
    }

    private Random decorationRandom(int chunkX, int chunkZ) {
        Random random = new Random(this.seed);
        long first = random.nextLong() | 1L;
        long second = random.nextLong() | 1L;
        random.setSeed((long)chunkX * first + (long)chunkZ * second ^ this.seed);
        return random;
    }

    public boolean func_185933_a(Chunk chunk, int chunkX, int chunkZ) {
        return false;
    }

    public void func_180514_a(Chunk chunk, int chunkX, int chunkZ) {
        if (this.structures) {
            this.fortress.func_186125_a(this.world, chunkX, chunkZ, null);
            FFDNetherStructures.prepare(this.world, chunkX, chunkZ);
        }
    }

    public boolean func_193414_a(World world, String name, BlockPos pos) {
        if (!this.structures) {
            return false;
        }
        if (MapGenFFDRuinedPortal.matches(name)) {
            return MapGenFFDRuinedPortal.inside(world, pos);
        }
        if (FFDNetherStructures.isBastion(name)) {
            return FFDNetherStructures.inside(world, pos);
        }
        return "Fortress".equals(name) && this.fortress.func_175795_b(pos);
    }

    @Nullable
    public BlockPos func_180513_a(World world, String name, BlockPos pos, boolean unexplored) {
        if (!this.structures) {
            return null;
        }
        if (MapGenFFDRuinedPortal.matches(name)) {
            return MapGenFFDRuinedPortal.locate(world, pos, unexplored);
        }
        if (FFDNetherStructures.isBastion(name)) {
            return FFDNetherStructures.locate(world, pos, unexplored);
        }
        return "Fortress".equals(name) ? this.fortress.func_180706_b(world, pos, unexplored) : null;
    }

    public List<Biome.SpawnListEntry> func_177458_a(EnumCreatureType type, BlockPos pos) {
        if (type == EnumCreatureType.MONSTER && this.structures && (this.fortress.func_175795_b(pos) || this.fortress.func_175796_a(this.world, pos) && this.world.func_180495_p(pos.func_177977_b()).func_177230_c() == Blocks.field_150385_bj)) {
            return this.fortress.func_75059_a();
        }
        return NetherSpawns.get(this.biomes.get(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p()), type);
    }
}

