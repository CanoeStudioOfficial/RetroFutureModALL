/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.BlockStateContainer$StateImplementation
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraft.world.chunk.storage.ExtendedBlockStorage
 */
package xy177.farmersfuturedelight.common.world.modern;

import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import xy177.farmersfuturedelight.api.IWaterloggableBlock;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.block.WaterloggedPlantFluid;
import xy177.farmersfuturedelight.common.world.modern.ModernLightAccess;
import xy177.farmersfuturedelight.core.FFDChunkLightingAccess;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public final class ModernChunkLighting {
    private static final ThreadLocal<Map<IBlockState, Boolean>> WATERLOGGED_STATES = ThreadLocal.withInitial(IdentityHashMap::new);

    private ModernChunkLighting() {
    }

    public static void checkInitial(Chunk chunk) {
        try (ModernLightAccess access = ModernLightAccess.open(chunk);){
            ((FFDChunkLightingAccess)chunk).ffd$checkLight();
        }
    }

    public static boolean checkColumn(Chunk chunk, int x, int z) {
        if (ModernLightAccess.isOpenFor(chunk.func_177412_p())) {
            return ModernChunkLighting.checkColumnLight(chunk, x, z);
        }
        try (ModernLightAccess access = ModernLightAccess.open(chunk);){
            boolean bl = ModernChunkLighting.checkColumnLight(chunk, x, z);
            return bl;
        }
    }

    private static boolean checkColumnLight(Chunk chunk, int x, int z) {
        ExtendedBlockStorage section;
        IBlockState state;
        int y;
        World world = chunk.func_177412_p();
        int minimumY = FFDHeightHooks.minY(world);
        int seaLevel = world.func_181545_F();
        int topY = FFDHeightHooks.getTopFilledSegment(chunk) + 15;
        int localX = x & 0xF;
        int localZ = z & 0xF;
        boolean hasSkyLight = world.field_73011_w.func_191066_m();
        boolean waterloggingEnabled = FFDConfig.isWaterloggingEnabled();
        boolean foundOpaque = false;
        boolean foundFullOpaqueBelowSea = false;
        int sectionY = Integer.MIN_VALUE;
        int sectionIndex = -1;
        ExtendedBlockStorage[] storage = chunk.func_76587_i();
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos((chunk.field_76635_g << 4) + x, minimumY, (chunk.field_76647_h << 4) + z);
        for (y = topY; y > seaLevel || y > minimumY && !foundFullOpaqueBelowSea; --y) {
            int opacity;
            cursor.func_185336_p(y);
            if (sectionY != y >> 4) {
                sectionY = y >> 4;
                sectionIndex = FFDHeightHooks.storageIndex(y, world);
            }
            if ((opacity = (state = (section = sectionIndex < 0 || sectionIndex >= storage.length ? Chunk.field_186036_a : storage[sectionIndex]) == Chunk.field_186036_a ? Blocks.field_150350_a.func_176223_P() : section.func_177485_a(localX, y & 0xF, localZ)).getLightOpacity((IBlockAccess)world, (BlockPos)cursor)) == 255 && y < seaLevel) {
                foundFullOpaqueBelowSea = true;
            }
            if (!foundOpaque && opacity > 0) {
                foundOpaque = true;
                continue;
            }
            if (!foundOpaque || opacity != 0 && state.func_185904_a() != Material.field_151586_h && !ModernChunkLighting.hasStoredLight(chunk, section, (BlockPos)cursor, localX, y & 0xF, localZ, hasSkyLight) && !ModernChunkLighting.isWaterlogged(state, waterloggingEnabled) || world.func_175664_x((BlockPos)cursor)) continue;
            return false;
        }
        for (y = cursor.func_177956_o(); y > minimumY; --y) {
            cursor.func_185336_p(y);
            if (sectionY != y >> 4) {
                sectionY = y >> 4;
                sectionIndex = FFDHeightHooks.storageIndex(y, world);
            }
            section = sectionIndex < 0 || sectionIndex >= storage.length ? Chunk.field_186036_a : storage[sectionIndex];
            IBlockState iBlockState = state = section == Chunk.field_186036_a ? Blocks.field_150350_a.func_176223_P() : section.func_177485_a(localX, y & 0xF, localZ);
            if (state.getLightValue((IBlockAccess)world, (BlockPos)cursor) <= 0 && state.func_185904_a() != Material.field_151586_h && !ModernChunkLighting.hasStoredLight(chunk, section, (BlockPos)cursor, localX, y & 0xF, localZ, hasSkyLight) && !ModernChunkLighting.isWaterlogged(state, waterloggingEnabled) || world.func_175664_x((BlockPos)cursor)) continue;
            return false;
        }
        return true;
    }

    public static void clearCache() {
        WATERLOGGED_STATES.remove();
    }

    static boolean isWaterlogged(IBlockState state, boolean enabled) {
        if (!enabled) {
            return false;
        }
        if (state.getClass() != BlockStateContainer.StateImplementation.class || state.func_177230_c() instanceof IWaterloggableBlock || WaterloggedPlantFluid.hasRegisteredAdapters()) {
            return WaterloggedBlockApi.isWaterlogged(state);
        }
        Map<IBlockState, Boolean> cache = WATERLOGGED_STATES.get();
        Boolean result = cache.get(state);
        if (result == null) {
            result = WaterloggedBlockApi.isWaterlogged(state);
            if (cache.size() >= 4096) {
                cache.clear();
            }
            cache.put(state, result);
        }
        return result;
    }

    private static boolean hasStoredLight(Chunk chunk, ExtendedBlockStorage section, BlockPos cursor, int x, int y, int z, boolean hasSkyLight) {
        if (section == Chunk.field_186036_a) {
            return hasSkyLight && chunk.func_177444_d(cursor);
        }
        return section.func_76674_d(x, y, z) > 0 || hasSkyLight && section.func_76671_l() != null && section.func_76670_c(x, y, z) > 0;
    }
}

