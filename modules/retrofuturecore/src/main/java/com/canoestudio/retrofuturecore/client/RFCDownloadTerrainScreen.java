package com.canoestudio.retrofuturecore.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiDownloadTerrain;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.ViewFrustum;
import net.minecraft.client.renderer.chunk.CompiledChunk;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;

import com.canoestudio.retrofuturecore.core.RFCHeightHooks;
import com.canoestudio.retrofuturecore.core.RFCViewFrustumAccess;

public final class RFCDownloadTerrainScreen extends GuiDownloadTerrain {
    private static final long MAX_WAIT_MILLIS = 30000L;
    private final RFCLoadingProgress progress;
    private final int transition = RFCMenuTransitions.consume();
    private final RFCLoadingPanoramaRenderer panoramaRenderer =
            new RFCLoadingPanoramaRenderer();
    private long waitStarted = Minecraft.getSystemTime();
    private long readyAt = -1L;
    private boolean awaitingTerrain;
    private boolean positionReceived;
    private boolean closing;

    public RFCDownloadTerrainScreen() {
        this(null);
    }

    RFCDownloadTerrainScreen(RFCLoadingProgress progress) {
        this.progress = progress;
        awaitingTerrain = progress != null;
    }

    boolean beginTerrainWait() {
        if (!awaitingTerrain) return false;
        awaitingTerrain = false;
        waitStarted = Minecraft.getSystemTime();
        return true;
    }

    boolean holdUntilChunksReady() {
        if (closing) return false;
        positionReceived = true;
        return true;
    }

    @Override
    public void updateScreen() {
        super.updateScreen();
        if (closing) return;
        long now = Minecraft.getSystemTime();
        if (readyAt < 0L && positionReceived && progress != null) {
            progress.updatePlayerChunks(mc);
        }
        if (readyAt < 0L && positionReceived
                && (progress == null || progress.isLegacyReloadReady())
                && isPlayerSectionReady(mc)) {
            readyAt = now;
            if (progress != null) progress.playerReady(now);
        }
        if (progress != null) progress.tickWhileWaiting(now);
        long closeDelay = progress == null ? 0L : progress.closeDelay();
        if ((readyAt >= 0L && now - readyAt >= closeDelay)
                || now - waitStarted >= MAX_WAIT_MILLIS) {
            closing = true;
            mc.displayGuiScreen(null);
        }
    }

    private static boolean isPlayerSectionReady(Minecraft minecraft) {
        if (minecraft.world == null || minecraft.player == null) return false;
        BlockPos position = minecraft.player.getPosition();
        if (RFCHeightHooks.isOutsideBuildHeight(minecraft.world, position)
                || minecraft.player.isSpectator()
                || !minecraft.player.isEntityAlive()) {
            return true;
        }
        if (minecraft.world.getChunkProvider().getLoadedChunk(
                position.getX() >> 4, position.getZ() >> 4) == null) {
            return false;
        }
        ViewFrustum frustum = ObfuscationReflectionHelper.getPrivateValue(
                RenderGlobal.class, minecraft.renderGlobal, "field_175008_n");
        if (!(frustum instanceof RFCViewFrustumAccess)) {
            return minecraft.renderGlobal.hasNoChunkUpdates();
        }
        RenderChunk chunk =
                ((RFCViewFrustumAccess) frustum).rfc$getRenderChunk(position);
        return chunk != null && chunk.getCompiledChunk() != CompiledChunk.DUMMY;
    }

    @Override
    public void onGuiClosed() {
        if (progress != null) RFCLoadingProgress.end(progress);
        panoramaRenderer.close();
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode) {
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        if (!RFCMenuTransitions.terrain(transition, width, height)) {
            panoramaRenderer.render(
                    mc, width, height, mc.getFramebuffer());
        }
        RFCLoadingProgress.draw(progress, fontRenderer,
                width / 2, height / 2);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
