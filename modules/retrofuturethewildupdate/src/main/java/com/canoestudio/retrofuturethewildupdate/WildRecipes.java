package com.canoestudio.retrofuturethewildupdate;

import java.util.Collections;

import com.canoestudio.retrofuturecore.api.WorkstationRecipes;
import com.canoestudio.retrofuturethewildupdate.common.entity.EntityFutureBoat;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.oredict.ShapedOreRecipe;
import net.minecraftforge.oredict.ShapelessOreRecipe;

public final class WildRecipes {
    private WildRecipes() {
    }

    public static void register() {
        ResourceLocation wood = id("mangrove_wood");
        ItemStack planks = stack(WildBlocks.MANGROVE_PLANKS);
        add(new ShapelessOreRecipe(null, planks.copy(),
                WildBlocks.MANGROVE_LOG).setRegistryName(
                        id("mangrove_planks_from_log")));
        add(new ShapelessOreRecipe(null, planks.copy(),
                WildBlocks.MANGROVE_WOOD).setRegistryName(
                        id("mangrove_planks_from_wood")));
        add(new ShapelessOreRecipe(null, planks.copy(),
                WildBlocks.STRIPPED_MANGROVE_LOG).setRegistryName(
                        id("mangrove_planks_from_stripped_log")));
        add(new ShapelessOreRecipe(null, planks.copy(),
                WildBlocks.STRIPPED_MANGROVE_WOOD).setRegistryName(
                        id("mangrove_planks_from_stripped_wood")));
        addShaped(new ItemStack(WildBlocks.MANGROVE_STAIRS, 4),
                wood, "P  ", "PP ", "PPP", 'P', planks);
        addShaped(new ItemStack(WildBlocks.MANGROVE_SLAB, 6),
                wood, "PPP", 'P', planks);
        addShaped(new ItemStack(WildBlocks.MANGROVE_FENCE, 3),
                wood, "PSP", "PSP", 'P', planks, 'S', Items.STICK);
        addShaped(new ItemStack(WildBlocks.MANGROVE_FENCE_GATE),
                wood, "SPS", "SPS", 'P', planks, 'S', Items.STICK);
        addShaped(new ItemStack(WildBlocks.MANGROVE_DOOR, 3),
                wood, "PP", "PP", "PP", 'P', planks);
        addShaped(new ItemStack(WildBlocks.MANGROVE_TRAPDOOR, 2),
                wood, "PPP", "PPP", 'P', planks);
        add(new ShapelessOreRecipe(null,
                new ItemStack(WildBlocks.MANGROVE_BUTTON), planks)
                .setRegistryName(id("mangrove_button")));
        addShaped(new ItemStack(WildBlocks.MANGROVE_PRESSURE_PLATE),
                wood, "PP", 'P', planks);
        addShaped(new ItemStack(Item.getItemFromBlock(WildBlocks.MANGROVE_SIGN), 3),
                wood, "PPP", "PPP", " S ", 'P', planks,
                'S', Items.STICK);

        add(new ShapelessOreRecipe(null,
                new ItemStack(WildBlocks.MUDDY_MANGROVE_ROOTS),
                WildBlocks.MANGROVE_ROOTS, WildBlocks.MUD)
                .setRegistryName(id("muddy_mangrove_roots")));
        add(new ShapelessOreRecipe(null,
                new ItemStack(WildBlocks.PACKED_MUD),
                WildBlocks.MUD, Items.WHEAT)
                .setRegistryName(id("packed_mud")));
        addShaped(new ItemStack(WildBlocks.MUD_BRICKS, 4),
                id("mud_bricks"), "PP", "PP", 'P',
                new ItemStack(WildBlocks.PACKED_MUD));
        addShaped(new ItemStack(WildBlocks.MUD_BRICK_STAIRS, 4),
                id("mud_bricks"), "B  ", "BB ", "BBB", 'B',
                new ItemStack(WildBlocks.MUD_BRICKS));
        addShaped(new ItemStack(WildBlocks.MUD_BRICK_SLAB, 6),
                id("mud_bricks"), "BBB", 'B',
                new ItemStack(WildBlocks.MUD_BRICKS));
        addShaped(new ItemStack(WildBlocks.MUD_BRICK_WALL, 6),
                id("mud_bricks"), "BBB", "BBB", 'B',
                new ItemStack(WildBlocks.MUD_BRICKS));

        registerMudStonecutting();
        registerBoats();
    }

    private static void registerMudStonecutting() {
        Ingredient input = Ingredient.fromStacks(
                new ItemStack(WildBlocks.MUD_BRICKS));
        WorkstationRecipes.register(WorkstationRecipes.Type.STONECUTTING,
                id("mud_brick_slab_from_mud_bricks_stonecutting"),
                Collections.singletonList(input),
                new ItemStack(WildBlocks.MUD_BRICK_SLAB, 2), 1, 0.0F);
        WorkstationRecipes.register(WorkstationRecipes.Type.STONECUTTING,
                id("mud_brick_stairs_from_mud_bricks_stonecutting"),
                Collections.singletonList(input),
                new ItemStack(WildBlocks.MUD_BRICK_STAIRS), 1, 0.0F);
        WorkstationRecipes.register(WorkstationRecipes.Type.STONECUTTING,
                id("mud_brick_wall_from_mud_bricks_stonecutting"),
                Collections.singletonList(input),
                new ItemStack(WildBlocks.MUD_BRICK_WALL), 1, 0.0F);
    }

    private static void registerBoats() {
        for (EntityFutureBoat.Wood boatWood : EntityFutureBoat.Wood.values()) {
            Item boat = boatWood.item(false);
            if (boatWood == EntityFutureBoat.Wood.MANGROVE) {
                addShaped(new ItemStack(boat), id("mangrove_boat"),
                        "P P", "PPP", 'P',
                        new ItemStack(WildBlocks.MANGROVE_PLANKS));
            }
            Item chestBoat = boatWood.item(true);
            if (boat != null && chestBoat != null) {
                add(new ShapelessOreRecipe(null, new ItemStack(chestBoat),
                        boat, Blocks.CHEST).setRegistryName(
                                id(boatWood.path(true))));
            }
        }
    }

    private static void addShaped(ItemStack result, ResourceLocation group,
                                  Object... recipe) {
        add(new ShapedOreRecipe(group, result, recipe)
                .setRegistryName(result.getItem().getRegistryName()));
    }

    private static ItemStack stack(Item item) {
        return new ItemStack(item);
    }

    private static ItemStack stack(net.minecraft.block.Block block) {
        return new ItemStack(block);
    }

    private static void add(IRecipe recipe) {
        ForgeRegistries.RECIPES.register(recipe);
    }

    private static ResourceLocation id(String path) {
        return new ResourceLocation(Tags.MOD_ID, path);
    }
}
