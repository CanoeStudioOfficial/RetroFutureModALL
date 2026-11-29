/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.entity.AbstractClientPlayer
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.entity.RenderPlayer
 *  net.minecraft.client.renderer.entity.layers.LayerRenderer
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.util.ResourceLocation
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import xy177.farmersfuturedelight.common.FFDRiptide;

public class LayerRiptide
implements LayerRenderer<AbstractClientPlayer> {
    private static final ResourceLocation TEXTURE = new ResourceLocation("farmers_future_delight", "textures/entity/trident_riptide.png");
    private final RenderPlayer renderer;
    private final RiptideModel model = new RiptideModel();

    public LayerRiptide(RenderPlayer renderer) {
        this.renderer = renderer;
    }

    public void doRenderLayer(AbstractClientPlayer player, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        if (!FFDRiptide.isActive((EntityPlayer)player)) {
            return;
        }
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        this.renderer.func_110776_a(TEXTURE);
        for (int index = 0; index < 3; ++index) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179114_b((float)(ageInTicks * -(45.0f + (float)index * 5.0f)), (float)0.0f, (float)1.0f, (float)0.0f);
            float size = 0.75f * (float)index;
            GlStateManager.func_179152_a((float)size, (float)size, (float)size);
            GlStateManager.func_179109_b((float)0.0f, (float)(-0.2f + 0.6f * (float)index), (float)0.0f);
            this.model.render((Entity)player, scale);
            GlStateManager.func_179121_F();
        }
    }

    public boolean func_177142_b() {
        return false;
    }

    private static final class RiptideModel
    extends ModelBase {
        private final ModelRenderer box;

        private RiptideModel() {
            this.field_78090_t = 64;
            this.field_78089_u = 64;
            this.box = new ModelRenderer((ModelBase)this, 0, 0);
            this.box.func_78789_a(-8.0f, -16.0f, -8.0f, 16, 32, 16);
        }

        private void render(Entity entity, float scale) {
            this.box.func_78785_a(scale);
        }
    }
}

