/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.ISidedInventory
 *  net.minecraft.item.ItemStack
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentTranslation
 *  net.minecraft.world.World
 *  net.minecraftforge.common.capabilities.Capability
 *  net.minecraftforge.items.CapabilityItemHandler
 *  net.minecraftforge.items.IItemHandler
 */
package xy177.farmersfuturedelight.common.tile;

import javax.annotation.Nullable;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.World;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import xy177.farmersfuturedelight.api.CompostingRules;
import xy177.farmersfuturedelight.common.block.BlockComposter;

public class TileEntityComposter
extends TileEntity
implements ISidedInventory {
    private static final int[] INPUT = new int[]{0};
    private static final int[] OUTPUT = new int[]{1};
    private static final int[] NONE = new int[0];
    private final IItemHandler topHandler = new ComposterItemHandler(EnumFacing.UP);
    private final IItemHandler bottomHandler = new ComposterItemHandler(EnumFacing.DOWN);
    private final IItemHandler sideHandler = new ComposterItemHandler(EnumFacing.NORTH);

    public boolean shouldRefresh(World world, BlockPos pos, IBlockState oldState, IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }

    public int getLevel() {
        if (this.field_145850_b == null) {
            return -1;
        }
        IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        return state.func_177230_c() instanceof BlockComposter ? (Integer)state.func_177229_b((IProperty)BlockComposter.LEVEL) : -1;
    }

    public void onLoad() {
        if (!this.field_145850_b.field_72995_K && this.getLevel() == 7) {
            this.field_145850_b.func_175684_a(this.field_174879_c, this.func_145838_q(), 20);
        }
    }

    public int func_70302_i_() {
        return 2;
    }

    public boolean func_191420_l() {
        return this.getLevel() != 8;
    }

    public ItemStack func_70301_a(int slot) {
        return slot == 1 && this.getLevel() == 8 ? new ItemStack(Items.field_151100_aR, 1, 15) : ItemStack.field_190927_a;
    }

    public ItemStack func_70298_a(int slot, int count) {
        return slot == 1 && count > 0 ? BlockComposter.extract(this.field_145850_b, this.field_174879_c, false) : ItemStack.field_190927_a;
    }

    public ItemStack func_70304_b(int slot) {
        return this.func_70298_a(slot, 1);
    }

    public void func_70299_a(int slot, ItemStack stack) {
        if (slot == 0 && this.func_94041_b(slot, stack)) {
            BlockComposter.insert(this.field_145850_b, this.field_174879_c, CompostingRules.find(stack));
        } else if (slot == 1 && stack.func_190926_b() && this.getLevel() == 8) {
            BlockComposter.extract(this.field_145850_b, this.field_174879_c, false);
        }
    }

    public int func_70297_j_() {
        return 1;
    }

    public boolean func_94041_b(int slot, ItemStack stack) {
        CompostingRules.Rule rule = CompostingRules.find(stack);
        return slot == 0 && this.getLevel() >= 0 && this.getLevel() < 7 && rule != null;
    }

    public int[] func_180463_a(EnumFacing face) {
        return face == EnumFacing.UP ? INPUT : (face == EnumFacing.DOWN ? OUTPUT : NONE);
    }

    public boolean func_180462_a(int slot, ItemStack stack, EnumFacing face) {
        return face == EnumFacing.UP && this.func_94041_b(slot, stack);
    }

    public boolean func_180461_b(int slot, ItemStack stack, EnumFacing face) {
        return face == EnumFacing.DOWN && slot == 1 && this.getLevel() == 8;
    }

    public boolean hasCapability(Capability<?> capability, @Nullable EnumFacing face) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability(capability, face);
    }

    @Nullable
    public <Value> Value getCapability(Capability<Value> capability, @Nullable EnumFacing face) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (Value)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast((Object)(face == EnumFacing.UP ? this.topHandler : (face == EnumFacing.DOWN ? this.bottomHandler : this.sideHandler)));
        }
        return (Value)super.getCapability(capability, face);
    }

    public String func_70005_c_() {
        return "tile.farmers_future_delight.composter.name";
    }

    public boolean func_145818_k_() {
        return false;
    }

    public ITextComponent func_145748_c_() {
        return new TextComponentTranslation(this.func_70005_c_(), new Object[0]);
    }

    public boolean func_70300_a(EntityPlayer player) {
        return this.field_145850_b != null && this.field_145850_b.func_175625_s(this.field_174879_c) == this && player.func_174818_b(this.field_174879_c) <= 64.0;
    }

    public void func_174889_b(EntityPlayer player) {
    }

    public void func_174886_c(EntityPlayer player) {
    }

    public int func_174887_a_(int id) {
        return id == 0 ? this.getLevel() : 0;
    }

    public void func_174885_b(int id, int value) {
    }

    public int func_174890_g() {
        return 1;
    }

    public void func_174888_l() {
        if (this.getLevel() >= 0 && !this.field_145850_b.field_72995_K) {
            this.field_145850_b.func_180501_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c).func_177226_a((IProperty)BlockComposter.LEVEL, (Comparable)Integer.valueOf(0)), 3);
        }
    }

    private final class ComposterItemHandler
    implements IItemHandler {
        private final EnumFacing face;

        private ComposterItemHandler(EnumFacing face) {
            this.face = face;
        }

        public int getSlots() {
            return 1;
        }

        public ItemStack getStackInSlot(int slot) {
            return slot == 0 && this.face == EnumFacing.DOWN ? TileEntityComposter.this.func_70301_a(1) : ItemStack.field_190927_a;
        }

        public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
            if (slot != 0 || this.face != EnumFacing.UP || !TileEntityComposter.this.func_94041_b(0, stack)) {
                return stack;
            }
            ItemStack remainder = stack.func_77946_l();
            remainder.func_190918_g(1);
            if (!simulate) {
                BlockComposter.insert(TileEntityComposter.this.field_145850_b, TileEntityComposter.this.field_174879_c, CompostingRules.find(stack));
            }
            return remainder;
        }

        public ItemStack extractItem(int slot, int amount, boolean simulate) {
            if (slot != 0 || this.face != EnumFacing.DOWN || amount <= 0 || TileEntityComposter.this.getLevel() != 8) {
                return ItemStack.field_190927_a;
            }
            ItemStack result = new ItemStack(Items.field_151100_aR, 1, 15);
            if (!simulate) {
                BlockComposter.extract(TileEntityComposter.this.field_145850_b, TileEntityComposter.this.field_174879_c, false);
            }
            return result;
        }

        public int getSlotLimit(int slot) {
            return 1;
        }

        public boolean isItemValid(int slot, ItemStack stack) {
            return slot == 0 && this.face == EnumFacing.UP && TileEntityComposter.this.func_94041_b(0, stack);
        }
    }
}

