package com.canoestudio.retrofuturebundlesofbravery;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class BundleSounds {
    private static final List<SoundEvent> ALL = new ArrayList<>();
    public static final SoundEvent INSERT = sound("item.bundle.insert");
    public static final SoundEvent INSERT_FAIL = sound("item.bundle.insert_fail");
    public static final SoundEvent REMOVE_ONE = sound("item.bundle.remove_one");
    public static final SoundEvent DROP_CONTENTS = sound("item.bundle.drop_contents");
    public static final SoundEvent BUNDLE_INSERT = INSERT;
    public static final SoundEvent BUNDLE_INSERT_FAIL = INSERT_FAIL;
    public static final SoundEvent BUNDLE_REMOVE_ONE = REMOVE_ONE;
    public static final SoundEvent BUNDLE_DROP_CONTENTS = DROP_CONTENTS;

    private BundleSounds() {
    }

    @SubscribeEvent
    public static void register(RegistryEvent.Register<SoundEvent> event) {
        event.getRegistry().registerAll(ALL.toArray(new SoundEvent[0]));
    }

    private static SoundEvent sound(String name) {
        ResourceLocation id = new ResourceLocation(Tags.MOD_ID, name);
        SoundEvent event = new SoundEvent(id).setRegistryName(id);
        ALL.add(event);
        return event;
    }
}
