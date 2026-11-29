/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
 *  net.minecraft.entity.Entity
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.MathHelper
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import xy177.farmersfuturedelight.common.tile.TileEntityConduit;

public class RenderConduit
extends TileEntitySpecialRenderer<TileEntityConduit> {
    private static final ResourceLocation BASE = RenderConduit.texture("base");
    private static final ResourceLocation CAGE = RenderConduit.texture("cage");
    private static final ResourceLocation WIND = RenderConduit.texture("wind");
    private static final ResourceLocation WIND_VERTICAL = RenderConduit.texture("wind_vertical");
    private static final ResourceLocation OPEN_EYE = RenderConduit.texture("open_eye");
    private static final ResourceLocation CLOSED_EYE = RenderConduit.texture("closed_eye");
    private final ShellModel shell = new ShellModel();
    private final CageModel cage = new CageModel();
    private final WindModel wind = new WindModel();
    private final EyeModel eye = new EyeModel();

    public void render(TileEntityConduit tile, double x, double y, double z, float partialTicks, int destroyStage, float alpha) {
        if (!tile.isActive()) {
            this.renderShell(tile, x, y, z, partialTicks);
        } else {
            this.renderActive(tile, x, y, z, partialTicks);
        }
        super.func_192841_a((TileEntity)tile, x, y, z, partialTicks, destroyStage, alpha);
    }

    public void renderItem(float partialTicks) {
        this.func_147499_a(BASE);
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)0.5f, (float)0.5f, (float)0.5f);
        this.shell.func_78088_a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
        GlStateManager.func_179121_F();
    }

    private void renderShell(TileEntityConduit tile, double x, double y, double z, float partialTicks) {
        this.func_147499_a(BASE);
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b((double)(x + 0.5), (double)(y + 0.5), (double)(z + 0.5));
        GlStateManager.func_179114_b((float)tile.getActiveRotation(0.0f), (float)0.0f, (float)1.0f, (float)0.0f);
        this.shell.func_78088_a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
        GlStateManager.func_179121_F();
    }

    private void renderActive(TileEntityConduit tile, double x, double y, double z, float partialTicks) {
        float time = (float)tile.getTickCount() + partialTicks;
        float rotation = tile.getActiveRotation(partialTicks) * 57.295776f;
        float bob = MathHelper.func_76126_a((float)(time * 0.1f)) / 2.0f + 0.5f;
        bob = bob * bob + bob;
        this.func_147499_a(CAGE);
        GlStateManager.func_179129_p();
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b((double)(x + 0.5), (double)(y + 0.3 + (double)bob * 0.2), (double)(z + 0.5));
        GlStateManager.func_179114_b((float)rotation, (float)0.5f, (float)1.0f, (float)0.5f);
        this.cage.func_78088_a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
        GlStateManager.func_179121_F();
        int frame = tile.getTickCount() / 3 % 22;
        this.wind.setFrame(frame);
        int direction = tile.getTickCount() / 66 % 3;
        this.func_147499_a(direction == 1 ? WIND_VERTICAL : WIND);
        this.renderWind(x, y, z, direction, false);
        this.renderWind(x, y, z, direction, true);
        this.func_147499_a(tile.isEyeOpen() ? OPEN_EYE : CLOSED_EYE);
        Entity view = Minecraft.func_71410_x().func_175606_aa();
        float yaw = view == null ? 0.0f : view.field_70177_z;
        float pitch = view == null ? 0.0f : view.field_70125_A;
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b((double)(x + 0.5), (double)(y + 0.3 + (double)bob * 0.2), (double)(z + 0.5));
        GlStateManager.func_179152_a((float)0.5f, (float)0.5f, (float)0.5f);
        GlStateManager.func_179114_b((float)(-yaw), (float)0.0f, (float)1.0f, (float)0.0f);
        GlStateManager.func_179114_b((float)pitch, (float)1.0f, (float)0.0f, (float)0.0f);
        GlStateManager.func_179114_b((float)180.0f, (float)0.0f, (float)0.0f, (float)1.0f);
        this.eye.func_78088_a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.083333336f);
        GlStateManager.func_179121_F();
        GlStateManager.func_179089_o();
    }

    private void renderWind(double x, double y, double z, int direction, boolean mirrored) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b((double)(x + 0.5), (double)(y + 0.5), (double)(z + 0.5));
        if (mirrored) {
            GlStateManager.func_179152_a((float)0.875f, (float)0.875f, (float)0.875f);
            GlStateManager.func_179114_b((float)180.0f, (float)1.0f, (float)0.0f, (float)0.0f);
            GlStateManager.func_179114_b((float)180.0f, (float)0.0f, (float)0.0f, (float)1.0f);
        }
        if (direction == 1) {
            GlStateManager.func_179114_b((float)90.0f, (float)1.0f, (float)0.0f, (float)0.0f);
        } else if (direction == 2) {
            GlStateManager.func_179114_b((float)90.0f, (float)0.0f, (float)0.0f, (float)1.0f);
        }
        this.wind.func_78088_a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
        GlStateManager.func_179121_F();
    }

    private static ResourceLocation texture(String name) {
        return new ResourceLocation("farmers_future_delight", "textures/entity/conduit/" + name + ".png");
    }

    private static final class WindModel
    extends ModelBase {
        private static final int FRAMES = 22;
        private final ModelRenderer[] cubes = new ModelRenderer[22];
        private int frame;

        private WindModel() {
            this.field_78090_t = 64;
            this.field_78089_u = 1024;
            for (int i = 0; i < this.cubes.length; ++i) {
                this.cubes[i] = new ModelRenderer((ModelBase)this, 0, 32 * i);
                this.cubes[i].func_78789_a(-8.0f, -8.0f, -8.0f, 16, 16, 16);
            }
        }

        private void setFrame(int frame) {
            this.frame = frame;
        }

        public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
            this.cubes[this.frame].func_78785_a(scale);
        }
    }

    private static final class EyeModel
    extends ModelBase {
        private final ModelRenderer plane;

        private EyeModel() {
            this.field_78090_t = 8;
            this.field_78089_u = 8;
            this.plane = new ModelRenderer((ModelBase)this, 0, 0);
            this.plane.func_78790_a(-4.0f, -4.0f, 0.0f, 8, 8, 0, 0.01f);
        }

        public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
            this.plane.func_78785_a(scale);
        }
    }

    private static final class ShellModel
    extends ModelBase {
        private final ModelRenderer cube;

        private ShellModel() {
            this.field_78090_t = 32;
            this.field_78089_u = 16;
            this.cube = new ModelRenderer((ModelBase)this, 0, 0);
            this.cube.func_78789_a(-3.0f, -3.0f, -3.0f, 6, 6, 6);
        }

        public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
            this.cube.func_78785_a(scale);
        }
    }

    private static final class CageModel
    extends ModelBase {
        private final ModelRenderer cube;

        private CageModel() {
            this.field_78090_t = 32;
            this.field_78089_u = 16;
            this.cube = new ModelRenderer((ModelBase)this, 0, 0);
            this.cube.func_78789_a(-4.0f, -4.0f, -4.0f, 8, 8, 8);
        }

        public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
            this.cube.func_78785_a(scale);
        }
    }
}

