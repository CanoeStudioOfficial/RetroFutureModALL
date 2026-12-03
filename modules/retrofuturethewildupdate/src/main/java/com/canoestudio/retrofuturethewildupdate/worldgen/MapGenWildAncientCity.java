package com.canoestudio.retrofuturethewildupdate.worldgen;

import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.WeakHashMap;

import javax.annotation.Nullable;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.canoestudio.retrofuturecore.api.worldgen.RFCStructureProvider;
import com.canoestudio.retrofuturecore.api.worldgen.RFCStructureRegistry;
import com.canoestudio.retrofuturecore.common.world.biome.RFCVerticalBiome;
import com.canoestudio.retrofuturecore.common.world.biome.RFCVerticalBiomeManager;
import com.canoestudio.retrofuturecore.common.worldgen.RFCJigsawStructureStart;
import com.canoestudio.retrofuturecore.common.worldgen.RFCStructureBeard;
import com.canoestudio.retrofuturecore.core.RFCHeightHooks;
import com.canoestudio.retrofuturecore.api.world.RFCDeepCavesSupport;
import com.canoestudio.retrofuturethewildupdate.Tags;
import com.canoestudio.retrofuturethewildupdate.WildBlocks;
import com.canoestudio.retrofuturethewildupdate.block.WildSculkShriekerBlock;
import com.canoestudio.retrofuturethewildupdate.common.vibration.WildSculkSpread;

import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.world.gen.structure.MapGenStructure;
import net.minecraft.world.gen.structure.StructureStart;

public final class MapGenWildAncientCity extends MapGenStructure {
    private static final Logger LOGGER =
            LogManager.getLogger("RetroFuture Ancient City");
    private static final String NAME = "WildAncientCity";
    private static final ResourceLocation START_POOL =
            new ResourceLocation(Tags.MOD_ID,
                    "ancient_city/city_center");
    private static final ResourceLocation ANCHOR =
            new ResourceLocation(Tags.MOD_ID, "city_anchor");
    private static final ResourceLocation SCULK_PATCH =
            new ResourceLocation("minecraft",
                    "sculk_patch_ancient_city");
    private static final int SPACING = 24;
    private static final int SEPARATION = 8;
    private static final int SALT = 20083232;
    private static final int ANCHOR_Y = -27;
    private static final int DEPTH = 7;
    private static final int MAX_DISTANCE = 116;
    private static final Map<World, Optional<MapGenWildAncientCity>>
            GENERATORS = new WeakHashMap<>();
    private static final RFCStructureProvider PROVIDER =
            new AncientCityProvider();
    private static boolean initialized;
    private boolean valid = true;

    private MapGenWildAncientCity() {
        this.range = 9;
    }

    public static synchronized void init() {
        if (!initialized) {
            initialized = true;
            RFCStructureRegistry.register(PROVIDER);
        }
    }

    public static boolean matches(String name) {
        return NAME.equals(name) || "Ancient_City".equals(name)
                || "ancient_city".equals(name)
                || "minecraft:ancient_city".equals(name)
                || (Tags.MOD_ID + ":ancient_city").equals(name);
    }

    @Nullable
    public static MapGenWildAncientCity forWorld(World world) {
        if (!(world instanceof WorldServer)
                || !(world.provider.getDimension() == 0
                        && RFCHeightHooks.isExtended(world)
                        || RFCDeepCavesSupport.isDeepCaves(world))
                || !world.getWorldInfo().isMapFeaturesEnabled()) {
            return null;
        }
        return GENERATORS.computeIfAbsent(world,
                ignored -> Optional.of(new MapGenWildAncientCity()))
                .orElse(null);
    }

    public static void populate(World world, int chunkX, int chunkZ) {
        MapGenWildAncientCity generator = forWorld(world);
        if (generator == null) {
            return;
        }
        generator.generate(world, chunkX, chunkZ, new ChunkPrimer());
        Random random = new Random(world.getSeed()
                ^ (long) chunkX * 341873128712L
                ^ (long) chunkZ * 132897987541L
                ^ 0x1327220L);
        generator.generateStructure(world, random,
                new ChunkPos(chunkX, chunkZ));
    }

    public static void addTerrain(World world, int chunkX, int chunkZ,
                                  RFCStructureBeard.Builder builder) {
        MapGenWildAncientCity generator = forWorld(world);
        if (generator != null) {
            generator.collectTerrain(world, chunkX, chunkZ, builder);
        }
    }

    private void collectTerrain(World world, int chunkX, int chunkZ,
                                RFCStructureBeard.Builder builder) {
        generate(world, chunkX, chunkZ, null);
        for (int nearbyX = chunkX - range;
             nearbyX <= chunkX + range; nearbyX++) {
            for (int nearbyZ = chunkZ - range;
                 nearbyZ <= chunkZ + range; nearbyZ++) {
                StructureStart start = structureMap.get(
                        ChunkPos.asLong(nearbyX, nearbyZ));
                if (start instanceof RFCJigsawStructureStart) {
                    ((RFCJigsawStructureStart) start)
                            .addTerrain(builder);
                }
            }
        }
    }

    @Nullable
    public static BlockPos locate(World world, BlockPos position,
                                  boolean unexplored) {
        MapGenWildAncientCity generator = forWorld(world);
        return generator == null ? null
                : generator.getNearestStructurePos(world, position,
                        unexplored);
    }

    public static boolean inside(World world, BlockPos position) {
        MapGenWildAncientCity generator = forWorld(world);
        if (generator == null) {
            return false;
        }
        generator.generate(world, position.getX() >> 4,
                position.getZ() >> 4, null);
        return generator.isInsideStructure(position);
    }

    public static void unload(World world) {
        if (!world.isRemote) {
            GENERATORS.remove(world);
        }
    }

    @Override
    public String getStructureName() {
        return NAME;
    }

    @Nullable
    @Override
    public BlockPos getNearestStructurePos(World world, BlockPos position,
                                           boolean findUnexplored) {
        if (!valid) {
            return null;
        }
        this.world = world;
        BlockPos found = findNearestStructurePosBySpacing(world, this,
                position, SPACING, SEPARATION, SALT, false, 100,
                findUnexplored);
        if (found == null) {
            return null;
        }
        int chunkX = found.getX() >> 4;
        int chunkZ = found.getZ() >> 4;
        generate(world, chunkX, chunkZ, null);
        StructureStart start = structureMap.get(
                ChunkPos.asLong(chunkX, chunkZ));
        return start != null && start.isSizeableStructure()
                ? anchor(world, chunkX, chunkZ) : null;
    }

    @Override
    protected boolean canSpawnStructureAtCoords(int chunkX, int chunkZ) {
        if (!valid || world == null || world.isRemote) {
            return false;
        }
        int regionX = Math.floorDiv(chunkX, SPACING);
        int regionZ = Math.floorDiv(chunkZ, SPACING);
        Random random = new Random(world.getSeed()
                + (long) regionX * 341873128712L
                + (long) regionZ * 132897987541L + SALT);
        if (chunkX != regionX * SPACING + random.nextInt(16)
                || chunkZ != regionZ * SPACING + random.nextInt(16)) {
            return false;
        }
        return RFCVerticalBiomeManager.isBiome(world,
                anchor(world, chunkX, chunkZ), RFCVerticalBiome.DEEP_DARK);
    }

    @Override
    protected StructureStart getStructureStart(int chunkX, int chunkZ) {
        try {
            return RFCJigsawStructureStart.ancientCity(
                    (WorldServer) world, rand, chunkX, chunkZ, START_POOL,
                    ANCHOR, DEPTH, NAME,
                    anchor(world, chunkX, chunkZ).getY(), MAX_DISTANCE);
        } catch (RuntimeException invalidTemplate) {
            valid = false;
            LOGGER.error("Cannot generate {} with template pool {}",
                    NAME, START_POOL, invalidTemplate);
            return new RFCJigsawStructureStart();
        }
    }

    public static BlockPos anchor(World world, int chunkX, int chunkZ) {
        return new BlockPos(chunkX << 4,
                ANCHOR_Y + (RFCDeepCavesSupport.isDeepCaves(world)
                        ? RFCDeepCavesSupport.OFFSET : 0),
                chunkZ << 4);
    }

    private static final class AncientCityProvider
            implements RFCStructureProvider {
        @Override
        public String id() {
            return "ancient_city";
        }

        @Override
        public boolean matches(String name) {
            return MapGenWildAncientCity.matches(name);
        }

        @Override
        public void addTerrain(World world, int chunkX, int chunkZ,
                               RFCStructureBeard.Builder builder) {
            MapGenWildAncientCity.addTerrain(world, chunkX, chunkZ, builder);
        }

        @Override
        public void populate(World world, int chunkX, int chunkZ) {
            MapGenWildAncientCity.populate(world, chunkX, chunkZ);
        }

        @Override
        public int terrainRadius() {
            return 14;
        }

        @Nullable
        @Override
        public BlockPos locate(World world, BlockPos origin,
                               boolean unexplored) {
            return MapGenWildAncientCity.locate(world, origin, unexplored);
        }

        @Override
        public boolean isInside(World world, BlockPos position) {
            return MapGenWildAncientCity.inside(world, position);
        }

        @Override
        public Collection<String> locateNames() {
            return Arrays.asList("Ancient_City", "ancient_city",
                    "minecraft:ancient_city");
        }

        @Override
        public boolean supportsJigsawFeature(ResourceLocation feature) {
            return SCULK_PATCH.equals(feature);
        }

        @Override
        public int jigsawFeatureRadius(ResourceLocation feature) {
            return 14;
        }

        @Override
        public boolean placeJigsawFeature(World world,
                                          ResourceLocation feature,
                                          BlockPos origin,
                                          Random random) {
            if (!SCULK_PATCH.equals(feature)
                    || !WildSculkSpread.generatePatch(world, origin,
                    random)) {
                return false;
            }
            if (random.nextFloat() < 0.5F
                    && hasSturdyTop(world, origin.down())) {
                world.setBlockState(origin,
                        WildBlocks.SCULK_CATALYST.getDefaultState(), 2);
            }
            int shriekers = random.nextInt(3) + 1;
            for (int index = 0; index < shriekers; index++) {
                BlockPos position = origin.add(random.nextInt(5) - 2,
                        random.nextInt(5) - 2,
                        random.nextInt(5) - 2);
                if (position.getY() < RFCHeightHooks.minY(world)
                        || position.getY() >= RFCHeightHooks
                        .maxYExclusive(world)
                        || !world.isAirBlock(position)
                        || !hasSturdyTop(world, position.down())) {
                    continue;
                }
                world.setBlockState(position,
                        WildBlocks.SCULK_SHRIEKER.getDefaultState()
                                .withProperty(
                                        WildSculkShriekerBlock.CAN_SUMMON,
                                        true), 2);
            }
            return true;
        }

        private static boolean hasSturdyTop(World world,
                                            BlockPos position) {
            return world.getBlockState(position).isSideSolid(world,
                    position, net.minecraft.util.EnumFacing.UP);
        }
    }
}
