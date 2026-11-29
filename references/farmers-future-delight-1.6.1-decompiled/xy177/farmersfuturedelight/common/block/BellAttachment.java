/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.IStringSerializable
 */
package xy177.farmersfuturedelight.common.block;

import net.minecraft.util.IStringSerializable;

public enum BellAttachment implements IStringSerializable
{
    FLOOR("floor"),
    CEILING("ceiling"),
    SINGLE_WALL("single_wall"),
    DOUBLE_WALL("double_wall");

    private final String name;

    private BellAttachment(String name) {
        this.name = name;
    }

    public String func_176610_l() {
        return this.name;
    }
}

