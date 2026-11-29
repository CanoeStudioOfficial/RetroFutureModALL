/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 */
package xy177.farmersfuturedelight.common.entity.ai;

import javax.annotation.Nullable;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import xy177.farmersfuturedelight.common.block.BlockSweetBerryBush;
import xy177.farmersfuturedelight.common.entity.EntityFox;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class EntityAIFoxEatBerries
extends EntityAIBase {
    private final EntityFox fox;
    private final double speed;
    @Nullable
    private BlockPos target;
    private int runTicks;
    private int waitTicks;

    public EntityAIFoxEatBerries(EntityFox fox, double speed) {
        this.fox = fox;
        this.speed = speed;
        this.func_75248_a(1);
    }

    public boolean func_75250_a() {
        this.target = null;
        if (!FFDItems.isSweetBerryEnabled() || this.fox.isSleeping() || this.fox.func_70638_az() != null || !this.fox.func_184614_ca().func_190926_b()) {
            return false;
        }
        BlockPos origin = this.fox.func_180425_c();
        double nearest = Double.MAX_VALUE;
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        for (int x = -8; x <= 8; ++x) {
            for (int y = -3; y <= 3; ++y) {
                for (int z = -8; z <= 8; ++z) {
                    double distance;
                    cursor.func_181079_c(origin.func_177958_n() + x, origin.func_177956_o() + y, origin.func_177952_p() + z);
                    IBlockState state = this.fox.field_70170_p.func_180495_p((BlockPos)cursor);
                    if (state.func_177230_c() != FFDBlocks.SWEET_BERRY_BUSH || (Integer)state.func_177229_b((IProperty)BlockSweetBerryBush.AGE) < 2 || !((distance = this.fox.func_174831_c((BlockPos)cursor)) < nearest)) continue;
                    nearest = distance;
                    this.target = cursor.func_185334_h();
                }
            }
        }
        return nearest < Double.MAX_VALUE;
    }

    public boolean func_75253_b() {
        return this.target != null && this.runTicks < 240 && !this.fox.isSleeping() && this.fox.func_70638_az() == null && this.fox.func_184614_ca().func_190926_b() && this.fox.field_70170_p.func_180495_p(this.target).func_177230_c() == FFDBlocks.SWEET_BERRY_BUSH && (Integer)this.fox.field_70170_p.func_180495_p(this.target).func_177229_b((IProperty)BlockSweetBerryBush.AGE) >= 2;
    }

    public void func_75249_e() {
        if (this.target == null) {
            return;
        }
        this.fox.setSitting(false);
        this.fox.setSleeping(false);
        this.runTicks = 0;
        this.waitTicks = 0;
        this.fox.func_70661_as().func_75492_a((double)this.target.func_177958_n() + 0.5, (double)this.target.func_177956_o(), (double)this.target.func_177952_p() + 0.5, this.speed);
    }

    public void func_75251_c() {
        this.target = null;
        this.runTicks = 0;
        this.waitTicks = 0;
        this.fox.func_70661_as().func_75499_g();
    }

    public void func_75246_d() {
        if (this.target == null) {
            return;
        }
        ++this.runTicks;
        if (this.runTicks % 20 == 0 && this.fox.func_174831_c(this.target) > 4.0) {
            this.fox.func_70661_as().func_75492_a((double)this.target.func_177958_n() + 0.5, (double)this.target.func_177956_o(), (double)this.target.func_177952_p() + 0.5, this.speed);
        }
        if (this.fox.func_174831_c(this.target) <= 4.0) {
            if (++this.waitTicks >= 40) {
                this.harvest();
            }
        } else {
            this.waitTicks = 0;
            if (this.fox.func_70681_au().nextFloat() < 0.01f) {
                this.fox.playFoxSound(FFDSounds.FOX_SNIFF);
            }
        }
    }

    private void harvest() {
        IBlockState state = this.fox.field_70170_p.func_180495_p(this.target);
        if (this.fox.field_70170_p.field_72995_K || state.func_177230_c() != FFDBlocks.SWEET_BERRY_BUSH || (Integer)state.func_177229_b((IProperty)BlockSweetBerryBush.AGE) < 2 || !this.fox.field_70170_p.func_82736_K().func_82766_b("mobGriefing")) {
            return;
        }
        int age = (Integer)state.func_177229_b((IProperty)BlockSweetBerryBush.AGE);
        int count = 1 + this.fox.func_70681_au().nextInt(2) + (age == 3 ? 1 : 0);
        ItemStack held = FFDItems.effectiveStack(FFDItems.SWEET_BERRIES);
        if (held.func_190926_b()) {
            return;
        }
        if (count > 1) {
            ItemStack dropped = held.func_77946_l();
            dropped.func_190920_e(count - 1);
            this.fox.func_70099_a(dropped, 0.0f);
        }
        held.func_190920_e(1);
        this.fox.func_184201_a(EntityEquipmentSlot.MAINHAND, held);
        this.fox.func_184642_a(EntityEquipmentSlot.MAINHAND, 2.0f);
        this.fox.field_70170_p.func_180501_a(this.target, state.func_177226_a((IProperty)BlockSweetBerryBush.AGE, (Comparable)Integer.valueOf(1)), 2);
        this.func_75251_c();
    }
}

