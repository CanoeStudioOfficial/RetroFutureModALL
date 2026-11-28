package com.canoestudio.retrofuturenetherupdate;

import com.canoestudio.retrofuturecore.common.RFCNetherUpdateGameplay;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;
import com.canoestudio.retrofuturecore.common.worldgen.RFCModernStructures;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.Item;

public class NetherCommonProxy {
    public void preInit(FMLPreInitializationEvent event) {
        RFCModernStructures.init();
    }

    public void init(FMLInitializationEvent event) {
        RFCNetherUpdateGameplay.updateEndermanBlocks();
        registerOre("stoneBasalt", RFCItems.BASALT);
        registerOre("stoneBasalt", RFCItems.POLISHED_BASALT);
        registerOre("oreGold", RFCItems.NETHER_GOLD_ORE);
        registerOre("oreNetherGold", RFCItems.NETHER_GOLD_ORE);
        registerOre("oreNetherrackGold", RFCItems.NETHER_GOLD_ORE);
        registerOre("blockBlackstone", RFCItems.BLACKSTONE);
        registerOre("stoneBlackstone", RFCItems.BLACKSTONE);
        registerOre("blockPolishedBlackstone", RFCItems.POLISHED_BLACKSTONE);
        registerOre("stonePolishedBlackstone", RFCItems.POLISHED_BLACKSTONE);
        registerOre("blockPolishedBlackstoneBricks",
                RFCItems.POLISHED_BLACKSTONE_BRICKS);
        registerOre("stonePolishedBlackstoneBricks",
                RFCItems.POLISHED_BLACKSTONE_BRICKS);
        registerOre("cobblestoneBlackstone", RFCItems.BLACKSTONE);
        registerOre("ingotNetherite", RFCItems.NETHERITE_INGOT);
        registerOre("scrapNetherite", RFCItems.NETHERITE_SCRAP);
        registerOre("ingotAncientDebris", RFCItems.NETHERITE_SCRAP);
        registerOre("oreAncientDebris", RFCItems.ANCIENT_DEBRIS);
    }

    public void postInit(FMLPostInitializationEvent event) {
    }

    private static void registerOre(String name, Item item) {
        if (RFCItems.isItemRegistered(item)) {
            OreDictionary.registerOre(name, item);
        }
    }
}
