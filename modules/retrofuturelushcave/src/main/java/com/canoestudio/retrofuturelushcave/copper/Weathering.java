package com.canoestudio.retrofuturelushcave.copper;

import com.canoestudio.retrofuturecore.copper.Oxidation;

import com.canoestudio.retrofuturelushcave.ModConfig;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.oredict.OreDictionary;

import javax.annotation.Nullable;
import java.util.Arrays;
import java.util.Random;

public final class Weathering {

    public static final float TRY_CHANCE = Oxidation.TRY_CHANCE;

    private Weathering() {
    }

    public static void chain(Block... stages) {
        Oxidation.chain(stages);
    }

    public static void waxed(Block plain, Block waxed) {
        Oxidation.waxed(plain, waxed);
    }

    @Nullable
    public static Block next(Block b) {
        return Oxidation.next(b);
    }

    @Nullable
    public static Block previous(Block b) {
        return Oxidation.previous(b);
    }

    @Nullable
    public static Block waxedOf(Block b) {
        return Oxidation.waxedOf(b);
    }

    @Nullable
    public static Block unwaxed(Block b) {
        return Oxidation.unwaxed(b);
    }

    public static Block first(Block b) {
        return Oxidation.first(b);
    }

    public static int stage(Block b) {
        return Oxidation.stage(b);
    }

    public static boolean isCopper(Block b) {
        return Oxidation.isCopper(b);
    }

    public static IBlockState copy(IBlockState from, Block to) {
        return Oxidation.copy(from, to);
    }

    public static void randomTick(World world, BlockPos pos, IBlockState state, Random rand) {
        if (ModConfig.copper.oxidation) {
            Oxidation.randomTick(world, pos, state, rand);
        }
    }

    public static float ageChance(World world, BlockPos pos, int age) {
        return Oxidation.ageChance(world, pos, age);
    }

    // ---------------------------------------------------------------------------------------------
    // Wax

    public static boolean isWax(ItemStack stack) {
        if (stack.isEmpty()) {
            return false;
        }
        ResourceLocation id = stack.getItem().getRegistryName();
        if (id != null && Arrays.asList(ModConfig.copper.waxItems).contains(id.toString())) {
            return true;
        }
        for (int ore : OreDictionary.getOreIDs(stack)) {
            if ("honeycomb".equals(OreDictionary.getOreName(ore))) {
                return true;
            }
        }
        return false;
    }

    public static void registerWaxOres() {
        for (String name : ModConfig.copper.waxItems) {
            Item item = ForgeRegistries.ITEMS.getValue(new ResourceLocation(name));
            if (item != null && item != net.minecraft.init.Items.AIR) {
                OreDictionary.registerOre("honeycomb", item);
            }
        }
    }
}
