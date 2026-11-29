/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Items
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common;

import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.advancement.FFDAdvancements;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public final class FFDLodestoneCompass {
    private static final String KEY = "FFDLodestone";

    private FFDLodestoneCompass() {
    }

    public static boolean bind(World world, BlockPos pos, EntityPlayer player, EnumHand hand) {
        ItemStack held = player.func_184586_b(hand);
        if (held.func_77973_b() != Items.field_151111_aL) {
            return false;
        }
        if (world.field_72995_K) {
            return true;
        }
        world.func_184133_a(null, pos, FFDSounds.LODESTONE_COMPASS_LOCK, SoundCategory.PLAYERS, 1.0f, 1.0f);
        boolean replace = !player.field_71075_bZ.field_75098_d && held.func_190916_E() == 1;
        ItemStack compass = replace ? held : held.func_77946_l();
        compass.func_190920_e(1);
        NBTTagCompound target = new NBTTagCompound();
        target.func_74768_a("Dimension", world.field_73011_w.getDimension());
        target.func_74768_a("X", pos.func_177958_n());
        target.func_74768_a("Y", pos.func_177956_o());
        target.func_74768_a("Z", pos.func_177952_p());
        compass.func_77983_a(KEY, (NBTBase)target);
        if (player instanceof EntityPlayerMP) {
            FFDAdvancements.USE_LODESTONE.trigger((EntityPlayerMP)player);
        }
        if (!replace) {
            if (!player.field_71075_bZ.field_75098_d) {
                held.func_190918_g(1);
            }
            if (!player.field_71071_by.func_70441_a(compass)) {
                player.func_71019_a(compass, false);
            }
        }
        return true;
    }

    public static boolean isBound(@Nullable ItemStack stack) {
        return stack != null && !stack.func_190926_b() && stack.func_77973_b() == Items.field_151111_aL && stack.func_77978_p() != null && stack.func_77978_p().func_150297_b(KEY, 10);
    }

    public static String name(String original, @Nullable ItemStack stack) {
        return FFDLodestoneCompass.isBound(stack) ? "item.farmers_future_delight.lodestone_compass" : original;
    }

    public static boolean foil(boolean original, @Nullable ItemStack stack) {
        return original || FFDLodestoneCompass.isBound(stack);
    }

    @Nullable
    public static BlockPos target(ItemStack stack, World world) {
        if (!FFDLodestoneCompass.isBound(stack)) {
            return null;
        }
        NBTTagCompound target = stack.func_77978_p().func_74775_l(KEY);
        if (target.func_74767_n("Lost") || target.func_74762_e("Dimension") != world.field_73011_w.getDimension()) {
            return null;
        }
        return new BlockPos(target.func_74762_e("X"), target.func_74762_e("Y"), target.func_74762_e("Z"));
    }

    public static void tick(ItemStack stack, World world, Entity owner) {
        if (world.field_72995_K || !(owner instanceof EntityPlayer) || !FFDLodestoneCompass.isBound(stack)) {
            return;
        }
        BlockPos pos = FFDLodestoneCompass.target(stack, world);
        if (pos != null && world.func_175667_e(pos) && world.func_180495_p(pos).func_177230_c() != FFDBlocks.LODESTONE) {
            stack.func_77978_p().func_74775_l(KEY).func_74757_a("Lost", true);
        }
    }
}

