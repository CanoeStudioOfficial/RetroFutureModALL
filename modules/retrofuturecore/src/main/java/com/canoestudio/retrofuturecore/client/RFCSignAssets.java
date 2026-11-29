package com.canoestudio.retrofuturecore.client;

import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.common.block.IBlockWoodSign;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;

public final class RFCSignAssets {
    private static final String TRAILS_MODID = "retrofuturetrailsandtales";

    private RFCSignAssets() {
    }

    public static String woodName(Block block) {
        if (block instanceof IBlockWoodSign) {
            return ((IBlockWoodSign) block).getWoodName();
        }
        ResourceLocation id = block.getRegistryName();
        if (id == null) {
            return "oak";
        }
        String path = id.getPath();
        if ("standing_sign".equals(path) || "wall_sign".equals(path)) {
            return "oak";
        }
        if (path.endsWith("_wall_sign")) {
            return path.substring(0, path.length() - "_wall_sign".length());
        }
        if (path.endsWith("_sign")) {
            return path.substring(0, path.length() - "_sign".length());
        }
        return "oak";
    }

    public static ResourceLocation guiTexture(Block block, boolean hanging) {
        String wood = woodName(block);
        String namespace = namespace(block, wood, hanging);
        return new ResourceLocation(namespace, "textures/gui/"
                + (hanging ? "hanging_signs/" : "signs/") + wood + ".png");
    }

    public static ResourceLocation entityTexture(Block block) {
        String wood = woodName(block);
        return new ResourceLocation(namespace(block, wood, false),
                "textures/entity/signs/" + wood + ".png");
    }

    private static String namespace(Block block, String wood, boolean hanging) {
        ResourceLocation id = block.getRegistryName();
        if (id != null && !"minecraft".equals(id.getNamespace())) {
            return id.getNamespace();
        }
        if (hanging || "cherry".equals(wood) || "bamboo".equals(wood)) {
            return TRAILS_MODID;
        }
        return RetrofutureCore.MODID;
    }
}
