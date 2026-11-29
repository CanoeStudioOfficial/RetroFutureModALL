/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.BlockBed
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.storage.loot.LootContext
 *  net.minecraft.world.storage.loot.LootContext$Builder
 */
package xy177.farmersfuturedelight.common.entity.ai;

import java.util.List;
import net.minecraft.block.BlockBed;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.storage.loot.LootContext;
import xy177.farmersfuturedelight.common.FFDEntityLootTables;
import xy177.farmersfuturedelight.common.entity.EntityCat;

public class EntityAICatRelaxOnOwner
extends EntityAIBase {
    private final EntityCat cat;
    private EntityPlayer owner;
    private BlockPos goalPos;
    private int restingTicks;

    public EntityAICatRelaxOnOwner(EntityCat cat) {
        this.cat = cat;
        this.func_75248_a(3);
    }

    public boolean func_75250_a() {
        if (!this.cat.func_70909_n() || this.cat.func_70906_o()) {
            return false;
        }
        EntityLivingBase ownerEntity = this.cat.func_70902_q();
        if (!(ownerEntity instanceof EntityPlayer)) {
            return false;
        }
        this.owner = (EntityPlayer)ownerEntity;
        if (!this.owner.func_70608_bn() || this.cat.func_70068_e((Entity)this.owner) > 100.0) {
            return false;
        }
        BlockPos bedPos = this.owner.func_180425_c();
        IBlockState bedState = this.cat.field_70170_p.func_180495_p(bedPos);
        if (!(bedState.func_177230_c() instanceof BlockBed)) {
            return false;
        }
        this.goalPos = bedPos.func_177972_a(((EnumFacing)bedState.func_177229_b((IProperty)BlockBed.field_185512_D)).func_176734_d());
        return !this.isOccupied();
    }

    public boolean func_75253_b() {
        return this.cat.func_70909_n() && this.owner != null && this.owner.func_70608_bn() && !this.cat.func_70906_o() && this.goalPos != null && !this.isOccupied();
    }

    public void func_75249_e() {
        this.cat.func_70904_g(false);
        this.cat.func_70661_as().func_75492_a((double)this.goalPos.func_177958_n() + 0.5, (double)this.goalPos.func_177956_o(), (double)this.goalPos.func_177952_p() + 0.5, 1.1);
    }

    public void func_75246_d() {
        if (this.goalPos == null || this.owner == null) {
            return;
        }
        this.cat.func_70661_as().func_75492_a((double)this.goalPos.func_177958_n() + 0.5, (double)this.goalPos.func_177956_o(), (double)this.goalPos.func_177952_p() + 0.5, 1.1);
        if (this.cat.func_70068_e((Entity)this.owner) < 2.5) {
            ++this.restingTicks;
            if (this.restingTicks > 16) {
                this.cat.setLyingWithOwner(true);
                this.cat.setRelaxStateOne(false);
            } else {
                this.cat.setLyingWithOwner(false);
                this.cat.setRelaxStateOne(true);
            }
        } else {
            this.cat.setLyingWithOwner(false);
            this.cat.setRelaxStateOne(false);
        }
    }

    public void func_75251_c() {
        boolean giveGift = this.owner != null && this.owner.func_71060_bI() >= 100 && this.cat.field_70170_p.field_73012_v.nextFloat() < 0.7f;
        this.cat.setLyingWithOwner(false);
        this.cat.setRelaxStateOne(false);
        this.cat.func_70661_as().func_75499_g();
        if (giveGift && this.cat.field_70170_p instanceof WorldServer) {
            this.dropMorningGift((WorldServer)this.cat.field_70170_p, this.owner);
        }
        this.restingTicks = 0;
        this.owner = null;
        this.goalPos = null;
    }

    private boolean isOccupied() {
        if (this.goalPos == null) {
            return false;
        }
        List nearbyCats = this.cat.field_70170_p.func_72872_a(EntityCat.class, new AxisAlignedBB(this.goalPos).func_186662_g(2.0));
        for (EntityCat other : nearbyCats) {
            if (other == this.cat || !other.isLyingWithOwner() && !other.isRelaxStateOne()) continue;
            return true;
        }
        return false;
    }

    private void dropMorningGift(WorldServer world, EntityPlayer owner) {
        BlockPos origin = this.cat.func_110167_bD() && this.cat.func_110166_bE() != null ? this.cat.func_110166_bE().func_180425_c() : this.cat.func_180425_c();
        BlockPos giftPosition = this.findGiftPosition(origin);
        if (giftPosition != null) {
            this.cat.func_70634_a((double)giftPosition.func_177958_n() + 0.5, giftPosition.func_177956_o(), (double)giftPosition.func_177952_p() + 0.5);
        }
        LootContext context = new LootContext.Builder(world).func_186472_a((Entity)this.cat).func_186470_a(owner).func_186469_a(owner.func_184817_da()).func_186471_a();
        double radians = Math.toRadians(this.cat.field_70761_aq);
        for (ItemStack gift : world.func_184146_ak().func_186521_a(FFDEntityLootTables.CAT_MORNING_GIFT).func_186462_a(this.cat.func_70681_au(), context)) {
            if (gift.func_190926_b()) continue;
            EntityItem item = new EntityItem((World)world, this.cat.field_70165_t - (double)MathHelper.func_76126_a((float)((float)radians)), this.cat.field_70163_u, this.cat.field_70161_v + (double)MathHelper.func_76134_b((float)((float)radians)), gift);
            world.func_72838_d((Entity)item);
        }
    }

    private BlockPos findGiftPosition(BlockPos origin) {
        for (int attempt = 0; attempt < 16; ++attempt) {
            BlockPos candidate = origin.func_177982_a(this.cat.field_70170_p.field_73012_v.nextInt(11) - 5, this.cat.field_70170_p.field_73012_v.nextInt(5) - 2, this.cat.field_70170_p.field_73012_v.nextInt(11) - 5);
            if (!this.cat.field_70170_p.func_175623_d(candidate) || !this.cat.field_70170_p.func_180495_p(candidate.func_177977_b()).isSideSolid((IBlockAccess)this.cat.field_70170_p, candidate.func_177977_b(), EnumFacing.UP) || !this.cat.field_70170_p.func_184144_a((Entity)this.cat, this.cat.func_174813_aQ().func_72317_d((double)candidate.func_177958_n() + 0.5 - this.cat.field_70165_t, (double)candidate.func_177956_o() - this.cat.field_70163_u, (double)candidate.func_177952_p() + 0.5 - this.cat.field_70161_v)).isEmpty()) continue;
            return candidate;
        }
        return null;
    }
}

