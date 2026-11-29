/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.entity.player.InventoryPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.IInventory
 *  net.minecraft.inventory.InventoryBasic
 *  net.minecraft.inventory.Slot
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemMap
 *  net.minecraft.item.ItemStack
 *  net.minecraft.network.Packet
 *  net.minecraft.network.play.server.SPacketMaps
 *  net.minecraft.world.storage.MapData
 */
package xy177.farmersfuturedelight.common.inventory;

import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.inventory.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemMap;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketMaps;
import net.minecraft.world.storage.MapData;
import xy177.farmersfuturedelight.common.inventory.ContainerWorkstation;
import xy177.farmersfuturedelight.common.item.FFDMapDecorations;
import xy177.farmersfuturedelight.common.tile.TileEntityCartographyTable;

public class ContainerCartographyTable
extends ContainerWorkstation {
    private final TileEntityCartographyTable table;
    private final TileEntityCartographyTable source;
    private final InventoryBasic output = new InventoryBasic("cartography_result", false, 1);
    private final EntityPlayer viewer;
    private int synchronizedMap = -1;

    public ContainerCartographyTable(InventoryPlayer playerInventory, TileEntityCartographyTable table) {
        super(3);
        this.viewer = playerInventory.field_70458_d;
        this.source = table;
        this.table = new TileEntityCartographyTable();
        this.table.func_145834_a(table.func_145831_w());
        this.table.func_174878_a(table.func_174877_v());
        this.func_75146_a(new Slot(this.table, 0, 15, 15){

            public boolean func_75214_a(ItemStack stack) {
                return ContainerCartographyTable.this.table.func_94041_b(0, stack);
            }

            public void func_75218_e() {
                super.func_75218_e();
                ContainerCartographyTable.this.refreshResult();
            }
        });
        this.func_75146_a(new Slot(this.table, 1, 15, 52){

            public boolean func_75214_a(ItemStack stack) {
                return ContainerCartographyTable.this.table.func_94041_b(1, stack);
            }

            public void func_75218_e() {
                super.func_75218_e();
                ContainerCartographyTable.this.refreshResult();
            }
        });
        this.func_75146_a(new ResultSlot());
        for (int row = 0; row < 3; ++row) {
            for (int column = 0; column < 9; ++column) {
                this.func_75146_a(new Slot((IInventory)playerInventory, column + row * 9 + 9, 8 + column * 18, 84 + row * 18));
            }
        }
        for (int column = 0; column < 9; ++column) {
            this.func_75146_a(new Slot((IInventory)playerInventory, column, 8 + column * 18, 142));
        }
    }

    public boolean func_75145_c(EntityPlayer player) {
        return this.source.func_70300_a(player);
    }

    public TileEntityCartographyTable getWorkInventory() {
        return this.table;
    }

    public void func_75142_b() {
        Packet packet;
        this.refreshResult();
        super.func_75142_b();
        if (!(this.viewer instanceof EntityPlayerMP)) {
            return;
        }
        MapData data = this.table.getMapData();
        if (data == null) {
            this.synchronizedMap = -1;
            return;
        }
        ItemStack map = this.table.func_70301_a(0);
        data.func_82568_a(this.viewer);
        if (this.synchronizedMap != map.func_77960_j()) {
            packet = new SPacketMaps(map.func_77960_j(), data.field_76197_d, data.field_186210_e, data.field_76203_h.values(), data.field_76198_e, 0, 0, 128, 128);
            FFDMapDecorations.sync(packet, data, this.viewer);
            this.synchronizedMap = map.func_77960_j();
        } else {
            packet = data.func_176052_a(map, this.table.func_145831_w(), this.viewer);
        }
        if (packet != null) {
            ((EntityPlayerMP)this.viewer).field_71135_a.func_147359_a(packet);
        }
    }

    private void refreshResult() {
        if (!this.table.func_145831_w().field_72995_K) {
            this.output.func_70299_a(0, this.table.getResult());
        }
    }

    public boolean func_94530_a(ItemStack stack, Slot slot) {
        return slot.field_75224_c != this.output && super.func_94530_a(stack, slot);
    }

    public boolean func_94531_b(Slot slot) {
        return slot.field_75222_d != 2 && super.func_94531_b(slot);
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
        if (index == 2) {
            if (!(this.hasRoom(stack) && this.table.takeResult(stack) && this.func_75135_a(stack, 3, 39, true))) {
                return ItemStack.field_190927_a;
            }
            this.output.func_70299_a(0, ItemStack.field_190927_a);
            slot.func_75220_a(stack, original);
            this.refreshResult();
            return original;
        }
        if (index < 2 ? !this.func_75135_a(stack, 3, 39, true) : (stack.func_77973_b() instanceof ItemMap ? !this.func_75135_a(stack, 0, 1, false) : (stack.func_77973_b() == Items.field_151121_aF || stack.func_77973_b() == Items.field_151148_bJ || stack.func_77973_b() == Item.func_150898_a((Block)Blocks.field_150410_aZ) ? !this.func_75135_a(stack, 1, 2, false) : (index < 30 ? !this.func_75135_a(stack, 30, 39, false) : !this.func_75135_a(stack, 3, 30, false))))) {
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

    public void func_75134_a(EntityPlayer player) {
        super.func_75134_a(player);
        if (!player.field_70170_p.field_72995_K) {
            this.func_193327_a(player, player.field_70170_p, this.table);
            this.output.func_174888_l();
        }
    }

    private boolean hasRoom(ItemStack output) {
        int required = output.func_190916_E();
        boolean duplicate = this.table.getOperation() == 2;
        for (int index = 3; index < 39; ++index) {
            Slot slot = (Slot)this.field_75151_b.get(index);
            int limit = Math.min(output.func_77976_d(), slot.func_75219_a());
            if (slot.func_75211_c().func_190926_b()) {
                required -= limit;
            } else if (duplicate && ItemStack.func_179545_c((ItemStack)slot.func_75211_c(), (ItemStack)output) && ItemStack.func_77970_a((ItemStack)slot.func_75211_c(), (ItemStack)output)) {
                required -= Math.max(0, limit - slot.func_75211_c().func_190916_E());
            }
            if (required > 0) continue;
            return true;
        }
        return false;
    }

    private class ResultSlot
    extends Slot {
        private ResultSlot() {
            super((IInventory)ContainerCartographyTable.this.output, 0, 145, 39);
        }

        public ItemStack func_75209_a(int amount) {
            return super.func_75209_a(this.func_75211_c().func_190916_E());
        }

        public boolean func_75214_a(ItemStack stack) {
            return false;
        }

        public boolean func_82869_a(EntityPlayer player) {
            return player.field_70170_p.field_72995_K || !this.func_75211_c().func_190926_b() && ItemStack.func_77989_b((ItemStack)this.func_75211_c(), (ItemStack)ContainerCartographyTable.this.table.getResult());
        }

        public ItemStack func_190901_a(EntityPlayer player, ItemStack stack) {
            ContainerCartographyTable.this.table.takeResult(stack);
            ContainerCartographyTable.this.refreshResult();
            return super.func_190901_a(player, stack);
        }
    }
}

