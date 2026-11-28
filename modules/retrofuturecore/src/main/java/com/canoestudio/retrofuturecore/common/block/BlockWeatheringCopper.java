package com.canoestudio.retrofuturecore.common.block;

import java.util.Random;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.api.lushcave.LushCavesContentSupport;
import com.canoestudio.retrofuturecore.common.RFCCreativeTab;
import com.canoestudio.retrofuturecore.common.registry.RFCSounds;

public class BlockWeatheringCopper extends Block implements IWeatheringCopper {
    private final CopperWeathering.WeatherState weatherState;
    private final boolean waxed;

    public BlockWeatheringCopper(String name, CopperWeathering.WeatherState weatherState,
                                 boolean waxed) {
        super(Material.IRON);
        this.weatherState = weatherState;
        this.waxed = waxed;
        setRegistryName(LushCavesContentSupport.MODID, name);
        setTranslationKey(LushCavesContentSupport.MODID + "." + name);
        setCreativeTab(RFCCreativeTab.INSTANCE);
        setHardness(3.0F);
        setResistance(6.0F / 3.0F);
        setSoundType(RFCSounds.COPPER);
        setHarvestLevel("pickaxe", 1);
        setTickRandomly(!waxed && weatherState != CopperWeathering.WeatherState.OXIDIZED);
    }

    @Override
    public void randomTick(World world, BlockPos pos, IBlockState state, Random random) {
        CopperWeathering.tryWeather(world, pos, state, random);
    }

    @Override
    public CopperWeathering.WeatherState getWeatherState() {
        return weatherState;
    }

    @Override
    public boolean isWaxed() {
        return waxed;
    }
}
