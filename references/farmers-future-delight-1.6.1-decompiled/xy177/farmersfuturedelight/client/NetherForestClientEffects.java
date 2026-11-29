/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.material.Material
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.audio.ISound
 *  net.minecraft.client.audio.ISound$AttenuationType
 *  net.minecraft.client.audio.PositionedSoundRecord
 *  net.minecraft.client.audio.SoundEventAccessor
 *  net.minecraft.client.entity.EntityPlayerSP
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.GlStateManager$FogMode
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.init.MobEffects
 *  net.minecraft.init.SoundEvents
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 *  net.minecraft.world.EnumSkyBlock
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.Biome
 *  net.minecraftforge.client.event.EntityViewRenderEvent$FogColors
 *  net.minecraftforge.client.event.EntityViewRenderEvent$RenderFogEvent
 *  net.minecraftforge.client.event.sound.PlaySoundEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$ClientTickEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.relauncher.Side
 */
package xy177.farmersfuturedelight.client;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.audio.SoundEventAccessor;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.MobEffects;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.client.event.EntityViewRenderEvent;
import net.minecraftforge.client.event.sound.PlaySoundEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import xy177.farmersfuturedelight.client.particle.ParticleNetherAsh;
import xy177.farmersfuturedelight.client.particle.ParticleNetherSpore;
import xy177.farmersfuturedelight.client.sound.MovingSoundNetherBiome;
import xy177.farmersfuturedelight.common.registry.FFDBiomes;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiome;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeManager;
import xy177.farmersfuturedelight.common.world.nether.NetherApiCompat;
import xy177.farmersfuturedelight.common.world.nether.NetherGeneration;

@Mod.EventBusSubscriber(modid="farmers_future_delight", value={Side.CLIENT})
public final class NetherForestClientEffects {
    private static final int[] FOG_SAMPLE_OFFSETS = new int[]{-8, -4, 0, 4, 8};
    private static final int PARTICLE_SAMPLES = 667;
    private static final double ADDITION_CHANCE = 0.0111;
    private static final Map<Environment, MovingSoundNetherBiome> LOOP_SOUNDS = new HashMap<Environment, MovingSoundNetherBiome>();
    private static World lastWorld;
    private static Environment previousLoopBiome;
    private static float moodiness;

    private NetherForestClientEffects() {
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        Minecraft minecraft = Minecraft.func_71410_x();
        if (minecraft.field_71441_e == null || minecraft.field_71439_g == null || minecraft.func_147113_T()) {
            return;
        }
        if (lastWorld != minecraft.field_71441_e) {
            for (MovingSoundNetherBiome sound : LOOP_SOUNDS.values()) {
                sound.fadeOut();
            }
            lastWorld = minecraft.field_71441_e;
            previousLoopBiome = null;
            LOOP_SOUNDS.clear();
            moodiness = 0.0f;
        }
        Environment biome = NetherForestClientEffects.environment((World)minecraft.field_71441_e, new BlockPos((Entity)minecraft.field_71439_g));
        NetherForestClientEffects.tickLoopSound(minecraft, biome);
        if (biome != null) {
            if (minecraft.field_71441_e.field_73012_v.nextDouble() < 0.0111) {
                NetherForestClientEffects.playRelative(minecraft, biome.additions);
            }
            NetherForestClientEffects.tickMoodSound(minecraft, biome);
        }
        if (minecraft.field_71441_e.field_73011_w.getDimension() == -1) {
            NetherForestClientEffects.spawnAmbientParticles(minecraft);
        }
    }

    @SubscribeEvent
    public static void onMusic(PlaySoundEvent event) {
        ISound sound = event.getResultSound();
        Minecraft minecraft = Minecraft.func_71410_x();
        if (sound == null || minecraft.field_71441_e == null || minecraft.field_71439_g == null || sound.func_184365_d() != SoundCategory.MUSIC || !sound.func_147650_b().equals((Object)SoundEvents.field_187673_dD.func_187503_a())) {
            return;
        }
        Environment biome = NetherForestClientEffects.environment((World)minecraft.field_71441_e, new BlockPos((Entity)minecraft.field_71439_g));
        if (biome == null) {
            return;
        }
        if (biome == Environment.WARPED) {
            event.setResultSound(null);
            return;
        }
        SoundEventAccessor accessor = minecraft.func_147118_V().func_184398_a(biome.music.func_187503_a());
        if (accessor != null && accessor.func_148721_a() > 0) {
            event.setResultSound((ISound)PositionedSoundRecord.func_184370_a((SoundEvent)biome.music));
        }
    }

    @SubscribeEvent
    public static void onFogColors(EntityViewRenderEvent.FogColors event) {
        Material material = event.getState().func_185904_a();
        World world = event.getEntity().field_70170_p;
        if (world.field_73011_w.getDimension() != -1 || material == Material.field_151586_h || material == Material.field_151587_i) {
            return;
        }
        BlockPos center = new BlockPos(event.getEntity().field_70165_t, event.getEntity().field_70163_u + (double)event.getEntity().func_70047_e(), event.getEntity().field_70161_v);
        BlockPos.MutableBlockPos sample = new BlockPos.MutableBlockPos();
        float red = 0.0f;
        float green = 0.0f;
        float blue = 0.0f;
        int known = 0;
        for (int offsetX : FOG_SAMPLE_OFFSETS) {
            for (int offsetY : FOG_SAMPLE_OFFSETS) {
                for (int offsetZ : FOG_SAMPLE_OFFSETS) {
                    sample.func_181079_c(center.func_177958_n() + offsetX, center.func_177956_o() + offsetY, center.func_177952_p() + offsetZ);
                    Environment biome = NetherForestClientEffects.environment(world, (BlockPos)sample);
                    if (biome == null) continue;
                    red += (float)(biome.color >> 16 & 0xFF) / 255.0f;
                    green += (float)(biome.color >> 8 & 0xFF) / 255.0f;
                    blue += (float)(biome.color & 0xFF) / 255.0f;
                    ++known;
                }
            }
        }
        int count = FOG_SAMPLE_OFFSETS.length * FOG_SAMPLE_OFFSETS.length * FOG_SAMPLE_OFFSETS.length;
        float original = (float)(count - known) / (float)count;
        if (known > 0) {
            event.setRed(event.getRed() * original + red / (float)count);
            event.setGreen(event.getGreen() * original + green / (float)count);
            event.setBlue(event.getBlue() * original + blue / (float)count);
        }
    }

    @SubscribeEvent
    public static void onFogDistance(EntityViewRenderEvent.RenderFogEvent event) {
        Entity entity = event.getEntity();
        Material material = event.getState().func_185904_a();
        if (entity.field_70170_p.field_73011_w.getDimension() != -1 || material == Material.field_151586_h || material == Material.field_151587_i || entity instanceof EntityLivingBase && ((EntityLivingBase)entity).func_70644_a(MobEffects.field_76440_q) || NetherForestClientEffects.environment(entity.field_70170_p, new BlockPos(entity)) == null) {
            return;
        }
        float end = Math.min(96.0f, event.getFarPlaneDistance());
        GlStateManager.func_187430_a((GlStateManager.FogMode)GlStateManager.FogMode.LINEAR);
        GlStateManager.func_179102_b((float)Math.min(10.0f, end * 0.75f));
        GlStateManager.func_179153_c((float)end);
    }

    private static void tickLoopSound(Minecraft minecraft, Environment biome) {
        Iterator<MovingSoundNetherBiome> iterator = LOOP_SOUNDS.values().iterator();
        while (iterator.hasNext()) {
            if (!iterator.next().func_147667_k()) continue;
            iterator.remove();
        }
        if (previousLoopBiome != biome) {
            MovingSoundNetherBiome previous = LOOP_SOUNDS.get((Object)previousLoopBiome);
            if (previous != null) {
                previous.fadeOut();
            }
            previousLoopBiome = biome;
        }
        if (biome == null) {
            return;
        }
        MovingSoundNetherBiome sound = LOOP_SOUNDS.get((Object)biome);
        if (sound == null) {
            sound = new MovingSoundNetherBiome(biome.loop);
            LOOP_SOUNDS.put(biome, sound);
            minecraft.func_147118_V().func_147682_a((ISound)sound);
        }
        sound.fadeIn();
    }

    private static void tickMoodSound(Minecraft minecraft, Environment biome) {
        EntityPlayerSP player = minecraft.field_71439_g;
        Random random = minecraft.field_71441_e.field_73012_v;
        double eyeY = player.field_70163_u + (double)player.func_70047_e();
        BlockPos sample = new BlockPos(player.field_70165_t + (double)random.nextInt(17) - 8.0, eyeY + (double)random.nextInt(17) - 8.0, player.field_70161_v + (double)random.nextInt(17) - 8.0);
        int skyLight = minecraft.field_71441_e.func_175642_b(EnumSkyBlock.SKY, sample);
        if ((moodiness -= skyLight > 0 ? (float)skyLight / 15.0f * 0.001f : (float)(minecraft.field_71441_e.func_175642_b(EnumSkyBlock.BLOCK, sample) - 1) / 6000.0f) < 1.0f) {
            moodiness = Math.max(0.0f, moodiness);
            return;
        }
        double dx = (double)sample.func_177958_n() + 0.5 - player.field_70165_t;
        double dy = (double)sample.func_177956_o() + 0.5 - eyeY;
        double dz = (double)sample.func_177952_p() + 0.5 - player.field_70161_v;
        double distance = Math.max(1.0E-4, Math.sqrt(dx * dx + dy * dy + dz * dz));
        double offset = (distance + 2.0) / distance;
        minecraft.func_147118_V().func_147682_a((ISound)new PositionedSoundRecord(biome.mood.func_187503_a(), SoundCategory.AMBIENT, 1.0f, 1.0f, false, 0, ISound.AttenuationType.LINEAR, (float)(player.field_70165_t + dx * offset), (float)(eyeY + dy * offset), (float)(player.field_70161_v + dz * offset)));
        moodiness = 0.0f;
    }

    private static void spawnAmbientParticles(Minecraft minecraft) {
        if (minecraft.field_71474_y.field_74362_aa == 2) {
            return;
        }
        BlockPos center = new BlockPos((Entity)minecraft.field_71439_g);
        BlockPos.MutableBlockPos sample = new BlockPos.MutableBlockPos();
        Random random = minecraft.field_71441_e.field_73012_v;
        for (int attempt = 0; attempt < 667; ++attempt) {
            NetherForestClientEffects.trySpawnParticle(minecraft, center, sample, random, 16);
            NetherForestClientEffects.trySpawnParticle(minecraft, center, sample, random, 32);
        }
    }

    private static void trySpawnParticle(Minecraft minecraft, BlockPos center, BlockPos.MutableBlockPos sample, Random random, int radius) {
        int x = center.func_177958_n() + random.nextInt(radius) - random.nextInt(radius);
        int y = center.func_177956_o() + random.nextInt(radius) - random.nextInt(radius);
        int z = center.func_177952_p() + random.nextInt(radius) - random.nextInt(radius);
        if (y < 0 || y >= minecraft.field_71441_e.func_72800_K()) {
            return;
        }
        sample.func_181079_c(x, y, z);
        if (minecraft.field_71441_e.func_180495_p((BlockPos)sample).func_185917_h()) {
            return;
        }
        Environment biome = NetherForestClientEffects.environment((World)minecraft.field_71441_e, (BlockPos)sample);
        if (biome == null || random.nextFloat() >= biome.particleChance || minecraft.field_71474_y.field_74362_aa == 1 && random.nextInt(3) == 0) {
            return;
        }
        double particleX = (double)x + random.nextDouble();
        double particleY = (double)y + random.nextDouble();
        double particleZ = (double)z + random.nextDouble();
        minecraft.field_71452_i.func_78873_a(biome == Environment.CRIMSON || biome == Environment.WARPED ? ParticleNetherSpore.create((World)minecraft.field_71441_e, particleX, particleY, particleZ, biome == Environment.WARPED) : ParticleNetherAsh.create((World)minecraft.field_71441_e, particleX, particleY, particleZ, biome == Environment.DELTAS));
    }

    private static Environment environment(World world, BlockPos pos) {
        if (NetherGeneration.isModern(world) || NetherApiCompat.isWorld(world)) {
            FFDVerticalBiome biome = FFDVerticalBiomeManager.getBiome(world, pos);
            for (Environment candidate : Environment.values()) {
                if (candidate.biome != biome) continue;
                return candidate;
            }
            return null;
        }
        Biome biome = world.func_180494_b(pos);
        return biome == FFDBiomes.CRIMSON_FOREST ? Environment.CRIMSON : (biome == FFDBiomes.WARPED_FOREST ? Environment.WARPED : null);
    }

    private static void playRelative(Minecraft minecraft, SoundEvent sound) {
        minecraft.func_147118_V().func_147682_a((ISound)new PositionedSoundRecord(sound.func_187503_a(), SoundCategory.AMBIENT, 1.0f, 1.0f, false, 0, ISound.AttenuationType.NONE, 0.0f, 0.0f, 0.0f));
    }

    private static enum Environment {
        WASTES(FFDVerticalBiome.NETHER_WASTES, 0x330808, 0.0f, FFDSounds.NETHER_WASTES_LOOP, FFDSounds.NETHER_WASTES_ADDITIONS, FFDSounds.NETHER_WASTES_MOOD, FFDSounds.NETHER_WASTES_MUSIC),
        CRIMSON(FFDVerticalBiome.CRIMSON_FOREST, 0x330303, 0.025f, FFDSounds.CRIMSON_FOREST_LOOP, FFDSounds.CRIMSON_FOREST_ADDITIONS, FFDSounds.CRIMSON_FOREST_MOOD, FFDSounds.CRIMSON_FOREST_MUSIC),
        WARPED(FFDVerticalBiome.WARPED_FOREST, 1705242, 0.01428f, FFDSounds.WARPED_FOREST_LOOP, FFDSounds.WARPED_FOREST_ADDITIONS, FFDSounds.WARPED_FOREST_MOOD, FFDSounds.WARPED_FOREST_MUSIC),
        VALLEY(FFDVerticalBiome.SOUL_SAND_VALLEY, 1787717, 0.00625f, FFDSounds.SOUL_SAND_VALLEY_LOOP, FFDSounds.SOUL_SAND_VALLEY_ADDITIONS, FFDSounds.SOUL_SAND_VALLEY_MOOD, FFDSounds.SOUL_SAND_VALLEY_MUSIC),
        DELTAS(FFDVerticalBiome.BASALT_DELTAS, 6840176, 0.118093334f, FFDSounds.BASALT_DELTAS_LOOP, FFDSounds.BASALT_DELTAS_ADDITIONS, FFDSounds.BASALT_DELTAS_MOOD, FFDSounds.BASALT_DELTAS_MUSIC);

        final FFDVerticalBiome biome;
        final int color;
        final float particleChance;
        final SoundEvent loop;
        final SoundEvent additions;
        final SoundEvent mood;
        final SoundEvent music;

        private Environment(FFDVerticalBiome biome, int color, float particleChance, SoundEvent loop, SoundEvent additions, SoundEvent mood, SoundEvent music) {
            this.biome = biome;
            this.color = color;
            this.particleChance = particleChance;
            this.loop = loop;
            this.additions = additions;
            this.mood = mood;
            this.music = music;
        }
    }
}

