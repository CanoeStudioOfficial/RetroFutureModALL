/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraft.world.chunk.storage.ExtendedBlockStorage
 *  net.minecraft.world.gen.NoiseGeneratorOctaves
 *  net.minecraft.world.gen.NoiseGeneratorPerlin
 */
package xy177.farmersfuturedelight.common.world.terrain;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraft.world.gen.NoiseGeneratorOctaves;
import net.minecraft.world.gen.NoiseGeneratorPerlin;
import xy177.farmersfuturedelight.common.FFDCompat;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiome;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeData;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeSampler;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeZoomer;
import xy177.farmersfuturedelight.common.world.noise.FFDXoroshiroRandom;
import xy177.farmersfuturedelight.common.world.terrain.FFDBiomeTerrainBridge;
import xy177.farmersfuturedelight.common.world.terrain.FFDModernWorldgenData;
import xy177.farmersfuturedelight.common.worldgen.FFDModernStoneProvider;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public final class FFDModernSurfaceRules {
    private static final String RESOURCE_ROOT = "/assets/farmers_future_delight/worldgen/26_3/";
    private static final Rule NO_RULE = context -> null;
    private final World world;
    private final FFDModernWorldgenData data;
    private final FFDVerticalBiomeSampler verticalBiomeSampler;
    private final FFDModernStoneProvider stones;
    private final long biomeZoomSeed;
    private final Map<String, Rule> rules = new HashMap<String, Rule>();
    private final Map<String, Condition> conditions = new HashMap<String, Condition>();
    private final Map<String, IBlockState> blockStates = new HashMap<String, IBlockState>();
    private final IBlockState[] clayBands;
    private final FFDXoroshiroRandom.PositionalFactory deepslateRandom;
    private final Rule overworldRule;
    private final NoiseGeneratorPerlin legacySurfaceNoise;
    private final NoiseGeneratorPerlin frozenIceNoise;
    private final NoiseGeneratorPerlin frozenPillarNoise;

    public FFDModernSurfaceRules(World world, FFDModernWorldgenData data, FFDVerticalBiomeSampler verticalBiomeSampler, FFDModernStoneProvider stones) {
        this.world = world;
        this.data = data;
        this.verticalBiomeSampler = verticalBiomeSampler;
        this.stones = stones;
        this.biomeZoomSeed = FFDVerticalBiomeZoomer.obfuscateSeed(world.func_72905_C());
        this.clayBands = FFDModernSurfaceRules.generateClayBands(data.randomFromHashOf("minecraft:clay_bands"));
        this.deepslateRandom = data.positionalFactory("minecraft:deepslate");
        this.overworldRule = this.ruleReference("minecraft:overworld");
        Random legacyRandom = new Random(world.func_72905_C());
        new NoiseGeneratorOctaves(legacyRandom, 16);
        new NoiseGeneratorOctaves(legacyRandom, 16);
        new NoiseGeneratorOctaves(legacyRandom, 8);
        this.legacySurfaceNoise = new NoiseGeneratorPerlin(legacyRandom, 4);
        Random frozenRandom = new Random(world.func_72905_C());
        this.frozenIceNoise = new NoiseGeneratorPerlin(frozenRandom, 4);
        this.frozenPillarNoise = new NoiseGeneratorPerlin(frozenRandom, 1);
    }

    public IBlockState stoneStateAt(int x, int y, int z) {
        IBlockState deepslate = this.blockStates.get("minecraft:deepslate");
        return deepslate != null && this.isDeepslateAt(x, y, z) ? deepslate : Blocks.field_150348_b.func_176223_P();
    }

    public void apply(Chunk chunk, Biome[] biomes, FFDVerticalBiomeData verticalBiomes, FFDBiomeTerrainBridge terrainBridge, int startX, int startZ) {
        SurfaceStateReader stateReader = new SurfaceStateReader(chunk);
        int[] heights = FFDModernSurfaceRules.worldSurfaceHeights(stateReader);
        this.applyFrozenOceanTerrain(chunk, stateReader, terrainBridge, heights, startX, startZ);
        Context context = new Context(chunk, biomes, verticalBiomes, terrainBridge, heights, startX, startZ);
        for (int localX = 0; localX < 16; ++localX) {
            for (int localZ = 0; localZ < 16; ++localZ) {
                int top;
                context.updateXZ(localX, localZ);
                int stoneDepthAbove = 0;
                int waterHeight = Integer.MIN_VALUE;
                int nextCeilingStoneY = Integer.MAX_VALUE;
                for (int y = top = heights[FFDModernSurfaceRules.index(localX, localZ)] + 1; y >= -64; --y) {
                    IBlockState replacement;
                    IBlockState old = stateReader.get(localX, y, localZ);
                    if (FFDModernSurfaceRules.isAir(old)) {
                        stoneDepthAbove = 0;
                        waterHeight = Integer.MIN_VALUE;
                        continue;
                    }
                    if (FFDModernSurfaceRules.isFluid(old)) {
                        if (waterHeight != Integer.MIN_VALUE) continue;
                        waterHeight = y + 1;
                        continue;
                    }
                    if (nextCeilingStoneY >= y) {
                        nextCeilingStoneY = -4160;
                        for (int lookaheadY = y - 1; lookaheadY >= -65; --lookaheadY) {
                            IBlockState below = stateReader.get(localX, lookaheadY, localZ);
                            if (FFDModernSurfaceRules.isStoneLike(below)) continue;
                            nextCeilingStoneY = lookaheadY + 1;
                            break;
                        }
                    }
                    int stoneDepthBelow = y - nextCeilingStoneY + 1;
                    context.updateY(++stoneDepthAbove, stoneDepthBelow, waterHeight, y);
                    if (!this.isSurfaceBase(old) || (replacement = this.overworldRule.apply(context)) == null || replacement == old) continue;
                    this.setDirect(chunk, localX, y, localZ, replacement);
                }
            }
        }
    }

    private void applyFrozenOceanTerrain(Chunk chunk, SurfaceStateReader stateReader, FFDBiomeTerrainBridge terrainBridge, int[] heights, int startX, int startZ) {
        double[] surfaceNoise = this.legacySurfaceNoise.func_151599_a(null, (double)startX, (double)startZ, 16, 16, 0.0625, 0.0625, 1.0);
        int seaLevel = this.world.func_181545_F();
        for (int localX = 0; localX < 16; ++localX) {
            for (int localZ = 0; localZ < 16; ++localZ) {
                int top;
                double noiseValue;
                double iceNoise;
                int x = startX + localX;
                int z = startZ + localZ;
                if (!terrainBridge.matchesModernBiome(x, z, "minecraft:frozen_ocean") && !terrainBridge.matchesModernBiome(x, z, "minecraft:deep_frozen_ocean") || (iceNoise = Math.min(Math.abs(noiseValue = surfaceNoise[localZ * 16 + localX]), this.frozenIceNoise.func_151601_a((double)x * 0.1, (double)z * 0.1))) <= 1.8) continue;
                double upperIce = iceNoise * iceNoise * 1.2;
                upperIce = Math.min(upperIce, Math.ceil(Math.abs(this.frozenPillarNoise.func_151601_a((double)x * 0.09765625, (double)z * 0.09765625)) * 40.0) + 14.0);
                Biome biome = this.world.func_180494_b(new BlockPos(x, 63, z));
                BlockPos blockPos = new BlockPos(x, 63, z);
                if (biome.func_180626_a(blockPos) > 0.1f) {
                    upperIce -= 2.0;
                }
                if (upperIce <= 2.0) continue;
                double lowerIce = (double)seaLevel - upperIce - 7.0;
                upperIce += (double)seaLevel;
                Random random = new Random(this.world.func_72905_C() ^ (long)x * 341873128712L ^ (long)z * 132897987541L);
                random.nextDouble();
                int snowCapLimit = 2 + random.nextInt(4);
                int snowCapMinimumY = seaLevel + 18 + random.nextInt(10);
                int snowCaps = 0;
                int columnIndex = FFDModernSurfaceRules.index(localX, localZ);
                for (int y = top = Math.max(heights[columnIndex], (int)upperIce + 1); y >= -64; --y) {
                    IBlockState state = stateReader.get(localX, y, localZ);
                    if (FFDModernSurfaceRules.isAir(state) && y < (int)upperIce && random.nextDouble() > 0.01) {
                        this.setDirect(chunk, localX, y, localZ, Blocks.field_150403_cj.func_176223_P());
                        state = Blocks.field_150403_cj.func_176223_P();
                        heights[columnIndex] = Math.max(heights[columnIndex], y);
                    } else if (state.func_185904_a() == Material.field_151586_h && y > (int)lowerIce && y < seaLevel && lowerIce != 0.0 && random.nextDouble() > 0.15) {
                        this.setDirect(chunk, localX, y, localZ, Blocks.field_150403_cj.func_176223_P());
                        state = Blocks.field_150403_cj.func_176223_P();
                    }
                    if (state.func_177230_c() != Blocks.field_150403_cj || snowCaps > snowCapLimit || y <= snowCapMinimumY) continue;
                    this.setDirect(chunk, localX, y, localZ, Blocks.field_150433_aE.func_176223_P());
                    ++snowCaps;
                }
            }
        }
    }

    private Rule parseRule(JsonElement element) {
        String type;
        if (element.isJsonPrimitive()) {
            return this.ruleReference(element.getAsString());
        }
        JsonObject json = element.getAsJsonObject();
        switch (type = FFDModernSurfaceRules.pathOf(json.get("type").getAsString())) {
            case "sequence": {
                JsonArray sequence = json.getAsJsonArray("sequence");
                ArrayList<Rule> parsed = new ArrayList<Rule>(sequence.size());
                for (JsonElement child : sequence) {
                    parsed.add(this.parseRule(child));
                }
                return context -> {
                    for (Rule rule : parsed) {
                        IBlockState state = rule.apply(context);
                        if (state == null) continue;
                        return state;
                    }
                    return null;
                };
            }
            case "condition": {
                Condition condition = this.parseCondition(json.get("if_true"));
                Rule nested = this.parseRule(json.get("then_run"));
                return context -> condition.test(context) ? nested.apply(context) : null;
            }
            case "block": {
                IBlockState state = this.resolveBlockState(json.getAsJsonObject("result_state"));
                return state == null ? NO_RULE : context -> state;
            }
            case "bandlands": {
                return context -> this.band(context.blockX, context.blockY, context.blockZ);
            }
        }
        throw new IllegalArgumentException("Unsupported 26.3 material rule: " + type);
    }

    private Condition parseCondition(JsonElement element) {
        String type;
        if (element.isJsonPrimitive()) {
            return this.conditionReference(element.getAsString());
        }
        JsonObject json = element.getAsJsonObject();
        switch (type = FFDModernSurfaceRules.pathOf(json.get("type").getAsString())) {
            case "biome": {
                HashSet<String> targets = new HashSet<String>();
                JsonElement target = json.get("biome_is");
                if (target.isJsonArray()) {
                    for (JsonElement entry : target.getAsJsonArray()) {
                        targets.add(FFDModernSurfaceRules.normalizeId(entry.getAsString()));
                    }
                } else {
                    targets.add(FFDModernSurfaceRules.normalizeId(target.getAsString()));
                }
                return context -> context.matchesAnyBiome(targets);
            }
            case "noise_threshold": {
                String noise = FFDModernSurfaceRules.normalizeId(json.get("noise").getAsString());
                double min = json.get("min_threshold").getAsDouble();
                double max = json.get("max_threshold").getAsDouble();
                boolean is3d = json.has("is_3d") && json.get("is_3d").getAsBoolean();
                return context -> {
                    double value = context.noise(noise, is3d);
                    return value >= min && value <= max;
                };
            }
            case "y_above": {
                int anchor = this.resolveAnchor(json.getAsJsonObject("anchor"));
                int multiplier = json.get("surface_depth_multiplier").getAsInt();
                boolean addStoneDepth = json.get("add_stone_depth").getAsBoolean();
                return context -> context.blockY + (addStoneDepth ? context.stoneDepthAbove : 0) >= anchor + context.surfaceDepth * multiplier;
            }
            case "water": {
                int offset = json.get("offset").getAsInt();
                int multiplier = json.get("surface_depth_multiplier").getAsInt();
                boolean addStoneDepth = json.get("add_stone_depth").getAsBoolean();
                return context -> context.waterHeight == Integer.MIN_VALUE || context.blockY + (addStoneDepth ? context.stoneDepthAbove : 0) >= context.waterHeight + offset + context.surfaceDepth * multiplier;
            }
            case "stone_depth": {
                int offset = json.get("offset").getAsInt();
                boolean addSurfaceDepth = json.get("add_surface_depth").getAsBoolean();
                int secondaryRange = json.get("secondary_depth_range").getAsInt();
                boolean ceiling = "ceiling".equals(FFDModernSurfaceRules.pathOf(json.get("surface_type").getAsString()));
                return context -> {
                    int stoneDepth = ceiling ? context.stoneDepthBelow : context.stoneDepthAbove;
                    int surfaceDepth = addSurfaceDepth ? context.surfaceDepth : 0;
                    int secondaryDepth = secondaryRange == 0 ? 0 : (int)((context.surfaceSecondary + 1.0) * 0.5 * (double)secondaryRange);
                    return stoneDepth <= 1 + offset + surfaceDepth + secondaryDepth;
                };
            }
            case "vertical_gradient": {
                String randomName = FFDModernSurfaceRules.normalizeId(json.get("random_name").getAsString());
                if ("minecraft:deepslate".equals(randomName)) {
                    return context -> this.isDeepslateAt(context.blockX, context.blockY, context.blockZ);
                }
                int trueAtAndBelow = this.resolveAnchor(json.getAsJsonObject("true_at_and_below"));
                int falseAtAndAbove = this.resolveAnchor(json.getAsJsonObject("false_at_and_above"));
                FFDXoroshiroRandom.PositionalFactory randomFactory = this.data.positionalFactory(randomName);
                return context -> {
                    if (context.blockY <= trueAtAndBelow) {
                        return true;
                    }
                    if (context.blockY >= falseAtAndAbove) {
                        return false;
                    }
                    double probability = (double)(falseAtAndAbove - context.blockY) / (double)(falseAtAndAbove - trueAtAndBelow);
                    return (double)randomFactory.at(context.blockX, context.blockY, context.blockZ).nextFloat() < probability;
                };
            }
            case "not": {
                Condition inverted = this.parseCondition(json.get("invert"));
                return context -> !inverted.test(context);
            }
            case "above_preliminary_surface": {
                return context -> context.blockY >= context.minSurfaceLevel;
            }
            case "hole": {
                return context -> context.surfaceDepth <= 0;
            }
            case "steep": {
                return rec$ -> rec$.isSteep();
            }
            case "temperature": {
                return context -> context.biome.func_180626_a(new BlockPos(context.blockX, context.blockY, context.blockZ)) < 0.15f;
            }
        }
        throw new IllegalArgumentException("Unsupported 26.3 material condition: " + type);
    }

    private Rule ruleReference(String id) {
        String normalized = FFDModernSurfaceRules.normalizeId(id);
        if (normalized.contains("sulfur")) {
            return NO_RULE;
        }
        if ("minecraft:overworld/biome_surface/default".equals(normalized)) {
            return context -> context.stoneDepthAbove == 1 && context.notUnderwater() ? context.defaultTopState() : context.defaultFillerState();
        }
        if ("minecraft:overworld/under_biome_surface/default".equals(normalized)) {
            return rec$ -> rec$.defaultFillerState();
        }
        Rule cached = this.rules.get(normalized);
        if (cached != null) {
            return cached;
        }
        Rule parsed = this.parseRule(this.loadJson("material_rule/" + FFDModernSurfaceRules.pathOf(normalized) + ".json"));
        this.rules.put(normalized, parsed);
        return parsed;
    }

    private Condition conditionReference(String id) {
        String normalized = FFDModernSurfaceRules.normalizeId(id);
        Condition cached = this.conditions.get(normalized);
        if (cached != null) {
            return cached;
        }
        Condition parsed = this.parseCondition(this.loadJson("material_condition/" + FFDModernSurfaceRules.pathOf(normalized) + ".json"));
        this.conditions.put(normalized, parsed);
        return parsed;
    }

    @Nullable
    private IBlockState resolveBlockState(JsonObject json) {
        IBlockState state;
        String id = FFDModernSurfaceRules.normalizeId(json.get("Name").getAsString());
        IBlockState cached = this.blockStates.get(id);
        if (cached != null) {
            return cached;
        }
        switch (FFDModernSurfaceRules.pathOf(id)) {
            case "air": {
                state = Blocks.field_150350_a.func_176223_P();
                break;
            }
            case "bedrock": {
                state = Blocks.field_150357_h.func_176223_P();
                break;
            }
            case "stone": {
                state = Blocks.field_150348_b.func_176223_P();
                break;
            }
            case "grass_block": {
                state = Blocks.field_150349_c.func_176223_P();
                break;
            }
            case "dirt": {
                state = Blocks.field_150346_d.func_176223_P();
                break;
            }
            case "coarse_dirt": {
                state = Blocks.field_150346_d.func_176203_a(1);
                break;
            }
            case "podzol": {
                state = Blocks.field_150346_d.func_176203_a(2);
                break;
            }
            case "mycelium": {
                state = Blocks.field_150391_bh.func_176223_P();
                break;
            }
            case "gravel": {
                state = Blocks.field_150351_n.func_176223_P();
                break;
            }
            case "sand": {
                state = Blocks.field_150354_m.func_176223_P();
                break;
            }
            case "red_sand": {
                state = Blocks.field_150354_m.func_176203_a(1);
                break;
            }
            case "sandstone": {
                state = Blocks.field_150322_A.func_176223_P();
                break;
            }
            case "red_sandstone": {
                state = Blocks.field_180395_cM.func_176223_P();
                break;
            }
            case "terracotta": {
                state = Blocks.field_150405_ch.func_176223_P();
                break;
            }
            case "white_terracotta": {
                state = FFDModernSurfaceRules.dyedTerracotta(0);
                break;
            }
            case "orange_terracotta": {
                state = FFDModernSurfaceRules.dyedTerracotta(1);
                break;
            }
            case "snow_block": {
                state = Blocks.field_150433_aE.func_176223_P();
                break;
            }
            case "ice": {
                state = Blocks.field_150432_aD.func_176223_P();
                break;
            }
            case "packed_ice": {
                state = Blocks.field_150403_cj.func_176223_P();
                break;
            }
            case "water": {
                state = Blocks.field_150355_j.func_176223_P();
                break;
            }
            case "deepslate": {
                state = this.stones.deepslate();
                break;
            }
            case "calcite": {
                state = FFDItems.isBlockRegistered(FFDBlocks.CALCITE) ? FFDBlocks.CALCITE.func_176223_P() : FFDCompat.getExternalBlockState(FFDCompat.Feature.AMETHYST, "calcite");
                break;
            }
            case "mud": {
                state = FFDBlocks.MUD.func_176223_P();
                break;
            }
            case "powder_snow": {
                state = FFDItems.isBlockRegistered(FFDBlocks.POWDER_SNOW) ? FFDBlocks.POWDER_SNOW.func_176223_P() : FFDCompat.getExternalBlockState(FFDCompat.Feature.POWDER_SNOW, "powder_snow");
                break;
            }
            case "sulfur": 
            case "cinnabar": {
                state = null;
                break;
            }
            default: {
                state = FFDModernSurfaceRules.registryState(id);
            }
        }
        if (state != null) {
            this.blockStates.put(id, state);
        }
        return state;
    }

    private boolean isDeepslateAt(int x, int y, int z) {
        int minimum = FFDConfig.deepslateTransitionMinY;
        int maximum = FFDConfig.deepslateTransitionMaxY;
        if (y <= minimum) {
            return true;
        }
        if (y >= maximum || maximum <= minimum) {
            return false;
        }
        double probability = (double)(maximum - y) / (double)(maximum - minimum);
        return (double)this.deepslateRandom.at(x, y, z).nextFloat() < probability;
    }

    private boolean isSurfaceBase(IBlockState state) {
        if (state.func_177230_c() == Blocks.field_150348_b) {
            return true;
        }
        return this.stones.isDeepBase(state);
    }

    @Nullable
    private static IBlockState optionalState(String ... ids) {
        for (String id : ids) {
            IBlockState state = FFDModernSurfaceRules.registryState(id);
            if (state == null) continue;
            return state;
        }
        return null;
    }

    @Nullable
    private static IBlockState registryState(String id) {
        ResourceLocation key = new ResourceLocation(id);
        Block block = (Block)Block.field_149771_c.func_82594_a((Object)key);
        ResourceLocation registered = (ResourceLocation)Block.field_149771_c.func_177774_c((Object)block);
        return key.equals((Object)registered) ? block.func_176223_P() : null;
    }

    private IBlockState band(int x, int y, int z) {
        int offset = (int)Math.round(this.data.sampleNoise("minecraft:clay_bands_offset", x, 0, z) * 4.0);
        return this.clayBands[Math.floorMod(y + offset, this.clayBands.length)];
    }

    private static IBlockState[] generateClayBands(FFDXoroshiroRandom random) {
        IBlockState terracotta = Blocks.field_150405_ch.func_176223_P();
        Object[] bands = new IBlockState[192];
        Arrays.fill(bands, terracotta);
        for (int i = 0; i < bands.length; ++i) {
            if ((i += random.nextInt(5) + 1) >= bands.length) continue;
            bands[i] = FFDModernSurfaceRules.dyedTerracotta(1);
        }
        FFDModernSurfaceRules.makeBands(random, (IBlockState[])bands, 1, FFDModernSurfaceRules.dyedTerracotta(4));
        FFDModernSurfaceRules.makeBands(random, (IBlockState[])bands, 2, FFDModernSurfaceRules.dyedTerracotta(12));
        FFDModernSurfaceRules.makeBands(random, (IBlockState[])bands, 1, FFDModernSurfaceRules.dyedTerracotta(14));
        int whiteBandCount = 9 + random.nextInt(7);
        int i = 0;
        for (int start = 0; i < whiteBandCount && start < bands.length; ++i, start += random.nextInt(16) + 4) {
            bands[start] = FFDModernSurfaceRules.dyedTerracotta(0);
            if (start - 1 > 0 && random.nextBoolean()) {
                bands[start - 1] = FFDModernSurfaceRules.dyedTerracotta(8);
            }
            if (start + 1 >= bands.length || !random.nextBoolean()) continue;
            bands[start + 1] = FFDModernSurfaceRules.dyedTerracotta(8);
        }
        return bands;
    }

    private static void makeBands(FFDXoroshiroRandom random, IBlockState[] bands, int baseWidth, IBlockState state) {
        int count = 6 + random.nextInt(10);
        for (int i = 0; i < count; ++i) {
            int width = baseWidth + random.nextInt(3);
            int start = random.nextInt(bands.length);
            for (int p = 0; start + p < bands.length && p < width; ++p) {
                bands[start + p] = state;
            }
        }
    }

    private static IBlockState dyedTerracotta(int metadata) {
        return Blocks.field_150406_ce.func_176203_a(metadata);
    }

    private int resolveAnchor(JsonObject anchor) {
        if (anchor.has("absolute")) {
            return anchor.get("absolute").getAsInt();
        }
        if (anchor.has("above_bottom")) {
            return -64 + anchor.get("above_bottom").getAsInt();
        }
        if (anchor.has("below_top")) {
            return 319 - anchor.get("below_top").getAsInt();
        }
        throw new IllegalArgumentException("Unsupported vertical anchor: " + anchor);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private JsonElement loadJson(String path) {
        String resource = RESOURCE_ROOT + path;
        try (InputStream stream = FFDModernSurfaceRules.class.getResourceAsStream(resource);){
            if (stream == null) {
                throw new IllegalArgumentException("Missing bundled 26.3 material resource: " + resource);
            }
            JsonElement jsonElement = new JsonParser().parse((Reader)new InputStreamReader(stream, StandardCharsets.UTF_8));
            return jsonElement;
        }
        catch (IOException exception) {
            throw new IllegalStateException("Failed to read bundled 26.3 material resource: " + resource, exception);
        }
    }

    private static int[] worldSurfaceHeights(SurfaceStateReader stateReader) {
        int[] heights = new int[256];
        int maxY = 319;
        for (int localX = 0; localX < 16; ++localX) {
            for (int localZ = 0; localZ < 16; ++localZ) {
                int height = -65;
                for (int y = maxY; y >= -64; --y) {
                    if (FFDModernSurfaceRules.isAir(stateReader.get(localX, y, localZ))) continue;
                    height = y;
                    break;
                }
                heights[FFDModernSurfaceRules.index((int)localX, (int)localZ)] = height;
            }
        }
        return heights;
    }

    private void setDirect(Chunk chunk, int localX, int y, int localZ, IBlockState state) {
        int storageIndex = FFDHeightHooks.storageIndex(y, this.world);
        ExtendedBlockStorage[] storage = chunk.func_76587_i();
        if (storageIndex < 0 || storageIndex >= storage.length) {
            return;
        }
        ExtendedBlockStorage section = storage[storageIndex];
        if (section == Chunk.field_186036_a) {
            storage[storageIndex] = section = new ExtendedBlockStorage(y >> 4 << 4, this.world.field_73011_w.func_191066_m());
        }
        section.func_177484_a(localX, y & 0xF, localZ, state);
    }

    private static boolean isAir(IBlockState state) {
        return state == null || state.func_177230_c() == Blocks.field_150350_a;
    }

    private static boolean isFluid(IBlockState state) {
        if (state == null) {
            return false;
        }
        Block block = state.func_177230_c();
        return block == Blocks.field_150355_j || block == Blocks.field_150358_i || block == Blocks.field_150353_l || block == Blocks.field_150356_k;
    }

    private static boolean isStoneLike(IBlockState state) {
        return !FFDModernSurfaceRules.isAir(state) && !FFDModernSurfaceRules.isFluid(state);
    }

    private static int index(int localX, int localZ) {
        return localX + (localZ << 4);
    }

    private static String normalizeId(String id) {
        return id.indexOf(58) >= 0 ? id : "minecraft:" + id;
    }

    private static String pathOf(String id) {
        int separator = id.indexOf(58);
        return separator >= 0 ? id.substring(separator + 1) : id;
    }

    private static double lerp(double amount, double first, double second) {
        return first + amount * (second - first);
    }

    private static long chunkKey(int chunkX, int chunkZ) {
        return (long)chunkX & 0xFFFFFFFFL | (long)chunkZ << 32;
    }

    private final class Context {
        private final Chunk chunk;
        private final Biome[] biomes;
        private final FFDVerticalBiomeData verticalBiomes;
        private final FFDBiomeTerrainBridge terrainBridge;
        private final int[] heights;
        private final int[] preliminarySurfaceCache = new int[4];
        private final Map<Long, FFDVerticalBiomeData> verticalBiomeChunks = new HashMap<Long, FFDVerticalBiomeData>();
        private final FFDVerticalBiomeZoomer.Source verticalBiomeSource;
        private final int startX;
        private final int startZ;
        private final Map<String, Double> noise2d = new HashMap<String, Double>();
        private final Map<String, Double> noise3d = new HashMap<String, Double>();
        private final Map<String, Boolean> modernBiomeMatches = new HashMap<String, Boolean>();
        private int localX;
        private int localZ;
        private int blockX;
        private int blockZ;
        private int blockY;
        private int surfaceDepth;
        private double surfaceSecondary;
        private int minSurfaceLevel;
        private int waterHeight;
        private int stoneDepthBelow;
        private int stoneDepthAbove;
        private Biome biome;
        private String biomeId;
        private FFDVerticalBiome verticalBiome;
        private int preliminarySurfaceCellX = Integer.MIN_VALUE;
        private int preliminarySurfaceCellZ = Integer.MIN_VALUE;

        private Context(Chunk chunk, Biome[] biomes, FFDVerticalBiomeData verticalBiomes, FFDBiomeTerrainBridge terrainBridge, int[] heights, int startX, int startZ) {
            this.chunk = chunk;
            this.biomes = biomes;
            this.verticalBiomes = verticalBiomes;
            this.terrainBridge = terrainBridge;
            this.heights = heights;
            this.startX = startX;
            this.startZ = startZ;
            this.verticalBiomeChunks.put(FFDModernSurfaceRules.chunkKey(startX >> 4, startZ >> 4), verticalBiomes);
            this.verticalBiomeSource = this::rawVerticalBiome;
        }

        private void updateXZ(int localX, int localZ) {
            this.localX = localX;
            this.localZ = localZ;
            this.blockX = this.startX + localX;
            this.blockZ = this.startZ + localZ;
            this.biome = this.biomes[FFDModernSurfaceRules.index(localX, localZ)];
            ResourceLocation registryName = this.biome.getRegistryName();
            this.biomeId = registryName == null ? "" : registryName.toString();
            this.noise2d.clear();
            this.noise3d.clear();
            this.modernBiomeMatches.clear();
            double surface = FFDModernSurfaceRules.this.data.sampleNoise("minecraft:surface", this.blockX, 0, this.blockZ);
            this.surfaceDepth = (int)(surface * 2.75 + 3.0 + FFDModernSurfaceRules.this.data.positionalRandomAt(this.blockX, 0, this.blockZ).nextDouble() * 0.25);
            this.surfaceSecondary = FFDModernSurfaceRules.this.data.sampleNoise("minecraft:surface_secondary", this.blockX, 0, this.blockZ);
            this.minSurfaceLevel = this.interpolatedPreliminarySurface(this.blockX, this.blockZ) + this.surfaceDepth - 8;
        }

        private void updateY(int stoneDepthAbove, int stoneDepthBelow, int waterHeight, int blockY) {
            this.stoneDepthAbove = stoneDepthAbove;
            this.stoneDepthBelow = stoneDepthBelow;
            this.waterHeight = waterHeight;
            this.blockY = blockY;
            this.verticalBiome = null;
            this.noise3d.clear();
        }

        private FFDVerticalBiome sampledVerticalBiome() {
            if (this.verticalBiome == null) {
                this.verticalBiome = FFDVerticalBiomeZoomer.getBiome(FFDModernSurfaceRules.this.biomeZoomSeed, this.blockX, this.blockY, this.blockZ, this.verticalBiomeSource);
            }
            return this.verticalBiome;
        }

        private FFDVerticalBiome rawVerticalBiome(int quartX, int quartY, int quartZ) {
            int chunkZ;
            int chunkX = Math.floorDiv(quartX, 4);
            long key = FFDModernSurfaceRules.chunkKey(chunkX, chunkZ = Math.floorDiv(quartZ, 4));
            FFDVerticalBiomeData data = this.verticalBiomeChunks.get(key);
            if (data == null) {
                data = FFDModernSurfaceRules.this.verticalBiomeSampler.sampleChunk(chunkX, chunkZ);
                this.verticalBiomeChunks.put(key, data);
            }
            return data.get(quartX * 4, quartY * 4, quartZ * 4);
        }

        private int interpolatedPreliminarySurface(int x, int z) {
            int cellX = x >> 4;
            int cellZ = z >> 4;
            if (cellX != this.preliminarySurfaceCellX || cellZ != this.preliminarySurfaceCellZ) {
                this.preliminarySurfaceCellX = cellX;
                this.preliminarySurfaceCellZ = cellZ;
                int cornerX = cellX << 4;
                int cornerZ = cellZ << 4;
                this.preliminarySurfaceCache[0] = FFDModernSurfaceRules.this.data.preliminarySurfaceLevel(cornerX, cornerZ);
                this.preliminarySurfaceCache[1] = FFDModernSurfaceRules.this.data.preliminarySurfaceLevel(cornerX + 16, cornerZ);
                this.preliminarySurfaceCache[2] = FFDModernSurfaceRules.this.data.preliminarySurfaceLevel(cornerX, cornerZ + 16);
                this.preliminarySurfaceCache[3] = FFDModernSurfaceRules.this.data.preliminarySurfaceLevel(cornerX + 16, cornerZ + 16);
            }
            double fractionX = (float)(x & 0xF) / 16.0f;
            double fractionZ = (float)(z & 0xF) / 16.0f;
            double north = FFDModernSurfaceRules.lerp(fractionX, this.preliminarySurfaceCache[0], this.preliminarySurfaceCache[1]);
            double south = FFDModernSurfaceRules.lerp(fractionX, this.preliminarySurfaceCache[2], this.preliminarySurfaceCache[3]);
            return (int)Math.floor(FFDModernSurfaceRules.lerp(fractionZ, north, south));
        }

        private double noise(String id, boolean is3d) {
            Map<String, Double> cache = is3d ? this.noise3d : this.noise2d;
            Double value = cache.get(id);
            if (value == null) {
                value = FFDModernSurfaceRules.this.data.sampleNoise(id, this.blockX, is3d ? this.blockY : 0, this.blockZ);
                cache.put(id, value);
            }
            return value;
        }

        private boolean notUnderwater() {
            return this.waterHeight == Integer.MIN_VALUE || this.blockY >= this.waterHeight - 1;
        }

        private IBlockState defaultTopState() {
            return this.sampledVerticalBiome() == FFDVerticalBiome.MEADOW ? Blocks.field_150349_c.func_176223_P() : this.biome.field_76752_A;
        }

        private IBlockState defaultFillerState() {
            return this.sampledVerticalBiome() == FFDVerticalBiome.MEADOW ? Blocks.field_150346_d.func_176223_P() : this.biome.field_76753_B;
        }

        private boolean isSteep() {
            int east;
            int north = this.heights[FFDModernSurfaceRules.index(this.localX, Math.max(this.localZ - 1, 0))];
            int south = this.heights[FFDModernSurfaceRules.index(this.localX, Math.min(this.localZ + 1, 15))];
            if (south >= north + 4) {
                return true;
            }
            int west = this.heights[FFDModernSurfaceRules.index(Math.max(this.localX - 1, 0), this.localZ)];
            return west >= (east = this.heights[FFDModernSurfaceRules.index(Math.min(this.localX + 1, 15), this.localZ)]) + 4;
        }

        private boolean matchesAnyBiome(Set<String> targets) {
            for (String target : targets) {
                if (!this.matchesBiome(target)) continue;
                return true;
            }
            return false;
        }

        private boolean matchesBiome(String target) {
            if (target.contains("sulfur")) {
                return false;
            }
            FFDVerticalBiome targetBiome = this.verticalBiome(target);
            if (targetBiome != null) {
                return this.sampledVerticalBiome() == targetBiome;
            }
            if (!target.startsWith("minecraft:")) {
                return target.equals(this.biomeId);
            }
            Boolean matches = this.modernBiomeMatches.get(target);
            if (matches == null) {
                matches = this.terrainBridge.matchesModernBiome(this.blockX, this.blockZ, target);
                this.modernBiomeMatches.put(target, matches);
            }
            return matches;
        }

        @Nullable
        private FFDVerticalBiome verticalBiome(String target) {
            if (!target.startsWith("minecraft:")) {
                return null;
            }
            switch (FFDModernSurfaceRules.pathOf(target)) {
                case "lush_caves": {
                    return FFDVerticalBiome.LUSH_CAVES;
                }
                case "dripstone_caves": {
                    return FFDVerticalBiome.DRIPSTONE_CAVES;
                }
                case "meadow": {
                    return FFDVerticalBiome.MEADOW;
                }
                case "grove": {
                    return FFDVerticalBiome.GROVE;
                }
                case "snowy_slopes": {
                    return FFDVerticalBiome.SNOWY_SLOPES;
                }
                case "jagged_peaks": {
                    return FFDVerticalBiome.JAGGED_PEAKS;
                }
                case "frozen_peaks": {
                    return FFDVerticalBiome.FROZEN_PEAKS;
                }
                case "stony_peaks": {
                    return FFDVerticalBiome.STONY_PEAKS;
                }
            }
            return null;
        }
    }

    private static interface Condition {
        public boolean test(Context var1);
    }

    private static interface Rule {
        @Nullable
        public IBlockState apply(Context var1);
    }

    private static final class SurfaceStateReader {
        private static final int SECTION_COUNT = 24;
        private final ExtendedBlockStorage[] sections = new ExtendedBlockStorage[24];

        private SurfaceStateReader(Chunk chunk) {
            ExtendedBlockStorage[] storage = chunk.func_76587_i();
            for (int logicalSection = 0; logicalSection < 24; ++logicalSection) {
                int y = -64 + (logicalSection << 4);
                int storageIndex = FFDHeightHooks.storageIndexForChunk(y, chunk);
                if (storageIndex < 0 || storageIndex >= storage.length) continue;
                this.sections[logicalSection] = storage[storageIndex];
            }
        }

        private IBlockState get(int localX, int y, int localZ) {
            int logicalSection = y - -64 >> 4;
            if (logicalSection < 0 || logicalSection >= this.sections.length) {
                return Blocks.field_150350_a.func_176223_P();
            }
            ExtendedBlockStorage section = this.sections[logicalSection];
            return section == Chunk.field_186036_a ? Blocks.field_150350_a.func_176223_P() : section.func_177485_a(localX, y & 0xF, localZ);
        }
    }
}

