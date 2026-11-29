/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.world.chunk.ChunkPrimer
 */
package xy177.farmersfuturedelight.common.world.nether;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.world.chunk.ChunkPrimer;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiome;
import xy177.farmersfuturedelight.common.world.nether.NetherBiomeSource;
import xy177.farmersfuturedelight.common.world.nether.NetherMaterialNoise;
import xy177.farmersfuturedelight.common.worldgen.FFDNetherBlockProvider;

public final class NetherSurface {
    private final NetherBiomeSource biomes;
    private final long positionalSeed;
    private final long bedrockFloorSeed;
    private final long bedrockRoofSeed;
    private final NetherMaterialNoise depth;
    private final NetherMaterialNoise patch;
    private final NetherMaterialNoise soul;
    private final NetherMaterialNoise gravel;
    private final NetherMaterialNoise netherrack;
    private final NetherMaterialNoise wart;
    private final NetherMaterialNoise selector;

    public NetherSurface(long seed, NetherBiomeSource biomes) {
        this.biomes = biomes;
        this.positionalSeed = new Random(seed).nextLong();
        this.bedrockFloorSeed = new Random(this.positionalSeed ^ (long)"minecraft:bedrock_floor".hashCode()).nextLong();
        this.bedrockRoofSeed = new Random(this.positionalSeed ^ (long)"minecraft:bedrock_roof".hashCode()).nextLong();
        this.depth = new NetherMaterialNoise(seed, "surface");
        this.patch = new NetherMaterialNoise(seed, "patch");
        this.soul = new NetherMaterialNoise(seed, "soul_sand_layer");
        this.gravel = new NetherMaterialNoise(seed, "gravel_layer");
        this.netherrack = new NetherMaterialNoise(seed, "netherrack");
        this.wart = new NetherMaterialNoise(seed, "nether_wart");
        this.selector = new NetherMaterialNoise(seed, "nether_state_selector");
    }

    public void apply(ChunkPrimer primer, int chunkX, int chunkZ) {
        for (int localX = 0; localX < 16; ++localX) {
            for (int localZ = 0; localZ < 16; ++localZ) {
                int blockX = chunkX * 16 + localX;
                int blockZ = chunkZ * 16 + localZ;
                int surfaceDepth = (int)((double)this.depth.sample(blockX, blockZ) * 2.75 + 3.0 + new Random(NetherMaterialNoise.positionSeed(blockX, 0, blockZ) ^ this.positionalSeed).nextDouble() * 0.25);
                boolean patchLayer = (double)this.patch.sample(blockX, blockZ) >= -0.012;
                boolean soulLayer = (double)this.soul.sample(blockX, blockZ) >= -0.012;
                boolean gravelLayer = (double)this.gravel.sample(blockX, blockZ) >= -0.012;
                boolean plain = (double)this.netherrack.sample(blockX, blockZ) >= 0.54;
                boolean wartLayer = (double)this.wart.sample(blockX, blockZ) >= 1.17;
                boolean first = this.selector.sample(blockX, blockZ) >= 0.0f;
                int above = 0;
                int nextCeiling = Integer.MAX_VALUE;
                for (int blockY = 127; blockY >= 0; --blockY) {
                    IBlockState replacement;
                    IBlockState state = primer.func_177856_a(localX, blockY, localZ);
                    if (state.func_185904_a() == Material.field_151579_a) {
                        above = 0;
                        continue;
                    }
                    if (state.func_185904_a() == Material.field_151587_i) continue;
                    if (nextCeiling >= blockY) {
                        nextCeiling = -2032;
                        for (int below = blockY - 1; below >= -1; --below) {
                            Material material;
                            if (below >= 0 && (material = primer.func_177856_a(localX, below, localZ).func_185904_a()) != Material.field_151579_a && material != Material.field_151587_i) continue;
                            nextCeiling = below + 1;
                            break;
                        }
                    }
                    ++above;
                    if (blockY <= 0 || blockY < 5 && (double)NetherSurface.random(blockX, blockY, blockZ, this.bedrockFloorSeed) < (double)(5 - blockY) / 5.0 || blockY >= 127 || blockY > 122 && (double)NetherSurface.random(blockX, blockY, blockZ, this.bedrockRoofSeed) >= (double)(127 - blockY) / 5.0) {
                        replacement = Blocks.field_150357_h.func_176223_P();
                    } else if (blockY >= 122) {
                        replacement = Blocks.field_150424_aL.func_176223_P();
                    } else {
                        int below = blockY - nextCeiling + 1;
                        if (above > 1 && above > 1 + surfaceDepth && below > 1 + surfaceDepth) {
                            replacement = Blocks.field_150424_aL.func_176223_P();
                        } else {
                            FFDVerticalBiome biome = this.biomes.get(blockX, blockY, blockZ);
                            replacement = NetherSurface.material(biome, blockY, above, below, surfaceDepth, patchLayer, soulLayer, gravelLayer, plain, wartLayer, first);
                        }
                    }
                    primer.func_177855_a(localX, blockY, localZ, replacement);
                }
            }
        }
    }

    private static float random(int blockX, int blockY, int blockZ, long seed) {
        return new Random(NetherMaterialNoise.positionSeed(blockX, blockY, blockZ) ^ seed).nextFloat();
    }

    private static IBlockState material(FFDVerticalBiome biome, int blockY, int above, int below, int depth, boolean patch, boolean soul, boolean gravel, boolean plain, boolean wart, boolean first) {
        boolean band;
        boolean underFloor = above <= 1 + depth;
        boolean underCeiling = below <= 1 + depth;
        boolean bl = band = blockY + above >= 30 && blockY + above < 35;
        if (biome == FFDVerticalBiome.BASALT_DELTAS) {
            if (underCeiling) {
                return NetherSurface.block((Block)FFDBlocks.BASALT);
            }
            if (underFloor) {
                return patch && band ? Blocks.field_150351_n.func_176223_P() : NetherSurface.block((Block)(first ? FFDBlocks.BASALT : FFDBlocks.BLACKSTONE));
            }
        }
        if (biome == FFDVerticalBiome.SOUL_SAND_VALLEY && (underCeiling || underFloor)) {
            if (!underCeiling && patch && band) {
                return Blocks.field_150351_n.func_176223_P();
            }
            return first ? Blocks.field_150425_aM.func_176223_P() : NetherSurface.block(FFDBlocks.SOUL_SOIL);
        }
        if (above == 1) {
            if (blockY < 32 && depth <= 0) {
                return Blocks.field_150353_l.func_176223_P();
            }
            if (!(blockY < 31 || plain || biome != FFDVerticalBiome.CRIMSON_FOREST && biome != FFDVerticalBiome.WARPED_FOREST)) {
                IBlockState state;
                boolean warped = biome == FFDVerticalBiome.WARPED_FOREST;
                IBlockState iBlockState = state = wart ? FFDNetherBlockProvider.get().wart(warped) : FFDNetherBlockProvider.get().nylium(warped);
                if (state != null) {
                    return state;
                }
            }
        }
        if (biome == FFDVerticalBiome.NETHER_WASTES) {
            if (underFloor && soul) {
                return depth > 0 && band ? Blocks.field_150425_aM.func_176223_P() : Blocks.field_150424_aL.func_176223_P();
            }
            if (above == 1 && blockY >= 31 && blockY + above < 35 && gravel && (blockY >= 32 || depth > 0)) {
                return Blocks.field_150351_n.func_176223_P();
            }
        }
        return Blocks.field_150424_aL.func_176223_P();
    }

    private static IBlockState block(Block requested) {
        Block effective = FFDItems.effectiveBlock(requested);
        return effective == null || effective == Blocks.field_150350_a ? Blocks.field_150424_aL.func_176223_P() : effective.func_176223_P();
    }
}

