package com.canoestudio.retrofuturecore.common.worldgen;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

import net.minecraft.block.Block;
import net.minecraft.block.BlockSand;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.gen.feature.WorldGenDesertWells;
import net.minecraft.world.gen.structure.ComponentScatteredFeaturePieces;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.template.PlacementSettings;
import net.minecraft.world.gen.structure.template.Template;
import net.minecraft.world.storage.loot.LootTableList;

import com.canoestudio.retrofuturecore.api.IArchaeologyLoot;
import com.canoestudio.retrofuturecore.core.RFCHeightHooks;

public final class RFCTrailsArchaeology {
    private static final String MOD = "retrofuturetrailsandtales";
    private static final ResourceLocation DESERT_WELL_LOOT =
            new ResourceLocation(MOD, "archaeology/desert_well");
    private static final ResourceLocation DESERT_PYRAMID_LOOT =
            new ResourceLocation(MOD, "archaeology/desert_pyramid");
    static final ResourceLocation COLD_OCEAN_RUIN_LOOT =
            new ResourceLocation(MOD, "archaeology/ocean_ruin_cold");
    static final ResourceLocation WARM_OCEAN_RUIN_LOOT =
            new ResourceLocation(MOD, "archaeology/ocean_ruin_warm");
    private static final ResourceLocation TRAIL_COMMON_LOOT =
            new ResourceLocation("minecraft:archaeology/trail_ruins_common");
    private static final ResourceLocation TRAIL_RARE_LOOT =
            new ResourceLocation("minecraft:archaeology/trail_ruins_rare");
    private static final ResourceLocation DESERT_WELL_TEMPLATE =
            new ResourceLocation(MOD, "desert_well/well");
    private static final BlockPos[] WELL_FLOOR = {
            BlockPos.ORIGIN, new BlockPos(-1, 0, 0),
            new BlockPos(0, 0, 1), new BlockPos(1, 0, 0),
            new BlockPos(0, 0, -1)
    };

    private RFCTrailsArchaeology() {
    }

    public static void registerLootTables() {
        registerLootTable(DESERT_WELL_LOOT);
        registerLootTable(DESERT_PYRAMID_LOOT);
        registerLootTable(COLD_OCEAN_RUIN_LOOT);
        registerLootTable(WARM_OCEAN_RUIN_LOOT);
        registerLootTable(TRAIL_COMMON_LOOT);
        registerLootTable(TRAIL_RARE_LOOT);
    }

    private static void registerLootTable(ResourceLocation table) {
        if (!LootTableList.getAll().contains(table)) {
            LootTableList.register(table);
        }
    }

    public static boolean generateDesertWell(WorldGenDesertWells legacy,
                                             World world,
                                             Random decorationRandom,
                                             BlockPos position) {
        if (!(world instanceof WorldServer)
                || world.provider.getDimension() != 0) {
            return legacy.generate(world, decorationRandom, position);
        }
        int minY = RFCHeightHooks.minY(world);
        while (position.getY() > minY + 2
                && world.isAirBlock(position)) {
            position = position.down();
        }
        IBlockState surface = world.getBlockState(position);
        if (surface.getBlock() != Blocks.SAND
                || surface.getValue(BlockSand.VARIANT)
                != BlockSand.EnumType.SAND) {
            return false;
        }
        for (BlockPos foundation : BlockPos.getAllInBox(
                position.add(-2, -2, -2),
                position.add(2, -1, 2))) {
            if (world.isAirBlock(foundation)) {
                return false;
            }
        }
        Template template = RFCJigsawPlacement.readTemplate(
                world.getSaveHandler().getStructureTemplateManager(),
                DESERT_WELL_TEMPLATE);
        template.addBlocksToWorld(world, position.add(-2, -2, -2),
                new PlacementSettings().setIgnoreEntities(true), 2);
        Random wellRandom =
                new Random(world.getSeed() ^ position.toLong());
        for (int depth = 1; depth <= 2; depth++) {
            BlockPos buried = position.add(
                    WELL_FLOOR[wellRandom.nextInt(WELL_FLOOR.length)])
                    .down(depth);
            setBuriedLoot(world, buried, suspiciousSand(),
                    DESERT_WELL_LOOT, wellRandom.nextLong());
        }
        return true;
    }

    public static boolean addPyramidExcavation(
            boolean generated,
            ComponentScatteredFeaturePieces.DesertPyramid pyramid,
            World world, StructureBoundingBox clip) {
        if (!generated || !(world instanceof WorldServer)
                || world.provider.getDimension() != 0) {
            return generated;
        }
        EnumFacing facing = pyramid.getCoordBaseMode();
        if (facing == null || facing.getAxis().isHorizontal()) {
            return true;
        }
        StructureBoundingBox bounds = pyramid.getBoundingBox();
        BlockPos origin =
                new BlockPos(bounds.minX, bounds.minY, bounds.minZ);
        Random random = new Random(world.getSeed()
                ^ origin.toLong() ^ 0xB84A3C06L);
        int tower = random.nextBoolean() ? 2 : 18;
        BlockPos cap = pyramidPosition(bounds, facing, tower, 2);
        if (!clip.intersectsWith(cap.getX() - 1, cap.getZ() - 1,
                cap.getX() + 1, cap.getZ() + 1)) {
            return true;
        }
        ArrayList<BlockPos> deposits =
                new ArrayList<>(9);
        for (BlockPos position : BlockPos.getAllInBox(
                cap.add(-1, -3, -1), cap.add(1, -3, 1))) {
            deposits.add(position);
        }
        Collections.shuffle(deposits, random);
        int count = 5 + random.nextInt(3);
        IBlockState sand = Blocks.SAND.getDefaultState();
        IBlockState suspicious = suspiciousSand();
        IBlockState air = Blocks.AIR.getDefaultState();
        for (int index = 0; index < deposits.size(); index++) {
            BlockPos position = deposits.get(index);
            long seed = random.nextLong();
            if (!clip.isVecInside(position)) {
                continue;
            }
            if (index < count) {
                setBuriedLoot(world, position, suspicious,
                        DESERT_PYRAMID_LOOT, seed);
            } else {
                world.setBlockState(position, sand, 2);
            }
            boolean underEntrance = position.equals(cap.down(3));
            world.setBlockState(position.up(),
                    underEntrance ? sand : air, 2);
            world.setBlockState(position.up(2),
                    underEntrance ? sand : air, 2);
        }
        if (clip.isVecInside(cap)) {
            setBuriedLoot(world, cap, suspicious,
                    DESERT_PYRAMID_LOOT, random.nextLong());
        }
        return true;
    }

    private static IBlockState suspiciousSand() {
        Block block = Block.getBlockFromName(
                MOD + ":suspicious_sand");
        return block == null ? Blocks.SAND.getDefaultState()
                : block.getDefaultState();
    }

    private static BlockPos pyramidPosition(StructureBoundingBox bounds,
                                            EnumFacing facing,
                                            int width, int depth) {
        switch (facing) {
            case NORTH:
                return new BlockPos(bounds.minX + width, bounds.minY,
                        bounds.maxZ - depth);
            case WEST:
                return new BlockPos(bounds.maxX - depth, bounds.minY,
                        bounds.minZ + width);
            case EAST:
                return new BlockPos(bounds.minX + depth, bounds.minY,
                        bounds.minZ + width);
            default:
                return new BlockPos(bounds.minX + width, bounds.minY,
                        bounds.minZ + depth);
        }
    }

    static void setBuriedLoot(World world, BlockPos position,
                              IBlockState state,
                              ResourceLocation table, long seed) {
        if (world.setBlockState(position, state, 2)) {
            TileEntity tile = world.getTileEntity(position);
            if (tile instanceof IArchaeologyLoot) {
                ((IArchaeologyLoot) tile).setLootTable(table, seed);
            }
        }
    }
}
