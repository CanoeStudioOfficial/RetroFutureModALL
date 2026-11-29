/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.init.Biomes
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.gen.NoiseGeneratorPerlin
 *  net.minecraft.world.gen.layer.GenLayer
 *  net.minecraft.world.gen.layer.IntCache
 *  net.minecraftforge.common.BiomeDictionary
 *  net.minecraftforge.common.BiomeDictionary$Type
 */
package xy177.farmersfuturedelight.common.world.biome;

import java.util.Random;
import net.minecraft.init.Biomes;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.NoiseGeneratorPerlin;
import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.IntCache;
import net.minecraftforge.common.BiomeDictionary;
import xy177.farmersfuturedelight.common.registry.FFDBiomes;

public final class GenLayerCherryGrove
extends GenLayer {
    private final NoiseGeneratorPerlin patchNoise;
    private final int blockScale;

    public GenLayerCherryGrove(long seed, GenLayer parent, int blockScale) {
        super(4093L);
        this.field_75909_a = parent;
        this.blockScale = blockScale;
        this.patchNoise = new NoiseGeneratorPerlin(new Random(seed ^ 0x73EB1EDD43E62BD5L), 1);
    }

    public int[] func_75904_a(int x, int z, int width, int height) {
        int[] original = this.field_75909_a.func_75904_a(x, z, width, height);
        int[] result = IntCache.func_76445_a((int)(width * height));
        int cherryId = Biome.func_185362_a((Biome)FFDBiomes.CHERRY_GROVE);
        for (int row = 0; row < height; ++row) {
            for (int column = 0; column < width; ++column) {
                int index = column + row * width;
                int id = original[index];
                Biome biome = Biome.func_150568_d((int)id);
                result[index] = cherryId >= 0 && GenLayerCherryGrove.isTemperateHighland(biome) && this.patchNoise.func_151601_a((double)((x + column) * this.blockScale) / 96.0, (double)((z + row) * this.blockScale) / 96.0) > 0.59 ? cherryId : id;
            }
        }
        return result;
    }

    private static boolean isTemperateHighland(Biome biome) {
        return biome != null && biome != FFDBiomes.CHERRY_GROVE && biome.func_185353_n() >= 0.2f && biome.func_185353_n() <= 0.8f && !BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.SNOWY) && (biome == Biomes.field_76785_t || biome == Biomes.field_150582_Q || BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.MOUNTAIN) || BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.HILLS));
    }
}

