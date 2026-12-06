package com.canoestudio.retrofuturevillageandpillage.block;

import net.minecraft.tileentity.BannerPattern;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class BannerPatterns {

    public static final int NONE = 0;

    public static final int MAX_PATTERNS = 6;

    private static final BannerPattern[] SPECIAL = {
            BannerPattern.CREEPER,
            BannerPattern.SKULL,
            BannerPattern.FLOWER,
            BannerPattern.MOJANG,
    };

    private static final BannerPattern[] ORDER;

    public static final int FREE_COUNT;

    static {
        List<BannerPattern> order = new ArrayList<BannerPattern>();
        List<BannerPattern> special = new ArrayList<BannerPattern>();

        // The Globe, when there is one, leads the special patterns as in 1.14's enum. Asking for it
        // here is what guarantees it is in the enum before this list is built - see GlobePattern.
        BannerPattern globe = com.canoestudio.retrofuturevillageandpillage.flora.GlobePattern.globe();
        if (globe != null) {
            special.add(globe);
        }
        special.addAll(Arrays.asList(SPECIAL));

        order.add(BannerPattern.BASE);

        for (BannerPattern pattern : BannerPattern.values()) {
            if (pattern != BannerPattern.BASE && !special.contains(pattern)) {
                order.add(pattern);
            }
        }

        FREE_COUNT = order.size() - 1;
        order.addAll(special);

        ORDER = order.toArray(new BannerPattern[order.size()]);
    }

    private BannerPatterns() {
    }

    public static int count() {
        return ORDER.length;
    }

    public static BannerPattern byIndex(int index) {
        return index >= 0 && index < ORDER.length ? ORDER[index] : BannerPattern.BASE;
    }

    public static int indexOf(BannerPattern pattern) {
        for (int i = 0; i < ORDER.length; i++) {
            if (ORDER[i] == pattern) {
                return i;
            }
        }

        return NONE;
    }

    public static boolean isFree(int index) {
        return index > NONE && index <= FREE_COUNT;
    }
}
