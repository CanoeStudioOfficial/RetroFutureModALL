package com.canoestudio.retrofuturecore.common.world;

import net.minecraft.world.WorldType;
import net.minecraft.world.World;
import net.minecraft.world.gen.IChunkGenerator;
import com.canoestudio.retrofuturecore.core.RFCHeightHooks;
import com.canoestudio.retrofuturecore.common.world.biome.RFCModernBiomeProvider;
import com.canoestudio.retrofuturecore.common.world.modern.ModernGenerationSettings;

public final class WorldTypeExtended extends WorldType {
    WorldTypeExtended() {
        super(RFCHeightHooks.WORLD_TYPE_NAME);
    }

    @Override
    public net.minecraft.world.biome.BiomeProvider getBiomeProvider(World world) {
        return new RFCModernBiomeProvider(world);
    }

    @Override
    public IChunkGenerator getChunkGenerator(World world, String generatorOptions) {
        ModernGenerationSettings modern = ModernGenerationSettings.read(generatorOptions);
        if (modern != null) {
            return new ChunkGeneratorModern(world, world.getSeed(), world.getWorldInfo().isMapFeaturesEnabled(),
                    generatorOptions, modern);
        }
        return new ChunkGeneratorExtended(world, world.getSeed(), world.getWorldInfo().isMapFeaturesEnabled(),
                generatorOptions);
    }
}
