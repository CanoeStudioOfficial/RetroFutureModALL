/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.enchantment.EnchantmentHelper
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.attributes.AttributeModifier
 *  net.minecraft.entity.ai.attributes.IAttributeInstance
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraftforge.event.ForgeEventFactory
 *  net.minecraftforge.event.entity.living.LivingEvent$LivingUpdateEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package xy177.farmersfuturedelight.common;

import java.util.Map;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xy177.farmersfuturedelight.FarmerFutureDelight;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDEnchantments;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDNetherMaterials {
    private static final UUID SOUL_SPEED_ID = UUID.fromString("87f46a96-686f-4796-b035-22e16ee9e038");

    private FFDNetherMaterials() {
    }

    public static boolean basalt(World world, BlockPos pos, IBlockState state) {
        if (world.field_72995_K || state.func_185904_a() != Material.field_151587_i || FFDConfig.basaltMode == FFDConfig.FeatureMode.DISABLED) {
            return false;
        }
        IBlockState soil = world.func_180495_p(pos.func_177977_b());
        if (!FFDNetherMaterials.path(soil, "soul_soil")) {
            return false;
        }
        for (EnumFacing side : new EnumFacing[]{EnumFacing.UP, EnumFacing.NORTH, EnumFacing.SOUTH, EnumFacing.WEST, EnumFacing.EAST}) {
            IBlockState neighbor = world.func_180495_p(pos.func_177972_a(side));
            if (neighbor.func_185904_a() == Material.field_151586_h) {
                return false;
            }
            if (!FFDNetherMaterials.path(neighbor, "blue_ice")) continue;
            Block block = FFDItems.effectiveBlock((Block)FFDBlocks.BASALT);
            if (block == null || block == Blocks.field_150350_a) {
                return false;
            }
            IBlockState replacement = ForgeEventFactory.fireFluidPlaceBlockEvent((World)world, (BlockPos)pos, (BlockPos)pos, (IBlockState)block.func_176223_P());
            world.func_180501_a(pos, replacement, 3);
            world.func_175718_b(1501, pos, 0);
            return true;
        }
        return false;
    }

    private static boolean path(IBlockState state, String name) {
        ResourceLocation id = state.func_177230_c().getRegistryName();
        return id != null && name.equals(id.func_110623_a());
    }

    public static int soulSpeed(EntityLivingBase entity) {
        if (FFDConfig.soulSpeedMode == FFDConfig.FeatureMode.DISABLED) {
            return 0;
        }
        int level = 0;
        for (Map.Entry entry : EnchantmentHelper.func_82781_a((ItemStack)entity.func_184582_a(EntityEquipmentSlot.FEET)).entrySet()) {
            if (entry.getKey() != FFDEnchantments.SOUL_SPEED) continue;
            level = Math.max(level, (Integer)entry.getValue());
        }
        return level;
    }

    public static boolean soulGround(EntityLivingBase entity) {
        IBlockState ground = entity.field_70170_p.func_180495_p(new BlockPos(entity.field_70165_t, entity.func_174813_aQ().field_72338_b - 0.2, entity.field_70161_v));
        return ground.func_177230_c() == Blocks.field_150425_aM || FFDNetherMaterials.path(ground, "soul_soil");
    }

    public static boolean ignoreSoulSand(Entity entity) {
        return entity instanceof EntityLivingBase && FFDNetherMaterials.soulSpeed((EntityLivingBase)entity) > 0;
    }

    @SubscribeEvent
    public static void living(LivingEvent.LivingUpdateEvent event) {
        boolean moving;
        EntityLivingBase entity = event.getEntityLiving();
        int level = FFDNetherMaterials.soulSpeed(entity);
        IAttributeInstance speed = entity.func_110148_a(SharedMonsterAttributes.field_111263_d);
        if (speed == null) {
            return;
        }
        AttributeModifier old = speed.func_111127_a(SOUL_SPEED_ID);
        boolean flying = entity.func_184613_cA() || entity instanceof EntityPlayer && ((EntityPlayer)entity).field_71075_bZ.field_75100_b;
        boolean ground = FFDNetherMaterials.soulGround(entity);
        boolean active = level > 0 && !entity.func_184218_aH() && !flying && (ground || old != null && !entity.field_70122_E);
        boolean bl = moving = entity.field_70159_w * entity.field_70159_w + entity.field_70179_y * entity.field_70179_y >= 1.0E-10;
        if (entity.field_70170_p.field_72995_K) {
            if (level > 0 && !flying && ground && entity.field_70122_E && moving && entity.field_70173_aa % 5 == 0) {
                FarmerFutureDelight.proxy.spawnSoulParticle(entity);
            }
            return;
        }
        double amount = 0.03 * (1.0 + (double)level * 0.35);
        if (!(old == null || active && old.func_111164_d() == amount)) {
            speed.func_111124_b(old);
        }
        if (active && speed.func_111127_a(SOUL_SPEED_ID) == null) {
            speed.func_111121_a(new AttributeModifier(SOUL_SPEED_ID, "Soul speed", amount, 0).func_111168_a(false));
        }
        if (!(active && entity.field_70122_E && ground)) {
            return;
        }
        if (entity.func_70681_au().nextFloat() < 0.04f) {
            entity.func_184582_a(EntityEquipmentSlot.FEET).func_77972_a(1, entity);
        }
        if (moving && entity.field_70173_aa % 5 == 0 && entity.func_70681_au().nextFloat() < 0.35f) {
            entity.func_184185_a(FFDSounds.SOUL_ESCAPE, 0.6f, 0.6f + entity.func_70681_au().nextFloat() * 0.4f);
        }
    }
}

