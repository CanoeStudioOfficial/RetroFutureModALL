/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.passive.EntitySheep
 *  net.minecraft.entity.passive.EntityWolf
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.EnumDyeColor
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.SoundCategory
 */
package xy177.farmersfuturedelight.common.item;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import xy177.farmersfuturedelight.common.entity.EntityCat;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class ItemModernDye
extends Item {
    private final EnumDyeColor color;

    public ItemModernDye(EnumDyeColor color) {
        this.color = color;
    }

    public boolean func_111207_a(ItemStack stack, EntityPlayer player, EntityLivingBase target, EnumHand hand) {
        if (target instanceof EntitySheep) {
            EntitySheep sheep = (EntitySheep)target;
            if (!sheep.func_70089_S() || sheep.func_175509_cj() == this.color || sheep.func_70892_o()) {
                return false;
            }
            if (!target.field_70170_p.field_72995_K) {
                sheep.func_175512_b(this.color);
                target.field_70170_p.func_184148_a(null, target.field_70165_t, target.field_70163_u, target.field_70161_v, FFDSounds.DYE_USE, SoundCategory.PLAYERS, 1.0f, 1.0f);
                ItemModernDye.consume(stack, player);
            }
            return true;
        }
        if (target instanceof EntityCat) {
            EntityCat cat = (EntityCat)target;
            if (!cat.func_70909_n() || !cat.func_152114_e((EntityLivingBase)player) || cat.getCollarColor() == this.color) {
                return false;
            }
            if (!target.field_70170_p.field_72995_K) {
                cat.setCollarColor(this.color);
                ItemModernDye.consume(stack, player);
            }
            return true;
        }
        if (!(target instanceof EntityWolf)) {
            return false;
        }
        EntityWolf wolf = (EntityWolf)target;
        if (!wolf.func_70909_n() || !wolf.func_152114_e((EntityLivingBase)player) || wolf.func_175546_cu() == this.color) {
            return false;
        }
        if (!target.field_70170_p.field_72995_K) {
            wolf.func_175547_a(this.color);
            ItemModernDye.consume(stack, player);
        }
        return true;
    }

    private static void consume(ItemStack stack, EntityPlayer player) {
        if (!player.field_71075_bZ.field_75098_d) {
            stack.func_190918_g(1);
        }
    }
}

