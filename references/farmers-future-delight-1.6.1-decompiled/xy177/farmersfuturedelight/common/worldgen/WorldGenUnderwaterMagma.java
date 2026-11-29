/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.state.BlockFaceShape
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.EnumFacing
 */
package xy177.farmersfuturedelight.common.worldgen;

import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import xy177.farmersfuturedelight.common.world.noise.FFDXoroshiroRandom;

public final class WorldGenUnderwaterMagma {
    private static final int MIN_Y = -64;
    private static final int MAX_Y = 319;
    private static final int FLOOR_SEARCH_RANGE = 5;
    private static final int PLACEMENT_RADIUS = 1;
    private static final float PLACEMENT_PROBABILITY = 0.5f;
    private final long worldSeed;

    public WorldGenUnderwaterMagma(long worldSeed) {
        this.worldSeed = worldSeed;
    }

    public void generateChunk(int chunkX, int chunkZ, Access access) {
        for (int originChunkX = chunkX - 1; originChunkX <= chunkX + 1; ++originChunkX) {
            for (int originChunkZ = chunkZ - 1; originChunkZ <= chunkZ + 1; ++originChunkZ) {
                this.generateFromOrigin(originChunkX, originChunkZ, chunkX, chunkZ, access);
            }
        }
    }

    private void generateFromOrigin(int originChunkX, int originChunkZ, int targetChunkX, int targetChunkZ, Access access) {
        FFDXoroshiroRandom random = this.random(originChunkX, originChunkZ);
        int count = 44 + random.nextInt(9);
        int startX = originChunkX << 4;
        int startZ = originChunkZ << 4;
        for (int attempt = 0; attempt < count; ++attempt) {
            int x = startX + random.nextInt(16);
            int z = startZ + random.nextInt(16);
            int y = -64 + random.nextInt(384);
            if (!access.isBelowSurface(x, y, z)) continue;
            this.placeAt(x, y, z, targetChunkX, targetChunkZ, access, random);
        }
    }

    private void placeAt(int x, int y, int z, int targetChunkX, int targetChunkZ, Access access, FFDXoroshiroRandom random) {
        if (!WorldGenUnderwaterMagma.isWater(access.getState(x, y, z))) {
            return;
        }
        int floorY = this.scanFloor(x, y, z, access);
        if (floorY < -64 || floorY > 319) {
            return;
        }
        for (int dx = -1; dx <= 1; ++dx) {
            for (int dy = -1; dy <= 1; ++dy) {
                for (int dz = -1; dz <= 1; ++dz) {
                    if (random.nextFloat() >= 0.5f) continue;
                    int targetX = x + dx;
                    int targetY = floorY + dy;
                    int targetZ = z + dz;
                    if (targetX >> 4 != targetChunkX || targetZ >> 4 != targetChunkZ || targetY < -64 || targetY > 319 || !this.isValidPlacement(targetX, targetY, targetZ, access)) continue;
                    access.setState(targetX, targetY, targetZ, Blocks.field_189877_df.func_176223_P());
                }
            }
        }
    }

    private int scanFloor(int x, int y, int z, Access access) {
        int currentY = y;
        for (int i = 1; i < 5 && WorldGenUnderwaterMagma.isWater(access.getState(x, currentY, z)); ++i) {
            --currentY;
        }
        return !WorldGenUnderwaterMagma.isWater(access.getState(x, currentY, z)) ? currentY : Integer.MIN_VALUE;
    }

    private boolean isValidPlacement(int x, int y, int z, Access access) {
        if (WorldGenUnderwaterMagma.isWaterOrAir(access.getState(x, y, z)) || this.isVisibleFromOutside(x, y - 1, z, EnumFacing.UP, access)) {
            return false;
        }
        for (EnumFacing direction : EnumFacing.field_176754_o) {
            if (!this.isVisibleFromOutside(x + direction.func_82601_c(), y + direction.func_96559_d(), z + direction.func_82599_e(), direction.func_176734_d(), access)) continue;
            return false;
        }
        return true;
    }

    private boolean isVisibleFromOutside(int x, int y, int z, EnumFacing coveredDirection, Access access) {
        IBlockState state = access.getState(x, y, z);
        return access.getFaceShape(x, y, z, coveredDirection) != BlockFaceShape.SOLID;
    }

    private static boolean isWaterOrAir(IBlockState state) {
        return WorldGenUnderwaterMagma.isWater(state) || state.func_177230_c() == Blocks.field_150350_a;
    }

    private static boolean isWater(IBlockState state) {
        return state != null && state.func_177230_c() == Blocks.field_150355_j;
    }

    private FFDXoroshiroRandom random(int chunkX, int chunkZ) {
        long mixed = WorldGenUnderwaterMagma.mix64(this.worldSeed ^ 0x4F1BBCDCBFA54001L ^ (long)chunkX * 341873128712L ^ (long)chunkZ * 132897987541L);
        return new FFDXoroshiroRandom(mixed);
    }

    private static long mix64(long value) {
        value = (value ^ value >>> 30) * -4658895280553007687L;
        value = (value ^ value >>> 27) * -7723592293110705685L;
        return value ^ value >>> 31;
    }

    public static interface Access {
        public IBlockState getState(int var1, int var2, int var3);

        public void setState(int var1, int var2, int var3, IBlockState var4);

        public int surfaceY(int var1, int var2);

        default public boolean isBelowSurface(int x, int y, int z) {
            return y <= this.surfaceY(x, z) - 2;
        }

        public BlockFaceShape getFaceShape(int var1, int var2, int var3, EnumFacing var4);
    }
}

