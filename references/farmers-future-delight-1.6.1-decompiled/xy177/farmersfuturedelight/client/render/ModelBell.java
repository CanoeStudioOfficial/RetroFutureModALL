/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.MathHelper
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.MathHelper;

public class ModelBell
extends ModelBase {
    private final ModelRenderer body;
    private final ModelRenderer base;

    public ModelBell() {
        this.field_78090_t = 32;
        this.field_78089_u = 32;
        this.body = new ModelRenderer((ModelBase)this, 0, 0);
        this.body.func_78789_a(-3.0f, -6.0f, -3.0f, 6, 7, 6);
        this.body.func_78793_a(8.0f, 12.0f, 8.0f);
        this.base = new ModelRenderer((ModelBase)this, 0, 13);
        this.base.func_78789_a(4.0f, 4.0f, 4.0f, 8, 2, 8);
        this.base.func_78793_a(-8.0f, -12.0f, -8.0f);
        this.body.func_78792_a(this.base);
    }

    public void render(float ticks, EnumFacing direction, float scale) {
        this.body.field_78795_f = 0.0f;
        this.body.field_78808_h = 0.0f;
        if (direction != null) {
            float angle = MathHelper.func_76126_a((float)(ticks / (float)Math.PI)) / (4.0f + ticks / 3.0f);
            if (direction == EnumFacing.NORTH) {
                this.body.field_78795_f = -angle;
            }
            if (direction == EnumFacing.SOUTH) {
                this.body.field_78795_f = angle;
            }
            if (direction == EnumFacing.EAST) {
                this.body.field_78808_h = -angle;
            }
            if (direction == EnumFacing.WEST) {
                this.body.field_78808_h = angle;
            }
        }
        this.body.func_78785_a(scale);
    }
}

