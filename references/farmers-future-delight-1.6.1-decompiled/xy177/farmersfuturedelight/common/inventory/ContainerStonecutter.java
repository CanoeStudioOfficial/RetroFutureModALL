/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.InventoryPlayer
 *  net.minecraft.inventory.Container
 *  net.minecraft.inventory.IContainerListener
 *  net.minecraft.inventory.IInventory
 *  net.minecraft.inventory.InventoryBasic
 *  net.minecraft.inventory.Slot
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.SoundCategory
 *  net.minecraftforge.fml.common.FMLCommonHandler
 */
package xy177.farmersfuturedelight.common.inventory;

import java.util.Collections;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.SoundCategory;
import net.minecraftforge.fml.common.FMLCommonHandler;
import xy177.farmersfuturedelight.api.WorkstationRecipes;
import xy177.farmersfuturedelight.common.inventory.ContainerWorkstation;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.tile.TileEntityStonecutter;

public class ContainerStonecutter
extends ContainerWorkstation {
    private final TileEntityStonecutter stonecutter;
    private final TileEntityStonecutter source;
    private final InventoryBasic output = new InventoryBasic("stonecutter_result", false, 1);
    private int selectedRecipeIndex = -1;
    private long lastSoundTick = Long.MIN_VALUE;

    public ContainerStonecutter(InventoryPlayer playerInventory, TileEntityStonecutter stonecutter) {
        super(2);
        this.source = stonecutter;
        this.stonecutter = new TileEntityStonecutter();
        this.stonecutter.func_145834_a(stonecutter.func_145831_w());
        this.stonecutter.func_174878_a(stonecutter.func_174877_v());
        this.func_75146_a(new Slot(this.stonecutter, 0, 20, 33){

            public void func_75218_e() {
                super.func_75218_e();
                ContainerStonecutter.this.refreshResult();
            }
        });
        this.func_75146_a(new OutputSlot(playerInventory.field_70458_d));
        for (int row = 0; row < 3; ++row) {
            for (int column = 0; column < 9; ++column) {
                this.func_75146_a(new Slot((IInventory)playerInventory, column + row * 9 + 9, 8 + column * 18, 84 + row * 18));
            }
        }
        for (int column = 0; column < 9; ++column) {
            this.func_75146_a(new Slot((IInventory)playerInventory, column, 8 + column * 18, 142));
        }
    }

    public void func_75132_a(IContainerListener listener) {
        super.func_75132_a(listener);
        listener.func_71112_a((Container)this, 0, this.stonecutter.getSelectedRecipeIndex());
    }

    public void func_75142_b() {
        this.refreshResult();
        super.func_75142_b();
        int value = this.stonecutter.getSelectedRecipeIndex();
        if (this.selectedRecipeIndex != value) {
            for (IContainerListener listener : this.field_75149_d) {
                listener.func_71112_a((Container)this, 0, value);
            }
            this.selectedRecipeIndex = value;
        }
    }

    public void func_75137_b(int id, int value) {
        this.stonecutter.func_174885_b(id, value);
    }

    public boolean func_75145_c(EntityPlayer player) {
        return this.source.func_70300_a(player);
    }

    public TileEntityStonecutter getWorkInventory() {
        return this.stonecutter;
    }

    private void refreshResult() {
        if (!this.stonecutter.func_145831_w().field_72995_K) {
            this.output.func_70299_a(0, this.stonecutter.getSelectedResult());
        }
    }

    public boolean func_94530_a(ItemStack stack, Slot slot) {
        return slot.field_75224_c != this.output && super.func_94530_a(stack, slot);
    }

    public boolean func_75140_a(EntityPlayer player, int index) {
        if (!this.func_75145_c(player) || !this.stonecutter.canSelectRecipe(index)) {
            return false;
        }
        this.stonecutter.selectRecipe(index);
        this.refreshResult();
        return true;
    }

    public boolean func_94531_b(Slot slot) {
        return slot.field_75222_d != 1 && super.func_94531_b(slot);
    }

    public ItemStack func_82846_b(EntityPlayer player, int index) {
        if (index < 0 || index >= this.field_75151_b.size()) {
            return ItemStack.field_190927_a;
        }
        Slot slot = (Slot)this.field_75151_b.get(index);
        if (!slot.func_75216_d()) {
            return ItemStack.field_190927_a;
        }
        ItemStack stack = slot.func_75211_c();
        ItemStack original = stack.func_77946_l();
        if (index == 1) {
            if (!this.canFitOutput(stack)) {
                return ItemStack.field_190927_a;
            }
            if (!this.func_75135_a(stack, 2, 38, true)) {
                return ItemStack.field_190927_a;
            }
            slot.func_75220_a(stack, original);
        } else if (index == 0 ? !this.func_75135_a(stack, 2, 38, false) : (WorkstationRecipes.find(WorkstationRecipes.Type.STONECUTTING, Collections.singletonList(stack)) != null ? !this.func_75135_a(stack, 0, 1, false) : (index < 29 ? !this.func_75135_a(stack, 29, 38, false) : !this.func_75135_a(stack, 2, 29, false)))) {
            return ItemStack.field_190927_a;
        }
        if (stack.func_190926_b()) {
            slot.func_75215_d(ItemStack.field_190927_a);
        } else {
            slot.func_75218_e();
        }
        if (stack.func_190916_E() == original.func_190916_E()) {
            return ItemStack.field_190927_a;
        }
        slot.func_190901_a(player, stack);
        return original;
    }

    private boolean canFitOutput(ItemStack output) {
        int remaining = output.func_190916_E();
        for (int index = 2; index < 38; ++index) {
            ItemStack existing = ((Slot)this.field_75151_b.get(index)).func_75211_c();
            if (existing.func_190926_b()) {
                remaining -= Math.min(output.func_77976_d(), ((Slot)this.field_75151_b.get(index)).func_75219_a());
            } else if (ItemStack.func_179545_c((ItemStack)existing, (ItemStack)output) && ItemStack.func_77970_a((ItemStack)existing, (ItemStack)output)) {
                remaining -= Math.max(0, Math.min(existing.func_77976_d(), ((Slot)this.field_75151_b.get(index)).func_75219_a()) - existing.func_190916_E());
            }
            if (remaining > 0) continue;
            return true;
        }
        return false;
    }

    public void func_75134_a(EntityPlayer player) {
        super.func_75134_a(player);
        if (!player.field_70170_p.field_72995_K) {
            this.func_193327_a(player, player.field_70170_p, this.stonecutter);
            this.output.func_174888_l();
        }
    }

    private class OutputSlot
    extends Slot {
        private final EntityPlayer player;
        private int removed;

        private OutputSlot(EntityPlayer player) {
            super((IInventory)ContainerStonecutter.this.output, 0, 143, 33);
            this.player = player;
        }

        public boolean func_75214_a(ItemStack stack) {
            return false;
        }

        public ItemStack func_75209_a(int amount) {
            this.removed += this.func_75211_c().func_190916_E();
            return super.func_75209_a(this.func_75211_c().func_190916_E());
        }

        public boolean func_82869_a(EntityPlayer player) {
            return player.field_70170_p.field_72995_K || ItemStack.func_77989_b((ItemStack)this.func_75211_c(), (ItemStack)ContainerStonecutter.this.stonecutter.getSelectedResult()) && !this.func_75211_c().func_190926_b();
        }

        protected void func_75210_a(ItemStack stack, int amount) {
            this.removed += amount;
        }

        public ItemStack func_190901_a(EntityPlayer player, ItemStack stack) {
            ItemStack crafted = ContainerStonecutter.this.stonecutter.getSelectedResult();
            crafted.func_77980_a(player.field_70170_p, player, this.removed);
            if (!player.field_70170_p.field_72995_K) {
                ContainerStonecutter.this.stonecutter.consumeInput();
                FMLCommonHandler.instance().firePlayerCraftingEvent(this.player, crafted, (IInventory)ContainerStonecutter.this.stonecutter);
                long tick = player.field_70170_p.func_82737_E();
                if (tick != ContainerStonecutter.this.lastSoundTick) {
                    ContainerStonecutter.this.lastSoundTick = tick;
                    player.field_70170_p.func_184133_a(null, ContainerStonecutter.this.stonecutter.func_174877_v(), FFDSounds.STONECUTTER_TAKE_RESULT, SoundCategory.BLOCKS, 1.0f, 1.0f);
                }
            }
            this.removed = 0;
            ContainerStonecutter.this.refreshResult();
            return super.func_190901_a(player, stack);
        }
    }
}

