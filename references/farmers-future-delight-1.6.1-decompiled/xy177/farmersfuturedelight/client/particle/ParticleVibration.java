/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.particle.Particle
 *  net.minecraft.client.renderer.BufferBuilder
 *  net.minecraft.client.renderer.texture.TextureAtlasSprite
 *  net.minecraft.client.renderer.texture.TextureMap
 *  net.minecraft.client.renderer.texture.TextureUtil
 *  net.minecraft.client.resources.IResource
 *  net.minecraft.client.resources.IResourceManager
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.client.particle;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.function.Function;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(value=Side.CLIENT)
public final class ParticleVibration
extends Particle {
    private static final int FRAMES = 7;
    private static final int SIZE = 18;
    private static final ResourceLocation TEXTURE = new ResourceLocation("farmers_future_delight", "textures/particle/vibration.png");
    private final Vec3d target;
    private final float yaw;
    private final float pitch;

    public ParticleVibration(World world, Vec3d origin, Vec3d target, int ticks) {
        super(world, origin.field_72450_a, origin.field_72448_b, origin.field_72449_c);
        this.target = target;
        this.field_70547_e = ticks;
        Vec3d delta = origin.func_178788_d(target);
        this.yaw = (float)MathHelper.func_181159_b((double)delta.field_72450_a, (double)delta.field_72449_c);
        this.pitch = (float)MathHelper.func_181159_b((double)delta.field_72448_b, (double)Math.sqrt(delta.field_72450_a * delta.field_72450_a + delta.field_72449_c * delta.field_72449_c)) + 1.5707964f;
        this.func_187117_a(ParticleVibration.sprite(0));
    }

    public static void stitchSprites(TextureMap atlas) {
        for (int frame = 0; frame < 7; ++frame) {
            atlas.setTextureEntry((TextureAtlasSprite)new VibrationFrame(frame, atlas.getMipmapLevels()));
        }
    }

    private static ResourceLocation frameName(int frame) {
        return new ResourceLocation("farmers_future_delight", "particle/vibration_frame_" + frame);
    }

    private static TextureAtlasSprite sprite(int frame) {
        return Minecraft.func_71410_x().func_147117_R().func_110572_b(ParticleVibration.frameName(frame).toString());
    }

    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        if (this.field_70546_d++ >= this.field_70547_e) {
            this.func_187112_i();
            return;
        }
        double step = 1.0 / (double)(this.field_70547_e - this.field_70546_d + 1);
        this.func_187109_b(this.field_187126_f + (this.target.field_72450_a - this.field_187126_f) * step, this.field_187127_g + (this.target.field_72448_b - this.field_187127_g) * step, this.field_187128_h + (this.target.field_72449_c - this.field_187128_h) * step);
        this.func_187117_a(ParticleVibration.sprite(this.field_70546_d % 7));
    }

    public int func_70537_b() {
        return 1;
    }

    public void func_180434_a(BufferBuilder buffer, Entity player, float partial, float rotationX, float rotationZ, float rotationYZ, float rotationXY, float rotationXZ) {
        double x = this.field_187123_c + (this.field_187126_f - this.field_187123_c) * (double)partial - field_70556_an;
        double y = this.field_187124_d + (this.field_187127_g - this.field_187124_d) * (double)partial - field_70554_ao;
        double z = this.field_187125_e + (this.field_187128_h - this.field_187125_e) * (double)partial - field_70555_ap;
        float swing = MathHelper.func_76126_a((float)(((float)this.field_70546_d + partial - (float)Math.PI * 2) * 0.05f)) * 2.0f;
        this.quad(buffer, x, y, z, this.yaw, -swing, partial);
        this.quad(buffer, x, y, z, this.yaw - (float)Math.PI, swing, partial);
    }

    private void quad(BufferBuilder buffer, double x, double y, double z, float angle, float swing, float partial) {
        float minU = this.field_187119_C.func_94209_e();
        float minV = this.field_187119_C.func_94206_g();
        float maxU = this.field_187119_C.func_94214_a(288.0 / (double)this.field_187119_C.func_94211_a());
        float maxV = this.field_187119_C.func_94207_b(288.0 / (double)this.field_187119_C.func_94216_b());
        int sky = this.func_189214_a(partial) >> 16 & 0xFFFF;
        this.vertex(buffer, x, y, z, -0.3, -0.3, angle, swing, maxU, maxV, sky);
        this.vertex(buffer, x, y, z, -0.3, 0.3, angle, swing, maxU, minV, sky);
        this.vertex(buffer, x, y, z, 0.3, 0.3, angle, swing, minU, minV, sky);
        this.vertex(buffer, x, y, z, 0.3, -0.3, angle, swing, minU, maxV, sky);
    }

    private void vertex(BufferBuilder buffer, double x, double y, double z, double dx, double dy, float yaw, float swing, float u, float v, int sky) {
        Vec3d offset = new Vec3d(dx, dy, 0.0).func_178785_b(swing).func_178789_a(-this.pitch).func_178785_b(yaw);
        buffer.func_181662_b(x + offset.field_72450_a, y + offset.field_72448_b, z + offset.field_72449_c).func_187315_a((double)u, (double)v).func_181666_a(1.0f, 1.0f, 1.0f, 1.0f).func_187314_a(sky, 240).func_181675_d();
    }

    private static final class VibrationFrame
    extends TextureAtlasSprite {
        private final int frame;
        private final int mipmapLevels;

        private VibrationFrame(int frame, int mipmapLevels) {
            super(ParticleVibration.frameName(frame).toString());
            this.frame = frame;
            this.mipmapLevels = mipmapLevels;
        }

        public boolean hasCustomLoader(IResourceManager manager, ResourceLocation location) {
            return true;
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public boolean load(IResourceManager manager, ResourceLocation location, Function<ResourceLocation, TextureAtlasSprite> sprites) {
            try (IResource resource = manager.func_110536_a(TEXTURE);){
                BufferedImage image = TextureUtil.func_177053_a((InputStream)resource.func_110527_b());
                if (image.getWidth() != 18 || image.getHeight() != 126) {
                    boolean bl2 = true;
                    return bl2;
                }
                int alignment = 1 << this.mipmapLevels;
                int alignedSize = (18 + alignment - 1) / alignment * alignment;
                int[][] pixels = new int[this.mipmapLevels + 1][];
                pixels[0] = new int[alignedSize * alignedSize];
                for (int row = 0; row < alignedSize; ++row) {
                    for (int column = 0; column < alignedSize; ++column) {
                        pixels[0][row * alignedSize + column] = image.getRGB(Math.min(column, 17), this.frame * 18 + Math.min(row, 17));
                    }
                }
                this.func_110966_b(alignedSize);
                this.func_110969_c(alignedSize);
                this.func_110968_a(Collections.singletonList(pixels));
                boolean bl = false;
                return bl;
            }
            catch (IOException error) {
                return true;
            }
        }
    }
}

