/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.util.ResourceLocation
 */
package xy177.farmersfuturedelight.api.biome;

import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.ResourceLocation;
import xy177.farmersfuturedelight.api.biome.VerticalBiomeDefinition;

public interface VerticalBiomeGenerationContext {
    public long getWorldSeed();

    public int getChunkX();

    public int getChunkZ();

    public int getMinY();

    public int getMaxYExclusive();

    public VerticalBiomeDefinition getBiome();

    public VerticalBiomeDefinition.Stage getStage();

    public Random getRandom();

    public IBlockState getBlockState(int var1, int var2, int var3);

    public boolean setBlockState(int var1, int var2, int var3, IBlockState var4);

    public boolean isTargetChunk(int var1, int var2);

    @Nullable
    public VerticalBiomeDefinition getBiome(int var1, int var2, int var3);

    default public boolean isBiome(int x, int y, int z, ResourceLocation biomeId) {
        VerticalBiomeDefinition biome = this.getBiome(x, y, z);
        return biome != null && biome.getRegistryName().equals((Object)biomeId);
    }

    public void markFluidUpdate(int var1, int var2, int var3);

    public int getOceanFloorY(int var1, int var2);
}

