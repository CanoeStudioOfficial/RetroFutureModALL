/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 */
package xy177.farmersfuturedelight.common.entity.ai;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import xy177.farmersfuturedelight.common.entity.EntityFox;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class EntityAIFoxSleep
extends EntityAIBase {
    private final EntityFox fox;
    private int checkCooldown;

    public EntityAIFoxSleep(EntityFox fox) {
        this.fox = fox;
        this.func_75248_a(3);
    }

    public boolean func_75250_a() {
        if (this.checkCooldown-- > 0 || !this.fox.field_70170_p.func_72935_r() || this.fox.func_70090_H() || this.fox.func_70638_az() != null || !this.fox.field_70122_E) {
            return false;
        }
        this.checkCooldown = 100 + this.fox.func_70681_au().nextInt(100);
        BlockPos above = this.fox.func_180425_c().func_177984_a();
        return !this.fox.field_70170_p.func_175678_i(above) && !this.nearbyThreat();
    }

    public boolean func_75253_b() {
        return this.fox.field_70170_p.func_72935_r() && !this.fox.func_70090_H() && this.fox.func_70638_az() == null && !this.nearbyThreat();
    }

    public void func_75249_e() {
        this.fox.setSleeping(true);
        this.fox.setSitting(false);
        this.fox.func_70661_as().func_75499_g();
        this.fox.playFoxSound(FFDSounds.FOX_SLEEP);
    }

    public void func_75251_c() {
        this.fox.setSleeping(false);
    }

    private boolean nearbyThreat() {
        AxisAlignedBB bounds = this.fox.func_174813_aQ().func_72314_b(12.0, 6.0, 12.0);
        for (EntityPlayer player : this.fox.field_70170_p.func_72872_a(EntityPlayer.class, bounds)) {
            if (this.fox.trusts((EntityLivingBase)player) || player.func_184812_l_() || player.func_175149_v()) continue;
            return true;
        }
        return false;
    }
}

