/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.biome.BiomeMesa
 *  net.minecraft.world.gen.structure.MapGenMineshaft
 *  net.minecraft.world.gen.structure.MapGenMineshaft$Type
 *  net.minecraft.world.gen.structure.StructureMineshaftStart
 *  net.minecraft.world.gen.structure.StructureStart
 */
package xy177.farmersfuturedelight.common.worldgen;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeMesa;
import net.minecraft.world.gen.structure.MapGenMineshaft;
import net.minecraft.world.gen.structure.StructureMineshaftStart;
import net.minecraft.world.gen.structure.StructureStart;
import xy177.farmersfuturedelight.common.world.ChunkGeneratorExtended;
import xy177.farmersfuturedelight.common.world.FFDWorldgenTerrain;
import xy177.farmersfuturedelight.common.worldgen.FFDMineshaftHooks;

public final class FFDModernMineshaftGenerator
extends MapGenMineshaft {
    private final FFDWorldgenTerrain extendedGenerator;

    public FFDModernMineshaftGenerator(ChunkGeneratorExtended extendedGenerator) {
        this((FFDWorldgenTerrain)extendedGenerator);
    }

    public FFDModernMineshaftGenerator(FFDWorldgenTerrain extendedGenerator) {
        this.extendedGenerator = extendedGenerator;
    }

    protected StructureStart func_75049_b(int chunkX, int chunkZ) {
        Biome biome = this.field_75039_c.func_180494_b(new BlockPos(chunkX * 16 + 8, 64, chunkZ * 16 + 8));
        MapGenMineshaft.Type type = biome instanceof BiomeMesa ? MapGenMineshaft.Type.MESA : MapGenMineshaft.Type.NORMAL;
        StructureMineshaftStart start = new StructureMineshaftStart(this.field_75039_c, this.field_75038_b, chunkX, chunkZ, type);
        FFDMineshaftHooks.adjustModernMineshaftHeight(start, this.field_75039_c, this.field_75038_b, type, this.extendedGenerator);
        return start;
    }
}

