/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldType
 *  net.minecraft.world.chunk.Chunk
 */
package xy177.farmersfuturedelight.common.worldgen;

import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldType;
import net.minecraft.world.chunk.Chunk;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.worldgen.WorldGenAmethystGeodes;

public final class WorldGenLegacyAmethystGeodes {
    private long seed;
    private WorldGenAmethystGeodes geodes;

    public void generate(final World world, final int chunkX, final int chunkZ) {
        if (!WorldGenLegacyAmethystGeodes.isNaturalWorld(world.func_175624_G()) || !FFDItems.isAmethystEnabled()) {
            return;
        }
        if (this.geodes == null || this.seed != world.func_72905_C()) {
            this.seed = world.func_72905_C();
            this.geodes = new WorldGenAmethystGeodes(this.seed);
        }
        final Chunk chunk = world.func_72964_e(chunkX, chunkZ);
        this.geodes.generateChunk(chunkX, chunkZ, new WorldGenAmethystGeodes.Access(){
            private final int[] surfaceHeights = new int[256];

            @Override
            public IBlockState getState(BlockPos pos) {
                if (!this.isTargetChunk(pos)) {
                    return Blocks.field_150348_b.func_176223_P();
                }
                int localX = pos.func_177958_n() & 0xF;
                int localZ = pos.func_177952_p() & 0xF;
                int y = pos.func_177956_o();
                if (y < 16 || y >= 256) {
                    return Blocks.field_150357_h.func_176223_P();
                }
                int column = localX << 4 | localZ;
                if (this.surfaceHeights[column] == 0) {
                    for (int surfaceY = 255; surfaceY > 0; --surfaceY) {
                        if (!chunk.func_177435_g(new BlockPos(pos.func_177958_n(), surfaceY, pos.func_177952_p())).func_185904_a().func_76220_a()) continue;
                        this.surfaceHeights[column] = surfaceY;
                        break;
                    }
                }
                if (y > this.surfaceHeights[column] - 5) {
                    return Blocks.field_150357_h.func_176223_P();
                }
                IBlockState state = chunk.func_177435_g(pos);
                return state.func_185904_a().func_76220_a() ? state : Blocks.field_150357_h.func_176223_P();
            }

            @Override
            public boolean isTargetChunk(BlockPos pos) {
                return pos.func_177958_n() >> 4 == chunkX && pos.func_177952_p() >> 4 == chunkZ;
            }

            @Override
            public void setState(BlockPos pos, IBlockState state) {
                world.func_180501_a(pos, state, 18);
            }

            @Override
            public void markFluidUpdate(BlockPos pos) {
            }
        }, FFDConfig.amethystGeodeLegacyMinY, FFDConfig.amethystGeodeLegacyMaxY, false);
    }

    private static boolean isNaturalWorld(WorldType type) {
        return type == WorldType.field_77137_b || type == WorldType.field_77136_e || type == WorldType.field_77135_d || type == WorldType.field_151360_e || type == WorldType.field_180271_f;
    }
}

