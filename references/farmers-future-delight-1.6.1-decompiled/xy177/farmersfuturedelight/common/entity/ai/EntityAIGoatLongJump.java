/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.pathfinding.Path
 *  net.minecraft.pathfinding.PathPoint
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.IBlockAccess
 */
package xy177.farmersfuturedelight.common.entity.ai;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.pathfinding.Path;
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.IBlockAccess;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.entity.EntityGoat;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public class EntityAIGoatLongJump
extends EntityAIBase {
    private static final int MAX_CANDIDATE_TRIES = 20;
    private static final int MAX_AIRBORNE_TICKS = 100;
    private static final double BASE_JUMP_STRENGTH = 0.42;
    private static final double GRAVITY = 0.08;
    private static final List<Integer> ALLOWED_ANGLES = Arrays.asList(65, 70, 75, 80);
    private static volatile CandidateSet cachedCandidates;
    private final EntityGoat goat;
    private Vec3d launchVelocity;
    private BlockPos landingPos;
    private Vec3d initialPosition;
    private int prepareTicks;
    private int airborneTicks;
    private boolean launched;

    public EntityAIGoatLongJump(EntityGoat goat) {
        this.goat = goat;
        this.func_75248_a(3);
    }

    public boolean func_75250_a() {
        if (this.goat.getLongJumpCooldown() > 0 || !this.goat.field_70122_E || this.goat.func_70090_H() || this.goat.func_180799_ab() || this.goat.func_70880_s() || this.goat.func_184207_aI() || this.goat.field_70170_p.func_180495_p(this.goat.func_180425_c()).func_177230_c() == FFDBlocks.HONEY_BLOCK) {
            return false;
        }
        JumpPlan plan = this.findJumpPlan();
        if (plan == null) {
            this.goat.setLongJumpCooldown(Math.max(1, this.goat.nextLongJumpCooldown() / 2));
            return false;
        }
        this.landingPos = plan.landingPos;
        this.launchVelocity = plan.velocity;
        return true;
    }

    public boolean func_75253_b() {
        if (!this.goat.func_70089_S() || this.goat.func_70090_H() || this.goat.func_180799_ab()) {
            return false;
        }
        if (this.launched) {
            return this.airborneTicks == 0 || !this.goat.field_70122_E && this.airborneTicks < 100;
        }
        return this.initialPosition != null && this.goat.func_174791_d().func_72436_e(this.initialPosition) < 0.01 && this.prepareTicks <= FFDConfig.goatLongJumpPrepareTicks;
    }

    public void func_75249_e() {
        this.launched = false;
        this.prepareTicks = 0;
        this.airborneTicks = 0;
        this.initialPosition = this.goat.func_174791_d();
        this.goat.func_70661_as().func_75499_g();
        this.goat.func_70671_ap().func_75650_a((double)this.landingPos.func_177958_n() + 0.5, (double)this.landingPos.func_177956_o() + 0.5, (double)this.landingPos.func_177952_p() + 0.5, (float)this.goat.func_184649_cE(), (float)this.goat.func_70646_bf());
    }

    public void func_75246_d() {
        if (this.launched) {
            ++this.airborneTicks;
            return;
        }
        this.goat.func_70661_as().func_75499_g();
        this.goat.func_70671_ap().func_75650_a((double)this.landingPos.func_177958_n() + 0.5, (double)this.landingPos.func_177956_o() + 0.5, (double)this.landingPos.func_177952_p() + 0.5, (float)this.goat.func_184649_cE(), (float)this.goat.func_70646_bf());
        ++this.prepareTicks;
        if (this.prepareTicks < FFDConfig.goatLongJumpPrepareTicks) {
            return;
        }
        this.launched = true;
        this.goat.field_70177_z = this.goat.field_70761_aq;
        this.goat.field_70159_w = this.launchVelocity.field_72450_a;
        this.goat.field_70181_x = this.launchVelocity.field_72448_b;
        this.goat.field_70179_y = this.launchVelocity.field_72449_c;
        this.goat.setLongJumping(true);
        this.goat.func_70637_d(true);
        this.goat.field_70170_p.func_184148_a(null, this.goat.field_70165_t, this.goat.field_70163_u, this.goat.field_70161_v, this.goat.getLongJumpSound(), SoundCategory.NEUTRAL, 1.0f, 1.0f);
    }

    public void func_75251_c() {
        if (this.launched && this.goat.field_70122_E) {
            this.goat.field_70159_w *= 0.1;
            this.goat.field_70179_y *= 0.1;
            this.goat.field_70170_p.func_184148_a(null, this.goat.field_70165_t, this.goat.field_70163_u, this.goat.field_70161_v, FFDSounds.GOAT_STEP, SoundCategory.NEUTRAL, 2.0f, 1.0f);
        }
        this.goat.setLongJumping(false);
        this.goat.func_70637_d(false);
        this.goat.setLongJumpCooldown(this.launched ? this.goat.nextLongJumpCooldown() : Math.max(1, this.goat.nextLongJumpCooldown() / 2));
        this.launchVelocity = null;
        this.landingPos = null;
        this.initialPosition = null;
        this.launched = false;
        this.prepareTicks = 0;
        this.airborneTicks = 0;
    }

    @Nullable
    private JumpPlan findJumpPlan() {
        int candidateIndex;
        BlockPos origin = this.goat.func_180425_c();
        int horizontal = FFDConfig.goatLongJumpHorizontalRange;
        int vertical = FFDConfig.goatLongJumpVerticalRange;
        CandidateSet candidates = EntityAIGoatLongJump.candidateSet(horizontal, vertical);
        int tries = Math.min(20, candidates.size());
        int[] removed = new int[tries];
        int removedCount = 0;
        int remainingWeight = candidates.totalWeight;
        for (int attempt = 0; attempt < tries && remainingWeight > 0 && (candidateIndex = this.chooseCandidate(candidates, removed, removedCount, remainingWeight)) >= 0; remainingWeight -= candidates.weights[candidateIndex], ++attempt) {
            Vec3d target;
            Vec3d velocity;
            removed[removedCount++] = candidateIndex;
            BlockPos candidate = origin.func_177982_a(candidates.offsetX[candidateIndex], candidates.offsetY[candidateIndex], candidates.offsetZ[candidateIndex]);
            if (!this.isAcceptableLanding(candidate) || (velocity = this.calculateJumpVelocity(target = new Vec3d((Vec3i)candidate).func_72441_c(0.5, 0.0, 0.5))) == null || this.isReachableByWalking(candidate)) continue;
            return new JumpPlan(candidate, velocity);
        }
        return null;
    }

    private int chooseCandidate(CandidateSet candidates, int[] removed, int removedCount, int remainingWeight) {
        int choice = this.goat.func_70681_au().nextInt(remainingWeight);
        for (int index = 0; index < candidates.size(); ++index) {
            if (EntityAIGoatLongJump.contains(removed, removedCount, index) || (choice -= candidates.weights[index]) >= 0) continue;
            return index;
        }
        return -1;
    }

    private static boolean contains(int[] values, int length, int value) {
        for (int index = 0; index < length; ++index) {
            if (values[index] != value) continue;
            return true;
        }
        return false;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static CandidateSet candidateSet(int horizontal, int vertical) {
        CandidateSet candidates = cachedCandidates;
        if (candidates != null && candidates.horizontal == horizontal && candidates.vertical == vertical) {
            return candidates;
        }
        Class<EntityAIGoatLongJump> clazz = EntityAIGoatLongJump.class;
        synchronized (EntityAIGoatLongJump.class) {
            candidates = cachedCandidates;
            if (candidates == null || candidates.horizontal != horizontal || candidates.vertical != vertical) {
                cachedCandidates = candidates = new CandidateSet(horizontal, vertical);
            }
            // ** MonitorExit[var3_3] (shouldn't be in output)
            return candidates;
        }
    }

    private boolean isAcceptableLanding(BlockPos pos) {
        if (!this.goat.field_70170_p.func_175667_e(pos) || pos.func_177956_o() <= FFDHeightHooks.minY(this.goat.field_70170_p) || pos.func_177956_o() >= FFDHeightHooks.maxYExclusive(this.goat.field_70170_p) - 1) {
            return false;
        }
        IBlockState below = this.goat.field_70170_p.func_180495_p(pos.func_177977_b());
        if (!below.isSideSolid((IBlockAccess)this.goat.field_70170_p, pos.func_177977_b(), EnumFacing.UP)) {
            return false;
        }
        AxisAlignedBB landingBox = this.boundingBoxAt((double)pos.func_177958_n() + 0.5, pos.func_177956_o(), (double)pos.func_177952_p() + 0.5);
        return this.goat.field_70170_p.func_184144_a((Entity)this.goat, landingBox).isEmpty();
    }

    private boolean isReachableByWalking(BlockPos pos) {
        double dz;
        double dy;
        Path path = this.goat.func_70661_as().func_179680_a(pos);
        if (path == null || path.func_75870_c() == null) {
            return false;
        }
        PathPoint endpoint = path.func_75870_c();
        double dx = endpoint.field_75839_a - pos.func_177958_n();
        return dx * dx + (dy = (double)(endpoint.field_75837_b - pos.func_177956_o())) * dy + (dz = (double)(endpoint.field_75838_c - pos.func_177952_p())) * dz <= 2.25;
    }

    @Nullable
    private Vec3d calculateJumpVelocity(Vec3d requestedTarget) {
        Vec3d origin = this.goat.func_174791_d();
        Vec3d horizontalDirection = new Vec3d(requestedTarget.field_72450_a - origin.field_72450_a, 0.0, requestedTarget.field_72449_c - origin.field_72449_c).func_72432_b().func_186678_a(0.5);
        Vec3d target = requestedTarget.func_178788_d(horizontalDirection);
        Vec3d displacement = target.func_178788_d(origin);
        double horizontalDistanceSquared = displacement.field_72450_a * displacement.field_72450_a + displacement.field_72449_c * displacement.field_72449_c;
        double horizontalDistance = Math.sqrt(horizontalDistanceSquared);
        if (horizontalDistance < 1.0E-5) {
            return null;
        }
        ArrayList<Integer> angles = new ArrayList<Integer>(ALLOWED_ANGLES);
        Collections.shuffle(angles, this.goat.func_70681_au());
        double maximumVelocity = 0.42 * (double)FFDConfig.goatLongJumpVelocityMultiplier;
        Iterator iterator = angles.iterator();
        while (iterator.hasNext()) {
            double yaw;
            double horizontalVelocity;
            Vec3d result;
            double velocity;
            double velocitySquared;
            int angle = (Integer)iterator.next();
            double radians = (double)angle * Math.PI / 180.0;
            double denominator = horizontalDistance * Math.sin(2.0 * radians) - 2.0 * displacement.field_72448_b * Math.pow(Math.cos(radians), 2.0);
            if (denominator <= 0.0 || (velocitySquared = horizontalDistanceSquared * 0.08 / denominator) < 0.0 || (velocity = Math.sqrt(velocitySquared)) > maximumVelocity || !this.isTrajectoryClear(origin, result = new Vec3d((horizontalVelocity = velocity * Math.cos(radians)) * Math.cos(yaw = Math.atan2(displacement.field_72449_c, displacement.field_72450_a)), velocity * Math.sin(radians), horizontalVelocity * Math.sin(yaw)).func_186678_a(0.95), horizontalDistance, horizontalVelocity, radians, velocitySquared, yaw)) continue;
            return result;
        }
        return null;
    }

    private boolean isTrajectoryClear(Vec3d origin, Vec3d velocity, double horizontalDistance, double horizontalVelocity, double angle, double velocitySquared, double yaw) {
        if (horizontalVelocity <= 1.0E-5) {
            return false;
        }
        int samples = Math.max(2, MathHelper.func_76143_f((double)(horizontalDistance / horizontalVelocity)) * 2);
        double sin = Math.sin(angle);
        double cos = Math.cos(angle);
        double cosYaw = Math.cos(yaw);
        double sinYaw = Math.sin(yaw);
        for (int index = 1; index < samples; ++index) {
            double radius = horizontalDistance * (double)index / (double)samples;
            double x = origin.field_72450_a + radius * cosYaw;
            double y = sin / cos * radius - radius * radius * 0.08 / (2.0 * velocitySquared * cos * cos);
            double z = origin.field_72449_c + radius * sinYaw;
            if (this.goat.field_70170_p.func_184144_a((Entity)this.goat, this.boundingBoxAt(x, origin.field_72448_b + y, z)).isEmpty()) continue;
            return false;
        }
        return true;
    }

    private AxisAlignedBB boundingBoxAt(double x, double y, double z) {
        double width = (this.goat.func_70631_g_() ? 0.45 : 0.9) * 0.7;
        double height = (this.goat.func_70631_g_() ? 0.65 : 1.3) * 0.7;
        return new AxisAlignedBB(x - width / 2.0, y, z - width / 2.0, x + width / 2.0, y + height, z + width / 2.0);
    }

    private static final class JumpPlan {
        private final BlockPos landingPos;
        private final Vec3d velocity;

        private JumpPlan(BlockPos landingPos, Vec3d velocity) {
            this.landingPos = landingPos;
            this.velocity = velocity;
        }
    }

    private static final class CandidateSet {
        final int horizontal;
        final int vertical;
        final int[] offsetX;
        final int[] offsetY;
        final int[] offsetZ;
        final int[] weights;
        final int totalWeight;

        CandidateSet(int horizontal, int vertical) {
            this.horizontal = horizontal;
            this.vertical = vertical;
            int count = (horizontal * 2 + 1) * (horizontal * 2 + 1) * (vertical * 2 + 1) - (vertical * 2 + 1);
            this.offsetX = new int[count];
            this.offsetY = new int[count];
            this.offsetZ = new int[count];
            this.weights = new int[count];
            int index = 0;
            int total = 0;
            for (int x = -horizontal; x <= horizontal; ++x) {
                for (int y = -vertical; y <= vertical; ++y) {
                    for (int z = -horizontal; z <= horizontal; ++z) {
                        if (x == 0 && z == 0) continue;
                        int weight = Math.max(1, MathHelper.func_76123_f((float)(x * x + y * y + z * z)));
                        this.offsetX[index] = x;
                        this.offsetY[index] = y;
                        this.offsetZ[index] = z;
                        this.weights[index] = weight;
                        total += weight;
                        ++index;
                    }
                }
            }
            this.totalWeight = total;
        }

        int size() {
            return this.weights.length;
        }
    }
}

