/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.gen.NoiseGeneratorPerlin
 *  net.minecraft.world.gen.layer.GenLayer
 *  net.minecraft.world.gen.layer.IntCache
 *  net.minecraftforge.common.BiomeDictionary
 *  net.minecraftforge.common.BiomeDictionary$Type
 */
package xy177.farmersfuturedelight.common.world.biome;

import java.util.Random;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.NoiseGeneratorPerlin;
import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.IntCache;
import net.minecraftforge.common.BiomeDictionary;
import xy177.farmersfuturedelight.common.registry.FFDBiomes;

public final class GenLayerMangroveSwamp
extends GenLayer {
    private final NoiseGeneratorPerlin patchNoise;
    private final int blockScale;

    public GenLayerMangroveSwamp(long seed, GenLayer parent, int blockScale) {
        super(4094L);
        this.field_75909_a = parent;
        this.blockScale = blockScale;
        this.patchNoise = new NoiseGeneratorPerlin(new Random(seed ^ 0x226DBDAC3D625ABDL), 1);
    }

    public int[] func_75904_a(int x, int z, int width, int height) {
        int[] original = this.field_75909_a.func_75904_a(x, z, width, height);
        int mangroveId = Biome.func_185362_a((Biome)FFDBiomes.MANGROVE_SWAMP);
        if (mangroveId < 0) {
            return original;
        }
        int[] result = IntCache.func_76445_a((int)(width * height));
        for (int row = 0; row < height; ++row) {
            for (int column = 0; column < width; ++column) {
                int index = row * width + column;
                int id = original[index];
                Biome biome = Biome.func_150568_d((int)id);
                result[index] = biome != null && biome.func_185353_n() >= 0.8f && BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.SWAMP) && this.patchNoise.func_151601_a((double)((x + column) * this.blockScale) / 120.0, (double)((z + row) * this.blockScale) / 120.0) > 0.2 ? mangroveId : id;
            }
        }
        return result;
    }
}

