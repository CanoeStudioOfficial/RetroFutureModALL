/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.stats.StatList
 *  net.minecraft.util.ActionResult
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumHand
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.item;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.stats.StatList;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.advancement.FFDAdvancements;
import xy177.farmersfuturedelight.common.entity.EntityStrider;

public final class ItemWarpedFungusOnAStick
extends Item {
    public ItemWarpedFungusOnAStick() {
        this.func_77625_d(1);
        this.func_77656_e(100);
    }

    public boolean func_77662_d() {
        return true;
    }

    public boolean func_77629_n_() {
        return true;
    }

    public ActionResult<ItemStack> func_77659_a(World world, EntityPlayer player, EnumHand hand) {
        ItemStack held = player.func_184586_b(hand);
        if (!world.field_72995_K && player.func_184187_bx() instanceof EntityStrider && ((EntityStrider)player.func_184187_bx()).func_82171_bF() && ((EntityStrider)player.func_184187_bx()).boost()) {
            NBTTagCompound data = held.func_77942_o() ? held.func_77978_p().func_74737_b() : null;
            held.func_77972_a(1, (EntityLivingBase)player);
            if (player instanceof EntityPlayerMP) {
                FFDAdvancements.RIDE_STRIDER.trigger((EntityPlayerMP)player);
            }
            if (held.func_190926_b() || held.func_77952_i() >= held.func_77958_k()) {
                held = new ItemStack((Item)Items.field_151112_aM);
                held.func_77982_d(data);
            }
            return new ActionResult(EnumActionResult.SUCCESS, (Object)held);
        }
        player.func_71029_a(StatList.func_188057_b((Item)this));
        return new ActionResult(EnumActionResult.PASS, (Object)held);
    }
}

