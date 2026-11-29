/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.item.EntityFireworkRocket
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.init.Items
 *  net.minecraft.item.EnumDyeColor
 *  net.minecraft.item.ItemDye
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.WorldServer
 */
package xy177.farmersfuturedelight.common.entity.ai;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.item.EntityFireworkRocket;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemDye;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.WorldServer;
import xy177.farmersfuturedelight.common.block.BlockBell;
import xy177.farmersfuturedelight.common.raid.FFDRaidManager;
import xy177.farmersfuturedelight.common.raid.FFDRaidVillagers;
import xy177.farmersfuturedelight.common.registry.FFDRaidContent;
import xy177.farmersfuturedelight.common.registry.FFDVillagerHomes;
import xy177.farmersfuturedelight.common.registry.FFDVillagerRoutines;
import xy177.farmersfuturedelight.core.FFDFireworkHooks;

public final class EntityAIVillagerRaidResponse
extends EntityAIBase {
    private final EntityVillager villager;
    private BlockPos target;
    private int phase;
    private int nextPath;
    private long nextWander;

    public EntityAIVillagerRaidResponse(EntityVillager villager) {
        this.villager = villager;
        this.func_75248_a(3);
    }

    private int currentPhase() {
        WorldServer world = (WorldServer)this.villager.field_70170_p;
        BlockPos position = this.villager.func_180425_c();
        if (FFDRaidManager.hasWonRaid(world, position)) {
            return 3;
        }
        if (FFDRaidManager.isPreparingRaid(world, position)) {
            return 1;
        }
        if (FFDRaidManager.hasActiveRaid(world, position)) {
            return 2;
        }
        return FFDRaidVillagers.hasHeardBell(this.villager) ? 4 : 0;
    }

    public boolean func_75250_a() {
        if (this.villager.func_175446_cd() || this.villager.func_70940_q() || this.villager.func_184218_aH() || !this.villager.func_70089_S()) {
            return false;
        }
        this.phase = this.currentPhase();
        return this.phase != 0;
    }

    public boolean func_75253_b() {
        return this.villager.func_70089_S() && !this.villager.func_175446_cd() && !this.villager.func_70940_q() && !this.villager.func_184218_aH() && this.phase == this.currentPhase();
    }

    public void func_75249_e() {
        FFDVillagerHomes.wake(this.villager);
        this.nextPath = 0;
        this.nextWander = this.villager.field_70170_p.func_82737_E() + 20L;
        BlockPos blockPos = this.phase == 1 ? FFDVillagerRoutines.getMeeting(this.villager) : (this.phase == 2 || this.phase == 4 ? FFDRaidVillagers.findHidingPlace(this.villager, this.phase == 2 ? 24 : 32, this.phase == 2 ? 1 : 2) : (this.target = null));
        if (this.phase == 1 && (this.target == null || this.villager.func_70681_au().nextInt(8) >= 6)) {
            this.target = this.randomTarget(false);
        }
    }

    public void func_75246_d() {
        double stop;
        BlockPos meeting;
        if (this.phase == 3) {
            this.celebrate();
        }
        long now = this.villager.field_70170_p.func_82737_E();
        if ((this.phase == 1 || this.phase == 3) && now >= this.nextWander && (this.target == null || this.villager.func_174831_c(this.target) < 1.0 || this.villager.func_70661_as().func_75500_f() && this.nextPath <= 0)) {
            this.nextWander = now + 20L;
            this.target = this.phase == 1 && this.villager.func_70681_au().nextInt(8) < 6 ? FFDVillagerRoutines.getMeeting(this.villager) : this.randomTarget(this.phase == 3 && this.villager.func_70681_au().nextInt(7) < 5);
        }
        BlockPos blockPos = meeting = this.phase == 1 ? FFDVillagerRoutines.getMeeting(this.villager) : null;
        if (meeting != null && meeting.func_177951_i((Vec3i)this.villager.func_180425_c()) < 9.0 && this.villager.func_70681_au().nextFloat() > 0.95f && this.villager.field_70170_p.func_175667_e(meeting) && this.villager.field_70170_p.func_180495_p(meeting).func_177230_c() instanceof BlockBell) {
            ((BlockBell)this.villager.field_70170_p.func_180495_p(meeting).func_177230_c()).ring(this.villager.field_70170_p, meeting, null);
        }
        if (this.target == null || !this.villager.field_70170_p.func_175667_e(this.target)) {
            return;
        }
        double distance = this.villager.func_174831_c(this.target);
        double d = stop = this.phase == 1 || this.phase == 4 ? 4.0 : 1.0;
        if (distance < stop) {
            this.villager.func_70661_as().func_75499_g();
            return;
        }
        if (--this.nextPath > 0 || !FFDVillagerHomes.canNavigate(this.villager, this.target)) {
            return;
        }
        this.nextPath = 20;
        this.villager.func_70661_as().func_75492_a((double)this.target.func_177958_n() + 0.5, (double)this.target.func_177956_o(), (double)this.target.func_177952_p() + 0.5, this.phase == 1 ? 0.75 : (this.phase == 2 ? 0.7 : (this.phase == 3 ? 0.5 : 0.625)));
    }

    private BlockPos randomTarget(boolean outdoors) {
        if (outdoors && this.villager.field_70170_p.func_175678_i(this.villager.func_180425_c())) {
            return null;
        }
        for (int attempt = 0; attempt < 10; ++attempt) {
            BlockPos candidate = this.villager.func_180425_c().func_177982_a(this.villager.func_70681_au().nextInt(20) - 10, this.villager.func_70681_au().nextInt(6) - 3, this.villager.func_70681_au().nextInt(20) - 10);
            if (!this.villager.field_70170_p.func_175667_e(candidate) || !this.villager.field_70170_p.func_175667_e(candidate.func_177977_b()) || outdoors && (!this.villager.field_70170_p.func_175678_i(candidate) || (double)this.villager.field_70170_p.func_175645_m(candidate).func_177956_o() > this.villager.field_70163_u) || !this.villager.field_70170_p.func_180495_p(candidate.func_177977_b()).func_185896_q() || !this.villager.field_70170_p.func_175623_d(candidate) || !this.villager.field_70170_p.func_175623_d(candidate.func_177984_a())) continue;
            return candidate;
        }
        return null;
    }

    private void celebrate() {
        if (!this.villager.field_70170_p.func_175678_i(this.villager.func_180425_c())) {
            return;
        }
        if (this.villager.func_70681_au().nextInt(100) == 0) {
            this.villager.func_184185_a(FFDRaidContent.VILLAGER_CELEBRATE, 1.0f, 1.0f);
        }
        if (this.villager.func_70681_au().nextInt(200) != 0) {
            return;
        }
        EnumDyeColor color = EnumDyeColor.values()[this.villager.func_70681_au().nextInt(EnumDyeColor.values().length)];
        ItemStack rocket = new ItemStack(Items.field_151152_bP);
        NBTTagCompound fireworks = rocket.func_190925_c("Fireworks");
        fireworks.func_74774_a("Flight", (byte)this.villager.func_70681_au().nextInt(3));
        NBTTagCompound explosion = new NBTTagCompound();
        explosion.func_74774_a("Type", (byte)4);
        explosion.func_74783_a("Colors", new int[]{ItemDye.field_150922_c[color.func_176767_b()]});
        NBTTagList explosions = new NBTTagList();
        explosions.func_74742_a((NBTBase)explosion);
        fireworks.func_74782_a("Explosions", (NBTBase)explosions);
        EntityFireworkRocket entity = new EntityFireworkRocket(this.villager.field_70170_p, this.villager.field_70165_t, this.villager.field_70163_u + (double)this.villager.func_70047_e(), this.villager.field_70161_v, rocket);
        FFDFireworkHooks.setShooter(entity, (EntityLivingBase)this.villager);
        this.villager.field_70170_p.func_72838_d((Entity)entity);
    }

    public void func_75251_c() {
        this.target = null;
        this.villager.func_70661_as().func_75499_g();
    }
}

