/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterators
 *  com.google.common.collect.Lists
 *  net.minecraft.enchantment.Enchantment
 *  net.minecraft.enchantment.Enchantment$Rarity
 *  net.minecraft.enchantment.EnchantmentHelper
 *  net.minecraft.enchantment.EnumEnchantmentType
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.registry.RegistryNamespaced
 */
package xy177.farmersfuturedelight.common.enchantment;

import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.registry.RegistryNamespaced;
import xy177.farmersfuturedelight.common.registry.FFDEnchantments;

public final class EnchantmentSwiftSneak
extends Enchantment {
    public EnchantmentSwiftSneak() {
        super(Enchantment.Rarity.VERY_RARE, EnumEnchantmentType.ARMOR_LEGS, new EntityEquipmentSlot[]{EntityEquipmentSlot.LEGS});
        this.setRegistryName("farmers_future_delight", "swift_sneak");
        this.func_77322_b("farmers_future_delight.swift_sneak");
    }

    public int func_77325_b() {
        return 3;
    }

    public int func_77321_a(int level) {
        return 25 * level;
    }

    public int func_77317_b(int level) {
        return this.func_77321_a(level) + 50;
    }

    public boolean func_185261_e() {
        return true;
    }

    public static Iterator<Enchantment> discoverable(RegistryNamespaced<ResourceLocation, Enchantment> registry) {
        return Iterators.filter((Iterator)registry.iterator(), enchantment -> !(enchantment instanceof EnchantmentSwiftSneak));
    }

    public static Object randomTrade(RegistryNamespaced<ResourceLocation, Enchantment> registry, Random random) {
        ArrayList choices = Lists.newArrayList(EnchantmentSwiftSneak.discoverable(registry));
        return choices.get(random.nextInt(choices.size()));
    }

    public static float sneakingSpeed(EntityPlayer player) {
        int level = EnchantmentHelper.func_77506_a((Enchantment)FFDEnchantments.SWIFT_SNEAK, (ItemStack)player.func_184582_a(EntityEquipmentSlot.LEGS));
        return MathHelper.func_76131_a((float)(0.3f + 0.15f * (float)level), (float)0.0f, (float)1.0f);
    }
}

