/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.inventory.GuiContainerCreative
 *  net.minecraft.client.util.ITooltipFlag
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Items
 *  net.minecraft.init.MobEffects
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemSoup
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.potion.Potion
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.potion.PotionUtils
 *  net.minecraft.util.NonNullList
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.common.item;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.init.MobEffects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemSoup;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.PotionUtils;
import net.minecraft.util.NonNullList;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xy177.farmersfuturedelight.common.FFDCreativeTab;

public class ItemSuspiciousStew
extends ItemSoup {
    public ItemSuspiciousStew() {
        super(6);
        this.func_77848_i();
        this.func_77637_a(FFDCreativeTab.INSTANCE);
    }

    public ItemStack createStack(Potion effect, int duration) {
        ItemStack stack = new ItemStack((Item)this);
        NBTTagCompound effectTag = new NBTTagCompound();
        effectTag.func_74778_a("EffectId", effect.getRegistryName().toString());
        effectTag.func_74768_a("Duration", duration);
        NBTTagList effects = new NBTTagList();
        effects.func_74742_a((NBTBase)effectTag);
        NBTTagCompound tag = new NBTTagCompound();
        tag.func_74782_a("Effects", (NBTBase)effects);
        stack.func_77982_d(tag);
        return stack;
    }

    public static List<PotionEffect> getEffects(ItemStack stack) {
        ArrayList<PotionEffect> result = new ArrayList<PotionEffect>();
        if (stack.func_77978_p() == null) {
            return result;
        }
        NBTTagList effects = stack.func_77978_p().func_150295_c("Effects", 10);
        for (int index = 0; index < effects.func_74745_c(); ++index) {
            int duration;
            Potion effect;
            NBTTagCompound entry = effects.func_150305_b(index);
            if (!entry.func_150297_b("EffectId", 8)) continue;
            try {
                effect = Potion.func_180142_b((String)entry.func_74779_i("EffectId"));
            }
            catch (IllegalArgumentException exception) {
                continue;
            }
            int n = duration = entry.func_150297_b("Duration", 99) ? entry.func_74762_e("Duration") : 160;
            if (effect == null || duration <= 0) continue;
            result.add(new PotionEffect(effect, duration));
        }
        return result;
    }

    protected void func_77849_c(ItemStack stack, World world, EntityPlayer player) {
        super.func_77849_c(stack, world, player);
        if (world.field_72995_K) {
            return;
        }
        for (PotionEffect effect : ItemSuspiciousStew.getEffects(stack)) {
            player.func_70690_d(effect);
        }
    }

    public void func_150895_a(CreativeTabs tab, NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            items.add((Object)this.createStack(MobEffects.field_76443_y, 7));
            items.add((Object)this.createStack(MobEffects.field_76439_r, 100));
            items.add((Object)this.createStack(MobEffects.field_76426_n, 60));
            items.add((Object)this.createStack(MobEffects.field_76440_q, 220));
            items.add((Object)this.createStack(MobEffects.field_76437_t, 140));
            items.add((Object)this.createStack(MobEffects.field_76428_l, 140));
            items.add((Object)this.createStack(MobEffects.field_76430_j, 100));
            items.add((Object)this.createStack(MobEffects.field_76436_u, 220));
            items.add((Object)this.createStack(MobEffects.field_82731_v, 140));
        }
    }

    @SideOnly(value=Side.CLIENT)
    public void func_77624_a(ItemStack stack, World world, List<String> tooltip, ITooltipFlag flag) {
        super.func_77624_a(stack, world, tooltip, flag);
        if (Minecraft.func_71410_x().field_71462_r instanceof GuiContainerCreative) {
            PotionUtils.func_185182_a((ItemStack)PotionUtils.func_185184_a((ItemStack)new ItemStack((Item)Items.field_151068_bn), ItemSuspiciousStew.getEffects(stack)), tooltip, (float)1.0f);
        }
    }
}

