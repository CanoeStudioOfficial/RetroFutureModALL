package com.canoestudio.retrofutureupdateaquatic.trident.client;

import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.ItemTransformVec3f;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraftforge.fml.common.Loader;
import org.apache.commons.lang3.tuple.Pair;

import javax.vecmath.Matrix4f;
import org.lwjgl.util.vector.Vector3f;

final class TridentHmi {

    static final boolean LOADED = Loader.isModLoaded("itemmyholdreforged");
    static boolean ownRender;

    private static final ItemTransformVec3f RIGHT = transform(0.0F, -70.0F, 25.0F, -4.0F, 14.0F, 0.0F, 0.55F);
    private static final ItemTransformVec3f LEFT = transform(0.0F, 90.0F, -25.0F, 7.0F, 14.0F, 0.0F, 0.55F);

    private TridentHmi() {
    }

    private static ItemTransformVec3f transform(float rx, float ry, float rz, float tx, float ty, float tz, float scale) {
        return new ItemTransformVec3f(new Vector3f(rx, ry, rz), new Vector3f(tx / 16.0F, ty / 16.0F, tz / 16.0F), new Vector3f(scale, scale, scale));
    }

    static Pair<? extends IBakedModel, Matrix4f> handlePerspective(IBakedModel held, ItemCameraTransforms.TransformType type) {
        if (!LOADED || ownRender) {
            return null;
        }
        if (type == ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND) {
            return Pair.of(held, TRSRTransformation.from(RIGHT).getMatrix());
        }
        if (type == ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND) {
            return Pair.of(held, TRSRTransformation.from(LEFT).getMatrix());
        }
        return null;
    }
}
