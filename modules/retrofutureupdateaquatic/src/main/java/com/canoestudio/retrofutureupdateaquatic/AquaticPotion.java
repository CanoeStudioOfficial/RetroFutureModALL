package com.canoestudio.retrofutureupdateaquatic;

import net.minecraft.potion.Potion;

public final class AquaticPotion extends Potion {
    AquaticPotion(String name, int color) {
        super(false, color);
        setPotionName("effect." + Tags.MOD_ID + "." + name);
        setBeneficial();
        setRegistryName(Tags.MOD_ID, name);
    }
}
