/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityHanging
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.common.registry.EntityEntry
 */
package xy177.farmersfuturedelight.common.item;

import java.lang.reflect.Constructor;
import javax.annotation.Nullable;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityHanging;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.registry.EntityEntry;
import xy177.farmersfuturedelight.common.FFDCompat;
import xy177.farmersfuturedelight.common.entity.EntityGlowItemFrame;
import xy177.farmersfuturedelight.common.registry.FFDEntities;

public class ItemGlowItemFrame
extends Item {
    public ItemGlowItemFrame() {
        this.func_77637_a(CreativeTabs.field_78031_c);
        this.func_77625_d(64);
    }

    public EnumActionResult func_180614_a(EntityPlayer player, World world, BlockPos pos, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        ItemStack stack = player.func_184586_b(hand);
        BlockPos framePos = pos.func_177972_a(facing);
        if (facing == EnumFacing.DOWN || facing == EnumFacing.UP || !player.func_175151_a(framePos, facing, stack)) {
            return EnumActionResult.FAIL;
        }
        EntityHanging frame = ItemGlowItemFrame.createFrame(world, framePos, facing);
        if (frame == null) {
            return EnumActionResult.FAIL;
        }
        if (frame.func_70518_d()) {
            if (!world.field_72995_K) {
                frame.func_184523_o();
                world.func_72838_d((Entity)frame);
            }
            if (!player.field_71075_bZ.field_75098_d) {
                stack.func_190918_g(1);
            }
        }
        return EnumActionResult.SUCCESS;
    }

    @Nullable
    private static EntityHanging createFrame(World world, BlockPos pos, EnumFacing facing) {
        if (FFDEntities.isLocalGlowItemFrameEnabled()) {
            return new EntityGlowItemFrame(world, pos, facing);
        }
        EntityEntry external = FFDCompat.getExternalEntityEntry(FFDCompat.Feature.GLOW_ITEM_FRAME, "glow_item_frame");
        if (external == null) {
            return null;
        }
        try {
            Constructor constructor = external.getEntityClass().getConstructor(World.class, BlockPos.class, EnumFacing.class);
            Entity entity = (Entity)constructor.newInstance(world, pos, facing);
            if (entity instanceof EntityHanging) {
                return (EntityHanging)entity;
            }
        }
        catch (ReflectiveOperationException constructor) {
            // empty catch block
        }
        Entity entity = external.newInstance(world);
        if (!(entity instanceof EntityHanging)) {
            return null;
        }
        NBTTagCompound data = new NBTTagCompound();
        data.func_74774_a("Facing", (byte)facing.func_176736_b());
        data.func_74768_a("TileX", pos.func_177958_n());
        data.func_74768_a("TileY", pos.func_177956_o());
        data.func_74768_a("TileZ", pos.func_177952_p());
        entity.func_70020_e(data);
        return (EntityHanging)entity;
    }
}

