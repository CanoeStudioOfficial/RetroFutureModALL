/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityAgeable
 *  net.minecraft.entity.EntityCreature
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAINearestAttackableTarget
 *  net.minecraft.entity.ai.EntityAIPanic
 *  net.minecraft.entity.ai.EntityAITarget
 *  net.minecraft.entity.monster.AbstractIllager
 *  net.minecraft.entity.monster.EntityPigZombie
 *  net.minecraft.entity.monster.EntityZombie
 *  net.minecraft.entity.passive.AbstractHorse
 *  net.minecraft.entity.passive.EntityLlama
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.ai.EntityAITarget;
import net.minecraft.entity.monster.AbstractIllager;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.passive.AbstractHorse;
import net.minecraft.entity.passive.EntityLlama;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.entity.EntityWanderingTrader;

public class EntityTraderLlama
extends EntityLlama {
    private int despawnDelay = 47999;

    public EntityTraderLlama(World world) {
        super(world);
    }

    protected void func_184651_r() {
        super.func_184651_r();
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIPanic((EntityCreature)this, 2.0));
        this.field_70715_bh.func_75776_a(1, (EntityAIBase)new DefendTraderGoal(this));
        this.field_70715_bh.func_75776_a(2, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, EntityZombie.class, 10, true, false, target -> !(target instanceof EntityPigZombie)));
        this.field_70715_bh.func_75776_a(2, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, AbstractIllager.class, true));
    }

    public int getDespawnDelay() {
        return this.despawnDelay;
    }

    public void setDespawnDelay(int ticks) {
        this.despawnDelay = ticks;
    }

    protected void func_110237_h(EntityPlayer player) {
        if (!(this.func_110166_bE() instanceof EntityWanderingTrader)) {
            super.func_110237_h(player);
        }
    }

    public void func_70636_d() {
        super.func_70636_d();
        if (this.field_70170_p.field_72995_K || this.func_110248_bS() || this.func_104002_bU() || this.func_110167_bD() && !(this.func_110166_bE() instanceof EntityWanderingTrader) || this.func_184188_bt().size() == 1 && this.func_184188_bt().get(0) instanceof EntityPlayer) {
            return;
        }
        Entity holder = this.func_110166_bE();
        int n = this.despawnDelay = holder instanceof EntityWanderingTrader ? ((EntityWanderingTrader)holder).getDespawnDelay() - 1 : this.despawnDelay - 1;
        if (this.despawnDelay <= 0) {
            this.func_110160_i(false, false);
            this.func_70106_y();
        }
    }

    public EntityLlama func_90011_a(EntityAgeable mate) {
        EntityTraderLlama child = new EntityTraderLlama(this.field_70170_p);
        this.func_190681_a(mate, (AbstractHorse)child);
        EntityLlama partner = (EntityLlama)mate;
        int strength = this.field_70146_Z.nextInt(Math.max(this.func_190707_dL(), partner.func_190707_dL())) + 1;
        if (this.field_70146_Z.nextFloat() < 0.03f) {
            ++strength;
        }
        NBTTagCompound attributes = new NBTTagCompound();
        child.func_70014_b(attributes);
        attributes.func_74768_a("Strength", Math.min(5, strength));
        attributes.func_74768_a("Variant", this.field_70146_Z.nextBoolean() ? this.func_190719_dM() : partner.func_190719_dM());
        child.func_70037_a(attributes);
        child.func_110163_bv();
        return child;
    }

    public void func_70014_b(NBTTagCompound compound) {
        super.func_70014_b(compound);
        compound.func_74768_a("DespawnDelay", this.despawnDelay);
    }

    public void func_70037_a(NBTTagCompound compound) {
        super.func_70037_a(compound);
        this.despawnDelay = compound.func_150297_b("DespawnDelay", 99) ? compound.func_74762_e("DespawnDelay") : 47999;
    }

    private static final class DefendTraderGoal
    extends EntityAITarget {
        private final EntityTraderLlama llama;
        private EntityLivingBase attacker;
        private int lastRevenge;

        private DefendTraderGoal(EntityTraderLlama llama) {
            super((EntityCreature)llama, false);
            this.llama = llama;
            this.func_75248_a(1);
        }

        public boolean func_75250_a() {
            Entity holder = this.llama.func_110166_bE();
            if (!(holder instanceof EntityWanderingTrader)) {
                return false;
            }
            EntityWanderingTrader trader = (EntityWanderingTrader)holder;
            this.attacker = trader.func_70643_av();
            return trader.func_142015_aE() != this.lastRevenge && this.func_75296_a(this.attacker, false);
        }

        public void func_75249_e() {
            this.llama.func_70624_b(this.attacker);
            Entity holder = this.llama.func_110166_bE();
            if (holder instanceof EntityWanderingTrader) {
                this.lastRevenge = ((EntityWanderingTrader)holder).func_142015_aE();
            }
            super.func_75249_e();
        }
    }
}

