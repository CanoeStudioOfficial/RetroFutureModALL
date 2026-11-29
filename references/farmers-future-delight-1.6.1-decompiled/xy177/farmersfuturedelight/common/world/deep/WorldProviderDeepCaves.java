/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.init.Biomes
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.DimensionType
 *  net.minecraft.world.WorldProvider
 *  net.minecraft.world.biome.BiomeProviderSingle
 *  net.minecraft.world.gen.IChunkGenerator
 */
package xy177.farmersfuturedelight.common.world.deep;

import net.minecraft.init.Biomes;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.DimensionType;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.biome.BiomeProviderSingle;
import net.minecraft.world.gen.IChunkGenerator;
import xy177.farmersfuturedelight.common.world.deep.ChunkGeneratorDeepCaves;
import xy177.farmersfuturedelight.common.world.deep.DeepCaves;

public final class WorldProviderDeepCaves
extends WorldProvider {
    protected void func_76572_b() {
        this.field_76578_c = new BiomeProviderSingle(Biomes.field_76772_c);
        this.field_191067_f = false;
    }

    public IChunkGenerator func_186060_c() {
        return new ChunkGeneratorDeepCaves(this.field_76579_a);
    }

    public DimensionType func_186058_p() {
        return DeepCaves.type();
    }

    public BlockPos func_177496_h() {
        return DeepCaves.ENTRANCE;
    }

    public String getSaveFolder() {
        return "FFD_Deep_Caves";
    }

    public int getActualHeight() {
        return 129;
    }

    public int getHeight() {
        return this.getActualHeight();
    }

    public boolean func_76569_d() {
        return false;
    }

    public boolean func_76567_e() {
        return false;
    }
}

