package com.canoestudio.retrofuturethewildupdate;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.block.SoundType;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class WildSounds {
    private static final List<SoundEvent> ALL = new ArrayList<>();

    public static final SoundEvent MUSIC_DISC_5 = sound("music_disc.5");
    public static final SoundEvent BUCKET_FILL_FISH = sound("item.bucket.fill_fish");
    public static final SoundEvent BUCKET_FILL_TADPOLE = sound("item.bucket.fill_tadpole");
    public static final SoundEvent BUCKET_EMPTY_TADPOLE =
            sound("item.bucket.empty_tadpole");
    public static final SoundEvent FISH_SWIM = sound("entity.fish.swim");
    public static final SoundEvent AMETHYST_BLOCK_CHIME = sound("block.amethyst_block.chime");

    public static final SoundEvent ALLAY_AMBIENT_WITH_ITEM =
            sound("entity.allay.ambient_with_item");
    public static final SoundEvent ALLAY_AMBIENT_WITHOUT_ITEM =
            sound("entity.allay.ambient_without_item");
    public static final SoundEvent ALLAY_DEATH = sound("entity.allay.death");
    public static final SoundEvent ALLAY_HURT = sound("entity.allay.hurt");
    public static final SoundEvent ALLAY_ITEM_GIVEN = sound("entity.allay.item_given");
    public static final SoundEvent ALLAY_ITEM_TAKEN = sound("entity.allay.item_taken");
    public static final SoundEvent ALLAY_ITEM_THROWN = sound("entity.allay.item_thrown");

    public static final SoundEvent FROG_AMBIENT = sound("entity.frog.ambient");
    public static final SoundEvent FROG_DEATH = sound("entity.frog.death");
    public static final SoundEvent FROG_EAT = sound("entity.frog.eat");
    public static final SoundEvent FROG_HURT = sound("entity.frog.hurt");
    public static final SoundEvent FROG_LAY_SPAWN = sound("entity.frog.lay_spawn");
    public static final SoundEvent FROG_LONG_JUMP = sound("entity.frog.long_jump");
    public static final SoundEvent FROG_STEP = sound("entity.frog.step");
    public static final SoundEvent FROG_TONGUE = sound("entity.frog.tongue");

    public static final SoundEvent TADPOLE_DEATH = sound("entity.tadpole.death");
    public static final SoundEvent TADPOLE_FLOP = sound("entity.tadpole.flop");
    public static final SoundEvent TADPOLE_GROW_UP = sound("entity.tadpole.grow_up");
    public static final SoundEvent TADPOLE_HURT = sound("entity.tadpole.hurt");
    public static final SoundEvent FROGSPAWN_HATCH = sound("block.frogspawn.hatch");
    public static final SoundEvent SCULK_SHRIEK = sound("block.sculk_shrieker.shriek");
    public static final SoundEvent SCULK_BLOOM = sound("block.sculk_catalyst.bloom");
    public static final SoundEvent SCULK_SPREAD = sound("block.sculk.spread");
    public static final SoundEvent SCULK_CHARGE = sound("block.sculk.charge");
    public static final SoundEvent SCULK_SENSOR_CLICKING =
            sound("block.sculk_sensor.clicking");
    public static final SoundEvent SCULK_SENSOR_CLICKING_STOP =
            sound("block.sculk_sensor.clicking_stop");
    public static final SoundEvent AMETHYST_RESONATE =
            sound("block.amethyst_block.resonate");
    public static final SoundType FROGSPAWN = blockSoundType("frogspawn");
    public static final SoundType FROGLIGHT = blockSoundType("froglight");
    public static final SoundType SCULK = blockSoundType("sculk");
    public static final SoundType SCULK_CATALYST = blockSoundType("sculk_catalyst");
    public static final SoundType SCULK_VEIN = blockSoundType("sculk_vein");
    public static final SoundType SCULK_SHRIEKER = blockSoundType("sculk_shrieker");
    public static final SoundType SCULK_SENSOR = blockSoundType("sculk_sensor");
    public static final SoundType CHISELED_SOULSHALE =
            blockSoundType("chiseled_soulshale");
    public static final SoundType MANGROVE_ROOTS =
            blockSoundType("mangrove_roots");
    public static final SoundType MUDDY_MANGROVE_ROOTS =
            blockSoundType("muddy_mangrove_roots");

    public static final SoundEvent WARDEN_NEARBY_CLOSE = sound("entity.warden.nearby_close");
    public static final SoundEvent WARDEN_NEARBY_CLOSER = sound("entity.warden.nearby_closer");
    public static final SoundEvent WARDEN_NEARBY_CLOSEST = sound("entity.warden.nearby_closest");
    public static final SoundEvent WARDEN_AMBIENT = sound("entity.warden.ambient");
    public static final SoundEvent WARDEN_AGITATED = sound("entity.warden.agitated");
    public static final SoundEvent WARDEN_ANGRY = sound("entity.warden.angry");
    public static final SoundEvent WARDEN_ATTACK = sound("entity.warden.attack_impact");
    public static final SoundEvent WARDEN_DEATH = sound("entity.warden.death");
    public static final SoundEvent WARDEN_DIG = sound("entity.warden.dig");
    public static final SoundEvent WARDEN_EMERGE = sound("entity.warden.emerge");
    public static final SoundEvent WARDEN_HEARTBEAT = sound("entity.warden.heartbeat");
    public static final SoundEvent WARDEN_HURT = sound("entity.warden.hurt");
    public static final SoundEvent WARDEN_LISTENING = sound("entity.warden.listening");
    public static final SoundEvent WARDEN_LISTENING_ANGRY =
            sound("entity.warden.listening_angry");
    public static final SoundEvent WARDEN_ROAR = sound("entity.warden.roar");
    public static final SoundEvent WARDEN_SNIFF = sound("entity.warden.sniff");
    public static final SoundEvent WARDEN_SONIC_BOOM = sound("entity.warden.sonic_boom");
    public static final SoundEvent WARDEN_SONIC_CHARGE = sound("entity.warden.sonic_charge");
    public static final SoundEvent WARDEN_STEP = sound("entity.warden.step");
    public static final SoundEvent WARDEN_TENDRIL_CLICKS =
            sound("entity.warden.tendril_clicks");

    private WildSounds() {
    }

    @SubscribeEvent
    public static void register(RegistryEvent.Register<SoundEvent> event) {
        for (SoundEvent sound : ALL) {
            if (!event.getRegistry().containsKey(sound.getRegistryName())) {
                event.getRegistry().register(sound);
            }
        }
    }

    public static List<SoundEvent> all() {
        return Collections.unmodifiableList(ALL);
    }

    private static SoundType blockSoundType(String name) {
        String prefix = "block." + name + ".";
        return new SoundType(1.0F, 1.0F, sound(prefix + "break"),
                sound(prefix + "step"), sound(prefix + "place"),
                sound(prefix + "hit"), sound(prefix + "fall"));
    }

    private static SoundEvent sound(String name) {
        ResourceLocation id = new ResourceLocation(Tags.MOD_ID, name);
        SoundEvent event = new SoundEvent(id).setRegistryName(id);
        ALL.add(event);
        return event;
    }
}
