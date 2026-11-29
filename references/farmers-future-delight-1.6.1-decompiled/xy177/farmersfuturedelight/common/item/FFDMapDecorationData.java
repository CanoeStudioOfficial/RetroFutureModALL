/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.NBTTagCompound
 */
package xy177.farmersfuturedelight.common.item;

import net.minecraft.nbt.NBTTagCompound;
import xy177.farmersfuturedelight.common.item.FFDMapBanners;

public interface FFDMapDecorationData {
    public NBTTagCompound ffd$getDecorations();

    public void ffd$setDecorations(NBTTagCompound var1);

    public FFDMapBanners ffd$getBanners();

    public void ffd$setBanners(FFDMapBanners var1);
}

