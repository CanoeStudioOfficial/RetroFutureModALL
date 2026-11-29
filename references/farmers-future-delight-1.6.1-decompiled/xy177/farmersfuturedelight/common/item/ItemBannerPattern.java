/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.item.Item
 *  net.minecraft.tileentity.BannerPattern
 */
package xy177.farmersfuturedelight.common.item;

import net.minecraft.item.Item;
import net.minecraft.tileentity.BannerPattern;

public class ItemBannerPattern
extends Item {
    private final BannerPattern pattern;

    public ItemBannerPattern(BannerPattern pattern) {
        this.pattern = pattern;
        this.func_77625_d(1);
    }

    public BannerPattern getPattern() {
        return this.pattern;
    }
}

