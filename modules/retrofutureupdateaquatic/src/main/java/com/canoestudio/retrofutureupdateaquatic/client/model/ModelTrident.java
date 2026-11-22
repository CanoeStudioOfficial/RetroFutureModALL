package com.canoestudio.retrofutureupdateaquatic.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;

public class ModelTrident extends ModelBase {

    private final ModelRenderer root;

    public ModelTrident() {
        this.textureWidth = 32;
        this.textureHeight = 32;
        this.root = new ModelRenderer(this, 0, 6);
        this.root.addBox(-0.5F, 2.0F, -0.5F, 1, 25, 1);

        ModelRenderer middle = new ModelRenderer(this, 4, 0);
        middle.addBox(-1.5F, 0.0F, -0.5F, 3, 2, 1);
        this.root.addChild(middle);

        ModelRenderer left = new ModelRenderer(this, 4, 3);
        left.addBox(-2.5F, -3.0F, -0.5F, 1, 4, 1);
        this.root.addChild(left);

        ModelRenderer right = new ModelRenderer(this, 4, 3);
        right.mirror = true;
        right.addBox(1.5F, -3.0F, -0.5F, 1, 4, 1);
        this.root.addChild(right);

        ModelRenderer middleSpike = new ModelRenderer(this, 0, 0);
        middleSpike.addBox(-0.5F, -4.0F, -0.5F, 1, 4, 1);
        this.root.addChild(middleSpike);
    }

    public void render() {
        this.root.render(0.0625F);
    }
}
