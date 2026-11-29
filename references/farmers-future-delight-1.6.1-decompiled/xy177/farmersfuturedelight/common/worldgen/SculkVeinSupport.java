/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Axis
 *  net.minecraft.util.EnumFacing$AxisDirection
 *  net.minecraft.util.EnumFacing$Plane
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 *  net.minecraft.util.math.ChunkPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraft.world.chunk.storage.ExtendedBlockStorage
 *  net.minecraftforge.event.world.ChunkEvent$Load
 *  net.minecraftforge.event.world.WorldEvent$Unload
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.common.gameevent.TickEvent$WorldTickEvent
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraftforge.event.world.ChunkEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.block.BlockSculkVein;
import xy177.farmersfuturedelight.common.world.deep.DeepCaves;
import xy177.farmersfuturedelight.common.world.modern.ModernSectionContents;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class SculkVeinSupport {
    private static final int SYNC_WITHOUT_NEIGHBOR_UPDATES = 18;
    private static final BlockPos LOWEST_SIGNED_POSITION = new BlockPos(0, -64, 0);
    private static final Map<World, Set<ChunkPos>> DEFERRED = new WeakHashMap<World, Set<ChunkPos>>();

    private SculkVeinSupport() {
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onChunkLoad(ChunkEvent.Load event) {
        World world = event.getWorld();
        if (world.field_72995_K || !FFDHeightHooks.isExtended(world) && !DeepCaves.isDeepCaves(world)) {
            return;
        }
        Chunk chunk = event.getChunk();
        if (FFDHeightHooks.isExtended(world) && FFDHeightHooks.isOutsideBuildHeight(world, LOWEST_SIGNED_POSITION)) {
            DEFERRED.computeIfAbsent(world, ignored -> new HashSet()).add(new ChunkPos(chunk.field_76635_g, chunk.field_76647_h));
            return;
        }
        SculkVeinSupport.validateNeighbors(world, chunk);
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onWorldTick(TickEvent.WorldTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.world.field_72995_K) {
            return;
        }
        Set<ChunkPos> pending = DEFERRED.remove(event.world);
        if (pending == null) {
            return;
        }
        for (ChunkPos position : pending) {
            Chunk chunk = event.world.func_72863_F().func_186026_b(position.field_77276_a, position.field_77275_b);
            if (chunk == null) continue;
            SculkVeinSupport.validateNeighbors(event.world, chunk);
        }
    }

    @SubscribeEvent
    public static void onWorldUnload(WorldEvent.Unload event) {
        if (!event.getWorld().field_72995_K) {
            DEFERRED.remove(event.getWorld());
        }
    }

    private static void validateNeighbors(World world, Chunk chunk) {
        for (EnumFacing face : EnumFacing.Plane.HORIZONTAL) {
            Chunk neighbor = world.func_72863_F().func_186026_b(chunk.field_76635_g + face.func_82601_c(), chunk.field_76647_h + face.func_82599_e());
            if (neighbor == null) continue;
            SculkVeinSupport.validateEdge(chunk, face);
            SculkVeinSupport.validateEdge(neighbor, face.func_176734_d());
        }
    }

    private static void validateEdge(Chunk chunk, EnumFacing face) {
        World world = chunk.func_177412_p();
        int boundary = face.func_176743_c() == EnumFacing.AxisDirection.POSITIVE ? 15 : 0;
        boolean xBoundary = face.func_176740_k() == EnumFacing.Axis.X;
        int faceBit = BlockSculkVein.bit(face);
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        for (ExtendedBlockStorage section : chunk.func_76587_i()) {
            if (section == null || section.func_76663_a() || !ModernSectionContents.mayContain(section, state -> (BlockSculkVein.mask(state) & faceBit) != 0)) continue;
            for (int offset = 0; offset < 16; ++offset) {
                int localX = xBoundary ? boundary : offset;
                int localZ = xBoundary ? offset : boundary;
                for (int localY = 0; localY < 16; ++localY) {
                    IBlockState state2 = section.func_177485_a(localX, localY, localZ);
                    int mask = BlockSculkVein.mask(state2);
                    if ((mask & faceBit) == 0) continue;
                    pos.func_181079_c((chunk.field_76635_g << 4) + localX, section.func_76662_d() + localY, (chunk.field_76647_h << 4) + localZ);
                    if (BlockSculkVein.hasSupport((IBlockAccess)world, (BlockPos)pos, face)) continue;
                    int valid = mask & ~faceBit;
                    BlockPos updatePos = pos.func_185334_h();
                    if (valid == 0) {
                        WaterloggedBlockApi.restoreFluid(world, updatePos, state2, 18);
                        continue;
                    }
                    world.func_180501_a(updatePos, BlockSculkVein.stateFor(valid, WaterloggedBlockApi.isWaterlogged((IBlockAccess)world, updatePos)), 18);
                }
            }
        }
    }
}

