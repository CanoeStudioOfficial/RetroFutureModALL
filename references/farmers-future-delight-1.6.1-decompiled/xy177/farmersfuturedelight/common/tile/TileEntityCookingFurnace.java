/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.item.EntityXPOrb
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.entity.player.InventoryPlayer
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.Container
 *  net.minecraft.inventory.ISidedInventory
 *  net.minecraft.inventory.InventoryHelper
 *  net.minecraft.inventory.ItemStackHelper
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.tileentity.TileEntityFurnace
 *  net.minecraft.tileentity.TileEntityLockable
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.ITickable
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraftforge.common.capabilities.Capability
 *  net.minecraftforge.items.CapabilityItemHandler
 *  net.minecraftforge.items.IItemHandler
 *  net.minecraftforge.items.wrapper.SidedInvWrapper
 */
package xy177.farmersfuturedelight.common.tile;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Items;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.inventory.ItemStackHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.tileentity.TileEntityLockable;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.wrapper.SidedInvWrapper;
import xy177.farmersfuturedelight.api.WorkstationRecipes;
import xy177.farmersfuturedelight.common.block.BlockCookingFurnace;
import xy177.farmersfuturedelight.common.inventory.ContainerCookingFurnace;
import xy177.farmersfuturedelight.common.registry.FFDCookingRecipeBook;

public class TileEntityCookingFurnace
extends TileEntityLockable
implements ISidedInventory,
ITickable {
    private static final int[] TOP_SLOTS = new int[]{0};
    private static final int[] BOTTOM_SLOTS = new int[]{2, 1};
    private static final int[] SIDE_SLOTS = new int[]{1};
    private NonNullList<ItemStack> items = NonNullList.func_191197_a((int)3, (Object)ItemStack.field_190927_a);
    private final Map<ResourceLocation, ExperienceEntry> recipesUsed = new LinkedHashMap<ResourceLocation, ExperienceEntry>();
    private final IItemHandler topHandler = new SidedInvWrapper((ISidedInventory)this, EnumFacing.UP);
    private final IItemHandler bottomHandler = new SidedInvWrapper((ISidedInventory)this, EnumFacing.DOWN);
    private final IItemHandler sideHandler = new SidedInvWrapper((ISidedInventory)this, EnumFacing.NORTH);
    private boolean smoking;
    private String customName;
    private int burnTime;
    private int fuelTime;
    private int cookTime;
    private int totalCookTime = 100;
    private List<WorkstationRecipes.Recipe> cachedRecipes;
    private ItemStack cachedInput = ItemStack.field_190927_a;
    private WorkstationRecipes.Recipe cachedRecipe;
    private ResourceLocation activeRecipe;

    public boolean shouldRefresh(World world, BlockPos pos, IBlockState oldState, IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }

    public TileEntityCookingFurnace() {
    }

    public TileEntityCookingFurnace(boolean smoking) {
        this.smoking = smoking;
    }

    public WorkstationRecipes.Type getRecipeType() {
        return this.smoking ? WorkstationRecipes.Type.SMOKING : WorkstationRecipes.Type.BLASTING;
    }

    public boolean isSmoking() {
        return this.smoking;
    }

    @Nullable
    public WorkstationRecipes.Recipe getRecipe(ItemStack input) {
        List<WorkstationRecipes.Recipe> recipes = WorkstationRecipes.getRecipes(this.getRecipeType());
        if (recipes != this.cachedRecipes || !TileEntityCookingFurnace.sameItem(this.cachedInput, input)) {
            this.cachedRecipes = recipes;
            this.cachedInput = input.func_77946_l();
            this.cachedRecipe = WorkstationRecipes.find(this.getRecipeType(), Collections.singletonList(input));
        }
        return this.cachedRecipe;
    }

    private static boolean sameItem(ItemStack first, ItemStack second) {
        return first.func_190926_b() && second.func_190926_b() || !first.func_190926_b() && !second.func_190926_b() && ItemStack.func_179545_c((ItemStack)first, (ItemStack)second) && ItemStack.func_77970_a((ItemStack)first, (ItemStack)second);
    }

    public static int getFuelTime(ItemStack fuel) {
        return Math.max(0, TileEntityFurnace.func_145952_a((ItemStack)fuel) / 2);
    }

    public void func_73660_a() {
        boolean burning;
        if (this.field_145850_b == null || this.field_145850_b.field_72995_K) {
            return;
        }
        boolean wasBurning = this.burnTime > 0;
        boolean changed = false;
        if (wasBurning) {
            --this.burnTime;
        }
        ItemStack input = (ItemStack)this.items.get(0);
        ItemStack fuel = (ItemStack)this.items.get(1);
        if (this.burnTime > 0 || !input.func_190926_b() && !fuel.func_190926_b()) {
            ItemStack result;
            ResourceLocation nextRecipe;
            WorkstationRecipes.Recipe recipe = this.getRecipe(input);
            ResourceLocation resourceLocation = nextRecipe = recipe == null ? null : recipe.getId();
            if (this.activeRecipe == null ? nextRecipe != null : !this.activeRecipe.equals((Object)nextRecipe)) {
                this.activeRecipe = nextRecipe;
                this.cookTime = 0;
            }
            ItemStack itemStack = result = recipe == null ? ItemStack.field_190927_a : recipe.assemble(Collections.singletonList(input));
            if (this.canCook(result)) {
                this.totalCookTime = recipe.getProcessingTime();
                if (this.burnTime == 0) {
                    this.fuelTime = this.burnTime = TileEntityCookingFurnace.getFuelTime(fuel);
                    if (this.burnTime > 0) {
                        this.consumeFuel(fuel);
                        changed = true;
                    }
                }
                if (this.burnTime > 0) {
                    ++this.cookTime;
                    if (this.cookTime >= this.totalCookTime) {
                        this.cookTime = 0;
                        if (((ItemStack)this.items.get(2)).func_190926_b()) {
                            this.items.set(2, (Object)result.func_77946_l());
                        } else {
                            ((ItemStack)this.items.get(2)).func_190917_f(result.func_190916_E());
                        }
                        input.func_190918_g(1);
                        ExperienceEntry used = this.recipesUsed.get(recipe.getId());
                        if (used == null) {
                            this.recipesUsed.put(recipe.getId(), new ExperienceEntry(1, recipe.getExperience()));
                        } else if (used.count < Integer.MAX_VALUE) {
                            used.count++;
                        }
                        changed = true;
                    }
                } else {
                    this.cookTime = 0;
                }
            } else {
                this.cookTime = 0;
            }
        } else if (this.cookTime > 0) {
            this.cookTime = Math.max(0, this.cookTime - 2);
        }
        boolean bl = burning = this.burnTime > 0;
        if (wasBurning != burning) {
            IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
            if (state.func_177230_c() instanceof BlockCookingFurnace) {
                this.field_145850_b.func_180501_a(this.field_174879_c, state.func_177226_a((IProperty)BlockCookingFurnace.LIT, (Comparable)Boolean.valueOf(burning)), 3);
            }
            changed = true;
        }
        if (changed) {
            this.func_70296_d();
        }
    }

    private boolean canCook(ItemStack result) {
        if (result.func_190926_b()) {
            return false;
        }
        ItemStack output = (ItemStack)this.items.get(2);
        int maximum = Math.min(this.func_70297_j_(), result.func_77976_d());
        return result.func_190916_E() <= maximum && (output.func_190926_b() || TileEntityCookingFurnace.sameItem(output, result) && (long)output.func_190916_E() + (long)result.func_190916_E() <= (long)maximum);
    }

    private void consumeFuel(ItemStack fuel) {
        ItemStack remainder = fuel.func_77973_b() == Items.field_151129_at ? new ItemStack(Items.field_151133_ar) : fuel.func_77973_b().getContainerItem(fuel.func_77946_l());
        fuel.func_190918_g(1);
        if (fuel.func_190926_b()) {
            this.items.set(1, (Object)remainder);
        } else if (!remainder.func_190926_b()) {
            InventoryHelper.func_180173_a((World)this.field_145850_b, (double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), (ItemStack)remainder);
        }
    }

    public void grantUsedRecipes(EntityPlayerMP player) {
        if (this.field_145850_b != null && !this.field_145850_b.field_72995_K) {
            FFDCookingRecipeBook.grant(player, this.getRecipeType(), this.recipesUsed.keySet());
        }
    }

    public void releaseExperience(double x, double y, double z) {
        if (this.field_145850_b == null || this.field_145850_b.field_72995_K) {
            return;
        }
        for (ExperienceEntry entry : this.recipesUsed.values()) {
            double value = (double)entry.count * (double)entry.experience;
            int amount = (int)Math.min(2.147483647E9, Math.floor(value));
            if (amount < Integer.MAX_VALUE && this.field_145850_b.field_73012_v.nextDouble() < value - Math.floor(value)) {
                ++amount;
            }
            while (amount > 0) {
                int split = EntityXPOrb.func_70527_a((int)amount);
                amount -= split;
                this.field_145850_b.func_72838_d((Entity)new EntityXPOrb(this.field_145850_b, x, y, z, split));
            }
        }
        this.recipesUsed.clear();
        this.func_70296_d();
    }

    public NBTTagCompound func_189517_E_() {
        NBTTagCompound tag = super.func_189517_E_();
        tag.func_74757_a("Smoking", this.smoking);
        if (this.func_145818_k_()) {
            tag.func_74778_a("CustomName", this.customName);
        }
        return tag;
    }

    public void func_145839_a(NBTTagCompound tag) {
        super.func_145839_a(tag);
        this.items = NonNullList.func_191197_a((int)3, (Object)ItemStack.field_190927_a);
        ItemStackHelper.func_191283_b((NBTTagCompound)tag, this.items);
        if (tag.func_150297_b("Smoking", 1)) {
            this.smoking = tag.func_74767_n("Smoking");
        }
        this.burnTime = Math.max(0, tag.func_74762_e("BurnTime"));
        this.fuelTime = Math.max(0, tag.func_74762_e("FuelTime"));
        this.cookTime = Math.max(0, tag.func_74762_e("CookTime"));
        this.totalCookTime = Math.max(1, tag.func_74762_e("CookTimeTotal"));
        this.customName = tag.func_150297_b("CustomName", 8) ? tag.func_74779_i("CustomName") : null;
        this.activeRecipe = tag.func_150297_b("ActiveRecipe", 8) ? new ResourceLocation(tag.func_74779_i("ActiveRecipe")) : null;
        this.cachedRecipes = null;
        this.recipesUsed.clear();
        NBTTagList used = tag.func_150295_c("RecipesUsed", 10);
        for (int index = 0; index < used.func_74745_c(); ++index) {
            NBTTagCompound entry = used.func_150305_b(index);
            int count = entry.func_74762_e("Count");
            float experience = entry.func_74760_g("Experience");
            if (count <= 0 || !Float.isFinite(experience) || !(experience >= 0.0f)) continue;
            this.recipesUsed.put(new ResourceLocation(entry.func_74779_i("Id")), new ExperienceEntry(count, experience));
        }
    }

    public NBTTagCompound func_189515_b(NBTTagCompound tag) {
        super.func_189515_b(tag);
        ItemStackHelper.func_191282_a((NBTTagCompound)tag, this.items);
        tag.func_74757_a("Smoking", this.smoking);
        tag.func_74768_a("BurnTime", this.burnTime);
        tag.func_74768_a("FuelTime", this.fuelTime);
        tag.func_74768_a("CookTime", this.cookTime);
        tag.func_74768_a("CookTimeTotal", this.totalCookTime);
        if (this.func_145818_k_()) {
            tag.func_74778_a("CustomName", this.customName);
        }
        if (this.activeRecipe != null) {
            tag.func_74778_a("ActiveRecipe", this.activeRecipe.toString());
        }
        NBTTagList used = new NBTTagList();
        for (Map.Entry<ResourceLocation, ExperienceEntry> entry : this.recipesUsed.entrySet()) {
            NBTTagCompound value = new NBTTagCompound();
            value.func_74778_a("Id", entry.getKey().toString());
            value.func_74768_a("Count", entry.getValue().count);
            value.func_74776_a("Experience", entry.getValue().experience);
            used.func_74742_a((NBTBase)value);
        }
        tag.func_74782_a("RecipesUsed", (NBTBase)used);
        return tag;
    }

    public int func_70302_i_() {
        return 3;
    }

    public boolean func_191420_l() {
        return this.items.stream().allMatch(ItemStack::func_190926_b);
    }

    public ItemStack func_70301_a(int index) {
        return (ItemStack)this.items.get(index);
    }

    public ItemStack func_70298_a(int index, int count) {
        ItemStack result = ItemStackHelper.func_188382_a(this.items, (int)index, (int)count);
        if (!result.func_190926_b()) {
            this.func_70296_d();
        }
        return result;
    }

    public ItemStack func_70304_b(int index) {
        ItemStack result = ItemStackHelper.func_188383_a(this.items, (int)index);
        if (!result.func_190926_b()) {
            this.func_70296_d();
        }
        return result;
    }

    public void func_70299_a(int index, ItemStack stack) {
        boolean same = TileEntityCookingFurnace.sameItem((ItemStack)this.items.get(index), stack);
        this.items.set(index, (Object)stack);
        if (!stack.func_190926_b() && stack.func_190916_E() > this.func_70297_j_()) {
            stack.func_190920_e(this.func_70297_j_());
        }
        if (index == 0 && !same) {
            this.cookTime = 0;
            WorkstationRecipes.Recipe recipe = this.getRecipe(stack);
            this.totalCookTime = recipe == null ? 100 : recipe.getProcessingTime();
            this.activeRecipe = recipe == null ? null : recipe.getId();
        }
        this.func_70296_d();
    }

    public String func_70005_c_() {
        return this.func_145818_k_() ? this.customName : "container.farmers_future_delight." + (this.smoking ? "smoker" : "blast_furnace");
    }

    public boolean func_145818_k_() {
        return this.customName != null && !this.customName.isEmpty();
    }

    public void setCustomName(String name) {
        this.customName = name;
        this.func_70296_d();
    }

    public String func_174875_k() {
        return "farmers_future_delight:cooking_furnace";
    }

    public Container func_174876_a(InventoryPlayer inventory, EntityPlayer player) {
        return new ContainerCookingFurnace(inventory, this);
    }

    public int func_70297_j_() {
        return 64;
    }

    public boolean func_70300_a(EntityPlayer player) {
        return this.field_145850_b != null && this.field_145850_b.func_175625_s(this.field_174879_c) == this && player.func_70092_e((double)this.field_174879_c.func_177958_n() + 0.5, (double)this.field_174879_c.func_177956_o() + 0.5, (double)this.field_174879_c.func_177952_p() + 0.5) <= 64.0;
    }

    public void func_174889_b(EntityPlayer player) {
    }

    public void func_174886_c(EntityPlayer player) {
    }

    public boolean func_94041_b(int index, ItemStack stack) {
        if (index == 2) {
            return false;
        }
        if (index == 1) {
            return TileEntityCookingFurnace.getFuelTime(stack) > 0 || stack.func_77973_b() == Items.field_151133_ar && ((ItemStack)this.items.get(1)).func_77973_b() != Items.field_151133_ar;
        }
        return index == 0;
    }

    public int[] func_180463_a(EnumFacing face) {
        return face == EnumFacing.UP ? TOP_SLOTS : (face == EnumFacing.DOWN ? BOTTOM_SLOTS : SIDE_SLOTS);
    }

    public boolean func_180462_a(int index, ItemStack stack, @Nullable EnumFacing face) {
        return this.func_94041_b(index, stack);
    }

    public boolean func_180461_b(int index, ItemStack stack, EnumFacing face) {
        return face != EnumFacing.DOWN || index != 1 || stack.func_77973_b() == Items.field_151133_ar || stack.func_77973_b() == Items.field_151131_as;
    }

    public int func_174887_a_(int index) {
        switch (index) {
            case 0: {
                return this.burnTime;
            }
            case 1: {
                return this.fuelTime;
            }
            case 2: {
                return this.cookTime;
            }
            case 3: {
                return this.totalCookTime;
            }
        }
        return 0;
    }

    public void func_174885_b(int index, int value) {
        switch (index) {
            case 0: {
                this.burnTime = value;
                break;
            }
            case 1: {
                this.fuelTime = value;
                break;
            }
            case 2: {
                this.cookTime = value;
                break;
            }
            case 3: {
                this.totalCookTime = value;
                break;
            }
        }
    }

    public int func_174890_g() {
        return 4;
    }

    public void func_174888_l() {
        this.items.clear();
        this.cookTime = 0;
        this.func_70296_d();
    }

    @Nullable
    public <T> T getCapability(Capability<T> capability, @Nullable EnumFacing face) {
        if (face != null && capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast((Object)(face == EnumFacing.UP ? this.topHandler : (face == EnumFacing.DOWN ? this.bottomHandler : this.sideHandler)));
        }
        return (T)super.getCapability(capability, face);
    }

    private static final class ExperienceEntry {
        private int count;
        private final float experience;

        private ExperienceEntry(int count, float experience) {
            this.count = count;
            this.experience = experience;
        }
    }
}

