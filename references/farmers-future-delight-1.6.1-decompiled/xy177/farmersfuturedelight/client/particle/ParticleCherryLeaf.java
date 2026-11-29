/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.particle.Particle
 *  net.minecraft.client.renderer.texture.TextureAtlasSprite
 *  net.minecraft.client.renderer.texture.TextureMap
 *  net.minecraft.client.renderer.texture.TextureUtil
 *  net.minecraft.client.resources.IResource
 *  net.minecraft.client.resources.IResourceManager
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.client.particle;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.Collections;
import java.util.Random;
import java.util.function.Function;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(value=Side.CLIENT)
public final class ParticleCherryLeaf
extends Particle {
    private static final int SPRITE_COUNT = 12;
    private final double phase;
    private final float spin;

    private ParticleCherryLeaf(World world, double x, double y, double z, Random random) {
        super(world, x, y, z);
        this.func_187115_a(0.04f, 0.04f);
        this.field_70544_f = 0.34f + random.nextFloat() * 0.22f;
        this.field_70547_e = 300;
        this.field_190015_G = this.field_190014_F = random.nextFloat() * ((float)Math.PI * 2);
        this.phase = random.nextDouble() * 2.0 * Math.PI;
        this.spin = (float)(random.nextBoolean() ? 1 : -1) * 0.028f;
        ResourceLocation texture = ParticleCherryLeaf.spriteId(random.nextInt(12));
        this.func_187117_a(Minecraft.func_71410_x().func_147117_R().func_110572_b(texture.toString()));
    }

    public static void stitchSprites(TextureMap atlas) {
        int alignment = 1 << atlas.getMipmapLevels();
        for (int index = 0; index < 12; ++index) {
            atlas.setTextureEntry((TextureAtlasSprite)new LeafSprite(ParticleCherryLeaf.spriteId(index), alignment));
        }
    }

    private static ResourceLocation spriteId(int index) {
        return new ResourceLocation("farmers_future_delight", "particle/cherry_" + index);
    }

    public static void spawn(World world, double x, double y, double z, Random random) {
        Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)new ParticleCherryLeaf(world, x, y, z, random));
    }

    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        if (++this.field_70546_d >= this.field_70547_e) {
            this.func_187112_i();
            return;
        }
        this.field_190015_G = this.field_190014_F;
        this.field_190014_F += this.spin;
        double sway = this.phase + (double)this.field_70546_d * 0.035;
        this.func_187110_a(Math.cos(sway) * 0.025, -Math.min(0.045, (double)this.field_70546_d * 0.001), Math.sin(sway) * 0.025);
        if (this.field_187132_l) {
            this.func_187112_i();
        }
    }

    public int func_70537_b() {
        return 1;
    }

    private static final class LeafSprite
    extends TextureAtlasSprite {
        private final int alignment;

        private LeafSprite(ResourceLocation name, int alignment) {
            super(name.toString());
            this.alignment = alignment;
        }

        public boolean hasCustomLoader(IResourceManager manager, ResourceLocation location) {
            return true;
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public boolean load(IResourceManager manager, ResourceLocation location, Function<ResourceLocation, TextureAtlasSprite> textureGetter) {
            try (IResource resource = manager.func_110536_a(location);){
                BufferedImage image = TextureUtil.func_177053_a((InputStream)resource.func_110527_b());
                int width = image.getWidth();
                int height = image.getHeight();
                int divisor = Math.min(Integer.lowestOneBit(width), Integer.lowestOneBit(height));
                int scale = Math.max(1, this.alignment / divisor);
                int scaledWidth = width * scale;
                int scaledHeight = height * scale;
                int[] pixels = new int[scaledWidth * scaledHeight];
                for (int row = 0; row < scaledHeight; ++row) {
                    for (int column = 0; column < scaledWidth; ++column) {
                        pixels[row * scaledWidth + column] = image.getRGB(column / scale, row / scale);
                    }
                }
                this.func_110966_b(scaledWidth);
                this.func_110969_c(scaledHeight);
                int[][] levels = new int[Integer.numberOfTrailingZeros(this.alignment) + 1][];
                levels[0] = pixels;
                this.func_110968_a(Collections.singletonList(levels));
                boolean bl = false;
                return bl;
            }
            catch (IOException error) {
                throw new UncheckedIOException(error);
            }
        }
    }
}

