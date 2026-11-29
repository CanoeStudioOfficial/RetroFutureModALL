/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.inventory.IInventory
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.world.storage.loot.LootContext
 *  net.minecraft.world.storage.loot.LootPool
 *  net.minecraft.world.storage.loot.LootTable
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.LootPool;
import net.minecraft.world.storage.loot.LootTable;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;

public final class FFDModernLootTable
extends LootTable {
    private static final Field POOLS = ObfuscationReflectionHelper.findField(LootTable.class, (String)"field_186466_c");
    private final LootTable delegate;

    public FFDModernLootTable(LootTable delegate) {
        super(new LootPool[0]);
        this.delegate = delegate;
        try {
            POOLS.set((Object)this, POOLS.get(delegate));
        }
        catch (IllegalAccessException exception) {
            throw new IllegalStateException(exception);
        }
    }

    public List<ItemStack> func_186462_a(Random random, LootContext context) {
        return this.delegate.func_186462_a(random, context);
    }

    public void func_186460_a(IInventory inventory, Random random, LootContext context) {
        List<ItemStack> loot = this.func_186462_a(random, context);
        List<Integer> slots = FFDModernLootTable.emptySlots(inventory, random);
        FFDModernLootTable.shuffleItems(loot, slots.size(), random);
        for (ItemStack stack : loot) {
            if (slots.isEmpty()) {
                return;
            }
            inventory.func_70299_a(slots.remove(slots.size() - 1).intValue(), stack);
        }
    }

    public void freeze() {
        this.delegate.freeze();
    }

    public boolean isFrozen() {
        return this.delegate.isFrozen();
    }

    public LootPool getPool(String name) {
        return this.delegate.getPool(name);
    }

    public LootPool removePool(String name) {
        return this.delegate.removePool(name);
    }

    public void addPool(LootPool pool) {
        this.delegate.addPool(pool);
    }

    private static List<Integer> emptySlots(IInventory inventory, Random random) {
        ArrayList<Integer> slots = new ArrayList<Integer>();
        for (int slot = 0; slot < inventory.func_70302_i_(); ++slot) {
            if (!inventory.func_70301_a(slot).func_190926_b()) continue;
            slots.add(slot);
        }
        Collections.shuffle(slots, random);
        return slots;
    }

    private static void shuffleItems(List<ItemStack> loot, int slotCount, Random random) {
        ItemStack stack;
        ArrayList<ItemStack> splittable = new ArrayList<ItemStack>();
        Iterator<ItemStack> iterator = loot.iterator();
        while (iterator.hasNext()) {
            stack = iterator.next();
            if (stack.func_190926_b()) {
                iterator.remove();
                continue;
            }
            if (stack.func_190916_E() <= 1) continue;
            splittable.add(stack);
            iterator.remove();
        }
        while (slotCount - loot.size() - splittable.size() > 0 && !splittable.isEmpty()) {
            stack = (ItemStack)splittable.remove(MathHelper.func_76136_a((Random)random, (int)0, (int)(splittable.size() - 1)));
            ItemStack split = stack.func_77979_a(MathHelper.func_76136_a((Random)random, (int)1, (int)(stack.func_190916_E() / 2)));
            FFDModernLootTable.addSplit(stack, loot, splittable, random);
            FFDModernLootTable.addSplit(split, loot, splittable, random);
        }
        loot.addAll(splittable);
        Collections.shuffle(loot, random);
    }

    private static void addSplit(ItemStack stack, List<ItemStack> loot, List<ItemStack> splittable, Random random) {
        if (stack.func_190916_E() > 1 && random.nextBoolean()) {
            splittable.add(stack);
        } else {
            loot.add(stack);
        }
    }
}

