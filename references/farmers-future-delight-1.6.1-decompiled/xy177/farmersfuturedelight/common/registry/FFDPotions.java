/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.init.Items
 *  net.minecraft.init.MobEffects
 *  net.minecraft.init.PotionTypes
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.potion.Potion
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.potion.PotionHelper
 *  net.minecraft.potion.PotionType
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.event.RegistryEvent$Register
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 *  net.minecraftforge.registries.IForgeRegistryEntry
 */
package xy177.farmersfuturedelight.common.registry;

import net.minecraft.block.Block;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Items;
import net.minecraft.init.MobEffects;
import net.minecraft.init.PotionTypes;
import net.minecraft.item.Item;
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
import net.minecraftforge.registries.IForgeRegistryEntry;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.potion.PotionConduitPower;
import xy177.farmersfuturedelight.common.potion.PotionDarkness;
import xy177.farmersfuturedelight.common.potion.PotionDolphinsGrace;
import xy177.farmersfuturedelight.common.potion.PotionSlowFalling;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDEntities;
import xy177.farmersfuturedelight.common.registry.FFDItems;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDPotions {
    private static final ResourceLocation OE_TURTLE_MASTER = new ResourceLocation("oe", "turtle_master");
    private static final ResourceLocation OE_LONG_TURTLE_MASTER = new ResourceLocation("oe", "turtle_master_long");
    private static final ResourceLocation OE_STRONG_TURTLE_MASTER = new ResourceLocation("oe", "turtle_master_strong");
    private static final ResourceLocation PHANTOMS_SLOW_FALLING = new ResourceLocation("phantoms", "slow_falling");
    private static final ResourceLocation OE_DOLPHINS_GRACE = new ResourceLocation("oe", "dolphins_grace");
    private static final ResourceLocation OE_CONDUIT_POWER = new ResourceLocation("oe", "conduit_power");
    public static final Potion SLOW_FALLING = (Potion)new PotionSlowFalling().setRegistryName("farmers_future_delight", "slow_falling");
    public static final Potion CONDUIT_POWER = (Potion)new PotionConduitPower().setRegistryName("farmers_future_delight", "conduit_power");
    public static final Potion DOLPHINS_GRACE = (Potion)new PotionDolphinsGrace().setRegistryName("farmers_future_delight", "dolphins_grace");
    public static final Potion DARKNESS = (Potion)new PotionDarkness().setRegistryName("farmers_future_delight", "darkness");
    public static final PotionType SLOW_FALLING_TYPE = FFDPotions.slowFalling("slow_falling", 1800);
    public static final PotionType LONG_SLOW_FALLING = FFDPotions.slowFalling("long_slow_falling", 4800);
    public static final PotionType TURTLE_MASTER = FFDPotions.turtleMaster("turtle_master", 400, 3, 2);
    public static final PotionType LONG_TURTLE_MASTER = FFDPotions.turtleMaster("long_turtle_master", 800, 3, 2);
    public static final PotionType STRONG_TURTLE_MASTER = FFDPotions.turtleMaster("strong_turtle_master", 400, 5, 3);

    private FFDPotions() {
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void registerPotions(RegistryEvent.Register<Potion> event) {
        event.getRegistry().register((IForgeRegistryEntry)DARKNESS);
        if (FFDPotions.shouldRegisterLocalSlowFalling(event.getRegistry().containsKey(PHANTOMS_SLOW_FALLING))) {
            event.getRegistry().register((IForgeRegistryEntry)SLOW_FALLING);
        }
        if (FFDPotions.shouldRegisterLocalConduitPower(event.getRegistry().containsKey(OE_CONDUIT_POWER))) {
            event.getRegistry().register((IForgeRegistryEntry)CONDUIT_POWER);
        }
        if (FFDPotions.shouldRegisterLocalDolphinsGrace(event.getRegistry().containsKey(OE_DOLPHINS_GRACE))) {
            event.getRegistry().register((IForgeRegistryEntry)DOLPHINS_GRACE);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void registerPotionTypes(RegistryEvent.Register<PotionType> event) {
        if (FFDPotions.shouldRegisterLocalSlowFalling(ForgeRegistries.POTIONS.containsKey(PHANTOMS_SLOW_FALLING))) {
            event.getRegistry().registerAll((IForgeRegistryEntry[])new PotionType[]{SLOW_FALLING_TYPE, LONG_SLOW_FALLING});
            ItemStack membrane = FFDItems.effectiveStack(FFDItems.PHANTOM_MEMBRANE);
            if (!membrane.func_190926_b()) {
                PotionHelper.func_193357_a((PotionType)PotionTypes.field_185233_e, (Item)membrane.func_77973_b(), (PotionType)SLOW_FALLING_TYPE);
            }
            PotionHelper.func_193357_a((PotionType)SLOW_FALLING_TYPE, (Item)Items.field_151137_ax, (PotionType)LONG_SLOW_FALLING);
        }
        if (FFDEntities.isTurtleEnabled()) {
            PotionType strongTurtleMaster;
            boolean localTurtleMaster = !event.getRegistry().containsKey(OE_TURTLE_MASTER);
            boolean localLongTurtleMaster = !event.getRegistry().containsKey(OE_LONG_TURTLE_MASTER);
            boolean localStrongTurtleMaster = !event.getRegistry().containsKey(OE_STRONG_TURTLE_MASTER);
            PotionType turtleMaster = localTurtleMaster ? TURTLE_MASTER : (PotionType)event.getRegistry().getValue(OE_TURTLE_MASTER);
            PotionType longTurtleMaster = localLongTurtleMaster ? LONG_TURTLE_MASTER : (PotionType)event.getRegistry().getValue(OE_LONG_TURTLE_MASTER);
            PotionType potionType = strongTurtleMaster = localStrongTurtleMaster ? STRONG_TURTLE_MASTER : (PotionType)event.getRegistry().getValue(OE_STRONG_TURTLE_MASTER);
            if (localTurtleMaster) {
                event.getRegistry().register((IForgeRegistryEntry)TURTLE_MASTER);
            }
            if (localLongTurtleMaster) {
                event.getRegistry().register((IForgeRegistryEntry)LONG_TURTLE_MASTER);
            }
            if (localStrongTurtleMaster) {
                event.getRegistry().register((IForgeRegistryEntry)STRONG_TURTLE_MASTER);
            }
            ItemStack helmet = FFDItems.effectiveStack(FFDItems.TURTLE_HELMET);
            if (localTurtleMaster && !helmet.func_190926_b()) {
                PotionHelper.func_193357_a((PotionType)PotionTypes.field_185233_e, (Item)helmet.func_77973_b(), (PotionType)turtleMaster);
            }
            if (localLongTurtleMaster) {
                PotionHelper.func_193357_a((PotionType)turtleMaster, (Item)Items.field_151137_ax, (PotionType)longTurtleMaster);
            }
            if (localStrongTurtleMaster) {
                PotionHelper.func_193357_a((PotionType)turtleMaster, (Item)Items.field_151114_aO, (PotionType)strongTurtleMaster);
            }
        }
    }

    private static boolean shouldRegisterLocalSlowFalling(boolean externalRegistered) {
        if (FFDConfig.phantomMode == FFDConfig.FeatureMode.ENABLED) {
            return true;
        }
        if (FFDConfig.phantomMode == FFDConfig.FeatureMode.DISABLED) {
            return false;
        }
        return !externalRegistered || !FFDConfig.isAutoCompatibilityEnabled("slow_falling", "phantoms");
    }

    private static boolean shouldRegisterLocalDolphinsGrace(boolean externalRegistered) {
        if (FFDConfig.dolphinMode == FFDConfig.FeatureMode.ENABLED) {
            return true;
        }
        if (FFDConfig.dolphinMode == FFDConfig.FeatureMode.DISABLED) {
            return false;
        }
        return !externalRegistered || !FFDConfig.isAutoCompatibilityEnabled("dolphins_grace", "oe");
    }

    private static boolean shouldRegisterLocalConduitPower(boolean externalRegistered) {
        if (FFDConfig.conduitMode == FFDConfig.FeatureMode.ENABLED) {
            return true;
        }
        if (FFDConfig.conduitMode == FFDConfig.FeatureMode.DISABLED) {
            return false;
        }
        return FFDItems.isBlockRegistered((Block)FFDBlocks.CONDUIT) || !externalRegistered || !FFDConfig.isAutoCompatibilityEnabled("conduit_power", "oe");
    }

    public static Potion effectiveDolphinsGrace() {
        Potion external = (Potion)ForgeRegistries.POTIONS.getValue(OE_DOLPHINS_GRACE);
        if (FFDConfig.dolphinMode == FFDConfig.FeatureMode.AUTO && external != null && FFDConfig.isAutoCompatibilityEnabled("dolphins_grace", "oe")) {
            return external;
        }
        Potion local = (Potion)ForgeRegistries.POTIONS.getValue(DOLPHINS_GRACE.getRegistryName());
        return local == null ? external : local;
    }

    public static boolean hasDolphinsGrace(EntityLivingBase entity) {
        if (entity == null) {
            return false;
        }
        Potion local = (Potion)ForgeRegistries.POTIONS.getValue(DOLPHINS_GRACE.getRegistryName());
        Potion external = (Potion)ForgeRegistries.POTIONS.getValue(OE_DOLPHINS_GRACE);
        return local != null && entity.func_70644_a(local) || external != null && entity.func_70644_a(external);
    }

    public static boolean hasConduitPower(EntityLivingBase entity) {
        return FFDPotions.conduitPowerAmplifier(entity) >= 0;
    }

    public static int conduitPowerAmplifier(EntityLivingBase entity) {
        if (entity == null) {
            return -1;
        }
        Potion local = (Potion)ForgeRegistries.POTIONS.getValue(CONDUIT_POWER.getRegistryName());
        Potion external = (Potion)ForgeRegistries.POTIONS.getValue(OE_CONDUIT_POWER);
        int amplifier = -1;
        if (local != null && entity.func_70644_a(local)) {
            amplifier = entity.func_70660_b(local).func_76458_c();
        }
        if (external != null && entity.func_70644_a(external)) {
            amplifier = Math.max(amplifier, entity.func_70660_b(external).func_76458_c());
        }
        return amplifier;
    }

    private static PotionType slowFalling(String registryName, int duration) {
        return (PotionType)new PotionType("farmers_future_delight.slow_falling", new PotionEffect[]{new PotionEffect(SLOW_FALLING, duration)}).setRegistryName("farmers_future_delight", registryName);
    }

    private static PotionType turtleMaster(String name, int duration, int slownessAmplifier, int resistanceAmplifier) {
        return (PotionType)new PotionType("farmers_future_delight." + name, new PotionEffect[]{new PotionEffect(MobEffects.field_76421_d, duration, slownessAmplifier), new PotionEffect(MobEffects.field_76429_m, duration, resistanceAmplifier)}).setRegistryName("farmers_future_delight", name);
    }
}

