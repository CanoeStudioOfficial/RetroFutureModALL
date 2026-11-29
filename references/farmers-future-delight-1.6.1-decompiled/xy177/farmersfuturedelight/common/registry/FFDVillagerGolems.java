/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockLeaves
 *  net.minecraft.block.BlockRailBase
 *  net.minecraft.block.BlockStainedGlass
 *  net.minecraft.block.BlockStainedGlassPane
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.monster.EntityEvoker
 *  net.minecraft.entity.monster.EntityIllusionIllager
 *  net.minecraft.entity.monster.EntityIronGolem
 *  net.minecraft.entity.monster.EntityVex
 *  net.minecraft.entity.monster.EntityVindicator
 *  net.minecraft.entity.monster.EntityZombie
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.init.Blocks
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.village.Village
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.event.ForgeEventFactory
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 *  net.minecraftforge.fml.common.eventhandler.Event$Result
 */
package xy177.farmersfuturedelight.common.registry;

import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockRailBase;
import net.minecraft.block.BlockStainedGlass;
import net.minecraft.block.BlockStainedGlassPane;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityEvoker;
import net.minecraft.entity.monster.EntityIllusionIllager;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.monster.EntityVex;
import net.minecraft.entity.monster.EntityVindicator;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.village.Village;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.common.eventhandler.Event;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.block.BlockCampfire;
import xy177.farmersfuturedelight.common.block.BlockConduit;
import xy177.farmersfuturedelight.common.block.BlockPowderSnow;
import xy177.farmersfuturedelight.common.block.BlockSweetBerryBush;
import xy177.farmersfuturedelight.common.entity.EntityDrowned;
import xy177.farmersfuturedelight.common.entity.EntityPillager;
import xy177.farmersfuturedelight.common.entity.EntityRavager;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDVillagerHomes;
import xy177.farmersfuturedelight.common.registry.FFDVillagerRoutines;

public final class FFDVillagerGolems {
    private static final String DETECTED_UNTIL = "farmers_future_delight:golem_detected_until";
    private static final String NEXT_SENSOR = "farmers_future_delight:golem_sensor_at";
    private static final String HOSTILE_UNTIL = "farmers_future_delight:hostile_until";

    private FFDVillagerGolems() {
    }

    public static void tick(EntityVillager villager) {
        NBTTagCompound data;
        boolean senseGolems;
        long now = villager.field_70170_p.func_82737_E();
        boolean bl = senseGolems = now >= (data = villager.getEntityData()).func_74763_f(NEXT_SENSOR);
        if (senseGolems) {
            data.func_74772_a(NEXT_SENSOR, now + 200L);
        }
        boolean hostile = false;
        for (EntityLivingBase nearby : villager.field_70170_p.func_72872_a(EntityLivingBase.class, villager.func_174813_aQ().func_186662_g(16.0))) {
            float range;
            if (!nearby.func_70089_S()) continue;
            if (senseGolems && nearby instanceof EntityIronGolem) {
                FFDVillagerGolems.remember(villager, now);
            }
            if (!((range = FFDVillagerGolems.hostileRange(nearby)) > 0.0f) || !(villager.func_70068_e((Entity)nearby) <= (double)(range * range)) || !villager.func_70685_l((Entity)nearby)) continue;
            hostile = true;
        }
        if (hostile) {
            data.func_74772_a(HOSTILE_UNTIL, now + 40L);
        }
        if (FFDVillagerGolems.isHostileNearby(villager)) {
            FFDVillagerHomes.wake(villager);
        }
        if (FFDVillagerRoutines.isPanicking(villager) && now % 100L < 20L) {
            FFDVillagerGolems.summon(villager, 3);
        }
    }

    public static boolean isHostileNearby(EntityVillager villager) {
        return villager.field_70170_p.func_82737_E() < villager.getEntityData().func_74763_f(HOSTILE_UNTIL);
    }

    private static float hostileRange(EntityLivingBase entity) {
        if (entity instanceof EntityPillager) {
            return 15.0f;
        }
        if (entity instanceof EntityRavager || entity instanceof EntityEvoker || entity instanceof EntityIllusionIllager) {
            return 12.0f;
        }
        if (entity instanceof EntityVindicator) {
            return 10.0f;
        }
        if (entity instanceof EntityZombie || entity instanceof EntityDrowned || entity instanceof EntityVex) {
            return 8.0f;
        }
        return 0.0f;
    }

    public static void summon(EntityVillager villager, int required) {
        EntityVillager candidate;
        long now = villager.field_70170_p.func_82737_E();
        if (!FFDVillagerGolems.wantsGolem(villager, now)) {
            return;
        }
        List nearby = villager.field_70170_p.func_72872_a(EntityVillager.class, villager.func_174813_aQ().func_186662_g(10.0));
        int eligible = 0;
        Iterator iterator = nearby.iterator();
        while (iterator.hasNext() && (!FFDVillagerGolems.wantsGolem(candidate = (EntityVillager)iterator.next(), now) || ++eligible < required)) {
        }
        if (eligible < required) {
            return;
        }
        BlockPos origin = villager.func_180425_c();
        block1: for (int attempt = 0; attempt < 10; ++attempt) {
            BlockPos floor;
            int offsetX = villager.func_70681_au().nextInt(17) - 8;
            int offsetZ = villager.func_70681_au().nextInt(17) - 8;
            BlockPos above = origin.func_177982_a(offsetX, 6, offsetZ);
            for (int offsetY = 6; offsetY >= -6 && villager.field_70170_p.func_175667_e(floor = above.func_177977_b()) && villager.field_70170_p.func_175723_af().func_177746_a(above); --offsetY) {
                IBlockState floorState = villager.field_70170_p.func_180495_p(floor);
                IBlockState aboveState = villager.field_70170_p.func_180495_p(above);
                if (FFDVillagerGolems.supportsGolem(floorState) && (aboveState.func_177230_c().isAir(aboveState, (IBlockAccess)villager.field_70170_p, above) || aboveState.func_185904_a().func_76224_d())) {
                    EntityIronGolem golem = new EntityIronGolem(villager.field_70170_p);
                    golem.func_70012_b((double)above.func_177958_n() + 0.5, (double)above.func_177956_o(), (double)above.func_177952_p() + 0.5, villager.func_70681_au().nextFloat() * 360.0f, 0.0f);
                    Event.Result permission = ForgeEventFactory.canEntitySpawn((EntityLiving)golem, (World)villager.field_70170_p, (float)((float)golem.field_70165_t), (float)((float)golem.field_70163_u), (float)((float)golem.field_70161_v), (boolean)false);
                    if (permission != Event.Result.DENY && FFDVillagerGolems.canSpawn(golem, above) && villager.field_70170_p.func_72838_d((Entity)golem)) {
                        for (EntityVillager candidate2 : nearby) {
                            FFDVillagerGolems.remember(candidate2, now);
                        }
                        return;
                    }
                    golem.func_70106_y();
                    continue block1;
                }
                above = floor;
            }
        }
    }

    private static boolean canSpawn(EntityIronGolem golem, BlockPos feet) {
        BlockPos floor = feet.func_177977_b();
        if (!golem.field_70170_p.func_175667_e(feet.func_177981_b(2)) || !golem.field_70170_p.func_180495_p(floor).isSideSolid((IBlockAccess)golem.field_70170_p, floor, EnumFacing.UP)) {
            return false;
        }
        for (int height = 0; height < 3; ++height) {
            BlockPos position = feet.func_177981_b(height);
            IBlockState state = golem.field_70170_p.func_180495_p(position);
            Block block = state.func_177230_c();
            IBlockState fluid = WaterloggedBlockApi.getFluidState((IBlockAccess)golem.field_70170_p, position);
            if (!state.func_185917_h() && !state.func_185897_m() && !(block instanceof BlockRailBase) && block != Blocks.field_150434_aF && block != Blocks.field_150480_ab && block != Blocks.field_150353_l && block != Blocks.field_150356_k && block != Blocks.field_189877_df && !(block instanceof BlockPowderSnow) && !(block instanceof BlockSweetBerryBush) && block != FFDItems.effectiveBlock((Block)FFDBlocks.WITHER_ROSE) && (!(block instanceof BlockCampfire) || !((Boolean)state.func_177229_b((IProperty)BlockCampfire.LIT)).booleanValue()) && (fluid == null || fluid.func_185904_a() != Material.field_151587_i && (height <= 0 || !fluid.func_185904_a().func_76224_d()))) continue;
            return false;
        }
        return golem.field_70170_p.func_72917_a(golem.func_174813_aQ(), (Entity)golem);
    }

    private static boolean wantsGolem(EntityVillager villager, long now) {
        NBTTagCompound data = villager.getEntityData();
        long slept = data.func_74763_f("farmers_future_delight:last_slept");
        return villager.getClass() == EntityVillager.class && villager.func_70089_S() && !villager.func_175446_cd() && data.func_150297_b("farmers_future_delight:last_slept", 99) && now >= slept && now - slept < 24000L && now >= data.func_74763_f(DETECTED_UNTIL);
    }

    private static void remember(EntityVillager villager, long now) {
        villager.getEntityData().func_74772_a(DETECTED_UNTIL, now + 599L);
    }

    private static boolean supportsGolem(IBlockState state) {
        Block block = state.func_177230_c();
        if (block instanceof BlockLeaves || block instanceof BlockStainedGlass || block instanceof BlockStainedGlassPane || block == Blocks.field_150321_G || block == Blocks.field_150434_aF || block == Blocks.field_150410_aZ || block == Blocks.field_150359_w || block == Blocks.field_150432_aD || block == Blocks.field_185778_de || block == Blocks.field_150335_W || block == Blocks.field_150426_aN || block == Blocks.field_150461_bJ || block == Blocks.field_180398_cJ || block instanceof BlockConduit) {
            return false;
        }
        return state.func_185904_a().func_76220_a() || block instanceof BlockPowderSnow;
    }

    public static int legacySpawnRoll(int roll, Village village) {
        if (roll != 0 || village.getClass() != Village.class) {
            return roll;
        }
        World world = (World)ObfuscationReflectionHelper.getPrivateValue(Village.class, (Object)village, (String)"field_75586_a");
        if (world == null || world.field_72995_K) {
            return roll;
        }
        AxisAlignedBB bounds = new AxisAlignedBB(village.func_180608_a()).func_72314_b((double)village.func_75568_b(), 4.0, (double)village.func_75568_b());
        List residents = world.func_72872_a(EntityVillager.class, bounds);
        if (residents.isEmpty()) {
            return roll;
        }
        for (EntityVillager resident : residents) {
            if (resident.getClass() == EntityVillager.class) continue;
            return roll;
        }
        return 1;
    }
}

