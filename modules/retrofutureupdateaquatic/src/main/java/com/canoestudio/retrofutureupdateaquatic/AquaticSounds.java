package com.canoestudio.retrofutureupdateaquatic;

import java.util.Arrays;
import java.util.List;
import net.minecraft.block.SoundType;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.event.RegistryEvent.MissingMappings;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class AquaticSounds {
    public static final SoundEvent BUBBLE_COLUMN_UPWARDS_AMBIENT = sound("block.bubble_column.upwards_ambient");
    public static final SoundEvent BUBBLE_COLUMN_WHIRLPOOL_AMBIENT = sound("block.bubble_column.whirlpool_ambient");
    public static final SoundEvent BUBBLE_COLUMN_UPWARDS_INSIDE = sound("block.bubble_column.upwards_inside");
    public static final SoundEvent BUBBLE_COLUMN_WHIRLPOOL_INSIDE = sound("block.bubble_column.whirlpool_inside");
    private static final SoundEvent WET_GRASS_BREAK = sound("block.wet_grass.break");
    private static final SoundEvent WET_GRASS_STEP = sound("block.wet_grass.step");
    private static final SoundEvent WET_GRASS_PLACE = sound("block.wet_grass.place");
    private static final SoundEvent WET_GRASS_HIT = sound("block.wet_grass.hit");
    private static final SoundEvent WET_GRASS_FALL = sound("block.wet_grass.fall");
    private static final SoundEvent CORAL_BREAK = sound("block.coral_block.break");
    private static final SoundEvent CORAL_STEP = sound("block.coral_block.step");
    private static final SoundEvent CORAL_PLACE = sound("block.coral_block.place");
    private static final SoundEvent CORAL_HIT = sound("block.coral_block.hit");
    private static final SoundEvent CORAL_FALL = sound("block.coral_block.fall");
    private static final List<SoundEvent> ALL = Arrays.asList(
            BUBBLE_COLUMN_UPWARDS_AMBIENT, BUBBLE_COLUMN_WHIRLPOOL_AMBIENT,
            BUBBLE_COLUMN_UPWARDS_INSIDE, BUBBLE_COLUMN_WHIRLPOOL_INSIDE,
            WET_GRASS_BREAK, WET_GRASS_STEP, WET_GRASS_PLACE, WET_GRASS_HIT, WET_GRASS_FALL,
            CORAL_BREAK, CORAL_STEP, CORAL_PLACE, CORAL_HIT, CORAL_FALL);

    public static final SoundType WET_GRASS = new SoundType(1.0F, 1.0F,
            WET_GRASS_BREAK, WET_GRASS_STEP, WET_GRASS_PLACE, WET_GRASS_HIT, WET_GRASS_FALL);
    public static final SoundType CORAL = new SoundType(1.0F, 1.0F,
            CORAL_BREAK, CORAL_STEP, CORAL_PLACE, CORAL_HIT, CORAL_FALL);

    private AquaticSounds() {
    }

    @SubscribeEvent
    public static void register(RegistryEvent.Register<SoundEvent> event) {
        for (SoundEvent sound : ALL) {
            if (!event.getRegistry().containsKey(sound.getRegistryName())) {
                event.getRegistry().register(sound);
            }
        }
    }

    @SubscribeEvent
    public static void remapLegacySoundIds(MissingMappings<SoundEvent> event) {
        for (MissingMappings.Mapping<SoundEvent> mapping : event.getAllMappings()) {
            if (!"farmers_future_delight".equals(mapping.key.getNamespace())) {
                continue;
            }
            SoundEvent target = ForgeRegistries.SOUND_EVENTS.getValue(
                    new ResourceLocation(Tags.MOD_ID, mapping.key.getPath()));
            if (target != null) {
                mapping.remap(target);
            }
        }
    }

    private static SoundEvent sound(String path) {
        ResourceLocation id = new ResourceLocation(Tags.MOD_ID, path);
        return new SoundEvent(id).setRegistryName(id);
    }
}
