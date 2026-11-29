/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.server.management.PlayerChunkMapEntry
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.ChunkPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraft.world.gen.ChunkProviderServer
 *  net.minecraftforge.event.world.WorldEvent$Unload
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  org.apache.logging.log4j.LogManager
 */
package xy177.farmersfuturedelight.common.world.modern;

import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.management.PlayerChunkMapEntry;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.gen.ChunkProviderServer;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.apache.logging.log4j.LogManager;
import xy177.farmersfuturedelight.common.world.modern.ModernChunkLighting;
import xy177.farmersfuturedelight.common.world.modern.ModernGenerationScheduler;
import xy177.farmersfuturedelight.common.world.modern.ModernStructurePreparation;
import xy177.farmersfuturedelight.common.world.nether.NetherGeneration;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class ModernGenerationLifecycle {
    private static final Map<World, ModernGenerationScheduler> SCHEDULERS = new IdentityHashMap<World, ModernGenerationScheduler>();

    private ModernGenerationLifecycle() {
    }

    public static void attach(World world, ModernGenerationScheduler scheduler) {
        ModernGenerationScheduler previous = SCHEDULERS.put(world, scheduler);
        if (previous != null && previous != scheduler) {
            previous.close();
        }
    }

    public static boolean isActive(World world) {
        return !world.field_72995_K && SCHEDULERS.containsKey(world);
    }

    static ModernGenerationScheduler schedulerFor(WorldServer world) {
        return SCHEDULERS.get(world);
    }

    public static void beginPlayerTick(WorldServer world, List<PlayerChunkMapEntry> missing, List<PlayerChunkMapEntry> sending) {
        ModernGenerationScheduler scheduler = SCHEDULERS.get(world);
        if (scheduler == null) {
            NetherGeneration.beginPlayerTick((World)world);
            return;
        }
        scheduler.beginPlayerTick();
        Comparator<PlayerChunkMapEntry> closest = Comparator.comparingLong(entry -> ModernGenerationLifecycle.nearestPlayerRing(world, entry.func_187264_a())).thenComparingDouble(PlayerChunkMapEntry::func_187270_g);
        missing.sort(closest);
        sending.sort(closest);
    }

    private static long nearestPlayerRing(WorldServer world, ChunkPos position) {
        long nearest = Long.MAX_VALUE;
        for (EntityPlayer player : world.field_73010_i) {
            int playerX = MathHelper.func_76128_c((double)player.field_70165_t) >> 4;
            int playerZ = MathHelper.func_76128_c((double)player.field_70161_v) >> 4;
            nearest = Math.min(nearest, Math.max(Math.abs((long)position.field_77276_a - (long)playerX), Math.abs((long)position.field_77275_b - (long)playerZ)));
        }
        return nearest;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static Chunk providePlayerChunk(ChunkProviderServer provider, int chunkX, int chunkZ) {
        ModernGenerationScheduler scheduler = SCHEDULERS.get(provider.field_73251_h);
        if (scheduler == null) {
            return NetherGeneration.canPreparePlayerChunk((World)provider.field_73251_h) ? provider.func_186025_d(chunkX, chunkZ) : provider.func_186026_b(chunkX, chunkZ);
        }
        Chunk loaded = provider.func_186026_b(chunkX, chunkZ);
        if (loaded != null) {
            return loaded;
        }
        if (!scheduler.canPreparePlayerChunk()) {
            return null;
        }
        if (!provider.func_191062_e(chunkX, chunkZ) && !scheduler.requestReady(chunkX, chunkZ)) {
            return null;
        }
        scheduler.beginExplicitGeneration();
        try {
            Chunk chunk = provider.func_186025_d(chunkX, chunkZ);
            return chunk;
        }
        finally {
            scheduler.endExplicitGeneration();
        }
    }

    public static boolean deferFluidTick(World world, BlockPos pos, Block block) {
        if (!SCHEDULERS.containsKey(world) || world.func_175707_a(pos.func_177982_a(-1, 0, -1), pos.func_177982_a(1, 0, 1))) {
            return false;
        }
        world.func_175684_a(pos, block, Math.max(1, block.func_149738_a(world)));
        return true;
    }

    public static Chunk cachedChunk(World world, int chunkX, int chunkZ) {
        return ModernGenerationLifecycle.isActive(world) ? ((WorldServer)world).func_72863_F().func_186026_b(chunkX, chunkZ) : world.func_72964_e(chunkX, chunkZ);
    }

    public static void requestChunk(WorldServer world, int chunkX, int chunkZ) {
        ModernGenerationScheduler scheduler = SCHEDULERS.get(world);
        if (scheduler != null && !world.func_72863_F().func_191062_e(chunkX, chunkZ)) {
            scheduler.requestReady(chunkX, chunkZ);
        }
    }

    @SubscribeEvent
    public static void unload(WorldEvent.Unload event) {
        ModernGenerationScheduler scheduler = SCHEDULERS.remove(event.getWorld());
        if (scheduler == null) {
            return;
        }
        try {
            LogManager.getLogger((String)"FFD Modern Worldgen").info("World generation statistics: {}", scheduler.statistics());
        }
        finally {
            scheduler.close();
            ModernStructurePreparation.close(event.getWorld());
            ModernChunkLighting.clearCache();
        }
    }
}

