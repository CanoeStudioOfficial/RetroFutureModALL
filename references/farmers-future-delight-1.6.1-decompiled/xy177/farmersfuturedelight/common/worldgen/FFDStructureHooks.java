/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.command.CommandBase
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.world.World
 *  net.minecraft.world.chunk.ChunkPrimer
 *  net.minecraft.world.gen.ChunkGeneratorFlat
 *  net.minecraft.world.gen.ChunkGeneratorOverworld
 *  net.minecraft.world.gen.ChunkGeneratorSettings
 *  net.minecraft.world.gen.FlatGeneratorInfo
 *  net.minecraft.world.gen.IChunkGenerator
 *  net.minecraft.world.gen.structure.MapGenMineshaft
 *  net.minecraft.world.gen.structure.MapGenScatteredFeature
 *  net.minecraft.world.gen.structure.MapGenStructure
 *  net.minecraft.world.gen.structure.MapGenVillage
 *  net.minecraftforge.fml.common.Loader
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.minecraft.block.state.IBlockState;
import net.minecraft.command.CommandBase;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.world.gen.ChunkGeneratorFlat;
import net.minecraft.world.gen.ChunkGeneratorOverworld;
import net.minecraft.world.gen.ChunkGeneratorSettings;
import net.minecraft.world.gen.FlatGeneratorInfo;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.gen.structure.MapGenMineshaft;
import net.minecraft.world.gen.structure.MapGenScatteredFeature;
import net.minecraft.world.gen.structure.MapGenStructure;
import net.minecraft.world.gen.structure.MapGenVillage;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.world.ChunkGeneratorExtended;
import xy177.farmersfuturedelight.common.world.FFDWorldgenTerrain;
import xy177.farmersfuturedelight.common.worldgen.FFDModernMineshaftGenerator;
import xy177.farmersfuturedelight.common.worldgen.FFDModernScatteredFeatureGenerator;
import xy177.farmersfuturedelight.common.worldgen.FFDModernStructures;
import xy177.farmersfuturedelight.common.worldgen.FFDModernVillageGenerator;
import xy177.farmersfuturedelight.common.worldgen.FFDNetherStructures;
import xy177.farmersfuturedelight.common.worldgen.FFDStructureBeard;
import xy177.farmersfuturedelight.common.worldgen.FFDStructureTerrain;
import xy177.farmersfuturedelight.common.worldgen.MapGenFFDAncientCity;
import xy177.farmersfuturedelight.common.worldgen.MapGenFFDRuinedPortal;
import xy177.farmersfuturedelight.common.worldgen.MapGenFFDTrailRuins;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public final class FFDStructureHooks {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Structure Hooks");

    private FFDStructureHooks() {
    }

    private static Object field(Field field, ChunkGeneratorOverworld generator) {
        try {
            return field.get(generator);
        }
        catch (IllegalAccessException exception) {
            throw new IllegalStateException("Cannot read overworld structure context", exception);
        }
    }

    static FFDModernVillageGenerator villages(ChunkGeneratorOverworld generator) {
        ChunkGeneratorSettings settings = (ChunkGeneratorSettings)FFDStructureHooks.field(Fields.SETTINGS, generator);
        if (settings == null || !settings.field_177831_v) {
            return null;
        }
        Object villages = FFDStructureHooks.field(Fields.VILLAGES, generator);
        return villages instanceof FFDModernVillageGenerator ? (FFDModernVillageGenerator)((Object)villages) : null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void applyLegacyTerrain(ChunkGeneratorOverworld generator, int chunkX, int chunkZ, ChunkPrimer primer) {
        FFDStructureBeard beard;
        if (generator.getClass() != ChunkGeneratorOverworld.class || FFDStructureTerrain.isSampling()) {
            return;
        }
        World world = (World)FFDStructureHooks.field(Fields.WORLD, generator);
        if (!FFDModernStructures.supported(world, (IChunkGenerator)generator)) {
            return;
        }
        double[] heights = (double[])FFDStructureHooks.field(Fields.HEIGHTS, generator);
        double[] original = (double[])heights.clone();
        try {
            beard = FFDModernStructures.prepareTerrain(world, generator, chunkX, chunkZ);
        }
        finally {
            System.arraycopy(original, 0, heights, 0, heights.length);
        }
        if (beard.isEmpty()) {
            return;
        }
        ChunkGeneratorSettings settings = (ChunkGeneratorSettings)FFDStructureHooks.field(Fields.SETTINGS, generator);
        IBlockState fluid = (settings.field_177778_E ? Blocks.field_150353_l : Blocks.field_150355_j).func_176223_P();
        for (int gridX = 0; gridX < 4; ++gridX) {
            for (int gridZ = 0; gridZ < 4; ++gridZ) {
                int corner00 = (gridX * 5 + gridZ) * 33;
                int corner01 = corner00 + 33;
                int corner10 = corner00 + 165;
                int corner11 = corner10 + 33;
                for (int gridY = 0; gridY < 32; ++gridY) {
                    double density00 = original[corner00 + gridY];
                    double density01 = original[corner01 + gridY];
                    double density10 = original[corner10 + gridY];
                    double density11 = original[corner11 + gridY];
                    double step00 = (original[corner00 + gridY + 1] - density00) * 0.125;
                    double step01 = (original[corner01 + gridY + 1] - density01) * 0.125;
                    double step10 = (original[corner10 + gridY + 1] - density10) * 0.125;
                    double step11 = (original[corner11 + gridY + 1] - density11) * 0.125;
                    for (int withinY = 0; withinY < 8; ++withinY) {
                        double density0 = density00;
                        double density1 = density01;
                        double step0 = (density10 - density00) * 0.25;
                        double step1 = (density11 - density01) * 0.25;
                        int blockY = gridY * 8 + withinY;
                        for (int withinX = 0; withinX < 4; ++withinX) {
                            int localX = gridX * 4 + withinX;
                            double stepZ = (density1 - density0) * 0.25;
                            double density = density0 - stepZ;
                            for (int withinZ = 0; withinZ < 4; ++withinZ) {
                                double normalized;
                                double squeezed;
                                boolean solid;
                                int localZ = gridZ * 4 + withinZ;
                                float adjustment = beard.sample(chunkX * 16 + localX, blockY, chunkZ * 16 + localZ);
                                if (adjustment == 0.0f || (solid = (squeezed = (normalized = MathHelper.func_151237_a((double)((density += stepZ) / 128.0 * 0.64), (double)-1.0, (double)1.0)) / 2.0 - normalized * normalized * normalized / 24.0) + (double)adjustment > 0.0) == density > 0.0) continue;
                                primer.func_177855_a(localX, blockY, localZ, solid ? Blocks.field_150348_b.func_176223_P() : (blockY < settings.field_177841_q ? fluid : Blocks.field_150350_a.func_176223_P()));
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
        if (MapGenFFDAncientCity.matches(name)) {
            return MapGenFFDAncientCity.locate(world, origin, unexplored);
        }
        if (MapGenFFDTrailRuins.matches(name)) {
            return MapGenFFDTrailRuins.locate(world, origin, unexplored);
        }
        if (MapGenFFDRuinedPortal.matches(name)) {
            return MapGenFFDRuinedPortal.locate(world, origin, unexplored);
        }
        if (FFDNetherStructures.isBastion(name)) {
            return FFDNetherStructures.locate(world, origin, unexplored);
        }
        return FFDModernStructures.isOutpost(name) ? FFDModernStructures.locateOutpost(world, origin, unexplored) : original;
    }

    public static String[] locateArguments(String[] arguments) {
        String[] stringArray;
        if (arguments.length == 2 && "structure".equals(arguments[0]) && MapGenFFDAncientCity.matches(arguments[1])) {
            String[] stringArray2 = new String[1];
            stringArray = stringArray2;
            stringArray2[0] = arguments[1];
        } else {
            stringArray = arguments;
        }
        return stringArray;
    }

    public static BlockPos locateFromCommand(World world, String name, BlockPos origin, boolean unexplored) {
        return MapGenFFDAncientCity.matches(name) ? MapGenFFDAncientCity.locate(world, origin, unexplored) : world.func_190528_a(name, origin, unexplored);
    }

    public static List<String> completeLocate(List<String> original, String[] arguments) {
        if (arguments.length == 2 && "structure".equals(arguments[0])) {
            return CommandBase.func_71530_a((String[])arguments, (String[])new String[]{"ancient_city", "minecraft:ancient_city"});
        }
        if (arguments.length != 1) {
            return original;
        }
        ArrayList<String> result = new ArrayList<String>(original);
        for (String name : CommandBase.func_71530_a((String[])arguments, (String[])new String[]{"Pillager_Outpost", "Bastion_Remnant", "Ruined_Portal", "Ancient_City", "ancient_city", "minecraft:ancient_city", "Trail_Ruins", "structure"})) {
            if (result.contains(name)) continue;
            result.add(name);
        }
        return result;
    }

    public static boolean isInside(boolean original, World world, String name, BlockPos position) {
        if (MapGenFFDAncientCity.matches(name)) {
            return MapGenFFDAncientCity.inside(world, position);
        }
        if (MapGenFFDTrailRuins.matches(name)) {
            return MapGenFFDTrailRuins.inside(world, position);
        }
        if (MapGenFFDRuinedPortal.matches(name)) {
            return MapGenFFDRuinedPortal.inside(world, position);
        }
        if (FFDNetherStructures.isBastion(name)) {
            return FFDNetherStructures.inside(world, position);
        }
        return FFDModernStructures.isOutpost(name) ? FFDModernStructures.insideOutpost(world, position) : original;
    }

    public static void installModernGenerators(ChunkGeneratorOverworld generator, World world, ChunkGeneratorExtended extendedGenerator) {
        FFDStructureHooks.installModernGenerators(generator, world, (FFDWorldgenTerrain)extendedGenerator);
    }

    public static void installModernGenerators(ChunkGeneratorOverworld generator, World world, FFDWorldgenTerrain extendedGenerator) {
        if (generator == null || !FFDHeightHooks.isExtended(world)) {
            return;
        }
        boolean villageInstalled = FFDStructureHooks.installModernVillage((IChunkGenerator)generator);
        boolean mineshaftInstalled = FFDStructureHooks.replaceGenerator((IChunkGenerator)generator, MapGenMineshaft.class, (Object)new FFDModernMineshaftGenerator(extendedGenerator));
        boolean scatteredFeatureInstalled = FFDStructureHooks.replaceScatteredFeatureGenerator(generator);
        if (villageInstalled) {
            LOGGER.info("Installed 26.3 village placement with spacing {}", (Object)FFDConfig.modernVillageSpacing);
        }
        if (mineshaftInstalled || scatteredFeatureInstalled) {
            LOGGER.info("Installed 26.3 structure placement for mineshaft heights and mountain biome structures");
        }
    }

    public static int estimateModernSurfaceHeight(World world, int x, int z) {
        return world == null ? 63 : world.func_181545_F();
    }

    static boolean installModernVillage(IChunkGenerator generator) {
        if (!FFDConfig.modernVillageGeneration) {
            return false;
        }
        if (Loader.isModLoaded((String)"villagenames")) {
            LOGGER.info("Keeping Village Names village layout");
            return false;
        }
        if (generator instanceof ChunkGeneratorFlat) {
            Map structures = (Map)ObfuscationReflectionHelper.getPrivateValue(ChunkGeneratorFlat.class, (Object)((ChunkGeneratorFlat)generator), (String)"field_82696_f");
            MapGenStructure village = (MapGenStructure)structures.get("Village");
            if (village == null || village instanceof FFDModernVillageGenerator) {
                return false;
            }
            if (village.getClass() != MapGenVillage.class) {
                LOGGER.info("Keeping external village implementation {}", (Object)village.getClass().getName());
                return false;
            }
            FlatGeneratorInfo settings = (FlatGeneratorInfo)ObfuscationReflectionHelper.getPrivateValue(ChunkGeneratorFlat.class, (Object)((ChunkGeneratorFlat)generator), (String)"field_82699_e");
            structures.put("Village", new FFDModernVillageGenerator((Map)settings.func_82644_b().get("village")));
            return true;
        }
        return FFDStructureHooks.replaceGenerator(generator, MapGenVillage.class, (Object)new FFDModernVillageGenerator());
    }

    private static boolean replaceGenerator(IChunkGenerator generator, Class<?> type, Object replacement) {
        for (Class<?> current = generator.getClass(); current != null; current = current.getSuperclass()) {
            for (Field field : current.getDeclaredFields()) {
                if (!type.isAssignableFrom(field.getType())) continue;
                try {
                    field.setAccessible(true);
                    Object installed = field.get(generator);
                    if (installed != null && installed.getClass() == replacement.getClass()) {
                        return false;
                    }
                    if (installed != null && installed.getClass() != type) {
                        LOGGER.info("Keeping external {} implementation {} in ffd_cac", (Object)type.getSimpleName(), (Object)installed.getClass().getName());
                        return false;
                    }
                    field.set(generator, replacement);
                    return true;
                }
                catch (IllegalAccessException | SecurityException exception) {
                    LOGGER.warn("Could not replace {} structure generator", (Object)type.getSimpleName(), (Object)exception);
                    return false;
                }
            }
        }
        LOGGER.warn("Could not find {} structure generator field", (Object)type.getSimpleName());
        return false;
    }

    private static boolean replaceScatteredFeatureGenerator(ChunkGeneratorOverworld generator) {
        for (Class<?> current = generator.getClass(); current != null; current = current.getSuperclass()) {
            for (Field field : current.getDeclaredFields()) {
                if (!MapGenScatteredFeature.class.isAssignableFrom(field.getType())) continue;
                try {
                    field.setAccessible(true);
                    Object installed = field.get(generator);
                    if (installed != null && installed.getClass() != MapGenScatteredFeature.class) {
                        LOGGER.info("Keeping external {} implementation {} in ffd_cac", (Object)MapGenScatteredFeature.class.getSimpleName(), (Object)installed.getClass().getName());
                        return false;
                    }
                    field.set(generator, (Object)new FFDModernScatteredFeatureGenerator((MapGenScatteredFeature)installed));
                    return true;
                }
                catch (IllegalAccessException | SecurityException exception) {
                    LOGGER.warn("Could not replace {} structure generator", (Object)MapGenScatteredFeature.class.getSimpleName(), (Object)exception);
                    return false;
                }
            }
        }
        LOGGER.warn("Could not find {} structure generator field", (Object)MapGenScatteredFeature.class.getSimpleName());
        return false;
    }

    private static final class Fields {
        private static final Field WORLD = ObfuscationReflectionHelper.findField(ChunkGeneratorOverworld.class, (String)"field_185995_n");
        private static final Field HEIGHTS = ObfuscationReflectionHelper.findField(ChunkGeneratorOverworld.class, (String)"field_185998_q");
        private static final Field SETTINGS = ObfuscationReflectionHelper.findField(ChunkGeneratorOverworld.class, (String)"field_186000_s");
        private static final Field VILLAGES = ObfuscationReflectionHelper.findField(ChunkGeneratorOverworld.class, (String)"field_186005_x");

        private Fields() {
        }
    }
}

