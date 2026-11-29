package com.canoestudio.retrofuturecore.common.item;

import net.minecraft.nbt.NBTTagCompound;

public interface RFCMapDecorationData {
    NBTTagCompound rfc$getDecorations();

    void rfc$setDecorations(NBTTagCompound decorations);

    RFCMapBanners rfc$getBanners();

    void rfc$setBanners(RFCMapBanners banners);
}
