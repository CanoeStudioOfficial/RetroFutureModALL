/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.BlockCrops
 *  net.minecraft.block.BlockFarmland
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.inventory.InventoryBasic
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.EnumPlantType
 *  net.minecraftforge.common.IPlantable
 *  net.minecraftforge.event.ForgeEventFactory
 */
package xy177.farmersfuturedelight.common.entity.ai;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.BlockCrops;
import net.minecraft.block.BlockFarmland;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.item.ItemStack;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.EnumPlantType;
import net.minecraftforge.common.IPlantable;
import net.minecraftforge.event.ForgeEventFactory;
import xy177.farmersfuturedelight.common.registry.FFDProfessionWorkstations;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.registry.FFDVillagerHomes;
import xy177.farmersfuturedelight.common.registry.FFDVillagerRoutines;
import xy177.farmersfuturedelight.common.registry.FFDWorkstationLifecycle;

public final class EntityAIVillagerFarm
extends EntityAIBase {
    private final EntityVillager villager;
    private final List<BlockPos> candidates = new ArrayList<BlockPos>();
    private BlockPos target;
    private long nextAction;
    private int worked;
    private long expires;

    public EntityAIVillagerFarm(EntityVillager villager) {
        this.villager = villager;
        this.func_75248_a(3);
    }

    private boolean mayFarm() {
        return !this.villager.func_70631_g_() && !this.villager.func_70940_q() && "farmer".equals(FFDProfessionWorkstations.getCareerName(this.villager)) && FFDVillagerRoutines.getActivity(this.villager) == FFDVillagerRoutines.Activity.WORK && FFDWorkstationLifecycle.getWorkstation(this.villager) != null && ForgeEventFactory.getMobGriefingEvent((World)this.villager.field_70170_p, (Entity)this.villager);
    }

    public boolean func_75250_a() {
        if (!this.mayFarm() || this.villager.field_70170_p.func_82737_E() <= this.nextAction || !FFDVillagerHomes.canNavigate(this.villager, this.villager.func_180425_c())) {
            return false;
        }
        this.candidates.clear();
        BlockPos origin = this.villager.func_180425_c();
        for (BlockPos position : BlockPos.func_177980_a((BlockPos)origin.func_177982_a(-1, -1, -1), (BlockPos)origin.func_177982_a(1, 1, 1))) {
            if (!this.valid(position)) continue;
            this.candidates.add(position.func_185334_h());
        }
        this.chooseTarget();
        if (this.target == null) {
            this.nextAction = this.villager.field_70170_p.func_82737_E() + 20L;
        }
        return this.target != null;
    }

    private boolean valid(BlockPos position) {
        if (!this.villager.field_70170_p.func_175667_e(position) || !this.villager.field_70170_p.func_175667_e(position.func_177977_b())) {
            return false;
        }
        IBlockState state = this.villager.field_70170_p.func_180495_p(position);
        return state.func_177230_c() instanceof BlockCrops && ((BlockCrops)state.func_177230_c()).func_185525_y(state) || state.func_177230_c().isAir(state, (IBlockAccess)this.villager.field_70170_p, position) && this.villager.field_70170_p.func_180495_p(position.func_177977_b()).func_177230_c() instanceof BlockFarmland;
    }

    private void chooseTarget() {
        this.target = this.candidates.isEmpty() ? null : this.candidates.get(this.villager.func_70681_au().nextInt(this.candidates.size()));
    }

    public void func_75249_e() {
        this.worked = 0;
        this.expires = this.villager.field_70170_p.func_82737_E() + 60L;
        this.walkToTarget();
    }

    public boolean func_75253_b() {
        return this.worked < 200 && this.villager.field_70170_p.func_82737_E() <= this.expires && this.mayFarm() && this.target != null && this.villager.field_70170_p.func_175667_e(this.target);
    }

    private void walkToTarget() {
        if (this.target != null) {
            this.villager.func_70661_as().func_75492_a((double)this.target.func_177958_n() + 0.5, (double)this.target.func_177956_o(), (double)this.target.func_177952_p() + 0.5, 0.5);
        }
    }

    public void func_75246_d() {
        if (this.target == null) {
            return;
        }
        this.villager.func_70671_ap().func_75650_a((double)this.target.func_177958_n() + 0.5, (double)this.target.func_177956_o() + 0.5, (double)this.target.func_177952_p() + 0.5, 10.0f, (float)this.villager.func_70646_bf());
        if (this.villager.func_174831_c(this.target) >= 1.0) {
            return;
        }
        long now = this.villager.field_70170_p.func_82737_E();
        if (now > this.nextAction) {
            IBlockState state = this.villager.field_70170_p.func_180495_p(this.target);
            if (state.func_177230_c() instanceof BlockCrops && ((BlockCrops)state.func_177230_c()).func_185525_y(state)) {
                this.villager.field_70170_p.func_175655_b(this.target, true);
            } else if (state.func_177230_c().isAir(state, (IBlockAccess)this.villager.field_70170_p, this.target) && this.villager.field_70170_p.func_180495_p(this.target.func_177977_b()).func_177230_c() instanceof BlockFarmland) {
                this.plant();
            }
            if (state.func_177230_c() instanceof BlockCrops && !((BlockCrops)state.func_177230_c()).func_185525_y(state)) {
                this.candidates.remove(this.target);
                this.chooseTarget();
                this.nextAction = now + 20L;
                this.walkToTarget();
            }
        }
        ++this.worked;
    }

    private void plant() {
        InventoryBasic inventory = this.villager.func_175551_co();
        for (int slot = 0; slot < inventory.func_70302_i_(); ++slot) {
            IPlantable seed;
            ItemStack stack = inventory.func_70301_a(slot);
            if (stack.func_190926_b() || !(stack.func_77973_b() instanceof IPlantable) || (seed = (IPlantable)stack.func_77973_b()).getPlantType((IBlockAccess)this.villager.field_70170_p, this.target) != EnumPlantType.Crop) continue;
            IBlockState planted = seed.getPlant((IBlockAccess)this.villager.field_70170_p, this.target);
            if (!this.villager.field_70170_p.func_180501_a(this.target, planted, 3)) {
                return;
            }
            this.villager.field_70170_p.func_184133_a(null, this.target, FFDSounds.CROP_PLANT, SoundCategory.BLOCKS, 1.0f, 1.0f);
            inventory.func_70298_a(slot, 1);
            return;
        }
    }

    public void func_75251_c() {
        this.villager.func_70661_as().func_75499_g();
        this.target = null;
        this.candidates.clear();
        this.nextAction = this.villager.field_70170_p.func_82737_E() + 40L;
    }
}

