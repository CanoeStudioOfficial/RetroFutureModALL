package com.canoestudio.retrofuturecore.core;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import com.canoestudio.retrofuturecore.api.client.RFCLightmapHook;

public final class RFCLightmapHooks {
    private static final List<RFCLightmapHook> HOOKS =
            new CopyOnWriteArrayList<>();

    private RFCLightmapHooks() {
    }

    public static void register(RFCLightmapHook hook) {
        if (hook != null && !HOOKS.contains(hook)) {
            HOOKS.add(hook);
        }
    }

    public static void unregister(RFCLightmapHook hook) {
        HOOKS.remove(hook);
    }

    public static void apply(int[] colors, float partialTicks) {
        if (colors == null || HOOKS.isEmpty()) {
            return;
        }
        for (RFCLightmapHook hook : HOOKS) {
            hook.modify(colors, partialTicks);
        }
    }
}
