/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.item.Item
 *  net.minecraft.potion.Potion
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundEvent
 *  net.minecraftforge.event.RegistryEvent$Register
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.registries.IForgeRegistryEntry
 */
package xy177.farmersfuturedelight.common.registry;

import net.minecraft.item.Item;
import net.minecraft.potion.Potion;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistryEntry;
import xy177.farmersfuturedelight.common.item.ItemOminousBottle;
import xy177.farmersfuturedelight.common.potion.PotionRaidEffect;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDRaidContent {
    public static final Potion BAD_OMEN = new PotionRaidEffect("bad_omen", 745784, false);
    public static final Potion RAID_OMEN = new PotionRaidEffect("raid_omen", 14565464, false);
    public static final Potion HERO_OF_THE_VILLAGE = new PotionRaidEffect("hero_of_the_village", 0x44FF44, true);
    public static final Item OMINOUS_BOTTLE = ((Item)new ItemOminousBottle().setRegistryName("farmers_future_delight", "ominous_bottle")).func_77655_b("farmers_future_delight.ominous_bottle");
    public static final SoundEvent OMINOUS_BOTTLE_DISPOSE = FFDRaidContent.sound("item.ominous_bottle.dispose");
    public static final SoundEvent BAD_OMEN_APPLY = FFDRaidContent.sound("event.mob_effect.bad_omen");
    public static final SoundEvent RAID_OMEN_APPLY = FFDRaidContent.sound("event.mob_effect.raid_omen");
    public static final SoundEvent RAID_HORN = FFDRaidContent.sound("event.raid.horn");
    public static final SoundEvent BELL_RESONATE = FFDRaidContent.sound("block.bell.resonate");
    public static final SoundEvent VILLAGER_CELEBRATE = FFDRaidContent.sound("entity.villager.celebrate");

    private FFDRaidContent() {
    }

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        event.getRegistry().register((IForgeRegistryEntry)OMINOUS_BOTTLE);
    }

    @SubscribeEvent
    public static void registerPotions(RegistryEvent.Register<Potion> event) {
        event.getRegistry().registerAll((IForgeRegistryEntry[])new Potion[]{BAD_OMEN, RAID_OMEN, HERO_OF_THE_VILLAGE});
    }

    @SubscribeEvent
    public static void registerSounds(RegistryEvent.Register<SoundEvent> event) {
        event.getRegistry().registerAll((IForgeRegistryEntry[])new SoundEvent[]{OMINOUS_BOTTLE_DISPOSE, BAD_OMEN_APPLY, RAID_OMEN_APPLY, RAID_HORN, BELL_RESONATE, VILLAGER_CELEBRATE});
    }

    private static SoundEvent sound(String name) {
        ResourceLocation id = new ResourceLocation("farmers_future_delight", name);
        return (SoundEvent)new SoundEvent(id).setRegistryName(id);
    }
}

