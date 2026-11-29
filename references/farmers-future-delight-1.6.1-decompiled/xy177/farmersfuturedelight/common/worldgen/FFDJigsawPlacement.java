/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  net.minecraft.block.BlockBed
 *  net.minecraft.block.BlockBed$EnumPartType
 *  net.minecraft.block.BlockBush
 *  net.minecraft.block.BlockCarpet
 *  net.minecraft.block.BlockDoublePlant
 *  net.minecraft.block.BlockTorch
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagIntArray
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.nbt.NBTTagLong
 *  net.minecraft.nbt.NBTUtil
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Axis
 *  net.minecraft.util.Mirror
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.Rotation
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.gen.structure.StructureBoundingBox
 *  net.minecraft.world.gen.structure.StructureComponent
 *  net.minecraft.world.gen.structure.StructureVillagePieces$PieceWeight
 *  net.minecraft.world.gen.structure.template.ITemplateProcessor
 *  net.minecraft.world.gen.structure.template.PlacementSettings
 *  net.minecraft.world.gen.structure.template.Template
 *  net.minecraft.world.gen.structure.template.Template$BlockInfo
 *  net.minecraft.world.gen.structure.template.TemplateManager
 *  net.minecraftforge.common.IPlantable
 *  net.minecraftforge.fluids.Fluid
 *  net.minecraftforge.fluids.FluidRegistry
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.common.worldgen;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Random;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.function.IntBinaryOperator;
import net.minecraft.block.BlockBed;
import net.minecraft.block.BlockBush;
import net.minecraft.block.BlockCarpet;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.BlockTorch;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagIntArray;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagLong;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Mirror;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureVillagePieces;
import net.minecraft.world.gen.structure.template.ITemplateProcessor;
import net.minecraft.world.gen.structure.template.PlacementSettings;
import net.minecraft.world.gen.structure.template.Template;
import net.minecraft.world.gen.structure.template.TemplateManager;
import net.minecraftforge.common.IPlantable;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.block.BlockJigsaw;
import xy177.farmersfuturedelight.common.tile.TileEntityJigsaw;
import xy177.farmersfuturedelight.common.worldgen.FFDJigsawEntities;
import xy177.farmersfuturedelight.common.worldgen.FFDJigsawFeatures;
import xy177.farmersfuturedelight.common.worldgen.FFDStructureBeard;
import xy177.farmersfuturedelight.common.worldgen.FFDStructureBlockStates;
import xy177.farmersfuturedelight.common.worldgen.FFDStructureProcessors;
import xy177.farmersfuturedelight.common.worldgen.FFDStructureResources;
import xy177.farmersfuturedelight.common.worldgen.FFDStructureTerrain;
import xy177.farmersfuturedelight.common.worldgen.FFDVillageExtensions;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public final class FFDJigsawPlacement {
    private static final ResourceLocation EMPTY = new ResourceLocation("minecraft:empty");
    private static final int MAX_PIECES = 512;
    private static final int MAX_ATTEMPTS = 32768;
    private static final int MAX_DISTANCE = 128;
    private static final int MAX_EXTERNAL_POOL_WEIGHT = 8192;
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Village Generation");
    private static final Set<String> LOGGED_EXTERNAL_POOL_LIMITS = Collections.synchronizedSet(new HashSet());
    private static final Field TEMPLATE_BLOCKS = ObfuscationReflectionHelper.findField(Template.class, (String)"field_186270_a");
    private static final Field TEMPLATE_FOLDER = ObfuscationReflectionHelper.findField(TemplateManager.class, (String)"field_186241_b");
    private static final Map<TemplateManager, Map<ResourceLocation, Template>> MATERIAL_TEMPLATES = new WeakHashMap<TemplateManager, Map<ResourceLocation, Template>>();
    private static final Map<WorldServer, Map<ResourceLocation, Template>> WORLD_TEMPLATES = new WeakHashMap<WorldServer, Map<ResourceLocation, Template>>();

    private FFDJigsawPlacement() {
    }

    public static int generate(WorldServer world, TileEntityJigsaw source, int levels, boolean keepJigsaws) {
        NBTTagCompound data = source.getDefinition();
        IBlockState state = world.func_180495_p(source.func_174877_v());
        if (!(state.func_177230_c() instanceof BlockJigsaw)) {
            throw new IllegalArgumentException("jigsaw");
        }
        BlockPos start = source.func_174877_v().func_177972_a(((BlockJigsaw.Orientation)((Object)state.func_177229_b(BlockJigsaw.ORIENTATION))).front);
        Plan plan = FFDJigsawPlacement.plan(world, new ResourceLocation(data.func_74779_i("pool")), new ResourceLocation(data.func_74779_i("target")), levels, start, world.field_73012_v);
        plan.place(world, keepJigsaws);
        return plan.pieces.size();
    }

    public static Plan plan(WorldServer world, ResourceLocation pool, ResourceLocation target, int levels, BlockPos position, Random random) {
        return FFDJigsawPlacement.plan(world, pool, target, levels, position, random, (blockX, blockZ) -> {
            BlockPos column = new BlockPos(blockX, 0, blockZ);
            if (!world.func_175667_e(column)) {
                throw new IllegalArgumentException("Jigsaw terrain requires loaded chunks");
            }
            return world.func_189649_b(blockX, blockZ);
        }, false);
    }

    public static Plan plan(WorldServer world, ResourceLocation pool, ResourceLocation target, int levels, BlockPos position, Random random, IntBinaryOperator heights, boolean projectStart) {
        return FFDJigsawPlacement.plan(world, pool, target, levels, position, random, heights, projectStart, null);
    }

    static Plan plan(WorldServer world, ResourceLocation pool, ResourceLocation target, int levels, BlockPos position, Random random, IntBinaryOperator heights, boolean projectStart, FFDVillageExtensions extensions) {
        return FFDJigsawPlacement.plan(world, pool, target, levels, position, random, heights, projectStart, extensions, projectStart ? 80 : 128);
    }

    static Plan plan(WorldServer world, ResourceLocation pool, ResourceLocation target, int levels, BlockPos position, Random random, IntBinaryOperator heights, boolean projectStart, FFDVillageExtensions extensions, int maxDistance) {
        return FFDJigsawPlacement.plan(world, pool, target, levels, position, random, heights, projectStart, extensions, maxDistance, projectStart);
    }

    static Plan plan(WorldServer world, ResourceLocation pool, ResourceLocation target, int levels, BlockPos position, Random random, IntBinaryOperator heights, boolean projectStart, FFDVillageExtensions extensions, int maxDistance, boolean expandPieces) {
        StructureVillagePieces.PieceWeight toroQuestKeep;
        if (levels < 0 || levels > 20) {
            throw new IllegalArgumentException("levels: 0..20");
        }
        Context context = new Context(world, position, heights);
        Pool starting = context.pool(pool);
        Rotation rotation = Rotation.values()[random.nextInt(4)];
        Element rootElement = starting.random(random);
        if (rootElement == null || rootElement.isEmpty()) {
            return new Plan(Collections.emptyList(), Collections.emptyList());
        }
        Template rootTemplate = context.template(rootElement);
        Piece root = new Piece(rootElement, rootTemplate, rotation, position);
        Connector anchor = null;
        if (target != null) {
            for (Connector candidate : root.connectors(random)) {
                if (!target.equals((Object)candidate.name)) continue;
                anchor = candidate;
                break;
            }
        }
        if (target != null && anchor == null) {
            throw new IllegalArgumentException("Missing start connector " + target + " in " + rootElement.location);
        }
        root = new Piece(rootElement, rootTemplate, rotation, anchor == null ? position : position.func_177973_b((Vec3i)anchor.position.func_177973_b((Vec3i)position)));
        if (projectStart) {
            int centerX = (((Piece)root).bounds.field_78897_a + ((Piece)root).bounds.field_78893_d) / 2;
            int centerZ = (((Piece)root).bounds.field_78896_c + ((Piece)root).bounds.field_78892_f) / 2;
            int offset = heights.applyAsInt(centerX, centerZ) - ((Piece)root).bounds.field_78895_b - 1;
            root = new Piece(rootElement, rootTemplate, rotation, root.origin.func_177982_a(0, offset, 0));
        }
        if (((Piece)root).bounds.field_78895_b < FFDHeightHooks.minY((World)world) || ((Piece)root).bounds.field_78894_e >= FFDHeightHooks.maxYExclusive((World)world)) {
            return new Plan(Collections.emptyList(), Collections.emptyList());
        }
        root.space = context.space;
        context.center = new BlockPos((((Piece)root).bounds.field_78897_a + ((Piece)root).bounds.field_78893_d) / 2, ((Piece)root).bounds.field_78895_b + 1, (((Piece)root).bounds.field_78896_c + ((Piece)root).bounds.field_78892_f) / 2);
        context.maxDistance = maxDistance;
        context.space.occupied.add(root.bounds);
        context.pieces.add(root);
        PriorityQueue<Expansion> queue = new PriorityQueue<Expansion>(Comparator.comparingInt(expansion -> ((Expansion)expansion).priority).reversed().thenComparingLong(expansion -> ((Expansion)expansion).order));
        long sequence = 0L;
        if (levels > 0) {
            queue.add(new Expansion(root, 0, 0, sequence++));
        }
        StructureVillagePieces.PieceWeight pieceWeight = toroQuestKeep = extensions == null ? null : extensions.toroQuestKeep();
        while (!queue.isEmpty()) {
            Expansion expansion2 = (Expansion)queue.remove();
            block2: for (Connector source : expansion2.parent.connectors(random)) {
                List<Element> elements;
                if (EMPTY.equals((Object)source.pool)) continue;
                Pool choices = context.pool(source.pool);
                List list = elements = expansion2.depth == levels ? new ArrayList() : choices.shuffled(random);
                if (extensions != null && expansion2.depth < levels && source.pool.func_110623_a().endsWith("/houses")) {
                    FFDJigsawPlacement.appendExternalCandidates(elements, extensions.available(), source.pool, random);
                    Collections.shuffle(elements, random);
                }
                if (toroQuestKeep != null && expansion2.parent.space == context.space && source.front.func_176740_k() != EnumFacing.Axis.Y && source.pool.func_110623_a().endsWith("/streets") && !expansion2.parent.bounds.func_175898_b((Vec3i)source.position.func_177972_a(source.front))) {
                    elements.add(Element.external(toroQuestKeep));
                }
                elements.addAll(context.pool(choices.fallback).shuffled(random));
                boolean accepted = false;
                for (Element element : elements) {
                    if (element.external != null) {
                        if (element.external == toroQuestKeep) {
                            BlockPos entrance = source.position.func_177972_a(source.front);
                            StructureComponent keep = extensions.buildToroQuestKeep(entrance = new BlockPos(entrance.func_177958_n(), context.height(entrance), entrance.func_177952_p()), source.front, expansion2.depth + 1, random);
                            if (keep == null || !context.fitsToroQuestKeep(keep.func_74874_b())) continue;
                            context.externalPieces.add(keep);
                            context.space.occupied.add(keep.func_74874_b());
                            toroQuestKeep = null;
                            accepted = true;
                            continue block2;
                        }
                        CollisionSpace space = expansion2.parent.childSpace(source);
                        ArrayList<StructureBoundingBox> occupied = new ArrayList<StructureBoundingBox>(space.occupied);
                        List<StructureComponent> additions = extensions.build(element.external, source.position.func_177972_a(source.front), source.front, expansion2.depth + 1, occupied, space.enclosing, random);
                        if (additions.isEmpty()) continue;
                        context.externalPieces.addAll(additions);
                        for (StructureComponent addition : additions) {
                            space.occupied.add(addition.func_74874_b());
                        }
                        accepted = true;
                        continue block2;
                    }
                    if (element.isEmpty()) continue block2;
                    Template template = context.template(element);
                    ArrayList rotations = new ArrayList();
                    Collections.addAll(rotations, Rotation.values());
                    Collections.shuffle(rotations, random);
                    for (Rotation candidateRotation : rotations) {
                        for (Connector candidate : FFDJigsawPlacement.connectors(template, candidateRotation, BlockPos.field_177992_a, random)) {
                            CollisionSpace space;
                            if (!source.canAttach(candidate)) continue;
                            if (++context.attempts > 32768) {
                                throw new IllegalArgumentException("Jigsaw planning limit exceeded");
                            }
                            BlockPos origin = source.position.func_177972_a(source.front).func_177973_b((Vec3i)candidate.position);
                            if (expansion2.parent.element.terrainMatching || element.terrainMatching) {
                                origin = new BlockPos(origin.func_177958_n(), context.height(source.position) - candidate.position.func_177956_o(), origin.func_177952_p());
                            }
                            Piece placed = new Piece(element, template, candidateRotation, origin);
                            if (expandPieces) {
                                context.expand(placed);
                            }
                            if (!context.fits(placed, space = expansion2.parent.childSpace(source))) continue;
                            placed.space = space;
                            space.occupied.add(placed.bounds);
                            if (context.pieces.size() >= 512) {
                                throw new IllegalArgumentException("Jigsaw piece limit exceeded");
                            }
                            context.pieces.add(placed);
                            int sourceLocalY = source.position.func_177956_o() - ((Piece)((Expansion)expansion2).parent).bounds.field_78895_b;
                            int targetLocalY = candidate.position.func_177956_o();
                            int deltaY = sourceLocalY - targetLocalY + source.front.func_96559_d();
                            placed.groundDelta = element.terrainMatching ? 1 : expansion2.parent.groundDelta - deltaY;
                            int junctionY = !expansion2.parent.element.terrainMatching ? source.position.func_177956_o() : (!element.terrainMatching ? ((Piece)placed).bounds.field_78895_b + targetLocalY : context.height(source.position) + deltaY / 2);
                            BlockPos nextPosition = source.position.func_177972_a(source.front);
                            expansion2.parent.junctions.add(new BlockPos(nextPosition.func_177958_n(), junctionY - sourceLocalY + expansion2.parent.groundDelta, nextPosition.func_177952_p()));
                            placed.junctions.add(new BlockPos(source.position.func_177958_n(), junctionY - targetLocalY + placed.groundDelta, source.position.func_177952_p()));
                            if (expansion2.depth + 1 <= levels) {
                                queue.add(new Expansion(placed, expansion2.depth + 1, source.placementPriority, sequence++));
                            }
                            accepted = true;
                            break;
                        }
                        if (!accepted) continue;
                        break;
                    }
                    if (!accepted) continue;
                    continue block2;
                }
            }
        }
        return new Plan(context.pieces, context.externalPieces);
    }

    private static void appendExternalCandidates(List<Element> elements, List<StructureVillagePieces.PieceWeight> weights, ResourceLocation pool, Random random) {
        if (weights.isEmpty()) {
            return;
        }
        int capacity = 8192 - elements.size();
        if (capacity <= 0) {
            FFDJigsawPlacement.warnExternalPool(pool + ":capacity", "Skipping external village buildings for pool {} because its native candidate weight already uses {} of the {}-entry safety budget", pool, elements.size(), 8192);
            return;
        }
        if (weights.size() > capacity) {
            ArrayList<StructureVillagePieces.PieceWeight> selected = new ArrayList<StructureVillagePieces.PieceWeight>(weights);
            Collections.shuffle(selected, random);
            FFDJigsawPlacement.warnExternalPool(pool + ":types", "External village pool {} exposes {} building types but only {} candidate slots remain; selecting a bounded subset without aborting world generation", pool, weights.size(), capacity);
            for (int index = 0; index < capacity; ++index) {
                elements.add(Element.external((StructureVillagePieces.PieceWeight)selected.get(index)));
            }
            return;
        }
        long totalWeight = 0L;
        for (StructureVillagePieces.PieceWeight weight : weights) {
            totalWeight += (long)weight.field_75088_b;
        }
        if (totalWeight <= (long)capacity) {
            for (StructureVillagePieces.PieceWeight weight : weights) {
                for (int index = 0; index < weight.field_75088_b; ++index) {
                    elements.add(Element.external(weight));
                }
            }
            return;
        }
        FFDJigsawPlacement.warnExternalPool(pool + ":weight", "External village pool {} has total building weight {} but only {} candidate slots remain; normalizing external weights", pool, totalWeight, capacity);
        ArrayList<ExternalCandidate> candidates = new ArrayList<ExternalCandidate>(weights.size());
        int extraCapacity = capacity - weights.size();
        int assignedExtra = 0;
        for (StructureVillagePieces.PieceWeight weight : weights) {
            long share = (long)weight.field_75088_b * (long)extraCapacity;
            int copies = 1 + (int)(share / totalWeight);
            assignedExtra += copies - 1;
            candidates.add(new ExternalCandidate(weight, copies, share % totalWeight));
        }
        int remaining = extraCapacity - assignedExtra;
        Collections.sort(candidates, (left, right) -> {
            int result = Long.compare(((ExternalCandidate)right).remainder, ((ExternalCandidate)left).remainder);
            if (result != 0) {
                return result;
            }
            return ((ExternalCandidate)left).weight.field_75090_a.getName().compareTo(((ExternalCandidate)right).weight.field_75090_a.getName());
        });
        for (int index = 0; index < remaining; ++index) {
            ((ExternalCandidate)candidates.get(index)).copies++;
        }
        for (ExternalCandidate candidate : candidates) {
            for (int index = 0; index < candidate.copies; ++index) {
                elements.add(Element.external(candidate.weight));
            }
        }
    }

    private static void warnExternalPool(String key, String message, Object ... arguments) {
        if (LOGGED_EXTERNAL_POOL_LIMITS.add(key)) {
            LOGGER.warn(message, arguments);
        }
    }

    public static IBlockState parseFinalState(String value) {
        String name;
        int opening = value.indexOf(91);
        String string = name = opening < 0 ? value : value.substring(0, opening);
        if (name.startsWith("minecraft:potted_")) {
            FFDJigsawPlacement.finalStateData(value);
            return Blocks.field_150457_bL.func_176223_P();
        }
        return FFDStructureBlockStates.parse(value);
    }

    private static NBTTagCompound finalStateData(String value) {
        String item;
        String prefix = "minecraft:potted_";
        if (!value.startsWith(prefix)) {
            return null;
        }
        String plant = value.substring(prefix.length());
        int metadata = 0;
        String[] woods = new String[]{"oak", "spruce", "birch", "jungle", "acacia", "dark_oak"};
        String[] flowers = new String[]{"poppy", "blue_orchid", "allium", "azure_bluet", "red_tulip", "orange_tulip", "white_tulip", "pink_tulip", "oxeye_daisy"};
        if (plant.endsWith("_sapling")) {
            metadata = Arrays.asList(woods).indexOf(plant.substring(0, plant.length() - 8));
            if (metadata < 0) {
                throw new IllegalArgumentException("Unknown potted plant " + value);
            }
            item = "sapling";
        } else if (Arrays.asList(flowers).contains(plant)) {
            metadata = Arrays.asList(flowers).indexOf(plant);
            item = "red_flower";
        } else if ("dandelion".equals(plant)) {
            item = "yellow_flower";
        } else if ("dead_bush".equals(plant)) {
            item = "deadbush";
        } else if ("fern".equals(plant)) {
            item = "tallgrass";
            metadata = 2;
        } else if ("cactus".equals(plant) || "red_mushroom".equals(plant) || "brown_mushroom".equals(plant)) {
            item = plant;
        } else {
            throw new IllegalArgumentException("Unknown potted plant " + value);
        }
        NBTTagCompound data = new NBTTagCompound();
        data.func_74778_a("id", "minecraft:flower_pot");
        data.func_74778_a("Item", "minecraft:" + item);
        data.func_74768_a("Data", metadata);
        return data;
    }

    private static boolean placePiece(WorldServer world, Piece piece, StructureBoundingBox bounds, boolean keepJigsaws, long seed) {
        return FFDJigsawPlacement.placePiece(world, piece, bounds, keepJigsaws, seed, new HashMap<BlockPos, Template.BlockInfo>());
    }

    private static boolean placePiece(WorldServer world, Piece piece, StructureBoundingBox bounds, boolean keepJigsaws, long seed, Map<BlockPos, Template.BlockInfo> beds) {
        if (piece.template instanceof FeatureTemplate && !((FeatureTemplate)piece.template).isAreaLoaded((World)world, piece.origin)) {
            return false;
        }
        PlacementSettings settings = new BedPlacement(beds).func_186220_a(piece.rotation).func_186222_a(false).func_186223_a(bounds).func_189949_a(Long.valueOf(seed));
        piece.template.func_189960_a((World)world, piece.origin, (level, position, block) -> {
            if (block.field_186243_b.func_177230_c() == Blocks.field_189881_dj) {
                return null;
            }
            if (!(block.field_186243_b.func_177230_c() instanceof BlockJigsaw) || keepJigsaws) {
                return new Template.BlockInfo(block.field_186242_a, block.field_186243_b, block.field_186244_c == null ? null : block.field_186244_c.func_74737_b());
            }
            NBTTagCompound data = block.field_186244_c;
            String finalState = data == null || !data.func_150297_b("final_state", 8) ? "minecraft:air" : data.func_74779_i("final_state");
            IBlockState resolved = FFDJigsawPlacement.parseFinalState(finalState);
            return resolved.func_177230_c() == Blocks.field_189881_dj ? null : new Template.BlockInfo(block.field_186242_a, resolved, FFDJigsawPlacement.finalStateData(finalState));
        }, settings, 2);
        FFDJigsawPlacement.applyFluids((World)world, piece.template, piece.origin, settings);
        FFDJigsawPlacement.placeBeds(world, beds);
        return true;
    }

    private static Template.BlockInfo deferBed(BlockPos position, Template.BlockInfo block, PlacementSettings settings) {
        if (!(settings instanceof BedPlacement)) {
            return block;
        }
        Map beds = ((BedPlacement)settings).beds;
        if (!(block.field_186243_b.func_177230_c() instanceof BlockBed) && !FFDJigsawPlacement.isAttachment(block.field_186243_b)) {
            beds.remove(position);
            return block;
        }
        beds.put(position, new Template.BlockInfo(position, block.field_186243_b, block.field_186244_c == null ? null : block.field_186244_c.func_74737_b()));
        return null;
    }

    private static boolean isAttachment(IBlockState state) {
        return state.func_177230_c() instanceof BlockBush || state.func_177230_c() instanceof BlockTorch || state.func_177230_c() instanceof BlockCarpet;
    }

    private static BlockPos attachmentSupport(BlockPos position, IBlockState state) {
        return state.func_177230_c() instanceof BlockTorch ? position.func_177972_a(((EnumFacing)state.func_177229_b((IProperty)BlockTorch.field_176596_a)).func_176734_d()) : position.func_177977_b();
    }

    private static boolean canPlaceAttachment(World world, BlockPos position, IBlockState state) {
        if (state.func_177230_c() instanceof BlockTorch) {
            return state.func_177230_c().func_176198_a(world, position, (EnumFacing)state.func_177229_b((IProperty)BlockTorch.field_176596_a));
        }
        if (state.func_177230_c() instanceof BlockBush) {
            return ((BlockBush)state.func_177230_c()).func_180671_f(world, position, state);
        }
        return state.func_177230_c().func_176196_c(world, position);
    }

    private static void prepareSupport(World world, BlockPos position, IBlockState replacement) {
        if (world.func_180495_p(position).equals(replacement)) {
            return;
        }
        for (EnumFacing direction : EnumFacing.field_82609_l) {
            boolean supported;
            IBlockState attachment;
            BlockPos adjacent = position.func_177972_a(direction);
            if (!world.func_175667_e(adjacent) || !FFDJigsawPlacement.isAttachment(attachment = world.func_180495_p(adjacent)) || !FFDJigsawPlacement.attachmentSupport(adjacent, attachment).equals((Object)position)) continue;
            if (attachment.func_177230_c() instanceof IPlantable) {
                supported = replacement.func_177230_c().canSustainPlant(replacement, (IBlockAccess)world, position, EnumFacing.UP, (IPlantable)attachment.func_177230_c());
            } else if (attachment.func_177230_c() instanceof BlockTorch) {
                supported = direction == EnumFacing.UP ? replacement.func_177230_c().canPlaceTorchOnTop(replacement, (IBlockAccess)world, position) : replacement.isSideSolid((IBlockAccess)world, position, direction);
            } else {
                boolean bl = supported = !replacement.func_177230_c().isAir(replacement, (IBlockAccess)world, position);
            }
            if (supported) continue;
            if (attachment.func_177230_c() instanceof BlockDoublePlant && world.func_180495_p(adjacent.func_177984_a()).func_177230_c() == attachment.func_177230_c()) {
                world.func_180501_a(adjacent.func_177984_a(), Blocks.field_150350_a.func_176223_P(), 2);
            }
            world.func_180501_a(adjacent, Blocks.field_150350_a.func_176223_P(), 2);
        }
    }

    private static BlockPos bedPartner(Template.BlockInfo bed) {
        EnumFacing facing = (EnumFacing)bed.field_186243_b.func_177229_b((IProperty)BlockBed.field_185512_D);
        return bed.field_186242_a.func_177972_a(bed.field_186243_b.func_177229_b((IProperty)BlockBed.field_176472_a) == BlockBed.EnumPartType.FOOT ? facing : facing.func_176734_d());
    }

    private static boolean hasBedPartner(Template.BlockInfo bed, Map<BlockPos, Template.BlockInfo> beds) {
        Template.BlockInfo partner = beds.get(FFDJigsawPlacement.bedPartner(bed));
        return partner != null && partner.field_186243_b.func_177230_c() == bed.field_186243_b.func_177230_c() && partner.field_186243_b.func_177229_b((IProperty)BlockBed.field_176472_a) != bed.field_186243_b.func_177229_b((IProperty)BlockBed.field_176472_a) && partner.field_186243_b.func_177229_b((IProperty)BlockBed.field_185512_D) == bed.field_186243_b.func_177229_b((IProperty)BlockBed.field_185512_D);
    }

    private static boolean placeBeds(WorldServer world, Map<BlockPos, Template.BlockInfo> beds) {
        if (beds.isEmpty()) {
            return false;
        }
        boolean changed = false;
        ArrayList<Template.BlockInfo> deferred = new ArrayList<Template.BlockInfo>(beds.values());
        deferred.sort(Comparator.comparingInt(block -> block.field_186242_a.func_177956_o()));
        for (Template.BlockInfo bed : deferred) {
            if (FFDJigsawPlacement.isAttachment(bed.field_186243_b)) {
                BlockPos support = FFDJigsawPlacement.attachmentSupport(bed.field_186242_a, bed.field_186243_b);
                if (!world.func_175667_e(bed.field_186242_a) || !world.func_175667_e(support)) continue;
                if (FFDJigsawPlacement.canPlaceAttachment((World)world, bed.field_186242_a, bed.field_186243_b)) {
                    world.func_180501_a(bed.field_186242_a, bed.field_186243_b, 2);
                } else if (!world.func_175726_f(support).func_177419_t()) continue;
                beds.remove(bed.field_186242_a);
                changed = true;
                continue;
            }
            if (!beds.containsKey(bed.field_186242_a) || !FFDJigsawPlacement.hasBedPartner(bed, beds) || !world.func_175667_e(bed.field_186242_a) || !world.func_175667_e(FFDJigsawPlacement.bedPartner(bed))) continue;
            Template.BlockInfo partner = beds.remove(FFDJigsawPlacement.bedPartner(bed));
            beds.remove(bed.field_186242_a);
            for (Template.BlockInfo half : new Template.BlockInfo[]{bed, partner}) {
                world.func_180501_a(half.field_186242_a, half.field_186243_b, 2);
                TileEntity tile = world.func_175625_s(half.field_186242_a);
                if (tile == null || half.field_186244_c == null) continue;
                NBTTagCompound data = half.field_186244_c.func_74737_b();
                data.func_74768_a("x", half.field_186242_a.func_177958_n());
                data.func_74768_a("y", half.field_186242_a.func_177956_o());
                data.func_74768_a("z", half.field_186242_a.func_177952_p());
                tile.func_145839_a(data);
                tile.func_70296_d();
                world.func_184138_a(half.field_186242_a, half.field_186243_b, half.field_186243_b, 2);
            }
            world.func_175722_b(bed.field_186242_a, bed.field_186243_b.func_177230_c(), false);
            world.func_175722_b(partner.field_186242_a, partner.field_186243_b.func_177230_c(), false);
            changed = true;
        }
        return changed;
    }

    private static long columnKey(int blockX, int blockZ) {
        return (long)blockX << 32 ^ (long)blockZ & 0xFFFFFFFFL;
    }

    private static File poolFile(WorldServer world, ResourceLocation id) {
        File root = new File(world.func_72860_G().func_75765_b(), "data/ffd_template_pools");
        return new File(root, id.func_110624_b() + "/" + FFDJigsawPlacement.safePath(id) + ".json");
    }

    private static String poolResource(ResourceLocation id) {
        return "/assets/" + id.func_110624_b() + "/template_pools/" + FFDJigsawPlacement.safePath(id) + ".json";
    }

    static boolean hasPool(WorldServer world, ResourceLocation id) {
        return FFDJigsawPlacement.poolFile(world, id).isFile() || FFDJigsawPlacement.class.getResource(FFDJigsawPlacement.poolResource(id)) != null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Pool readPool(WorldServer world, ResourceLocation id) {
        File file = FFDJigsawPlacement.poolFile(world, id);
        try (InputStream input = file.isFile() ? new FileInputStream(file) : FFDJigsawPlacement.class.getResourceAsStream(FFDJigsawPlacement.poolResource(id));){
            if (input == null) {
                throw new IllegalArgumentException("Unknown template pool " + id);
            }
            JsonObject json = FFDStructureResources.readJson(input, "Oversized template pool " + id);
            ResourceLocation fallback = json.has("fallback") ? new ResourceLocation(json.get("fallback").getAsString()) : EMPTY;
            JsonArray entries = json.getAsJsonArray("elements");
            if (entries == null) throw new IllegalArgumentException("Invalid pool elements " + id);
            if (entries.size() > 1024) {
                throw new IllegalArgumentException("Invalid pool elements " + id);
            }
            ArrayList<Element> elements = new ArrayList<Element>();
            int totalWeight = 0;
            for (JsonElement entry : entries) {
                JsonObject weighted = entry.getAsJsonObject();
                int weight = weighted.get("weight").getAsInt();
                if (weight < 1) throw new IllegalArgumentException("Invalid pool weight " + id);
                if (weight > 150) throw new IllegalArgumentException("Invalid pool weight " + id);
                if ((totalWeight += weight) > 8192) {
                    throw new IllegalArgumentException("Invalid pool weight " + id);
                }
                elements.add(FFDJigsawPlacement.readElement(weighted.getAsJsonObject("element"), weight, 0));
            }
            Pool pool = new Pool(fallback, elements);
            return pool;
        }
        catch (IOException | RuntimeException exception) {
            throw new IllegalArgumentException("Cannot load template pool " + id + ": " + exception.getMessage(), exception);
        }
    }

    private static Element readElement(JsonObject definition, int weight, int depth) {
        String projection;
        if (depth > 8) {
            throw new IllegalArgumentException("Nested structure template group limit exceeded");
        }
        String type = definition.get("element_type").getAsString();
        String string = projection = definition.has("projection") ? definition.get("projection").getAsString() : "rigid";
        if (!"rigid".equals(projection) && !"terrain_matching".equals(projection)) {
            throw new IllegalArgumentException("Unsupported pool projection " + projection);
        }
        ArrayList<Element> children = new ArrayList<Element>();
        ResourceLocation location = null;
        ResourceLocation feature = null;
        if ("minecraft:list_pool_element".equals(type)) {
            JsonArray elements = definition.getAsJsonArray("elements");
            if (elements == null || elements.size() == 0 || elements.size() > 64) {
                throw new IllegalArgumentException("Invalid template group");
            }
            for (JsonElement element : elements) {
                JsonObject child = new JsonParser().parse(element.toString()).getAsJsonObject();
                child.addProperty("projection", projection);
                children.add(FFDJigsawPlacement.readElement(child, 1, depth + 1));
            }
        } else if ("minecraft:single_pool_element".equals(type) || "minecraft:legacy_single_pool_element".equals(type)) {
            location = new ResourceLocation(definition.get("location").getAsString());
        } else if ("minecraft:feature_pool_element".equals(type)) {
            feature = new ResourceLocation(definition.get("feature").getAsString());
            FFDJigsawFeatures.requireSupported(feature);
        } else if (!"minecraft:empty_pool_element".equals(type)) {
            throw new IllegalArgumentException("Unsupported pool element " + type);
        }
        return new Element(location, weight, definition.get("processors"), "minecraft:legacy_single_pool_element".equals(type), children, "terrain_matching".equals(projection), feature, definition);
    }

    private static Template primary(Template template) {
        if (template instanceof ProcessedTemplate) {
            return FFDJigsawPlacement.primary(((ProcessedTemplate)template).source);
        }
        if (template instanceof LayeredTemplate) {
            return FFDJigsawPlacement.primary((Template)((LayeredTemplate)template).layers.get(0));
        }
        return template;
    }

    static List<Template.BlockInfo> blocks(Template template) {
        try {
            return (List)TEMPLATE_BLOCKS.get(FFDJigsawPlacement.primary(template));
        }
        catch (IllegalAccessException exception) {
            throw new IllegalStateException("Cannot inspect structure template blocks", exception);
        }
    }

    private static Rotation inverse(Rotation rotation) {
        return rotation == Rotation.CLOCKWISE_90 ? Rotation.COUNTERCLOCKWISE_90 : (rotation == Rotation.COUNTERCLOCKWISE_90 ? Rotation.CLOCKWISE_90 : rotation);
    }

    private static void applyFluids(World world, Template template, BlockPos origin, PlacementSettings settings) {
        if (template instanceof LayeredTemplate) {
            for (Template layer : ((LayeredTemplate)template).layers) {
                FFDJigsawPlacement.applyFluids(world, layer, origin, settings);
            }
            return;
        }
        Template source = FFDJigsawPlacement.primary(template);
        if (!(source instanceof LoadedTemplate)) {
            return;
        }
        NBTTagList fluids = ((LoadedTemplate)source).fluids;
        for (int index = 0; index < fluids.func_74745_c(); ++index) {
            Fluid contained;
            NBTTagCompound fluid = fluids.func_150305_b(index);
            NBTTagList coordinates = fluid.func_150295_c("pos", 3);
            BlockPos position = origin.func_177971_a((Vec3i)Template.func_186266_a((PlacementSettings)settings, (BlockPos)new BlockPos(coordinates.func_186858_c(0), coordinates.func_186858_c(1), coordinates.func_186858_c(2))));
            StructureBoundingBox bounds = settings.func_186213_g();
            if (bounds != null && (position.func_177958_n() < bounds.field_78897_a || position.func_177958_n() > bounds.field_78893_d || position.func_177952_p() < bounds.field_78896_c || position.func_177952_p() > bounds.field_78892_f)) continue;
            if (template instanceof ProcessedTemplate && ((ProcessedTemplate)template).terrainMatching) {
                Integer surface = (Integer)((ProcessedTemplate)template).projectedHeights.get(FFDJigsawPlacement.columnKey(position.func_177958_n(), position.func_177952_p()));
                if (surface == null) {
                    throw new IllegalArgumentException("Missing projected fluid column");
                }
                position = new BlockPos(position.func_177958_n(), surface - 1 + coordinates.func_186858_c(1), position.func_177952_p());
            }
            if (bounds != null && !bounds.func_175898_b((Vec3i)position) || (contained = FluidRegistry.getFluid((String)new ResourceLocation(fluid.func_74779_i("fluid")).func_110623_a())) == null) continue;
            WaterloggedBlockApi.setContainedFluid(world, position, world.func_180495_p(position), contained, 2);
        }
    }

    private static String safePath(ResourceLocation id) {
        String path = id.func_110623_a();
        if (path.startsWith("/") || path.contains("..") || path.contains("\\") || ".".equals(id.func_110624_b()) || "..".equals(id.func_110624_b())) {
            throw new IllegalArgumentException("Invalid structure resource " + id);
        }
        return path;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static Template readTemplate(WorldServer world, ResourceLocation id) {
        File directory = new File(world.func_72860_G().func_75765_b(), "structures");
        if (FFDJigsawPlacement.templateFile(world, directory, id).isFile()) {
            return FFDJigsawPlacement.readTemplate(world, directory, id);
        }
        Map<WorldServer, Map<ResourceLocation, Template>> map = WORLD_TEMPLATES;
        synchronized (map) {
            Map templates = WORLD_TEMPLATES.computeIfAbsent(world, ignored -> new HashMap());
            return templates.computeIfAbsent(id, key -> FFDJigsawPlacement.readTemplate(world, directory, key));
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static Template readTemplate(TemplateManager manager, ResourceLocation id) {
        Map<TemplateManager, Map<ResourceLocation, Template>> map = MATERIAL_TEMPLATES;
        synchronized (map) {
            Map templates = MATERIAL_TEMPLATES.computeIfAbsent(manager, ignored -> new HashMap());
            return templates.computeIfAbsent(id, key -> {
                try {
                    return FFDJigsawPlacement.readTemplate(null, new File((String)TEMPLATE_FOLDER.get(manager)), key);
                }
                catch (IllegalAccessException exception) {
                    throw new IllegalStateException("Cannot read structure template directory", exception);
                }
            });
        }
    }

    private static File templateFile(WorldServer world, File directory, ResourceLocation id) {
        String path = FFDJigsawPlacement.safePath(id);
        File file = new File(directory, id.func_110624_b() + "/" + path + ".nbt");
        if (!file.isFile() && (world == null || "minecraft".equals(id.func_110624_b()))) {
            file = new File(directory, path + ".nbt");
        }
        return file;
    }

    /*
     * Exception decompiling
     */
    private static Template readTemplate(WorldServer world, File directory, ResourceLocation id) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 3 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private static String stateString(NBTTagCompound entry) {
        StringBuilder state = new StringBuilder(FFDStructureBlockStates.paletteName(entry));
        NBTTagCompound properties = FFDStructureBlockStates.paletteProperties(entry);
        if (!properties.func_82582_d()) {
            state.append('[');
            boolean first = true;
            for (String property : properties.func_150296_c()) {
                if (!first) {
                    state.append(',');
                }
                state.append(property).append('=').append(properties.func_74779_i(property));
                first = false;
            }
            state.append(']');
        }
        return state.toString();
    }

    private static List<Connector> readConnectors(Template template, Rotation rotation) {
        ArrayList<Connector> result = new ArrayList<Connector>();
        PlacementSettings settings = new PlacementSettings().func_186220_a(rotation).func_186214_a(Mirror.NONE);
        for (Template.BlockInfo block : FFDJigsawPlacement.blocks(template)) {
            if (!(block.field_186243_b.func_177230_c() instanceof BlockJigsaw)) continue;
            NBTTagCompound data = block.field_186244_c == null ? new NBTTagCompound() : block.field_186244_c;
            BlockJigsaw.Orientation orientation = (BlockJigsaw.Orientation)((Object)block.field_186243_b.func_185907_a(rotation).func_177229_b(BlockJigsaw.ORIENTATION));
            result.add(new Connector(Template.func_186266_a((PlacementSettings)settings, (BlockPos)block.field_186242_a), orientation, data));
        }
        return result;
    }

    private static List<Connector> connectors(Template template, Rotation rotation, BlockPos origin, Random random) {
        if (template instanceof FeatureTemplate) {
            return Collections.singletonList(new Connector(origin, BlockJigsaw.Orientation.DOWN_SOUTH, new NBTTagCompound(), true));
        }
        Template source = FFDJigsawPlacement.primary(template);
        List local = source instanceof LoadedTemplate ? ((LoadedTemplate)source).connectors(rotation) : FFDJigsawPlacement.readConnectors(source, rotation);
        ArrayList<Connector> result = new ArrayList<Connector>(local);
        Collections.shuffle(result, random);
        result.sort(Comparator.comparingInt(connector -> ((Connector)connector).selectionPriority).reversed());
        if (!BlockPos.field_177992_a.equals((Object)origin)) {
            for (int index = 0; index < result.size(); ++index) {
                Connector connector2 = (Connector)result.get(index);
                result.set(index, new Connector(origin.func_177971_a((Vec3i)connector2.position), connector2));
            }
        }
        return result;
    }

    private static final class Expansion {
        private final Piece parent;
        private final int depth;
        private final int priority;
        private final long order;

        private Expansion(Piece parent, int depth, int priority, long order) {
            this.parent = parent;
            this.depth = depth;
            this.priority = priority;
            this.order = order;
        }
    }

    private static final class Connector {
        private final BlockPos position;
        private final EnumFacing front;
        private final EnumFacing top;
        private final ResourceLocation name;
        private final ResourceLocation target;
        private final ResourceLocation pool;
        private final boolean aligned;
        private final String finalState;
        private final int selectionPriority;
        private final int placementPriority;

        private Connector(BlockPos position, BlockJigsaw.Orientation orientation, NBTTagCompound data) {
            this(position, orientation, data, false);
        }

        private Connector(BlockPos position, BlockJigsaw.Orientation orientation, NBTTagCompound data, boolean wildcard) {
            this.position = position;
            this.front = orientation.front;
            this.top = orientation.top;
            this.name = wildcard ? null : Connector.identifier(data, "name");
            this.target = Connector.identifier(data, "target");
            this.pool = Connector.identifier(data, "pool");
            this.aligned = data.func_150297_b("joint", 8) ? "aligned".equals(data.func_74779_i("joint")) : this.front.func_176740_k() != EnumFacing.Axis.Y;
            this.finalState = data.func_150297_b("final_state", 8) ? data.func_74779_i("final_state") : "minecraft:air";
            this.selectionPriority = data.func_74762_e("selection_priority");
            this.placementPriority = data.func_74762_e("placement_priority");
        }

        private Connector(BlockPos position, Connector local) {
            this.position = position;
            this.front = local.front;
            this.top = local.top;
            this.name = local.name;
            this.target = local.target;
            this.pool = local.pool;
            this.aligned = local.aligned;
            this.finalState = local.finalState;
            this.selectionPriority = local.selectionPriority;
            this.placementPriority = local.placementPriority;
        }

        private boolean canAttach(Connector other) {
            return !(this.front != other.front.func_176734_d() || this.aligned && this.top != other.top || other.name != null && !this.target.equals((Object)other.name));
        }

        private static ResourceLocation identifier(NBTTagCompound data, String key) {
            return data.func_150297_b(key, 8) && !data.func_74779_i(key).isEmpty() ? new ResourceLocation(data.func_74779_i(key)) : EMPTY;
        }
    }

    private static final class Piece {
        private final Element element;
        private final Template template;
        private final Rotation rotation;
        private final BlockPos origin;
        private final StructureBoundingBox bounds;
        private CollisionSpace space;
        private CollisionSpace inside;
        private int groundDelta = 1;
        private final List<BlockPos> junctions = new ArrayList<BlockPos>();

        private Piece(Element element, Template template, Rotation rotation, BlockPos origin) {
            this.element = element;
            this.template = template;
            this.rotation = rotation;
            this.origin = origin;
            BlockPos corner = origin.func_177971_a((Vec3i)Template.func_186266_a((PlacementSettings)this.settings(), (BlockPos)template.func_186259_a().func_177982_a(-1, -1, -1)));
            this.bounds = new StructureBoundingBox(Math.min(origin.func_177958_n(), corner.func_177958_n()), Math.min(origin.func_177956_o(), corner.func_177956_o()), Math.min(origin.func_177952_p(), corner.func_177952_p()), Math.max(origin.func_177958_n(), corner.func_177958_n()), Math.max(origin.func_177956_o(), corner.func_177956_o()), Math.max(origin.func_177952_p(), corner.func_177952_p()));
        }

        private PlacementSettings settings() {
            return new PlacementSettings().func_186220_a(this.rotation).func_186214_a(Mirror.NONE);
        }

        private List<Connector> connectors(Random random) {
            return FFDJigsawPlacement.connectors(this.template, this.rotation, this.origin, random);
        }

        private CollisionSpace childSpace(Connector connector) {
            if (!this.bounds.func_175898_b((Vec3i)connector.position.func_177972_a(connector.front))) {
                return this.space;
            }
            if (this.inside == null) {
                this.inside = new CollisionSpace(this.bounds);
            }
            return this.inside;
        }
    }

    private static final class CollisionSpace {
        private final StructureBoundingBox enclosing;
        private final List<StructureBoundingBox> occupied = new ArrayList<StructureBoundingBox>();

        private CollisionSpace(StructureBoundingBox enclosing) {
            this.enclosing = enclosing;
        }
    }

    private static final class Element {
        private final ResourceLocation location;
        private final int weight;
        private final JsonElement processors;
        private final boolean ignoreAir;
        private final List<Element> children;
        private final boolean terrainMatching;
        private final ResourceLocation feature;
        private final JsonObject definition;
        private StructureVillagePieces.PieceWeight external;

        private Element(ResourceLocation location, int weight, JsonElement processors, boolean ignoreAir, List<Element> children, boolean terrainMatching, ResourceLocation feature, JsonObject definition) {
            this.location = location;
            this.weight = weight;
            this.processors = processors;
            this.ignoreAir = ignoreAir;
            this.children = children;
            this.terrainMatching = terrainMatching;
            this.feature = feature;
            this.definition = definition;
        }

        private boolean isEmpty() {
            return this.location == null && this.feature == null && this.external == null && this.children.isEmpty();
        }

        private static Element external(StructureVillagePieces.PieceWeight weight) {
            Element result = new Element(null, 1, null, false, Collections.emptyList(), false, null, new JsonObject());
            result.external = weight;
            return result;
        }
    }

    private static final class ExternalCandidate {
        private final StructureVillagePieces.PieceWeight weight;
        private int copies;
        private final long remainder;

        private ExternalCandidate(StructureVillagePieces.PieceWeight weight, int copies, long remainder) {
            this.weight = weight;
            this.copies = copies;
            this.remainder = remainder;
        }
    }

    private static final class Pool {
        private final ResourceLocation fallback;
        private final List<Element> elements;

        private Pool(ResourceLocation fallback, List<Element> elements) {
            this.fallback = fallback;
            this.elements = elements;
        }

        private List<Element> shuffled(Random random) {
            ArrayList<Element> choices = new ArrayList<Element>();
            for (Element element : this.elements) {
                for (int index = 0; index < element.weight; ++index) {
                    choices.add(element);
                }
            }
            Collections.shuffle(choices, random);
            return choices;
        }

        private Element random(Random random) {
            int weight = 0;
            for (Element element : this.elements) {
                weight += element.weight;
            }
            if (weight == 0) {
                return null;
            }
            int selected = random.nextInt(weight);
            for (Element element : this.elements) {
                if ((selected -= element.weight) >= 0) continue;
                return element;
            }
            throw new IllegalStateException("Invalid jigsaw pool weight");
        }
    }

    private static final class LoadedTemplate
    extends Template {
        private final NBTTagList fluids;
        private final Map<Rotation, List<Connector>> connectors = new EnumMap<Rotation, List<Connector>>(Rotation.class);

        private LoadedTemplate(NBTTagList fluids) {
            this.fluids = fluids;
        }

        private synchronized List<Connector> connectors(Rotation rotation) {
            return this.connectors.computeIfAbsent(rotation, key -> FFDJigsawPlacement.readConnectors(this, key));
        }
    }

    private static final class LayeredTemplate
    extends Template {
        private final List<Template> layers;

        private LayeredTemplate(List<Template> layers) {
            this.layers = layers;
        }

        public BlockPos func_186259_a() {
            int width = 0;
            int height = 0;
            int depth = 0;
            for (Template layer : this.layers) {
                BlockPos size = layer.func_186259_a();
                width = Math.max(width, size.func_177958_n());
                height = Math.max(height, size.func_177956_o());
                depth = Math.max(depth, size.func_177952_p());
            }
            return new BlockPos(width, height, depth);
        }

        public void func_189960_a(World world, BlockPos position, ITemplateProcessor processor, PlacementSettings settings, int flags) {
            for (Template layer : this.layers) {
                layer.func_189960_a(world, position, processor, settings, flags);
            }
        }
    }

    private static final class FeatureTemplate
    extends Template {
        private final ResourceLocation feature;

        private FeatureTemplate(ResourceLocation feature) {
            this.feature = feature;
        }

        private boolean isAreaLoaded(World world, BlockPos origin) {
            return FFDJigsawFeatures.isAreaLoaded(world, this.feature, origin);
        }

        public BlockPos func_186259_a() {
            return new BlockPos(1, 1, 1);
        }

        public void func_189960_a(World world, BlockPos position, ITemplateProcessor processor, PlacementSettings settings, int flags) {
            StructureBoundingBox bounds = settings.func_186213_g();
            if (bounds == null || bounds.func_175898_b((Vec3i)position)) {
                FFDJigsawFeatures.place(world, this.feature, position, settings.func_189947_a(position));
            }
        }
    }

    private static final class ProcessedTemplate
    extends Template {
        private final Template source;
        private final List<FFDStructureProcessors.Processor> processors;
        private final boolean capped;
        private final boolean ignoreAir;
        private final boolean terrainMatching;
        private final IntBinaryOperator terrain;
        private final Map<Long, Integer> projectedHeights = new HashMap<Long, Integer>();

        private ProcessedTemplate(Template source, List<FFDStructureProcessors.Processor> processors, boolean ignoreAir, boolean terrainMatching, IntBinaryOperator terrain) {
            this.source = source;
            this.processors = processors;
            this.capped = FFDStructureProcessors.hasCapped(processors);
            this.ignoreAir = ignoreAir;
            this.terrainMatching = terrainMatching;
            this.terrain = terrain;
        }

        public BlockPos func_186259_a() {
            return this.source.func_186259_a();
        }

        public void func_189960_a(World world, BlockPos position, ITemplateProcessor processor, PlacementSettings settings, int flags) {
            ITemplateProcessor prepared = this.prepareProcessor(world, position, processor, settings);
            if (this.terrainMatching) {
                this.placeProjected(world, position, prepared, settings, flags);
                return;
            }
            StructureBoundingBox bounds = settings.func_186213_g();
            this.source.func_189960_a(world, position, (level, target, block) -> {
                if (bounds != null && !bounds.func_175898_b((Vec3i)target)) {
                    return null;
                }
                Template.BlockInfo result = prepared.func_189943_a(level, target, block);
                if (result != null && this.ignoreAir && result.field_186243_b.func_177230_c() == Blocks.field_150350_a) {
                    return null;
                }
                if (result != null && result.field_186243_b.func_177230_c() != Blocks.field_189881_dj && (result = FFDJigsawPlacement.deferBed(target, result, settings)) != null) {
                    FFDJigsawPlacement.prepareSupport(level, target, result.field_186243_b);
                }
                return result == null || result.field_186243_b.func_177230_c() == Blocks.field_189881_dj ? null : new Template.BlockInfo(result.field_186242_a, result.field_186243_b.func_185907_a(FFDJigsawPlacement.inverse(settings.func_186215_c())).func_185902_a(settings.func_186212_b()), result.field_186244_c);
            }, settings.func_186217_a().func_186222_a(true), flags);
            FFDJigsawEntities.place(world, this.source, position, settings);
        }

        private ITemplateProcessor prepareProcessor(World world, BlockPos origin, ITemplateProcessor processor, PlacementSettings settings) {
            ITemplateProcessor regular = (level, target, block) -> {
                FFDStructureProcessors.Processor step;
                Template.BlockInfo result;
                Template.BlockInfo blockInfo = result = processor == null ? block : processor.func_189943_a(level, target, block);
                if (result == null) {
                    return null;
                }
                result = new Template.BlockInfo(result.field_186242_a, result.field_186243_b.func_185902_a(settings.func_186212_b()).func_185907_a(settings.func_186215_c()), result.field_186244_c);
                Iterator<FFDStructureProcessors.Processor> iterator = this.processors.iterator();
                while (iterator.hasNext() && (result = (step = iterator.next()).apply(level, target, result)) != null) {
                }
                return result;
            };
            if (!this.capped) {
                return regular;
            }
            List<Template.BlockInfo> original = FFDJigsawPlacement.blocks(this.source);
            ArrayList<Template.BlockInfo> processed = new ArrayList<Template.BlockInfo>(original.size());
            for (Template.BlockInfo block2 : original) {
                BlockPos target2 = origin.func_177971_a((Vec3i)Template.func_186266_a((PlacementSettings)settings, (BlockPos)block2.field_186242_a));
                processed.add(regular.func_189943_a(world, target2, block2));
            }
            FFDStructureProcessors.finalizeBlocks(this.processors, world, origin, settings, processed);
            HashMap<BlockPos, Template.BlockInfo> selected = new HashMap<BlockPos, Template.BlockInfo>();
            for (int index = 0; index < original.size(); ++index) {
                Template.BlockInfo block3 = (Template.BlockInfo)processed.get(index);
                if (block3 == null) continue;
                selected.put(original.get((int)index).field_186242_a, block3);
            }
            return (level, target, block) -> (Template.BlockInfo)selected.get(block.field_186242_a);
        }

        private void placeProjected(World world, BlockPos origin, ITemplateProcessor processor, PlacementSettings settings, int flags) {
            this.projectedHeights.clear();
            ArrayList<Template.BlockInfo> selected = new ArrayList<Template.BlockInfo>();
            StructureBoundingBox bounds = settings.func_186213_g();
            for (Template.BlockInfo block : FFDJigsawPlacement.blocks(this.source)) {
                int projectedY;
                BlockPos target = origin.func_177971_a((Vec3i)Template.func_186266_a((PlacementSettings)settings, (BlockPos)block.field_186242_a));
                if (bounds != null && (target.func_177958_n() < bounds.field_78897_a || target.func_177958_n() > bounds.field_78893_d || target.func_177952_p() < bounds.field_78896_c || target.func_177952_p() > bounds.field_78892_f)) continue;
                int height = this.projectedHeights.computeIfAbsent(FFDJigsawPlacement.columnKey(target.func_177958_n(), target.func_177952_p()), ignored -> this.terrain.applyAsInt(target.func_177958_n(), target.func_177952_p()));
                Template.BlockInfo result = processor.func_189943_a(world, target, block);
                if (result == null || result.field_186243_b.func_177230_c() == Blocks.field_189881_dj || this.ignoreAir && result.field_186243_b.func_177230_c() == Blocks.field_150350_a || (projectedY = height - 1 + block.field_186242_a.func_177956_o()) < FFDHeightHooks.minY(world) || projectedY >= FFDHeightHooks.maxYExclusive(world)) continue;
                BlockPos projectedPosition = new BlockPos(target.func_177958_n(), projectedY, target.func_177952_p());
                if (bounds != null && !bounds.func_175898_b((Vec3i)projectedPosition) || (result = FFDJigsawPlacement.deferBed(projectedPosition, result, settings)) == null) continue;
                FFDJigsawPlacement.prepareSupport(world, projectedPosition, result.field_186243_b);
                selected.add(new Template.BlockInfo(new BlockPos(block.field_186242_a.func_177958_n(), projectedY - origin.func_177956_o(), block.field_186242_a.func_177952_p()), result.field_186243_b.func_185907_a(FFDJigsawPlacement.inverse(settings.func_186215_c())).func_185902_a(settings.func_186212_b()), result.field_186244_c));
            }
            Template projected = new Template();
            projected.func_186256_b(this.source.func_189552_a(new NBTTagCompound()));
            List<Template.BlockInfo> projectedBlocks = FFDJigsawPlacement.blocks(projected);
            projectedBlocks.clear();
            projectedBlocks.addAll(selected);
            projected.func_189960_a(world, origin, (ITemplateProcessor)null, settings.func_186217_a().func_186222_a(true), flags);
            FFDJigsawEntities.place(world, this.source, origin, settings);
        }
    }

    private static final class Context {
        private final WorldServer world;
        private BlockPos center;
        private final IntBinaryOperator heights;
        private final IntBinaryOperator projectedTerrain;
        private final Map<Long, Integer> heightCache = new HashMap<Long, Integer>();
        private final CollisionSpace space;
        private final Map<ResourceLocation, Pool> pools = new HashMap<ResourceLocation, Pool>();
        private final Map<ResourceLocation, Template> templates = new HashMap<ResourceLocation, Template>();
        private final Map<String, Template> preparedTemplates = new HashMap<String, Template>();
        private final Map<ResourceLocation, Integer> poolHeights = new HashMap<ResourceLocation, Integer>();
        private final List<Piece> pieces = new ArrayList<Piece>();
        private final List<StructureComponent> externalPieces = new ArrayList<StructureComponent>();
        private int maxDistance = 128;
        private int attempts;

        private Context(WorldServer world, BlockPos center, IntBinaryOperator heights) {
            this.world = world;
            this.center = center;
            this.heights = heights;
            IntBinaryOperator terrain = FFDStructureTerrain.projectedHeights(world);
            this.projectedTerrain = terrain == null ? (arg_0, arg_1) -> ((WorldServer)world).func_189649_b(arg_0, arg_1) : terrain;
            this.space = new CollisionSpace(null);
        }

        private int height(BlockPos position) {
            return this.heightCache.computeIfAbsent(FFDJigsawPlacement.columnKey(position.func_177958_n(), position.func_177952_p()), ignored -> this.heights.applyAsInt(position.func_177958_n(), position.func_177952_p()));
        }

        private void expand(Piece piece) {
            if (piece.bounds.func_78882_c() > 16) {
                return;
            }
            int expansion = 0;
            for (Connector connector : piece.connectors(new Random(0L))) {
                if (!piece.bounds.func_175898_b((Vec3i)connector.position.func_177972_a(connector.front))) continue;
                expansion = Math.max(expansion, this.poolHeight(connector.pool));
                expansion = Math.max(expansion, this.poolHeight(this.pool(connector.pool).fallback));
            }
            if (expansion > 0) {
                ((Piece)piece).bounds.field_78894_e = ((Piece)piece).bounds.field_78895_b + Math.max(expansion + 1, piece.bounds.func_78882_c() - 1);
            }
        }

        private int poolHeight(ResourceLocation id) {
            return this.poolHeights.computeIfAbsent(id, key -> {
                int height = 0;
                for (Element element : this.pool((ResourceLocation)key).elements) {
                    if (element.isEmpty()) continue;
                    height = Math.max(height, this.template(element).func_186259_a().func_177956_o());
                }
                return height;
            });
        }

        private Pool pool(ResourceLocation id) {
            if (EMPTY.equals((Object)id)) {
                return new Pool(EMPTY, Collections.emptyList());
            }
            return this.pools.computeIfAbsent(id, key -> FFDJigsawPlacement.readPool(this.world, key));
        }

        private Template template(ResourceLocation id) {
            return this.templates.computeIfAbsent(id, key -> {
                Template template = FFDJigsawPlacement.readTemplate(this.world, key);
                BlockPos size = template.func_186259_a();
                if (size.func_177958_n() <= 0 || size.func_177956_o() <= 0 || size.func_177952_p() <= 0 || size.func_177958_n() > 128 || size.func_177956_o() > 128 || size.func_177952_p() > 128) {
                    throw new IllegalArgumentException("Missing or oversized jigsaw template " + key);
                }
                return template;
            });
        }

        private Template template(Element element) {
            if (element.feature != null) {
                return new FeatureTemplate(element.feature);
            }
            if (!element.children.isEmpty()) {
                ArrayList<Template> layers = new ArrayList<Template>();
                for (Element child : element.children) {
                    if (child.isEmpty()) continue;
                    layers.add(this.template(child));
                }
                if (layers.isEmpty()) {
                    throw new IllegalArgumentException("Empty structure template group");
                }
                return new LayeredTemplate(layers);
            }
            String key = element.location + "/" + element.ignoreAir + "/" + element.processors + "/" + element.terrainMatching;
            return this.preparedTemplates.computeIfAbsent(key, ignored -> new ProcessedTemplate(this.template(element.location), FFDStructureProcessors.read(this.world, element.processors), element.ignoreAir, element.terrainMatching, this.projectedTerrain));
        }

        private boolean withinVillageBounds(StructureBoundingBox bounds) {
            return bounds.field_78897_a >= this.center.func_177958_n() - this.maxDistance && bounds.field_78893_d <= this.center.func_177958_n() + this.maxDistance && bounds.field_78896_c >= this.center.func_177952_p() - this.maxDistance && bounds.field_78892_f <= this.center.func_177952_p() + this.maxDistance && bounds.field_78895_b >= Math.max(FFDHeightHooks.minY((World)this.world), this.center.func_177956_o() - this.maxDistance) && bounds.field_78894_e < Math.min(FFDHeightHooks.maxYExclusive((World)this.world), this.center.func_177956_o() + this.maxDistance + 1);
        }

        private boolean fitsToroQuestKeep(StructureBoundingBox bounds) {
            if (!this.withinVillageBounds(bounds)) {
                return false;
            }
            for (StructureBoundingBox other : this.space.occupied) {
                if (!bounds.func_78885_a(other.field_78897_a, other.field_78896_c, other.field_78893_d, other.field_78892_f)) continue;
                return false;
            }
            return true;
        }

        private boolean fits(Piece piece, CollisionSpace space) {
            StructureBoundingBox bounds = piece.bounds;
            if (!this.withinVillageBounds(bounds)) {
                return false;
            }
            AxisAlignedBB candidate = new AxisAlignedBB((double)bounds.field_78897_a + 0.25, (double)bounds.field_78895_b + 0.25, (double)bounds.field_78896_c + 0.25, (double)bounds.field_78893_d + 0.75, (double)bounds.field_78894_e + 0.75, (double)bounds.field_78892_f + 0.75);
            if (space.enclosing != null && (bounds.field_78897_a < ((CollisionSpace)space).enclosing.field_78897_a || bounds.field_78893_d > ((CollisionSpace)space).enclosing.field_78893_d || bounds.field_78895_b < ((CollisionSpace)space).enclosing.field_78895_b || bounds.field_78894_e > ((CollisionSpace)space).enclosing.field_78894_e || bounds.field_78896_c < ((CollisionSpace)space).enclosing.field_78896_c || bounds.field_78892_f > ((CollisionSpace)space).enclosing.field_78892_f)) {
                return false;
            }
            for (StructureBoundingBox other : space.occupied) {
                if (!candidate.func_72326_a(new AxisAlignedBB((double)other.field_78897_a, (double)other.field_78895_b, (double)other.field_78896_c, (double)other.field_78893_d + 1.0, (double)other.field_78894_e + 1.0, (double)other.field_78892_f + 1.0))) continue;
                return false;
            }
            return true;
        }
    }

    public static final class SavedPiece
    extends StructureComponent {
        private String definition;
        private BlockPos origin;
        private Rotation rotation;
        private long seed;
        private int groundDelta = 1;
        private boolean rigid;
        private final List<BlockPos> junctions = new ArrayList<BlockPos>();
        private transient Piece piece;
        private final Set<Long> placed = new HashSet<Long>();
        private final List<StructureBoundingBox> pending = new ArrayList<StructureBoundingBox>();
        private final Map<BlockPos, Template.BlockInfo> beds = new HashMap<BlockPos, Template.BlockInfo>();

        public SavedPiece() {
        }

        private SavedPiece(Piece piece, long seed) {
            super(0);
            this.piece = piece;
            this.definition = piece.element.definition.toString();
            this.origin = piece.origin;
            this.rotation = piece.rotation;
            this.seed = seed;
            this.field_74887_e = piece.bounds;
            this.groundDelta = piece.groundDelta;
            this.rigid = !piece.element.terrainMatching;
            this.junctions.addAll(piece.junctions);
        }

        protected void func_143012_a(NBTTagCompound tag) {
            tag.func_74778_a("Element", this.definition);
            tag.func_74772_a("Origin", this.origin.func_177986_g());
            tag.func_74778_a("Rotation", this.rotation.name());
            tag.func_74772_a("Seed", this.seed);
            tag.func_74768_a("GroundDelta", this.groundDelta);
            tag.func_74757_a("Rigid", this.rigid);
            NBTTagList connections = new NBTTagList();
            for (BlockPos blockPos : this.junctions) {
                connections.func_74742_a((NBTBase)new NBTTagLong(blockPos.func_177986_g()));
            }
            tag.func_74782_a("Junctions", (NBTBase)connections);
            NBTTagList completed = new NBTTagList();
            for (long key : this.placed) {
                completed.func_74742_a((NBTBase)new NBTTagLong(key));
            }
            tag.func_74782_a("Placed", (NBTBase)completed);
            NBTTagList nBTTagList = new NBTTagList();
            for (StructureBoundingBox bounds : this.pending) {
                nBTTagList.func_74742_a((NBTBase)bounds.func_151535_h());
            }
            tag.func_74782_a("Pending", (NBTBase)nBTTagList);
            NBTTagList deferredBeds = new NBTTagList();
            for (Template.BlockInfo bed : this.beds.values()) {
                NBTTagCompound entry = new NBTTagCompound();
                entry.func_74772_a("Pos", bed.field_186242_a.func_177986_g());
                entry.func_74782_a("State", (NBTBase)NBTUtil.func_190009_a((NBTTagCompound)new NBTTagCompound(), (IBlockState)bed.field_186243_b));
                if (bed.field_186244_c != null) {
                    entry.func_74782_a("Data", (NBTBase)bed.field_186244_c.func_74737_b());
                }
                deferredBeds.func_74742_a((NBTBase)entry);
            }
            tag.func_74782_a("Beds", (NBTBase)deferredBeds);
        }

        protected void func_143011_b(NBTTagCompound tag, TemplateManager manager) {
            this.definition = tag.func_74779_i("Element");
            if (this.definition.length() > 0x100000) {
                throw new IllegalArgumentException("Oversized saved jigsaw element");
            }
            this.origin = BlockPos.func_177969_a((long)tag.func_74763_f("Origin"));
            this.rotation = Rotation.valueOf((String)tag.func_74779_i("Rotation"));
            this.seed = tag.func_74763_f("Seed");
            this.groundDelta = tag.func_150297_b("GroundDelta", 99) ? tag.func_74762_e("GroundDelta") : 1;
            this.rigid = tag.func_74767_n("Rigid");
            this.junctions.clear();
            NBTTagList connections = tag.func_150295_c("Junctions", 4);
            for (int index = 0; index < connections.func_74745_c(); ++index) {
                this.junctions.add(BlockPos.func_177969_a((long)((NBTTagLong)connections.func_179238_g(index)).func_150291_c()));
            }
            this.placed.clear();
            NBTTagList completed = tag.func_150295_c("Placed", 4);
            for (int index = 0; index < completed.func_74745_c(); ++index) {
                this.placed.add(((NBTTagLong)completed.func_179238_g(index)).func_150291_c());
            }
            this.pending.clear();
            NBTTagList queue = tag.func_150295_c("Pending", 11);
            for (int index = 0; index < queue.func_74745_c(); ++index) {
                int[] coordinates = ((NBTTagIntArray)queue.func_179238_g(index)).func_150302_c();
                if (coordinates.length != 6) {
                    throw new IllegalArgumentException("Invalid saved jigsaw bounds");
                }
                this.pending.add(new StructureBoundingBox(coordinates));
            }
            this.piece = null;
            this.beds.clear();
            NBTTagList deferredBeds = tag.func_150295_c("Beds", 10);
            for (int index = 0; index < deferredBeds.func_74745_c(); ++index) {
                NBTTagCompound entry = deferredBeds.func_150305_b(index);
                IBlockState state = NBTUtil.func_190008_d((NBTTagCompound)entry.func_74775_l("State"));
                if (!(state.func_177230_c() instanceof BlockBed) && !FFDJigsawPlacement.isAttachment(state)) continue;
                BlockPos position = BlockPos.func_177969_a((long)entry.func_74763_f("Pos"));
                this.beds.put(position, new Template.BlockInfo(position, state, entry.func_150297_b("Data", 10) ? entry.func_74775_l("Data").func_74737_b() : null));
            }
        }

        public boolean func_74875_a(World world, Random random, StructureBoundingBox bounds) {
            if (!(world instanceof WorldServer)) {
                return false;
            }
            long key = FFDJigsawPlacement.columnKey(bounds.field_78897_a, bounds.field_78896_c);
            if (this.placed.contains(key)) {
                return true;
            }
            if (this.tryPlace((WorldServer)world, bounds)) {
                this.placed.add(key);
            } else if (this.pending.stream().noneMatch(entry -> entry.field_78897_a == bounds.field_78897_a && entry.field_78896_c == bounds.field_78896_c)) {
                this.pending.add(new StructureBoundingBox(bounds.func_151535_h().func_150302_c()));
            }
            return true;
        }

        boolean resume(WorldServer world) {
            boolean changed = false;
            Iterator<StructureBoundingBox> iterator = this.pending.iterator();
            while (iterator.hasNext()) {
                StructureBoundingBox bounds = iterator.next();
                if (!this.tryPlace(world, bounds)) continue;
                this.placed.add(FFDJigsawPlacement.columnKey(bounds.field_78897_a, bounds.field_78896_c));
                iterator.remove();
                changed = true;
            }
            return FFDJigsawPlacement.placeBeds(world, this.beds) || changed;
        }

        boolean hasPending() {
            return !this.pending.isEmpty() || this.beds.values().stream().anyMatch(bed -> FFDJigsawPlacement.isAttachment(bed.field_186243_b) || FFDJigsawPlacement.hasBedPartner(bed, this.beds));
        }

        void addTerrain(FFDStructureBeard.Builder builder, FFDStructureBeard.Adjustment adjustment) {
            if (this.rigid) {
                builder.piece(this.field_74887_e, this.groundDelta, adjustment);
            }
            for (BlockPos junction : this.junctions) {
                builder.junction(junction);
            }
        }

        private boolean tryPlace(WorldServer world, StructureBoundingBox bounds) {
            if (this.piece == null) {
                Element element = FFDJigsawPlacement.readElement(new JsonParser().parse(this.definition).getAsJsonObject(), 1, 0);
                Context context = new Context(world, this.origin, (blockX, blockZ) -> world.func_189649_b(blockX, blockZ));
                this.piece = new Piece(element, context.template(element), this.rotation, this.origin);
            }
            if (this.piece.template instanceof FeatureTemplate && !bounds.func_175898_b((Vec3i)this.origin)) {
                return true;
            }
            return FFDJigsawPlacement.placePiece(world, this.piece, bounds, false, this.seed, this.beds);
        }
    }

    private static final class BedPlacement
    extends PlacementSettings {
        private final Map<BlockPos, Template.BlockInfo> beds;

        private BedPlacement(Map<BlockPos, Template.BlockInfo> beds) {
            this.beds = beds;
        }
    }

    public static final class Plan {
        private final List<Piece> pieces;
        private final List<StructureComponent> externalPieces;

        private Plan(List<Piece> pieces, List<StructureComponent> externalPieces) {
            this.pieces = Collections.unmodifiableList(new ArrayList<Piece>(pieces));
            this.externalPieces = Collections.unmodifiableList(new ArrayList<StructureComponent>(externalPieces));
        }

        public int size() {
            return this.pieces.size() + this.externalPieces.size();
        }

        public List<StructureComponent> components(Random random) {
            ArrayList<StructureComponent> result = new ArrayList<StructureComponent>();
            for (Piece piece : this.pieces) {
                result.add(new SavedPiece(piece, random.nextLong()));
            }
            result.addAll(this.externalPieces);
            return result;
        }

        public void place(WorldServer world, boolean keepJigsaws) {
            for (Piece piece : this.pieces) {
                StructureBoundingBox bounds = piece.bounds;
                if (piece.template instanceof FeatureTemplate && !((FeatureTemplate)piece.template).isAreaLoaded((World)world, piece.origin)) {
                    throw new IllegalArgumentException("Jigsaw feature requires loaded neighboring chunks");
                }
                if (bounds.field_78895_b < FFDHeightHooks.minY((World)world) || bounds.field_78894_e >= FFDHeightHooks.maxYExclusive((World)world) || !world.func_175707_a(new BlockPos(bounds.field_78897_a - 1, bounds.field_78895_b, bounds.field_78896_c - 1), new BlockPos(bounds.field_78893_d + 1, bounds.field_78894_e, bounds.field_78892_f + 1))) {
                    throw new IllegalArgumentException("Jigsaw generation requires loaded chunks within build height");
                }
                for (Connector connector : piece.connectors(new Random(0L))) {
                    FFDJigsawPlacement.parseFinalState(connector.finalState);
                }
            }
            HashMap deferred = new HashMap();
            for (Piece piece : this.pieces) {
                FFDJigsawPlacement.placePiece(world, piece, null, keepJigsaws, world.field_73012_v.nextLong(), deferred);
            }
            FFDJigsawPlacement.placeBeds(world, deferred);
        }
    }
}

