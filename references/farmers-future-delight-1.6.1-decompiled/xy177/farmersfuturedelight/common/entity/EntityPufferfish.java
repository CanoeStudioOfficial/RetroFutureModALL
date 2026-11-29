/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityList
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.monster.EntityGuardian
 *  net.minecraft.entity.passive.EntitySquid
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.MobEffects
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.scoreboard.Team
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.entity;

import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.monster.EntityGuardian;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.potion.PotionEffect;
import net.minecraft.scoreboard.Team;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.FFDEntityLootTables;
import xy177.farmersfuturedelight.common.entity.EntityAbstractFish;
import xy177.farmersfuturedelight.common.entity.EntityCod;
import xy177.farmersfuturedelight.common.entity.EntityDolphin;
import xy177.farmersfuturedelight.common.entity.EntityGlowSquid;
import xy177.farmersfuturedelight.common.entity.EntitySalmon;
import xy177.farmersfuturedelight.common.entity.EntityTropicalFish;
import xy177.farmersfuturedelight.common.entity.EntityTurtle;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class EntityPufferfish
extends EntityAbstractFish {
    private static final DataParameter<Integer> PUFF_STATE = EntityDataManager.func_187226_a(EntityPufferfish.class, (DataSerializer)DataSerializers.field_187192_b);
    private int inflateTicks;
    private int deflateTicks;
    private float baseWidth = -1.0f;
    private float baseHeight;

    public EntityPufferfish(World world) {
        super(world);
        this.func_70105_a(0.7f, 0.7f);
    }

    @Override
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a(PUFF_STATE, (Object)0);
    }

    @Override
    protected void func_184651_r() {
        super.func_184651_r();
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new PuffGoal(this));
    }

    public int getPuffState() {
        return (Integer)this.field_70180_af.func_187225_a(PUFF_STATE);
    }

    public void setPuffState(int state) {
        int clamped = Math.max(0, Math.min(2, state));
        this.field_70180_af.func_187227_b(PUFF_STATE, (Object)clamped);
        this.updatePuffSize(clamped);
    }

    public void func_184206_a(DataParameter<?> key) {
        if (PUFF_STATE.equals(key)) {
            this.updatePuffSize(this.getPuffState());
        }
        super.func_184206_a(key);
    }

    protected final void func_70105_a(float width, float height) {
        boolean initialized = this.baseWidth > 0.0f;
        this.baseWidth = width;
        this.baseHeight = height;
        if (!initialized) {
            this.updatePuffSize(0);
        }
    }

    private void updatePuffSize(int state) {
        if (this.baseWidth <= 0.0f) {
            return;
        }
        float scale = state == 0 ? 0.5f : (state == 1 ? 0.7f : 1.0f);
        super.func_70105_a(this.baseWidth * scale, this.baseHeight * scale);
    }

    public void func_70071_h_() {
        if (this.func_70089_S() && !this.field_70170_p.field_72995_K) {
            if (this.inflateTicks > 0) {
                if (this.getPuffState() == 0) {
                    this.func_184185_a(FFDSounds.PUFFERFISH_BLOW_UP, this.func_70599_aP(), this.func_70647_i());
                    this.setPuffState(1);
                } else if (this.inflateTicks > 40 && this.getPuffState() == 1) {
                    this.func_184185_a(FFDSounds.PUFFERFISH_BLOW_UP, this.func_70599_aP(), this.func_70647_i());
                    this.setPuffState(2);
                }
                ++this.inflateTicks;
            } else if (this.getPuffState() != 0) {
                if (this.deflateTicks > 60 && this.getPuffState() == 2) {
                    this.func_184185_a(FFDSounds.PUFFERFISH_BLOW_OUT, this.func_70599_aP(), this.func_70647_i());
                    this.setPuffState(1);
                } else if (this.deflateTicks > 100 && this.getPuffState() == 1) {
                    this.func_184185_a(FFDSounds.PUFFERFISH_BLOW_OUT, this.func_70599_aP(), this.func_70647_i());
                    this.setPuffState(0);
                }
                ++this.deflateTicks;
            }
        }
        super.func_70071_h_();
    }

    @Override
    public void func_70636_d() {
        super.func_70636_d();
        if (!this.field_70170_p.field_72995_K && this.func_70089_S() && this.getPuffState() > 0) {
            List entities = this.field_70170_p.func_175647_a(EntityLiving.class, this.func_174813_aQ().func_186662_g(0.3), EntityPufferfish::isThreat);
            for (EntityLiving entity : entities) {
                if (!entity.func_70089_S()) continue;
                this.sting((EntityLivingBase)entity);
            }
        }
    }

    public void func_70100_b_(EntityPlayer player) {
        if (!this.field_70170_p.field_72995_K && this.getPuffState() > 0 && EntityPufferfish.isThreat((EntityLivingBase)player)) {
            this.sting((EntityLivingBase)player);
        }
    }

    private void sting(EntityLivingBase entity) {
        if (!this.teamsAllowDamage(entity)) {
            return;
        }
        int state = this.getPuffState();
        if (entity.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)this), 1.0f + (float)state)) {
            entity.func_70690_d(new PotionEffect(MobEffects.field_76436_u, 60 * state, 0));
            this.func_184185_a(FFDSounds.PUFFERFISH_STING, 1.0f, 1.0f);
        }
    }

    private static boolean isThreat(EntityLivingBase entity) {
        if (entity == null || EntityPufferfish.isNotScary(entity)) {
            return false;
        }
        if (entity instanceof EntityPlayer) {
            EntityPlayer player = (EntityPlayer)entity;
            return !player.func_184812_l_() && !player.func_175149_v();
        }
        return true;
    }

    private static boolean isNotScary(EntityLivingBase entity) {
        if (entity instanceof EntityTurtle || entity instanceof EntityGuardian || entity instanceof EntityCod || entity instanceof EntityPufferfish || entity instanceof EntitySalmon || entity instanceof EntityTropicalFish || entity instanceof EntityDolphin || entity instanceof EntitySquid || entity instanceof EntityGlowSquid) {
            return true;
        }
        ResourceLocation id = EntityList.func_191301_a((Entity)entity);
        if (id == null || !"futuremc".equals(id.func_110624_b()) && !"oe".equals(id.func_110624_b())) {
            return false;
        }
        String path = id.func_110623_a();
        return "cod".equals(path) || "pufferfish".equals(path) || "salmon".equals(path) || "tropical_fish".equals(path) || "dolphin".equals(path) || "turtle".equals(path) || "glow_squid".equals(path);
    }

    private boolean teamsAllowDamage(EntityLivingBase entity) {
        Team team = this.func_96124_cp();
        return team == null || !this.func_184191_r((Entity)entity) || team.func_96665_g();
    }

    @Override
    protected ItemStack getBucketStack() {
        return FFDItems.effectiveStack(FFDItems.PUFFERFISH_BUCKET);
    }

    @Override
    public void func_70014_b(NBTTagCompound compound) {
        super.func_70014_b(compound);
        compound.func_74768_a("PuffState", this.getPuffState());
    }

    @Override
    public void func_70037_a(NBTTagCompound compound) {
        super.func_70037_a(compound);
        this.setPuffState(compound.func_74762_e("PuffState"));
    }

    protected ResourceLocation func_184647_J() {
        return FFDEntityLootTables.PUFFERFISH;
    }

    protected SoundEvent func_184639_G() {
        return FFDSounds.PUFFERFISH_AMBIENT;
    }

    protected SoundEvent func_184601_bQ(DamageSource source) {
        return FFDSounds.PUFFERFISH_HURT;
    }

    protected SoundEvent func_184615_bR() {
        return FFDSounds.PUFFERFISH_DEATH;
    }

    @Override
    protected SoundEvent getFlopSound() {
        return FFDSounds.PUFFERFISH_FLOP;
    }

    private static final class PuffGoal
    extends EntityAIBase {
        private final EntityPufferfish fish;

        private PuffGoal(EntityPufferfish fish) {
            this.fish = fish;
        }

        public boolean func_75250_a() {
            return !this.fish.field_70170_p.func_175647_a(EntityLivingBase.class, this.fish.func_174813_aQ().func_186662_g(2.0), x$0 -> EntityPufferfish.isThreat(x$0)).isEmpty();
        }

        public boolean func_75253_b() {
            return this.func_75250_a();
        }

        public void func_75249_e() {
            this.fish.inflateTicks = 1;
            this.fish.deflateTicks = 0;
        }

        public void func_75251_c() {
            this.fish.inflateTicks = 0;
        }
    }
}

