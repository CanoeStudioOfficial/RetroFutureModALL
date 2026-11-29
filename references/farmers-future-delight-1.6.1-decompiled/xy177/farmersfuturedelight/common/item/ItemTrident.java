/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Multimap
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.MoverType
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.attributes.AttributeModifier
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.projectile.EntityArrow$PickupStatus
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.item.EnumAction
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.stats.StatList
 *  net.minecraft.util.ActionResult
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.item;

import com.google.common.collect.Multimap;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.MoverType;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.FFDRiptide;
import xy177.farmersfuturedelight.common.entity.EntityTrident;
import xy177.farmersfuturedelight.common.registry.FFDEnchantments;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class ItemTrident
extends Item {
    public ItemTrident() {
        this.func_77656_e(250);
        this.func_77625_d(1);
        this.func_185043_a(new ResourceLocation("throwing"), (stack, world, entity) -> entity != null && entity.func_184587_cr() && entity.func_184607_cu() == stack ? 1.0f : 0.0f);
    }

    public int func_77626_a(ItemStack stack) {
        return 72000;
    }

    public EnumAction func_77661_b(ItemStack stack) {
        return EnumAction.BOW;
    }

    public ActionResult<ItemStack> func_77659_a(World world, EntityPlayer player, EnumHand hand) {
        ItemStack stack = player.func_184586_b(hand);
        if (stack.func_77952_i() >= stack.func_77958_k() - 1 || FFDEnchantments.getRiptide(stack) > 0 && !player.func_70026_G()) {
            return new ActionResult(EnumActionResult.FAIL, (Object)stack);
        }
        player.func_184598_c(hand);
        return new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }

    public void func_77615_a(ItemStack stack, World world, EntityLivingBase entity, int timeLeft) {
        if (!(entity instanceof EntityPlayer) || this.func_77626_a(stack) - timeLeft < 10) {
            return;
        }
        EntityPlayer player = (EntityPlayer)entity;
        int riptide = FFDEnchantments.getRiptide(stack);
        if (riptide > 0 && (!player.func_70026_G() || player.func_184218_aH())) {
            return;
        }
        if (!world.field_72995_K) {
            stack.func_77972_a(1, (EntityLivingBase)player);
            if (riptide == 0) {
                EntityTrident trident = new EntityTrident(world, (EntityLivingBase)player, stack);
                trident.func_184547_a((Entity)player, player.field_70125_A, player.field_70177_z, 0.0f, 2.5f, 1.0f);
                trident.field_70251_a = player.field_71075_bZ.field_75098_d ? EntityArrow.PickupStatus.CREATIVE_ONLY : EntityArrow.PickupStatus.ALLOWED;
                world.func_72838_d((Entity)trident);
                if (!player.field_71075_bZ.field_75098_d) {
                    stack.func_190918_g(1);
                }
            }
        }
        SoundEvent sound = FFDSounds.TRIDENT_THROW;
        if (riptide > 0) {
            float yaw = player.field_70177_z * ((float)Math.PI / 180);
            float pitch = player.field_70125_A * ((float)Math.PI / 180);
            float x = -MathHelper.func_76126_a((float)yaw) * MathHelper.func_76134_b((float)pitch);
            float y = -MathHelper.func_76126_a((float)pitch);
            float z = MathHelper.func_76134_b((float)yaw) * MathHelper.func_76134_b((float)pitch);
            float length = MathHelper.func_76129_c((float)(x * x + y * y + z * z));
            float speed = 3.0f * ((1.0f + (float)riptide) / 4.0f);
            player.func_70024_g((double)(x * speed / length), (double)(y * speed / length), (double)(z * speed / length));
            FFDRiptide.start(player, 20);
            if (player.field_70122_E) {
                player.func_70091_d(MoverType.SELF, 0.0, 1.1999999, 0.0);
            }
            sound = riptide >= 3 ? FFDSounds.TRIDENT_RIPTIDE_3 : (riptide == 2 ? FFDSounds.TRIDENT_RIPTIDE_2 : FFDSounds.TRIDENT_RIPTIDE_1);
        }
        player.func_71029_a(StatList.func_188057_b((Item)this));
        world.func_184148_a(null, player.field_70165_t, player.field_70163_u, player.field_70161_v, sound, SoundCategory.PLAYERS, 1.0f, 1.0f);
    }

    public boolean func_77644_a(ItemStack stack, EntityLivingBase target, EntityLivingBase attacker) {
        stack.func_77972_a(1, attacker);
        return true;
    }

    public boolean func_179218_a(ItemStack stack, World world, IBlockState state, BlockPos pos, EntityLivingBase entity) {
        if (state.func_185887_b(world, pos) != 0.0f) {
            stack.func_77972_a(2, entity);
        }
        return true;
    }

    public Multimap<String, AttributeModifier> func_111205_h(EntityEquipmentSlot slot) {
        Multimap modifiers = super.func_111205_h(slot);
        if (slot == EntityEquipmentSlot.MAINHAND) {
            modifiers.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(field_111210_e, "Weapon modifier", 8.0, 0));
            modifiers.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(field_185050_h, "Weapon modifier", -2.9, 0));
        }
        return modifiers;
    }

    public int func_77619_b() {
        return 1;
    }

    public boolean func_77662_d() {
        return true;
    }
}

