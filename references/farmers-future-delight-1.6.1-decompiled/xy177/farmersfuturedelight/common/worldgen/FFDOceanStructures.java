/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityList
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.tileentity.TileEntityChest
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.Rotation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.ChunkPos
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.gen.structure.MapGenStructureIO
 *  net.minecraft.world.gen.structure.StructureBoundingBox
 *  net.minecraft.world.storage.loot.LootTableList
 *  net.minecraft.world.storage.loot.functions.LootFunction$Serializer
 *  net.minecraft.world.storage.loot.functions.LootFunctionManager
 *  net.minecraftforge.common.BiomeDictionary
 *  net.minecraftforge.common.BiomeDictionary$Type
 *  net.minecraftforge.event.world.ChunkEvent$Load
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.common.gameevent.TickEvent$WorldTickEvent
 *  net.minecraftforge.fml.common.registry.EntityEntry
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.Map;
import java.util.Random;
import java.util.WeakHashMap;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.structure.MapGenStructureIO;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.storage.loot.LootTableList;
import net.minecraft.world.storage.loot.functions.LootFunction;
import net.minecraft.world.storage.loot.functions.LootFunctionManager;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.event.world.ChunkEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.registry.EntityEntry;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.FFDCompat;
import xy177.farmersfuturedelight.common.biome.BiomeModernOcean;
import xy177.farmersfuturedelight.common.registry.FFDEntities;
import xy177.farmersfuturedelight.common.worldgen.FFDBuriedTreasureMapFunction;
import xy177.farmersfuturedelight.common.worldgen.FFDEffectiveAquaticItemFunction;
import xy177.farmersfuturedelight.common.worldgen.FFDModernStructureItemFunction;
import xy177.farmersfuturedelight.common.worldgen.FFDModernStructures;
import xy177.farmersfuturedelight.common.worldgen.FFDOceanStructureLocator;
import xy177.farmersfuturedelight.common.worldgen.FFDSuspiciousStewLootFunction;
import xy177.farmersfuturedelight.common.worldgen.MapGenFFDBuriedTreasure;
import xy177.farmersfuturedelight.common.worldgen.MapGenFFDOceanRuin;
import xy177.farmersfuturedelight.common.worldgen.MapGenFFDShipwreck;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDOceanStructures
implements FFDOceanStructureLocator.Locator {
    public static final ResourceLocation SHIPWRECK_MAP_LOOT = FFDOceanStructures.loot("chests/shipwreck_map");
    public static final ResourceLocation SHIPWRECK_SUPPLY_LOOT = FFDOceanStructures.loot("chests/shipwreck_supply");
    public static final ResourceLocation SHIPWRECK_TREASURE_LOOT = FFDOceanStructures.loot("chests/shipwreck_treasure");
    public static final ResourceLocation OCEAN_RUIN_SMALL_LOOT = FFDOceanStructures.loot("chests/underwater_ruin_small");
    public static final ResourceLocation OCEAN_RUIN_BIG_LOOT = FFDOceanStructures.loot("chests/underwater_ruin_big");
    public static final ResourceLocation BURIED_TREASURE_LOOT = FFDOceanStructures.loot("chests/buried_treasure");
    private static final FFDOceanStructures INSTANCE = new FFDOceanStructures();
    private static final Map<World, Generators> GENERATORS = new WeakHashMap<World, Generators>();
    private static final Map<World, Boolean> LOADED_WORLDS = new WeakHashMap<World, Boolean>();
    private static boolean initialized;

    private FFDOceanStructures() {
    }

    public static synchronized void init() {
        if (initialized) {
            return;
        }
        initialized = true;
        FFDModernStructures.init();
        MapGenStructureIO.func_143034_b(MapGenFFDShipwreck.Start.class, (String)"FFDShipwreck");
        MapGenStructureIO.func_143031_a(MapGenFFDShipwreck.Piece.class, (String)"FFDShipwreckPiece");
        MapGenStructureIO.func_143034_b(MapGenFFDOceanRuin.Start.class, (String)"FFDOceanRuin");
        MapGenStructureIO.func_143031_a(MapGenFFDOceanRuin.Piece.class, (String)"FFDOceanRuinPiece");
        MapGenStructureIO.func_143034_b(MapGenFFDBuriedTreasure.Start.class, (String)"FFDBuriedTreasure");
        MapGenStructureIO.func_143031_a(MapGenFFDBuriedTreasure.Piece.class, (String)"FFDBuriedTreasurePiece");
        LootFunctionManager.func_186582_a((LootFunction.Serializer)new FFDBuriedTreasureMapFunction.Serializer());
        LootFunctionManager.func_186582_a((LootFunction.Serializer)new FFDEffectiveAquaticItemFunction.Serializer());
        LootFunctionManager.func_186582_a((LootFunction.Serializer)new FFDSuspiciousStewLootFunction.Serializer());
        LootFunctionManager.func_186582_a((LootFunction.Serializer)new FFDModernStructureItemFunction.Serializer());
        FFDOceanStructureLocator.setLocator(INSTANCE);
    }

    public static void generate(World world, int chunkX, int chunkZ) {
        if (world == null || world.field_72995_K || world.field_73011_w.getDimension() != 0 || !world.func_72912_H().func_76089_r()) {
            return;
        }
        Generators generators = FFDOceanStructures.generators(world);
        generators.prepare(world, chunkX, chunkZ);
        generators.generate(world, chunkX, chunkZ);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @SubscribeEvent
    public static void onChunkLoad(ChunkEvent.Load event) {
        World world = event.getWorld();
        if (!world.field_72995_K && world.field_73011_w.getDimension() == 0) {
            Map<World, Boolean> map = LOADED_WORLDS;
            synchronized (map) {
                LOADED_WORLDS.put(world, Boolean.TRUE);
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @SubscribeEvent
    public static void onWorldTick(TickEvent.WorldTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.world.field_72995_K) {
            return;
        }
        Map<World, Boolean> map = LOADED_WORLDS;
        synchronized (map) {
            if (LOADED_WORLDS.remove(event.world) == null) {
                return;
            }
        }
        if (event.world.func_72912_H().func_76089_r() && FFDCompat.shouldGenerateShipwreck()) {
            FFDOceanStructures.generators(event.world).shipwreck.resumePending(event.world);
        }
    }

    @Override
    @Nullable
    public BlockPos findDolphinTreasure(World world, BlockPos origin, int radius) {
        BlockPos result;
        Generators generators = FFDOceanStructures.generators(world);
        if (!FFDCompat.shouldGenerateShipwreck()) {
            return FFDOceanStructures.withOceanFloor(world, generators.ruin.findNearest(world, origin, false, radius));
        }
        boolean ruinFirst = world.field_73012_v.nextBoolean();
        BlockPos blockPos = result = ruinFirst ? generators.ruin.findNearest(world, origin, false, radius) : generators.shipwreck.findNearest(world, origin, false, radius);
        if (result == null) {
            result = ruinFirst ? generators.shipwreck.findNearest(world, origin, false, radius) : generators.ruin.findNearest(world, origin, false, radius);
        }
        return FFDOceanStructures.withOceanFloor(world, result);
    }

    @Override
    @Nullable
    public BlockPos findBuriedTreasure(World world, BlockPos origin, int radius) {
        return FFDOceanStructures.generators(world).buriedTreasure.findNearest(world, origin, false, radius);
    }

    static boolean isOcean(Biome biome) {
        return biome != null && BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.OCEAN);
    }

    static boolean isBeach(Biome biome) {
        return biome != null && BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.BEACH);
    }

    static boolean isWarmOcean(Biome biome) {
        if (biome instanceof BiomeModernOcean) {
            BiomeModernOcean.Type type = ((BiomeModernOcean)biome).getType();
            return type == BiomeModernOcean.Type.WARM || type == BiomeModernOcean.Type.LUKEWARM || type == BiomeModernOcean.Type.DEEP_LUKEWARM;
        }
        ResourceLocation id = biome == null ? null : biome.getRegistryName();
        String path = id == null ? "" : id.func_110623_a();
        return path.contains("warm") && !path.contains("cold") || biome != null && biome.func_185353_n() > 0.5f;
    }

    public static boolean isOceanLootTable(ResourceLocation table) {
        return SHIPWRECK_MAP_LOOT.equals((Object)table) || SHIPWRECK_SUPPLY_LOOT.equals((Object)table) || SHIPWRECK_TREASURE_LOOT.equals((Object)table) || OCEAN_RUIN_SMALL_LOOT.equals((Object)table) || OCEAN_RUIN_BIG_LOOT.equals((Object)table) || BURIED_TREASURE_LOOT.equals((Object)table);
    }

    static int oceanFloorY(World world, int x, int z) {
        if (!world.func_175668_a(new BlockPos(x, 0, z), false)) {
            return world.func_181545_F();
        }
        for (int y = FFDOceanStructures.maxY(world); y >= FFDOceanStructures.minY(world); --y) {
            if (!world.func_180495_p(new BlockPos(x, y, z)).func_185904_a().func_76220_a()) continue;
            return y;
        }
        return world.func_181545_F();
    }

    static int minY(World world) {
        return FFDHeightHooks.minY(world);
    }

    static int maxY(World world) {
        return FFDHeightHooks.maxYExclusive(world) - 1;
    }

    static void waterlogStructureBlocks(World world, StructureBoundingBox structureBounds, StructureBoundingBox generationBounds, boolean underwater) {
        if (!underwater || world == null || structureBounds == null || generationBounds == null) {
            return;
        }
        int minX = Math.max(structureBounds.field_78897_a, generationBounds.field_78897_a);
        int minY = Math.max(structureBounds.field_78895_b, generationBounds.field_78895_b);
        int minZ = Math.max(structureBounds.field_78896_c, generationBounds.field_78896_c);
        int maxX = Math.min(structureBounds.field_78893_d, generationBounds.field_78893_d);
        int maxY = Math.min(Math.min(structureBounds.field_78894_e, generationBounds.field_78894_e), world.func_181545_F() - 1);
        int maxZ = Math.min(structureBounds.field_78892_f, generationBounds.field_78892_f);
        if (minX > maxX || minY > maxY || minZ > maxZ) {
            return;
        }
        for (int x = minX; x <= maxX; ++x) {
            for (int y = minY; y <= maxY; ++y) {
                for (int z = minZ; z <= maxZ; ++z) {
                    IBlockState waterlogged;
                    BlockPos pos = new BlockPos(x, y, z);
                    IBlockState state = world.func_180495_p(pos);
                    if (WaterloggedBlockApi.isWaterlogged(state) || (waterlogged = WaterloggedBlockApi.withWaterlogged(state, true)) == null || waterlogged == state) continue;
                    world.func_180501_a(pos, waterlogged, 2);
                }
            }
        }
    }

    static BlockPos pivotOffset(Rotation rotation) {
        switch (rotation) {
            case CLOCKWISE_90: {
                return new BlockPos(19, 0, 11);
            }
            case CLOCKWISE_180: {
                return new BlockPos(8, 0, 30);
            }
            case COUNTERCLOCKWISE_90: {
                return new BlockPos(-11, 0, 19);
            }
        }
        return BlockPos.field_177992_a;
    }

    @Nullable
    static EntityLiving createDrowned(World world) {
        ResourceLocation id;
        if (!FFDEntities.isDrownedEnabled()) {
            return null;
        }
        Object object = id = FFDEntities.isLocalDrownedEnabled() ? FFDEntities.DROWNED_ID : null;
        if (id == null) {
            EntityEntry entry = FFDCompat.getExternalEntityEntry(FFDCompat.Feature.DROWNED, "drowned");
            id = entry == null ? null : entry.getRegistryName();
        }
        Entity entity = id == null ? null : EntityList.func_188429_b((ResourceLocation)id, (World)world);
        return entity instanceof EntityLiving ? (EntityLiving)entity : null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static void fillTreasureMapLoot(TileEntityChest chest, ResourceLocation table, BlockPos origin, long seed) {
        FFDBuriedTreasureMapFunction.begin(origin);
        try {
            chest.func_189404_a(table, seed);
            chest.func_184281_d(null);
        }
        finally {
            FFDBuriedTreasureMapFunction.end();
        }
    }

    private static ResourceLocation loot(String path) {
        return LootTableList.func_186375_a((ResourceLocation)new ResourceLocation("farmers_future_delight", path));
    }

    private static synchronized Generators generators(World world) {
        Generators generators = GENERATORS.get(world);
        if (generators == null) {
            generators = new Generators();
            GENERATORS.put(world, generators);
        }
        return generators;
    }

    @Nullable
    private static BlockPos withOceanFloor(World world, @Nullable BlockPos pos) {
        return pos == null ? null : new BlockPos(pos.func_177958_n(), FFDOceanStructures.oceanFloorY(world, pos.func_177958_n(), pos.func_177952_p()), pos.func_177952_p());
    }

    private static final class Generators {
        private final MapGenFFDShipwreck shipwreck = new MapGenFFDShipwreck();
        private final MapGenFFDOceanRuin ruin = new MapGenFFDOceanRuin();
        private final MapGenFFDBuriedTreasure buriedTreasure = new MapGenFFDBuriedTreasure();

        private Generators() {
        }

        private void prepare(World world, int chunkX, int chunkZ) {
            if (FFDCompat.shouldGenerateShipwreck()) {
                this.shipwreck.func_186125_a(world, chunkX, chunkZ, null);
            }
            this.ruin.func_186125_a(world, chunkX, chunkZ, null);
            this.buriedTreasure.func_186125_a(world, chunkX, chunkZ, null);
        }

        private void generate(World world, int chunkX, int chunkZ) {
            ChunkPos chunk = new ChunkPos(chunkX, chunkZ);
            if (FFDCompat.shouldGenerateShipwreck()) {
                this.shipwreck.func_175794_a(world, Generators.random(world, chunkX, chunkZ, 165745295L), chunk);
            }
            this.ruin.func_175794_a(world, Generators.random(world, chunkX, chunkZ, 14357621L), chunk);
            this.buriedTreasure.func_175794_a(world, Generators.random(world, chunkX, chunkZ, 10387320L), chunk);
        }

        private static Random random(World world, int chunkX, int chunkZ, long salt) {
            return new Random(world.func_72905_C() ^ (long)chunkX * 341873128712L ^ (long)chunkZ * 132897987541L ^ salt);
        }
    }
}

