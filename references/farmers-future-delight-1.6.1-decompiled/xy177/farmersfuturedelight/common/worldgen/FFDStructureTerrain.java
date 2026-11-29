/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.math.ChunkPos
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.chunk.ChunkPrimer
 *  net.minecraft.world.gen.ChunkGeneratorFlat
 *  net.minecraft.world.gen.ChunkGeneratorOverworld
 *  net.minecraft.world.gen.ChunkProviderServer
 *  net.minecraft.world.gen.IChunkGenerator
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.IntBinaryOperator;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.world.gen.ChunkGeneratorFlat;
import net.minecraft.world.gen.ChunkGeneratorOverworld;
import net.minecraft.world.gen.ChunkProviderServer;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import xy177.farmersfuturedelight.common.world.FFDWorldgenTerrain;
import xy177.farmersfuturedelight.common.worldgen.FFDModernStructures;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

final class FFDStructureTerrain {
    private static final String BOP_GENERATOR = "biomesoplenty.common.world.ChunkGeneratorOverworldBOP";
    private static final ThreadLocal<Boolean> SAMPLING = ThreadLocal.withInitial(() -> false);
    private static final ClassValue<Optional<BopTerrainAccess>> BOP_TERRAIN_ACCESS = new ClassValue<Optional<BopTerrainAccess>>(){

        @Override
        protected Optional<BopTerrainAccess> computeValue(Class<?> type) {
            if (!FFDStructureTerrain.BOP_GENERATOR.equals(type.getName())) {
                return Optional.empty();
            }
            try {
                Method generateTerrain = type.getMethod("setChunkAirStoneWater", Integer.TYPE, Integer.TYPE, ChunkPrimer.class);
                Method replaceBiomeBlocks = type.getMethod("replaceBlocksForBiome", Integer.TYPE, Integer.TYPE, ChunkPrimer.class, Biome[].class);
                Field random = type.getDeclaredField("rand");
                if (!Random.class.isAssignableFrom(random.getType())) {
                    return Optional.empty();
                }
                random.setAccessible(true);
                return Optional.of(new BopTerrainAccess(generateTerrain, replaceBiomeBlocks, random));
            }
            catch (ReflectiveOperationException | SecurityException exception) {
                return Optional.empty();
            }
        }
    };
    private static final ClassValue<Optional<Field>> GENERATOR_DELEGATES = new ClassValue<Optional<Field>>(){

        @Override
        protected Optional<Field> computeValue(Class<?> type) {
            String fieldName;
            switch (type.getName()) {
                case "co.aikar.timings.TimedChunkGenerator": {
                    fieldName = "timedGenerator";
                    break;
                }
                case "org.bukkit.craftbukkit.v1_12_R1.generator.NormalChunkGenerator": {
                    fieldName = "generator";
                    break;
                }
                default: {
                    return Optional.empty();
                }
            }
            try {
                Field field = type.getDeclaredField(fieldName);
                if (!IChunkGenerator.class.isAssignableFrom(field.getType())) {
                    return Optional.empty();
                }
                field.setAccessible(true);
                return Optional.of(field);
            }
            catch (ReflectiveOperationException | SecurityException exception) {
                return Optional.empty();
            }
        }
    };

    private FFDStructureTerrain() {
    }

    static boolean isSampling() {
        return SAMPLING.get();
    }

    static IntBinaryOperator heights(WorldServer world) {
        return FFDStructureTerrain.heights(world, false, false);
    }

    static IntBinaryOperator floorHeights(WorldServer world) {
        return FFDStructureTerrain.heights(world, false, true);
    }

    static BiFunction<Integer, Integer, IBlockState[]> columns(WorldServer world) {
        IChunkGenerator generator = FFDStructureTerrain.generator(world);
        if (generator instanceof FFDWorldgenTerrain) {
            return ((FFDWorldgenTerrain)generator)::structureBaseColumn;
        }
        if (generator == null) {
            return (blockX, blockZ) -> null;
        }
        if (generator instanceof ChunkGeneratorFlat) {
            IBlockState[] column = FFDStructureTerrain.flatColumn(world, (ChunkGeneratorFlat)generator);
            return (blockX, blockZ) -> column;
        }
        Optional<BopTerrainAccess> access = BOP_TERRAIN_ACCESS.get(generator.getClass());
        if (!access.isPresent() && generator.getClass() != ChunkGeneratorOverworld.class) {
            return (blockX, blockZ) -> null;
        }
        HashMap cache = new HashMap();
        return (blockX, blockZ) -> {
            ChunkPrimer terrain = cache.computeIfAbsent(ChunkPos.func_77272_a((int)(blockX >> 4), (int)(blockZ >> 4)), ignored -> access.isPresent() ? FFDStructureTerrain.terrain((BopTerrainAccess)access.get(), generator, world, blockX >> 4, blockZ >> 4) : FFDStructureTerrain.terrain((ChunkGeneratorOverworld)generator, blockX >> 4, blockZ >> 4, false));
            int minimum = FFDHeightHooks.minY((World)world);
            IBlockState[] states = new IBlockState[FFDHeightHooks.maxYExclusive((World)world) - minimum];
            for (int offset = 0; offset < states.length; ++offset) {
                int height = minimum + offset;
                states[offset] = height < 0 || height >= 256 ? Blocks.field_150350_a.func_176223_P() : terrain.func_177856_a(blockX & 0xF, height, blockZ & 0xF);
            }
            return states;
        };
    }

    static IntBinaryOperator projectedHeights(WorldServer world) {
        return FFDStructureTerrain.heights(world, true, false);
    }

    static boolean supportsBiomesOPlenty(IChunkGenerator generator) {
        return generator != null && BOP_TERRAIN_ACCESS.get(generator.getClass()).isPresent();
    }

    static boolean supportsVillageTerrain(IChunkGenerator generator) {
        return generator != null && (generator.getClass() == ChunkGeneratorOverworld.class || generator.getClass() == ChunkGeneratorFlat.class || generator instanceof FFDWorldgenTerrain || FFDStructureTerrain.supportsBiomesOPlenty(generator));
    }

    private static IBlockState[] flatColumn(WorldServer world, ChunkGeneratorFlat generator) {
        IBlockState[] layers = (IBlockState[])ObfuscationReflectionHelper.getPrivateValue(ChunkGeneratorFlat.class, (Object)generator, (String)"field_82700_c");
        int minimum = FFDHeightHooks.minY((World)world);
        IBlockState[] column = new IBlockState[FFDHeightHooks.maxYExclusive((World)world) - minimum];
        for (int offset = 0; offset < column.length; ++offset) {
            int height = minimum + offset;
            column[offset] = height >= 0 && height < layers.length && layers[height] != null ? layers[height] : Blocks.field_150350_a.func_176223_P();
        }
        return column;
    }

    private static IntBinaryOperator heights(WorldServer world, boolean includeStructures, boolean solid) {
        IChunkGenerator generator = FFDStructureTerrain.generator(world);
        if (generator == null) {
            return null;
        }
        if (generator instanceof ChunkGeneratorFlat) {
            IBlockState[] column = FFDStructureTerrain.flatColumn(world, (ChunkGeneratorFlat)generator);
            for (int offset = column.length - 1; offset >= 0; --offset) {
                Material material = column[offset].func_185904_a();
                if (solid ? !material.func_76230_c() : material == Material.field_151579_a) continue;
                int height = FFDHeightHooks.minY((World)world) + offset + 1;
                return (blockX, blockZ) -> height;
            }
            return (blockX, blockZ) -> FFDHeightHooks.minY((World)world);
        }
        if (generator instanceof FFDWorldgenTerrain && generator instanceof ChunkGeneratorOverworld) {
            FFDWorldgenTerrain extended = (FFDWorldgenTerrain)generator;
            if (!includeStructures) {
                return solid ? extended::structureFloorHeight : extended::structureSurfaceHeight;
            }
            HashMap beards = new HashMap();
            HashMap surfaces = new HashMap();
            return (blockX, blockZ) -> surfaces.computeIfAbsent((long)blockX << 32 ^ (long)blockZ & 0xFFFFFFFFL, ignored -> extended.structureSurfaceHeight(blockX, blockZ, beards.computeIfAbsent(ChunkPos.func_77272_a((int)(blockX >> 4), (int)(blockZ >> 4)), chunk -> FFDModernStructures.prepareTerrain((World)world, (ChunkGeneratorOverworld)generator, blockX >> 4, blockZ >> 4))));
        }
        Optional<BopTerrainAccess> bopAccess = BOP_TERRAIN_ACCESS.get(generator.getClass());
        if (bopAccess.isPresent()) {
            BopTerrainAccess access = bopAccess.get();
            HashMap cache = new HashMap();
            return (blockX, blockZ) -> {
                int chunkX = blockX >> 4;
                int chunkZ = blockZ >> 4;
                int[] heights = cache.computeIfAbsent(ChunkPos.func_77272_a((int)chunkX, (int)chunkZ), ignored -> FFDStructureTerrain.surfaceHeights(FFDStructureTerrain.terrain(access, generator, world, chunkX, chunkZ), solid));
                return heights[(blockZ & 0xF) * 16 + (blockX & 0xF)];
            };
        }
        if (generator.getClass() != ChunkGeneratorOverworld.class) {
            return null;
        }
        ChunkGeneratorOverworld overworld = (ChunkGeneratorOverworld)generator;
        HashMap cache = new HashMap();
        return (blockX, blockZ) -> {
            int[] heights = cache.computeIfAbsent(ChunkPos.func_77272_a((int)(blockX >> 4), (int)(blockZ >> 4)), ignored -> FFDStructureTerrain.surfaceHeights(FFDStructureTerrain.terrain(overworld, blockX >> 4, blockZ >> 4, includeStructures), solid));
            return heights[(blockZ & 0xF) * 16 + (blockX & 0xF)];
        };
    }

    static IChunkGenerator generator(WorldServer world) {
        Optional<Field> field;
        if (world == null || world.func_72863_F() == null) {
            return null;
        }
        IChunkGenerator generator = (IChunkGenerator)ObfuscationReflectionHelper.getPrivateValue(ChunkProviderServer.class, (Object)world.func_72863_F(), (String)"field_186029_c");
        if (generator == null) {
            return null;
        }
        if (!GENERATOR_DELEGATES.get(generator.getClass()).isPresent()) {
            return generator;
        }
        Set visited = Collections.newSetFromMap(new IdentityHashMap());
        for (int depth = 0; depth < 16 && visited.add(generator) && (field = GENERATOR_DELEGATES.get(generator.getClass())).isPresent(); ++depth) {
            try {
                Object delegate = field.get().get(generator);
                if (!(delegate instanceof IChunkGenerator) || visited.contains(delegate)) break;
                generator = (IChunkGenerator)delegate;
                continue;
            }
            catch (IllegalAccessException | SecurityException exception) {
                break;
            }
        }
        return generator;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static ChunkPrimer terrain(ChunkGeneratorOverworld generator, int chunkX, int chunkZ, boolean includeStructures) {
        ChunkPrimer terrain = new ChunkPrimer();
        Biome[] previous = (Biome[])ObfuscationReflectionHelper.getPrivateValue(ChunkGeneratorOverworld.class, (Object)generator, (String)"field_185981_C");
        ObfuscationReflectionHelper.setPrivateValue(ChunkGeneratorOverworld.class, (Object)generator, null, (String)"field_185981_C");
        boolean sampling = SAMPLING.get();
        SAMPLING.set(!includeStructures);
        try {
            generator.func_185976_a(chunkX, chunkZ, terrain);
        }
        finally {
            if (sampling) {
                SAMPLING.set(true);
            } else {
                SAMPLING.remove();
            }
            ObfuscationReflectionHelper.setPrivateValue(ChunkGeneratorOverworld.class, (Object)generator, (Object)previous, (String)"field_185981_C");
        }
        return terrain;
    }

    private static ChunkPrimer terrain(BopTerrainAccess access, IChunkGenerator generator, WorldServer world, int chunkX, int chunkZ) {
        Random previousRandom;
        ChunkPrimer terrain = new ChunkPrimer();
        try {
            previousRandom = (Random)access.random.get(generator);
            access.random.set(generator, new Random((long)chunkX * 341873128712L + (long)chunkZ * 132897987541L));
        }
        catch (IllegalAccessException | SecurityException exception) {
            throw new IllegalStateException("Unable to sample Biomes O' Plenty terrain", exception);
        }
        try {
            access.generateTerrain.invoke((Object)generator, chunkX, chunkZ, terrain);
            Biome[] biomes = world.func_72959_q().func_76933_b(null, chunkX * 16, chunkZ * 16, 16, 16);
            access.replaceBiomeBlocks.invoke((Object)generator, chunkX, chunkZ, terrain, biomes);
        }
        catch (ReflectiveOperationException exception) {
            throw new IllegalStateException("Unable to sample Biomes O' Plenty terrain", exception);
        }
        finally {
            try {
                access.random.set(generator, previousRandom);
            }
            catch (IllegalAccessException | SecurityException exception) {
                throw new IllegalStateException("Unable to restore Biomes O' Plenty generator state", exception);
            }
        }
        return terrain;
    }

    private static int[] surfaceHeights(ChunkPrimer terrain, boolean solid) {
        int[] result = new int[256];
        for (int localZ = 0; localZ < 16; ++localZ) {
            block1: for (int localX = 0; localX < 16; ++localX) {
                for (int height = 255; height >= 0; --height) {
                    Material material = terrain.func_177856_a(localX, height, localZ).func_185904_a();
                    if (solid ? !material.func_76230_c() : material == Material.field_151579_a) continue;
                    result[localZ * 16 + localX] = height + 1;
                    continue block1;
                }
            }
        }
        return result;
    }

    private static final class BopTerrainAccess {
        private final Method generateTerrain;
        private final Method replaceBiomeBlocks;
        private final Field random;

        private BopTerrainAccess(Method generateTerrain, Method replaceBiomeBlocks, Field random) {
            this.generateTerrain = generateTerrain;
            this.replaceBiomeBlocks = replaceBiomeBlocks;
            this.random = random;
        }
    }
}

