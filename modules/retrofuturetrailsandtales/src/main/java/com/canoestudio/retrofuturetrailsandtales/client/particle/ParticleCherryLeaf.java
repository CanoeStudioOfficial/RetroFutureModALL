package com.canoestudio.retrofuturetrailsandtales.client.particle;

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

@SideOnly(Side.CLIENT)
public final class ParticleCherryLeaf extends Particle {
    private static final int SPRITE_COUNT = 12;
    private final double phase;
    private final float spin;

    private ParticleCherryLeaf(World world, double x, double y, double z,
                               Random random) {
        super(world, x, y, z);
        setParticleTextureIndex(0);
        particleScale = 0.34F + random.nextFloat() * 0.22F;
        particleMaxAge = 300;
        particleAngle = prevParticleAngle = random.nextFloat()
                * ((float) Math.PI * 2.0F);
        phase = random.nextDouble() * 2.0D * Math.PI;
        spin = (random.nextBoolean() ? 1.0F : -1.0F) * 0.028F;
        ResourceLocation texture = spriteId(random.nextInt(SPRITE_COUNT));
        setParticleTexture(Minecraft.getMinecraft().getTextureMapBlocks()
                .getAtlasSprite(texture.toString()));
    }

    public static void stitchSprites(TextureMap atlas) {
        int alignment = 1 << atlas.getMipmapLevels();
        for (int index = 0; index < SPRITE_COUNT; index++) {
            atlas.setTextureEntry(
                    new LeafSprite(spriteId(index), alignment));
        }
    }

    private static ResourceLocation spriteId(int index) {
        return new ResourceLocation("retrofuturetrailsandtales",
                "particle/cherry_" + index);
    }

    public static void spawn(World world, double x, double y, double z,
                             Random random) {
        Minecraft.getMinecraft().effectRenderer.addEffect(
                new ParticleCherryLeaf(world, x, y, z, random));
    }

    @Override
    public void onUpdate() {
        prevPosX = posX;
        prevPosY = posY;
        prevPosZ = posZ;
        if (++particleAge >= particleMaxAge) {
            setExpired();
            return;
        }
        prevParticleAngle = particleAngle;
        particleAngle += spin;
        double sway = phase + particleAge * 0.035D;
        move(Math.cos(sway) * 0.025D,
                -Math.min(0.045D, particleAge * 0.001D),
                Math.sin(sway) * 0.025D);
        if (onGround) {
            setExpired();
        }
    }

    @Override
    public int getFXLayer() {
        return 1;
    }

    private static final class LeafSprite extends TextureAtlasSprite {
        private final int alignment;

        private LeafSprite(ResourceLocation location, int alignment) {
            super(location.toString());
            this.alignment = alignment;
        }

        @Override
        public boolean hasCustomLoader(IResourceManager manager,
                                       ResourceLocation location) {
            return true;
        }

        @Override
        public boolean load(IResourceManager manager, ResourceLocation location,
                            Function<ResourceLocation, TextureAtlasSprite>
                                    textureGetter) {
            try (IResource resource = manager.getResource(location)) {
                BufferedImage image = TextureUtil.readBufferedImage(
                        (InputStream) resource.getInputStream());
                int width = image.getWidth();
                int height = image.getHeight();
                int divisor = Math.min(Integer.lowestOneBit(width),
                        Integer.lowestOneBit(height));
                int scale = Math.max(1, alignment / divisor);
                int scaledWidth = width * scale;
                int scaledHeight = height * scale;
                int[] pixels = new int[scaledWidth * scaledHeight];
                for (int row = 0; row < scaledHeight; row++) {
                    for (int column = 0; column < scaledWidth; column++) {
                        pixels[row * scaledWidth + column] =
                                image.getRGB(column / scale, row / scale);
                    }
                }
                setIconWidth(scaledWidth);
                setIconHeight(scaledHeight);
                int[][] levels =
                        new int[Integer.numberOfTrailingZeros(alignment) + 1][];
                levels[0] = pixels;
                setFramesTextureData(Collections.singletonList(levels));
                return false;
            } catch (IOException error) {
                throw new UncheckedIOException(error);
            }
        }
    }
}
