/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Optional
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockBush
 *  net.minecraft.block.BlockFlower
 *  net.minecraft.block.BlockLeaves
 *  net.minecraft.block.BlockLog
 *  net.minecraft.block.BlockSapling
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Axis
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.fluids.FluidRegistry
 */
package xy177.farmersfuturedelight.common.worldgen;

import com.google.common.base.Optional;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.BlockFlower;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockLog;
import net.minecraft.block.BlockSapling;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fluids.FluidRegistry;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.block.BlockSculkShrieker;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.vibration.SculkSpread;
import xy177.farmersfuturedelight.common.world.noise.FFDFlowerNoise;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

final class FFDJigsawFeatures {
    private static final Set<String> FEATURES = new HashSet<String>(Arrays.asList("acacia", "oak", "pine", "spruce", "flower_plain", "patch_berry_bush", "patch_cactus", "patch_taiga_grass", "pile_hay", "pile_ice", "pile_melon", "pile_pumpkin", "pile_snow", "sculk_patch_ancient_city"));
    private static final FFDFlowerNoise FLOWER_NOISE = new FFDFlowerNoise(2345L);
    private static final String[] LOW_FLOWERS = new String[]{"orange_tulip", "red_tulip", "pink_tulip", "white_tulip"};
    private static final String[] HIGH_FLOWERS = new String[]{"poppy", "houstonia", "oxeye_daisy", "cornflower"};
    private static final EnumFacing[] HORIZONTAL = new EnumFacing[]{EnumFacing.NORTH, EnumFacing.EAST, EnumFacing.SOUTH, EnumFacing.WEST};

    private FFDJigsawFeatures() {
    }

    static void requireSupported(ResourceLocation feature) {
        if (!"minecraft".equals(feature.func_110624_b()) || !FEATURES.contains(feature.func_110623_a())) {
            throw new IllegalArgumentException("Unsupported jigsaw feature " + feature);
        }
    }

    static boolean isAreaLoaded(World world, ResourceLocation feature, BlockPos position) {
        int radius = "sculk_patch_ancient_city".equals(feature.func_110623_a()) ? 14 : 8;
        return world.func_175707_a(new BlockPos(position.func_177958_n() - radius, FFDHeightHooks.minY(world), position.func_177952_p() - radius), new BlockPos(position.func_177958_n() + radius, FFDHeightHooks.maxYExclusive(world) - 1, position.func_177952_p() + radius));
    }

    static boolean place(World world, ResourceLocation feature, BlockPos origin, Random random) {
        FFDJigsawFeatures.requireSupported(feature);
        if (!FFDJigsawFeatures.isAreaLoaded(world, feature, origin)) {
            throw new IllegalArgumentException("Jigsaw feature requires loaded chunks");
        }
        String name = feature.func_110623_a();
        if ("sculk_patch_ancient_city".equals(name)) {
            return FFDJigsawFeatures.ancientCitySculkPatch(world, origin, random);
        }
        if (name.startsWith("pile_")) {
            return FFDJigsawFeatures.pile(world, origin, random, name);
        }
        if (name.equals("oak") || name.equals("acacia") || name.equals("spruce") || name.equals("pine")) {
            return FFDJigsawFeatures.tree(world, origin, random, name);
        }
        int count = "flower_plain".equals(name) ? 64 : ("patch_berry_bush".equals(name) ? 96 : ("patch_cactus".equals(name) ? 10 : 32));
        int horizontal = "flower_plain".equals(name) ? 6 : 7;
        int vertical = "flower_plain".equals(name) ? 2 : 3;
        boolean placed = false;
        for (int attempt = 0; attempt < count; ++attempt) {
            IBlockState state;
            BlockPos position = origin.func_177982_a(FFDJigsawFeatures.offset(random, horizontal), FFDJigsawFeatures.offset(random, vertical), FFDJigsawFeatures.offset(random, horizontal));
            if (!FFDJigsawFeatures.withinHeight(world, position) || !world.func_175623_d(position)) continue;
            if ("patch_cactus".equals(name)) {
                BlockPos next;
                if (!Blocks.field_150434_aF.func_176586_d(world, position)) continue;
                int height = 1 + random.nextInt(random.nextInt(3) + 1);
                random.nextInt(4);
                for (int level = 0; level < height && FFDJigsawFeatures.withinHeight(world, next = position.func_177981_b(level)) && world.func_175623_d(next); ++level) {
                    world.func_180501_a(next, Blocks.field_150434_aF.func_176223_P(), 2);
                    placed = true;
                }
                continue;
            }
            if ("patch_berry_bush".equals(name)) {
                if (world.func_180495_p(position.func_177977_b()).func_177230_c() != Blocks.field_150349_c) continue;
                state = FFDItems.effectiveBlockState((Block)FFDBlocks.SWEET_BERRY_BUSH);
                state = FFDJigsawFeatures.property(state, "age", "3");
            } else {
                state = "patch_taiga_grass".equals(name) ? Blocks.field_150329_H.func_176203_a(random.nextInt(5) == 0 ? 1 : 2) : FFDJigsawFeatures.flower(position, random);
            }
            if (state == null || !(state.func_177230_c() instanceof BlockBush) || !((BlockBush)state.func_177230_c()).func_180671_f(world, position, state)) continue;
            world.func_180501_a(position, state, 2);
            placed = true;
        }
        return placed;
    }

    private static boolean ancientCitySculkPatch(World world, BlockPos origin, Random random) {
        if (!SculkSpread.generatePatch(world, origin, random)) {
            return false;
        }
        if (random.nextFloat() < 0.5f && FFDJigsawFeatures.hasSturdyTop(world, origin.func_177977_b())) {
            world.func_180501_a(origin, FFDBlocks.SCULK_CATALYST.func_176223_P(), 2);
        }
        int shriekers = random.nextInt(3) + 1;
        for (int index = 0; index < shriekers; ++index) {
            BlockPos position = origin.func_177982_a(random.nextInt(5) - 2, random.nextInt(5) - 2, random.nextInt(5) - 2);
            if (!FFDJigsawFeatures.withinHeight(world, position) || !world.func_175623_d(position) || !FFDJigsawFeatures.hasSturdyTop(world, position.func_177977_b())) continue;
            IBlockState state = FFDBlocks.SCULK_SHRIEKER.func_176223_P().func_177226_a((IProperty)BlockSculkShrieker.CAN_SUMMON, (Comparable)Boolean.valueOf(true));
            world.func_180501_a(position, state, 2);
        }
        return true;
    }

    private static boolean hasSturdyTop(World world, BlockPos position) {
        IBlockState state = world.func_180495_p(position);
        return state.isSideSolid((IBlockAccess)world, position, EnumFacing.UP);
    }

    private static int offset(Random random, int spread) {
        return random.nextInt(spread + 1) + random.nextInt(spread + 1) - spread;
    }

    private static IBlockState property(IBlockState state, String name, String value) {
        if (state == null) {
            return null;
        }
        IProperty property = state.func_177230_c().func_176194_O().func_185920_a(name);
        if (property == null) {
            return state;
        }
        return FFDJigsawFeatures.assign(state, property, value);
    }

    private static <Value extends Comparable<Value>> IBlockState assign(IBlockState state, IProperty<Value> property, String value) {
        Optional parsed = property.func_185929_b(value);
        return parsed.isPresent() ? state.func_177226_a(property, (Comparable)parsed.get()) : state;
    }

    private static IBlockState flower(BlockPos position, Random random) {
        String name;
        if (FLOWER_NOISE.sample((float)position.func_177958_n() * 0.005f, (float)position.func_177956_o() * 0.005f, (float)position.func_177952_p() * 0.005f) < -0.8f) {
            name = LOW_FLOWERS[random.nextInt(LOW_FLOWERS.length)];
        } else if (random.nextFloat() < 0.33333334f) {
            name = HIGH_FLOWERS[random.nextInt(HIGH_FLOWERS.length)];
        } else {
            return Blocks.field_150327_N.func_176223_P();
        }
        if ("cornflower".equals(name)) {
            return FFDItems.effectiveBlockState((Block)FFDBlocks.CORNFLOWER);
        }
        return FFDJigsawFeatures.property(Blocks.field_150328_O.func_176223_P(), "type", name);
    }

    private static boolean pile(World world, BlockPos origin, Random random, String name) {
        if (origin.func_177956_o() < FFDHeightHooks.minY(world) + 5) {
            return false;
        }
        int radiusX = 2 + random.nextInt(2);
        int radiusZ = 2 + random.nextInt(2);
        for (BlockPos position : BlockPos.func_177980_a((BlockPos)origin.func_177982_a(-radiusX, 0, -radiusZ), (BlockPos)origin.func_177982_a(radiusX, 1, radiusZ))) {
            IBlockState state;
            boolean supported;
            int deltaZ;
            int deltaX = origin.func_177958_n() - position.func_177958_n();
            if ((float)(deltaX * deltaX + (deltaZ = origin.func_177952_p() - position.func_177952_p()) * deltaZ) > random.nextFloat() * 10.0f - random.nextFloat() * 6.0f && (double)random.nextFloat() >= 0.031 || !FFDJigsawFeatures.withinHeight(world, position) || !world.func_175623_d(position)) continue;
            BlockPos below = position.func_177977_b();
            IBlockState support = world.func_180495_p(below);
            boolean bl = supported = support.func_177230_c() == Blocks.field_185774_da ? random.nextBoolean() : support.isSideSolid((IBlockAccess)world, below, EnumFacing.UP);
            if (!supported) continue;
            switch (name) {
                case "pile_hay": {
                    state = FFDJigsawFeatures.property(Blocks.field_150407_cf.func_176223_P(), "axis", EnumFacing.Axis.values()[random.nextInt(3)].func_176610_l());
                    break;
                }
                case "pile_ice": {
                    IBlockState iBlockState = state = random.nextInt(6) == 0 ? FFDItems.effectiveBlockState(FFDBlocks.BLUE_ICE) : null;
                    if (state != null) break;
                    state = Blocks.field_150403_cj.func_176223_P();
                    break;
                }
                case "pile_melon": {
                    state = Blocks.field_150440_ba.func_176223_P();
                    break;
                }
                case "pile_pumpkin": {
                    IBlockState iBlockState = state = random.nextInt(20) == 19 ? Blocks.field_150428_aP.func_176223_P() : FFDItems.effectiveBlockState(FFDBlocks.PUMPKIN);
                    if (state != null) break;
                    state = Blocks.field_150423_aK.func_176223_P();
                    break;
                }
                default: {
                    state = Blocks.field_150431_aC.func_176223_P();
                }
            }
            world.func_180501_a(position, state, 2);
        }
        return true;
    }

    private static boolean tree(World world, BlockPos origin, Random random, String type) {
        int radius;
        int foliageHeight;
        boolean acacia = "acacia".equals(type);
        boolean spruce = "spruce".equals(type);
        boolean pine = "pine".equals(type);
        int height = (acacia || spruce ? 5 : (pine ? 6 : 4)) + random.nextInt(pine ? 5 : 3) + random.nextInt(acacia ? 3 : (spruce ? 2 : 1));
        int n = acacia ? 0 : (spruce ? Math.max(4, height - 1 - random.nextInt(2)) : (foliageHeight = pine ? 3 + random.nextInt(2) : 3));
        int n2 = spruce ? 2 + random.nextInt(2) : (radius = pine ? 1 + random.nextInt(Math.max(height - foliageHeight + 1, 1)) : 2);
        if (origin.func_177956_o() < FFDHeightHooks.minY(world) + 1 || origin.func_177956_o() + height + 1 > FFDHeightHooks.maxYExclusive(world)) {
            return false;
        }
        IBlockState sapling = Blocks.field_150345_g.func_176203_a(acacia ? 4 : (spruce || pine ? 1 : 0));
        if (!((BlockSapling)Blocks.field_150345_g).func_180671_f(world, origin, sapling)) {
            return false;
        }
        for (int vertical = 0; vertical <= height + 1; ++vertical) {
            int scan = vertical < (spruce || pine ? 2 : 1) ? 0 : (acacia || spruce || pine ? 2 : 1);
            for (int deltaX = -scan; deltaX <= scan; ++deltaX) {
                for (int deltaZ = -scan; deltaZ <= scan; ++deltaZ) {
                    BlockPos position = origin.func_177982_a(deltaX, vertical, deltaZ);
                    if (FFDJigsawFeatures.replaceable(world, position) || world.func_180495_p(position).func_177230_c() instanceof BlockLog) continue;
                    return false;
                }
            }
        }
        IBlockState soil = world.func_180495_p(origin.func_177977_b());
        if (soil.func_177230_c() != Blocks.field_150346_d && soil.func_177230_c() != Blocks.field_150349_c && soil.func_177230_c() != Blocks.field_150391_bh) {
            world.func_180501_a(origin.func_177977_b(), Blocks.field_150346_d.func_176223_P(), 2);
        }
        IBlockState log = (acacia ? Blocks.field_150363_s : Blocks.field_150364_r).func_176203_a(acacia ? 0 : (spruce || pine ? 1 : 0));
        IBlockState leaves = (acacia ? Blocks.field_150361_u : Blocks.field_150362_t).func_176203_a(acacia ? 0 : (spruce || pine ? 1 : 0)).func_177226_a((IProperty)BlockLeaves.field_176236_b, (Comparable)Boolean.valueOf(false));
        if (acacia) {
            EnumFacing lean = HORIZONTAL[random.nextInt(4)];
            int leanHeight = height - random.nextInt(4) - 1;
            int leanSteps = 3 - random.nextInt(3);
            BlockPos last = null;
            int offsetX = 0;
            int offsetZ = 0;
            for (int vertical = 0; vertical < height; ++vertical) {
                BlockPos position;
                if (vertical >= leanHeight && leanSteps > 0) {
                    offsetX += lean.func_82601_c();
                    offsetZ += lean.func_82599_e();
                    --leanSteps;
                }
                if (!FFDJigsawFeatures.putLog(world, position = origin.func_177982_a(offsetX, vertical, offsetZ), log)) continue;
                last = position.func_177984_a();
            }
            BlockPos firstFoliage = last;
            EnumFacing branch = HORIZONTAL[random.nextInt(4)];
            last = null;
            if (branch != lean) {
                int start = leanHeight - random.nextInt(2) - 1;
                int steps = 1 + random.nextInt(3);
                offsetX = 0;
                offsetZ = 0;
                for (int vertical = start; vertical < height && steps > 0; ++vertical, --steps) {
                    BlockPos position;
                    if (vertical < 1 || !FFDJigsawFeatures.putLog(world, position = origin.func_177982_a(offsetX += branch.func_82601_c(), vertical, offsetZ += branch.func_82599_e()), log)) continue;
                    last = position.func_177984_a();
                }
            }
            if (firstFoliage != null) {
                FFDJigsawFeatures.acaciaLeaves(world, firstFoliage, 1, leaves, random);
            }
            if (last != null) {
                FFDJigsawFeatures.acaciaLeaves(world, last, 0, leaves, random);
            }
            return true;
        }
        for (int vertical = 0; vertical < height; ++vertical) {
            FFDJigsawFeatures.putLog(world, origin.func_177981_b(vertical), log);
        }
        BlockPos attachment = origin.func_177981_b(height);
        if (spruce) {
            int offset = random.nextInt(3);
            int currentRadius = random.nextInt(2);
            int maxRadius = 1;
            int minRadius = 0;
            for (int vertical = offset; vertical >= -foliageHeight; --vertical) {
                FFDJigsawFeatures.leavesRow(world, attachment, currentRadius, vertical, leaves, random, 1);
                if (currentRadius >= maxRadius) {
                    currentRadius = minRadius;
                    minRadius = 1;
                    maxRadius = Math.min(maxRadius + 1, radius);
                    continue;
                }
                ++currentRadius;
            }
        } else if (pine) {
            int currentRadius = 0;
            for (int vertical = 1; vertical >= 1 - foliageHeight; --vertical) {
                FFDJigsawFeatures.leavesRow(world, attachment, currentRadius, vertical, leaves, random, 1);
                if (currentRadius >= 1 && vertical == 2 - foliageHeight) {
                    --currentRadius;
                    continue;
                }
                if (currentRadius >= radius) continue;
                ++currentRadius;
            }
        } else {
            for (int vertical = 0; vertical >= -foliageHeight; --vertical) {
                FFDJigsawFeatures.leavesRow(world, attachment, Math.max(radius - 1 - vertical / 2, 0), vertical, leaves, random, 0);
            }
        }
        return true;
    }

    private static void acaciaLeaves(World world, BlockPos origin, int extra, IBlockState state, Random random) {
        FFDJigsawFeatures.leavesRow(world, origin, 2 + extra, -1, state, random, 2);
        FFDJigsawFeatures.leavesRow(world, origin, 1, 0, state, random, 2);
        FFDJigsawFeatures.leavesRow(world, origin, 1 + extra, 0, state, random, 2);
    }

    private static boolean putLog(World world, BlockPos position, IBlockState state) {
        if (!FFDJigsawFeatures.replaceable(world, position)) {
            return false;
        }
        world.func_180501_a(position, state, 2);
        return true;
    }

    private static void leavesRow(World world, BlockPos origin, int radius, int vertical, IBlockState state, Random random, int shape) {
        for (int deltaX = -radius; deltaX <= radius; ++deltaX) {
            for (int deltaZ = -radius; deltaZ <= radius; ++deltaZ) {
                boolean skip;
                int absoluteX = Math.abs(deltaX);
                int absoluteZ = Math.abs(deltaZ);
                boolean bl = shape == 2 && vertical == 0 ? (absoluteX > 1 || absoluteZ > 1) && absoluteX != 0 && absoluteZ != 0 : (absoluteX == radius && absoluteZ == radius && (shape == 0 ? random.nextInt(2) == 0 || vertical == 0 : radius > 0) ? true : (skip = false));
                if (skip) continue;
                BlockPos position = origin.func_177982_a(deltaX, vertical, deltaZ);
                IBlockState previous = world.func_180495_p(position);
                if (!FFDJigsawFeatures.replaceable(world, position) || previous.func_177230_c() instanceof BlockLeaves && !((Boolean)previous.func_177229_b((IProperty)BlockLeaves.field_176237_a)).booleanValue()) continue;
                boolean water = WaterloggedBlockApi.isWaterSource((IBlockAccess)world, position);
                world.func_180501_a(position, state, 2);
                if (!water) continue;
                WaterloggedBlockApi.setContainedFluid(world, position, state, FluidRegistry.WATER, 2);
            }
        }
    }

    private static boolean replaceable(World world, BlockPos position) {
        IBlockState state = world.func_180495_p(position);
        Block block = state.func_177230_c();
        Material material = state.func_185904_a();
        return block.isAir(state, (IBlockAccess)world, position) || block.isLeaves(state, (IBlockAccess)world, position) || material == Material.field_151586_h || block == Blocks.field_150395_bd || block == Blocks.field_150330_I || block instanceof BlockFlower || block == Blocks.field_150329_H || block == Blocks.field_150398_cm || block == FFDBlocks.CORNFLOWER;
    }

    private static boolean withinHeight(World world, BlockPos position) {
        return position.func_177956_o() >= FFDHeightHooks.minY(world) && position.func_177956_o() < FFDHeightHooks.maxYExclusive(world);
    }
}

