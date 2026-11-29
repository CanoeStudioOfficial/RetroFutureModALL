package com.canoestudio.retrofuturecore.common.enchantment;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.registry.RegistryNamespaced;

public final class RFCModernEnchantmentFilter {
    private RFCModernEnchantmentFilter() {
    }

    public static Iterator<Enchantment> discoverable(
            RegistryNamespaced<ResourceLocation, Enchantment> registry) {
        List<Enchantment> result = new ArrayList<>();
        for (Enchantment enchantment : registry) {
            if (!isSwiftSneak(enchantment)) {
                result.add(enchantment);
            }
        }
        return result.iterator();
    }

    public static Object randomTrade(
            RegistryNamespaced<ResourceLocation, Enchantment> registry,
            Random random) {
        List<Enchantment> choices = new ArrayList<>();
        for (Enchantment enchantment : registry) {
            if (!isSwiftSneak(enchantment)) {
                choices.add(enchantment);
            }
        }
        if (choices.isEmpty()) {
            return null;
        }
        return choices.get(random.nextInt(choices.size()));
    }

    private static boolean isSwiftSneak(Enchantment enchantment) {
        ResourceLocation id = enchantment.getRegistryName();
        return id != null && "swift_sneak".equals(id.getPath());
    }
}
