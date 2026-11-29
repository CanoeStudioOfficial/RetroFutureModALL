/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.EnumPushReaction
 *  net.minecraft.block.material.MapColor
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.enchantment.EnchantmentHelper
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.boss.EntityDragon
 *  net.minecraft.entity.boss.EntityWither
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.MobEffects
 *  net.minecraft.item.ItemStack
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.event.ForgeEventFactory
 */
package xy177.farmersfuturedelight.common.block;

import net.minecraft.block.Block;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.event.ForgeEventFactory;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public final class BlockReinforcedDeepslate
extends Block {
    private static final float[] FATIGUE = new float[]{0.3f, 0.09f, 0.0027f, 8.1E-4f};

    public BlockReinforcedDeepslate() {
        super(Material.field_151576_e, MapColor.field_151670_w);
        this.setRegistryName("farmers_future_delight", "reinforced_deepslate");
        this.func_149663_c("farmers_future_delight.reinforced_deepslate");
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(55.0f);
        this.func_149752_b(2000.0f);
        this.func_149672_a(FFDSounds.DEEPSLATE);
    }

    public float func_180647_a(IBlockState state, EntityPlayer player, World world, BlockPos pos) {
        float speed = 1.0f;
        PotionEffect haste = player.func_70660_b(MobEffects.field_76422_e);
        PotionEffect fatigue = player.func_70660_b(MobEffects.field_76419_f);
        if (haste != null) {
            speed *= 1.0f + 0.2f * (float)(haste.func_76458_c() + 1);
        }
        if (fatigue != null) {
            speed *= FATIGUE[Math.min(FATIGUE.length - 1, fatigue.func_76458_c())];
        }
        if (player.func_70055_a(Material.field_151586_h) && !EnchantmentHelper.func_185287_i((EntityLivingBase)player)) {
            speed /= 5.0f;
        }
        if (!player.field_70122_E) {
            speed /= 5.0f;
        }
        return Math.max(0.0f, ForgeEventFactory.getBreakSpeed((EntityPlayer)player, (IBlockState)state, (float)speed, (BlockPos)pos)) / 55.0f / 30.0f;
    }

    public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune) {
    }

    public boolean canSilkHarvest(World world, BlockPos pos, IBlockState state, EntityPlayer player) {
        return false;
    }

    public EnumPushReaction func_149656_h(IBlockState state) {
        return EnumPushReaction.BLOCK;
    }

    public boolean canEntityDestroy(IBlockState state, IBlockAccess world, BlockPos pos, Entity entity) {
        return !(entity instanceof EntityWither) && !(entity instanceof EntityDragon) && super.canEntityDestroy(state, world, pos, entity);
    }
}

