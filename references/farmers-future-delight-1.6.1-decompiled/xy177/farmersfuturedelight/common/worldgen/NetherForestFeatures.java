/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.chunk.Chunk
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import xy177.farmersfuturedelight.common.FFDCompat;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.block.BlockNetherVine;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.worldgen.FFDNetherBlockProvider;
import xy177.farmersfuturedelight.common.worldgen.WorldGenHugeFungus;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public final class NetherForestFeatures {
    private static final int MIN_NYLIUM_Y = 32;
    private static final int POSITION_NOT_FOUND = Integer.MAX_VALUE;
    private static final int WORLDGEN_FLAGS = 18;
    private static final int NORMAL_PLACEMENT_FLAGS = 2;

    private NetherForestFeatures() {
    }

    public static void generateForest(World world, Random random, int chunkX, int chunkZ, boolean warped, float[] columnStrengths) {
        if (!FFDCompat.shouldGenerateNetherForest(warped)) {
            return;
        }
        if (NetherForestFeatures.blocks().nylium(warped) == null) {
            return;
        }
        Chunk chunk = world.func_72964_e(chunkX, chunkZ);
        NetherForestFeatures.convertExposedNetherrack(world, chunk, random, chunkX, chunkZ, warped, columnStrengths);
        if (warped) {
            WorldGenHugeFungus hugeFungus = new WorldGenHugeFungus(true);
            NetherForestFeatures.generateOnEveryLayer(world, chunk, random, chunkX, chunkZ, FFDConfig.warpedFungiAttempts, columnStrengths, pos -> NetherForestFeatures.placeHugeFungus(world, random, hugeFungus, pos, true));
            hugeFungus.clearCache();
            NetherForestFeatures.generateOnEveryLayer(world, chunk, random, chunkX, chunkZ, FFDConfig.warpedForestVegetationAttempts, columnStrengths, pos -> NetherForestFeatures.placeVegetationFeature(world, random, pos, true, FFDConfig.netherVegetationSpreadWidth, FFDConfig.netherVegetationSpreadHeight, 18));
            NetherForestFeatures.generateOnEveryLayer(world, chunk, random, chunkX, chunkZ, FFDConfig.netherSproutsAttempts, columnStrengths, pos -> NetherForestFeatures.placeNetherSproutsFeature(world, random, pos, FFDConfig.netherVegetationSpreadWidth, FFDConfig.netherVegetationSpreadHeight, 18));
            NetherForestFeatures.generateCounted(world, random, chunkX, chunkZ, FFDConfig.twistingVinesAttempts, columnStrengths, pos -> NetherForestFeatures.placeTwistingVinesFeature(world, random, pos, FFDConfig.twistingVinesSpreadWidth, FFDConfig.twistingVinesSpreadHeight, FFDConfig.twistingVinesMaxHeight, 18));
            return;
        }
        if (FFDItems.isCrimsonWoodEnabled()) {
            NetherForestFeatures.generateCounted(world, random, chunkX, chunkZ, FFDConfig.weepingVinesAttempts, columnStrengths, pos -> NetherForestFeatures.placeWeepingVinesFeature(world, random, pos, 18));
        }
        WorldGenHugeFungus hugeFungus = new WorldGenHugeFungus(false);
        NetherForestFeatures.generateOnEveryLayer(world, chunk, random, chunkX, chunkZ, FFDConfig.crimsonFungiAttempts, columnStrengths, pos -> NetherForestFeatures.placeHugeFungus(world, random, hugeFungus, pos, false));
        hugeFungus.clearCache();
        NetherForestFeatures.generateOnEveryLayer(world, chunk, random, chunkX, chunkZ, FFDConfig.crimsonForestVegetationAttempts, columnStrengths, pos -> NetherForestFeatures.placeVegetationFeature(world, random, pos, false, FFDConfig.netherVegetationSpreadWidth, FFDConfig.netherVegetationSpreadHeight, 18));
    }

    public static void growNyliumVegetation(World world, Random random, BlockPos nyliumPos, boolean warped) {
        BlockPos origin = nyliumPos.func_177984_a();
        NetherForestFeatures.placeVegetationFeature(world, random, origin, warped, 3, 1, 2);
        if (!warped) {
            return;
        }
        NetherForestFeatures.placeNetherSproutsFeature(world, random, origin, 3, 1, 2);
        if (random.nextInt(8) == 0) {
            NetherForestFeatures.placeTwistingVinesFeature(world, random, origin, 3, 1, 2, 2);
        }
    }

    private static void convertExposedNetherrack(World world, Chunk chunk, Random random, int chunkX, int chunkZ, boolean warped, float[] columnStrengths) {
        IBlockState nylium = NetherForestFeatures.blocks().nylium(warped);
        int topY = NetherForestFeatures.getNetherTopY(world) - 2;
        BlockPos.MutableBlockPos ground = new BlockPos.MutableBlockPos();
        BlockPos.MutableBlockPos above = new BlockPos.MutableBlockPos();
        for (int localX = 0; localX < 16; ++localX) {
            for (int localZ = 0; localZ < 16; ++localZ) {
                if (!NetherForestFeatures.acceptColumn(random, columnStrengths, localX, localZ)) continue;
                int x = chunkX * 16 + localX;
                int z = chunkZ * 16 + localZ;
                for (int y = topY; y >= 32; --y) {
                    ground.func_181079_c(x, y, z);
                    above.func_181079_c(x, y + 1, z);
                    IBlockState groundState = FFDHeightHooks.getBlockState(chunk, x, y, z);
                    IBlockState aboveState = FFDHeightHooks.getBlockState(chunk, x, y + 1, z);
                    if (!NetherForestFeatures.isNyliumConvertible(groundState) || !aboveState.func_177230_c().isAir(aboveState, (IBlockAccess)world, (BlockPos)above)) continue;
                    world.func_180501_a((BlockPos)ground, nylium, 18);
                }
            }
        }
    }

    private static void generateOnEveryLayer(World world, Chunk chunk, Random random, int chunkX, int chunkZ, int count, float[] columnStrengths, PositionAction action) {
        boolean foundAny;
        int layer = 0;
        do {
            foundAny = false;
            for (int attempt = 0; attempt < count; ++attempt) {
                int localZ;
                int localX = random.nextInt(16);
                if (!NetherForestFeatures.acceptColumn(random, columnStrengths, localX, localZ = random.nextInt(16))) continue;
                int x = chunkX * 16 + localX;
                int z = chunkZ * 16 + localZ;
                int y = NetherForestFeatures.findOnGroundYPosition(world, chunk, x, NetherForestFeatures.getNetherTopY(world) - 1, z, layer);
                if (y == Integer.MAX_VALUE) continue;
                action.place(new BlockPos(x, y, z));
                foundAny = true;
            }
            ++layer;
        } while (foundAny);
    }

    private static int findOnGroundYPosition(World world, Chunk chunk, int x, int startY, int z, int requestedLayer) {
        IBlockState currentState = FFDHeightHooks.getBlockState(chunk, x, startY, z);
        int currentLayer = 0;
        for (int y = startY; y >= 1; --y) {
            IBlockState belowState = FFDHeightHooks.getBlockState(chunk, x, y - 1, z);
            if (!NetherForestFeatures.isPlacementEmpty(belowState) && NetherForestFeatures.isPlacementEmpty(currentState) && belowState.func_177230_c() != Blocks.field_150357_h) {
                if (currentLayer == requestedLayer) {
                    return y;
                }
                ++currentLayer;
            }
            currentState = belowState;
        }
        return Integer.MAX_VALUE;
    }

    private static void generateCounted(World world, Random random, int chunkX, int chunkZ, int count, float[] columnStrengths, PositionAction action) {
        int topY = NetherForestFeatures.getNetherTopY(world);
        for (int attempt = 0; attempt < count; ++attempt) {
            int localZ;
            int localX = random.nextInt(16);
            if (!NetherForestFeatures.acceptColumn(random, columnStrengths, localX, localZ = random.nextInt(16))) continue;
            action.place(new BlockPos(chunkX * 16 + localX, random.nextInt(topY), chunkZ * 16 + localZ));
        }
    }

    private static boolean acceptColumn(Random random, float[] columnStrengths, int localX, int localZ) {
        float strength = columnStrengths[localZ << 4 | localX];
        return strength >= 1.0f || strength > 0.0f && random.nextFloat() < strength;
    }

    private static void placeVegetationFeature(World world, Random random, BlockPos origin, boolean warped, int spreadWidth, int spreadHeight, int updateFlags) {
        if (!(NetherForestFeatures.isLoadedArea(world, origin, 1) && NetherForestFeatures.isAnyNylium(world.func_180495_p(origin.func_177977_b())) && NetherForestFeatures.isInsideWorld(world, origin))) {
            return;
        }
        for (int attempt = 0; attempt < spreadWidth * spreadWidth; ++attempt) {
            BlockPos candidate = origin.func_177982_a(random.nextInt(spreadWidth) - random.nextInt(spreadWidth), random.nextInt(spreadHeight) - random.nextInt(spreadHeight), random.nextInt(spreadWidth) - random.nextInt(spreadWidth));
            IBlockState state = NetherForestFeatures.selectVegetationState(random, warped);
            if (state == null || !NetherForestFeatures.isInsideWorld(world, candidate) || !NetherForestFeatures.isLoadedArea(world, candidate, 1) || !world.func_175623_d(candidate) || !state.func_177230_c().func_176196_c(world, candidate)) continue;
            world.func_180501_a(candidate, state, updateFlags);
        }
    }

    private static IBlockState selectVegetationState(Random random, boolean warped) {
        if (!warped) {
            int roll = random.nextInt(99);
            if (roll < 87) {
                return NetherForestFeatures.blocks().roots(false);
            }
            if (roll < 98) {
                return NetherForestFeatures.blocks().fungus(false);
            }
            return NetherForestFeatures.blocks().fungus(true);
        }
        int roll = random.nextInt(100);
        if (roll < 85) {
            return NetherForestFeatures.blocks().roots(true);
        }
        if (roll == 85) {
            return NetherForestFeatures.blocks().roots(false);
        }
        if (roll < 99) {
            return NetherForestFeatures.blocks().fungus(true);
        }
        return NetherForestFeatures.blocks().fungus(false);
    }

    private static void placeNetherSproutsFeature(World world, Random random, BlockPos origin, int spreadWidth, int spreadHeight, int updateFlags) {
        IBlockState sprouts = NetherForestFeatures.blocks().sprouts();
        if (!(sprouts != null && NetherForestFeatures.isLoadedArea(world, origin, 1) && NetherForestFeatures.isAnyNylium(world.func_180495_p(origin.func_177977_b())) && NetherForestFeatures.isInsideWorld(world, origin))) {
            return;
        }
        for (int attempt = 0; attempt < spreadWidth * spreadWidth; ++attempt) {
            BlockPos candidate = origin.func_177982_a(random.nextInt(spreadWidth) - random.nextInt(spreadWidth), random.nextInt(spreadHeight) - random.nextInt(spreadHeight), random.nextInt(spreadWidth) - random.nextInt(spreadWidth));
            if (!NetherForestFeatures.isInsideWorld(world, candidate) || !NetherForestFeatures.isLoadedArea(world, candidate, 1) || !world.func_175623_d(candidate) || !sprouts.func_177230_c().func_176196_c(world, candidate)) continue;
            world.func_180501_a(candidate, sprouts, updateFlags);
        }
    }

    private static void placeHugeFungus(World world, Random random, WorldGenHugeFungus hugeFungus, BlockPos origin, boolean warped) {
        boolean woodEnabled;
        boolean bl = woodEnabled = warped ? FFDItems.isWarpedWoodEnabled() : FFDItems.isCrimsonWoodEnabled();
        if (woodEnabled && NetherForestFeatures.isLoadedArea(world, origin, 5) && world.func_175623_d(origin) && random.nextInt(FFDConfig.netherHugeFungusChanceRoll) == 0 && WorldGenHugeFungus.canGenerateAt(world, origin, warped)) {
            hugeFungus.func_180709_b(world, random, origin);
        }
    }

    private static void placeWeepingVinesFeature(World world, Random random, BlockPos origin, int updateFlags) {
        if (!(NetherForestFeatures.isInsideWorld(world, origin) && NetherForestFeatures.isLoadedArea(world, origin, 1) && world.func_175623_d(origin) && NetherForestFeatures.isWeepingVinesSupport(world.func_180495_p(origin.func_177984_a())))) {
            return;
        }
        IBlockState wart = NetherForestFeatures.blocks().wart(false);
        if (wart == null || NetherForestFeatures.blocks().vine(false, true) == null || NetherForestFeatures.blocks().vine(false, false) == null) {
            return;
        }
        world.func_180501_a(origin, wart, updateFlags);
        NetherForestFeatures.placeRoofNetherWart(world, random, origin, updateFlags);
        NetherForestFeatures.placeRoofWeepingVines(world, random, origin, updateFlags);
    }

    private static void placeRoofNetherWart(World world, Random random, BlockPos origin, int updateFlags) {
        for (int attempt = 0; attempt < FFDConfig.weepingVinesWartPatchAttempts; ++attempt) {
            BlockPos candidate = origin.func_177982_a(random.nextInt(6) - random.nextInt(6), random.nextInt(2) - random.nextInt(5), random.nextInt(6) - random.nextInt(6));
            if (!NetherForestFeatures.isInsideWorld(world, candidate) || !NetherForestFeatures.isLoadedArea(world, candidate, 1) || !world.func_175623_d(candidate)) continue;
            int neighbours = 0;
            for (EnumFacing facing : EnumFacing.values()) {
                if (NetherForestFeatures.isWeepingVinesSupport(world.func_180495_p(candidate.func_177972_a(facing)))) {
                    ++neighbours;
                }
                if (neighbours > 1) break;
            }
            if (neighbours != true) continue;
            world.func_180501_a(candidate, NetherForestFeatures.blocks().wart(false), updateFlags);
        }
    }

    private static void placeRoofWeepingVines(World world, Random random, BlockPos origin, int updateFlags) {
        for (int attempt = 0; attempt < FFDConfig.weepingVinesColumnAttempts; ++attempt) {
            BlockPos candidate = origin.func_177982_a(random.nextInt(8) - random.nextInt(8), random.nextInt(2) - random.nextInt(7), random.nextInt(8) - random.nextInt(8));
            if (!NetherForestFeatures.isInsideWorld(world, candidate) || !NetherForestFeatures.isLoadedArea(world, candidate, 1) || !world.func_175623_d(candidate) || !NetherForestFeatures.isWeepingVinesSupport(world.func_180495_p(candidate.func_177984_a()))) continue;
            NetherForestFeatures.placeWeepingVinesColumn(world, random, candidate, NetherForestFeatures.randomVineHeight(random, 8), 17, 25, updateFlags);
        }
    }

    public static void placeWeepingVinesColumn(World world, Random random, BlockPos start, int totalHeight, int minAge, int maxAge) {
        NetherForestFeatures.placeWeepingVinesColumn(world, random, start, totalHeight, minAge, maxAge, 2);
    }

    public static void placeWeepingVinesColumn(World world, Random random, BlockPos start, int totalHeight, int minAge, int maxAge, int updateFlags) {
        IBlockState tip = NetherForestFeatures.blocks().vine(false, true);
        IBlockState plant = NetherForestFeatures.blocks().vine(false, false);
        if (tip == null || plant == null) {
            return;
        }
        int length = NetherForestFeatures.contiguousAirLength(world, start, EnumFacing.DOWN, totalHeight + 1, updateFlags);
        if (length == 0) {
            return;
        }
        BlockPos cursor = start;
        for (int index = 0; index < length; ++index) {
            if (index == length - 1) {
                world.func_180501_a(cursor, tip, updateFlags);
                if (tip.func_177230_c() instanceof BlockNetherVine) {
                    BlockNetherVine.setAge(world, cursor, NetherForestFeatures.randomBetweenInclusive(random, minAge, maxAge));
                }
            } else {
                world.func_180501_a(cursor, plant, updateFlags);
            }
            cursor = cursor.func_177977_b();
        }
    }

    private static void placeTwistingVinesFeature(World world, Random random, BlockPos origin, int spreadWidth, int spreadHeight, int maxHeight, int updateFlags) {
        if (!NetherForestFeatures.isValidTwistingVinesStart(world, origin)) {
            return;
        }
        for (int attempt = 0; attempt < spreadWidth * spreadWidth; ++attempt) {
            BlockPos candidate = origin.func_177982_a(NetherForestFeatures.randomBetweenInclusive(random, -spreadWidth, spreadWidth), NetherForestFeatures.randomBetweenInclusive(random, -spreadHeight, spreadHeight), NetherForestFeatures.randomBetweenInclusive(random, -spreadWidth, spreadWidth));
            BlockPos groundAir = NetherForestFeatures.findFirstAirBlockAboveGround(world, candidate);
            if (groundAir == null || !NetherForestFeatures.isValidTwistingVinesStart(world, groundAir)) continue;
            NetherForestFeatures.placeTwistingVinesColumn(world, random, groundAir, NetherForestFeatures.randomVineHeight(random, maxHeight), 17, 25, updateFlags);
        }
    }

    private static BlockPos findFirstAirBlockAboveGround(World world, BlockPos start) {
        if (!NetherForestFeatures.isLoadedArea(world, start, 1)) {
            return null;
        }
        BlockPos cursor = start;
        do {
            if ((cursor = cursor.func_177977_b()).func_177956_o() >= FFDHeightHooks.minY(world)) continue;
            return null;
        } while (world.func_175623_d(cursor));
        return cursor.func_177984_a();
    }

    private static void placeTwistingVinesColumn(World world, Random random, BlockPos start, int totalHeight, int minAge, int maxAge, int updateFlags) {
        IBlockState tip = NetherForestFeatures.blocks().vine(true, true);
        IBlockState plant = NetherForestFeatures.blocks().vine(true, false);
        if (tip == null || plant == null) {
            return;
        }
        int length = NetherForestFeatures.contiguousAirLength(world, start, EnumFacing.UP, totalHeight, updateFlags);
        if (length == 0) {
            return;
        }
        BlockPos cursor = start;
        for (int index = 0; index < length; ++index) {
            if (index == length - 1) {
                world.func_180501_a(cursor, tip, updateFlags);
                if (tip.func_177230_c() instanceof BlockNetherVine) {
                    BlockNetherVine.setAge(world, cursor, NetherForestFeatures.randomBetweenInclusive(random, minAge, maxAge));
                }
            } else {
                world.func_180501_a(cursor, plant, updateFlags);
            }
            cursor = cursor.func_177984_a();
        }
    }

    private static int contiguousAirLength(World world, BlockPos start, EnumFacing direction, int maxLength, int updateFlags) {
        BlockPos cursor = start;
        int length = 0;
        while (length < maxLength && !FFDHeightHooks.isOutsideBuildHeight(world, cursor) && (updateFlags != 18 || NetherForestFeatures.isInsideWorld(world, cursor)) && NetherForestFeatures.isLoadedArea(world, cursor, 1) && world.func_175623_d(cursor)) {
            ++length;
            cursor = cursor.func_177972_a(direction);
        }
        return length;
    }

    private static int randomVineHeight(Random random, int maxHeight) {
        int height = NetherForestFeatures.randomBetweenInclusive(random, 1, maxHeight);
        if (random.nextInt(6) == 0) {
            height *= 2;
        }
        if (random.nextInt(5) == 0) {
            height = 1;
        }
        return height;
    }

    private static int randomBetweenInclusive(Random random, int min, int max) {
        return min + random.nextInt(max - min + 1);
    }

    private static boolean isValidTwistingVinesStart(World world, BlockPos pos) {
        if (!(NetherForestFeatures.isInsideWorld(world, pos) && NetherForestFeatures.isLoadedArea(world, pos, 1) && world.func_175623_d(pos))) {
            return false;
        }
        IBlockState below = world.func_180495_p(pos.func_177977_b());
        return below.func_177230_c() == Blocks.field_150424_aL || NetherForestFeatures.blocks().isNylium(below, true) || NetherForestFeatures.blocks().isWart(below, true);
    }

    private static boolean isWeepingVinesSupport(IBlockState state) {
        return state.func_177230_c() == Blocks.field_150424_aL || NetherForestFeatures.blocks().isWart(state, false);
    }

    private static boolean isNyliumConvertible(IBlockState state) {
        return state.func_177230_c() == Blocks.field_150424_aL || state.func_177230_c() == Blocks.field_150449_bY || state.func_177230_c() == Blocks.field_189877_df;
    }

    private static boolean isAnyNylium(IBlockState state) {
        return NetherForestFeatures.blocks().isNylium(state);
    }

    private static boolean isPlacementEmpty(IBlockState state) {
        Material material = state.func_185904_a();
        return material == Material.field_151579_a || material == Material.field_151586_h || material == Material.field_151587_i;
    }

    private static boolean isInsideWorld(World world, BlockPos pos) {
        if (world.field_73011_w.getDimension() == -1) {
            return pos.func_177956_o() > 0 && pos.func_177956_o() < NetherForestFeatures.getNetherTopY(world);
        }
        return !FFDHeightHooks.isOutsideBuildHeight(world, pos);
    }

    private static boolean isLoadedArea(World world, BlockPos pos, int radius) {
        return world.func_175697_a(pos, radius);
    }

    static int getNetherTopY(World world) {
        return world.field_73011_w.getActualHeight();
    }

    private static FFDNetherBlockProvider blocks() {
        return FFDNetherBlockProvider.get();
    }

    private static interface PositionAction {
        public void place(BlockPos var1);
    }
}

