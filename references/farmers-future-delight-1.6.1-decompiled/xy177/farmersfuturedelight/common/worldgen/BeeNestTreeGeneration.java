/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.gen.feature.WorldGenMegaPineTree
 *  net.minecraft.world.gen.feature.WorldGenerator
 *  net.minecraftforge.common.BiomeDictionary
 *  net.minecraftforge.common.BiomeDictionary$Type
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Random;
import java.util.Set;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.feature.WorldGenMegaPineTree;
import net.minecraft.world.gen.feature.WorldGenerator;
import net.minecraftforge.common.BiomeDictionary;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.FFDWorldGenerator;
import xy177.farmersfuturedelight.common.block.BlockBeehive;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDEntities;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.tile.TileEntityBeehive;
import xy177.farmersfuturedelight.common.worldgen.BeeNestLeaves;
import xy177.farmersfuturedelight.common.worldgen.SprucePodzolGeneration;

public final class BeeNestTreeGeneration {
    private static final ThreadLocal<Context> CURRENT = new ThreadLocal();

    private BeeNestTreeGeneration() {
    }

    public static boolean generateNatural(WorldGenerator generator, World world, Random random, BlockPos origin) {
        return BeeNestTreeGeneration.generate(generator, world, random, origin, BeeNestTreeGeneration.naturalChance(world.func_180494_b(origin)));
    }

    public static boolean generateSapling(WorldGenerator generator, World world, Random random, BlockPos origin) {
        boolean generated = BeeNestTreeGeneration.generate(generator, world, random, origin, BeeNestTreeGeneration.enabled(world) && FFDWorldGenerator.hasNearbyFlower(world, origin) ? 0.05f : 0.0f);
        if (generated && generator instanceof WorldGenMegaPineTree) {
            SprucePodzolGeneration.decorate(world, random, origin);
        }
        return generated;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static boolean generate(WorldGenerator generator, World world, Random random, BlockPos origin, float probability) {
        boolean generated;
        if (!BeeNestTreeGeneration.enabled(world) || probability <= 0.0f) {
            return generator.func_180709_b(world, random, origin);
        }
        Context parent = CURRENT.get();
        Context context = new Context(world);
        CURRENT.set(context);
        try {
            generated = generator.func_180709_b(world, random, origin);
        }
        finally {
            if (parent == null) {
                CURRENT.remove();
            } else {
                CURRENT.set(parent);
            }
        }
        if (generated) {
            context.decorate(random, probability);
        }
        return generated;
    }

    public static void recordPlacement(World world, BlockPos pos, IBlockState requested) {
        Context context = CURRENT.get();
        if (context == null || context.world != world || world.func_180495_p(pos) != requested) {
            return;
        }
        if (requested.func_177230_c().isWood((IBlockAccess)world, pos)) {
            context.logs.add(pos.func_185334_h());
        } else if (requested.func_177230_c().isLeaves(requested, (IBlockAccess)world, pos)) {
            context.leaves.add(pos.func_185334_h());
        }
    }

    private static boolean enabled(World world) {
        return !world.field_72995_K && FFDItems.isBlockRegistered(FFDBlocks.BEE_NEST) && FFDEntities.isLocalBeeEnabled();
    }

    private static float naturalChance(Biome biome) {
        ResourceLocation id = biome.getRegistryName();
        if (id == null) {
            return 0.0f;
        }
        String path = id.func_110623_a();
        if ("minecraft".equals(id.func_110624_b())) {
            if ("mutated_forest".equals(path)) {
                return FFDConfig.beeNestFlowerForestChance;
            }
            if ("plains".equals(path) || "mutated_plains".equals(path)) {
                return FFDConfig.beeNestPlainsChance;
            }
            if ("forest".equals(path) || "forest_hills".equals(path) || "birch_forest".equals(path) || "birch_forest_hills".equals(path) || "mutated_birch_forest".equals(path) || "mutated_birch_forest_hills".equals(path)) {
                return FFDConfig.beeNestForestChance;
            }
            return 0.0f;
        }
        if (BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.PLAINS)) {
            return FFDConfig.beeNestPlainsChance;
        }
        return BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.FOREST) ? FFDConfig.beeNestForestChance : 0.0f;
    }

    private static final class Context {
        private final World world;
        private final Set<BlockPos> logs = new LinkedHashSet<BlockPos>();
        private final Set<BlockPos> leaves = new LinkedHashSet<BlockPos>();

        private Context(World world) {
            this.world = world;
        }

        private void decorate(Random random, float probability) {
            if (this.logs.isEmpty() || this.leaves.stream().noneMatch(pos -> BeeNestLeaves.matches(this.world.func_180495_p(pos))) || random.nextFloat() >= probability) {
                return;
            }
            int lowestLog = this.logs.stream().mapToInt(Vec3i::func_177956_o).min().getAsInt();
            int lowestLeaves = this.leaves.stream().mapToInt(Vec3i::func_177956_o).min().getAsInt();
            int hiveY = Math.max(lowestLeaves - 1, lowestLog + 1);
            ArrayList<BlockPos> candidates = new ArrayList<BlockPos>();
            for (BlockPos log : this.logs) {
                if (log.func_177956_o() != hiveY) continue;
                candidates.add(log.func_177968_d());
                candidates.add(log.func_177976_e());
                candidates.add(log.func_177974_f());
            }
            Collections.shuffle(candidates, random);
            for (BlockPos candidate : candidates) {
                if (!this.world.func_175623_d(candidate) || !this.world.func_175623_d(candidate.func_177968_d()) || !this.world.func_180501_a(candidate, FFDBlocks.BEE_NEST.func_176223_P().func_177226_a((IProperty)BlockBeehive.FACING, (Comparable)EnumFacing.SOUTH), 18)) continue;
                TileEntity tile = this.world.func_175625_s(candidate);
                if (tile instanceof TileEntityBeehive) {
                    int count = FFDConfig.beeNestMinBees + random.nextInt(FFDConfig.beeNestMaxBees - FFDConfig.beeNestMinBees + 1);
                    ((TileEntityBeehive)tile).addNewBees(count, random);
                }
                return;
            }
        }
    }
}

