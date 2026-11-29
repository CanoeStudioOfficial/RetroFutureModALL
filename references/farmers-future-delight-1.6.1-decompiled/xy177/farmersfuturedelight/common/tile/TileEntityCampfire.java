/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.SoundEvents
 *  net.minecraft.inventory.InventoryHelper
 *  net.minecraft.inventory.ItemStackHelper
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.NetworkManager
 *  net.minecraft.network.play.server.SPacketUpdateTileEntity
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.ITickable
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.tile;

import java.util.Collections;
import javax.annotation.Nullable;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.SoundEvents;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.inventory.ItemStackHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ITickable;
import net.minecraft.util.NonNullList;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.api.WorkstationRecipes;
import xy177.farmersfuturedelight.common.block.BlockCampfire;

public class TileEntityCampfire
extends TileEntity
implements ITickable {
    private final NonNullList<ItemStack> items = NonNullList.func_191197_a((int)4, (Object)ItemStack.field_190927_a);
    private final int[] cookingProgress = new int[4];
    private final int[] cookingTime = new int[4];
    private Boolean wasLit;

    public boolean shouldRefresh(World world, BlockPos pos, IBlockState oldState, IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }

    public void onLoad() {
        if (this.field_145850_b != null) {
            this.wasLit = this.isLit();
        }
    }

    private boolean isLit() {
        IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        return BlockCampfire.isLit(state, (IBlockAccess)this.field_145850_b, this.field_174879_c);
    }

    public void extinguish() {
        this.wasLit = false;
        if (this.field_145850_b != null && this.field_145850_b.field_72995_K) {
            boolean signalFire = this.field_145850_b.func_180495_p(this.field_174879_c.func_177977_b()).func_177230_c() == Blocks.field_150407_cf;
            for (int count = 0; count < 20; ++count) {
                BlockCampfire.makeSmokeParticles(this.field_145850_b, this.field_174879_c, signalFire, true);
            }
        }
    }

    public void func_73660_a() {
        int count;
        boolean signalFire;
        if (this.field_145850_b == null) {
            return;
        }
        boolean lit = this.isLit();
        IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        if (!this.field_145850_b.field_72995_K && !lit && state.func_177230_c() instanceof BlockCampfire && ((Boolean)state.func_177229_b((IProperty)BlockCampfire.LIT)).booleanValue()) {
            this.field_145850_b.func_180501_a(this.field_174879_c, state.func_177226_a((IProperty)BlockCampfire.LIT, (Comparable)Boolean.valueOf(false)), 3);
        }
        boolean bl = signalFire = this.field_145850_b.func_180495_p(this.field_174879_c.func_177977_b()).func_177230_c() == Blocks.field_150407_cf;
        if (Boolean.TRUE.equals(this.wasLit) && !lit) {
            if (this.field_145850_b.field_72995_K) {
                for (count = 0; count < 20; ++count) {
                    BlockCampfire.makeSmokeParticles(this.field_145850_b, this.field_174879_c, signalFire, true);
                }
            } else {
                this.field_145850_b.func_184133_a(null, this.field_174879_c, SoundEvents.field_187646_bt, SoundCategory.BLOCKS, 1.0f, 1.0f);
            }
        }
        this.wasLit = lit;
        if (this.field_145850_b.field_72995_K) {
            if (lit && this.field_145850_b.field_73012_v.nextFloat() < 0.11f) {
                count = 2 + this.field_145850_b.field_73012_v.nextInt(2);
                for (int index = 0; index < count; ++index) {
                    BlockCampfire.makeSmokeParticles(this.field_145850_b, this.field_174879_c, signalFire, false);
                }
            }
            for (int slot = 0; slot < this.items.size(); ++slot) {
                if (((ItemStack)this.items.get(slot)).func_190926_b()) continue;
                if (lit && this.field_145850_b.field_73012_v.nextFloat() < 0.2f) {
                    int rotation = ((EnumFacing)this.field_145850_b.func_180495_p(this.field_174879_c).func_177229_b((IProperty)BlockCampfire.FACING)).func_176736_b();
                    EnumFacing direction = EnumFacing.func_176731_b((int)((slot + rotation) % 4));
                    double x = (double)this.field_174879_c.func_177958_n() + 0.5 - (double)direction.func_82601_c() * 0.3125 + (double)direction.func_176746_e().func_82601_c() * 0.3125;
                    double z = (double)this.field_174879_c.func_177952_p() + 0.5 - (double)direction.func_82599_e() * 0.3125 + (double)direction.func_176746_e().func_82599_e() * 0.3125;
                    for (int count2 = 0; count2 < 4; ++count2) {
                        this.field_145850_b.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, x, (double)this.field_174879_c.func_177956_o() + 0.5, z, 0.0, 5.0E-4, 0.0, new int[0]);
                    }
                }
                if (lit && this.cookingTime[slot] > 0) {
                    this.cookingProgress[slot] = Math.min(this.cookingTime[slot], this.cookingProgress[slot] + 1);
                    continue;
                }
                if (lit) continue;
                this.cookingProgress[slot] = Math.max(0, this.cookingProgress[slot] - 2);
            }
            return;
        }
        boolean changed = false;
        for (int slot = 0; slot < this.items.size(); ++slot) {
            ItemStack input = (ItemStack)this.items.get(slot);
            if (input.func_190926_b()) continue;
            if (lit) {
                ItemStack output;
                changed = true;
                int n = slot;
                this.cookingProgress[n] = this.cookingProgress[n] + 1;
                if (this.cookingProgress[slot] < this.cookingTime[slot]) continue;
                WorkstationRecipes.Recipe recipe = WorkstationRecipes.find(WorkstationRecipes.Type.CAMPFIRE_COOKING, Collections.singletonList(input));
                ItemStack itemStack = output = recipe == null ? input.func_77946_l() : recipe.assemble(Collections.singletonList(input));
                if (!output.func_190926_b()) {
                    EntityItem entity = new EntityItem(this.field_145850_b, (double)this.field_174879_c.func_177958_n() + 0.5, (double)this.field_174879_c.func_177956_o() + 0.5, (double)this.field_174879_c.func_177952_p() + 0.5, output);
                    entity.func_174869_p();
                    this.field_145850_b.func_72838_d((Entity)entity);
                }
                this.items.set(slot, (Object)ItemStack.field_190927_a);
                this.cookingProgress[slot] = 0;
                this.cookingTime[slot] = 0;
                this.field_145850_b.func_184138_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 3);
                continue;
            }
            if (this.cookingProgress[slot] <= 0) continue;
            this.cookingProgress[slot] = Math.max(0, this.cookingProgress[slot] - 2);
            changed = true;
        }
        if (changed) {
            this.func_70296_d();
        }
    }

    public boolean placeFood(EntityPlayer player, ItemStack held) {
        WorkstationRecipes.Recipe recipe = WorkstationRecipes.find(WorkstationRecipes.Type.CAMPFIRE_COOKING, Collections.singletonList(held));
        if (recipe == null) {
            return false;
        }
        int slot = this.firstEmptySlot();
        if (slot < 0) {
            return false;
        }
        ItemStack input = held.func_77946_l();
        input.func_190920_e(1);
        this.items.set(slot, (Object)input);
        if (!player.field_71075_bZ.field_75098_d) {
            held.func_190918_g(1);
        }
        ItemStack remainder = input.func_77973_b().getContainerItem(input);
        if (!(player.field_71075_bZ.field_75098_d || remainder.func_190926_b() || player.field_71071_by.func_70441_a(remainder))) {
            player.func_71019_a(remainder, false);
        }
        this.cookingProgress[slot] = 0;
        this.cookingTime[slot] = recipe.getProcessingTime();
        this.func_70296_d();
        this.field_145850_b.func_184138_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 3);
        return true;
    }

    private int firstEmptySlot() {
        for (int index = 0; index < this.items.size(); ++index) {
            if (!((ItemStack)this.items.get(index)).func_190926_b()) continue;
            return index;
        }
        return -1;
    }

    public void func_145839_a(NBTTagCompound tag) {
        super.func_145839_a(tag);
        this.items.clear();
        ItemStackHelper.func_191283_b((NBTTagCompound)tag, this.items);
        TileEntityCampfire.readArray(tag, "CookingProgress", this.cookingProgress);
        TileEntityCampfire.readArray(tag, "CookingTime", this.cookingTime);
    }

    private static void readArray(NBTTagCompound tag, String key, int[] destination) {
        int[] values = tag.func_74759_k(key);
        for (int index = 0; index < destination.length; ++index) {
            destination[index] = index < values.length ? Math.max(0, values[index]) : 0;
        }
    }

    public NBTTagCompound func_189515_b(NBTTagCompound tag) {
        super.func_189515_b(tag);
        ItemStackHelper.func_191282_a((NBTTagCompound)tag, this.items);
        tag.func_74783_a("CookingProgress", this.cookingProgress);
        tag.func_74783_a("CookingTime", this.cookingTime);
        return tag;
    }

    public NBTTagCompound func_189517_E_() {
        return this.func_189515_b(new NBTTagCompound());
    }

    @Nullable
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.field_174879_c, 0, this.func_189517_E_());
    }

    public void onDataPacket(NetworkManager network, SPacketUpdateTileEntity packet) {
        this.func_145839_a(packet.func_148857_g());
        if (this.field_145850_b != null) {
            this.field_145850_b.func_175704_b(this.field_174879_c, this.field_174879_c);
        }
    }

    public ItemStack[] getRenderItems() {
        ItemStack[] result = new ItemStack[this.items.size()];
        for (int index = 0; index < result.length; ++index) {
            result[index] = ((ItemStack)this.items.get(index)).func_77946_l();
        }
        return result;
    }

    public int getCookingProgress(int slot) {
        return this.cookingProgress[slot];
    }

    public int getCookingTime(int slot) {
        return this.cookingTime[slot];
    }

    public void dropContents() {
        if (this.field_145850_b == null || this.field_145850_b.field_72995_K) {
            return;
        }
        for (ItemStack stack : this.items) {
            if (stack.func_190926_b()) continue;
            InventoryHelper.func_180173_a((World)this.field_145850_b, (double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), (ItemStack)stack);
        }
        this.items.clear();
    }
}

