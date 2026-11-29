package com.canoestudio.retrofuturethewildupdate;

import net.minecraft.enchantment.Enchantment;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import com.canoestudio.retrofuturethewildupdate.common.enchantment
        .EnchantmentSwiftSneak;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class WildEnchantments {
    public static final Enchantment SWIFT_SNEAK =
            new EnchantmentSwiftSneak();

    private WildEnchantments() {
    }

    @SubscribeEvent
    public static void register(
            RegistryEvent.Register<Enchantment> event) {
        if (!event.getRegistry().containsKey(
                SWIFT_SNEAK.getRegistryName())) {
            event.getRegistry().register(SWIFT_SNEAK);
        }
    }
}
