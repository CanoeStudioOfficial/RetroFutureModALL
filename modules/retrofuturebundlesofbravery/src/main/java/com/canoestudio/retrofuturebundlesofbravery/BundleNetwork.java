package com.canoestudio.retrofuturebundlesofbravery;

import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.relauncher.Side;

public final class BundleNetwork {
    private static final SimpleNetworkWrapper CHANNEL =
            NetworkRegistry.INSTANCE.newSimpleChannel(
                    Tags.MOD_ID + ":bundles");
    private static boolean initialized;

    private BundleNetwork() {
    }

    public static void init() {
        if (!initialized) {
            initialized = true;
            CHANNEL.registerMessage(PacketBundleScroll.Handler.class,
                    PacketBundleScroll.class, 0, Side.SERVER);
        }
    }

    public static void sendScroll(int window, int slot, int selection) {
        CHANNEL.sendToServer(
                new PacketBundleScroll(window, slot, selection));
    }
}
