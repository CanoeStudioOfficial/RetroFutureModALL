package com.canoestudio.retrofuturethewildupdate.common.world;

import com.canoestudio.retrofuturecore.common.world.modern.ModernSectionContents;
import com.canoestudio.retrofuturethewildupdate.Tags;
import com.canoestudio.retrofuturethewildupdate.WildBlocks;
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

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class WildGeneratedSculkTiles {
    private WildGeneratedSculkTiles() {
    }

    @SubscribeEvent
    public static void onChunkLoad(ChunkEvent.Load event) {
        World world = event.getWorld();
        if (world.isRemote) {
            return;
        }
        Chunk chunk = event.getChunk();
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        boolean repaired = false;
        for (ExtendedBlockStorage section : chunk.getBlockStorageArray()) {
            if (section == null || section.isEmpty()
                    || !ModernSectionContents.mayContain(
                            section, WildGeneratedSculkTiles::hasSculkTile)) {
                continue;
            }
            for (int localY = 0; localY < 16; localY++) {
                for (int localZ = 0; localZ < 16; localZ++) {
                    for (int localX = 0; localX < 16; localX++) {
                        IBlockState state =
                                section.get(localX, localY, localZ);
                        if (!hasSculkTile(state)) {
                            continue;
                        }
                        pos.setPos((chunk.x << 4) + localX,
                                section.getYLocation() + localY,
                                (chunk.z << 4) + localZ);
                        if (chunk.getTileEntity(pos,
                                Chunk.EnumCreateEntityType.CHECK) != null) {
                            continue;
                        }
                        TileEntity tile = state.getBlock().createTileEntity(
                                world, state);
                        if (tile == null) {
                            continue;
                        }
                        tile.setPos(pos.toImmutable());
                        chunk.addTileEntity(tile);
                        repaired = true;
                    }
                }
            }
        }
        if (repaired) {
            chunk.markDirty();
        }
    }

    private static boolean hasSculkTile(IBlockState state) {
        Block block = state.getBlock();
        return block == WildBlocks.SCULK_SENSOR
                || block == WildBlocks.SCULK_SHRIEKER
                || block == WildBlocks.SCULK_CATALYST;
    }
}
