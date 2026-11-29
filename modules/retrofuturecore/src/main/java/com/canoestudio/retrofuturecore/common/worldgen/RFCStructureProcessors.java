package com.canoestudio.retrofuturecore.common.worldgen;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.BiPredicate;
import java.util.function.Predicate;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.gen.structure.template.Template;

final class RFCStructureProcessors {
    private RFCStructureProcessors() {
    }

    interface Processor {
        Template.BlockInfo apply(World world, BlockPos position, Template.BlockInfo block);
    }

    static List<Processor> read(WorldServer world, JsonElement definition) {
        List<Processor> result = new ArrayList<>();
        if (definition == null) return result;
        JsonArray processors;
        if (definition.isJsonArray()) processors = definition.getAsJsonArray();
        else {
            JsonObject object;
            if (definition.isJsonPrimitive()) {
                ResourceLocation id = new ResourceLocation(definition.getAsString());
                if ("minecraft:empty".equals(id.toString())) return result;
                String path = id.getPath();
                if (path.startsWith("/") || path.contains("..") || path.contains("\\")
                        || ".".equals(id.getNamespace()) || "..".equals(id.getNamespace())) {
                    throw new IllegalArgumentException("Invalid processor list " + id);
                }
                File root = new File(world.getSaveHandler().getWorldDirectory(), "data/rfc_processor_lists");
                File file = new File(root, id.getNamespace() + "/" + path + ".json");
                try (InputStream input = file.isFile() ? new FileInputStream(file)
                        : RFCStructureProcessors.class.getResourceAsStream("/assets/" + id.getNamespace()
                                + "/processor_lists/" + path + ".json")) {
                    if (input == null) throw new IllegalArgumentException("Unknown processor list " + id);
                    object = RFCStructureResources.readJson(input, "Oversized processor list " + id);
                } catch (IOException exception) {
                    throw new IllegalArgumentException("Cannot load processor list " + id, exception);
                }
            } else object = definition.getAsJsonObject();
            processors = object.getAsJsonArray("processors");
        }
        if (processors == null || processors.size() > 128) throw new IllegalArgumentException("Invalid processor count");
        for (JsonElement entry : processors) {
            JsonObject processor = entry.getAsJsonObject();
            String type = processor.get("processor_type").getAsString();
            if ("minecraft:block_rot".equals(type)) {
                float integrity = processor.get("integrity").getAsFloat();
                if (!Float.isFinite(integrity) || integrity < 0.0F
                        || integrity > 1.0F) {
                    throw new IllegalArgumentException(
                            "Invalid block rot integrity");
                }
                Predicate<IBlockState> rottable = processor.has(
                        "rottable_blocks")
                        ? blockSet(processor.get("rottable_blocks"))
                        : state -> true;
                result.add((level, position, block) ->
                        rottable.test(block.blockState)
                                && random(position).nextFloat() > integrity
                                ? null : block);
            } else if ("minecraft:protected_blocks".equals(type)) {
                Predicate<IBlockState> protectedBlocks = blockSet(
                        processor.get("value"));
                result.add((level, position, block) ->
                        protectedBlocks.test(level.getBlockState(position))
                                ? null : block);
            } else if ("minecraft:rule".equals(type)) {
                JsonArray rules = processor.getAsJsonArray("rules");
                if (rules == null || rules.size() > 1024) throw new IllegalArgumentException("Invalid structure rules");
                List<Rule> parsed = new ArrayList<>();
                for (JsonElement rule : rules) parsed.add(new Rule(rule.getAsJsonObject()));
                result.add((level, position, block) -> {
                    Random random = random(position);
                    IBlockState location = level.getBlockState(position);
                    for (Rule rule : parsed) {
                        if (rule.input.test(block.blockState, random) && rule.location.test(location, random)
                                && rule.position.test(block.pos, random)) {
                            return new Template.BlockInfo(block.pos, rule.output,
                                    rule.output.getBlock() == block.blockState.getBlock() ? block.tileentityData
                                            : RFCStructureBlockStates.tileData(level, rule.output, block.tileentityData));
                        }
                    }
                    return block;
                });
            } else throw new IllegalArgumentException("Unsupported structure processor " + type);
        }
        return result;
    }

    private static Predicate<IBlockState> blockSet(JsonElement selector) {
        if (selector == null) {
            throw new IllegalArgumentException(
                    "Missing structure block set");
        }
        if (!selector.isJsonArray()) {
            return blockSet(selector.getAsString());
        }
        JsonArray entries = selector.getAsJsonArray();
        if (entries.size() > 1024) {
            throw new IllegalArgumentException(
                    "Oversized structure block set");
        }
        List<Predicate<IBlockState>> matches = new ArrayList<>();
        for (JsonElement entry : entries) {
            matches.add(blockSet(entry.getAsString()));
        }
        return anyBlock(matches);
    }

    private static Predicate<IBlockState> blockSet(String selector) {
        if ("#minecraft:doors".equals(selector)) {
            return state -> state.getBlock() instanceof BlockDoor;
        }
        if ("#minecraft:features_cannot_replace".equals(selector)) {
            return blockSet("minecraft:bedrock",
                    "minecraft:mob_spawner", "minecraft:chest",
                    "minecraft:end_portal_frame",
                    "minecraft:reinforced_deepslate");
        }
        if ("#minecraft:ancient_city_replaceable".equals(selector)) {
            return blockSet("minecraft:deepslate",
                    "minecraft:deepslate_bricks",
                    "minecraft:deepslate_tiles",
                    "minecraft:deepslate_brick_slab",
                    "minecraft:deepslate_tile_slab",
                    "minecraft:deepslate_brick_stairs",
                    "minecraft:deepslate_brick_wall",
                    "minecraft:deepslate_tile_wall",
                    "minecraft:cobbled_deepslate",
                    "minecraft:cracked_deepslate_bricks",
                    "minecraft:cracked_deepslate_tiles",
                    "minecraft:gray_wool");
        }
        if ("#minecraft:trail_ruins_replaceable".equals(selector)) {
            return blockSet("minecraft:gravel");
        }
        if (selector.startsWith("#")) {
            throw new IllegalArgumentException(
                    "Unsupported structure block tag " + selector);
        }
        return blockMatch(selector);
    }

    private static Predicate<IBlockState> blockSet(String... selectors) {
        List<Predicate<IBlockState>> matches = new ArrayList<>();
        for (String selector : selectors) {
            matches.add(blockMatch(selector));
        }
        return anyBlock(matches);
    }

    private static Predicate<IBlockState> anyBlock(
            List<Predicate<IBlockState>> matches) {
        return state -> {
            for (Predicate<IBlockState> match : matches) {
                if (match.test(state)) return true;
            }
            return false;
        };
    }

    private static Predicate<IBlockState> blockMatch(String encoded) {
        IBlockState expected = RFCJigsawPlacement.parseFinalState(encoded);
        java.util.Set<IProperty<?>> properties =
                RFCStructureBlockStates.matchedProperties(encoded, expected);
        return state -> {
            if (state.getBlock() != expected.getBlock()
                    && !(state.getBlock() == net.minecraft.init.Blocks
                    .FLOWING_WATER && expected.getBlock()
                    == net.minecraft.init.Blocks.WATER)) {
                return false;
            }
            for (IProperty<?> property : properties) {
                if (!state.getValue(property)
                        .equals(expected.getValue(property))) {
                    return false;
                }
            }
            return true;
        };
    }

    private static Random random(BlockPos position) {
        long seed = (long) (position.getX() * 3129871) ^ (long) position.getZ() * 116129781L ^ position.getY();
        seed = seed * seed * 42317861L + seed * 11L;
        return new Random(seed >> 16);
    }

    private static BiPredicate<IBlockState, Random> predicate(JsonObject definition) {
        String type = definition.get("predicate_type").getAsString();
        if ("minecraft:always_true".equals(type)) return (state, random) -> true;
        if ("minecraft:tag_match".equals(type)) {
            if (!"minecraft:doors".equals(definition.get("tag").getAsString())) {
                throw new IllegalArgumentException("Unsupported structure block tag " + definition.get("tag"));
            }
            return (state, random) -> state.getBlock() instanceof BlockDoor;
        }
        if (!("minecraft:block_match".equals(type) || "minecraft:random_block_match".equals(type)
                || "minecraft:blockstate_match".equals(type))) throw new IllegalArgumentException("Unsupported structure predicate " + type);
        String encoded = definition.get("minecraft:blockstate_match".equals(type) ? "block_state" : "block").getAsString();
        IBlockState expected = RFCJigsawPlacement.parseFinalState(encoded);
        java.util.Set<IProperty<?>> properties = RFCStructureBlockStates.matchedProperties(encoded, expected);
        boolean randomized = "minecraft:random_block_match".equals(type);
        float chance = randomized ? definition.get("probability").getAsFloat() : 1.0F;
        if (!Float.isFinite(chance) || chance < 0.0F || chance > 1.0F) throw new IllegalArgumentException("Invalid structure predicate probability");
        return (state, random) -> {
            if (state.getBlock() != expected.getBlock()) {
                if (!(state.getBlock() == net.minecraft.init.Blocks.FLOWING_WATER
                        && expected.getBlock() == net.minecraft.init.Blocks.WATER)) return false;
            }
            for (IProperty<?> property : properties) {
                if (!state.getValue(property).equals(expected.getValue(property))) return false;
            }
            return !randomized || random.nextFloat() < chance;
        };
    }

    private static final class Rule {
        private final BiPredicate<IBlockState, Random> input;
        private final BiPredicate<IBlockState, Random> location;
        private final BiPredicate<BlockPos, Random> position;
        private final IBlockState output;

        private Rule(JsonObject definition) {
            if (definition.has("block_entity_modifier")) {
                throw new IllegalArgumentException("Unsupported structure rule extension");
            }
            input = predicate(definition.getAsJsonObject("input_predicate"));
            location = predicate(definition.getAsJsonObject("location_predicate"));
            position = positionPredicate(definition.getAsJsonObject("position_predicate"));
            output = RFCJigsawPlacement.parseFinalState(definition.get("output_state").getAsString());
        }
    }

    private static BiPredicate<BlockPos, Random> positionPredicate(JsonObject definition) {
        if (definition == null || "minecraft:always_true".equals(definition.get("predicate_type").getAsString())) {
            return (position, random) -> true;
        }
        if (!"minecraft:axis_aligned_linear_pos".equals(definition.get("predicate_type").getAsString())) {
            throw new IllegalArgumentException("Unsupported structure position predicate");
        }
        net.minecraft.util.EnumFacing.Axis axis = definition.has("axis")
                ? net.minecraft.util.EnumFacing.Axis.byName(definition.get("axis").getAsString()) : net.minecraft.util.EnumFacing.Axis.Y;
        int minimum = definition.has("min_dist") ? definition.get("min_dist").getAsInt() : 0;
        int maximum = definition.has("max_dist") ? definition.get("max_dist").getAsInt() : 0;
        float low = definition.has("min_chance") ? definition.get("min_chance").getAsFloat() : 0.0F;
        float high = definition.has("max_chance") ? definition.get("max_chance").getAsFloat() : 0.0F;
        if (axis == null || minimum >= maximum || !Float.isFinite(low) || !Float.isFinite(high)
                || low < 0 || high < 0 || low > 1 || high > 1) {
            throw new IllegalArgumentException("Invalid structure position predicate");
        }
        return (position, random) -> {
            int distance = Math.abs(axis == net.minecraft.util.EnumFacing.Axis.X ? position.getX()
                    : axis == net.minecraft.util.EnumFacing.Axis.Z ? position.getZ() : position.getY());
            float progress = Math.max(0.0F, Math.min(1.0F, (float) (distance - minimum) / (maximum - minimum)));
            return random.nextFloat() <= low + (high - low) * progress;
        };
    }
}
