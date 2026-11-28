package com.canoestudio.retrofuturebuzzybees;

import com.canoestudio.retrofuturecore.common.registry.RFCBlocks;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;
import net.minecraft.init.Blocks;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

public class BuzzyCommonProxy {
    public void preInit(FMLPreInitializationEvent event) {
    }

    public void init(FMLInitializationEvent event) {
        if (BuzzyBlocks.registered(RFCBlocks.BEE_NEST)) {
            Blocks.FIRE.setFireInfo(RFCBlocks.BEE_NEST, 30, 20);
        }
        if (BuzzyBlocks.registered(RFCBlocks.BEEHIVE)) {
            Blocks.FIRE.setFireInfo(RFCBlocks.BEEHIVE, 5, 20);
        }
        if (RFCItems.isItemRegistered(RFCItems.HONEYCOMB)) {
            OreDictionary.registerOre("wax", RFCItems.HONEYCOMB);
        }
    }

    public void postInit(FMLPostInitializationEvent event) {
    }
}
