/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.audio.ISound$AttenuationType
 *  net.minecraft.client.audio.MovingSound
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.SoundEvent
 */
package xy177.farmersfuturedelight.client.sound;

import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.MovingSound;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;

public final class MovingSoundNetherBiome
extends MovingSound {
    private int fadeDirection = 1;
    private int fade;

    public MovingSoundNetherBiome(SoundEvent sound) {
        super(sound, SoundCategory.AMBIENT);
        this.field_147659_g = true;
        this.field_147665_h = 0;
        this.field_147666_i = ISound.AttenuationType.NONE;
        this.field_147662_b = 0.0f;
    }

    public void func_73660_a() {
        if (this.fade < 0) {
            this.field_147668_j = true;
            return;
        }
        this.fade += this.fadeDirection;
        this.field_147662_b = Math.max(0.0f, Math.min(1.0f, (float)this.fade / 40.0f));
    }

    public void fadeOut() {
        this.fade = Math.min(this.fade, 40);
        this.fadeDirection = -1;
    }

    public void fadeIn() {
        this.fade = Math.max(0, this.fade);
        this.fadeDirection = 1;
    }
}

