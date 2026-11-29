/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.launchwrapper.IClassTransformer
 *  net.minecraft.launchwrapper.ITweaker
 *  net.minecraft.launchwrapper.Launch
 *  net.minecraft.launchwrapper.LaunchClassLoader
 */
package xy177.farmersfuturedelight.bootstrap;

import java.io.File;
import java.lang.reflect.Field;
import java.util.List;
import net.minecraft.launchwrapper.IClassTransformer;
import net.minecraft.launchwrapper.ITweaker;
import net.minecraft.launchwrapper.Launch;
import net.minecraft.launchwrapper.LaunchClassLoader;
import xy177.farmersfuturedelight.bootstrap.FFDEarlyTweaker;
import xy177.farmersfuturedelight.bootstrap.FFDMixinHeightCompat;

public final class FFDLateTweaker
implements ITweaker {
    private static final String HEIGHT_TRANSFORMER = "xy177.farmersfuturedelight.core.FFDHeightTransformer";

    public void acceptOptions(List<String> args, File gameDir, File assetsDir, String profile) {
    }

    public void injectIntoClassLoader(LaunchClassLoader classLoader) {
        if (Boolean.TRUE.equals(Launch.blackboard.get("ffd.cleanMixActive"))) {
            FFDEarlyTweaker.reloadCleanMixAlfheimMixins(classLoader);
        }
        FFDLateTweaker.registerTransformerIfMissing(classLoader, HEIGHT_TRANSFORMER);
        FFDMixinHeightCompat.register(classLoader);
        FFDLateTweaker.registerTransformerIfMissing(classLoader, "xy177.farmersfuturedelight.core.FFDSoulFireTransformer");
        FFDLateTweaker.registerTransformerIfMissing(classLoader, "xy177.farmersfuturedelight.core.FFDMansionAllayTransformer");
        FFDLateTweaker.registerTransformerIfMissing(classLoader, "xy177.farmersfuturedelight.core.FFDCreativeInventoryTransformer");
        FFDLateTweaker.registerTransformerIfMissing(classLoader, "xy177.farmersfuturedelight.core.FFDMenuTransformer");
        FFDLateTweaker.registerTransformerIfMissing(classLoader, "xy177.farmersfuturedelight.core.FFDArmorTrimTransformer");
        FFDLateTweaker.registerTransformerIfMissing(classLoader, "xy177.farmersfuturedelight.core.FFDRabbitJumpTransformer");
        FFDLateTweaker.registerTransformerIfMissing(classLoader, "xy177.farmersfuturedelight.core.FFDWallTransformer");
        FFDLateTweaker.registerTransformerIfMissing(classLoader, "xy177.farmersfuturedelight.core.FFDFunctionPermissionTransformer");
        FFDLateTweaker.registerTransformerIfMissing(classLoader, "xy177.farmersfuturedelight.core.FFDCommandPermissionTransformer");
        FFDLateTweaker.registerTransformerIfMissing(classLoader, "xy177.farmersfuturedelight.core.FFDVanillaAdvancementTransformer");
        FFDLateTweaker.registerTransformerIfMissing(classLoader, "xy177.farmersfuturedelight.core.FFDToroQuestSpawnTransformer");
        if (!Boolean.TRUE.equals(Launch.blackboard.get("ffd.cleanMixActive"))) {
            FFDLateTweaker.moveAfterDeobfuscation(classLoader);
            FFDEarlyTweaker.refreshMixinTransformerDelegation(classLoader);
        }
    }

    private static void registerTransformerIfMissing(LaunchClassLoader classLoader, String name) {
        for (IClassTransformer transformer : classLoader.getTransformers()) {
            if (!FFDLateTweaker.isTransformer(transformer, name)) continue;
            return;
        }
        classLoader.registerTransformer(name);
    }

    private static boolean isTransformer(IClassTransformer transformer, String name) {
        String registeredName = transformer.getClass().getName();
        return name.equals(registeredName) || ("$wrapper." + name).equals(registeredName);
    }

    public String getLaunchTarget() {
        return "";
    }

    public String[] getLaunchArguments() {
        return new String[0];
    }

    private static void moveAfterDeobfuscation(LaunchClassLoader classLoader) {
        List transformers = classLoader.getTransformers();
        IClassTransformer heightTransformer = null;
        int heightIndex = -1;
        int deobfuscationIndex = -1;
        for (int index = 0; index < transformers.size(); ++index) {
            IClassTransformer transformer = (IClassTransformer)transformers.get(index);
            if (FFDLateTweaker.isTransformer(transformer, HEIGHT_TRANSFORMER)) {
                heightTransformer = transformer;
                heightIndex = index;
            }
            if (!"net.minecraftforge.fml.common.asm.transformers.DeobfuscationTransformer".equals(transformer.getClass().getName())) continue;
            deobfuscationIndex = index;
        }
        if (heightTransformer == null) {
            throw new IllegalStateException("FFD height transformer was not registered");
        }
        if (deobfuscationIndex < 0) {
            throw new IllegalStateException("FML deobfuscation transformer was not registered");
        }
        if (heightIndex == deobfuscationIndex + 1) {
            return;
        }
        FFDLateTweaker.moveAfterDeobfuscation(FFDLateTweaker.mutableTransformers(classLoader), heightTransformer);
    }

    private static List<IClassTransformer> mutableTransformers(LaunchClassLoader classLoader) {
        List exposed = classLoader.getTransformers();
        if (!exposed.isEmpty()) {
            try {
                exposed.set(0, exposed.get(0));
                return exposed;
            }
            catch (UnsupportedOperationException unsupportedOperationException) {
                // empty catch block
            }
        }
        try {
            Field field = LaunchClassLoader.class.getDeclaredField("transformers");
            field.setAccessible(true);
            return (List)field.get(classLoader);
        }
        catch (ReflectiveOperationException exception) {
            throw new IllegalStateException("Unable to access LaunchWrapper transformers", exception);
        }
    }

    private static void moveAfterDeobfuscation(List<IClassTransformer> transformers, IClassTransformer heightTransformer) {
        for (IClassTransformer transformer : transformers) {
            if (transformer == heightTransformer || !FFDLateTweaker.isTransformer(transformer, HEIGHT_TRANSFORMER)) continue;
            throw new IllegalStateException("FFD height transformer was registered twice");
        }
        transformers.remove(heightTransformer);
        for (int index = 0; index < transformers.size(); ++index) {
            if (!"net.minecraftforge.fml.common.asm.transformers.DeobfuscationTransformer".equals(transformers.get(index).getClass().getName())) continue;
            transformers.add(index + 1, heightTransformer);
            return;
        }
        throw new IllegalStateException("FML deobfuscation transformer was not registered");
    }
}

