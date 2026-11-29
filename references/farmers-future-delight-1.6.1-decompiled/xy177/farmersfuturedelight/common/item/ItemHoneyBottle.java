/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Items
 *  net.minecraft.init.MobEffects
 *  net.minecraft.item.EnumAction
 *  net.minecraft.item.ItemFood
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ActionResult
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.NonNullList
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.item;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.init.MobEffects;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.NonNullList;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public class ItemHoneyBottle
extends ItemFood {
    public ItemHoneyBottle() {
        super(6, 0.1f, false);
        this.func_77625_d(16);
    }

    public EnumAction func_77661_b(ItemStack stack) {
        return EnumAction.DRINK;
    }

    public int func_77626_a(ItemStack stack) {
        return 40;
    }

    public boolean hasContainerItem(ItemStack stack) {
        return true;
    }

    public ItemStack getContainerItem(ItemStack stack) {
        return new ItemStack(Items.field_151069_bo);
    }

    public ActionResult<ItemStack> func_77659_a(World world, EntityPlayer player, EnumHand hand) {
        player.func_184598_c(hand);
        return new ActionResult(EnumActionResult.SUCCESS, (Object)player.func_184586_b(hand));
    }

    public ItemStack func_77654_b(ItemStack stack, World world, EntityLivingBase consumer) {
        ItemStack remaining = super.func_77654_b(stack, world, consumer);
        if (!world.field_72995_K) {
            consumer.func_184589_d(MobEffects.field_76436_u);
        }
        if (consumer instanceof EntityPlayer && ((EntityPlayer)consumer).field_71075_bZ.field_75098_d) {
            return remaining;
        }
        if (remaining.func_190926_b()) {
            return new ItemStack(Items.field_151069_bo);
        }
        ItemStack bottle = new ItemStack(Items.field_151069_bo);
        if (consumer instanceof EntityPlayer && !((EntityPlayer)consumer).field_71075_bZ.field_75098_d && !((EntityPlayer)consumer).field_71071_by.func_70441_a(bottle)) {
            ((EntityPlayer)consumer).func_71019_a(bottle, false);
        }
        return remaining;
    }

    public void func_150895_a(CreativeTabs tab, NonNullList<ItemStack> items) {
        if (FFDItems.isHoneyEnabled()) {
            super.func_150895_a(tab, items);
        }
    }
}

