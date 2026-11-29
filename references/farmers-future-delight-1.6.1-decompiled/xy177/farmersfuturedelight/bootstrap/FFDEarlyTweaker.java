/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.launchwrapper.IClassTransformer
 *  net.minecraft.launchwrapper.ITweaker
 *  net.minecraft.launchwrapper.Launch
 *  net.minecraft.launchwrapper.LaunchClassLoader
 *  net.minecraftforge.fml.relauncher.CoreModManager
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.bootstrap;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.JarURLConnection;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.launchwrapper.IClassTransformer;
import net.minecraft.launchwrapper.ITweaker;
import net.minecraft.launchwrapper.Launch;
import net.minecraft.launchwrapper.LaunchClassLoader;
import net.minecraftforge.fml.relauncher.CoreModManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class FFDEarlyTweaker
implements ITweaker {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Height Core");
    private static final String ALFHEIM_TRANSFORMER = "xy177.farmersfuturedelight.core.FFDAlfheimCompatTransformer";
    private static final String[] ALFHEIM_MIXINS = new String[]{"dev.redstudio.alfheim.mixin.WorldMixin", "dev.redstudio.alfheim.mixin.ChunkMixin", "dev.redstudio.alfheim.mixin.ChunkCacheMixin"};
    private static final String LATE_TWEAKER = "xy177.farmersfuturedelight.bootstrap.FFDLateTweaker";

    public void acceptOptions(List<String> args, File gameDir, File assetsDir, String profile) {
    }

    public void injectIntoClassLoader(LaunchClassLoader classLoader) {
        List tweakClasses;
        FFDEarlyTweaker.ensureModDiscovery();
        boolean cleanMix = FFDEarlyTweaker.isCleanMix(classLoader);
        if (!cleanMix) {
            FFDEarlyTweaker.preloadLateTweaker();
            if (FFDEarlyTweaker.class.getClassLoader() != classLoader) {
                FFDEarlyTweaker.detachSourceFromParent(classLoader);
                FFDEarlyTweaker.attachSourceToLaunchClassLoader(classLoader);
            }
        }
        Launch.blackboard.put("ffd.cleanMixActive", cleanMix);
        classLoader.addTransformerExclusion("xy177.farmersfuturedelight.core");
        if (!cleanMix) {
            FFDEarlyTweaker.registerLateTweakerSorting();
            classLoader.registerTransformer(ALFHEIM_TRANSFORMER);
        }
        if (!(tweakClasses = (List)Launch.blackboard.get("TweakClasses")).contains(LATE_TWEAKER)) {
            tweakClasses.add(LATE_TWEAKER);
        }
    }

    private static void registerLateTweakerSorting() {
        try {
            Field sortingField = CoreModManager.class.getDeclaredField("tweakSorting");
            sortingField.setAccessible(true);
            Map sorting = (Map)sortingField.get(null);
            sorting.put(LATE_TWEAKER, 1002);
        }
        catch (ReflectiveOperationException exception) {
            throw new IllegalStateException("Unable to order Farmer's Future Delight late tweaker", exception);
        }
    }

    private static void ensureModDiscovery() {
        File source = FFDEarlyTweaker.findSourceJar();
        if (source == null || !source.isFile()) {
            return;
        }
        String fileName = source.getName();
        while (CoreModManager.getIgnoredMods().remove(fileName)) {
        }
        List candidates = CoreModManager.getReparseableCoremods();
        if (Boolean.TRUE.equals(Launch.blackboard.get("fml.deobfuscatedEnvironment"))) {
            while (candidates.remove(fileName)) {
            }
        } else if (!candidates.contains(fileName)) {
            candidates.add(fileName);
        }
    }

    private static void preloadLateTweaker() {
        try {
            Class.forName(LATE_TWEAKER, true, FFDEarlyTweaker.class.getClassLoader());
            Class.forName("xy177.farmersfuturedelight.bootstrap.FFDMixinHeightCompat", true, FFDEarlyTweaker.class.getClassLoader());
        }
        catch (ClassNotFoundException exception) {
            throw new IllegalStateException("Unable to preload Farmer's Future Delight late tweaker", exception);
        }
    }

    private static File findSourceJar() {
        try {
            URL resource = FFDEarlyTweaker.class.getResource("FFDEarlyTweaker.class");
            if (resource != null && "jar".equalsIgnoreCase(resource.getProtocol())) {
                URL jarLocation = ((JarURLConnection)resource.openConnection()).getJarFileURL();
                return new File(jarLocation.toURI());
            }
            URL location = FFDEarlyTweaker.class.getProtectionDomain().getCodeSource().getLocation();
            if (location != null && "file".equalsIgnoreCase(location.getProtocol())) {
                return new File(location.toURI());
            }
            return null;
        }
        catch (IOException | URISyntaxException exception) {
            throw new IllegalStateException("Unable to locate Farmer's Future Delight jar", exception);
        }
    }

    private static void detachSourceFromParent(LaunchClassLoader classLoader) {
        ClassLoader parent = FFDEarlyTweaker.class.getClassLoader();
        File source = FFDEarlyTweaker.findSourceJar();
        if (!(parent instanceof URLClassLoader) || source == null || !source.isFile()) {
            return;
        }
        try {
            URL sourceUrl = source.toURI().toURL();
            Field ucpField = URLClassLoader.class.getDeclaredField("ucp");
            ucpField.setAccessible(true);
            Object ucp = ucpField.get(parent);
            try {
                Method disableCaches = ucp.getClass().getDeclaredMethod("disableAllLookupCaches", new Class[0]);
                disableCaches.setAccessible(true);
                disableCaches.invoke(null, new Object[0]);
            }
            catch (NoSuchMethodException disableCaches) {
                // empty catch block
            }
            FFDEarlyTweaker.removeUrl((Collection)FFDEarlyTweaker.field(ucp, "path").get(ucp), sourceUrl);
            try {
                FFDEarlyTweaker.removeUrl((Collection)FFDEarlyTweaker.field(ucp, "urls").get(ucp), sourceUrl);
            }
            catch (NoSuchFieldException exception) {
                FFDEarlyTweaker.removeUrl((Collection)FFDEarlyTweaker.field(ucp, "unopenedUrls").get(ucp), sourceUrl);
            }
            Set removed = Collections.newSetFromMap(new IdentityHashMap());
            List loaders = (List)FFDEarlyTweaker.field(ucp, "loaders").get(ucp);
            Iterator iterator = loaders.iterator();
            while (iterator.hasNext()) {
                Object loader = iterator.next();
                URL location = FFDEarlyTweaker.loaderLocation(loader);
                if (location == null || !location.sameFile(sourceUrl)) continue;
                removed.add(loader);
                iterator.remove();
            }
            Map loaderMap = (Map)FFDEarlyTweaker.field(ucp, "lmap").get(ucp);
            Iterator iterator2 = loaderMap.entrySet().iterator();
            while (iterator2.hasNext()) {
                if (!removed.contains(iterator2.next().getValue())) continue;
                iterator2.remove();
            }
        }
        catch (IOException | ReflectiveOperationException exception) {
            throw new IllegalStateException("Unable to detach Farmer's Future Delight jar", exception);
        }
    }

    private static void attachSourceToLaunchClassLoader(LaunchClassLoader classLoader) {
        File source = FFDEarlyTweaker.findSourceJar();
        if (source == null || !source.isFile()) {
            return;
        }
        try {
            classLoader.addURL(source.toURI().toURL());
        }
        catch (IOException exception) {
            throw new IllegalStateException("Unable to attach Farmer's Future Delight jar", exception);
        }
    }

    private static Field field(Object target, String name) throws NoSuchFieldException {
        Field field = target.getClass().getDeclaredField(name);
        field.setAccessible(true);
        return field;
    }

    private static void removeUrl(Collection<URL> urls, URL source) {
        Iterator<URL> iterator = urls.iterator();
        while (iterator.hasNext()) {
            if (!iterator.next().sameFile(source)) continue;
            iterator.remove();
        }
    }

    private static URL loaderLocation(Object loader) throws IllegalAccessException {
        for (String name : new String[]{"csu", "base"}) {
            for (Class<?> type = loader.getClass(); type != null; type = type.getSuperclass()) {
                try {
                    Field field = type.getDeclaredField(name);
                    field.setAccessible(true);
                    return (URL)field.get(loader);
                }
                catch (NoSuchFieldException noSuchFieldException) {
                    continue;
                }
            }
        }
        return null;
    }

    public String getLaunchTarget() {
        return "";
    }

    public String[] getLaunchArguments() {
        return new String[0];
    }

    private static boolean isCleanMix(LaunchClassLoader classLoader) {
        try {
            Class.forName("com.cleanroommc.cleanmix.service.CleanMixService", false, (ClassLoader)classLoader);
            return true;
        }
        catch (ClassNotFoundException | LinkageError exception) {
            return false;
        }
    }

    static void reloadCleanMixAlfheimMixins(LaunchClassLoader classLoader) {
        try {
            Class<?> transformerClass = Class.forName(ALFHEIM_TRANSFORMER, true, (ClassLoader)classLoader);
            IClassTransformer transformer = (IClassTransformer)transformerClass.getConstructor(new Class[0]).newInstance(new Object[0]);
            Class<?> classReaderClass = Class.forName("org.objectweb.asm.ClassReader", false, (ClassLoader)classLoader);
            Class<?> classVisitorClass = Class.forName("org.objectweb.asm.ClassVisitor", false, (ClassLoader)classLoader);
            Class<?> classNodeClass = Class.forName("org.objectweb.asm.tree.ClassNode", false, (ClassLoader)classLoader);
            Field mixinTransformerField = Class.forName("org.spongepowered.asm.mixin.transformer.Proxy", false, (ClassLoader)classLoader).getDeclaredField("transformer");
            mixinTransformerField.setAccessible(true);
            Object mixinTransformer = mixinTransformerField.get(null);
            Method reload = mixinTransformer.getClass().getMethod("reload", String.class, classNodeClass);
            Method getClassBytes = classLoader.getClass().getMethod("getClassBytes", String.class);
            Field resourceCache = FFDEarlyTweaker.findField(getClassBytes.getDeclaringClass(), "resourceCache");
            Map cache = (Map)resourceCache.get(classLoader);
            for (String mixinClass : ALFHEIM_MIXINS) {
                byte[] original = (byte[])getClassBytes.invoke((Object)classLoader, mixinClass);
                if (original == null) continue;
                byte[] patched = transformer.transform(mixinClass, mixinClass, original);
                cache.put(mixinClass, patched);
                Object classNode = classNodeClass.getConstructor(new Class[0]).newInstance(new Object[0]);
                Object classReader = classReaderClass.getConstructor(byte[].class).newInstance(new Object[]{patched});
                classReaderClass.getMethod("accept", classVisitorClass, Integer.TYPE).invoke(classReader, classNode, 0);
                if (FFDEarlyTweaker.replacePendingMixin(mixinTransformer, mixinClass, classNode)) continue;
                reload.invoke(mixinTransformer, mixinClass, classNode);
            }
        }
        catch (InvocationTargetException exception) {
            Throwable cause = exception.getCause();
            throw new IllegalStateException("Unable to reload Alfheim mixins for CleanMix", cause == null ? exception : cause);
        }
        catch (LinkageError | ReflectiveOperationException exception) {
            throw new IllegalStateException("Unable to reload Alfheim mixins for CleanMix", exception);
        }
    }

    private static boolean replacePendingMixin(Object mixinTransformer, String mixinClass, Object classNode) throws ReflectiveOperationException {
        Object processor = FFDEarlyTweaker.findField(mixinTransformer.getClass(), "processor").get(mixinTransformer);
        List configs = (List)FFDEarlyTweaker.findField(processor.getClass(), "configs").get(processor);
        for (Object config : configs) {
            List mixins = (List)FFDEarlyTweaker.findField(config.getClass(), "mixins").get(config);
            for (Object mixin : mixins) {
                Method getClassName = mixin.getClass().getDeclaredMethod("getClassName", new Class[0]);
                getClassName.setAccessible(true);
                String className = (String)getClassName.invoke(mixin, new Object[0]);
                if (!mixinClass.equals(className)) continue;
                Object pendingState = FFDEarlyTweaker.findField(mixin.getClass(), "pendingState").get(mixin);
                if (pendingState == null) {
                    return false;
                }
                FFDEarlyTweaker.findField(pendingState.getClass(), "classNode").set(pendingState, classNode);
                Method createClassNode = FFDEarlyTweaker.findMethod(pendingState.getClass(), "createClassNode", Integer.TYPE);
                Object validationClassNode = createClassNode.invoke(pendingState, 0);
                FFDEarlyTweaker.findField(pendingState.getClass(), "validationClassNode").set(pendingState, validationClassNode);
                return true;
            }
        }
        return false;
    }

    private static Field findField(Class<?> owner, String name) throws NoSuchFieldException {
        for (Class<?> type = owner; type != null; type = type.getSuperclass()) {
            try {
                Field field = type.getDeclaredField(name);
                field.setAccessible(true);
                return field;
            }
            catch (NoSuchFieldException noSuchFieldException) {
                continue;
            }
        }
        throw new NoSuchFieldException(name);
    }

    private static Method findMethod(Class<?> owner, String name, Class<?> ... parameterTypes) throws NoSuchMethodException {
        for (Class<?> type = owner; type != null; type = type.getSuperclass()) {
            try {
                Method method = type.getDeclaredMethod(name, parameterTypes);
                method.setAccessible(true);
                return method;
            }
            catch (NoSuchMethodException noSuchMethodException) {
                continue;
            }
        }
        throw new NoSuchMethodException(name);
    }

    static void refreshMixinTransformerDelegation(LaunchClassLoader classLoader) {
        try {
            Class<?> mixinService = Class.forName("org.spongepowered.asm.service.MixinService", false, (ClassLoader)classLoader);
            Object service = mixinService.getMethod("getService", new Class[0]).invoke(null, new Object[0]);
            Class<?> serviceInterface = Class.forName("org.spongepowered.asm.service.IMixinService", false, (ClassLoader)classLoader);
            Method getTransformerProvider = serviceInterface.getMethod("getTransformerProvider", new Class[0]);
            Object provider = getTransformerProvider.invoke(service, new Object[0]);
            Class<?> providerInterface = Class.forName("org.spongepowered.asm.service.ITransformerProvider", false, (ClassLoader)classLoader);
            providerInterface.getMethod("addTransformerExclusion", String.class).invoke(provider, "ffd.mixin.delegation.refresh");
        }
        catch (ClassNotFoundException exception) {
            return;
        }
        catch (LinkageError | ReflectiveOperationException exception) {
            LOGGER.warn("Unable to refresh Mixin transformer delegation", exception);
        }
    }
}

