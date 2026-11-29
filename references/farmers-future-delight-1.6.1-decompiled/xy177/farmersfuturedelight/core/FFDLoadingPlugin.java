/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.launchwrapper.IClassTransformer
 *  net.minecraft.launchwrapper.Launch
 *  net.minecraftforge.fml.relauncher.IFMLLoadingPlugin
 *  net.minecraftforge.fml.relauncher.IFMLLoadingPlugin$MCVersion
 *  net.minecraftforge.fml.relauncher.IFMLLoadingPlugin$Name
 *  net.minecraftforge.fml.relauncher.IFMLLoadingPlugin$SortingIndex
 *  net.minecraftforge.fml.relauncher.IFMLLoadingPlugin$TransformerExclusions
 */
package xy177.farmersfuturedelight.core;

import java.util.ArrayList;
import java.util.Map;
import net.minecraft.launchwrapper.IClassTransformer;
import net.minecraft.launchwrapper.Launch;
import net.minecraftforge.fml.relauncher.IFMLLoadingPlugin;
import xy177.farmersfuturedelight.core.FFDArmorTrimTransformer;
import xy177.farmersfuturedelight.core.FFDCommandPermissionTransformer;
import xy177.farmersfuturedelight.core.FFDCreativeInventoryTransformer;
import xy177.farmersfuturedelight.core.FFDFunctionPermissionTransformer;
import xy177.farmersfuturedelight.core.FFDHeightTransformer;
import xy177.farmersfuturedelight.core.FFDMansionAllayTransformer;
import xy177.farmersfuturedelight.core.FFDMenuTransformer;
import xy177.farmersfuturedelight.core.FFDRabbitJumpTransformer;
import xy177.farmersfuturedelight.core.FFDSoulFireTransformer;
import xy177.farmersfuturedelight.core.FFDToroQuestSpawnTransformer;
import xy177.farmersfuturedelight.core.FFDVanillaAdvancementTransformer;
import xy177.farmersfuturedelight.core.FFDWallTransformer;

@IFMLLoadingPlugin.Name(value="Farmer's Future Delight Height Core")
@IFMLLoadingPlugin.MCVersion(value="1.12.2")
@IFMLLoadingPlugin.SortingIndex(value=1001)
@IFMLLoadingPlugin.TransformerExclusions(value={"xy177.farmersfuturedelight.core"})
public final class FFDLoadingPlugin
implements IFMLLoadingPlugin {
    public String[] getASMTransformerClass() {
        if (Boolean.TRUE.equals(Launch.blackboard.get("ffd.cleanMixActive"))) {
            return FFDLoadingPlugin.missingTransformers(new String[]{FFDSoulFireTransformer.class.getName(), FFDMansionAllayTransformer.class.getName(), FFDRabbitJumpTransformer.class.getName(), FFDWallTransformer.class.getName(), FFDCreativeInventoryTransformer.class.getName(), FFDMenuTransformer.class.getName(), FFDArmorTrimTransformer.class.getName(), FFDFunctionPermissionTransformer.class.getName(), FFDCommandPermissionTransformer.class.getName(), FFDVanillaAdvancementTransformer.class.getName(), FFDToroQuestSpawnTransformer.class.getName()});
        }
        return FFDLoadingPlugin.missingTransformers(new String[]{FFDSoulFireTransformer.class.getName(), FFDHeightTransformer.class.getName(), FFDMansionAllayTransformer.class.getName(), FFDRabbitJumpTransformer.class.getName(), FFDWallTransformer.class.getName(), FFDCreativeInventoryTransformer.class.getName(), FFDMenuTransformer.class.getName(), FFDArmorTrimTransformer.class.getName(), FFDFunctionPermissionTransformer.class.getName(), FFDCommandPermissionTransformer.class.getName(), FFDVanillaAdvancementTransformer.class.getName(), FFDToroQuestSpawnTransformer.class.getName()});
    }

    private static String[] missingTransformers(String[] names) {
        ArrayList<String> missing = new ArrayList<String>();
        for (String name : names) {
            boolean registered = false;
            for (IClassTransformer transformer : Launch.classLoader.getTransformers()) {
                String registeredName = transformer.getClass().getName();
                if (!name.equals(registeredName) && !("$wrapper." + name).equals(registeredName)) continue;
                registered = true;
                break;
            }
            if (registered) continue;
            missing.add(name);
        }
        return missing.toArray(new String[0]);
    }

    public String getModContainerClass() {
        return null;
    }

    public String getSetupClass() {
        return null;
    }

    public void injectData(Map<String, Object> data) {
    }

    public String getAccessTransformerClass() {
        return null;
    }
}

