/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.BlockSand
 *  net.minecraft.block.BlockSand$EnumType
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.gen.feature.WorldGenDesertWells
 *  net.minecraft.world.gen.structure.ComponentScatteredFeaturePieces$DesertPyramid
 *  net.minecraft.world.gen.structure.StructureBoundingBox
 *  net.minecraft.world.gen.structure.template.PlacementSettings
 *  net.minecraft.world.gen.structure.template.Template
 *  net.minecraft.world.storage.loot.LootTableList
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import net.minecraft.block.BlockSand;
import net.minecraft.block.properties.IProperty;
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
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.tile.TileEntityBrushable;
import xy177.farmersfuturedelight.common.worldgen.FFDJigsawPlacement;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public final class FFDArchaeology {
    private static final ResourceLocation DESERT_WELL_LOOT = new ResourceLocation("farmers_future_delight", "archaeology/desert_well");
    private static final ResourceLocation DESERT_PYRAMID_LOOT = new ResourceLocation("farmers_future_delight", "archaeology/desert_pyramid");
    static final ResourceLocation COLD_OCEAN_RUIN_LOOT = new ResourceLocation("farmers_future_delight", "archaeology/ocean_ruin_cold");
    static final ResourceLocation WARM_OCEAN_RUIN_LOOT = new ResourceLocation("farmers_future_delight", "archaeology/ocean_ruin_warm");
    private static final ResourceLocation TRAIL_RUINS_COMMON_LOOT = new ResourceLocation("minecraft:archaeology/trail_ruins_common");
    private static final ResourceLocation TRAIL_RUINS_RARE_LOOT = new ResourceLocation("minecraft:archaeology/trail_ruins_rare");
    private static final ResourceLocation DESERT_WELL_TEMPLATE = new ResourceLocation("farmers_future_delight", "desert_well/well");
    private static final BlockPos[] WELL_FLOOR = new BlockPos[]{BlockPos.field_177992_a, new BlockPos(-1, 0, 0), new BlockPos(0, 0, 1), new BlockPos(1, 0, 0), new BlockPos(0, 0, -1)};

    private FFDArchaeology() {
    }

    public static void registerLootTables() {
        LootTableList.func_186375_a((ResourceLocation)DESERT_WELL_LOOT);
        LootTableList.func_186375_a((ResourceLocation)DESERT_PYRAMID_LOOT);
        LootTableList.func_186375_a((ResourceLocation)COLD_OCEAN_RUIN_LOOT);
        LootTableList.func_186375_a((ResourceLocation)WARM_OCEAN_RUIN_LOOT);
        LootTableList.func_186375_a((ResourceLocation)TRAIL_RUINS_COMMON_LOOT);
        LootTableList.func_186375_a((ResourceLocation)TRAIL_RUINS_RARE_LOOT);
    }

    public static boolean generateDesertWell(WorldGenDesertWells legacy, World world, Random decorationRandom, BlockPos position) {
        if (!(world instanceof WorldServer) || world.field_73011_w.getDimension() != 0) {
            return legacy.func_180709_b(world, decorationRandom, position);
        }
        int minY = FFDHeightHooks.minY(world);
        while (position.func_177956_o() > minY + 2 && world.func_175623_d(position)) {
            position = position.func_177977_b();
        }
        IBlockState surface = world.func_180495_p(position);
        if (surface.func_177230_c() != Blocks.field_150354_m || surface.func_177229_b((IProperty)BlockSand.field_176504_a) != BlockSand.EnumType.SAND) {
            return false;
        }
        for (BlockPos foundation : BlockPos.func_177980_a((BlockPos)position.func_177982_a(-2, -2, -2), (BlockPos)position.func_177982_a(2, -1, 2))) {
            if (!world.func_175623_d(foundation)) continue;
            return false;
        }
        Template template = FFDJigsawPlacement.readTemplate(world.func_72860_G().func_186340_h(), DESERT_WELL_TEMPLATE);
        template.func_189962_a(world, position.func_177982_a(-2, -2, -2), new PlacementSettings().func_186222_a(true), 2);
        Random wellRandom = new Random(world.func_72905_C() ^ position.func_177986_g());
        for (int depth = 1; depth <= 2; ++depth) {
            BlockPos buried = position.func_177971_a((Vec3i)WELL_FLOOR[wellRandom.nextInt(WELL_FLOOR.length)]).func_177979_c(depth);
            FFDArchaeology.setBuriedLoot(world, buried, FFDBlocks.SUSPICIOUS_SAND.func_176223_P(), DESERT_WELL_LOOT, wellRandom.nextLong());
        }
        return true;
    }

    public static boolean addPyramidExcavation(boolean generated, ComponentScatteredFeaturePieces.DesertPyramid pyramid, World world, StructureBoundingBox clip) {
        if (!generated || !(world instanceof WorldServer) || world.field_73011_w.getDimension() != 0) {
            return generated;
        }
        EnumFacing facing = pyramid.func_186165_e();
        if (facing == null || facing.func_176740_k().func_176720_b()) {
            return true;
        }
        StructureBoundingBox bounds = pyramid.func_74874_b();
        BlockPos origin = new BlockPos(bounds.field_78897_a, bounds.field_78895_b, bounds.field_78896_c);
        Random digRandom = new Random(world.func_72905_C() ^ origin.func_177986_g() ^ 0xB84A3C06L);
        int tower = digRandom.nextBoolean() ? 2 : 18;
        BlockPos cap = FFDArchaeology.pyramidPosition(bounds, facing, tower, 2);
        if (!clip.func_78885_a(cap.func_177958_n() - 1, cap.func_177952_p() - 1, cap.func_177958_n() + 1, cap.func_177952_p() + 1)) {
            return true;
        }
        ArrayList<BlockPos> deposits = new ArrayList<BlockPos>(9);
        for (BlockPos position : BlockPos.func_177980_a((BlockPos)cap.func_177982_a(-1, -3, -1), (BlockPos)cap.func_177982_a(1, -3, 1))) {
            deposits.add(position);
        }
        Collections.shuffle(deposits, digRandom);
        int count = 5 + digRandom.nextInt(3);
        IBlockState sand = Blocks.field_150354_m.func_176223_P();
        IBlockState suspicious = FFDBlocks.SUSPICIOUS_SAND.func_176223_P();
        IBlockState air = Blocks.field_150350_a.func_176223_P();
        for (int index = 0; index < deposits.size(); ++index) {
            BlockPos position = (BlockPos)deposits.get(index);
            long seed = digRandom.nextLong();
            if (!clip.func_175898_b((Vec3i)position)) continue;
            if (index < count) {
                FFDArchaeology.setBuriedLoot(world, position, suspicious, DESERT_PYRAMID_LOOT, seed);
            } else {
                world.func_180501_a(position, sand, 2);
            }
            boolean underEntrance = position.equals((Object)cap.func_177979_c(3));
            world.func_180501_a(position.func_177984_a(), underEntrance ? sand : air, 2);
            world.func_180501_a(position.func_177981_b(2), underEntrance ? sand : air, 2);
        }
        if (clip.func_175898_b((Vec3i)cap)) {
            FFDArchaeology.setBuriedLoot(world, cap, suspicious, DESERT_PYRAMID_LOOT, digRandom.nextLong());
        }
        return true;
    }

    private static BlockPos pyramidPosition(StructureBoundingBox bounds, EnumFacing facing, int width, int depth) {
        switch (facing) {
            case NORTH: {
                return new BlockPos(bounds.field_78897_a + width, bounds.field_78895_b, bounds.field_78892_f - depth);
            }
            case WEST: {
                return new BlockPos(bounds.field_78893_d - depth, bounds.field_78895_b, bounds.field_78896_c + width);
            }
            case EAST: {
                return new BlockPos(bounds.field_78897_a + depth, bounds.field_78895_b, bounds.field_78896_c + width);
            }
        }
        return new BlockPos(bounds.field_78897_a + width, bounds.field_78895_b, bounds.field_78896_c + depth);
    }

    static void setBuriedLoot(World world, BlockPos position, IBlockState state, ResourceLocation table, long seed) {
        TileEntity tile;
        if (world.func_180501_a(position, state, 2) && (tile = world.func_175625_s(position)) instanceof TileEntityBrushable) {
            ((TileEntityBrushable)tile).setLootTable(table, seed);
        }
    }
}

