/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.passive.EntityPig
 *  net.minecraft.entity.passive.EntityRabbit
 *  net.minecraft.entity.passive.EntitySheep
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.biome.Biome$BiomeProperties
 *  net.minecraft.world.biome.Biome$SpawnListEntry
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.common.biome;

import net.minecraft.entity.passive.EntityPig;
import net.minecraft.entity.passive.EntityRabbit;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xy177.farmersfuturedelight.common.biome.ModernWaterBiome;

public final class BiomeModernCherryGrove
extends Biome
implements ModernWaterBiome {
    private static final int WATER_COLOR = 6141935;
    private static final int SKY_COLOR = 8103167;
    private static final int GRASS_COLOR = 11983713;

    public BiomeModernCherryGrove() {
        super(new Biome.BiomeProperties("Cherry Grove").func_185410_a(0.5f).func_185395_b(0.8f).func_185402_a(0xFFFFFF).func_185398_c(0.1f).func_185400_d(0.2f));
        this.setRegistryName("farmers_future_delight", "cherry_grove");
        this.field_76760_I.field_76832_z = 0;
        this.field_76760_I.field_189870_A = 0.0f;
        this.field_76760_I.field_76802_A = 0;
        this.field_76760_I.field_76803_B = 4;
        this.field_76762_K.clear();
        this.field_76762_K.add(new Biome.SpawnListEntry(EntityPig.class, 1, 1, 2));
        this.field_76762_K.add(new Biome.SpawnListEntry(EntityRabbit.class, 2, 2, 6));
        this.field_76762_K.add(new Biome.SpawnListEntry(EntitySheep.class, 2, 2, 4));
    }

    @Override
    public int getModernWaterColor() {
        return 6141935;
    }

    @Override
    public int getModernWaterFogColor() {
        return 6141935;
    }

    public int func_76731_a(float currentTemperature) {
        return 8103167;
    }

    @SideOnly(value=Side.CLIENT)
    public int func_180627_b(BlockPos pos) {
        return 11983713;
    }

    @SideOnly(value=Side.CLIENT)
    public int func_180625_c(BlockPos pos) {
        return 11983713;
    }
}

