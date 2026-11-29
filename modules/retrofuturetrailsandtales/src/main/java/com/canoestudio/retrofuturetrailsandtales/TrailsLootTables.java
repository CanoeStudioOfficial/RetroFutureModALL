package com.canoestudio.retrofuturetrailsandtales;

import net.minecraft.util.ResourceLocation;
import net.minecraft.world.storage.loot.LootTableList;

public final class TrailsLootTables {
    public static final ResourceLocation SNIFFER_DIGGING =
            new ResourceLocation(Tags.MOD_ID, "gameplay/sniffer_digging");
    public static final ResourceLocation SNIFFER =
            new ResourceLocation(Tags.MOD_ID, "entities/sniffer");
    public static final ResourceLocation CAMEL =
            new ResourceLocation(Tags.MOD_ID, "entities/camel");

    private TrailsLootTables() {
    }

    public static void register() {
        for (ResourceLocation table : new ResourceLocation[] {
                SNIFFER_DIGGING, SNIFFER, CAMEL
        }) {
            if (!LootTableList.getAll().contains(table)) {
                LootTableList.register(table);
            }
        }
    }
}
