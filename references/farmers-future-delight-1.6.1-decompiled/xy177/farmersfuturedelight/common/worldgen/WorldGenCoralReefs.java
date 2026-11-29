/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Plane
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.gen.NoiseGeneratorPerlin
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.NoiseGeneratorPerlin;
import xy177.farmersfuturedelight.common.FFDCompat;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.biome.BiomeModernOcean;
import xy177.farmersfuturedelight.common.block.BlockCoralBlock;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.world.biome.FFDModernBiomeProvider;
import xy177.farmersfuturedelight.common.world.biome.FFDModernBiomeResolver;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public final class WorldGenCoralReefs {
    private static final int WORLDGEN_FLAGS = 18;
    private static final NoiseGeneratorPerlin REEF_NOISE = new NoiseGeneratorPerlin(new Random(2345L), 1);

    private WorldGenCoralReefs() {
    }

    public static void generate(Random random, int chunkX, int chunkZ, World world) {
        if (!FFDItems.isCoralEnabled() || FFDConfig.coralReefNoiseRatio <= 0) {
            return;
        }
        double noise = REEF_NOISE.func_151601_a((double)chunkX * 16.0 / (double)FFDConfig.coralReefNoiseScale, (double)chunkZ * 16.0 / (double)FFDConfig.coralReefNoiseScale);
        int attempts = (int)Math.ceil(noise * (double)FFDConfig.coralReefNoiseRatio);
        block4: for (int attempt = 0; attempt < attempts; ++attempt) {
            BlockPos origin;
            int z;
            int x = chunkX * 16 + random.nextInt(16);
            if (!WorldGenCoralReefs.isWarmOceanClimate(world, x, z = chunkZ * 16 + random.nextInt(16)) || (origin = WorldGenCoralReefs.findOceanFloorWater(world, x, z)) == null) continue;
            int coralIndex = random.nextInt(FFDBlocks.CORAL_BLOCKS.length);
            switch (random.nextInt(3)) {
                case 0: {
                    WorldGenCoralReefs.generateTree(world, random, origin, coralIndex, chunkX, chunkZ);
                    continue block4;
                }
                case 1: {
                    WorldGenCoralReefs.generateClaw(world, random, origin, coralIndex, chunkX, chunkZ);
                    continue block4;
                }
                default: {
                    WorldGenCoralReefs.generateMushroom(world, random, origin, coralIndex, chunkX, chunkZ);
                }
            }
        }
    }

    public static boolean isWarmOceanClimate(World world, int x, int z) {
        Biome biome = world.func_180494_b(new BlockPos(x, 0, z));
        if (biome instanceof BiomeModernOcean) {
            return ((BiomeModernOcean)biome).getType() == BiomeModernOcean.Type.WARM;
        }
        if (FFDHeightHooks.isExtended(world) && world.func_72959_q() instanceof FFDModernBiomeProvider) {
            FFDModernBiomeResolver.ModernBiome modern = ((FFDModernBiomeProvider)world.func_72959_q()).resolver().sampleFuzzy((int)x, (int)z).biome;
            return modern == FFDModernBiomeResolver.ModernBiome.WARM_OCEAN;
        }
        return false;
    }

    private static void generateTree(World world, Random random, BlockPos origin, int coralIndex, int chunkX, int chunkZ) {
        BlockPos cursor = origin;
        int trunkHeight = random.nextInt(3) + 1;
        for (int height = 0; height < trunkHeight; ++height) {
            if (!WorldGenCoralReefs.placeCoralBlock(world, random, cursor, coralIndex, chunkX, chunkZ)) {
                return;
            }
            cursor = cursor.func_177984_a();
        }
        BlockPos branchOrigin = cursor;
        List<EnumFacing> directions = WorldGenCoralReefs.horizontalDirections(random);
        int branches = random.nextInt(3) + 2;
        for (int branch = 0; branch < branches; ++branch) {
            EnumFacing direction = directions.get(branch);
            cursor = branchOrigin.func_177972_a(direction);
            int length = random.nextInt(5) + 2;
            int verticalRun = 0;
            for (int step = 0; step < length && WorldGenCoralReefs.placeCoralBlock(world, random, cursor, coralIndex, chunkX, chunkZ); ++step) {
                cursor = cursor.func_177984_a();
                if (step != 0 && (++verticalRun < 2 || !(random.nextFloat() < 0.25f))) continue;
                cursor = cursor.func_177972_a(direction);
                verticalRun = 0;
            }
        }
    }

    private static void generateClaw(World world, Random random, BlockPos origin, int coralIndex, int chunkX, int chunkZ) {
        if (!WorldGenCoralReefs.placeCoralBlock(world, random, origin, coralIndex, chunkX, chunkZ)) {
            return;
        }
        EnumFacing mainDirection = EnumFacing.Plane.HORIZONTAL.func_179518_a(random);
        ArrayList<EnumFacing> directions = new ArrayList<EnumFacing>();
        directions.add(mainDirection);
        directions.add(mainDirection.func_176746_e());
        directions.add(mainDirection.func_176735_f());
        Collections.shuffle(directions, random);
        int branches = random.nextInt(2) + 2;
        for (int branch = 0; branch < branches; ++branch) {
            int step;
            int extensionLength;
            EnumFacing travelDirection;
            EnumFacing branchDirection = (EnumFacing)directions.get(branch);
            BlockPos cursor = origin.func_177972_a(branchDirection);
            int initialLength = random.nextInt(2) + 1;
            if (branchDirection == mainDirection) {
                travelDirection = mainDirection;
                extensionLength = random.nextInt(3) + 2;
            } else {
                cursor = cursor.func_177984_a();
                travelDirection = random.nextBoolean() ? branchDirection : EnumFacing.UP;
                extensionLength = random.nextInt(3) + 3;
            }
            for (step = 0; step < initialLength && WorldGenCoralReefs.placeCoralBlock(world, random, cursor, coralIndex, chunkX, chunkZ); ++step) {
                cursor = cursor.func_177972_a(travelDirection);
            }
            cursor = cursor.func_177972_a(travelDirection.func_176734_d()).func_177984_a();
            for (step = 0; step < extensionLength && WorldGenCoralReefs.placeCoralBlock(world, random, cursor = cursor.func_177972_a(mainDirection), coralIndex, chunkX, chunkZ); ++step) {
                if (!(random.nextFloat() < 0.25f)) continue;
                cursor = cursor.func_177984_a();
            }
        }
    }

    private static void generateMushroom(World world, Random random, BlockPos origin, int coralIndex, int chunkX, int chunkZ) {
        int xSize = random.nextInt(3) + 3;
        int ySize = random.nextInt(3) + 3;
        int zSize = random.nextInt(3) + 3;
        int lower = random.nextInt(3) + 1;
        for (int x = 0; x <= ySize; ++x) {
            for (int y = 0; y <= xSize; ++y) {
                for (int z = 0; z <= zSize; ++z) {
                    boolean onFace;
                    boolean interiorXy = x != 0 && x != ySize || y != 0 && y != xSize;
                    boolean interiorZy = z != 0 && z != zSize || y != 0 && y != xSize;
                    boolean interiorXz = x != 0 && x != ySize || z != 0 && z != zSize;
                    boolean bl = onFace = x == 0 || x == ySize || y == 0 || y == xSize || z == 0 || z == zSize;
                    if (!interiorXy || !interiorZy || !interiorXz || !onFace || !(random.nextFloat() >= 0.1f)) continue;
                    WorldGenCoralReefs.placeCoralBlock(world, random, origin.func_177982_a(x, y - lower, z), coralIndex, chunkX, chunkZ);
                }
            }
        }
    }

    private static boolean placeCoralBlock(World world, Random random, BlockPos pos, int coralIndex, int chunkX, int chunkZ) {
        IBlockState pickle;
        if (!WorldGenCoralReefs.isInChunk(pos, chunkX, chunkZ)) {
            return false;
        }
        IBlockState current = world.func_180495_p(pos);
        if (!WorldGenCoralReefs.isSourceWater(current) && !WorldGenCoralReefs.isCoralBlock(current) || !WorldGenCoralReefs.isSourceWater(world.func_180495_p(pos.func_177984_a()))) {
            return false;
        }
        IBlockState coralBlock = WorldGenCoralReefs.coralState(FFDBlocks.CORAL_BLOCKS[coralIndex]);
        if (coralBlock == null) {
            return false;
        }
        world.func_180501_a(pos, coralBlock, 18);
        if (random.nextFloat() < 0.25f) {
            WorldGenCoralReefs.placeFloorCoral(world, random, pos.func_177984_a(), chunkX, chunkZ);
        } else if (random.nextFloat() < 0.05f && (pickle = WorldGenCoralReefs.seaPickleState(random.nextInt(4) + 1)) != null && WorldGenCoralReefs.isInChunk(pos.func_177984_a(), chunkX, chunkZ)) {
            world.func_180501_a(pos.func_177984_a(), pickle, 18);
        }
        for (EnumFacing direction : EnumFacing.Plane.HORIZONTAL) {
            BlockPos side = pos.func_177972_a(direction);
            if (!WorldGenCoralReefs.isInChunk(side, chunkX, chunkZ) || random.nextFloat() >= 0.2f || !WorldGenCoralReefs.isSourceWater(world.func_180495_p(side))) continue;
            int decoration = random.nextInt(FFDBlocks.CORAL_WALL_FANS.length);
            IBlockState state = WorldGenCoralReefs.coralState(FFDBlocks.CORAL_WALL_FANS[decoration]);
            state = WorldGenCoralReefs.withNamedProperty(state, "facing", (Comparable)direction);
            if ((state = WorldGenCoralReefs.withWater(state)) == null) continue;
            world.func_180501_a(side, state, 18);
        }
        return true;
    }

    private static void placeFloorCoral(World world, Random random, BlockPos pos, int chunkX, int chunkZ) {
        IBlockState state;
        if (!WorldGenCoralReefs.isInChunk(pos, chunkX, chunkZ)) {
            return;
        }
        int decoration = random.nextInt(FFDBlocks.CORALS.length + FFDBlocks.CORAL_FANS.length);
        if (decoration < FFDBlocks.CORALS.length) {
            state = WorldGenCoralReefs.coralState(FFDBlocks.CORALS[decoration]);
        } else {
            state = WorldGenCoralReefs.coralState(FFDBlocks.CORAL_FANS[decoration - FFDBlocks.CORALS.length]);
            state = WorldGenCoralReefs.withNamedProperty(state, "facing", (Comparable)EnumFacing.UP);
        }
        state = WorldGenCoralReefs.withWater(state);
        if (state != null) {
            world.func_180501_a(pos, state, 18);
        }
    }

    private static List<EnumFacing> horizontalDirections(Random random) {
        ArrayList<EnumFacing> directions = new ArrayList<EnumFacing>();
        for (EnumFacing direction : EnumFacing.Plane.HORIZONTAL) {
            directions.add(direction);
        }
        Collections.shuffle(directions, random);
        return directions;
    }

    private static BlockPos findOceanFloorWater(World world, int x, int z) {
        BlockPos cursor = world.func_175672_r(new BlockPos(x, 0, z));
        int minY = FFDHeightHooks.minY(world);
        while (cursor.func_177956_o() > minY && !WorldGenCoralReefs.isSourceWater(world.func_180495_p(cursor))) {
            if (world.func_180495_p(cursor).func_185904_a() != Material.field_151586_h) {
                return null;
            }
            cursor = cursor.func_177977_b();
        }
        if (!WorldGenCoralReefs.isSourceWater(world.func_180495_p(cursor))) {
            return null;
        }
        while (cursor.func_177956_o() > minY && WorldGenCoralReefs.isSourceWater(world.func_180495_p(cursor.func_177977_b()))) {
            cursor = cursor.func_177977_b();
        }
        return cursor;
    }

    private static boolean isSourceWater(IBlockState state) {
        Block block = state.func_177230_c();
        return (block == Blocks.field_150355_j || block == Blocks.field_150358_i) && (Integer)state.func_177229_b((IProperty)BlockLiquid.field_176367_b) == 0;
    }

    private static boolean isInChunk(BlockPos pos, int chunkX, int chunkZ) {
        return pos.func_177958_n() >> 4 == chunkX && pos.func_177952_p() >> 4 == chunkZ;
    }

    private static boolean isCoralBlock(IBlockState state) {
        IBlockState effective;
        for (BlockCoralBlock block : FFDBlocks.CORAL_BLOCKS) {
            effective = WorldGenCoralReefs.coralState(block);
            if (effective == null || state.func_177230_c() != effective.func_177230_c()) continue;
            return true;
        }
        for (BlockCoralBlock block : FFDBlocks.DEAD_CORAL_BLOCKS) {
            effective = WorldGenCoralReefs.coralState(block);
            if (effective == null || state.func_177230_c() != effective.func_177230_c()) continue;
            return true;
        }
        return false;
    }

    private static IBlockState coralState(Block local) {
        if (FFDItems.isBlockRegistered(local)) {
            return local.func_176223_P();
        }
        ResourceLocation registryName = local.getRegistryName();
        return registryName == null ? null : FFDCompat.getExternalBlockState(FFDCompat.Feature.CORAL, registryName.func_110623_a());
    }

    private static IBlockState seaPickleState(int amount) {
        IBlockState state = FFDItems.isBlockRegistered((Block)FFDBlocks.SEA_PICKLE) ? FFDBlocks.SEA_PICKLE.func_176223_P() : FFDCompat.getExternalBlockState(FFDCompat.Feature.SEA_PICKLE, "sea_pickle");
        state = WorldGenCoralReefs.withNamedProperty(state, "pickles", Integer.valueOf(amount));
        state = WorldGenCoralReefs.withNamedProperty(state, "amount", Integer.valueOf(amount));
        return WorldGenCoralReefs.withWater(state);
    }

    private static IBlockState withWater(IBlockState state) {
        state = WorldGenCoralReefs.withNamedProperty(state, "waterlogged", Boolean.valueOf(true));
        return WorldGenCoralReefs.withNamedProperty(state, "in_water", Boolean.valueOf(true));
    }

    private static IBlockState withNamedProperty(IBlockState state, String name, Comparable value) {
        if (state == null) {
            return null;
        }
        for (IProperty property : state.func_177227_a()) {
            if (!name.equals(property.func_177701_a()) || !property.func_177700_c().contains(value)) continue;
            return state.func_177226_a(property, value);
        }
        return state;
    }
}

