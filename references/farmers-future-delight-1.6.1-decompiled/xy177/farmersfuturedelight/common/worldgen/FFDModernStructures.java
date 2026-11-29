/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.ChunkPos
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.WorldType
 *  net.minecraft.world.biome.Biome$SpawnListEntry
 *  net.minecraft.world.gen.ChunkGeneratorOverworld
 *  net.minecraft.world.gen.IChunkGenerator
 *  net.minecraft.world.gen.MapGenBase
 *  net.minecraft.world.gen.structure.MapGenStructureData
 *  net.minecraft.world.gen.structure.MapGenStructureIO
 *  net.minecraft.world.gen.structure.MapGenVillage
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.event.terraingen.InitMapGenEvent
 *  net.minecraftforge.event.terraingen.InitMapGenEvent$EventType
 *  net.minecraftforge.event.world.ChunkEvent$Load
 *  net.minecraftforge.event.world.WorldEvent$CreateSpawnPosition
 *  net.minecraftforge.event.world.WorldEvent$Load
 *  net.minecraftforge.event.world.WorldEvent$PotentialSpawns
 *  net.minecraftforge.event.world.WorldEvent$Unload
 *  net.minecraftforge.fml.common.Loader
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.common.gameevent.TickEvent$WorldTickEvent
 *  net.minecraftforge.fml.common.registry.EntityEntry
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.WeakHashMap;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.ChunkGeneratorOverworld;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.gen.MapGenBase;
import net.minecraft.world.gen.structure.MapGenStructureData;
import net.minecraft.world.gen.structure.MapGenStructureIO;
import net.minecraft.world.gen.structure.MapGenVillage;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.terraingen.InitMapGenEvent;
import net.minecraftforge.event.world.ChunkEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.registry.EntityEntry;
import xy177.farmersfuturedelight.common.FFDCompat;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.entity.EntityPillager;
import xy177.farmersfuturedelight.common.raid.RaiderSpawnConfiguration;
import xy177.farmersfuturedelight.common.registry.FFDEntities;
import xy177.farmersfuturedelight.common.world.FFDWorldTypes;
import xy177.farmersfuturedelight.common.world.FFDWorldgenTerrain;
import xy177.farmersfuturedelight.common.worldgen.FFDJigsawPlacement;
import xy177.farmersfuturedelight.common.worldgen.FFDJigsawStructureStart;
import xy177.farmersfuturedelight.common.worldgen.FFDModernVillageGenerator;
import xy177.farmersfuturedelight.common.worldgen.FFDNetherStructures;
import xy177.farmersfuturedelight.common.worldgen.FFDStructureBeard;
import xy177.farmersfuturedelight.common.worldgen.FFDStructureHooks;
import xy177.farmersfuturedelight.common.worldgen.FFDStructureTerrain;
import xy177.farmersfuturedelight.common.worldgen.MapGenFFDAncientCity;
import xy177.farmersfuturedelight.common.worldgen.MapGenFFDPillagerOutpost;
import xy177.farmersfuturedelight.common.worldgen.MapGenFFDRuinedPortal;
import xy177.farmersfuturedelight.common.worldgen.MapGenFFDTrailRuins;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDModernStructures {
    private static final Map<World, MapGenFFDPillagerOutpost> OUTPOSTS = new WeakHashMap<World, MapGenFFDPillagerOutpost>();
    private static final Map<World, Set<FFDJigsawStructureStart>> PENDING = new WeakHashMap<World, Set<FFDJigsawStructureStart>>();
    private static final Set<World> CHANGED = Collections.newSetFromMap(new WeakHashMap());
    private static boolean initialized;

    private FFDModernStructures() {
    }

    @Nullable
    private static Class<? extends EntityLiving> pillagerType() {
        if (FFDEntities.isLocalPillagerEnabled()) {
            return EntityPillager.class;
        }
        if (FFDConfig.pillagerMode != FFDConfig.FeatureMode.AUTO) {
            return null;
        }
        EntityEntry external = FFDCompat.getExternalEntityEntry(FFDCompat.Feature.PILLAGER, "pillager");
        Class type = external == null ? null : external.getEntityClass();
        return type != null && EntityLiving.class.isAssignableFrom(type) ? type.asSubclass(EntityLiving.class) : null;
    }

    public static synchronized void init() {
        if (initialized) {
            return;
        }
        initialized = true;
        MinecraftForge.TERRAIN_GEN_BUS.register(FFDModernStructures.class);
        FFDNetherStructures.init();
        MapGenFFDRuinedPortal.init();
        MapGenFFDAncientCity.init();
        MapGenStructureIO.func_143034_b(FFDJigsawStructureStart.class, (String)"FFDJigsawStructure");
        MapGenStructureIO.func_143031_a(FFDJigsawPlacement.SavedPiece.class, (String)"FFDJigsawPiece");
    }

    static boolean supported(World world) {
        if (!(world instanceof WorldServer) || world.field_73011_w.getDimension() != 0 || !world.func_72912_H().func_76089_r()) {
            return false;
        }
        return FFDModernStructures.supported(world, FFDStructureTerrain.generator((WorldServer)world));
    }

    static boolean supported(World world, IChunkGenerator generator) {
        boolean standardGenerator;
        if (!(world instanceof WorldServer) || world.field_73011_w.getDimension() != 0 || !world.func_72912_H().func_76089_r() || generator == null) {
            return false;
        }
        WorldType type = world.func_175624_G();
        boolean standardWorldType = type == WorldType.field_77137_b || type == WorldType.field_77136_e || type == WorldType.field_77135_d || type == WorldType.field_151360_e || type == WorldType.field_180271_f || type == FFDWorldTypes.EXTENDED;
        boolean bl = standardGenerator = generator.getClass() == ChunkGeneratorOverworld.class || generator instanceof FFDWorldgenTerrain;
        if (standardWorldType && standardGenerator) {
            return true;
        }
        return "BIOMESOP".equals(type.func_77127_a()) && FFDStructureTerrain.supportsBiomesOPlenty(generator);
    }

    public static FFDStructureBeard prepareTerrain(World world, ChunkGeneratorOverworld generator, int chunkX, int chunkZ) {
        FFDStructureBeard.Builder builder;
        if (!FFDModernStructures.supported(world, (IChunkGenerator)generator)) {
            return FFDStructureBeard.EMPTY;
        }
        try (FFDHeightHooks.WorldgenHeightScope ignored2 = FFDHeightHooks.enterExtendedWorldgenHeight();){
            builder = new FFDStructureBeard.Builder(chunkX, chunkZ, FFDHeightHooks.minY(world), FFDHeightHooks.maxYExclusive(world));
        }
        FFDModernVillageGenerator villages = FFDStructureHooks.villages(generator);
        if (villages != null) {
            villages.func_186125_a(world, chunkX, chunkZ, null);
            villages.addTerrain(chunkX, chunkZ, builder);
        }
        if (FFDModernStructures.pillagerType() != null) {
            MapGenFFDPillagerOutpost outposts = OUTPOSTS.computeIfAbsent(world, ignored -> new MapGenFFDPillagerOutpost());
            outposts.func_186125_a(world, chunkX, chunkZ, null);
            outposts.addTerrain(chunkX, chunkZ, builder);
        }
        MapGenFFDAncientCity.addTerrain(world, chunkX, chunkZ, builder);
        MapGenFFDTrailRuins.addTerrain(world, chunkX, chunkZ, builder);
        return builder.build();
    }

    public static boolean isOutpost(String name) {
        return "Pillager_Outpost".equals(name) || "FFDPillagerOutpost".equals(name) || "farmers_future_delight:pillager_outpost".equals(name);
    }

    public static BlockPos locateOutpost(World world, BlockPos position, boolean unexplored) {
        if (!FFDModernStructures.supported(world) || FFDModernStructures.pillagerType() == null) {
            return null;
        }
        return OUTPOSTS.computeIfAbsent(world, ignored -> new MapGenFFDPillagerOutpost()).func_180706_b(world, position, unexplored);
    }

    public static boolean insideOutpost(World world, BlockPos position) {
        if (!FFDModernStructures.supported(world) || FFDModernStructures.pillagerType() == null) {
            return false;
        }
        MapGenFFDPillagerOutpost outposts = OUTPOSTS.computeIfAbsent(world, ignored -> new MapGenFFDPillagerOutpost());
        outposts.func_186125_a(world, position.func_177958_n() >> 4, position.func_177952_p() >> 4, null);
        return outposts.func_175795_b(position);
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onVillageGeneratorInit(InitMapGenEvent event) {
        if (FFDConfig.modernVillageGeneration && event.getType() == InitMapGenEvent.EventType.VILLAGE && event.getNewGen().getClass() == MapGenVillage.class && !Loader.isModLoaded((String)"villagenames")) {
            event.setNewGen((MapGenBase)new FFDModernVillageGenerator());
        }
    }

    @SubscribeEvent
    public static void onWorldLoad(WorldEvent.Load event) {
        FFDModernStructures.initializeWorld(event.getWorld());
    }

    @SubscribeEvent(priority=EventPriority.HIGHEST, receiveCanceled=true)
    public static void onCreateSpawnPosition(WorldEvent.CreateSpawnPosition event) {
        FFDModernStructures.initializeWorld(event.getWorld());
    }

    private static void initializeWorld(World world) {
        if (!(world instanceof WorldServer) || world.field_73011_w.getDimension() != 0 || !world.func_72912_H().func_76089_r()) {
            return;
        }
        IChunkGenerator generator = FFDStructureTerrain.generator((WorldServer)world);
        if (FFDStructureTerrain.supportsVillageTerrain(generator)) {
            FFDStructureHooks.installModernVillage(generator);
        }
        if (FFDModernStructures.supported(world, generator) && FFDModernStructures.pillagerType() != null) {
            OUTPOSTS.computeIfAbsent(world, ignored -> new MapGenFFDPillagerOutpost());
        }
    }

    public static void generate(World world, int chunkX, int chunkZ) {
        MapGenFFDTrailRuins.populate(world, chunkX, chunkZ);
        if (!FFDModernStructures.supported(world) || FFDModernStructures.pillagerType() == null) {
            return;
        }
        MapGenFFDPillagerOutpost generator = OUTPOSTS.computeIfAbsent(world, ignored -> new MapGenFFDPillagerOutpost());
        generator.func_186125_a(world, chunkX, chunkZ, null);
        generator.func_175794_a(world, new Random(world.func_72905_C() ^ (long)chunkX * 341873128712L ^ (long)chunkZ * 132897987541L ^ 0x9E11290L), new ChunkPos(chunkX, chunkZ));
    }

    static void defer(World world, FFDJigsawStructureStart start) {
        PENDING.computeIfAbsent(world, ignored -> new HashSet()).add(start);
        CHANGED.add(world);
    }

    @SubscribeEvent
    public static void onChunkLoad(ChunkEvent.Load event) {
        if (!event.getWorld().field_72995_K && PENDING.containsKey(event.getWorld())) {
            CHANGED.add(event.getWorld());
        }
    }

    @SubscribeEvent
    public static void onWorldTick(TickEvent.WorldTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.world instanceof WorldServer) || !CHANGED.remove(event.world)) {
            return;
        }
        Set<FFDJigsawStructureStart> pending = PENDING.get(event.world);
        if (pending == null) {
            return;
        }
        Iterator<FFDJigsawStructureStart> iterator = pending.iterator();
        while (iterator.hasNext()) {
            MapGenStructureData data;
            FFDJigsawStructureStart start = iterator.next();
            if (start.resume((WorldServer)event.world) && (data = (MapGenStructureData)event.world.getPerWorldStorage().func_75742_a(MapGenStructureData.class, start.storage())) != null) {
                data.func_143043_a(start.func_143021_a(start.func_143019_e(), start.func_143018_f()), start.func_143019_e(), start.func_143018_f());
                data.func_76185_a();
            }
            if (start.hasPending()) continue;
            iterator.remove();
        }
        if (pending.isEmpty()) {
            PENDING.remove(event.world);
        }
    }

    @SubscribeEvent
    public static void onPotentialSpawns(WorldEvent.PotentialSpawns event) {
        MapGenFFDPillagerOutpost outpost = OUTPOSTS.get(event.getWorld());
        List<Biome.SpawnListEntry> spawns = RaiderSpawnConfiguration.outpostSpawns(event.getType());
        if (outpost == null || spawns == null || !outpost.func_175796_a(event.getWorld(), event.getPos())) {
            return;
        }
        event.getList().clear();
        event.getList().addAll(spawns);
    }

    @SubscribeEvent
    public static void onWorldUnload(WorldEvent.Unload event) {
        OUTPOSTS.remove(event.getWorld());
        PENDING.remove(event.getWorld());
        CHANGED.remove(event.getWorld());
    }
}

