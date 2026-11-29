package com.canoestudio.retrofuturethewildupdate.common.worldgen;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

import com.canoestudio.retrofuturecore.api.WaterloggedBlockApi;
import com.canoestudio.retrofuturecore.core.RFCHeightHooks;
import com.canoestudio.retrofuturecore.common.world.modern.ModernSectionContents;
import com.canoestudio.retrofuturethewildupdate.Tags;
import com.canoestudio.retrofuturethewildupdate.block.WildSculkVeinBlock;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraftforge.event.world.ChunkEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class WildSculkVeinSupport {
    private static final int SYNC_WITHOUT_NEIGHBOR_UPDATES = 18;
    private static final BlockPos LOWEST_SIGNED_POSITION =
            new BlockPos(0, -64, 0);
    private static final Map<World, Set<ChunkPos>> DEFERRED =
            new WeakHashMap<>();

    private WildSculkVeinSupport() {
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onChunkLoad(ChunkEvent.Load event) {
        World world = event.getWorld();
        if (world.isRemote || !RFCHeightHooks.isExtended(world)) {
            return;
        }
        if (RFCHeightHooks.isOutsideBuildHeight(world,
                LOWEST_SIGNED_POSITION)) {
            DEFERRED.computeIfAbsent(world, ignored -> new HashSet<>())
                    .add(new ChunkPos(event.getChunk().x,
                            event.getChunk().z));
            return;
        }
        validateNeighbors(world, event.getChunk());
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onWorldTick(TickEvent.WorldTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.world.isRemote) {
            return;
        }
        Set<ChunkPos> pending = DEFERRED.remove(event.world);
        if (pending == null) {
            return;
        }
        for (ChunkPos position : pending) {
            Chunk chunk = event.world.getChunkProvider().getLoadedChunk(
                    position.x, position.z);
            if (chunk != null) {
                validateNeighbors(event.world, chunk);
            }
        }
    }

    @SubscribeEvent
    public static void onWorldUnload(WorldEvent.Unload event) {
        if (!event.getWorld().isRemote) {
            DEFERRED.remove(event.getWorld());
        }
    }

    private static void validateNeighbors(World world, Chunk chunk) {
        for (EnumFacing face : EnumFacing.Plane.HORIZONTAL) {
            Chunk neighbor = world.getChunkProvider().getLoadedChunk(
                    chunk.x + face.getXOffset(),
                    chunk.z + face.getZOffset());
            if (neighbor == null) {
                continue;
            }
            validateEdge(chunk, face);
            validateEdge(neighbor, face.getOpposite());
        }
    }

    private static void validateEdge(Chunk chunk, EnumFacing face) {
        World world = chunk.getWorld();
        int boundary = face.getAxisDirection()
                == EnumFacing.AxisDirection.POSITIVE ? 15 : 0;
        boolean xBoundary = face.getAxis() == EnumFacing.Axis.X;
        int faceBit = WildSculkVeinBlock.bit(face);
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        for (ExtendedBlockStorage section : chunk.getBlockStorageArray()) {
            if (section == null || section.isEmpty()
                    || !ModernSectionContents.mayContain(section,
                            state -> (WildSculkVeinBlock.mask(state)
                                    & faceBit) != 0)) {
                continue;
            }
            for (int offset = 0; offset < 16; offset++) {
                int localX = xBoundary ? boundary : offset;
                int localZ = xBoundary ? offset : boundary;
                for (int localY = 0; localY < 16; localY++) {
                    IBlockState state =
                            section.get(localX, localY, localZ);
                    int mask = WildSculkVeinBlock.mask(state);
                    if ((mask & faceBit) == 0) {
                        continue;
                    }
                    pos.setPos((chunk.x << 4) + localX,
                            section.getYLocation() + localY,
                            (chunk.z << 4) + localZ);
                    if (WildSculkVeinBlock.hasSupport(world, pos, face)) {
                        continue;
                    }
                    int valid = mask & ~faceBit;
                    BlockPos updatePos = pos.toImmutable();
                    if (valid == 0) {
                        WaterloggedBlockApi.restoreFluid(world, updatePos,
                                state, SYNC_WITHOUT_NEIGHBOR_UPDATES);
                    } else {
                        world.setBlockState(updatePos,
                                WildSculkVeinBlock.stateFor(valid,
                                        WaterloggedBlockApi.isWaterlogged(
                                                world, updatePos)),
                                SYNC_WITHOUT_NEIGHBOR_UPDATES);
                    }
                }
            }
        }
    }
}
