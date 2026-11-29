/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  javax.vecmath.Matrix4f
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.client.renderer.block.model.BakedQuad
 *  net.minecraft.client.renderer.block.model.IBakedModel
 *  net.minecraft.client.renderer.block.model.ItemCameraTransforms
 *  net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType
 *  net.minecraft.client.renderer.block.model.ItemOverrideList
 *  net.minecraft.client.renderer.texture.TextureAtlasSprite
 *  net.minecraft.util.EnumFacing
 *  org.apache.commons.lang3.tuple.Pair
 */
package xy177.farmersfuturedelight.client.model;

import java.util.List;
import javax.annotation.Nullable;
import javax.vecmath.Matrix4f;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.EnumFacing;
import org.apache.commons.lang3.tuple.Pair;

public final class SpyglassBakedModel
implements IBakedModel {
    private final IBakedModel flatModel;
    private final IBakedModel handModel;

    public SpyglassBakedModel(IBakedModel flatModel, IBakedModel handModel) {
        this.flatModel = flatModel;
        this.handModel = handModel;
    }

    public List<BakedQuad> func_188616_a(@Nullable IBlockState state, @Nullable EnumFacing side, long rand) {
        return this.flatModel.func_188616_a(state, side, rand);
    }

    public boolean func_177555_b() {
        return this.flatModel.func_177555_b();
    }

    public boolean func_177556_c() {
        return this.flatModel.func_177556_c();
    }

    public boolean func_188618_c() {
        return this.flatModel.func_188618_c();
    }

    public TextureAtlasSprite func_177554_e() {
        return this.flatModel.func_177554_e();
    }

    public ItemCameraTransforms func_177552_f() {
        return this.flatModel.func_177552_f();
    }

    public ItemOverrideList func_188617_f() {
        return this.flatModel.func_188617_f();
    }

    public Pair<? extends IBakedModel, Matrix4f> handlePerspective(ItemCameraTransforms.TransformType cameraTransformType) {
        switch (cameraTransformType) {
            case GUI: 
            case GROUND: 
            case FIXED: {
                return this.flatModel.handlePerspective(cameraTransformType);
            }
        }
        return this.handModel.handlePerspective(cameraTransformType);
    }
}

