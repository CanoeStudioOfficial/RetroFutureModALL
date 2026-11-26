package com.canoestudio.retrofuturecore.core;

import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.util.math.BlockPos;

public interface RFCViewFrustumAccess {
    RenderChunk rfc$getRenderChunk(BlockPos pos);
}
