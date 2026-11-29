/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.BlockBed
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.chunk.Chunk
 */
package xy177.farmersfuturedelight.common.entity.ai;

import net.minecraft.block.BlockBed;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldServer;
import net.minecraft.world.chunk.Chunk;
import xy177.farmersfuturedelight.common.registry.FFDVillagerBedIndex;
import xy177.farmersfuturedelight.common.registry.FFDVillagerHomes;
import xy177.farmersfuturedelight.common.registry.FFDVillagerRoutines;

public final class EntityAIVillagerJumpOnBed
extends EntityAIBase {
    private final EntityVillager villager;
    private BlockPos target;
    private int remainingTravel;
    private int remainingJumps;
    private int cooldown;

    public EntityAIVillagerJumpOnBed(EntityVillager villager) {
        this.villager = villager;
        this.func_75248_a(3);
    }

    private boolean available() {
        FFDVillagerRoutines.Activity activity = FFDVillagerRoutines.getActivity(this.villager);
        return this.villager.func_70631_g_() && !this.villager.func_70940_q() && !this.villager.func_184218_aH() && !this.villager.func_70090_H() && !FFDVillagerHomes.isSleeping(this.villager) && (activity == FFDVillagerRoutines.Activity.PLAY || activity == FFDVillagerRoutines.Activity.IDLE);
    }

    public boolean func_75250_a() {
        if (!this.available() || !this.villager.func_70661_as().func_75500_f() || this.villager.func_70681_au().nextInt(10) != 0) {
            return false;
        }
        if (!this.villager.field_70170_p.func_175647_a(EntityVillager.class, this.villager.func_174813_aQ().func_186662_g(16.0), other -> other != this.villager && other.func_70631_g_() && other.func_70089_S() && this.villager.func_70685_l((Entity)other)).isEmpty()) {
            return false;
        }
        WorldServer world = (WorldServer)this.villager.field_70170_p;
        BlockPos origin = this.villager.func_180425_c();
        this.target = null;
        double distance = 2304.0;
        for (int chunkX = origin.func_177958_n() - 48 >> 4; chunkX <= origin.func_177958_n() + 48 >> 4; ++chunkX) {
            for (int chunkZ = origin.func_177952_p() - 48 >> 4; chunkZ <= origin.func_177952_p() + 48 >> 4; ++chunkZ) {
                Chunk chunk = world.func_72863_F().func_186026_b(chunkX, chunkZ);
                if (chunk == null) continue;
                for (BlockPos bed : FFDVillagerBedIndex.getBeds(world, chunk)) {
                    double candidateDistance = this.villager.func_174831_c(bed);
                    if (!(candidateDistance < distance) || !this.jumpable(bed)) continue;
                    this.target = bed;
                    distance = candidateDistance;
                }
            }
        }
        return this.target != null && FFDVillagerHomes.canNavigate(this.villager, this.target);
    }

    private boolean jumpable(BlockPos position) {
        return this.villager.field_70170_p.func_175667_e(position) && this.villager.field_70170_p.func_180495_p(position).func_177230_c() instanceof BlockBed;
    }

    private boolean overBed() {
        return this.jumpable(this.villager.func_180425_c()) || this.jumpable(this.villager.func_180425_c().func_177977_b());
    }

    public void func_75249_e() {
        this.remainingTravel = 100;
        this.remainingJumps = 3 + this.villager.func_70681_au().nextInt(4);
        this.cooldown = 0;
        this.villager.func_70661_as().func_75492_a((double)this.target.func_177958_n() + 0.5, (double)this.target.func_177956_o(), (double)this.target.func_177952_p() + 0.5, 0.5);
    }

    public boolean func_75253_b() {
        return this.available() && this.target != null && this.jumpable(this.target) && (this.overBed() ? this.remainingJumps > 0 : this.remainingTravel > 0);
    }

    public void func_75246_d() {
        if (!this.overBed()) {
            --this.remainingTravel;
        } else if (this.cooldown > 0) {
            --this.cooldown;
        } else if (this.jumpable(this.villager.func_180425_c())) {
            this.villager.func_70683_ar().func_75660_a();
            --this.remainingJumps;
            this.cooldown = 5;
        }
    }

    public void func_75251_c() {
        this.villager.func_70661_as().func_75499_g();
        this.target = null;
    }
}

