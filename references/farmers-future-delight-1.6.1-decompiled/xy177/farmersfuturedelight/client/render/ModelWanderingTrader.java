/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.client.model.ModelVillager
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelVillager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(value=Side.CLIENT)
public class ModelWanderingTrader
extends ModelVillager {
    public ModelWanderingTrader() {
        super(0.0f);
        this.field_78090_t = 64;
        this.field_78089_u = 64;
        ModelRenderer hat = new ModelRenderer((ModelBase)this, 32, 0);
        hat.func_78790_a(-4.0f, -10.0f, -4.0f, 8, 10, 8, 0.51f);
        this.field_78191_a.func_78792_a(hat);
        ModelRenderer rim = new ModelRenderer((ModelBase)this, 30, 47);
        rim.func_78789_a(-8.0f, -8.0f, -6.0f, 16, 16, 1);
        rim.field_78795_f = -1.5707964f;
        hat.func_78792_a(rim);
        this.field_78189_b = new ModelRenderer((ModelBase)this, 16, 20);
        this.field_78189_b.func_78789_a(-4.0f, 0.0f, -3.0f, 8, 12, 6);
        ModelRenderer jacket = new ModelRenderer((ModelBase)this, 0, 38);
        jacket.func_78790_a(-4.0f, 0.0f, -3.0f, 8, 20, 6, 0.5f);
        this.field_78189_b.func_78792_a(jacket);
    }
}

