package com.canoestudio.retrofutureupdateaquatic.sounds;

import com.canoestudio.retrofutureupdateaquatic.RetroFutureUpdateAquatic;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.block.SoundType;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistry;

@Mod.EventBusSubscriber(modid = RetroFutureUpdateAquatic.ID)
public final class ModSounds {

    public static final SoundEvent PHANTOM_AMBIENT = createEvent("entity.phantom.ambient");
    public static final SoundEvent PHANTOM_BITE = createEvent("entity.phantom.bite");
    public static final SoundEvent PHANTOM_DEATH = createEvent("entity.phantom.death");
    public static final SoundEvent PHANTOM_FLAP = createEvent("entity.phantom.flap");
    public static final SoundEvent PHANTOM_HURT = createEvent("entity.phantom.hurt");
    public static final SoundEvent PHANTOM_SWOOP = createEvent("entity.phantom.swoop");
    private static final Map<String, SoundEvent> AQUATIC = createAquaticSounds();
    public static final SoundEvent BONE_MEAL_USE = aquatic("item.bone_meal.use");

    private ModSounds() {
    }

    @SubscribeEvent
    public static void registerSounds(RegistryEvent.Register<SoundEvent> event) {
        IForgeRegistry<SoundEvent> registry = event.getRegistry();
        registry.registerAll(PHANTOM_AMBIENT, PHANTOM_BITE, PHANTOM_DEATH, PHANTOM_FLAP, PHANTOM_HURT,
            PHANTOM_SWOOP);
        registry.registerAll(AQUATIC.values().toArray(new SoundEvent[AQUATIC.size()]));
    }

    public static SoundEvent aquatic(String name) {
        return AQUATIC.get(name);
    }

    public static SoundType coralBlockSound() {
        return blockSoundType("coral_block");
    }

    public static SoundType wetGrassSound() {
        return blockSoundType("wet_grass");
    }

    private static SoundType blockSoundType(String name) {
        String prefix = "block." + name + ".";
        return new SoundType(1.0F, 1.0F, aquatic(prefix + "break"), aquatic(prefix + "step"),
            aquatic(prefix + "place"), aquatic(prefix + "hit"), aquatic(prefix + "fall"));
    }

    private static Map<String, SoundEvent> createAquaticSounds() {
        String[] names = {
            "ambient.underwater.enter", "ambient.underwater.exit", "ambient.underwater.loop",
            "ambient.underwater.loop.additions", "ambient.underwater.loop.additions.rare",
            "ambient.underwater.loop.additions.ultra_rare", "block.bubble_column.upwards_ambient",
            "block.bubble_column.upwards_inside", "block.bubble_column.whirlpool_ambient",
            "block.bubble_column.whirlpool_inside", "block.conduit.activate", "block.conduit.ambient",
            "block.conduit.ambient_short", "block.conduit.attack_target", "block.conduit.deactivate",
            "block.coral_block.break", "block.coral_block.fall", "block.coral_block.hit",
            "block.coral_block.place", "block.coral_block.step", "block.wet_grass.break",
            "block.wet_grass.fall", "block.wet_grass.hit", "block.wet_grass.place", "block.wet_grass.step",
            "entity.cod.ambient", "entity.cod.death", "entity.cod.flop", "entity.cod.hurt",
            "entity.dolphin.ambient", "entity.dolphin.ambient_water", "entity.dolphin.attack",
            "entity.dolphin.death", "entity.dolphin.eat", "entity.dolphin.hurt", "entity.dolphin.jump",
            "entity.dolphin.play", "entity.dolphin.splash", "entity.dolphin.swim",
            "entity.drowned.ambient", "entity.drowned.ambient_water", "entity.drowned.death",
            "entity.drowned.death_water", "entity.drowned.hurt", "entity.drowned.hurt_water",
            "entity.drowned.shoot", "entity.drowned.step", "entity.drowned.swim", "entity.fish.swim",
            "entity.player.swim", "entity.player.splash", "entity.player.splash.high_speed",
            "entity.puffer_fish.ambient", "entity.puffer_fish.blow_out", "entity.puffer_fish.blow_up",
            "entity.puffer_fish.death", "entity.puffer_fish.flop", "entity.puffer_fish.hurt",
            "entity.puffer_fish.sting", "entity.salmon.ambient", "entity.salmon.death",
            "entity.salmon.flop", "entity.salmon.hurt", "entity.tropical_fish.ambient",
            "entity.tropical_fish.death", "entity.tropical_fish.flop", "entity.tropical_fish.hurt",
            "entity.turtle.ambient_land", "entity.turtle.death", "entity.turtle.death_baby",
            "entity.turtle.egg_break", "entity.turtle.egg_crack", "entity.turtle.egg_hatch",
            "entity.turtle.hurt", "entity.turtle.hurt_baby", "entity.turtle.lay_egg",
            "entity.turtle.shamble", "entity.turtle.shamble_baby", "entity.turtle.swim",
            "entity.zombie.converted_to_drowned", "item.armor.equip_turtle", "item.bone_meal.use",
            "item.bucket.empty_fish", "item.bucket.fill_fish", "item.trident.hit",
            "item.trident.hit_ground", "item.trident.return", "item.trident.riptide_1",
            "item.trident.riptide_2", "item.trident.riptide_3", "item.trident.throw", "item.trident.thunder"
        };
        Map<String, SoundEvent> sounds = new LinkedHashMap<String, SoundEvent>();
        for (String name : names) {
            sounds.put(name, createEvent(name));
        }
        return sounds;
    }

    private static SoundEvent createEvent(String sound) {
        ResourceLocation name = RetroFutureUpdateAquatic.prefix(sound);
        return new SoundEvent(name).setRegistryName(name);
    }
}
