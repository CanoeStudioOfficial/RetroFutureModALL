/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.init.Biomes
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.ChunkPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.biome.BiomeProvider
 *  net.minecraft.world.gen.ChunkGeneratorFlat
 *  net.minecraft.world.gen.FlatGeneratorInfo
 *  net.minecraft.world.gen.IChunkGenerator
 *  net.minecraft.world.gen.structure.MapGenStructure
 *  net.minecraft.world.gen.structure.MapGenVillage
 *  net.minecraft.world.gen.structure.MapGenVillage$Start
 *  net.minecraft.world.gen.structure.StructureStart
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.function.IntBinaryOperator;
import net.minecraft.init.Biomes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeProvider;
import net.minecraft.world.gen.ChunkGeneratorFlat;
import net.minecraft.world.gen.FlatGeneratorInfo;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.gen.structure.MapGenStructure;
import net.minecraft.world.gen.structure.MapGenVillage;
import net.minecraft.world.gen.structure.StructureStart;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.registry.FFDBiomes;
import xy177.farmersfuturedelight.common.registry.FFDVillagerTypes;
import xy177.farmersfuturedelight.common.world.biome.FFDModernBiomeProvider;
import xy177.farmersfuturedelight.common.worldgen.FFDJigsawStructureStart;
import xy177.farmersfuturedelight.common.worldgen.FFDStructureBeard;
import xy177.farmersfuturedelight.common.worldgen.FFDStructureTerrain;

public final class FFDModernVillageGenerator
extends MapGenVillage {
    private static final int SEPARATION = 8;
    private static final int SALT = 10387312;
    private int placementSpacing;
    private boolean spacingInitialized;

    public FFDModernVillageGenerator() {
        this.placementSpacing = Math.max(9, FFDConfig.modernVillageSpacing);
    }

    FFDModernVillageGenerator(Map<String, String> settings) {
        this.placementSpacing = settings != null && settings.containsKey("distance") ? MathHelper.func_82714_a((String)settings.get("distance"), (int)FFDConfig.modernVillageSpacing, (int)9) : Math.max(9, FFDConfig.modernVillageSpacing);
        this.spacingInitialized = true;
    }

    protected boolean func_75047_a(int chunkX, int chunkZ) {
        int spacing = this.spacing();
        int originalX = chunkX;
        int originalZ = chunkZ;
        if (chunkX < 0) {
            chunkX -= spacing - 1;
        }
        if (chunkZ < 0) {
            chunkZ -= spacing - 1;
        }
        int regionX = chunkX / spacing;
        int regionZ = chunkZ / spacing;
        Random random = this.field_75039_c.func_72843_D(regionX, regionZ, 10387312);
        int candidateX = regionX * spacing + random.nextInt(spacing - 8);
        int candidateZ = regionZ * spacing + random.nextInt(spacing - 8);
        if (originalX != candidateX || originalZ != candidateZ) {
            return false;
        }
        return this.isVillageBiome(originalX * 16 + 8, originalZ * 16 + 8);
    }

    private boolean isVillageBiome(int blockX, int blockZ) {
        Biome biome;
        ResourceLocation identifier;
        BiomeProvider provider = this.field_75039_c.func_72959_q();
        if (provider instanceof FFDModernBiomeProvider && (identifier = (biome = provider.func_180631_a(new BlockPos(blockX, 0, blockZ))).getRegistryName()) != null && "minecraft".equals(identifier.func_110624_b())) {
            switch (((FFDModernBiomeProvider)provider).resolver().sampleFuzzy((int)blockX, (int)blockZ).biome) {
                case PLAINS: 
                case MEADOW: 
                case DESERT: 
                case SAVANNA: 
                case SNOWY_PLAINS: 
                case TAIGA: {
                    return true;
                }
            }
            return false;
        }
        return provider.func_76940_a(blockX, blockZ, 0, FFDModernVillageGenerator.villageBiomes());
    }

    public BlockPos func_180706_b(World worldIn, BlockPos pos, boolean findUnexplored) {
        this.field_75039_c = worldIn;
        return FFDModernVillageGenerator.func_191069_a((World)worldIn, (MapGenStructure)this, (BlockPos)pos, (int)this.spacing(), (int)8, (int)10387312, (boolean)false, (int)100, (boolean)findUnexplored);
    }

    protected StructureStart func_75049_b(int chunkX, int chunkZ) {
        IntBinaryOperator heights;
        if (this.field_75039_c instanceof WorldServer && (heights = FFDStructureTerrain.heights((WorldServer)this.field_75039_c)) != null) {
            String type = FFDVillagerTypes.byBiome(this.field_75039_c.func_72959_q().func_180631_a(new BlockPos(chunkX * 16 + 8, 0, chunkZ * 16 + 8)));
            if ("snow".equals(type)) {
                type = "snowy";
            }
            if (!("desert".equals(type) || "savanna".equals(type) || "taiga".equals(type) || "snowy".equals(type))) {
                type = "plains";
            }
            return new FFDJigsawStructureStart((WorldServer)this.field_75039_c, this.field_75038_b, chunkX, chunkZ, new ResourceLocation("farmers_future_delight", "village/" + type + "/town_centers"), 6, this.func_143025_a(), heights, true);
        }
        return new MapGenVillage.Start(this.field_75039_c, this.field_75038_b, chunkX, chunkZ, 0);
    }

    private int spacing() {
        if (!this.spacingInitialized && this.field_75039_c instanceof WorldServer) {
            FlatGeneratorInfo settings;
            Map village;
            IChunkGenerator generator = FFDStructureTerrain.generator((WorldServer)this.field_75039_c);
            if (generator instanceof ChunkGeneratorFlat && (village = (Map)(settings = (FlatGeneratorInfo)ObfuscationReflectionHelper.getPrivateValue(ChunkGeneratorFlat.class, (Object)((ChunkGeneratorFlat)generator), (String)"field_82699_e")).func_82644_b().get("village")) != null && village.containsKey("distance")) {
                this.placementSpacing = MathHelper.func_82714_a((String)((String)village.get("distance")), (int)this.placementSpacing, (int)9);
            }
            this.spacingInitialized = true;
        }
        return this.placementSpacing;
    }

    void addTerrain(int chunkX, int chunkZ, FFDStructureBeard.Builder builder) {
        for (int nearbyX = chunkX - this.field_75040_a; nearbyX <= chunkX + this.field_75040_a; ++nearbyX) {
            for (int nearbyZ = chunkZ - this.field_75040_a; nearbyZ <= chunkZ + this.field_75040_a; ++nearbyZ) {
                StructureStart start = (StructureStart)this.field_75053_d.get(ChunkPos.func_77272_a((int)nearbyX, (int)nearbyZ));
                if (!(start instanceof FFDJigsawStructureStart)) continue;
                ((FFDJigsawStructureStart)start).addTerrain(builder);
            }
        }
    }

    static boolean isPlacementChunk(long seed, int chunkX, int chunkZ) {
        int regionZ;
        Random placement;
        int distance = Math.max(9, FFDConfig.modernVillageSpacing);
        int regionX = Math.floorDiv(chunkX, distance);
        return chunkX == regionX * distance + (placement = new Random((long)regionX * 341873128712L + (long)(regionZ = Math.floorDiv(chunkZ, distance)) * 132897987541L + seed + 10387312L)).nextInt(distance - 8) && chunkZ == regionZ * distance + placement.nextInt(distance - 8);
    }

    private static List<Biome> villageBiomes() {
        ArrayList<Biome> biomes = new ArrayList<Biome>(field_75055_e.size() + 1);
        biomes.addAll(field_75055_e);
        if (!biomes.contains(FFDBiomes.MEADOW)) {
            biomes.add(FFDBiomes.MEADOW);
        }
        if (!biomes.contains(Biomes.field_76774_n)) {
            biomes.add(Biomes.field_76774_n);
        }
        return biomes;
    }
}

