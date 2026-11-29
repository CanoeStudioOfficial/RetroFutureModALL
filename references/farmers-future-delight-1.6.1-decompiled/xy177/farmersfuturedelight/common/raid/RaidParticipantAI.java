/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityCreature
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAITasks$EntityAITaskEntry
 *  net.minecraft.entity.ai.RandomPositionGenerator
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.pathfinding.Path
 *  net.minecraft.pathfinding.PathPoint
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.math.Vec3i
 */
package xy177.farmersfuturedelight.common.raid;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAITasks;
import net.minecraft.entity.ai.RandomPositionGenerator;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.pathfinding.Path;
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import xy177.farmersfuturedelight.api.raid.RaidScriptRules;
import xy177.farmersfuturedelight.common.entity.ai.FFDIllagerTargets;
import xy177.farmersfuturedelight.common.raid.FFDRaidCaptains;
import xy177.farmersfuturedelight.common.raid.RaidInstance;
import xy177.farmersfuturedelight.common.raid.RaidVillages;

final class RaidParticipantAI
extends EntityAIBase {
    private final EntityLiving entity;
    private final RaidInstance instance;
    private final List<BlockPos> visited = new ArrayList<BlockPos>();
    private BlockPos target;
    private int repath;

    private RaidParticipantAI(EntityLiving entity, RaidInstance instance) {
        this.entity = entity;
        this.instance = instance;
        this.func_75248_a(1);
    }

    static void install(EntityLiving entity, RaidInstance instance) {
        for (EntityAITasks.EntityAITaskEntry entry : entity.field_70714_bg.field_75782_a) {
            if (!(entry.field_75733_a instanceof RaidParticipantAI) || ((RaidParticipantAI)entry.field_75733_a).instance != instance) continue;
            return;
        }
        RaidParticipantAI.remove(entity);
        entity.field_70714_bg.func_75776_a(1, (EntityAIBase)new Banner(entity, instance));
        entity.field_70714_bg.func_75776_a(3, (EntityAIBase)new RaidParticipantAI(entity, instance));
        if (instance.definition.getScriptRules() != null && instance.definition.getScriptRules().hasTargeting()) {
            entity.field_70715_bh.func_75776_a(0, (EntityAIBase)new ScriptTarget(entity, instance));
        }
    }

    static void remove(EntityLiving entity) {
        for (EntityAITasks.EntityAITaskEntry entry : new ArrayList(entity.field_70714_bg.field_75782_a)) {
            if (!(entry.field_75733_a instanceof RaidParticipantAI) && !(entry.field_75733_a instanceof Banner)) continue;
            entity.field_70714_bg.func_85156_a(entry.field_75733_a);
        }
        for (EntityAITasks.EntityAITaskEntry entry : new ArrayList(entity.field_70715_bh.field_75782_a)) {
            if (!(entry.field_75733_a instanceof ScriptTarget)) continue;
            ScriptTarget target = (ScriptTarget)entry.field_75733_a;
            if (entity.func_70638_az() == target.target) {
                entity.func_70624_b(null);
            }
            entity.field_70715_bh.func_85156_a(entry.field_75733_a);
        }
    }

    public boolean func_75250_a() {
        if (!this.instance.isOngoing() || this.entity.func_184218_aH() || this.entity.func_70638_az() != null) {
            return false;
        }
        if (this.entity.func_180425_c().func_177951_i((Vec3i)this.instance.center) > 1024.0) {
            this.target = this.instance.center;
            return true;
        }
        List<BlockPos> candidates = RaidVillages.occupied(this.instance.world(), this.entity.func_180425_c(), 3);
        candidates.removeIf(position -> this.visited.contains(position) || !this.instance.world().func_175667_e(position) || position.func_177951_i((Vec3i)this.entity.func_180425_c()) < 4.0);
        if (candidates.isEmpty()) {
            return false;
        }
        this.target = candidates.get(this.entity.func_70681_au().nextInt(candidates.size()));
        return true;
    }

    public boolean func_75253_b() {
        return this.instance.isOngoing() && this.entity.func_70638_az() == null && this.target != null && !this.entity.func_184218_aH() && this.entity.func_174831_c(this.target) > 4.0;
    }

    public void func_75249_e() {
        this.repath = 0;
    }

    public void func_75246_d() {
        if (--this.repath > 0) {
            return;
        }
        this.repath = 20;
        if (this.entity.func_70661_as().func_75492_a((double)this.target.func_177958_n() + 0.5, (double)this.target.func_177956_o(), (double)this.target.func_177952_p() + 0.5, 1.05)) {
            return;
        }
        if (!(this.entity instanceof EntityCreature)) {
            return;
        }
        Vec3d next = RandomPositionGenerator.func_75464_a((EntityCreature)((EntityCreature)this.entity), (int)16, (int)7, (Vec3d)new Vec3d((Vec3i)this.target).func_72441_c(0.5, 0.0, 0.5));
        if (next != null) {
            this.entity.func_70661_as().func_75492_a(next.field_72450_a, next.field_72448_b, next.field_72449_c, 1.0);
        }
    }

    public void func_75251_c() {
        if (this.target != null && this.entity.func_174831_c(this.target) <= 4.0) {
            this.visited.add(this.target);
            if (this.visited.size() > 2) {
                this.visited.remove(0);
            }
        }
        this.target = null;
        this.entity.func_70661_as().func_75499_g();
    }

    private static final class ScriptTarget
    extends EntityAIBase {
        private final EntityLiving entity;
        private final RaidInstance instance;
        private EntityLivingBase target;

        private ScriptTarget(EntityLiving entity, RaidInstance instance) {
            this.entity = entity;
            this.instance = instance;
            this.func_75248_a(1);
        }

        public boolean func_75250_a() {
            if (!this.instance.isOngoing() || this.entity.field_70173_aa % 10 != 0) {
                return false;
            }
            RaidScriptRules rules = this.instance.definition.getScriptRules();
            double distance = this.entity.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111126_e();
            List candidates = this.entity.field_70170_p.func_175647_a(EntityLivingBase.class, this.entity.func_174813_aQ().func_186662_g(distance), candidate -> candidate != this.entity && candidate.func_70089_S() && !FFDIllagerTargets.ignores(this.entity, candidate) && !this.instance.manager.owns(candidate.func_110124_au()) && this.instance.contains(candidate.func_180425_c()) && (!(candidate instanceof EntityPlayer) || !((EntityPlayer)candidate).func_175149_v() && !((EntityPlayer)candidate).func_184812_l_()) && rules.isHostile((EntityLivingBase)candidate) && this.entity.func_70685_l((Entity)candidate));
            candidates.sort(Comparator.comparingInt(candidate -> rules.isTarget((EntityLivingBase)candidate) ? 0 : 1).thenComparingDouble(candidate -> this.entity.func_70068_e((Entity)candidate)));
            this.target = candidates.isEmpty() ? null : (EntityLivingBase)candidates.get(0);
            return this.target != null;
        }

        public boolean func_75253_b() {
            return this.instance.isOngoing() && this.target != null && this.target.func_70089_S() && this.instance.contains(this.target.func_180425_c()) && !FFDIllagerTargets.ignores(this.entity, this.target) && this.entity.func_70638_az() == this.target && this.entity.field_70173_aa % 20 != 0;
        }

        public void func_75249_e() {
            this.entity.func_70624_b(this.target);
        }

        public void func_75251_c() {
            if (this.entity.func_70638_az() == this.target) {
                this.entity.func_70624_b(null);
            }
            this.target = null;
        }
    }

    private static final class Banner
    extends EntityAIBase {
        private final EntityLiving entity;
        private final RaidInstance instance;
        private final Map<Integer, Long> unreachable = new HashMap<Integer, Long>();
        private EntityItem target;
        private Path path;

        Banner(EntityLiving entity, RaidInstance instance) {
            this.entity = entity;
            this.instance = instance;
            this.func_75248_a(1);
        }

        public boolean func_75250_a() {
            if (!this.instance.canSucceed(this.entity) || this.entity.func_184218_aH()) {
                return false;
            }
            long now = this.instance.world().func_82737_E();
            Iterator<Long> expiry = this.unreachable.values().iterator();
            while (expiry.hasNext()) {
                if (expiry.next() > now) continue;
                expiry.remove();
            }
            double follow = this.entity.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111126_e();
            List items = this.instance.world().func_175647_a(EntityItem.class, this.entity.func_174813_aQ().func_72314_b(follow, 8.0, follow), item -> item.func_70089_S() && !item.func_174874_s() && ItemStack.func_77989_b((ItemStack)item.func_92059_d(), (ItemStack)FFDRaidCaptains.createBanner()));
            items.sort(Comparator.comparingDouble(arg_0 -> ((EntityLiving)this.entity).func_70068_e(arg_0)));
            for (EntityItem item2 : items) {
                if (this.unreachable.containsKey(item2.func_145782_y())) continue;
                Path candidate = this.entity.func_70661_as().func_75494_a((Entity)item2);
                if (candidate != null && candidate.func_75870_c() != null) {
                    PathPoint pathPoint = new PathPoint(MathHelper.func_76128_c((double)item2.field_70165_t), MathHelper.func_76128_c((double)item2.field_70163_u), MathHelper.func_76128_c((double)item2.field_70161_v));
                    if (candidate.func_75870_c().func_75829_a(pathPoint) < 2.0f) {
                        this.target = item2;
                        this.path = candidate;
                        return true;
                    }
                }
                this.unreachable.put(item2.func_145782_y(), now + 600L);
            }
            return false;
        }

        public boolean func_75253_b() {
            return this.target != null && this.target.func_70089_S() && !this.target.func_174874_s() && this.instance.canSucceed(this.entity) && (this.entity.func_70068_e((Entity)this.target) < 2.0 || !this.entity.func_70661_as().func_75500_f());
        }

        public void func_75249_e() {
            this.entity.func_70661_as().func_75484_a(this.path, 1.15);
        }

        public void func_75246_d() {
            float chance;
            if (!this.instance.canSucceed(this.entity) || this.target == null || this.entity.func_70068_e((Entity)this.target) >= 2.0) {
                return;
            }
            ItemStack previous = this.entity.func_184582_a(EntityEquipmentSlot.HEAD);
            NBTTagCompound saved = this.entity.func_189511_e(new NBTTagCompound());
            NBTTagList chances = saved.func_150295_c("ArmorDropChances", 5);
            float f = chance = chances.func_74745_c() > 3 ? chances.func_150308_e(3) : 0.085f;
            if (!previous.func_190926_b() && Math.max(this.entity.func_70681_au().nextFloat() - 0.1f, 0.0f) < chance) {
                this.entity.func_70099_a(previous.func_77946_l(), 0.0f);
            }
            this.entity.func_71001_a((Entity)this.target, this.target.func_92059_d().func_190916_E());
            this.target.func_70106_y();
            this.instance.succeed(this.entity);
        }

        public void func_75251_c() {
            this.target = null;
            this.path = null;
            this.entity.func_70661_as().func_75499_g();
        }
    }
}

