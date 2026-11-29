/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonSyntaxException
 *  net.minecraft.util.JsonUtils
 *  net.minecraftforge.common.crafting.IConditionFactory
 *  net.minecraftforge.common.crafting.JsonContext
 */
package xy177.farmersfuturedelight.common.advancement;

import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import java.util.function.BooleanSupplier;
import net.minecraft.util.JsonUtils;
import net.minecraftforge.common.crafting.IConditionFactory;
import net.minecraftforge.common.crafting.JsonContext;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.registry.FFDEntities;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public final class FFDFeatureConditionFactory
implements IConditionFactory {
    public BooleanSupplier parse(JsonContext context, JsonObject json) {
        String feature;
        switch (feature = JsonUtils.func_151200_h((JsonObject)json, (String)"feature")) {
            case "axolotl": {
                return FFDEntities::isLocalAxolotlEnabled;
            }
            case "copper": {
                return FFDItems::isCopperEnabled;
            }
            case "goat": {
                return FFDItems::isGoatEnabled;
            }
            case "powder_snow": {
                return FFDItems::isPowderSnowEnabled;
            }
            case "fish": {
                return () -> FFDEntities.isLocalCodEnabled() || FFDEntities.isLocalSalmonEnabled() || FFDEntities.isLocalPufferfishEnabled() || FFDEntities.isLocalTropicalFishEnabled();
            }
            case "honey": {
                return FFDItems::isHoneyEnabled;
            }
            case "target": {
                return () -> FFDItems.isItemRegistered(FFDItems.TARGET);
            }
            case "ancient_debris": {
                return () -> FFDItems.isItemRegistered(FFDItems.ANCIENT_DEBRIS);
            }
            case "netherite": {
                return () -> FFDItems.isItemRegistered(FFDItems.NETHERITE_CHESTPLATE);
            }
            case "crying_obsidian": {
                return () -> FFDItems.isItemRegistered(FFDItems.CRYING_OBSIDIAN);
            }
            case "lodestone": {
                return () -> FFDItems.isItemRegistered(FFDItems.LODESTONE);
            }
            case "respawn_anchor": {
                return () -> FFDItems.isItemRegistered(FFDItems.RESPAWN_ANCHOR);
            }
            case "strider": {
                return () -> FFDEntities.isLocalStriderEnabled() && FFDItems.isItemRegistered(FFDItems.WARPED_FUNGUS_ON_A_STICK);
            }
            case "piglin": {
                return FFDEntities::isLocalPiglinEnabled;
            }
            case "modern_nether": {
                return () -> FFDConfig.modernNetherGenerationMode != FFDConfig.FeatureMode.DISABLED;
            }
            case "bastion": {
                return () -> FFDConfig.bastionRemnantMode != FFDConfig.FeatureMode.DISABLED;
            }
            case "trident": {
                return () -> FFDItems.isItemRegistered(FFDItems.TRIDENT);
            }
        }
        throw new JsonSyntaxException("Unknown Farmer's Future Delight feature: " + feature);
    }
}

