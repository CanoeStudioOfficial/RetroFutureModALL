/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.BlockSlab
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.block.BlockFutureSlab;
import xy177.farmersfuturedelight.common.block.CopperWeathering;
import xy177.farmersfuturedelight.common.block.IWeatheringCopper;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public abstract class BlockWeatheringCopperSlab
extends BlockFutureSlab
implements IWeatheringCopper {
    private final CopperWeathering.WeatherState weatherState;
    private final boolean waxed;

    protected BlockWeatheringCopperSlab(String name, BlockSlab itemSlab, CopperWeathering.WeatherState weatherState, boolean waxed) {
        super(name, FFDSounds.COPPER, itemSlab);
        this.weatherState = weatherState;
        this.waxed = waxed;
        this.func_149711_c(3.0f);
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

    public static final class Double
    extends BlockWeatheringCopperSlab {
        public Double(String name, BlockSlab itemSlab, CopperWeathering.WeatherState weatherState, boolean waxed) {
            super(name, itemSlab, weatherState, waxed);
        }

        public boolean func_176552_j() {
            return true;
        }
    }

    public static final class Half
    extends BlockWeatheringCopperSlab {
        public Half(String name, CopperWeathering.WeatherState weatherState, boolean waxed) {
            super(name, null, weatherState, waxed);
        }

        public boolean func_176552_j() {
            return false;
        }
    }
}

