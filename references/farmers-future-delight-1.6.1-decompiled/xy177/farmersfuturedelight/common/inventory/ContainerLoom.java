/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.InventoryPlayer
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.Container
 *  net.minecraft.inventory.IContainerListener
 *  net.minecraft.inventory.IInventory
 *  net.minecraft.inventory.InventoryBasic
 *  net.minecraft.inventory.Slot
 *  net.minecraft.item.EnumDyeColor
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.tileentity.BannerPattern
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraftforge.common.ForgeHooks
 *  net.minecraftforge.oredict.DyeUtils
 */
package xy177.farmersfuturedelight.common.inventory;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Items;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.inventory.Slot;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.BannerPattern;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.oredict.DyeUtils;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.inventory.ContainerWorkstation;
import xy177.farmersfuturedelight.common.item.ItemBannerPattern;
import xy177.farmersfuturedelight.common.registry.FFDBannerPatterns;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class ContainerLoom
extends ContainerWorkstation {
    private final InventoryBasic inputs = new InventoryBasic("loom", false, 3);
    private final InventoryBasic output = new InventoryBasic("loom_result", false, 1);
    private final InventoryPlayer playerInventory;
    private final World world;
    private final BlockPos pos;
    private List<BannerPattern> selectablePatterns = new ArrayList<BannerPattern>();
    private int selectedIndex = -1;
    private int syncedSelectedIndex = -1;
    private int layerLimit = FFDBannerPatterns.getLayerLimit();
    private int syncedLayerLimit = -1;

    public ContainerLoom(InventoryPlayer playerInventory, World world, BlockPos pos) {
        super(4);
        this.playerInventory = playerInventory;
        this.world = world;
        this.pos = pos;
        this.inputs.func_110134_a(inventory -> this.refresh());
        this.func_75146_a(new Slot((IInventory)this.inputs, 0, 13, 26){

            public boolean func_75214_a(ItemStack stack) {
                return stack.func_77973_b() == Items.field_179564_cE;
            }
        });
        this.func_75146_a(new Slot((IInventory)this.inputs, 1, 33, 26){

            public boolean func_75214_a(ItemStack stack) {
                return ContainerLoom.dyeColor(stack) != null;
            }
        });
        this.func_75146_a(new Slot((IInventory)this.inputs, 2, 23, 45){

            public boolean func_75214_a(ItemStack stack) {
                return ContainerLoom.isPatternInput(stack);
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
        this.refresh();
    }

    public List<BannerPattern> getSelectablePatterns() {
        return this.selectablePatterns;
    }

    public int getSelectedIndex() {
        return this.selectedIndex;
    }

    public int getLayerLimit() {
        return this.layerLimit;
    }

    private static boolean isPatternInput(ItemStack stack) {
        return stack.func_77973_b() instanceof ItemBannerPattern || !FFDBannerPatterns.ingredientPatterns(stack).isEmpty();
    }

    public ItemStack getBanner() {
        return this.inputs.func_70301_a(0);
    }

    public ItemStack getDye() {
        return this.inputs.func_70301_a(1);
    }

    public ItemStack getPattern() {
        return this.inputs.func_70301_a(2);
    }

    public void func_75132_a(IContainerListener listener) {
        super.func_75132_a(listener);
        listener.func_71112_a((Container)this, 1, this.layerLimit);
        listener.func_71112_a((Container)this, 0, this.selectedIndex);
    }

    public void func_75142_b() {
        int limit;
        if (!this.world.field_72995_K && this.layerLimit != (limit = FFDBannerPatterns.getLayerLimit())) {
            this.layerLimit = limit;
            this.updateResult();
        }
        super.func_75142_b();
        if (this.syncedLayerLimit != this.layerLimit) {
            for (IContainerListener listener : this.field_75149_d) {
                listener.func_71112_a((Container)this, 1, this.layerLimit);
            }
            this.syncedLayerLimit = this.layerLimit;
        }
        if (this.syncedSelectedIndex != this.selectedIndex) {
            for (IContainerListener listener : this.field_75149_d) {
                listener.func_71112_a((Container)this, 0, this.selectedIndex);
            }
            this.syncedSelectedIndex = this.selectedIndex;
        }
    }

    public void func_75137_b(int id, int value) {
        if (id == 0) {
            this.selectedIndex = value;
            this.updateResult();
        } else if (id == 1) {
            this.layerLimit = Math.max(0, value);
            this.updateResult();
        }
    }

    public boolean func_75140_a(EntityPlayer player, int index) {
        if (!this.func_75145_c(player) || index < 0 || index >= this.selectablePatterns.size() || this.inputs.func_70301_a(0).func_190926_b() || ContainerLoom.dyeColor(this.inputs.func_70301_a(1)) == null) {
            return false;
        }
        this.selectedIndex = index;
        this.updateResult();
        return true;
    }

    public boolean func_75145_c(EntityPlayer player) {
        return this.world.func_180495_p(this.pos).func_177230_c() == FFDBlocks.LOOM && player.func_70092_e((double)this.pos.func_177958_n() + 0.5, (double)this.pos.func_177956_o() + 0.5, (double)this.pos.func_177952_p() + 0.5) <= 64.0;
    }

    public boolean func_94531_b(Slot slot) {
        return slot.field_75222_d != 3 && super.func_94531_b(slot);
    }

    public boolean func_94530_a(ItemStack stack, Slot slot) {
        return slot.field_75224_c != this.output && super.func_94530_a(stack, slot);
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
        if (index == 3) {
            int room = 0;
            for (int slotIndex = 4; slotIndex < 40; ++slotIndex) {
                ItemStack existing = ((Slot)this.field_75151_b.get(slotIndex)).func_75211_c();
                if (existing.func_190926_b()) {
                    room += stack.func_77976_d();
                    continue;
                }
                if (!ItemStack.func_179545_c((ItemStack)existing, (ItemStack)stack) || !ItemStack.func_77970_a((ItemStack)existing, (ItemStack)stack)) continue;
                room += Math.max(0, stack.func_77976_d() - existing.func_190916_E());
            }
            if (room < stack.func_190916_E() || !this.func_75135_a(stack, 4, 40, true)) {
                return ItemStack.field_190927_a;
            }
            slot.func_75220_a(stack, original);
            slot.func_190901_a(player, stack);
        } else if (index < 3 ? !this.func_75135_a(stack, 4, 40, true) : (stack.func_77973_b() == Items.field_179564_cE ? !this.func_75135_a(stack, 0, 1, false) : (ContainerLoom.dyeColor(stack) != null ? !this.func_75135_a(stack, 1, 2, false) : (ContainerLoom.isPatternInput(stack) ? !this.func_75135_a(stack, 2, 3, false) : (index < 31 ? !this.func_75135_a(stack, 31, 40, false) : !this.func_75135_a(stack, 4, 31, false)))))) {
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
        if (index != 3) {
            slot.func_190901_a(player, stack);
        }
        return original;
    }

    public void func_75134_a(EntityPlayer player) {
        super.func_75134_a(player);
        if (!player.field_70170_p.field_72995_K) {
            this.func_193327_a(player, player.field_70170_p, (IInventory)this.inputs);
            this.output.func_174888_l();
        }
    }

    private void refresh() {
        BannerPattern previous = this.selectedIndex >= 0 && this.selectedIndex < this.selectablePatterns.size() ? this.selectablePatterns.get(this.selectedIndex) : null;
        this.selectablePatterns = new ArrayList<BannerPattern>();
        ItemStack pattern = this.inputs.func_70301_a(2);
        if (pattern.func_77973_b() instanceof ItemBannerPattern) {
            this.selectablePatterns.add(((ItemBannerPattern)pattern.func_77973_b()).getPattern());
        } else if (!pattern.func_190926_b()) {
            this.selectablePatterns.addAll(FFDBannerPatterns.ingredientPatterns(pattern));
        } else {
            for (BannerPattern candidate : BannerPattern.values()) {
                if (candidate == BannerPattern.BASE || candidate == FFDBannerPatterns.GLOBE || candidate == FFDBannerPatterns.PIGLIN || candidate.func_190999_e()) continue;
                this.selectablePatterns.add(candidate);
            }
        }
        this.selectedIndex = this.selectablePatterns.size() == 1 ? 0 : this.selectablePatterns.indexOf(previous);
        this.updateResult();
    }

    private void updateResult() {
        NBTTagCompound root;
        NBTTagCompound blockTag;
        NBTTagList patterns;
        ItemStack banner = this.inputs.func_70301_a(0);
        ItemStack dye = this.inputs.func_70301_a(1);
        EnumDyeColor color = ContainerLoom.dyeColor(dye);
        ItemStack result = ItemStack.field_190927_a;
        if (!banner.func_190926_b() && color != null && this.selectedIndex >= 0 && this.selectedIndex < this.selectablePatterns.size() && (patterns = (blockTag = (root = banner.func_77978_p() == null ? new NBTTagCompound() : banner.func_77978_p().func_74737_b()).func_74775_l("BlockEntityTag")).func_150295_c("Patterns", 10)).func_74745_c() < this.layerLimit) {
            NBTTagCompound layer = new NBTTagCompound();
            layer.func_74778_a("Pattern", this.selectablePatterns.get(this.selectedIndex).func_190993_b());
            layer.func_74768_a("Color", color.func_176767_b());
            patterns.func_74742_a((NBTBase)layer);
            blockTag.func_74782_a("Patterns", (NBTBase)patterns);
            root.func_74782_a("BlockEntityTag", (NBTBase)blockTag);
            result = banner.func_77946_l();
            result.func_190920_e(1);
            result.func_77982_d(root);
        }
        this.output.func_70299_a(0, result);
    }

    private static EnumDyeColor dyeColor(ItemStack stack) {
        EnumDyeColor color;
        if (stack.func_190926_b()) {
            return null;
        }
        if (stack.func_77973_b() == FFDItems.WHITE_DYE) {
            return EnumDyeColor.WHITE;
        }
        if (stack.func_77973_b() == FFDItems.BLACK_DYE) {
            return EnumDyeColor.BLACK;
        }
        if (stack.func_77973_b() == FFDItems.BLUE_DYE) {
            return EnumDyeColor.BLUE;
        }
        if (stack.func_77973_b() == FFDItems.BROWN_DYE) {
            return EnumDyeColor.BROWN;
        }
        if (!(stack.func_77973_b() != Items.field_151100_aR || FFDConfig.legacyDyeCompatibility || (color = EnumDyeColor.func_176766_a((int)stack.func_77960_j())) != EnumDyeColor.WHITE && color != EnumDyeColor.BLACK && color != EnumDyeColor.BLUE && color != EnumDyeColor.BROWN)) {
            return null;
        }
        return DyeUtils.colorFromStack((ItemStack)stack).orElse(null);
    }

    private class ResultSlot
    extends Slot {
        private ResultSlot() {
            super((IInventory)ContainerLoom.this.output, 0, 143, 57);
        }

        public ItemStack func_75209_a(int amount) {
            return super.func_75209_a(this.func_75211_c().func_190916_E());
        }

        public boolean func_75214_a(ItemStack stack) {
            return false;
        }

        public ItemStack func_190901_a(EntityPlayer player, ItemStack stack) {
            if (!player.field_70170_p.field_72995_K) {
                ItemStack pattern = ContainerLoom.this.inputs.func_70301_a(2);
                if (!pattern.func_190926_b() && !(pattern.func_77973_b() instanceof ItemBannerPattern)) {
                    ItemStack consumed = pattern.func_77946_l();
                    consumed.func_190920_e(1);
                    ItemStack remainder = ForgeHooks.getContainerItem((ItemStack)consumed);
                    pattern.func_190918_g(1);
                    if (!remainder.func_190926_b()) {
                        if (pattern.func_190926_b()) {
                            ContainerLoom.this.inputs.func_70299_a(2, remainder);
                        } else if (!player.field_71071_by.func_70441_a(remainder)) {
                            player.func_71019_a(remainder, false);
                        }
                    }
                }
                ContainerLoom.this.inputs.func_70301_a(0).func_190918_g(1);
                ContainerLoom.this.inputs.func_70301_a(1).func_190918_g(1);
                ContainerLoom.this.inputs.func_70296_d();
                ContainerLoom.this.world.func_184133_a(null, ContainerLoom.this.pos, FFDSounds.LOOM_TAKE_RESULT, SoundCategory.BLOCKS, 1.0f, 1.0f);
            }
            return super.func_190901_a(player, stack);
        }
    }
}

