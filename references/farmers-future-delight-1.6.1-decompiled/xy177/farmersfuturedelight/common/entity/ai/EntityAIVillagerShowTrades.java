/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.village.MerchantRecipe
 *  net.minecraft.village.MerchantRecipeList
 */
package xy177.farmersfuturedelight.common.entity.ai;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.village.MerchantRecipeList;
import xy177.farmersfuturedelight.common.registry.FFDVillagerHomes;
import xy177.farmersfuturedelight.common.registry.FFDVillagerRoutines;
import xy177.farmersfuturedelight.common.registry.FFDVillagerTypes;

public final class EntityAIVillagerShowTrades
extends EntityAIBase {
    private static final Map<EntityVillager, ItemStack> DISPLAYED_ITEMS = new WeakHashMap<EntityVillager, ItemStack>();
    private final EntityVillager villager;
    private final List<ItemStack> displayItems = new ArrayList<ItemStack>();
    private EntityPlayer player;
    private ItemStack playerItem;
    private int cycleCounter;
    private int displayIndex;
    private int lookTime;
    private int remaining;
    private long nextSearch;

    public EntityAIVillagerShowTrades(EntityVillager villager) {
        this.villager = villager;
        this.func_75248_a(2);
    }

    public static ItemStack getDisplayedItem(EntityVillager villager) {
        return villager.field_70170_p.field_72995_K ? new ItemStack(villager.getEntityData().func_74775_l("farmers_future_delight:villager_client_state").func_74775_l("trade_display")) : DISPLAYED_ITEMS.getOrDefault(villager, ItemStack.field_190927_a);
    }

    private boolean available() {
        if (!this.villager.func_70089_S() || this.villager.func_70631_g_() || this.villager.func_175446_cd() || this.villager.func_70940_q() || !this.villager.func_184614_ca().func_190926_b() || FFDVillagerHomes.isSleeping(this.villager)) {
            return false;
        }
        FFDVillagerRoutines.Activity activity = FFDVillagerRoutines.getActivity(this.villager);
        return activity == FFDVillagerRoutines.Activity.IDLE || activity == FFDVillagerRoutines.Activity.WORK || activity == FFDVillagerRoutines.Activity.MEET;
    }

    public boolean func_75250_a() {
        long now = this.villager.field_70170_p.func_82737_E();
        if (now < this.nextSearch || !this.available()) {
            return false;
        }
        this.nextSearch = now + 10L;
        this.player = null;
        double nearest = 16.0;
        for (EntityPlayer candidate : this.villager.field_70170_p.field_73010_i) {
            double distance = this.villager.func_70068_e((Entity)candidate);
            if (!candidate.func_70089_S() || candidate.func_175149_v() || distance > nearest || !this.villager.func_70685_l((Entity)candidate) || !this.hasMatchingTrade(candidate)) continue;
            this.player = candidate;
            nearest = distance;
        }
        return this.player != null;
    }

    public void func_75249_e() {
        this.cycleCounter = 0;
        this.displayIndex = 0;
        this.lookTime = 40;
        this.remaining = 400 + this.villager.func_70681_au().nextInt(1201);
        this.playerItem = null;
        this.displayItems.clear();
    }

    public boolean func_75253_b() {
        return this.lookTime > 0 && this.remaining > 0 && this.player != null && this.player.func_70089_S() && !this.player.func_175149_v() && this.villager.func_70068_e((Entity)this.player) <= 17.0 && this.villager.func_70685_l((Entity)this.player) && this.available();
    }

    public void func_75246_d() {
        this.villager.func_70671_ap().func_75651_a((Entity)this.player, 30.0f, 30.0f);
        ItemStack held = this.player.func_184614_ca();
        if (this.playerItem == null || !EntityAIVillagerShowTrades.sameItem(this.playerItem, held)) {
            MerchantRecipeList recipes;
            this.playerItem = held.func_77946_l();
            this.displayItems.clear();
            this.cycleCounter = 0;
            this.displayIndex = 0;
            if (!held.func_190926_b() && (recipes = this.villager.func_70934_b(this.player)) != null) {
                for (MerchantRecipe recipe : recipes) {
                    if (recipe.func_82784_g() || !EntityAIVillagerShowTrades.sameItem(held, recipe.func_77394_a()) && !EntityAIVillagerShowTrades.sameItem(held, recipe.func_77396_b()) || recipe.func_77397_d().func_190926_b()) continue;
                    this.displayItems.add(recipe.func_77397_d().func_77946_l());
                }
            }
            if (!this.displayItems.isEmpty()) {
                this.lookTime = 900;
                this.display(this.displayItems.get(0));
            }
        }
        if (this.displayItems.isEmpty()) {
            this.display(ItemStack.field_190927_a);
            this.lookTime = Math.min(this.lookTime, 40);
        } else if (this.displayItems.size() > 1 && ++this.cycleCounter >= 40) {
            this.cycleCounter = 0;
            this.displayIndex = (this.displayIndex + 1) % this.displayItems.size();
            this.display(this.displayItems.get(this.displayIndex));
        }
        --this.lookTime;
        --this.remaining;
    }

    private static boolean sameItem(ItemStack first, ItemStack second) {
        if (first.func_190926_b() || second.func_190926_b()) {
            return first.func_190926_b() && second.func_190926_b();
        }
        return first.func_77973_b() == second.func_77973_b();
    }

    private boolean hasMatchingTrade(EntityPlayer candidate) {
        ItemStack held = candidate.func_184614_ca();
        if (held.func_190926_b()) {
            return false;
        }
        MerchantRecipeList recipes = this.villager.func_70934_b(candidate);
        if (recipes == null) {
            return false;
        }
        for (MerchantRecipe recipe : recipes) {
            if (recipe.func_82784_g() || recipe.func_77397_d().func_190926_b() || !EntityAIVillagerShowTrades.sameItem(held, recipe.func_77394_a()) && !EntityAIVillagerShowTrades.sameItem(held, recipe.func_77396_b())) continue;
            return true;
        }
        return false;
    }

    private void display(ItemStack stack) {
        if (ItemStack.func_77989_b((ItemStack)DISPLAYED_ITEMS.getOrDefault(this.villager, ItemStack.field_190927_a), (ItemStack)stack)) {
            return;
        }
        if (stack.func_190926_b()) {
            DISPLAYED_ITEMS.remove(this.villager);
        } else {
            DISPLAYED_ITEMS.put(this.villager, stack.func_77946_l());
        }
        FFDVillagerTypes.sync(this.villager);
    }

    public void func_75251_c() {
        this.display(ItemStack.field_190927_a);
        this.player = null;
        this.playerItem = null;
        this.displayItems.clear();
    }
}

