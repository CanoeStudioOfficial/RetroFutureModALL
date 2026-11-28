package com.canoestudio.retrofuturecore.api.village;

import com.canoestudio.retrofuturecore.common.block.BlockCaveVinesBase;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public final class VillageContentSupport {
    public static final String MODID = "retrofuturevillageandpillage";

    private VillageContentSupport() {
    }

    public static boolean available() {
        return net.minecraftforge.fml.common.Loader.isModLoaded(MODID);
    }

    public static Block block(String path) {
        return ForgeRegistries.BLOCKS.getValue(new ResourceLocation(MODID, path));
    }

    public static Item item(String path) {
        return ForgeRegistries.ITEMS.getValue(new ResourceLocation(MODID, path));
    }

    public static ItemStack stack(String path) {
        Item item = item(path);
        return item == null ? ItemStack.EMPTY : new ItemStack(item);
    }

    public static net.minecraftforge.fml.common.registry.EntityEntry entity(String path) {
        return ForgeRegistries.ENTITIES.getValue(new ResourceLocation(MODID, path));
    }

    public static boolean localCatEnabled() {
        return entity("cat") != null;
    }

    public static boolean isBlock(Block block, String path) {
        return block != null && new ResourceLocation(MODID, path).equals(
                block.getRegistryName());
    }

    public static boolean isSweetBerryBush(Block block) {
        return isBlock(block, "sweet_berry_bush");
    }

    public static boolean supportsBamboo(IBlockState state) {
        Block block = state.getBlock();
        com.canoestudio.retrofuturecore.common.worldgen.RFCLushCaveBlockProvider provider =
                com.canoestudio.retrofuturecore.common.worldgen.RFCLushCaveBlockProvider.get();
        return isBlock(block, "bamboo") || isBlock(block, "bamboo_sapling")
                || block == Blocks.DIRT || block == Blocks.GRASS
                || block == Blocks.MYCELIUM || block == Blocks.SAND
                || block == Blocks.GRAVEL || provider.isMossBlock(state)
                || provider.isRootedDirt(state);
    }

    public static boolean isLitCampfire(Block block,
            net.minecraft.block.state.IBlockState state) {
        if (!isBlock(block, "campfire") && !isBlock(block, "soul_campfire")) {
            return false;
        }
        for (net.minecraft.block.properties.IProperty property
                : state.getProperties().keySet()) {
            if ("lit".equals(property.getName())) {
                return Boolean.TRUE.equals(state.getValue(property));
            }
        }
        return false;
    }
}
