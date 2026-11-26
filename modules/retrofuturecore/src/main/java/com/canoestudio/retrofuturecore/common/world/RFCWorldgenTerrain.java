package com.canoestudio.retrofuturecore.common.world;

import net.minecraft.block.state.IBlockState;
import com.canoestudio.retrofuturecore.common.worldgen.RFCStructureBeard;

public interface RFCWorldgenTerrain {
    int estimateModernSurfaceHeight(int blockX, int blockZ);

    int structureSurfaceHeight(int blockX, int blockZ);

    default int structureFloorHeight(int blockX, int blockZ) { return structureSurfaceHeight(blockX, blockZ); }

    default IBlockState[] structureBaseColumn(int blockX, int blockZ) { return null; }

    int structureSurfaceHeight(int blockX, int blockZ, RFCStructureBeard beard);
}
