/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldType
 *  net.minecraft.world.biome.BiomeProvider
 *  net.minecraft.world.gen.IChunkGenerator
 */
package xy177.farmersfuturedelight.common.world;

import net.minecraft.world.World;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.BiomeProvider;
import net.minecraft.world.gen.IChunkGenerator;
import xy177.farmersfuturedelight.common.world.ChunkGeneratorExtended;
import xy177.farmersfuturedelight.common.world.ChunkGeneratorModern;
import xy177.farmersfuturedelight.common.world.biome.FFDModernBiomeProvider;
import xy177.farmersfuturedelight.common.world.modern.ModernGenerationSettings;

public final class WorldTypeExtended
extends WorldType {
    WorldTypeExtended() {
        super("ffd_cac");
    }

    public BiomeProvider getBiomeProvider(World world) {
        return new FFDModernBiomeProvider(world);
    }

    public IChunkGenerator getChunkGenerator(World world, String generatorOptions) {
        ModernGenerationSettings modern = ModernGenerationSettings.read(generatorOptions);
        if (modern != null) {
            return new ChunkGeneratorModern(world, world.func_72905_C(), world.func_72912_H().func_76089_r(), generatorOptions, modern);
        }
        return new ChunkGeneratorExtended(world, world.func_72905_C(), world.func_72912_H().func_76089_r(), generatorOptions);
    }
}

