/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Biomes
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.village.Village
 *  net.minecraft.world.DifficultyInstance
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraftforge.event.ForgeEventFactory
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.Event$Result
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.common.gameevent.TickEvent$WorldTickEvent
 *  net.minecraftforge.fml.relauncher.Side
 */
package xy177.farmersfuturedelight.common;

import java.util.ArrayList;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Biomes;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.village.Village;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import xy177.farmersfuturedelight.common.entity.EntityCat;
import xy177.farmersfuturedelight.common.registry.FFDEntities;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDCatSpawner {
    private static final int SPAWN_INTERVAL_TICKS = 1200;
    private static final int VILLAGE_RADIUS = 48;
    private static final int MAX_VILLAGE_CATS = 5;

    private FFDCatSpawner() {
    }

    @SubscribeEvent
    public static void onWorldTick(TickEvent.WorldTickEvent event) {
        boolean hutSpawn;
        if (event.side != Side.SERVER || event.phase != TickEvent.Phase.END || !(event.world instanceof WorldServer) || !FFDEntities.isLocalCatEnabled()) {
            return;
        }
        WorldServer world = (WorldServer)event.world;
        if (world.field_73011_w.getDimension() != 0 || !world.func_82736_K().func_82766_b("doMobSpawning") || world.func_82737_E() % 1200L != 0L) {
            return;
        }
        ArrayList<EntityPlayer> players = new ArrayList<EntityPlayer>();
        for (EntityPlayer player : world.field_73010_i) {
            if (player.func_175149_v()) continue;
            players.add(player);
        }
        if (players.isEmpty()) {
            return;
        }
        EntityPlayer player = (EntityPlayer)players.get(world.field_73012_v.nextInt(players.size()));
        int offsetX = (8 + world.field_73012_v.nextInt(24)) * (world.field_73012_v.nextBoolean() ? -1 : 1);
        int offsetZ = (8 + world.field_73012_v.nextInt(24)) * (world.field_73012_v.nextBoolean() ? -1 : 1);
        BlockPos spawnPos = player.func_180425_c().func_177982_a(offsetX, 0, offsetZ);
        if (!world.func_175648_a(spawnPos, 10, false)) {
            return;
        }
        Village village = world.func_175714_ae().func_176056_a(spawnPos, 2);
        boolean closeToVillage = village != null;
        boolean villageSpawn = closeToVillage && village.func_75567_c() > 4;
        boolean bl = hutSpawn = !closeToVillage && world.func_180494_b(spawnPos) == Biomes.field_76780_h && world.func_72863_F().func_193413_a((World)world, "Temple", spawnPos);
        if (!villageSpawn && !hutSpawn) {
            return;
        }
        AxisAlignedBB villageArea = new AxisAlignedBB(spawnPos).func_72314_b(villageSpawn ? 48.0 : 16.0, 8.0, villageSpawn ? 48.0 : 16.0);
        int nearbyCats = world.func_72872_a(EntityCat.class, villageArea).size();
        if (villageSpawn && nearbyCats >= 5 || hutSpawn && nearbyCats > 0) {
            return;
        }
        EntityCat cat = new EntityCat((World)world);
        cat.func_70012_b((double)spawnPos.func_177958_n() + 0.5, spawnPos.func_177956_o(), (double)spawnPos.func_177952_p() + 0.5, 0.0f, 0.0f);
        Event.Result spawnResult = ForgeEventFactory.canEntitySpawn((EntityLiving)cat, (World)world, (float)((float)cat.field_70165_t), (float)((float)cat.field_70163_u), (float)((float)cat.field_70161_v), (boolean)false);
        if (spawnResult == Event.Result.DENY || spawnResult == Event.Result.DEFAULT && !cat.func_70058_J()) {
            return;
        }
        DifficultyInstance difficulty = world.func_175649_E(spawnPos);
        cat.func_180482_a(difficulty, null);
        if (hutSpawn) {
            cat.func_110163_bv();
        }
        world.func_72838_d((Entity)cat);
    }
}

