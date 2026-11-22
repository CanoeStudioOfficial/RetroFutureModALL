package com.canoestudio.retrofutureupdateaquatic.client.render;

import com.canoestudio.retrofutureupdateaquatic.RetroFutureUpdateAquatic;
import com.canoestudio.retrofutureupdateaquatic.block.TileEntityConduit;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;

public class RenderConduit extends TileEntitySpecialRenderer<TileEntityConduit> {

    private static final ResourceLocation BASE = texture("base");
    private static final ResourceLocation CAGE = texture("cage");
    private static final ResourceLocation WIND = texture("wind");
    private static final ResourceLocation WIND_VERTICAL = texture("wind_vertical");
    private static final ResourceLocation OPEN_EYE = texture("open_eye");
    private static final ResourceLocation CLOSED_EYE = texture("closed_eye");
    private final ShellModel shell = new ShellModel();
    private final CubeModel cage = new CubeModel(32, 16, 8.0F);
    private final WindModel wind = new WindModel();
    private final EyeModel eye = new EyeModel();

    @Override
    public void render(TileEntityConduit tile, double x, double y, double z,
            float partialTicks, int destroyStage, float alpha) {
        if (tile.isActive()) {
            renderActive(tile, x, y, z, partialTicks);
        } else {
            renderShell(tile, x, y, z, partialTicks);
        }
        super.render(tile, x, y, z, partialTicks, destroyStage, alpha);
    }

    private void renderShell(TileEntityConduit tile, double x, double y, double z,
            float partialTicks) {
        bindTexture(BASE);
        GlStateManager.pushMatrix();
        GlStateManager.translate(x + 0.5D, y + 0.5D, z + 0.5D);
        GlStateManager.rotate(tile.getActiveRotation(partialTicks), 0.0F, 1.0F, 0.0F);
        this.shell.render(0.0625F);
        GlStateManager.popMatrix();
    }

    private void renderActive(TileEntityConduit tile, double x, double y, double z,
            float partialTicks) {
        float time = tile.getTickCount() + partialTicks;
        float rotation = tile.getActiveRotation(partialTicks);
        float bob = MathHelper.sin(time * 0.1F) / 2.0F + 0.5F;
        bob = bob * bob + bob;

        bindTexture(CAGE);
        GlStateManager.disableCull();
        GlStateManager.pushMatrix();
        GlStateManager.translate(x + 0.5D, y + 0.3D + bob * 0.2D, z + 0.5D);
        GlStateManager.rotate(rotation, 0.5F, 1.0F, 0.5F);
        this.cage.render(0.0625F);
        GlStateManager.popMatrix();

        this.wind.setFrame(tile.getTickCount() / 3 % WindModel.FRAMES);
        int direction = (int) (tile.getTickCount() / (3 * WindModel.FRAMES) % 3);
        bindTexture(direction == 1 ? WIND_VERTICAL : WIND);
        renderWind(x, y, z, direction, false);
        renderWind(x, y, z, direction, true);

        bindTexture(tile.isEyeOpen() ? OPEN_EYE : CLOSED_EYE);
        Entity view = Minecraft.getMinecraft().getRenderViewEntity();
        float yaw = view == null ? 0.0F : view.rotationYaw;
        float pitch = view == null ? 0.0F : view.rotationPitch;
        GlStateManager.pushMatrix();
        GlStateManager.translate(x + 0.5D, y + 0.3D + bob * 0.2D, z + 0.5D);
        GlStateManager.scale(0.5F, 0.5F, 0.5F);
        GlStateManager.rotate(-yaw, 0.0F, 1.0F, 0.0F);
        GlStateManager.rotate(pitch, 1.0F, 0.0F, 0.0F);
        GlStateManager.rotate(180.0F, 0.0F, 0.0F, 1.0F);
        this.eye.render(0.083333336F);
        GlStateManager.popMatrix();
        GlStateManager.enableCull();
    }

    private void renderWind(double x, double y, double z, int direction, boolean mirrored) {
        GlStateManager.pushMatrix();
        GlStateManager.translate(x + 0.5D, y + 0.5D, z + 0.5D);
        if (mirrored) {
            GlStateManager.scale(0.875F, 0.875F, 0.875F);
            GlStateManager.rotate(180.0F, 1.0F, 0.0F, 0.0F);
            GlStateManager.rotate(180.0F, 0.0F, 0.0F, 1.0F);
        }
        if (direction == 1) {
            GlStateManager.rotate(90.0F, 1.0F, 0.0F, 0.0F);
        } else if (direction == 2) {
            GlStateManager.rotate(90.0F, 0.0F, 0.0F, 1.0F);
        }
        this.wind.render(0.0625F);
        GlStateManager.popMatrix();
    }

    private static ResourceLocation texture(String name) {
        return new ResourceLocation(RetroFutureUpdateAquatic.ID,
            "textures/entity/conduit/" + name + ".png");
    }

    private static final class ShellModel extends ModelBase {
        private final ModelRenderer cube;

        private ShellModel() {
            this.textureWidth = 32;
            this.textureHeight = 16;
            this.cube = new ModelRenderer(this, 0, 0);
            this.cube.addBox(-3.0F, -3.0F, -3.0F, 6, 6, 6);
        }

        private void render(float scale) {
            this.cube.render(scale);
        }
    }

    private static final class CubeModel extends ModelBase {
        private final ModelRenderer cube;

        private CubeModel(int textureWidth, int textureHeight, float size) {
            this.textureWidth = textureWidth;
            this.textureHeight = textureHeight;
            this.cube = new ModelRenderer(this, 0, 0);
            this.cube.addBox(-size / 2.0F, -size / 2.0F, -size / 2.0F,
                (int) size, (int) size, (int) size);
        }

        private void render(float scale) {
            this.cube.render(scale);
        }
    }

    private static final class EyeModel extends ModelBase {
        private final ModelRenderer plane;

        private EyeModel() {
            this.textureWidth = 8;
            this.textureHeight = 8;
            this.plane = new ModelRenderer(this, 0, 0);
            this.plane.addBox(-4.0F, -4.0F, 0.0F, 8, 8, 0, 0.01F);
        }

        private void render(float scale) {
            this.plane.render(scale);
        }
    }

    private static final class WindModel extends ModelBase {
        private static final int FRAMES = 22;
        private final ModelRenderer[] frames = new ModelRenderer[FRAMES];
        private int frame;

        private WindModel() {
            this.textureWidth = 64;
            this.textureHeight = 1024;
            for (int index = 0; index < this.frames.length; index++) {
                this.frames[index] = new ModelRenderer(this, 0, 32 * index);
                this.frames[index].addBox(-8.0F, -8.0F, -8.0F, 16, 16, 16);
            }
        }

        private void setFrame(long frame) {
            this.frame = (int) Math.floorMod(frame, FRAMES);
        }

        private void render(float scale) {
            this.frames[this.frame].render(scale);
        }
    }
}
