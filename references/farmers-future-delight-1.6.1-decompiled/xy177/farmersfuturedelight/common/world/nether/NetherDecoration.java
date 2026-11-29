/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.world.nether;

import com.google.common.collect.ImmutableSet;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.api.biome.VerticalBiomeDefinition;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiome;
import xy177.farmersfuturedelight.common.world.nether.NetherBiomeFeatures;
import xy177.farmersfuturedelight.common.world.nether.NetherBiomeSource;
import xy177.farmersfuturedelight.common.world.nether.NetherFeaturePlacement;
import xy177.farmersfuturedelight.common.world.nether.NetherFeatureRandom;
import xy177.farmersfuturedelight.common.world.nether.NetherMaterialNoise;

final class NetherDecoration {
    private static final FFDVerticalBiome[] BIOMES = new FFDVerticalBiome[]{FFDVerticalBiome.NETHER_WASTES, FFDVerticalBiome.SOUL_SAND_VALLEY, FFDVerticalBiome.CRIMSON_FOREST, FFDVerticalBiome.WARPED_FOREST, FFDVerticalBiome.BASALT_DELTAS};
    private static final Set<String> API_FEATURES = ImmutableSet.of((Object)"basalt_pillar", (Object)"basalt_blobs", (Object)"blackstone_blobs", (Object)"delta", (Object)"large_basalt_columns", (Object)"small_basalt_columns", (Object[])new String[]{"ore_gold_nether", "ore_gold_deltas", "ore_soul_sand", "patch_crimson_roots", "patch_soul_fire", "spring_delta"});
    private final Map<FFDVerticalBiome, Set<String>> biomeFeatures = new HashMap<FFDVerticalBiome, Set<String>>();
    private final List<List<String>> steps = new ArrayList<List<String>>();
    private final Map<String, NetherFeaturePlacement.Feature> features = new HashMap<String, NetherFeaturePlacement.Feature>();
    private final World world;
    private final NetherBiomeSource biomes;

    NetherDecoration(World world, NetherBiomeSource biomes, boolean apiNether) {
        this.world = world;
        this.biomes = biomes;
        ArrayList lists = new ArrayList();
        for (FFDVerticalBiome biome : BIOMES) {
            JsonArray jsonArray = NetherMaterialNoise.resource("biome/" + biome.registryPath()).getAsJsonArray("features");
            HashSet<String> names = new HashSet<String>();
            Iterator biomeSteps = new ArrayList();
            for (JsonElement element : jsonArray) {
                ArrayList<String> entries = new ArrayList<String>();
                for (JsonElement feature : element.getAsJsonArray()) {
                    String name = NetherFeaturePlacement.path(feature.getAsString());
                    if (apiNether && !API_FEATURES.contains(name)) continue;
                    entries.add(name);
                    names.add(name);
                }
                biomeSteps.add(entries);
            }
            lists.add(biomeSteps);
            this.biomeFeatures.put(biome, names);
        }
        NetherFeaturePlacement compiler = new NetherFeaturePlacement();
        for (int step = 0; step < 10; ++step) {
            LinkedHashMap<String, Set> dependencies = new LinkedHashMap<String, Set>();
            for (List list : lists) {
                if (step >= list.size()) continue;
                String previous = null;
                for (String name : (List)list.get(step)) {
                    Set incoming = dependencies.computeIfAbsent(name, ignored -> new LinkedHashSet());
                    if (previous != null) {
                        incoming.add(previous);
                    }
                    previous = name;
                }
            }
            LinkedHashMap<String, Set<String>> outgoing = new LinkedHashMap<String, Set<String>>();
            for (String name : dependencies.keySet()) {
                outgoing.put(name, new LinkedHashSet());
            }
            for (Map.Entry entry : dependencies.entrySet()) {
                for (String previous : (Set)entry.getValue()) {
                    ((Set)outgoing.get(previous)).add(entry.getKey());
                }
            }
            ArrayList<String> arrayList = new ArrayList<String>();
            HashSet<String> visited = new HashSet<String>();
            HashSet<String> visiting = new HashSet<String>();
            for (String name : outgoing.keySet()) {
                NetherDecoration.visit(name, outgoing, visited, visiting, arrayList);
            }
            Collections.reverse(arrayList);
            for (String name : arrayList) {
                if (this.features.containsKey(name)) continue;
                this.features.put(name, compiler.placed(NetherMaterialNoise.resource("placed_feature/" + name)));
            }
            this.steps.add(arrayList);
        }
    }

    private static void visit(String name, Map<String, Set<String>> outgoing, Set<String> visited, Set<String> visiting, List<String> ordered) {
        if (visited.contains(name)) {
            return;
        }
        if (!visiting.add(name)) {
            throw new IllegalStateException("Cyclic Nether feature ordering: " + name);
        }
        for (String next : outgoing.get(name)) {
            NetherDecoration.visit(next, outgoing, visited, visiting, ordered);
        }
        visiting.remove(name);
        visited.add(name);
        ordered.add(name);
    }

    void generate(int chunkX, int chunkZ) {
        NetherFeatureRandom random = new NetherFeatureRandom(0L);
        long seed = random.decorationSeed(this.world.func_72905_C(), chunkX * 16, chunkZ * 16);
        BlockPos origin = new BlockPos(chunkX * 16 + 8, 0, chunkZ * 16 + 8);
        for (int step = 0; step < this.steps.size(); ++step) {
            List<String> names = this.steps.get(step);
            for (int index = 0; index < names.size(); ++index) {
                String name = names.get(index);
                random.setSeed(seed + (long)index + (long)step * 10000L);
                this.features.get(name).place(new NetherFeaturePlacement.Context(this.world, this.biomes, name, this.biomeFeatures), random, origin);
            }
            if (step == 2) {
                NetherBiomeFeatures.generate(this.world, this.biomes, chunkX, chunkZ, VerticalBiomeDefinition.Stage.LOCAL_MODIFICATIONS);
            }
            if (step == 7) {
                NetherBiomeFeatures.generate(this.world, this.biomes, chunkX, chunkZ, VerticalBiomeDefinition.Stage.UNDERGROUND_DECORATION);
            }
            if (step != 9) continue;
            NetherBiomeFeatures.generate(this.world, this.biomes, chunkX, chunkZ, VerticalBiomeDefinition.Stage.VEGETATION);
        }
    }
}

