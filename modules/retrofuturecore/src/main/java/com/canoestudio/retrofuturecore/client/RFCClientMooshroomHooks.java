package com.canoestudio.retrofuturecore.client;

import net.minecraft.entity.passive.EntityMooshroom;
import net.minecraft.block.BlockBush;
import net.minecraft.init.Blocks;
import net.minecraft.util.ResourceLocation;
import com.canoestudio.retrofuturecore.common.entity.RFCMooshroomData;

public final class RFCClientMooshroomHooks {
    private static final ResourceLocation BROWN_TEXTURE = new ResourceLocation(
            "retrofuturecore", "textures/entity/cow/mooshroom_brown.png");
    private static final ResourceLocation BROWN_BABY_TEXTURE = new ResourceLocation(
            "retrofuturecore", "textures/entity/cow/mooshroom_brown_baby.png");

    private RFCClientMooshroomHooks() {
    }

    public static BlockBush getMushroom(BlockBush original, EntityMooshroom entity) {
        return RFCMooshroomData.isBrown(entity) ? Blocks.BROWN_MUSHROOM : original;
    }

    public static ResourceLocation getTexture(EntityMooshroom entity,
                                              ResourceLocation original) {
        if (!RFCMooshroomData.isBrown(entity)) {
            return original;
        }
        return entity.isChild() ? BROWN_BABY_TEXTURE : BROWN_TEXTURE;
    }
}
