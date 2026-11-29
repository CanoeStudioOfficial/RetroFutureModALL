package com.canoestudio.retrofuturetrailsandtales.tile;

import java.util.Random;

import com.canoestudio.retrofuturetrailsandtales.TrailsItems;
import com.canoestudio.retrofuturetrailsandtales.block.TrailsSuspiciousBlock;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class TrailsBrushableTileEntity extends net.minecraft.tileentity.TileEntity {
    private static final int STROKES_TO_COMPLETE = 10;
    private int strokes;
    private long nextStroke;
    private long retractAt;
    private ItemStack loot = ItemStack.EMPTY;
    private EnumFacing face;

    public boolean brush(EntityPlayer player, EnumFacing hitFace) {
        if (world == null || world.isRemote || isInvalid()) {
            return false;
        }
        IBlockState state = world.getBlockState(pos);
        if (!(state.getBlock() instanceof TrailsSuspiciousBlock)) {
            return false;
        }
        long now = world.getTotalWorldTime();
        retractAt = now + 40L;
        if (now < nextStroke) {
            return false;
        }
        nextStroke = now + 10L;
        if (face == null) {
            face = hitFace;
        }
        ensureLoot();
        if (++strokes >= STROKES_TO_COMPLETE) {
            finish((TrailsSuspiciousBlock) state.getBlock(), state);
            return true;
        }
        updateDust(state);
        world.scheduleUpdate(pos, state.getBlock(), 2);
        markDirty();
        return false;
    }

    public boolean retract() {
        if (world == null || strokes == 0) {
            return false;
        }
        long now = world.getTotalWorldTime();
        if (now < retractAt) {
            return true;
        }
        strokes = Math.max(0, strokes - 2);
        retractAt = now + 4L;
        if (strokes == 0) {
            face = null;
            nextStroke = 0L;
            retractAt = 0L;
        }
        IBlockState state = world.getBlockState(pos);
        if (state.getBlock() instanceof TrailsSuspiciousBlock) {
            updateDust(state);
        }
        markDirty();
        return strokes > 0;
    }

    private void ensureLoot() {
        if (!loot.isEmpty()) {
            return;
        }
        Random random = new Random(pos.toLong() ^ world.getSeed());
        int roll = random.nextInt(24);
        if (roll < TrailsItems.POTTERY_SHERDS.length) {
            loot = new ItemStack(TrailsItems.POTTERY_SHERDS[roll]);
        } else if (roll == 20) {
            loot = new ItemStack(TrailsItems.TORCHFLOWER_SEEDS);
        } else if (roll == 21) {
            loot = new ItemStack(TrailsItems.PITCHER_POD);
        } else if (roll == 22) {
            loot = new ItemStack(net.minecraft.init.Items.DIAMOND);
        } else {
            loot = new ItemStack(net.minecraft.init.Items.EMERALD);
        }
    }

    private void finish(TrailsSuspiciousBlock block, IBlockState state) {
        ensureLoot();
        EnumFacing exit = face == null ? EnumFacing.UP : face;
        BlockPos dropPos = pos.offset(exit);
        if (!loot.isEmpty()) {
            ItemStack drop = loot.copy();
            drop.setCount(1);
            EntityItem item = new EntityItem(world, dropPos.getX() + 0.5D,
                    dropPos.getY() + 0.5D, dropPos.getZ() + 0.5D, drop);
            item.setDefaultPickupDelay();
            world.spawnEntity(item);
        }
        world.playSound(null, pos, block.getCompleteSound(),
                SoundCategory.BLOCKS, 1.0F, 1.0F);
        for (int particle = 0; particle < 32; ++particle) {
            world.spawnParticle(EnumParticleTypes.BLOCK_CRACK,
                    pos.getX() + 0.5D, pos.getY() + 0.5D,
                    pos.getZ() + 0.5D,
                    (world.rand.nextDouble() - 0.5D) * 0.4D,
                    (world.rand.nextDouble() - 0.5D) * 0.4D,
                    (world.rand.nextDouble() - 0.5D) * 0.4D,
                    net.minecraft.block.Block.getStateId(state));
        }
        world.setBlockState(pos, block.finishedState(), 3);
    }

    private void updateDust(IBlockState state) {
        int dusted = strokes == 0 ? 0 : strokes < 3 ? 1 : strokes < 6 ? 2 : 3;
        if (state.getValue(TrailsSuspiciousBlock.DUSTED) != dusted) {
            world.setBlockState(pos, state.withProperty(
                    TrailsSuspiciousBlock.DUSTED, dusted), 3);
        }
    }

    public EnumFacing getVisibleFace() {
        return face;
    }

    public ItemStack getVisibleItem() {
        return loot;
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound compound) {
        super.writeToNBT(compound);
        compound.setInteger("Strokes", strokes);
        compound.setLong("NextStroke", nextStroke);
        compound.setLong("RetractAt", retractAt);
        if (!loot.isEmpty()) {
            compound.setTag("Loot", loot.writeToNBT(new NBTTagCompound()));
        }
        if (face != null) {
            compound.setByte("Face", (byte) face.getIndex());
        }
        return compound;
    }

    @Override
    public void readFromNBT(NBTTagCompound compound) {
        super.readFromNBT(compound);
        strokes = compound.getInteger("Strokes");
        nextStroke = compound.getLong("NextStroke");
        retractAt = compound.getLong("RetractAt");
        loot = compound.hasKey("Loot")
                ? new ItemStack(compound.getCompoundTag("Loot"))
                : ItemStack.EMPTY;
        face = compound.hasKey("Face")
                ? EnumFacing.byIndex(compound.getByte("Face")) : null;
    }

    @Override
    public NBTTagCompound getUpdateTag() {
        NBTTagCompound tag = super.getUpdateTag();
        if (face != null) {
            tag.setByte("Face", (byte) face.getIndex());
        }
        if (!loot.isEmpty()) {
            tag.setTag("Loot", loot.writeToNBT(new NBTTagCompound()));
        }
        return tag;
    }

    @Override
    public SPacketUpdateTileEntity getUpdatePacket() {
        return new SPacketUpdateTileEntity(pos, 0, getUpdateTag());
    }

    @Override
    public void onDataPacket(NetworkManager network,
                             SPacketUpdateTileEntity packet) {
        NBTTagCompound tag = packet.getNbtCompound();
        face = tag.hasKey("Face")
                ? EnumFacing.byIndex(tag.getByte("Face")) : null;
        loot = tag.hasKey("Loot")
                ? new ItemStack(tag.getCompoundTag("Loot")) : ItemStack.EMPTY;
    }

    @Override
    public boolean shouldRefresh(World world, BlockPos pos,
                                 IBlockState oldState, IBlockState newState) {
        return oldState.getBlock() != newState.getBlock();
    }
}
