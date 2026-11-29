/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.WorldClient
 *  net.minecraft.client.particle.Particle
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.client;

import net.minecraft.block.properties.IProperty;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.particle.Particle;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.client.particle.ParticleComposter;
import xy177.farmersfuturedelight.common.block.BlockComposter;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public final class FFDComposterClientHooks {
    private FFDComposterClientHooks() {
    }

    public static boolean handleWorldEvent(EntityPlayer player, int eventType, BlockPos pos, int data) {
        if (eventType != 1500) {
            return false;
        }
        Minecraft minecraft = Minecraft.func_71410_x();
        WorldClient world = minecraft.field_71441_e;
        if (world == null || pos == null || !(world.func_180495_p(pos).func_177230_c() instanceof BlockComposter)) {
            return false;
        }
        boolean success = data != 0;
        world.func_184134_a((double)pos.func_177958_n() + 0.5, (double)pos.func_177956_o() + 0.5, (double)pos.func_177952_p() + 0.5, success ? FFDSounds.COMPOSTER_FILL_SUCCESS : FFDSounds.COMPOSTER_FILL, SoundCategory.BLOCKS, 1.0f, 1.0f, false);
        int level = (Integer)world.func_180495_p(pos).func_177229_b((IProperty)BlockComposter.LEVEL);
        double center = (double)Math.max(2, Math.min(15, 1 + level * 2)) / 16.0 + 0.03125;
        for (int index = 0; index < 10; ++index) {
            minecraft.field_71452_i.func_78873_a((Particle)ParticleComposter.create((World)world, (double)pos.func_177958_n() + 0.1875 + 0.625 * (double)world.field_73012_v.nextFloat(), (double)pos.func_177956_o() + center + (double)world.field_73012_v.nextFloat() * (1.0 - center), (double)pos.func_177952_p() + 0.1875 + 0.625 * (double)world.field_73012_v.nextFloat(), world.field_73012_v.nextGaussian() * 0.02, world.field_73012_v.nextGaussian() * 0.02, world.field_73012_v.nextGaussian() * 0.02));
        }
        return true;
    }
}

