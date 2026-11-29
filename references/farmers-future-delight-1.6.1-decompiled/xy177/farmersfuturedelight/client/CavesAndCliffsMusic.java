/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.audio.ISoundEventAccessor
 *  net.minecraft.client.audio.SoundEventAccessor
 *  net.minecraft.client.audio.SoundHandler
 *  net.minecraft.init.SoundEvents
 *  net.minecraft.util.SoundEvent
 *  net.minecraftforge.client.event.sound.SoundLoadEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.relauncher.Side
 */
package xy177.farmersfuturedelight.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISoundEventAccessor;
import net.minecraft.client.audio.SoundEventAccessor;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.client.event.sound.SoundLoadEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

@Mod.EventBusSubscriber(modid="farmers_future_delight", value={Side.CLIENT})
public final class CavesAndCliffsMusic {
    private CavesAndCliffsMusic() {
    }

    @SubscribeEvent
    public static void onSoundLoad(SoundLoadEvent event) {
        if (!FFDConfig.cavesAndCliffsBackgroundMusic) {
            return;
        }
        SoundHandler handler = Minecraft.func_71410_x().func_147118_V();
        SoundEventAccessor music = handler.func_184398_a(FFDSounds.CAVES_AND_CLIFFS_MUSIC.func_187503_a());
        if (music == null || music.func_148721_a() == 0) {
            return;
        }
        CavesAndCliffsMusic.addToPool(handler, SoundEvents.field_187669_dB, music);
        CavesAndCliffsMusic.addToPool(handler, SoundEvents.field_187671_dC, music);
    }

    private static void addToPool(SoundHandler handler, SoundEvent event, SoundEventAccessor music) {
        SoundEventAccessor pool = handler.func_184398_a(event.func_187503_a());
        if (pool != null) {
            pool.func_188715_a((ISoundEventAccessor)music);
        }
    }
}

