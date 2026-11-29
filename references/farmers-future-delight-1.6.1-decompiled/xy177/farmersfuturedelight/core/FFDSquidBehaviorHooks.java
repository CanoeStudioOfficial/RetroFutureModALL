/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.passive.EntitySquid
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 */
package xy177.farmersfuturedelight.core;

import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import xy177.farmersfuturedelight.FarmerFutureDelight;
import xy177.farmersfuturedelight.common.entity.EntityGlowSquid;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public final class FFDSquidBehaviorHooks {
    private FFDSquidBehaviorHooks() {
    }

    public static void register(EntitySquid squid) {
        if (squid.getClass() == EntitySquid.class || squid.getClass() == EntityGlowSquid.class) {
            squid.field_70714_bg.func_75776_a(1, (EntityAIBase)new Flee(squid));
        }
    }

    public static boolean shouldSkipInterpolatedTravel(EntitySquid squid, int remainingTicks) {
        return squid.field_70170_p.field_72995_K && remainingTicks > 0 && !squid.func_184186_bw() && (squid.getClass() == EntitySquid.class || squid.getClass() == EntityGlowSquid.class);
    }

    public static boolean canSpawn(EntitySquid squid) {
        if (squid.getClass() != EntitySquid.class) {
            return squid.field_70163_u > 45.0 && squid.field_70163_u < (double)squid.field_70170_p.func_181545_F();
        }
        World world = squid.field_70170_p;
        BlockPos pos = new BlockPos((Entity)squid);
        int seaLevel = world.func_181545_F();
        return pos.func_177956_o() >= seaLevel - 13 && pos.func_177956_o() <= seaLevel && world.func_180495_p(pos).func_185904_a() == Material.field_151586_h && world.func_180495_p(pos.func_177977_b()).func_185904_a() == Material.field_151586_h && (world.func_180495_p(pos.func_177984_a()).func_177230_c() == Blocks.field_150355_j || world.func_180495_p(pos.func_177984_a()).func_177230_c() == Blocks.field_150358_i);
    }

    public static boolean hurt(boolean hurt, EntitySquid squid) {
        if (hurt && !squid.field_70170_p.field_72995_K && squid.func_70643_av() != null && (squid.getClass() == EntitySquid.class || squid.getClass() == EntityGlowSquid.class)) {
            squid.func_184185_a(squid instanceof EntityGlowSquid ? FFDSounds.GLOW_SQUID_SQUIRT : FFDSounds.SQUID_SQUIRT, 0.4f, 1.0f);
            squid.field_70170_p.func_72960_a((Entity)squid, (byte)20);
        }
        return hurt;
    }

    public static boolean handleInk(EntitySquid squid, byte status) {
        if (status != 20 || squid.getClass() != EntitySquid.class) {
            return false;
        }
        FarmerFutureDelight.proxy.spawnSquidInkParticles(squid);
        return true;
    }

    private static final class Flee
    extends EntityAIBase {
        private final EntitySquid squid;
        private int fleeTicks;

        private Flee(EntitySquid squid) {
            this.squid = squid;
        }

        public boolean func_75250_a() {
            EntityLivingBase attacker = this.squid.func_70643_av();
            return this.squid.func_70090_H() && attacker != null && this.squid.func_70068_e((Entity)attacker) < 100.0;
        }

        public void func_75249_e() {
            this.fleeTicks = 0;
        }

        public void func_75251_c() {
            this.fleeTicks = 0;
        }

        public void func_75246_d() {
            ++this.fleeTicks;
            EntityLivingBase attacker = this.squid.func_70643_av();
            if (attacker == null) {
                return;
            }
            Vec3d away = new Vec3d(this.squid.field_70165_t - attacker.field_70165_t, this.squid.field_70163_u - attacker.field_70163_u, this.squid.field_70161_v - attacker.field_70161_v);
            BlockPos targetPos = new BlockPos(this.squid.field_70165_t + away.field_72450_a, this.squid.field_70163_u + away.field_72448_b, this.squid.field_70161_v + away.field_72449_c);
            if (this.squid.field_70170_p.func_180495_p(targetPos).func_185904_a() == Material.field_151586_h || this.squid.field_70170_p.func_175623_d(targetPos)) {
                double distance = away.func_72433_c();
                if (distance > 0.0) {
                    double speed = 3.0;
                    if (distance > 5.0) {
                        speed -= (distance - 5.0) / 5.0;
                    }
                    if (speed > 0.0) {
                        away = away.func_186678_a(speed);
                    }
                }
                if (this.squid.field_70170_p.func_175623_d(targetPos)) {
                    away = new Vec3d(away.field_72450_a, 0.0, away.field_72449_c);
                }
                this.squid.func_175568_b((float)(away.field_72450_a / 20.0), (float)(away.field_72448_b / 20.0), (float)(away.field_72449_c / 20.0));
            }
            if (this.fleeTicks % 10 == 5 && this.squid.field_70170_p instanceof WorldServer) {
                ((WorldServer)this.squid.field_70170_p).func_175739_a(EnumParticleTypes.WATER_BUBBLE, this.squid.field_70165_t, this.squid.field_70163_u, this.squid.field_70161_v, 1, 0.0, 0.0, 0.0, 0.0, new int[0]);
            }
        }
    }
}

