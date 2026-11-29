/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.EnumAction
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.stats.StatList
 *  net.minecraft.util.ActionResult
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.item;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.advancement.FFDAdvancements;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class ItemSpyglass
extends Item {
    public ItemSpyglass() {
        this.func_77625_d(1);
    }

    public int func_77626_a(ItemStack stack) {
        return 1200;
    }

    public EnumAction func_77661_b(ItemStack stack) {
        return EnumAction.NONE;
    }

    public ActionResult<ItemStack> func_77659_a(World world, EntityPlayer player, EnumHand hand) {
        ItemStack stack = player.func_184586_b(hand);
        player.func_184598_c(hand);
        if (!world.field_72995_K) {
            world.func_184133_a(null, player.func_180425_c(), FFDSounds.SPYGLASS_USE, SoundCategory.PLAYERS, 1.0f, 1.0f);
            player.func_71029_a(StatList.func_188057_b((Item)this));
        }
        return new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }

    public void func_77615_a(ItemStack stack, World world, EntityLivingBase entity, int timeLeft) {
        ItemSpyglass.playStopSound(world, entity);
    }

    public ItemStack func_77654_b(ItemStack stack, World world, EntityLivingBase entity) {
        ItemSpyglass.playStopSound(world, entity);
        return stack;
    }

    public void onUsingTick(ItemStack stack, EntityLivingBase entity, int count) {
        if (entity instanceof EntityPlayerMP) {
            FFDAdvancements.checkSpyglassTarget((EntityPlayerMP)entity);
        }
    }

    private static void playStopSound(World world, EntityLivingBase entity) {
        if (!world.field_72995_K) {
            world.func_184133_a(null, entity.func_180425_c(), FFDSounds.SPYGLASS_STOP_USING, SoundCategory.PLAYERS, 1.0f, 1.0f);
        }
    }
}

