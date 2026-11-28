package com.canoestudio.retrofuturecore.api.aquatic;

import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public final class AquaticContentBridge {
    public static final String MODID = "retrofutureupdateaquatic";

    private AquaticContentBridge() {
    }

    public static boolean available() {
        return net.minecraftforge.fml.common.Loader.isModLoaded(MODID);
    }

    public static ResourceLocation id(String path) {
        return new ResourceLocation(MODID, path);
    }

    public static Block block(String path) {
        return ForgeRegistries.BLOCKS.getValue(id(path));
    }

    public static Item item(String path) {
        return ForgeRegistries.ITEMS.getValue(id(path));
    }

    public static Potion potion(String path) {
        return ForgeRegistries.POTIONS.getValue(id(path));
    }

    public static Biome biome(String path) {
        return ForgeRegistries.BIOMES.getValue(id(path));
    }

    public static EntityEntry entity(String path) {
        return ForgeRegistries.ENTITIES.getValue(id(path));
    }

    public static boolean isItem(ItemStack stack, String path) {
        return !stack.isEmpty() && stack.getItem() == item(path);
    }

    public static boolean isEntity(Entity entity, String path) {
        if (entity == null) {
            return false;
        }
        EntityEntry entry = entity(path);
        return entry != null && entry.getEntityClass().isInstance(entity);
    }
}
