/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAITasks$EntityAITaskEntry
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraft.world.storage.loot.LootContext
 *  net.minecraft.world.storage.loot.LootContext$Builder
 *  net.minecraftforge.event.entity.EntityJoinWorldEvent
 *  net.minecraftforge.event.entity.living.LivingEvent$LivingUpdateEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package xy177.farmersfuturedelight.common.raid;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAITasks;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.WorldServer;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xy177.farmersfuturedelight.common.entity.ai.EntityAIVillagerHeroGift;
import xy177.farmersfuturedelight.common.entity.ai.EntityAIVillagerRaidResponse;
import xy177.farmersfuturedelight.common.raid.FFDRaidManager;
import xy177.farmersfuturedelight.common.registry.FFDModernVillagerTrades;
import xy177.farmersfuturedelight.common.registry.FFDProfessionWorkstations;
import xy177.farmersfuturedelight.common.registry.FFDVillagerBedIndex;
import xy177.farmersfuturedelight.common.registry.FFDVillagerHomes;
import xy177.farmersfuturedelight.common.registry.FFDVillagerRestocking;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDRaidVillagers {
    private static final String HEARD_BELL_TAG = "farmers_future_delight:heard_bell_time";

    private FFDRaidVillagers() {
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onJoin(EntityJoinWorldEvent event) {
        if (event.getWorld().field_72995_K || event.getEntity().getClass() != EntityVillager.class) {
            return;
        }
        EntityVillager villager = (EntityVillager)event.getEntity();
        for (EntityAITasks.EntityAITaskEntry task : villager.field_70714_bg.field_75782_a) {
            if (!(task.field_75733_a instanceof EntityAIVillagerRaidResponse)) continue;
            return;
        }
        villager.field_70714_bg.func_75776_a(2, (EntityAIBase)new EntityAIVillagerRaidResponse(villager));
        villager.field_70714_bg.func_75776_a(3, (EntityAIBase)new EntityAIVillagerHeroGift(villager));
    }

    @SubscribeEvent
    public static void onVillagerTick(LivingEvent.LivingUpdateEvent event) {
        if (event.getEntityLiving().getClass() != EntityVillager.class) {
            return;
        }
        EntityVillager villager = (EntityVillager)event.getEntityLiving();
        if (!(villager.field_70170_p instanceof WorldServer) || !villager.func_70089_S() || villager.func_175446_cd()) {
            return;
        }
        WorldServer world = (WorldServer)villager.field_70170_p;
        if (villager.func_70681_au().nextInt(100) != 0 || !FFDRaidManager.hasActiveRaid(world, villager.func_180425_c())) {
            return;
        }
        double spread = (double)villager.field_70130_N * 0.5;
        world.func_175739_a(EnumParticleTypes.WATER_SPLASH, villager.field_70165_t, villager.field_70163_u + 1.0 + (double)villager.field_70131_O * 0.5, villager.field_70161_v, 5, spread, (double)villager.field_70131_O * 0.25, spread, 0.02, new int[0]);
    }

    public static void heardBell(EntityVillager villager, long now) {
        if (villager.getClass() == EntityVillager.class) {
            villager.getEntityData().func_74772_a(HEARD_BELL_TAG, now);
        }
    }

    public static boolean hasHeardBell(EntityVillager villager) {
        if (!villager.getEntityData().func_150297_b(HEARD_BELL_TAG, 99)) {
            return false;
        }
        if (villager.field_70170_p.func_82737_E() >= villager.getEntityData().func_74763_f(HEARD_BELL_TAG) + 300L) {
            villager.getEntityData().func_82580_o(HEARD_BELL_TAG);
            return false;
        }
        return true;
    }

    public static BlockPos findHidingPlace(EntityVillager villager, int radius, int closeEnough) {
        WorldServer world = (WorldServer)villager.field_70170_p;
        BlockPos origin = villager.func_180425_c();
        ArrayList<BlockPos> candidates = new ArrayList<BlockPos>();
        for (int chunkX = origin.func_177958_n() - radius >> 4; chunkX <= origin.func_177958_n() + radius >> 4; ++chunkX) {
            for (int chunkZ = origin.func_177952_p() - radius >> 4; chunkZ <= origin.func_177952_p() + radius >> 4; ++chunkZ) {
                Chunk chunk = world.func_72863_F().func_186026_b(chunkX, chunkZ);
                if (chunk == null) continue;
                for (BlockPos position : FFDVillagerBedIndex.getBeds(world, chunk)) {
                    IBlockState state;
                    if (origin.func_177951_i((Vec3i)position) > (double)radius * (double)radius || !FFDVillagerHomes.isBedHead(state = chunk.func_177435_g(position))) continue;
                    if (villager.func_174831_c(position) < (double)closeEnough * (double)closeEnough) {
                        return position;
                    }
                    candidates.add(position);
                }
            }
        }
        if (!candidates.isEmpty()) {
            return (BlockPos)candidates.get(villager.func_70681_au().nextInt(candidates.size()));
        }
        return FFDVillagerHomes.getHome(villager);
    }

    public static List<ItemStack> gifts(EntityVillager villager, EntityPlayer player) {
        if (!(villager.field_70170_p instanceof WorldServer)) {
            return Collections.emptyList();
        }
        String profession = null;
        if (FFDVillagerRestocking.isManaged(villager) && !FFDProfessionWorkstations.isProfessionUnassigned(villager)) {
            profession = FFDModernVillagerTrades.getModernProfession(villager);
        }
        String name = villager.func_70631_g_() ? "baby" : (profession == null ? "unemployed" : profession);
        ResourceLocation table = new ResourceLocation("farmers_future_delight", "gameplay/hero_of_the_village/" + name + "_gift");
        WorldServer world = (WorldServer)villager.field_70170_p;
        LootContext context = new LootContext.Builder(world).func_186472_a((Entity)villager).func_186470_a(player).func_186469_a(player.func_184817_da()).func_186471_a();
        return world.func_184146_ak().func_186521_a(table).func_186462_a(villager.func_70681_au(), context);
    }
}

