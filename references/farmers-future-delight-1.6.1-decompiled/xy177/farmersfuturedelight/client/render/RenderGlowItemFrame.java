/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.BlockRendererDispatcher
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.OpenGlHelper
 *  net.minecraft.client.renderer.RenderHelper
 *  net.minecraft.client.renderer.RenderItem
 *  net.minecraft.client.renderer.block.model.IBakedModel
 *  net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType
 *  net.minecraft.client.renderer.block.model.ModelManager
 *  net.minecraft.client.renderer.block.model.ModelResourceLocation
 *  net.minecraft.client.renderer.entity.Render
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.client.renderer.texture.TextureMap
 *  net.minecraft.entity.Entity
 *  net.minecraft.item.ItemMap
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.storage.MapData
 */
package xy177.farmersfuturedelight.client.render;

import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.ModelManager;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemMap;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.storage.MapData;
import xy177.farmersfuturedelight.common.entity.EntityGlowItemFrame;

public class RenderGlowItemFrame
extends Render<EntityGlowItemFrame> {
    private static final ResourceLocation MAP_BACKGROUND_TEXTURES = new ResourceLocation("textures/map/map_background.png");
    private final Minecraft minecraft = Minecraft.func_71410_x();
    private final ModelResourceLocation frameModel = new ModelResourceLocation("farmers_future_delight:glow_item_frame", "normal");
    private final ModelResourceLocation mapModel = new ModelResourceLocation("farmers_future_delight:glow_item_frame_map", "map");
    private final RenderItem itemRenderer = this.minecraft.func_175599_af();

    public RenderGlowItemFrame(RenderManager manager) {
        super(manager);
    }

    public void doRender(EntityGlowItemFrame entity, double x, double y, double z, float entityYaw, float partialTicks) {
        GlStateManager.func_179123_a();
        int packed = entity.func_70070_b();
        OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)240.0f, (float)240.0f);
        this.renderFrame(entity, x, y, z);
        OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)(packed % 65536), (float)(packed / 65536));
        GlStateManager.func_179099_b();
    }

    private void renderFrame(EntityGlowItemFrame entity, double x, double y, double z) {
        GlStateManager.func_179094_E();
        BlockPos hanging = entity.func_174857_n();
        double dx = (double)hanging.func_177958_n() - entity.field_70165_t + x;
        double dy = (double)hanging.func_177956_o() - entity.field_70163_u + y;
        double dz = (double)hanging.func_177952_p() - entity.field_70161_v + z;
        GlStateManager.func_179137_b((double)(dx + 0.5), (double)(dy + 0.5), (double)(dz + 0.5));
        GlStateManager.func_179114_b((float)(180.0f - entity.field_70177_z), (float)0.0f, (float)1.0f, (float)0.0f);
        this.field_76990_c.field_78724_e.func_110577_a(TextureMap.field_110575_b);
        BlockRendererDispatcher dispatcher = this.minecraft.func_175602_ab();
        ModelManager models = dispatcher.func_175023_a().func_178126_b();
        IBakedModel model = models.func_174953_a(entity.func_82335_i().func_77973_b() instanceof ItemMap ? this.mapModel : this.frameModel);
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)-0.5f, (float)-0.5f, (float)-0.5f);
        if (this.field_188301_f) {
            GlStateManager.func_179142_g();
            GlStateManager.func_187431_e((int)this.func_188298_c((Entity)entity));
        }
        dispatcher.func_175019_b().func_178262_a(model, 1.0f, 1.0f, 1.0f, 1.0f);
        if (this.field_188301_f) {
            GlStateManager.func_187417_n();
            GlStateManager.func_179119_h();
        }
        GlStateManager.func_179121_F();
        GlStateManager.func_179109_b((float)0.0f, (float)0.0f, (float)0.4375f);
        this.renderItem(entity);
        GlStateManager.func_179121_F();
    }

    private void renderItem(EntityGlowItemFrame frame) {
        ItemStack stack = frame.func_82335_i();
        if (stack.func_190926_b()) {
            return;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179140_f();
        boolean map = stack.func_77973_b() instanceof ItemMap;
        int rotation = map ? frame.func_82333_j() % 4 * 2 : frame.func_82333_j();
        GlStateManager.func_179114_b((float)((float)rotation * 360.0f / 8.0f), (float)0.0f, (float)0.0f, (float)1.0f);
        if (map) {
            this.field_76990_c.field_78724_e.func_110577_a(MAP_BACKGROUND_TEXTURES);
            GlStateManager.func_179114_b((float)180.0f, (float)0.0f, (float)0.0f, (float)1.0f);
            GlStateManager.func_179152_a((float)0.0078125f, (float)0.0078125f, (float)0.0078125f);
            GlStateManager.func_179109_b((float)-64.0f, (float)-64.0f, (float)0.0f);
            MapData mapData = ((ItemMap)stack.func_77973_b()).func_77873_a(stack, frame.field_70170_p);
            GlStateManager.func_179109_b((float)0.0f, (float)0.0f, (float)-1.0f);
            if (mapData != null) {
                this.minecraft.field_71460_t.func_147701_i().func_148250_a(mapData, true);
            }
        } else {
            GlStateManager.func_179152_a((float)0.5f, (float)0.5f, (float)0.5f);
            GlStateManager.func_179123_a();
            RenderHelper.func_74519_b();
            this.itemRenderer.func_181564_a(stack, ItemCameraTransforms.TransformType.FIXED);
            RenderHelper.func_74518_a();
            GlStateManager.func_179099_b();
        }
        GlStateManager.func_179145_e();
        GlStateManager.func_179121_F();
    }

    @Nullable
    protected ResourceLocation getEntityTexture(EntityGlowItemFrame entity) {
        return null;
    }
}

