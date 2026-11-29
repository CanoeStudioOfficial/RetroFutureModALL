/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.item.EntityArmorStand
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.MobEffects
 *  net.minecraft.pathfinding.Path
 *  net.minecraft.pathfinding.PathPoint
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.IBlockAccess
 */
package xy177.farmersfuturedelight.common.entity.ai;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.pathfinding.Path;
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.entity.EntityGoat;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class EntityAIGoatRam
extends EntityAIBase {
    private static final int APPROACH_TIMEOUT = 160;
    private static final int RAM_TIMEOUT = 200;
    private static final int PATH_REFRESH_INTERVAL = 10;
    private static final double TARGET_SEARCH_RANGE = 16.0;
    private static final double TEMPT_RANGE = 10.0;
    private final EntityGoat goat;
    private EntityLivingBase target;
    private BlockPos targetPosition;
    private BlockPos startPosition;
    private Vec3d ramTarget;
    private Vec3d ramDirection = Vec3d.field_186680_a;
    private Phase phase;
    private int phaseTicks;
    private boolean finished;
    private boolean ramStarted;

    public EntityAIGoatRam(EntityGoat goat) {
        this.goat = goat;
        this.func_75248_a(3);
    }

    public boolean func_75250_a() {
        if (this.goat.getRamCooldown() > 0 || !this.goat.field_70122_E || this.goat.func_70090_H() || this.goat.func_180799_ab() || this.goat.func_70880_s() || this.goat.isLongJumping() || this.isTemptedByNearbyPlayer()) {
            return false;
        }
        RamCandidate candidate = this.findCandidate();
        if (candidate == null) {
            this.goat.setRamCooldown(this.goat.failedRamCooldown());
            return false;
        }
        this.target = candidate.target;
        this.targetPosition = this.target.func_180425_c();
        this.startPosition = candidate.start;
        return true;
    }

    public boolean func_75253_b() {
        if (this.finished || this.target == null || !this.target.func_70089_S()) {
            return false;
        }
        if (this.isTemptedByNearbyPlayer()) {
            return false;
        }
        return this.phase == Phase.RAM ? this.phaseTicks < 200 : this.phaseTicks < 160;
    }

    private boolean isTemptedByNearbyPlayer() {
        AxisAlignedBB search = this.goat.func_174813_aQ().func_186662_g(10.0);
        for (EntityPlayer player : this.goat.field_70170_p.field_73010_i) {
            if (player.func_175149_v() || !search.func_72326_a(player.func_174813_aQ()) || !this.goat.func_70877_b(player.func_184614_ca()) && !this.goat.func_70877_b(player.func_184592_cb())) continue;
            return true;
        }
        return false;
    }

    public void func_75249_e() {
        this.phase = Phase.APPROACH;
        this.phaseTicks = 0;
        this.finished = false;
        this.ramStarted = false;
        this.goat.setLoweringHead(false);
        this.moveToStart();
    }

    public void func_75246_d() {
        ++this.phaseTicks;
        if (this.target == null) {
            this.finished = true;
            return;
        }
        if (!this.target.func_180425_c().equals((Object)this.targetPosition)) {
            if (!this.chooseNewStartPosition()) {
                this.finished = true;
                return;
            }
            this.goat.setLoweringHead(false);
            this.phase = Phase.APPROACH;
            this.phaseTicks = 0;
        }
        this.goat.func_70671_ap().func_75651_a((Entity)this.target, (float)this.goat.func_184649_cE(), (float)this.goat.func_70646_bf());
        if (this.phase == Phase.APPROACH) {
            this.updateApproach();
        } else if (this.phase == Phase.PREPARE) {
            this.updatePreparation();
        } else {
            this.updateRam();
        }
    }

    private void updateApproach() {
        double z;
        double y;
        double x;
        if (this.phaseTicks % 10 == 0 && this.goat.func_70661_as().func_75500_f()) {
            this.moveToStart();
        }
        if (this.goat.func_70092_e(x = (double)this.startPosition.func_177958_n() + 0.5, y = (double)this.startPosition.func_177956_o(), z = (double)this.startPosition.func_177952_p() + 0.5) > 1.0) {
            return;
        }
        this.goat.func_70661_as().func_75499_g();
        this.goat.setLoweringHead(true);
        this.phase = Phase.PREPARE;
        this.phaseTicks = 0;
    }

    private void updatePreparation() {
        this.goat.func_70661_as().func_75499_g();
        if (this.phaseTicks < FFDConfig.goatRamPrepareTicks) {
            return;
        }
        double offsetX = 0.5 * (double)Math.signum(this.targetPosition.func_177958_n() - this.startPosition.func_177958_n());
        double offsetZ = 0.5 * (double)Math.signum(this.targetPosition.func_177952_p() - this.startPosition.func_177952_p());
        this.ramTarget = new Vec3d((double)this.targetPosition.func_177958_n() + 0.5 + offsetX, (double)this.targetPosition.func_177956_o(), (double)this.targetPosition.func_177952_p() + 0.5 + offsetZ);
        this.ramDirection = new Vec3d(this.ramTarget.field_72450_a - this.goat.field_70165_t, 0.0, this.ramTarget.field_72449_c - this.goat.field_70161_v).func_72432_b();
        this.goat.field_70170_p.func_184148_a(null, this.goat.field_70165_t, this.goat.field_70163_u, this.goat.field_70161_v, this.goat.getPrepareRamSound(), SoundCategory.NEUTRAL, 1.0f, this.goat.getGoatVoicePitch());
        this.phase = Phase.RAM;
        this.phaseTicks = 0;
        this.ramStarted = true;
        this.goat.func_70661_as().func_75492_a(this.ramTarget.field_72450_a, this.ramTarget.field_72448_b, this.ramTarget.field_72449_c, (double)FFDConfig.goatRamSpeedMultiplier);
    }

    private void updateRam() {
        EntityLivingBase hit;
        if (this.phaseTicks % 10 == 0 && this.goat.func_70661_as().func_75500_f()) {
            this.goat.func_70661_as().func_75492_a(this.ramTarget.field_72450_a, this.ramTarget.field_72448_b, this.ramTarget.field_72449_c, (double)FFDConfig.goatRamSpeedMultiplier);
        }
        if ((hit = this.findCollidedTarget()) != null) {
            this.ramEntity(hit);
            this.finishRam();
            return;
        }
        if (this.hasHitHornBreakingBlock()) {
            this.goat.field_70170_p.func_184148_a(null, this.goat.field_70165_t, this.goat.field_70163_u, this.goat.field_70161_v, this.goat.getRamImpactSound(), SoundCategory.NEUTRAL, 1.0f, 1.0f);
            if (this.goat.dropHorn()) {
                this.goat.field_70170_p.func_184148_a(null, this.goat.field_70165_t, this.goat.field_70163_u, this.goat.field_70161_v, FFDSounds.GOAT_HORN_BREAK, SoundCategory.NEUTRAL, 1.0f, 1.0f);
            }
            this.finishRam();
            return;
        }
        if (this.goat.func_174791_d().func_72436_e(this.ramTarget) < 0.25 || this.goat.func_70661_as().func_75500_f() && this.phaseTicks > 5) {
            this.finishRam();
        }
    }

    private void ramEntity(EntityLivingBase hit) {
        float damage = (float)this.goat.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e();
        hit.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)this.goat), damage);
        int speedLevel = EntityAIGoatRam.potionLevel(this.goat.func_70660_b(MobEffects.field_76424_c));
        int slownessLevel = EntityAIGoatRam.potionLevel(this.goat.func_70660_b(MobEffects.field_76421_d));
        float potionAdjustment = 0.25f * (float)(speedLevel - slownessLevel);
        float movementFactor = MathHelper.func_76131_a((float)((float)Math.sqrt(this.goat.field_70159_w * this.goat.field_70159_w + this.goat.field_70179_y * this.goat.field_70179_y) * 1.65f), (float)0.2f, (float)3.0f) + potionAdjustment;
        float blockFactor = hit.func_184585_cz() ? 0.5f : 1.0f;
        float baseKnockback = this.goat.func_70631_g_() ? FFDConfig.goatBabyRamKnockback : FFDConfig.goatAdultRamKnockback;
        hit.func_70653_a((Entity)this.goat, blockFactor * movementFactor * baseKnockback, this.ramDirection.field_72450_a, this.ramDirection.field_72449_c);
        this.goat.field_70170_p.func_184148_a(null, this.goat.field_70165_t, this.goat.field_70163_u, this.goat.field_70161_v, this.goat.getRamImpactSound(), SoundCategory.NEUTRAL, 1.0f, 1.0f);
    }

    private static int potionLevel(@Nullable PotionEffect effect) {
        return effect == null ? 0 : effect.func_76458_c() + 1;
    }

    @Nullable
    private EntityLivingBase findCollidedTarget() {
        AxisAlignedBB search = this.goat.func_174813_aQ().func_186662_g(0.2);
        List nearby = this.goat.field_70170_p.func_72872_a(EntityLivingBase.class, search);
        for (EntityLivingBase candidate : nearby) {
            if (!this.isValidTarget(candidate)) continue;
            return candidate;
        }
        return null;
    }

    private boolean hasHitHornBreakingBlock() {
        Vec3d direction = new Vec3d(this.goat.field_70159_w, 0.0, this.goat.field_70179_y);
        direction = direction.func_189985_c() < 1.0E-5 ? this.ramDirection : direction.func_72432_b();
        BlockPos facing = new BlockPos(this.goat.field_70165_t + direction.field_72450_a, this.goat.field_70163_u, this.goat.field_70161_v + direction.field_72449_c);
        IBlockState lower = this.goat.field_70170_p.func_180495_p(facing);
        IBlockState upper = this.goat.field_70170_p.func_180495_p(facing.func_177984_a());
        return this.goat.canSnapHornOn(lower) || this.goat.canSnapHornOn(upper);
    }

    private void finishRam() {
        this.finished = true;
        this.goat.func_70661_as().func_75499_g();
    }

    public void func_75251_c() {
        this.goat.func_70661_as().func_75499_g();
        this.goat.setLoweringHead(false);
        this.goat.setRamCooldown(this.ramStarted ? this.goat.nextRamCooldown() : this.goat.failedRamCooldown());
        this.target = null;
        this.targetPosition = null;
        this.startPosition = null;
        this.ramTarget = null;
        this.ramDirection = Vec3d.field_186680_a;
        this.phase = null;
        this.phaseTicks = 0;
        this.finished = false;
        this.ramStarted = false;
    }

    private void moveToStart() {
        this.goat.func_70661_as().func_75492_a((double)this.startPosition.func_177958_n() + 0.5, (double)this.startPosition.func_177956_o(), (double)this.startPosition.func_177952_p() + 0.5, 1.25);
    }

    private boolean chooseNewStartPosition() {
        this.targetPosition = this.target.func_180425_c();
        this.startPosition = this.findStartPosition(this.target);
        return this.startPosition != null;
    }

    @Nullable
    private RamCandidate findCandidate() {
        List nearby = this.goat.field_70170_p.func_72872_a(EntityLivingBase.class, this.goat.func_174813_aQ().func_72314_b(16.0, 4.0, 16.0));
        EntityLivingBase nearest = null;
        double nearestDistance = Double.MAX_VALUE;
        for (EntityLivingBase candidate : nearby) {
            double distance;
            if (!this.isValidTarget(candidate) || !((distance = this.goat.func_70068_e((Entity)candidate)) < nearestDistance)) continue;
            nearest = candidate;
            nearestDistance = distance;
        }
        if (nearest == null) {
            return null;
        }
        BlockPos start = this.findStartPosition(nearest);
        return start == null ? null : new RamCandidate(nearest, start);
    }

    private boolean isValidTarget(EntityLivingBase candidate) {
        EntityPlayer player;
        if (candidate == this.goat || candidate instanceof EntityGoat || !candidate.func_70089_S() || this.goat.func_184191_r((Entity)candidate) || !this.goat.func_70685_l((Entity)candidate)) {
            return false;
        }
        if (candidate instanceof EntityPlayer && ((player = (EntityPlayer)candidate).func_175149_v() || player.field_71075_bZ.field_75102_a)) {
            return false;
        }
        if (candidate instanceof EntityArmorStand && !this.goat.field_70170_p.func_82736_K().func_82766_b("mobGriefing")) {
            return false;
        }
        return this.goat.field_70170_p.func_175723_af().func_177746_a(new BlockPos((Entity)candidate));
    }

    @Nullable
    private BlockPos findStartPosition(EntityLivingBase ramTargetEntity) {
        BlockPos targetPos = ramTargetEntity.func_180425_c();
        ArrayList<BlockPos> possibilities = new ArrayList<BlockPos>();
        for (EnumFacing direction : EnumFacing.field_176754_o) {
            BlockPos candidate;
            BlockPos lastWalkable = targetPos;
            int distance = 0;
            int step = 1;
            while (step <= FFDConfig.goatRamMaxDistance && this.isWalkable(candidate = targetPos.func_177967_a(direction, step))) {
                lastWalkable = candidate;
                distance = step++;
            }
            if (distance < FFDConfig.goatRamMinDistance) continue;
            possibilities.add(lastWalkable);
        }
        possibilities.sort(Comparator.comparingDouble(arg_0 -> ((EntityGoat)this.goat).func_174831_c(arg_0)));
        for (BlockPos possibility : possibilities) {
            if (!this.isReachable(possibility)) continue;
            return possibility;
        }
        return null;
    }

    private boolean isWalkable(BlockPos pos) {
        if (!this.goat.field_70170_p.func_175667_e(pos) || !this.goat.field_70170_p.func_180495_p(pos.func_177977_b()).isSideSolid((IBlockAccess)this.goat.field_70170_p, pos.func_177977_b(), EnumFacing.UP)) {
            return false;
        }
        double width = this.goat.func_70631_g_() ? 0.45 : 0.9;
        double height = this.goat.func_70631_g_() ? 0.65 : 1.3;
        double x = (double)pos.func_177958_n() + 0.5;
        double z = (double)pos.func_177952_p() + 0.5;
        AxisAlignedBB box = new AxisAlignedBB(x - width / 2.0, (double)pos.func_177956_o(), z - width / 2.0, x + width / 2.0, (double)pos.func_177956_o() + height, z + width / 2.0);
        return this.goat.field_70170_p.func_184144_a((Entity)this.goat, box).isEmpty();
    }

    private boolean isReachable(BlockPos pos) {
        double dz;
        double dy;
        Path path = this.goat.func_70661_as().func_179680_a(pos);
        if (path == null) {
            return false;
        }
        PathPoint endpoint = path.func_75870_c();
        if (endpoint == null) {
            return false;
        }
        double dx = endpoint.field_75839_a - pos.func_177958_n();
        return dx * dx + (dy = (double)(endpoint.field_75837_b - pos.func_177956_o())) * dy + (dz = (double)(endpoint.field_75838_c - pos.func_177952_p())) * dz <= 2.25;
    }

    private static final class RamCandidate {
        private final EntityLivingBase target;
        private final BlockPos start;

        private RamCandidate(EntityLivingBase target, BlockPos start) {
            this.target = target;
            this.start = start;
        }
    }

    private static enum Phase {
        APPROACH,
        PREPARE,
        RAM;

    }
}

