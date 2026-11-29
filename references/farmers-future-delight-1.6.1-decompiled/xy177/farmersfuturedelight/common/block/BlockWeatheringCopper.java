/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.block.CopperWeathering;
import xy177.farmersfuturedelight.common.block.IWeatheringCopper;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class BlockWeatheringCopper
extends Block
implements IWeatheringCopper {
    private final CopperWeathering.WeatherState weatherState;
    private final boolean waxed;

    public BlockWeatheringCopper(String name, CopperWeathering.WeatherState weatherState, boolean waxed) {
        super(Material.field_151573_f);
        this.weatherState = weatherState;
        this.waxed = waxed;
        this.setRegistryName("farmers_future_delight", name);
        this.func_149663_c("farmers_future_delight." + name);
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(3.0f);
        this.func_149752_b(2.0f);
        this.func_149672_a(FFDSounds.COPPER);
        this.setHarvestLevel("pickaxe", 1);
        this.func_149675_a(!waxed && weatherState != CopperWeathering.WeatherState.OXIDIZED);
    }

    public void func_180645_a(World world, BlockPos pos, IBlockState state, Random random) {
        CopperWeathering.tryWeather(world, pos, state, random);
    }

    @Override
    public CopperWeathering.WeatherState getWeatherState() {
        return this.weatherState;
    }

    @Override
    public boolean isWaxed() {
        return this.waxed;
    }
}

