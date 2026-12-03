package com.canoestudio.retrofuturecore.api;

import com.canoestudio.retrofuturecore.RetroFutureCore;
import com.canoestudio.retrofuturecore.api.aquatic.AquaticContentBridge;
import com.canoestudio.retrofuturecore.api.buzzybees.BuzzyBeesContentSupport;
import com.canoestudio.retrofuturecore.api.lushcave.LushCavesContentSupport;
import com.canoestudio.retrofuturecore.api.netherupdate.NetherUpdateContentSupport;
import com.canoestudio.retrofuturecore.api.village.VillageContentSupport;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.Loader;

public final class RFCThemeAvailability {
    private RFCThemeAvailability() {
    }

    public static boolean aquatic() {
        return Loader.isModLoaded(AquaticContentBridge.MODID);
    }

    public static boolean village() {
        return VillageContentSupport.available();
    }

    public static boolean buzzyBees() {
        return Loader.isModLoaded(BuzzyBeesContentSupport.MODID);
    }

    public static boolean nether() {
        return NetherUpdateContentSupport.available();
    }

    public static boolean lushCaves() {
        return LushCavesContentSupport.available();
    }

    public static boolean bundlesOfBravery() {
        return Loader.isModLoaded("retrofuturebundlesofbravery");
    }

    public static boolean loaded(String modid) {
        return RetroFutureCore.MODID.equals(modid)
                || "minecraft".equals(modid)
                || Loader.isModLoaded(modid);
    }

    public static boolean coreOwned(ResourceLocation id) {
        return id != null && RetroFutureCore.MODID.equals(id.getNamespace());
    }

    public static boolean ownerLoaded(ResourceLocation id) {
        return id == null || loaded(id.getNamespace());
    }
}
