/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.ChunkPos
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.WorldType
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.biome.BiomeDecorator
 *  net.minecraft.world.biome.BiomeHills
 *  net.minecraft.world.biome.BiomeProvider
 *  net.minecraft.world.gen.MapGenBase
 *  net.minecraft.world.gen.NoiseGeneratorPerlin
 *  net.minecraft.world.gen.feature.WorldGenerator
 *  net.minecraft.world.gen.layer.GenLayer
 *  net.minecraft.world.gen.layer.IntCache
 *  net.minecraftforge.common.DimensionManager
 *  net.minecraftforge.event.terraingen.DecorateBiomeEvent$Decorate
 *  net.minecraftforge.event.terraingen.DecorateBiomeEvent$Decorate$EventType
 *  net.minecraftforge.event.terraingen.InitMapGenEvent
 *  net.minecraftforge.event.terraingen.InitMapGenEvent$EventType
 *  net.minecraftforge.event.terraingen.OreGenEvent$GenerateMinable
 *  net.minecraftforge.event.terraingen.OreGenEvent$GenerateMinable$EventType
 *  net.minecraftforge.event.terraingen.PopulateChunkEvent$Populate
 *  net.minecraftforge.event.terraingen.PopulateChunkEvent$Populate$EventType
 *  net.minecraftforge.event.terraingen.WorldTypeEvent$InitBiomeGens
 *  net.minecraftforge.event.world.WorldEvent$CreateSpawnPosition
 *  net.minecraftforge.event.world.WorldEvent$Load
 *  net.minecraftforge.fml.common.Loader
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 *  net.minecraftforge.fml.common.eventhandler.Event$Result
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeDecorator;
import net.minecraft.world.biome.BiomeHills;
import net.minecraft.world.biome.BiomeProvider;
import net.minecraft.world.gen.MapGenBase;
import net.minecraft.world.gen.NoiseGeneratorPerlin;
import net.minecraft.world.gen.feature.WorldGenerator;
import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.IntCache;
import net.minecraftforge.common.DimensionManager;
import net.minecraftforge.event.terraingen.DecorateBiomeEvent;
import net.minecraftforge.event.terraingen.InitMapGenEvent;
import net.minecraftforge.event.terraingen.OreGenEvent;
import net.minecraftforge.event.terraingen.PopulateChunkEvent;
import net.minecraftforge.event.terraingen.WorldTypeEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.world.FFDWorldTypes;
import xy177.farmersfuturedelight.common.world.biome.FFDModernBiomeProvider;
import xy177.farmersfuturedelight.common.world.biome.FFDModernBiomeResolver;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeManager;
import xy177.farmersfuturedelight.common.world.biome.GenLayerCherryGrove;
import xy177.farmersfuturedelight.common.world.biome.GenLayerMangroveSwamp;
import xy177.farmersfuturedelight.common.world.biome.GenLayerModernOcean;
import xy177.farmersfuturedelight.common.worldgen.MapGenLushCaves;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDWorldgenEvents {
    private static final String GEOGRAPHICRAFT_LAYER = "climateControl.customGenLayer.GenLayerRiverMixWrapper";
    private static final String GENERATION_BIOME_LAYER = "field_76944_d";
    private static final String INDEX_BIOME_LAYER = "field_76945_e";
    private static final NoiseGeneratorPerlin FROZEN_TEMPERATURE_NOISE = new NoiseGeneratorPerlin(new Random(3456L), 3);
    private static final NoiseGeneratorPerlin BIOME_INFO_NOISE = new NoiseGeneratorPerlin(new Random(2345L), 1);
    private static final NoiseGeneratorPerlin TEMPERATURE_NOISE = new NoiseGeneratorPerlin(new Random(1234L), 1);

    private FFDWorldgenEvents() {
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void addModernOceanTemperatures(WorldTypeEvent.InitBiomeGens event) {
        WorldType type = event.getWorldType();
        if (type == FFDWorldTypes.EXTENDED || type != WorldType.field_77137_b && type != WorldType.field_77136_e && type != WorldType.field_77135_d && type != WorldType.field_151360_e && type != WorldType.field_180271_f) {
            return;
        }
        GenLayer[] layers = event.getNewBiomeGens();
        if (layers == null || layers.length < 2 || FFDWorldgenEvents.isGeographicraftLayer(layers[0])) {
            return;
        }
        GenLayerModernOcean generation = new GenLayerModernOcean(4071L, event.getSeed(), layers[0], 4);
        GenLayerModernOcean index = new GenLayerModernOcean(4072L, event.getSeed(), layers[1], 1);
        generation.func_75905_a(event.getSeed());
        index.func_75905_a(event.getSeed());
        layers[0] = generation;
        layers[1] = index;
        if (layers.length > 2) {
            GenLayerModernOcean riverMix = new GenLayerModernOcean(4073L, event.getSeed(), layers[2], 4);
            riverMix.func_75905_a(event.getSeed());
            layers[2] = riverMix;
        }
        event.setNewBiomeGens(layers);
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void addOptionalSurfaceBiomes(WorldTypeEvent.InitBiomeGens event) {
        if (!FFDWorldgenEvents.hasOptionalSurfaceBiomes() || event.getWorldType() == FFDWorldTypes.EXTENDED) {
            return;
        }
        GenLayer[] layers = event.getNewBiomeGens();
        if (layers == null || layers.length < 2 || FFDWorldgenEvents.isGeographicraftLayer(layers[0])) {
            return;
        }
        for (int index = 0; index < Math.min(3, layers.length); ++index) {
            if (layers[index] == null) continue;
            layers[index] = FFDWorldgenEvents.withOptionalSurfaceBiomes(layers[index], event.getSeed(), index == 1 ? 1 : 4, true);
        }
        event.setNewBiomeGens(layers);
    }

    @SubscribeEvent(priority=EventPriority.HIGHEST, receiveCanceled=true)
    public static void addGeographicraftSurfaceBiomes(WorldEvent.CreateSpawnPosition event) {
        FFDWorldgenEvents.addGeographicraftSurfaceBiomes(event.getWorld());
    }

    @SubscribeEvent(priority=EventPriority.HIGHEST)
    public static void addGeographicraftSurfaceBiomes(WorldEvent.Load event) {
        FFDWorldgenEvents.addGeographicraftSurfaceBiomes(event.getWorld());
    }

    private static void addGeographicraftSurfaceBiomes(World world) {
        if (!(FFDWorldgenEvents.hasOptionalSurfaceBiomes() && Loader.isModLoaded((String)"geographicraft") && world instanceof WorldServer && world.field_73011_w.getDimension() == 0 && world.func_72912_H().func_76067_t() != FFDWorldTypes.EXTENDED && DimensionManager.getWorld((int)0) == world)) {
            return;
        }
        BiomeProvider provider = world.func_72959_q();
        GenLayer generation = (GenLayer)ObfuscationReflectionHelper.getPrivateValue(BiomeProvider.class, (Object)provider, (String)GENERATION_BIOME_LAYER);
        if (!FFDWorldgenEvents.isGeographicraftLayer(generation)) {
            return;
        }
        GenLayer index = (GenLayer)ObfuscationReflectionHelper.getPrivateValue(BiomeProvider.class, (Object)provider, (String)INDEX_BIOME_LAYER);
        if (index == null) {
            return;
        }
        IntCache.func_76446_a();
        generation.func_75904_a(world.func_72912_H().func_76079_c() >> 2, world.func_72912_H().func_76074_e() >> 2, 1, 1);
        IntCache.func_76446_a();
        long seed = world.func_72905_C();
        ObfuscationReflectionHelper.setPrivateValue(BiomeProvider.class, (Object)provider, (Object)FFDWorldgenEvents.withOptionalSurfaceBiomes(generation, seed, 4, false), (String)GENERATION_BIOME_LAYER);
        ObfuscationReflectionHelper.setPrivateValue(BiomeProvider.class, (Object)provider, (Object)FFDWorldgenEvents.withOptionalSurfaceBiomes(index, seed, 1, false), (String)INDEX_BIOME_LAYER);
    }

    private static boolean isGeographicraftLayer(GenLayer layer) {
        return layer != null && GEOGRAPHICRAFT_LAYER.equals(layer.getClass().getName());
    }

    private static boolean hasOptionalSurfaceBiomes() {
        return FFDConfig.legacyCherryGroveGeneration || FFDConfig.legacyMangroveSwampGeneration;
    }

    private static GenLayer withOptionalSurfaceBiomes(GenLayer layer, long seed, int scale, boolean seedChain) {
        if (FFDConfig.legacyCherryGroveGeneration) {
            layer = new GenLayerCherryGrove(seed, layer, scale);
            if (seedChain) {
                layer.func_75905_a(seed);
            }
        }
        if (FFDConfig.legacyMangroveSwampGeneration) {
            layer = new GenLayerMangroveSwamp(seed, layer, scale);
            if (seedChain) {
                layer.func_75905_a(seed);
            }
        }
        return layer;
    }

    @SubscribeEvent
    public static void replaceCaveGenerator(InitMapGenEvent event) {
        if (event.getType() != InitMapGenEvent.EventType.CAVE || !FFDItems.isLushCaveEnabled() && !FFDItems.isGlowLichenEnabled() || event.getNewGen() instanceof MapGenLushCaves) {
            return;
        }
        event.setNewGen((MapGenBase)new MapGenLushCaves(event.getNewGen()));
    }

    @SubscribeEvent
    public static void suppressLegacyOverworldOres(OreGenEvent.GenerateMinable event) {
        if (event.getWorld().field_73011_w.getDimension() != 0 || !FFDHeightHooks.isExtended(event.getWorld()) || event.getType() == OreGenEvent.GenerateMinable.EventType.CUSTOM || event.getType() == OreGenEvent.GenerateMinable.EventType.QUARTZ || !FFDWorldgenEvents.isVanillaOverworldOre(event)) {
            return;
        }
        event.setResult(Event.Result.DENY);
    }

    private static boolean isVanillaOverworldOre(OreGenEvent.GenerateMinable event) {
        WorldGenerator generator = event.getGenerator();
        if (generator == null) {
            return false;
        }
        Biome biome = event.getWorld().func_180494_b(event.getPos());
        if (biome == null) {
            return false;
        }
        BiomeDecorator decorator = biome.field_76760_I;
        if (decorator != null) {
            switch (event.getType()) {
                case DIRT: {
                    return generator == decorator.field_76823_i;
                }
                case GRAVEL: {
                    return generator == decorator.field_76820_j;
                }
                case DIORITE: {
                    return generator == decorator.field_180297_k;
                }
                case GRANITE: {
                    return generator == decorator.field_180296_j;
                }
                case ANDESITE: {
                    return generator == decorator.field_180295_l;
                }
                case COAL: {
                    return generator == decorator.field_76821_k;
                }
                case IRON: {
                    return generator == decorator.field_76818_l;
                }
                case GOLD: {
                    return generator == decorator.field_76819_m;
                }
                case REDSTONE: {
                    return generator == decorator.field_180299_p;
                }
                case DIAMOND: {
                    return generator == decorator.field_180298_q;
                }
                case LAPIS: {
                    return generator == decorator.field_76831_p;
                }
            }
        }
        if (event.getType() == OreGenEvent.GenerateMinable.EventType.EMERALD && generator.getClass().getEnclosingClass() == BiomeHills.class) {
            return true;
        }
        if (event.getType() == OreGenEvent.GenerateMinable.EventType.SILVERFISH && biome instanceof BiomeHills) {
            try {
                WorldGenerator silverfish = (WorldGenerator)ObfuscationReflectionHelper.getPrivateValue(BiomeHills.class, (Object)((BiomeHills)biome), (String)"field_82915_S");
                return generator == silverfish;
            }
            catch (RuntimeException ignored) {
                return false;
            }
        }
        return false;
    }

    @SubscribeEvent(priority=EventPriority.HIGHEST)
    public static void suppressLegacyMountainSurfaceDecoration(DecorateBiomeEvent.Decorate event) {
        if (event.getWorld().field_73011_w.getDimension() != 0 || !FFDHeightHooks.isExtended(event.getWorld()) || !FFDWorldgenEvents.isLegacySurfaceDecoration(event.getType())) {
            return;
        }
        ChunkPos chunk = event.getChunkPos();
        int x = (chunk.field_77276_a << 4) + 8;
        int z = (chunk.field_77275_b << 4) + 8;
        int y = FFDHeightHooks.getWorldHeight(event.getWorld(), x, z) - 1;
        BlockPos pos = new BlockPos(x, Math.max(FFDHeightHooks.minY(event.getWorld()), y), z);
        if (FFDVerticalBiomeManager.getBiome(event.getWorld(), pos).isMountain()) {
            event.setResult(Event.Result.DENY);
        }
    }

    @SubscribeEvent(priority=EventPriority.HIGHEST)
    public static void preserveModernFrozenOceanSurface(PopulateChunkEvent.Populate event) {
        int z;
        int x;
        if (event.getType() != PopulateChunkEvent.Populate.EventType.ICE || event.getWorld().field_73011_w.getDimension() != 0 || !FFDHeightHooks.isExtended(event.getWorld()) || !(event.getWorld().func_72959_q() instanceof FFDModernBiomeProvider)) {
            return;
        }
        FFDModernBiomeResolver resolver = ((FFDModernBiomeProvider)event.getWorld().func_72959_q()).resolver();
        int startX = (event.getChunkX() << 4) + 8;
        int startZ = (event.getChunkZ() << 4) + 8;
        boolean hasFrozenOcean = false;
        block0: for (x = 0; x < 16 && !hasFrozenOcean; ++x) {
            for (z = 0; z < 16; ++z) {
                if (!FFDWorldgenEvents.isModernFrozenOcean(resolver, startX + x, startZ + z)) continue;
                hasFrozenOcean = true;
                continue block0;
            }
        }
        if (!hasFrozenOcean) {
            return;
        }
        event.setResult(Event.Result.DENY);
        for (x = 0; x < 16; ++x) {
            for (z = 0; z < 16; ++z) {
                boolean cold;
                BlockPos top = event.getWorld().func_175725_q(new BlockPos(startX + x, 0, startZ + z));
                BlockPos surface = top.func_177977_b();
                boolean modernFrozenOcean = FFDWorldgenEvents.isModernFrozenOcean(resolver, surface.func_177958_n(), surface.func_177952_p());
                boolean bl = cold = !modernFrozenOcean || FFDWorldgenEvents.isColdModernFrozenOcean(resolver, surface, event.getWorld().func_181545_F());
                if (cold && event.getWorld().func_175675_v(surface)) {
                    event.getWorld().func_180501_a(surface, Blocks.field_150432_aD.func_176223_P(), 2);
                }
                if (modernFrozenOcean && !FFDWorldgenEvents.isColdModernFrozenOcean(resolver, top, event.getWorld().func_181545_F()) || !event.getWorld().func_175708_f(top, true)) continue;
                event.getWorld().func_180501_a(top, Blocks.field_150431_aC.func_176223_P(), 2);
            }
        }
    }

    private static boolean isModernFrozenOcean(FFDModernBiomeResolver resolver, int x, int z) {
        FFDModernBiomeResolver.ModernBiome biome = resolver.sampleFuzzy((int)x, (int)z).biome;
        return biome == FFDModernBiomeResolver.ModernBiome.FROZEN_OCEAN || biome == FFDModernBiomeResolver.ModernBiome.DEEP_FROZEN_OCEAN;
    }

    private static boolean isColdModernFrozenOcean(FFDModernBiomeResolver resolver, BlockPos pos, int seaLevel) {
        double edgeVariation;
        FFDModernBiomeResolver.ModernBiome biome = resolver.sampleFuzzy((int)pos.func_177958_n(), (int)pos.func_177952_p()).biome;
        double temperature = biome == FFDModernBiomeResolver.ModernBiome.FROZEN_OCEAN ? 0.0 : 0.5;
        double largeVariation = FROZEN_TEMPERATURE_NOISE.func_151601_a((double)pos.func_177958_n() * 0.05, (double)pos.func_177952_p() * 0.05);
        if (largeVariation + (edgeVariation = BIOME_INFO_NOISE.func_151601_a((double)pos.func_177958_n() * 0.2, (double)pos.func_177952_p() * 0.2)) < 0.3 && BIOME_INFO_NOISE.func_151601_a((double)pos.func_177958_n() * 0.09, (double)pos.func_177952_p() * 0.09) < 0.8) {
            temperature = 0.2;
        }
        int snowLevel = seaLevel + 17;
        if (pos.func_177956_o() > snowLevel) {
            double heightNoise = TEMPERATURE_NOISE.func_151601_a((double)pos.func_177958_n() / 8.0, (double)pos.func_177952_p() / 8.0) * 8.0;
            temperature -= (heightNoise + (double)pos.func_177956_o() - (double)snowLevel) * 0.05 / 40.0;
        }
        return temperature < 0.15;
    }

    private static boolean isLegacySurfaceDecoration(DecorateBiomeEvent.Decorate.EventType type) {
        switch (type) {
            case BIG_SHROOM: 
            case CACTUS: 
            case DEAD_BUSH: 
            case FLOWERS: 
            case GRASS: 
            case ICE: 
            case LILYPAD: 
            case PUMPKIN: 
            case REED: 
            case ROCK: 
            case SHROOM: 
            case TREE: {
                return true;
            }
        }
        return false;
    }
}

