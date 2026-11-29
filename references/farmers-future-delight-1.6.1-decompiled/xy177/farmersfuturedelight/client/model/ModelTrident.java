/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelRenderer
 */
package xy177.farmersfuturedelight.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;

public class ModelTrident
extends ModelBase {
    private final ModelRenderer root;

    public ModelTrident() {
        this.field_78090_t = 32;
        this.field_78089_u = 32;
        this.root = new ModelRenderer((ModelBase)this, 0, 6);
        this.root.func_78790_a(-0.5f, 2.0f, -0.5f, 1, 25, 1, 0.0f);
        ModelRenderer middle = new ModelRenderer((ModelBase)this, 4, 0);
        middle.func_78789_a(-1.5f, 0.0f, -0.5f, 3, 2, 1);
        this.root.func_78792_a(middle);
        ModelRenderer left = new ModelRenderer((ModelBase)this, 4, 3);
        left.func_78789_a(-2.5f, -3.0f, -0.5f, 1, 4, 1);
        this.root.func_78792_a(left);
        ModelRenderer right = new ModelRenderer((ModelBase)this, 4, 3);
        right.field_78809_i = true;
        right.func_78789_a(1.5f, -3.0f, -0.5f, 1, 4, 1);
        this.root.func_78792_a(right);
        ModelRenderer middleSpike = new ModelRenderer((ModelBase)this, 0, 0);
        middleSpike.func_78789_a(-0.5f, -4.0f, -0.5f, 1, 4, 1);
        this.root.func_78792_a(middleSpike);
    }

    public void render() {
        this.root.func_78785_a(0.0625f);
    }
}

