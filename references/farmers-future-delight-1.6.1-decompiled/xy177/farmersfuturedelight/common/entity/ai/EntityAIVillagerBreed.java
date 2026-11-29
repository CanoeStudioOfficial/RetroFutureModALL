/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityAgeable
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.InventoryBasic
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.math.BlockPos
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.event.entity.living.BabyEntitySpawnEvent
 *  net.minecraftforge.fml.common.eventhandler.Event
 */
package xy177.farmersfuturedelight.common.entity.ai;

import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.init.Items;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.living.BabyEntitySpawnEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import xy177.farmersfuturedelight.common.registry.FFDVillagerHomes;
import xy177.farmersfuturedelight.common.registry.FFDVillagerRoutines;

public final class EntityAIVillagerBreed
extends EntityAIBase {
    private static final String FOOD_TAG = "farmers_future_delight:food_level";
    private static final Map<EntityVillager, UUID> PARTNERS = new WeakHashMap<EntityVillager, UUID>();
    private final EntityVillager villager;
    private EntityVillager partner;
    private long nextSearch;
    private long birthAt;
    private int ticks;

    public EntityAIVillagerBreed(EntityVillager villager) {
        this.villager = villager;
        this.func_75248_a(3);
    }

    public boolean func_75250_a() {
        long now = this.villager.field_70170_p.func_82737_E();
        if (now < this.nextSearch || !EntityAIVillagerBreed.canBreed(this.villager) || PARTNERS.containsKey(this.villager) || FFDVillagerRoutines.getActivity(this.villager) != FFDVillagerRoutines.Activity.IDLE) {
            return false;
        }
        this.nextSearch = now + 200L + (long)this.villager.func_70681_au().nextInt(200);
        for (EntityVillager candidate : this.villager.field_70170_p.func_72872_a(EntityVillager.class, this.villager.func_174813_aQ().func_186662_g(8.0))) {
            if (candidate == this.villager || !EntityAIVillagerBreed.canBreed(candidate) || PARTNERS.containsKey(candidate) || !this.villager.func_70685_l((Entity)candidate) || !FFDVillagerHomes.canNavigate(this.villager, candidate.func_180425_c())) continue;
            this.partner = candidate;
            return true;
        }
        return false;
    }

    public void func_75249_e() {
        PARTNERS.put(this.villager, this.partner.func_110124_au());
        PARTNERS.put(this.partner, this.villager.func_110124_au());
        this.ticks = 350;
        this.birthAt = this.villager.field_70170_p.func_82737_E() + 275L + (long)this.villager.func_70681_au().nextInt(50);
        this.villager.field_70170_p.func_72960_a((Entity)this.villager, (byte)18);
        this.villager.field_70170_p.func_72960_a((Entity)this.partner, (byte)18);
    }

    public boolean func_75253_b() {
        return this.ticks-- > 0 && this.partner != null && EntityAIVillagerBreed.canBreed(this.villager) && EntityAIVillagerBreed.canBreed(this.partner) && this.villager.field_70170_p.func_82737_E() <= this.birthAt && FFDVillagerRoutines.getActivity(this.villager) == FFDVillagerRoutines.Activity.IDLE;
    }

    public void func_75246_d() {
        this.villager.func_70671_ap().func_75651_a((Entity)this.partner, 10.0f, 30.0f);
        this.partner.func_70671_ap().func_75651_a((Entity)this.villager, 10.0f, 30.0f);
        if (this.ticks % 20 == 0) {
            if (FFDVillagerHomes.canNavigate(this.villager, this.partner.func_180425_c())) {
                this.villager.func_70661_as().func_75492_a(this.partner.field_70165_t, this.partner.field_70163_u, this.partner.field_70161_v, 0.5);
            }
            if (FFDVillagerHomes.canNavigate(this.partner, this.villager.func_180425_c())) {
                this.partner.func_70661_as().func_75492_a(this.villager.field_70165_t, this.villager.field_70163_u, this.villager.field_70161_v, 0.5);
            }
        }
        if (this.villager.func_70068_e((Entity)this.partner) > 5.0) {
            return;
        }
        if (this.villager.field_70170_p.func_82737_E() >= this.birthAt) {
            EntityAIVillagerBreed.digestFood(this.villager);
            EntityAIVillagerBreed.digestFood(this.partner);
            this.giveBirth();
            this.ticks = 0;
        } else if (this.villager.func_70681_au().nextInt(35) == 0) {
            this.villager.field_70170_p.func_72960_a((Entity)this.villager, (byte)12);
            this.villager.field_70170_p.func_72960_a((Entity)this.partner, (byte)12);
        }
    }

    private void giveBirth() {
        boolean bound;
        BlockPos bed = FFDVillagerHomes.findVacantBed(this.villager, true);
        if (bed == null) {
            this.villager.field_70170_p.func_72960_a((Entity)this.villager, (byte)13);
            this.villager.field_70170_p.func_72960_a((Entity)this.partner, (byte)13);
            return;
        }
        EntityVillager proposed = this.villager.func_90011_a((EntityAgeable)this.partner);
        BabyEntitySpawnEvent event = new BabyEntitySpawnEvent((EntityLiving)this.villager, (EntityLiving)this.partner, (EntityAgeable)proposed);
        if (MinecraftForge.EVENT_BUS.post((Event)event) || event.getChild() == null) {
            return;
        }
        EntityAgeable child = event.getChild();
        child.func_70873_a(-24000);
        child.func_70012_b(this.villager.field_70165_t, this.villager.field_70163_u, this.villager.field_70161_v, 0.0f, 0.0f);
        boolean bl = bound = child.getClass() == EntityVillager.class;
        if (bound && !FFDVillagerHomes.bind((EntityVillager)child, bed)) {
            return;
        }
        if (!this.villager.field_70170_p.func_72838_d((Entity)child)) {
            if (bound) {
                FFDVillagerHomes.release((EntityVillager)child);
            }
            return;
        }
        this.villager.func_70873_a(6000);
        this.partner.func_70873_a(6000);
        this.villager.field_70170_p.func_72960_a((Entity)child, (byte)12);
    }

    public void func_75251_c() {
        PARTNERS.remove(this.villager);
        if (this.partner != null && this.villager.func_110124_au().equals(PARTNERS.get(this.partner))) {
            PARTNERS.remove(this.partner);
        }
        this.partner = null;
        this.villager.func_70661_as().func_75499_g();
    }

    public static boolean canBreed(EntityVillager villager) {
        return villager.getClass() == EntityVillager.class && villager.func_70089_S() && !villager.func_175446_cd() && villager.func_70874_b() == 0 && !villager.func_70940_q() && !FFDVillagerHomes.isSleeping(villager) && !FFDVillagerRoutines.isPanicking(villager) && EntityAIVillagerBreed.foodPoints(villager) >= 12;
    }

    public static int foodPoints(EntityVillager villager) {
        return Math.max(0, villager.getEntityData().func_74762_e(FOOD_TAG)) + EntityAIVillagerBreed.inventoryFoodPoints(villager);
    }

    public static int inventoryFoodPoints(EntityVillager villager) {
        InventoryBasic inventory = villager.func_175551_co();
        int points = 0;
        for (int slot = 0; slot < inventory.func_70302_i_(); ++slot) {
            ItemStack stack = inventory.func_70301_a(slot);
            if (stack.func_190926_b()) continue;
            points += EntityAIVillagerBreed.nutrition(stack.func_77973_b()) * stack.func_190916_E();
        }
        return points;
    }

    private static int nutrition(Item item) {
        return item == Items.field_151025_P ? 4 : (item == Items.field_151172_bF || item == Items.field_151174_bG || item == Items.field_185164_cV ? 1 : 0);
    }

    private static void digestFood(EntityVillager villager) {
        InventoryBasic inventory = villager.func_175551_co();
        int points = Math.max(0, villager.getEntityData().func_74762_e(FOOD_TAG));
        for (int slot = 0; slot < inventory.func_70302_i_() && points < 12; ++slot) {
            int value;
            ItemStack stack = inventory.func_70301_a(slot);
            if (stack.func_190926_b() || (value = EntityAIVillagerBreed.nutrition(stack.func_77973_b())) == 0) continue;
            int count = Math.min(stack.func_190916_E(), (12 - points + value - 1) / value);
            inventory.func_70298_a(slot, count);
            points += count * value;
        }
        villager.getEntityData().func_74768_a(FOOD_TAG, Math.max(0, points - 12));
    }
}

