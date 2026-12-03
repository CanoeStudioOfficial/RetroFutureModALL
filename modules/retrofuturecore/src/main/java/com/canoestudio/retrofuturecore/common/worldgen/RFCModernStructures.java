package com.canoestudio.retrofuturecore.common.worldgen;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.WeakHashMap;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.ChunkGeneratorOverworld;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.gen.structure.MapGenStructureData;
import net.minecraft.world.gen.structure.MapGenStructureIO;
import net.minecraft.world.gen.structure.MapGenVillage;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.BlockPos;
import com.canoestudio.retrofuturecore.core.RFCHeightHooks;
import net.minecraftforge.event.world.ChunkEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.event.terraingen.InitMapGenEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import com.canoestudio.retrofuturecore.RetroFutureCore;
import com.canoestudio.retrofuturecore.common.RFCCompat;
import com.canoestudio.retrofuturecore.common.RFCConfig;
import com.canoestudio.retrofuturecore.api.worldgen.RFCStructureRegistry;
import com.canoestudio.retrofuturecore.common.raid.RaiderSpawnConfiguration;
import com.canoestudio.retrofuturecore.common.world.RFCWorldgenTerrain;
import com.canoestudio.retrofuturecore.common.world.RFCWorldTypes;
import com.canoestudio.retrofuturecore.common.world.modern.RFCChunkLoadProgress;

@Mod.EventBusSubscriber(modid = RetroFutureCore.MODID)
public final class RFCModernStructures {
    private static final Map<World, MapGenRFCPillagerOutpost> OUTPOSTS = new WeakHashMap<>();
    private static final Map<World, MapGenRFCTrailRuins> TRAIL_RUINS =
            new WeakHashMap<>();
    private static final Map<World, Set<RFCJigsawStructureStart>> PENDING = new WeakHashMap<>();
    private static final Set<World> CHANGED = Collections.newSetFromMap(new WeakHashMap<World, Boolean>());
    private static boolean initialized;

    private RFCModernStructures() {
    }

    @Nullable
    private static Class<? extends EntityLiving> pillagerType() {
        EntityEntry local = com.canoestudio.retrofuturecore.api.village
                .VillageContentSupport.entity("pillager");
        if (local != null && EntityLiving.class.isAssignableFrom(local.getEntityClass())) {
            return local.getEntityClass().asSubclass(EntityLiving.class);
        }
        if (RFCConfig.pillagerMode != RFCConfig.FeatureMode.AUTO) return null;
        EntityEntry external = RFCCompat.getExternalEntityEntry(RFCCompat.Feature.PILLAGER, "pillager");
        Class<? extends Entity> type = external == null ? null : external.getEntityClass();
        return type != null && EntityLiving.class.isAssignableFrom(type) ? type.asSubclass(EntityLiving.class) : null;
    }

    public static synchronized void init() {
        if (initialized) return;
        initialized = true;
        MinecraftForge.TERRAIN_GEN_BUS.register(RFCModernStructures.class);
        RFCNetherStructures.init();
        MapGenRFCRuinedPortal.init();
        MapGenStructureIO.registerStructure(RFCJigsawStructureStart.class, "RFCJigsawStructure");
        MapGenStructureIO.registerStructureComponent(RFCJigsawPlacement.SavedPiece.class, "RFCJigsawPiece");
    }

    static boolean supported(World world) {
        if (!(world instanceof WorldServer) || world.provider.getDimension() != 0
                || !world.getWorldInfo().isMapFeaturesEnabled()) return false;
        return supported(world, RFCStructureTerrain.generator((WorldServer) world));
    }

    static boolean supported(World world, IChunkGenerator generator) {
        if (!(world instanceof WorldServer) || world.provider.getDimension() != 0
                || !world.getWorldInfo().isMapFeaturesEnabled() || generator == null) return false;
        WorldType type = world.getWorldType();
        boolean standardWorldType = type == WorldType.DEFAULT || type == WorldType.DEFAULT_1_1
                || type == WorldType.LARGE_BIOMES || type == WorldType.AMPLIFIED
                || type == WorldType.CUSTOMIZED || type == RFCWorldTypes.EXTENDED;
        boolean standardGenerator = generator.getClass() == ChunkGeneratorOverworld.class
                || generator instanceof RFCWorldgenTerrain;
        if (standardWorldType && standardGenerator) return true;
        return "BIOMESOP".equals(type.getName()) && RFCStructureTerrain.supportsBiomesOPlenty(generator);
    }

    public static RFCStructureBeard prepareTerrain(World world, ChunkGeneratorOverworld generator, int chunkX, int chunkZ) {
        return prepareTerrain(world, generator, chunkX, chunkZ, null);
    }

    public static RFCStructureBeard prepareTerrain(World world, ChunkGeneratorOverworld generator,
                                                   int chunkX, int chunkZ,
                                                   RFCChunkLoadProgress progress) {
        if (!supported(world, generator)) return RFCStructureBeard.EMPTY;
        RFCStructureBeard.Builder builder = new RFCStructureBeard.Builder(chunkX, chunkZ,
                RFCHeightHooks.minY(world), RFCHeightHooks.maxYExclusive(world));
        int scanRadius = -1;
        RFCModernVillageGenerator villages = RFCStructureHooks.villages(generator);
        if (villages != null) {
            villages.generate(world, chunkX, chunkZ, null);
            scanRadius = villages.addTerrain(chunkX, chunkZ, builder);
        }
        if (pillagerType() != null) {
            MapGenRFCPillagerOutpost outposts = OUTPOSTS.computeIfAbsent(world, ignored -> new MapGenRFCPillagerOutpost());
            outposts.generate(world, chunkX, chunkZ, null);
            scanRadius = Math.max(scanRadius, outposts.addTerrain(chunkX, chunkZ, builder));
        }
        MapGenRFCTrailRuins ruins = TRAIL_RUINS.computeIfAbsent(world,
                ignored -> new MapGenRFCTrailRuins());
        ruins.generate(world, chunkX, chunkZ, null);
        scanRadius = Math.max(scanRadius, ruins.addTerrain(chunkX, chunkZ, builder));
        scanRadius = Math.max(scanRadius,
                RFCStructureRegistry.addTerrain(world, chunkX, chunkZ, builder));
        if (progress != null) {
            progress.recordStructureStarts(chunkX, chunkZ, Math.max(0, scanRadius));
            int index = progress.index(chunkX, chunkZ);
            if (index >= 0) {
                progress.advance(index, RFCChunkLoadProgress.STRUCTURE_REFERENCES);
            }
        }
        return builder.build();
    }

    public static boolean isOutpost(String name) {
        return "Pillager_Outpost".equals(name) || "RFCPillagerOutpost".equals(name)
                || "retrofuturevillageandpillage:pillager_outpost".equals(name);
    }

    public static boolean isTrailRuins(String name) {
        return "Trail_Ruins".equals(name)
                || "trail_ruins".equals(name)
                || "minecraft:trail_ruins".equals(name)
                || "RFCTrailRuins".equals(name)
                || "retrofuturetrailsandtales:trail_ruins".equals(name);
    }

    public static BlockPos locateTrailRuins(World world,
                                            BlockPos position,
                                            boolean unexplored) {
        if (!supported(world)) {
            return null;
        }
        return TRAIL_RUINS.computeIfAbsent(world,
                ignored -> new MapGenRFCTrailRuins())
                .getNearestStructurePos(world, position, unexplored);
    }

    public static boolean insideTrailRuins(World world,
                                           BlockPos position) {
        if (!supported(world)) {
            return false;
        }
        MapGenRFCTrailRuins ruins = TRAIL_RUINS.computeIfAbsent(world,
                ignored -> new MapGenRFCTrailRuins());
        ruins.generate(world, position.getX() >> 4,
                position.getZ() >> 4, null);
        return ruins.isInsideStructure(position);
    }

    public static BlockPos locateOutpost(World world, BlockPos position, boolean unexplored) {
        if (!supported(world) || pillagerType() == null) return null;
        return OUTPOSTS.computeIfAbsent(world, ignored -> new MapGenRFCPillagerOutpost())
                .getNearestStructurePos(world, position, unexplored);
    }

    public static boolean insideOutpost(World world, BlockPos position) {
        if (!supported(world) || pillagerType() == null) return false;
        MapGenRFCPillagerOutpost outposts = OUTPOSTS.computeIfAbsent(world, ignored -> new MapGenRFCPillagerOutpost());
        outposts.generate(world, position.getX() >> 4, position.getZ() >> 4, null);
        return outposts.isInsideStructure(position);
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onVillageGeneratorInit(InitMapGenEvent event) {
        if (event.getType() == InitMapGenEvent.EventType.VILLAGE
                && event.getNewGen().getClass() == MapGenVillage.class
                && !Loader.isModLoaded("villagenames")) {
            event.setNewGen(new RFCModernVillageGenerator());
        }
    }

    @SubscribeEvent
    public static void onWorldLoad(WorldEvent.Load event) {
        initializeWorld(event.getWorld());
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST, receiveCanceled = true)
    public static void onCreateSpawnPosition(WorldEvent.CreateSpawnPosition event) {
        initializeWorld(event.getWorld());
    }

    private static void initializeWorld(World world) {
        if (!(world instanceof WorldServer) || world.provider.getDimension() != 0
                || !world.getWorldInfo().isMapFeaturesEnabled()) return;
        IChunkGenerator generator = RFCStructureTerrain.generator((WorldServer) world);
        if (RFCStructureTerrain.supportsVillageTerrain(generator)) {
            RFCStructureHooks.installModernVillage(generator);
        }
        if (supported(world, generator) && pillagerType() != null) {
            OUTPOSTS.computeIfAbsent(world, ignored -> new MapGenRFCPillagerOutpost());
        }
        if (supported(world, generator)) {
            TRAIL_RUINS.computeIfAbsent(world,
                    ignored -> new MapGenRFCTrailRuins());
        }
    }

    public static void generate(World world, int chunkX, int chunkZ) {
        if (!supported(world)) return;
        Random random = new Random(world.getSeed()
                ^ (long) chunkX * 341873128712L
                ^ (long) chunkZ * 132897987541L);
        if (pillagerType() != null) {
            MapGenRFCPillagerOutpost generator =
                    OUTPOSTS.computeIfAbsent(world,
                            ignored -> new MapGenRFCPillagerOutpost());
            generator.generate(world, chunkX, chunkZ, null);
            generator.generateStructure(world,
                    new Random(world.getSeed()
                            ^ (long) chunkX * 341873128712L
                            ^ (long) chunkZ * 132897987541L
                            ^ 165745296L),
                    new ChunkPos(chunkX, chunkZ));
        }
        MapGenRFCTrailRuins ruins = TRAIL_RUINS.computeIfAbsent(world,
                ignored -> new MapGenRFCTrailRuins());
        ruins.generate(world, chunkX, chunkZ, null);
        ruins.generateStructure(world,
                new Random(random.nextLong() ^ 0x4F9A62BL),
                new ChunkPos(chunkX, chunkZ));
    }

    static void defer(World world, RFCJigsawStructureStart start) {
        PENDING.computeIfAbsent(world, ignored -> new HashSet<>()).add(start);
        CHANGED.add(world);
    }

    @SubscribeEvent
    public static void onChunkLoad(ChunkEvent.Load event) {
        if (!event.getWorld().isRemote && PENDING.containsKey(event.getWorld())) CHANGED.add(event.getWorld());
    }

    @SubscribeEvent
    public static void onWorldTick(TickEvent.WorldTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.world instanceof WorldServer) || !CHANGED.remove(event.world)) return;
        Set<RFCJigsawStructureStart> pending = PENDING.get(event.world);
        if (pending == null) return;
        Iterator<RFCJigsawStructureStart> iterator = pending.iterator();
        while (iterator.hasNext()) {
            RFCJigsawStructureStart start = iterator.next();
            if (start.resume((WorldServer) event.world)) {
                MapGenStructureData data = (MapGenStructureData) event.world.getPerWorldStorage()
                        .getOrLoadData(MapGenStructureData.class, start.storage());
                if (data != null) {
                    data.writeInstance(start.writeStructureComponentsToNBT(start.getChunkPosX(), start.getChunkPosZ()),
                            start.getChunkPosX(), start.getChunkPosZ());
                    data.markDirty();
                }
            }
            if (!start.hasPending()) iterator.remove();
        }
        if (pending.isEmpty()) PENDING.remove(event.world);
    }

    @SubscribeEvent
    public static void onPotentialSpawns(WorldEvent.PotentialSpawns event) {
        MapGenRFCPillagerOutpost outpost = OUTPOSTS.get(event.getWorld());
        java.util.List<Biome.SpawnListEntry> spawns = RaiderSpawnConfiguration.outpostSpawns(event.getType());
        if (outpost == null || spawns == null
                || !outpost.isPositionInStructure(event.getWorld(), event.getPos())) return;
        event.getList().clear();
        event.getList().addAll(spawns);
    }

    @SubscribeEvent
    public static void onWorldUnload(WorldEvent.Unload event) {
        OUTPOSTS.remove(event.getWorld());
        TRAIL_RUINS.remove(event.getWorld());
        PENDING.remove(event.getWorld());
        CHANGED.remove(event.getWorld());
    }
}
