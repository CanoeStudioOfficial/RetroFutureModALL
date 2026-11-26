package com.canoestudio.retrofuturecore.common.worldgen;

import net.minecraft.block.Block;
import net.minecraft.init.Biomes;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeMesa;
import net.minecraft.world.gen.structure.MapGenMineshaft;
import net.minecraft.world.gen.structure.StructureMineshaftStart;
import net.minecraft.world.gen.structure.StructureStart;
import com.canoestudio.retrofuturecore.common.world.ChunkGeneratorExtended;
import com.canoestudio.retrofuturecore.common.world.RFCWorldgenTerrain;

public final class RFCModernMineshaftGenerator extends MapGenMineshaft {
    private final RFCWorldgenTerrain extendedGenerator;

    public RFCModernMineshaftGenerator(ChunkGeneratorExtended extendedGenerator) {
        this((RFCWorldgenTerrain) extendedGenerator);
    }

    public RFCModernMineshaftGenerator(RFCWorldgenTerrain extendedGenerator) {
        this.extendedGenerator = extendedGenerator;
    }

    @Override
    protected StructureStart getStructureStart(int chunkX, int chunkZ) {
        Biome biome = world.getBiome(new BlockPos(chunkX * 16 + 8, 64, chunkZ * 16 + 8));
        Type type = biome instanceof BiomeMesa ? Type.MESA : Type.NORMAL;
        StructureMineshaftStart start = new StructureMineshaftStart(
                world, rand, chunkX, chunkZ, type);
        RFCMineshaftHooks.adjustModernMineshaftHeight(start, world, rand, type, extendedGenerator);
        return start;
    }
}
