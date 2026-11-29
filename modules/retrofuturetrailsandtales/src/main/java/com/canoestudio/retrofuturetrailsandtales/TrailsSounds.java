package com.canoestudio.retrofuturetrailsandtales;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.block.SoundType;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class TrailsSounds {
    private static final List<SoundEvent> ALL = new ArrayList<>();

    public static final SoundEvent BAMBOO_BREAK =
            sound("block.bamboo.break");
    public static final SoundEvent BAMBOO_STEP =
            sound("block.bamboo.step");
    public static final SoundEvent BAMBOO_PLACE =
            sound("block.bamboo.place");
    public static final SoundEvent BAMBOO_HIT =
            sound("block.bamboo.hit");
    public static final SoundEvent BAMBOO_FALL =
            sound("block.bamboo.fall");
    public static final SoundType BAMBOO = new SoundType(1.0F, 1.0F,
            BAMBOO_BREAK, BAMBOO_STEP, BAMBOO_PLACE, BAMBOO_HIT,
            BAMBOO_FALL);
    public static final SoundType BAMBOO_SAPLING = new SoundType(1.0F, 1.0F,
            sound("block.bamboo_sapling.break"),
            BAMBOO_STEP,
            sound("block.bamboo_sapling.place"),
            sound("block.bamboo_sapling.hit"),
            BAMBOO_FALL);
    public static final SoundType CHERRY_LEAVES = new SoundType(1.0F, 1.0F,
            sound("block.cherry_leaves.break"),
            sound("block.cherry_leaves.step"),
            sound("block.cherry_leaves.place"),
            sound("block.cherry_leaves.hit"),
            sound("block.cherry_leaves.fall"));

    public static final SoundEvent CAMEL_AMBIENT = sound("entity.camel.ambient");
    public static final SoundEvent CAMEL_HURT = sound("entity.camel.hurt");
    public static final SoundEvent CAMEL_DEATH = sound("entity.camel.death");
    public static final SoundEvent CAMEL_EAT = sound("entity.camel.eat");
    public static final SoundEvent CAMEL_STEP = sound("entity.camel.step");
    public static final SoundEvent CAMEL_STEP_SAND = sound("entity.camel.step_sand");
    public static final SoundEvent CAMEL_SADDLE = sound("entity.camel.saddle");
    public static final SoundEvent CAMEL_SIT = sound("entity.camel.sit");
    public static final SoundEvent CAMEL_STAND = sound("entity.camel.stand");
    public static final SoundEvent CAMEL_DASH = sound("entity.camel.dash");
    public static final SoundEvent CAMEL_DASH_READY = sound("entity.camel.dash_ready");

    public static final SoundEvent SNIFFER_IDLE = sound("entity.sniffer.idle");
    public static final SoundEvent SNIFFER_HURT = sound("entity.sniffer.hurt");
    public static final SoundEvent SNIFFER_DEATH = sound("entity.sniffer.death");
    public static final SoundEvent SNIFFER_STEP = sound("entity.sniffer.step");
    public static final SoundEvent SNIFFER_EAT = sound("entity.sniffer.eat");
    public static final SoundEvent SNIFFER_SCENTING = sound("entity.sniffer.scenting");
    public static final SoundEvent SNIFFER_SNIFFING = sound("entity.sniffer.sniffing");
    public static final SoundEvent SNIFFER_SEARCHING = sound("entity.sniffer.searching");
    public static final SoundEvent SNIFFER_DIGGING = sound("entity.sniffer.digging");
    public static final SoundEvent SNIFFER_DIGGING_STOP = sound("entity.sniffer.digging_stop");
    public static final SoundEvent SNIFFER_DROP_SEED = sound("entity.sniffer.drop_seed");
    public static final SoundEvent SNIFFER_HAPPY = sound("entity.sniffer.happy");
    public static final SoundEvent SNIFFER_EGG_PLOP = sound("block.sniffer_egg.plop");
    public static final SoundEvent SNIFFER_EGG_CRACK =
            sound("block.sniffer_egg.crack");
    public static final SoundEvent SNIFFER_EGG_HATCH =
            sound("block.sniffer_egg.hatch");
    public static final SoundEvent BRUSH_GENERIC =
            sound("item.brush.brushing.generic");
    public static final SoundEvent BRUSH_SAND =
            sound("item.brush.brushing.sand");
    public static final SoundEvent BRUSH_SAND_COMPLETE =
            sound("item.brush.brushing.sand.complete");
    public static final SoundEvent BRUSH_GRAVEL =
            sound("item.brush.brushing.gravel");
    public static final SoundEvent BRUSH_GRAVEL_COMPLETE =
            sound("item.brush.brushing.gravel.complete");
    public static final SoundEvent DECORATED_POT_BREAK =
            sound("block.decorated_pot.break");
    public static final SoundEvent DECORATED_POT_STEP =
            sound("block.decorated_pot.step");
    public static final SoundEvent DECORATED_POT_PLACE =
            sound("block.decorated_pot.place");
    public static final SoundEvent DECORATED_POT_HIT =
            sound("block.decorated_pot.hit");
    public static final SoundEvent DECORATED_POT_FALL =
            sound("block.decorated_pot.fall");
    public static final SoundType DECORATED_POT = new SoundType(
            1.0F, 1.0F, DECORATED_POT_BREAK, DECORATED_POT_STEP,
            DECORATED_POT_PLACE, DECORATED_POT_HIT, DECORATED_POT_FALL);
    public static final SoundEvent DECORATED_POT_INSERT =
            sound("block.decorated_pot.insert");
    public static final SoundEvent DECORATED_POT_INSERT_FAIL =
            sound("block.decorated_pot.insert_fail");
    public static final SoundEvent DECORATED_POT_SHATTER =
            sound("block.decorated_pot.shatter");
    public static final SoundEvent BOOKSHELF_INSERT =
            sound("block.chiseled_bookshelf.insert");
    public static final SoundEvent BOOKSHELF_INSERT_ENCHANTED =
            sound("block.chiseled_bookshelf.insert.enchanted");
    public static final SoundEvent BOOKSHELF_PICKUP =
            sound("block.chiseled_bookshelf.pickup");
    public static final SoundEvent BOOKSHELF_PICKUP_ENCHANTED =
            sound("block.chiseled_bookshelf.pickup.enchanted");
    public static final SoundEvent MUSIC_DISC_RELIC =
            sound("music_disc.relic");
    public static final SoundEvent SIGN_WAXED_INTERACT_FAIL =
            sound("block.hanging_sign.waxed_interact_fail");

    private TrailsSounds() {
    }

    @SubscribeEvent
    public static void register(RegistryEvent.Register<SoundEvent> event) {
        for (SoundEvent sound : ALL) {
            if (!event.getRegistry().containsKey(sound.getRegistryName())) {
                event.getRegistry().register(sound);
            }
        }
    }

    private static SoundEvent sound(String name) {
        ResourceLocation id = new ResourceLocation(Tags.MOD_ID, name);
        SoundEvent event = new SoundEvent(id).setRegistryName(id);
        ALL.add(event);
        return event;
    }
}
