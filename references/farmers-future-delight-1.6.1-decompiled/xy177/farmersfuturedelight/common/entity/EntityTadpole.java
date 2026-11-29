/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Items
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 */
package xy177.farmersfuturedelight.common.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import xy177.farmersfuturedelight.common.FFDEntityLootTables;
import xy177.farmersfuturedelight.common.advancement.FFDAdvancements;
import xy177.farmersfuturedelight.common.entity.EntityAbstractFish;
import xy177.farmersfuturedelight.common.entity.EntityFrog;
import xy177.farmersfuturedelight.common.entity.FFDAgeLock;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public final class EntityTadpole
extends EntityAbstractFish {
    public static final int GROWTH_TICKS = 24000;
    private int age;

    public EntityTadpole(World world) {
        super(world);
        this.func_70105_a(0.4f, 0.3f);
    }

    @Override
    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(6.0);
    }

    @Override
    public void func_70636_d() {
        super.func_70636_d();
        if (!this.field_70170_p.field_72995_K && this.func_70089_S() && !FFDAgeLock.isLocked((EntityLivingBase)this)) {
            this.setAge(this.age + 1);
            if (this.age == 24000) {
                this.growUp();
            }
        }
    }

    public boolean func_70631_g_() {
        return true;
    }

    @Override
    protected boolean func_70692_ba() {
        return false;
    }

    @Override
    protected void onBucketCapture(EntityPlayerMP player) {
        FFDAdvancements.TADPOLE_IN_A_BUCKET.trigger(player);
    }

    @Override
    public float func_70047_e() {
        return 0.195f;
    }

    public int getAge() {
        return this.age;
    }

    public void setAge(int age) {
        this.age = MathHelper.func_76125_a((int)age, (int)0, (int)24000);
    }

    private void growUp() {
        EntityFrog frog = new EntityFrog(this.field_70170_p);
        frog.func_70012_b(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70177_z, this.field_70125_A);
        frog.func_180482_a(this.field_70170_p.func_175649_E(frog.func_180425_c()), null);
        frog.func_94061_f(this.func_175446_cd());
        frog.func_174810_b(this.func_174814_R());
        frog.func_189654_d(this.func_189652_ae());
        frog.func_184195_f(this.func_184202_aL());
        frog.func_184224_h(this.func_190530_aW());
        if (this.func_145818_k_()) {
            frog.func_96094_a(this.func_95999_t());
            frog.func_174805_g(this.func_174833_aM());
        }
        frog.func_110163_bv();
        if (this.field_70170_p.func_72838_d((Entity)frog)) {
            this.func_184185_a(FFDSounds.TADPOLE_GROW_UP, 0.15f, 1.0f);
            this.func_70106_y();
        }
    }

    @Override
    public boolean func_184645_a(EntityPlayer player, EnumHand hand) {
        ItemStack held = player.func_184586_b(hand);
        if (held.func_77973_b() == Items.field_151123_aH && !FFDAgeLock.isLocked((EntityLivingBase)this)) {
            if (!this.field_70170_p.field_72995_K) {
                if (!player.field_71075_bZ.field_75098_d) {
                    held.func_190918_g(1);
                }
                this.setAge(this.age + 20 * (int)((float)(24000 - this.age) / 20.0f * 0.1f));
                ((WorldServer)this.field_70170_p).func_175739_a(EnumParticleTypes.VILLAGER_HAPPY, this.field_70165_t, this.field_70163_u + 0.5, this.field_70161_v, 1, 0.2, 0.1, 0.2, 0.0, new int[0]);
            }
            return true;
        }
        return super.func_184645_a(player, hand);
    }

    @Override
    protected ItemStack getBucketStack() {
        return new ItemStack(FFDItems.TADPOLE_BUCKET);
    }

    @Override
    protected SoundEvent getBucketPickupSound() {
        return FFDSounds.BUCKET_FILL_TADPOLE;
    }

    @Override
    protected void writeToBucket(ItemStack bucket) {
        super.writeToBucket(bucket);
        NBTTagCompound data = bucket.func_190925_c("EntityTag");
        data.func_74768_a("Age", this.age);
        data.func_74757_a("AgeLocked", FFDAgeLock.isLocked((EntityLivingBase)this));
    }

    @Override
    public void readFromBucket(ItemStack bucket) {
        super.readFromBucket(bucket);
        if (bucket.func_77942_o()) {
            NBTTagCompound data = bucket.func_77978_p().func_74775_l("EntityTag");
            this.setAge(data.func_74762_e("Age"));
            FFDAgeLock.applyState((EntityLivingBase)this, data.func_74767_n("AgeLocked"), 0);
        }
    }

    @Override
    public void func_70014_b(NBTTagCompound data) {
        super.func_70014_b(data);
        data.func_74768_a("Age", this.age);
    }

    @Override
    public void func_70037_a(NBTTagCompound data) {
        super.func_70037_a(data);
        this.setAge(data.func_74762_e("Age"));
    }

    protected ResourceLocation func_184647_J() {
        return FFDEntityLootTables.TADPOLE;
    }

    @Override
    protected SoundEvent getFlopSound() {
        return FFDSounds.TADPOLE_FLOP;
    }

    protected SoundEvent func_184615_bR() {
        return FFDSounds.TADPOLE_DEATH;
    }

    protected SoundEvent func_184601_bQ(DamageSource source) {
        return FFDSounds.TADPOLE_HURT;
    }
}

