/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.IMultipassModel
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.item.EntityBoat
 *  net.minecraft.util.math.MathHelper
 */
package xy177.farmersfuturedelight.client.model;

import net.minecraft.client.model.IMultipassModel;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.util.math.MathHelper;

public final class ModelFutureBoat
extends ModelBase
implements IMultipassModel {
    private static final float HALF_PI = 1.5707964f;
    private final ModelRenderer[] hull;
    private final ModelRenderer[] paddles = new ModelRenderer[2];
    private final ModelRenderer waterPatch;

    public ModelFutureBoat(boolean raft, boolean chest) {
        this.field_78090_t = 128;
        this.field_78089_u = chest ? 128 : 64;
        this.hull = new ModelRenderer[(raft ? 1 : 5) + (chest ? 3 : 0)];
        if (raft) {
            this.hull[0] = this.box(0, 0, -14.0f, -11.0f, -4.0f, 28, 20, 4, 0.0f, -2.1f, 1.0f, 1.5707964f, 0.0f);
            this.hull[0].func_78789_a(-14.0f, -9.0f, -8.0f, 28, 16, 4);
            this.waterPatch = null;
        } else {
            this.hull[0] = this.box(0, 0, -14.0f, -9.0f, -3.0f, 28, 16, 3, 0.0f, 3.0f, 1.0f, 1.5707964f, 0.0f);
            this.hull[1] = this.box(0, 19, -13.0f, -7.0f, -1.0f, 18, 6, 2, -15.0f, 4.0f, 4.0f, 0.0f, 4.712389f);
            this.hull[2] = this.box(0, 27, -8.0f, -7.0f, -1.0f, 16, 6, 2, 15.0f, 4.0f, 0.0f, 0.0f, 1.5707964f);
            this.hull[3] = this.box(0, 35, -14.0f, -7.0f, -1.0f, 28, 6, 2, 0.0f, 4.0f, -9.0f, 0.0f, (float)Math.PI);
            this.hull[4] = this.box(0, 43, -14.0f, -7.0f, -1.0f, 28, 6, 2, 0.0f, 4.0f, 9.0f, 0.0f, 0.0f);
            this.waterPatch = this.box(0, 0, -14.0f, -9.0f, -3.0f, 28, 16, 3, 0.0f, -3.0f, 1.0f, 1.5707964f, 0.0f);
        }
        if (chest) {
            int first = raft ? 1 : 5;
            float base = raft ? -10.1f : -5.0f;
            this.hull[first] = this.box(0, 76, 0.0f, 0.0f, 0.0f, 12, 8, 12, -2.0f, base, -6.0f, 0.0f, -1.5707964f);
            this.hull[first + 1] = this.box(0, 59, 0.0f, 0.0f, 0.0f, 12, 4, 12, -2.0f, base - 4.0f, -6.0f, 0.0f, -1.5707964f);
            this.hull[first + 2] = this.box(0, 59, 0.0f, 0.0f, 0.0f, 2, 4, 1, -1.0f, base - 1.0f, -1.0f, 0.0f, -1.5707964f);
        }
        for (int paddle = 0; paddle < this.paddles.length; ++paddle) {
            boolean left = paddle == 0;
            this.paddles[paddle] = this.box(raft ? 40 : 62, raft ? (left ? 0 : 24) : paddle * 20, -1.0f, 0.0f, -5.0f, 2, 2, 18, raft ? 0.0f : 3.0f, raft ? -4.0f : -5.0f, left ? 9.0f : -9.0f, 0.0f, 0.0f);
            this.paddles[paddle].func_78789_a(left ? -1.001f : 0.001f, -3.0f, 8.0f, 1, 6, 7);
            this.paddles[paddle].field_78808_h = 0.19634955f;
        }
    }

    private ModelRenderer box(int textureX, int textureY, float x, float y, float z, int width, int height, int depth, float pivotX, float pivotY, float pivotZ, float rotationX, float rotationY) {
        ModelRenderer renderer = new ModelRenderer((ModelBase)this, textureX, textureY);
        renderer.func_78789_a(x, y, z, width, height, depth);
        renderer.func_78793_a(pivotX, pivotY, pivotZ);
        renderer.field_78795_f = rotationX;
        renderer.field_78796_g = rotationY;
        return renderer;
    }

    public void func_78088_a(Entity entity, float partialTicks, float limbAmount, float age, float yaw, float pitch, float scale) {
        GlStateManager.func_179114_b((float)90.0f, (float)0.0f, (float)1.0f, (float)0.0f);
        for (ModelRenderer part : this.hull) {
            part.func_78785_a(scale);
        }
        EntityBoat boat = (EntityBoat)entity;
        for (int index = 0; index < this.paddles.length; ++index) {
            float phase = boat.func_184448_a(index, partialTicks);
            ModelRenderer paddle = this.paddles[index];
            paddle.field_78795_f = (float)MathHelper.func_151238_b((double)-1.0471975511965976, (double)-0.2617993877991494, (double)((MathHelper.func_76126_a((float)(-phase)) + 1.0f) * 0.5f));
            float turn = (float)MathHelper.func_151238_b((double)-0.7853981633974483, (double)0.7853981633974483, (double)((MathHelper.func_76126_a((float)(-phase + 1.0f)) + 1.0f) * 0.5f));
            paddle.field_78796_g = index == 0 ? turn : (float)Math.PI - turn;
            paddle.func_78785_a(scale);
        }
    }

    public void func_187054_b(Entity entity, float partialTicks, float limbAmount, float age, float yaw, float pitch, float scale) {
        if (this.waterPatch == null) {
            return;
        }
        GlStateManager.func_179114_b((float)90.0f, (float)0.0f, (float)1.0f, (float)0.0f);
        GlStateManager.func_179135_a((boolean)false, (boolean)false, (boolean)false, (boolean)false);
        this.waterPatch.func_78785_a(scale);
        GlStateManager.func_179135_a((boolean)true, (boolean)true, (boolean)true, (boolean)true);
    }
}

