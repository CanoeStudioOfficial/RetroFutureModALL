/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockDynamicLiquid
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraftforge.event.world.ChunkEvent$Load
 *  net.minecraftforge.event.world.ChunkEvent$Unload
 *  net.minecraftforge.event.world.WorldEvent$Unload
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.common.gameevent.TickEvent$WorldTickEvent
 */
package xy177.farmersfuturedelight.common.world;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDynamicLiquid;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.event.world.ChunkEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDWorldgenFluidUpdates {
    private static final int CHUNKS_PER_TICK = 8;
    private static final Map<World, LinkedHashSet<Long>> PENDING = new WeakHashMap<World, LinkedHashSet<Long>>();

    private FFDWorldgenFluidUpdates() {
    }

    public static void queue(World world, BlockPos pos) {
        FFDWorldgenFluidUpdates.queueChunk(world, pos.func_177958_n() >> 4, pos.func_177952_p() >> 4);
    }

    private static synchronized void queueChunk(World world, int x, int z) {
        if (world.field_72995_K || !FFDHeightHooks.isExtended(world)) {
            return;
        }
        PENDING.computeIfAbsent(world, ignored -> new LinkedHashSet()).add((long)z << 32 | (long)x & 0xFFFFFFFFL);
    }

    @SubscribeEvent
    public static void onChunkLoad(ChunkEvent.Load event) {
        World world = event.getWorld();
        if (world.field_72995_K || !FFDHeightHooks.isExtended(world)) {
            return;
        }
        Chunk chunk = event.getChunk();
        for (int x = chunk.field_76635_g - 1; x <= chunk.field_76635_g + 1; ++x) {
            for (int z = chunk.field_76647_h - 1; z <= chunk.field_76647_h + 1; ++z) {
                if ((x != chunk.field_76635_g || z != chunk.field_76647_h) && world.func_72863_F().func_186026_b(x, z) == null) continue;
                FFDWorldgenFluidUpdates.queueChunk(world, x, z);
            }
        }
    }

    @SubscribeEvent
    public static synchronized void onChunkUnload(ChunkEvent.Unload event) {
        LinkedHashSet<Long> pending = PENDING.get(event.getWorld());
        if (pending != null) {
            Chunk chunk = event.getChunk();
            pending.remove((long)chunk.field_76647_h << 32 | (long)chunk.field_76635_g & 0xFFFFFFFFL);
            if (pending.isEmpty()) {
                PENDING.remove(event.getWorld());
            }
        }
    }

    @SubscribeEvent
    public static synchronized void onWorldUnload(WorldEvent.Unload event) {
        PENDING.remove(event.getWorld());
    }

    @SubscribeEvent
    public static void onWorldTick(TickEvent.WorldTickEvent event) {
        World world = event.world;
        if (event.phase != TickEvent.Phase.END || world.field_72995_K || !FFDHeightHooks.isExtended(world) || FFDHeightHooks.minY(world) >= 0) {
            return;
        }
        for (int i = 0; i < 8; ++i) {
            Long key = FFDWorldgenFluidUpdates.poll(world);
            if (key == null) {
                return;
            }
            Chunk chunk = world.func_72863_F().func_186026_b((int)key.longValue(), (int)(key >> 32));
            if (chunk == null) continue;
            FFDWorldgenFluidUpdates.resume(chunk);
        }
    }

    private static synchronized Long poll(World world) {
        LinkedHashSet<Long> pending = PENDING.get(world);
        if (pending == null || pending.isEmpty()) {
            return null;
        }
        Iterator iterator = pending.iterator();
        Long key = (Long)iterator.next();
        iterator.remove();
        if (pending.isEmpty()) {
            PENDING.remove(world);
        }
        return key;
    }

    private static void resume(Chunk chunk) {
        World world = chunk.func_177412_p();
        for (int x = 0; x < 16; ++x) {
            for (int z = 0; z < 16; ++z) {
                BlockDynamicLiquid flowing;
                IBlockState below;
                boolean lava;
                BlockPos pos = new BlockPos((chunk.field_76635_g << 4) + x, 0, (chunk.field_76647_h << 4) + z);
                IBlockState state = chunk.func_177435_g(pos);
                Block block = state.func_177230_c();
                boolean water = block == Blocks.field_150355_j || block == Blocks.field_150358_i;
                boolean bl = lava = block == Blocks.field_150353_l || block == Blocks.field_150356_k;
                if (!water && !lava || (Integer)state.func_177229_b((IProperty)BlockLiquid.field_176367_b) < 8 || !world.func_175697_a(pos, 4) || (below = chunk.func_177435_g(pos.func_177977_b())).func_185904_a().func_76230_c() || below.func_185904_a() == state.func_185904_a()) continue;
                BlockDynamicLiquid blockDynamicLiquid = flowing = water ? Blocks.field_150358_i : Blocks.field_150356_k;
                if (block != flowing) {
                    world.func_180501_a(pos, flowing.func_176223_P().func_177226_a((IProperty)BlockLiquid.field_176367_b, state.func_177229_b((IProperty)BlockLiquid.field_176367_b)), 2);
                }
                world.func_175684_a(pos, (Block)flowing, flowing.func_149738_a(world));
            }
        }
    }
}

