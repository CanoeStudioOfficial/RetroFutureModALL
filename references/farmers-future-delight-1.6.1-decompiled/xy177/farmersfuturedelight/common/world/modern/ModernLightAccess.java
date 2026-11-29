/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.ChunkPos
 *  net.minecraft.world.EnumSkyBlock
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraft.world.chunk.storage.ExtendedBlockStorage
 *  net.minecraft.world.gen.ChunkProviderServer
 */
package xy177.farmersfuturedelight.common.world.modern;

import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraft.world.gen.ChunkProviderServer;
import xy177.farmersfuturedelight.common.fluid.FFDStoredFluidStates;
import xy177.farmersfuturedelight.common.world.modern.ModernChunkLighting;
import xy177.farmersfuturedelight.common.world.modern.ModernGenerationLifecycle;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public final class ModernLightAccess
implements AutoCloseable {
    private static final ThreadLocal<ModernLightAccess> CURRENT = new ThreadLocal();
    private static final int[] NEIGHBOR_X = new int[]{0, 0, 0, 0, -1, 1};
    private static final int[] NEIGHBOR_Y = new int[]{-1, 1, 0, 0, 0, 0};
    private static final int[] NEIGHBOR_Z = new int[]{0, 0, -1, 1, 0, 0};
    private final ModernLightAccess previous;
    private final WorldServer world;
    private final int minimumY;
    private final int maximumY;
    private final int[] sectionIndices;
    private final int originX;
    private final int originZ;
    private final Chunk[] chunks = new Chunk[25];
    private int loadedMask;

    private ModernLightAccess(Chunk center) {
        this.previous = CURRENT.get();
        this.world = (WorldServer)center.func_177412_p();
        this.minimumY = FFDHeightHooks.minY((World)this.world);
        this.maximumY = FFDHeightHooks.maxYExclusive((World)this.world);
        this.sectionIndices = new int[FFDHeightHooks.maxSectionYExclusive((World)this.world) - FFDHeightHooks.minSectionY((World)this.world)];
        for (int section = 0; section < this.sectionIndices.length; ++section) {
            this.sectionIndices[section] = FFDHeightHooks.storageIndex(this.minimumY + (section << 4), (World)this.world);
        }
        this.originX = center.field_76635_g - 2;
        this.originZ = center.field_76647_h - 2;
        for (int offsetZ = 0; offsetZ < 5; ++offsetZ) {
            for (int offsetX = 0; offsetX < 5; ++offsetX) {
                this.chunks[offsetZ * 5 + offsetX] = (Chunk)this.world.func_72863_F().field_73244_f.get(ChunkPos.func_77272_a((int)(this.originX + offsetX), (int)(this.originZ + offsetZ)));
                if (this.chunks[offsetZ * 5 + offsetX] == null) continue;
                this.loadedMask |= 1 << offsetZ * 5 + offsetX;
            }
        }
        CURRENT.set(this);
    }

    public static boolean isOpenFor(World world) {
        ModernLightAccess access = CURRENT.get();
        return access != null && access.world == world;
    }

    public static ModernLightAccess open(Chunk chunk) {
        World world = chunk.func_177412_p();
        return world.getClass() == WorldServer.class && ((WorldServer)world).func_72863_F().getClass() == ChunkProviderServer.class && ModernGenerationLifecycle.isActive(world) ? new ModernLightAccess(chunk) : null;
    }

    public static int areaLoaded(World world, int startX, int startY, int startZ, int endX, int endY, int endZ) {
        ModernLightAccess access = CURRENT.get();
        if (access == null || access.world != world) {
            return -1;
        }
        if (endY < access.minimumY || startY >= access.maximumY) {
            return 0;
        }
        int firstX = startX >> 4;
        int firstZ = startZ >> 4;
        int lastX = endX >> 4;
        int lastZ = endZ >> 4;
        if (firstX < access.originX || firstZ < access.originZ || lastX >= access.originX + 5 || lastZ >= access.originZ + 5) {
            return -1;
        }
        if (access.loadedMask == 0x1FFFFFF) {
            return 1;
        }
        for (int chunkX = firstX; chunkX <= lastX; ++chunkX) {
            for (int chunkZ = firstZ; chunkZ <= lastZ; ++chunkZ) {
                if (access.chunk(chunkX, chunkZ) != null) continue;
                return 0;
            }
        }
        return 1;
    }

    public static int light(World world, EnumSkyBlock type, BlockPos pos) {
        ModernLightAccess access = CURRENT.get();
        if (access == null || access.world != world) {
            return -1;
        }
        return access.lightAt(type, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
    }

    public static int neighborLight(World world, BlockPos pos, EnumSkyBlock type, int value, int opacity) {
        ModernLightAccess access = CURRENT.get();
        if (access == null || access.world != world) {
            return -1;
        }
        int originX = pos.func_177958_n();
        int originY = pos.func_177956_o();
        int originZ = pos.func_177952_p();
        for (int direction = 0; direction < NEIGHBOR_X.length; ++direction) {
            int blockX = originX + NEIGHBOR_X[direction];
            int blockY = originY + NEIGHBOR_Y[direction];
            int blockZ = originZ + NEIGHBOR_Z[direction];
            int light = access.lightAt(type, blockX, blockY, blockZ);
            if (light < 0) {
                light = world.func_175642_b(type, new BlockPos(blockX, blockY, blockZ));
            }
            if ((value = Math.max(value, light - opacity)) < 14) continue;
            return value;
        }
        return value;
    }

    private int lightAt(EnumSkyBlock type, int blockX, int blockY, int blockZ) {
        int height = Math.max(blockY, this.minimumY);
        if (height >= this.maximumY || blockX < -30000000 || blockZ < -30000000 || blockX >= 30000000 || blockZ >= 30000000) {
            return type.field_77198_c;
        }
        int chunkX = blockX >> 4;
        int chunkZ = blockZ >> 4;
        if (chunkX < this.originX || chunkZ < this.originZ || chunkX >= this.originX + 5 || chunkZ >= this.originZ + 5) {
            return -1;
        }
        Chunk chunk = this.chunk(chunkX, chunkZ);
        if (chunk == null) {
            return type.field_77198_c;
        }
        if (chunk.getClass() != Chunk.class) {
            return -1;
        }
        if (type == EnumSkyBlock.SKY && !this.world.field_73011_w.func_191066_m()) {
            return 0;
        }
        ExtendedBlockStorage[] storage = chunk.func_76587_i();
        int index = this.sectionIndices[height - this.minimumY >> 4];
        if (index < 0 || index >= storage.length) {
            return type.field_77198_c;
        }
        ExtendedBlockStorage section = storage[index];
        if (section == Chunk.field_186036_a) {
            return height >= chunk.func_76611_b(blockX & 0xF, blockZ & 0xF) ? type.field_77198_c : 0;
        }
        return type == EnumSkyBlock.SKY ? (section.func_76671_l() == null ? 0 : section.func_76670_c(blockX & 0xF, height & 0xF, blockZ & 0xF)) : section.func_76674_d(blockX & 0xF, height & 0xF, blockZ & 0xF);
    }

    public static int containedLight(int original, IBlockAccess world, BlockPos pos) {
        ModernLightAccess access = CURRENT.get();
        if (access == null || access.world != world) {
            return -1;
        }
        return !ModernChunkLighting.isWaterlogged(ModernLightAccess.state((World)access.world, pos), true) && !FFDStoredFluidStates.has(world, pos) ? original : -1;
    }

    public static IBlockState state(World world, BlockPos pos) {
        ModernLightAccess access = CURRENT.get();
        if (access == null || access.world != world) {
            return world.func_180495_p(pos);
        }
        int height = pos.func_177956_o();
        if (height < access.minimumY || height >= access.maximumY) {
            return Blocks.field_150350_a.func_176223_P();
        }
        Chunk chunk = access.at(pos);
        if (chunk == null || chunk.getClass() != Chunk.class) {
            return world.func_180495_p(pos);
        }
        int index = access.sectionIndices[height - access.minimumY >> 4];
        ExtendedBlockStorage[] storage = chunk.func_76587_i();
        ExtendedBlockStorage section = index < 0 || index >= storage.length ? null : storage[index];
        return section == null ? Blocks.field_150350_a.func_176223_P() : section.func_177485_a(pos.func_177958_n() & 0xF, height & 0xF, pos.func_177952_p() & 0xF);
    }

    public static boolean skyVisible(World world, BlockPos pos) {
        ModernLightAccess access = CURRENT.get();
        if (access == null || access.world != world) {
            return world.func_175678_i(pos);
        }
        Chunk chunk = access.at(pos);
        return chunk == null || chunk.getClass() != Chunk.class ? world.func_175678_i(pos) : chunk.func_177444_d(pos);
    }

    private Chunk at(BlockPos pos) {
        int chunkX = pos.func_177958_n() >> 4;
        int chunkZ = pos.func_177952_p() >> 4;
        return chunkX < this.originX || chunkZ < this.originZ || chunkX >= this.originX + 5 || chunkZ >= this.originZ + 5 ? null : this.chunk(chunkX, chunkZ);
    }

    private Chunk chunk(int chunkX, int chunkZ) {
        int index = (chunkZ - this.originZ) * 5 + chunkX - this.originX;
        Chunk chunk = this.chunks[index];
        if (chunk == null) {
            this.chunks[index] = chunk = (Chunk)this.world.func_72863_F().field_73244_f.get(ChunkPos.func_77272_a((int)chunkX, (int)chunkZ));
            if (chunk != null) {
                this.loadedMask |= 1 << index;
            }
        }
        return chunk;
    }

    @Override
    public void close() {
        if (this.previous == null) {
            CURRENT.remove();
        } else {
            CURRENT.set(this.previous);
        }
    }
}

