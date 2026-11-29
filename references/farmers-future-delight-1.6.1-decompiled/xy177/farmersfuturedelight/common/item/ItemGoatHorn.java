/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.client.util.ITooltipFlag
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.EnumAction
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.stats.StatList
 *  net.minecraft.util.ActionResult
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.text.TextFormatting
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.common.item;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.vibration.FFDVibrationEvents;
import xy177.farmersfuturedelight.common.vibration.FFDVibrations;

public class ItemGoatHorn
extends Item {
    public static final int INSTRUMENT_COUNT = 8;
    public static final int USE_TICKS = 140;
    private static final String[] INSTRUMENT_NAMES = new String[]{"ponder_goat_horn", "sing_goat_horn", "seek_goat_horn", "feel_goat_horn", "admire_goat_horn", "call_goat_horn", "yearn_goat_horn", "dream_goat_horn"};

    public ItemGoatHorn() {
        this.func_77625_d(1);
        this.func_77627_a(true);
        this.func_77656_e(0);
        this.func_185043_a(new ResourceLocation("tooting"), (stack, world, entity) -> entity != null && entity.func_184587_cr() && entity.func_184607_cu() == stack ? 1.0f : 0.0f);
    }

    public int func_77647_b(int damage) {
        return ItemGoatHorn.normalizeInstrument(damage);
    }

    public int func_77626_a(ItemStack stack) {
        return 140;
    }

    public EnumAction func_77661_b(ItemStack stack) {
        return EnumAction.BOW;
    }

    public ActionResult<ItemStack> func_77659_a(World world, EntityPlayer player, EnumHand hand) {
        ItemStack stack = player.func_184586_b(hand);
        if (player.func_184811_cZ().func_185141_a((Item)this)) {
            return new ActionResult(EnumActionResult.FAIL, (Object)stack);
        }
        player.func_184598_c(hand);
        if (!world.field_72995_K) {
            int instrument = ItemGoatHorn.normalizeInstrument(stack.func_77960_j());
            world.func_184148_a(null, player.field_70165_t, player.field_70163_u, player.field_70161_v, FFDSounds.GOAT_HORN_SOUNDS[instrument], SoundCategory.RECORDS, 16.0f, 1.0f);
            FFDVibrationEvents.emit((Entity)player, FFDVibrations.Event.INSTRUMENT_PLAY);
            player.func_184811_cZ().func_185145_a((Item)this, 140);
            player.func_71029_a(StatList.func_188057_b((Item)this));
        }
        return new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }

    public ItemStack func_77654_b(ItemStack stack, World world, EntityLivingBase entity) {
        return stack;
    }

    public void func_150895_a(CreativeTabs tab, NonNullList<ItemStack> items) {
        if (!FFDItems.isGoatEnabled() || !this.func_194125_a(tab)) {
            return;
        }
        for (int instrument = 0; instrument < 8; ++instrument) {
            items.add((Object)new ItemStack((Item)this, 1, instrument));
        }
    }

    @SideOnly(value=Side.CLIENT)
    public void func_77624_a(ItemStack stack, @Nullable World world, List<String> tooltip, ITooltipFlag flag) {
        int instrument = ItemGoatHorn.normalizeInstrument(stack.func_77960_j());
        tooltip.add(TextFormatting.GRAY + I18n.func_135052_a((String)("instrument.farmers_future_delight." + INSTRUMENT_NAMES[instrument]), (Object[])new Object[0]));
    }

    public static int normalizeInstrument(int instrument) {
        return Math.max(0, Math.min(7, instrument));
    }
}

