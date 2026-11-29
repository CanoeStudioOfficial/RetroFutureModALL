/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.InventoryBasic
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.World
 *  net.minecraftforge.event.ForgeEventFactory
 */
package xy177.farmersfuturedelight.common.registry;

import java.util.HashMap;
import net.minecraft.block.properties.IProperty;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.init.Items;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.event.ForgeEventFactory;
import xy177.farmersfuturedelight.api.CompostingRules;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.block.BlockComposter;
import xy177.farmersfuturedelight.common.entity.ai.EntityAIVillagerBreed;
import xy177.farmersfuturedelight.common.registry.FFDModernVillagerTrades;
import xy177.farmersfuturedelight.common.registry.FFDProfessionWorkstations;
import xy177.farmersfuturedelight.common.registry.FFDVillagerHomes;

public final class FFDVillagerWork {
    private FFDVillagerWork() {
    }

    public static void use(EntityVillager villager, BlockPos position) {
        ItemStack stack;
        int slot;
        SoundEvent sound;
        if (!FFDConfig.modernVillagerSystem) {
            return;
        }
        String profession = FFDModernVillagerTrades.getModernProfession(villager);
        SoundEvent soundEvent = sound = profession == null ? null : (SoundEvent)SoundEvent.field_187505_a.func_82594_a((Object)new ResourceLocation("farmers_future_delight", "entity.villager.work_" + profession));
        if (sound != null) {
            villager.func_184185_a(sound, 1.0f, 1.0f);
        }
        if (!"farmer".equals(FFDProfessionWorkstations.getCareerName(villager)) || !(villager.field_70170_p.func_180495_p(position).func_177230_c() instanceof BlockComposter)) {
            return;
        }
        InventoryBasic inventory = villager.func_175551_co();
        int bread = 0;
        int wheat = 0;
        for (int slot2 = 0; slot2 < inventory.func_70302_i_(); ++slot2) {
            ItemStack stack2 = inventory.func_70301_a(slot2);
            if (stack2.func_77973_b() == Items.field_151025_P) {
                bread += stack2.func_190916_E();
            }
            if (stack2.func_77973_b() != Items.field_151015_O) continue;
            wheat += stack2.func_190916_E();
        }
        if (bread <= 36) {
            ItemStack overflow;
            int craft = Math.min(3, wheat / 3);
            int remaining = craft * 3;
            for (slot = 0; slot < inventory.func_70302_i_() && remaining > 0; ++slot) {
                stack = inventory.func_70301_a(slot);
                if (stack.func_77973_b() != Items.field_151015_O) continue;
                int count = Math.min(stack.func_190916_E(), remaining);
                inventory.func_70298_a(slot, count);
                remaining -= count;
            }
            if (craft > 0 && !(overflow = inventory.func_174894_a(new ItemStack(Items.field_151025_P, craft))).func_190926_b()) {
                villager.func_70099_a(overflow, 0.5f);
            }
        }
        if (!ForgeEventFactory.getMobGriefingEvent((World)villager.field_70170_p, (Entity)villager)) {
            return;
        }
        if ((Integer)villager.field_70170_p.func_180495_p(position).func_177229_b((IProperty)BlockComposter.LEVEL) == 8) {
            BlockComposter.extract(villager.field_70170_p, position, true);
        }
        int budget = 20;
        HashMap<Item, Integer> seen = new HashMap<Item, Integer>();
        for (slot = inventory.func_70302_i_() - 1; slot >= 0 && budget > 0; --slot) {
            stack = inventory.func_70301_a(slot);
            CompostingRules.Rule rule = CompostingRules.find(stack);
            if (stack.func_190926_b() || rule == null || !rule.canVillagerCompost()) continue;
            int count = stack.func_190916_E();
            int total = seen.getOrDefault(stack.func_77973_b(), 0) + count;
            seen.put(stack.func_77973_b(), total);
            int use = Math.min(Math.min(total - 10, budget), count);
            if (use <= 0) continue;
            for (int attempt = 0; attempt < use; ++attempt) {
                if ((Integer)villager.field_70170_p.func_180495_p(position).func_177229_b((IProperty)BlockComposter.LEVEL) >= 7) {
                    return;
                }
                BlockComposter.insert(villager.field_70170_p, position, rule);
                stack.func_190918_g(1);
                --budget;
            }
            if (!stack.func_190926_b()) continue;
            inventory.func_70299_a(slot, ItemStack.field_190927_a);
        }
        inventory.func_70296_d();
    }

    public static void shareFood(EntityVillager source, EntityVillager destination) {
        boolean farmer = "farmer".equals(FFDProfessionWorkstations.getCareerName(source));
        int sourceFood = EntityAIVillagerBreed.inventoryFoodPoints(source);
        int targetFood = EntityAIVillagerBreed.inventoryFoodPoints(destination);
        InventoryBasic inventory = source.func_175551_co();
        for (int slot = 0; slot < inventory.func_70302_i_(); ++slot) {
            int count;
            boolean food;
            ItemStack stack = inventory.func_70301_a(slot);
            Item item = stack.func_77973_b();
            boolean bl = food = item == Items.field_151025_P || item == Items.field_151174_bG || item == Items.field_151172_bF || item == Items.field_185164_cV;
            if ((!food || sourceFood < 24 || !farmer && targetFood >= 12) && (!farmer || item != Items.field_151015_O || stack.func_190916_E() <= stack.func_77976_d() / 2)) continue;
            int n = stack.func_190916_E() > stack.func_77976_d() / 2 ? stack.func_190916_E() / 2 : (count = stack.func_190916_E() > 24 ? stack.func_190916_E() - 24 : 0);
            if (count == 0) continue;
            EntityItem dropped = new EntityItem(source.field_70170_p, source.field_70165_t, source.field_70163_u + (double)source.func_70047_e() - 0.3, source.field_70161_v, stack.func_77946_l());
            dropped.func_92059_d().func_190920_e(count);
            Vec3d direction = new Vec3d(destination.field_70165_t - source.field_70165_t, destination.field_70163_u - source.field_70163_u, destination.field_70161_v - source.field_70161_v).func_72432_b().func_186678_a(0.3);
            dropped.field_70159_w = direction.field_72450_a;
            dropped.field_70181_x = direction.field_72448_b + 0.1;
            dropped.field_70179_y = direction.field_72449_c;
            dropped.func_174869_p();
            if (source.field_70170_p.func_72838_d((Entity)dropped)) {
                inventory.func_70298_a(slot, count);
            }
            return;
        }
    }

    public static boolean hasEnoughFood(boolean original, EntityVillager villager) {
        return FFDConfig.modernVillagerSystem && villager.getClass() == EntityVillager.class ? EntityAIVillagerBreed.foodPoints(villager) >= 12 : original;
    }

    public static boolean hasExcessFood(boolean original, EntityVillager villager) {
        return FFDConfig.modernVillagerSystem && villager.getClass() == EntityVillager.class ? EntityAIVillagerBreed.inventoryFoodPoints(villager) >= 24 : original;
    }

    public static boolean wantsMoreFood(boolean original, EntityVillager villager) {
        return FFDConfig.modernVillagerSystem && villager.getClass() == EntityVillager.class ? EntityAIVillagerBreed.inventoryFoodPoints(villager) < 12 : original;
    }

    public static SoundEvent ambientSound(SoundEvent original, EntityVillager villager) {
        return FFDConfig.modernVillagerSystem && villager.getClass() == EntityVillager.class && FFDVillagerHomes.isSleeping(villager) ? null : original;
    }
}

