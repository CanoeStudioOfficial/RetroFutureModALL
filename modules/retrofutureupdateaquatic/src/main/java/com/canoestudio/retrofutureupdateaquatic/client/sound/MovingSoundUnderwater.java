package com.canoestudio.retrofutureupdateaquatic.client.sound;

import com.canoestudio.retrofuturemccore.api.fluid.FluidloggedSupport;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.MovingSound;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;

/** Fades the underwater loop as the local player enters or leaves water. */
public final class MovingSoundUnderwater extends MovingSound {

    private final EntityPlayerSP player;
    private int fade;

    public MovingSoundUnderwater(EntityPlayerSP player, SoundEvent sound, boolean looping) {
        super(sound, SoundCategory.AMBIENT);
        this.player = player;
        this.repeat = looping;
        this.repeatDelay = 0;
        this.attenuationType = ISound.AttenuationType.NONE;
        this.volume = looping ? 1.0F / 40.0F : 1.0F;
    }

    @Override
    public void update() {
        Minecraft minecraft = Minecraft.getMinecraft();
        if (this.player.isDead || minecraft.player != this.player
                || minecraft.world != this.player.world || this.repeat && this.fade < 0) {
            this.donePlaying = true;
            return;
        }
        boolean underwater = FluidloggedSupport.isEntityInWater(this.player);
        if (!this.repeat) {
            this.donePlaying = !underwater;
            return;
        }
        this.fade = Math.min(40, underwater ? this.fade + 1 : this.fade - 2);
        this.volume = Math.max(0.0F, Math.min(this.fade / 40.0F, 1.0F));
    }
}
