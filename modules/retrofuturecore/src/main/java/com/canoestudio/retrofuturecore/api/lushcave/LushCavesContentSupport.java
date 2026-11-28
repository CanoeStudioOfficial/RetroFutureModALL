package com.canoestudio.retrofuturecore.api.lushcave;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public final class LushCavesContentSupport {
    public static final String MODID = "retrofuturelushcave";

    private LushCavesContentSupport() {
    }

    public static boolean available() {
        return Loader.isModLoaded(MODID);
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

    public static ItemStack stack(String path) {
        Item item = item(path);
        return item == null ? ItemStack.EMPTY : new ItemStack(item);
    }

    public static boolean isBlock(Block block, String path) {
        return block != null && id(path).equals(block.getRegistryName());
    }
}
