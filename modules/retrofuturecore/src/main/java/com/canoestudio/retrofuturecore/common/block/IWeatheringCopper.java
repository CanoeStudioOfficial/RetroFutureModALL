package com.canoestudio.retrofuturecore.common.block;

public interface IWeatheringCopper {
    CopperWeathering.WeatherState getWeatherState();

    boolean isWaxed();
}
