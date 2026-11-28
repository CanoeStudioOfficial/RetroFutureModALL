package com.canoestudio.retrofuturecore.common.advancement;

import java.util.function.BooleanSupplier;

import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import net.minecraft.util.JsonUtils;
import net.minecraftforge.common.crafting.IConditionFactory;
import net.minecraftforge.common.crafting.JsonContext;
import com.canoestudio.retrofuturecore.common.registry.RFCEntities;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;

public final class RFCFeatureConditionFactory implements IConditionFactory {
    @Override
    public BooleanSupplier parse(JsonContext context, JsonObject json) {
        String feature = JsonUtils.getString(json, "feature");
        switch (feature) {
            case "axolotl":
                return RFCEntities::isLocalAxolotlEnabled;
            case "copper":
                return RFCItems::isCopperEnabled;
            case "goat":
                return RFCItems::isGoatEnabled;
            case "powder_snow":
                return RFCItems::isPowderSnowEnabled;
            case "fish":
                return () -> com.canoestudio.retrofuturecore.api.aquatic
                        .AquaticContentBridge.entity("cod") != null
                        || com.canoestudio.retrofuturecore.api.aquatic
                        .AquaticContentBridge.entity("salmon") != null
                        || com.canoestudio.retrofuturecore.api.aquatic
                        .AquaticContentBridge.entity("pufferfish") != null
                        || com.canoestudio.retrofuturecore.api.aquatic
                        .AquaticContentBridge.entity("tropical_fish") != null;
            case "honey":
                return RFCItems::isHoneyEnabled;
            case "target":
                return () -> RFCItems.isItemRegistered(RFCItems.TARGET);
            case "ancient_debris":
                return () -> RFCItems.isItemRegistered(RFCItems.ANCIENT_DEBRIS);
            case "netherite":
                return () -> RFCItems.isItemRegistered(RFCItems.NETHERITE_CHESTPLATE);
            case "crying_obsidian":
                return () -> RFCItems.isItemRegistered(RFCItems.CRYING_OBSIDIAN);
            case "lodestone":
                return () -> RFCItems.isItemRegistered(RFCItems.LODESTONE);
            case "respawn_anchor":
                return () -> RFCItems.isItemRegistered(RFCItems.RESPAWN_ANCHOR);
            case "strider":
                return () -> RFCEntities.isLocalStriderEnabled()
                        && RFCItems.isItemRegistered(RFCItems.WARPED_FUNGUS_ON_A_STICK);
            case "piglin":
                return RFCEntities::isLocalPiglinEnabled;
            case "modern_nether":
                return () -> com.canoestudio.retrofuturecore.common.RFCConfig.modernNetherGenerationMode
                        != com.canoestudio.retrofuturecore.common.RFCConfig.FeatureMode.DISABLED;
            case "bastion":
                return () -> com.canoestudio.retrofuturecore.common.RFCConfig.bastionRemnantMode
                        != com.canoestudio.retrofuturecore.common.RFCConfig.FeatureMode.DISABLED;
            case "trident":
                return () -> com.canoestudio.retrofuturecore.api.aquatic
                        .AquaticContentBridge.item("trident") != null;
            default:
                throw new JsonSyntaxException("Unknown RetrofutureCore feature: " + feature);
        }
    }
}
