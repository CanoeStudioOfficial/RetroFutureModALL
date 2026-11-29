/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.ChunkPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraftforge.event.world.WorldEvent$Unload
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.common.gameevent.TickEvent$WorldTickEvent
 *  org.apache.logging.log4j.LogManager
 */
package xy177.farmersfuturedelight.common.world.modern;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import org.apache.logging.log4j.LogManager;
import xy177.farmersfuturedelight.common.world.modern.ModernGenerationLifecycle;
import xy177.farmersfuturedelight.common.world.modern.ModernGenerationScheduler;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class ModernSpawnPreparation {
    private static final int PREPARE_RADIUS = 3;
    private static final Map<World, SpawnRing> PENDING = new IdentityHashMap<World, SpawnRing>();

    private ModernSpawnPreparation() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static boolean prepare(MinecraftServer server) {
        ModernGenerationScheduler scheduler;
        WorldServer world = server.func_71218_a(0);
        ModernGenerationScheduler modernGenerationScheduler = scheduler = world == null ? null : ModernGenerationLifecycle.schedulerFor(world);
        if (scheduler == null) {
            return false;
        }
        BlockPos spawn = world.func_175694_M();
        int centerX = spawn.func_177958_n() >> 4;
        int centerZ = spawn.func_177952_p() >> 4;
        long started = System.nanoTime();
        int loaded = 0;
        ArrayList<ChunkPos> positions = new ArrayList<ChunkPos>();
        for (int radius = 0; radius <= 4 && server.func_71278_l(); ++radius) {
            for (int offsetX = -radius; offsetX <= radius && server.func_71278_l(); ++offsetX) {
                for (int offsetZ = -radius; offsetZ <= radius && server.func_71278_l(); ++offsetZ) {
                    if (Math.max(Math.abs(offsetX), Math.abs(offsetZ)) != radius) continue;
                    positions.add(new ChunkPos(centerX + offsetX, centerZ + offsetZ));
                }
            }
        }
        scheduler.beginExplicitGeneration();
        try {
            for (int index = 0; index < positions.size() && server.func_71278_l(); ++index) {
                for (int pending = index; pending < Math.min(positions.size(), index + 12); ++pending) {
                    ChunkPos requested = (ChunkPos)positions.get(pending);
                    ModernGenerationLifecycle.requestChunk(world, requested.field_77276_a, requested.field_77275_b);
                }
                ChunkPos position = (ChunkPos)positions.get(index);
                world.func_72863_F().func_186025_d(position.field_77276_a, position.field_77275_b);
                ++loaded;
            }
        }
        finally {
            scheduler.endExplicitGeneration();
        }
        int ready = 0;
        for (int offsetX = -3; offsetX <= 3 && server.func_71278_l(); ++offsetX) {
            for (int offsetZ = -3; offsetZ <= 3 && server.func_71278_l(); ++offsetZ) {
                Chunk chunk = world.func_72863_F().func_186025_d(centerX + offsetX, centerZ + offsetZ);
                if (!chunk.func_177423_u()) {
                    chunk.func_150809_p();
                }
                if (!chunk.func_177419_t() || !chunk.func_177423_u()) continue;
                ++ready;
            }
        }
        LogManager.getLogger((String)"FFD Modern Worldgen").info("Prepared {} complete initial spawn chunks with {} loaded chunks in {} ms", (Object)ready, (Object)loaded, (Object)((System.nanoTime() - started) / 1000000L));
        if (!server.func_71262_S()) {
            PENDING.put((World)world, new SpawnRing());
        }
        return true;
    }

    @SubscribeEvent
    public static void preparePlayerSpawn(TickEvent.WorldTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.world.field_73010_i.isEmpty()) {
            return;
        }
        if (!(event.world instanceof WorldServer)) {
            return;
        }
        WorldServer world = (WorldServer)event.world;
        SpawnRing ring = PENDING.get(world);
        if (ring == null) {
            return;
        }
        if (!ring.centeredOnPlayer) {
            EntityPlayer player = (EntityPlayer)world.field_73010_i.get(0);
            ring.centerOn(MathHelper.func_76128_c((double)player.field_70165_t) >> 4, MathHelper.func_76128_c((double)player.field_70161_v) >> 4);
        }
        if (!world.func_184164_w().func_152621_a(ring.centerX, ring.centerZ)) {
            PENDING.remove(world);
            return;
        }
        int queued = 0;
        for (ChunkPos position : ring.pending) {
            if (queued++ >= 12) break;
            ModernGenerationLifecycle.requestChunk(world, position.field_77276_a, position.field_77275_b);
        }
        while (!ring.pending.isEmpty()) {
            ChunkPos position = (ChunkPos)ring.pending.peek();
            Chunk chunk = ModernGenerationLifecycle.providePlayerChunk(world.func_72863_F(), position.field_77276_a, position.field_77275_b);
            if (chunk == null) break;
            ring.pending.remove();
        }
        if (ring.pending.isEmpty()) {
            PENDING.remove(world);
        }
    }

    @SubscribeEvent
    public static void unload(WorldEvent.Unload event) {
        PENDING.remove(event.getWorld());
    }

    private static final class SpawnRing {
        private final ArrayDeque<ChunkPos> pending = new ArrayDeque();
        private int centerX;
        private int centerZ;
        private boolean centeredOnPlayer;

        private SpawnRing() {
        }

        private void centerOn(int centerX, int centerZ) {
            this.centerX = centerX;
            this.centerZ = centerZ;
            this.centeredOnPlayer = true;
            int radius = 5;
            for (int offsetX = -radius; offsetX <= radius; ++offsetX) {
                for (int offsetZ = -radius; offsetZ <= radius; ++offsetZ) {
                    if (Math.max(Math.abs(offsetX), Math.abs(offsetZ)) != radius) continue;
                    this.pending.add(new ChunkPos(centerX + offsetX, centerZ + offsetZ));
                }
            }
        }
    }
}

