/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraft.world.gen.feature.WorldGenerator
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.gen.feature.WorldGenerator;
import xy177.farmersfuturedelight.common.block.BlockNetherPlant;
import xy177.farmersfuturedelight.common.worldgen.FFDNetherBlockProvider;
import xy177.farmersfuturedelight.common.worldgen.NetherForestFeatures;
import xy177.farmersfuturedelight.common.worldgen.WorldgenBlockLight;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public class WorldGenHugeFungus
extends WorldGenerator {
    private static final float HUGE_PROBABILITY = 0.06f;
    public static final int MAX_HORIZONTAL_RADIUS = 4;
    private static final int WORLDGEN_FLAGS = 18;
    private final boolean warped;
    private final boolean planted;
    private World cachedWorld;
    private Map<Long, Chunk> cachedChunks;
    private WorldgenBlockLight cachedLight;

    public WorldGenHugeFungus(boolean warped) {
        this(warped, false);
    }

    public WorldGenHugeFungus(boolean warped, boolean planted) {
        this.warped = warped;
        this.planted = planted;
    }

    public static boolean canGenerateAt(World world, BlockPos pos, boolean warped) {
        return pos.func_177956_o() > FFDHeightHooks.minY(world) && pos.func_177956_o() < FFDHeightHooks.maxYExclusive(world) && WorldGenHugeFungus.blocks().isNylium(world.func_180495_p(pos.func_177977_b()), warped);
    }

    public boolean func_180709_b(World world, Random random, BlockPos pos) {
        boolean huge;
        if (!WorldGenHugeFungus.canGenerateAt(world, pos, this.warped) || !this.planted && pos.func_177956_o() >= NetherForestFeatures.getNetherTopY(world) || WorldGenHugeFungus.blocks().stem(this.warped) == null || WorldGenHugeFungus.blocks().wart(this.warped) == null || WorldGenHugeFungus.blocks().shroomlight() == null) {
            return false;
        }
        int height = 4 + random.nextInt(10);
        if (random.nextInt(12) == 0) {
            height *= 2;
        }
        if (!this.planted && pos.func_177956_o() + height + 1 >= NetherForestFeatures.getNetherTopY(world)) {
            return false;
        }
        boolean bl = huge = !this.planted && random.nextFloat() < 0.06f;
        if (world != this.cachedWorld || this.cachedChunks == null) {
            this.cachedWorld = world;
            this.cachedChunks = new HashMap<Long, Chunk>();
            this.cachedLight = new WorldgenBlockLight(world, this.cachedChunks);
        }
        if (this.planted) {
            world.func_175698_g(pos);
        }
        this.placeStem(world, random, pos, height, huge);
        this.placeHat(world, random, pos, height, huge);
        return true;
    }

    private void placeStem(World world, Random random, BlockPos origin, int height, boolean huge) {
        IBlockState stem = WorldGenHugeFungus.blocks().stem(this.warped);
        int radius = huge ? 1 : 0;
        BlockPos.MutableBlockPos stemPos = new BlockPos.MutableBlockPos();
        for (int x = -radius; x <= radius; ++x) {
            for (int z = -radius; z <= radius; ++z) {
                boolean corner = huge && Math.abs(x) == radius && Math.abs(z) == radius;
                for (int y = 0; y < height; ++y) {
                    stemPos.func_181079_c(origin.func_177958_n() + x, origin.func_177956_o() + y, origin.func_177952_p() + z);
                    if (!this.isReplaceable(world, (BlockPos)stemPos, true) || corner && random.nextFloat() >= 0.1f) continue;
                    this.place(world, (BlockPos)stemPos, stem);
                }
            }
        }
    }

    private void placeHat(World world, Random random, BlockPos origin, int height, boolean huge) {
        IBlockState wart = WorldGenHugeFungus.blocks().wart(this.warped);
        IBlockState shroomlight = WorldGenHugeFungus.blocks().shroomlight();
        boolean placeVines = !this.warped;
        int hatHeight = Math.min(random.nextInt(1 + height / 3) + 5, height);
        int hatStartY = height - hatHeight;
        BlockPos.MutableBlockPos hatPos = new BlockPos.MutableBlockPos();
        for (int y = hatStartY; y <= height; ++y) {
            int radius;
            int n = radius = y < height - random.nextInt(3) ? 2 : 1;
            if (hatHeight > 8 && y < hatStartY + 4) {
                radius = 3;
            }
            if (huge) {
                ++radius;
            }
            for (int x = -radius; x <= radius; ++x) {
                for (int z = -radius; z <= radius; ++z) {
                    boolean hatBottom;
                    hatPos.func_181079_c(origin.func_177958_n() + x, origin.func_177956_o() + y, origin.func_177952_p() + z);
                    if (!this.isReplaceable(world, (BlockPos)hatPos, false)) continue;
                    boolean edgeX = x == -radius || x == radius;
                    boolean edgeZ = z == -radius || z == radius;
                    boolean inside = !edgeX && !edgeZ && y != height;
                    boolean corner = edgeX && edgeZ;
                    boolean bl = hatBottom = y < hatStartY + 3;
                    if (hatBottom) {
                        if (inside) continue;
                        this.placeHatDropBlock(world, random, (BlockPos)hatPos, wart, placeVines);
                        continue;
                    }
                    if (inside) {
                        this.placeHatBlock(world, random, (BlockPos)hatPos, wart, shroomlight, 0.1f, 0.2f, placeVines ? 0.1f : 0.0f);
                        continue;
                    }
                    if (corner) {
                        this.placeHatBlock(world, random, (BlockPos)hatPos, wart, shroomlight, 0.01f, 0.7f, placeVines ? 0.083f : 0.0f);
                        continue;
                    }
                    this.placeHatBlock(world, random, (BlockPos)hatPos, wart, shroomlight, 5.0E-4f, 0.98f, placeVines ? 0.07f : 0.0f);
                }
            }
        }
    }

    private void placeHatBlock(World world, Random random, BlockPos pos, IBlockState wart, IBlockState shroomlight, float shroomlightChance, float wartChance, float vineChance) {
        if (random.nextFloat() < shroomlightChance) {
            this.place(world, pos, shroomlight);
        } else if (random.nextFloat() < wartChance) {
            this.place(world, pos, wart);
            if (random.nextFloat() < vineChance) {
                this.tryPlaceWeepingVines(world, random, pos);
            }
        }
    }

    private void placeHatDropBlock(World world, Random random, BlockPos pos, IBlockState wart, boolean placeVines) {
        if (this.getBlockState(world, pos.func_177977_b()).func_177230_c() == wart.func_177230_c()) {
            this.place(world, pos, wart);
        } else if (random.nextFloat() < 0.15f) {
            this.place(world, pos, wart);
            if (placeVines && random.nextInt(11) == 0) {
                this.tryPlaceWeepingVines(world, random, pos);
            }
        }
    }

    private void tryPlaceWeepingVines(World world, Random random, BlockPos hatPos) {
        BlockPos start = hatPos.func_177977_b();
        IBlockState startState = this.getBlockState(world, start);
        if (!startState.func_177230_c().isAir(startState, (IBlockAccess)world, start)) {
            return;
        }
        int height = 1 + random.nextInt(5);
        if (random.nextInt(7) == 0) {
            height *= 2;
        }
        NetherForestFeatures.placeWeepingVinesColumn(world, random, start, height, 23, 25, this.planted ? 2 : 18);
    }

    private boolean isReplaceable(World world, BlockPos pos, boolean includePlants) {
        if (FFDHeightHooks.isOutsideBuildHeight(world, pos)) {
            return false;
        }
        IBlockState state = this.getBlockState(world, pos);
        if (state.func_177230_c().isAir(state, (IBlockAccess)world, pos)) {
            return true;
        }
        if (!includePlants) {
            return false;
        }
        Material material = state.func_185904_a();
        return state.func_177230_c().func_176200_f((IBlockAccess)world, pos) || material == Material.field_151585_k || material == Material.field_151582_l || state.func_177230_c() instanceof BlockNetherPlant;
    }

    private IBlockState getBlockState(World world, BlockPos pos) {
        if (world != this.cachedWorld || this.cachedChunks == null) {
            return world.func_180495_p(pos);
        }
        Chunk chunk = this.getChunk(world, pos);
        return FFDHeightHooks.getBlockState(chunk, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
    }

    private void place(World world, BlockPos pos, IBlockState state) {
        if (this.planted && !world.func_175623_d(pos) && !world.func_175623_d(pos.func_177977_b())) {
            world.func_175655_b(pos, true);
        }
        if (this.planted) {
            this.func_175903_a(world, pos, state);
        } else {
            BlockPos immutable = pos.func_185334_h();
            IBlockState oldState = this.getBlockState(world, immutable);
            int oldLight = oldState.getLightValue((IBlockAccess)world, immutable);
            int oldOpacity = oldState.getLightOpacity((IBlockAccess)world, immutable);
            Chunk chunk = this.getChunk(world, immutable);
            IBlockState replaced = chunk.func_177436_a(immutable, state);
            if (replaced == null) {
                return;
            }
            if (state.getLightOpacity((IBlockAccess)world, immutable) != oldOpacity || state.getLightValue((IBlockAccess)world, immutable) != oldLight) {
                this.cachedLight.check(immutable);
            }
            world.markAndNotifyBlock(immutable, chunk, replaced, state, 18);
        }
    }

    void clearCache() {
        this.cachedWorld = null;
        this.cachedChunks = null;
        this.cachedLight = null;
    }

    private Chunk getChunk(World world, BlockPos pos) {
        int chunkZ;
        int chunkX;
        long key;
        Long boxedKey;
        Chunk chunk;
        if (world != this.cachedWorld || this.cachedChunks == null) {
            this.cachedWorld = world;
            this.cachedChunks = new HashMap<Long, Chunk>();
            this.cachedLight = new WorldgenBlockLight(world, this.cachedChunks);
        }
        if ((chunk = this.cachedChunks.get(boxedKey = Long.valueOf(key = (long)(chunkX = pos.func_177958_n() >> 4) & 0xFFFFFFFFL | ((long)(chunkZ = pos.func_177952_p() >> 4) & 0xFFFFFFFFL) << 32))) == null) {
            chunk = world.func_72964_e(chunkX, chunkZ);
            this.cachedChunks.put(boxedKey, chunk);
        }
        return chunk;
    }

    private static FFDNetherBlockProvider blocks() {
        return FFDNetherBlockProvider.get();
    }
}

