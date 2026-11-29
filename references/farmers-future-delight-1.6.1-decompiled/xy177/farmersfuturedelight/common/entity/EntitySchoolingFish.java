/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.IEntityLivingData
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.world.DifficultyInstance
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.entity;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.entity.EntityAbstractFish;

public abstract class EntitySchoolingFish
extends EntityAbstractFish {
    @Nullable
    private EntitySchoolingFish leader;
    private int schoolSize = 1;

    protected EntitySchoolingFish(World world) {
        super(world);
    }

    @Override
    protected void func_184651_r() {
        super.func_184651_r();
        this.field_70714_bg.func_75776_a(5, (EntityAIBase)new FollowSchoolLeaderGoal(this));
    }

    @Override
    public int func_70641_bl() {
        return this.getMaxSchoolSize();
    }

    protected int getMaxSchoolSize() {
        return super.func_70641_bl();
    }

    @Override
    protected boolean canRandomSwim() {
        return !this.hasLeader();
    }

    public boolean hasLeader() {
        return this.leader != null && this.leader.func_70089_S();
    }

    public EntitySchoolingFish follow(EntitySchoolingFish newLeader) {
        this.leader = newLeader;
        ++newLeader.schoolSize;
        return newLeader;
    }

    public void stopFollowing() {
        if (this.leader != null) {
            this.leader.schoolSize = Math.max(1, this.leader.schoolSize - 1);
            this.leader = null;
        }
    }

    public boolean canAcceptFollowers() {
        return this.hasFollowers() && this.schoolSize < this.getMaxSchoolSize();
    }

    public boolean hasFollowers() {
        return this.schoolSize > 1;
    }

    public boolean isCloseToLeader() {
        return this.hasLeader() && this.func_70068_e((Entity)this.leader) <= 121.0;
    }

    public void func_70071_h_() {
        List nearby;
        super.func_70071_h_();
        if (this.leader != null && !this.leader.func_70089_S()) {
            this.stopFollowing();
        }
        if (!this.field_70170_p.field_72995_K && this.hasFollowers() && this.field_70146_Z.nextInt(200) == 1 && (nearby = this.field_70170_p.func_72872_a(this.getClass(), this.func_174813_aQ().func_186662_g(8.0))).size() <= 1) {
            this.schoolSize = 1;
        }
    }

    @Nullable
    public IEntityLivingData func_180482_a(DifficultyInstance difficulty, @Nullable IEntityLivingData livingData) {
        IEntityLivingData result = super.func_180482_a(difficulty, livingData);
        if (livingData instanceof SchoolData) {
            this.follow(((SchoolData)livingData).leader);
            return livingData;
        }
        return new SchoolData(this);
    }

    private static final class FollowSchoolLeaderGoal
    extends EntityAIBase {
        private final EntitySchoolingFish fish;
        private int searchDelay;
        private int pathDelay;

        private FollowSchoolLeaderGoal(EntitySchoolingFish fish) {
            this.fish = fish;
            this.searchDelay = this.nextStartDelay();
            this.func_75248_a(1);
        }

        private int nextStartDelay() {
            return 200 + this.fish.field_70146_Z.nextInt(200) % 20;
        }

        public boolean func_75250_a() {
            if (this.fish.hasFollowers()) {
                return false;
            }
            if (this.fish.hasLeader()) {
                return true;
            }
            if (this.searchDelay > 0) {
                --this.searchDelay;
                return false;
            }
            this.searchDelay = this.nextStartDelay();
            List nearby = this.fish.field_70170_p.func_72872_a(this.fish.getClass(), this.fish.func_174813_aQ().func_186662_g(8.0));
            EntitySchoolingFish newLeader = this.fish;
            for (EntitySchoolingFish candidate : nearby) {
                if (!candidate.canAcceptFollowers()) continue;
                newLeader = candidate;
                break;
            }
            int remaining = newLeader.getMaxSchoolSize() - newLeader.schoolSize;
            for (EntitySchoolingFish candidate : nearby) {
                if (remaining <= 0) break;
                if (candidate == newLeader || candidate.hasLeader()) continue;
                candidate.follow(newLeader);
                --remaining;
            }
            return this.fish.hasLeader();
        }

        public boolean func_75253_b() {
            return this.fish.hasLeader() && this.fish.isCloseToLeader();
        }

        public void func_75249_e() {
            this.pathDelay = 0;
        }

        public void func_75246_d() {
            if (--this.pathDelay <= 0) {
                this.pathDelay = 10;
                this.fish.func_70661_as().func_75497_a((Entity)this.fish.leader, 1.0);
            }
        }

        public void func_75251_c() {
            this.fish.stopFollowing();
        }
    }

    public static class SchoolData
    implements IEntityLivingData {
        private final EntitySchoolingFish leader;

        public SchoolData(EntitySchoolingFish leader) {
            this.leader = leader;
        }
    }
}

