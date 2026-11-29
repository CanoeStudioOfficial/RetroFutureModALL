/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.audio.ISound
 *  net.minecraft.client.audio.MovingSound
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.MathHelper
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.client.sound;

import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.MovingSound;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xy177.farmersfuturedelight.common.entity.EntityBee;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

@SideOnly(value=Side.CLIENT)
public class MovingSoundBee
extends MovingSound {
    private final EntityBee bee;
    private final boolean aggressive;

    public MovingSoundBee(EntityBee bee) {
        this(bee, bee.getAnger() > 0);
    }

    private MovingSoundBee(EntityBee bee, boolean aggressive) {
        super(aggressive ? FFDSounds.BEE_LOOP_AGGRESSIVE : FFDSounds.BEE_LOOP, SoundCategory.NEUTRAL);
        this.bee = bee;
        this.aggressive = aggressive;
        this.field_147659_g = true;
        this.field_147665_h = 0;
        this.field_147662_b = 0.01f;
        this.field_147660_d = (float)bee.field_70165_t;
        this.field_147661_e = (float)bee.field_70163_u;
        this.field_147658_f = (float)bee.field_70161_v;
    }

    public void func_73660_a() {
        boolean isAggressive;
        if (this.bee.field_70128_L) {
            this.field_147668_j = true;
            return;
        }
        boolean bl = isAggressive = this.bee.getAnger() > 0;
        if (isAggressive != this.aggressive) {
            this.field_147668_j = true;
            Minecraft.func_71410_x().func_147118_V().func_147681_a((ISound)new MovingSoundBee(this.bee, isAggressive), 0);
            return;
        }
        this.field_147660_d = (float)this.bee.field_70165_t;
        this.field_147661_e = (float)this.bee.field_70163_u;
        this.field_147658_f = (float)this.bee.field_70161_v;
        if (this.bee.func_174814_R()) {
            this.field_147662_b = 0.0f;
            return;
        }
        float speed = MathHelper.func_76133_a((double)(this.bee.field_70159_w * this.bee.field_70159_w + this.bee.field_70179_y * this.bee.field_70179_y));
        if (speed < 0.01f) {
            this.field_147663_c = 0.0f;
            this.field_147662_b = 0.0f;
            return;
        }
        float minPitch = this.bee.func_70631_g_() ? 1.1f : 0.7f;
        float maxPitch = this.bee.func_70631_g_() ? 1.5f : 1.1f;
        this.field_147663_c = minPitch + MathHelper.func_76131_a((float)speed, (float)minPitch, (float)maxPitch) * (maxPitch - minPitch);
        this.field_147662_b = MathHelper.func_76131_a((float)speed, (float)0.0f, (float)0.5f) * 1.2f;
    }
}

