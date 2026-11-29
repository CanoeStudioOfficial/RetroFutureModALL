/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.WorldServer
 */
package xy177.farmersfuturedelight.common.raid;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.WorldServer;
import xy177.farmersfuturedelight.common.registry.FFDProfessionWorkstations;
import xy177.farmersfuturedelight.common.registry.FFDVillagerHomes;
import xy177.farmersfuturedelight.common.registry.FFDVillagerRoutines;
import xy177.farmersfuturedelight.common.registry.FFDWorkstationData;

public final class RaidVillages {
    private RaidVillages() {
    }

    public static boolean isVillage(WorldServer world, BlockPos position) {
        return !RaidVillages.occupied(world, position, 1).isEmpty();
    }

    public static boolean isCloseToVillage(WorldServer world, BlockPos position, int sectionDistance) {
        return sectionDistance >= 0 && sectionDistance <= 6 && !RaidVillages.occupied(world, position, sectionDistance).isEmpty();
    }

    public static BlockPos center(WorldServer world, BlockPos origin) {
        long totalX = 0L;
        long totalY = 0L;
        long totalZ = 0L;
        int count = 0;
        for (BlockPos position : RaidVillages.occupied(world, origin, 4)) {
            if (position.func_177951_i((Vec3i)origin) > 4096.0) continue;
            totalX += (long)position.func_177958_n();
            totalY += (long)position.func_177956_o();
            totalZ += (long)position.func_177952_p();
            ++count;
        }
        if (count == 0) {
            return origin.func_185334_h();
        }
        BlockPos center = new BlockPos((double)totalX / (double)count, (double)totalY / (double)count, (double)totalZ / (double)count);
        return RaidVillages.isVillage(world, center) ? center : origin.func_185334_h();
    }

    public static List<BlockPos> occupied(WorldServer world, BlockPos origin, int sectionRadius) {
        HashSet<BlockPos> positions = new HashSet<BlockPos>();
        for (BlockPos position : FFDWorkstationData.getHomes(world).getClaimedPositions(origin, sectionRadius)) {
            if (world.func_175667_e(position) && !FFDVillagerHomes.isBedHead(world.func_180495_p(position))) continue;
            positions.add(position);
        }
        for (BlockPos position : FFDWorkstationData.get(world).getClaimedPositions(origin, sectionRadius)) {
            if (world.func_175667_e(position) && FFDProfessionWorkstations.findMappings(world.func_180495_p(position)).isEmpty()) continue;
            positions.add(position);
        }
        int radius = sectionRadius * 16 + 16;
        for (EntityVillager villager : world.func_72872_a(EntityVillager.class, new AxisAlignedBB(origin).func_186662_g((double)radius))) {
            BlockPos meeting = FFDVillagerRoutines.getMeeting(villager);
            if (meeting == null || !RaidVillages.inSections(origin, meeting, sectionRadius)) continue;
            positions.add(meeting);
        }
        return new ArrayList<BlockPos>(positions);
    }

    private static boolean inSections(BlockPos origin, BlockPos position, int radius) {
        return Math.abs((origin.func_177958_n() >> 4) - (position.func_177958_n() >> 4)) <= radius && Math.abs((origin.func_177956_o() >> 4) - (position.func_177956_o() >> 4)) <= radius && Math.abs((origin.func_177952_p() >> 4) - (position.func_177952_p() >> 4)) <= radius;
    }
}

