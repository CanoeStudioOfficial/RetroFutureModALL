/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  javax.annotation.Nullable
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.item.EntityItemFrame
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.SoundEvents
 *  net.minecraft.item.ItemMap
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraft.world.storage.MapData
 *  net.minecraftforge.fml.common.registry.IEntityAdditionalSpawnData
 */
package xy177.farmersfuturedelight.common.entity;

import io.netty.buffer.ByteBuf;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemMap;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.storage.MapData;
import net.minecraftforge.fml.common.registry.IEntityAdditionalSpawnData;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public class EntityGlowItemFrame
extends EntityItemFrame
implements IEntityAdditionalSpawnData {
    public EntityGlowItemFrame(World world) {
        super(world);
    }

    public EntityGlowItemFrame(World world, BlockPos pos, EnumFacing facing) {
        super(world, pos, facing);
    }

    public void writeSpawnData(ByteBuf buffer) {
        BlockPos pos = this.func_174857_n();
        buffer.writeInt(pos.func_177958_n());
        buffer.writeInt(pos.func_177956_o());
        buffer.writeInt(pos.func_177952_p());
        buffer.writeByte(this.field_174860_b.func_176736_b());
    }

    public void readSpawnData(ByteBuf buffer) {
        this.field_174861_a = new BlockPos(buffer.readInt(), buffer.readInt(), buffer.readInt());
        this.func_174859_a(EnumFacing.func_176731_b((int)buffer.readUnsignedByte()));
    }

    public void func_146065_b(@Nullable Entity entity, boolean dropFrame) {
        ItemStack frame;
        if (!this.field_70170_p.func_82736_K().func_82766_b("doEntityDrops")) {
            return;
        }
        ItemStack displayed = this.func_82335_i();
        if (entity instanceof EntityPlayer && ((EntityPlayer)entity).field_71075_bZ.field_75098_d) {
            this.removeFrameFromMap(displayed);
            return;
        }
        if (dropFrame && !(frame = FFDItems.effectiveStack(FFDItems.GLOW_ITEM_FRAME)).func_190926_b()) {
            this.func_70099_a(frame, 0.0f);
        }
        if (!displayed.func_190926_b()) {
            ItemStack copy = displayed.func_77946_l();
            this.removeFrameFromMap(copy);
            this.func_70099_a(copy, 0.0f);
        }
    }

    public void func_110128_b(@Nullable Entity brokenEntity) {
        this.func_184185_a(SoundEvents.field_187623_cM, 1.0f, 1.0f);
        this.func_146065_b(brokenEntity, true);
    }

    public void func_184523_o() {
        this.func_184185_a(SoundEvents.field_187626_cN, 1.0f, 1.0f);
    }

    private void removeFrameFromMap(ItemStack stack) {
        MapData map;
        if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemMap && (map = ((ItemMap)stack.func_77973_b()).func_77873_a(stack, this.field_70170_p)) != null) {
            map.field_76203_h.remove("frame-" + this.func_145782_y());
        }
        if (!stack.func_190926_b()) {
            stack.func_82842_a(null);
        }
        this.func_82334_a(ItemStack.field_190927_a);
    }
}

