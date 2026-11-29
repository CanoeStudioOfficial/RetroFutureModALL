/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.init.Biomes
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.gen.structure.MapGenScatteredFeature
 *  net.minecraft.world.gen.structure.MapGenScatteredFeature$Start
 *  net.minecraft.world.gen.structure.StructureStart
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.Collections;
import java.util.Random;
import net.minecraft.init.Biomes;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.structure.MapGenScatteredFeature;
import net.minecraft.world.gen.structure.StructureStart;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import xy177.farmersfuturedelight.common.registry.FFDBiomes;

public final class FFDModernScatteredFeatureGenerator
extends MapGenScatteredFeature {
    private static final int MIN_DISTANCE = 8;
    private static final int SALT = 14357617;
    private final int maxDistance;

    public FFDModernScatteredFeatureGenerator(MapGenScatteredFeature original) {
        this(FFDModernScatteredFeatureGenerator.readMaxDistance(original));
        if (original != null) {
            this.func_82667_a().clear();
            this.func_82667_a().addAll(original.func_82667_a());
        }
    }

    private FFDModernScatteredFeatureGenerator(int maxDistance) {
        super(Collections.singletonMap("distance", Integer.toString(maxDistance)));
        this.maxDistance = maxDistance;
    }

    protected boolean func_75047_a(int chunkX, int chunkZ) {
        if (super.func_75047_a(chunkX, chunkZ)) {
            return true;
        }
        int originalX = chunkX;
        int originalZ = chunkZ;
        if (chunkX < 0) {
            chunkX -= this.maxDistance - 1;
        }
        if (chunkZ < 0) {
            chunkZ -= this.maxDistance - 1;
        }
        int regionX = chunkX / this.maxDistance;
        int regionZ = chunkZ / this.maxDistance;
        Random random = this.field_75039_c.func_72843_D(regionX, regionZ, 14357617);
        int candidateX = regionX * this.maxDistance + random.nextInt(this.maxDistance - 8);
        int candidateZ = regionZ * this.maxDistance + random.nextInt(this.maxDistance - 8);
        if (originalX != candidateX || originalZ != candidateZ) {
            return false;
        }
        Biome biome = this.field_75039_c.func_72959_q().func_180631_a(new BlockPos(originalX * 16 + 8, 0, originalZ * 16 + 8));
        return biome == FFDBiomes.SNOWY_SLOPES;
    }

    protected StructureStart func_75049_b(int chunkX, int chunkZ) {
        Biome biome = this.field_75039_c.func_180494_b(new BlockPos(chunkX * 16 + 8, 0, chunkZ * 16 + 8));
        if (biome == FFDBiomes.SNOWY_SLOPES) {
            return new MapGenScatteredFeature.Start(this.field_75039_c, this.field_75038_b, chunkX, chunkZ, Biomes.field_76774_n);
        }
        return super.func_75049_b(chunkX, chunkZ);
    }

    private static int readMaxDistance(MapGenScatteredFeature original) {
        if (original == null) {
            return 32;
        }
        try {
            Integer value = (Integer)ObfuscationReflectionHelper.getPrivateValue(MapGenScatteredFeature.class, (Object)original, (String)"field_82669_g");
            return value == null ? 32 : Math.max(9, value);
        }
        catch (RuntimeException exception) {
            return 32;
        }
    }
}

