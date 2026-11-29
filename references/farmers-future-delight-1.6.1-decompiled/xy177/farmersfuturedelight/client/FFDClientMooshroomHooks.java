/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.BlockBush
 *  net.minecraft.entity.passive.EntityMooshroom
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.ResourceLocation
 */
package xy177.farmersfuturedelight.client;

import net.minecraft.block.BlockBush;
import net.minecraft.entity.passive.EntityMooshroom;
import net.minecraft.init.Blocks;
import net.minecraft.util.ResourceLocation;
import xy177.farmersfuturedelight.common.entity.FFDMooshroomData;

public final class FFDClientMooshroomHooks {
    private static final ResourceLocation BROWN_TEXTURE = new ResourceLocation("farmers_future_delight", "textures/entity/cow/mooshroom_brown.png");
    private static final ResourceLocation BROWN_BABY_TEXTURE = new ResourceLocation("farmers_future_delight", "textures/entity/cow/mooshroom_brown_baby.png");

    private FFDClientMooshroomHooks() {
    }

    public static BlockBush getMushroom(BlockBush original, EntityMooshroom entity) {
        return FFDMooshroomData.isBrown(entity) ? Blocks.field_150338_P : original;
    }

    public static ResourceLocation getTexture(EntityMooshroom entity, ResourceLocation original) {
        if (!FFDMooshroomData.isBrown(entity)) {
            return original;
        }
        return entity.func_70631_g_() ? BROWN_BABY_TEXTURE : BROWN_TEXTURE;
    }
}

