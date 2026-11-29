/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.boss.EntityWither
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.tileentity.TileEntityFlowerPot
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraftforge.event.ForgeEventFactory
 *  net.minecraftforge.event.entity.living.LivingDropsEvent
 *  net.minecraftforge.event.entity.player.PlayerInteractEvent$RightClickBlock
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.Event$Result
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package xy177.farmersfuturedelight.common;

import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityFlowerPot;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDFlowerEvents {
    private FFDFlowerEvents() {
    }

    @SubscribeEvent(priority=EventPriority.LOWEST, receiveCanceled=true)
    public static void onWitherKill(LivingDropsEvent event) {
        EntityLivingBase victim = event.getEntityLiving();
        World world = victim.field_70170_p;
        if (world.field_72995_K || !FFDItems.isBlockRegistered((Block)FFDBlocks.WITHER_ROSE) || !(event.getSource().func_76346_g() instanceof EntityWither)) {
            return;
        }
        BlockPos pos = victim.func_180425_c();
        if (ForgeEventFactory.getMobGriefingEvent((World)world, (Entity)event.getSource().func_76346_g()) && world.func_175623_d(pos) && FFDBlocks.WITHER_ROSE.func_180671_f(world, pos, FFDBlocks.WITHER_ROSE.func_176223_P()) && world.func_180501_a(pos, FFDBlocks.WITHER_ROSE.func_176223_P(), 3)) {
            return;
        }
        world.func_72838_d((Entity)new EntityItem(world, victim.field_70165_t, victim.field_70163_u, victim.field_70161_v, new ItemStack(FFDItems.WITHER_ROSE)));
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onExternalFlowerPotted(PlayerInteractEvent.RightClickBlock event) {
        EnumFacing face;
        if (event.getItemStack().func_190926_b() || event.getUseBlock() == Event.Result.DENY || event.getUseItem() == Event.Result.DENY || event.getWorld().func_180495_p(event.getPos()).func_177230_c() != Blocks.field_150457_bL) {
            return;
        }
        TileEntity tile = event.getWorld().func_175625_s(event.getPos());
        EnumFacing enumFacing = face = event.getFace() == null ? EnumFacing.UP : event.getFace();
        if (!(tile instanceof TileEntityFlowerPot && ((TileEntityFlowerPot)tile).func_184403_b().func_190926_b() && event.getEntityPlayer().func_175151_a(event.getPos(), face, event.getItemStack()))) {
            return;
        }
        Item[] flowers = new Item[]{FFDItems.CORNFLOWER, FFDItems.LILY_OF_THE_VALLEY, FFDItems.WITHER_ROSE, FFDItems.GOLDEN_DANDELION};
        Block[] pots = new Block[]{FFDBlocks.POTTED_CORNFLOWER, FFDBlocks.POTTED_LILY_OF_THE_VALLEY, FFDBlocks.POTTED_WITHER_ROSE, FFDBlocks.POTTED_GOLDEN_DANDELION};
        for (int index = 0; index < flowers.length; ++index) {
            Item local = flowers[index];
            ItemStack effective = FFDItems.effectiveStack(local);
            if (!FFDItems.isBlockRegistered(pots[index]) || event.getItemStack().func_77973_b() == local || effective.func_190926_b() || !ItemStack.func_179545_c((ItemStack)effective, (ItemStack)event.getItemStack())) continue;
            if (!event.getWorld().field_72995_K) {
                local.func_180614_a(event.getEntityPlayer(), event.getWorld(), event.getPos(), event.getHand(), face, 0.5f, 0.5f, 0.5f);
            }
            event.setCanceled(true);
            event.setCancellationResult(EnumActionResult.SUCCESS);
            return;
        }
    }
}

