/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.block.BlockDoor
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.EnumFacing$Axis
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.gen.structure.template.PlacementSettings
 *  net.minecraft.world.gen.structure.template.Template
 *  net.minecraft.world.gen.structure.template.Template$BlockInfo
 */
package xy177.farmersfuturedelight.common.worldgen;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.Set;
import java.util.function.BiPredicate;
import java.util.function.Predicate;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.gen.structure.template.PlacementSettings;
import net.minecraft.world.gen.structure.template.Template;
import xy177.farmersfuturedelight.common.worldgen.FFDJigsawPlacement;
import xy177.farmersfuturedelight.common.worldgen.FFDStructureBlockStates;
import xy177.farmersfuturedelight.common.worldgen.FFDStructureResources;

final class FFDStructureProcessors {
    private static final BiPredicate<IBlockState, Random> ALWAYS_TRUE = (state, random) -> true;

    private FFDStructureProcessors() {
    }

    static List<Processor> read(WorldServer world, JsonElement definition) {
        JsonArray processors;
        ArrayList<Processor> result = new ArrayList<Processor>();
        if (definition == null) {
            return result;
        }
        if (definition.isJsonArray()) {
            processors = definition.getAsJsonArray();
        } else {
            JsonObject object;
            block24: {
                if (definition.isJsonPrimitive()) {
                    ResourceLocation id = new ResourceLocation(definition.getAsString());
                    if ("minecraft:empty".equals(id.toString())) {
                        return result;
                    }
                    String path = id.func_110623_a();
                    if (path.startsWith("/") || path.contains("..") || path.contains("\\") || ".".equals(id.func_110624_b()) || "..".equals(id.func_110624_b())) {
                        throw new IllegalArgumentException("Invalid processor list " + id);
                    }
                    File root = new File(world.func_72860_G().func_75765_b(), "data/ffd_processor_lists");
                    File file = new File(root, id.func_110624_b() + "/" + path + ".json");
                    try (FileInputStream input = file.isFile() ? new FileInputStream(file) : FFDStructureProcessors.class.getResourceAsStream("/assets/" + id.func_110624_b() + "/processor_lists/" + path + ".json");){
                        if (input == null) {
                            throw new IllegalArgumentException("Unknown processor list " + id);
                        }
                        object = FFDStructureResources.readJson(input, "Oversized processor list " + id);
                        break block24;
                    }
                    catch (IOException exception) {
                        throw new IllegalArgumentException("Cannot load processor list " + id, exception);
                    }
                }
                object = definition.getAsJsonObject();
            }
            processors = object.getAsJsonArray("processors");
        }
        if (processors == null || processors.size() > 128) {
            throw new IllegalArgumentException("Invalid processor count");
        }
        for (JsonElement entry : processors) {
            result.add(FFDStructureProcessors.readProcessor(entry.getAsJsonObject()));
        }
        if (FFDStructureProcessors.hasCapped(result) && result.stream().anyMatch(Processor::readsTerrain)) {
            throw new IllegalArgumentException("Capped structure processor requires terrain-independent rules");
        }
        return result;
    }

    static boolean hasCapped(List<Processor> processors) {
        return processors.stream().anyMatch(CappedProcessor.class::isInstance);
    }

    static void finalizeBlocks(List<Processor> processors, World world, BlockPos origin, PlacementSettings settings, List<Template.BlockInfo> blocks) {
        long seed = new Random(world.func_72905_C()).nextLong() ^ FFDStructureProcessors.positionSeed(origin);
        for (Processor processor : processors) {
            if (!(processor instanceof CappedProcessor)) continue;
            ((CappedProcessor)processor).finalizeBlocks(world, origin, settings, blocks, seed);
        }
    }

    private static Processor readProcessor(JsonObject processor) {
        String type = processor.get("processor_type").getAsString();
        if ("minecraft:block_rot".equals(type)) {
            float integrity = processor.get("integrity").getAsFloat();
            if (!Float.isFinite(integrity) || integrity < 0.0f || integrity > 1.0f) {
                throw new IllegalArgumentException("Invalid block rot integrity");
            }
            Predicate<IBlockState> rottable = processor.has("rottable_blocks") ? FFDStructureProcessors.blockSet(processor.get("rottable_blocks")) : state -> true;
            return (level, position, block) -> {
                if (rottable.test(block.field_186243_b) && FFDStructureProcessors.random(position).nextFloat() > integrity) {
                    return null;
                }
                return block;
            };
        }
        if ("minecraft:protected_blocks".equals(type)) {
            Predicate<IBlockState> protectedBlocks = FFDStructureProcessors.blockSet(processor.get("value"));
            return (level, position, block) -> protectedBlocks.test(level.func_180495_p(position)) ? null : block;
        }
        if ("minecraft:capped".equals(type)) {
            int limit = processor.get("limit").getAsInt();
            JsonObject delegate = processor.getAsJsonObject("delegate");
            if (limit < 0 || limit > 4096 || delegate == null || !"minecraft:rule".equals(delegate.get("processor_type").getAsString())) {
                throw new IllegalArgumentException("Invalid capped structure processor");
            }
            return new CappedProcessor(new RuleProcessor(delegate), limit);
        }
        if ("minecraft:rule".equals(type)) {
            return new RuleProcessor(processor);
        }
        throw new IllegalArgumentException("Unsupported structure processor " + type);
    }

    private static Predicate<IBlockState> blockSet(JsonElement selector) {
        if (selector == null) {
            throw new IllegalArgumentException("Missing structure block set");
        }
        if (!selector.isJsonArray()) {
            return FFDStructureProcessors.blockSet(selector.getAsString());
        }
        JsonArray entries = selector.getAsJsonArray();
        if (entries.size() > 1024) {
            throw new IllegalArgumentException("Oversized structure block set");
        }
        ArrayList<Predicate<IBlockState>> matches = new ArrayList<Predicate<IBlockState>>();
        for (JsonElement entry : entries) {
            matches.add(FFDStructureProcessors.blockSet(entry.getAsString()));
        }
        return FFDStructureProcessors.anyBlock(matches);
    }

    private static Predicate<IBlockState> blockSet(String selector) {
        if ("#minecraft:doors".equals(selector)) {
            return state -> state.func_177230_c() instanceof BlockDoor;
        }
        if ("#minecraft:features_cannot_replace".equals(selector)) {
            return FFDStructureProcessors.blockSet("minecraft:bedrock", "minecraft:mob_spawner", "minecraft:chest", "minecraft:end_portal_frame", "minecraft:reinforced_deepslate");
        }
        if ("#minecraft:ancient_city_replaceable".equals(selector)) {
            return FFDStructureProcessors.blockSet("minecraft:deepslate", "minecraft:deepslate_bricks", "minecraft:deepslate_tiles", "minecraft:deepslate_brick_slab", "minecraft:deepslate_tile_slab", "minecraft:deepslate_brick_stairs", "minecraft:deepslate_brick_wall", "minecraft:deepslate_tile_wall", "minecraft:cobbled_deepslate", "minecraft:cracked_deepslate_bricks", "minecraft:cracked_deepslate_tiles", "minecraft:gray_wool");
        }
        if ("#minecraft:trail_ruins_replaceable".equals(selector)) {
            return FFDStructureProcessors.blockSet("minecraft:gravel");
        }
        if (selector.startsWith("#")) {
            throw new IllegalArgumentException("Unsupported structure block tag " + selector);
        }
        return FFDStructureProcessors.blockMatch(selector);
    }

    private static Predicate<IBlockState> blockSet(String ... selectors) {
        ArrayList<Predicate<IBlockState>> matches = new ArrayList<Predicate<IBlockState>>();
        for (String selector : selectors) {
            matches.add(FFDStructureProcessors.blockMatch(selector));
        }
        return FFDStructureProcessors.anyBlock(matches);
    }

    private static Predicate<IBlockState> anyBlock(List<Predicate<IBlockState>> matches) {
        return state -> {
            for (Predicate match : matches) {
                if (!match.test(state)) continue;
                return true;
            }
            return false;
        };
    }

    private static Random random(BlockPos position) {
        return new Random(FFDStructureProcessors.positionSeed(position));
    }

    private static long positionSeed(BlockPos position) {
        long seed = (long)(position.func_177958_n() * 3129871) ^ (long)position.func_177952_p() * 116129781L ^ (long)position.func_177956_o();
        seed = seed * seed * 42317861L + seed * 11L;
        return seed >> 16;
    }

    private static BiPredicate<IBlockState, Random> predicate(JsonObject definition) {
        float chance;
        String type = definition.get("predicate_type").getAsString();
        if ("minecraft:always_true".equals(type)) {
            return ALWAYS_TRUE;
        }
        if ("minecraft:tag_match".equals(type)) {
            Predicate<IBlockState> tag = FFDStructureProcessors.blockSet("#" + definition.get("tag").getAsString());
            return (state, random) -> tag.test((IBlockState)state);
        }
        if (!("minecraft:block_match".equals(type) || "minecraft:random_block_match".equals(type) || "minecraft:blockstate_match".equals(type))) {
            throw new IllegalArgumentException("Unsupported structure predicate " + type);
        }
        String encoded = definition.get("minecraft:blockstate_match".equals(type) ? "block_state" : "block").getAsString();
        boolean randomized = "minecraft:random_block_match".equals(type);
        float f = chance = randomized ? definition.get("probability").getAsFloat() : 1.0f;
        if (!Float.isFinite(chance) || chance < 0.0f || chance > 1.0f) {
            throw new IllegalArgumentException("Invalid structure predicate probability");
        }
        Predicate<IBlockState> matches = FFDStructureProcessors.blockMatch(encoded);
        return (state, random) -> matches.test((IBlockState)state) && (!randomized || random.nextFloat() < chance);
    }

    private static Predicate<IBlockState> blockMatch(String encoded) {
        IBlockState expected = FFDJigsawPlacement.parseFinalState(encoded);
        Set<IProperty<?>> properties = FFDStructureBlockStates.matchedProperties(encoded, expected);
        return state -> {
            if (state.func_177230_c() != expected.func_177230_c() && (state.func_177230_c() != Blocks.field_150358_i || expected.func_177230_c() != Blocks.field_150355_j)) {
                return false;
            }
            for (IProperty property : properties) {
                if (state.func_177229_b(property).equals(expected.func_177229_b(property))) continue;
                return false;
            }
            return true;
        };
    }

    private static BiPredicate<BlockPos, Random> positionPredicate(JsonObject definition) {
        float high;
        if (definition == null || "minecraft:always_true".equals(definition.get("predicate_type").getAsString())) {
            return (position, random) -> true;
        }
        if (!"minecraft:axis_aligned_linear_pos".equals(definition.get("predicate_type").getAsString())) {
            throw new IllegalArgumentException("Unsupported structure position predicate");
        }
        EnumFacing.Axis axis = definition.has("axis") ? EnumFacing.Axis.func_176717_a((String)definition.get("axis").getAsString()) : EnumFacing.Axis.Y;
        int minimum = definition.has("min_dist") ? definition.get("min_dist").getAsInt() : 0;
        int maximum = definition.has("max_dist") ? definition.get("max_dist").getAsInt() : 0;
        float low = definition.has("min_chance") ? definition.get("min_chance").getAsFloat() : 0.0f;
        float f = high = definition.has("max_chance") ? definition.get("max_chance").getAsFloat() : 0.0f;
        if (axis == null || minimum >= maximum || !Float.isFinite(low) || !Float.isFinite(high) || low < 0.0f || high < 0.0f || low > 1.0f || high > 1.0f) {
            throw new IllegalArgumentException("Invalid structure position predicate");
        }
        return (position, random) -> {
            int distance = Math.abs(axis == EnumFacing.Axis.X ? position.func_177958_n() : (axis == EnumFacing.Axis.Z ? position.func_177952_p() : position.func_177956_o()));
            float progress = Math.max(0.0f, Math.min(1.0f, (float)(distance - minimum) / (float)(maximum - minimum)));
            return random.nextFloat() <= low + (high - low) * progress;
        };
    }

    private static final class Rule {
        private final BiPredicate<IBlockState, Random> input;
        private final BiPredicate<IBlockState, Random> location;
        private final BiPredicate<BlockPos, Random> position;
        private final IBlockState output;
        private final ResourceLocation appendLoot;

        private Rule(JsonObject definition) {
            this.input = FFDStructureProcessors.predicate(definition.getAsJsonObject("input_predicate"));
            this.location = FFDStructureProcessors.predicate(definition.getAsJsonObject("location_predicate"));
            this.position = FFDStructureProcessors.positionPredicate(definition.getAsJsonObject("position_predicate"));
            this.output = FFDJigsawPlacement.parseFinalState(definition.get("output_state").getAsString());
            if (definition.has("block_entity_modifier")) {
                JsonObject modifier = definition.getAsJsonObject("block_entity_modifier");
                if (!"minecraft:append_loot".equals(modifier.get("type").getAsString())) {
                    throw new IllegalArgumentException("Unsupported structure block entity modifier");
                }
                this.appendLoot = new ResourceLocation(modifier.get("loot_table").getAsString());
            } else {
                this.appendLoot = null;
            }
        }
    }

    private static final class CappedProcessor
    implements Processor {
        private final Processor delegate;
        private final int limit;

        private CappedProcessor(Processor delegate, int limit) {
            this.delegate = delegate;
            this.limit = limit;
        }

        @Override
        public Template.BlockInfo apply(World world, BlockPos position, Template.BlockInfo block) {
            return block;
        }

        @Override
        public boolean readsTerrain() {
            return this.delegate.readsTerrain();
        }

        private void finalizeBlocks(World world, BlockPos origin, PlacementSettings settings, List<Template.BlockInfo> blocks, long seed) {
            int index;
            if (this.limit == 0 || blocks.isEmpty()) {
                return;
            }
            Random random = new Random(seed);
            int[] order = new int[blocks.size()];
            for (index = 0; index < order.length; ++index) {
                order[index] = index;
            }
            for (index = order.length - 1; index > 0; --index) {
                int other = random.nextInt(index + 1);
                int entry = order[index];
                order[index] = order[other];
                order[other] = entry;
            }
            int remaining = this.limit;
            for (int index2 : order) {
                BlockPos position;
                Template.BlockInfo result;
                Template.BlockInfo block = blocks.get(index2);
                if (block == null || (result = this.delegate.apply(world, position = origin.func_177971_a((Vec3i)Template.func_186266_a((PlacementSettings)settings, (BlockPos)block.field_186242_a)), block)) == null || result == block) continue;
                blocks.set(index2, result);
                if (--remaining == 0) break;
            }
        }
    }

    private static final class RuleProcessor
    implements Processor {
        private final List<Rule> rules = new ArrayList<Rule>();
        private final boolean readsTerrain;

        private RuleProcessor(JsonObject definition) {
            JsonArray entries = definition.getAsJsonArray("rules");
            if (entries == null || entries.size() > 1024) {
                throw new IllegalArgumentException("Invalid structure rules");
            }
            for (JsonElement entry : entries) {
                this.rules.add(new Rule(entry.getAsJsonObject()));
            }
            this.readsTerrain = this.rules.stream().anyMatch(rule -> ((Rule)rule).location != ALWAYS_TRUE);
        }

        @Override
        public boolean readsTerrain() {
            return this.readsTerrain;
        }

        @Override
        public Template.BlockInfo apply(World world, BlockPos position, Template.BlockInfo block) {
            Random random = FFDStructureProcessors.random(position);
            IBlockState location = this.readsTerrain ? world.func_180495_p(position) : null;
            for (Rule rule : this.rules) {
                if (!rule.input.test(block.field_186243_b, random) || !rule.location.test(location, random) || !rule.position.test(block.field_186242_a, random)) continue;
                NBTTagCompound data = block.field_186244_c;
                if (rule.appendLoot != null) {
                    data = data == null ? new NBTTagCompound() : data.func_74737_b();
                    data.func_74778_a("LootTable", rule.appendLoot.toString());
                    data.func_74772_a("LootTableSeed", random.nextLong());
                    data = FFDStructureBlockStates.tileData(world, rule.output, data);
                    if (data == null) {
                        throw new IllegalArgumentException("Loot processor output has no tile entity " + rule.output.func_177230_c());
                    }
                } else if (rule.output.func_177230_c() != block.field_186243_b.func_177230_c()) {
                    data = FFDStructureBlockStates.tileData(world, rule.output, data);
                }
                if (rule.output.equals(block.field_186243_b) && Objects.equals(data, block.field_186244_c)) {
                    return block;
                }
                return new Template.BlockInfo(block.field_186242_a, rule.output, data);
            }
            return block;
        }
    }

    private static interface TerrainProcessor
    extends Processor {
        @Override
        default public boolean readsTerrain() {
            return true;
        }
    }

    static interface Processor {
        public Template.BlockInfo apply(World var1, BlockPos var2, Template.BlockInfo var3);

        default public boolean readsTerrain() {
            return false;
        }
    }
}

