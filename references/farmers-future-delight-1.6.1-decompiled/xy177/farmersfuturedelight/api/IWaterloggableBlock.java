/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.state.IBlockState
 */
package xy177.farmersfuturedelight.api;

import net.minecraft.block.state.IBlockState;

public interface IWaterloggableBlock {
    public boolean isWaterloggedState(IBlockState var1);

    public IBlockState setWaterloggedState(IBlockState var1, boolean var2);
}

