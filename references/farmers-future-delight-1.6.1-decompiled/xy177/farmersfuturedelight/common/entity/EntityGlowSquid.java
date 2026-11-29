/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.EnumCreatureType
 *  net.minecraft.entity.IEntityLivingData
 *  net.minecraft.entity.passive.EntitySquid
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.world.DifficultyInstance
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.common.entity;

import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xy177.farmersfuturedelight.FarmerFutureDelight;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.entity.FFDAgeLock;
import xy177.farmersfuturedelight.common.registry.FFDEntities;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class EntityGlowSquid
extends EntitySquid {
    private static final DataParameter<Boolean> CHILD = EntityDataManager.func_187226_a(EntityGlowSquid.class, (DataSerializer)DataSerializers.field_187198_h);
    private static final DataParameter<Integer> DARK_TICKS = EntityDataManager.func_187226_a(EntityGlowSquid.class, (DataSerializer)DataSerializers.field_187192_b);
    private static final ResourceLocation LOOT_TABLE = new ResourceLocation("farmers_future_delight", "entities/glow_squid");
    private int growingAge;

    public EntityGlowSquid(World world) {
        super(world);
    }

    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a(CHILD, (Object)false);
        this.field_70180_af.func_187214_a(DARK_TICKS, (Object)0);
    }

    public boolean func_70631_g_() {
        return (Boolean)this.field_70180_af.func_187225_a(CHILD);
    }

    public void setChild(boolean child) {
        this.setGrowingAge(child ? -24000 : 0);
    }

    public int getGrowingAge() {
        return this.field_70170_p.field_72995_K ? (this.func_70631_g_() ? -1 : 0) : this.growingAge;
    }

    public void setGrowingAge(int age) {
        boolean child;
        boolean wasChild = this.growingAge < 0;
        this.growingAge = age;
        boolean bl = child = age < 0;
        if (wasChild != child || (Boolean)this.field_70180_af.func_187225_a(CHILD) != child) {
            this.field_70180_af.func_187227_b(CHILD, (Object)child);
            this.func_70105_a(child ? 0.5f : 0.8f, child ? 0.5f : 0.8f);
        }
    }

    public IEntityLivingData func_180482_a(DifficultyInstance difficulty, IEntityLivingData livingdata) {
        GlowSquidGroupData groupData;
        GlowSquidGroupData glowSquidGroupData = groupData = (livingdata = super.func_180482_a(difficulty, livingdata)) instanceof GlowSquidGroupData ? (GlowSquidGroupData)livingdata : new GlowSquidGroupData();
        if (groupData.groupSize > 0 && this.field_70146_Z.nextFloat() <= 0.05f) {
            this.setGrowingAge(-24000);
        }
        groupData.groupSize++;
        return groupData;
    }

    public void func_184206_a(DataParameter<?> key) {
        super.func_184206_a(key);
        if (CHILD.equals(key)) {
            boolean child = (Boolean)this.field_70180_af.func_187225_a(CHILD);
            this.func_70105_a(child ? 0.5f : 0.8f, child ? 0.5f : 0.8f);
        }
    }

    public void func_70636_d() {
        super.func_70636_d();
        if (this.field_70170_p.field_72995_K) {
            FarmerFutureDelight.proxy.spawnGlowParticle(this);
            return;
        }
        if (this.func_70089_S() && this.growingAge != 0 && (this.growingAge >= 0 || !FFDAgeLock.isLocked((EntityLivingBase)this))) {
            this.setGrowingAge(this.growingAge + (this.growingAge < 0 ? 1 : -1));
        }
        if (this.getDarkTicksRemaining() > 0) {
            this.setDarkTicks(this.getDarkTicksRemaining() - 1);
        }
    }

    public boolean func_70097_a(DamageSource source, float amount) {
        boolean hurt = super.func_70097_a(source, amount);
        if (hurt && !this.field_70170_p.field_72995_K && this.func_70643_av() != null) {
            this.setDarkTicks(100);
        }
        return hurt;
    }

    @SideOnly(value=Side.CLIENT)
    public void func_70103_a(byte id) {
        if (id == 20) {
            FarmerFutureDelight.proxy.spawnGlowInkParticles(this);
        } else {
            super.func_70103_a(id);
        }
    }

    public boolean func_70601_bi() {
        BlockPos pos = new BlockPos((Entity)this);
        return FFDEntities.isGlowSquidEnabled() && this.field_70170_p.field_73011_w.getDimension() == 0 && pos.func_177956_o() <= this.field_70170_p.func_181545_F() - FFDConfig.glowSquidDepthBelowSeaLevel && this.field_70170_p.func_175699_k(pos) == 0 && this.field_70170_p.func_180495_p(pos).func_185904_a() == Material.field_151586_h && this.field_70170_p.func_72917_a(this.func_174813_aQ(), (Entity)this);
    }

    public boolean isCreatureType(EnumCreatureType type, boolean forSpawnCount) {
        return (!forSpawnCount || type != EnumCreatureType.WATER_CREATURE) && super.isCreatureType(type, forSpawnCount);
    }

    public void func_70014_b(NBTTagCompound compound) {
        super.func_70014_b(compound);
        compound.func_74768_a("Age", this.growingAge);
        compound.func_74768_a("DarkTicksRemaining", this.getDarkTicksRemaining());
    }

    public void func_70037_a(NBTTagCompound compound) {
        super.func_70037_a(compound);
        this.setGrowingAge(compound.func_74764_b("Age") ? compound.func_74762_e("Age") : (compound.func_74767_n("IsBaby") ? -24000 : 0));
        this.setDarkTicks(compound.func_74762_e("DarkTicksRemaining"));
    }

    @SideOnly(value=Side.CLIENT)
    public int func_70070_b() {
        int packed = super.func_70070_b();
        int glow = Math.max(0, Math.min(15, (int)((1.0f - (float)this.getDarkTicksRemaining() / 10.0f) * 15.0f)));
        int sky = packed & 0xFFFF0000;
        int block = packed & 0xFFFF;
        return sky | Math.max(block, glow << 4);
    }

    protected SoundEvent func_184639_G() {
        return FFDSounds.GLOW_SQUID_AMBIENT;
    }

    protected SoundEvent func_184601_bQ(DamageSource source) {
        return FFDSounds.GLOW_SQUID_HURT;
    }

    protected SoundEvent func_184615_bR() {
        return FFDSounds.GLOW_SQUID_DEATH;
    }

    protected ResourceLocation func_184647_J() {
        return LOOT_TABLE;
    }

    public ItemStack getPickedResult(RayTraceResult target) {
        return FFDEntities.isGlowSquidEnabled() ? super.getPickedResult(target) : ItemStack.field_190927_a;
    }

    public int getDarkTicksRemaining() {
        return (Integer)this.field_70180_af.func_187225_a(DARK_TICKS);
    }

    private void setDarkTicks(int ticks) {
        this.field_70180_af.func_187227_b(DARK_TICKS, (Object)Math.max(0, ticks));
    }

    private static final class GlowSquidGroupData
    implements IEntityLivingData {
        private int groupSize;

        private GlowSquidGroupData() {
        }
    }
}

