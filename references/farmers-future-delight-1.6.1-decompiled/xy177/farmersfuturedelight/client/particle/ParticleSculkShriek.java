/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.particle.Particle
 *  net.minecraft.client.renderer.BufferBuilder
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.client.particle;

import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;

final class ParticleSculkShriek
extends Particle {
    static final ResourceLocation SPRITE = new ResourceLocation("farmers_future_delight", "particle/shriek");
    private int delay;

    ParticleSculkShriek(World world, double originX, double originY, double originZ, int delay) {
        super(world, originX, originY, originZ);
        this.delay = delay;
        this.field_187130_j = 0.1;
        this.field_70547_e = 30;
        this.field_82339_as = 0.999f;
        this.func_187117_a(Minecraft.func_71410_x().func_147117_R().func_110572_b(SPRITE.toString()));
    }

    public int func_70537_b() {
        return 1;
    }

    public void func_189213_a() {
        if (this.delay > 0) {
            --this.delay;
        } else {
            super.func_189213_a();
        }
    }

    public void func_180434_a(BufferBuilder buffer, Entity camera, float partialTicks, float rotationX, float rotationZ, float rotationYZ, float rotationXY, float rotationXZ) {
        if (this.delay > 0) {
            return;
        }
        float progress = MathHelper.func_76131_a((float)(((float)this.field_70546_d + partialTicks) / (float)this.field_70547_e), (float)0.0f, (float)1.0f);
        float extent = progress * 0.85f * 0.75f;
        double centerX = this.field_187123_c + (this.field_187126_f - this.field_187123_c) * (double)partialTicks - field_70556_an;
        double centerY = this.field_187124_d + (this.field_187127_g - this.field_187124_d) * (double)partialTicks - field_70554_ao;
        double centerZ = this.field_187125_e + (this.field_187128_h - this.field_187125_e) * (double)partialTicks - field_70555_ap;
        this.drawSide(buffer, centerX, centerY, centerZ, extent, 1.0f - progress);
        this.drawSide(buffer, centerX, centerY, centerZ, -extent, 1.0f - progress);
    }

    private void drawSide(BufferBuilder buffer, double centerX, double centerY, double centerZ, float extent, float alpha) {
        float rise = Math.abs(extent) * 0.5f;
        float run = Math.abs(extent) * 0.8660254f;
        this.vertex(buffer, centerX - (double)extent, centerY - (double)rise, centerZ + (double)run, this.field_187119_C.func_94212_f(), this.field_187119_C.func_94210_h(), alpha);
        this.vertex(buffer, centerX - (double)extent, centerY + (double)rise, centerZ - (double)run, this.field_187119_C.func_94212_f(), this.field_187119_C.func_94206_g(), alpha);
        this.vertex(buffer, centerX + (double)extent, centerY + (double)rise, centerZ - (double)run, this.field_187119_C.func_94209_e(), this.field_187119_C.func_94206_g(), alpha);
        this.vertex(buffer, centerX + (double)extent, centerY - (double)rise, centerZ + (double)run, this.field_187119_C.func_94209_e(), this.field_187119_C.func_94210_h(), alpha);
    }

    private void vertex(BufferBuilder buffer, double pointX, double pointY, double pointZ, float textureU, float textureV, float alpha) {
        buffer.func_181662_b(pointX, pointY, pointZ).func_187315_a((double)textureU, (double)textureV).func_181666_a(1.0f, 1.0f, 1.0f, alpha).func_187314_a(240, 240).func_181675_d();
    }
}

