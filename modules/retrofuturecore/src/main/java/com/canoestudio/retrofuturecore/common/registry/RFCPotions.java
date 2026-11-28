package com.canoestudio.retrofuturecore.common.registry;

import net.minecraft.init.Items;
import net.minecraft.init.MobEffects;
import net.minecraft.init.PotionTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.PotionHelper;
import net.minecraft.potion.PotionType;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.common.RFCConfig;
import com.canoestudio.retrofuturecore.common.potion.PotionSlowFalling;

@Mod.EventBusSubscriber(modid = RetrofutureCore.MODID)
public final class RFCPotions {
    private static final ResourceLocation OE_TURTLE_MASTER =
            new ResourceLocation("oe", "turtle_master");
    private static final ResourceLocation OE_LONG_TURTLE_MASTER =
            new ResourceLocation("oe", "turtle_master_long");
    private static final ResourceLocation OE_STRONG_TURTLE_MASTER =
            new ResourceLocation("oe", "turtle_master_strong");
    private static final ResourceLocation PHANTOMS_SLOW_FALLING =
            new ResourceLocation("phantoms", "slow_falling");
    private static final ResourceLocation OE_DOLPHINS_GRACE =
            new ResourceLocation("oe", "dolphins_grace");
    private static final ResourceLocation OE_CONDUIT_POWER =
            new ResourceLocation("oe", "conduit_power");
    private static final ResourceLocation RFC_CONDUIT_POWER =
            new ResourceLocation("retrofutureupdateaquatic", "conduit_power");
    private static final ResourceLocation RFC_DOLPHINS_GRACE =
            new ResourceLocation("retrofutureupdateaquatic", "dolphins_grace");
    public static final Potion SLOW_FALLING = new PotionSlowFalling()
            .setRegistryName(RetrofutureCore.MODID, "slow_falling");
    public static final PotionType SLOW_FALLING_TYPE = slowFalling("slow_falling", 90 * 20);
    public static final PotionType LONG_SLOW_FALLING = slowFalling("long_slow_falling", 240 * 20);

    private RFCPotions() {
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void registerPotions(RegistryEvent.Register<Potion> event) {
        if (shouldRegisterLocalSlowFalling(
                event.getRegistry().containsKey(PHANTOMS_SLOW_FALLING))) {
            event.getRegistry().register(SLOW_FALLING);
        }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void registerPotionTypes(RegistryEvent.Register<PotionType> event) {
        if (shouldRegisterLocalSlowFalling(
                ForgeRegistries.POTIONS.containsKey(PHANTOMS_SLOW_FALLING))) {
            event.getRegistry().registerAll(SLOW_FALLING_TYPE, LONG_SLOW_FALLING);
            ItemStack membrane = RFCItems.effectiveStack(RFCItems.PHANTOM_MEMBRANE);
            if (!membrane.isEmpty()) {
                PotionHelper.addMix(PotionTypes.AWKWARD, membrane.getItem(),
                        SLOW_FALLING_TYPE);
            }
            PotionHelper.addMix(SLOW_FALLING_TYPE, Items.REDSTONE, LONG_SLOW_FALLING);
        }

    }

    private static boolean shouldRegisterLocalSlowFalling(boolean externalRegistered) {
        if (RFCConfig.phantomMode == RFCConfig.FeatureMode.ENABLED) {
            return true;
        }
        if (RFCConfig.phantomMode == RFCConfig.FeatureMode.DISABLED) {
            return false;
        }
        return !externalRegistered || !RFCConfig.isAutoCompatibilityEnabled(
                "slow_falling", "phantoms");
    }

    public static Potion effectiveDolphinsGrace() {
        Potion external = ForgeRegistries.POTIONS.getValue(OE_DOLPHINS_GRACE);
        if (RFCConfig.dolphinMode == RFCConfig.FeatureMode.AUTO && external != null
                && RFCConfig.isAutoCompatibilityEnabled("dolphins_grace", "oe")) {
            return external;
        }
        Potion local = ForgeRegistries.POTIONS.getValue(RFC_DOLPHINS_GRACE);
        return local == null ? external : local;
    }

    public static boolean hasDolphinsGrace(net.minecraft.entity.EntityLivingBase entity) {
        if (entity == null) {
            return false;
        }
        Potion local = ForgeRegistries.POTIONS.getValue(RFC_DOLPHINS_GRACE);
        Potion external = ForgeRegistries.POTIONS.getValue(OE_DOLPHINS_GRACE);
        return local != null && entity.isPotionActive(local)
                || external != null && entity.isPotionActive(external);
    }

    public static boolean hasConduitPower(net.minecraft.entity.EntityLivingBase entity) {
        return conduitPowerAmplifier(entity) >= 0;
    }

    public static int conduitPowerAmplifier(net.minecraft.entity.EntityLivingBase entity) {
        if (entity == null) {
            return -1;
        }
        Potion local = ForgeRegistries.POTIONS.getValue(RFC_CONDUIT_POWER);
        Potion external = ForgeRegistries.POTIONS.getValue(OE_CONDUIT_POWER);
        int amplifier = -1;
        if (local != null && entity.isPotionActive(local)) {
            amplifier = entity.getActivePotionEffect(local).getAmplifier();
        }
        if (external != null && entity.isPotionActive(external)) {
            amplifier = Math.max(amplifier,
                    entity.getActivePotionEffect(external).getAmplifier());
        }
        return amplifier;
    }

    private static PotionType slowFalling(String registryName, int duration) {
        return new PotionType(RetrofutureCore.MODID + ".slow_falling",
                new PotionEffect(SLOW_FALLING, duration))
                .setRegistryName(RetrofutureCore.MODID, registryName);
    }

}
