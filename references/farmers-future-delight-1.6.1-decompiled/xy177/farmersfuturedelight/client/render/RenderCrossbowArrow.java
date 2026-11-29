/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.client.renderer.entity.RenderTippedArrow
 *  net.minecraft.entity.projectile.EntityTippedArrow
 *  net.minecraft.util.ResourceLocation
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderTippedArrow;
import net.minecraft.entity.projectile.EntityTippedArrow;
import net.minecraft.util.ResourceLocation;
import xy177.farmersfuturedelight.common.entity.EntityCrossbowArrow;

public final class RenderCrossbowArrow
extends RenderTippedArrow {
    private static final ResourceLocation SPECTRAL = new ResourceLocation("textures/entity/projectiles/spectral_arrow.png");

    public RenderCrossbowArrow(RenderManager manager) {
        super(manager);
    }

    protected ResourceLocation func_110775_a(EntityTippedArrow arrow) {
        return arrow instanceof EntityCrossbowArrow && ((EntityCrossbowArrow)arrow).isSpectralArrow() ? SPECTRAL : super.func_110775_a(arrow);
    }
}

