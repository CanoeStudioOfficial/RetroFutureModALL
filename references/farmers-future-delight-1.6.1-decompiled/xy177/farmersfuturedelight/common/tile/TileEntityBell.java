/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.init.MobEffects
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.ITickable
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.tile;

import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.init.MobEffects;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ITickable;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.block.BlockBell;
import xy177.farmersfuturedelight.common.raid.FFDRaidCaptains;
import xy177.farmersfuturedelight.common.raid.FFDRaidVillagers;
import xy177.farmersfuturedelight.common.registry.FFDRaidContent;

public class TileEntityBell
extends TileEntity
implements ITickable {
    private int ticks;
    private boolean shaking;
    private boolean powered;
    private EnumFacing direction = EnumFacing.NORTH;
    private long lastRingTimestamp;
    private List<EntityLivingBase> nearbyEntities;
    private boolean resonating;
    private int resonationTicks;

    public boolean shouldRefresh(World world, BlockPos pos, IBlockState oldState, IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }

    public void ring(EnumFacing hitDirection) {
        this.direction = hitDirection;
        this.ticks = 0;
        this.shaking = true;
        this.field_145850_b.func_175641_c(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c).func_177230_c(), 1, hitDirection.func_176745_a());
    }

    public boolean isPowered() {
        return this.powered;
    }

    public void setPowered(boolean value) {
        this.powered = value;
        this.func_70296_d();
    }

    public void onLoad() {
        if (!this.field_145850_b.field_72995_K && this.func_145838_q() instanceof BlockBell) {
            ((BlockBell)this.func_145838_q()).updatePower(this.field_145850_b, this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c));
        }
    }

    public NBTTagCompound func_189515_b(NBTTagCompound tag) {
        super.func_189515_b(tag);
        tag.func_74757_a("Powered", this.powered);
        return tag;
    }

    public void func_145839_a(NBTTagCompound tag) {
        super.func_145839_a(tag);
        this.powered = tag.func_74767_n("Powered");
    }

    public boolean func_145842_c(int eventId, int parameter) {
        if (eventId != 1) {
            return super.func_145842_c(eventId, parameter);
        }
        this.direction = EnumFacing.func_82600_a((int)parameter);
        this.updateEntities();
        this.resonationTicks = 0;
        this.ticks = 0;
        this.shaking = true;
        return true;
    }

    public void func_73660_a() {
        if (this.shaking && ++this.ticks >= 50) {
            this.ticks = 0;
            this.shaking = false;
        }
        if (this.ticks >= 5 && this.resonationTicks == 0 && this.hasNearbyRaider()) {
            this.resonating = true;
            this.field_145850_b.func_184133_a(null, this.field_174879_c, FFDRaidContent.BELL_RESONATE, SoundCategory.BLOCKS, 1.0f, 1.0f);
        }
        if (this.resonating) {
            if (this.resonationTicks < 40) {
                ++this.resonationTicks;
            } else {
                this.finishResonating();
                this.resonating = false;
            }
        }
    }

    private void updateEntities() {
        long now = this.field_145850_b.func_82737_E();
        if (this.nearbyEntities == null || now > this.lastRingTimestamp + 60L) {
            this.lastRingTimestamp = now;
            this.nearbyEntities = this.field_145850_b.func_72872_a(EntityLivingBase.class, new AxisAlignedBB(this.field_174879_c).func_186662_g(Math.max(48.0, (double)FFDConfig.bellRaidHighlightRange)));
        }
        if (!this.field_145850_b.field_72995_K) {
            for (EntityLivingBase entity : this.nearbyEntities) {
                if (!(entity instanceof EntityVillager) || !this.withinRange(entity, 32.0)) continue;
                FFDRaidVillagers.heardBell((EntityVillager)entity, now);
            }
        }
    }

    private boolean withinRange(EntityLivingBase entity, double range) {
        return entity.func_70089_S() && !entity.field_70128_L && entity.func_174831_c(this.field_174879_c) < range * range;
    }

    private boolean hasNearbyRaider() {
        if (this.nearbyEntities == null) {
            return false;
        }
        for (EntityLivingBase entity : this.nearbyEntities) {
            if (!this.withinRange(entity, 32.0) || !FFDRaidCaptains.isRaider(entity)) continue;
            return true;
        }
        return false;
    }

    private void finishResonating() {
        if (this.nearbyEntities == null) {
            return;
        }
        int nearbyCount = 0;
        for (EntityLivingBase entity : this.nearbyEntities) {
            if (!(entity.func_174831_c(this.field_174879_c) < (double)(FFDConfig.bellRaidHighlightRange * FFDConfig.bellRaidHighlightRange))) continue;
            ++nearbyCount;
        }
        int color = 16700985;
        int particles = Math.max(3, Math.min(15, (nearbyCount - 21) / -2));
        for (EntityLivingBase entity : this.nearbyEntities) {
            double deltaZ;
            if (!this.withinRange(entity, FFDConfig.bellRaidHighlightRange) || !FFDRaidCaptains.isRaider(entity)) continue;
            if (!this.field_145850_b.field_72995_K) {
                entity.func_70690_d(new PotionEffect(MobEffects.field_188423_x, 60));
                continue;
            }
            double deltaX = entity.field_70165_t - (double)this.field_174879_c.func_177958_n();
            double distance = Math.sqrt(deltaX * deltaX + (deltaZ = entity.field_70161_v - (double)this.field_174879_c.func_177952_p()) * deltaZ);
            if (distance < 1.0E-7) continue;
            for (int index = 0; index < particles; ++index) {
                this.field_145850_b.func_175688_a(EnumParticleTypes.SPELL_MOB, (double)this.field_174879_c.func_177958_n() + 0.5 + deltaX / distance, (double)this.field_174879_c.func_177956_o() + 0.5, (double)this.field_174879_c.func_177952_p() + 0.5 + deltaZ / distance, (double)((color += 5) >> 16 & 0xFF) / 255.0, (double)(color >> 8 & 0xFF) / 255.0, (double)(color & 0xFF) / 255.0, new int[0]);
            }
        }
    }

    public float getTicks(float partialTicks) {
        return (float)this.ticks + partialTicks;
    }

    public EnumFacing getDirection() {
        return this.shaking ? this.direction : null;
    }
}

