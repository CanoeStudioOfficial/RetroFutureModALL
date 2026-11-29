/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.util.Mirror
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.Rotation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.biome.BiomeDesert
 *  net.minecraft.world.biome.BiomeSwamp
 *  net.minecraft.world.gen.structure.StructureBoundingBox
 *  net.minecraft.world.gen.structure.template.BlockRotationProcessor
 *  net.minecraft.world.gen.structure.template.ITemplateProcessor
 *  net.minecraft.world.gen.structure.template.PlacementSettings
 *  net.minecraft.world.gen.structure.template.Template
 *  net.minecraft.world.gen.structure.template.Template$BlockInfo
 *  net.minecraft.world.gen.structure.template.TemplateManager
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.Mirror;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeDesert;
import net.minecraft.world.biome.BiomeSwamp;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.template.BlockRotationProcessor;
import net.minecraft.world.gen.structure.template.ITemplateProcessor;
import net.minecraft.world.gen.structure.template.PlacementSettings;
import net.minecraft.world.gen.structure.template.Template;
import net.minecraft.world.gen.structure.template.TemplateManager;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.worldgen.FFDModernStoneProvider;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public final class WorldGenModernFossils {
    private static final long FEATURE_SALT = 478794165521L;
    private static final ResourceLocation[] FOSSILS = WorldGenModernFossils.fossils("");
    private static final ResourceLocation[] FOSSILS_COAL = WorldGenModernFossils.fossils("_coal");
    private final long worldSeed;
    private final long xSeed;
    private final long zSeed;
    private final IBlockState diamondOverlay;

    public WorldGenModernFossils(long worldSeed, FFDModernStoneProvider stones) {
        this.worldSeed = worldSeed;
        Random seedRandom = new Random(worldSeed);
        this.xSeed = WorldGenModernFossils.odd(seedRandom.nextLong());
        this.zSeed = WorldGenModernFossils.odd(seedRandom.nextLong());
        this.diamondOverlay = stones.diamondOre();
    }

    public void generateChunk(World world, int targetChunkX, int targetChunkZ) {
        if (!FFDHeightHooks.isExtended(world) || this.diamondOverlay == null || FFDConfig.modernFossilRarity <= 0) {
            return;
        }
        for (int sourceChunkX = targetChunkX - 1; sourceChunkX <= targetChunkX + 1; ++sourceChunkX) {
            for (int sourceChunkZ = targetChunkZ - 1; sourceChunkZ <= targetChunkZ + 1; ++sourceChunkZ) {
                Random random;
                Biome biome = world.func_180494_b(new BlockPos((sourceChunkX << 4) + 8, 0, (sourceChunkZ << 4) + 8));
                if (!WorldGenModernFossils.isFossilBiome(biome) || (random = this.randomForChunk(sourceChunkX, sourceChunkZ)).nextInt(FFDConfig.modernFossilRarity) != 0) continue;
                int originX = (sourceChunkX << 4) + random.nextInt(16);
                int originZ = (sourceChunkZ << 4) + random.nextInt(16);
                int originY = WorldGenModernFossils.between(random, -64, -8);
                this.place(world, new BlockPos(originX, originY, originZ), targetChunkX, targetChunkZ, random);
            }
        }
    }

    private boolean place(World world, BlockPos origin, int targetChunkX, int targetChunkZ, Random random) {
        BlockPos max;
        MinecraftServer server = world.func_73046_m();
        if (server == null) {
            return false;
        }
        Rotation rotation = Rotation.values()[random.nextInt(Rotation.values().length)];
        int index = random.nextInt(FOSSILS.length);
        TemplateManager manager = world.func_72860_G().func_186340_h();
        Template fossil = manager.func_186237_a(server, FOSSILS[index]);
        Template overlay = manager.func_186237_a(server, FOSSILS_COAL[index]);
        if (fossil == null || overlay == null) {
            return false;
        }
        BlockPos size = fossil.func_186257_a(rotation);
        BlockPos anchor = origin.func_177982_a(-size.func_177958_n() / 2, 0, -size.func_177952_p() / 2);
        int targetY = origin.func_177956_o();
        for (int x = 0; x < size.func_177958_n(); ++x) {
            for (int z = 0; z < size.func_177952_p(); ++z) {
                int height = FFDHeightHooks.getWorldHeight(world, anchor.func_177958_n() + x, anchor.func_177952_p() + z);
                if (height <= -64) continue;
                targetY = Math.min(targetY, height);
            }
        }
        targetY = Math.max(targetY - 15 - random.nextInt(10), -54);
        BlockPos zero = fossil.func_189961_a(new BlockPos(anchor.func_177958_n(), targetY, anchor.func_177952_p()), Mirror.NONE, rotation);
        if (WorldGenModernFossils.countEmptyCorners(world, zero, max = zero.func_177971_a((Vec3i)size).func_177982_a(-1, -1, -1)) > 4) {
            return false;
        }
        StructureBoundingBox bounds = new StructureBoundingBox(targetChunkX << 4, -64, targetChunkZ << 4, (targetChunkX << 4) + 15, FFDHeightHooks.maxYExclusive(world) - 1, (targetChunkZ << 4) + 15);
        PlacementSettings settings = new PlacementSettings().func_186220_a(rotation).func_186223_a(bounds).func_189950_a(random).func_189946_a(0.9f);
        fossil.func_189962_a(world, zero, settings, 20);
        settings.func_189946_a(0.1f);
        final BlockRotationProcessor overlayIntegrity = new BlockRotationProcessor(zero, settings);
        ITemplateProcessor diamondProcessor = new ITemplateProcessor(){

            public Template.BlockInfo func_189943_a(World processWorld, BlockPos processPos, Template.BlockInfo info) {
                Template.BlockInfo accepted = overlayIntegrity.func_189943_a(processWorld, processPos, info);
                if (accepted == null) {
                    return null;
                }
                return accepted.field_186243_b.func_177230_c() == Blocks.field_150365_q ? new Template.BlockInfo(accepted.field_186242_a, WorldGenModernFossils.this.diamondOverlay, accepted.field_186244_c) : accepted;
            }
        };
        overlay.func_189960_a(world, zero, diamondProcessor, settings, 20);
        return true;
    }

    private static int countEmptyCorners(World world, BlockPos min, BlockPos max) {
        int empty = 0;
        for (int x : new int[]{min.func_177958_n(), max.func_177958_n()}) {
            for (int y : new int[]{min.func_177956_o(), max.func_177956_o()}) {
                for (int z : new int[]{min.func_177952_p(), max.func_177952_p()}) {
                    IBlockState state;
                    Block block;
                    BlockPos pos = new BlockPos(x, y, z);
                    if (!world.func_175668_a(pos, false) || (block = (state = world.func_180495_p(pos)).func_177230_c()) != Blocks.field_150350_a && block != Blocks.field_150355_j && block != Blocks.field_150358_i && block != Blocks.field_150353_l && block != Blocks.field_150356_k) continue;
                    ++empty;
                }
            }
        }
        return empty;
    }

    private static boolean isFossilBiome(Biome biome) {
        ResourceLocation id;
        if (biome == null) {
            return false;
        }
        if (biome instanceof BiomeDesert || biome instanceof BiomeSwamp) {
            return true;
        }
        ResourceLocation resourceLocation = id = biome == null ? null : biome.getRegistryName();
        if (id == null) {
            return false;
        }
        String path = id.func_110623_a();
        return "desert".equals(path) || "desert_hills".equals(path) || "swampland".equals(path) || "mangrove_swamp".equals(path);
    }

    private Random randomForChunk(int chunkX, int chunkZ) {
        long seed = (long)chunkX * this.xSeed + (long)chunkZ * this.zSeed ^ this.worldSeed ^ 0x6F7A5B2D11L;
        return new Random(seed);
    }

    private static ResourceLocation[] fossils(String suffix) {
        return new ResourceLocation[]{new ResourceLocation("fossils/fossil_spine_01" + suffix), new ResourceLocation("fossils/fossil_spine_02" + suffix), new ResourceLocation("fossils/fossil_spine_03" + suffix), new ResourceLocation("fossils/fossil_spine_04" + suffix), new ResourceLocation("fossils/fossil_skull_01" + suffix), new ResourceLocation("fossils/fossil_skull_02" + suffix), new ResourceLocation("fossils/fossil_skull_03" + suffix), new ResourceLocation("fossils/fossil_skull_04" + suffix)};
    }

    private static int between(Random random, int min, int max) {
        return min + random.nextInt(max - min + 1);
    }

    private static long odd(long value) {
        return value / 2L * 2L + 1L;
    }
}

