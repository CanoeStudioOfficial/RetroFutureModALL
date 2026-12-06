package com.canoestudio.retrofuturelushcave.spawning;

import com.canoestudio.retrofuturelushcave.RetroFutureLushCave;
import com.canoestudio.retrofuturelushcave.ModConfig;

import net.minecraft.block.Block;
import net.minecraft.block.BlockSand;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.passive.EntityRabbit;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.event.entity.living.LivingSpawnEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = RetroFutureLushCave.MOD_ID)
public final class SnowSpawns {

    private SnowSpawns() {
    }

    @SubscribeEvent(priority = EventPriority.LOW)
    public static void checkSpawn(LivingSpawnEvent.CheckSpawn event) {
        if (!ModConfig.changes.snowSpawns || event.getResult() != Event.Result.DEFAULT || event.getWorld().isRemote) {
            return;
        }
        EntityLiving mob = event.getEntityLiving() instanceof EntityLiving ? (EntityLiving) event.getEntityLiving() : null;
        if (mob == null || mob.getClass() != EntityRabbit.class && mob.getClass() != EntityWolf.class) {
            return;
        }
        if (canSpawnHere(mob)) {
            event.setResult(Event.Result.ALLOW);
        }
    }

    public static boolean extraBlock(EntityLiving mob, IBlockState below) {
        Block b = below.getBlock();
        if (b == Blocks.SNOW || b == Blocks.SNOW_LAYER) {
            return true;
        }
        // The tag's sand is plain sand; red sand is a block of its own since 1.13.
        return b == Blocks.SAND && mob instanceof EntityRabbit && below.getValue(BlockSand.VARIANT) == BlockSand.EnumType.SAND;
    }

    public static boolean canSpawnHere(EntityLiving mob) {
        BlockPos pos = new BlockPos(MathHelper.floor(mob.posX), MathHelper.floor(mob.getEntityBoundingBox().minY),
                MathHelper.floor(mob.posZ));
        IBlockState below = mob.world.getBlockState(pos.down());
        return extraBlock(mob, below) && mob.world.getLight(pos) > 8 && below.canEntitySpawn(mob)
                && mob.isNotColliding();
    }
}
