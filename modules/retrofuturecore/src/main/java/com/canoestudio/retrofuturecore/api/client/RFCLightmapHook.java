package com.canoestudio.retrofuturecore.api.client;

@FunctionalInterface
public interface RFCLightmapHook {
    void modify(int[] colors, float partialTicks);
}
