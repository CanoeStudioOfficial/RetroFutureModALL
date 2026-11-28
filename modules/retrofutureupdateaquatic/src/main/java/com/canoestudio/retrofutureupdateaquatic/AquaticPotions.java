package com.canoestudio.retrofutureupdateaquatic;

import com.canoestudio.retrofuturecore.common.RFCConfig;
import com.canoestudio.retrofuturecore.common.potion.PotionConduitPower;
import com.canoestudio.retrofuturecore.common.potion.PotionDolphinsGrace;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;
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
import net.minecraft.entity.EntityLivingBase;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class AquaticPotions {
    private static final ResourceLocation OE_CONDUIT_POWER =
            new ResourceLocation("oe", "conduit_power");
    private static final ResourceLocation OE_DOLPHINS_GRACE =
            new ResourceLocation("oe", "dolphins_grace");
    private static final ResourceLocation OE_TURTLE_MASTER =
            new ResourceLocation("oe", "turtle_master");
    private static final ResourceLocation OE_LONG_TURTLE_MASTER =
            new ResourceLocation("oe", "turtle_master_long");
    private static final ResourceLocation OE_STRONG_TURTLE_MASTER =
            new ResourceLocation("oe", "turtle_master_strong");

    public static final Potion CONDUIT_POWER = new PotionConduitPower()
            .setRegistryName(Tags.MOD_ID, "conduit_power");
    public static final Potion DOLPHINS_GRACE = new PotionDolphinsGrace()
            .setRegistryName(Tags.MOD_ID, "dolphins_grace");
    public static final PotionType TURTLE_MASTER =
            turtleMaster("turtle_master", 20 * 20, 3, 2);
    public static final PotionType LONG_TURTLE_MASTER =
            turtleMaster("long_turtle_master", 40 * 20, 3, 2);
    public static final PotionType STRONG_TURTLE_MASTER =
            turtleMaster("strong_turtle_master", 20 * 20, 5, 3);

    private AquaticPotions() {
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void registerPotions(RegistryEvent.Register<Potion> event) {
        if (shouldRegisterConduitPower(event.getRegistry().containsKey(OE_CONDUIT_POWER))) {
            event.getRegistry().register(CONDUIT_POWER);
        }
        if (shouldRegisterDolphinsGrace(event.getRegistry().containsKey(OE_DOLPHINS_GRACE))) {
            event.getRegistry().register(DOLPHINS_GRACE);
        }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void registerTypes(RegistryEvent.Register<PotionType> event) {
        if (RFCItems.isTurtleEnabled()) {
            boolean local = !event.getRegistry().containsKey(OE_TURTLE_MASTER);
            boolean localLong = !event.getRegistry().containsKey(OE_LONG_TURTLE_MASTER);
            boolean localStrong = !event.getRegistry().containsKey(OE_STRONG_TURTLE_MASTER);
            PotionType base = local ? TURTLE_MASTER
                    : event.getRegistry().getValue(OE_TURTLE_MASTER);
            PotionType longType = localLong ? LONG_TURTLE_MASTER
                    : event.getRegistry().getValue(OE_LONG_TURTLE_MASTER);
            PotionType strongType = localStrong ? STRONG_TURTLE_MASTER
                    : event.getRegistry().getValue(OE_STRONG_TURTLE_MASTER);
            if (local) {
                event.getRegistry().register(TURTLE_MASTER);
            }
            if (localLong) {
                event.getRegistry().register(LONG_TURTLE_MASTER);
            }
            if (localStrong) {
                event.getRegistry().register(STRONG_TURTLE_MASTER);
            }
            ItemStack helmet = AquaticItems.effectiveStack(AquaticItems.TURTLE_HELMET);
            if (local && !helmet.isEmpty()) {
                PotionHelper.addMix(PotionTypes.AWKWARD, helmet.getItem(), base);
            }
            if (localLong) {
                PotionHelper.addMix(base, Items.REDSTONE, longType);
            }
            if (localStrong) {
                PotionHelper.addMix(base, Items.GLOWSTONE_DUST, strongType);
            }
        }
    }

    public static Potion effectiveDolphinsGrace() {
        Potion external = ForgeRegistries.POTIONS.getValue(OE_DOLPHINS_GRACE);
        if (RFCConfig.dolphinMode == RFCConfig.FeatureMode.AUTO && external != null
                && RFCConfig.isAutoCompatibilityEnabled("dolphins_grace", "oe")) {
            return external;
        }
        Potion local = ForgeRegistries.POTIONS.getValue(DOLPHINS_GRACE.getRegistryName());
        return local == null ? external : local;
    }

    public static boolean hasDolphinsGrace(EntityLivingBase entity) {
        return hasEffect(entity, DOLPHINS_GRACE.getRegistryName())
                || hasEffect(entity, OE_DOLPHINS_GRACE);
    }

    public static boolean hasConduitPower(EntityLivingBase entity) {
        return conduitPowerAmplifier(entity) >= 0;
    }

    public static int conduitPowerAmplifier(EntityLivingBase entity) {
        Potion local = ForgeRegistries.POTIONS.getValue(CONDUIT_POWER.getRegistryName());
        Potion external = ForgeRegistries.POTIONS.getValue(OE_CONDUIT_POWER);
        int amplifier = -1;
        if (entity != null && local != null && entity.isPotionActive(local)) {
            amplifier = entity.getActivePotionEffect(local).getAmplifier();
        }
        if (entity != null && external != null && entity.isPotionActive(external)) {
            amplifier = Math.max(amplifier,
                    entity.getActivePotionEffect(external).getAmplifier());
        }
        return amplifier;
    }

    private static boolean shouldRegisterDolphinsGrace(boolean externalRegistered) {
        if (RFCConfig.dolphinMode == RFCConfig.FeatureMode.ENABLED) {
            return true;
        }
        if (RFCConfig.dolphinMode == RFCConfig.FeatureMode.DISABLED) {
            return false;
        }
        return !externalRegistered || !RFCConfig.isAutoCompatibilityEnabled(
                "dolphins_grace", "oe");
    }

    private static boolean shouldRegisterConduitPower(boolean externalRegistered) {
        if (RFCConfig.conduitMode == RFCConfig.FeatureMode.ENABLED) {
            return true;
        }
        if (RFCConfig.conduitMode == RFCConfig.FeatureMode.DISABLED) {
            return false;
        }
        return AquaticItems.isBlockRegistered(AquaticBlocks.CONDUIT)
                || !externalRegistered
                || !RFCConfig.isAutoCompatibilityEnabled("conduit_power", "oe");
    }

    private static boolean hasEffect(EntityLivingBase entity,
                                     ResourceLocation id) {
        Potion potion = ForgeRegistries.POTIONS.getValue(id);
        return entity != null && potion != null && entity.isPotionActive(potion);
    }

    private static PotionType turtleMaster(String name, int duration, int slowness,
                                           int resistance) {
        return new PotionType(Tags.MOD_ID + "." + name,
                new PotionEffect(MobEffects.SLOWNESS, duration, slowness),
                new PotionEffect(MobEffects.RESISTANCE, duration, resistance))
                .setRegistryName(Tags.MOD_ID, name);
    }
}
