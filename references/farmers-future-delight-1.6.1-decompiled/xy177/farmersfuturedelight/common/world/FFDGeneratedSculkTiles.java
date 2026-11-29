/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 *  net.minecraft.world.World
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraft.world.chunk.Chunk$EnumCreateEntityType
 *  net.minecraft.world.chunk.storage.ExtendedBlockStorage
 *  net.minecraftforge.event.world.ChunkEvent$Load
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package xy177.farmersfuturedelight.common.world;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraftforge.event.world.ChunkEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.world.deep.DeepCaves;
import xy177.farmersfuturedelight.common.world.modern.ModernSectionContents;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDGeneratedSculkTiles {
    private FFDGeneratedSculkTiles() {
    }

    @SubscribeEvent
    public static void onChunkLoad(ChunkEvent.Load event) {
        World world = event.getWorld();
        if (world.field_72995_K || (world.field_73011_w.getDimension() != 0 || !FFDHeightHooks.isExtended(world)) && !DeepCaves.isDeepCaves(world)) {
            return;
        }
        Chunk chunk = event.getChunk();
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        boolean repaired = false;
        for (ExtendedBlockStorage section : chunk.func_76587_i()) {
            if (section == null || section.func_76663_a() || !ModernSectionContents.mayContain(section, FFDGeneratedSculkTiles::hasSculkTile)) continue;
            for (int localY = 0; localY < 16; ++localY) {
                for (int localZ = 0; localZ < 16; ++localZ) {
                    for (int localX = 0; localX < 16; ++localX) {
                        TileEntity tile;
                        IBlockState state = section.func_177485_a(localX, localY, localZ);
                        if (!FFDGeneratedSculkTiles.hasSculkTile(state)) continue;
                        pos.func_181079_c((chunk.field_76635_g << 4) + localX, section.func_76662_d() + localY, (chunk.field_76647_h << 4) + localZ);
                        if (chunk.func_177424_a((BlockPos)pos, Chunk.EnumCreateEntityType.CHECK) != null || (tile = state.func_177230_c().createTileEntity(world, state)) == null) continue;
                        tile.func_174878_a(pos.func_185334_h());
                        chunk.func_150813_a(tile);
                        repaired = true;
                    }
                }
            }
        }
        if (repaired) {
            chunk.func_76630_e();
        }
    }

    private static boolean hasSculkTile(IBlockState state) {
        Block block = state.func_177230_c();
        return block == FFDBlocks.SCULK_SENSOR || block == FFDBlocks.SCULK_SHRIEKER || block == FFDBlocks.SCULK_CATALYST;
    }
}

