package com.canoestudio.retrofuturecore.common.worldgen;

import java.lang.reflect.Field;
import java.util.Map;

import net.minecraft.world.World;
import net.minecraft.world.gen.ChunkGeneratorFlat;
import net.minecraft.world.gen.ChunkGeneratorOverworld;
import net.minecraft.world.gen.ChunkGeneratorSettings;
import net.minecraft.world.gen.FlatGeneratorInfo;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraft.world.gen.structure.MapGenMineshaft;
import net.minecraft.world.gen.structure.MapGenScatteredFeature;
import net.minecraft.world.gen.structure.MapGenStructure;
import net.minecraft.world.gen.structure.MapGenVillage;
import net.minecraftforge.fml.common.Loader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.canoestudio.retrofuturecore.common.world.ChunkGeneratorExtended;
import com.canoestudio.retrofuturecore.common.world.RFCWorldgenTerrain;
import com.canoestudio.retrofuturecore.core.RFCHeightHooks;
import com.canoestudio.retrofuturecore.api.worldgen.RFCStructureProvider;
import com.canoestudio.retrofuturecore.api.worldgen.RFCStructureRegistry;

public final class RFCStructureHooks {
    private static final Logger LOGGER = LogManager.getLogger("RFC Structure Hooks");

    private RFCStructureHooks() {
    }

    private static final class Fields {
        private static final Field WORLD = ObfuscationReflectionHelper.findField(ChunkGeneratorOverworld.class, "field_185995_n");
        private static final Field HEIGHTS = ObfuscationReflectionHelper.findField(ChunkGeneratorOverworld.class, "field_185998_q");
        private static final Field SETTINGS = ObfuscationReflectionHelper.findField(ChunkGeneratorOverworld.class, "field_186000_s");
        private static final Field VILLAGES = ObfuscationReflectionHelper.findField(ChunkGeneratorOverworld.class, "field_186005_x");
    }

    private static Object field(Field field, ChunkGeneratorOverworld generator) {
        try {
            return field.get(generator);
        } catch (IllegalAccessException exception) {
            throw new IllegalStateException("Cannot read overworld structure context", exception);
        }
    }

    static RFCModernVillageGenerator villages(ChunkGeneratorOverworld generator) {
        ChunkGeneratorSettings settings = (ChunkGeneratorSettings) field(Fields.SETTINGS, generator);
        if (settings == null || !settings.useVillages) return null;
        Object villages = field(Fields.VILLAGES, generator);
        return villages instanceof RFCModernVillageGenerator ? (RFCModernVillageGenerator) villages : null;
    }

    public static void applyLegacyTerrain(ChunkGeneratorOverworld generator, int chunkX, int chunkZ, ChunkPrimer primer) {
        if (generator.getClass() != ChunkGeneratorOverworld.class || RFCStructureTerrain.isSampling()) return;
        World world = (World) field(Fields.WORLD, generator);
        if (!RFCModernStructures.supported(world, generator)) return;
        double[] heights = (double[]) field(Fields.HEIGHTS, generator);
        double[] original = heights.clone();
        RFCStructureBeard beard;
        try {
            beard = RFCModernStructures.prepareTerrain(world, generator, chunkX, chunkZ);
        } finally {
            System.arraycopy(original, 0, heights, 0, heights.length);
        }
        if (beard.isEmpty()) return;
        ChunkGeneratorSettings settings = (ChunkGeneratorSettings) field(Fields.SETTINGS, generator);
        IBlockState fluid = (settings.useLavaOceans ? Blocks.LAVA : Blocks.WATER).getDefaultState();
        for (int gridX = 0; gridX < 4; gridX++) {
            for (int gridZ = 0; gridZ < 4; gridZ++) {
                int corner00 = (gridX * 5 + gridZ) * 33;
                int corner01 = corner00 + 33;
                int corner10 = corner00 + 165;
                int corner11 = corner10 + 33;
                for (int gridY = 0; gridY < 32; gridY++) {
                    double density00 = original[corner00 + gridY];
                    double density01 = original[corner01 + gridY];
                    double density10 = original[corner10 + gridY];
                    double density11 = original[corner11 + gridY];
                    double step00 = (original[corner00 + gridY + 1] - density00) * 0.125D;
                    double step01 = (original[corner01 + gridY + 1] - density01) * 0.125D;
                    double step10 = (original[corner10 + gridY + 1] - density10) * 0.125D;
                    double step11 = (original[corner11 + gridY + 1] - density11) * 0.125D;
                    for (int withinY = 0; withinY < 8; withinY++) {
                        double density0 = density00;
                        double density1 = density01;
                        double step0 = (density10 - density00) * 0.25D;
                        double step1 = (density11 - density01) * 0.25D;
                        int blockY = gridY * 8 + withinY;
                        for (int withinX = 0; withinX < 4; withinX++) {
                            int localX = gridX * 4 + withinX;
                            double stepZ = (density1 - density0) * 0.25D;
                            double density = density0 - stepZ;
                            for (int withinZ = 0; withinZ < 4; withinZ++) {
                                density += stepZ;
                                int localZ = gridZ * 4 + withinZ;
                                float adjustment = beard.sample(chunkX * 16 + localX, blockY, chunkZ * 16 + localZ);
                                if (adjustment == 0.0F) continue;
                                double normalized = MathHelper.clamp(density / 128.0D * 0.64D, -1.0D, 1.0D);
                                double squeezed = normalized / 2.0D - normalized * normalized * normalized / 24.0D;
                                boolean solid = squeezed + adjustment > 0.0D;
                                if (solid == (density > 0.0D)) continue;
                                primer.setBlockState(localX, blockY, localZ, solid ? Blocks.STONE.getDefaultState()
                                        : blockY < settings.seaLevel ? fluid : Blocks.AIR.getDefaultState());
                            }
                            density0 += step0;
                            density1 += step1;
                        }
                        density00 += step00;
                        density01 += step01;
                        density10 += step10;
                        density11 += step11;
                    }
                }
            }
        }
    }

    public static BlockPos locate(BlockPos original, World world, String name, BlockPos origin, boolean unexplored) {
        BlockPos module = RFCStructureRegistry.locate(world, name, origin,
                unexplored);
        if (module != null) return module;
        if (MapGenRFCRuinedPortal.matches(name)) return MapGenRFCRuinedPortal.locate(world, origin, unexplored);
        if (RFCNetherStructures.isBastion(name)) return RFCNetherStructures.locate(world, origin, unexplored);
        if (RFCModernStructures.isTrailRuins(name)) {
            return RFCModernStructures.locateTrailRuins(world, origin,
                    unexplored);
        }
        return RFCModernStructures.isOutpost(name) ? RFCModernStructures.locateOutpost(world, origin, unexplored) : original;
    }

    public static String[] locateArguments(String[] arguments) {
        return arguments.length == 2 && "structure".equals(arguments[0])
                ? new String[] {arguments[1]} : arguments;
    }

    public static BlockPos locateFromCommand(World world, String name,
                                             BlockPos origin, boolean unexplored) {
        BlockPos located = locate(null, world, name, origin, unexplored);
        return located != null ? located
                : world.findNearestStructure(name, origin, unexplored);
    }

    public static java.util.List<String> completeLocate(java.util.List<String> original, String[] arguments) {
        if (arguments.length > 2) return original;
        java.util.List<String> result = new java.util.ArrayList<>(original);
        java.util.List<String> names = new java.util.ArrayList<>();
        names.add("Pillager_Outpost");
        names.add("Bastion_Remnant");
        names.add("Ruined_Portal");
        for (RFCStructureProvider provider
                : RFCStructureRegistry.providers()) {
            names.addAll(provider.locateNames());
        }
        for (String name : net.minecraft.command.CommandBase
                .getListOfStringsMatchingLastWord(arguments,
                        names.toArray(new String[0]))) {
            if (!result.contains(name)) {
                result.add(name);
            }
        }
        return result;
    }

    public static boolean isInside(boolean original, World world, String name, BlockPos position) {
        Boolean module = RFCStructureRegistry.isInside(world, name, position);
        if (module != null) return module;
        if (MapGenRFCRuinedPortal.matches(name)) return MapGenRFCRuinedPortal.inside(world, position);
        if (RFCNetherStructures.isBastion(name)) return RFCNetherStructures.inside(world, position);
        if (RFCModernStructures.isTrailRuins(name)) {
            return RFCModernStructures.insideTrailRuins(world, position);
        }
        return RFCModernStructures.isOutpost(name) ? RFCModernStructures.insideOutpost(world, position) : original;
    }

    public static void installModernGenerators(ChunkGeneratorOverworld generator, World world,
                                               ChunkGeneratorExtended extendedGenerator) {
        installModernGenerators(generator, world, (RFCWorldgenTerrain) extendedGenerator);
    }

    public static void installModernGenerators(ChunkGeneratorOverworld generator, World world,
                                               RFCWorldgenTerrain extendedGenerator) {
        if (generator == null || !RFCHeightHooks.isExtended(world)) {
            return;
        }
        boolean villageInstalled = installModernVillage(generator);
        boolean mineshaftInstalled = replaceGenerator(generator, MapGenMineshaft.class,
                new RFCModernMineshaftGenerator(extendedGenerator));
        boolean scatteredFeatureInstalled = replaceScatteredFeatureGenerator(generator);
        if (villageInstalled || mineshaftInstalled || scatteredFeatureInstalled) {
            LOGGER.info("Installed 26.3 structure placement for village spacing {}, mineshaft heights, and mountain biome structures",
                    com.canoestudio.retrofuturecore.common.RFCConfig.modernVillageSpacing);
        }
    }

    public static int estimateModernSurfaceHeight(World world, int x, int z) {
        return world == null ? 63 : world.getSeaLevel();
    }

    static boolean installModernVillage(IChunkGenerator generator) {
        if (Loader.isModLoaded("villagenames")) {
            LOGGER.info("Keeping Village Names village layout");
            return false;
        }
        if (generator instanceof ChunkGeneratorFlat) {
            Map<String, MapGenStructure> structures = ObfuscationReflectionHelper.getPrivateValue(
                    ChunkGeneratorFlat.class, (ChunkGeneratorFlat) generator, "field_82696_f");
            MapGenStructure village = structures.get("Village");
            if (village == null || village instanceof RFCModernVillageGenerator) return false;
            if (village.getClass() != MapGenVillage.class) {
                LOGGER.info("Keeping external village implementation {}", village.getClass().getName());
                return false;
            }
            FlatGeneratorInfo settings = ObfuscationReflectionHelper.getPrivateValue(
                    ChunkGeneratorFlat.class, (ChunkGeneratorFlat) generator, "field_82699_e");
            structures.put("Village", new RFCModernVillageGenerator(settings.getWorldFeatures().get("village")));
            return true;
        }
        return replaceGenerator(generator, MapGenVillage.class, new RFCModernVillageGenerator());
    }

    private static boolean replaceGenerator(IChunkGenerator generator, Class<?> type,
                                            Object replacement) {
        Class<?> current = generator.getClass();
        while (current != null) {
            for (Field field : current.getDeclaredFields()) {
                if (!type.isAssignableFrom(field.getType())) {
                    continue;
                }
                try {
                    field.setAccessible(true);
                    Object installed = field.get(generator);
                    if (installed != null && installed.getClass() == replacement.getClass()) return false;
                    if (installed != null && installed.getClass() != type) {
                        LOGGER.info("Keeping external {} implementation {} in rfc_cac",
                                type.getSimpleName(), installed.getClass().getName());
                        return false;
                    }
                    field.set(generator, replacement);
                    return true;
                } catch (IllegalAccessException | SecurityException exception) {
                    LOGGER.warn("Could not replace {} structure generator", type.getSimpleName(), exception);
                    return false;
                }
            }
            current = current.getSuperclass();
        }
        LOGGER.warn("Could not find {} structure generator field", type.getSimpleName());
        return false;
    }

    private static boolean replaceScatteredFeatureGenerator(ChunkGeneratorOverworld generator) {
        Class<?> current = generator.getClass();
        while (current != null) {
            for (Field field : current.getDeclaredFields()) {
                if (!MapGenScatteredFeature.class.isAssignableFrom(field.getType())) {
                    continue;
                }
                try {
                    field.setAccessible(true);
                    Object installed = field.get(generator);
                    if (installed != null && installed.getClass() != MapGenScatteredFeature.class) {
                        LOGGER.info("Keeping external {} implementation {} in rfc_cac",
                                MapGenScatteredFeature.class.getSimpleName(),
                                installed.getClass().getName());
                        return false;
                    }
                    field.set(generator, new RFCModernScatteredFeatureGenerator(
                            (MapGenScatteredFeature) installed));
                    return true;
                } catch (IllegalAccessException | SecurityException exception) {
                    LOGGER.warn("Could not replace {} structure generator",
                            MapGenScatteredFeature.class.getSimpleName(), exception);
                    return false;
                }
            }
            current = current.getSuperclass();
        }
        LOGGER.warn("Could not find {} structure generator field",
                MapGenScatteredFeature.class.getSimpleName());
        return false;
    }
}
