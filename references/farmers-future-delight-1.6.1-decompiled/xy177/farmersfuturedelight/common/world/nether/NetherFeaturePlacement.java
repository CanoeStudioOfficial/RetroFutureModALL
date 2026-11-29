/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.world.nether;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.function.Consumer;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiome;
import xy177.farmersfuturedelight.common.world.nether.NetherBiomeSource;
import xy177.farmersfuturedelight.common.world.nether.NetherFeatures;
import xy177.farmersfuturedelight.common.world.nether.NetherMaterialNoise;

final class NetherFeaturePlacement {
    private final Map<String, Feature> features = new HashMap<String, Feature>();

    NetherFeaturePlacement() {
    }

    Feature placed(JsonObject definition) {
        Feature feature = this.feature(definition.get("feature"));
        ArrayList<Placement> placements = new ArrayList<Placement>();
        for (JsonElement placement : definition.getAsJsonArray("placement")) {
            placements.add(this.placement(placement.getAsJsonObject()));
        }
        return (context, random, pos) -> NetherFeaturePlacement.place(placements, 0, feature, context, random, pos);
    }

    Feature feature(JsonElement definition) {
        if (definition.isJsonPrimitive()) {
            String name = NetherFeaturePlacement.path(definition.getAsString());
            Feature result = this.features.get(name);
            if (result == null) {
                result = NetherFeatures.compile(NetherMaterialNoise.resource("feature/" + name), this);
                this.features.put(name, result);
            }
            return result;
        }
        return NetherFeatures.compile(definition.getAsJsonObject(), this);
    }

    private static void place(List<Placement> placements, int index, Feature feature, Context context, Random random, BlockPos pos) {
        if (index == placements.size()) {
            if (context.available(pos)) {
                feature.place(context, random, pos);
            }
        } else {
            placements.get(index).positions(context, random, pos, candidate -> NetherFeaturePlacement.place(placements, index + 1, feature, context, random, candidate));
        }
    }

    private Placement placement(JsonObject definition) {
        String type;
        switch (type = NetherFeaturePlacement.path(definition.get("type").getAsString())) {
            case "count": {
                IntProvider count = NetherFeaturePlacement.integer(definition.get("count"));
                return (context, random, pos, output) -> {
                    int attempts = count.sample(random);
                    for (int attempt = 0; attempt < attempts; ++attempt) {
                        output.accept(pos);
                    }
                };
            }
            case "in_square": {
                return (context, random, pos, output) -> output.accept(pos.func_177982_a(random.nextInt(16), 0, random.nextInt(16)));
            }
            case "height_range": {
                IntProvider height = NetherFeaturePlacement.height(definition.getAsJsonObject("height"));
                return (context, random, pos, output) -> output.accept(new BlockPos(pos.func_177958_n(), height.sample(random), pos.func_177952_p()));
            }
            case "heightmap": {
                return (context, random, pos, output) -> output.accept(context.world.func_175645_m(pos));
            }
            case "biome": {
                return (context, random, pos, output) -> {
                    if (context.matchesBiome(pos)) {
                        output.accept(pos);
                    }
                };
            }
            case "rarity_filter": {
                int chance = definition.get("chance").getAsInt();
                return (context, random, pos, output) -> {
                    if (random.nextFloat() < 1.0f / (float)chance) {
                        output.accept(pos);
                    }
                };
            }
            case "block_predicate_filter": {
                Predicate predicate = this.predicate(definition.getAsJsonObject("predicate"));
                return (context, random, pos, output) -> {
                    if (predicate.test(context, pos)) {
                        output.accept(pos);
                    }
                };
            }
            case "offset": {
                IntProvider offsetX = NetherFeaturePlacement.integer(definition.get("x"));
                IntProvider offsetY = NetherFeaturePlacement.integer(definition.get("y"));
                IntProvider offsetZ = NetherFeaturePlacement.integer(definition.get("z"));
                return (context, random, pos, output) -> output.accept(pos.func_177982_a(offsetX.sample(random), offsetY.sample(random), offsetZ.sample(random)));
            }
            case "environment_scan": {
                EnumFacing direction = EnumFacing.func_176739_a((String)definition.get("direction_of_search").getAsString());
                int steps = definition.get("max_steps").getAsInt();
                Predicate target = this.predicate(definition.getAsJsonObject("target_condition"));
                Predicate allowed = definition.has("allowed_search_condition") ? this.predicate(definition.getAsJsonObject("allowed_search_condition")) : (context, pos) -> true;
                return (context, random, pos, output) -> {
                    BlockPos cursor = pos;
                    if (!allowed.test(context, cursor)) {
                        return;
                    }
                    for (int step = 0; step < steps; ++step) {
                        if (target.test(context, cursor)) {
                            output.accept(cursor);
                            return;
                        }
                        if (context.available(cursor = cursor.func_177972_a(direction)) && allowed.test(context, cursor)) continue;
                        return;
                    }
                    if (target.test(context, cursor)) {
                        output.accept(cursor);
                    }
                };
            }
            case "count_on_every_layer": {
                IntProvider count = NetherFeaturePlacement.integer(definition.get("count"));
                return (context, random, pos, output) -> {
                    boolean found;
                    int layer = 0;
                    do {
                        found = false;
                        block1: for (int attempt = 0; attempt < count.sample(random); ++attempt) {
                            int blockX = pos.func_177958_n() + random.nextInt(16);
                            int blockZ = pos.func_177952_p() + random.nextInt(16);
                            int startY = context.world.func_189649_b(blockX, blockZ);
                            BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos(blockX, startY, blockZ);
                            IBlockState current = context.get((BlockPos)cursor);
                            int currentLayer = 0;
                            for (int blockY = startY; blockY > 0; --blockY) {
                                cursor.func_185336_p(blockY - 1);
                                IBlockState below = context.get((BlockPos)cursor);
                                if (!NetherFeaturePlacement.empty(below) && NetherFeaturePlacement.empty(current) && below.func_177230_c() != Blocks.field_150357_h && currentLayer++ == layer) {
                                    output.accept(cursor.func_177984_a());
                                    found = true;
                                    continue block1;
                                }
                                current = below;
                            }
                        }
                        ++layer;
                    } while (found);
                };
            }
        }
        throw new IllegalArgumentException("Unknown Nether placement: " + type);
    }

    Predicate predicate(JsonObject definition) {
        Predicate result;
        String type;
        switch (type = NetherFeaturePlacement.path(definition.get("type").getAsString())) {
            case "all_of": 
            case "any_of": {
                ArrayList<Predicate> predicates = new ArrayList<Predicate>();
                for (JsonElement entry : definition.getAsJsonArray("predicates")) {
                    predicates.add(this.predicate(entry.getAsJsonObject()));
                }
                boolean all = "all_of".equals(type);
                result = (context, pos) -> {
                    for (Predicate predicate : predicates) {
                        if (predicate.test(context, pos) == all) continue;
                        return !all;
                    }
                    return all;
                };
                break;
            }
            case "not": {
                Predicate original = this.predicate(definition.getAsJsonObject("predicate"));
                result = (context, pos) -> !original.test(context, pos);
                break;
            }
            case "matching_blocks": {
                Set<Block> blocks = NetherFeaturePlacement.blocks(definition.get("blocks"));
                result = (context, pos) -> blocks.contains(context.get(pos).func_177230_c());
                break;
            }
            case "matching_block_tag": {
                String tag = NetherFeaturePlacement.path(definition.get("tag").getAsString());
                if ("air".equals(tag)) {
                    result = (context, pos) -> context.get(pos).func_185904_a() == Material.field_151579_a;
                    break;
                }
                Set<Block> blocks = NetherFeaturePlacement.tag(tag);
                result = (context, pos) -> blocks.contains(context.get(pos).func_177230_c());
                break;
            }
            case "height_range": {
                int minimum = NetherFeaturePlacement.anchor(definition.get("min_inclusive"));
                int maximum = NetherFeaturePlacement.anchor(definition.get("max_inclusive"));
                result = (context, pos) -> pos.func_177956_o() >= minimum && pos.func_177956_o() <= maximum;
                break;
            }
            case "true": {
                result = (context, pos) -> true;
                break;
            }
            default: {
                throw new IllegalArgumentException("Unknown Nether block predicate: " + type);
            }
        }
        if (!definition.has("offset")) {
            return result;
        }
        JsonArray offset = definition.getAsJsonArray("offset");
        int offsetX = offset.get(0).getAsInt();
        int offsetY = offset.get(1).getAsInt();
        int offsetZ = offset.get(2).getAsInt();
        Predicate original = result;
        return (context, pos) -> original.test(context, pos.func_177982_a(offsetX, offsetY, offsetZ));
    }

    StateProvider provider(JsonElement definition) {
        String type;
        if (definition.isJsonPrimitive() || !definition.getAsJsonObject().has("type")) {
            IBlockState state = NetherFeaturePlacement.state(definition);
            return (context, random, pos) -> state;
        }
        JsonObject object = definition.getAsJsonObject();
        switch (type = NetherFeaturePlacement.path(object.get("type").getAsString())) {
            case "weighted": {
                ArrayList<StateProvider> providers = new ArrayList<StateProvider>();
                ArrayList<Integer> weights = new ArrayList<Integer>();
                for (JsonElement element : object.getAsJsonArray("entries")) {
                    JsonObject entry = element.getAsJsonObject();
                    providers.add(this.provider(entry.get("data")));
                    weights.add(entry.get("weight").getAsInt());
                }
                return (context, random, pos) -> ((StateProvider)providers.get(NetherFeaturePlacement.weighted(random, weights))).get(context, random, pos);
            }
            case "rule_based": {
                ArrayList<Predicate> predicates = new ArrayList<Predicate>();
                ArrayList<StateProvider> providers = new ArrayList<StateProvider>();
                for (JsonElement element : object.getAsJsonArray("rules")) {
                    JsonObject rule = element.getAsJsonObject();
                    predicates.add(this.predicate(rule.getAsJsonObject("if_true")));
                    providers.add(this.provider(rule.get("then")));
                }
                StateProvider fallback = object.has("fallback") ? this.provider(object.get("fallback")) : (context, random, pos) -> null;
                return (context, random, pos) -> {
                    for (int index = 0; index < predicates.size(); ++index) {
                        if (!((Predicate)predicates.get(index)).test(context, pos)) continue;
                        return ((StateProvider)providers.get(index)).get(context, random, pos);
                    }
                    return fallback.get(context, random, pos);
                };
            }
            case "randomized_int": {
                StateProvider source = this.provider(object.get("source"));
                String property = object.get("property").getAsString();
                IntProvider values = NetherFeaturePlacement.integer(object.get("values"));
                return (context, random, pos) -> NetherFeaturePlacement.property(source.get(context, random, pos), property, String.valueOf(values.sample(random)));
            }
        }
        throw new IllegalArgumentException("Unknown Nether state provider: " + type);
    }

    static IntProvider integer(JsonElement definition) {
        if (definition.isJsonPrimitive()) {
            int value = definition.getAsInt();
            return random -> value;
        }
        JsonObject object = definition.getAsJsonObject();
        String type = NetherFeaturePlacement.path(object.get("type").getAsString());
        if ("weighted_list".equals(type)) {
            ArrayList<IntProvider> providers = new ArrayList<IntProvider>();
            ArrayList<Integer> weights = new ArrayList<Integer>();
            for (JsonElement element : object.getAsJsonArray("distribution")) {
                JsonObject entry = element.getAsJsonObject();
                providers.add(NetherFeaturePlacement.integer(entry.get("data")));
                weights.add(entry.get("weight").getAsInt());
            }
            return random -> ((IntProvider)providers.get(NetherFeaturePlacement.weighted(random, weights))).sample(random);
        }
        int minimum = object.get(object.has("min") ? "min" : "min_inclusive").getAsInt();
        int maximum = object.get(object.has("max") ? "max" : "max_inclusive").getAsInt();
        if ("uniform".equals(type)) {
            return random -> minimum + random.nextInt(maximum - minimum + 1);
        }
        if ("biased_to_bottom".equals(type)) {
            return random -> minimum + random.nextInt(random.nextInt(maximum - minimum + 1) + 1);
        }
        if ("trapezoid".equals(type)) {
            int plateau = object.has("plateau") ? object.get("plateau").getAsInt() : 0;
            int slope = (maximum - minimum - plateau) / 2;
            int second = maximum - minimum - slope;
            return random -> minimum + random.nextInt(second + 1) + random.nextInt(slope + 1);
        }
        throw new IllegalArgumentException("Unknown Nether integer provider: " + type);
    }

    private static IntProvider height(JsonObject definition) {
        int minimum = NetherFeaturePlacement.anchor(definition.get("min_inclusive"));
        int maximum = NetherFeaturePlacement.anchor(definition.get("max_inclusive"));
        String type = NetherFeaturePlacement.path(definition.get("type").getAsString());
        if ("very_biased_to_bottom".equals(type)) {
            int inner = definition.has("inner") ? definition.get("inner").getAsInt() : 1;
            return random -> minimum + random.nextInt(random.nextInt(random.nextInt(maximum - minimum - inner + 1) + inner) + inner);
        }
        JsonObject integer = new JsonObject();
        integer.addProperty("type", type);
        integer.addProperty("min_inclusive", (Number)minimum);
        integer.addProperty("max_inclusive", (Number)maximum);
        if (definition.has("plateau")) {
            integer.add("plateau", definition.get("plateau"));
        }
        return NetherFeaturePlacement.integer((JsonElement)integer);
    }

    private static int anchor(JsonElement definition) {
        if (definition.isJsonPrimitive()) {
            return definition.getAsInt();
        }
        JsonObject object = definition.getAsJsonObject();
        if (object.has("absolute")) {
            return object.get("absolute").getAsInt();
        }
        if (object.has("above_bottom")) {
            return object.get("above_bottom").getAsInt();
        }
        if (object.has("relative_to_sea_level")) {
            return 32 + object.get("relative_to_sea_level").getAsInt();
        }
        return 127 - object.get("below_top").getAsInt();
    }

    static int weighted(Random random, List<Integer> weights) {
        int total = 0;
        for (int weight : weights) {
            total = Math.addExact(total, weight);
        }
        int choice = random.nextInt(total);
        for (int index = 0; index < weights.size(); ++index) {
            if ((choice -= weights.get(index).intValue()) >= 0) continue;
            return index;
        }
        throw new IllegalStateException("Empty Nether weighted list");
    }

    static Set<Block> blocks(JsonElement definition) {
        if (definition.isJsonPrimitive() && definition.getAsString().startsWith("#")) {
            return NetherFeaturePlacement.tag(NetherFeaturePlacement.path(definition.getAsString().substring(1)));
        }
        HashSet<Block> result = new HashSet<Block>();
        if (definition.isJsonArray()) {
            for (JsonElement block : definition.getAsJsonArray()) {
                IBlockState state = NetherFeaturePlacement.state(block);
                if (state == null) continue;
                result.add(state.func_177230_c());
            }
        } else {
            IBlockState state = NetherFeaturePlacement.state(definition);
            if (state != null) {
                result.add(state.func_177230_c());
            }
        }
        return result;
    }

    private static Set<Block> tag(String name) {
        return NetherFeaturePlacement.blocks(NetherMaterialNoise.resource("tags/" + name).get("values"));
    }

    static IBlockState state(JsonElement definition) {
        IBlockState state;
        String name = definition.isJsonPrimitive() ? definition.getAsString() : definition.getAsJsonObject().get("id").getAsString();
        ResourceLocation id = new ResourceLocation(name);
        String path = id.func_110623_a();
        if ("magma_block".equals(path)) {
            id = new ResourceLocation("magma");
        }
        if ("nether_bricks".equals(path)) {
            id = new ResourceLocation("nether_brick");
        }
        if ("nether_quartz_ore".equals(path)) {
            id = new ResourceLocation("quartz_ore");
        }
        if ("spawner".equals(path)) {
            id = new ResourceLocation("mob_spawner");
        }
        Block block = Block.field_149771_c.func_148741_d((Object)id) ? (Block)Block.field_149771_c.func_82594_a((Object)id) : FFDItems.localBlock(new ResourceLocation("farmers_future_delight", path));
        IBlockState iBlockState = state = block == null ? null : FFDItems.effectiveBlockState(block);
        if (state == null || definition.isJsonPrimitive()) {
            return state;
        }
        JsonObject object = definition.getAsJsonObject();
        if (object.has("properties")) {
            for (Map.Entry entry : object.getAsJsonObject("properties").entrySet()) {
                state = NetherFeaturePlacement.property(state, (String)entry.getKey(), ((JsonElement)entry.getValue()).getAsString());
            }
        }
        return state;
    }

    private static IBlockState property(IBlockState state, String name, String value) {
        if (state == null) {
            return null;
        }
        IProperty property = state.func_177230_c().func_176194_O().func_185920_a(name);
        if (property == null || !property.func_185929_b(value).isPresent()) {
            return state;
        }
        return state.func_177226_a(property, (Comparable)property.func_185929_b(value).get());
    }

    static boolean empty(IBlockState state) {
        Material material = state.func_185904_a();
        return material == Material.field_151579_a || material == Material.field_151586_h || material == Material.field_151587_i;
    }

    static String path(String value) {
        return new ResourceLocation(value).func_110623_a();
    }

    static final class Context {
        final World world;
        final NetherBiomeSource biomes;
        final String feature;
        final Map<FFDVerticalBiome, Set<String>> biomeFeatures;

        Context(World world, NetherBiomeSource biomes, String feature, Map<FFDVerticalBiome, Set<String>> biomeFeatures) {
            this.world = world;
            this.biomes = biomes;
            this.feature = feature;
            this.biomeFeatures = biomeFeatures;
        }

        boolean available(BlockPos pos) {
            return pos.func_177956_o() >= 0 && pos.func_177956_o() < 256 && this.world.func_175668_a(pos, false);
        }

        IBlockState get(BlockPos pos) {
            return this.available(pos) ? this.world.func_180495_p(pos) : Blocks.field_150350_a.func_176223_P();
        }

        void set(BlockPos pos, IBlockState state) {
            if (state != null && this.available(pos)) {
                this.world.func_180501_a(pos, state, 18);
            }
        }

        boolean matchesBiome(BlockPos pos) {
            Set<String> features = this.biomeFeatures.get(this.biomes.get(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p()));
            return features != null && features.contains(this.feature);
        }
    }

    static interface IntProvider {
        public int sample(Random var1);
    }

    static interface StateProvider {
        public IBlockState get(Context var1, Random var2, BlockPos var3);
    }

    static interface Predicate {
        public boolean test(Context var1, BlockPos var2);
    }

    static interface Placement {
        public void positions(Context var1, Random var2, BlockPos var3, Consumer<BlockPos> var4);
    }

    static interface Feature {
        public void place(Context var1, Random var2, BlockPos var3);
    }
}

