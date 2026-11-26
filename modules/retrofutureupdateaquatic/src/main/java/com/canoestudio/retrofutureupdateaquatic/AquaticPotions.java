package com.canoestudio.retrofutureupdateaquatic;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.event.RegistryEvent.MissingMappings;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class AquaticPotions {
    public static final AquaticPotion CONDUIT_POWER = potion("conduit_power", 0x1DC2D1);
    public static final AquaticPotion DOLPHINS_GRACE = potion("dolphins_grace", 0x88A3BE);

    private AquaticPotions() {
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void register(RegistryEvent.Register<net.minecraft.potion.Potion> event) {
        if (!event.getRegistry().containsKey(CONDUIT_POWER.getRegistryName())) {
            event.getRegistry().register(CONDUIT_POWER);
        }
        if (!event.getRegistry().containsKey(DOLPHINS_GRACE.getRegistryName())) {
            event.getRegistry().register(DOLPHINS_GRACE);
        }
    }

    @SubscribeEvent
    public static void remapLegacyPotionIds(MissingMappings<net.minecraft.potion.Potion> event) {
        for (MissingMappings.Mapping<net.minecraft.potion.Potion> mapping : event.getAllMappings()) {
            if (new ResourceLocation("farmers_future_delight", "conduit_power").equals(mapping.key)
                    && ForgeRegistries.POTIONS.containsKey(CONDUIT_POWER.getRegistryName())) {
                mapping.remap(CONDUIT_POWER);
            } else if (new ResourceLocation("farmers_future_delight", "dolphins_grace").equals(mapping.key)
                    && ForgeRegistries.POTIONS.containsKey(DOLPHINS_GRACE.getRegistryName())) {
                mapping.remap(DOLPHINS_GRACE);
            }
        }
    }

    private static AquaticPotion potion(String path, int color) {
        return new AquaticPotion(path, color);
    }
}
