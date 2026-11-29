/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockDoor
 *  net.minecraft.block.BlockDoor$EnumDoorHalf
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class BlockNetherDoor
extends BlockDoor {
    private final SoundEvent openSound;
    private final SoundEvent closeSound;

    public BlockNetherDoor(String name) {
        this(name, FFDSounds.NETHER_WOOD, FFDSounds.NETHER_WOOD_DOOR_OPEN, FFDSounds.NETHER_WOOD_DOOR_CLOSE);
    }

    public BlockNetherDoor(String name, SoundType sound, SoundEvent openSound, SoundEvent closeSound) {
        super(Material.field_151575_d);
        this.openSound = openSound;
        this.closeSound = closeSound;
        this.setRegistryName("farmers_future_delight", name);
        this.func_149663_c("farmers_future_delight." + name);
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(3.0f);
        this.func_149752_b(3.0f);
        this.func_149672_a(sound);
    }

    public boolean func_180639_a(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        IBlockState lowerState;
        BlockPos lowerPos = state.func_177229_b((IProperty)field_176523_O) == BlockDoor.EnumDoorHalf.LOWER ? pos : pos.func_177977_b();
        IBlockState iBlockState = lowerState = pos.equals((Object)lowerPos) ? state : world.func_180495_p(lowerPos);
        if (lowerState.func_177230_c() != this) {
            return false;
        }
        lowerState = lowerState.func_177231_a((IProperty)field_176519_b);
        world.func_180501_a(lowerPos, lowerState, 10);
        world.func_175704_b(lowerPos, pos);
        this.playDoorSound(player, world, pos, (Boolean)lowerState.func_177229_b((IProperty)field_176519_b));
        return true;
    }

    public void func_176512_a(World world, BlockPos pos, boolean open) {
        IBlockState lowerState;
        IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c() != this) {
            return;
        }
        BlockPos lowerPos = state.func_177229_b((IProperty)field_176523_O) == BlockDoor.EnumDoorHalf.LOWER ? pos : pos.func_177977_b();
        IBlockState iBlockState = lowerState = pos.equals((Object)lowerPos) ? state : world.func_180495_p(lowerPos);
        if (lowerState.func_177230_c() == this && (Boolean)lowerState.func_177229_b((IProperty)field_176519_b) != open) {
            world.func_180501_a(lowerPos, lowerState.func_177226_a((IProperty)field_176519_b, (Comparable)Boolean.valueOf(open)), 10);
            world.func_175704_b(lowerPos, pos);
            this.playDoorSound(null, world, pos, open);
        }
    }

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block changedBlock, BlockPos fromPos) {
        boolean powered;
        if (state.func_177229_b((IProperty)field_176523_O) == BlockDoor.EnumDoorHalf.UPPER) {
            BlockPos lowerPos = pos.func_177977_b();
            IBlockState lowerState = world.func_180495_p(lowerPos);
            if (lowerState.func_177230_c() != this) {
                world.func_175698_g(pos);
            } else if (changedBlock != this) {
                lowerState.func_189546_a(world, lowerPos, changedBlock, fromPos);
            }
            return;
        }
        boolean removed = false;
        BlockPos upperPos = pos.func_177984_a();
        IBlockState upperState = world.func_180495_p(upperPos);
        if (upperState.func_177230_c() != this) {
            world.func_175698_g(pos);
            removed = true;
        }
        if (!world.func_180495_p(pos.func_177977_b()).isSideSolid((IBlockAccess)world, pos.func_177977_b(), EnumFacing.UP)) {
            world.func_175698_g(pos);
            removed = true;
            if (upperState.func_177230_c() == this) {
                world.func_175698_g(upperPos);
            }
        }
        if (removed) {
            if (!world.field_72995_K) {
                this.func_176226_b(world, pos, state, 0);
            }
            return;
        }
        boolean bl = powered = world.func_175640_z(pos) || world.func_175640_z(upperPos);
        if (changedBlock != this && (powered || changedBlock.func_176223_P().func_185897_m()) && powered != (Boolean)upperState.func_177229_b((IProperty)field_176522_N)) {
            world.func_180501_a(upperPos, upperState.func_177226_a((IProperty)field_176522_N, (Comparable)Boolean.valueOf(powered)), 2);
            if (powered != (Boolean)state.func_177229_b((IProperty)field_176519_b)) {
                world.func_180501_a(pos, state.func_177226_a((IProperty)field_176519_b, (Comparable)Boolean.valueOf(powered)), 2);
                world.func_175704_b(pos, pos);
                this.playDoorSound(null, world, pos, powered);
            }
        }
    }

    public Item func_180660_a(IBlockState state, Random random, int fortune) {
        return state.func_177229_b((IProperty)field_176523_O) == BlockDoor.EnumDoorHalf.UPPER ? Items.field_190931_a : this.getDoorItem();
    }

    public ItemStack func_185473_a(World world, BlockPos pos, IBlockState state) {
        return new ItemStack(this.getDoorItem());
    }

    private Item getDoorItem() {
        Item item = (Item)Item.field_150901_e.func_82594_a((Object)this.getRegistryName());
        return item == null ? Items.field_190931_a : item;
    }

    private void playDoorSound(EntityPlayer player, World world, BlockPos pos, boolean open) {
        world.func_184133_a(player, pos, open ? this.openSound : this.closeSound, SoundCategory.BLOCKS, 1.0f, world.field_73012_v.nextFloat() * 0.1f + 0.9f);
    }
}

