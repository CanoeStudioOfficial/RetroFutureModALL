/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.ChunkPos
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.gen.structure.MapGenStructure
 *  net.minecraft.world.gen.structure.StructureStart
 *  net.minecraft.world.storage.loot.LootTableList
 *  net.minecraftforge.event.world.WorldEvent$Unload
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.WeakHashMap;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.gen.structure.MapGenStructure;
import net.minecraft.world.gen.structure.StructureStart;
import net.minecraft.world.storage.loot.LootTableList;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiome;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeManager;
import xy177.farmersfuturedelight.common.world.deep.DeepCaves;
import xy177.farmersfuturedelight.common.worldgen.FFDJigsawPlacement;
import xy177.farmersfuturedelight.common.worldgen.FFDJigsawStructureStart;
import xy177.farmersfuturedelight.common.worldgen.FFDStructureBeard;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class MapGenFFDAncientCity
extends MapGenStructure {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Ancient City");
    private static final String NAME = "FFDAncientCity";
    private static final ResourceLocation START_POOL = new ResourceLocation("farmers_future_delight", "ancient_city/city_center");
    private static final ResourceLocation ANCHOR = new ResourceLocation("farmers_future_delight", "city_anchor");
    private static final int SPACING = 24;
    private static final int SEPARATION = 8;
    private static final int SALT = 20083232;
    private static final int ANCHOR_Y = -27;
    private static final int DEPTH = 7;
    private static final int MAX_DISTANCE = 116;
    private static final Map<World, Optional<MapGenFFDAncientCity>> GENERATORS = new WeakHashMap<World, Optional<MapGenFFDAncientCity>>();
    private boolean valid = true;

    private MapGenFFDAncientCity() {
        this.field_75040_a = 9;
    }

    static void init() {
        LootTableList.func_186375_a((ResourceLocation)new ResourceLocation("farmers_future_delight", "chests/ancient_city"));
        LootTableList.func_186375_a((ResourceLocation)new ResourceLocation("farmers_future_delight", "chests/ancient_city_ice_box"));
    }

    public static boolean matches(String name) {
        return NAME.equals(name) || "Ancient_City".equals(name) || "ancient_city".equals(name) || "minecraft:ancient_city".equals(name) || "farmers_future_delight:ancient_city".equals(name);
    }

    @Nullable
    private static MapGenFFDAncientCity generator(World world) {
        if (!(world instanceof WorldServer && world.func_72912_H().func_76089_r() && (world.field_73011_w.getDimension() == 0 && FFDHeightHooks.isExtended(world) || DeepCaves.isDeepCaves(world)))) {
            return null;
        }
        return GENERATORS.computeIfAbsent(world, level -> FFDJigsawPlacement.hasPool((WorldServer)level, START_POOL) ? Optional.of(new MapGenFFDAncientCity()) : Optional.empty()).orElse(null);
    }

    public static void populate(World world, int chunkX, int chunkZ) {
        MapGenFFDAncientCity generator = MapGenFFDAncientCity.generator(world);
        if (generator == null) {
            return;
        }
        generator.func_186125_a(world, chunkX, chunkZ, null);
        generator.func_175794_a(world, new Random(world.func_72905_C() ^ (long)chunkX * 341873128712L ^ (long)chunkZ * 132897987541L ^ 0x1327220L), new ChunkPos(chunkX, chunkZ));
    }

    static void addTerrain(World world, int chunkX, int chunkZ, FFDStructureBeard.Builder builder) {
        MapGenFFDAncientCity generator = MapGenFFDAncientCity.generator(world);
        if (generator != null) {
            generator.collectTerrain(world, chunkX, chunkZ, builder);
        }
    }

    public static FFDStructureBeard deepCavesTerrain(World world, int chunkX, int chunkZ) {
        MapGenFFDAncientCity generator = MapGenFFDAncientCity.generator(world);
        if (generator == null) {
            return FFDStructureBeard.EMPTY;
        }
        FFDStructureBeard.Builder builder = new FFDStructureBeard.Builder(chunkX, chunkZ, 0, 126);
        generator.collectTerrain(world, chunkX, chunkZ, builder);
        return builder.build();
    }

    private void collectTerrain(World world, int chunkX, int chunkZ, FFDStructureBeard.Builder builder) {
        this.func_186125_a(world, chunkX, chunkZ, null);
        for (int nearbyX = chunkX - this.field_75040_a; nearbyX <= chunkX + this.field_75040_a; ++nearbyX) {
            for (int nearbyZ = chunkZ - this.field_75040_a; nearbyZ <= chunkZ + this.field_75040_a; ++nearbyZ) {
                StructureStart start = (StructureStart)this.field_75053_d.get(ChunkPos.func_77272_a((int)nearbyX, (int)nearbyZ));
                if (!(start instanceof FFDJigsawStructureStart)) continue;
                ((FFDJigsawStructureStart)start).addTerrain(builder, true);
            }
        }
    }

    @Nullable
    public static BlockPos locate(World world, BlockPos position, boolean unexplored) {
        MapGenFFDAncientCity generator = MapGenFFDAncientCity.generator(world);
        return generator == null ? null : generator.func_180706_b(world, position, unexplored);
    }

    public static boolean inside(World world, BlockPos position) {
        MapGenFFDAncientCity generator = MapGenFFDAncientCity.generator(world);
        if (generator == null) {
            return false;
        }
        generator.func_186125_a(world, position.func_177958_n() >> 4, position.func_177952_p() >> 4, null);
        return generator.func_175795_b(position);
    }

    @SubscribeEvent
    public static void unload(WorldEvent.Unload event) {
        if (!event.getWorld().field_72995_K) {
            GENERATORS.remove(event.getWorld());
        }
    }

    public String func_143025_a() {
        return NAME;
    }

    @Nullable
    public BlockPos func_180706_b(World world, BlockPos position, boolean unexplored) {
        if (!this.valid) {
            return null;
        }
        this.field_75039_c = world;
        BlockPos found = MapGenFFDAncientCity.func_191069_a((World)world, (MapGenStructure)this, (BlockPos)position, (int)24, (int)8, (int)20083232, (boolean)false, (int)100, (boolean)unexplored);
        if (found == null) {
            return null;
        }
        int chunkX = found.func_177958_n() >> 4;
        int chunkZ = found.func_177952_p() >> 4;
        this.func_186125_a(world, chunkX, chunkZ, null);
        StructureStart start = (StructureStart)this.field_75053_d.get(ChunkPos.func_77272_a((int)chunkX, (int)chunkZ));
        return start != null && start.func_75069_d() ? MapGenFFDAncientCity.anchor(world, chunkX, chunkZ) : null;
    }

    protected boolean func_75047_a(int chunkX, int chunkZ) {
        if (!this.valid) {
            return false;
        }
        int regionX = Math.floorDiv(chunkX, 24);
        int regionZ = Math.floorDiv(chunkZ, 24);
        Random placement = new Random(this.field_75039_c.func_72905_C() + (long)regionX * 341873128712L + (long)regionZ * 132897987541L + 20083232L);
        return chunkX == regionX * 24 + placement.nextInt(16) && chunkZ == regionZ * 24 + placement.nextInt(16) && FFDVerticalBiomeManager.isBiome(this.field_75039_c, MapGenFFDAncientCity.anchor(this.field_75039_c, chunkX, chunkZ), FFDVerticalBiome.DEEP_DARK);
    }

    protected StructureStart func_75049_b(int chunkX, int chunkZ) {
        try {
            return new FFDJigsawStructureStart((WorldServer)this.field_75039_c, this.field_75038_b, chunkX, chunkZ, START_POOL, ANCHOR, 7, NAME, MapGenFFDAncientCity.anchor(this.field_75039_c, chunkX, chunkZ).func_177956_o(), 116);
        }
        catch (IllegalArgumentException invalidTemplate) {
            this.valid = false;
            LOGGER.error("Cannot generate {} with template pool {}", (Object)NAME, (Object)START_POOL, (Object)invalidTemplate);
            return new FFDJigsawStructureStart();
        }
    }

    private static BlockPos anchor(World world, int chunkX, int chunkZ) {
        int height = -27 + (DeepCaves.isDeepCaves(world) ? 64 : 0);
        return new BlockPos(chunkX << 4, height, chunkZ << 4);
    }
}

