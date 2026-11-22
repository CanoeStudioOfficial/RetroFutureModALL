package com.canoestudio.retrofutureupdateaquatic.event;

import com.canoestudio.retrofuturemccore.api.entity.RetroPlayerClientHooks;
import com.canoestudio.retrofuturemccore.api.fluid.FluidloggedSupport;
import com.canoestudio.retrofutureupdateaquatic.RetroFutureUpdateAquatic;
import com.canoestudio.retrofutureupdateaquatic.block.BlockBubbleColumn;
import com.canoestudio.retrofutureupdateaquatic.block.ModBlocks;
import com.canoestudio.retrofutureupdateaquatic.client.sound.MovingSoundUnderwater;
import com.canoestudio.retrofutureupdateaquatic.sounds.ModSounds;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.client.event.InputUpdateEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;

/** Client input and sprint handling for the aquatic swimming API. */
@Mod.EventBusSubscriber(value = {Side.CLIENT}, modid = RetroFutureUpdateAquatic.ID)
public final class AquaticClientMovement {

    private static EntityPlayerSP trackedPlayer;
    private static MovingSoundUnderwater underwaterLoop;
    private static boolean wasUnderwater;
    private static boolean wasInBubbleColumn;

    private AquaticClientMovement() {
    }

    @SubscribeEvent
    public static void onInputUpdate(InputUpdateEvent event) {
        RetroPlayerClientHooks.updateSwimmingInput(event);
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        Minecraft minecraft = Minecraft.getMinecraft();
        EntityPlayerSP player = minecraft.player;
        if (player == null || minecraft.world == null) {
            reset(minecraft);
            return;
        }
        if (minecraft.isGamePaused()) {
            return;
        }
        if (trackedPlayer != player) {
            reset(minecraft);
            trackedPlayer = player;
        }
        RetroPlayerClientHooks.updateLocalPlayer(player);
        updateWaterSounds(minecraft, player);
        updateBubbleColumnSound(player);
    }

    private static void updateWaterSounds(Minecraft minecraft, EntityPlayerSP player) {
        boolean underwater = FluidloggedSupport.isEntityInWater(player)
            || player.isInsideOfMaterial(Material.WATER);
        if (!player.isSpectator()) {
            if (underwater && !wasUnderwater) {
                playAmbient(player, "ambient.underwater.enter");
                if (underwaterLoop != null) {
                    minecraft.getSoundHandler().stopSound(underwaterLoop);
                }
                underwaterLoop = new MovingSoundUnderwater(player,
                    ModSounds.aquatic("ambient.underwater.loop"), true);
                minecraft.getSoundHandler().playSound(underwaterLoop);
            } else if (!underwater && wasUnderwater) {
                playAmbient(player, "ambient.underwater.exit");
            }
        }
        wasUnderwater = underwater;
        if (underwater) {
            float chance = minecraft.world.rand.nextFloat();
            String addition = chance < 0.0001F ? "ambient.underwater.loop.additions.ultra_rare"
                : chance < 0.001F ? "ambient.underwater.loop.additions.rare"
                : chance < 0.01F ? "ambient.underwater.loop.additions" : null;
            if (addition != null) {
                minecraft.getSoundHandler().playSound(new MovingSoundUnderwater(player,
                    ModSounds.aquatic(addition), false));
            }
        }
    }

    private static void updateBubbleColumnSound(EntityPlayerSP player) {
        BlockPos pos = new BlockPos(player.posX, player.posY + 0.1D, player.posZ);
        boolean inBubbleColumn = player.world.getBlockState(pos).getBlock() == ModBlocks.BUBBLE_COLUMN;
        if (inBubbleColumn && !wasInBubbleColumn && !player.isSpectator()) {
            boolean drag = player.world.getBlockState(pos).getValue(BlockBubbleColumn.DRAG);
            SoundEvent sound = ModSounds.aquatic(drag
                ? "block.bubble_column.whirlpool_inside" : "block.bubble_column.upwards_inside");
            player.playSound(sound, 1.0F, 1.0F);
        }
        wasInBubbleColumn = inBubbleColumn;
    }

    private static void playAmbient(EntityPlayerSP player, String name) {
        player.world.playSound(player.posX, player.posY, player.posZ, ModSounds.aquatic(name),
            SoundCategory.AMBIENT, 1.0F, 1.0F, false);
    }

    private static void reset(Minecraft minecraft) {
        if (underwaterLoop != null) {
            minecraft.getSoundHandler().stopSound(underwaterLoop);
        }
        trackedPlayer = null;
        underwaterLoop = null;
        wasUnderwater = false;
        wasInBubbleColumn = false;
    }
}
