package com.canoestudio.retrofuturecore.common.worldgen;

import java.util.Random;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.HashSet;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.gen.structure.MapGenNetherBridge;
import net.minecraft.world.gen.structure.MapGenStructure;
import net.minecraft.world.gen.structure.StructureStart;
import net.minecraft.world.storage.loot.LootTableList;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.common.RFCConfig;
import com.canoestudio.retrofuturecore.common.registry.RFCBlocks;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;
import com.canoestudio.retrofuturecore.common.world.biome.RFCVerticalBiome;
import com.canoestudio.retrofuturecore.common.world.nether.NetherGeneration;

@Mod.EventBusSubscriber(modid = com.canoestudio.retrofuturecore.api.netherupdate
        .NetherUpdateContentSupport.MODID)
public final class RFCNetherStructures {
    private static final int SPACING = 27;
    private static final int SEPARATION = 4;
    private static final int SALT = 30084232;
    private static final Map<World, Bastion> BASTIONS = new WeakHashMap<>();
    private static final Set<ResourceLocation> LOOT_TABLES = new HashSet<>();

    private RFCNetherStructures() {
    }

    public static void init() {
        for (String name : new String[] {"bastion_bridge", "bastion_hoglin_stable", "bastion_other", "bastion_treasure", "ruined_portal"}) {
            LOOT_TABLES.add(LootTableList.register(new ResourceLocation(
                    com.canoestudio.retrofuturecore.api.netherupdate
                            .NetherUpdateContentSupport.MODID,
                    "chests/" + name)));
        }
    }

    public static boolean isLootTable(ResourceLocation id) { return LOOT_TABLES.contains(id); }

    private static boolean bastionsEnabled() {
        return RFCConfig.bastionRemnantMode != RFCConfig.FeatureMode.DISABLED
                && RFCItems.effectiveBlockState(RFCBlocks.BLACKSTONE) != null
                && RFCItems.effectiveBlockState(RFCBlocks.BASALT) != null;
    }

    public static boolean generatesBastions(World world) {
        return world instanceof WorldServer && NetherGeneration.isModern(world) && bastionsEnabled()
                && world.getWorldInfo().isMapFeaturesEnabled();
    }

    private static boolean candidate(World world, int chunkX, int chunkZ) {
        int regionX = Math.floorDiv(chunkX, SPACING);
        int regionZ = Math.floorDiv(chunkZ, SPACING);
        Random random = new Random((long) regionX * 341873128712L + (long) regionZ * 132897987541L + world.getSeed() + SALT);
        return regionX * SPACING + random.nextInt(SPACING - SEPARATION) == chunkX
                && regionZ * SPACING + random.nextInt(SPACING - SEPARATION) == chunkZ;
    }

    private static int firstChoice(World world, int chunkX, int chunkZ) {
        Random random = new Random(world.getSeed());
        long first = random.nextLong();
        long second = random.nextLong();
        random.setSeed((long) chunkX * first ^ (long) chunkZ * second ^ world.getSeed());
        return random.nextInt(5);
    }

    private static boolean bastionBiome(World world, int chunkX, int chunkZ) {
        return NetherGeneration.source(world).get(chunkX * 16 + 8, 33, chunkZ * 16 + 8) != RFCVerticalBiome.BASALT_DELTAS;
    }

    public static MapGenNetherBridge fortress() { return new Fortress(); }

    public static void prepare(World world, int chunkX, int chunkZ) {
        if (bastionsEnabled()) BASTIONS.computeIfAbsent(world, ignored -> new Bastion()).generate(world, chunkX, chunkZ, null);
    }

    public static void populate(World world, int chunkX, int chunkZ, Random random) {
        if (bastionsEnabled()) BASTIONS.computeIfAbsent(world, ignored -> new Bastion())
                .generateStructure(world, random, new ChunkPos(chunkX, chunkZ));
    }

    public static boolean isBastion(String name) {
        return "Bastion_Remnant".equals(name) || "RFCBastionRemnant".equals(name)
                || "bastion_remnant".equals(name) || "retrofuturecore:bastion_remnant".equals(name);
    }

    @Nullable public static BlockPos locate(World world, BlockPos pos, boolean unexplored) {
        if (!generatesBastions(world)) return null;
        return BASTIONS.computeIfAbsent(world, ignored -> new Bastion()).getNearestStructurePos(world, pos, unexplored);
    }

    public static boolean inside(World world, BlockPos pos) {
        if (!generatesBastions(world)) return false;
        Bastion bastion = BASTIONS.computeIfAbsent(world, ignored -> new Bastion());
        bastion.generate(world, pos.getX() >> 4, pos.getZ() >> 4, null);
        return bastion.isInsideStructure(pos);
    }

    @SubscribeEvent public static void unload(WorldEvent.Unload event) { BASTIONS.remove(event.getWorld()); }

    private static final class Fortress extends MapGenNetherBridge {
        @Override protected boolean canSpawnStructureAtCoords(int chunkX, int chunkZ) {
            return candidate(world, chunkX, chunkZ) && (!bastionsEnabled() || firstChoice(world, chunkX, chunkZ) < 2
                    || !bastionBiome(world, chunkX, chunkZ));
        }

        @Override public BlockPos getNearestStructurePos(World level, BlockPos pos, boolean unexplored) {
            world = level;
            return findNearestStructurePosBySpacing(level, this, pos, SPACING, SEPARATION, SALT, false, 100, unexplored);
        }
    }

    private static final class Bastion extends MapGenStructure {
        @Override public String getStructureName() { return "RFCBastionRemnant"; }
        @Override protected boolean canSpawnStructureAtCoords(int chunkX, int chunkZ) {
            return candidate(world, chunkX, chunkZ) && firstChoice(world, chunkX, chunkZ) >= 2 && bastionBiome(world, chunkX, chunkZ);
        }
        @Override protected StructureStart getStructureStart(int chunkX, int chunkZ) {
            return new RFCJigsawStructureStart((WorldServer) world, rand, chunkX, chunkZ,
                    new ResourceLocation(com.canoestudio.retrofuturecore.api.netherupdate
                            .NetherUpdateContentSupport.MODID, "bastion/starts"),
                    6, getStructureName(), 33, 80);
        }
        @Override public BlockPos getNearestStructurePos(World level, BlockPos pos, boolean unexplored) {
            world = level;
            return findNearestStructurePosBySpacing(level, this, pos, SPACING, SEPARATION, SALT, false, 100, unexplored);
        }
    }
}
