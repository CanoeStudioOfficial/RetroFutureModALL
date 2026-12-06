package com.canoestudio.retrofuturelushcave.terrain.core;

public final class Rules {
    private Rules() {
    }

    public static final int V118 = 118;
    public static final int V119 = 119;
    public static final int V120 = 120;
    public static final int V121 = 121;

    public static String name(int rules) {
        switch (rules) {
            case V119:
                return "1.19.2";
            case V120:
                return "1.20.1";
            case V121:
                return "1.21.11";
            default:
                return "1.18.2";
        }
    }
}
