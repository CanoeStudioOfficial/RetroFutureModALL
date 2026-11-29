/*
 * Decompiled with CFR 0.152.
 */
package xy177.farmersfuturedelight.common.block;

public interface IBlockWoodSign {
    public String getWoodName();

    default public boolean isNetherWood() {
        return "crimson".equals(this.getWoodName()) || "warped".equals(this.getWoodName());
    }
}

