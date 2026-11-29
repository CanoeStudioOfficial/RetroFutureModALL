/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.launchwrapper.Launch
 *  net.minecraft.launchwrapper.LaunchClassLoader
 */
package xy177.farmersfuturedelight.bootstrap;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import net.minecraft.launchwrapper.Launch;
import net.minecraft.launchwrapper.LaunchClassLoader;

final class FFDMixinHeightCompat {
    private FFDMixinHeightCompat() {
    }

    static void register(LaunchClassLoader classLoader) {
        Class<?> environmentType;
        if (Boolean.TRUE.equals(Launch.blackboard.get("ffd.mixinHeightExtension"))) {
            return;
        }
        if (classLoader.getResource("github/kasuminova/stellarcore/mixin/minecraft/world_pos_judgement/MixinWorld.class") == null && classLoader.getResource("org/embeddedt/vintagefix/mixin/chunk_access/ChunkMixin.class") == null) {
            return;
        }
        try {
            environmentType = Class.forName("org.spongepowered.asm.mixin.MixinEnvironment", false, (ClassLoader)classLoader);
        }
        catch (ClassNotFoundException exception) {
            return;
        }
        try {
            Object environment = environmentType.getMethod("getCurrentEnvironment", new Class[0]).invoke(null, new Object[0]);
            Object transformer = environmentType.getMethod("getActiveTransformer", new Class[0]).invoke(environment, new Object[0]);
            if (transformer == null) {
                return;
            }
            Class<?> transformerType = Class.forName("org.spongepowered.asm.mixin.transformer.IMixinTransformer", false, (ClassLoader)classLoader);
            Object extensions = transformerType.getMethod("getExtensions", new Class[0]).invoke(transformer, new Object[0]);
            Class<?> extensionType = Class.forName("org.spongepowered.asm.mixin.transformer.ext.IExtension", false, (ClassLoader)classLoader);
            Class<?> contextType = Class.forName("org.spongepowered.asm.mixin.transformer.ext.ITargetClassContext", false, (ClassLoader)classLoader);
            Method getClassNode = contextType.getMethod("getClassNode", new Class[0]);
            Method repair = Class.forName("xy177.farmersfuturedelight.core.FFDHeightTransformer", false, (ClassLoader)classLoader).getMethod("repairMixedHeightOverrides", Object.class);
            Object extension = Proxy.newProxyInstance((ClassLoader)classLoader, new Class[]{extensionType}, (proxy, method, arguments) -> {
                if ("checkActive".equals(method.getName())) {
                    return Boolean.TRUE;
                }
                if ("postApply".equals(method.getName())) {
                    repair.invoke(null, getClassNode.invoke(arguments[0], new Object[0]));
                } else {
                    if ("toString".equals(method.getName())) {
                        return "FFD extended-height mixin compatibility";
                    }
                    if ("hashCode".equals(method.getName())) {
                        return System.identityHashCode(proxy);
                    }
                    if ("equals".equals(method.getName())) {
                        return proxy == arguments[0];
                    }
                }
                return null;
            });
            extensions.getClass().getMethod("add", extensionType).invoke(extensions, extension);
            extensions.getClass().getMethod("select", environmentType).invoke(extensions, environment);
            Launch.blackboard.put("ffd.mixinHeightExtension", Boolean.TRUE);
        }
        catch (InvocationTargetException exception) {
            throw new IllegalStateException("Unable to register Mixin height compatibility", exception.getCause());
        }
        catch (LinkageError | ReflectiveOperationException exception) {
            throw new IllegalStateException("Unable to register Mixin height compatibility", exception);
        }
    }
}

