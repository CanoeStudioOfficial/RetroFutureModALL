/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.material.Material
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.audio.ISound$AttenuationType
 *  net.minecraft.client.audio.MovingSound
 *  net.minecraft.client.entity.EntityPlayerSP
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.SoundEvent
 */
package xy177.farmersfuturedelight.client.sound;

import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.MovingSound;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;

public final class MovingSoundUnderwater
extends MovingSound {
    private final EntityPlayerSP player;
    private int fade;

    public MovingSoundUnderwater(EntityPlayerSP player, SoundEvent sound, boolean looping) {
        super(sound, SoundCategory.AMBIENT);
        this.player = player;
        this.field_147659_g = looping;
        this.field_147665_h = 0;
        this.field_147666_i = ISound.AttenuationType.NONE;
        this.field_147662_b = looping ? 0.025f : 1.0f;
    }

    public void func_73660_a() {
        Minecraft minecraft = Minecraft.func_71410_x();
        if (this.player.field_70128_L || minecraft.field_71439_g != this.player || minecraft.field_71441_e != this.player.field_70170_p || this.field_147659_g && this.fade < 0) {
            this.field_147668_j = true;
            return;
        }
        boolean underwater = this.player.func_70055_a(Material.field_151586_h);
        if (!this.field_147659_g) {
            this.field_147668_j = !underwater;
            return;
        }
        this.fade = Math.min(40, underwater ? this.fade + 1 : this.fade - 2);
        this.field_147662_b = Math.max(0.0f, Math.min((float)this.fade / 40.0f, 1.0f));
    }
}

