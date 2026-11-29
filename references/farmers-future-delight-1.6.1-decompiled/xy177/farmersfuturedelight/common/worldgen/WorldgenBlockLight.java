/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.EnumSkyBlock
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraftforge.fml.common.Loader
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.Arrays;
import java.util.Map;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.fml.common.Loader;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

final class WorldgenBlockLight {
    private static final EnumFacing[] FACINGS = EnumFacing.values();
    private static final int DEFAULT_LIGHT = EnumSkyBlock.BLOCK.field_77198_c;
    private final World world;
    private final Map<Long, Chunk> chunks;
    private final int[] updates = new int[32768];
    private final BlockPos.MutableBlockPos mutable = new BlockPos.MutableBlockPos();
    private final BlockPos.MutableBlockPos neighbor = new BlockPos.MutableBlockPos();
    private final BlockPos.MutableBlockPos clamped = new BlockPos.MutableBlockPos();
    private final BlockPos.MutableBlockPos probe = new BlockPos.MutableBlockPos();
    private final int minY;
    private final int maxY;
    private final boolean externalLighting;
    private int[] knownChunkX = new int[32];
    private int[] knownChunkZ = new int[32];
    private int[] knownVersion = new int[32];
    private boolean[] knownLoaded = new boolean[32];
    private Chunk[] knownChunks = new Chunk[32];
    private int knownCount;
    private int chunkVersion;
    private int lastChunkX = Integer.MIN_VALUE;
    private int lastChunkZ = Integer.MIN_VALUE;
    private Chunk lastChunk;

    WorldgenBlockLight(World world, Map<Long, Chunk> chunks) {
        this.world = world;
        this.chunks = chunks;
        this.minY = FFDHeightHooks.minY(world);
        this.maxY = FFDHeightHooks.maxYExclusive(world);
        this.externalLighting = Loader.isModLoaded((String)"alfheim");
    }

    boolean check(BlockPos pos) {
        int z;
        int y;
        int x;
        int entry;
        if (this.externalLighting || this.world.field_73011_w.func_191066_m()) {
            return this.world.func_175664_x(pos);
        }
        if (!this.isAreaLoaded(pos, 16)) {
            return false;
        }
        int updateRange = this.isAreaLoaded(pos, 18) ? 17 : 15;
        int checked = 0;
        int count = 0;
        int stored = this.getLight(this.world, pos);
        int raw = this.getRawLight(this.world, pos);
        int originX = pos.func_177958_n();
        int originY = pos.func_177956_o();
        int originZ = pos.func_177952_p();
        if (raw > stored) {
            this.updates[count++] = 133152;
        } else if (raw < stored) {
            this.updates[count++] = 0x20820 | stored << 18;
            while (checked < count) {
                entry = this.updates[checked++];
                x = (entry & 0x3F) - 32 + originX;
                y = (entry >> 6 & 0x3F) - 32 + originY;
                z = (entry >> 12 & 0x3F) - 32 + originZ;
                int expected = entry >> 18 & 0xF;
                this.mutable.func_181079_c(x, y, z);
                int light = this.getLight(this.world, (BlockPos)this.mutable);
                if (light != expected) continue;
                this.setLight(this.world, (BlockPos)this.mutable, 0);
                if (expected <= 0 || MathHelper.func_76130_a((int)(x - originX)) + MathHelper.func_76130_a((int)(y - originY)) + MathHelper.func_76130_a((int)(z - originZ)) >= updateRange) continue;
                for (EnumFacing facing : FACINGS) {
                    int nextX = x + facing.func_82601_c();
                    int nextY = y + facing.func_96559_d();
                    int nextZ = z + facing.func_82599_e();
                    this.mutable.func_181079_c(nextX, nextY, nextZ);
                    IBlockState state = this.getBlockState(this.world, (BlockPos)this.mutable);
                    int opacity = Math.max(1, state.func_177230_c().getLightOpacity(state, (IBlockAccess)this.world, (BlockPos)this.mutable));
                    light = this.getLight(this.world, (BlockPos)this.mutable);
                    if (light != expected - opacity || count >= this.updates.length) continue;
                    this.updates[count++] = nextX - originX + 32 | nextY - originY + 32 << 6 | nextZ - originZ + 32 << 12 | expected - opacity << 18;
                }
            }
            checked = 0;
        }
        while (checked < count) {
            entry = this.updates[checked++];
            x = (entry & 0x3F) - 32 + originX;
            y = (entry >> 6 & 0x3F) - 32 + originY;
            z = (entry >> 12 & 0x3F) - 32 + originZ;
            this.mutable.func_181079_c(x, y, z);
            int oldLight = this.getLight(this.world, (BlockPos)this.mutable);
            int newLight = this.getRawLight(this.world, (BlockPos)this.mutable);
            if (newLight == oldLight) continue;
            this.setLight(this.world, (BlockPos)this.mutable, newLight);
            if (newLight <= oldLight || Math.abs(x - originX) + Math.abs(y - originY) + Math.abs(z - originZ) >= updateRange || count >= this.updates.length - 6) continue;
            this.mutable.func_181079_c(x - 1, y, z);
            if (this.getLight(this.world, (BlockPos)this.mutable) < newLight) {
                this.updates[count++] = x - 1 - originX + 32 + (y - originY + 32 << 6) + (z - originZ + 32 << 12);
            }
            this.mutable.func_181079_c(x + 1, y, z);
            if (this.getLight(this.world, (BlockPos)this.mutable) < newLight) {
                this.updates[count++] = x + 1 - originX + 32 + (y - originY + 32 << 6) + (z - originZ + 32 << 12);
            }
            this.mutable.func_181079_c(x, y - 1, z);
            if (this.getLight(this.world, (BlockPos)this.mutable) < newLight) {
                this.updates[count++] = x - originX + 32 + (y - 1 - originY + 32 << 6) + (z - originZ + 32 << 12);
            }
            this.mutable.func_181079_c(x, y + 1, z);
            if (this.getLight(this.world, (BlockPos)this.mutable) < newLight) {
                this.updates[count++] = x - originX + 32 + (y + 1 - originY + 32 << 6) + (z - originZ + 32 << 12);
            }
            this.mutable.func_181079_c(x, y, z - 1);
            if (this.getLight(this.world, (BlockPos)this.mutable) < newLight) {
                this.updates[count++] = x - originX + 32 + (y - originY + 32 << 6) + (z - 1 - originZ + 32 << 12);
            }
            this.mutable.func_181079_c(x, y, z + 1);
            if (this.getLight(this.world, (BlockPos)this.mutable) >= newLight) continue;
            this.updates[count++] = x - originX + 32 + (y - originY + 32 << 6) + (z + 1 - originZ + 32 << 12);
        }
        return true;
    }

    private int getRawLight(World world, BlockPos pos) {
        IBlockState state = this.getBlockState(world, pos);
        int light = state.func_177230_c().getLightValue(state, (IBlockAccess)world, pos);
        int opacity = state.func_177230_c().getLightOpacity(state, (IBlockAccess)world, pos);
        if (opacity < 1) {
            opacity = 1;
        }
        if (opacity >= 15 || light >= 14) {
            return light;
        }
        for (EnumFacing facing : FACINGS) {
            this.neighbor.func_189533_g((Vec3i)pos).func_189536_c(facing);
            int neighboring = this.getLight(world, (BlockPos)this.neighbor) - opacity;
            if (neighboring > light) {
                light = neighboring;
            }
            if (light < 14) continue;
            return light;
        }
        return light;
    }

    private IBlockState getBlockState(World world, BlockPos pos) {
        if (FFDHeightHooks.isOutsideBuildHeight(world, pos)) {
            return Blocks.field_150350_a.func_176223_P();
        }
        Chunk chunk = this.getChunk(world, pos);
        return FFDHeightHooks.getBlockState(chunk, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
    }

    private int getLight(World world, BlockPos pos) {
        if (pos.func_177956_o() < 0) {
            this.clamped.func_181079_c(pos.func_177958_n(), 0, pos.func_177952_p());
            pos = this.clamped;
        }
        if (!this.isValid(pos)) {
            return DEFAULT_LIGHT;
        }
        return this.getChunk(world, pos).func_177413_a(EnumSkyBlock.BLOCK, pos);
    }

    private void setLight(World world, BlockPos pos, int value) {
        if (this.isValid(pos)) {
            this.getChunk(world, pos).func_177431_a(EnumSkyBlock.BLOCK, pos, value);
            world.func_175679_n(pos);
        }
    }

    private boolean isValid(BlockPos pos) {
        return pos.func_177956_o() >= this.minY && pos.func_177956_o() < this.maxY && pos.func_177958_n() >= -30000000 && pos.func_177952_p() >= -30000000 && pos.func_177958_n() < 30000000 && pos.func_177952_p() < 30000000;
    }

    private boolean isAreaLoaded(BlockPos pos, int radius) {
        if (pos.func_177956_o() + radius < this.minY || pos.func_177956_o() - radius >= this.maxY) {
            return false;
        }
        int minChunkX = pos.func_177958_n() - radius >> 4;
        int maxChunkX = pos.func_177958_n() + radius >> 4;
        int minChunkZ = pos.func_177952_p() - radius >> 4;
        int maxChunkZ = pos.func_177952_p() + radius >> 4;
        for (int chunkX = minChunkX; chunkX <= maxChunkX; ++chunkX) {
            for (int chunkZ = minChunkZ; chunkZ <= maxChunkZ; ++chunkZ) {
                if (this.isChunkLoaded(chunkX, chunkZ)) continue;
                return false;
            }
        }
        return true;
    }

    private boolean isChunkLoaded(int chunkX, int chunkZ) {
        int index = this.findChunk(chunkX, chunkZ);
        if (index >= 0 && this.knownLoaded[index]) {
            return true;
        }
        if (index >= 0 && this.knownVersion[index] == this.chunkVersion) {
            long key = (long)chunkX & 0xFFFFFFFFL | (long)chunkZ << 32;
            Chunk chunk = this.chunks.get(key);
            if (chunk == null) {
                return false;
            }
            this.knownLoaded[index] = true;
            this.knownChunks[index] = chunk;
            return true;
        }
        this.probe.func_181079_c(chunkX << 4, this.minY, chunkZ << 4);
        boolean loaded = this.world.func_175668_a((BlockPos)this.probe, false);
        index = index >= 0 ? index : this.addChunk(chunkX, chunkZ);
        this.knownLoaded[index] = loaded;
        this.knownVersion[index] = this.chunkVersion;
        return loaded;
    }

    private Chunk getChunk(World world, BlockPos pos) {
        int chunkX = pos.func_177958_n() >> 4;
        int chunkZ = pos.func_177952_p() >> 4;
        if (chunkX == this.lastChunkX && chunkZ == this.lastChunkZ) {
            return this.lastChunk;
        }
        int index = this.findChunk(chunkX, chunkZ);
        if (index >= 0 && this.knownChunks[index] != null) {
            this.lastChunkX = chunkX;
            this.lastChunkZ = chunkZ;
            this.lastChunk = this.knownChunks[index];
            return this.lastChunk;
        }
        long key = (long)chunkX & 0xFFFFFFFFL | (long)chunkZ << 32;
        Long boxedKey = key;
        Chunk chunk = this.chunks.get(boxedKey);
        if (chunk == null) {
            chunk = world.func_72964_e(chunkX, chunkZ);
            this.chunks.put(boxedKey, chunk);
            ++this.chunkVersion;
        }
        index = index >= 0 ? index : this.addChunk(chunkX, chunkZ);
        this.knownLoaded[index] = true;
        this.knownVersion[index] = this.chunkVersion;
        this.knownChunks[index] = chunk;
        this.lastChunkX = chunkX;
        this.lastChunkZ = chunkZ;
        this.lastChunk = chunk;
        return chunk;
    }

    private int findChunk(int chunkX, int chunkZ) {
        for (int i = 0; i < this.knownCount; ++i) {
            if (this.knownChunkX[i] != chunkX || this.knownChunkZ[i] != chunkZ) continue;
            return i;
        }
        return -1;
    }

    private int addChunk(int chunkX, int chunkZ) {
        if (this.knownCount == this.knownChunkX.length) {
            int length = this.knownCount << 1;
            this.knownChunkX = Arrays.copyOf(this.knownChunkX, length);
            this.knownChunkZ = Arrays.copyOf(this.knownChunkZ, length);
            this.knownVersion = Arrays.copyOf(this.knownVersion, length);
            this.knownLoaded = Arrays.copyOf(this.knownLoaded, length);
            this.knownChunks = Arrays.copyOf(this.knownChunks, length);
        }
        int index = this.knownCount++;
        this.knownChunkX[index] = chunkX;
        this.knownChunkZ[index] = chunkZ;
        return index;
    }
}

