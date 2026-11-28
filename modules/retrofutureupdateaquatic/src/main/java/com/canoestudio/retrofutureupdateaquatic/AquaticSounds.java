package com.canoestudio.retrofutureupdateaquatic;

import net.minecraft.block.SoundType;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class AquaticSounds {
    public static final SoundEvent WET_GRASS_BREAK = sound("block.wet_grass.break");
    public static final SoundEvent WET_GRASS_STEP = sound("block.wet_grass.step");
    public static final SoundEvent WET_GRASS_PLACE = sound("block.wet_grass.place");
    public static final SoundEvent WET_GRASS_HIT = sound("block.wet_grass.hit");
    public static final SoundEvent WET_GRASS_FALL = sound("block.wet_grass.fall");
    public static final SoundType WET_GRASS = new SoundType(1.0F, 1.0F,
            WET_GRASS_BREAK, WET_GRASS_STEP, WET_GRASS_PLACE, WET_GRASS_HIT, WET_GRASS_FALL);

    public static final SoundEvent TURTLE_AMBIENT = sound("entity.turtle.ambient_land");
    public static final SoundEvent TURTLE_HURT = sound("entity.turtle.hurt");
    public static final SoundEvent TURTLE_BABY_HURT = sound("entity.turtle.hurt_baby");
    public static final SoundEvent TURTLE_DEATH = sound("entity.turtle.death");
    public static final SoundEvent TURTLE_BABY_DEATH = sound("entity.turtle.death_baby");
    public static final SoundEvent TURTLE_STEP = sound("entity.turtle.shamble");
    public static final SoundEvent TURTLE_BABY_STEP = sound("entity.turtle.shamble_baby");
    public static final SoundEvent TURTLE_SWIM = sound("entity.turtle.swim");
    public static final SoundEvent TURTLE_LAY_EGG = sound("entity.turtle.lay_egg");
    public static final SoundEvent TURTLE_EGG_CRACK = sound("entity.turtle.egg_crack");
    public static final SoundEvent TURTLE_EGG_BREAK = sound("entity.turtle.egg_break");
    public static final SoundEvent TURTLE_EGG_HATCH = sound("entity.turtle.egg_hatch");
    public static final SoundEvent ZOMBIE_DESTROY_EGG = sound("entity.zombie.destroy_egg");
    public static final SoundEvent TURTLE_ARMOR_EQUIP = sound("item.armor.equip_turtle");

    public static final SoundEvent CORAL_BREAK = sound("block.coral_block.break");
    public static final SoundEvent CORAL_STEP = sound("block.coral_block.step");
    public static final SoundEvent CORAL_PLACE = sound("block.coral_block.place");
    public static final SoundEvent CORAL_HIT = sound("block.coral_block.hit");
    public static final SoundEvent CORAL_FALL = sound("block.coral_block.fall");
    public static final SoundType CORAL = new SoundType(1.0F, 1.0F,
            CORAL_BREAK, CORAL_STEP, CORAL_PLACE, CORAL_HIT, CORAL_FALL);

    public static final SoundEvent BUCKET_FILL_FISH = sound("item.bucket.fill_fish");
    public static final SoundEvent BUCKET_EMPTY_FISH = sound("item.bucket.empty_fish");
    public static final SoundEvent COD_AMBIENT = sound("entity.cod.ambient");
    public static final SoundEvent COD_HURT = sound("entity.cod.hurt");
    public static final SoundEvent COD_DEATH = sound("entity.cod.death");
    public static final SoundEvent COD_FLOP = sound("entity.cod.flop");
    public static final SoundEvent SALMON_AMBIENT = sound("entity.salmon.ambient");
    public static final SoundEvent SALMON_HURT = sound("entity.salmon.hurt");
    public static final SoundEvent SALMON_DEATH = sound("entity.salmon.death");
    public static final SoundEvent SALMON_FLOP = sound("entity.salmon.flop");
    public static final SoundEvent PUFFERFISH_AMBIENT = sound("entity.puffer_fish.ambient");
    public static final SoundEvent PUFFERFISH_HURT = sound("entity.puffer_fish.hurt");
    public static final SoundEvent PUFFERFISH_DEATH = sound("entity.puffer_fish.death");
    public static final SoundEvent PUFFERFISH_FLOP = sound("entity.puffer_fish.flop");
    public static final SoundEvent PUFFERFISH_BLOW_UP = sound("entity.puffer_fish.blow_up");
    public static final SoundEvent PUFFERFISH_BLOW_OUT = sound("entity.puffer_fish.blow_out");
    public static final SoundEvent PUFFERFISH_STING = sound("entity.puffer_fish.sting");
    public static final SoundEvent TROPICAL_FISH_AMBIENT = sound("entity.tropical_fish.ambient");
    public static final SoundEvent TROPICAL_FISH_HURT = sound("entity.tropical_fish.hurt");
    public static final SoundEvent TROPICAL_FISH_DEATH = sound("entity.tropical_fish.death");
    public static final SoundEvent TROPICAL_FISH_FLOP = sound("entity.tropical_fish.flop");
    public static final SoundEvent FISH_SWIM = sound("entity.fish.swim");

    public static final SoundEvent DOLPHIN_AMBIENT = sound("entity.dolphin.ambient");
    public static final SoundEvent DOLPHIN_AMBIENT_WATER = sound("entity.dolphin.ambient_water");
    public static final SoundEvent DOLPHIN_ATTACK = sound("entity.dolphin.attack");
    public static final SoundEvent DOLPHIN_DEATH = sound("entity.dolphin.death");
    public static final SoundEvent DOLPHIN_EAT = sound("entity.dolphin.eat");
    public static final SoundEvent DOLPHIN_HURT = sound("entity.dolphin.hurt");
    public static final SoundEvent DOLPHIN_JUMP = sound("entity.dolphin.jump");
    public static final SoundEvent DOLPHIN_PLAY = sound("entity.dolphin.play");
    public static final SoundEvent DOLPHIN_SPLASH = sound("entity.dolphin.splash");
    public static final SoundEvent DOLPHIN_SWIM = sound("entity.dolphin.swim");
    public static final SoundEvent DROWNED_AMBIENT = sound("entity.drowned.ambient");
    public static final SoundEvent DROWNED_AMBIENT_WATER = sound("entity.drowned.ambient_water");
    public static final SoundEvent DROWNED_DEATH = sound("entity.drowned.death");
    public static final SoundEvent DROWNED_DEATH_WATER = sound("entity.drowned.death_water");
    public static final SoundEvent DROWNED_HURT = sound("entity.drowned.hurt");
    public static final SoundEvent DROWNED_HURT_WATER = sound("entity.drowned.hurt_water");
    public static final SoundEvent DROWNED_SHOOT = sound("entity.drowned.shoot");
    public static final SoundEvent DROWNED_STEP = sound("entity.drowned.step");
    public static final SoundEvent DROWNED_SWIM = sound("entity.drowned.swim");
    public static final SoundEvent ZOMBIE_CONVERTED_TO_DROWNED =
            sound("entity.zombie.converted_to_drowned");

    public static final SoundEvent TRIDENT_THROW = sound("item.trident.throw");
    public static final SoundEvent TRIDENT_HIT = sound("item.trident.hit");
    public static final SoundEvent TRIDENT_HIT_GROUND = sound("item.trident.hit_ground");
    public static final SoundEvent TRIDENT_RETURN = sound("item.trident.return");
    public static final SoundEvent TRIDENT_RIPTIDE_1 = sound("item.trident.riptide_1");
    public static final SoundEvent TRIDENT_RIPTIDE_2 = sound("item.trident.riptide_2");
    public static final SoundEvent TRIDENT_RIPTIDE_3 = sound("item.trident.riptide_3");
    public static final SoundEvent TRIDENT_THUNDER = sound("item.trident.thunder");

    public static final SoundEvent CONDUIT_ACTIVATE = sound("block.conduit.activate");
    public static final SoundEvent CONDUIT_AMBIENT = sound("block.conduit.ambient");
    public static final SoundEvent CONDUIT_AMBIENT_SHORT = sound("block.conduit.ambient_short");
    public static final SoundEvent CONDUIT_ATTACK_TARGET = sound("block.conduit.attack_target");
    public static final SoundEvent CONDUIT_DEACTIVATE = sound("block.conduit.deactivate");
    public static final SoundEvent BUBBLE_COLUMN_UPWARDS_AMBIENT =
            sound("block.bubble_column.upwards_ambient");
    public static final SoundEvent BUBBLE_COLUMN_WHIRLPOOL_AMBIENT =
            sound("block.bubble_column.whirlpool_ambient");
    public static final SoundEvent BUBBLE_COLUMN_UPWARDS_INSIDE =
            sound("block.bubble_column.upwards_inside");
    public static final SoundEvent BUBBLE_COLUMN_WHIRLPOOL_INSIDE =
            sound("block.bubble_column.whirlpool_inside");

    private static final SoundEvent[] SOUNDS = {
            WET_GRASS_BREAK, WET_GRASS_STEP, WET_GRASS_PLACE, WET_GRASS_HIT, WET_GRASS_FALL,
            TURTLE_AMBIENT, TURTLE_HURT, TURTLE_BABY_HURT, TURTLE_DEATH,
            TURTLE_BABY_DEATH, TURTLE_STEP, TURTLE_BABY_STEP, TURTLE_SWIM,
            TURTLE_LAY_EGG, TURTLE_EGG_CRACK, TURTLE_EGG_BREAK, TURTLE_EGG_HATCH,
            ZOMBIE_DESTROY_EGG, TURTLE_ARMOR_EQUIP, CORAL_BREAK, CORAL_STEP,
            CORAL_PLACE, CORAL_HIT, CORAL_FALL, BUCKET_FILL_FISH, BUCKET_EMPTY_FISH,
            COD_AMBIENT, COD_HURT, COD_DEATH, COD_FLOP, SALMON_AMBIENT, SALMON_HURT,
            SALMON_DEATH, SALMON_FLOP, PUFFERFISH_AMBIENT, PUFFERFISH_HURT,
            PUFFERFISH_DEATH, PUFFERFISH_FLOP, PUFFERFISH_BLOW_UP, PUFFERFISH_BLOW_OUT,
            PUFFERFISH_STING, TROPICAL_FISH_AMBIENT, TROPICAL_FISH_HURT,
            TROPICAL_FISH_DEATH, TROPICAL_FISH_FLOP, FISH_SWIM, DOLPHIN_AMBIENT,
            DOLPHIN_AMBIENT_WATER, DOLPHIN_ATTACK, DOLPHIN_DEATH, DOLPHIN_EAT,
            DOLPHIN_HURT, DOLPHIN_JUMP, DOLPHIN_PLAY, DOLPHIN_SPLASH, DOLPHIN_SWIM,
            DROWNED_AMBIENT, DROWNED_AMBIENT_WATER, DROWNED_DEATH, DROWNED_DEATH_WATER,
            DROWNED_HURT, DROWNED_HURT_WATER, DROWNED_SHOOT, DROWNED_STEP,
            DROWNED_SWIM, ZOMBIE_CONVERTED_TO_DROWNED, TRIDENT_THROW, TRIDENT_HIT,
            TRIDENT_HIT_GROUND, TRIDENT_RETURN, TRIDENT_RIPTIDE_1, TRIDENT_RIPTIDE_2,
            TRIDENT_RIPTIDE_3, TRIDENT_THUNDER, CONDUIT_ACTIVATE, CONDUIT_AMBIENT,
            CONDUIT_AMBIENT_SHORT, CONDUIT_ATTACK_TARGET, CONDUIT_DEACTIVATE,
            BUBBLE_COLUMN_UPWARDS_AMBIENT, BUBBLE_COLUMN_WHIRLPOOL_AMBIENT,
            BUBBLE_COLUMN_UPWARDS_INSIDE, BUBBLE_COLUMN_WHIRLPOOL_INSIDE
    };

    private AquaticSounds() {
    }

    @SubscribeEvent
    public static void register(RegistryEvent.Register<SoundEvent> event) {
        event.getRegistry().registerAll(SOUNDS);
    }

    private static SoundEvent sound(String name) {
        return new SoundEvent(new ResourceLocation(Tags.MOD_ID, name))
                .setRegistryName(Tags.MOD_ID, name);
    }
}
