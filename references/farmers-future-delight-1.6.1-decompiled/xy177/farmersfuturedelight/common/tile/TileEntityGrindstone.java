/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.enchantment.Enchantment
 *  net.minecraft.enchantment.EnchantmentHelper
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.item.EntityXPOrb
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.IInventory
 *  net.minecraft.inventory.ItemStackHelper
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentTranslation
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.tile;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.block.state.IBlockState;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.ItemStackHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.NonNullList;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.api.WorkstationRecipes;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class TileEntityGrindstone
extends TileEntity
implements IInventory {
    private NonNullList<ItemStack> items = NonNullList.func_191197_a((int)2, (Object)ItemStack.field_190927_a);

    public boolean shouldRefresh(World world, BlockPos pos, IBlockState oldState, IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }

    public ItemStack getResult() {
        ItemStack first = (ItemStack)this.items.get(0);
        ItemStack second = (ItemStack)this.items.get(1);
        if (first.func_190926_b() && second.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        if (first.func_190916_E() > 1 || second.func_190916_E() > 1) {
            return ItemStack.field_190927_a;
        }
        WorkstationRecipes.Recipe customRecipe = this.getCustomRecipe();
        if (customRecipe != null) {
            return customRecipe.assemble(this.customInputs());
        }
        if (first.func_190926_b() || second.func_190926_b()) {
            ItemStack input;
            ItemStack itemStack = input = first.func_190926_b() ? second : first;
            if (EnchantmentHelper.func_82781_a((ItemStack)input).isEmpty()) {
                return ItemStack.field_190927_a;
            }
            return TileEntityGrindstone.removeNonCurses(input.func_77946_l());
        }
        if (first.func_77973_b() != second.func_77973_b()) {
            return ItemStack.field_190927_a;
        }
        int count = 1;
        int maximumDamage = Math.max(first.func_77958_k(), second.func_77958_k());
        int remaining = maximumDamage - first.func_77952_i() + maximumDamage - second.func_77952_i() + maximumDamage * 5 / 100;
        if (!first.func_77984_f()) {
            if (first.func_77976_d() < 2 || !ItemStack.func_77989_b((ItemStack)first, (ItemStack)second)) {
                return ItemStack.field_190927_a;
            }
            count = 2;
        }
        ItemStack result = first.func_77946_l();
        result.func_190920_e(count);
        if (result.func_77984_f()) {
            result.func_77964_b(Math.max(maximumDamage - remaining, 0));
        }
        TileEntityGrindstone.mergeEnchantments(result, second);
        return TileEntityGrindstone.removeNonCurses(result);
    }

    private static void mergeEnchantments(ItemStack target, ItemStack source) {
        HashMap<Enchantment, Integer> merged = new HashMap<Enchantment, Integer>(EnchantmentHelper.func_82781_a((ItemStack)target));
        for (Map.Entry entry : EnchantmentHelper.func_82781_a((ItemStack)source).entrySet()) {
            Enchantment enchantment = (Enchantment)entry.getKey();
            int incoming = (Integer)entry.getValue();
            Integer current = (Integer)merged.get(enchantment);
            if (enchantment.func_190936_d() && current != null) continue;
            if (current != null && current == incoming && incoming < enchantment.func_77325_b()) {
                merged.put(enchantment, incoming + 1);
                continue;
            }
            if (current != null && incoming <= current) continue;
            merged.put(enchantment, incoming);
        }
        EnchantmentHelper.func_82782_a(merged, (ItemStack)target);
    }

    private static ItemStack removeNonCurses(ItemStack stack) {
        HashMap enchantments = new HashMap(EnchantmentHelper.func_82781_a((ItemStack)stack));
        enchantments.entrySet().removeIf(entry -> !((Enchantment)entry.getKey()).func_190936_d());
        EnchantmentHelper.func_82782_a(enchantments, (ItemStack)stack);
        if (stack.func_77973_b() == Items.field_151134_bR && enchantments.isEmpty()) {
            NBTTagCompound tag = stack.func_77978_p();
            ItemStack book = new ItemStack(Items.field_151122_aG, stack.func_190916_E());
            if (tag != null) {
                tag.func_82580_o("StoredEnchantments");
                tag.func_82580_o("ench");
                book.func_77982_d(tag);
            }
            stack = book;
        }
        int repairCost = 0;
        for (int index = 0; index < enchantments.size(); ++index) {
            repairCost = repairCost * 2 + 1;
        }
        stack.func_82841_c(repairCost);
        return stack;
    }

    private int getExperienceAmount() {
        WorkstationRecipes.Recipe customRecipe = this.getCustomRecipe();
        if (customRecipe != null) {
            float configured = customRecipe.getExperience();
            int experience = (int)configured;
            if (this.field_145850_b.field_73012_v.nextFloat() < configured - (float)experience) {
                ++experience;
            }
            return experience;
        }
        int total = TileEntityGrindstone.getExperienceFrom((ItemStack)this.items.get(0)) + TileEntityGrindstone.getExperienceFrom((ItemStack)this.items.get(1));
        if (total <= 0) {
            return 0;
        }
        int half = MathHelper.func_76123_f((float)((float)total / 2.0f));
        return half + this.field_145850_b.field_73012_v.nextInt(half);
    }

    private static int getExperienceFrom(ItemStack stack) {
        int total = 0;
        for (Map.Entry entry : EnchantmentHelper.func_82781_a((ItemStack)stack).entrySet()) {
            if (((Enchantment)entry.getKey()).func_190936_d()) continue;
            total += ((Enchantment)entry.getKey()).func_77321_a(((Integer)entry.getValue()).intValue());
        }
        return total;
    }

    private WorkstationRecipes.Recipe getCustomRecipe() {
        ItemStack first = (ItemStack)this.items.get(0);
        ItemStack second = (ItemStack)this.items.get(1);
        if (first.func_190926_b() && second.func_190926_b()) {
            return null;
        }
        if (first.func_190926_b() || second.func_190926_b()) {
            ItemStack input = first.func_190926_b() ? second : first;
            return WorkstationRecipes.find(WorkstationRecipes.Type.GRINDING_SINGLE, Collections.singletonList(input));
        }
        return WorkstationRecipes.find(WorkstationRecipes.Type.GRINDING, Arrays.asList(first, second));
    }

    private List<ItemStack> customInputs() {
        if (((ItemStack)this.items.get(0)).func_190926_b() || ((ItemStack)this.items.get(1)).func_190926_b()) {
            return Collections.singletonList(((ItemStack)this.items.get(0)).func_190926_b() ? (ItemStack)this.items.get(1) : (ItemStack)this.items.get(0));
        }
        return Arrays.asList((ItemStack)this.items.get(0), (ItemStack)this.items.get(1));
    }

    public void takeResult(EntityPlayer player) {
        int split;
        if (this.field_145850_b == null || this.field_145850_b.field_72995_K || this.getResult().func_190926_b()) {
            return;
        }
        this.items.set(0, (Object)ItemStack.field_190927_a);
        this.items.set(1, (Object)ItemStack.field_190927_a);
        this.func_70296_d();
        for (int experience = this.getExperienceAmount(); experience > 0; experience -= split) {
            split = EntityXPOrb.func_70527_a((int)experience);
            this.field_145850_b.func_72838_d((Entity)new EntityXPOrb(this.field_145850_b, (double)this.field_174879_c.func_177958_n() + 0.5, (double)this.field_174879_c.func_177956_o() + 0.5, (double)this.field_174879_c.func_177952_p() + 0.5, split));
        }
        this.field_145850_b.func_184133_a(null, this.field_174879_c, FFDSounds.GRINDSTONE_USE, SoundCategory.BLOCKS, 1.0f, 1.0f);
    }

    public void dropContents() {
        for (int index = 0; index < this.items.size(); ++index) {
            ItemStack stack = (ItemStack)this.items.get(index);
            if (stack.func_190926_b()) continue;
            this.field_145850_b.func_72838_d((Entity)new EntityItem(this.field_145850_b, (double)this.field_174879_c.func_177958_n() + 0.5, (double)this.field_174879_c.func_177956_o() + 0.5, (double)this.field_174879_c.func_177952_p() + 0.5, stack.func_77946_l()));
            this.items.set(index, (Object)ItemStack.field_190927_a);
        }
    }

    public boolean func_70300_a(EntityPlayer player) {
        return this.field_145850_b != null && this.field_145850_b.func_175625_s(this.field_174879_c) == this && player.func_70092_e((double)this.field_174879_c.func_177958_n() + 0.5, (double)this.field_174879_c.func_177956_o() + 0.5, (double)this.field_174879_c.func_177952_p() + 0.5) <= 64.0;
    }

    public int func_70302_i_() {
        return 2;
    }

    public boolean func_191420_l() {
        return ((ItemStack)this.items.get(0)).func_190926_b() && ((ItemStack)this.items.get(1)).func_190926_b();
    }

    public ItemStack func_70301_a(int index) {
        return index >= 0 && index < this.items.size() ? (ItemStack)this.items.get(index) : ItemStack.field_190927_a;
    }

    public ItemStack func_70298_a(int index, int count) {
        if (index < 0 || index >= this.items.size()) {
            return ItemStack.field_190927_a;
        }
        ItemStack result = ItemStackHelper.func_188382_a(this.items, (int)index, (int)count);
        if (!result.func_190926_b()) {
            this.func_70296_d();
        }
        return result;
    }

    public ItemStack func_70304_b(int index) {
        if (index < 0 || index >= this.items.size()) {
            return ItemStack.field_190927_a;
        }
        ItemStack result = ItemStackHelper.func_188383_a(this.items, (int)index);
        if (!result.func_190926_b()) {
            this.func_70296_d();
        }
        return result;
    }

    public void func_70299_a(int index, ItemStack stack) {
        if (index < 0 || index >= this.items.size()) {
            return;
        }
        this.items.set(index, (Object)(stack.func_190926_b() ? ItemStack.field_190927_a : stack));
        if (!stack.func_190926_b() && stack.func_190916_E() > this.func_70297_j_()) {
            stack.func_190920_e(this.func_70297_j_());
        }
        this.func_70296_d();
    }

    public int func_70297_j_() {
        return 64;
    }

    public void func_70296_d() {
        super.func_70296_d();
        if (this.field_145850_b != null && this.field_145850_b.func_175625_s(this.field_174879_c) == this) {
            this.field_145850_b.func_184138_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 3);
        }
    }

    public String func_70005_c_() {
        return "container.farmers_future_delight.grindstone";
    }

    public boolean func_145818_k_() {
        return false;
    }

    public ITextComponent func_145748_c_() {
        return new TextComponentTranslation(this.func_70005_c_(), new Object[0]);
    }

    public boolean func_94041_b(int index, ItemStack stack) {
        if (index < 0 || index >= 2 || stack.func_190926_b()) {
            return false;
        }
        if (stack.func_77984_f() || !EnchantmentHelper.func_82781_a((ItemStack)stack).isEmpty()) {
            return true;
        }
        for (WorkstationRecipes.Recipe recipe : WorkstationRecipes.getRecipes(WorkstationRecipes.Type.GRINDING_SINGLE)) {
            if (!recipe.getIngredients().get(0).apply(stack)) continue;
            return true;
        }
        for (WorkstationRecipes.Recipe recipe : WorkstationRecipes.getRecipes(WorkstationRecipes.Type.GRINDING)) {
            if (!recipe.getIngredients().get(index).apply(stack)) continue;
            return true;
        }
        return false;
    }

    public int func_174887_a_(int id) {
        return 0;
    }

    public void func_174885_b(int id, int value) {
    }

    public int func_174890_g() {
        return 0;
    }

    public void func_174888_l() {
        this.items.set(0, (Object)ItemStack.field_190927_a);
        this.items.set(1, (Object)ItemStack.field_190927_a);
        this.func_70296_d();
    }

    public void func_174889_b(EntityPlayer player) {
    }

    public void func_174886_c(EntityPlayer player) {
    }

    public void func_145839_a(NBTTagCompound tag) {
        super.func_145839_a(tag);
        this.items = NonNullList.func_191197_a((int)2, (Object)ItemStack.field_190927_a);
        ItemStackHelper.func_191283_b((NBTTagCompound)tag, this.items);
    }

    public NBTTagCompound func_189515_b(NBTTagCompound tag) {
        super.func_189515_b(tag);
        ItemStackHelper.func_191282_a((NBTTagCompound)tag, this.items);
        return tag;
    }
}

