/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.EnumCreatureType
 *  net.minecraft.init.Biomes
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.biome.Biome$SpawnListEntry
 *  net.minecraftforge.common.BiomeManager$BiomeEntry
 *  net.minecraftforge.event.world.WorldEvent$Unload
 *  net.minecraftforge.fml.common.Loader
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.Event
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.common.world.nether;

import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.WeakHashMap;
import java.util.function.Function;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.init.Biomes;
import net.minecraft.init.Blocks;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeManager;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xy177.farmersfuturedelight.common.FFDCompat;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.registry.FFDBiomes;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiome;
import xy177.farmersfuturedelight.common.world.nether.NetherBiomeSource;
import xy177.farmersfuturedelight.common.world.nether.NetherDecoration;
import xy177.farmersfuturedelight.common.world.nether.NetherFossils;
import xy177.farmersfuturedelight.common.world.nether.NetherSpawns;
import xy177.farmersfuturedelight.common.worldgen.FFDNetherStructures;
import xy177.farmersfuturedelight.common.worldgen.MapGenFFDRuinedPortal;
import xy177.farmersfuturedelight.common.worldgen.NetherForestWorldgenEvents;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class NetherApiCompat {
    private static final String REGISTRY_EVENT = "git.jbredwards.nether_api.api.event.NetherAPIRegistryEvent$Nether";
    private static final String PROVIDER = "git.jbredwards.nether_api.mod.common.world.WorldProviderNether";
    private static final int BIOME_WEIGHT = 4;
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Nether API Compatibility");
    private static final Map<World, NetherBiomeSource> SOURCES = new WeakHashMap<World, NetherBiomeSource>();
    private static final Map<World, NetherDecoration> DECORATIONS = new WeakHashMap<World, NetherDecoration>();
    private static final Map<World, NetherFossils> FOSSILS = new WeakHashMap<World, NetherFossils>();

    private NetherApiCompat() {
    }

    public static boolean isWorld(World world) {
        if (world == null || world.field_73011_w.getDimension() != -1 || !Loader.isModLoaded((String)"nether_api")) {
            return false;
        }
        for (Class<?> type = world.field_73011_w.getClass(); type != null; type = type.getSuperclass()) {
            if (!PROVIDER.equals(type.getName())) continue;
            return true;
        }
        return false;
    }

    public static BlockPos locateStructure(BlockPos original, World world, String name, BlockPos position, boolean unexplored) {
        if (original != null) {
            return original;
        }
        if (MapGenFFDRuinedPortal.matches(name)) {
            return MapGenFFDRuinedPortal.locate(world, position, unexplored);
        }
        if (FFDNetherStructures.isBastion(name) && !"FFDBastionRemnant".equals(name)) {
            return FFDNetherStructures.locate(world, position, unexplored);
        }
        return null;
    }

    public static boolean isInsideStructure(boolean original, World world, String name, BlockPos position) {
        if (original) {
            return true;
        }
        if (MapGenFFDRuinedPortal.matches(name)) {
            return MapGenFFDRuinedPortal.inside(world, position);
        }
        return FFDNetherStructures.isBastion(name) && !"FFDBastionRemnant".equals(name) && FFDNetherStructures.inside(world, position);
    }

    public static void decorate(World world, Random random, int chunkX, int chunkZ) {
        NetherForestWorldgenEvents.decorateNetherApiForests(world, random, chunkX, chunkZ);
        if (FFDConfig.modernNetherGenerationMode != FFDConfig.FeatureMode.DISABLED) {
            NetherBiomeSource source = SOURCES.computeIfAbsent(world, NetherBiomeSource::new);
            DECORATIONS.computeIfAbsent(world, ignored -> new NetherDecoration(world, source, true)).generate(chunkX, chunkZ);
            if (world.func_72912_H().func_76089_r()) {
                FOSSILS.computeIfAbsent(world, ignored -> new NetherFossils(world.func_72905_C(), source)).populate(world, chunkX, chunkZ);
            }
        }
        MapGenFFDRuinedPortal.generate(world, chunkX, chunkZ);
    }

    @SubscribeEvent
    public static void unload(WorldEvent.Unload event) {
        SOURCES.remove(event.getWorld());
        DECORATIONS.remove(event.getWorld());
        FOSSILS.remove(event.getWorld());
    }

    public static FFDVerticalBiome verticalBiome(World world, BlockPos position) {
        return NetherApiCompat.verticalBiome(world.func_180494_b(position));
    }

    static FFDVerticalBiome ownedBiome(Biome biome) {
        if (biome == Biomes.field_76778_j) {
            return FFDVerticalBiome.NETHER_WASTES;
        }
        if (biome == FFDBiomes.CRIMSON_FOREST) {
            return FFDVerticalBiome.CRIMSON_FOREST;
        }
        if (biome == FFDBiomes.WARPED_FOREST) {
            return FFDVerticalBiome.WARPED_FOREST;
        }
        if (biome == FFDBiomes.SOUL_SAND_VALLEY) {
            return FFDVerticalBiome.SOUL_SAND_VALLEY;
        }
        if (biome == FFDBiomes.BASALT_DELTAS) {
            return FFDVerticalBiome.BASALT_DELTAS;
        }
        return FFDVerticalBiome.NONE;
    }

    public static List<Biome.SpawnListEntry> getBiomeSpawns(Biome biome, EnumCreatureType type) {
        List original = biome.func_76747_a(type);
        FFDVerticalBiome target = NetherApiCompat.ownedBiome(biome);
        if (target == FFDVerticalBiome.NONE || target == FFDVerticalBiome.NETHER_WASTES && FFDConfig.modernNetherGenerationMode == FFDConfig.FeatureMode.DISABLED) {
            return original;
        }
        return NetherSpawns.withModernSpawns(target, type, original);
    }

    public static FFDVerticalBiome verticalBiome(Biome biome) {
        if (biome == Biomes.field_76778_j) {
            return FFDVerticalBiome.NETHER_WASTES;
        }
        ResourceLocation name = biome.getRegistryName();
        if (name == null) {
            return FFDVerticalBiome.NONE;
        }
        switch (name.func_110623_a()) {
            case "nether_wastes": {
                return FFDVerticalBiome.NETHER_WASTES;
            }
            case "crimson_forest": {
                return FFDVerticalBiome.CRIMSON_FOREST;
            }
            case "warped_forest": {
                return FFDVerticalBiome.WARPED_FOREST;
            }
            case "soul_sand_valley": {
                return FFDVerticalBiome.SOUL_SAND_VALLEY;
            }
            case "basalt_deltas": {
                return FFDVerticalBiome.BASALT_DELTAS;
            }
        }
        return FFDVerticalBiome.NONE;
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void registerNetherContent(Event event) {
        if (!REGISTRY_EVENT.equals(event.getClass().getName())) {
            return;
        }
        try {
            Object registry = event.getClass().getField("registry").get(event);
            Method registerBiome = registry.getClass().getMethod("registerBiome", Biome.class, Integer.TYPE);
            List entries = (List)registry.getClass().getMethod("getBiomeEntries", new Class[0]).invoke(registry, new Object[0]);
            if (FFDCompat.shouldGenerateNetherForest(false)) {
                NetherApiCompat.addBiome(registry, registerBiome, entries, FFDBiomes.CRIMSON_FOREST, FFDVerticalBiome.CRIMSON_FOREST);
            }
            if (FFDCompat.shouldGenerateNetherForest(true)) {
                NetherApiCompat.addBiome(registry, registerBiome, entries, FFDBiomes.WARPED_FOREST, FFDVerticalBiome.WARPED_FOREST);
            }
            if (FFDConfig.modernNetherGenerationMode != FFDConfig.FeatureMode.DISABLED) {
                FFDBiomes.SOUL_SAND_VALLEY.field_76752_A = NetherApiCompat.surface(FFDBlocks.SOUL_SOIL, Blocks.field_150425_aM);
                FFDBiomes.SOUL_SAND_VALLEY.field_76753_B = Blocks.field_150425_aM.func_176223_P();
                FFDBiomes.BASALT_DELTAS.field_76752_A = NetherApiCompat.surface((Block)FFDBlocks.BASALT, Blocks.field_150424_aL);
                FFDBiomes.BASALT_DELTAS.field_76753_B = NetherApiCompat.surface(FFDBlocks.BLACKSTONE, Blocks.field_150424_aL);
                NetherApiCompat.addBiome(registry, registerBiome, entries, FFDBiomes.SOUL_SAND_VALLEY, FFDVerticalBiome.SOUL_SAND_VALLEY);
                NetherApiCompat.addBiome(registry, registerBiome, entries, FFDBiomes.BASALT_DELTAS, FFDVerticalBiome.BASALT_DELTAS);
            }
            if (FFDNetherStructures.bastionsEnabled()) {
                Method registerStructure = registry.getClass().getMethod("registerStructure", String.class, Function.class);
                registerStructure.invoke(registry, "FFDBastionRemnant", ignored -> FFDNetherStructures.bastion());
            }
        }
        catch (ReflectiveOperationException exception) {
            LOGGER.warn("Could not register FFD content with Nether API", (Throwable)exception);
        }
    }

    private static void addBiome(Object registry, Method method, List<?> entries, Biome biome, FFDVerticalBiome kind) throws ReflectiveOperationException {
        if (ForgeRegistries.BIOMES.getValue(biome.getRegistryName()) != biome) {
            return;
        }
        for (Object entry : entries) {
            if (NetherApiCompat.verticalBiome(((BiomeManager.BiomeEntry)entry).biome) != kind) continue;
            return;
        }
        method.invoke(registry, biome, 4);
    }

    private static IBlockState surface(Block requested, Block fallback) {
        IBlockState state = FFDItems.effectiveBlockState(requested);
        return state == null ? fallback.func_176223_P() : state;
    }
}

