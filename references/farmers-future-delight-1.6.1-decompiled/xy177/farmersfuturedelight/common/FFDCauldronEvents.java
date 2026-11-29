/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockCauldron
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.init.SoundEvents
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.stats.StatList
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.RayTraceResult$Type
 *  net.minecraftforge.event.entity.player.FillBucketEvent
 *  net.minecraftforge.event.entity.player.PlayerInteractEvent$RightClickBlock
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.Event$Result
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package xy177.farmersfuturedelight.common;

import net.minecraft.block.Block;
import net.minecraft.block.BlockCauldron;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.event.entity.player.FillBucketEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.block.BlockFutureCauldron;
import xy177.farmersfuturedelight.common.block.BlockPowderSnow;
import xy177.farmersfuturedelight.common.item.ItemLeatherHorseArmor;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDCauldronEvents {
    private FFDCauldronEvents() {
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onLeatherHorseArmorWash(PlayerInteractEvent.RightClickBlock event) {
        EnumFacing face;
        ItemStack stack = event.getItemStack();
        if (stack.func_77973_b() != FFDItems.LEATHER_HORSE_ARMOR || !ItemLeatherHorseArmor.hasColor(stack) || event.getUseBlock() == Event.Result.DENY || event.getUseItem() == Event.Result.DENY) {
            return;
        }
        IBlockState state = event.getWorld().func_180495_p(event.getPos());
        EntityPlayer player = event.getEntityPlayer();
        EnumFacing enumFacing = face = event.getFace() == null ? EnumFacing.UP : event.getFace();
        if (state.func_177230_c() != Blocks.field_150383_bp || (Integer)state.func_177229_b((IProperty)BlockCauldron.field_176591_a) == 0 || !event.getWorld().func_175660_a(player, event.getPos()) || !player.func_175151_a(event.getPos(), face, stack)) {
            return;
        }
        event.setCanceled(true);
        event.setCancellationResult(EnumActionResult.SUCCESS);
        if (!event.getWorld().field_72995_K) {
            ItemLeatherHorseArmor.removeColor(stack);
            Blocks.field_150383_bp.func_176590_a(event.getWorld(), event.getPos(), state, (Integer)state.func_177229_b((IProperty)BlockCauldron.field_176591_a) - 1);
            player.func_71029_a(StatList.field_188079_M);
            player.field_71071_by.func_70296_d();
            player.field_71070_bA.func_75142_b();
        }
    }

    @SubscribeEvent(priority=EventPriority.HIGHEST)
    public static void onCauldronBucketUse(PlayerInteractEvent.RightClickBlock event) {
        EnumFacing face;
        SoundEvent sound;
        IBlockState newState;
        if (!FFDConfig.modernCauldronFeatures) {
            return;
        }
        IBlockState oldState = event.getWorld().func_180495_p(event.getPos());
        if (oldState.func_177230_c() != Blocks.field_150383_bp && !(oldState.func_177230_c() instanceof BlockFutureCauldron)) {
            return;
        }
        Item item = event.getItemStack().func_77973_b();
        ItemStack powderSnowBucket = FFDItems.effectiveStack(FFDItems.POWDER_SNOW_BUCKET);
        if (item == Items.field_151131_as) {
            newState = Blocks.field_150383_bp.func_176223_P().func_177226_a((IProperty)BlockCauldron.field_176591_a, (Comparable)Integer.valueOf(3));
            sound = SoundEvents.field_187624_K;
        } else if (item == Items.field_151129_at) {
            newState = FFDBlocks.LAVA_CAULDRON.func_176223_P();
            sound = SoundEvents.field_187627_L;
        } else if (!powderSnowBucket.func_190926_b() && item == powderSnowBucket.func_77973_b()) {
            newState = FFDBlocks.POWDER_SNOW_CAULDRON.func_176223_P().func_177226_a((IProperty)BlockCauldron.field_176591_a, (Comparable)Integer.valueOf(3));
            sound = FFDSounds.BUCKET_EMPTY_POWDER_SNOW;
        } else {
            return;
        }
        EnumFacing enumFacing = face = event.getFace() == null ? EnumFacing.UP : event.getFace();
        if (!event.getEntityPlayer().func_175151_a(event.getPos(), face, event.getItemStack())) {
            event.setCanceled(true);
            event.setCancellationResult(EnumActionResult.FAIL);
            return;
        }
        event.setCanceled(true);
        event.setCancellationResult(EnumActionResult.SUCCESS);
        if (!event.getWorld().field_72995_K) {
            event.getWorld().func_180501_a(event.getPos(), newState, 3);
            FFDCauldronEvents.consumeFilledBucket(event.getEntityPlayer(), event.getHand());
            event.getEntityPlayer().func_71029_a(StatList.field_188077_K);
            event.getWorld().func_175666_e(event.getPos(), newState.func_177230_c());
            event.getWorld().func_184133_a(null, event.getPos(), sound, SoundCategory.BLOCKS, 1.0f, 1.0f);
        }
    }

    @SubscribeEvent
    public static void onPowderSnowPickup(FillBucketEvent event) {
        EnumFacing side;
        ItemStack powderSnowBucket = FFDItems.effectiveStack(FFDItems.POWDER_SNOW_BUCKET);
        Block powderSnow = FFDItems.effectiveBlock(FFDBlocks.POWDER_SNOW);
        if (powderSnowBucket.func_190926_b() || powderSnow == null || event.getEmptyBucket().func_77973_b() != Items.field_151133_ar || event.getTarget() == null || event.getTarget().field_72313_a != RayTraceResult.Type.BLOCK) {
            return;
        }
        BlockPos pos = event.getTarget().func_178782_a();
        if (event.getWorld().func_180495_p(pos).func_177230_c() != powderSnow) {
            return;
        }
        EntityPlayer player = event.getEntityPlayer();
        EnumFacing enumFacing = side = event.getTarget().field_178784_b == null ? EnumFacing.UP : event.getTarget().field_178784_b;
        if (!event.getWorld().func_175660_a(player, pos) || !player.func_175151_a(pos, side, event.getEmptyBucket())) {
            event.setCanceled(true);
            return;
        }
        if (!BlockPowderSnow.destroyPowderSnow(event.getWorld(), pos, powderSnow)) {
            return;
        }
        event.getWorld().func_184133_a(player, pos, FFDSounds.BUCKET_FILL_POWDER_SNOW, SoundCategory.BLOCKS, 1.0f, 1.0f);
        event.setFilledBucket(powderSnowBucket);
        event.setResult(Event.Result.ALLOW);
    }

    private static void consumeFilledBucket(EntityPlayer player, EnumHand hand) {
        if (player.field_71075_bZ.field_75098_d) {
            return;
        }
        ItemStack held = player.func_184586_b(hand);
        held.func_190918_g(1);
        ItemStack empty = new ItemStack(Items.field_151133_ar);
        if (held.func_190926_b()) {
            player.func_184611_a(hand, empty);
        } else if (!player.field_71071_by.func_70441_a(empty)) {
            player.func_71019_a(empty, false);
        }
    }
}

