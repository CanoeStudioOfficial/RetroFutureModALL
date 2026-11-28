package com.canoestudio.retrofutureupdateaquatic;

import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

public final class AquaticClientProxy extends AquaticCommonProxy {
    @Override
    public void preInit(FMLPreInitializationEvent event) {
        AquaticClientEvents.preInit(event);
    }

    @Override
    public void init(FMLInitializationEvent event) {
        AquaticClientEvents.init(event);
    }
}
