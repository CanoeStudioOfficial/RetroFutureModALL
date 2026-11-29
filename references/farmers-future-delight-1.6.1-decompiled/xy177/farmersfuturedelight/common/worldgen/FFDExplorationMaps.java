/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  it.unimi.dsi.fastutil.longs.Long2ObjectMap
 *  javax.annotation.Nullable
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.ChunkPos
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.chunk.ChunkPrimer
 *  net.minecraft.world.gen.ChunkGeneratorFlat
 *  net.minecraft.world.gen.ChunkGeneratorOverworld
 *  net.minecraft.world.gen.ChunkProviderServer
 *  net.minecraft.world.gen.IChunkGenerator
 *  net.minecraft.world.gen.MapGenBase
 *  net.minecraft.world.gen.structure.MapGenScatteredFeature
 *  net.minecraft.world.gen.structure.MapGenStructure
 *  net.minecraft.world.gen.structure.MapGenVillage
 *  net.minecraft.world.gen.structure.StructureOceanMonument
 *  net.minecraft.world.gen.structure.StructureStart
 *  net.minecraft.world.gen.structure.WoodlandMansion
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.common.worldgen;

import com.google.gson.JsonObject;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.world.gen.ChunkGeneratorFlat;
import net.minecraft.world.gen.ChunkGeneratorOverworld;
import net.minecraft.world.gen.ChunkProviderServer;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.gen.MapGenBase;
import net.minecraft.world.gen.structure.MapGenScatteredFeature;
import net.minecraft.world.gen.structure.MapGenStructure;
import net.minecraft.world.gen.structure.MapGenVillage;
import net.minecraft.world.gen.structure.StructureOceanMonument;
import net.minecraft.world.gen.structure.StructureStart;
import net.minecraft.world.gen.structure.WoodlandMansion;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.registry.FFDVillagerTypes;
import xy177.farmersfuturedelight.common.worldgen.FFDModernScatteredFeatureGenerator;
import xy177.farmersfuturedelight.common.worldgen.FFDModernVillageGenerator;
import xy177.farmersfuturedelight.common.worldgen.FFDStructureMapReferences;

public final class FFDExplorationMaps {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Exploration Maps");
    private static final MethodHandle CAN_SPAWN = FFDExplorationMaps.spawnMethod();
    private static final MethodHandle INITIALIZE = FFDExplorationMaps.method("initializeStructureData", "func_143027_a", World.class);
    private static final MethodHandle PREPARE = FFDExplorationMaps.method("recursiveGenerate", "func_180701_a", World.class, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, ChunkPrimer.class);
    private static final Field STARTS = FFDExplorationMaps.startsField();

    private FFDExplorationMaps() {
    }

    @Nullable
    public static BlockPos find(WorldServer world, BlockPos origin, JsonObject rule) {
        Boolean enabled;
        IChunkGenerator generator = (IChunkGenerator)ObfuscationReflectionHelper.getPrivateValue(ChunkProviderServer.class, (Object)world.func_72863_F(), (String)"field_186029_c");
        if (generator instanceof ChunkGeneratorOverworld ? !Boolean.TRUE.equals(enabled = (Boolean)ObfuscationReflectionHelper.getPrivateValue(ChunkGeneratorOverworld.class, (Object)((ChunkGeneratorOverworld)generator), (String)"field_185996_o")) : generator.getClass() != ChunkGeneratorFlat.class) {
            return null;
        }
        int radius = rule.has("search_radius") ? rule.get("search_radius").getAsInt() : 50;
        boolean skip = !rule.has("skip_existing_chunks") || rule.get("skip_existing_chunks").getAsBoolean();
        String destination = rule.get("destination").getAsString();
        if (radius < 0 || radius > 100) {
            return null;
        }
        if ("#minecraft:on_woodland_mansion_maps".equals(destination)) {
            WoodlandMansion mansion;
            MapGenStructure selected = FFDExplorationMaps.structure(generator, "field_191060_C", "Mansion");
            WoodlandMansion woodlandMansion = mansion = selected instanceof WoodlandMansion ? (WoodlandMansion)selected : null;
            if (mansion == null || mansion.getClass() != WoodlandMansion.class) {
                return null;
            }
            return FFDExplorationMaps.lookup(world, origin, (MapGenStructure)mansion, 80, 20, 10387319, true, radius, skip, null);
        }
        if ("#minecraft:on_ocean_monument_maps".equals(destination)) {
            StructureOceanMonument monument;
            MapGenStructure selected = FFDExplorationMaps.structure(generator, "field_185980_B", "Monument");
            StructureOceanMonument structureOceanMonument = monument = selected instanceof StructureOceanMonument ? (StructureOceanMonument)selected : null;
            if (monument == null || monument.getClass() != StructureOceanMonument.class) {
                return null;
            }
            Integer spacing = (Integer)ObfuscationReflectionHelper.getPrivateValue(StructureOceanMonument.class, (Object)monument, (String)"field_175800_f");
            Integer separation = (Integer)ObfuscationReflectionHelper.getPrivateValue(StructureOceanMonument.class, (Object)monument, (String)"field_175801_g");
            return FFDExplorationMaps.lookup(world, origin, (MapGenStructure)monument, spacing, separation, 10387313, true, radius, skip, null);
        }
        if ("#minecraft:on_swamp_hut_maps".equals(destination) || "#minecraft:on_jungle_pyramid_maps".equals(destination)) {
            MapGenScatteredFeature temple;
            MapGenStructure selected = FFDExplorationMaps.structure(generator, "field_186007_z", "Temple");
            MapGenScatteredFeature mapGenScatteredFeature = temple = selected instanceof MapGenScatteredFeature ? (MapGenScatteredFeature)selected : null;
            if (temple == null || temple.getClass() != MapGenScatteredFeature.class && temple.getClass() != FFDModernScatteredFeatureGenerator.class) {
                return null;
            }
            Integer spacing = (Integer)ObfuscationReflectionHelper.getPrivateValue(MapGenScatteredFeature.class, (Object)temple, (String)"field_82669_g");
            String type = destination.contains("swamp") ? "swamp" : "jungle";
            return FFDExplorationMaps.lookup(world, origin, (MapGenStructure)temple, spacing, 8, 14357617, false, radius, skip, type);
        }
        String prefix = "#minecraft:on_";
        String suffix = "_village_maps";
        if (destination.startsWith(prefix) && destination.endsWith(suffix)) {
            MapGenVillage village;
            String type = destination.substring(prefix.length(), destination.length() - suffix.length());
            if ("snowy".equals(type)) {
                type = "snow";
            }
            if (!("plains".equals(type) || "desert".equals(type) || "savanna".equals(type) || "taiga".equals(type) || "snow".equals(type))) {
                return null;
            }
            MapGenStructure selected = FFDExplorationMaps.structure(generator, "field_186005_x", "Village");
            MapGenVillage mapGenVillage = village = selected instanceof MapGenVillage ? (MapGenVillage)selected : null;
            if (village == null || village.getClass() != MapGenVillage.class && village.getClass() != FFDModernVillageGenerator.class) {
                return null;
            }
            Integer spacing = village.getClass() == FFDModernVillageGenerator.class ? Integer.valueOf(Math.max(9, FFDConfig.modernVillageSpacing)) : (Integer)ObfuscationReflectionHelper.getPrivateValue(MapGenVillage.class, (Object)village, (String)"field_82665_g");
            return FFDExplorationMaps.lookup(world, origin, (MapGenStructure)village, spacing, 8, 10387312, false, radius, skip, type);
        }
        return null;
    }

    @Nullable
    private static MapGenStructure structure(IChunkGenerator generator, String overworldField, String flatName) {
        if (generator instanceof ChunkGeneratorOverworld) {
            return (MapGenStructure)ObfuscationReflectionHelper.getPrivateValue(ChunkGeneratorOverworld.class, (Object)((ChunkGeneratorOverworld)generator), (String)overworldField);
        }
        Map structures = (Map)ObfuscationReflectionHelper.getPrivateValue(ChunkGeneratorFlat.class, (Object)((ChunkGeneratorFlat)generator), (String)"field_82696_f");
        return (MapGenStructure)structures.get(flatName);
    }

    @Nullable
    private static BlockPos lookup(WorldServer world, BlockPos origin, MapGenStructure structure, int spacing, int separation, int salt, boolean triangular, int radius, boolean skip, @Nullable String type) {
        if (CAN_SPAWN == null || INITIALIZE == null || PREPARE == null || STARTS == null || spacing <= separation || separation < 0) {
            return null;
        }
        Lookup lookup = new Lookup((World)world, structure, type);
        return lookup.find(origin, spacing, separation, salt, triangular, radius, skip);
    }

    @Nullable
    private static MethodHandle spawnMethod() {
        for (String name : new String[]{"canSpawnStructureAtCoords", "func_75047_a"}) {
            try {
                Method method = MapGenStructure.class.getDeclaredMethod(name, Integer.TYPE, Integer.TYPE);
                method.setAccessible(true);
                return MethodHandles.lookup().unreflect(method).asType(MethodType.methodType(Boolean.TYPE, MapGenStructure.class, Integer.TYPE, Integer.TYPE));
            }
            catch (ReflectiveOperationException | SecurityException exception) {
            }
        }
        LOGGER.error("Cannot access native structure candidates; exploration-map offers will be skipped");
        return null;
    }

    @Nullable
    private static MethodHandle method(String mapped, String runtime, Class<?> ... arguments) {
        for (String name : new String[]{mapped, runtime}) {
            try {
                Method method = MapGenStructure.class.getDeclaredMethod(name, arguments);
                method.setAccessible(true);
                return MethodHandles.lookup().unreflect(method);
            }
            catch (ReflectiveOperationException | SecurityException exception) {
            }
        }
        LOGGER.error("Cannot access structure planning method {}; exploration-map offers will be skipped", (Object)mapped);
        return null;
    }

    @Nullable
    private static Field startsField() {
        try {
            for (Field field : MapGenStructure.class.getDeclaredFields()) {
                if (!Long2ObjectMap.class.isAssignableFrom(field.getType())) continue;
                field.setAccessible(true);
                return field;
            }
        }
        catch (SecurityException exception) {
            LOGGER.error("Cannot access native structure starts", (Throwable)exception);
        }
        return null;
    }

    private static final class Lookup
    extends MapGenStructure {
        private final MapGenStructure source;
        private final String type;
        private final FFDStructureMapReferences references;
        private boolean skipKnown;

        private Lookup(World world, MapGenStructure source, @Nullable String type) {
            this.field_75039_c = world;
            this.source = source;
            this.type = type;
            this.references = FFDStructureMapReferences.get(world);
            ObfuscationReflectionHelper.setPrivateValue(MapGenBase.class, (Object)source, (Object)world, (String)"field_75039_c");
            this.field_75038_b = (Random)ObfuscationReflectionHelper.getPrivateValue(MapGenBase.class, (Object)source, (String)"field_75038_b");
        }

        private BlockPos find(BlockPos origin, int spacing, int separation, int salt, boolean triangular, int radius, boolean skip) {
            this.skipKnown = skip;
            try {
                INITIALIZE.invoke(this.source, this.field_75039_c);
                if (skip) {
                    for (StructureStart start : this.starts().values()) {
                        if (!start.func_75069_d() || !start.func_75071_a().func_175898_b((Vec3i)origin) || !this.matches(start.func_143019_e(), start.func_143018_f())) continue;
                        this.references.claim(this.source.func_143025_a(), start);
                    }
                }
            }
            catch (Throwable exception) {
                throw new IllegalStateException("Cannot load exploration-map structure starts", exception);
            }
            BlockPos result = Lookup.func_191069_a((World)this.field_75039_c, (MapGenStructure)this, (BlockPos)origin, (int)spacing, (int)separation, (int)salt, (boolean)triangular, (int)radius, (boolean)false);
            if (result != null && skip) {
                this.references.claim(this.source.func_143025_a(), (StructureStart)this.starts().get(ChunkPos.func_77272_a((int)(result.func_177958_n() >> 4), (int)(result.func_177952_p() >> 4))));
            }
            return result;
        }

        private Long2ObjectMap<StructureStart> starts() {
            try {
                return (Long2ObjectMap)STARTS.get(this.source);
            }
            catch (IllegalAccessException exception) {
                throw new IllegalStateException("Cannot read exploration-map structure starts", exception);
            }
        }

        private boolean matches(int chunkX, int chunkZ) {
            return this.type == null || this.type.equals(FFDVillagerTypes.byBiome(this.field_75039_c.func_72959_q().func_180631_a(new BlockPos(chunkX * 16 + 8, 0, chunkZ * 16 + 8))));
        }

        protected boolean func_75047_a(int chunkX, int chunkZ) {
            if (!this.matches(chunkX, chunkZ) || this.skipKnown && this.references.contains(this.source.func_143025_a(), chunkX, chunkZ)) {
                return false;
            }
            try {
                MapGenBase.func_191068_a((long)this.field_75039_c.func_72905_C(), (Random)this.field_75038_b, (int)chunkX, (int)chunkZ);
                this.field_75038_b.nextInt();
                if (!CAN_SPAWN.invokeExact(this.source, chunkX, chunkZ)) {
                    return false;
                }
                MapGenBase.func_191068_a((long)this.field_75039_c.func_72905_C(), (Random)this.field_75038_b, (int)chunkX, (int)chunkZ);
                PREPARE.invoke(this.source, this.field_75039_c, chunkX, chunkZ, chunkX, chunkZ, null);
            }
            catch (Throwable exception) {
                throw new IllegalStateException("Cannot query structure candidate", exception);
            }
            StructureStart start = (StructureStart)this.starts().get(ChunkPos.func_77272_a((int)chunkX, (int)chunkZ));
            return start != null && start.func_75069_d();
        }

        public String func_143025_a() {
            return this.source.func_143025_a();
        }

        public BlockPos func_180706_b(World world, BlockPos origin, boolean unexplored) {
            throw new UnsupportedOperationException();
        }

        protected StructureStart func_75049_b(int chunkX, int chunkZ) {
            throw new UnsupportedOperationException();
        }
    }
}

