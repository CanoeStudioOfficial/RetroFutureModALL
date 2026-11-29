package com.canoestudio.retrofuturethewildupdate.biome;

import java.util.Random;

import com.canoestudio.retrofuturethewildupdate.WildBiomes;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.NoiseGeneratorPerlin;
import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.IntCache;
import net.minecraftforge.common.BiomeDictionary;

public final class WildGenLayerMangroveSwamp extends GenLayer {
    private final NoiseGeneratorPerlin patchNoise;
    private final int blockScale;

    public WildGenLayerMangroveSwamp(long seed, GenLayer parent,
                                     int blockScale) {
        super(4094L);
        this.parent = parent;
        this.blockScale = blockScale;
        this.patchNoise = new NoiseGeneratorPerlin(
                new Random(seed ^ 0x226DBDAC3D625ABDL), 1);
    }

    @Override
    public int[] getInts(int x, int z, int width, int height) {
        int[] original = parent.getInts(x, z, width, height);
        int mangroveId = Biome.getIdForBiome(WildBiomes.MANGROVE_SWAMP);
        if (mangroveId < 0) {
            return original;
        }
        int[] result = IntCache.getIntCache(width * height);
        for (int row = 0; row < height; row++) {
            for (int column = 0; column < width; column++) {
                int index = row * width + column;
                int id = original[index];
                Biome biome = Biome.getBiome(id);
                result[index] = biome != null
                        && biome.getRainfall() >= 0.8F
                        && BiomeDictionary.hasType(biome,
                        BiomeDictionary.Type.SWAMP)
                        && patchNoise.getValue(
                        (x + column) * blockScale / 120.0D,
                        (z + row) * blockScale / 120.0D) > 0.2D
                        ? mangroveId : id;
            }
        }
        return result;
    }
}
