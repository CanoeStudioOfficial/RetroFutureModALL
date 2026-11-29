package com.canoestudio.retrofuturetrailsandtales;

import net.minecraft.block.Block;
import net.minecraft.block.BlockHorizontal;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import com.canoestudio.retrofuturecore.api.WorkstationRecipes;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class TrailsAdvancementEvents {
    private TrailsAdvancementEvents() {
    }

    public static void onWorkstationCrafted(EntityPlayerMP player,
                                            WorkstationRecipes.Recipe recipe,
                                            ItemStack output) {
        if (recipe.getType() == WorkstationRecipes.Type.SMITHING) {
            TrailsAdvancements.SMITHING_RECIPE_CRAFTED.trigger(player,
                    recipe.getId().toString());
        }
    }

    @SubscribeEvent
    public static void onCrafted(PlayerEvent.ItemCraftedEvent event) {
        if (!(event.player instanceof EntityPlayerMP)
                || !(event.craftMatrix instanceof InventoryCrafting)
                || !event.crafting.isEmpty()
                && event.crafting.getItem() != TrailsItems.DECORATED_POT) {
            return;
        }
        EntityPlayerMP player = (EntityPlayerMP) event.player;
        if (!TrailsAdvancements.CRAFT_SHERD_POT.hasListeners(player)) {
            return;
        }
        InventoryCrafting grid = (InventoryCrafting) event.craftMatrix;
        int sherds = 0;
        for (int slot = 0; slot < grid.getSizeInventory(); slot++) {
            ItemStack stack = grid.getStackInSlot(slot);
            if (!stack.isEmpty()
                    && !TrailsItems.isPotterySherd(stack.getItem())) {
                return;
            }
            if (!stack.isEmpty()) {
                sherds++;
            }
        }
        IRecipe recipe = CraftingManager.findMatchingRecipe(
                grid, player.world);
        if (sherds == 4 && recipe != null
                && new net.minecraft.util.ResourceLocation(
                Tags.MOD_ID, "decorated_pot")
                .equals(recipe.getRegistryName())) {
            TrailsAdvancements.CRAFT_SHERD_POT.trigger(player);
        }
    }

    @SubscribeEvent
    public static void onInteract(PlayerInteractEvent.RightClickBlock event) {
        if (event.getWorld().isRemote
                || !(event.getEntityPlayer() instanceof EntityPlayerMP)) {
            return;
        }
        EntityPlayerMP player = (EntityPlayerMP) event.getEntityPlayer();
        if (!TrailsAdvancements.READ_CHISELED_BOOKSHELF
                .hasListeners(player)) {
            return;
        }
        Block block = event.getWorld()
                .getBlockState(event.getPos()).getBlock();
        if (block == TrailsBlocks.CHISELED_BOOKSHELF) {
            TrailsAdvancements.READ_CHISELED_BOOKSHELF.trigger(
                    player, "chiseled_bookshelf");
        } else if (isComparatorLike(block)) {
            net.minecraft.block.state.IBlockState state =
                    event.getWorld().getBlockState(event.getPos());
            if (state.getPropertyKeys().contains(
                    BlockHorizontal.FACING)
                    && event.getWorld().getBlockState(
                    event.getPos().offset(state.getValue(
                            BlockHorizontal.FACING))).getBlock()
                    == TrailsBlocks.CHISELED_BOOKSHELF) {
                TrailsAdvancements.READ_CHISELED_BOOKSHELF.trigger(
                        player, "comparator");
            }
        }
    }

    private static boolean isComparatorLike(Block block) {
        if (block.getRegistryName() == null) {
            return false;
        }
        String path = block.getRegistryName().getPath();
        return path.contains("repeater") || path.contains("comparator")
                || path.contains("redstone_torch");
    }
}
