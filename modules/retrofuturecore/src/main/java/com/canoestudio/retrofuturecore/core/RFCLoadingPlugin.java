package com.canoestudio.retrofuturecore.core;

import java.util.Map;
import net.minecraft.launchwrapper.Launch;
import net.minecraftforge.fml.relauncher.IFMLLoadingPlugin;

@IFMLLoadingPlugin.Name("RetrofutureCore Height Core")
@IFMLLoadingPlugin.MCVersion("1.12.2")
@IFMLLoadingPlugin.SortingIndex(1001)
@IFMLLoadingPlugin.TransformerExclusions("com.canoestudio.retrofuturecore.core")
public final class RFCLoadingPlugin implements IFMLLoadingPlugin {
    @Override
    public String[] getASMTransformerClass() {
        if (Boolean.TRUE.equals(Launch.blackboard.get("rfc.cleanMixActive"))) {
            return new String[] {
                    RFCSoulFireTransformer.class.getName(),
                    RFCRabbitJumpTransformer.class.getName(),
                    RFCEnderPearlTransformer.class.getName(),
                    RFCLegacyWallTransformer.class.getName(),
                    RFCBraveryTransformer.class.getName(),
                    RFCModernEnchantmentTransformer.class.getName(),
                    RFCCreativeInventoryTransformer.class.getName(),
                    RFCBlockRayTraceTransformer.class.getName(),
                    RFCBundleTransformer.class.getName(),
                    RFCBundleRenderTransformer.class.getName(),
                    RFCBraveryClientTransformer.class.getName(),
                    RFCLightmapTransformer.class.getName(),
                    RFCMenuTransformer.class.getName(),
                    RFCArmorTrimTransformer.class.getName(),
                    RFCArchaeologyTransformer.class.getName(),
                    RFCTrailsRulesTransformer.class.getName(),
                    RFCFunctionPermissionTransformer.class.getName(),
                    RFCCommandPermissionTransformer.class.getName(),
                    RFCMansionAllayTransformer.class.getName(),
                    RFCVanillaAdvancementTransformer.class.getName()
            };
        }
        return new String[] {
                RFCSoulFireTransformer.class.getName(),
                RFCHeightTransformer.class.getName(),
                RFCEnderPearlTransformer.class.getName(),
                RFCLegacyWallTransformer.class.getName(),
                RFCBraveryTransformer.class.getName(),
                RFCModernEnchantmentTransformer.class.getName(),
                RFCRabbitJumpTransformer.class.getName(),
                RFCCreativeInventoryTransformer.class.getName(),
                RFCBlockRayTraceTransformer.class.getName(),
                RFCBundleTransformer.class.getName(),
                RFCBundleRenderTransformer.class.getName(),
                RFCBraveryClientTransformer.class.getName(),
                RFCLightmapTransformer.class.getName(),
                RFCMenuTransformer.class.getName(),
                RFCArmorTrimTransformer.class.getName(),
                RFCArchaeologyTransformer.class.getName(),
                RFCTrailsRulesTransformer.class.getName(),
                RFCFunctionPermissionTransformer.class.getName(),
                RFCCommandPermissionTransformer.class.getName(),
                RFCMansionAllayTransformer.class.getName(),
                RFCVanillaAdvancementTransformer.class.getName()
        };
    }

    @Override
    public String getModContainerClass() {
        return null;
    }

    @Override
    public String getSetupClass() {
        return null;
    }

    @Override
    public void injectData(Map<String, Object> data) {
    }

    @Override
    public String getAccessTransformerClass() {
        return null;
    }
}
