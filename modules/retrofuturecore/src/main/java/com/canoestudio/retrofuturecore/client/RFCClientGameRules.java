package com.canoestudio.retrofuturecore.client;

public final class RFCClientGameRules {
    private static boolean immediateRespawn;

    private RFCClientGameRules() {
    }

    public static boolean immediateRespawn() {
        return immediateRespawn;
    }

    public static void setImmediateRespawn(boolean enabled) {
        immediateRespawn = enabled;
    }
}
