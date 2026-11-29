/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.init.Blocks
 *  net.minecraft.world.biome.Biome$BiomeProperties
 *  net.minecraft.world.biome.BiomeHell
 */
package xy177.farmersfuturedelight.common.biome;

import net.minecraft.init.Blocks;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeHell;

public class BiomeWarpedForest
extends BiomeHell {
    public BiomeWarpedForest() {
        super(new Biome.BiomeProperties("Warped Forest").func_185410_a(2.0f).func_185395_b(0.0f).func_185396_a());
        this.field_76753_B = this.field_76752_A = Blocks.field_150424_aL.func_176223_P();
        this.setRegistryName("farmers_future_delight", "warped_forest");
    }
}

