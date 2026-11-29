package com.canoestudio.retrofuturetrailsandtales.world;

import java.util.Random;

import com.canoestudio.retrofuturecore.common.block.WaterloggedPlantFluid;
import com.canoestudio.retrofuturecore.core.RFCHeightHooks;
import net.minecraft.world.World;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraftforge.fml.common.IWorldGenerator;

public final class TrailsWorldGenerator implements IWorldGenerator {
    @Override
    public void generate(Random random, int chunkX, int chunkZ, World world,
                         IChunkGenerator chunkGenerator,
                         IChunkProvider chunkProvider) {
        if (world.provider.getDimension() != 0) {
            return;
        }
        try (RFCHeightHooks.WorldgenHeightScope ignored =
                     RFCHeightHooks.enterExtendedWorldgenHeight();
             WaterloggedPlantFluid.WorldgenScope ignoredFluid =
                     WaterloggedPlantFluid.enterWorldgen()) {
            WorldGenTrailsCherryGrove.generate(world, chunkX, chunkZ);
            WorldGenTrailsBamboo.generate(world, chunkX, chunkZ);
        }
    }
}
