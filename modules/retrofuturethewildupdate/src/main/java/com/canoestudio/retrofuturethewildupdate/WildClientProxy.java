package com.canoestudio.retrofuturethewildupdate;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockWall;
import net.minecraft.client.renderer.block.statemap.StateMap;
import net.minecraft.item.Item;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.event.GuiOpenEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.world.biome.BiomeColorHelper;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.client.event.ColorHandlerEvent;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.relauncher.Side;
import com.canoestudio.retrofuturethewildupdate.client.render.RenderAllay;
import com.canoestudio.retrofuturethewildupdate.client.render.RenderFrog;
import com.canoestudio.retrofuturethewildupdate.client.render.RenderFutureBoat;
import com.canoestudio.retrofuturethewildupdate.client.render.RenderTadpole;
import com.canoestudio.retrofuturethewildupdate.client.render.RenderWarden;
import com.canoestudio.retrofuturethewildupdate.client.DarknessClientEffects;
import com.canoestudio.retrofuturethewildupdate.client.particle.ParticleSculk;
import com.canoestudio.retrofuturethewildupdate.client.particle
        .ParticleWildVibration;
import com.canoestudio.retrofuturecore.api.WaterloggedBlockApi;
import com.canoestudio.retrofuturethewildupdate.block.WildMangroveLeaves;
import com.canoestudio.retrofuturethewildupdate.block.WildMangrovePropagule;
import com.canoestudio.retrofuturethewildupdate.block.WildMangroveRoots;
import com.canoestudio.retrofuturethewildupdate.block.WildSculkShriekerBlock;
import com.canoestudio.retrofuturethewildupdate.block.WildSculkVeinBlock;
import com.canoestudio.retrofuturethewildupdate.common.entity.EntityAllay;
import com.canoestudio.retrofuturethewildupdate.common.entity.EntityFrog;
import com.canoestudio.retrofuturethewildupdate.common.entity.EntityChestBoat;
import com.canoestudio.retrofuturethewildupdate.common.entity.EntityFutureBoat;
import com.canoestudio.retrofuturethewildupdate.common.entity.EntityTadpole;
import com.canoestudio.retrofuturethewildupdate.common.entity.EntityWarden;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID, value = Side.CLIENT)
public final class WildClientProxy extends WildCommonProxy {
    private static final int MANGROVE_LEAVES_COLOR = 9619016;

    public WildClientProxy() {
    }

    @Override
    public void preInit(FMLPreInitializationEvent event) {
        super.preInit(event);
        DarknessClientEffects.install();
        RenderingRegistry.registerEntityRenderingHandler(EntityAllay.class,
                RenderAllay::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityFrog.class,
                RenderFrog::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityTadpole.class,
                RenderTadpole::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityWarden.class,
                RenderWarden::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityFutureBoat.class,
                RenderFutureBoat::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityChestBoat.class,
                RenderFutureBoat::new);
    }

    @SubscribeEvent
    public static void registerModels(ModelRegistryEvent event) {
        ModelLoader.setCustomStateMapper(WildBlocks.MANGROVE_DOOR,
                new StateMap.Builder().ignore(BlockDoor.POWERED).build());
        ModelLoader.setCustomStateMapper(WildBlocks.MANGROVE_FENCE_GATE,
                new StateMap.Builder().ignore(BlockFenceGate.POWERED).build());
        ModelLoader.setCustomStateMapper(WildBlocks.MANGROVE_SLAB,
                new StateMap.Builder().ignore(WildBlockTypes.WildSlab.VARIANT).build());
        ModelLoader.setCustomStateMapper(WildBlocks.MUD_BRICK_SLAB,
                new StateMap.Builder().ignore(WildBlockTypes.WildSlab.VARIANT).build());
        ModelLoader.setCustomStateMapper(WildBlocks.MUD_BRICK_WALL,
                new StateMap.Builder().ignore(
                        com.canoestudio.retrofuturecore.common.block
                                .BlockModernWall.WATERLOGGED).build());
        ModelLoader.setCustomStateMapper(WildBlocks.MANGROVE_LEAVES,
                new StateMap.Builder().ignore(BlockLeaves.DECAYABLE,
                        BlockLeaves.CHECK_DECAY,
                        WildMangroveLeaves.WATERLOGGED).build());
        ModelLoader.setCustomStateMapper(WildBlocks.MANGROVE_PROPAGULE,
                new StateMap.Builder().ignore(
                        WildMangrovePropagule.WATERLOGGED).build());
        ModelLoader.setCustomStateMapper(WildBlocks.MANGROVE_ROOTS,
                new StateMap.Builder().ignore(
                        WildMangroveRoots.WATERLOGGED).build());
        ModelLoader.setCustomStateMapper(WildBlocks.SCULK_SENSOR,
                new StateMap.Builder().ignore(
                        WaterloggedBlockApi.UNIVERSAL_WATERLOGGED).build());
        ModelLoader.setCustomStateMapper(WildBlocks.CALIBRATED_SCULK_SENSOR,
                new StateMap.Builder().ignore(
                        WaterloggedBlockApi.UNIVERSAL_WATERLOGGED).build());
        ModelLoader.setCustomStateMapper(WildBlocks.SCULK_SHRIEKER,
                new StateMap.Builder().ignore(
                        WildSculkShriekerBlock.SHRIEKING,
                        WaterloggedBlockApi.UNIVERSAL_WATERLOGGED).build());
        for (WildSculkVeinBlock vein : WildBlocks.SCULK_VEINS) {
            ModelLoader.setCustomStateMapper(vein,
                    new StateMap.Builder().ignore(
                            WaterloggedBlockApi.UNIVERSAL_WATERLOGGED).build());
        }
        for (Item item : WildItems.all()) {
            if (item.getRegistryName() != null) {
                ModelLoader.setCustomModelResourceLocation(item, 0,
                        new ModelResourceLocation(item.getRegistryName(), "inventory"));
            }
        }
    }

    @SubscribeEvent
    public static void openRiddenChestBoat(GuiOpenEvent event) {
        Minecraft minecraft = Minecraft.getMinecraft();
        if (event.getGui() instanceof GuiInventory
                && minecraft.currentScreen == null
                && minecraft.player != null
                && minecraft.player.getRidingEntity()
                        instanceof EntityChestBoat) {
            event.setCanceled(true);
            WildNetwork.openChestBoatInventory();
        }
    }

    @SubscribeEvent
    public static void stitchParticles(TextureStitchEvent.Pre event) {
        TextureMap map = event.getMap();
        ParticleSculk.stitchSprites(map);
        ParticleWildVibration.stitchSprites(map);
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void registerBlockColors(ColorHandlerEvent.Block event) {
        event.getBlockColors().registerBlockColorHandler(
                (state, world, pos, tintIndex) -> {
                    if (tintIndex != 0) return 0xFFFFFF;
                    return world == null || pos == null
                            ? MANGROVE_LEAVES_COLOR
                            : BiomeColorHelper.getFoliageColorAtPos(
                                    world, pos);
                }, WildBlocks.MANGROVE_LEAVES);
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void registerItemColors(ColorHandlerEvent.Item event) {
        Item leaves = Item.getItemFromBlock(WildBlocks.MANGROVE_LEAVES);
        if (leaves != null) {
            event.getItemColors().registerItemColorHandler(
                    (stack, tintIndex) -> tintIndex == 0
                            ? MANGROVE_LEAVES_COLOR : 0xFFFFFF,
                    leaves);
        }
    }

    @Override
    public void handleSculkParticles(int dimension, BlockPos pos,
                                     int effect) {
        Minecraft client = Minecraft.getMinecraft();
        client.addScheduledTask(() -> {
            if (client.world != null
                    && client.world.provider.getDimension() == dimension) {
                ParticleSculk.spawn(client, pos, effect);
            }
        });
    }

    @Override
    public void handleSonicBoom(int dimension, Vec3d start,
                                Vec3d direction) {
        Minecraft client = Minecraft.getMinecraft();
        client.addScheduledTask(() -> {
            if (client.world != null
                    && client.world.provider.getDimension() == dimension) {
                ParticleSculk.spawnSonicBoom(client, start, direction);
            }
        });
    }

    @Override
    public void handleVibration(int dimension, Vec3d origin,
                                BlockPos target, int ticks) {
        Minecraft client = Minecraft.getMinecraft();
        client.addScheduledTask(() -> {
            if (client.world != null
                    && client.world.provider.getDimension() == dimension) {
                client.effectRenderer.addEffect(
                        new ParticleWildVibration(client.world, origin,
                                new Vec3d(target.getX() + 0.5D,
                                        target.getY() + 0.5D,
                                        target.getZ() + 0.5D),
                                ticks));
            }
        });
    }

    @Override
    public void handleLastDeathLocation(int dimension, BlockPos pos) {
        Minecraft client = Minecraft.getMinecraft();
        client.addScheduledTask(
                () -> com.canoestudio.retrofuturethewildupdate.item
                        .WildRecoveryCompass.applySyncedDeath(
                                client.player, dimension, pos));
    }
}
