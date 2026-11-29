/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.IStringSerializable
 */
package xy177.farmersfuturedelight.common.block;

import net.minecraft.util.IStringSerializable;

public enum DripleafTilt implements IStringSerializable
{
    NONE("none"),
    UNSTABLE("unstable"),
    PARTIAL("partial"),
    FULL("full");

    private final String name;

    private DripleafTilt(String name) {
        this.name = name;
    }

    public String func_176610_l() {
        return this.name;
    }
}

