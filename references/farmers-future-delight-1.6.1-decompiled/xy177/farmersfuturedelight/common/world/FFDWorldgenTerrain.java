/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.state.IBlockState
 */
package xy177.farmersfuturedelight.common.world;

import net.minecraft.block.state.IBlockState;
import xy177.farmersfuturedelight.common.worldgen.FFDStructureBeard;

public interface FFDWorldgenTerrain {
    public int estimateModernSurfaceHeight(int var1, int var2);

    public int structureSurfaceHeight(int var1, int var2);

    default public int structureFloorHeight(int blockX, int blockZ) {
        return this.structureSurfaceHeight(blockX, blockZ);
    }

    default public IBlockState[] structureBaseColumn(int blockX, int blockZ) {
        return null;
    }

    public int structureSurfaceHeight(int var1, int var2, FFDStructureBeard var3);
}

