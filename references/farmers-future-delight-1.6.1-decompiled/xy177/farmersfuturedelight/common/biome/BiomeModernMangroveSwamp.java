/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.init.Biomes
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.biome.Biome$BiomeProperties
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.common.biome;

import net.minecraft.init.Biomes;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xy177.farmersfuturedelight.common.biome.ModernWaterBiome;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;

public final class BiomeModernMangroveSwamp
extends Biome
implements ModernWaterBiome {
    public BiomeModernMangroveSwamp() {
        super(new Biome.BiomeProperties("Mangrove Swamp").func_185410_a(0.8f).func_185395_b(0.9f).func_185402_a(0xFFFFFF).func_185398_c(-0.2f).func_185400_d(0.1f));
        this.setRegistryName("farmers_future_delight", "mangrove_swamp");
        this.field_76752_A = FFDBlocks.MUD.func_176223_P();
        this.field_76760_I.field_76832_z = 0;
        this.field_76760_I.field_189870_A = 0.0f;
        this.field_76760_I.field_76802_A = 0;
        this.field_76760_I.field_76803_B = 5;
        this.field_76760_I.field_76833_y = 4;
        this.field_76760_I.field_76804_C = 1;
        this.field_76762_K.clear();
        this.field_76755_L.clear();
    }

    @Override
    public int getModernWaterColor() {
        return 3832426;
    }

    @Override
    public int getModernWaterFogColor() {
        return 5077600;
    }

    public int func_76731_a(float currentTemperature) {
        return 7907327;
    }

    @SideOnly(value=Side.CLIENT)
    public int func_180627_b(BlockPos pos) {
        return Biomes.field_76780_h.func_180627_b(pos);
    }

    @SideOnly(value=Side.CLIENT)
    public int func_180625_c(BlockPos pos) {
        return 9285927;
    }
}

