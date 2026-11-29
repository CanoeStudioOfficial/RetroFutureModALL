/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.network.NetworkManager
 *  net.minecraft.network.play.server.SPacketUpdateTileEntity
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.math.MathHelper
 *  net.minecraftforge.common.capabilities.Capability
 *  net.minecraftforge.items.CapabilityItemHandler
 *  net.minecraftforge.items.ItemStackHandler
 */
package xy177.farmersfuturedelight.common.tile;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.ItemStackHandler;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public final class TileEntityDecoratedPot
extends TileEntity {
    public static final int BACK = 0;
    public static final int LEFT = 1;
    public static final int RIGHT = 2;
    public static final int FRONT = 3;
    private static final int WOBBLE_EVENT = 1;
    private static final String DECORATIONS = "Sherds";
    private final ItemStackHandler inventory = new ItemStackHandler(1){

        protected void onContentsChanged(int slot) {
            TileEntityDecoratedPot.this.func_70296_d();
        }
    };
    private NonNullList<ItemStack> decorations = NonNullList.func_191197_a((int)4, (Object)ItemStack.field_190927_a);
    private long wobbleStart = Long.MIN_VALUE;
    private boolean filled;

    public static boolean isDecoration(Item item) {
        return item == Items.field_151118_aC || FFDItems.isPotterySherd(item);
    }

    public static NonNullList<ItemStack> decorationsFromStack(ItemStack stack) {
        return TileEntityDecoratedPot.readDecorations(stack.func_179543_a("BlockEntityTag"));
    }

    private static NonNullList<ItemStack> readDecorations(@Nullable NBTTagCompound tag) {
        NonNullList result = NonNullList.func_191197_a((int)4, (Object)ItemStack.field_190927_a);
        if (tag == null) {
            return result;
        }
        NBTTagList entries = tag.func_150295_c(DECORATIONS, 10);
        for (int side = 0; side < Math.min(entries.func_74745_c(), result.size()); ++side) {
            ItemStack stack = new ItemStack(entries.func_150305_b(side));
            if (stack.func_190926_b() || !TileEntityDecoratedPot.isDecoration(stack.func_77973_b())) continue;
            stack.func_190920_e(1);
            result.set(side, (Object)stack);
        }
        return result;
    }

    private static NBTTagCompound writeDecorations(NBTTagCompound tag, List<ItemStack> sherds) {
        NBTTagList entries = new NBTTagList();
        for (ItemStack sherd : sherds) {
            if (sherd.func_190926_b()) {
                entries.func_74742_a((NBTBase)new NBTTagCompound());
                continue;
            }
            ItemStack single = sherd.func_77946_l();
            single.func_190920_e(1);
            entries.func_74742_a((NBTBase)single.func_77955_b(new NBTTagCompound()));
        }
        tag.func_74782_a(DECORATIONS, (NBTBase)entries);
        return tag;
    }

    public static ItemStack createStack(List<ItemStack> sherds) {
        ItemStack stack = new ItemStack(FFDItems.DECORATED_POT);
        if (sherds.stream().anyMatch(sherd -> !sherd.func_190926_b())) {
            stack.func_77983_a("BlockEntityTag", (NBTBase)TileEntityDecoratedPot.writeDecorations(new NBTTagCompound(), sherds));
        }
        return stack;
    }

    public List<ItemStack> getDecorations() {
        return this.decorations;
    }

    public boolean insert(ItemStack held) {
        if (held.func_190926_b()) {
            return false;
        }
        ItemStack single = held.func_77946_l();
        single.func_190920_e(1);
        return this.inventory.insertItem(0, single, false).func_190926_b();
    }

    public float fullness() {
        ItemStack stored = this.inventory.getStackInSlot(0);
        return stored.func_190926_b() ? 0.0f : (float)stored.func_190916_E() / (float)Math.min(64, stored.func_77976_d());
    }

    public int comparatorPower() {
        return this.fullness() == 0.0f ? 0 : MathHelper.func_76141_d((float)(this.fullness() * 14.0f)) + 1;
    }

    public ItemStack takeContents() {
        return this.inventory.extractItem(0, this.inventory.getSlotLimit(0), false);
    }

    public void wobble(boolean inserted) {
        this.field_145850_b.func_175641_c(this.field_174879_c, this.func_145838_q(), 1, inserted ? 1 : 0);
    }

    public float wobbleProgress(float partialTicks) {
        if (this.wobbleStart == Long.MIN_VALUE) {
            return 1.0f;
        }
        return MathHelper.func_76131_a((float)(((float)(this.field_145850_b.func_82737_E() - this.wobbleStart) + partialTicks) / (float)(this.filled ? 7 : 10)), (float)0.0f, (float)1.0f);
    }

    public boolean lastInsertionSucceeded() {
        return this.filled;
    }

    public boolean func_145842_c(int id, int data) {
        if (id != 1) {
            return super.func_145842_c(id, data);
        }
        this.wobbleStart = this.field_145850_b.func_82737_E();
        this.filled = data != 0;
        return true;
    }

    public boolean hasCapability(Capability<?> capability, @Nullable EnumFacing side) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability(capability, side);
    }

    public <T> T getCapability(Capability<T> capability, @Nullable EnumFacing side) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast((Object)this.inventory);
        }
        return (T)super.getCapability(capability, side);
    }

    public NBTTagCompound func_189515_b(NBTTagCompound tag) {
        super.func_189515_b(tag);
        if (!this.inventory.getStackInSlot(0).func_190926_b()) {
            tag.func_74782_a("Item", (NBTBase)this.inventory.getStackInSlot(0).func_77955_b(new NBTTagCompound()));
        }
        return TileEntityDecoratedPot.writeDecorations(tag, this.decorations);
    }

    public void func_145839_a(NBTTagCompound tag) {
        super.func_145839_a(tag);
        this.inventory.setStackInSlot(0, new ItemStack(tag.func_74775_l("Item")));
        this.decorations = TileEntityDecoratedPot.readDecorations(tag);
    }

    public NBTTagCompound func_189517_E_() {
        return TileEntityDecoratedPot.writeDecorations(super.func_189515_b(new NBTTagCompound()), this.decorations);
    }

    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.field_174879_c, 0, this.func_189517_E_());
    }

    public void handleUpdateTag(NBTTagCompound tag) {
        this.decorations = TileEntityDecoratedPot.readDecorations(tag);
    }

    public void onDataPacket(NetworkManager network, SPacketUpdateTileEntity packet) {
        this.handleUpdateTag(packet.func_148857_g());
    }
}

