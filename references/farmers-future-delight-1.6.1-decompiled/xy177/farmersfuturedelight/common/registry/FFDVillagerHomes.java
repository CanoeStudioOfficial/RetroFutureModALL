/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.BlockBed
 *  net.minecraft.block.BlockBed$EnumPartType
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.pathfinding.Path
 *  net.minecraft.pathfinding.PathPoint
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.chunk.Chunk
 */
package xy177.farmersfuturedelight.common.registry;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import javax.annotation.Nullable;
import net.minecraft.block.BlockBed;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.pathfinding.Path;
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.chunk.Chunk;
import xy177.farmersfuturedelight.common.registry.FFDVillagerBedIndex;
import xy177.farmersfuturedelight.common.registry.FFDVillagerTypes;
import xy177.farmersfuturedelight.common.registry.FFDWorkstationData;

public final class FFDVillagerHomes {
    public static final String HOME_TAG = "farmers_future_delight:home";
    public static final String SLEEPING_TAG = "farmers_future_delight:sleeping";
    public static final String LAST_SLEPT_TAG = "farmers_future_delight:last_slept";
    public static final String LAST_WOKEN_TAG = "farmers_future_delight:last_woken";
    private static final Map<EntityVillager, Map<BlockPos, Long>> FAILED_PATHS = new WeakHashMap<EntityVillager, Map<BlockPos, Long>>();

    private FFDVillagerHomes() {
    }

    @Nullable
    public static BlockPos getHome(EntityVillager villager) {
        NBTTagCompound home = villager.getEntityData().func_74775_l(HOME_TAG);
        if (!home.func_150297_b("position", 99) || home.func_74762_e("dimension") != villager.field_71093_bK) {
            return null;
        }
        return BlockPos.func_177969_a((long)home.func_74763_f("position"));
    }

    public static boolean validateHome(EntityVillager villager) {
        BlockPos home = FFDVillagerHomes.getHome(villager);
        if (home == null) {
            return false;
        }
        if (!villager.field_70170_p.func_175667_e(home)) {
            return true;
        }
        if (FFDVillagerHomes.isBedHead(villager.field_70170_p.func_180495_p(home)) && FFDVillagerHomes.homes(villager).claim(home, villager.func_110124_au())) {
            return true;
        }
        FFDVillagerHomes.release(villager);
        return false;
    }

    public static boolean bind(EntityVillager villager, BlockPos bed) {
        if (!(villager.field_70170_p.func_175667_e(bed) && FFDVillagerHomes.isBedHead(villager.field_70170_p.func_180495_p(bed)) && FFDVillagerHomes.homes(villager).claim(bed, villager.func_110124_au()))) {
            return false;
        }
        BlockPos old = FFDVillagerHomes.getHome(villager);
        if (old != null && !old.equals((Object)bed)) {
            FFDVillagerHomes.homes(villager).release(old, villager.func_110124_au());
        }
        NBTTagCompound home = new NBTTagCompound();
        home.func_74768_a("dimension", villager.field_71093_bK);
        home.func_74772_a("position", bed.func_177986_g());
        villager.getEntityData().func_74782_a(HOME_TAG, (NBTBase)home);
        if (!bed.equals((Object)old)) {
            villager.field_70170_p.func_72960_a((Entity)villager, (byte)14);
        }
        return true;
    }

    public static boolean wakeSleepingVillager(World world, BlockPos position) {
        BlockPos head;
        if (world.field_72995_K || !world.func_175667_e(position)) {
            return false;
        }
        IBlockState bed = world.func_180495_p(position);
        if (!(bed.func_177230_c() instanceof BlockBed)) {
            return false;
        }
        BlockPos blockPos = head = bed.func_177229_b((IProperty)BlockBed.field_176472_a) == BlockBed.EnumPartType.HEAD ? position : position.func_177972_a((EnumFacing)bed.func_177229_b((IProperty)BlockBed.field_185512_D));
        if (!world.func_175667_e(head) || !FFDVillagerHomes.isBedHead(world.func_180495_p(head))) {
            return false;
        }
        Iterator iterator = world.func_175647_a(EntityVillager.class, new AxisAlignedBB(head), entity -> entity.func_70089_S() && FFDVillagerHomes.isSleeping(entity) && head.equals((Object)FFDVillagerHomes.getHome(entity))).iterator();
        if (iterator.hasNext()) {
            EntityVillager villager = (EntityVillager)iterator.next();
            FFDVillagerHomes.wake(villager);
            FFDVillagerTypes.sync(villager);
            return true;
        }
        return false;
    }

    @Nullable
    public static BlockPos findVacantBed(EntityVillager villager) {
        return FFDVillagerHomes.findVacantBed(villager, false);
    }

    @Nullable
    public static BlockPos findVacantBed(EntityVillager villager, boolean requireUnclaimed) {
        WorldServer world = (WorldServer)villager.field_70170_p;
        BlockPos origin = villager.func_180425_c();
        ArrayList<BlockPos> candidates = new ArrayList<BlockPos>();
        long now = world.func_82737_E();
        Map failures = FAILED_PATHS.computeIfAbsent(villager, key -> new HashMap());
        failures.values().removeIf(expires -> expires <= now);
        for (int chunkX = origin.func_177958_n() - 48 >> 4; chunkX <= origin.func_177958_n() + 48 >> 4; ++chunkX) {
            for (int chunkZ = origin.func_177952_p() - 48 >> 4; chunkZ <= origin.func_177952_p() + 48 >> 4; ++chunkZ) {
                Chunk chunk = world.func_72863_F().func_186026_b(chunkX, chunkZ);
                if (chunk == null) continue;
                for (BlockPos position : FFDVillagerBedIndex.getBeds(world, chunk)) {
                    if (origin.func_177951_i((Vec3i)position) > 2304.0 || failures.containsKey(position) || (!requireUnclaimed ? FFDVillagerHomes.homes(villager).isClaimedByOther(position, villager.func_110124_au()) : FFDVillagerHomes.homes(villager).isClaimed(position))) continue;
                    IBlockState state = chunk.func_177435_g(position);
                    if (!FFDVillagerHomes.isBedHead(state) || ((Boolean)state.func_177229_b((IProperty)BlockBed.field_176471_b)).booleanValue()) continue;
                    candidates.add(position);
                }
            }
        }
        candidates.sort(Comparator.comparingDouble(arg_0 -> ((EntityVillager)villager).func_174831_c(arg_0)));
        for (int index = 0; index < Math.min(5, candidates.size()); ++index) {
            BlockPos candidate = (BlockPos)candidates.get(index);
            if (FFDVillagerHomes.canReach(villager, candidate, 1.5)) {
                return candidate;
            }
            failures.put(candidate, now + 40L + (long)villager.func_70681_au().nextInt(361));
        }
        return null;
    }

    public static boolean canReach(EntityVillager villager, BlockPos position, double range) {
        double offsetZ;
        double offsetY;
        if (!FFDVillagerHomes.canNavigate(villager, position)) {
            return false;
        }
        Path path = villager.func_70661_as().func_179680_a(position);
        if (path == null || path.func_75870_c() == null) {
            return false;
        }
        PathPoint end = path.func_75870_c();
        double offsetX = end.field_75839_a - position.func_177958_n();
        return offsetX * offsetX + (offsetY = (double)(end.field_75837_b - position.func_177956_o())) * offsetY + (offsetZ = (double)(end.field_75838_c - position.func_177952_p())) * offsetZ <= range * range;
    }

    public static boolean canNavigate(EntityVillager villager, BlockPos position) {
        int radius = (int)(villager.func_70661_as().func_111269_d() + 8.0f);
        BlockPos origin = villager.func_180425_c();
        return villager.field_70170_p.func_175667_e(position) && villager.field_70170_p.func_175707_a(origin.func_177982_a(-radius, -radius, -radius), origin.func_177982_a(radius, radius, radius));
    }

    public static boolean isSleeping(EntityVillager villager) {
        return villager.getEntityData().func_74767_n(SLEEPING_TAG);
    }

    public static void clientPose(EntityVillager villager) {
        if (!villager.field_70170_p.field_72995_K || villager.getClass() != EntityVillager.class) {
            return;
        }
        boolean sleeping = FFDVillagerHomes.isSleeping(villager);
        boolean wasSleeping = villager.getEntityData().func_74767_n("farmers_future_delight:client_sleeping");
        if (!sleeping && !wasSleeping) {
            return;
        }
        villager.getEntityData().func_74757_a("farmers_future_delight:client_sleeping", sleeping);
        float scale = villager.func_70631_g_() ? 0.5f : 1.0f;
        villager.field_70130_N = sleeping ? 0.2f : 0.6f * scale;
        villager.field_70131_O = sleeping ? 0.2f : 1.95f * scale;
        villager.func_70107_b(villager.field_70165_t, villager.field_70163_u, villager.field_70161_v);
    }

    public static void abandonUnreachableHome(EntityVillager villager, BlockPos position) {
        if (!position.equals((Object)FFDVillagerHomes.getHome(villager)) || FFDVillagerHomes.isSleeping(villager) || !FFDVillagerHomes.canNavigate(villager, position)) {
            return;
        }
        FAILED_PATHS.computeIfAbsent(villager, key -> new HashMap()).put(position, villager.field_70170_p.func_82737_E() + 400L);
        FFDVillagerHomes.release(villager);
    }

    public static boolean startSleeping(EntityVillager villager) {
        BlockPos home = FFDVillagerHomes.getHome(villager);
        long now = villager.field_70170_p.func_82737_E();
        NBTTagCompound data = villager.getEntityData();
        if (home == null || villager.func_184218_aH() || villager.func_70940_q() || !FFDVillagerHomes.validateHome(villager) || !villager.field_70170_p.func_175667_e(home) || villager.func_174831_c(home) >= 4.0 || data.func_150297_b(LAST_WOKEN_TAG, 99) && now - data.func_74763_f(LAST_WOKEN_TAG) < 100L) {
            return false;
        }
        IBlockState bed = villager.field_70170_p.func_180495_p(home);
        if (((Boolean)bed.func_177229_b((IProperty)BlockBed.field_176471_b)).booleanValue()) {
            return false;
        }
        data.func_74757_a("farmers_future_delight:sleep_had_no_gravity", villager.func_189652_ae());
        data.func_74757_a(SLEEPING_TAG, true);
        data.func_74772_a(LAST_SLEPT_TAG, now);
        villager.field_70170_p.func_180501_a(home, bed.func_177226_a((IProperty)BlockBed.field_176471_b, (Comparable)Boolean.valueOf(true)), 3);
        FFDVillagerHomes.holdSleeping(villager);
        FFDVillagerTypes.sync(villager);
        return true;
    }

    public static void holdSleeping(EntityVillager villager) {
        BlockPos home = FFDVillagerHomes.getHome(villager);
        if (home == null) {
            return;
        }
        villager.func_70661_as().func_75499_g();
        villager.func_70637_d(false);
        villager.field_70159_w = 0.0;
        villager.field_70181_x = 0.0;
        villager.field_70179_y = 0.0;
        villager.func_189654_d(true);
        villager.field_70130_N = 0.2f;
        villager.field_70131_O = 0.2f;
        villager.func_70107_b((double)home.func_177958_n() + 0.5, (double)home.func_177956_o() + 0.6875, (double)home.func_177952_p() + 0.5);
        villager.func_174826_a(new AxisAlignedBB(villager.field_70165_t - 0.1, villager.field_70163_u, villager.field_70161_v - 0.1, villager.field_70165_t + 0.1, villager.field_70163_u + 0.2, villager.field_70161_v + 0.1));
    }

    public static void wake(EntityVillager villager) {
        EnumFacing[] exits;
        if (!FFDVillagerHomes.isSleeping(villager)) {
            return;
        }
        BlockPos home = FFDVillagerHomes.getHome(villager);
        NBTTagCompound data = villager.getEntityData();
        data.func_74757_a(SLEEPING_TAG, false);
        data.func_74772_a(LAST_WOKEN_TAG, villager.field_70170_p.func_82737_E());
        villager.func_189654_d(data.func_74767_n("farmers_future_delight:sleep_had_no_gravity"));
        data.func_82580_o("farmers_future_delight:sleep_had_no_gravity");
        float scale = villager.func_70631_g_() ? 0.5f : 1.0f;
        villager.field_70130_N = 0.6f * scale;
        villager.field_70131_O = 1.95f * scale;
        villager.func_70107_b(villager.field_70165_t, villager.field_70163_u, villager.field_70161_v);
        FFDVillagerTypes.sync(villager);
        if (home == null || !villager.field_70170_p.func_175667_e(home)) {
            return;
        }
        IBlockState bed = villager.field_70170_p.func_180495_p(home);
        if (!FFDVillagerHomes.isBedHead(bed)) {
            return;
        }
        if (!FFDVillagerHomes.hasSleepingPlayer(villager, home)) {
            villager.field_70170_p.func_180501_a(home, bed.func_177226_a((IProperty)BlockBed.field_176471_b, (Comparable)Boolean.valueOf(false)), 3);
        }
        EnumFacing facing = (EnumFacing)bed.func_177229_b((IProperty)BlockBed.field_185512_D);
        for (EnumFacing exit : exits = new EnumFacing[]{facing.func_176746_e(), facing.func_176735_f(), facing.func_176734_d(), facing}) {
            AxisAlignedBB bounds;
            BlockPos position = home.func_177972_a(exit);
            if (!villager.field_70170_p.func_175667_e(position.func_177977_b()) || !villager.field_70170_p.func_180495_p(position.func_177977_b()).isSideSolid((IBlockAccess)villager.field_70170_p, position.func_177977_b(), EnumFacing.UP) || !villager.field_70170_p.func_184144_a((Entity)villager, bounds = new AxisAlignedBB((double)position.func_177958_n() + 0.5 - (double)villager.field_70130_N / 2.0, (double)position.func_177956_o(), (double)position.func_177952_p() + 0.5 - (double)villager.field_70130_N / 2.0, (double)position.func_177958_n() + 0.5 + (double)villager.field_70130_N / 2.0, (double)((float)position.func_177956_o() + villager.field_70131_O), (double)position.func_177952_p() + 0.5 + (double)villager.field_70130_N / 2.0)).isEmpty() || villager.field_70170_p.func_72953_d(bounds)) continue;
            villager.func_70634_a((double)position.func_177958_n() + 0.5, (double)position.func_177956_o(), (double)position.func_177952_p() + 0.5);
            break;
        }
    }

    private static boolean hasSleepingPlayer(EntityVillager villager, BlockPos position) {
        for (EntityPlayer player : villager.field_70170_p.field_73010_i) {
            if (!player.func_70608_bn() || !position.equals((Object)player.field_71081_bT)) continue;
            return true;
        }
        return false;
    }

    public static void release(EntityVillager villager) {
        FFDVillagerHomes.wake(villager);
        BlockPos home = FFDVillagerHomes.getHome(villager);
        if (home != null) {
            FFDVillagerHomes.homes(villager).release(home, villager.func_110124_au());
        }
        villager.getEntityData().func_82580_o(HOME_TAG);
    }

    public static boolean isBedHead(IBlockState state) {
        return state.func_177230_c() instanceof BlockBed && state.func_177229_b((IProperty)BlockBed.field_176472_a) == BlockBed.EnumPartType.HEAD;
    }

    private static FFDWorkstationData homes(EntityVillager villager) {
        return FFDWorkstationData.getHomes((WorldServer)villager.field_70170_p);
    }
}

