/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.EntityPlayerSP
 *  net.minecraft.client.renderer.ActiveRenderInfo
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.GlStateManager$FogMode
 *  net.minecraft.client.renderer.color.BlockColors
 *  net.minecraft.client.renderer.color.IBlockColor
 *  net.minecraft.client.resources.IResource
 *  net.minecraft.client.resources.IResourcePack
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.MobEffects
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.biome.BiomeColorHelper
 *  net.minecraftforge.client.event.ColorHandlerEvent$Block
 *  net.minecraftforge.client.event.EntityViewRenderEvent$FogColors
 *  net.minecraftforge.client.event.EntityViewRenderEvent$FogDensity
 *  net.minecraftforge.client.event.TextureStitchEvent$Pre
 *  net.minecraftforge.client.resource.IResourceType
 *  net.minecraftforge.client.resource.VanillaResourceType
 *  net.minecraftforge.common.BiomeDictionary
 *  net.minecraftforge.common.BiomeDictionary$Type
 *  net.minecraftforge.fml.client.FMLClientHandler
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$ClientTickEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.relauncher.Side
 */
package xy177.farmersfuturedelight.client;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.color.BlockColors;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeColorHelper;
import net.minecraftforge.client.event.ColorHandlerEvent;
import net.minecraftforge.client.event.EntityViewRenderEvent;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraftforge.client.resource.IResourceType;
import net.minecraftforge.client.resource.VanillaResourceType;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import xy177.farmersfuturedelight.client.AquaAcrobaticsWaterCompat;
import xy177.farmersfuturedelight.client.ModernWaterResourcePack;
import xy177.farmersfuturedelight.client.OptiFineWaterColorCompat;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.biome.ModernWaterBiome;
import xy177.farmersfuturedelight.common.registry.FFDPotions;

@Mod.EventBusSubscriber(modid="farmers_future_delight", value={Side.CLIENT})
public final class ModernWaterRendering {
    private static final int LEGACY_DEFAULT_WATER_COLOR = 0xFFFFFF;
    private static final int MODERN_DEFAULT_WATER_COLOR = 4159204;
    private static final int MODERN_DEFAULT_FOG_COLOR = 329011;
    private static final int MODERN_SWAMP_WATER_COLOR = 6388580;
    private static final int MODERN_SWAMP_FOG_COLOR = 2302743;
    private static final int MODERN_FROZEN_WATER_COLOR = 3750089;
    private static final int LEGACY_PERCEIVED_WATER_COLOR = 2833396;
    private static final String PACK_NAME = "farmers_future_delight_modern_water";
    private static final int WATER_BLEND_RADIUS = 2;
    private static EntityPlayer trackedPlayer;
    private static int timeUnderwater;
    private static int targetFogColor;
    private static int previousFogColor;
    private static long fogAdjustTime;
    private static IBlockColor externalWaterColor;
    private static volatile boolean modernWaterTextures;

    private ModernWaterRendering() {
    }

    public static boolean isModernEnabled() {
        return FFDConfig.waterVisualMode == FFDConfig.WaterVisualMode.MODERN;
    }

    public static boolean usesModernWaterTextures() {
        return modernWaterTextures;
    }

    public static boolean isCameraInMaterial(Entity entity, Material material) {
        if (entity == null || entity.field_70170_p == null) {
            return false;
        }
        Minecraft minecraft = Minecraft.func_71410_x();
        if (minecraft.field_71474_y.field_74320_O == 0 || minecraft.func_175606_aa() != entity) {
            return entity.func_70055_a(material);
        }
        IBlockState state = ActiveRenderInfo.func_186703_a((World)entity.field_70170_p, (Entity)entity, (float)minecraft.func_184121_ak());
        return state != null && state.func_185904_a() == material;
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void stitchWaterTextures(TextureStitchEvent.Pre event) {
        if (event.getMap() != Minecraft.func_71410_x().func_147117_R()) {
            return;
        }
        boolean bl = modernWaterTextures = ModernWaterRendering.isModernEnabled() && !AquaAcrobaticsWaterCompat.isEnabled() && ModernWaterRendering.isDefaultWaterResource("water_still") && ModernWaterRendering.isDefaultWaterResource("water_flow");
        if (modernWaterTextures) {
            event.getMap().func_174942_a(new ResourceLocation("farmers_future_delight", "blocks/modern_water_still"));
            event.getMap().func_174942_a(new ResourceLocation("farmers_future_delight", "blocks/modern_water_flow"));
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean isDefaultWaterResource(String name) {
        try (IResource resource = Minecraft.func_71410_x().func_110442_L().func_110536_a(new ResourceLocation("minecraft", "textures/blocks/" + name + ".png"));){
            boolean bl = "Default".equals(resource.func_177240_d());
            return bl;
        }
        catch (IOException exception) {
            return false;
        }
    }

    public static String waterTexture(String original) {
        if (modernWaterTextures) {
            if ("minecraft:blocks/water_still".equals(original)) {
                return "farmers_future_delight:blocks/modern_water_still";
            }
            if ("minecraft:blocks/water_flow".equals(original)) {
                return "farmers_future_delight:blocks/modern_water_flow";
            }
        }
        return original;
    }

    public static int renderedWaterColor(int original, IBlockAccess world, IBlockState state, BlockPos pos) {
        return modernWaterTextures && state.func_185904_a() == Material.field_151586_h ? ModernWaterRendering.getWaterColor(world, pos) : original;
    }

    public static void installResourcePack(File source) {
        if (!ModernWaterRendering.isModernEnabled() || AquaAcrobaticsWaterCompat.isEnabled()) {
            return;
        }
        Minecraft minecraft = Minecraft.func_71410_x();
        List packs = (List)ObfuscationReflectionHelper.getPrivateValue(Minecraft.class, (Object)minecraft, (String)"field_110449_ao");
        for (IResourcePack pack : packs) {
            if (!PACK_NAME.equals(pack.func_130077_b())) continue;
            return;
        }
        packs.add(new ModernWaterResourcePack(source));
        FMLClientHandler.instance().refreshResources(new IResourceType[]{VanillaResourceType.TEXTURES});
    }

    public static void registerWaterBlockColors(ColorHandlerEvent.Block event) {
        if (AquaAcrobaticsWaterCompat.isEnabled()) {
            return;
        }
        BlockColors blockColors = event.getBlockColors();
        Map handlers = (Map)ObfuscationReflectionHelper.getPrivateValue(BlockColors.class, (Object)blockColors, (String[])new String[]{"blockColorMap", "field_186725_a"});
        for (Block block : new Block[]{Blocks.field_150355_j, Blocks.field_150358_i}) {
            boolean customHandler;
            IBlockColor original = (IBlockColor)handlers.get(block.delegate);
            boolean bl = customHandler = original != null && !original.getClass().getName().startsWith("net.minecraft.client.renderer.color.BlockColors$");
            if (!customHandler || externalWaterColor != null) continue;
            externalWaterColor = original;
        }
    }

    public static int getWaterColor(IBlockAccess world, BlockPos pos) {
        int color;
        if (externalWaterColor != null && (color = externalWaterColor.func_186720_a(Blocks.field_150355_j.func_176223_P(), world, pos, 0)) != -1) {
            return color & 0xFFFFFF;
        }
        if (!modernWaterTextures) {
            return OptiFineWaterColorCompat.getColor(world, pos, BiomeColorHelper.func_180288_c((IBlockAccess)world, (BlockPos)pos));
        }
        return OptiFineWaterColorCompat.getColor(world, pos, ModernWaterRendering.getBiomeWaterColor(world, pos));
    }

    private static int getBiomeWaterColor(IBlockAccess world, BlockPos pos) {
        int red = 0;
        int green = 0;
        int blue = 0;
        BlockPos.MutableBlockPos sample = new BlockPos.MutableBlockPos();
        for (int x = -2; x <= 2; ++x) {
            for (int z = -2; z <= 2; ++z) {
                sample.func_181079_c(pos.func_177958_n() + x, pos.func_177956_o(), pos.func_177952_p() + z);
                Biome biome = world.func_180494_b((BlockPos)sample);
                int color = ModernWaterRendering.modernWaterColor(biome, biome.func_185361_o());
                red += color >> 16 & 0xFF;
                green += color >> 8 & 0xFF;
                blue += color & 0xFF;
            }
        }
        int samples = 25;
        int biomeColor = red / samples << 16 | green / samples << 8 | blue / samples;
        return biomeColor;
    }

    @SubscribeEvent
    public static void updateWaterVision(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
        if (player == null) {
            trackedPlayer = null;
            timeUnderwater = 0;
            return;
        }
        if (player != trackedPlayer) {
            trackedPlayer = player;
            timeUnderwater = 0;
        }
        timeUnderwater = ModernWaterRendering.isCameraInMaterial((Entity)player, Material.field_151586_h) ? MathHelper.func_76125_a((int)(timeUnderwater + (player.func_175149_v() ? 10 : 1)), (int)0, (int)600) : MathHelper.func_76125_a((int)(timeUnderwater - 10), (int)0, (int)600);
    }

    @SubscribeEvent
    public static void renderWaterFogDensity(EntityViewRenderEvent.FogDensity event) {
        Entity entity = event.getEntity();
        if (!ModernWaterRendering.isModernEnabled() || AquaAcrobaticsWaterCompat.isEnabled() || event.getState().func_185904_a() != Material.field_151586_h || !ModernWaterRendering.isCameraInMaterial(entity, Material.field_151586_h) || entity instanceof EntityPlayer && ((EntityPlayer)entity).func_70644_a(MobEffects.field_76440_q)) {
            return;
        }
        float vision = entity instanceof EntityPlayer ? ModernWaterRendering.waterVision((EntityPlayer)entity, true) : 0.0f;
        float density = 0.05f - vision * vision * 0.03f;
        if (BiomeDictionary.hasType((Biome)entity.field_70170_p.func_180494_b(entity.func_180425_c()), (BiomeDictionary.Type)BiomeDictionary.Type.SWAMP)) {
            density += 0.005f;
        }
        GlStateManager.func_187430_a((GlStateManager.FogMode)GlStateManager.FogMode.EXP2);
        event.setDensity(density);
        event.setCanceled(true);
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void renderWaterFogColor(EntityViewRenderEvent.FogColors event) {
        Entity entity = event.getEntity();
        if (!ModernWaterRendering.isModernEnabled() || AquaAcrobaticsWaterCompat.isEnabled()) {
            return;
        }
        if (event.getState().func_185904_a() != Material.field_151586_h || !ModernWaterRendering.isCameraInMaterial(entity, Material.field_151586_h) || !(entity instanceof EntityPlayer)) {
            fogAdjustTime = -1L;
            return;
        }
        EntityPlayer player = (EntityPlayer)entity;
        int biomeFogColor = ModernWaterRendering.fogColor(player.field_70170_p.func_180494_b(player.func_180425_c()));
        long now = System.nanoTime() / 1000000L;
        if (fogAdjustTime < 0L) {
            targetFogColor = biomeFogColor;
            previousFogColor = biomeFogColor;
            fogAdjustTime = now;
        }
        float progress = MathHelper.func_76131_a((float)((float)(now - fogAdjustTime) / 5000.0f), (float)0.0f, (float)1.0f);
        float red = ModernWaterRendering.lerp(progress, previousFogColor >> 16 & 0xFF, targetFogColor >> 16 & 0xFF);
        float green = ModernWaterRendering.lerp(progress, previousFogColor >> 8 & 0xFF, targetFogColor >> 8 & 0xFF);
        float blue = ModernWaterRendering.lerp(progress, previousFogColor & 0xFF, targetFogColor & 0xFF);
        if (targetFogColor != biomeFogColor) {
            targetFogColor = biomeFogColor;
            previousFogColor = MathHelper.func_76141_d((float)red) << 16 | MathHelper.func_76141_d((float)green) << 8 | MathHelper.func_76141_d((float)blue);
            fogAdjustTime = now;
        }
        float vision = ModernWaterRendering.waterVision(player, true);
        float brightness = Math.min(1.0f / Math.max(red /= 255.0f, 1.0E-4f), Math.min(1.0f / Math.max(green /= 255.0f, 1.0E-4f), 1.0f / Math.max(blue /= 255.0f, 1.0E-4f)));
        red = red * (1.0f - vision) + red * brightness * vision;
        green = green * (1.0f - vision) + green * brightness * vision;
        blue = blue * (1.0f - vision) + blue * brightness * vision;
        PotionEffect blindness = player.func_70660_b(MobEffects.field_76440_q);
        if (blindness != null) {
            float factor = blindness.func_76459_b() < 20 ? 1.0f - (float)blindness.func_76459_b() / 20.0f : 0.0f;
            factor *= factor;
            red *= factor;
            green *= factor;
            blue *= factor;
        }
        event.setRed(red);
        event.setGreen(green);
        event.setBlue(blue);
    }

    private static int modernWaterColor(Biome biome, int oldColor) {
        if (biome instanceof ModernWaterBiome) {
            return ((ModernWaterBiome)biome).getModernWaterColor();
        }
        ResourceLocation name = biome.getRegistryName();
        if (name != null && "minecraft".equals(name.func_110624_b())) {
            String path = name.func_110623_a();
            if ("swampland".equals(path) || "mutated_swampland".equals(path)) {
                return 6388580;
            }
            if ("frozen_ocean".equals(path) || "frozen_river".equals(path)) {
                return 3750089;
            }
        }
        return oldColor == 0xFFFFFF ? 4159204 : ModernWaterRendering.emulateLegacyColor(oldColor);
    }

    private static int fogColor(Biome biome) {
        String path;
        if (biome instanceof ModernWaterBiome) {
            return ((ModernWaterBiome)biome).getModernWaterFogColor();
        }
        ResourceLocation name = biome.getRegistryName();
        if (name != null && "minecraft".equals(name.func_110624_b()) && ("swampland".equals(path = name.func_110623_a()) || "mutated_swampland".equals(path))) {
            return 2302743;
        }
        return 329011;
    }

    private static int emulateLegacyColor(int color) {
        int red = (color >> 16 & 0xFF) * 43 / 255;
        int green = (color >> 8 & 0xFF) * 59 / 255;
        int blue = (color & 0xFF) * 244 / 255;
        return red << 16 | green << 8 | blue;
    }

    public static float conduitLightmapVision(EntityLivingBase entity) {
        return entity instanceof EntityPlayer && FFDPotions.hasConduitPower(entity) ? ModernWaterRendering.waterVision((EntityPlayer)entity, ModernWaterRendering.isCameraInMaterial((Entity)entity, Material.field_151586_h)) : 0.0f;
    }

    private static float waterVision(EntityPlayer player, boolean cameraInWater) {
        if (player != trackedPlayer || !cameraInWater) {
            return 0.0f;
        }
        if (timeUnderwater >= 600) {
            return 1.0f;
        }
        float initial = MathHelper.func_76131_a((float)((float)timeUnderwater / 100.0f), (float)0.0f, (float)1.0f);
        float remaining = timeUnderwater < 100 ? 0.0f : MathHelper.func_76131_a((float)(((float)timeUnderwater - 100.0f) / 500.0f), (float)0.0f, (float)1.0f);
        return initial * 0.6f + remaining * 0.4f;
    }

    private static float lerp(float amount, float start, float end) {
        return start + amount * (end - start);
    }

    static {
        targetFogColor = -1;
        previousFogColor = -1;
        fogAdjustTime = -1L;
    }
}

