/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.math.Vec3i
 */
package xy177.farmersfuturedelight.common.entity.ai;

import net.minecraft.entity.Entity;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import xy177.farmersfuturedelight.common.raid.FFDRaidVillagers;
import xy177.farmersfuturedelight.common.registry.FFDRaidContent;
import xy177.farmersfuturedelight.common.registry.FFDVillagerHomes;
import xy177.farmersfuturedelight.common.registry.FFDVillagerRoutines;

public final class EntityAIVillagerHeroGift
extends EntityAIBase {
    private final EntityVillager villager;
    private EntityPlayer hero;
    private int cooldown = 600;
    private long lastEligibleTick = -1L;
    private long started;
    private boolean given;

    public EntityAIVillagerHeroGift(EntityVillager villager) {
        this.villager = villager;
        this.func_75248_a(3);
    }

    public boolean func_75250_a() {
        this.hero = this.nearestVisiblePlayer();
        FFDVillagerRoutines.Activity activity = FFDVillagerRoutines.getActivity(this.villager);
        if (!this.available() || this.hero == null || !this.hero.func_70644_a(FFDRaidContent.HERO_OF_THE_VILLAGE) || activity != FFDVillagerRoutines.Activity.IDLE && activity != FFDVillagerRoutines.Activity.WORK && activity != FFDVillagerRoutines.Activity.MEET) {
            this.lastEligibleTick = -1L;
            return false;
        }
        long now = this.villager.field_70170_p.func_82737_E();
        this.cooldown -= this.lastEligibleTick < 0L ? 1 : (int)Math.max(1L, Math.min(3L, now - this.lastEligibleTick));
        this.lastEligibleTick = now;
        return this.cooldown <= 0;
    }

    private EntityPlayer nearestVisiblePlayer() {
        EntityPlayer nearest = null;
        double distance = 256.0;
        for (EntityPlayer player : this.villager.field_70170_p.field_73010_i) {
            double candidate = this.villager.func_70068_e((Entity)player);
            if (player.func_175149_v() || !player.func_70089_S() || candidate >= distance || !this.villager.func_70685_l((Entity)player)) continue;
            nearest = player;
            distance = candidate;
        }
        return nearest;
    }

    private boolean available() {
        return !this.villager.func_70940_q() && !this.villager.func_175446_cd() && this.villager.func_70089_S() && !this.villager.func_184218_aH() && !FFDVillagerHomes.isSleeping(this.villager) && !FFDVillagerRoutines.isPanicking(this.villager);
    }

    public void func_75249_e() {
        this.started = this.villager.field_70170_p.func_82737_E();
        this.given = false;
    }

    public boolean func_75253_b() {
        EntityPlayer nearest = this.nearestVisiblePlayer();
        return this.available() && !this.given && nearest != null && nearest == this.hero && this.hero.func_70644_a(FFDRaidContent.HERO_OF_THE_VILLAGE) && this.villager.field_70170_p.func_82737_E() <= this.started + 100L;
    }

    public void func_75246_d() {
        this.villager.func_70671_ap().func_75651_a((Entity)this.hero, 30.0f, 30.0f);
        if (this.villager.func_180425_c().func_177951_i((Vec3i)this.hero.func_180425_c()) < 25.0) {
            if (this.villager.field_70170_p.func_82737_E() - this.started <= 20L) {
                return;
            }
            for (ItemStack gift : FFDRaidVillagers.gifts(this.villager, this.hero)) {
                if (gift.func_190926_b()) continue;
                EntityItem dropped = new EntityItem(this.villager.field_70170_p, this.villager.field_70165_t, this.villager.field_70163_u + (double)this.villager.func_70047_e() - 0.3, this.villager.field_70161_v, gift);
                Vec3d velocity = this.hero.func_174791_d().func_178788_d(this.villager.func_174791_d()).func_72432_b().func_186678_a(0.3);
                dropped.field_70159_w = velocity.field_72450_a;
                dropped.field_70181_x = velocity.field_72448_b + 0.1;
                dropped.field_70179_y = velocity.field_72449_c;
                dropped.func_174869_p();
                this.villager.field_70170_p.func_72838_d((Entity)dropped);
            }
            this.given = true;
        } else if (this.villager.field_70173_aa % 10 == 0 && FFDVillagerHomes.canNavigate(this.villager, this.hero.func_180425_c())) {
            this.villager.func_70661_as().func_75497_a((Entity)this.hero, 0.5);
        }
    }

    public void func_75251_c() {
        this.cooldown = 600 + this.villager.func_70681_au().nextInt(6001);
        this.lastEligibleTick = -1L;
        this.hero = null;
        this.villager.func_70661_as().func_75499_g();
    }
}

