package com.canoestudio.retrofuturethewildupdate;

import net.minecraft.util.ResourceLocation;
import net.minecraft.world.storage.loot.LootTableList;

public final class WildLootTables {
    public static final ResourceLocation FROG = table("frog");
    public static final ResourceLocation TADPOLE = table("tadpole");
    public static final ResourceLocation WARDEN = table("warden");
    public static final ResourceLocation FROGLIGHTS = table("magma_cube_frog");
    public static final ResourceLocation ANCIENT_CITY =
            new ResourceLocation(Tags.MOD_ID, "chests/ancient_city");
    public static final ResourceLocation ANCIENT_CITY_ICE_BOX =
            new ResourceLocation(Tags.MOD_ID, "chests/ancient_city_ice_box");

    private WildLootTables() {
    }

    public static void register() {
        for (ResourceLocation table : new ResourceLocation[] {
                FROG, TADPOLE, WARDEN, FROGLIGHTS,
                ANCIENT_CITY, ANCIENT_CITY_ICE_BOX
        }) {
            if (!LootTableList.getAll().contains(table)) {
                LootTableList.register(table);
            }
        }
    }

    private static ResourceLocation table(String name) {
        return new ResourceLocation(Tags.MOD_ID, "entities/" + name);
    }
}
