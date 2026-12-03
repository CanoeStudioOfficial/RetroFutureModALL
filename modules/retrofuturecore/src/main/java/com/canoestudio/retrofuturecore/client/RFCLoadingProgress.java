package com.canoestudio.retrofuturecore.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.I18n;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.common.util.Constants;
import net.minecraftforge.event.terraingen.ChunkGeneratorEvent;
import net.minecraftforge.event.terraingen.PopulateChunkEvent;
import net.minecraftforge.event.world.ChunkEvent;
import net.minecraftforge.event.world.ChunkWatchEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import org.lwjgl.opengl.GL11;

import com.canoestudio.retrofuturecore.RetroFutureCore;
import com.canoestudio.retrofuturecore.common.world.modern.ModernGenerationLifecycle;
import com.canoestudio.retrofuturecore.common.world.modern.ModernGenerationScheduler;
import com.canoestudio.retrofuturecore.common.world.modern.ModernSpawnPreparation;
import com.canoestudio.retrofuturecore.common.world.modern.RFCChunkLoadProgress;

@Mod.EventBusSubscriber(modid = RetroFutureCore.MODID, value = Side.CLIENT)
public final class RFCLoadingProgress {
    private static final int UNOBSERVED = 0xFF000000;
    private static final int LEGACY_SPAWN_RADIUS = 12;
    private static final int SERVER_PREPARATION_WEIGHT = 10;
    private static final int PLAYER_CHUNK_RADIUS = 3;
    private static final int PLAYER_CHUNK_COUNT = chunkCount(PLAYER_CHUNK_RADIUS);
    private static final long PROGRESS_INTERVAL_MILLIS = 50L;
    private static final int BAR_COLOR = 0xFF00FF00;
    private static final int[] STAGE_COLORS = {
            UNOBSERVED, 0xFF545454, 0xFF999999, 0xFF5F6191, 0xFF80B252,
            0xFF226622, 0xFF303572, 0xFF21C600, 0xFFCCCCCC, 0xFFFFFFFF
    };
    private static volatile RFCLoadingProgress active;

    private final boolean creatingWorld;
    private volatile RFCChunkLoadProgress chunks;
    private RFCChunkLoadProgress spawnChunks;
    private WorldServer world;
    private ModernGenerationScheduler scheduler;
    private boolean modernWorld;
    private volatile boolean legacyReload;
    private volatile int trackedDimension;
    private boolean closed;
    private volatile boolean serverReady;
    private boolean playerReady;
    private int receivedPlayerChunks;
    private boolean playerPositionKnown;
    private int playerChunkX;
    private int playerChunkZ;
    private boolean hasProgress;
    private float progressFrom;
    private float progressTo;
    private long progressUpdatedAt;

    private RFCLoadingProgress(boolean creatingWorld) {
        this.creatingWorld = creatingWorld;
    }

    static RFCLoadingProgress begin(boolean creatingWorld) {
        RFCLoadingProgress previous = active;
        if (previous != null) end(previous);
        active = new RFCLoadingProgress(creatingWorld);
        return active;
    }

    static void end(RFCLoadingProgress progress) {
        if (active == progress) active = null;
        progress.detach();
    }

    @SubscribeEvent
    public static void onWorldLoaded(WorldEvent.Load event) {
        RFCLoadingProgress progress = active;
        World world = event.getWorld();
        if (progress != null && world instanceof WorldServer
                && world.provider.getDimension() == 0
                && world.getMinecraftServer() instanceof IntegratedServer) {
            progress.attach((WorldServer) world);
        }
    }

    private synchronized void attach(WorldServer world) {
        if (closed) return;
        this.world = world;
        scheduler = ModernGenerationLifecycle.schedulerFor(world);
        modernWorld = scheduler != null;
        legacyReload = !creatingWorld && !modernWorld;
        if (legacyReload) {
            initializeSavedPlayerPosition(world);
            return;
        }
        BlockPos spawn = world.getSpawnPoint();
        spawnChunks = new RFCChunkLoadProgress(
                spawn.getX() >> 4, spawn.getZ() >> 4, creatingWorld);
        trackChunks(spawnChunks);
    }

    private void initializeSavedPlayerPosition(WorldServer world) {
        NBTTagCompound playerData = world.getWorldInfo().getPlayerNBTTagCompound();
        if (playerData == null) return;
        NBTTagList position =
                playerData.getTagList("Pos", Constants.NBT.TAG_DOUBLE);
        if (position.tagCount() < 3) return;
        trackedDimension = playerData.getInteger("Dimension");
        chunks = new RFCChunkLoadProgress(
                MathHelper.floor(position.getDoubleAt(0)) >> 4,
                MathHelper.floor(position.getDoubleAt(2)) >> 4, false);
    }

    private void trackChunks(RFCChunkLoadProgress tracking) {
        if (scheduler != null) scheduler.setLoadingProgress(tracking);
        chunks = tracking;
        refreshLoadedChunks(world);
    }

    private synchronized void trackPlayerArea(int chunkX, int chunkZ) {
        if (closed) return;
        trackChunks(new RFCChunkLoadProgress(chunkX, chunkZ, creatingWorld));
    }

    private synchronized void detach() {
        closed = true;
        if (scheduler != null) scheduler.setLoadingProgress(null);
        scheduler = null;
    }

    @SubscribeEvent
    public static void onChunkLoaded(ChunkEvent.Load event) {
        RFCLoadingProgress progress = active;
        if (progress == null) return;
        RFCChunkLoadProgress tracking = progress.chunks;
        World world = event.getWorld();
        if (tracking == null || !progress.tracksWorld(world)
                || !world.getMinecraftServer().isCallingFromMinecraftThread()) {
            return;
        }
        if (progress.legacyReload) {
            tracking.recordPlayerLoadedChunk(event.getChunk(), PLAYER_CHUNK_RADIUS);
        } else {
            tracking.recordLoadedChunk(event.getChunk());
        }
    }

    @SubscribeEvent
    public static void onReplaceBiomeBlocks(ChunkGeneratorEvent.ReplaceBiomeBlocks event) {
        advance(event.getWorld(), event.getX(), event.getZ(),
                RFCChunkLoadProgress.TERRAIN);
    }

    @SubscribeEvent
    public static void onPlayerChunkWatched(ChunkWatchEvent.Watch event) {
        RFCLoadingProgress progress = active;
        if (progress == null || !progress.legacyReload) return;
        RFCChunkLoadProgress tracking = progress.chunks;
        Chunk chunk = event.getChunkInstance();
        if (tracking == null || chunk == null
                || !progress.tracksWorld(chunk.getWorld())) {
            return;
        }
        if (!event.getPlayer().getName().equals(
                chunk.getWorld().getMinecraftServer().getServerOwner())) {
            return;
        }
        tracking.recordPlayerChunkSent(
                chunk.x, chunk.z, PLAYER_CHUNK_RADIUS);
    }

    @SubscribeEvent
    public static void onChunkPopulated(PopulateChunkEvent.Post event) {
        advance(event.getWorld(), event.getChunkX(), event.getChunkZ(),
                RFCChunkLoadProgress.FEATURES);
    }

    private static void advance(World world, int chunkX, int chunkZ, int stage) {
        RFCLoadingProgress progress = active;
        if (progress == null) return;
        RFCChunkLoadProgress tracking = progress.chunks;
        if (tracking == null || !progress.tracksWorld(world)) return;
        if (progress.legacyReload) {
            if (stage == RFCChunkLoadProgress.TERRAIN) {
                tracking.recordPlayerTerrain(
                        chunkX, chunkZ, PLAYER_CHUNK_RADIUS);
                return;
            }
            tracking.recordPlayerFeatures(
                    chunkX, chunkZ, PLAYER_CHUNK_RADIUS);
            return;
        }
        int index = tracking.index(chunkX, chunkZ);
        if (index >= 0) tracking.advance(index, stage);
    }

    private boolean tracksWorld(World candidate) {
        if (!legacyReload) return world == candidate;
        return serverReady && candidate instanceof WorldServer
                && candidate.getMinecraftServer() == world.getMinecraftServer()
                && candidate.provider.getDimension() == trackedDimension;
    }

    @SubscribeEvent
    public static void onWorldTick(TickEvent.WorldTickEvent event) {
        RFCLoadingProgress progress = active;
        if (progress != null && event.phase == TickEvent.Phase.END
                && (event.world.getTotalWorldTime() & 3L) == 0L) {
            progress.refreshLoadedChunks(event.world);
        }
    }

    private void refreshLoadedChunks(World candidate) {
        RFCChunkLoadProgress tracking = chunks;
        if (legacyReload || tracking == null || world != candidate) return;
        for (Chunk chunk : world.getChunkProvider().getLoadedChunks()) {
            tracking.recordLoadedChunk(chunk);
        }
    }

    void serverReady(IntegratedServer server) {
        if (serverReady) return;
        serverReady = true;
        if (legacyReload) return;
        server.addScheduledTask(() -> {
            if (active == this) refreshLoadedChunks(server.getWorld(0));
        });
    }

    void playerReady(long now) {
        progressFrom = displayedProgress(now);
        progressTo = 1.0F;
        progressUpdatedAt = now;
        hasProgress = true;
        playerReady = true;
    }

    void updatePlayerChunks(Minecraft client) {
        if (client.world == null || client.player == null) return;
        if (!playerPositionKnown) {
            BlockPos position = client.player.getPosition();
            playerChunkX = position.getX() >> 4;
            playerChunkZ = position.getZ() >> 4;
            playerPositionKnown = true;
            RFCChunkLoadProgress tracking = chunks;
            if (legacyReload) {
                int dimension = client.world.provider.getDimension();
                if (tracking == null || trackedDimension != dimension
                        || tracking.centerX() != playerChunkX
                        || tracking.centerZ() != playerChunkZ) {
                    trackedDimension = dimension;
                    chunks = new RFCChunkLoadProgress(
                            playerChunkX, playerChunkZ, false);
                }
            } else if (tracking != null
                    && !tracking.coversView(playerChunkX, playerChunkZ)) {
                world.getMinecraftServer().addScheduledTask(
                        () -> trackPlayerArea(playerChunkX, playerChunkZ));
            }
        }
        if (modernWorld) return;
        int centerX = playerChunkX;
        int centerZ = playerChunkZ;
        int received = 0;
        RFCChunkLoadProgress tracking = chunks;
        for (int x = centerX - PLAYER_CHUNK_RADIUS;
                x <= centerX + PLAYER_CHUNK_RADIUS; x++) {
            for (int z = centerZ - PLAYER_CHUNK_RADIUS;
                    z <= centerZ + PLAYER_CHUNK_RADIUS; z++) {
                if (client.world.getChunkProvider().getLoadedChunk(x, z) == null) {
                    continue;
                }
                received++;
                if (legacyReload) tracking.recordPlayerChunkReady(x, z);
            }
        }
        receivedPlayerChunks = Math.max(receivedPlayerChunks, received);
        if (legacyReload && received >= PLAYER_CHUNK_COUNT) {
            tracking.recordPlayerAreaReceived();
        }
    }

    void tickWhileWaiting(long now) {
        if (playerReady || now - progressUpdatedAt < PROGRESS_INTERVAL_MILLIS) {
            return;
        }
        RFCChunkLoadProgress tracking = chunks == null ? null : spawnChunks;
        hasProgress = serverReady || tracking != null
                && (!modernWorld || tracking.isPreparingSpawn());
        if (!hasProgress) return;
        int initialTotal = modernWorld || legacyReload
                ? 0 : chunkCount(LEGACY_SPAWN_RADIUS);
        int initialReady = modernWorld || legacyReload ? 0
                : serverReady ? initialTotal
                : tracking.countReady(
                        LEGACY_SPAWN_RADIUS, RFCChunkLoadProgress.TERRAIN, true);
        float playerWeight = receivedPlayerChunks;
        if (modernWorld && tracking != null) {
            int ready = tracking.countReady(
                    ModernSpawnPreparation.PREPARE_RADIUS,
                    RFCChunkLoadProgress.FULL, false);
            playerWeight = ready * (float) PLAYER_CHUNK_COUNT
                    / (PLAYER_CHUNK_COUNT - 1);
        }
        float target = (SERVER_PREPARATION_WEIGHT + initialReady + playerWeight)
                / (SERVER_PREPARATION_WEIGHT + initialTotal + PLAYER_CHUNK_COUNT);
        progressFrom = progressTo;
        progressTo += (target - progressTo) * 0.2F;
        progressUpdatedAt = now;
    }

    private float displayedProgress(long now) {
        long duration = playerReady
                ? closeDelay() * 3L / 4L : PROGRESS_INTERVAL_MILLIS;
        if (duration == 0L) return progressTo;
        float fraction = Math.min(1.0F,
                (now - progressUpdatedAt) / (float) duration);
        return progressFrom + (progressTo - progressFrom) * fraction;
    }

    long closeDelay() {
        if (creatingWorld) return 500L;
        return legacyReload ? 250L : 0L;
    }

    boolean isLegacyReloadReady() {
        return !legacyReload || receivedPlayerChunks >= PLAYER_CHUNK_COUNT;
    }

    static void draw(RFCLoadingProgress progress, FontRenderer font,
                     int centerX, int centerY) {
        int labelY = centerY
                - (progress != null && progress.chunks != null ? 61 : 50);
        if (progress != null) progress.drawProgress(centerX, centerY, labelY);
        String label = I18n.format("rfc.loading.terrain");
        font.drawStringWithShadow(label,
                centerX - font.getStringWidth(label) / 2, labelY, 0xFFFFFF);
    }

    private void drawProgress(int centerX, int centerY, int labelY) {
        RFCChunkLoadProgress tracking = chunks;
        if (tracking != null) drawChunks(tracking, centerX, centerY);
        if (!hasProgress) return;
        int barY = labelY + 12;
        Gui.drawRect(centerX - 100, barY, centerX + 100, barY + 2, UNOBSERVED);
        Gui.drawRect(centerX - 100, barY,
                centerX - 100 + Math.round(
                        displayedProgress(Minecraft.getSystemTime()) * 200),
                barY + 2, BAR_COLOR);
    }

    private void drawChunks(RFCChunkLoadProgress tracking,
                            int centerX, int centerY) {
        int viewRadius = RFCChunkLoadProgress.RADIUS;
        int chunkX = (playerPositionKnown ? playerChunkX : tracking.centerX())
                - viewRadius;
        int chunkZ = (playerPositionKnown ? playerChunkZ : tracking.centerZ())
                - viewRadius;
        int size = RFCChunkLoadProgress.SIZE;
        int cellSize = 2;
        int width = size * cellSize;
        int left = centerX - width / 2;
        int top = centerY - width / 2;
        Gui.drawRect(left, top, left + width, top + width, UNOBSERVED);
        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder buffer = tessellator.getBuffer();
        GlStateManager.disableTexture2D();
        buffer.begin(GL11.GL_QUADS, DefaultVertexFormats.POSITION_COLOR);
        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                int stage = tracking.stage(chunkX + column, chunkZ + row);
                if (stage == 0) continue;
                int x = left + column * cellSize;
                int y = top + row * cellSize;
                int color = STAGE_COLORS[stage];
                int red = (color >> 16) & 255;
                int green = (color >> 8) & 255;
                int blue = color & 255;
                buffer.pos(x, y + cellSize, 0)
                        .color(red, green, blue, 255).endVertex();
                buffer.pos(x + cellSize, y + cellSize, 0)
                        .color(red, green, blue, 255).endVertex();
                buffer.pos(x + cellSize, y, 0)
                        .color(red, green, blue, 255).endVertex();
                buffer.pos(x, y, 0)
                        .color(red, green, blue, 255).endVertex();
            }
        }
        tessellator.draw();
        GlStateManager.enableTexture2D();
    }

    private static int chunkCount(int radius) {
        int side = radius * 2 + 1;
        return side * side;
    }
}
