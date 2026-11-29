/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 *  net.minecraft.world.World
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraft.world.chunk.storage.ExtendedBlockStorage
 *  net.minecraftforge.event.terraingen.PopulateChunkEvent$Post
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package xy177.farmersfuturedelight.common.worldgen;

import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraftforge.event.terraingen.PopulateChunkEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xy177.farmersfuturedelight.common.block.BlockGlowLichen;
import xy177.farmersfuturedelight.common.world.modern.ModernGenerationLifecycle;
import xy177.farmersfuturedelight.common.world.modern.ModernSectionContents;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class GlowLichenSupport {
    private GlowLichenSupport() {
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void afterPopulate(PopulateChunkEvent.Post event) {
        if (!FFDHeightHooks.isExtended(event.getWorld())) {
            GlowLichenSupport.validatePopulatedRegion(event.getWorld(), event.getChunkX(), event.getChunkZ());
        }
    }

    public static void validatePopulatedRegion(World world, int chunkX, int chunkZ) {
        if (world.field_72995_K || world.field_73011_w.getDimension() != 0) {
            return;
        }
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        for (int cx = chunkX; cx <= chunkX + 1; ++cx) {
            for (int cz = chunkZ; cz <= chunkZ + 1; ++cz) {
                Chunk chunk = world.func_72863_F().func_186026_b(cx, cz);
                if (chunk == null) continue;
                for (ExtendedBlockStorage section : chunk.func_76587_i()) {
                    if (section == Chunk.field_186036_a || section.func_76663_a() || ModernGenerationLifecycle.isActive(world) && !ModernSectionContents.mayContain(section, BlockGlowLichen::isGlowLichen)) continue;
                    for (int x = 0; x < 16; ++x) {
                        for (int z = 0; z < 16; ++z) {
                            for (int y = 0; y < 16; ++y) {
                                IBlockState state = section.func_177485_a(x, y, z);
                                if (!BlockGlowLichen.isGlowLichen(state)) continue;
                                pos.func_181079_c((cx << 4) + x, section.func_76662_d() + y, (cz << 4) + z);
                                BlockGlowLichen.refreshSupport(world, (BlockPos)pos);
                            }
                        }
                    }
                }
            }
        }
    }
}

