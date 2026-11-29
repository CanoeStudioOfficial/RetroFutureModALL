package com.canoestudio.retrofuturethewildupdate;

import com.canoestudio.retrofuturethewildupdate.potion.PotionDarkness;
import net.minecraft.potion.Potion;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class WildPotions {
    public static final Potion DARKNESS =
            new PotionDarkness().setRegistryName(Tags.MOD_ID, "darkness");

    private WildPotions() {
    }

    @SubscribeEvent
    public static void register(RegistryEvent.Register<Potion> event) {
        event.getRegistry().register(DARKNESS);
    }
}
