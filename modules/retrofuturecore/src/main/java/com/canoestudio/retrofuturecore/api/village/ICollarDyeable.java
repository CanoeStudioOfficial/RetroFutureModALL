package com.canoestudio.retrofuturecore.api.village;

import net.minecraft.item.EnumDyeColor;
import net.minecraft.entity.player.EntityPlayer;

public interface ICollarDyeable {
    EnumDyeColor rfcGetCollarColor();

    void rfcSetCollarColor(EnumDyeColor color);

    boolean rfcCanDye(EntityPlayer player);
}
