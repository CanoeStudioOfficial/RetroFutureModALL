/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.init.Biomes
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.ChunkPos
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.gen.structure.MapGenStructure
 *  net.minecraft.world.gen.structure.StructureBoundingBox
 *  net.minecraft.world.gen.structure.StructureComponent
 *  net.minecraft.world.gen.structure.StructureStart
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
import java.util.function.IntBinaryOperator;
import javax.annotation.Nullable;
import net.minecraft.init.Biomes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.structure.MapGenStructure;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureStart;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.worldgen.FFDJigsawPlacement;
import xy177.farmersfuturedelight.common.worldgen.FFDJigsawStructureStart;
import xy177.farmersfuturedelight.common.worldgen.FFDStructureBeard;
import xy177.farmersfuturedelight.common.worldgen.FFDStructureTerrain;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class MapGenFFDTrailRuins
extends MapGenStructure {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Trail Ruins");
    private static final String NAME = "FFDTrailRuins";
    private static final ResourceLocation START_POOL = new ResourceLocation("minecraft:trail_ruins/tower");
    private static final int SPACING = 34;
    private static final int SEPARATION = 8;
    private static final int SALT = 83469867;
    private static final int DEPTH = 7;
    private static final int START_Y_OFFSET = -15;
    private static final Map<World, Optional<MapGenFFDTrailRuins>> GENERATORS = new WeakHashMap<World, Optional<MapGenFFDTrailRuins>>();
    private boolean valid = true;

    private MapGenFFDTrailRuins() {
        this.field_75040_a = 7;
    }

    static boolean matches(String name) {
        return NAME.equals(name) || "Trail_Ruins".equals(name) || "trail_ruins".equals(name) || "minecraft:trail_ruins".equals(name) || "farmers_future_delight:trail_ruins".equals(name);
    }

    @Nullable
    private static MapGenFFDTrailRuins generator(World world) {
        if (!(world instanceof WorldServer) || world.field_73011_w.getDimension() != 0 || !FFDHeightHooks.isExtended(world) && !FFDConfig.legacyTrailRuinsGeneration || !world.func_72912_H().func_76089_r() || FFDStructureTerrain.isSampling()) {
            return null;
        }
        return GENERATORS.computeIfAbsent(world, level -> {
            WorldServer server = (WorldServer)level;
            if (!FFDJigsawPlacement.hasPool(server, START_POOL) || FFDStructureTerrain.heights(server) == null) {
                return Optional.empty();
            }
            return Optional.of(new MapGenFFDTrailRuins());
        }).orElse(null);
    }

    static void populate(World world, int chunkX, int chunkZ) {
        MapGenFFDTrailRuins generator = MapGenFFDTrailRuins.generator(world);
        if (generator == null || !generator.valid) {
            return;
        }
        generator.func_186125_a(world, chunkX, chunkZ, null);
        generator.func_175794_a(world, new Random(world.func_72905_C() ^ (long)chunkX * 341873128712L ^ (long)chunkZ * 132897987541L ^ 0x4F9A62BL), new ChunkPos(chunkX, chunkZ));
    }

    static void addTerrain(World world, int chunkX, int chunkZ, FFDStructureBeard.Builder builder) {
        MapGenFFDTrailRuins generator = MapGenFFDTrailRuins.generator(world);
        if (generator == null || !generator.valid) {
            return;
        }
        generator.func_186125_a(world, chunkX, chunkZ, null);
        for (int nearbyX = chunkX - generator.field_75040_a; nearbyX <= chunkX + generator.field_75040_a; ++nearbyX) {
            for (int nearbyZ = chunkZ - generator.field_75040_a; nearbyZ <= chunkZ + generator.field_75040_a; ++nearbyZ) {
                StructureStart start = (StructureStart)generator.field_75053_d.get(ChunkPos.func_77272_a((int)nearbyX, (int)nearbyZ));
                if (!(start instanceof FFDJigsawStructureStart)) continue;
                ((FFDJigsawStructureStart)start).addTerrain(builder, FFDStructureBeard.Adjustment.BURY);
            }
        }
    }

    @Nullable
    static BlockPos locate(World world, BlockPos position, boolean unexplored) {
        MapGenFFDTrailRuins generator = MapGenFFDTrailRuins.generator(world);
        return generator == null ? null : generator.func_180706_b(world, position, unexplored);
    }

    static boolean inside(World world, BlockPos position) {
        MapGenFFDTrailRuins generator = MapGenFFDTrailRuins.generator(world);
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
        BlockPos found = MapGenFFDTrailRuins.func_191069_a((World)world, (MapGenStructure)this, (BlockPos)position, (int)34, (int)8, (int)83469867, (boolean)false, (int)100, (boolean)unexplored);
        if (found == null) {
            return null;
        }
        int chunkX = found.func_177958_n() >> 4;
        int chunkZ = found.func_177952_p() >> 4;
        this.func_186125_a(world, chunkX, chunkZ, null);
        StructureStart start = (StructureStart)this.field_75053_d.get(ChunkPos.func_77272_a((int)chunkX, (int)chunkZ));
        if (start == null || !start.func_75069_d()) {
            return null;
        }
        StructureBoundingBox root = ((StructureComponent)start.func_186161_c().get(0)).func_74874_b();
        return new BlockPos(root.field_78897_a + (root.field_78893_d - root.field_78897_a) / 2, root.field_78895_b, root.field_78896_c + (root.field_78892_f - root.field_78896_c) / 2);
    }

    protected boolean func_75047_a(int chunkX, int chunkZ) {
        if (!this.valid) {
            return false;
        }
        int regionX = Math.floorDiv(chunkX, 34);
        int regionZ = Math.floorDiv(chunkZ, 34);
        Random placement = new Random(this.field_75039_c.func_72905_C() + (long)regionX * 341873128712L + (long)regionZ * 132897987541L + 83469867L);
        if (chunkX != regionX * 34 + placement.nextInt(26) || chunkZ != regionZ * 34 + placement.nextInt(26)) {
            return false;
        }
        Biome biome = this.field_75039_c.func_72959_q().func_180631_a(new BlockPos((chunkX << 4) + 8, 0, (chunkZ << 4) + 8));
        return biome == Biomes.field_76768_g || biome == Biomes.field_76784_u || biome == Biomes.field_150590_f || biome == Biomes.field_150584_S || biome == Biomes.field_150579_T || biome == Biomes.field_185431_ac || biome == Biomes.field_150578_U || biome == Biomes.field_150581_V || biome == Biomes.field_185432_ad || biome == Biomes.field_185433_ae || biome == Biomes.field_185448_Z || biome == Biomes.field_185429_aa || biome == Biomes.field_76782_w || biome == Biomes.field_76792_x;
    }

    protected StructureStart func_75049_b(int chunkX, int chunkZ) {
        try {
            WorldServer server = (WorldServer)this.field_75039_c;
            IntBinaryOperator heights = FFDStructureTerrain.heights(server);
            if (heights == null) {
                return new FFDJigsawStructureStart();
            }
            return new FFDJigsawStructureStart(server, this.field_75038_b, chunkX, chunkZ, START_POOL, 7, NAME, (blockX, blockZ) -> heights.applyAsInt(blockX, blockZ) + -15 + 1, false, false);
        }
        catch (IllegalArgumentException invalidTemplate) {
            this.valid = false;
            LOGGER.error("Cannot generate {} with template pool {}", (Object)NAME, (Object)START_POOL, (Object)invalidTemplate);
            return new FFDJigsawStructureStart();
        }
    }
}

