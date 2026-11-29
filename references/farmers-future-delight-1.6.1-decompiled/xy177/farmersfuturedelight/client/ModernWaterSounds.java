/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.material.Material
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.audio.ISound
 *  net.minecraft.client.entity.EntityPlayerSP
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.SoundEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$ClientTickEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.relauncher.Side
 */
package xy177.farmersfuturedelight.client;

import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import xy177.farmersfuturedelight.client.sound.MovingSoundUnderwater;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

@Mod.EventBusSubscriber(modid="farmers_future_delight", value={Side.CLIENT})
public final class ModernWaterSounds {
    private static EntityPlayerSP trackedPlayer;
    private static boolean wasUnderwater;
    private static MovingSoundUnderwater loop;

    private ModernWaterSounds() {
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        Minecraft minecraft = Minecraft.func_71410_x();
        EntityPlayerSP player = minecraft.field_71439_g;
        if (minecraft.field_71441_e == null || player == null) {
            ModernWaterSounds.reset(minecraft);
            return;
        }
        if (minecraft.func_147113_T()) {
            return;
        }
        if (trackedPlayer != player) {
            ModernWaterSounds.reset(minecraft);
            trackedPlayer = player;
        }
        boolean underwater = player.func_70055_a(Material.field_151586_h);
        if (!player.func_175149_v()) {
            if (underwater && !wasUnderwater) {
                minecraft.field_71441_e.func_184134_a(player.field_70165_t, player.field_70163_u, player.field_70161_v, FFDSounds.UNDERWATER_ENTER, SoundCategory.AMBIENT, 1.0f, 1.0f, false);
                if (loop != null) {
                    minecraft.func_147118_V().func_147683_b((ISound)loop);
                }
                loop = new MovingSoundUnderwater(player, FFDSounds.UNDERWATER_LOOP, true);
                minecraft.func_147118_V().func_147682_a((ISound)loop);
            } else if (!underwater && wasUnderwater) {
                minecraft.field_71441_e.func_184134_a(player.field_70165_t, player.field_70163_u, player.field_70161_v, FFDSounds.UNDERWATER_EXIT, SoundCategory.AMBIENT, 1.0f, 1.0f, false);
            }
        }
        wasUnderwater = underwater;
        if (underwater) {
            SoundEvent addition;
            float random = minecraft.field_71441_e.field_73012_v.nextFloat();
            Object object = random < 1.0E-4f ? FFDSounds.UNDERWATER_ADDITIONS_ULTRA_RARE : (random < 0.001f ? FFDSounds.UNDERWATER_ADDITIONS_RARE : (addition = random < 0.01f ? FFDSounds.UNDERWATER_ADDITIONS : null));
            if (addition != null) {
                minecraft.func_147118_V().func_147682_a((ISound)new MovingSoundUnderwater(player, addition, false));
            }
        }
    }

    private static void reset(Minecraft minecraft) {
        if (loop != null) {
            minecraft.func_147118_V().func_147683_b((ISound)loop);
        }
        loop = null;
        trackedPlayer = null;
        wasUnderwater = false;
    }
}

