/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.advancements.CriteriaTriggers
 *  net.minecraft.client.util.ITooltipFlag
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.EnumAction
 *  net.minecraft.item.EnumRarity
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.potion.PotionUtils
 *  net.minecraft.stats.StatList
 *  net.minecraft.util.ActionResult
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.common.item;

import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.EnumAction;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.PotionUtils;
import net.minecraft.stats.StatList;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.NonNullList;
import net.minecraft.util.SoundCategory;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xy177.farmersfuturedelight.common.registry.FFDRaidContent;

public final class ItemOminousBottle
extends Item {
    public static final String AMPLIFIER_TAG = "OminousBottleAmplifier";

    public ItemOminousBottle() {
        this.func_77637_a(CreativeTabs.field_78038_k);
    }

    public static ItemStack create(int amplifier) {
        ItemStack stack = new ItemStack(FFDRaidContent.OMINOUS_BOTTLE);
        if (amplifier != 0) {
            NBTTagCompound tag = new NBTTagCompound();
            tag.func_74768_a(AMPLIFIER_TAG, Math.max(0, Math.min(4, amplifier)));
            stack.func_77982_d(tag);
        }
        return stack;
    }

    public static int amplifier(ItemStack stack) {
        return stack.func_77942_o() ? Math.max(0, Math.min(4, stack.func_77978_p().func_74762_e(AMPLIFIER_TAG))) : 0;
    }

    public EnumRarity func_77613_e(ItemStack stack) {
        return EnumRarity.UNCOMMON;
    }

    public EnumAction func_77661_b(ItemStack stack) {
        return EnumAction.DRINK;
    }

    public int func_77626_a(ItemStack stack) {
        return 32;
    }

    public ActionResult<ItemStack> func_77659_a(World world, EntityPlayer player, EnumHand hand) {
        player.func_184598_c(hand);
        return new ActionResult(EnumActionResult.SUCCESS, (Object)player.func_184586_b(hand));
    }

    public ItemStack func_77654_b(ItemStack stack, World world, EntityLivingBase consumer) {
        if (!world.field_72995_K) {
            if (consumer instanceof EntityPlayerMP) {
                CriteriaTriggers.field_193138_y.func_193148_a((EntityPlayerMP)consumer, stack);
            }
            consumer.func_70690_d(new PotionEffect(FFDRaidContent.BAD_OMEN, 120000, ItemOminousBottle.amplifier(stack), false, false));
            world.func_184148_a(null, consumer.field_70165_t, consumer.field_70163_u, consumer.field_70161_v, FFDRaidContent.OMINOUS_BOTTLE_DISPOSE, SoundCategory.PLAYERS, 1.0f, 0.9f + world.field_73012_v.nextFloat() * 0.1f);
            if (consumer instanceof EntityPlayer) {
                ((EntityPlayer)consumer).func_71029_a(StatList.func_188057_b((Item)this));
            }
        }
        if (!(consumer instanceof EntityPlayer) || !((EntityPlayer)consumer).field_71075_bZ.field_75098_d) {
            stack.func_190918_g(1);
        }
        return stack;
    }

    public void func_150895_a(CreativeTabs tab, NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            for (int amplifier = 0; amplifier <= 4; ++amplifier) {
                items.add((Object)ItemOminousBottle.create(amplifier));
            }
        }
    }

    @SideOnly(value=Side.CLIENT)
    public void func_77624_a(ItemStack stack, @Nullable World world, List<String> tooltip, ITooltipFlag flag) {
        ItemStack effects = stack.func_77946_l();
        PotionUtils.func_185184_a((ItemStack)effects, Collections.singletonList(new PotionEffect(FFDRaidContent.BAD_OMEN, 120000, ItemOminousBottle.amplifier(stack), false, false)));
        PotionUtils.func_185182_a((ItemStack)effects, tooltip, (float)1.0f);
    }
}

