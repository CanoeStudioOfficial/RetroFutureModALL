package com.canoestudio.retrofuturelushcave.spawning;

import com.canoestudio.retrofuturelushcave.RetroFutureLushCave;
import com.canoestudio.retrofuturelushcave.ModConfig;

import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.monster.EntityHusk;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntityStray;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.DimensionType;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.living.LivingSpawnEvent;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

@Mod.EventBusSubscriber(modid = RetroFutureLushCave.MOD_ID)
public final class SpawnLight {

    private SpawnLight() {
    }

    private static final ConcurrentHashMap<Class<?>, Boolean> USES_VANILLA_LIGHT = new ConcurrentHashMap<Class<?>, Boolean>();

    @SubscribeEvent(priority = EventPriority.LOW)
    public static void checkSpawn(LivingSpawnEvent.CheckSpawn event) {
        if (!ModConfig.changes.monsterSpawnLight || event.getResult() != Event.Result.DEFAULT
                || !(event.getEntityLiving() instanceof EntityMob)) {
            return;
        }
        EntityMob mob = (EntityMob) event.getEntityLiving();
        if (!applies(mob) || mob.world.isRemote) {
            return;
        }
        if (mob.world.provider.getDimensionType() == DimensionType.NETHER && wildUpdateOwnsNether()) {
            return;
        }
        event.setResult(canSpawnHere(mob) ? Event.Result.ALLOW : Event.Result.DENY);
    }

    public static boolean applies(EntityMob mob) {
        Class<?> c = mob.getClass();
        Boolean known = USES_VANILLA_LIGHT.get(c);
        if (known == null) {
            known = usesVanillaLight(c);
            USES_VANILLA_LIGHT.put(c, known);
        }
        return known;
    }

    private static boolean usesVanillaLight(Class<?> c) {
        for (Class<?> k = c; k != EntityMob.class && k != null; k = k.getSuperclass()) {
            if (declares(k, "isValidLightLevel", "func_70814_o")) {
                return false;
            }
            if (declares(k, "getCanSpawnHere", "func_70601_bi") && k != EntityHusk.class && k != EntityStray.class) {
                return false;
            }
        }
        return true;
    }

    private static boolean declares(Class<?> k, String mcp, String srg) {
        try {
            for (Method m : k.getDeclaredMethods()) {
                if (m.getParameterTypes().length == 0 && m.getReturnType() == boolean.class
                        && (mcp.equals(m.getName()) || srg.equals(m.getName()))) {
                    return true;
                }
            }
        } catch (Throwable t) {
            // A class whose methods cannot be listed (a missing optional dependency): leave it as 1.12.2 has it.
            return true;
        }
        return false;
    }

    public static boolean canSpawnHere(EntityMob mob) {
        World world = mob.world;
        BlockPos pos = new BlockPos(mob.posX, mob.getEntityBoundingBox().minY, mob.posZ);
        if (world.getDifficulty() == EnumDifficulty.PEACEFUL) {
            return false;
        }
        if (!isDarkEnoughToSpawn(world, pos, mob.getRNG(), world.isThundering())) {
            return false;
        }
        IBlockState below = world.getBlockState(new BlockPos(mob).down());
        if (!below.canEntitySpawn(mob)) {
            return false;
        }
        if (((EntityCreature) mob).getBlockPathWeight(pos) < 0.0F) {
            return false;
        }
        if ((mob instanceof EntityHusk || mob instanceof EntityStray) && !world.canSeeSky(new BlockPos(mob))) {
            return false;
        }
        return mob.isNotColliding();
    }

    public static boolean isDarkEnoughToSpawn(World world, BlockPos pos, Random random, boolean thundering) {
        if (world.getLightFor(EnumSkyBlock.SKY, pos) > random.nextInt(32)) {
            return false;
        }
        if (world.getLightFor(EnumSkyBlock.BLOCK, pos) > 0) {
            return false;
        }
        return rawBrightness(world, pos, thundering) <= random.nextInt(8);
    }

    static int rawBrightness(World world, BlockPos pos, boolean thundering) {
        if (!thundering) {
            return world.getLight(pos, false);
        }
        int darken = world.getSkylightSubtracted();
        world.setSkylightSubtracted(10);
        try {
            return world.getLight(pos, false);
        } finally {
            world.setSkylightSubtracted(darken);
        }
    }

    // ------------------------------------------------------------------------------------------
    // Wild Update Backport's Nether rule.

    private static Field wildChanges;
    private static Field wildEnabled;
    private static Field wildNetherLight;
    private static boolean wildLooked;

    public static boolean wildUpdateOwnsNether() {
        if (!Loader.isModLoaded("retrofuturethewildupdate")) {
            return false;
        }
        try {
            if (!wildLooked) {
                wildLooked = true;
                Class<?> config = Class.forName("com.canoestudio.retrofuturethewildupdate.ModConfig");
                wildChanges = config.getField("changes");
                Class<?> changes = wildChanges.getType();
                wildEnabled = changes.getField("enabled");
                wildNetherLight = changes.getField("netherSpawnLight");
            }
            if (wildChanges == null) {
                return true;
            }
            Object changes = wildChanges.get(null);
            return wildEnabled.getBoolean(changes) && wildNetherLight.getBoolean(changes);
        } catch (Exception e) {
            // Its settings could not be read: the Nether stays Wild Update's, so the two never both apply.
            wildChanges = null;
            RetroFutureLushCave.LOGGER.warn("Wild Update Backport's Nether spawn light setting is not readable; its Nether keeps its own rule.", e);
            return true;
        }
    }
}
