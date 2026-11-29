/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.BlockPos
 */
package xy177.farmersfuturedelight.common.world.nether;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import xy177.farmersfuturedelight.common.world.nether.NetherFeaturePlacement;
import xy177.farmersfuturedelight.common.world.nether.NetherOreFeature;
import xy177.farmersfuturedelight.common.worldgen.WorldGenHugeFungus;

final class NetherFeatures {
    private NetherFeatures() {
    }

    static NetherFeaturePlacement.Feature compile(JsonObject definition, NetherFeaturePlacement compiler) {
        String type;
        switch (type = NetherFeaturePlacement.path(definition.get("type").getAsString())) {
            case "simple_block": {
                NetherFeaturePlacement.StateProvider provider = compiler.provider(definition.get("to_place"));
                return (context, random, pos) -> {
                    IBlockState state = provider.get(context, random, pos);
                    if (state != null && state.func_177230_c().func_176196_c(context.world, pos)) {
                        context.set(pos, state);
                    }
                };
            }
            case "overlay": {
                ArrayList<NetherFeaturePlacement.Feature> features = new ArrayList<NetherFeaturePlacement.Feature>();
                for (JsonElement feature : definition.getAsJsonArray("features")) {
                    features.add(compiler.placed(feature.getAsJsonObject()));
                }
                return (context, random, pos) -> {
                    for (NetherFeaturePlacement.Feature feature : features) {
                        feature.place(context, random, pos);
                    }
                };
            }
            case "weighted_random_selector": {
                ArrayList<NetherFeaturePlacement.Feature> features = new ArrayList<NetherFeaturePlacement.Feature>();
                ArrayList<Integer> weights = new ArrayList<Integer>();
                for (JsonElement element : definition.getAsJsonArray("features")) {
                    JsonObject entry = element.getAsJsonObject();
                    features.add(compiler.placed(entry.getAsJsonObject("data")));
                    weights.add(entry.get("weight").getAsInt());
                }
                return (context, random, pos) -> ((NetherFeaturePlacement.Feature)features.get(NetherFeaturePlacement.weighted(random, weights))).place(context, random, pos);
            }
            case "huge_fungus": {
                boolean warped = definition.get("valid_base_block").getAsString().endsWith("warped_nylium");
                return (context, random, pos) -> new WorldGenHugeFungus(warped).func_180709_b(context.world, random, pos);
            }
            case "single_block_pillar": {
                return NetherFeatures.pillar(definition, compiler);
            }
            case "projected_random_patchy_square": {
                return NetherFeatures.projectedSquare(definition, compiler);
            }
            case "random_neighbor_spread": {
                return NetherFeatures.neighborSpread(definition, compiler);
            }
            case "block_column": {
                return NetherFeatures.blockColumn(definition, compiler);
            }
            case "stepped_column_cluster": {
                return NetherFeatures.columns(definition, compiler);
            }
            case "delta_feature": {
                return NetherFeatures.delta(definition);
            }
            case "netherrack_replace_blobs": {
                return NetherFeatures.blobs(definition);
            }
            case "spring_feature": {
                return NetherFeatures.spring(definition);
            }
            case "ore": {
                return new NetherOreFeature(definition, false);
            }
            case "scattered_ore": {
                return new NetherOreFeature(definition, true);
            }
        }
        throw new IllegalArgumentException("Unknown Nether feature: " + type);
    }

    private static NetherFeaturePlacement.Feature pillar(JsonObject definition, NetherFeaturePlacement compiler) {
        NetherFeaturePlacement.StateProvider block = compiler.provider(definition.get("block"));
        NetherFeaturePlacement.Predicate replace = compiler.predicate(definition.getAsJsonObject("can_replace"));
        EnumFacing direction = EnumFacing.func_176739_a((String)definition.get("direction").getAsString());
        float chance = definition.has("chance_to_continue") ? definition.get("chance_to_continue").getAsFloat() : 1.0f;
        NetherFeaturePlacement.Feature cap = definition.has("cap_feature") ? compiler.placed(definition.getAsJsonObject("cap_feature")) : null;
        return (context, random, pos) -> {
            BlockPos cursor = pos;
            while (replace.test(context, cursor) && random.nextFloat() < chance && context.available(cursor)) {
                context.set(cursor, block.get(context, random, cursor));
                cursor = cursor.func_177972_a(direction);
            }
            if (cap != null) {
                cap.place(context, random, cursor.func_177972_a(direction.func_176734_d()));
            }
        };
    }

    private static NetherFeaturePlacement.Feature projectedSquare(JsonObject definition, NetherFeaturePlacement compiler) {
        NetherFeaturePlacement.StateProvider block = compiler.provider(definition.get("block"));
        NetherFeaturePlacement.Predicate through = compiler.predicate(definition.getAsJsonObject("project_through"));
        NetherFeaturePlacement.IntProvider size = NetherFeaturePlacement.integer(definition.get("size"));
        int maxDrop = definition.get("max_projection_height").getAsInt();
        return (context, random, pos) -> {
            int radius = size.sample(random);
            int bound = radius * radius + 1;
            for (int offsetX = -radius; offsetX <= radius; ++offsetX) {
                for (int offsetZ = -radius; offsetZ <= radius; ++offsetZ) {
                    if (random.nextInt(bound) >= bound - Math.abs(offsetX) * Math.abs(offsetZ)) continue;
                    BlockPos cursor = pos.func_177982_a(offsetX, 0, offsetZ);
                    int drop = maxDrop;
                    while (through.test(context, cursor.func_177977_b()) && drop-- > 0) {
                        cursor = cursor.func_177977_b();
                    }
                    context.set(cursor, block.get(context, random, cursor));
                }
            }
        };
    }

    private static NetherFeaturePlacement.Feature neighborSpread(JsonObject definition, NetherFeaturePlacement compiler) {
        NetherFeaturePlacement.StateProvider block = compiler.provider(definition.get("block"));
        Set<Block> accepted = NetherFeaturePlacement.blocks(definition.get("accepted_neighbors"));
        NetherFeaturePlacement.Predicate replace = compiler.predicate(definition.getAsJsonObject("can_replace"));
        NetherFeaturePlacement.IntProvider attempts = NetherFeaturePlacement.integer(definition.get("attempts"));
        NetherFeaturePlacement.IntProvider horizontal = NetherFeaturePlacement.integer(definition.get("xz_offset"));
        NetherFeaturePlacement.IntProvider vertical = NetherFeaturePlacement.integer(definition.get("y_offset"));
        return (context, random, pos) -> {
            context.set(pos, block.get(context, random, pos));
            int count = attempts.sample(random);
            for (int attempt = 0; attempt < count; ++attempt) {
                BlockPos candidate = pos.func_177982_a(horizontal.sample(random), vertical.sample(random), horizontal.sample(random));
                if (!replace.test(context, candidate)) continue;
                int neighbors = 0;
                for (EnumFacing facing : EnumFacing.values()) {
                    if (accepted.contains(context.get(candidate.func_177972_a(facing)).func_177230_c())) {
                        ++neighbors;
                    }
                    if (neighbors > 1) break;
                }
                if (neighbors != true) continue;
                context.set(candidate, block.get(context, random, candidate));
            }
        };
    }

    private static NetherFeaturePlacement.Feature blockColumn(JsonObject definition, NetherFeaturePlacement compiler) {
        JsonArray layers = definition.getAsJsonArray("layers");
        ArrayList<NetherFeaturePlacement.IntProvider> heights = new ArrayList<NetherFeaturePlacement.IntProvider>();
        ArrayList<NetherFeaturePlacement.StateProvider> blocks = new ArrayList<NetherFeaturePlacement.StateProvider>();
        for (JsonElement element : layers) {
            JsonObject layer = element.getAsJsonObject();
            heights.add(NetherFeaturePlacement.integer(layer.get("height")));
            blocks.add(compiler.provider(layer.get("provider")));
        }
        EnumFacing direction = EnumFacing.func_176739_a((String)definition.get("direction").getAsString());
        NetherFeaturePlacement.Predicate allowed = compiler.predicate(definition.getAsJsonObject("allowed_placement"));
        boolean tip = definition.has("prioritize_tip") && definition.get("prioritize_tip").getAsBoolean();
        return (context, random, pos) -> {
            int[] counts = new int[heights.size()];
            int total = 0;
            for (int index = 0; index < counts.length; ++index) {
                counts[index] = ((NetherFeaturePlacement.IntProvider)heights.get(index)).sample(random);
                total += counts[index];
            }
            BlockPos cursor = pos.func_177972_a(direction);
            for (int block = 0; block < total; ++block) {
                if (!context.available(cursor) || !allowed.test(context, cursor)) {
                    int removed;
                    int index;
                    int n = index = tip ? 0 : counts.length - 1;
                    for (int remaining = total - block; index >= 0 && index < counts.length && remaining > 0; remaining -= removed, index += tip ? 1 : -1) {
                        removed = Math.min(counts[index], remaining);
                        int n2 = index;
                        counts[n2] = counts[n2] - removed;
                    }
                    break;
                }
                cursor = cursor.func_177972_a(direction);
            }
            cursor = pos;
            for (int index = 0; index < counts.length; ++index) {
                for (int block = 0; block < counts[index]; ++block) {
                    context.set(cursor, ((NetherFeaturePlacement.StateProvider)blocks.get(index)).get(context, random, cursor));
                    cursor = cursor.func_177972_a(direction);
                }
            }
        };
    }

    private static NetherFeaturePlacement.Feature columns(JsonObject definition, NetherFeaturePlacement compiler) {
        NetherFeaturePlacement.StateProvider block = compiler.provider(definition.get("block"));
        NetherFeaturePlacement.Predicate replace = compiler.predicate(definition.getAsJsonObject("can_replace"));
        NetherFeaturePlacement.Predicate through = compiler.predicate(definition.getAsJsonObject("continue_through"));
        Set<Block> forbidden = NetherFeaturePlacement.blocks(definition.get("cannot_place_on"));
        NetherFeaturePlacement.IntProvider height = NetherFeaturePlacement.integer(definition.get("height"));
        NetherFeaturePlacement.IntProvider reach = NetherFeaturePlacement.integer(definition.get("cluster_reach"));
        NetherFeaturePlacement.IntProvider count = NetherFeaturePlacement.integer(definition.get("column_count"));
        NetherFeaturePlacement.IntProvider columnReach = NetherFeaturePlacement.integer(definition.get("column_reach"));
        return (context, random, pos) -> {
            if (!NetherFeatures.canPlaceColumn(context, pos, replace, forbidden)) {
                return;
            }
            int columnHeight = height.sample(random);
            int clusterRadius = Math.min(columnHeight, reach.sample(random));
            int attempts = count.sample(random);
            for (int attempt = 0; attempt < attempts; ++attempt) {
                BlockPos center = pos.func_177982_a(random.nextInt(clusterRadius * 2 + 1) - clusterRadius, random.nextInt(1), random.nextInt(clusterRadius * 2 + 1) - clusterRadius);
                int blocks = columnHeight - NetherFeatures.distance(center, pos);
                if (blocks < 0) continue;
                int radius = columnReach.sample(random);
                for (int offsetZ = -radius; offsetZ <= radius; ++offsetZ) {
                    block2: for (int offsetX = -radius; offsetX <= radius; ++offsetX) {
                        int limit;
                        BlockPos candidate = center.func_177982_a(offsetX, 0, offsetZ);
                        BlockPos surface = NetherFeatures.columnSurface(context, candidate, limit = Math.abs(offsetX) + Math.abs(offsetZ), replace, forbidden);
                        if (surface == null) continue;
                        for (int remaining = blocks - limit / 2; remaining >= 0; --remaining) {
                            if (replace.test(context, surface)) {
                                context.set(surface, block.get(context, random, surface));
                            } else if (!through.test(context, surface)) continue block2;
                            surface = surface.func_177984_a();
                        }
                    }
                }
            }
        };
    }

    private static boolean canPlaceColumn(NetherFeaturePlacement.Context context, BlockPos pos, NetherFeaturePlacement.Predicate replace, Set<Block> forbidden) {
        IBlockState below = context.get(pos.func_177977_b());
        return replace.test(context, pos) && below.func_185904_a() != Material.field_151579_a && !forbidden.contains(below.func_177230_c());
    }

    private static BlockPos columnSurface(NetherFeaturePlacement.Context context, BlockPos pos, int limit, NetherFeaturePlacement.Predicate replace, Set<Block> forbidden) {
        boolean descend = replace.test(context, pos);
        BlockPos cursor = pos;
        while (context.available(cursor) && cursor.func_177956_o() > 1 && limit-- > 0) {
            if (descend) {
                if (NetherFeatures.canPlaceColumn(context, cursor, replace, forbidden)) {
                    return cursor;
                }
                cursor = cursor.func_177977_b();
                continue;
            }
            IBlockState state = context.get(cursor);
            if (forbidden.contains(state.func_177230_c())) {
                return null;
            }
            if (state.func_185904_a() == Material.field_151579_a) {
                return cursor;
            }
            cursor = cursor.func_177984_a();
        }
        return null;
    }

    private static NetherFeaturePlacement.Feature delta(JsonObject definition) {
        IBlockState contents = NetherFeaturePlacement.state(definition.get("contents"));
        IBlockState rim = NetherFeaturePlacement.state(definition.get("rim"));
        NetherFeaturePlacement.IntProvider size = NetherFeaturePlacement.integer(definition.get("size"));
        NetherFeaturePlacement.IntProvider rimSize = NetherFeaturePlacement.integer(definition.get("rim_size"));
        return (context, random, pos) -> {
            boolean border = random.nextDouble() < 0.9;
            int rimX = border ? rimSize.sample(random) : 0;
            int rimZ = border ? rimSize.sample(random) : 0;
            boolean hasRim = rimX != 0 && rimZ != 0;
            int radiusX = size.sample(random);
            int radiusZ = size.sample(random);
            int maximum = Math.max(radiusX, radiusZ);
            for (int distance = 0; distance <= maximum; ++distance) {
                for (int offsetX = -radiusX; offsetX <= radiusX; ++offsetX) {
                    for (int offsetZ = -radiusZ; offsetZ <= radiusZ; ++offsetZ) {
                        BlockPos inside;
                        BlockPos candidate;
                        if (Math.abs(offsetX) + Math.abs(offsetZ) != distance || !NetherFeatures.clearDelta(context, candidate = pos.func_177982_a(offsetX, 0, offsetZ), contents)) continue;
                        if (hasRim) {
                            context.set(candidate, rim);
                        }
                        if (!NetherFeatures.clearDelta(context, inside = candidate.func_177982_a(rimX, 0, rimZ), contents)) continue;
                        context.set(inside, contents);
                    }
                }
            }
        };
    }

    private static boolean clearDelta(NetherFeaturePlacement.Context context, BlockPos pos, IBlockState contents) {
        Block block = context.get(pos).func_177230_c();
        if (contents == null || block == contents.func_177230_c() || block == Blocks.field_150357_h || block == Blocks.field_150385_bj || block == Blocks.field_150386_bk || block == Blocks.field_150387_bl || block == Blocks.field_150388_bm || block == Blocks.field_150486_ae || block == Blocks.field_150474_ac) {
            return false;
        }
        for (EnumFacing facing : EnumFacing.values()) {
            if (context.get(pos.func_177972_a(facing)).func_185904_a() == Material.field_151579_a == (facing == EnumFacing.UP)) continue;
            return false;
        }
        return true;
    }

    private static NetherFeaturePlacement.Feature blobs(JsonObject definition) {
        IBlockState target = NetherFeaturePlacement.state(definition.get("target"));
        IBlockState replacement = NetherFeaturePlacement.state(definition.get("state"));
        NetherFeaturePlacement.IntProvider radius = NetherFeaturePlacement.integer(definition.get("radius"));
        return (context, random, pos) -> {
            if (target == null || replacement == null) {
                return;
            }
            BlockPos center = new BlockPos(pos.func_177958_n(), Math.max(1, Math.min(255, pos.func_177956_o())), pos.func_177952_p());
            while (center.func_177956_o() > 1 && context.get(center).func_177230_c() != target.func_177230_c()) {
                center = center.func_177977_b();
            }
            if (center.func_177956_o() <= 1) {
                return;
            }
            int radiusX = radius.sample(random);
            int radiusY = radius.sample(random);
            int radiusZ = radius.sample(random);
            int maximum = Math.max(radiusX, Math.max(radiusY, radiusZ));
            for (int offsetX = -radiusX; offsetX <= radiusX; ++offsetX) {
                for (int offsetY = -radiusY; offsetY <= radiusY; ++offsetY) {
                    for (int offsetZ = -radiusZ; offsetZ <= radiusZ; ++offsetZ) {
                        BlockPos candidate;
                        if (Math.abs(offsetX) + Math.abs(offsetY) + Math.abs(offsetZ) > maximum || context.get(candidate = center.func_177982_a(offsetX, offsetY, offsetZ)).func_177230_c() != target.func_177230_c()) continue;
                        context.set(candidate, replacement);
                    }
                }
            }
        };
    }

    private static NetherFeaturePlacement.Feature spring(JsonObject definition) {
        Set<Block> valid = NetherFeaturePlacement.blocks(definition.get("valid_blocks"));
        boolean below = !definition.has("requires_block_below") || definition.get("requires_block_below").getAsBoolean();
        int rocks = definition.has("rock_count") ? definition.get("rock_count").getAsInt() : 4;
        int holes = definition.has("hole_count") ? definition.get("hole_count").getAsInt() : 1;
        return (context, random, pos) -> {
            if (!valid.contains(context.get(pos.func_177984_a()).func_177230_c()) || below && !valid.contains(context.get(pos.func_177977_b()).func_177230_c())) {
                return;
            }
            IBlockState current = context.get(pos);
            if (current.func_185904_a() != Material.field_151579_a && !valid.contains(current.func_177230_c())) {
                return;
            }
            int rockCount = 0;
            int holeCount = 0;
            for (EnumFacing facing : EnumFacing.values()) {
                if (facing == EnumFacing.UP) continue;
                IBlockState state = context.get(pos.func_177972_a(facing));
                if (valid.contains(state.func_177230_c())) {
                    ++rockCount;
                }
                if (state.func_185904_a() != Material.field_151579_a) continue;
                ++holeCount;
            }
            if (rockCount == rocks && holeCount == holes) {
                context.set(pos, Blocks.field_150356_k.func_176223_P());
                context.world.func_175684_a(pos, (Block)Blocks.field_150356_k, 0);
            }
        };
    }

    private static int distance(BlockPos first, BlockPos second) {
        return Math.abs(first.func_177958_n() - second.func_177958_n()) + Math.abs(first.func_177956_o() - second.func_177956_o()) + Math.abs(first.func_177952_p() - second.func_177952_p());
    }
}

